package com.abm.mainet.bill.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.bill.service.ChequeDishonorService;
import com.abm.mainet.bill.ui.model.ChequeDishonorModel;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.acccount.domain.TbReceiptModeChequeHistory;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.repository.TbServiceReceiptJpaRepository;
import com.abm.mainet.common.master.dto.TbDepartment;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Controller
@RequestMapping("/ChequeDishonor.html")
public class ChequeDishonorController extends AbstractFormController<ChequeDishonorModel> {

    @Autowired
    private TbDepartmentService tbDepartmentService;

    @Autowired
    private ChequeDishonorService chequeDishonorService;
    
    @Resource
    private AuditService auditService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        this.getModel().setCommonHelpDocs("ChequeDishonor.html");
        final long orgid = UserSession.getCurrent().getOrganisation().getOrgid();
        /*
         * String activeFlag = null; final LookUp aaountActive =
         * CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL,
         * MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, UserSession.getCurrent().getOrganisation()); if
         * (aaountActive != null) { activeFlag = aaountActive.getDefaultVal(); getModel().setAccountActive(activeFlag); } if
         * (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) { final Long statusId =
         * CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.MASTER.U,
         * PrefixConstants.CHEQUE_DISHONOUR.BANK_AC_STATUS_PREFIX, orgid);
         * getModel().setBanks(chequeDishonorService.getULBDepositBanks(orgid, statusId)); }
         */
        getModel().setDepartment(tbDepartmentService.findAllActive(orgid));
        // Water dept and Objection on bill fixed for Aqua
        Optional<TbDepartment> lookup = getModel().getDepartment().stream()
                .filter(dept -> dept.getDpDeptcode().equals(MainetConstants.DEPT_SHORT_NAME.WATER)).findFirst();
        getModel().setDeptId(lookup.get().getDpDeptid());

        getModel().setFromDate(new Date());
        getModel().setToDate(new Date());
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachChequeData")
    public ModelAndView searchChequeData(final HttpServletRequest request, @RequestParam("deptId") final Long deptId,
            @RequestParam("fromDate") final Date fromDate, @RequestParam("toDate") final Date toDate,
            @RequestParam("receiptNo") final String receiptNo, @RequestParam("chequeNo") final Long chequeNo,
            @RequestParam("billType") final String billType) {
        bindModel(request);
        List<TbSrcptModesDetBean> chequePayData = null;
        final ChequeDishonorModel model = getModel();
        model.setFeeDetail(new ArrayList<TbServiceReceiptMasBean>(0));
        model.setDeptId(deptId);
        model.setFromDate(fromDate);
        model.setToDate(toDate);
        model.setReceiptNo(receiptNo);
        model.setChequeNo(chequeNo);
        model.setBillType(billType);
        final boolean valid = model.validateSearchData(model);
        if (valid) {
            final Organisation org = UserSession.getCurrent().getOrganisation();
            final List<Long> chequeId = new ArrayList<>(0);
            final List<LookUp> payLookup = model.getLevelData(PrefixConstants.LookUpPrefix.PAY_AT_COUNTER);
            if ((payLookup != null) && !payLookup.isEmpty()) {
                for (final LookUp payPrefix : payLookup) {
                    if (payPrefix.getLookUpCode().equals(PrefixConstants.CHEQUE_DISHONOUR.PREFIX_CODE_Q)
                            || payPrefix.getLookUpCode().equals(PrefixConstants.CHEQUE_DISHONOUR.PREFIX_CODE_P)
                            || payPrefix.getLookUpCode().equals(PrefixConstants.CHEQUE_DISHONOUR.PREFIX_CODE_D)) {
                        chequeId.add(payPrefix.getLookUpId());
                    }
                }
            }

            chequePayData = chequeDishonorService.fetchChequePaymentData(chequeId, org.getOrgid(), deptId, fromDate,
                    toDate, receiptNo, chequeNo, billType,UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
            if ((chequePayData == null) || chequePayData.isEmpty()) {
                model.addValidationError(ApplicationSession.getInstance().getMessage("no.record.found"));
            }
            getModel().setModeDetails(chequePayData);
        }
        return defaultMyResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "ChequeData")
    public ModelAndView getChequeData(final HttpServletRequest request, @RequestParam("deptId") final Long deptId,
            @RequestParam("fromDate") final Date fromDate, @RequestParam("toDate") final Date toDate,
            @RequestParam("receiptNo") final String receiptNo, @RequestParam("chequeNo") final Long chequeNo,
            @RequestParam("billType") final String billType) {
        bindModel(request);
        List<TbSrcptModesDetBean> chequePayData = null;
        final ChequeDishonorModel model = getModel();
        model.setFeeDetail(new ArrayList<TbServiceReceiptMasBean>(0));
        model.setDeptId(deptId);
        model.setFromDate(fromDate);
        model.setToDate(toDate);
        model.setReceiptNo(receiptNo);
        model.setChequeNo(chequeNo);
        model.setBillType(billType);
        final boolean valid = model.validateSearchData(model);
        if (valid) {
            final Organisation org = UserSession.getCurrent().getOrganisation();
            final List<Long> chequeId = new ArrayList<>(0);
            final List<LookUp> payLookup = model.getLevelData(PrefixConstants.LookUpPrefix.PAY_AT_COUNTER);
            if ((payLookup != null) && !payLookup.isEmpty()) {
                for (final LookUp payPrefix : payLookup) {
                    if (payPrefix.getLookUpCode().equals(PrefixConstants.CHEQUE_DISHONOUR.PREFIX_CODE_Q)
                            || payPrefix.getLookUpCode().equals(PrefixConstants.CHEQUE_DISHONOUR.PREFIX_CODE_P)
                            || payPrefix.getLookUpCode().equals(PrefixConstants.CHEQUE_DISHONOUR.PREFIX_CODE_D)) {
                        chequeId.add(payPrefix.getLookUpId());
                    }
                }
            }

            chequePayData = chequeDishonorService.fetchChequePaymentDataForEdit(chequeId, org.getOrgid(), deptId, fromDate,
                    toDate, receiptNo, chequeNo, billType,UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
            if ((chequePayData == null) || chequePayData.isEmpty()) {
                model.addValidationError(ApplicationSession.getInstance().getMessage("no.record.found"));
            }
            getModel().setModeDetails(chequePayData);
        }
        return defaultMyResult();
    } 
}
