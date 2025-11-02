package com.abm.mainet.common.master.service;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;

import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptFeesDetEntity;
import com.abm.mainet.common.master.dto.ReceiptCorrectionDTO;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;

@Primary @Service
public class ReceiptCorrectionServiceImpl implements IReceiptCorrectionService {

	private static final Logger LOGGER = Logger.getLogger(ReceiptCorrectionServiceImpl.class);
	
    @Autowired
    private IReceiptEntryService iReceiptEntryService;

    @Resource
    private DepartmentService departmentService;

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private IReceivableDemandEntryService IReceivableDemandEntryService;

    @Override
    public ReceiptCorrectionDTO getdeletedReceiptDetail(String receiptNo, Organisation organisation) {
        TbServiceReceiptMasEntity receiptEnt = iReceiptEntryService.getDeletedReceiptDetailByRecNo(receiptNo,
                organisation.getOrgid());
        if (receiptEnt == null) {
            ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
            corrDto.setErrorStr("no record found");
            return corrDto;
        } else {
            int count = iReceiptEntryService.getCountOfByOldRecNo(receiptNo, organisation.getOrgid());
            if (count > 0) {
                ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
                corrDto.setErrorStr("Receipt is already maped");
                return corrDto;
            }
        }
        return getReceiptDetailByReceiptDto(receiptEnt, organisation);
    }

