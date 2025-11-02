package com.abm.mainet.water.ui.controller;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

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
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.PermanentlyCutOffLiveDTO;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.ui.model.CcnIdnLinkModel;
import com.abm.mainet.water.ui.model.PermanentCutOffModel;

@Primary
@Controller
@RequestMapping("/PermanentCutOff.html")
public class PermanentCutOffController extends AbstractFormController<PermanentCutOffModel> {

	private static Logger logger = Logger.getLogger(PermanentCutOffController.class);

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final PermanentCutOffModel permanentCutOffModel = getModel();
		permanentCutOffModel.setViewFlag(MainetConstants.FlagN);
		ModelAndView mv = null;
		mv = new ModelAndView("PermanentCutOff", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getConnectionDetails")
	public ModelAndView getConnectionDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final PermanentCutOffModel permanentCutOffModel = getModel();
		permanentCutOffModel.setViewFlag(MainetConstants.FlagN);
		permanentCutOffModel.setFlag(MainetConstants.FlagY);
		ModelAndView mv = null;
		if (ccn != null && !ccn.isEmpty()) {
			TbWtCsmrInfoDTO tbWtCsmrInfoDTO = null;
			tbWtCsmrInfoDTO = permanentCutOffModel.getConnectionDetails(ccn, orgId);
			permanentCutOffModel.CheckUnsettledRegisterDispute(tbWtCsmrInfoDTO.getCsIdn(),tbWtCsmrInfoDTO.getOrgId());
			if (permanentCutOffModel.hasValidationErrors()) {
				permanentCutOffModel.setValidationFlag(MainetConstants.MENU.Y);
				mv = new ModelAndView("PermanentCutOffValidn", MainetConstants.FORM_NAME, getModel());
				mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
				return mv;
			} 
			if (tbWtCsmrInfoDTO != null) {
				// defect-12812
				// null check for cut_status ..if connection is not cut and not restore
				// then--29-05-19
				if (permanentCutOffModel.checkPendinStatusForPerCutOff(tbWtCsmrInfoDTO.getCsIdn())) {

					if (tbWtCsmrInfoDTO.getCutStatus() != null
							&& !tbWtCsmrInfoDTO.getCutStatus().equals(MainetConstants.Water.CUT_OFF_STATUS)) {
						permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
						permanentCutOffModel.addValidationError(
								ApplicationSession.getInstance().getMessage("permanent.cutoff.validationMsgNoCutOff")
										+ "-" + ccn);
					} else {
						checkAndSetPermanentCutoffDto(ccn, orgId, permanentCutOffModel, tbWtCsmrInfoDTO);
					}

				} else {
					permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
					permanentCutOffModel.addValidationError(ApplicationSession.getInstance()
							.getMessage("Application Is Pending For Permanent Cut-Off Approval"));
				}
			} else {
				// ward specific validation is missing
				permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
				permanentCutOffModel.addValidationError(
						ApplicationSession.getInstance().getMessage("water.refund.NoRecordFound") + "-" + ccn);
			}
		} else {
			permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
			permanentCutOffModel.addValidationError(
					ApplicationSession.getInstance().getMessage("water.meterCutOff.validationMSG.connectionNo"));
		}
		if (permanentCutOffModel.hasValidationErrors()) {
			permanentCutOffModel.setValidationFlag(MainetConstants.MENU.Y);
		} else {
			permanentCutOffModel.setValidationFlag(MainetConstants.MENU.N);
		}
		mv = new ModelAndView("PermanentCutOffValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

	private void checkAndSetPermanentCutoffDto(String ccn, final long orgId,
			final PermanentCutOffModel permanentCutOffModel, TbWtCsmrInfoDTO tbWtCsmrInfoDTO) {
		if (tbWtCsmrInfoDTO.getCsCcnStatus().contains(MainetConstants.Water.CCN_STATUS_CX)) {
			permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
			permanentCutOffModel.addValidationError(
					ApplicationSession.getInstance().getMessage("permanent.cutoff.validation.alreadyCut"));
		} else {

			PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO = permanentCutOffModel
					.getBillAndMeterReadingDetails(orgId, tbWtCsmrInfoDTO.getCsIdn());

			MeterCutOffRestorationDTO meterCutOffRestorationDTO = permanentCutOffModel
					.getCutOffDetails(tbWtCsmrInfoDTO.getCsIdn(), permanentCutOffModel.getPermanentlyCutOffLiveDTO());

			checkGapCodeAndSetDto(ccn, orgId, permanentCutOffModel, tbWtCsmrInfoDTO, permanentlyCutOffLiveDTO,
					meterCutOffRestorationDTO);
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
		PermanentCutOffModel cModel = this.getModel();
		try {
			cModel.setTaskId(actualTaskId);
			cModel.setServiceId(Long.valueOf(taskId));
			cModel.getWorkflowActionDto().setTaskId(actualTaskId);
			cModel.getWorkflowActionDto().setReferenceId(referenceNumber);
			cModel.setViewFlag(MainetConstants.FlagY);
			String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
			Long perId = Long.valueOf(data[2].toString());
			String ccnNumber = data[0].toString();
			cModel.viewPermanentlyCutOffDetails(perId, ccnNumber);
			cModel.getPermanentlyCutOffLiveDTO().setFormUrl(httpServletRequest.getServletPath());
			if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
				cModel.getPermanentlyCutOffLiveDTO().setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.INITIATOR);
			}
		} catch (Exception e) {
			logger.error("Exception occured while fetching Permanent Cut Off From WorkFlow:", e);
			cModel.addValidationError(cModel.getAppSession()
					.getMessage("Exception occured while fetching Permanent Cut Off From WorkFlow:"));
		}
		return customResult(MainetConstants.Water.PERMANENT_CUT_OFF_VIEW);
	}

	@RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
	public ModelAndView approvalOfEditCcnStatusApplication(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		PermanentCutOffModel rModel = this.getModel();
		try {
			PermanentlyCutOffLiveDTO dto = rModel.getPermanentlyCutOffLiveDTO();
			UserSession session = UserSession.getCurrent();
			Long orgId = session.getOrganisation().getOrgid();
			String decision = rModel.getWorkflowActionDto().getDecision();
			String referenceNumber = rModel.getWorkflowActionDto().getReferenceId();
			String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
			Long ccnStatusQuotaId = Long.valueOf(data[2].toString());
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

	private void checkGapCodeAndSetDto(String ccn, final long orgId, final PermanentCutOffModel permanentCutOffModel,
			TbWtCsmrInfoDTO tbWtCsmrInfoDTO, PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO,
			MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		if (permanentlyCutOffLiveDTO != null && permanentlyCutOffLiveDTO.getCpdGap() != null
				&& permanentlyCutOffLiveDTO.getCpdMetStatusDesc() != null) {

			if ((permanentlyCutOffLiveDTO.getCpdGap().equals(MainetConstants.Water.COR)
					&& permanentlyCutOffLiveDTO.getCpdMetStatusDesc().equals(MainetConstants.Water.NOM))
					|| (permanentlyCutOffLiveDTO.getCpdGap().equals(MainetConstants.Water.C10)
							&& permanentlyCutOffLiveDTO.getCpdMetStatusDesc().equals(MainetConstants.Water.COF))
					|| (permanentlyCutOffLiveDTO.getCpdGap().equals(MainetConstants.Water.COR)
							&& permanentlyCutOffLiveDTO.getCpdMetStatusDesc().equals(MainetConstants.Water.MLS))) {

				Date cutOffDate = Utility.stringToDate(meterCutOffRestorationDTO.getCutOffDate());
				if (permanentlyCutOffLiveDTO.getCmrLstReadingDate().before(cutOffDate)) {
					permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
					permanentCutOffModel.addValidationError(ApplicationSession.getInstance()
							.getMessage("permanent.cutoff.validationMsgBillNotGenerated"));
				} else {

					// main codding
					// Security Deposit..Temporary Deposit...Excess Deposit...Outstanding

					permanentlyCutOffLiveDTO.setConsumerName(tbWtCsmrInfoDTO.getCsName());
					permanentlyCutOffLiveDTO.setPerCcnId(tbWtCsmrInfoDTO.getCsIdn());
					permanentlyCutOffLiveDTO.setConnectionNo(tbWtCsmrInfoDTO.getCsCcn());
					permanentlyCutOffLiveDTO.setPerOldStatus(tbWtCsmrInfoDTO.getCsCcnStatus());
					permanentlyCutOffLiveDTO.setCutDate(meterCutOffRestorationDTO.getCutOffDate());
					permanentlyCutOffLiveDTO.setOrgId(orgId);
					permanentCutOffModel.setPermanentlyCutOffLiveDTO(permanentlyCutOffLiveDTO);
					permanentCutOffModel.getOutStandingBillDetails(ccn, tbWtCsmrInfoDTO.getCsIdn(),
							permanentCutOffModel.getPermanentlyCutOffLiveDTO());
					permanentCutOffModel.CheckUnsettledRegisterDispute(tbWtCsmrInfoDTO.getCsIdn(),tbWtCsmrInfoDTO.getOrgId());
				}

			} else {
				permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
				permanentCutOffModel.addValidationError(
						ApplicationSession.getInstance().getMessage("permanent.cutoff.validationMsgBillNotGenerated"));
			}

		} else {
			permanentCutOffModel.setPermanentlyCutOffLiveDTO(new PermanentlyCutOffLiveDTO());
			permanentCutOffModel.addValidationError(
					ApplicationSession.getInstance().getMessage("permanent.cutoff.validationMsgBillNotGenerated"));// No
																													// bill
																													// Found
		}
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		final PermanentCutOffModel permanentCutOffModel = getModel();
		JsonViewObject respObj = null;
		try {
			if (permanentCutOffModel.saveForm()) {
				return jsonResult(JsonViewObject.successResult(
						getApplicationSession().getMessage("permanent.cutoff.validation.sucessfullyMsg")));
			} else {
				respObj = JsonViewObject
						.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
			}
		} catch (final Exception e1) {
			throw new FrameworkException(
					"Sorry,Your application for Permanently Cut-off has not been saved due to some technical problem.",
					e1);
		}
		return jsonResult(respObj);
	}

}
