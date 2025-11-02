package com.abm.mainet.water.ui.controller;

import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;

@Primary @Controller
@RequestMapping("/UploadSiteMap.html")
public class UploadSiteMapController extends AbstractFormController<NewWaterConnectionFormModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private IFileUploadService fileUpload;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @Autowired
    private ServiceMasterService serviceMaster;
    
    @Autowired
    private AutoDcrRequestService adcrService;

    @RequestMapping(params = "showDetails", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView uploadSiteMap(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        Organisation org = new Organisation();
        Long orgId=UserSession.getCurrent().getOrganisation().getOrgid();
        org.setOrgid(orgId);
        fileUpload.sessionCleanUpForFileUpload();
        NewWaterConnectionFormModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId,
                        UserSession.getCurrent().getOrganisation().getOrgid()));
        model.setSiteAddress(this.getModel().getCsmrInfo().getAddress().getCsAddressLine1());
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        model.setSlumNonSlum(CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        setAutoDCRDocuments(Long.valueOf(taskId), orgId, applicationId);
        getAllRemarksFromWorkFlow(applicationId);
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("UploadSiteMapBase");
        }
        return defaultResult();
    }
    
    private void setAutoDCRDocuments(Long serviceId,Long orgId, Long applicationId) {
        String serviceShrtName=serviceMaster.fetchServiceShortCode(serviceId, orgId);
        this.getModel().setServiceShrtName(serviceShrtName);
        if(MainetConstants.NewWaterServiceConstants.AUTODCR.equals(this.getModel().getServiceShrtName())) {
        List<DocumentDetailsVO> docList=adcrService.getByApplicationId(applicationId);
        this.getModel().setCheckListForPreview(docList);
        }
        
    }
    
    private void getAllRemarksFromWorkFlow(Long applicationId) {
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

    @RequestMapping(method = RequestMethod.POST, params = "saveSiteMap")
    public ModelAndView saveUploadedSiteMap(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        if (model.validateSiteMap()) {
            UserSession session = UserSession.getCurrent();
            waterService.uploadSiteMap(session.getOrganisation().getOrgid(),
                    session.getEmployee().getEmpId(), model.getCsmrInfo(), model.getWorkflowActionDto(),
                    model.getServiceId());
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Site map uploaded.");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("UploadSiteMap", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }
}
