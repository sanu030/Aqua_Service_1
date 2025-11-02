package com.abm.mainet.common.master.ui.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDetailDTO;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.ICommonReversalEntry;
import com.abm.mainet.common.master.ui.model.CommonReversalEntryModel;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;

@Primary @Controller
@RequestMapping({ "/CommonReversalEntry.html" })
public class CommonReversalEntryController extends AbstractFormController<CommonReversalEntryModel> {

    private static final Logger LOGGER = Logger.getLogger(CommonReversalEntryController.class);

    @Autowired
    ICommonReversalEntry iCommonReversalEntry;

    @Resource
    private DepartmentService departmentService;

    @Autowired
    private MessageSource messageSource;

    @Autowired
    IReceiptEntryService iReceiptEntryService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(HttpServletRequest request) {
        sessionCleanup(request);
        setInitialValue();
        return defaultResult();
    }

    private void setInitialValue() {
        CommonReversalEntryModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        model.getTrasactionReversalDTO().setLocName(session.getEmployee().getTbLocationMas().getLocNameEng());
        model.getTrasactionReversalDTO().setLocId(session.getEmployee().getTbLocationMas().getLocId());
        /*
         * final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId,
         * session.getOrganisation().getOrgid()); if (locationList != null && !locationList.isEmpty()) { model.setWard(new
         * ArrayList<>()); locationList.forEach(loc -> { LookUp locDto = new LookUp(); locDto.setLookUpId(loc.getLocId());
         * locDto.setDescLangFirst(loc.getLocNameEng()); locDto.setDescLangSecond(loc.getLocNameReg());
         * locDto.setLookUpCode(loc.getLocId().toString()); model.getWard().add(locDto); }); Collections.sort(model.getWard()); }
         * model.setTransactionType(CommonMasterUtility.getListLookup(PrefixConstants.AccountPrefix.TOS.toString(),
         * session.getOrganisation()));
         */
    }

