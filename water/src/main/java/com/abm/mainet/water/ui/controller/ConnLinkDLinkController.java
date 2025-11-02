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
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCcnLinkInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.ConnLinkDLinkModel;

@Controller
@RequestMapping("/ConnLinkDLink.html")
public class ConnLinkDLinkController extends AbstractFormController<ConnLinkDLinkModel> {
	private static final Logger LOGGER = Logger.getLogger(ConnLinkDLinkController.class);

	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ConnLinkDLinkModel model = this.getModel();
		return new ModelAndView(MainetConstants.Water.CONN_LINK_DLINK, MainetConstants.FORM_NAME, model);
	}

	/**
	 * @param httpServletRequest
	 * @param conNo
	 * @return fetching the ccn details
	 */
	@RequestMapping(method = RequestMethod.POST, params = MainetConstants.Water.GET_CONN_DETAILS)
	public ModelAndView getConnDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		bindModel(httpServletRequest);
		final ConnLinkDLinkModel model = getModel();
		try {
			model.fetchCcDataByCcn(conNo, locId);
		} catch (Exception e) {
			LOGGER.error("Exception Occured While Fetching the CCN Number Details For Link-DLink:", e);
			model.addValidationError(ApplicationSession.getInstance()
					.getMessage("Exception Occured While Fetching the CCN Number Details For Link-DLink"));
		}
		return customResult(MainetConstants.Water.CONN_LINK_DLINK_VALIDN);
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		try {
			bindModel(httpServletRequest);
			final ConnLinkDLinkModel model = getModel();
			if (model.saveForm()) {
				return jsonResult(JsonViewObject.successResult(
						getApplicationSession().getMessage("Connection Link-DLink Saved Successfully!!")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured During Saving Link-DLink.", ex);
		}
		return defaultMyResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "checkParentCccnDetails")
	public @ResponseBody String checkParentCccnDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("parentCcnNumber") String parentCcnNumber) {
		ConnLinkDLinkModel model = this.getModel();
		String isParent = MainetConstants.FlagN;
		if (model.checkParentConnection(parentCcnNumber)) {
			isParent = MainetConstants.FlagY;
		}
		return isParent;
	}

	@RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
	public ModelAndView viewConnLinkDLinkDetails(@RequestParam("appNo") final String referenceNumber,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		UserSession session = UserSession.getCurrent();
		final Organisation organisation = session.getOrganisation();
		ConnLinkDLinkModel cModel = this.getModel();
		try {
			cModel.setTaskId(actualTaskId);
			cModel.setServiceId(Long.valueOf(taskId));
			cModel.getWorkflowActionDto().setTaskId(actualTaskId);
			cModel.getWorkflowActionDto().setReferenceId(referenceNumber);
			TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO = newWaterConnectionService
					.getConLinkDLinkDetailsByReferenceNo(referenceNumber,session.getLoggedLocId());
			final String addRemove = CommonMasterUtility.getNonHierarchicalLookUpObject(tbWtCcnLinkInfoDTO.getAddRemoveId(), organisation).getLookUpCode();
			tbWtCcnLinkInfoDTO.setAddRemoveCode(addRemove);
			tbWtCcnLinkInfoDTO.setFormUrl(httpServletRequest.getServletPath());
			if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
				tbWtCcnLinkInfoDTO.setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.INITIATOR);
			}
			cModel.setTbWtCcnLinkInfoDTO(tbWtCcnLinkInfoDTO);
		} catch (Exception e) {
			LOGGER.error("Exception occured while fetching Conn Link-Dlink From WorkFlow:", e);
			cModel.addValidationError(cModel.getAppSession()
					.getMessage("Exception occured while fetching Conn Link-Dlink From WorkFlow:"));
		}
		return customResult(MainetConstants.Water.CONN_LINK_DLINK_VIEW);
	}

	@RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
	public ModelAndView approvalOfConnLinkDLinkApplication(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		ConnLinkDLinkModel rModel = this.getModel();
		try {
			TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO = rModel.getTbWtCcnLinkInfoDTO();
			UserSession session = UserSession.getCurrent();
			Long orgId = session.getOrganisation().getOrgid();
			String decision = rModel.getWorkflowActionDto().getDecision();
			String referenceNumber = rModel.getWorkflowActionDto().getReferenceId();
			String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
			Long linkDlinkId = Long.valueOf(data[2].toString());
			tbWtCcnLinkInfoDTO.setOrgId(orgId);
			tbWtCcnLinkInfoDTO.setRefId(referenceNumber);
			tbWtCcnLinkInfoDTO.setCcnLinkDlinkId(linkDlinkId);
			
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
