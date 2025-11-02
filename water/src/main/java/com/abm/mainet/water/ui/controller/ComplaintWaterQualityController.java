package com.abm.mainet.water.ui.controller;

import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.ICFCApplicationMasterDAO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;
import com.abm.mainet.water.dto.ComplaintWaterPressureDTO;
import com.abm.mainet.water.dto.RTSCommonDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.RTSModel;


@Controller
@RequestMapping("/ComplaintWaterQuality.html")
public class ComplaintWaterQualityController extends AbstractFormController<RTSModel> {
	
	private static Logger log = Logger.getLogger(ComplaintWaterQualityController.class);
	
    @Autowired
    private ServiceMasterService serviceMaster;

    @Autowired
    private RTSService rTSService;

    @Resource
    private NewWaterConnectionService newWaterConnectionService;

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
        bindModel(httpServletRequest);
        final RTSModel model = this.getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.COMPLAINT_ABOUT_WATER_QUALITY, orgId);
        model.setServiceId(service.getSmServiceId());
        final Long deptId = service.getTbDepartment().getDpDeptid();
        model.getRequestRTSDto().setServiceId(service.getSmServiceId());
        model.getRequestRTSDto().setDeptId(deptId);
        model.getRequestRTSDto().setOrgId(orgId);
        return new ModelAndView("ComplaintWaterQuality", MainetConstants.FORM_NAME, this.getModel());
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
        return new ModelAndView("ComplaintWaterQualityForm", "command", model);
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
    
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));

    }

    @RequestMapping(params = "showDetails", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView uploadSiteMap(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId, @RequestParam("taskName") final String taskName,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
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
        getAllRemarksFromWorkFlow(applicationId);
        return customDefaultMyResult("ComplaintWaterQualityApproval");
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
        String approvalFlag = null;
        final RTSModel model = getModel();
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.COMPLAINT_ABOUT_WATER_QUALITY, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceMaster(service);
        model.getRequestRTSDto().setOrgId(orgId);
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {

                RTSCommonDTO rtsDto = model.getRequestRTSDto().getRtsDto();

                rtsDto.setOrgId(orgId);
                rtsDto.setUpdatedBy(empId);
                rtsDto.setUpdatedDate(new Date());
                rtsDto.setIsDeleted(MainetConstants.FlagN);
                rtsDto.setLgIpMacUpd(macAddress);
                rtsDto.setFinalRemark(getFinalRemark());
                model.getRequestRTSDto().setEmpId(empId);
                model.getRequestRTSDto().setUserId(empId);
                

                ComplaintWaterPressureDTO complaintDto = model.getRequestRTSDto().getComplaintWPDTO();
                complaintDto.setOrgId(orgId);
                complaintDto.setCreatedBy(empId);
                complaintDto.setCreatedDate(new Date());
                complaintDto.setIsDeleted(MainetConstants.FlagN);
                complaintDto.setLgIpMac(macAddress);


                rTSService.updateComplaintWaterPressureAppData(model.getRequestRTSDto(),approvalFlag);

     
            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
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
						if (model.getWorkflowActionDto().getComments() == null) {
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
    
    @RequestMapping(method = RequestMethod.POST, params = "finalApprovalApplication")
    public ModelAndView finalApprovalApplication(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        
        String approvalFlag = MainetConstants.FlagA;
        final RTSModel model = getModel();     
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.RTS.COMPLAINT_ABOUT_WATER_QUALITY, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceMaster(service);
        model.getRequestRTSDto().setOrgId(orgId);
        
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                RTSCommonDTO rtsDto = model.getRequestRTSDto().getRtsDto();

                rtsDto.setOrgId(orgId);
                rtsDto.setUpdatedBy(empId);
                rtsDto.setUpdatedDate(new Date());
                rtsDto.setIsDeleted(MainetConstants.FlagN);
                rtsDto.setLgIpMacUpd(macAddress);
                rtsDto.setFinalRemark(getFinalRemark());
                model.getRequestRTSDto().setEmpId(empId);
                model.getRequestRTSDto().setUserId(empId);
                
                model.getRequestRTSDto().getComplaintWPDTO().setUpdatedBy(empId);
                model.getRequestRTSDto().getComplaintWPDTO().setUpdatedDate(new Date());
                model.getRequestRTSDto().getComplaintWPDTO().setLgIpMacUpd(macAddress);
                rTSService.updateComplaintWaterPressureAppData(model.getRequestRTSDto(),approvalFlag);
                

            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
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
    					commonService.updateAapleSarakarAfterApproval(String.valueOf(model.getApmApplicationId()),
    							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(model.getServiceMaster().getSmServiceDuration()), model.getWorkflowActionDto().getComments());
    				}

    			} catch (Exception e) {
    				e.printStackTrace();
    			}
    		}
            model.setSuccessMessage("Your action saved successfully");
            return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
    
    }
    
    private String getFinalRemark() {
        final RTSModel model = getModel();
        
        final StringBuilder finalRemark = new StringBuilder("");
        Long count = 1l;            
        ComplaintWaterPressureDTO cmpltDto = model.getRequestRTSDto().getComplaintWPDTO();
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn1())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn1().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn2())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn2().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn3())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn3().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn4())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn4().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn5())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn5().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn6())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn6().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn7())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn7().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn8())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn8().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn9())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn9().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn10())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(ApplicationSession.getInstance().getMessage("RTS.CWQ.Condtn." +cmpltDto.getCondtn10().split("/")[1])).append("<br> ");
            count++;
        }
        if(StringUtils.isNotEmpty(cmpltDto.getCondtn11())) {
            finalRemark.append(count.toString()).append(MainetConstants.operator.DOT).append(cmpltDto.getAdc1()).append("<br> ");
            count++;
        }
        model.getRequestRTSDto().getRtsDto().setFinalRemark(finalRemark.toString());
        return finalRemark.toString();
        
    }
}
