package com.abm.mainet.water.ui.controller;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;

@Primary @Controller
@RequestMapping("/MsRemark.html")
public class MsRemarkController extends AbstractFormController<NewWaterConnectionFormModel> {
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
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("MsRemarkBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView msRemark(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        NewWaterConnectionFormModel model = this.getModel();
        Organisation orgid = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId,
                        orgid.getOrgid()));
        model.setSlumNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), orgid).getLookUpCode());
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        model.setSiteAddress(this.getModel().getCsmrInfo().getAddress().getCsAddressLine1());
        String serviceShrtName=serviceMasterService.fetchServiceShortCode(Long.valueOf(taskId), orgid.getOrgid());
        this.getModel().setServiceShrtName(serviceShrtName);
        model.setLinkDetails(
                waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), orgid));
        model.setDocumentList(
                iChecklistVerificationService.getDocumentUploadedByRefNo(MainetConstants.SITE_MAP + applicationId,
                        orgid.getOrgid()));
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachWaterConnectionData")
    public @ResponseBody TbKLinkCcnDTO searchWaterBillRecords(
            final HttpServletRequest httpServletRequest, @RequestParam("csCcn") String connectionNo) {
        bindModel(httpServletRequest);
        TbKLinkCcnDTO result = waterService.fetchConnectionDetails(connectionNo, UserSession.getCurrent().getOrganisation());
        return result;
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveMsRemark")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        if (model.validateMsRemark()) {
            UserSession session = UserSession.getCurrent();

            waterService.saveExistingConnectionDetail(model.getLinkDetails(), model.getCsmrInfo().getCsIdn(),
                    session.getOrganisation().getOrgid(), session.getEmployee().getEmpId(), model.getSiteAddress(),
                    model.getCsmrInfo().getApmApplicationId(), model.getServiceId());

            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Ms Remark added.");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("MsRemark", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

}
