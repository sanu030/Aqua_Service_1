/**
 * 
 */
package com.abm.mainet.common.integration.payment.rest.ui.controller;

import java.math.BigDecimal;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.Assert;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.exception.InvalidRequestException;
import com.abm.mainet.common.integration.dto.BillFetchRequest;
import com.abm.mainet.common.integration.dto.BillFetchRequestDTO;
import com.abm.mainet.common.integration.dto.BillFetchResponse;
import com.abm.mainet.common.integration.dto.BillPaymentRequest;
import com.abm.mainet.common.integration.dto.BillPaymentResponse;
import com.abm.mainet.common.integration.dto.CommonAppRequestDTO;
import com.abm.mainet.common.integration.dto.CustomerParams;
import com.abm.mainet.common.integration.dto.PaymentDetailSearchDTO;
import com.abm.mainet.common.integration.dto.PaymentDetailsDTO;
import com.abm.mainet.common.integration.dto.PaymentDetailsResponseDTO;
import com.abm.mainet.common.integration.dto.PaymentPostingDto;
import com.abm.mainet.common.integration.dto.ResponseMessageDto;
import com.abm.mainet.common.integration.dto.Tag;
import com.abm.mainet.common.integration.dto.TxnStatusRequest;
import com.abm.mainet.common.integration.dto.TxnStatusResponse;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.integration.payment.service.CreditNotePaymentService;
import com.abm.mainet.common.integration.payment.service.PaymentService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.EncryptionAndDecryption;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Splitter;

/**
 * @author sarojkumar.yadav
 *
 */
@Primary @RestController
@RequestMapping("/commonPaymentController")
public class CommonPaymentController {

    private static final Logger logger = Logger.getLogger(CommonPaymentController.class);
    
    private static ObjectMapper mapper = new ObjectMapper();

    @Autowired
    private PaymentService paymentService;
    @Resource
    private ServiceMasterService serviceMasterService;
    
    @Autowired
    private IEmployeeService employeeService;
    
    @Autowired
    private CreditNotePaymentService creditNotePaymentService;

    @RequestMapping(value = "/getPgList", method = RequestMethod.POST)
    @ResponseBody
    ResponseEntity<?> getPaymentGatewayList(@RequestBody @Valid final CommonAppRequestDTO requestDTO,
            final HttpServletRequest request, final HttpServletResponse response, final BindingResult bindingResult) {
        logger.info("Inter the getPaymentGatewayList  Method in commonPaymentController");
        logger.info("CommonAppRequestDTO " + requestDTO.toString());
        ResponseEntity<?> responseEntity = null;
        if (!bindingResult.hasErrors()) {
            final Map<Long, String> objectlist = paymentService.getAllPgBank(requestDTO.getOrgId());
            try {
                if (objectlist != null) {
                    responseEntity = ResponseEntity.status(HttpStatus.OK).body(objectlist);
                } else {
                    responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("Error while fetching bank list");
                    logger.error("Error while fetching bank list: " + responseEntity.getBody());
                }
            } catch (Exception exp) {
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
                logger.error("Error while fetching bank list: " + responseEntity.getBody());
            }
        } else {
            logger.error("Error during binding  getPaymentGatewayList in :" + bindingResult.getAllErrors());
            throw new InvalidRequestException("Invalid Request", bindingResult);
        }
        return responseEntity;
    }

    @RequestMapping(value = "/savePaymentRequest", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    ResponseEntity<?> savePaymentRequest(@RequestBody final PaymentRequestDTO paymentRequestDTO,
            final HttpServletRequest request, final HttpServletResponse response, final BindingResult bindingResult) {
        logger.info("Inter the savePaymentRequest  Method in commonPaymentController");
        logger.info("PaymentRequestDTO " + paymentRequestDTO.toString());
        ResponseEntity<?> responseEntity = null;
        if (!bindingResult.hasErrors()) {
            try {
           
                if(paymentRequestDTO.getServiceId()!=null&&paymentRequestDTO.getServiceId()!=0l) {
                final ServiceMaster service = serviceMasterService.getServiceMaster(paymentRequestDTO.getServiceId(),
                        paymentRequestDTO.getOrgId());
               
                if (service != null) {
                    paymentRequestDTO.setUdf1(service.getSmServiceId().toString());
                    paymentRequestDTO.setServiceId(service.getSmServiceId());
                    paymentRequestDTO.setServiceName(service.getSmServiceName());
                }
                }
                if(request!=null && request.getRequestURL()!=null)
                paymentRequestDTO.setControlUrl(request.getRequestURL().toString());
                paymentService.proceesTransactionOnApplication(request, paymentRequestDTO);
                if (paymentRequestDTO.getDueAmt() != null) {
                    paymentRequestDTO.setValidateAmount(paymentRequestDTO.getDueAmt());
                } else {
                    paymentRequestDTO.setValidateAmount(BigDecimal.ZERO);
                }
                responseEntity = ResponseEntity.status(HttpStatus.OK).body(paymentRequestDTO);
            } catch (Exception exp) {

                logger.error("Exeception Occur in saveOnlineTransactionMaster ", exp);
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
            }
        } else {
            logger.error("Error during binding in savePaymentDTORequest() of OnlinePaymentRequest in :"
                    + bindingResult.getAllErrors());
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new InvalidRequestException("Invalid Request", bindingResult));
        }
        return responseEntity;
    }

    @RequestMapping(value = "/proceesTransactionBeforePayment", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    ResponseEntity<?> proceesTransactionBeforePayment(@RequestBody final PaymentRequestDTO paymentRequestDTO,
            final HttpServletRequest request, final HttpServletResponse response, final BindingResult bindingResult) {
        logger.info("Inter the proceesTransactionBeforePayment  Method in commonPaymentController");
        logger.info("PaymentRequestDTO " + paymentRequestDTO.toString());
        ResponseEntity<?> responseEntity = null;
        Assert.notNull(paymentRequestDTO, "Connot be null");
        if (!bindingResult.hasErrors()) {
            try {
                final String amount = EncryptionAndDecryption.encryptUsingGCMPadding(paymentRequestDTO.getDueAmt().toString());
                paymentRequestDTO.setFinalAmount(amount);
                //Adding Employee id Configure for the Bank in Employee Table
                final Map<Long, String> bankMap= paymentRequestDTO.getOnlineBankList();
                String bankName = "";
                for (Long bankId : bankMap.keySet()) {               	
                	if (bankId == paymentRequestDTO.getBankId()) {                		
                		bankName = bankMap.get(bankId);
                		bankName = bankName.replaceAll(" ", ""); // Bank LoginName is same as Bank Name without space           		
                	}
                }
                Organisation org = new Organisation();
                org.setOrgid(paymentRequestDTO.getOrgId());
                Employee emp = employeeService.getEmployeeByLoginName(bankName, org, MainetConstants.IsDeleted.ZERO);
                if (emp != null && emp.getEmpId() != null) 
       		 	paymentRequestDTO.setEmpId(emp.getEmpId());
                
                paymentService.proceesTransactionBeforePayment(request, paymentRequestDTO);
                responseEntity = ResponseEntity.status(HttpStatus.OK).body(paymentRequestDTO);
            } catch (Exception exp) {
                logger.error("Exeception Occur in proceesTransactionBeforePayment ", exp);
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
            }
        } else {
            logger.error("Error during binding in proceesTransactionBeforePayment() of OnlinePaymentRequest in :"
                    + bindingResult.getAllErrors());
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new InvalidRequestException("Invalid Request", bindingResult));
        }
        return responseEntity;
    }

