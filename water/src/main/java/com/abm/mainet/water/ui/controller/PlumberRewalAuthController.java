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

import com.abm.mainet.cfc.loi.dto.TbLoiMas;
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
@RequestMapping("/PLumberRenewalAuth.html")
public class PlumberRewalAuthController extends AbstractFormController<PlumberLicenseFormModel> {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlumberRewalAuthController.class);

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
    public ModelAndView executeLicenseRenewal(@RequestParam("appNo") final String appNo,
            @RequestParam("taskId") final String taskId, @RequestParam("refNo") final String refNo,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        fileUpload.sessionCleanUpForFileUpload();
        getModel().bind(request);
        PlumberLicenseFormModel model = this.getModel();
        
        if(!appNo.matches("[0-9]+")) {
            final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(refNo, UserSession.getCurrent().getOrganisation().getOrgid());
            model.setApplicationId(applicationId);
            }else {
            	model.setApplicationId(Long.valueOf(appNo));
            }
        
        model.getPlumDto().setFlag(MainetConstants.FlagA);
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(model.getApplicationId());
        model.getWorkflowActionDto().setReferenceId(refNo);
        Optional<WorkflowTask> task = plumberLicenseService.findByTaskIdAndApplicationId(actualTaskId, model.getApplicationId());
        /*model.setEventName(task.get().getServiceEventName());*/
//added by manish --null get when set getServiceEventName()
        model.setEventName(task.get().getTaskName());
        model.setServiceName(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL);
        model.getWorkflowActionDto().setTaskName(task.get().getServiceEventName());
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        int langId = UserSession.getCurrent().getLanguageId();
        String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
        model.setServiceName(serviceName);
        final Long serviceId = iServiceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL,
                orgId);
        model.setServiceId(serviceId);
        PlumberLicenseRequestDTO plumDetail = plumberLicenseService.getValidDates(model.getApplicationId());
        try {
            PlumberLicenseRequestDTO plumDto = plumberLicenseService.populateApplicationData(
            		model.getApplicationId(), orgId, langId,
                    serviceName, serviceId, model.getPlumDto().getAmount(), plumDetail.getPlumLicFromDate(),
                    plumDetail.getPlumLicToDate());
            
           
            model.setPlumDto(plumDto);
            model.getPlumRenewalLoiCharges();

        } catch (final Exception ex) {
            LOGGER.error("Problem while rendering form:", ex);
            return defaultExceptionFormView();
        }

        return new ModelAndView("PlumberLicenseRenewView", MainetConstants.CommonConstants.COMMAND, getModel());

    }

    @Override
    @RequestMapping(params = "saveAuthRenewData", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        JsonViewObject respObj = null;
        this.bindModel(httpServletRequest);
        PlumberLicenseFormModel model = this.getModel();
        String decision = model.getWorkflowActionDto().getDecision();
        Long taskId = model.getWorkflowActionDto().getTaskId();
        Long applicationId = model.getWorkflowActionDto().getApplicationId();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Long userUId = UserSession.getCurrent().getEmployee().getEmpId();
        int langId = UserSession.getCurrent().getLanguageId();
        final ServiceMaster service = iServiceMasterService.getServiceByShortName(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL, orgId);
        model.getPlumDto().setOrgId(orgId);
        model.getPlumDto().setApplicationId(applicationId);
        model.getPlumDto().setLangId(Long.valueOf(langId));
        model.setServiceMaster(service);
        // model.setLastProcess(iWorkFlowTypeService.isLastTaskInCheckerTaskList(taskId));
        if (model.getWorkflowActionDto().getDecision() == null || model.getWorkflowActionDto().getDecision().isEmpty()) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.decision"));
            return defaultMyResult();
        }
        if (model.getWorkflowActionDto().getComments() == null || model.getWorkflowActionDto().getComments().isEmpty()) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.comment"));
            return defaultMyResult();
        }
        final Long serviceId = iServiceMasterService.getServiceId(model.getServiceName(),
                orgId);
        /*
         * model.getWorkflowActionDto().setServiceId(serviceId);
         * model.getWorkflowActionDto().setLastProcess(iWorkFlowTypeService.isLastTaskInCheckerTaskList(taskId));
         */
        
        boolean apprvlFlag=false;
        if(!model.getEventName().equals(MainetConstants.PLUM_AUTH_RENEW_LEVEL)) {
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
                String menuURL = MainetConstants.URLBasedOnShortCode.PLRA.getUrl();
                String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED;
                byte[] bytes = plumberLicenseService.generateJasperReportPDF(model.getPlumDto(), outputStream,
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
                && model.getEventName().equals(MainetConstants.PLUM_AUTH_RENEW_LEVEL)) {
            // Map<Long, Double> loiCharges = plumberLicenseService.getLoiCharges(applicationId, serviceId, orgId);
        	TbLoiMas loiMas = plumberLicenseService.savePlumRenewalLoiData(applicationId, serviceId, orgId, userUId,
                    model.getServiceName(), model.getPlumDto().getPlumLicToDate(),model.getPlumDto().getPlumAppDate());
            if (loiMas!=null&&loiMas.getLoiNo()!=null) {
            	model.getPlumDto().setUserId(userUId);
            	plumberLicenseService.sendSMSandEMail(model.getPlumDto(), applicationId, loiMas.getLoiAmount().doubleValue(), MainetConstants.WaterServiceShortCode.PLUM_AUTH_RENEW, UserSession.getCurrent().getOrganisation());
            	model.setLoiNum(loiMas.getLoiNo());
            	 model.plumberUpdateAction(serviceId);
                respObj = JsonViewObject
                        .successResult(
                                ApplicationSession.getInstance().getMessage("water.application.Loi") + "-"
                                        + loiMas.getLoiNo());
                // return jsonResult(JsonViewObject.successResult(model.getSuccessMessage() + model.getLoiId()));
                /*
                 * WaterCommonUtility.sendSMSandEMail(model.getApplicantDetailDto(), applicationId, model.getTotal(),
                 * model.getServiceName(), UserSession.getCurrent().getOrganisation());
                 */
            }
        } 
        return jsonResult(respObj);
    }

}
