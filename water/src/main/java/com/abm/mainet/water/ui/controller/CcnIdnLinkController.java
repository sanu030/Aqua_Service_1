package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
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
import com.abm.mainet.water.ui.model.CcnIdnLinkModel;
import com.abm.mainet.water.ui.model.ConnLinkDLinkModel;
import com.abm.mainet.water.ui.model.EditCcnC10ValueModel;
import com.abm.mainet.water.ui.model.HelpDeskModel;

@Controller
@RequestMapping("/CcnIdnLink.html")
public class CcnIdnLinkController extends AbstractFormController<CcnIdnLinkModel> {

	private static final Logger LOGGER = Logger.getLogger(HelpDeskKycController.class);

	@Autowired
	NewWaterConnectionService newWaterConnectionService;
	

	@Autowired
	ILocationMasService locService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		CcnIdnLinkModel model = this.getModel();
		model.setViewFlag(MainetConstants.FlagN);
		return new ModelAndView(MainetConstants.Water.CCN_IDN_LINK, MainetConstants.FORM_NAME, model);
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
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		final CcnIdnLinkModel model = getModel();
		model.setViewFlag(MainetConstants.FlagN);
		model.setFlag(MainetConstants.FlagY);
		try {
			model.fetchCcDataByCcn(conNo, locId);
		} catch (Exception e) {
			LOGGER.error("Exception Occured While Fetching the CCN Number Details For Link-DLink:", e);
			model.addValidationError(ApplicationSession.getInstance()
					.getMessage("Exception Occured While Fetching the CCN Number Details For Link-DLink"));
		}
		return customResult(MainetConstants.Water.CCN_IDN_LINK_VALIDN);
	}

	@RequestMapping(method = RequestMethod.POST, params = "getIdnDetails")
	public @ResponseBody TbWtCsmrInfoDTO getIdnDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("idnNumber") String idnNumber) {
		bindModel(httpServletRequest);
		final CcnIdnLinkModel model = getModel();
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		return model.fetchIdnDetails(idnNumber, locId);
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
		CcnIdnLinkModel cModel = this.getModel();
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
				String ward = locService.getLocationNameById(ccnMaster.getLocId(), organisation.getOrgid());
				ccnMaster.setLocName(ward);
				cModel.setCsmrInfo(ccnMaster);
				cModel.setCfcApplicationMaster(tbWtCcnStatusQuotaDTO.getCsCcnIdnId().toString());
			}
			cModel.setTbWtCcnStatusQuotaDTO(tbWtCcnStatusQuotaDTO);
		} catch (Exception e) {
			LOGGER.error("Exception occured while fetching Ccn-Idn Link From WorkFlow:", e);
			cModel.addValidationError(cModel.getAppSession()
					.getMessage("Exception occured while fetching Ccn-Idn Link From WorkFlow:"));
		}
		return customResult(MainetConstants.Water.CCN_IDN_LINK_VIEW);
	}


	@RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
	public ModelAndView approvalOfEditCcnStatusApplication(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		CcnIdnLinkModel rModel = this.getModel();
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
