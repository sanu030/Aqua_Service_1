package com.abm.mainet.cfc.challan.service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.challan.dto.PineLabRequestDto;
import com.abm.mainet.cfc.challan.dto.PineLabResponseDto;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.payment.dao.PaymentDAO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.common.integration.payment.entity.PGBankParameter;
import com.abm.mainet.common.integration.payment.service.PaymentService;
import com.abm.mainet.common.master.dao.IEmployeeDAO;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
/**
 * @author Rohan.Tawade
 */

@Service
public class PushToPayServiceImpl implements PushToPayService {
	private static final Logger LOG = Logger.getLogger(PushToPayServiceImpl.class);
	private static final ObjectMapper objectMapper = new ObjectMapper();

	@Autowired
	private PaymentService paymentService;

	@Resource
	private PaymentDAO paymentDAO;

	@Autowired
	private IEmployeeDAO employeeDAO;
	
	@Resource
    private ILocationMasService iLocationMasService;

	private static final class PineLabConstants {
		public static final String POS_RAZORPAY = "POS RazorPay";
		public static final String USERNAME = "username";
		public static final String APP_KEY = "appKey";
		public static final String ACCOUNT_LABEL = "accountLabel";
		public static final String MODE = "mode";
		public static final String STATUS_URL = "StatusUrl";
		public static final String CANCEL_URL = "CancelUrl";
		public static final String FUND = "fund";
		public static final String P2P_DEVICE_TXN_DONE= "P2P_DEVICE_TXN_DONE";
	}

	@Override
	public PaymentRequestDTO callPushToPayAPIForPineLab(PaymentRequestDTO paymentRequestDTO) {
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Long locId = UserSession.getCurrent().getLoggedLocId();
		String wardName= iLocationMasService.getLocationNameById(locId, orgId);
		PGBankDetail pgBank = paymentDAO.getBankDetailByBankName(PineLabConstants.POS_RAZORPAY, orgId);
		
		if (pgBank == null) {
			throw new FrameworkException("Bank configuration for RazorPay POS Initiate not found");
		}

		List<PGBankParameter> pgBankParam = paymentDAO.getMerchantMasterParamByBankId(pgBank.getPgId(), orgId);
		Map<String, String> paramMap = convertParamListToMap(pgBankParam);
		
		PineLabRequestDto dto = new PineLabRequestDto();
		Map<String, String> map = new HashMap<String, String>();
		String deviceId=null;
		
		deviceId = getClientIdFromEmployee(paymentRequestDTO.getEmpId()) + "|ezetap_android";
		map.put("deviceId", deviceId);
		
		setParamsFromBankDetails(paramMap, dto);
		
		if (paymentRequestDTO.getDueAmt() != null) {
			dto.setAmount(paymentRequestDTO.getDueAmt().toString());
		}
		dto.setPushTo(map);
		dto.setExternalRefNumber(String.valueOf(paymentRequestDTO.getTxnid()));
		dto.setExternalRefNumber2(wardName);
		paymentRequestDTO.setPgUrl(pgBank.getPgUrl());
		paymentRequestDTO.setSuccessUrl(paramMap.get(PineLabConstants.STATUS_URL));
		paymentRequestDTO.setCancelUrl(paramMap.get(PineLabConstants.CANCEL_URL));
		LOG.info("Calling PushToPay API:" + dto);

		String requstKey=null;
		Map<String, String> jsonMap=new HashMap<String, String>();
		try {
			ResponseEntity<?> obj = RestClient.callRestTemplateClient(dto, paymentRequestDTO.getPgUrl());
			requstKey = objectMapper.writeValueAsString(obj.getBody());
			jsonMap = objectMapper.readValue(requstKey, new TypeReference<Map<String, String>>() {}); // converts JSON to Map

			LOG.info("Response from start api " + jsonMap);

			if (jsonMap != null) {
				String requestId = jsonMap.get("success");
				paymentRequestDTO.setDesc(requestId);
				if (requestId != null && requestId.equals("true")) {
					paymentRequestDTO.setKey(jsonMap.get("p2pRequestId"));
				} else {
					LOG.info(jsonMap.get("errorMessage"));
				}
			}
			
			return paymentRequestDTO;
		} catch (IOException e) {
			LOG.error("Error parsing RazorPay response for txnId=" + paymentRequestDTO.getTxnid(), e);
			throw new FrameworkException("Failed to parse PushToPay response", e);
		}
	}

	@Override
	public Map<String, Object> getTransactionStatus(PaymentRequestDTO paymentRequestDTO) {
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		PGBankDetail pgBank = paymentDAO.getBankDetailByBankName(PineLabConstants.POS_RAZORPAY, orgId);

		if (pgBank == null) {
			throw new FrameworkException("Bank configuration for PineLab POS Status not found");
		}

		List<PGBankParameter> pgBankParam = paymentDAO.getMerchantMasterParamByBankId(pgBank.getPgId(), orgId);
		Map<String, String> paramMap = convertParamListToMap(pgBankParam);

		PineLabRequestDto dto = new PineLabRequestDto();
		setParamsFromBankDetails(paramMap, dto);
		
		PineLabResponseDto statusRequest = new PineLabResponseDto();
		statusRequest.setUsername(dto.getUsername());
		statusRequest.setAppKey(dto.getAppKey());
		statusRequest.setOrigP2pRequestId(paymentRequestDTO.getKey());
		
		LOG.info("Start the getTransactionStatus() in  Method " + statusRequest);
		try {
			Map<String, Object> etpJsonMap = new HashMap<String, Object>();
			ResponseEntity<?> response = RestClient.callRestTemplateClient(statusRequest, paramMap.get(PineLabConstants.STATUS_URL));
			String jsonResponse = objectMapper.writeValueAsString(response.getBody());
			etpJsonMap = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});
			
