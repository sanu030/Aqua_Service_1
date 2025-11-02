package com.abm.mainet.water.ui.controller;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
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
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping("/NoDuesUploadSiteMap.html")
public class NoDuesUploadSiteMapController extends AbstractFormController<NoDuesFormModel> {

    @Autowired
    private WaterCommonService waterCommonService;

    @Autowired
    private NoDuesService noDueService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private IFileUploadService fileUpload;

    @Autowired
    private ProcessOneService processOneService;

    @RequestMapping(params = "showDetails", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView uploadSiteMap(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        Organisation org = new Organisation();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        org.setOrgid(orgId);
        fileUpload.sessionCleanUpForFileUpload();
        NoDuesFormModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setApmApplicationId(applicationId);

        model.setProcessOneDTO(processOneService.getProcessOneData(applicationId.toString()));
        if(model.getProcessOneDTO()!=null)
        model.getProcessOneDTO().setWardName(UserSession.getCurrent().getEmployee().getTbLocationMas().getLocNameEng());

        setApplicantData(applicationId, orgId, model);
        getAllRemarksFromWorkFlow(applicationId);
        getAllRemarksFromWorkFlowForFpLetter(applicationId);
        model.setProcessLevelVisible("NoDuesUploadSiteMap");
        if (flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("NoDuesUploadSiteMapFormBase");
        }
        return defaultResult();
    }

    public void getAllRemarksFromWorkFlow(Long applicationId) {
        List<Object[]> remarks = waterCommonService.getAllCommentsFromWorkFlowByApplicationNo(applicationId);
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (!data[0].toString().equals(MainetConstants.WorkFlow.Decision.PENDING)) {
                    this.getModel().getRemarkList().add(data[1].toString());
                    this.getModel().getDesgnNameList().add(data[2].toString());
                }
            }
        }
    }
    
    public void getAllRemarksFromWorkFlowForFpLetter(Long applicationId) {
        List<Object[]> remarks = waterCommonService.getAllCommentsFromWorkFlowByRefNo(applicationId.toString());
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (!data[0].toString().equals(MainetConstants.WorkFlow.Decision.PENDING)) {
                    this.getModel().getRemarkList2().add(data[1].toString());
                    this.getModel().getDesgnNameList2().add(data[2].toString());
                }
            }
        }
    }

    private void setApplicantData(final Long applicationId, Long orgId, NoDuesFormModel model) {
        NoDuesRequestDTO reqDto = noDueService.getNoDuesDetailsByApplicationId(applicationId.toString(), orgId);
        model.setNoDuesDto(reqDto);

        reqDto.getPlanDetails().forEach(tr -> {
            if (tr.getFlag().equals("MAIN")) {
                model.setMainDto(tr);
            } else if (tr.getFlag().equals("EWCR")) {
                model.getResPlanDetails().add(tr);
                model.setEscOrEwc("EWC");
            } else if (tr.getFlag().equals("EWCNR")) {
                model.getNonResPlanDetails().add(tr);
                model.setEscOrEwc("EWC");
            } else if (tr.getFlag().equals("ESC")) {
                model.getEscPlanDetails().add(tr);
                model.setEscOrEwc("ESC");
            }
        });

        reqDto.getConnDetails().forEach(tr -> {
            if (tr.getFlag().equals("METERED")) {
                model.getMeteredConnDetails().add(tr);
            } else if (tr.getFlag().equals("UNMETERED")) {
                model.getUnMeteredConnDetails().add(tr);

            }
        });
        model.setApplicantDetailDto(reqDto.getApplicantDetailDto());

        String fullAddress = replaceNull(model.getApplicantDetailDto().getApmPostalAddress1()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress2()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress3()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress4());

        model.setSiteAddress(fullAddress);
        if(model.getProcessOneDTO()!=null)
        model.getProcessOneDTO().setSiteAddress(fullAddress);
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
                UserSession.getCurrent().getOrganisation().getOrgid())));
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveSiteMap")
    public ModelAndView saveUploadedSiteMap(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();

        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();

        if (model.validateCheckerAction()) {

            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {

                Date date = new Date();
                if (model.getProcessOneDTO().getNsConProc1() == null || model.getProcessOneDTO().getNsConProc1() <= 0) {
                    model.getProcessOneDTO().setIdnNo(model.getNoDuesDto().getApplicationId().toString());
                    model.getProcessOneDTO().setCreatedBy(empId);
                    model.getProcessOneDTO().setCreatedDate(date);
                    model.getProcessOneDTO().setOrgId(orgId);
                    model.getProcessOneDTO().setLgIpMac(macAddress);
                    model.getProcessOneDTO().setIsDeleted(MainetConstants.FlagN);
                } else {
                    model.getProcessOneDTO().setUpdatedBy(empId);
                    model.getProcessOneDTO().setUpdatedDate(date);
                    model.getProcessOneDTO().setLgIpMacUpd(macAddress);
                }

                noDueService.uploadSiteMap(model.getProcessOneDTO(), orgId,
                        empId,
                        model.getNoDuesDto().getApplicationId(), model.getServiceId());

            }
            waterCommonService.updateWorkFlow(orgId,
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Site map uploaded.");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NoDuesUploadSiteMap", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = "noDuesUploadSiteMap")
    public ModelAndView noDuesUploadSiteMap(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        model.setProcessOneDTO(processOneService.getProcessOneData(String.valueOf(model.getApmApplicationId())));
        model.setViewMode(MainetConstants.FlagN);
        return new ModelAndView("NoDuesUploadSiteMap", "command", model);
    }

}