    @Override
    @Transactional(readOnly = true)
    public ReceiptCorrectionDTO getdeletedReceiptDetailPrior(String receiptNo, Organisation organisation) {
    	ReceiptCorrectionDTO result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;

        try {
        	BillPaymentService dynamicServiceInstance = null;
            deptCode = MainetConstants.DeptCode.WATER;
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName, BillPaymentService.class);
                result = dynamicServiceInstance.getReceiptDetailsForPrior2001Bill(receiptNo, organisation);
            }
        } catch (Exception e) {
            LOGGER.error("Exception While fetching PriorTo2001 Bill Details  :", e);
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:");
        }
        return result;
    }
    
    @Override
    public ReceiptCorrectionDTO getReceiptDetail(String receiptNo, Organisation organisation) {
        TbServiceReceiptMasEntity receiptEnt = iReceiptEntryService.getReceiptDetailByRcptNoAndOrgId(receiptNo,
                organisation.getOrgid());
        if (receiptEnt == null) {
            ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
            corrDto.setErrorStr("no record found");
            return corrDto;
        }
        return getReceiptDetailByReceiptDto(receiptEnt, organisation);
    }
    
    @Override
    @Transactional(readOnly = true)
    public ReceiptCorrectionDTO getNewReceiptDetailPrior(String receiptNo, Organisation organisation) {
    	ReceiptCorrectionDTO result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;

        try {
        	BillPaymentService dynamicServiceInstance = null;
            deptCode = MainetConstants.DeptCode.WATER;
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName, BillPaymentService.class);
                result = dynamicServiceInstance.getNewReceiptDetailsPrior2001Bill(receiptNo, organisation);
            }
        } catch (Exception e) {
            LOGGER.error("Exception While fetching PriorTo2001 Bill Details  :", e);
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:");
        }
        return result;
    }

    @Override
    public void updateReceptCorrectionDataByRecptNo(Date recptDate,Date createdDate, String recptCorrRemark, ReceiptCorrectionDTO oldRecptDto,
            List<ReceiptCorrectionDTO> receiptDeatilList, Organisation organisation) {

        List<String> newRecptNo = receiptDeatilList.stream().map(ReceiptCorrectionDTO::getReceiptNo).collect(Collectors.toList());

        iReceiptEntryService.updateReceptCorrectionDataByRecptNo(recptDate,createdDate, oldRecptDto.getReceiptNo(), recptCorrRemark,
                newRecptNo, organisation.getOrgid());
    }
    
    @Override
    public ReceiptCorrectionDTO updateReceptCorrectionDataByPriorRecptNo(Date recptDate,Date createdDate, String recptCorrRemark, ReceiptCorrectionDTO oldRecptDto,
            List<ReceiptCorrectionDTO> receiptDeatilList, Organisation organisation) {

    	ReceiptCorrectionDTO result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;

        try {
        	BillPaymentService dynamicServiceInstance = null;
            deptCode = MainetConstants.DeptCode.WATER;
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName, BillPaymentService.class);
                result = dynamicServiceInstance.getNewReceiptDetailsPriorBillForUpdate(recptDate,createdDate, recptCorrRemark, oldRecptDto, receiptDeatilList, organisation);
            }
        } catch (Exception e) {
            LOGGER.error("Exception While fetching PriorTo2001 Bill Details  :", e);
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:");
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    private List<String> getListOfBillNoByBillIdForRegularBill(Long orgId, List<Long> billIdList) {
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = MainetConstants.DeptCode.WATER;
        Object dynamicServiceInstance = null;
        List<String> mapOfBill = null;
        try {
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance()
                    .getMessage(MainetConstants.COMMON_BILL_SERVICE)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 1, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        MainetConstants.ReceiptCorrection.GET_BILL_NO_BY_BILL_ID,
                        new Class[] { Long.class, List.class });
                mapOfBill = (List<String>) ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                        new Object[] { orgId, billIdList });
            }

        } catch (Exception e) {
        }
        return mapOfBill;

    }

    private String getRefNoByReceiptRefId(Long orgId, Long refId) {
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = MainetConstants.DeptCode.WATER;
        Object dynamicServiceInstance = null;
        String refNo = null;
        try {
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance()
                    .getMessage(MainetConstants.COMMON_APP_SERVICE)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 1, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        MainetConstants.ReceiptCorrection.GET_REF_NO_BY_REF_ID,
                        new Class[] { Long.class, Long.class , String.class});
                refNo = (String) ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                        new Object[] { orgId, refId ,MainetConstants.NewWaterServiceConstants.BillType.AFTER_2001_BILL });
            }

        } catch (Exception e) {
        }
        return refNo;

    }

    public ReceiptCorrectionDTO getReceiptDetailByReceiptDto(TbServiceReceiptMasEntity recEnt, Organisation organisation) {

        ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
        corrDto.setReceiptNo(recEnt.getRmRcptno());
        corrDto.setReceiptDate(recEnt.getRmDate());
        Map<String, BigDecimal> modeDetMap=new HashMap<>();
        recEnt.getReceiptModeDetail().stream().forEach(recMode->{
        	String mode= CommonMasterUtility.getNonHierarchicalLookUpObject(recMode.getCpdFeemode(), organisation).getLookUpDesc();
        	if(modeDetMap.containsKey(mode)){
        		BigDecimal value=modeDetMap.get(mode);
        		modeDetMap.put(mode, BigDecimal.valueOf(value.doubleValue()+recMode.getRdAmount().doubleValue()));
        	}else {
        		modeDetMap.put(mode,recMode.getRdAmount());
        	}      	
        });
        
        
        List<Long> billIdList = recEnt.getReceiptFeeDetail().stream().map(TbSrcptFeesDetEntity::getBmIdNo)
                .collect(Collectors.toList());
        List<Long> DistinctbillIdList = billIdList.stream().distinct().collect(Collectors.toList());
        List<String> billNoList = null;
        if (recEnt.getReceiptFeeDetail().get(0).getRfLo2() == null) {
            billNoList = getListOfBillNoByBillIdForRegularBill(organisation.getOrgid(), DistinctbillIdList);
        } else {
            // Supplementary bill No
            billNoList = IReceivableDemandEntryService.getListOfBillNoByBillId(organisation.getOrgid(), DistinctbillIdList);
        }
        // set reference no as connection no or application no or idn no
        if (StringUtils.isNotEmpty(recEnt.getAdditionalRefNo()) && StringUtils.isNumeric(recEnt.getAdditionalRefNo())) {
            String refNo = getRefNoByReceiptRefId(organisation.getOrgid(), Long.valueOf(recEnt.getAdditionalRefNo()));
            corrDto.setReferenceNo(refNo);
        }
        if (corrDto.getReferenceNo() == null) {
            corrDto.setReferenceNo(recEnt.getAdditionalRefNo());
        }
        corrDto.setBillNoList(billNoList);
        corrDto.setModeDetMap(modeDetMap);
        
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(recEnt.getCreatedDate());

        Calendar newDate = Calendar.getInstance();
        newDate.setTime(recEnt.getRmDate()); 

        calendar.set(Calendar.YEAR, newDate.get(Calendar.YEAR));
        calendar.set(Calendar.MONTH, newDate.get(Calendar.MONTH));
        calendar.set(Calendar.DAY_OF_MONTH, newDate.get(Calendar.DAY_OF_MONTH));
        
        corrDto.setCreatedDate(calendar.getTime());
        return corrDto;

    }

}
