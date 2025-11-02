package com.abm.mainet.water.ui.controller;

import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ForfeitureAdjustmentDto;
import com.abm.mainet.water.service.IForfeitureAdjustmentService;
import com.abm.mainet.water.ui.model.ForfeitureModel;

@Primary @Controller
@RequestMapping("/ForfeitureAdjustment.html")
public class ForfeitureController extends AbstractFormController<ForfeitureModel> {

    protected final Logger logger = Logger.getLogger(ForfeitureController.class);

    @Autowired
    private IForfeitureAdjustmentService forfeitureAdjustmentService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("ForfeitureAdjustment.html");
        return defaultResult();
    }

    @RequestMapping(method = { RequestMethod.POST }, params = MainetConstants.ForfeitureAdjustment.SEARCH_IDN_DETAILS_FOR_FORFEITURE)
    public ModelAndView searchForfeiture(@RequestParam("idnNumber") final String idnNumber, final HttpServletRequest request) {
        bindModel(request);
        ForfeitureModel fModel = this.getModel();
        UserSession session = UserSession.getCurrent();
        String validIdn = session.getEmployee().getTbLocationMas().getLocArea();
        if (idnNumber.toUpperCase().startsWith(validIdn) || (Pattern.matches("[0-9]{12}", idnNumber) && forfeitureAdjustmentService.isApplicationOfSameWard(Long.valueOf(idnNumber), session.getOrganisation().getOrgid(), session.getEmployee().getTbLocationMas().getLocId()))) {
            ForfeitureAdjustmentDto forfeituredto = forfeitureAdjustmentService.getSupplemnetaryBillDetailsByIdn(idnNumber, session.getOrganisation().getOrgid());
            if (forfeituredto.getApplicationId() != null) {
                boolean isIdnMappedWithCCn = forfeitureAdjustmentService.isIdnMappedWithCCN(forfeituredto.getApplicationId(), session.getOrganisation().getOrgid());
                boolean isForefeitureRequestPending = forfeitureAdjustmentService.isForefeitureRequestPending(idnNumber.toUpperCase());
                if (isIdnMappedWithCCn) {
                    fModel.addValidationError(MainetConstants.ForfeitureAdjustment.FOREFEITURE_ADJUSTMENT_NOT_POSSIBLE + idnNumber);
                } else if (isForefeitureRequestPending) {
                    fModel.addValidationError(MainetConstants.ForfeitureAdjustment.FOREFEITURE_ADJUSTMENT_ALREADY_INITIETED + idnNumber);
                } else {
                    fModel.setForfeitureDto(forfeituredto);
                }
            } else {
                this.getModel().addValidationError(MainetConstants.ForfeitureAdjustment.FOREFEITURE_ADJUSTMENT_NOT_POSSIBLE + idnNumber);
            }
        } else {
            this.getModel().addValidationError(MainetConstants.ForfeitureAdjustment.FOREFEITURE_ADJUSTMENT_WRONG_WARD_IDN + idnNumber);
        }
        return customResult(MainetConstants.ForfeitureAdjustment.FOREFEITURE_ADJUSTMENT_JSP_FORM);
    }

    @RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
    public ModelAndView viewForfeitureAdjustmentApplication(@RequestParam("appNo") final String refranceNumber,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "taskName", required = false) final String taskName,
            final HttpServletRequest httpServletRequest, final Model model) {
        bindModel(httpServletRequest);
        ForfeitureModel fModel = this.getModel();
        try {
            fModel.setTaskId(actualTaskId);
            fModel.setServiceId(Long.valueOf(taskId));
            fModel.getWorkflowActionDto().setTaskId(actualTaskId);
            fModel.getWorkflowActionDto().setReferenceId(refranceNumber);
            ForfeitureAdjustmentDto forfeituredto = forfeitureAdjustmentService.getForfeitureDetailsByReferenceNo(refranceNumber, UserSession.getCurrent().getOrganisation().getOrgid());
            forfeituredto.setFormUrl(httpServletRequest.getServletPath());
            if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
                forfeituredto.setSaveMode(MainetConstants.WorkFlow.EventNames.INITIATOR);
            }
            fModel.setForfeitureDto(forfeituredto);
        } catch (Exception e) {
            logger.error("Exception occured while fetching Forfeiture Adjusment Form From WorkFlow:", e);
            fModel.addValidationError(fModel.getAppSession().getMessage(MainetConstants.ForfeitureAdjustment.EXCEPTION_OCCURED_WHILE_FETCHING));
        }
        return customResult(MainetConstants.ForfeitureAdjustment.FOREFEITURE_ADJUSTMENT_APPROVAL_FORM);
    }

    @RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
    public ModelAndView approveForfeitureAdjustmentApplication(final HttpServletRequest httpServletRequest) {
        this.bindModel(httpServletRequest);
        JsonViewObject respObj = null;
        ForfeitureModel fModel = this.getModel();
        try {
            ForfeitureAdjustmentDto forfeituredto = fModel.getForfeitureDto();

            String decision = fModel.getWorkflowActionDto().getDecision();
            Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            String refranceNumber = fModel.getWorkflowActionDto().getReferenceId();
            int langId = UserSession.getCurrent().getLanguageId();

            String[] data = refranceNumber.split(MainetConstants.WINDOWS_SLASH);
            Long applicationId = Long.valueOf(data[1].toString());
            Long forfeitureId = Long.valueOf(data[2].toString());

            forfeituredto.setOrgId(orgId);
            forfeituredto.setRefNumber(refranceNumber);
            forfeituredto.setApplicationId(applicationId);
            forfeituredto.setLangId(Long.valueOf(langId));
            forfeituredto.setfIdn(Long.valueOf(forfeitureId));

            boolean flag = fModel.callWorkflow(UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname());
            if (flag) {
                if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                    respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_APPROVED));
                } else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
                    respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_REJECTED));
                } else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
                    respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_SENDBACK));
                } else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SUBMITTED)) {
                    respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_SUBMITTED));
                }
            } else {
                respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE));
            }
        } catch (Exception e) {
            logger.error("Exception occured while saving Forfeiture Adjusment Form in WorkFlow:", e);
            respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE_WITH_EXCEPTION));
        }
        return jsonResult(respObj);
    }

}
