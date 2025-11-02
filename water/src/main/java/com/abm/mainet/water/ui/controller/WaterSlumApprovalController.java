package com.abm.mainet.water.ui.controller;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.WaterSlumMemberApprovalModel;

@Primary @Controller
@RequestMapping("/WaterSlumApprovalForm.html")
public class WaterSlumApprovalController extends AbstractFormController<WaterSlumMemberApprovalModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    TbMrdataService tbMrdataService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @RequestMapping(params = "showDetails", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView executeChangeOfOwner(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        Organisation org = new Organisation();
        Long orgId=UserSession.getCurrent().getOrganisation().getOrgid();
        org.setOrgid(orgId);
        WaterSlumMemberApprovalModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setCsmrInfo(waterCommonService.fetchApplicationForApproval(applicationId, UserSession.getCurrent().getOrganisation().getOrgid()));
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(model.getCsmrInfo().getLocId());
        model.setSupplyZoneList(wardWiseZone);
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        model.setSiteAddress(this.getModel().getCsmrInfo().getAddress().getCsAddressLine1());
        model.setSlumNonSlum(CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode()); 
        getAllRemarksFromWorkFlow(applicationId);
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("WaterSlumApprovalBase");
        }
        return defaultResult();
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


}