    @RequestMapping(value = "/cancelTransactionBeforePayment", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    ResponseEntity<?> cancelTransactionBeforePayment(@RequestBody final PaymentRequestDTO paymentRequestDTO,
            final HttpServletRequest request, final HttpServletResponse response, final BindingResult bindingResult) {
        logger.info("Inter the cancelTransactionBeforePayment  Method in commonPaymentController");
        logger.info("PaymentRequestDTO " + paymentRequestDTO.toString());
        ResponseEntity<?> responseEntity = null;
        Assert.notNull(paymentRequestDTO, "Connot be null");
        if (!bindingResult.hasErrors()) {
            try {
                final String amount = EncryptionAndDecryption.encryptUsingGCMPadding(paymentRequestDTO.getDueAmt().toString());
                paymentRequestDTO.setFinalAmount(amount);
                paymentService.cancelTransactionBeforePayment(request, paymentRequestDTO);
                responseEntity = ResponseEntity.status(HttpStatus.OK).body(paymentRequestDTO);
            } catch (Exception exp) {
                logger.error("Exeception Occur in cancelTransactionBeforePayment ", exp);
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
            }
        } else {
            logger.error("Error during binding in cancelTransactionBeforePayment() of OnlinePaymentRequest in :"
                    + bindingResult.getAllErrors());
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new InvalidRequestException("Invalid Request", bindingResult));
        }
        return responseEntity;
    }

    @RequestMapping(value = "/genrateResponse/{gatewayFlag}/{sessionAmount}/{orgId}/{langId}", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    ResponseEntity<?> genrateResponse(@RequestBody final Map<String, String> responseMap,
            @PathVariable("gatewayFlag") String gatewayFlag, @PathVariable("sessionAmount") String sessionAmount,
            @PathVariable("orgId") Long orgId, @PathVariable("langId") Integer langId, final HttpServletRequest request,
            final HttpServletResponse response, final BindingResult bindingResult) {
        logger.info("Inter the genrateResponse  Method in commonPaymentController");
        logger.info("responseMap " + responseMap.toString());
        ResponseEntity<?> responseEntity = null;
        if (!bindingResult.hasErrors()) {
            try {
                Map<String, String> map = paymentService.genrateResponse(responseMap, gatewayFlag, sessionAmount, orgId,
                        langId);
                responseEntity = ResponseEntity.status(HttpStatus.OK).body(map);
            } catch (Exception exp) {
                logger.error("Exeception Occur in genrateResponse ", exp);
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
            }
        } else {
            logger.error("Error during binding in genrateResponse() of OnlinePaymentRequest in :"
                    + bindingResult.getAllErrors());
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new InvalidRequestException("Invalid Request", bindingResult));
        }
        return responseEntity;
    }

    @RequestMapping(value = "/proceesTransactionAfterPayment", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    ResponseEntity<?> proceesTransactionAfterPayment(@RequestBody final Map<String, String> responseMap,
            final HttpServletRequest request, final HttpServletResponse response, final BindingResult bindingResult) {
        logger.info("Inter the proceesTransactionAfterPayment  Method in commonPaymentController");
        logger.info("responseMap " + responseMap.toString());
        ResponseEntity<?> responseEntity = null;
        if (!bindingResult.hasErrors()) {
            try {
                PaymentTransactionMas transactionMas = paymentService.proceesTransactionAfterPayment(responseMap);
                responseEntity = ResponseEntity.status(HttpStatus.OK).body(transactionMas);
            } catch (Exception exp) {
                logger.error("Exeception Occur in proceesTransactionAfterPayment ", exp);
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
            }
        } else {
            logger.error("Error during binding in proceesTransactionAfterPayment() of OnlinePaymentRequest in :"
                    + bindingResult.getAllErrors());
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new InvalidRequestException("Invalid Request", bindingResult));
        }
        return responseEntity;
    }
    