    @SuppressWarnings("unused")
    @RequestMapping(method = { RequestMethod.POST }, params = { "search" })
    public ModelAndView search(@RequestParam("transactionType") String transactionType, @RequestParam("transactionNo") String transactionNo,@RequestParam("transDate") Date transDate, @RequestParam("reasonOfCancellation") String reasonOfCancellation,@RequestParam("isChargeBack") String isChargeBack,HttpServletRequest request) {
        sessionCleanup(request);
        this.getModel().bind(request);
        UserSession session = UserSession.getCurrent();
        setInitialValue();
        CommonReversalEntryModel model = this.getModel();
        Long orgId = session.getOrganisation().getOrgid();
        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        TrasactionReversalDTO trasactionReversalDTO = model.getTrasactionReversalDTO();
        trasactionReversalDTO.setTransactionDate(transDate);
        trasactionReversalDTO.setTransactionType(transactionType);
        trasactionReversalDTO.setTransactionNo(transactionNo);
        trasactionReversalDTO.setReasonOfCancellation(reasonOfCancellation);
        trasactionReversalDTO.setLocId(session.getLoggedLocId());
        trasactionReversalDTO.setIsChargeBack(isChargeBack);
        
        if (trasactionReversalDTO.getTransactionType() == null || trasactionReversalDTO.getTransactionType().isEmpty()) {
            model.addValidationError("Please Select Bill Type");
        } else if (trasactionReversalDTO.getTransactionDate() == null) {
            model.addValidationError("Please Select Date");
        } else if (trasactionReversalDTO.getTransactionNo() == null) {
            model.addValidationError("Please Select Receipt No");
        } else if (!(session.getEmployee().getDesignation().getDsgshortname().equals(ApplicationSession.getInstance().getMessage(MainetConstants.RECEIPT_REVERSAL_AO_FULL_AUTHOURITY)) || session.getEmployee().getDesignation().getDsgshortname().equals(ApplicationSession.getInstance().getMessage(MainetConstants.RECEIPT_REVERSAL_AUTHORITY2)))) {
            model.addValidationError("You Are Not Authorize To Delete The Receipt");
        } else if (session.getEmployee().getDesignation().getDsgshortname().equals(ApplicationSession.getInstance().getMessage(MainetConstants.RECEIPT_REVERSAL_AUTHORITY2)) && trasactionReversalDTO.getTransactionDate() != null) {
            boolean samedate = DateUtils.isSameDay(new Date(), trasactionReversalDTO.getTransactionDate());
            if (!samedate) {
                model.addValidationError("You Can Not Delete Previous Days Receipt");
            }
        } 
        if(!model.hasValidationErrors()) {
        if (trasactionReversalDTO.getTransactionType().equals(MainetConstants.AFTER_2001_RECEIPT) || trasactionReversalDTO.getTransactionType().equals(MainetConstants.SUPPLIMENTARY_BILL)) {
                List<TbServiceReceiptMasBean> receiptList = iCommonReversalEntry.getReceiptByDeptAndDate(trasactionReversalDTO, orgId, deptId);

                if (receiptList != null && !receiptList.isEmpty()) {
                    model.setSaveMode(MainetConstants.URL_EVENT.SERACH);
                    TbServiceReceiptMasBean receiptMasBean = receiptList.get(0);
                    trasactionReversalDTO.setReferenceNo(receiptMasBean.getAdditionalRefNo());
                    receiptMasBean.setRecCategoryType(trasactionReversalDTO.getTransactionType());
                    receiptMasBean.setIsChargeBack(trasactionReversalDTO.getIsChargeBack());
                    
                    model.setTbServiceReceiptMasBean(receiptMasBean);

                    // int[] count = iCommonReversalEntry.validateReceipt(trasactionReversalDTO, orgid, dpDeptid,
                    // receiptMasBean.getRmRcptid());

                    /*
                     * if (count[0] != 0) { model.addValidationError("next receipt exist"); } else {
                     */

                    List<Object[]> billdetails = iCommonReversalEntry.getReceiptBillDetails(receiptMasBean, orgId);
                    for (Object[] tr : billdetails) {
                        ReceivableDemandEntryDTO billData = new ReceivableDemandEntryDTO();
                        billData.setBillId(Long.valueOf(tr[0].toString()));
                        String ccnIdn = null;
                        if (tr[1] != null) {
                            ccnIdn = tr[1].toString();
                        } else {
                            ccnIdn = tr[2].toString();
                        }
                        billData.setIdnNo(ccnIdn);
                        billData.setBillNo(tr[3].toString());
                        billData.setCreatedDate((Date) tr[4]);
                        billData.setTotalAmount(new BigDecimal(tr[5].toString()));
                        billData.setPaidBillAmount(new BigDecimal(tr[6].toString()));
                        model.getBillDetails().add(billData);
                        model.setCcnNo(ccnIdn);
                    }
                    getModel().setReceiptMasList(receiptList);
                } else {
                    model.addValidationError(ApplicationSession.getInstance().getMessage("Record not found in your ward"));
                }
            } else if (trasactionReversalDTO.getTransactionType().equals(MainetConstants.PRIOR_2001_RECEIPT)) {

                List<Object[]> billdetails = getPrior2001ReceiptDetails(trasactionReversalDTO, orgId, deptId);
                List<String> billNos = new ArrayList<>();
                if (billdetails != null) {
                    model.setSaveMode(MainetConstants.URL_EVENT.SERACH);
                    for (Object[] tr : billdetails) {
                       
                        if(!billNos.contains(tr[5].toString())) {     
                        ReceivableDemandEntryDTO billData = new ReceivableDemandEntryDTO();
                        billData.setBillId(Long.valueOf(tr[0].toString()));
                        billData.setIdnNo(tr[1].toString());
                        billData.setBillNo(tr[5].toString());
                        billNos.add(tr[5].toString());
                        billData.setCreatedDate((Date) tr[2]);
                        billData.setTotalAmount(new BigDecimal(tr[3].toString()));
                        billData.setPaidBillAmount(new BigDecimal(tr[4].toString()));
                        billData.setReceiptDate((Date) tr[7]);
                        billData.setReceiptNo(trasactionReversalDTO.getTransactionNo());
                        billData.setReceivedAmount(new BigDecimal(tr[8].toString()));
                        model.getBillDetails().add(billData);
                        }
                        model.setCcnNo(tr[1].toString());
                        model.getTbServiceReceiptMasBean().setRmDate((Date) tr[7]);
                        model.getTbServiceReceiptMasBean().setRmAmount(tr[8].toString());
                        model.getTbServiceReceiptMasBean().setRmRcptid(Long.valueOf(tr[10].toString()));
                        TbSrcptModesDetBean modeDto = new TbSrcptModesDetBean();
                        if(tr[9]!=null) {
                        modeDto.setCpdFeemode(Long.valueOf(tr[9].toString()));
                        LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDto.getCpdFeemode(),UserSession.getCurrent().getOrganisation()); 
                        modeDto.setRdDrawnon(feeModeLookup.getLookUpDesc());
                        }
                        modeDto.setRdAmount(new BigDecimal(tr[14].toString()));
                        modeDto.setRdChequedddate((Date)(tr[12]));
                        if(tr[11]!=null) {
                        modeDto.setRdChequeddno(Long.valueOf(tr[11].toString()));
                        }
                        if(tr[13]!=null) {
                        modeDto.setInsMrcrCode(Long.valueOf(tr[13].toString()));
                        }
                        model.getTbServiceReceiptMasBean().getMultiReceiptModeDetail().add(modeDto);                   
                    }
                } else {
                    model.addValidationError(ApplicationSession.getInstance().getMessage("Record not found in your ward"));
                }
            }    
        }
        return customResult("CommonReversalEntrySearch");
    }

    @SuppressWarnings({ "unchecked", "unused" })
    private List<Object[]> getPrior2001ReceiptDetails(TrasactionReversalDTO trasactionReversalDTO, final Long orgId, final Long deptId) {
        List<Object[]> result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;

        try {
            BillPaymentService dynamicServiceInstance = null;
            deptCode = departmentService.getDeptCode(deptId);
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_DETAILS_FETCH_PRIOR_TO_2001)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName, BillPaymentService.class);
                result = dynamicServiceInstance.getReceiptDetailsForPrior2001Bills(trasactionReversalDTO, orgId);
            }
        } catch (Exception e) {
            LOGGER.error("Exception While fetching PriorTo2001 Bill Details  :", e);
            throw new FrameworkException("Exception While fetching PriorTo2001 Bill Details:");
        }
        return result;
    }

    @RequestMapping(params = { "back" }, method = { RequestMethod.POST })
    public ModelAndView backToSearch(HttpServletRequest request) {
        CommonReversalEntryModel model = this.getModel();
        model.bind(request);
        return defaultResult();
    }

    @RequestMapping(params = { "reverse" }, method = { RequestMethod.POST })
    public ModelAndView reverse(HttpServletRequest request) {
        CommonReversalEntryModel model = this.getModel();
        model.bind(request);
        UserSession session = UserSession.getCurrent();
        Organisation org = session.getOrganisation();
        String activeFlag = null;
        final LookUp accountActive = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL, MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, org);
        if (accountActive != null) {
            activeFlag = accountActive.getDefaultVal();
        }
        if (activeFlag.equals(MainetConstants.FlagY)) {
            List<TbServiceReceiptMasBean> receiptMasList = model.getReceiptMasList();
            model.setTbServiceReceiptMasBean(receiptMasList.get(0));
            TbServiceReceiptMasBean ReceiptMasBean = model.getTbServiceReceiptMasBean();
            ReceiptMasBean.setRecCategoryType(model.getTrasactionReversalDTO().getTransactionType());
            ReceiptMasBean.setReceiptDelRemark(model.getTbServiceReceiptMasBean().getReceiptDelRemark());
            ReceiptMasBean.setIsChargeBack(model.getTrasactionReversalDTO().getIsChargeBack());
            Long deptId = null;

            try {
                BillPaymentService dynamicServiceInstance = null;
                String serviceClassName = null;
                Long empId = session.getEmployee().getEmpId();
                String ipAddress = session.getEmployee().getEmppiservername();
                long orgid = org.getOrgid();
                Long userId = session.getEmployee().getEmpId();

                deptId = ReceiptMasBean.getDpDeptId();
                final String deptCode = departmentService.getDeptCode(deptId);
                serviceClassName = messageSource.getMessage(MainetConstants.CHALLAN_BILL + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName, BillPaymentService.class);
                VoucherPostDTO receiptReversalDTO = dynamicServiceInstance.reverseBill(ReceiptMasBean, orgid, empId, ipAddress,MainetConstants.Common_Constant.NO);

                    /*
                     * VoucherPostDTO voucherPostDTO = new VoucherPostDTO(); LookUp PrefixLookUp =
                     * CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.BILL_MASTER_COMMON.TAX_BILL_RECEIPT_REVERSAL,
                     * MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org); voucherPostDTO.setVoucherDate(new
                     * Date()); voucherPostDTO.setVoucherType(null);
                     * voucherPostDTO.setVoucherSubTypeId(PrefixLookUp.getLookUpId()); voucherPostDTO.setDepartmentId(deptId);
                     * voucherPostDTO.setVoucherReferenceNo(String.valueOf(ReceiptMasBean.getRmRcptno()));
                     * voucherPostDTO.setVoucherReferenceDate(ReceiptMasBean.getRmDate());
                     * voucherPostDTO.setNarration(ReceiptMasBean.getReceiptDelRemark());
                     * voucherPostDTO.setPayerOrPayee(ReceiptMasBean.getRmReceivedfrom());
                     * voucherPostDTO.setFieldId(ReceiptMasBean.getTbAcFieldMaster().getFieldId());
                     * voucherPostDTO.setOrgId(orgid); voucherPostDTO.setCreatedBy(ReceiptMasBean.getCreatedBy());
                     * voucherPostDTO.setCreatedDate(new Date()); voucherPostDTO.setLangId(ReceiptMasBean.getLangId());
                     * voucherPostDTO.setLgIpMac(ReceiptMasBean.getLgIpMac());
                     * voucherPostDTO.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
                     * voucherPostDTO.setBillVouPostingDate(null); voucherPostDTO.setPayEntryMakerFlag(null);
                     * voucherPostDTO.setAuthFlag(null); voucherPostDTO.setTemplateType(null);
                     * voucherPostDTO.setFinancialYearId(null); voucherPostDTO.setPayModeId(ReceiptMasBean.getModeId());
                     * voucherPostDTO.setEntryFlag(null); List<VoucherPostDetailDTO> voucherPostDetails = new ArrayList<>(); for
                     * (VoucherPostDetailDTO voucherPostDetail : voucherDetails) { VoucherPostDetailDTO VoucherPostDetaildto = new
                     * VoucherPostDetailDTO(); VoucherPostDetaildto.setVoucherAmount(voucherPostDetail.getVoucherAmount());
                     * VoucherPostDetaildto.setSacHeadId(voucherPostDetail.getSacHeadId());
                     * VoucherPostDetaildto.setYearId(voucherPostDetail.getYearId());
                     * VoucherPostDetaildto.setDemandTypeId(voucherPostDetail.getDemandTypeId());
                     * VoucherPostDetaildto.setDrCrId(null); VoucherPostDetaildto.setPayModeId(null);
                     * VoucherPostDetaildto.setAccountHeadFlag(null); voucherPostDetails.add(VoucherPostDetaildto); }
                     * voucherPostDTO.setVoucherDetails(voucherPostDetails); List<VoucherPostDTO> accountPostingList = new
                     * ArrayList<>(); iReceiptEntryService.doAccountVoucherPosting(ReceiptMasBean.getReceiptDelRemark(),
                     * accountPostingList,voucherPostDTO, activeFlag); ReceiptMasBean.setLgIpMacUpd(ipAddress);
                     */

                    iCommonReversalEntry.updateReceipt(ReceiptMasBean, orgid, userId);

                    return jsonResult(JsonViewObject.successResult(ApplicationSession.getInstance().getMessage("Receipt Cancellation Done Successfully")));
            
            } catch (LinkageError | Exception e) {
                throw new FrameworkException("Exception in UpdateBill for department Id :" + deptId, e);
            }
        } else {
            model.addValidationError("Account Posting Is not Enable");
        }
        return defaultResult();

    }

    @RequestMapping(params = { "reversePriorReceipt" }, method = { RequestMethod.POST })
    public ModelAndView reversePriorReceipt(HttpServletRequest request) {
        CommonReversalEntryModel model = this.getModel();
        model.bind(request);
        UserSession session = UserSession.getCurrent();
        Organisation org = session.getOrganisation();
        Long userId = session.getEmployee().getEmpId();
        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        String activeFlag = null;
        final LookUp accountActive = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL, MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, org);
        if (accountActive != null) {
            activeFlag = accountActive.getDefaultVal();
        }
        if (activeFlag.equals(MainetConstants.FlagY)) {
            try {
                boolean isRevert = receiptReversalOfPrior2001(model.getBillDetails(), org, userId, model.getTrasactionReversalDTO().getReasonOfCancellation(), model.getTbServiceReceiptMasBean().getRmRcptid(), deptId);
                if (isRevert) {
                    return jsonResult(JsonViewObject.successResult(ApplicationSession.getInstance().getMessage("Receipt Reversal done Successfully")));
                } else {
                    return jsonResult(JsonViewObject.successResult(ApplicationSession.getInstance().getMessage("Receipt Reversal is Unsuccessfull")));
                }
            } catch (LinkageError | Exception e) {
                throw new FrameworkException("Exception in UpdateBill of Prior Bill", e);
            }
        } else {
            model.addValidationError("Account Posting Is not Enable");
        }
        return defaultResult();

    }

    private boolean receiptReversalOfPrior2001(List<ReceivableDemandEntryDTO> billList, Organisation org, Long userId, String remark, Long receiptId, Long deptId) {
        boolean status = false;
        String serviceClassName = null;
        String deptCode = null;
        try {
            BillPaymentService dynamicServiceInstance = null;
            deptCode = departmentService.getDeptCode(deptId);
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance().getMessage(MainetConstants.Water.RECEIPT_REVERSAL_PRIOR_TO_2001) + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName, BillPaymentService.class);
                status = dynamicServiceInstance.receiptReversalOfPrior2001(billList, org, userId, remark, receiptId);
            }
        } catch (Exception e) {
            LOGGER.error("Exception While Doing Receipt Reversal PriorTo2001 Bill Details  :", e);
            throw new FrameworkException("Exception While Doing Receipt Reversal PriorTo2001 Bill Details:");
        }
        return status;
    }

}
