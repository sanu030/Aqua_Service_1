package com.abm.mainet.water.service;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.integration.dto.TbBillDet;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.payment.dao.PaymentDAO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.common.integration.payment.entity.PGBankParameter;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.master.dto.SchemeMasterDto;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.ISchemeMastercommonService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.TbWtBillDetEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.PaymentGateWayReconcillationCsvDTO;
import com.ibm.icu.text.SimpleDateFormat;

@Primary
@Service
public class PaymentGateWayReconcillationServiceImpl implements PaymentGateWayReconcillationService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaymentGateWayReconcillationServiceImpl.class);
	@Autowired
	NewWaterRepository newWaterRepository;

	@Autowired
	private BillMasterService billGenerationService;

	@Autowired
	private IReceivableDemandEntryService iReceivableDemandEntryService;

	@Autowired
	private ISchemeMastercommonService iSchemeMastercommonService;
	
	@Autowired
    private PaymentDAO paymentDao;

	@Transactional
	@Override
	public List<LookUp> getPgbankDetails() {
		// TODO Auto-generated method stub
		List<Object[]> pgBankDetail = newWaterRepository.getPgbankDetails();
		List<LookUp> pgBankDetailList = new ArrayList<>(0);
		if (pgBankDetail != null && !pgBankDetail.isEmpty()) {
			pgBankDetail.forEach(bank -> {
				LookUp lookUp = new LookUp();
				lookUp.setLookUpId(Long.valueOf(bank[0].toString()));
				lookUp.setLookUpCode(bank[1].toString());
				pgBankDetailList.add(lookUp);
			});
		}
		return pgBankDetailList;
	}

	@Transactional
	@Override
	public PaymentRequestDTO getOnlineTransactionDet(PaymentRequestDTO paymentRequestDTO) {
		// TODO Auto-generated method stub
		PaymentRequestDTO requestDto = new PaymentRequestDTO();
		PaymentTransactionMas paymentTrans = newWaterRepository.getOnlineTransactionDet(paymentRequestDTO.getTxnid());
		if (paymentTrans != null) {
			requestDto.setApplicationId(paymentTrans.getReferenceId());
			requestDto.setPg(paymentTrans.getPgType());
			requestDto.setServiceId(paymentTrans.getSmServiceId());
			requestDto.setValidateAmount(paymentTrans.getSendAmount());
			requestDto.setTxnDate(paymentTrans.getReferenceDate());
			requestDto.setRcvStatus(paymentTrans.getRecvStatus());
			requestDto.setTxnid(paymentTrans.getTranCmId());
			requestDto.setMobNo(paymentTrans.getSendPhone());
			
			if(paymentTrans.getBillIds()!=null) {
			    requestDto.setRegularBillIds(paymentTrans.getBillIds());
			}
			return requestDto;
		} else {
			return null;
		}

	}


	@Transactional
	@Override
	public PaymentRequestDTO getOnlineTransactionDetCSV(PaymentGateWayReconcillationCsvDTO paymentGateWayReconcillationCsvDTO) {
		// TODO Auto-generated method stub
	
		PaymentRequestDTO requestDto = new PaymentRequestDTO();
		PaymentTransactionMas paymentTrans = newWaterRepository.getOnlineTransactionDet(Long.valueOf(paymentGateWayReconcillationCsvDTO.getPrnNo()));
		if (paymentTrans != null) {
			requestDto.setApplicationId(paymentTrans.getReferenceId());
			requestDto.setPg(paymentTrans.getPgType());
			requestDto.setServiceId(paymentTrans.getSmServiceId());
			requestDto.setValidateAmount(paymentTrans.getSendAmount());
			requestDto.setTxnDate(paymentTrans.getReferenceDate());
			requestDto.setRcvStatus(paymentTrans.getRecvStatus());
			requestDto.setTxnid(paymentTrans.getTranCmId());
			if(paymentTrans.getBillIds()!=null) {
			    requestDto.setRegularBillIds(paymentTrans.getBillIds());
			}
			return requestDto;
		} else {
			return null;
		}

	}
	@Transactional
	@Override
	public TbCfcApplicationMstEntity getApplicantDetailsByAppID(String AppId) {

		return newWaterRepository.getApplicantDetailsByAppID(AppId);
	}

	@Transactional
	@Override

	public void updateTransactionData(String status, String BankRefNum, Long txnId,String pgSource,String description) {
		newWaterRepository.updateTransactionData(status, BankRefNum, txnId,pgSource,description);
	}
	
	

	
	@Transactional
	@Override

	public void updateTransactionDataManual(String status, String BankRefNum, Long txnId,String pgSource) {
		newWaterRepository.updateTransactionDataManual(status, BankRefNum, txnId,pgSource);
	}
	
	@Transactional
	@Override
	public TbWtCsmrInfoEntity fetchConnectionByCsIdn(Long csIdn, Long orgid) {
		return newWaterRepository.fetchConnectionByCsIdn(csIdn, orgid);
	}

	@Transactional
	@Override
	public void fetchingBillList(TbWtCsmrInfoEntity ccnData, CommonChallanDTO offline, PaymentRequestDTO paymentDTO) {

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
		Date abhayYojnaStartDate = null;
		Date abhayYojnaEndDate = null;
		List<TbBillMas> billMasList = new ArrayList<>();
		TbBillMas bill = new TbBillMas();
		double abhayYojnaPaidAmt = 0d;
		double abhayYojnaExemtedAmt = 0d;
		offline.setBillMasList(new ArrayList<>());
		List<TbBillMas> billList = billGenerationService.getBillMasterListByCsidn(ccnData.getCsCcn(),ccnData.getOrgId());
		SchemeMasterDto schemeMasterDto = iSchemeMastercommonService.getSchemeActiveByASchemeCodeAndCurrentDate(
				new Date(), MainetConstants.CommonSchemeMaster.ABHAY_YOJNA, ccnData.getOrgId());

		if (billList == null || billList.isEmpty()) {
			TbBillMas bills = new TbBillMas();
			if (ccnData.getCsName() != null && !ccnData.getCsName().isEmpty()) {
				bills.setCsName(ccnData.getCsName());
			}
			if (ccnData.getCsIdn() != null) {
				bills.setCsIdn(ccnData.getCsIdn());
			}
			bills.setCcnNum(ccnData.getCsCcn());
			bills.setBmTotalOutstanding(0d);
			bills.setBmEntryFlag(MainetConstants.FlagY);
			offline.getBillMasList().add(bills);
		} else {
			bill = billList.get(0);
			// Check whether supplementary bill of dishonor charges is not pending
			List<String> suppBillIds = iReceivableDemandEntryService.getPendingSuppBillNoByRefNumAndRefFlag(
					bill.getCsIdn().toString(), ccnData.getOrgId(), MainetConstants.FlagD);
			offline.setBillMasList(billList);

			if (bill.getFifo() != null && bill.getFifo().equals(MainetConstants.FlagY)) {
				double sum = 0d;
				for (TbBillMas sumOfOutStanding : offline.getBillMasList()) {
					sum = sum + sumOfOutStanding.getBmTotalOutstanding();
					// by Apurva
					// in case of more then 6 bills(more then one receipt) total demand should be
					// the outstanding amount of 6 bills
					sumOfOutStanding.setTotalOutstandingCal(sumOfOutStanding.getBmTotalOutstanding());
				}
				offline.setTotalDemandAmnt(sum);
			} else {
				for (TbBillMas billMasEach : offline.getBillMasList()) {
					billMasEach.setTotalOutstandingCal(billMasEach.getBmTotalOutstanding());
				}
			}
			try {
				if (schemeMasterDto != null && schemeMasterDto.getFromDateStr() != null
						&& schemeMasterDto.getToDateStr() != null) {
					abhayYojnaStartDate = dateFormat.parse(schemeMasterDto.getFromDateStr());
					abhayYojnaEndDate = dateFormat.parse(schemeMasterDto.getToDateStr());
				}
			} catch (ParseException e) {
				LOGGER.error("Problem In Abhay Yojna Start And End Date: ", e);
			}
			// Apurva has Written this code for bill payment And Jagadeesh have copied from
			// there
			if (bill.isAbhayYojnaActive() && abhayYojnaStartDate != null && abhayYojnaEndDate != null
					&& (paymentDTO.getTxnDate().after(abhayYojnaStartDate)
							|| paymentDTO.getTxnDate().equals(abhayYojnaStartDate))
					&& (paymentDTO.getTxnDate().before(abhayYojnaEndDate))
					|| paymentDTO.getTxnDate().equals(abhayYojnaEndDate)) {

				for (TbBillMas billMasEach : offline.getBillMasList()) {
					billMasEach
							.setExemtedAmount(billMasEach.getBmTotalOutstanding() - billMasEach.getBmTotalBalAmount());
					abhayYojnaPaidAmt += billMasEach.getBmTotalBalAmount();
					abhayYojnaExemtedAmt += billMasEach.getExemtedAmount();
				}
			}
		}
		/*if (MainetConstants.FlagN.equals(bill.getFifo()) && MainetConstants.FlagY.equals(bmass.getBmEntryFlag())
				&& bmass.getBmIdno() != 0l) {*/
		
		for (TbBillMas bmass : offline.getBillMasList()) {
			if ( bmass.getBmIdno() != 0l) {
				billMasList.add(bmass);
			} else if (MainetConstants.FlagY.equals(bill.getFifo()) && bmass.getBmIdno() != 0l) {
				billMasList.add(bmass);
			}

		}
		// Apurva has Written this code for bill payment And Jagadeesh have copied from
		// there
		if (bill.isAbhayYojnaActive() && abhayYojnaStartDate != null && abhayYojnaEndDate != null
				&& (paymentDTO.getTxnDate().after(abhayYojnaStartDate)
						|| paymentDTO.getTxnDate().equals(abhayYojnaStartDate))
				&& (paymentDTO.getTxnDate().before(abhayYojnaEndDate))
				|| paymentDTO.getTxnDate().equals(abhayYojnaEndDate)) {

			if (abhayYojnaPaidAmt != 0d && abhayYojnaExemtedAmt != 0d && abhayYojnaExemtedAmt > 0d) {
				if (offline.getAmountToPay() != null && Double.valueOf(offline.getAmountToPay()) >= abhayYojnaPaidAmt) {
					double payAmount = Double.valueOf(offline.getAmountToPay()) + abhayYojnaExemtedAmt;
					offline.setAmountToPay(String.valueOf(payAmount));
					LOGGER.error("abhay yojna is active and payAmount is: " + offline.getAmountToPay());// need to //
																										// remove after
																										// // testing
					CommonChallanPayModeDTO rebateDto = new CommonChallanPayModeDTO();
					Long payModeId = CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(
							PrefixConstants.PaymentMode.REBATE, PrefixConstants.LookUpPrefix.PAY_AT_COUNTER,
							(ccnData.getOrgId()));
					rebateDto.setPayModeIn(payModeId);
					rebateDto.setAmount(abhayYojnaExemtedAmt);
					LOGGER.error("rebate amount set in mode: " + rebateDto.getAmount());// need to remove after testing
					offline.setRebateMode(rebateDto);
					billMasList.forEach(eachBillMas -> {
						eachBillMas.setBillAbhayYojna(MainetConstants.FlagY);
						eachBillMas.setBmToatlRebate(eachBillMas.getExemtedAmount());
					});
				}
			}
		}
		offline.setBillMasList(billMasList);
	}
	
	@Override
	@Transactional
	public String getBankParamNameById(Long pgId, Long orgId, String pgName) {
		
		String bankParam = "";
		List<PGBankParameter> bankParameterList = paymentDao.getMerchantMasterParamByBankId(pgId, orgId);

		if (bankParameterList != null && !bankParameterList.isEmpty()) {
			for (final PGBankParameter pgBankParamDet : bankParameterList) {

				if (pgBankParamDet.getParStatus() != null && !pgBankParamDet.getParStatus().isEmpty()
						&& pgBankParamDet.getParStatus().equals(MainetConstants.Common_Constant.ACTIVE_FLAG)) {

					if (pgBankParamDet.getParName() != null && !pgBankParamDet.getParName().isEmpty()
							&& pgBankParamDet.getParName().equals(pgName)) {

						if (pgBankParamDet.getParValue() != null && !pgBankParamDet.getParValue().isEmpty())
							bankParam = pgBankParamDet.getParValue();
					}
				}
			}
		}
		return bankParam;
	}

}
