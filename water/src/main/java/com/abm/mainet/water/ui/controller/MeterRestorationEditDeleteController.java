package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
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
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.ui.model.MeterCutOffEditDeleteModel;
import com.abm.mainet.water.ui.model.MeterRestorationEditDeleteModel;

@Primary @Controller
@RequestMapping("/MeterRestorationEditDelete.html")
public class MeterRestorationEditDeleteController extends AbstractFormController<MeterRestorationEditDeleteModel> {
	private static final Logger LOGGER = Logger.getLogger(MeterRestorationEditDeleteController.class);
	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ModelAndView mv = null;
		mv = new ModelAndView("MeterRestorationEditDelete", MainetConstants.FORM_NAME, this.getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getConnectionRestoration")
	public ModelAndView getConnectionRestoration(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		bindModel(httpServletRequest);
		final MeterRestorationEditDeleteModel meterRestorationEditDeleteModel = getModel();
		if (conNo != null && !conNo.isEmpty()) {
			boolean flag = meterRestorationEditDeleteModel.getConnectionRestorationDetails(conNo);
			if (flag) {
				if (meterRestorationEditDeleteModel.getWardWiseStatus() != null
						&& !meterRestorationEditDeleteModel.getWardWiseStatus().isEmpty()
						&& meterRestorationEditDeleteModel.getWardWiseStatus().equals(MainetConstants.Water.NO)) {

					meterRestorationEditDeleteModel.addValidationError(
							ApplicationSession.getInstance().getMessage("water.cutandrestore.wardWise"));
				} else {
					// checking approval is pending
					if (meterRestorationEditDeleteModel.getPendingStatus()
							.equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
						meterRestorationEditDeleteModel.addValidationError(
								ApplicationSession.getInstance().getMessage("water.restoreEdit.pending.message")
										+ conNo);
					}
				}
			} else {
				meterRestorationEditDeleteModel.addValidationError(
						ApplicationSession.getInstance().getMessage("connCutOffEdit.NoRecordFound"));
			}
		} else {
			meterRestorationEditDeleteModel.addValidationError(
					ApplicationSession.getInstance().getMessage("water.meterCutOff.validationMSG.connectionNo"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("MeterRestorationEditDeleteValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

	@RequestMapping(method = RequestMethod.POST, params = "showRestorationEditDetails")
	public ModelAndView showRestorationEditDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("restId") Long restId, @RequestParam("conNo") String conNo) {
		bindModel(httpServletRequest);
		final MeterRestorationEditDeleteModel meterRestorationEditDeleteModel = getModel();
		String meterRestoreEdit = null;

		if (restId != null && restId != 0l) {
			boolean flag = meterRestorationEditDeleteModel.viewRestoreDetails(restId, conNo);
			if (meterRestorationEditDeleteModel.getAprvFlag().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
				meterRestoreEdit = MainetConstants.Water.METER_RESTORATION_EDIT_DELETE_VALIDN;
				meterRestorationEditDeleteModel
						.addValidationError(ApplicationSession.getInstance().getMessage("connRestoreEdit.pending"));
			} else if (!flag) {
				meterRestoreEdit = MainetConstants.Water.METER_RESTORATION_EDIT_DELETE_VALIDN;
				meterRestorationEditDeleteModel.addValidationError(
						ApplicationSession.getInstance().getMessage("connCutOffEdit.NoRecordFound"));
			} else {
				meterRestoreEdit = MainetConstants.Water.METER_RESTORE_EDIT;// MeterRestoreEdit
				// meterRestoreEdit =
				// MainetConstants.Water.METER_RESTORATION_EDIT_DELETE_VALIDN;
			}
		}
		return customResult(meterRestoreEdit);
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final MeterRestorationEditDeleteModel meterRestorationEditDeleteModel = getModel();
		String desgShort =UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname();
		if(desgShort.equalsIgnoreCase("JEWW") || desgShort.equalsIgnoreCase("SEWW") || desgShort.equalsIgnoreCase("MS")) {
		try {
			if (meterRestorationEditDeleteModel.saveForm()) {
				return jsonResult(JsonViewObject
						.successResult(getApplicationSession().getMessage("connRestoreEdit.submitSuccess")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured during Saved Meter Restoration Edit data.", ex);
		}
		if (meterRestorationEditDeleteModel.hasValidationErrors()) {
			return customResult(MainetConstants.Water.METER_RESTORE_EDIT);
		}
		}else {
			meterRestorationEditDeleteModel.addValidationError(
					ApplicationSession.getInstance().getMessage("connRestoreEdit.Designation"));
		}
		return defaultMyResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "showDetails")
	public ModelAndView viewMeterRestoreApplication(@RequestParam("appNo") final String serialNoModified,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final MeterRestorationEditDeleteModel meterRestorationEditDeleteModel = getModel();
		this.getModel().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setReferenceId(serialNoModified);
		String[] bits = serialNoModified.split("/");
		String updatedSerialNoModified = bits[bits.length - 1];
		Long restoreEditId = null;
		String csCcn = bits[0];
		restoreEditId = Long.parseLong(updatedSerialNoModified);
		if (csCcn != null && !csCcn.isEmpty() && restoreEditId != 0l && restoreEditId != null) {
			this.getModel().showPreviousAndUpdatedRestoreDetails(restoreEditId, csCcn);
		}
		
		final TbWtCsmrInfoEntity consumerInfo = meterCutOffRestorationService
				.getConnectionDetailsByConcNoWithOutLocId(csCcn);

		if (consumerInfo.getCsCodDwzId2() != null) {
			Long binderNumber = consumerInfo.getCsCodDwzId2();
			meterRestorationEditDeleteModel.setBinderNumber(binderNumber);

		}

		if (consumerInfo.getCsCodDwzId3() != null) {
			Long folioNumber = consumerInfo.getCsCodDwzId3();
			meterRestorationEditDeleteModel.setFolioNumber(folioNumber);
		}
		return new ModelAndView("MeterRestoreView", MainetConstants.CommonConstants.COMMAND, getModel());
	}

	/*
	 * @RequestMapping(params = "saveDecision", method = RequestMethod.POST) public
	 * ModelAndView approvalMeterRestorationEditDecision(final HttpServletRequest
	 * httpServletRequest) { JsonViewObject respObj = null;
	 * this.bindModel(httpServletRequest); if (this.getModel().callWorkflow()) {
	 * respObj = JsonViewObject
	 * .successResult(ApplicationSession.getInstance().getMessage(
	 * "connRestoreEdit.approveSuccess")); } return jsonResult(respObj); }
	 */

	@RequestMapping(params = "saveDecision", method = RequestMethod.POST)
	public ModelAndView approvalMeterRestorationDecision(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		try {
			if (this.getModel().callWorkflow()) {
				if (this.getModel().getMeterRestorationEdit().getDecision()
						.equals(MainetConstants.Water.APPROVAL_STATUS_APPROVED)) {
					return jsonResult(JsonViewObject.successResult(
							ApplicationSession.getInstance().getMessage("connRestoreEdit.approveSuccess")));
				} else if (this.getModel().getMeterRestorationEdit().getDecision()
						.equals(MainetConstants.Water.APPROVAL_STATUS_REJECT)) {
					return jsonResult(JsonViewObject.successResult(
							ApplicationSession.getInstance().getMessage("water.restore.rejectMsgEdit.msg")));
				}
			} else {
				respObj = JsonViewObject
						.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
			}
		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Taking Decision In Meter Restore Edit has not been saved due to some technical problem.",
					e);
		}
		return jsonResult(respObj);
	}

}
