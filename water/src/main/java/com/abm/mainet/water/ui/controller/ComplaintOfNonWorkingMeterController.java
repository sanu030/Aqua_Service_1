package com.abm.mainet.water.ui.controller;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dao.ICFCApplicationMasterDAO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.JsonViewObject;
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
@RequestMapping(value= {"/ComplaintOfNonWorkingMeterService.html","/ComplaintOfNonWorkingMeterServiceFinalApproval.html"})
public class ComplaintOfNonWorkingMeterController extends AbstractFormController<RTSModel> {
	
	private static Logger log = Logger.getLogger(ComplaintOfNonWorkingMeterController.class);

    @Autowired
    private ServiceMasterService serviceMaster;

    @Autowired
    private RTSService rTSService;

    @Resource
    private IFileUploadService fileUpload;

    @Resource
    private NewWaterConnectionService newWaterConnectionService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private WaterCommonService waterCommonService;
    
    @Autowired
    private ICFCApplicationMasterDAO iCFCApplicationMasterDAO;

    @Autowired
    private IWorkflowRequestService workflowRequestService;
    
    @Autowired
    private CommonService commonService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();
        bindModel(httpServletRequest);
        final RTSModel model = this.getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.COMPLAINT_OF_NONWORKING_METER, orgId);
        model.setServiceId(service.getSmServiceId());
        final Long deptId = service.getTbDepartment().getDpDeptid();
        model.getRequestRTSDto().setServiceId(service.getSmServiceId());
        model.getRequestRTSDto().setDeptId(deptId);
        model.getRequestRTSDto().setOrgId(orgId);
        return new ModelAndView("ComplaintOfNonWorkingMeter", MainetConstants.FORM_NAME, this.getModel());
    }

    private void setRequestApplicantDetails() {
        final RTSModel model = this.getModel();
        final RTSRequestDTO reqDTO = model.getRequestRTSDto();
        final RTSCommonDTO appDTO = model.getRequestRTSDto().getRtsDto();
        // reqDTO.setApplicationType(model.getCsmrInfo().getApplicantType());
        reqDTO.setmName(appDTO.getApplicantMiddleName());
        reqDTO.setfName(appDTO.getApplicantFirstName());
        reqDTO.setlName(appDTO.getApplicantLastName());
        reqDTO.setEmail(appDTO.getEmailId());
        reqDTO.setMobileNo(appDTO.getMobileNo());
        reqDTO.setTitleId(appDTO.getApplicantTitle());
        reqDTO.setSacNo(appDTO.getSacNo());
        reqDTO.setLangId((long) MainetConstants.DEFAULT_LANGUAGE_ID);
    }

    @RequestMapping(method = RequestMethod.POST, params = "getCcnDetails")
    public ModelAndView getCcnDetails(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        RTSModel model = this.getModel();
        model.setRequestRTSDto(rTSService.getCcnDetailsByCsCcn(model.getRequestRTSDto()));
        return new ModelAndView("ComplaintOfNonWorkingMeterForm", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveApplication")
    public ModelAndView saveApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final RTSModel model = getModel();

        /*
         * if (FileUploadUtility.getCurrent().getFileMap() == null || FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
         * model.addValidationError("please upload document"); return new ModelAndView("ComplaintOfNonWorkingMeterForm",
         * MainetConstants.FORM_NAME, this.getModel()); }
         */

        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();

        setRequestApplicantDetails();
        RTSCommonDTO rtsDto = model.getRequestRTSDto().getRtsDto();

        rtsDto.setOrgId(orgId);
        rtsDto.setCreatedBy(empId);
        rtsDto.setCreatedDate(new Date());
        rtsDto.setIsDeleted(MainetConstants.FlagN);
        rtsDto.setLgIpMac(macAddress);
        rtsDto.setServiceId(model.getRequestRTSDto().getServiceId());
        model.getRequestRTSDto().setEmpId(empId);
        model.getRequestRTSDto().setUserId(empId);

        rTSService.saveChangeOwnershipApplication(model.getRequestRTSDto());
        model.setSuccessMessage("Your action saved successfully . your application no is : "
                + model.getRequestRTSDto().getRtsDto().getApplicationId());
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));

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

        RTSModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));

        model.setApmApplicationId(applicationId);

        RTSRequestDTO reqDTO = rTSService.getConnectionRestorationApplicationData(applicationId, orgId);
        model.setRequestRTSDto(reqDTO);

        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);

        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);

        model.setAttachmentList(iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
                UserSession.getCurrent().getOrganisation().getOrgid()));

        getAllRemarksFromWorkFlow(applicationId);
        if (UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname().equals("HCB") ||
                (model.getRequestRTSDto().getConnRestorationDTO() != null && model.getRequestRTSDto().getConnRestorationDTO().getConnRestId()!=null) ) {
            model.setSaveMode(MainetConstants.FlagY);
        }
        if (request.getRequestURI().contains("ComplaintOfNonWorkingMeterServiceFinalApproval.html")) {
            model.setFinalApproval(true);
            return customDefaultMyResult("ComplaintOfNonWorkingMeterServiceFinalApproval");
        } else {
            return customDefaultMyResult("ComplaintOfNonWorkingMeterApproval");
        }

      
    }

    @RequestMapping(method = RequestMethod.POST, params = "validateSacNo")
    public @ResponseBody String validateSacNo(
            final HttpServletRequest httpServletRequest, @RequestParam("sacNo") String sacNo) {
        bindModel(httpServletRequest);
        String msg = newWaterConnectionService.validateSACNumber(sacNo,
                null);
        return msg;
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

    @RequestMapping(method = RequestMethod.POST, params = "approvedApplication")
    public ModelAndView approvedApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final RTSModel model = getModel();
        String approvalFlag = null;

        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.COMPLAINT_OF_NONWORKING_METER, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceMaster(service);
        RTSCommonDTO rtsDto = model.getRequestRTSDto().getRtsDto();
        model.getRequestRTSDto().setOrgId(orgId);
        rtsDto.setOrgId(orgId);
        rtsDto.setUpdatedBy(empId);
        rtsDto.setUpdatedDate(new Date());
        rtsDto.setIsDeleted(MainetConstants.FlagN);
        rtsDto.setLgIpMacUpd(macAddress);
        model.getRequestRTSDto().setEmpId(empId);
        model.getRequestRTSDto().setUserId(empId);
        ConnectionRestorationDTO connResDTO = model.getRequestRTSDto().getConnRestorationDTO();
        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            if(model.isFinalApproval()) {
                approvalFlag = MainetConstants.FlagY;
                String reportName ="";
                Long appId=this.getModel().getRequestRTSDto().getRtsDto().getApplicationId();
                if("Testing of Private Meter".equals(rtsDto.getFinalRemark())) {
                    reportName="PrivateMeterNotice";
                }else if("Testing of Municipal /AMR Meter".equals(rtsDto.getFinalRemark())) {
                    reportName="MuncipalMeterNotice";
                }else {
                    reportName="ReplaceMeterNotice"; 
                }
                rtsDto.setUwcComment(ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&appId="+ appId+"&__format=pdf");
                
            }
            if (connResDTO != null  && connResDTO.getConnRestId() != null) {               
                connResDTO.setUpdatedBy(empId);
                connResDTO.setUpdatedDate(new Date());
                connResDTO.setLgIpMacUpd(macAddress);
            }
            if (session.getEmployee().getDesignation().getDsgshortname().equals("HCB")) {
                approvalFlag = "HCB";
                connResDTO.setOrgId(orgId);
                connResDTO.setCreatedBy(empId);
                connResDTO.setCreatedDate(new Date());
                connResDTO.setIsDeleted(MainetConstants.FlagN);
                connResDTO.setLgIpMac(macAddress);
            }
            model.setRequestRTSDto(rTSService.saveCompaintOfNonWorkingMeterApps(model.getRequestRTSDto(), approvalFlag));
            rTSService.uploadAndSaveDocument(model.getRequestRTSDto(), "MMO");

        } else if (model.getWorkflowActionDto().getDecision()
                .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            if (session.getEmployee().getDesignation().getDsgshortname().equals("HCB")) {
                approvalFlag = "HCB";
                connResDTO.setOrgId(orgId);
                connResDTO.setCreatedBy(empId);
                connResDTO.setCreatedDate(new Date());
                connResDTO.setIsDeleted(MainetConstants.FlagN);
                connResDTO.setLgIpMac(macAddress);
            }
            model.setRequestRTSDto(rTSService.saveCompaintOfNonWorkingMeterApps(model.getRequestRTSDto(), approvalFlag));
            rTSService.uploadAndSaveDocument(model.getRequestRTSDto(), "MMO");
        }
        waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(),
                model.getServiceId());
        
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
		
        if(model.getRequestRTSDto().getChallanNo()!=null) {
            model.setSuccessMessage("Your action saved successfully and Supplementary Bill generated having Bill No:" + model.getRequestRTSDto().getChallanNo());
        }else {
            model.setSuccessMessage("Your action saved successfully");
        }
        
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));

    }
    
    @RequestMapping(params = "viewNotice", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String viewNotice(@RequestParam("report") String report, final HttpServletRequest request) {
        bindModel(request); 
        String reportName ="";
        Long appId=this.getModel().getRequestRTSDto().getRtsDto().getApplicationId();
        if("Testing of Private Meter".equals(report)) {
            reportName="PrivateMeterNotice";
        }else if("Testing of Municipal /AMR Meter".equals(report)) {
            reportName="MuncipalMeterNotice";
        }else {
            reportName="ReplaceMeterNotice"; 
        }
        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&appId="+ appId+"&__format=pdf";

    }

}
