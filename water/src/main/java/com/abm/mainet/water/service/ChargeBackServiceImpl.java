package com.abm.mainet.water.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import javax.jws.WebMethod;

import org.apache.commons.lang.StringUtils;
import org.jfree.util.Log;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.cfc.objection.service.IObjectionDetailsService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ReceivableDemandEntry;
import com.abm.mainet.common.domain.ReceivableDemandEntryDetailsHistory;
import com.abm.mainet.common.domain.ReceivableDemandEntryHistory;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptFeesDetEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptFeesDetBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.mapper.ReceivableDemandEntryMapper;
import com.abm.mainet.common.repository.ReceiptRepository;
import com.abm.mainet.common.repository.ReceivableDemandEntryRepository;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dto.ChargeBackTransactionalDTO;
import com.google.common.util.concurrent.AtomicDouble;

@Primary
@Service
public class ChargeBackServiceImpl implements ChargeBackService{
	
	@Autowired
    ReceiptRepository receiptRepository;
	
	@Autowired
	NewWaterRepository newWaterRepository;
	
	@Autowired
	BillPaymentService billPaymentService;
	
	 @Autowired
	 ReceivableDemandEntryRepository receivableDemandEntryRepository;
	 
	 @Autowired
	 private ReceivableDemandEntryMapper receivableDemandEntryMapper;
	 
	
	 
	 @Autowired
	 private IObjectionDetailsService iObjectionDetailsService;
	
	 @Autowired
	 IReceivableDemandEntryService iReceivableDemandEntryService;
	 
