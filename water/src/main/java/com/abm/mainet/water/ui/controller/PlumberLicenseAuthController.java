package com.abm.mainet.water.ui.controller;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.dao.ICFCApplicationMasterDAO;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.domain.WorkflowTask;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.service.IWorkFlowTypeService;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/PlumberLicenseAuth.html")
public class PlumberLicenseAuthController extends AbstractFormController<PlumberLicenseFormModel> {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlumberLicenseAuthController.class);

    @Autowired
    IWorkFlowTypeService iWorkFlowTypeService;

    @Autowired
    ServiceMasterService iServiceMasterService;

    @Autowired
    PlumberLicenseService plumberLicenseService;
    @Resource
    private IFileUploadService fileUpload;
    
    @Autowired
    private TbCfcApplicationMstService tbCfcApplicationMstService;
    
    @Autowired
    private ICFCApplicationMasterDAO iCFCApplicationMasterDAO;

    @Autowired
    private IWorkflowRequestService workflowRequestService;
    
    @Autowired
    private CommonService commonService;

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView executePlumberData(@RequestParam("appNo") final String appNo,
            @RequestParam("taskId") final String taskId, @RequestParam("refNo") final String refNo,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        PlumberLicenseFormModel model = this.getModel();
        fileUpload.sessionCleanUpForFileUpload();
        getModel().bind(request);
        if(!appNo.matches("[0-9]+")) {
        final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(refNo, UserSession.getCurrent().getOrganisation().getOrgid());
        model.setApplicationId(applicationId);
        }else {
        	model.setApplicationId(Long.valueOf(appNo));
        }
       
      
        
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(model.getApplicationId());
        model.getWorkflowActionDto().setReferenceId(refNo);
        Optional<WorkflowTask> task = plumberLicenseService.findByTaskIdAndReferenceId(actualTaskId, refNo);
      //  model.setEventName(task.get().getServiceEventName());
        //changes by manish::::::set task.get().getTaskName():--start
        model.setEventName(task.get().getTaskName());
        //end
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        int langId = UserSession.getCurrent().getLanguageId();
        String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
        final Long serviceId = iServiceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, orgId);
        model.setServiceId(serviceId);
        // model.getWorkflowActionDto().setTaskName(task.get().getServiceEventName());
        try {
            PlumberLicenseRequestDTO plumDto = plumberLicenseService.populateApplicationData(model.getApplicationId(), orgId, langId,
                    serviceName, serviceId, model.getPlumDto().getAmount(), model.getPlumDto().getPlumLicFromDate(),
                    model.getPlumDto().getPlumLicToDate());

            model.setPlumDto(plumDto);
            model.getPlumDto().setRefNum(refNo);
        } catch (final Exception ex) {
            LOGGER.error("Problem while rendering form:", ex);
            return defaultExceptionFormView();
        }

        return new ModelAndView("PlumberLicenseFormView", MainetConstants.CommonConstants.COMMAND, getModel());

    }

    @Override
    @RequestMapping(params = "save", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        JsonViewObject respObj = null;
        this.bindModel(httpServletRequest);
        PlumberLicenseFormModel model = this.getModel();
        String decision = model.getWorkflowActionDto().getDecision();
       // Long taskId = model.getWorkflowActionDto().getTaskId();
        Long applicationId = model.getWorkflowActionDto().getApplicationId();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        int langId = UserSession.getCurrent().getLanguageId();
        Long empId= UserSession.getCurrent().getEmployee().getEmpId();
        // model.setLastProcess(iWorkFlowTypeService.isLastTaskInCheckerTaskList(taskId));
        final ServiceMaster service = iServiceMasterService.getServiceByShortName(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, orgId);
        model.getPlumDto().setOrgId(orgId);
        model.getPlumDto().setApplicationId(applicationId);
        model.getPlumDto().setLangId(Long.valueOf(langId));
        model.setServiceMaster(service);
        model.getPlumDto().setUserId(empId);
        if (model.getWorkflowActionDto().getDecision() == null || model.getWorkflowActionDto().getDecision().isEmpty()) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.decision"));
            return defaultMyResult();
        }
        if (model.getWorkflowActionDto().getComments() == null || model.getWorkflowActionDto().getComments().isEmpty()) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.comment"));
            return defaultMyResult();
        }
        model.setServiceName(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE);
        final Long serviceId = iServiceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, orgId);
        /*
         * model.getWorkflowActionDto().setServiceId(serviceId);
         * model.getWorkflowActionDto().setLastProcess(iWorkFlowTypeService.isLastTaskInCheckerTaskList(taskId));
         */
        boolean apprvlFlag=false; 
        if(!model.getEventName().equals(MainetConstants.PLUM_AUTH_LEVEL)) {
         apprvlFlag = model.plumberUpdateAction(serviceId);
        }
        if (apprvlFlag) {
            if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED))
                respObj = JsonViewObject
                        .successResult(ApplicationSession.getInstance().getMessage("water.application.approved"));
            else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
            	
                String fileName = MainetConstants.PlumberJasperFiles.REJECTION_JRXML.getColDescription();
                Map oParms = new HashMap();
                oParms.put("APM_APPLICATION_ID", applicationId.toString());
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                String menuURL = MainetConstants.URLBasedOnShortCode.PLCA.getUrl();
                String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED;
                
                if(model.getPlumDto().getServiceId()==null) {
	                model.getPlumDto().setServiceId(serviceId);
	                }
               plumberLicenseService.generateJasperReportPDF(model.getPlumDto(), outputStream,
                        oParms, fileName, menuURL, type);
               
               TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(model.getPlumDto().getApplicationId(), model.getPlumDto().getOrgId());

       		if (null != applicationMaster.getAapleSarkarId()) {
       			try {
       				WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(
       						model.getPlumDto().getApplicationId(), null,
       						UserSession.getCurrent().getOrganisation().getOrgid());
       				if (workflowRequest.getStatus().equalsIgnoreCase("CLOSED")) {
       					LOGGER.info("Status Closed need to update status for" + model.getPlumDto().getApplicationId());
       					
       					if(model.getWorkflowActionDto().getComments() == null) {
       						model.getWorkflowActionDto().setComments(MainetConstants.WorkFlow.Decision.REJECTED);
       					}
       					commonService.updateAapleSarakarBeforeApproval(String.valueOf(model.getPlumDto().getApplicationId()),
       							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(model.getServiceMaster().getSmServiceDuration()), model.getWorkflowActionDto().getComments());
       				}

       			} catch (Exception e) {
       				e.printStackTrace();
       			}
       		}
                // plumberLicenseService.sendSMSandEMail(applicantDto, applicationNo, payAmount, serviceShortCode, organisation);
                respObj = JsonViewObject
                        .successResult(ApplicationSession.getInstance().getMessage("water.application.reject"));
            } else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SEND_BACK))
                respObj = JsonViewObject
                        .successResult(ApplicationSession.getInstance().getMessage("water.application.sendback"));
        } else {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
        }
        if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)
                && model.getEventName().equals(MainetConstants.PLUM_AUTH_LEVEL)) {
            // Map<Long, Double> loiCharges = plumberLicenseService.getLoiCharges(applicationId, serviceId, orgId);

            if (model.saveLoiData()) {
            	plumberLicenseService.sendSMSandEMail(model.getPlumDto(), applicationId, model.getEntity().getLoiAmount().doubleValue(), MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, UserSession.getCurrent().getOrganisation());
            	 model.plumberUpdateAction(serviceId);
                respObj = JsonViewObject
                        .successResult(
                                ApplicationSession.getInstance().getMessage("water.application.Loi") + "-" + model.getLoiId());
                // return jsonResult(JsonViewObject.successResult(model.getSuccessMessage() + model.getLoiId()));
                /*
                 * WaterCommonUtility.sendSMSandEMail(model.getApplicantDetailDto(), applicationId, model.getTotal(),
                 * MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, UserSession.getCurrent().getOrganisation());
                 */
            }

        }
        return jsonResult(respObj);
    }

}
