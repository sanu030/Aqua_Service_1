package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.PermanentlyCutOffLiveDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.ui.model.PermanentCutOffLiveModel;

@Primary
@Controller
@RequestMapping("/PermanentCutOffLive.html")
public class PermanentCutOffLiveController extends AbstractFormController<PermanentCutOffLiveModel> {

	private static Logger logger = Logger.getLogger(PermanentCutOffLiveController.class);

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);

		final PermanentCutOffLiveModel model = getModel();
		model.setViewFlag(MainetConstants.FlagN);
		ModelAndView mv = null;
		mv = new ModelAndView("PermanentCutOffLive", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getPermanentlyCutOffDetails")
	public ModelAndView getPermanentlyCutOffDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final PermanentCutOffLiveModel model = getModel();
		model.setViewFlag(MainetConstants.FlagN);
		model.setFlag(MainetConstants.FlagY);
		ModelAndView mv = null;
		TbWtCsmrInfoDTO tbWtCsmrInfoDTO = null;
		tbWtCsmrInfoDTO = model.getConnectionDetails(ccn, orgId);
		if (ccn != null && !ccn.isEmpty()) {
			if (tbWtCsmrInfoDTO != null) {
				if (model.checkPendinStatusForPerCutOffLive(tbWtCsmrInfoDTO.getCsIdn())) {
					validateAndSetDetails(model, tbWtCsmrInfoDTO);
				} else {
					model.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
					model.addValidationError(ApplicationSession.getInstance()
							.getMessage("Application Is Pending For Permanent Cut-Off Live Approval"));
				}
			} else {
				// change validation msg to ward specific
				model.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
				model.addValidationError(
						ApplicationSession.getInstance().getMessage("water.refund.NoRecordFound") + "-" + ccn);
			}
		} else {
			model.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
			model.addValidationError(
					ApplicationSession.getInstance().getMessage("water.meterCutOff.validationMSG.connectionNo"));
		}
		if (model.hasValidationErrors()) {
			model.setValidFlag(MainetConstants.MENU.Y);
		}
		mv = new ModelAndView("PermanentCutOffLiveValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	private void validateAndSetDetails(final PermanentCutOffLiveModel model, TbWtCsmrInfoDTO tbWtCsmrInfoDTO) {
		if (StringUtils.isNotEmpty(tbWtCsmrInfoDTO.getCutStatus())
				&& tbWtCsmrInfoDTO.getCutStatus().equals(MainetConstants.Water.RESTORE_STATUS)) {// R
			if (tbWtCsmrInfoDTO.getCsCcnStatus().contains(MainetConstants.Water.CCN_STATUS_CX)) {// CX
				MeterCutOffRestorationDTO meterCutOffRestorationDTO = model
						.getCutOffDetails(tbWtCsmrInfoDTO.getCsIdn(), model.getPermanentlyCutOffLiveDTO());
				setPermanentCutOffLiveDtoData(model, tbWtCsmrInfoDTO, meterCutOffRestorationDTO);
			} else {
				model.addValidationError(tbWtCsmrInfoDTO.getCsCcn() + " " + ApplicationSession.getInstance()
						.getMessage("permanent.cutoff.validation.noPermanentCutFound"));
				model.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
			}
		} else {
			model.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
			model.addValidationError(
					ApplicationSession.getInstance().getMessage("water.restore.pending.msg"));
		}
	}

	private void setPermanentCutOffLiveDtoData(final PermanentCutOffLiveModel model, TbWtCsmrInfoDTO tbWtCsmrInfoDTO,
			MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		if (meterCutOffRestorationDTO != null) {
			PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO = model
					.getPermanentCutOffDetails(tbWtCsmrInfoDTO.getCsIdn(),UserSession.getCurrent().getOrganisation().getOrgid());
			if (permanentlyCutOffLiveDTO != null) {

				permanentlyCutOffLiveDTO.setConnectionNo(tbWtCsmrInfoDTO.getCsCcn());
				permanentlyCutOffLiveDTO.setConsumerName(tbWtCsmrInfoDTO.getCsName());
				permanentlyCutOffLiveDTO.setOrgId(tbWtCsmrInfoDTO.getOrgId());
				permanentlyCutOffLiveDTO.setCcnStatus(tbWtCsmrInfoDTO.getCsCcnStatus());
				permanentlyCutOffLiveDTO.setCutDate(meterCutOffRestorationDTO.getCutOffDate());
				permanentlyCutOffLiveDTO
						.setCutOffReason(meterCutOffRestorationDTO.getCutOffReasonDesc());

				model.setPermanentlyCutOffLiveDTO(permanentlyCutOffLiveDTO);
			} else {
				model.addValidationError(ApplicationSession.getInstance()
						.getMessage("permanent.cutoff.validation.noConnFound"));
			}
		} else {
			model.addValidationError(ApplicationSession.getInstance()
					.getMessage("permanent.cutoff.validation.noCutDetailFound"));
		}
	}

	@RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
	public ModelAndView viewPermanentCutOffDetails(@RequestParam("appNo") final String referenceNumber,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		UserSession session = UserSession.getCurrent();
		final Organisation organisation = session.getOrganisation();
		PermanentCutOffLiveModel cModel = this.getModel();
		try {
			cModel.setTaskId(actualTaskId);
			cModel.setServiceId(Long.valueOf(taskId));
			cModel.getWorkflowActionDto().setTaskId(actualTaskId);
			cModel.getWorkflowActionDto().setReferenceId(referenceNumber);
			cModel.setViewFlag(MainetConstants.FlagY);
			String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
			Long perId = Long.valueOf(data[2].toString());
			String ccnNumber = data[0].toString();
			cModel.viewPermanentlyCutOffLiveDetails(perId, ccnNumber);
			cModel.getPermanentlyCutOffLiveDTO().setFormUrl(httpServletRequest.getServletPath());
			if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
				cModel.getPermanentlyCutOffLiveDTO().setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.INITIATOR);
			}
		} catch (Exception e) {
			logger.error("Exception occured while fetching Permanent Cut Off Live From WorkFlow:", e);
			cModel.addValidationError(cModel.getAppSession()
					.getMessage("Exception occured while fetching Permanent Cut Off Live From WorkFlow:"));
		}
		return customResult(MainetConstants.Water.PERMANENT_CUT_OFF_LIVE_VIEW);
	}

	@RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
	public ModelAndView approvalOfEditCcnStatusApplication(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		PermanentCutOffLiveModel rModel = this.getModel();
		try {
			PermanentlyCutOffLiveDTO dto = rModel.getPermanentlyCutOffLiveDTO();
			String decision = rModel.getWorkflowActionDto().getDecision();
			String referenceNumber = rModel.getWorkflowActionDto().getReferenceId();
			dto.setRefId(referenceNumber);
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
			logger.error("Exception occured while saving Permanent Cut-Off Form in WorkFlow:", e);
			respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
					.getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE_WITH_EXCEPTION));
		}
		return jsonResult(respObj);
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		final PermanentCutOffLiveModel model = getModel();
		JsonViewObject respObj = null;
		try {
			if (model.saveForm()) {
				return jsonResult(JsonViewObject.successResult(
						getApplicationSession().getMessage("permanent.cutoff.validation.percutLive.sucessfullyMsg")));
			} else {
				respObj = JsonViewObject
						.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
			}
		} catch (final Exception e1) {
			throw new FrameworkException(
					"Sorry,Your application for Permanently Cut-off Live has not been saved due to some technical problem.",
					e1);
		}
		return jsonResult(respObj);
	}

}