			LOG.info("Response from status api " + etpJsonMap);
			if (etpJsonMap != null && (etpJsonMap.get("status")!=null && etpJsonMap.get("status").toString().equals("AUTHORIZED"))) {
				if (etpJsonMap.get("messageCode").equals(PineLabConstants.P2P_DEVICE_TXN_DONE)) {
					if(etpJsonMap.get("paymentMode")!=null) {
						paymentRequestDTO.setPayMode(etpJsonMap.get("paymentMode").toString());	
					}
					if(etpJsonMap.get("txnId")!=null) {
						paymentRequestDTO.setMerchantId(etpJsonMap.get("txnId").toString());	
					}
				}
				paymentRequestDTO.setRcvStatus(MainetConstants.PAYU_STATUS.SUCCESS);
			}
			paymentRequestDTO.setPgName(pgBank.getPgName());
			paymentRequestDTO.setPayModeorType(MainetConstants.PAYMENT_TYPE.PAY_BY_POS);
			paymentRequestDTO.setHash(jsonResponse);
			updateInOnlinePaymentTable(paymentRequestDTO);
			
			return etpJsonMap;
		} catch (Exception e) {
			LOG.error("Failed to fetch transaction status for txnId=" + paymentRequestDTO.getTxnid(), e);
			throw new FrameworkException("Failed to get transaction status", e);
		}
	}

	
	@Override
	public Map<String, Object> cancelTransaction(PaymentRequestDTO paymentRequestDTO) {
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		PGBankDetail pgBank = paymentDAO.getBankDetailByBankName(PineLabConstants.POS_RAZORPAY, orgId);

		if (pgBank == null) {
			throw new FrameworkException("Bank configuration for PineLab POS Cancel not found");
		}

		List<PGBankParameter> pgBankParam = paymentDAO.getMerchantMasterParamByBankId(pgBank.getPgId(), orgId);
		Map<String, String> paramMap = convertParamListToMap(pgBankParam);

		PineLabRequestDto dto = new PineLabRequestDto();
		setParamsFromBankDetails(paramMap, dto);
		
		PineLabResponseDto cancelRequest = new PineLabResponseDto();
		cancelRequest.setUsername(dto.getUsername());
		cancelRequest.setAppKey(dto.getAppKey());
		cancelRequest.setOrigP2pRequestId(paymentRequestDTO.getKey());
		
		LOG.info("Start the cancelTransaction() in  Method " + cancelRequest);
		try {
			Map<String, Object> etpJsonMap = new HashMap<String, Object>();
			ResponseEntity<?> response = RestClient.callRestTemplateClient(cancelRequest, paramMap.get(PineLabConstants.CANCEL_URL));
			String jsonResponse = objectMapper.writeValueAsString(response.getBody());
			etpJsonMap = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});

			LOG.info("Response from cancel api " + etpJsonMap);
			if (etpJsonMap != null) {
				String requestId = etpJsonMap.get("success").toString();
				if (requestId != null && requestId.equals("true")) {
					paymentRequestDTO.setRcvStatus(MainetConstants.PAYU_STATUS.CANCEL);
				} else {
					LOG.info(etpJsonMap.get("errorMessage"));
				}
			}
			paymentRequestDTO.setPgName(pgBank.getPgName());
			paymentRequestDTO.setPayModeorType(MainetConstants.PAYMENT_TYPE.PAY_BY_POS);
			paymentRequestDTO.setHash(jsonResponse);
			updateInOnlinePaymentTable(paymentRequestDTO);

			return etpJsonMap;
		} catch (Exception e) {
			LOG.error("Failed to cancel transaction for txnId=" + paymentRequestDTO.getTxnid(), e);
			throw new FrameworkException("Failed to cancel transaction", e);
		}
	}
	 

	private String getClientIdFromEmployee(Long empId) {
		Employee employee = employeeDAO.getEmployeeById(empId, UserSession.getCurrent().getOrganisation(), MainetConstants.IsDeleted.ZERO);
		if (employee != null) {
			LOG.info("Fetched POS ClientId for employee ID: " + empId + " -> " + employee.getEmppayrollnumber());
			return employee.getEmppayrollnumber();
		}
		return null;
	}

	
	private Map<String, String> convertParamListToMap(List<PGBankParameter> pgBankParam) {
		Map<String, String> paramMap = new HashMap<>();
		if (pgBankParam != null) {
			for (PGBankParameter param : pgBankParam) {
				paramMap.put(param.getParName(), param.getParValue());
			}
		}
		LOG.info("Loaded RazorPay parameters: " + paramMap);
		return paramMap;
	}

	
	private void setParamsFromBankDetails(Map<String, String> paramMap, PineLabRequestDto dto) {
		dto.setUsername(paramMap.get(PineLabConstants.USERNAME));
		dto.setAppKey(paramMap.get(PineLabConstants.APP_KEY));
		dto.setAccountLabel(paramMap.get(PineLabConstants.ACCOUNT_LABEL));
		dto.setExternalRefNumber3(paramMap.get(PineLabConstants.FUND));
		dto.setMode(paramMap.get(PineLabConstants.MODE));
	}

	
	@Transactional
	public void updateInOnlinePaymentTable(PaymentRequestDTO paymentRequestDTO) {
		paymentService.updateOnlinePosTransactionMas(paymentRequestDTO);
	}

}