	 @Autowired
		private IReceiptEntryService iReceiptEntryService;
	
	
	 @Override
	    @Transactional
	    public List<TbServiceReceiptMasBean> getReceiptByDeptAndDate(ChargeBackTransactionalDTO chargeBackTransactionalDTO, Long orgId,
			Long deptId) {

		List<TbServiceReceiptMasBean> ReceiptBeanList = new ArrayList<>();

		PaymentTransactionMas paymentTrans = newWaterRepository
				.getOnlineTransactionDet(Long.parseLong(chargeBackTransactionalDTO.getTransactionNo()));
		if (paymentTrans != null) {
			chargeBackTransactionalDTO.setPgSource(paymentTrans.getPgSource());

		}
		List<TbServiceReceiptMasEntity> receiptByDeptAndDateList = receiptRepository.getReceiptByTxnidDeptAndDate(
				Long.parseLong(chargeBackTransactionalDTO.getTransactionNo()), orgId,
				chargeBackTransactionalDTO.getTransactionDate(), deptId, chargeBackTransactionalDTO.getLocId());

		if (receiptByDeptAndDateList != null && !receiptByDeptAndDateList.isEmpty()
				&& receiptByDeptAndDateList.get(0).getReceiptModeDetail() != null
				&& !receiptByDeptAndDateList.get(0).getReceiptModeDetail().isEmpty()) {

			Optional<TbSrcptModesDetEntity> receiptMode = receiptByDeptAndDateList.get(0).getReceiptModeDetail()
					.stream().filter(mode -> (MainetConstants.FlagY.equals(mode.getRdLo3()))).findFirst();
			if (receiptMode.isPresent()) {
				return null;

			}
		}

		for (TbServiceReceiptMasEntity ReceiptMasEntity : receiptByDeptAndDateList) {
			// To Avoid Compilation errors Index is used
			TbServiceReceiptMasBean ReceiptMasBean = new TbServiceReceiptMasBean();
			BeanUtils.copyProperties(ReceiptMasEntity, ReceiptMasBean);

			// Clubbing payment details Mode wise
			List<TbSrcptModesDetBean> receiptModeDetailList = new ArrayList<>();
			ReceiptMasEntity.getReceiptModeDetail().forEach(modeDet -> {
				LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
						UserSession.getCurrent().getOrganisation());

				if ((feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.ONLINE))) {

					// with one cheque no multiple entry in mode with billNo and amount as they
					// knock off
					Optional<TbSrcptModesDetBean> receiptMode = receiptModeDetailList.stream()
							.filter(mode -> (mode.getCpdFeemode().equals(modeDet.getCpdFeemode()))).findFirst();
					if (receiptMode.isPresent()) { // for already exist cheque
						receiptMode.get().getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
								modeDet.getRdAmount().doubleValue());
						receiptMode.get().getModeKeyList().add(modeDet.getRdModesid());
						Double totalAmt = modeDet.getRdAmount().doubleValue()
								+ receiptMode.get().getRdAmount().doubleValue();
						receiptMode.get().setRdAmount(new BigDecimal(totalAmt));
						receiptMode.get().setReciptId(ReceiptMasEntity.getRmRcptid());

						receiptMode.get().setRdV5(chargeBackTransactionalDTO.getReasonOfCancellation());
						receiptMode.get().setRdD3(chargeBackTransactionalDTO.getChargeBackDate());
						receiptMode.get().setRdLo3(chargeBackTransactionalDTO.getIsChargeBack());

					} else {

						TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
						BeanUtils.copyProperties(modeDet, fee);
						Map<Long, Double> billNoAndAmountMap = new HashMap<>();
						Map<String, Integer> connIdWiseReceiptNo = new HashMap<>();
						List<Long> modeKeyList = new ArrayList<>();
						billNoAndAmountMap.put(fee.getBillIdNo(), fee.getRdAmount().doubleValue());
						modeKeyList.add(modeDet.getRdModesid());
						fee.setBillNoAndAmountMap(billNoAndAmountMap);
						fee.setModeKeyList(modeKeyList);
						fee.setCsId(Long.valueOf(ReceiptMasBean.getAdditionalRefNo()));
						boolean check = StringUtils.isNumeric(ReceiptMasBean.getAdditionalRefNo());
						if (check) {
							fee.setCsId(Long.valueOf(ReceiptMasBean.getAdditionalRefNo()));
						}
						fee.setOrgid(orgId);
						fee.setDeptId(deptId);
						fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
						fee.setReciptId(ReceiptMasBean.getRmRcptid());
						fee.setConnIdWiseReceiptNo(connIdWiseReceiptNo);
						fee.setRdV5(chargeBackTransactionalDTO.getReasonOfCancellation());
						fee.setRdD3(chargeBackTransactionalDTO.getChargeBackDate());
						fee.setRdLo3(chargeBackTransactionalDTO.getIsChargeBack());

						receiptModeDetailList.add(fee);

					}

				}
			});
			AtomicDouble sum = new AtomicDouble(0);
			// abhay yojna rebate also should revert
			ReceiptMasEntity.getReceiptModeDetail().forEach(modeDet -> {
				LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
						UserSession.getCurrent().getOrganisation());

				if ((feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.REBATE))) {
					receiptModeDetailList.stream()
							.filter(mode -> (mode.getReciptId() == ReceiptMasEntity.getRmRcptid()))
							.forEach(receiptMode -> {

								Double amt = receiptMode.getBillNoAndAmountMap().get(modeDet.getBillIdNo());
								sum.getAndAdd(modeDet.getRdAmount().doubleValue());
								if (amt != null) {
									amt += modeDet.getRdAmount().doubleValue();
									receiptMode.getBillNoAndAmountMap().put(modeDet.getBillIdNo(), amt);
								} else {
									receiptMode.getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
											modeDet.getRdAmount().doubleValue());
								}
								receiptMode.getModeKeyList().add(modeDet.getRdModesid());
							});

					
				}
			});
			ReceiptMasEntity.setRebate(new BigDecimal(String.valueOf(sum.get())));

			ReceiptMasBean.setMultiReceiptModeDetail(receiptModeDetailList);

			List<TbSrcptFeesDetBean> tbSrcptFeesDetBeanList = new ArrayList<>();
			List<TbSrcptFeesDetEntity> receiptFeeDetail = ReceiptMasEntity.getReceiptFeeDetail();
			for (TbSrcptFeesDetEntity tbSrcptFeesDetEntity : receiptFeeDetail) {
				TbSrcptFeesDetBean tbSrcptFeesDetBean = new TbSrcptFeesDetBean();
				BeanUtils.copyProperties(tbSrcptFeesDetEntity, tbSrcptFeesDetBean);
				tbSrcptFeesDetBeanList.add(tbSrcptFeesDetBean);
			}
			ReceiptMasBean.setReceiptFeeDetail(tbSrcptFeesDetBeanList);
			ReceiptMasBean.setRebate(ReceiptMasEntity.getRebate());
			ReceiptMasBean.setAdditionalRefNo(ReceiptMasEntity.getAdditionalRefNo());
			ReceiptMasBean.setRmRcptid(ReceiptMasEntity.getRmRcptid());
			ReceiptMasBean.setRmRcptno(ReceiptMasEntity.getRmRcptno());
			ReceiptMasBean.setRmAmount(ReceiptMasEntity.getRmAmount().toString());
			ReceiptMasBean.setRmDatetemp(UtilityService.convertDateToDDMMYYYY(ReceiptMasEntity.getRmDate()));
			ReceiptMasBean.getTbAcFieldMaster().setFieldId(ReceiptMasEntity.getFieldId());
			ReceiptMasBean.setRmReceivedfrom(ReceiptMasEntity.getRmReceivedfrom());
			ReceiptBeanList.add(ReceiptMasBean);
		}

		return ReceiptBeanList;
	}
	 
	 @Override
		@Transactional
		@WebMethod(exclude = true)
	    public List<PaymentRequestDTO> onlineTransactionList(final List<TbServiceReceiptMasBean> receiptMasList,Organisation org,Long empId, String macAddress) {
		 PaymentRequestDTO requestDto = new PaymentRequestDTO();
		 List<PaymentRequestDTO> requestDtoList = new ArrayList<>();
		 for (TbServiceReceiptMasBean receiptmas : receiptMasList) {
			 
			 PaymentTransactionMas paymentTrans = newWaterRepository.getOnlineTransactionDet(receiptmas.getTxnId());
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
					 requestDtoList.add(requestDto);
				} else {
					return null;
				}

		 }
		 return requestDtoList;
		
	 }
	 
	
	 @Override
	 @WebMethod(exclude = true)
	 @Transactional 
	 public void updateSupplimentaryBillReversal(final List<TbServiceReceiptMasBean> receiptMasList,  Organisation orgId, final Long userId,
	            final String ipAddress) {
	        Set<Long> billIds = new HashSet<>();
	        for (TbServiceReceiptMasBean receiptmas : receiptMasList) {
	        for (TbSrcptFeesDetBean billDet : receiptmas.getReceiptFeeDetail()) {
	        	if(!org.apache.commons.lang3.StringUtils.isEmpty(billDet.getRfLo2()))
	            billIds.add(Long.valueOf(billDet.getRfLo2()));
	        }

	        for (Long billId : billIds) {
	            ReceivableDemandEntryDTO recvDemandDto = receivableDemandEntryMapper
	                    .mapEntityToDTO(receivableDemandEntryRepository.findOne(billId));
	            recvDemandDto.setBillPostingDate(null);
	            recvDemandDto.setReceiptId(null);
	            recvDemandDto.setUpdatedDate(new Date());
	            recvDemandDto.setUpdatedBy(userId);
	            recvDemandDto.setLgIpMacUpd(ipAddress);
	            iReceivableDemandEntryService.updateReceivableDemandEntry(recvDemandDto);
	        
	        }
	        }

	    }

	@Override
	public ReceivableDemandEntryDTO updateReceivableDemandEntry(ReceivableDemandEntryDTO receivableDemandEntryDto) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	@Transactional
	public void revertReceipt(List<TbServiceReceiptMasBean> receiptMasList, Long orgid, Long empId,
			String ipAddress, Long deptId, Long userId) {
		try {
		for (TbServiceReceiptMasBean receiptMas : receiptMasList) {
			receiptMas.setRecCategoryType(MainetConstants.FlagA);// Explicitly set for after 2001 bill

			billPaymentService.reverseBill(receiptMas, orgid, userId, ipAddress, MainetConstants.Common_Constant.YES);
			iReceiptEntryService.updateChargeBackDetails(receiptMas.getMultiReceiptModeDetail().get(0).getRdD3(),
					receiptMas.getMultiReceiptModeDetail().get(0).getRdV5(),
					receiptMas.getMultiReceiptModeDetail().get(0).getRdLo3(), empId, ipAddress, orgid,
					receiptMas.getMultiReceiptModeDetail().get(0).getModeKeyList());// update charge back flag and details
		}
		}catch(Exception e)
		{
			Log.error("Exception occured while reverting bill while chargeback : " , e);
			throw new FrameworkException ("Exception occured while reverting bill while chargeback : " , e);
		}
	}
	 

	
}
	 

