package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.EditCcnC10ValueModel;
import com.abm.mainet.water.ui.model.EditCcnStatusModel;

@Controller
@RequestMapping("/EditCcnC10Value.html")
public class EditCcnC10ValueController extends AbstractFormController<EditCcnC10ValueModel> {

	private static final Logger LOGGER = Logger.getLogger(EditCcnC10ValueController.class);

	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	@Autowired
	ILocationMasService locService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		EditCcnC10ValueModel model = this.getModel();
		model.setViewFlag(MainetConstants.FlagN);
		return new ModelAndView(MainetConstants.Water.EDIT_CCN_C10_VALUE, MainetConstants.FORM_NAME, model);
	}

	/**
	 * @param httpServletRequest
	 * @param conNo
	 * @return fetching the ccn details
	 */
	@RequestMapping(method = RequestMethod.POST, params = MainetConstants.Water.GET_CONN_DETAILS)
	public ModelAndView getConnDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final EditCcnC10ValueModel model = getModel();
		model.setViewFlag(MainetConstants.FlagN);
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		try {
			if (newWaterConnectionService.getEditCcnStatusQuotaAprv(conNo, MainetConstants.FlagC)) {
				getModel().addValidationError(
						ApplicationSession.getInstance().getMessage("CCN C10 Value Edit Is Pending For Approval"));
			} else {
				model.fetchCcDataByCcn(conNo, locId);
				
			}
		} catch (Exception e) {
			LOGGER.error("Exception Occured While Fetching the CCN Number Details For CCN C10 Value Edit:", e);
			model.addValidationError(ApplicationSession.getInstance()
					.getMessage("Exception Occured While Fetching the CCN Number Details For CCN C10 Value Edit:"));
		}
		return customResult(MainetConstants.Water.EDIT_CCN_C10_VALUE_VALIDN);
	}

	@RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
	public ModelAndView viewEditCcnStatusDetails(@RequestParam("appNo") final String referenceNumber,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		UserSession session = UserSession.getCurrent();
		final Organisation organisation = session.getOrganisation();
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		
		EditCcnC10ValueModel cModel = this.getModel();
		try {
			cModel.setTaskId(actualTaskId);
			cModel.setServiceId(Long.valueOf(taskId));
			cModel.getWorkflowActionDto().setTaskId(actualTaskId);
			cModel.getWorkflowActionDto().setReferenceId(referenceNumber);
			cModel.setViewFlag(MainetConstants.FlagY);
			TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO = newWaterConnectionService
					.getCcnStatusQuotaDetailsByReferenceNo(referenceNumber, session.getLoggedLocId());
			tbWtCcnStatusQuotaDTO.setFormUrl(httpServletRequest.getServletPath());
			if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
				tbWtCcnStatusQuotaDTO.setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.INITIATOR);
			}
			if (tbWtCcnStatusQuotaDTO != null) {
				TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService
						.fetchCCNConsumerDataByCcn(tbWtCcnStatusQuotaDTO.getCsCcn(), session.getLoggedLocId());
				String ward = locService.getLocationNameById(ccnMaster.getLocId(), orgId);
				ccnMaster.setLocName(ward);
				ccnMaster.setCsQuotaKl(tbWtCcnStatusQuotaDTO.getCsQuotaKl());
				cModel.setCsmrInfo(ccnMaster);
			}
			cModel.setTbWtCcnStatusQuotaDTO(tbWtCcnStatusQuotaDTO);
		} catch (Exception e) {
			LOGGER.error("Exception occured while fetching Edit Ccn C10 Value Edit From WorkFlow:", e);
			cModel.addValidationError(cModel.getAppSession()
					.getMessage("Exception occured while fetching Edit Ccn C10 Value Edit From WorkFlow:"));
		}
		return customResult(MainetConstants.Water.EDIT_CCN_C10_VALUE_VIEW);
	}

	@RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
	public ModelAndView approvalOfEditCcnStatusApplication(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		EditCcnC10ValueModel rModel = this.getModel();
		try {
			TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO = rModel.getTbWtCcnStatusQuotaDTO();
			UserSession session = UserSession.getCurrent();
			Long orgId = session.getOrganisation().getOrgid();
			String decision = rModel.getWorkflowActionDto().getDecision();
			String referenceNumber = rModel.getWorkflowActionDto().getReferenceId();
			String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
			Long ccnStatusQuotaId = Long.valueOf(data[2].toString());
			tbWtCcnStatusQuotaDTO.setOrgId(orgId);
			tbWtCcnStatusQuotaDTO.setRefId(referenceNumber);
			tbWtCcnStatusQuotaDTO.setCcnStatusQuotaId(ccnStatusQuotaId);

			boolean flag = rModel.callWorkflow();
			if (flag) {
				if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_APPROVED));
				} else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_REJECTED));
				} else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_SENDBACK));
				} else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SUBMITTED)) {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_SUBMITTED));
				}
			} else {
				respObj = JsonViewObject.successResult(
						ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE));
			}
		} catch (Exception e) {
			LOGGER.error("Exception occured while saving Connection Link-DLink Form in WorkFlow:", e);
			respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
					.getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE_WITH_EXCEPTION));
		}
		return jsonResult(respObj);
	}

}
