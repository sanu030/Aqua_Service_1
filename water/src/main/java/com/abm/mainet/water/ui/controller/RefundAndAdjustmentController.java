package com.abm.mainet.water.ui.controller;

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
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.service.IRefundAndAdjustmentService;
import com.abm.mainet.water.ui.model.RefundAndAdjustmentModel;

/**
 * @author satish.kadu
 *
 */
@Primary @Controller
@RequestMapping("/RefundAndAdjustment.html")
public class RefundAndAdjustmentController extends AbstractFormController<RefundAndAdjustmentModel> {
    private static final Logger LOGGER = Logger.getLogger(RefundAndAdjustmentController.class);

    @Autowired
    private IRefundAndAdjustmentService refundAndAdjustmentService;

    /**
     * @param httpServletRequest
     * @return Render the Refund and adjustment Application Form
     */
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        RefundAndAdjustmentModel model = this.getModel();
        return new ModelAndView(MainetConstants.Water.REFUND_AND_ADJUSTMENT, MainetConstants.FORM_NAME, model);
    }

    /**
     * @param httpServletRequest
     * @param conNo
     * @return fetching the ccn details and it's deposit details
     */
    @RequestMapping(method = RequestMethod.POST, params = MainetConstants.Water.GET_OUTSTANDING_BILL_FOR_REFUND)
    public ModelAndView getOutstandingBills(final HttpServletRequest httpServletRequest, @RequestParam("conNo") String conNo) {
        UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        bindModel(httpServletRequest);
        final RefundAndAdjustmentModel refundAndAdjustmentModel = getModel();
        //Added to handle Exception
        try {
            if (!refundAndAdjustmentService.isRefundAdjustmentApprovalPendingOfCCN(conNo)) {
                RefundAndAdjustmentDTO refundAdjustDto = refundAndAdjustmentService.getOutStandingBillDetails(conNo, orgId, session.getEmployee().getTbLocationMas().getLocId());
                if (refundAdjustDto == null) {
                    refundAndAdjustmentModel.addValidationError(ApplicationSession.getInstance().getMessage(MainetConstants.Water.NO_RECORD_FOUND_CCN));
                } else {
                    refundAndAdjustmentModel.setRefundAndAdjustmentDTO(refundAdjustDto);
                }
            } else {
                refundAndAdjustmentModel.addValidationError(ApplicationSession.getInstance().getMessage(MainetConstants.Water.PENDING_REFUND_ADJUSTMENT_APPROVAL) + conNo);
            }
        } catch (Exception e) {
            LOGGER.error("Exception Occured While Fetching the CCN Number Details For Refund and Adjustment :", e);
            refundAndAdjustmentModel.addValidationError(ApplicationSession.getInstance().getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_EXCEPTION_WHILE_FETCHING_CCN_DETAILS));
        }
        return customResult(MainetConstants.Water.REFUND_AND_ADJUSTMENT_VALIDN);
    }

    @RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
    public ModelAndView viewRefundAndAdjustmentApplication(@RequestParam("appNo") final String referenceNumber,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "taskName", required = false) final String taskName,
            final HttpServletRequest httpServletRequest, final Model model) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        RefundAndAdjustmentModel rModel = this.getModel();
        UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        try {
            rModel.setTaskId(actualTaskId);
            rModel.setServiceId(Long.valueOf(taskId));
            rModel.getWorkflowActionDto().setTaskId(actualTaskId);
            rModel.getWorkflowActionDto().setReferenceId(referenceNumber);
            RefundAndAdjustmentDTO refundAdjustDto = refundAndAdjustmentService.getRefundAndAdjustmentDetailsByReferenceNo(referenceNumber, orgId, session.getEmployee().getTbLocationMas().getLocId());
            refundAdjustDto.setFormUrl(httpServletRequest.getServletPath());
            if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
                refundAdjustDto.setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.INITIATOR);
            }
            rModel.setRefundAndAdjustmentDTO(refundAdjustDto);
        } catch (Exception e) {
            LOGGER.error("Exception occured while fetching Refund and Adjusment Form From WorkFlow:", e);
            rModel.addValidationError(rModel.getAppSession().getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_EXCEPTION_WHILE_FETCHING));
        }
        return customResult(MainetConstants.Water.REFUND_AND_ADJUSTMENT_VIEW);
    }

    @RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
    public ModelAndView approvalOfRefundAndAdjustmentApplication(final HttpServletRequest httpServletRequest) {
        this.bindModel(httpServletRequest);
        JsonViewObject respObj = null;
        RefundAndAdjustmentModel rModel = this.getModel();
        try {
            RefundAndAdjustmentDTO refundAdjustDto = rModel.getRefundAndAdjustmentDTO();
            UserSession session = UserSession.getCurrent();
            Employee emp = session.getEmployee();
            Long orgId = session.getOrganisation().getOrgid();
            int langId = session.getLanguageId();

            String decision = rModel.getWorkflowActionDto().getDecision();
            String referenceNumber = rModel.getWorkflowActionDto().getReferenceId();

            // referenceNumber = CCN Number/csId/raId
            String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
            Long csId = Long.valueOf(data[1].toString());
            Long raId = Long.valueOf(data[2].toString());

            refundAdjustDto.setOrgId(orgId);
            refundAdjustDto.setRefNumber(referenceNumber);
            refundAdjustDto.setCsId(csId);
            refundAdjustDto.setLangId(Long.valueOf(langId));
            refundAdjustDto.setRaId(raId);
            refundAdjustDto.setLocId(emp.getTbLocationMas().getLocId());
            refundAdjustDto.setLgIpMacUpd(emp.getEmppiservername());

            boolean flag = rModel.callWorkflow(emp.getDesignation().getDsgshortname());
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
            LOGGER.error("Exception occured while saving Refund Adjusment Form in WorkFlow:", e);
            respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE_WITH_EXCEPTION));
        }
        return jsonResult(respObj);
    }

}
