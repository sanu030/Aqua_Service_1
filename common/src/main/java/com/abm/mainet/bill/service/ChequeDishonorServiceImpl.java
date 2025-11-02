package com.abm.mainet.bill.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.bill.dao.ChequeDishonorDao;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbReceiptModeChequeHistory;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.repository.TbBankmasterJpaRepository;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Service
public class ChequeDishonorServiceImpl implements ChequeDishonorService {

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private ChequeDishonorDao ChequeDishonorDao;

    @Autowired
    private TbBankmasterJpaRepository tbBankmasterJpaRepository;

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.service.ChequeDishonorService#fetchChequePaymentData(java.lang.Long, long)
     */
    @Override
    @Transactional(readOnly = true)
    public List<TbSrcptModesDetBean> fetchChequePaymentData(final List<Long> chequeId,
            final long orgid, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
            final Long chequeNo, final String billType,final Long locId) {
    	Organisation org=new Organisation();
    	org.setOrgid(orgid);
        List<TbServiceReceiptMasEntity> feeMas = null;
        if (billType.equals(MainetConstants.NewWaterServiceConstants.BillType.AFTER_2001_BILL)) {// for regular bill
        	feeMas = ChequeDishonorDao.fetchChequePaymentData(chequeId, orgid, deptId, fromDate, toDate, receiptNo, chequeNo,locId);
            if ((feeMas != null) && !feeMas.isEmpty()) {
        final List<TbSrcptModesDetBean> receiptModeList = new ArrayList<>(0);
         //AtomicInteger countRec=new AtomicInteger(0);
         Queue<Long>  que= new LinkedList<>();
            for (final TbServiceReceiptMasEntity feeReceipt : feeMas) {
            	que.add(feeReceipt.getRmRcptid());
                feeReceipt.getReceiptModeDetail().forEach(modeDet -> {
                    LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
                            UserSession.getCurrent().getOrganisation());
                        if ((feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.CHEQUE)
                                && modeDet.getRdSrChkDis() == null
                            && (chequeNo == null || modeDet.getRdChequeddno().equals(chequeNo))) ) {
                        // with one cheque no multiple entry in mode with billNo and amount as they knock off
                        Optional<TbSrcptModesDetBean> receiptMode = receiptModeList.stream()
                                .filter(mode -> (mode.getRdChequeddno().equals(modeDet.getRdChequeddno())
                                        && mode.getInsMrcrCode().equals(modeDet.getInsMrcrCode())))
                                .findFirst();
                        if (receiptMode.isPresent()) { // for already exist cheque
                        	//receiptMode.get().setTotalReciptNo(countRec.intValue());
                            receiptMode.get().getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
                                    modeDet.getRdAmount().doubleValue());
                            receiptMode.get().getModeKeyList().add(modeDet.getRdModesid());
                                Double totalAmt = modeDet.getRdAmount().doubleValue()
                                        + receiptMode.get().getRdAmount().doubleValue();
                            receiptMode.get().setRdAmount(new BigDecimal(totalAmt));
                            receiptMode.get().setReciptId(feeReceipt.getRmRcptid());
                            if(!que.isEmpty()) {
                                que.remove();
                                Integer recCount =receiptMode.get().getConnIdWiseReceiptNo().get(feeReceipt.getAdditionalRefNo());
                                if(recCount==null) {
                                	receiptMode.get().getConnIdWiseReceiptNo().put(feeReceipt.getAdditionalRefNo(),1);
                                }else {
                                    receiptMode.get().getConnIdWiseReceiptNo().put(feeReceipt.getAdditionalRefNo(), recCount+1);
                                }
                            }
                            
                       } else {// for new cheque no
                            TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
                            BeanUtils.copyProperties(modeDet, fee);
                            Map<Long, Double> billNoAndAmountMap = new HashMap<>();
                            Map<String, Integer> connIdWiseReceiptNo = new HashMap<>();
                            List<Long> modeKeyList = new ArrayList<>();
                            billNoAndAmountMap.put(fee.getBillIdNo(),
                                    fee.getRdAmount().doubleValue());
                            modeKeyList.add(modeDet.getRdModesid());
                            fee.setBillNoAndAmountMap(billNoAndAmountMap);
                            fee.setModeKeyList(modeKeyList);
                            fee.setCsId(Long.valueOf(feeReceipt.getAdditionalRefNo()));
                            boolean check = StringUtils.isNumeric(feeReceipt.getAdditionalRefNo());
                            if (check) {
                                fee.setCsId(Long.valueOf(feeReceipt.getAdditionalRefNo()));
                            }
                            fee.setOrgid(orgid);
                            fee.setDeptId(deptId);
                            fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
                            fee.setReciptId(feeReceipt.getRmRcptid());
                            //fee.setTotalReciptNo(1); 
                            if(!que.isEmpty()) {
                                que.remove();
                                connIdWiseReceiptNo.put(feeReceipt.getAdditionalRefNo(),1);
                            }
                            fee.setConnIdWiseReceiptNo(connIdWiseReceiptNo);
                            receiptModeList.add(fee);
                    }
                }
                });
                //abhay yojna rebate also should revert
                feeReceipt.getReceiptModeDetail().forEach(modeDet -> {
                	   LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
                               UserSession.getCurrent().getOrganisation());
                	   
                	 if ((feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.REBATE)
                             && modeDet.getRdSrChkDis() == null)) {
                		 receiptModeList.stream().filter(mode->(mode.getReciptId()==feeReceipt.getRmRcptid())).forEach(receiptMode->{
                			 //mode.getModeKeyList().add(modeDet.getRdModesid());               			 
	                			 Double amt=receiptMode.getBillNoAndAmountMap().get(modeDet.getBillIdNo());    
	                			 if(amt!=null) {
	                			 amt+=modeDet.getRdAmount().doubleValue();                          			 
	                			 receiptMode.getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
	                					 amt);     
	                			 }else {
	                				 receiptMode.getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
	                						 modeDet.getRdAmount().doubleValue());
	                			 }
	                             receiptMode.getModeKeyList().add(modeDet.getRdModesid());
	                         /*        Double totalAmt = modeDet.getRdAmount().doubleValue()
	                                         + receiptMode.getRdAmount().doubleValue();
	                             receiptMode.setRdAmount(new BigDecimal(totalAmt)); */                           
                		 });
                	 }	                		            	
                });                       
            }
           
			receiptModeList.forEach(modeDet->{				
				getDishonorCharges(deptId, org,modeDet); //fetching charges of dishonor from BRMS  	
			});      
			            
        return receiptModeList;
            }
        } else if (billType.equals(MainetConstants.NewWaterServiceConstants.BillType.PRIOR_2001_BILL)) {
            return getPrior2001ReceiptDetails(chequeId, UserSession.getCurrent().getOrganisation(), deptId, fromDate, toDate,
                    receiptNo, chequeNo,locId);
        }
        
        
        return null;
    }

    private List<TbSrcptModesDetBean> getPrior2001ReceiptDetails(final List<Long> chequeId,
            final Organisation org, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
            final Long chequeNo, final Long locId) {
        List<TbSrcptModesDetBean> result = null;
        String serviceClassName = null;
        try {
            BillPaymentService dynamicServiceInstance = null;
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                            + MainetConstants.DEPT_SHORT_NAME.WATER,
                    new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                        BillPaymentService.class);
                result = dynamicServiceInstance.fetchChequePaymentDataForPrior(chequeId, org, deptId, fromDate, toDate, receiptNo,
                        chequeNo,locId);
            }
        } catch (Exception e) {
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:", e);
        }
        return result;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.service.ChequeDishonorService#fetchReceiptFeeDetails(java.lang.Long,
     * java.lang.Long)
     */
    @Override
    @Transactional(readOnly = true)
    public TbSrcptModesDetEntity fetchReceiptFeeDetails(final Long rdModesid,
            final Long orgid) {
        return ChequeDishonorDao.fetchReceiptFeeDetails(rdModesid, orgid);
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.service.ChequeDishonorService#updateFeeDet(com.abm.mainetservice.core.entity.
     * TbSrcptModesDetEntity)
     */
    @Override
    @Transactional
    public void updateFeeDet(final TbSrcptModesDetEntity feeDet) {
        ChequeDishonorDao.updateFeeDet(feeDet);
    }

    @Override
    @Transactional
    public void updateLoiNotPaid(final String rmLoiNo, final Long orgid) {
        ChequeDishonorDao.updateLoiNotPaid(rmLoiNo, orgid);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<Long, String> getULBDepositBanks(final long orgid, final Long statusId) {
        final List<Object[]> result = tbBankmasterJpaRepository.getActiveBankAccountList(orgid, statusId);
        final Map<Long, String> banks = new HashMap<>(0);
        if ((result != null) && !result.isEmpty()) {
            for (final Object[] array : result) {
                if ((array != null) && (array.length > 0)) {
                    banks.put(Long.valueOf(array[0].toString()), array[3].toString() + " : " +
                            array[2].toString() + " : " + array[1].toString());
                }
            }
        }
        return banks;
    }

    @Override
    public boolean revertBills(final TbSrcptModesDetBean feedetailDto, Long chequeNo, Organisation org, Long empId,
            String macAddress, Long deptId,String billType) {
        boolean result = false;
        try {
            final ApplicationSession appSession = ApplicationSession.getInstance();
            BillGenerationService dynamicServiceInstance = null;
            String serviceClassName = null;
            final String deptCode = departmentService.getDeptCode(deptId);
            serviceClassName = messageSource.getMessage(
                    appSession.getMessage("bill.lbl.Bills") + deptCode, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                    BillGenerationService.class);
            result = dynamicServiceInstance.revertBills(feedetailDto, billType, empId, macAddress, org);
        } catch (LinkageError | Exception e) {
            throw new FrameworkException("Exception in cheque dishonor revert bill for department:" + deptId,
                    e);
        }
        return result;
    }
    
    
    @Override
    public TbSrcptModesDetBean getDishonorCharges(Long deptId, Organisation org, TbSrcptModesDetBean chequeModeDto) {
    	TbSrcptModesDetBean result = null;
        try {
            final ApplicationSession appSession = ApplicationSession.getInstance();
            BillGenerationService dynamicServiceInstance = null;
            String serviceClassName = null;
            final String deptCode = departmentService.getDeptCode(deptId);
            serviceClassName = messageSource.getMessage(
                    appSession.getMessage("bill.lbl.Bills") + deptCode, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                    BillGenerationService.class);
            result = dynamicServiceInstance.getDishonorCharges(deptId,  org,  chequeModeDto);
        } catch (LinkageError | Exception e) {
            throw new FrameworkException("Exception in cheque dishonor revert bill for department:" + deptId,
                    e);
        }
        return result;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<TbSrcptModesDetBean> fetchChequePaymentDataForEdit(final List<Long> chequeId,
            final long orgid, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
            final Long chequeNo, final String billType,final Long locId) {
    	Organisation org=new Organisation();
    	org.setOrgid(orgid);
        List<TbServiceReceiptMasEntity> feeMas = null;
        if (billType.equals(MainetConstants.NewWaterServiceConstants.BillType.AFTER_2001_BILL)) {// for regular bill
        	feeMas = ChequeDishonorDao.fetchChequePaymentDataForEdit(chequeId, orgid, deptId, fromDate, toDate, receiptNo, chequeNo,locId);
            if ((feeMas != null) && !feeMas.isEmpty()) {
        final List<TbSrcptModesDetBean> receiptModeList = new ArrayList<>(0);
         //AtomicInteger countRec=new AtomicInteger(0);
         Queue<Long>  que= new LinkedList<>();
            for (final TbServiceReceiptMasEntity feeReceipt : feeMas) {
            	que.add(feeReceipt.getRmRcptid());
                feeReceipt.getReceiptModeDetail().forEach(modeDet -> {
                    LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
                            UserSession.getCurrent().getOrganisation());
                        if ((feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.CHEQUE)
                                && modeDet.getRdSrChkDis() != null
                            && (chequeNo == null || modeDet.getRdChequeddno().equals(chequeNo))) ) {
                        // with one cheque no multiple entry in mode with billNo and amount as they knock off
                        Optional<TbSrcptModesDetBean> receiptMode = receiptModeList.stream()
                                .filter(mode -> (mode.getRdChequeddno().equals(modeDet.getRdChequeddno())
                                        && mode.getInsMrcrCode().equals(modeDet.getInsMrcrCode())))
                                .findFirst();
                        if (receiptMode.isPresent()) { // for already exist cheque
                        	//receiptMode.get().setTotalReciptNo(countRec.intValue());
                            receiptMode.get().getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
                                    modeDet.getRdAmount().doubleValue());
                            receiptMode.get().getModeKeyList().add(modeDet.getRdModesid());
                                Double totalAmt = modeDet.getRdAmount().doubleValue()
                                        + receiptMode.get().getRdAmount().doubleValue();
                            receiptMode.get().setRdAmount(new BigDecimal(totalAmt));
                            receiptMode.get().setReciptId(feeReceipt.getRmRcptid());
                            if(!que.isEmpty()) {
                                que.remove();
                                Integer recCount =receiptMode.get().getConnIdWiseReceiptNo().get(feeReceipt.getAdditionalRefNo());
                                if(recCount==null) {
                                	receiptMode.get().getConnIdWiseReceiptNo().put(feeReceipt.getAdditionalRefNo(),1);
                                }else {
                                    receiptMode.get().getConnIdWiseReceiptNo().put(feeReceipt.getAdditionalRefNo(), recCount+1);
                                }
                            }
                            
                       } else {// for new cheque no
                            TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
                            BeanUtils.copyProperties(modeDet, fee);
                            Map<Long, Double> billNoAndAmountMap = new HashMap<>();
                            Map<String, Integer> connIdWiseReceiptNo = new HashMap<>();
                            List<Long> modeKeyList = new ArrayList<>();
                            billNoAndAmountMap.put(fee.getBillIdNo(),
                                    fee.getRdAmount().doubleValue());
                            modeKeyList.add(modeDet.getRdModesid());
                            fee.setBillNoAndAmountMap(billNoAndAmountMap);
                            fee.setModeKeyList(modeKeyList);
                            fee.setCsId(Long.valueOf(feeReceipt.getAdditionalRefNo()));
                            boolean check = StringUtils.isNumeric(feeReceipt.getAdditionalRefNo());
                            if (check) {
                                fee.setCsId(Long.valueOf(feeReceipt.getAdditionalRefNo()));
                            }
                            fee.setOrgid(orgid);
                            fee.setDeptId(deptId);
                            fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
                            fee.setReciptId(feeReceipt.getRmRcptid());
                            //fee.setTotalReciptNo(1); 
                            if(!que.isEmpty()) {
                                que.remove();
                                connIdWiseReceiptNo.put(feeReceipt.getAdditionalRefNo(),1);
                            }
                            fee.setConnIdWiseReceiptNo(connIdWiseReceiptNo);
                            receiptModeList.add(fee);
                    }
                }
                });
                //abhay yojna rebate also should revert
                feeReceipt.getReceiptModeDetail().forEach(modeDet -> {
                	   LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
                               UserSession.getCurrent().getOrganisation());
                	   
                	 if ((feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.REBATE)
                             && modeDet.getRdSrChkDis() != null)) {
                		 receiptModeList.stream().filter(mode->(mode.getReciptId()==feeReceipt.getRmRcptid())).forEach(receiptMode->{
                			 //mode.getModeKeyList().add(modeDet.getRdModesid());               			 
	                			 Double amt=receiptMode.getBillNoAndAmountMap().get(modeDet.getBillIdNo());    
	                			 if(amt!=null) {
	                			 amt+=modeDet.getRdAmount().doubleValue();                          			 
	                			 receiptMode.getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
	                					 amt);     
	                			 }else {
	                				 receiptMode.getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
	                						 modeDet.getRdAmount().doubleValue());
	                			 }
	                             receiptMode.getModeKeyList().add(modeDet.getRdModesid());
	                         /*        Double totalAmt = modeDet.getRdAmount().doubleValue()
	                                         + receiptMode.getRdAmount().doubleValue();
	                             receiptMode.setRdAmount(new BigDecimal(totalAmt)); */                           
                		 });
                	 }	                		            	
                });                       
            }
           
			receiptModeList.forEach(modeDet->{				
				getDishonorCharges(deptId, org,modeDet); //fetching charges of dishonor from BRMS  	
			});      
			            
        return receiptModeList;
            }
        } else if (billType.equals(MainetConstants.NewWaterServiceConstants.BillType.PRIOR_2001_BILL)) {
            return getPrior2001ReceiptDetailsForEdit(chequeId, UserSession.getCurrent().getOrganisation(), deptId, fromDate, toDate,
                    receiptNo, chequeNo,locId);
        }
        
        
        return null;
    }
    
    private List<TbSrcptModesDetBean> getPrior2001ReceiptDetailsForEdit(final List<Long> chequeId,
            final Organisation org, final Long deptId, final Date fromDate, final Date toDate, final String receiptNo,
            final Long chequeNo, final Long locId) {
        List<TbSrcptModesDetBean> result = null;
        String serviceClassName = null;
        try {
            BillPaymentService dynamicServiceInstance = null;
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                            + MainetConstants.DEPT_SHORT_NAME.WATER,
                    new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                        BillPaymentService.class);
                result = dynamicServiceInstance.fetchChequePaymentDataForPriorForEdit(chequeId, org, deptId, fromDate, toDate, receiptNo,
                        chequeNo,locId);
            }
        } catch (Exception e) {
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:", e);
        }
        return result;
    }
    
    @Override
    @Transactional(readOnly = true)
     public TbSrcptModesDetBean getPrior2001OldReceiptModeDetailsForEdit(final Long rdModesid,final Long orgid) {
            TbSrcptModesDetBean result = null;
        String serviceClassName = null;
        try {
            BillPaymentService dynamicServiceInstance = null;
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                            + MainetConstants.DEPT_SHORT_NAME.WATER,
                    new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                        BillPaymentService.class);
                result = dynamicServiceInstance.fetchOldReceiptModeDataforPriorEdit(rdModesid,orgid);
            }
        } catch (Exception e) {
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:", e);
        }
        return result;
    }
    
    @Override
    @Transactional
     public boolean updatePrior2001OldReceiptModeDetailsForEdit(TbSrcptModesDetBean tbSrcptModesDetBean) {
    	boolean result=false;
        //TbSrcptModesDetBean result = null;
        String serviceClassName = null;
        try {
            BillPaymentService dynamicServiceInstance = null;
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                            + MainetConstants.DEPT_SHORT_NAME.WATER,
                    new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                        BillPaymentService.class);
                result = dynamicServiceInstance.updateOldReceiptModeDataforPriorEdit(tbSrcptModesDetBean);
            }
        } catch (Exception e) {
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:", e);
        }
        return result;
       
    }
    @Override
    @Transactional
    public void updateReceiptFeeDetails(TbSrcptModesDetEntity tbSrcptModesDetEntity) {
    	ChequeDishonorDao.updateReceiptFeeDetails(tbSrcptModesDetEntity);
    }
     @Override
    public TbReceiptModeChequeHistory createChequeHistory(TbReceiptModeChequeHistory chequeHistory,TbSrcptModesDetEntity detEntity) {
    	try {
    		if(detEntity != null) {
    		if(detEntity.getBaAccountid() != null) {
    	 chequeHistory.setBA_ACCOUNTID(detEntity.getBaAccountid());
    			}
    	if(detEntity.getBillIdNo() != null) {
    	chequeHistory.setBM_IDNO(detEntity.getBillIdNo());
    			}
    	if(detEntity.getBillNo() != null) {
    	chequeHistory.setBM_NO(detEntity.getBillNo());		
    	}
    	if(detEntity.getCpdFeemode() != null)
    	chequeHistory.setCPD_FEEMODE(detEntity.getCpdFeemode());
    	chequeHistory.setISDELETED(detEntity.getIsDeleted());
    	if(detEntity.getLgIpMac() != null)
    	chequeHistory.setLG_IP_MAC(detEntity.getLgIpMac());
    	if(detEntity.getLgIpMacUpd() != null)
    	chequeHistory.setLG_IP_MAC_UPD(detEntity.getLgIpMacUpd());
    	if(detEntity.getOrgId() != null) {
    	chequeHistory.setORGID(detEntity.getOrgId().intValue());
    	}
    	if(detEntity.getRdAmount() != null)
    	chequeHistory.setRD_AMOUNT(detEntity.getRdAmount());
    	if(detEntity.getRdChequedddate() != null)
    	chequeHistory.setRD_CHEQUEDDDATE(detEntity.getRdChequedddate());
    	if(detEntity.getRdChequeddno() != null)
    	chequeHistory.setRD_CHEQUEDDNO(detEntity.getRdChequeddno());
    	if(detEntity.getRdD1() != null)
    	chequeHistory.setRD_D1(detEntity.getRdD1());
    	if(detEntity.getRdD2() != null)
    	chequeHistory.setRD_D2(detEntity.getRdD2());
    	if(detEntity.getRdD3() != null)
    	chequeHistory.setRD_D3(detEntity.getRdD3());
    	if(detEntity.getRd_dishonor_remark() != null)
    	chequeHistory.setRD_DISHONOR_REMARK(detEntity.getRd_dishonor_remark());
    	if(detEntity.getRdDrawnon() != null)
    	chequeHistory.setRD_DRAWNON(detEntity.getRdDrawnon());
    	if(detEntity.getInsMrcrCode() != null)
    	chequeHistory.setRD_INS_MICR_CODE(detEntity.getInsMrcrCode());
    	if(detEntity.getRdLo1() != null)
    	chequeHistory.setRD_LO1(detEntity.getRdLo1());
    	if(detEntity.getRdLo2() != null)
    	chequeHistory.setRD_LO2(detEntity.getRdLo2());
    	if(detEntity.getRdLo3() != null)
    	chequeHistory.setRD_LO3(detEntity.getRdLo3());
    	
    	chequeHistory.setRD_MODESID(detEntity.getRdModesid());
    	if(detEntity.getRdOutstationChq() != null)
    	chequeHistory.setRD_OUTSTATION_CHQ(detEntity.getRdOutstationChq());
    	if(detEntity.getRdSrChkDate() != null)
    	chequeHistory.setRD_SR_CHK_DATE(detEntity.getRdSrChkDate());
    	if(detEntity.getRdSrChkDis() != null)
    	chequeHistory.setRD_SR_CHK_DIS(detEntity.getRdSrChkDis());
    	if(detEntity.getRdSrChkDisChg() != null) {
    	chequeHistory.setRD_SR_CHK_DIS_CHG(detEntity.getRdSrChkDisChg().longValue());
    	}
    	if(detEntity.getRdV1() != null)
    	chequeHistory.setRD_V1(detEntity.getRdV1());
    	if(detEntity.getRdV2() != null)
    	chequeHistory.setRD_V2(detEntity.getRdV2());
    	if(detEntity.getRdV3() != null)
    	chequeHistory.setRD_V3(detEntity.getRdV3());
    	if(detEntity.getRdV4() != null)
    	chequeHistory.setRD_V4(detEntity.getRdV4());
    	if(detEntity.getRdV5() != null)
    	chequeHistory.setRD_V5(detEntity.getRdV5());
//    	chequeHistory.setSUPP_BILL_ID(detEntity.getSupBillIdNo());
//    	chequeHistory.setTRAN_REF_DATE(detEntity.getTranRefDate());
//    	chequeHistory.setTRAN_REF_NUMBER(detEntity.getTranRefNumber());
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    		 throw new FrameworkException("Exception While createChequeHistory:", e);
    	}
    	return chequeHistory;
    }
     
     @Override
     public void sendSmsAndMail(TbSrcptModesDetBean tbSrcptModesDetBean,Organisation organisation,Long LocId,Long deptId) {
    	 final ApplicationSession appSession = ApplicationSession.getInstance();
    	 String serviceClassName = null;
         try {
             BillPaymentService dynamicServiceInstance = null;
    	 final String deptCode = departmentService.getDeptCode(deptId);
         serviceClassName = messageSource.getMessage(
                 appSession.getMessage("bill.lbl.Bills") + deptCode, new Object[] {},
                 StringUtils.EMPTY, Locale.ENGLISH);
         if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
             dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                     BillPaymentService.class);
    	 dynamicServiceInstance.sendSmsAndMail(tbSrcptModesDetBean,organisation,LocId);
         }
         }catch(Exception e) {
        	 throw new FrameworkException("Exception While createChequeHistory:", e);
         }
     }

	@Override
	@Transactional(readOnly = true)
	public List<TbSrcptModesDetEntity> fetchReceiptFeeDetailsList(List<Long> modeKeyList, Long orgId) {
		return ChequeDishonorDao.fetchReceiptFeeDetailsList(modeKeyList, orgId);
	}

	@Override
	@Transactional
	public void updateReceiptFeeDetailsList(List<TbSrcptModesDetEntity> entityLists) {
		ChequeDishonorDao.updateReceiptFeeDetailsList(entityLists);
		
	}

	@Override
	@Transactional
	public List<TbReceiptModeChequeHistory> createChequeHistoryList(List<TbSrcptModesDetEntity> tbSrcptModesDetEntity) {
		 List<TbReceiptModeChequeHistory> chequeHistories = new ArrayList<>();
		 TbReceiptModeChequeHistory chequeHistory = null;
		for (TbSrcptModesDetEntity detEntity : tbSrcptModesDetEntity) {
			chequeHistory = new TbReceiptModeChequeHistory();	        
	        try {
	            if (detEntity != null) {
	                if (detEntity.getBaAccountid() != null) {
	                    chequeHistory.setBA_ACCOUNTID(detEntity.getBaAccountid());
	                }
	                if (detEntity.getBillIdNo() != null) {
	                    chequeHistory.setBM_IDNO(detEntity.getBillIdNo());
	                }
	                if (detEntity.getBillNo() != null) {
	                    chequeHistory.setBM_NO(detEntity.getBillNo());
	                }
	                if (detEntity.getCpdFeemode() != null) {
	                    chequeHistory.setCPD_FEEMODE(detEntity.getCpdFeemode());
	                }
	                chequeHistory.setISDELETED(detEntity.getIsDeleted());
	                if (detEntity.getLgIpMac() != null) {
	                    chequeHistory.setLG_IP_MAC(detEntity.getLgIpMac());
	                }
	                if (detEntity.getLgIpMacUpd() != null) {
	                    chequeHistory.setLG_IP_MAC_UPD(detEntity.getLgIpMacUpd());
	                }
	                
	                if (detEntity.getRdAmount() != null) {
	                    chequeHistory.setRD_AMOUNT(detEntity.getRdAmount());
	                }
	                if (detEntity.getRdChequedddate() != null) {
	                    chequeHistory.setRD_CHEQUEDDDATE(detEntity.getRdChequedddate());
	                }
	                if (detEntity.getRdChequeddno() != null) {
	                    chequeHistory.setRD_CHEQUEDDNO(detEntity.getRdChequeddno());
	                }
	                if (detEntity.getRdD1() != null) {
	                    chequeHistory.setRD_D1(detEntity.getRdD1());
	                }
	                if (detEntity.getRdD2() != null) {
	                    chequeHistory.setRD_D2(detEntity.getRdD2());
	                }
	                if (detEntity.getRdD3() != null) {
	                    chequeHistory.setRD_D3(detEntity.getRdD3());
	                }
	                if (detEntity.getRd_dishonor_remark() != null) {
	                    chequeHistory.setRD_DISHONOR_REMARK(detEntity.getRd_dishonor_remark());
	                }
	                if (detEntity.getRdDrawnon() != null) {
	                    chequeHistory.setRD_DRAWNON(detEntity.getRdDrawnon());
	                }
	                if (detEntity.getInsMrcrCode() != null) {
	                    chequeHistory.setRD_INS_MICR_CODE(detEntity.getInsMrcrCode());
	                }
	                if (detEntity.getRdLo1() != null) {
	                    chequeHistory.setRD_LO1(detEntity.getRdLo1());
	                }
	                if (detEntity.getRdLo2() != null) {
	                    chequeHistory.setRD_LO2(detEntity.getRdLo2());
	                }
	                if (detEntity.getRdLo3() != null) {
	                    chequeHistory.setRD_LO3(detEntity.getRdLo3());
	                }
					if (detEntity.getOrgId() != null) {
						chequeHistory.setORGID(detEntity.getOrgId().intValue());
					}
	                chequeHistory.setRD_MODESID(detEntity.getRdModesid());
	                if (detEntity.getRdOutstationChq() != null) {
	                    chequeHistory.setRD_OUTSTATION_CHQ(detEntity.getRdOutstationChq());
	                }
	                if (detEntity.getRdSrChkDate() != null) {
	                    chequeHistory.setRD_SR_CHK_DATE(detEntity.getRdSrChkDate());
	                }
	                if (detEntity.getRdSrChkDis() != null) {
	                    chequeHistory.setRD_SR_CHK_DIS(detEntity.getRdSrChkDis());
	                }
	                if (detEntity.getRdSrChkDisChg() != null) {
	                    chequeHistory.setRD_SR_CHK_DIS_CHG(detEntity.getRdSrChkDisChg().longValue());
	                }
	                if (detEntity.getRdV1() != null) {
	                    chequeHistory.setRD_V1(detEntity.getRdV1());
	                }
	                if (detEntity.getRdV2() != null) {
	                    chequeHistory.setRD_V2(detEntity.getRdV2());
	                }
	                if (detEntity.getRdV3() != null) {
	                    chequeHistory.setRD_V3(detEntity.getRdV3());
	                }
	                if (detEntity.getRdV4() != null) {
	                    chequeHistory.setRD_V4(detEntity.getRdV4());
	                }
	                if (detEntity.getRdV5() != null) {
	                    chequeHistory.setRD_V5(detEntity.getRdV5());
	                }
					
					TbServiceReceiptMasEntity rcptEntity = detEntity.getRmRcptid();
					if (rcptEntity != null) {
						chequeHistory.setRM_RCPTID(rcptEntity.getRmRcptid());
					}

	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            throw new FrameworkException("Exception While createChequeHistoryList:", e);
	        }

	        chequeHistories.add(chequeHistory);
	    }
	    
	    return chequeHistories;
	}
}
