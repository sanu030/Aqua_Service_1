package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.dao.ICFCApplicationMasterDAO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.LoiDetail;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;
import com.abm.mainet.water.dto.ConnectionRestorationDTO;
import com.abm.mainet.water.dto.RTSCommonDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.RTSModel;

@Controller
@RequestMapping(value = { "/ConnectionRestorationServiceAOApproval.html", "/ConnectionRestorationChallanApproval.html",
        "/ConnectionRestorationServiceCompliance.html", "/ConnectionRestorationServicefinalApproval.html" })
public class ConnectionRestorationApprovalController extends AbstractFormController<RTSModel> {
	private static Logger log = Logger.getLogger(ConnectionRestorationApprovalController.class);

    @Autowired
    private ServiceMasterService serviceMaster;

    @Autowired
    private RTSService rTSService;

    @Resource
    private IFileUploadService fileUpload;

    @Resource
    private NewWaterConnectionService newWaterConnectionService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private WaterCommonService waterCommonService;
    
    @Autowired
    private ICFCApplicationMasterDAO iCFCApplicationMasterDAO;

    @Autowired
    private IWorkflowRequestService workflowRequestService;
    
    @Autowired
    private CommonService commonService;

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

        RTSRequestDTO reqDTO = rTSService.getConnectionRestorationApplicationData(applicationId, orgId);
        model.setRequestRTSDto(reqDTO);
        model.setAttachmentList(iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
                UserSession.getCurrent().getOrganisation().getOrgid()));

        /*
         * if(reqDTO.getRtsDto().getDocumentPath()!=null && !reqDTO.getRtsDto().getDocumentPath().isEmpty()) { DocumentDetailsVO
         * doc = new DocumentDetailsVO(); doc.setUploadedDocumentPath(reqDTO.getRtsDto().getDocumentPath());
         * doc.setAttachmentId(1L); doc.setDocumentType("HCB_APPROVED_DOCUMENT"); doc.setDocumentName("HCB_APPROVED_DOCUMENT");
         * model.getCheckList().add(doc); }
         */

        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);

        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);

        getAllRemarksFromWorkFlow(applicationId);

        if (request.getRequestURI().contains("ConnectionRestorationChallanApproval.html")) {
            return customDefaultMyResult("ConnectionRestorationChallanApproval");
        } else if (request.getRequestURI().contains("ConnectionRestorationServiceCompliance.html")) {
            model.setViewMode(MainetConstants.FlagY);
            return customDefaultMyResult("ConnectionRestorationComplainceApproval");
        } else if (request.getRequestURI().contains("ConnectionRestorationServicefinalApproval.html")) {
            return customDefaultMyResult("ConnectionRestorationFinalApproval");
        } else {
            return customDefaultMyResult("ConnectionRestorationApproval");
        }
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

    @RequestMapping(method = RequestMethod.POST, params = "aoApprovedApplication")
    public ModelAndView approvedApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        RTSModel model = getModel();
        String approvalFlag = MainetConstants.FlagH;
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();

        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            updateData(model, approvalFlag, empId, macAddress, orgId);

        } else if (model.getWorkflowActionDto().getDecision()
                .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            updateData(model, approvalFlag, empId, macAddress, orgId);
        }
        waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
        model.setSuccessMessage("Your action saved successfully");
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));

    }

    @RequestMapping(method = RequestMethod.POST, params = "complainceApprovedApplication")
    public ModelAndView complainceApprovedApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        RTSModel model = getModel();
        String approvalFlag = MainetConstants.FlagH;
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();

        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.CONNECTION_RESTORATION_SERVICE, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceMaster(service);
        model.getRequestRTSDto().setOrgId(orgId);
        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            updateData(model, approvalFlag, empId, macAddress, orgId);
        } else if (model.getWorkflowActionDto().getDecision()
                .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            updateData(model, approvalFlag, empId, macAddress, orgId);
        }
        rTSService.uploadAndSaveDocument(model.getRequestRTSDto(), "DOCUMENT");
        waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
        
        TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(
				model.getApmApplicationId(), model.getRequestRTSDto().getOrgId());

		if (null != applicationMaster.getAapleSarkarId()) {
			try {
				WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(
						model.getApmApplicationId(), null,
						UserSession.getCurrent().getOrganisation().getOrgid());
				if (workflowRequest.getStatus().equalsIgnoreCase("CLOSED")) {
					log.info("Status Closed need to update status for" + model.getApmApplicationId());
					if(model.getWorkflowActionDto().getComments() == null) {
						model.getWorkflowActionDto().setComments(MainetConstants.WorkFlow.Decision.REJECTED);
					}
					commonService.updateAapleSarakarBeforeApproval(String.valueOf(model.getApmApplicationId()),
							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(model.getServiceMaster().getSmServiceDuration()), model.getWorkflowActionDto().getComments());
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
        model.setSuccessMessage("Your action saved successfully");
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));

    }

    @RequestMapping(method = RequestMethod.POST, params = "finalApprovedApplication")
    public ModelAndView finalApprovedApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        RTSModel model = getModel();
        String approvalFlag = MainetConstants.FlagH;
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.CONNECTION_RESTORATION_SERVICE, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceMaster(service);
        model.getRequestRTSDto().setOrgId(orgId);
        
        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            updateData(model, approvalFlag, empId, macAddress, orgId);

        } else if (model.getWorkflowActionDto().getDecision()
                .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            updateData(model, approvalFlag, empId, macAddress, orgId);
        }
        rTSService.uploadAndSaveDocument(model.getRequestRTSDto(), "DOCUMENT");
        waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
        
        TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(
				model.getApmApplicationId(), model.getRequestRTSDto().getOrgId());

		if (null != applicationMaster.getAapleSarkarId()) {
			try {
				WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(
						model.getApmApplicationId(), null,
						UserSession.getCurrent().getOrganisation().getOrgid());
				if (workflowRequest.getStatus().equalsIgnoreCase("CLOSED")) {
					log.info("Status Closed need to update status for" + model.getApmApplicationId());
					if(model.getWorkflowActionDto().getComments() == null) {
						model.getWorkflowActionDto().setComments(MainetConstants.WorkFlow.Decision.REJECTED);
					}
					commonService.updateAapleSarakarAfterApproval(String.valueOf(model.getApmApplicationId()),
							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(model.getServiceMaster().getSmServiceDuration()), model.getWorkflowActionDto().getComments());
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
        model.setSuccessMessage("Your action saved successfully");
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));

    }

    @RequestMapping(method = RequestMethod.POST, params = "challanApprovalApplication")
    public ModelAndView finalApprovalApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        RTSModel model = getModel();
        String approvalFlag = null;
        // String requestUrl = httpServletRequest.getRequestURL().toString();
        // String contextPath = httpServletRequest.getContextPath();

        // model.getRequestRTSDto().setDirPath(requestUrl.substring(0, requestUrl.indexOf(contextPath) + contextPath.length()));
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.CONNECTION_RESTORATION_SERVICE, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceMaster(service);
        model.getRequestRTSDto().setOrgId(orgId);
        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            model.getRequestRTSDto().getConnRestorationDTO().setApprovedBy(empId);
            model.getRequestRTSDto().getConnRestorationDTO().setApprovedDate(new Date());
            updateData(model, approvalFlag, empId, macAddress, orgId);            
            ReceivableDemandEntryDTO bill = rTSService.saveGenerateSuppBill(model.getRequestRTSDto(), approvalFlag);
            
            List<LoiDetail> loiDetails = new ArrayList<>(0);            
                LoiDetail loi = new LoiDetail();
                loi.setIsApprovalLetterGenerationApplicable(true);
                loi.setIsComplianceApplicable(true);
                loi.setLoiPaymentApplicable(true);                
                loi.setIsForm32Applicable(false);
                loi.setLoiNumber(bill.getApplicationId()+MainetConstants.operator.FORWARD_SLACE+model.getRequestRTSDto().getConnRestorationDTO().getConnRestId()+MainetConstants.operator.FORWARD_SLACE+bill.getBillNo());
                loiDetails.add(loi);
            
            model.getWorkflowActionDto().setLoiDetails(loiDetails);
        } else if (model.getWorkflowActionDto().getDecision()
                .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            updateData(model, approvalFlag, empId, macAddress, orgId);
        }
        waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
        
        TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(
				model.getApmApplicationId(), model.getRequestRTSDto().getOrgId());

		if (null != applicationMaster.getAapleSarkarId()) {
			try {
				WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(
						model.getApmApplicationId(), null,
						UserSession.getCurrent().getOrganisation().getOrgid());
				if (workflowRequest.getStatus().equalsIgnoreCase("CLOSED")) {
					log.info("Status Closed need to update status for" + model.getApmApplicationId());
					if(model.getWorkflowActionDto().getComments() == null) {
						model.getWorkflowActionDto().setComments(MainetConstants.WorkFlow.Decision.REJECTED);
					}
					commonService.updateAapleSarakarBeforeApproval(String.valueOf(model.getApmApplicationId()),
							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(model.getServiceMaster().getSmServiceDuration()), model.getWorkflowActionDto().getComments());
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
        model.setSuccessMessage("Your action saved successfully");
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));

    }

    private void updateData(RTSModel model, String approvalFlag, final Long empId, final String macAddress, final Long orgId) {
        RTSCommonDTO rtsDto = model.getRequestRTSDto().getRtsDto();
        rtsDto.setOrgId(orgId);
        rtsDto.setUpdatedBy(empId);
        rtsDto.setUpdatedDate(new Date());
        rtsDto.setIsDeleted(MainetConstants.FlagN);
        rtsDto.setLgIpMacUpd(macAddress);
        model.getRequestRTSDto().setEmpId(empId);
        model.getRequestRTSDto().setUserId(empId);
        ConnectionRestorationDTO connResDTO = model.getRequestRTSDto().getConnRestorationDTO();

        connResDTO.setUpdatedBy(empId);
        connResDTO.setUpdatedDate(new Date());
        connResDTO.setLgIpMacUpd(macAddress);
        rTSService.updateConnectionRestorationApplication(model.getRequestRTSDto(), approvalFlag);
    }

}
