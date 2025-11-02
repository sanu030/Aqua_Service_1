package com.abm.mainet.water.ui.controller;

import java.util.List;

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
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.RTSModel;

@Controller
@RequestMapping("/PrepareWaterBillServiceApproval.html")
public class PrepareWaterBillApprovalController extends AbstractFormController<RTSModel> {

    @Autowired
    private RTSService rTSService;

    @Autowired
    private WaterCommonService waterCommonService;
    
    @Resource
    private IFileUploadService fileUpload;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    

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

        RTSModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));

        model.setApmApplicationId(applicationId);

        RTSRequestDTO reqDTO = rTSService.getRTSapplicationData(applicationId, orgId);
        model.setRequestRTSDto(reqDTO);
        model.setAttachmentList(iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
                UserSession.getCurrent().getOrganisation().getOrgid()));
        if(reqDTO.getRtsDto().getDocumentPath()!=null && !reqDTO.getRtsDto().getDocumentPath().isEmpty()) {
        DocumentDetailsVO doc = new DocumentDetailsVO();
        doc.setUploadedDocumentPath(reqDTO.getRtsDto().getDocumentPath());
        doc.setAttachmentId(1L);
        doc.setDocumentType("BILL_COPY");
        doc.setDocumentName("BILL_COPY");
        model.getCheckList().add(doc);
        }
        getAllRemarksFromWorkFlow(applicationId);
        model.setApprovedBy(UserSession.getCurrent().getEmployee().getDesignation().getDsgdescription());

        return new ModelAndView("PrepareWaterBillApproval");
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

}
