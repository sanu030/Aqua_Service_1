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
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.MeterCutRestoreDeleteModel;

@Controller
@RequestMapping("/MeterCutRestoreDelete.html")
public class MeterCutRestoreDeleteController extends AbstractFormController<MeterCutRestoreDeleteModel> {
	private static final Logger LOGGER = Logger.getLogger(MeterCutRestoreDeleteController.class);

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;
	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		MeterCutRestoreDeleteModel model = this.getModel();
		this.getModel().setViewFlag(MainetConstants.FlagN);
		return new ModelAndView(MainetConstants.Water.METER_CUT_RESTORE_DELETE, MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(method = RequestMethod.POST, params = MainetConstants.Water.GET_CUT_RESTORE_DETAILS)
	public ModelAndView getCutRestoreDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		UserSession session = UserSession.getCurrent();
		Long orgId = session.getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		bindModel(httpServletRequest);
		final MeterCutRestoreDeleteModel model = getModel();
		MeterCutOffRestorationDTO dto = null;
		// Added to handle Exception
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCcDataByCcn(conNo, locId);
		try {
			if (ccnMaster != null) {
				if (model.checkPendinStatus(ccnMaster)) {
					dto = meterCutOffRestorationService.getCutOffRestoreDetailByCcnNumber(ccnMaster, conNo, orgId,
							locId);
					if (dto != null && !dto.getRemark().equals("NOCONNECTION")) {
						model.setDto(dto);
					} else {
						model.addValidationError(
								ApplicationSession.getInstance().getMessage("No Record Found For Entered Connection"));
					}
				} else {
					model.addValidationError(ApplicationSession.getInstance()
							.getMessage("Application Is Pending For Cut-Restore Delete"));
				}
			} else {
				model.addValidationError(
						ApplicationSession.getInstance().getMessage("No Record Found For Entered Connection"));
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occurred While Fetching Cut-Restore Details :", e);
			model.addValidationError(ApplicationSession.getInstance()
					.getMessage("Exception Occurred While Fetching Cut-Restore Details"));
		}
		return customResult(MainetConstants.Water.METER_CUT_RESTORE_DELETE_VALIDN);
	}

	@RequestMapping(method = RequestMethod.POST, params = "showDetails")
	public ModelAndView viewMeterCutOffApplication(@RequestParam("appNo") final String serialNoModified,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		this.getModel().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setReferenceId(serialNoModified);
		this.getModel().setViewFlag(MainetConstants.FlagY);
		this.getModel().showCutRestoreDeleteDetails(serialNoModified);
		return new ModelAndView("MeterCutRestoreDeleteView", MainetConstants.CommonConstants.COMMAND, getModel());
	}

	@RequestMapping(params = "saveDecision", method = RequestMethod.POST)
	public ModelAndView approvalMeterCutOffEditDecision(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		String decision = this.getModel().getWorkflowActionDto().getDecision();
		try {
			if (this.getModel().callWorkflow()) {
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

				} else {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE));
				}
			}
		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Taking Decision In Meter Cut-Restore Delete has not been saved due to some technical problem.",
					e);
		}
		return jsonResult(respObj);
	}

}
