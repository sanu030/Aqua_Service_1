package com.abm.mainet.water.ui.controller;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.domain.WorkflowTask;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.DuplicatePlumberLicenseService;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.DuplicatePlumberLicenseModel;


/**
 * @author manish.chaurasiya
 * 
 */


@Primary @Controller
@RequestMapping(value = { "/DuplicatePlumberLicense.html", "/DuplicatePlumberLicenseAuth.html",
		"/DuplicatePlumberLicenseClerkAuth.html", "/DuplicatePlumberLicenseHeadClerkAuth.html",
		"/DuplicatePlumberLicenseAOAuth.html" })
public class DuplicatePlumberLicenseController extends AbstractFormController<DuplicatePlumberLicenseModel> {

	private static Logger logger = Logger.getLogger(DuplicatePlumberLicenseController.class);
	@Autowired
	private ServiceMasterService serviceMaster;

	@Autowired
	PlumberLicenseService plumberLicenseService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private IFileUploadService fileUpload;

	@Autowired
	private DuplicatePlumberLicenseService duplicatePlumberLicenseService;

    @Autowired
    private TbCfcApplicationMstService tbCfcApplicationMstService;
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final DuplicatePlumberLicenseModel model = getModel();
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long serviceId = serviceMaster
				.getServiceId(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE, orgId);
		model.setServiceId(serviceId);
		model.getPlumDto().setServiceId(serviceId);
		model.getPlumDto().setFlag(MainetConstants.FlagY);
		ModelAndView mv = null;
		mv = new ModelAndView("DuplicatePlumberLicense", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	
	
	
	
	@RequestMapping(method = RequestMethod.POST, params = "getPlumberDetails")
	public ModelAndView getPlumberLicDetails(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final DuplicatePlumberLicenseModel model = getModel();
		long dateCompare = 0;

		PlumberLicenseRequestDTO plumberLicenseRequestDTO = plumberLicenseService
				.getPlumberDetailsByLicenseNumber(orgId, model.getPlumDto().getPlumberLicenceNo());
		if(plumberLicenseRequestDTO!=null) {
		model.setPlumDto(plumberLicenseRequestDTO);
		if (!plumberLicenseRequestDTO.isDupStatus()) {
			if (plumberLicenseRequestDTO.getPlumLicToDate() != null) {
				dateCompare = Utility.getCompareDate(plumberLicenseRequestDTO.getPlumLicToDate());
			}
			if (plumberLicenseRequestDTO.getPlumberLicenceNo() == null
					|| plumberLicenseRequestDTO.getPlumberId() == 0l) {
				model.getPlumDto().setFlag(MainetConstants.FlagY);
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
			} else if (dateCompare < 0l) {
				model.getPlumDto().setFlag(MainetConstants.FlagY);
				getModel().addValidationError(
						ApplicationSession.getInstance().getMessage("water.duplicatePlumber.RenewalMsg"));
			}
		} else {
			model.getPlumDto().setFlag(MainetConstants.FlagY);
			getModel()
					.addValidationError(ApplicationSession.getInstance().getMessage("water.duplicatelicense.pending"));
		}}else {
			model.getPlumDto().setFlag(MainetConstants.FlagY);
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("DuplicatePlumberLicense", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		DuplicatePlumberLicenseModel model = this.getModel();
		fileUpload.validateUpload(model.getBindingResult());
		if (model.hasValidationErrors()) {
			return defaultMyResult();
		}
		JsonViewObject respObj = null;
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Integer langId = UserSession.getCurrent().getLanguageId();
		Long userId = UserSession.getCurrent().getEmployee().getEmpId();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		model.getPlumDto().setDeptId(deptId);
		model.getPlumDto().setOrgId(orgId);
		model.getPlumDto().setLangId(langId.longValue());
		model.getPlumDto().setUserId(userId);
		model.getPlumDto().setServiceId(model.getServiceId());
		try {
			if (model.saveForm()) {

				return jsonResult(JsonViewObject
						.successResult(getApplicationSession().getMessage("water.duplicatePlumber.submitMsg.msg")));
			}
		} catch (final Exception e1) {
			throw new FrameworkException(
					"Sorry,Your application for Duplicate Plumber has not been saved due to some technical problem.",
					e1);
		}
		return jsonResult(respObj);
	}

	@RequestMapping(method = RequestMethod.POST, params = "showDetails")
	public ModelAndView viewDuplicatePlumberApplication(@RequestParam("appNo") final String appNo,
			@RequestParam("taskId") final String taskId,@RequestParam("refNo") final String refNo,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		bindModel(httpServletRequest);
		
		//fileUpload.sessionCleanUpForFileUpload();
		 sessionCleanup(httpServletRequest);
		 Long applicationNumber;
		   if(!appNo.matches("[0-9]+")) {
		        final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(refNo, UserSession.getCurrent().getOrganisation().getOrgid());
		        applicationNumber=applicationId;
		        }else {
		        	applicationNumber=Long.valueOf(appNo);
		        }
		//final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(refNo, UserSession.getCurrent().getOrganisation().getOrgid());
		this.getModel().setTaskId(actualTaskId);
		this.getModel().setServiceId(Long.valueOf(taskId));
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setApplicationId(applicationNumber);
		this.getModel().getWorkflowActionDto().setReferenceId(refNo);
		this.getModel().getDuplicatePlumberDetails(applicationNumber);
		this.getModel().getPlumDto().setApplicationId(applicationNumber);
		this.getModel().getPlumDto().setFormUrl(httpServletRequest.getServletPath());
		if (this.getModel().getPlumDto().getFormUrl().equals(MainetConstants.Water.DuplicatePlumberLicenseClerkAuth)) {
			this.getModel().getPlumDto().setDesgName(MainetConstants.Water.CLERK);
		}
		if (this.getModel().getPlumDto().getFormUrl().equals(MainetConstants.Water.DuplicatePlumberLicenseAOAuth)) {
			this.getModel().getPlumDto().setDesgName(MainetConstants.Water.AO);
		}
		return new ModelAndView("DuplicatePlumberLicenseView", MainetConstants.CommonConstants.COMMAND,
				this.getModel());
	}

	@RequestMapping(params = "saveDecision", method = RequestMethod.POST)
	public ModelAndView approveDuplicatePlumberApplicationDecision(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		
		final DuplicatePlumberLicenseModel model = getModel();
		String decision = this.getModel().getWorkflowActionDto().getDecision();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Long applicationId = this.getModel().getWorkflowActionDto().getApplicationId();
		int langId = UserSession.getCurrent().getLanguageId();
		this.getModel().getPlumDto().setOrgId(orgId);
		this.getModel().getPlumDto().setApplicationId(applicationId);
		this.getModel().getPlumDto().setLangId(Long.valueOf(langId));
		//USER ID ADDED IN SMSEMAIL DTO..BECAUSE OF THIS SMS AND EMAIL NOT SEND
		this.getModel().getPlumDto().setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		boolean flag = this.getModel().callWorkflow(this.getModel().getPlumDto().getFormUrl(),
				this.getModel().getPlumDto().getDesgName());

		if (flag) {
			if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED))
				respObj = JsonViewObject
						.successResult(ApplicationSession.getInstance().getMessage("water.application.approved"));
			else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {

				String fileName = MainetConstants.PlumberJasperFiles.REJECTION_JRXML.getColDescription();
				Map oParms = new HashMap();
				oParms.put("APM_APPLICATION_ID", applicationId.toString());
				ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
				String menuURL = MainetConstants.URLBasedOnShortCode.DPL.getUrl();
				String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED;
				duplicatePlumberLicenseService.generateJasperReportPDF(this.getModel().getPlumDto(), outputStream,
						oParms, fileName, menuURL, type);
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
				&& this.getModel().getPlumDto().getDesgName() != null
				&& this.getModel().getPlumDto().getDesgName().equals(MainetConstants.Water.AO)) {

			if (this.getModel().getPlumDto().isLoiStatus()) {
				//SMS AND EMAIL SEND CODE ADDED IN FINAL APPROVAL..
				duplicatePlumberLicenseService.sendSMSandEMail(this.getModel().getPlumDto(), applicationId,"DPLAA", UserSession.getCurrent().getOrganisation());
				return jsonResult(
						JsonViewObject.successResult(getApplicationSession().getMessage("water.application.Loi")));
			}
		}
		return jsonResult(respObj);

	}

	@RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
	public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		ModelAndView modelAndView = null;
		final DuplicatePlumberLicenseModel model = getModel();
		try {
			final Long serviceId = serviceMaster
					.getServiceId(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE, orgId);
			String serviceCode = MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE;
			model.getPlumDto().setServiceId(serviceId);
			model.getPlumDto().setOrgId(orgId);
			model.findApplicableCheckListAndCharges(serviceId, orgId, serviceCode);

			modelAndView = new ModelAndView("DuplicatePlumberLicenseValidn", MainetConstants.CommonConstants.COMMAND,
					model);
			if (model.getBindingResult() != null) {
				modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME,
						getModel().getBindingResult());
			}
		} catch (final Exception ex) {
			logger.error("Exception has been occurred in getChecklist and charges", ex);
			modelAndView = defaultExceptionFormView();
			throw new FrameworkException(
					"Exception has been occurred in getChecklist and charges",
					ex);
		}
		return modelAndView;
	}

}
