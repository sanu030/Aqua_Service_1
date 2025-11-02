package com.abm.mainet.water.ui.controller;

import java.util.Date;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.EKYCUpdateDTO;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.EKYCUpdateModel;

@Controller
@RequestMapping("/EKYCUpdateApproval.html")
public class EKYCUpdateApprovalController extends AbstractFormController<EKYCUpdateModel> {

    @Autowired
    private RTSService rTSService;

    @Autowired
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();
        this.getModel().setSearchMode(MainetConstants.FlagY);
        return new ModelAndView("EKYCUpdateApprovalBase", MainetConstants.FORM_NAME, getModel());
    }
    
    @RequestMapping(method = { RequestMethod.POST }, params = "searchConnection")
    public ModelAndView searchDuplicateReceipt(@RequestParam("appId") Long appId, final HttpServletRequest request) {
        
        sessionCleanup(request);
        fileUpload.sessionCleanUpForFileUpload();
        bindModel(request);
        Organisation org = new Organisation();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        org.setOrgid(orgId);

        EKYCUpdateModel model = this.getModel();
        model.setApmApplicationId(appId);
        model.setSearchMode(MainetConstants.FlagY);
        EKYCUpdateDTO reqDTO = rTSService.getCcnDetailsByAppId(appId, orgId);
        if(reqDTO==null) {
            model.addValidationError("No Record Found For Given Application Number");
        }else {
            model.seteKycDto(reqDTO);
            model.setAttachmentList(iChecklistVerificationService.findAttachmentsForAppId(appId, null,
                    UserSession.getCurrent().getOrganisation().getOrgid()));

        }        
        return new ModelAndView("EKYCUpdateApproval", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView uploadSiteMap(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId, @RequestParam("taskName") final String taskName,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        fileUpload.sessionCleanUpForFileUpload();
        bindModel(request);
        Organisation org = new Organisation();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        org.setOrgid(orgId);

        EKYCUpdateModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));

        model.setApmApplicationId(applicationId);
        model.setSearchMode(MainetConstants.FlagN);
        EKYCUpdateDTO reqDTO = rTSService.getCcnDetailsByAppId(applicationId, orgId);
        model.seteKycDto(reqDTO);

        model.setAttachmentList(iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
                UserSession.getCurrent().getOrganisation().getOrgid()));

        return new ModelAndView("EKYCUpdateApproval");
    }

    @RequestMapping(method = RequestMethod.POST, params = "finalApprovalApplication")
    public ModelAndView finalApprovalApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        EKYCUpdateModel model = getModel();

        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        model.setSearchMode(MainetConstants.FlagN);
        EKYCUpdateDTO rtsDto = model.geteKycDto();

        rtsDto.setOrgId(orgId);
        rtsDto.setUpdatedBy(empId);
        rtsDto.setUpdatedDate(new Date());
        rtsDto.setIsDeleted(MainetConstants.FlagN);
        rtsDto.setLgIpMacUpd(macAddress);
        rtsDto.setEmpId(empId);
        rtsDto.setUserId(empId);
        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            rTSService.updateKYC(rtsDto);
        } else if (model.getWorkflowActionDto().getDecision()
                .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
        } else if (model.getWorkflowActionDto().getDecision()
                .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
            rTSService.triggerRejectionNotification(rtsDto);
        }
        waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
        model.setSuccessMessage("Your action saved successfully");
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));
    }

}
