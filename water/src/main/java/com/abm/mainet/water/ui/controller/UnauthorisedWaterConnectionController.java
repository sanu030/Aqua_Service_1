package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ComplaintWaterPressureDTO;
import com.abm.mainet.water.dto.RTSCommonDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.RTSModel;

@Controller
@RequestMapping("/UnauthorisedWaterConnection.html")
public class UnauthorisedWaterConnectionController extends AbstractFormController<RTSModel> {
	@Autowired
    private ServiceMasterService serviceMaster;
	
	@Autowired
	private RTSService rTSService;
	
	@Resource
    private NewWaterConnectionService newWaterConnectionService;
	
	@Autowired
	private WaterCommonService waterCommonService;
	
	@Resource
    private IFileUploadService fileUpload;
	
	@Autowired
    private IChecklistVerificationService iChecklistVerificationService;
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        final RTSModel model = this.getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.UNAUTHORISED_WATER_CONNECTION, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceName(service.getSmShortdesc());
        final Long deptId = service.getTbDepartment().getDpDeptid();
        model.getRequestRTSDto().setServiceId(service.getSmServiceId());
        model.getRequestRTSDto().setDeptId(deptId);
        model.getRequestRTSDto().setOrgId(orgId);
        
      
		final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId);
		if (locationList != null && !locationList.isEmpty()) {
			model.setLocation(new ArrayList<>());
			locationList.forEach(loc -> {
				LookUp locDto = new LookUp();
				locDto.setLookUpId(loc.getLocId());
				locDto.setDescLangFirst(loc.getLocNameEng());
				locDto.setDescLangSecond(loc.getLocNameReg());
				locDto.setLookUpCode(loc.getLocId().toString());
				model.getLocation().add(locDto);
			});
		}
        return new ModelAndView("UnauthorisedWaterConnection", MainetConstants.FORM_NAME, this.getModel());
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
	        rTSService.getCcnDetailsByCsCcn(model.getRequestRTSDto());
	        return new ModelAndView("UnauthorisedWaterConnectionForm", "command", model);
	    }

	 
	    @RequestMapping(method = RequestMethod.POST, params = "saveApplication")
	    public ModelAndView saveApplication(
	            final HttpServletRequest httpServletRequest) {
	        bindModel(httpServletRequest);
	        final RTSModel model = getModel();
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

	       // requestRTSDto.rtsDto.locationId
	        rTSService.saveComaplaintWaterPressureApplication(model.getRequestRTSDto());
	        model.setSuccessMessage("Your action saved successfully . your application no is : "
	                + model.getRequestRTSDto().getRtsDto().getApplicationId());
	        return jsonResult(JsonViewObject.successResult(model
	                .getSuccessMessage()));

	    }
	    
	    @RequestMapping(params = "sendSmsEmail", method = RequestMethod.POST)
	    public ModelAndView sendSMSEmailToCitizen(final HttpServletRequest request) {
	        bindModel(request);
	        RTSModel model = this.getModel();
	        /*
	         * UserSession session = UserSession.getCurrent();
	         * model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.SEND_BACK);// Explicitly SEND BACK to one
	         * step back model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
	         * model.getWorkflowActionDto().setForwardToEmployee(session.getEmployee().getEmpId().toString());
	         * model.getWorkflowActionDto().setEmpId(session.getEmployee().getEmpId());
	         * model.getWorkflowActionDto().setComments(model.getWorkflowActionDto().getComments()); if
	         * (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
	         * noDueService.NoDuesHcbVerificationRejectionNotification(model.getNoDuesDto(),
	         * UserSession.getCurrent().getOrganisation(), session.getEmployee().getEmpId(),
	         * model.getWorkflowActionDto().getComments()); } //due to in bpm side Application already goes in reserved state and only
	         * that actual owner only perform any activity on this application ; so explicitly find actualOwner and set it Long
	         * actualOwner = waterCommonService.getActualOwnerByTaskId(model.getWorkflowActionDto().getTaskId()); if(actualOwner
	         * !=null){ session.getEmployee().setEmpId(actualOwner); }
	         * waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),
	         * model.getWorkflowActionDto(), model.getServiceId()); model.setSuccessMessage("Your Action Saved SuccessFuly");
	         */
	        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));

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

	        RTSRequestDTO reqDTO = rTSService.getComplaintWaterPressureAppData(applicationId, orgId);
	        model.setRequestRTSDto(reqDTO);
	        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
	                UserSession.getCurrent().getOrganisation().getOrgid())));
	        getAllRemarksFromWorkFlow(applicationId);
	        return customDefaultMyResult("UnauthorisedWaterConnectionFirstApproval");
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
	        UserSession session = UserSession.getCurrent();
	        final Long empId = session.getEmployee().getEmpId();
	        final String macAddress = session.getEmployee().getEmppiservername();
	        final Long orgId = session.getOrganisation().getOrgid();

	        /*if ( model.validateCheckerAction() true) {*/
	            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {

	                RTSCommonDTO rtsDto = model.getRequestRTSDto().getRtsDto();

	                rtsDto.setOrgId(orgId);
	                rtsDto.setUpdatedBy(empId);
	                rtsDto.setUpdatedDate(new Date());
	                rtsDto.setIsDeleted(MainetConstants.FlagN);
	                rtsDto.setLgIpMacUpd(macAddress);
	                model.getRequestRTSDto().setEmpId(empId);
	                model.getRequestRTSDto().setUserId(empId);
	                model.getRequestRTSDto().setServiceShortCode(serviceMaster.fetchServiceShortCode(model.getServiceId(),orgId));
	               
	                

	                ComplaintWaterPressureDTO complaintDto = model.getRequestRTSDto().getComplaintWPDTO();
	                complaintDto.setOrgId(orgId);
	                complaintDto.setCreatedBy(empId);
	                complaintDto.setCreatedDate(new Date());
	                complaintDto.setIsDeleted(MainetConstants.FlagN);
	                complaintDto.setLgIpMac(macAddress);


	                rTSService.updateComplaintWaterPressureAppData(model.getRequestRTSDto(),null);

	                /*
	                 * if (model.getRequestRTSDto().getRtsDto().getFinalRemark().isEmpty()) {
	                 * model.getWorkflowActionDto().setComments(CommonMasterUtility.getCPDDescription(
	                 * model.getRequestRTSDto().getRtsDto().getRemarkId(), PrefixConstants.D2KFUNCTION.ENGLISH_DESC, orgId)); } else {
	                 * model.getWorkflowActionDto().setComments(model.getRequestRTSDto().getRtsDto().getFinalRemark()); }
	                 */

	            } else if (model.getWorkflowActionDto().getDecision()
	                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
	                model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
	            }
	            waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(),
	                    model.getServiceId());
	            model.setSuccessMessage("Your action saved successfully");
	            return jsonResult(JsonViewObject.successResult(model
	                    .getSuccessMessage()));
	       /* } else {
	            ModelAndView mv = new ModelAndView("DisconnectWaterConnectionApproval", "command", model);
	            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	            return mv;
	        }*/
	    }
}