    @RequestMapping(value = "/finalPaymentPosting", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    ResponseEntity<?> finalPaymentPosting(@RequestBody final Map<String, String> bankFinalMap, final HttpServletRequest request, final HttpServletResponse response) {
    	logger.info("Enters in the finalPaymentPosting Method in commonPaymentController post response by New Return URL");
    	ResponseEntity<?> responseEntity = null;
    	Map<String, String> responseMap = bankFinalMap;
    	String gatewayFlag = "";
    	CommonChallanDTO requestDTO;
    	String sessionAmount = MainetConstants.MENU._0; //Session Amount will verify from database
    	Long orgId = 1L;
    	Integer langId = 1;
    	
    	try {
    		if (responseMap != null && responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.ENCRYPTED_RESPONSE)
    				|| responseMap != null && responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.SBI_RES_MSG) 
    				|| responseMap != null && responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC).equals("Easebuzz")) {

    			logger.error("Encrypted Response from Bank: " + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ENCRYPTED_RESPONSE) +
    					responseMap.get(MainetConstants.REQUIRED_PG_PARAM.SBI_RES_MSG) + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BOM_RES_MSG));
    			
    			responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SESSION_AMT, sessionAmount);

    			gatewayFlag = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BANK_GATEWAY_FLAG);
    			responseMap = paymentService.genrateResponse(responseMap, gatewayFlag, sessionAmount, orgId, langId);

    			if (MainetConstants.PAYU_STATUS.FAIL.equals(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))
    					|| MainetConstants.PAYU_STATUS.ABORTED.equals(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))) {
    				logger.error("Error in Bank Response :" + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));
    				
    				String invalidReqFlag = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.INVALID_REQ_FLAG);
    				if (invalidReqFlag != null && invalidReqFlag.equals("Y")) {
        				responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseMap);
        				return responseEntity;
    				}
    				paymentService.proceesTransactionAfterPayment(responseMap);
    				responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseMap);
    				return responseEntity;
    			} else {
    				requestDTO = paymentService.prepareOfflineRequest(responseMap);
    				requestDTO = paymentService.insertIntoReceiptMaster(requestDTO);
    				   				
    				if ((responseMap.get(MainetConstants.BankParam.EMAIL) == null) && (requestDTO.getEmailId() != null)) {
    					responseMap.put(MainetConstants.BankParam.EMAIL, requestDTO.getEmailId());
    				}
    				if ((responseMap.get(MainetConstants.BankParam.PHONE) == null) && (requestDTO.getMobileNumber() != null)) {
    					responseMap.put(MainetConstants.BankParam.PHONE, requestDTO.getMobileNumber());
    				}
    				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, requestDTO.getOrgId().toString());
    				
    				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.RECEIPT_NO, requestDTO.getRmRcptno());
    				 if(!requestDTO.getRecptIdAndNum().isEmpty()) {
    				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.RecptIdAndNum, requestDTO.getRecptIdAndNum().entrySet().iterator().next().getKey());
    				 }else if(!requestDTO.getRecptId().isEmpty()){
    				 responseMap.put(MainetConstants.REQUIRED_PG_PARAM.RecptIdAndNum, StringUtils.join(requestDTO.getRecptId(),MainetConstants.operator.COMA));
    				 }
    				 responseMap.put(MainetConstants.REQUIRED_PG_PARAM.RECEIPT_TYPE, requestDTO.getApplicationType());
    				 if (MainetConstants.PG_SHORTNAME.CREDIT_NOTE.equals(gatewayFlag)) {
    				     creditNotePaymentService.creditNotePostingToSAP(responseMap);
    				 }
    				if(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT)!=null) {// in case of multiple receipts only last receipt amount show in requestDTO.getAmountToPay(), so override with actual amnt
                                    requestDTO.setAmountToPay(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT));
                                    }    				
    				paymentService.proceesTransactionAfterPayment(responseMap);
    				if (MainetConstants.PAYU_STATUS.SUCCESS.equals(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))) {
                                    requestDTO = paymentService.sendSMSAndEmail(requestDTO, requestDTO.getServiceName()); 
                                }
    				responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseMap);
    			}
    		} else {
    			logger.error("====Encyption Request message can not be null====");
    			responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);
    		}
    	} catch (Exception ex) {
    		logger.error("Exception in finalPaymentPosting", ex);
    		responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    	}
    	return responseEntity;
    }

    //ENH 102063 BBPS implementation for Aqua
    @RequestMapping(value = "v1/PaymentPostingStatus", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	ResponseEntity<?> paymentPostingStatus(@RequestParam("requestTransactionNo") String requestTransactionNo,
			final HttpServletRequest request, final HttpServletResponse response) {
		logger.info("Enter the paymentPostingStatus  Method in commonPaymentController");
		ResponseEntity<?> responseEntity = null;
		Map<String, String> responseMap=new HashMap<>();
		try {
			responseMap=paymentService.getPaymentPostingStatus(requestTransactionNo);
			responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseMap);
			
		} catch (Exception exp) {
			logger.error("Exeception Occur in paymentPostingStatus ", exp);
			responseMap.put(MainetConstants.ResponseCode, MainetConstants.FlagF);
			responseMap.put(MainetConstants.ResponseMessage, MainetConstants.COMMON_STATUS.FAILURE);
			responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
			responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
			responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);
		}
		return responseEntity;
	}
    
    //ENH 102063 BBPS implementation for Aqua
    @RequestMapping(value = "v2/fetchPaymentDetails", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
	@ResponseBody
	ResponseEntity<?> fetchPaymentDetails(@RequestBody Map<String, String> requestMap, final HttpServletRequest request,
			final HttpServletResponse response) {
		logger.info("Enter the fetchPaymentDetails  Method in commonPaymentController");
		ResponseEntity<?> responseEntity = null;
		PaymentDetailSearchDTO paySearchDeatilDto = new PaymentDetailSearchDTO();
		PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
		try {
			String map = mapper.writeValueAsString(requestMap);
			paySearchDeatilDto = mapper.readValue(map, PaymentDetailSearchDTO.class);

			//Hard Coded mandatory values as User input configuration available at the biller side
			paySearchDeatilDto.setOrgCode("MCGM");
			paySearchDeatilDto.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
			if ((StringUtils.isNotEmpty(paySearchDeatilDto.getApplNo())
					|| StringUtils.isNotEmpty(paySearchDeatilDto.getLegacyApplNo()))
					&& (StringUtils.isNotEmpty(paySearchDeatilDto.getOrgCode())
							&& StringUtils.isNotEmpty(paySearchDeatilDto.getDeptCode()))) {
				
				Organisation orgn = paymentService.getOgrnByOrgCode(paySearchDeatilDto.getOrgCode());
				if (orgn != null && (paySearchDeatilDto.getDeptCode().equals(MainetConstants.DEPT_SHORT_NAME.PROPERTY)
								|| paySearchDeatilDto.getDeptCode().equals(MainetConstants.DEPT_SHORT_NAME.WATER))) {
					
					responseEntity=paymentService.getDetails(paySearchDeatilDto);
				} else {
					logger.info("Invalid Organisation Code or Department Code");
					payResponseDto.setResponseCode(MainetConstants.FlagF);
					payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
					payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_109);
					payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_109_MSG);
					responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(payResponseDto);
				}

			} else {
				logger.info("Mandtory parameters are missing");
				payResponseDto.setResponseCode(MainetConstants.FlagF);
				payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
				payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104);
				payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104_MSG);
				responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(payResponseDto);
			}

		} catch (Exception e) {
			logger.info("Technical Error while processing request");
			payResponseDto.setResponseCode(MainetConstants.FlagF);
			payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
			payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
			payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
			responseEntity = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(payResponseDto);
		}
		/*if (payResponseDto.getResponseCode().equals(MainetConstants.FlagS)) {
			responseEntity = ResponseEntity.status(HttpStatus.OK).body(payResponseDto);
		}*/
		return responseEntity;
    }
    
    //ENH 102063 BBPS implementation for Aqua
    @RequestMapping(value = "v2/PaymentPosting", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	ResponseEntity<?> paymentPostingNew(@RequestBody Map<String, String> requestMap,HttpServletRequest request, HttpServletResponse response) {
		logger.info("Enter the paymentPosting  Method in commonPaymentController");
		Map<String, String> responseMap = new HashMap<>();
		ResponseEntity<?> responseEntity = null;
		ResponseMessageDto messageDto = new ResponseMessageDto();
		PaymentPostingDto payDto= new PaymentPostingDto();
		messageDto.setResponseCode(MainetConstants.FlagF);
		messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
		String encryDecryptKey=null;
		String flag = MainetConstants.BLANK;
		String decrypted = MainetConstants.BLANK;
		Map<String,Object> authMap = paymentService.checkAuthorization(request);
		boolean auth = (boolean) authMap.get(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS);
		if(auth == true) {
			try {
				encryDecryptKey = paymentService.getEncryptDecryptKey((String) authMap.get(MainetConstants.PAYMENT_POSTING_API.PG_NAME), 
						(String) authMap.get(MainetConstants.PAYMENT_POSTING_API.ORG_CODE));
				decrypted = EncryptionAndDecryption.decrypt(requestMap.get(MainetConstants.PAYMENT_POSTING_API.REQUEST_BODY),
						encryDecryptKey);
			} catch (Exception exp) {
				logger.error("Exeception Occur in decrypting request ", exp);

				messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_107);
				messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_107_MSG);
				messageDto.setResponseTransactionNo(-1);
				flag = MainetConstants.FlagN;
			}
			
			if(StringUtils.isNotEmpty(decrypted) && flag.equals(MainetConstants.BLANK) ) {
			try {
			    payDto = mapper.readValue(decrypted, PaymentPostingDto.class);
			} catch (Exception exp) {
				logger.error("Exeception Occur in converting request body to DTO ", exp);
				messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_101);
				messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_101_MSG);
				messageDto.setResponseTransactionNo(-1);
				flag = MainetConstants.FlagN;
			}
			 
			if(flag.equals(MainetConstants.BLANK)) {
			try {
			messageDto = paymentService.checkValidationForPaymentPostingV2(payDto,messageDto);
			if(StringUtils.isEmpty(messageDto.getErrorCode())) {
			messageDto = paymentService.paymentPostingDataUpdate(request,payDto,
					  (String) authMap.get(MainetConstants.PAYMENT_POSTING_API.PG_NAME));
			}else {
				logger.info("Exeception Occur in paymentPosting ");
				messageDto.setResponseCode(MainetConstants.FlagF);
				messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
				messageDto.setResponseTransactionNo(-1);
				flag = MainetConstants.FlagN;
			}
		
		} catch (Exception exp) {
			logger.error("Exeception Occur in paymentPosting ", exp);
			messageDto.setResponseCode(MainetConstants.FlagF);
			messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
			messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_108);
			messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_108_MSG);
			messageDto.setResponseTransactionNo(-1);
			flag = MainetConstants.FlagN;
		}
			}
			}
		}else {
			logger.info("Unauthorized userId and password");
			messageDto.setResponseCode(MainetConstants.FlagF);
			messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
			messageDto.setErrorCode((String) authMap.get(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE));
			messageDto.setErrorDesc((String) authMap.get(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC));
			messageDto.setResponseTransactionNo(-1);
			flag = MainetConstants.FlagN;
		}
		try {
			String map = mapper.writeValueAsString(messageDto);
			logger.info("Final Response before encryption: "+map);
				if(StringUtils.isNotEmpty(encryDecryptKey)) {
				String encrypt = EncryptionAndDecryption.encrypt(map,encryDecryptKey);
				responseMap.put(MainetConstants.PAYMENT_POSTING_API.RESPONSE_BODY, encrypt);
				}
				if (messageDto.getResponseCode().equals(MainetConstants.FlagS)) {
					responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseMap);
				} else if(auth==false){
					String encrypt = EncryptionAndDecryption.encrypt(map,MainetConstants.PAYMENT_POSTING_API.DEFAULT_KEY);
					responseMap.put(MainetConstants.PAYMENT_POSTING_API.RESPONSE_BODY, encrypt);
					responseEntity = ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(responseMap);
				}else{
					responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);
				}			
		} catch (Exception exp) {
			logger.error("Exeception Occur in paymentPosting ", exp);
			messageDto.setResponseCode(MainetConstants.FlagF);
			messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
			messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
			messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
			messageDto.setResponseTransactionNo(-1);
			responseEntity = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseMap);

		 }
		
		return responseEntity;
	}
    
    //Enhancement #139544 State bank of India powered Pine Labs Android POS Proposition implementation for Aqua
    @RequestMapping(value = "/fetchBillInfo", method = { RequestMethod.POST,RequestMethod.GET}, produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE}, consumes =  {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
	@ResponseBody
	ResponseEntity<?> fetchBillInfo(@RequestBody String requestData, HttpServletRequest request, HttpServletResponse response) {
    	logger.info("Enter the fetchBillInfo  Method in commonPaymentController");
		ResponseEntity<?> responseEntity = null;
		String encryDecryptKey=null;
		Map<String, Object> responsemap=new HashMap<String, Object>();
		PaymentDetailSearchDTO paySearchDeatilDto = new PaymentDetailSearchDTO();
		PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
		try {
		        requestData = URLDecoder.decode(requestData, "UTF-8");
			//Hard Coded mandatory values as User input configuration available at the biller side
		        Map<String, String> requestMap = Splitter.on(MainetConstants.operator.AMPERSAND).withKeyValueSeparator(MainetConstants.operator.ASSIGN).split(requestData);
			paySearchDeatilDto.setOrgCode(MainetConstants.PG_REQUEST_PROPERTY.MCGM);
			encryDecryptKey = paymentService.getEncryptDecryptKey(MainetConstants.PAYMENT_POSTING_API.POS_PINE_LAB, paySearchDeatilDto.getOrgCode());
			
			for(Entry<String, String> pair1 :  requestMap.entrySet()) {
				if(pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.CCNNO))
				paySearchDeatilDto.setApplNo(pair1.getValue());
			}
			String encryptedKey=EncryptionAndDecryption.encryptPOSKey(requestData, encryDecryptKey);
			logger.info("Pos System Generated Hash :" + encryptedKey);
			Map<String,Object> authMap = paymentService.getHeaderData(request);
			logger.info("Pos Received Hash :" + authMap.get(MainetConstants.BankParam.HASH));
			logger.info("Pos Request Body :" + requestMap.toString() + "Header is :" + authMap.toString());
			if(authMap.get(MainetConstants.BankParam.HASH).equals(encryptedKey)) {
			paySearchDeatilDto.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
			if ((StringUtils.isNotEmpty(paySearchDeatilDto.getApplNo())
					|| StringUtils.isNotEmpty(paySearchDeatilDto.getLegacyApplNo()))
					&& (StringUtils.isNotEmpty(paySearchDeatilDto.getOrgCode())
							&& StringUtils.isNotEmpty(paySearchDeatilDto.getDeptCode()))) {
				
				Organisation orgn = paymentService.getOgrnByOrgCode(paySearchDeatilDto.getOrgCode());
				if (orgn != null && ( paySearchDeatilDto.getDeptCode().equals(MainetConstants.DEPT_SHORT_NAME.WATER))) {
				    String representativeName=MainetConstants.BLANK;
				    if(authMap.get(MainetConstants.INDIA_BANK_PINELAB.X_REQ_POS_ID)!=null) {
					Employee emp = employeeService.getEmployeeByPayrollNumber(authMap.get(MainetConstants.INDIA_BANK_PINELAB.X_REQ_POS_ID).toString());
					if(emp!=null)
					    representativeName= emp.getEmploginname();
				    }
					responsemap=paymentService.getBillDetails(paySearchDeatilDto,orgn,representativeName);
					
					responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
				} else {
					logger.info("Invalid Organisation Code or Department Code");
					payResponseDto.setResponseCode(MainetConstants.FlagF);
					payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
					payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_109);
					payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_109_MSG);
					responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ONE);
		                        responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON,MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_109_MSG);		            
					responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
				}

			} else {
				logger.info("Mandtory parameters are missing");
				payResponseDto.setResponseCode(MainetConstants.FlagF);
				payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
				payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104);
				payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104_MSG);
				responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ONE);
	                        responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON,MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104_MSG);
				responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
			}

			}else {
				logger.info("given key is wrong");
				payResponseDto.setResponseCode(MainetConstants.FlagF);
				payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
				payResponseDto.setErrorCode(MainetConstants.INDIA_BANK_PINELAB.ERROR_CODE_123);
				payResponseDto.setErrorDesc(MainetConstants.INDIA_BANK_PINELAB.ERROR_CODE_123_MSG);
				responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ONE);
	                        responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON,MainetConstants.INDIA_BANK_PINELAB.ERROR_CODE_123_MSG);
				responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
			}
		} catch (Exception e) {
			logger.info("Technical Error while processing request");
			payResponseDto.setResponseCode(MainetConstants.FlagF);
			payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
			payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
			payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
			responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ONE);
                        responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON,MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
			responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
		}	
		
		return responseEntity;   	
    	
    }
    
    //Enhancement #139544 State bank of India powered Pine Labs Android POS Proposition implementation for Aqua
    @SuppressWarnings("unchecked")
    @RequestMapping(value = "/updatePaymentInfo", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
    ResponseEntity<?> updatePaymentInfo(@RequestBody Map<String, String> requestMap, HttpServletRequest request,
            HttpServletResponse response) {
        logger.info("Enter the fetchBillInfo  Method in commonPaymentController");
        PaymentDetailsDTO dto = new PaymentDetailsDTO();
        Map<String, Object> responsemap = new HashMap<String, Object>();
        ResponseEntity<?> responseEntity = null;
        PaymentPostingDto payDto = new PaymentPostingDto();
        ResponseMessageDto messageDto = new ResponseMessageDto();
        try {
            String secrettKey = paymentService.getEncryptDecryptKey(MainetConstants.PAYMENT_POSTING_API.POS_PINE_LAB,
                    MainetConstants.PG_REQUEST_PROPERTY.MCGM);

            String encryptedKey = EncryptionAndDecryption.encryptPOSKey(new ObjectMapper().writeValueAsString(requestMap), secrettKey);
            logger.info("Pos System Generated Hash :" + encryptedKey);
            Map<String, Object> authMap = paymentService.getHeaderData(request);
            logger.info("Pos Received Hash :" + authMap.get(MainetConstants.BankParam.HASH));
            logger.info("Pos Request Body :" + requestMap.toString() + "Header is :" + authMap.toString());
            if (authMap.get(MainetConstants.BankParam.HASH).equals(encryptedKey)) {

                String map = mapper.writeValueAsString(requestMap);
                dto = mapper.readValue(map, PaymentDetailsDTO.class);
                logger.info("Enter the fetchBillInfo  Method in commonPaymentController  and request is copy to dto");
                BeanUtils.copyProperties(dto, payDto);
                payDto.setPayeeMobileNo(dto.getPayeeMobileNo());
                payDto.setPaymentAmount(dto.getTransactionAmount());
                payDto.setPaymentDateAndTime(dto.getTransactionTime());
                payDto.setRequestTransactionNo(dto.getPlTransactionId());
                payDto.setModeOfPay(dto.getPaymentMode());
                payDto.setIpMac(authMap.get(MainetConstants.INDIA_BANK_PINELAB.X_REQ_POS_ID).toString());
                payDto.setDept(MainetConstants.DEPT_SHORT_NAME.WATER);
                payDto.setOrgCode(MainetConstants.PG_REQUEST_PROPERTY.MCGM);
                payDto.setApplNo(dto.getBillIdentifier());
                Map<String, String> AdditionalInfoMap = (Map<String, String>) dto.getAdditionalInfoMap();
                Map<String, String> cashMode = (Map<String, String>) dto.getCashModeInfo();
                Map<String, String> cardMode = (Map<String, String>) dto.getCardModeInfo();
                Map<String, String> qrBasedMode = (Map<String, String>) dto.getQrBasedModeInfo();
                Map<String, String> walletinfoMode = (Map<String, String>) dto.getWalletModeInfo();
                if (cardMode!=null && !cardMode.isEmpty()) {
                    for (Map.Entry<String, String> pair1 : ((Map<String, String>) cardMode).entrySet()) {
                        if (pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.CARDAMOUNT)) {
                            String BillAmountstr = String.valueOf(pair1.getValue());
                            Double BillAmount = Double.valueOf(BillAmountstr) / 100;
                            payDto.setPaymentAmount(String.valueOf(BillAmount));
                        }
                        if (pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.CARD_T_ID)) {
                            payDto.setBankRefNum(pair1.getValue());
                        }
                        if (pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.CARD_HOLDR_NAME)) {
                            payDto.setPayeeName(pair1.getValue());
                        }
                        if (pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.CARD_MASKED_NUMBER)) {
                            payDto.setPayeeEmail(pair1.getValue());
                        }
                    }
                }
                if(AdditionalInfoMap!=null && !AdditionalInfoMap.isEmpty()) {
                for (Map.Entry<String, String> pair1 : ((Map<String, String>) AdditionalInfoMap).entrySet()) {
                    if (pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.PAYEENAME)) {
                        payDto.setPayeeName(pair1.getValue());
                    }
                    if (pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.PAYEEEMAIL)) {
                        payDto.setPayeeEmail(pair1.getValue());
                    }
                    if (pair1.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.BANKREFNUM)) {
                        payDto.setBankRefNum(pair1.getValue());
                    }

                }
                }
                if(cashMode!=null && !cashMode.isEmpty()) {
                for (Map.Entry<String, String> payMode : ((Map<String, String>) cashMode).entrySet()) {
                    if (payMode.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.CASHAMOUNT)) {
                        String BillAmountstr = String.valueOf(payMode.getValue());
                        Double BillAmount = Double.valueOf(BillAmountstr) / 100;
                        payDto.setPaymentAmount(String.valueOf(BillAmount));
                    }
                }
                
                payDto.setPayeeName("POS_CASH");
                payDto.setBankRefNum(dto.getPlTransactionId());
                }
                if (qrBasedMode != null && !qrBasedMode.isEmpty()) {
                    for (Map.Entry<String, String> payMode : ((Map<String, String>) qrBasedMode).entrySet()) {
                        if (payMode.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.QRAMOUNT)) {
                            String BillAmountstr = String.valueOf(payMode.getValue());
                            Double BillAmount = Double.valueOf(BillAmountstr) / 100;
                            payDto.setPaymentAmount(String.valueOf(BillAmount));
                        }
                        if (payMode.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.QR_TRANS_ID)) {
                            payDto.setBankRefNum(payMode.getValue());
                        }
                    }
                    payDto.setPayeeName("POS_QR_CODE");                    
                }
                if (walletinfoMode != null && !walletinfoMode.isEmpty()) {
                    for (Map.Entry<String, String> payMode : ((Map<String, String>) walletinfoMode).entrySet()) {
                        if (payMode.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.WALLETAMOUNT)) {
                            String BillAmountstr = String.valueOf(payMode.getValue());
                            Double BillAmount = Double.valueOf(BillAmountstr) / 100;
                            payDto.setPaymentAmount(String.valueOf(BillAmount));
                        }
                        if (payMode.getKey().equals(MainetConstants.INDIA_BANK_PINELAB.WALLET_TXN_ID)) {
                            payDto.setBankRefNum(payMode.getValue());
                        }
                    }
                    payDto.setPayeeName("POS_WALLET"); 
                }
          
                
                payDto.setOrgCode(MainetConstants.PG_REQUEST_PROPERTY.MCGM);
                String paymentStatus = "S";
                Map<String, String> statusMap = paymentService.CheckRequestTransactionNo(payDto.getRequestTransactionNo());
                for (Map.Entry<String, String> statuschek : statusMap.entrySet()) {
                    if (statuschek.getKey().equals(MainetConstants.ResponseCode)) {
                        paymentStatus = statuschek.getValue();
                    }
                }
                if (paymentStatus.equals("S")) {
                    messageDto = paymentService.paymentPostingDataUpdateIndiaBank(request, payDto,
                            (String) authMap.get(MainetConstants.PAYMENT_POSTING_API.PG_NAME),
                            MainetConstants.PAYMENT_POSTING_API.POS_PINE_LAB);
                    try {
                        String map1 = mapper.writeValueAsString(messageDto);
                        logger.info("Final Response before encryption: " + map1);
                        responsemap.put("response", map1);                        
                        if (messageDto.getResponseCode().equals(MainetConstants.FlagS)) {
                            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS,MainetConstants.CommonConstants.ZERO);
                            responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
                        } else {
                            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS, MainetConstants.CommonConstants.ONE);
                            responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
                        }
                    } catch (Exception exp) {
                        logger.error("Exeception Occur in paymentPosting ", exp);
                        messageDto.setResponseCode(MainetConstants.FlagF);
                        messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
                        messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
                        messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
                        messageDto.setResponseTransactionNo(-1);
                        responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS, MainetConstants.CommonConstants.ONE);
                        responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
                        responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);

                    }
                } else {
                    responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS, MainetConstants.CommonConstants.ONE);
                    responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_122_MSG);
                    responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
                }
            } else {
                responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS, MainetConstants.CommonConstants.ONE);
                responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON, MainetConstants.INDIA_BANK_PINELAB.ERROR_CODE_123_MSG);
                responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
            }
        } catch (Exception e) {
            logger.info("Technical Error while processing request" + e);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.STATUS, MainetConstants.CommonConstants.ONE);
            responsemap.put(MainetConstants.INDIA_BANK_PINELAB.REASON, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
            responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
        }
        return responseEntity;

    }
    
    @RequestMapping(value = "/fetchBillDetail", method = RequestMethod.POST, produces = {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE}, consumes = {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
   	@ResponseBody
       ResponseEntity<?> fetchBillDetail(@RequestBody BillFetchRequest breq ,HttpServletRequest request,
   	//ResponseEntity<?> fetchBillDetail(@RequestBody Map<String,String> requestMap ,HttpServletRequest request,
               HttpServletResponse response) {
    	   logger.info("Enter in fetchBillDetail method : "+breq.toString());
    	   BillFetchRequestDTO billRequestDto= new BillFetchRequestDTO();
    	   PaymentPostingDto payDto = new PaymentPostingDto();
    	   PaymentDetailSearchDTO paySearchDto=new PaymentDetailSearchDTO();
    	   BillFetchResponse billFetchresponse=new BillFetchResponse();
    	   PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
    	   ResponseEntity<?> responseEntity = null;
    	   Map<String,Object> map=new HashMap<>();
    	   Map<String, Object> responsemap=new HashMap<String, Object>();
    	   /*Map<String,Object> authMap = paymentService.checkAuthorization(request);
   		  boolean auth = (boolean) authMap.get(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS);*/
			 try {
				  //String map = mapper.writeValueAsString(breq);
				  
				  
				  if(breq.getCustomer()!=null) {
				      payDto.setPayeeMobileNo(breq.getCustomer().getMobile());
				      if(breq.getCustomer().getTag()!=null) {
				          payDto.setPayeeEmail(breq.getCustomer().getTag().getValue());
				      }				
				  }
				 
				  if(breq.getBilldetails()!=null && breq.getBilldetails().getCustomerParam()!=null && breq.getBilldetails().getCustomerParam().get(0).getTag()!=null)
				 payDto.setPayeeName(breq.getBilldetails().getCustomerParam().get(0).getTag().get(0).getValue());
				 // billRequestDto = mapper.readValue(map, BillFetchRequestDTO.class);
				 if(breq.getBilldetails().getBiller() != null && !(breq.getBilldetails().getBiller().getId().equals("")))
				 paySearchDto.setApplNo(breq.getBilldetails().getBiller().getId());
				 paySearchDto.setOrgCode(MainetConstants.PG_REQUEST_PROPERTY.MCGM);
				 paySearchDto.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
					if ((StringUtils.isNotEmpty(paySearchDto.getApplNo())
							&& (StringUtils.isNotEmpty(paySearchDto.getOrgCode())
									&& StringUtils.isNotEmpty(paySearchDto.getDeptCode())))) {
						
						Organisation orgn = paymentService.getOgrnByOrgCode(paySearchDto.getOrgCode());
						if (orgn != null && paySearchDto.getDeptCode().equals(MainetConstants.DEPT_SHORT_NAME.WATER)) {
							
							responseEntity=paymentService.getDetails(paySearchDto);
						}
						 if(breq.getHead()!=null) {
			                                 payDto.setBankRefNum(breq.getHead().getRefId());
					billFetchresponse.getHead().setOrigInst(breq.getHead().getOrigInst());
					billFetchresponse.getHead().setTs(breq.getHead().getTs());
					billFetchresponse.getHead().setRefId(breq.getHead().getRefId());
					}
					billFetchresponse.getReason().setApprovalRefNum(payResponseDto.getApplNo());
					billFetchresponse.getTxn().setMsgId((breq.getTxn().getMsgId()));
					
					if(responseEntity.getStatusCode().value()==200) {
					/*billFetchresponse.getHead().setOrigInst(breq.getHead().getOrigInst());
					billFetchresponse.getHead().setTs(breq.getHead().getTs());
					billFetchresponse.getHead().setRefId(breq.getHead().getRefId());
					billFetchresponse.getReason().setApprovalRefNum(payResponseDto.getApplNo());*/
					billFetchresponse.getReason().setResponseCode("000");
					billFetchresponse.getReason().setResponseReason("Succcesful");
					/*billFetchresponse.getTxn().setMsgId((breq.getTxn().getMsgId()));*/
					
					payResponseDto=(PaymentDetailsResponseDTO) responseEntity.getBody();
					billFetchresponse.getBillerResponse().setCustomerName(payResponseDto.getPayeeName());
					billFetchresponse.getBillerResponse().setAmount(payResponseDto.getPaymentAmount());
					billFetchresponse.getBillerResponse().setBillDate(payResponseDto.getBillDate());
					billFetchresponse.getBillerResponse().setBillNumber(payResponseDto.getBillNumber());
					billFetchresponse.getBillerResponse().setDueDate(payResponseDto.getDueDate());
					billFetchresponse.getBillerResponse().setBillPeriod(payResponseDto.getBillPeriod());
					/*Tag tag=new Tag();
					tag.setName("RefFld1");
					tag.setValue("");
					billFetchresponse.getBilldetails().getCustomerParam().get(0).getTag().add(tag);*/
					
				  responseEntity = ResponseEntity.status(HttpStatus.OK).body(billFetchresponse);
					}else {
						/*billFetchresponse.getHead().setOrigInst(breq.getHead().getOrigInst());
						billFetchresponse.getHead().setTs(breq.getHead().getTs());
						billFetchresponse.getHead().setRefId(breq.getHead().getRefId());
						billFetchresponse.getReason().setApprovalRefNum(payResponseDto.getApplNo());*/
						billFetchresponse.getReason().setResponseCode("200");
						billFetchresponse.getReason().setResponseReason("Failure");
						/*billFetchresponse.getTxn().setMsgId((breq.getTxn().getMsgId()));*/
						responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(billFetchresponse);
					}
					}else {
						logger.info("Mandtory parameters are missing");
						billFetchresponse.getHead().setOrigInst(breq.getHead().getOrigInst());
						billFetchresponse.getHead().setTs(breq.getHead().getTs());
						billFetchresponse.getHead().setRefId(breq.getHead().getRefId());
						billFetchresponse.getReason().setApprovalRefNum(payResponseDto.getApplNo());
						billFetchresponse.getTxn().setMsgId((breq.getTxn().getMsgId()));
						billFetchresponse.getReason().setResponseCode("200");
						billFetchresponse.getReason().setResponseReason(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_104_MSG);
						
						responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(billFetchresponse);
					}
			} catch (Exception e) {
				
				e.printStackTrace();
				logger.info("Technical Error while processing request");
				payResponseDto.setResponseCode(MainetConstants.FlagF);
				payResponseDto.setResponseMessage(MainetConstants.COMMON_STATUS.FAILURE);
				payResponseDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
				payResponseDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
				responseEntity = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(billFetchresponse);
			}
    	  
				return responseEntity;
    	
    }
    
    
    @RequestMapping(value = "PaymentPosting", method = RequestMethod.POST, produces = {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE}, consumes = {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
	@ResponseBody
	ResponseEntity<?> BillpaymentPostingNew(@RequestBody BillPaymentRequest bpayreq,HttpServletRequest request, HttpServletResponse response) {
		logger.info("Enter the BillpaymentPostingNew  Method in commonPaymentController "+bpayreq);
		Map<String, String> responseMap = new HashMap<>();
		ResponseEntity<?> responseEntity = null;
		ResponseMessageDto messageDto = new ResponseMessageDto();
		PaymentPostingDto payDto= new PaymentPostingDto();
		messageDto.setResponseCode(MainetConstants.FlagF);
		messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
		String encryDecryptKey=null;
		String flag = MainetConstants.BLANK;
		String decrypted = MainetConstants.BLANK;
		//Map<String,Object> authMap = paymentService.checkAuthorization(request);
		//boolean auth = (boolean) authMap.get(MainetConstants.PAYMENT_POSTING_API.AUTH_STATUS);
		BillPaymentResponse billPayResponse=new BillPaymentResponse();
		
			try {
				payDto.setApplNo(bpayreq.getBilldetails().getBiller().getId());
				payDto.setModeOfPay(bpayreq.getPaymentMethod().getPaymentMode());
				payDto.setPayeeEmail(bpayreq.getCustomer().getTag().getValue());
				payDto.setPayeeMobileNo(bpayreq.getCustomer().getMobile());
				payDto.setOrgCode(MainetConstants.PG_REQUEST_PROPERTY.MCGM);
				payDto.setDept(MainetConstants.DEPT_SHORT_NAME.WATER);
				payDto.setIpMac(bpayreq.getAgent().getDevice().get(0).getTag().get(2).getValue());
				payDto.setPayeeName(bpayreq.getBillerResponse().getCustomerName());
				payDto.setPaymentAmount(bpayreq.getBillerResponse().getAmount());
				payDto.setRequestTransactionNo(bpayreq.getTxn().getTxnReferenceId());
				payDto.setPaymentDateAndTime(bpayreq.getTxn().getTs());
				payDto.setBankRefNum("");
				Long count = paymentService.getCountByTransactionId(payDto.getRequestTransactionNo(), payDto.getOrgCode());
				if (count > 0) {
					messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_102);
					messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_102_MSG);
				}
			//messageDto = paymentService.checkValidationForPaymentPostingV2(payDto,messageDto);
			if(StringUtils.isEmpty(messageDto.getErrorCode())) {
			messageDto = paymentService.paymentPostingDataUpdateIndiaBank(request,payDto,
					  "BBPS Indian Bank","BBPS Indian Bank");
			billPayResponse.getHead().setRefId(bpayreq.getHead().getRefId());
			billPayResponse.getHead().setOrigInst(bpayreq.getHead().getOrigInst());
			billPayResponse.getHead().setTs(bpayreq.getHead().getTs());
			billPayResponse.getHead().setVer(bpayreq.getHead().getVer());
			billPayResponse.getReason().setApprovalRefNum(payDto.getApplNo());
			Tag tag=new Tag();
			List<Tag> taglist=new ArrayList<Tag>();
			tag.setName("Transaction Number");
			CustomerParams customerParam=new CustomerParams();
			tag.setValue(String.valueOf(messageDto.getResponseTransactionNo()));
			taglist.add(tag);
			customerParam.setTag(taglist);
			billPayResponse.getBilldetails().getCustomerParam().add(customerParam);
			billPayResponse.getTxn().setTxnReferenceId(bpayreq.getTxn().getTxnReferenceId());
			billPayResponse.getTxn().setTs(bpayreq.getTxn().getTs());
			billPayResponse.getTxn().setType(bpayreq.getTxn().getType());
			billPayResponse.getTxn().setMsgId(bpayreq.getTxn().getMsgId());
			if(messageDto.getResponseCode().equals(MainetConstants.FlagS)) {
			
			billPayResponse.getReason().setResponseCode("000");
			billPayResponse.getReason().setResponseReason("Succcesful");
			
			responseEntity = ResponseEntity.status(HttpStatus.OK).body(billPayResponse);
			}else {
				billPayResponse.getReason().setResponseCode("200");
				billPayResponse.getReason().setResponseReason("Failure");
				billPayResponse.getReason().setComplianceReason(messageDto.getErrorDesc());
				responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(billPayResponse);
			}
			}else {
				logger.info("Exeception Occur in paymentPosting ");
				messageDto.setResponseCode(MainetConstants.FlagF);
				messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
				messageDto.setResponseTransactionNo(-1);
				billPayResponse.getReason().setResponseCode("200");
				billPayResponse.getReason().setResponseReason("Failure");
				billPayResponse.getReason().setComplianceReason(messageDto.getErrorDesc());
				responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(billPayResponse);
				flag = MainetConstants.FlagN;
			}
		
		} catch (Exception exp) {
			logger.error("Exeception Occur in paymentPosting ", exp);
			messageDto.setResponseCode(MainetConstants.FlagF);
			messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
			messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_108);
			messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_108_MSG);
			messageDto.setResponseTransactionNo(-1);
			flag = MainetConstants.FlagN;
			
			billPayResponse.getReason().setResponseCode("200");
			billPayResponse.getReason().setResponseReason("Failure");
			billPayResponse.getReason().setComplianceReason(messageDto.getErrorDesc());
			responseEntity = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(billPayResponse);
		}
			
			
		
		try {
					
		} catch (Exception exp) {
			logger.error("Exeception Occur in paymentPosting ", exp);
			messageDto.setResponseCode(MainetConstants.FlagF);
			messageDto.setResponseMessage(MainetConstants.PAYMENT_STATUS.FAILURE);
			messageDto.setErrorCode(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
			messageDto.setErrorDesc(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
			messageDto.setResponseTransactionNo(-1);
			billPayResponse.getReason().setResponseCode("200");
			billPayResponse.getReason().setResponseReason("Failure");
			billPayResponse.getReason().setComplianceReason(messageDto.getErrorDesc());
			
			responseEntity = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(billPayResponse);

		 }
		
		return responseEntity;
	}
   
    @RequestMapping(value = "checkPaymentPostingStatus", method = RequestMethod.POST, produces = {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE}, consumes = {MediaType.APPLICATION_XML_VALUE,MediaType.APPLICATION_JSON_VALUE})
	@ResponseBody
	ResponseEntity<?> CheckpaymentPostingStatus(@RequestBody TxnStatusRequest requestTransaction,
			final HttpServletRequest request, final HttpServletResponse response) {
		logger.info("Enter the checkPaymentPostingStatus  Method in commonPaymentController");
		ResponseEntity<?> responseEntity = null;
		PaymentTransactionMas paymentTransactionMas=new PaymentTransactionMas();
		String requestTransactionNo=null;
		TxnStatusResponse txnResponse=new TxnStatusResponse();
		PaymentDetailSearchDTO paySearchDto=new PaymentDetailSearchDTO();
		PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
		try {
			 paymentTransactionMas=paymentService.getCheckPaymentPostingStatus(requestTransaction.getTxnStatusReq().getTxnReferenceId());
			 String ccn=paymentService.getCCNumber(Long.valueOf(paymentTransactionMas.getReferenceId()));
			
			 
			 paySearchDto.setApplNo(ccn);
			 paySearchDto.setOrgCode(MainetConstants.PG_REQUEST_PROPERTY.MCGM);
			 paySearchDto.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
			 Organisation orgn = paymentService.getOgrnByOrgCode(paySearchDto.getOrgCode());
			 responseEntity=paymentService.getDetails(paySearchDto);
			 txnResponse.getHead().setRefId(requestTransaction.getHead().getRefId());
			 txnResponse.getHead().setOrigInst(requestTransaction.getHead().getOrigInst());
			 txnResponse.getHead().setTs(requestTransaction.getHead().getTs());
			 txnResponse.getHead().setVer(requestTransaction.getHead().getVer());
			 if(MainetConstants.PAYMENT_STATUS.SUCCESS.equals(paymentTransactionMas.getRecvStatus())) {
			         txnResponse.getReason().setApprovalRefNum(String.valueOf(paymentTransactionMas.getTranCmId()));
			         txnResponse.getReason().setResponseCode("000");
	                         txnResponse.getReason().setResponseReason("Succcesful");
			 }else {
			         txnResponse.getReason().setApprovalRefNum(String.valueOf(paymentTransactionMas.getTranCmId()));
			         txnResponse.getReason().setResponseReason("Failure");
			         txnResponse.getReason().setResponseCode("200");
			 }			 
			 txnResponse.getTxn().setMsgId((requestTransaction.getTxnStatusReq().getMsgId()));
			 txnResponse.getTxn().setTxnReferenceId((requestTransaction.getTxnStatusReq().getTxnReferenceId()));
			 txnResponse.getTxn().setTs((requestTransaction.getTxn().getTs()));
			 txnResponse.getTxn().setXchangeId((requestTransaction.getTxn().getXchangeId()));
			 txnResponse.getBillerResponse().setCustomerName(paymentTransactionMas.getSendFirstname());
			 txnResponse.getBillerResponse().setAmount(paymentTransactionMas.getSendAmount().toString());
			 if(responseEntity.getStatusCode().value()==200) {
			
					payResponseDto=(PaymentDetailsResponseDTO) responseEntity.getBody();
					txnResponse.getBillerResponse().setCustomerName(payResponseDto.getPayeeName());
					txnResponse.getBillerResponse().setAmount(payResponseDto.getPaymentAmount());
					txnResponse.getBillerResponse().setBillDate(payResponseDto.getBillDate());
					txnResponse.getBillerResponse().setBillNumber(payResponseDto.getBillNumber());
					txnResponse.getBillerResponse().setDueDate(payResponseDto.getDueDate());
					txnResponse.getBillerResponse().setBillPeriod(payResponseDto.getBillPeriod());
			 }
			 
			 responseEntity = ResponseEntity.status(HttpStatus.OK).body(txnResponse);
			 
			
		} catch (Exception exp) {
			logger.error("Exeception Occur in checkPaymentPostingStatus ", exp);
			/*responseMap.put(MainetConstants.ResponseCode, MainetConstants.FlagF);
			responseMap.put(MainetConstants.ResponseMessage, MainetConstants.COMMON_STATUS.FAILURE);
			responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_CODE, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103);
			responseMap.put(MainetConstants.PAYMENT_POSTING_API.ERROR_DESC, MainetConstants.PAYMENT_POSTING_API.ERROR_CODE_103_MSG);
			
			responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);*/
		}
		return responseEntity;
	}
    
    @RequestMapping(value = "/generateOtpForCreditNote", method = RequestMethod.POST)
    @ResponseBody
    ResponseEntity<?> generateOtpForCreditNote(@RequestBody final Map<String, String> responseMap,
            final HttpServletRequest request, final HttpServletResponse response, final BindingResult bindingResult) {

        logger.info("Enter in the generateOtpForCreditNote  Method in commonPaymentController");
        logger.info("responseMap " + responseMap.toString());
        ResponseEntity<?> responseEntity = null;
        if (!bindingResult.hasErrors()) {
            try {
                if (responseMap != null && responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.VENDOR_MOBNO)
                        && responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.VENDOR_EMAILID)
                        && responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID)) {
                    creditNotePaymentService.generateOtpForCreditNote(responseMap);
                    responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseMap);
                } else {
                    responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);
                }
            } catch (Exception exp) {
                logger.error("Exeception Occur in generateOtpForCreditNote ", exp);
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
            }
        } else {
            logger.error("Error during binding in generateOtpForCreditNote() of OnlinePaymentRequest in :"
                    + bindingResult.getAllErrors());
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new InvalidRequestException("Invalid Request", bindingResult));
        }
        return responseEntity;

    }

    @RequestMapping(value = "/authenticateOTP", method = RequestMethod.POST)
    @ResponseBody
    ResponseEntity<?> authenticateOtp(@RequestBody final Map<String, String> responseMap, final HttpServletRequest request,
            final HttpServletResponse response) {
        logger.info("Enter in the generateOtpForCreditNote  Method in commonPaymentController");
        logger.info("responseMap " + responseMap.toString());
        ResponseEntity<?> responseEntity = null;

        try {
            if (responseMap != null && responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID)) {
                creditNotePaymentService.authenticateOtpOfCreditNote(responseMap);
                responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseMap);
            } else {
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMap);
            }
        } catch (Exception exp) {
            logger.error("Exeception Occur in autheticate Otp ", exp);
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exp.getMessage());
        }

        return responseEntity;

    }
    
    
    @RequestMapping(value = "/easeBuzz/webHook/updateStatus",  method = { RequestMethod.POST,RequestMethod.GET}, produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE}, consumes =  {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    @ResponseBody
    ResponseEntity<?> easeBuzzWebHookUpdateStatus(@RequestBody String requestData, final HttpServletRequest request,
            final HttpServletResponse response) {
        logger.info("Enter in the easeBuzzWebHookUpdateStatus  Method in commonPaymentController");
        ResponseEntity<?> responseEntity = null;
        Map<String, String> responsemap = new HashMap<String, String>();
        PaymentDetailSearchDTO paySearchDeatilDto = new PaymentDetailSearchDTO();
        PaymentDetailsResponseDTO payResponseDto = new PaymentDetailsResponseDTO();
        try {
            requestData = URLDecoder.decode(requestData, "UTF-8");
            // Hard Coded mandatory values as User input configuration available at the biller side
            Map<String, String> requestMap = new HashMap<>(Splitter.on(MainetConstants.operator.AMPERSAND)
                    .withKeyValueSeparator(MainetConstants.operator.ASSIGN).split(requestData));
            responsemap = requestMap;

            paySearchDeatilDto.setOrgCode(MainetConstants.PG_REQUEST_PROPERTY.MCGM);
            paySearchDeatilDto.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
            if (StringUtils.isNotEmpty(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID))
                    && (StringUtils.isNotEmpty(paySearchDeatilDto.getOrgCode())
                            && StringUtils.isNotEmpty(paySearchDeatilDto.getDeptCode()))) {

                Organisation orgn = paymentService.getOgrnByOrgCode(paySearchDeatilDto.getOrgCode());
                if (orgn != null && (paySearchDeatilDto.getDeptCode().equals(MainetConstants.DEPT_SHORT_NAME.WATER))) {

                    PaymentTransactionMas paymentTransMas = paymentService
                            .getPaymentMasterByTxnId(Long.valueOf(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID)));
                    
                    requestMap.put(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC,MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA);
                    if (paymentTransMas != null) {
                        if (!paymentTransMas.getRecvStatus().equals(MainetConstants.PAYU_STATUS.SUCCESS) && requestMap.get(MainetConstants.BankParam.AMT).equals(paymentTransMas.getSendAmount().toString())) {
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, paymentTransMas.getOrgId().toString());
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.LANG, paymentTransMas.getLangId().toString());
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.REFERENCE_ID, paymentTransMas.getReferenceId());
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.ORDER_ID, String.valueOf(paymentTransMas.getTranCmId()));
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.LG_IP_MAC, paymentTransMas.getLgIpMac());
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC, paymentTransMas.getPgSource());
                            
                            CommonChallanDTO requestDTO = paymentService.prepareOfflineRequest(requestMap);
                            requestDTO = paymentService.insertIntoReceiptMaster(requestDTO);
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, requestDTO.getOrgId().toString());
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.RECEIPT_NO, requestDTO.getRmRcptno());
                            if (!requestDTO.getRecptIdAndNum().isEmpty()) {
                                requestMap.put(MainetConstants.REQUIRED_PG_PARAM.RecptIdAndNum,
                                        requestDTO.getRecptIdAndNum().entrySet().iterator().next().getKey());
                            } else if (!requestDTO.getRecptId().isEmpty()) {
                                requestMap.put(MainetConstants.REQUIRED_PG_PARAM.RecptIdAndNum,
                                        StringUtils.join(requestDTO.getRecptId(), MainetConstants.operator.COMA));
                            }
                            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.RECEIPT_TYPE, requestDTO.getApplicationType());

                            if (requestMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT) != null) {
                                requestDTO.setAmountToPay(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT));
                            }
                            paymentService.proceesTransactionAfterPayment(requestMap);
                            if (MainetConstants.PAYU_STATUS.SUCCESS
                                    .equals(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))) {
                                requestDTO = paymentService.sendSMSAndEmail(requestDTO, requestDTO.getServiceName());
                            }
                            responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);

                        } else {

                        }

                    }
                    responseEntity = ResponseEntity.status(HttpStatus.OK).body(responsemap);
                }
            }else {
                responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No Transaction Found!");
            }
        } catch (Exception e) {
            logger.info("Exeception Occur in easeBuzzWebHookUpdateStatus", e);
            payResponseDto.setResponseCode(MainetConstants.FlagF);
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        logger.info("Enter of easeBuzzWebHookUpdateStatus  Method in commonPaymentController");
        return responseEntity;

    }
    

}