package com.abm.mainet.common.master.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.hibernate.mapping.Collection;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptFeesDetEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptFeesDetBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;
import com.abm.mainet.common.repository.ReceiptRepository;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;

@Primary @Component
public class CommonReversalEntryServiceImpl implements ICommonReversalEntry {

    @Autowired
    ReceiptRepository receiptRepository;

    @Autowired
    IReceivableDemandEntryService receivableDemandEntryService;

    @Override
    @Transactional
    public List<TbServiceReceiptMasBean> getReceiptByDeptAndDate(TrasactionReversalDTO trasactionReversalDTO, Long orgId,
            Long deptId) {

        List<TbServiceReceiptMasBean> ReceiptBeanList = new ArrayList<>();

        List<TbServiceReceiptMasEntity> receiptByDeptAndDateList = receiptRepository.getReceiptByDeptAndDate(
                trasactionReversalDTO.getTransactionNo(), orgId, trasactionReversalDTO.getTransactionDate(), deptId,trasactionReversalDTO.getLocId());

        for (TbServiceReceiptMasEntity ReceiptMasEntity : receiptByDeptAndDateList) {
            // To Avoid Compilation errors Index is used
            TbServiceReceiptMasBean ReceiptMasBean = new TbServiceReceiptMasBean();
            BeanUtils.copyProperties(ReceiptMasEntity, ReceiptMasBean);
            
            //Clubbing payment details Mode wise 
            List<TbSrcptModesDetBean> receiptModeDetailList = new ArrayList<>();            
                  ReceiptMasEntity.getReceiptModeDetail().forEach(modeDet -> {
                        LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
                                UserSession.getCurrent().getOrganisation());                    
                            // with one cheque no multiple entry in mode with billNo and amount as they knock off
                           Optional<TbSrcptModesDetBean> receiptMode = receiptModeDetailList.stream()
                                    .filter(mode -> (mode.getCpdFeemode().equals(modeDet.getCpdFeemode()) && (mode.getRdChequeddno()==null 
                                    || mode.getRdChequeddno().equals(modeDet.getRdChequeddno()))))
                                    .findFirst();
                            if (receiptMode.isPresent()) { // for already exist cheque
                                Double totalAmt = modeDet.getRdAmount().doubleValue() + receiptMode.get().getRdAmount().doubleValue();
                                receiptMode.get().setRdAmount(new BigDecimal(totalAmt));

                            } else {// for new cheque no
                                TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
                                BeanUtils.copyProperties(modeDet, fee);
                                fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
                                receiptModeDetailList.add(fee);
            }
                        
                    });
            ReceiptMasBean.setMultiReceiptModeDetail(receiptModeDetailList);

            List<TbSrcptFeesDetBean> tbSrcptFeesDetBeanList = new ArrayList<>();
            List<TbSrcptFeesDetEntity> receiptFeeDetail = ReceiptMasEntity.getReceiptFeeDetail();
            for (TbSrcptFeesDetEntity tbSrcptFeesDetEntity : receiptFeeDetail) {
                TbSrcptFeesDetBean tbSrcptFeesDetBean = new TbSrcptFeesDetBean();
                BeanUtils.copyProperties(tbSrcptFeesDetEntity, tbSrcptFeesDetBean);
                tbSrcptFeesDetBeanList.add(tbSrcptFeesDetBean);
            }
            ReceiptMasBean.setReceiptFeeDetail(tbSrcptFeesDetBeanList);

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
    public int[] validateReceipt(TrasactionReversalDTO trasactionReversalDTO, Long orgId, Long deptId, long receiptNo) {

        int[] count = new int[2];
        // Long faYearId =iFinancialYearService.getFinanceYearId(trasactionReversalDTO.getTransactionDate());
        count[0] = receiptRepository.getCountAllNextGeneratedReceipt(trasactionReversalDTO.getReferenceNo(), orgId, receiptNo,
                deptId);
        return count;
    }

    @Override
    @Transactional
    public int updateReceipt(TbServiceReceiptMasBean ReceiptMasBean, long orgid, long userId) {
        receiptRepository.updateSetForReceiptDelFlag(MainetConstants.FlagY, ReceiptMasBean.getRmRcptid(), orgid,
                ReceiptMasBean.getReceiptDelRemark(), userId, ReceiptMasBean.getDpDeptId(), ReceiptMasBean.getLgIpMacUpd(),
                new Date(),ReceiptMasBean.getIsChargeBack());
        return 0;
    }

    @Override
    public List<Object[]> getReceiptBillDetails(TbServiceReceiptMasBean receiptBean, Long orgId) {
        List<Object[]> billDetails = new ArrayList<>();
        Set<Long> billIds = new HashSet<>();
        boolean isSupplimentryBill = false;
        Long receiptId = receiptBean.getRmRcptid();

        for (TbSrcptFeesDetBean billDet : receiptBean.getReceiptFeeDetail()) {
            if (billDet.getBmIdNo() != null) {
                billIds.add(billDet.getBmIdNo());
            }
            if (billDet.getRfLo2() != null) {
                isSupplimentryBill = true;
            }
        }
        for (Long billId : billIds) {
            Object[] billData = null;
            if (isSupplimentryBill == true) {
                billData = receivableDemandEntryService.getSupplimentryBillDetailsByBillandReceiptId(billId, receiptId, orgId);
                billData = (Object[]) (Arrays.asList(billData)).get(0);
            } else {
                billData = (Object[]) receiptRepository.getBillDetailsFromBillMaster(orgId, receiptId, billId);
                billData = (Object[]) (Arrays.asList(billData)).get(0);
            }
            if (billData != null) {
                billDetails.add(billData);
            }
        }
        return billDetails;
    }

}
