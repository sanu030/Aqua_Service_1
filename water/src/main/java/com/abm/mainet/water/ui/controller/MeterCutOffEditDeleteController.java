package com.abm.mainet.water.ui.controller;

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
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.MeterCutOffEditDeleteModel;

/**
 * @author Manish.Chaurasiya
 *
 */

@Primary
@Controller
@RequestMapping("/MeterCutOffEditDelete.html")
public class MeterCutOffEditDeleteController extends AbstractFormController<MeterCutOffEditDeleteModel> {

	private static final Logger LOGGER = Logger.getLogger(MeterCutOffEditDeleteController.class);

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;
	
	@Autowired
    private NewWaterConnectionService waterService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ModelAndView mv = null;
		mv = new ModelAndView("MeterCutOffEditDelete", MainetConstants.FORM_NAME, this.getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getConnectionCutOffDetails")
	public ModelAndView getConnectionCutOffDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		bindModel(httpServletRequest);

		final MeterCutOffEditDeleteModel meterCutOffEditDeleteModel = getModel();
		if (conNo != null && !conNo.isEmpty()) {
			boolean flag = meterCutOffEditDeleteModel.getConnectionCutOffDetails(conNo);
			if (flag) {
				if (meterCutOffEditDeleteModel.getWardStatus() != null
						&& !meterCutOffEditDeleteModel.getWardStatus().isEmpty()
						&& meterCutOffEditDeleteModel.getWardStatus().equals(MainetConstants.Water.NO)) {
					meterCutOffEditDeleteModel.addValidationError(
							ApplicationSession.getInstance().getMessage("water.cutandrestore.wardWise"));
				} else {
					// checking approval is pending
					if (meterCutOffEditDeleteModel.getPendingStatus()
							.equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
						meterCutOffEditDeleteModel.addValidationError(
								ApplicationSession.getInstance().getMessage("water.cutOffEdit.pending.message")
										+ conNo);
					}
				}
			} else {
				meterCutOffEditDeleteModel.addValidationError(
						ApplicationSession.getInstance().getMessage("connCutOffEdit.NoRecordFound"));
			}
		} else {
			meterCutOffEditDeleteModel.addValidationError(
					ApplicationSession.getInstance().getMessage("water.meterCutOff.validationMSG.connectionNo"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("MeterCutOffEditDeleteValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

	@RequestMapping(method = RequestMethod.POST, params = "showCutOffEditDetails")
	public ModelAndView showCutOffEditDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("cutOffId") Long cutOffId) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final MeterCutOffEditDeleteModel meterCutOffEditDeleteModel = getModel();
		String meterCutOffEdit = null;
		if (cutOffId != null && cutOffId != 0l) {
			boolean flag = meterCutOffEditDeleteModel.viewCutOffDetails(cutOffId);
			if (meterCutOffEditDeleteModel.getAprvFlag().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
				meterCutOffEdit = MainetConstants.Water.METER_CUT_OFF_EDIT_DELETE_VALIDN;
				meterCutOffEditDeleteModel
						.addValidationError(ApplicationSession.getInstance().getMessage("connCutOffEdit.pending"));
			} else if (!flag) {
				meterCutOffEdit = MainetConstants.Water.METER_CUT_OFF_EDIT_DELETE_VALIDN;
				meterCutOffEditDeleteModel.addValidationError(
						ApplicationSession.getInstance().getMessage("connCutOffEdit.NoRecordFound"));
			} else {
				meterCutOffEdit = MainetConstants.Water.METER_CUT_EDIT;
			}
		}
		ModelAndView mv = null;
		mv = new ModelAndView(meterCutOffEdit, MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final MeterCutOffEditDeleteModel meterCutOffEditDeleteModel = getModel();
		
		String desgShort =UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname();
		if(desgShort.equalsIgnoreCase("JEWW") || desgShort.equalsIgnoreCase("SEWW") || desgShort.equalsIgnoreCase("MS")) {
			
		try {
			if (meterCutOffEditDeleteModel.saveForm()) {
				return jsonResult(JsonViewObject
						.successResult(getApplicationSession().getMessage("connCutOffEdit.submitSuccess")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured during Saved Meter Cut-Off Edit data.", ex);
		}
		}else {
			meterCutOffEditDeleteModel.addValidationError(
					ApplicationSession.getInstance().getMessage("connCutOffEdit.Designation"));
		}
		return defaultMyResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "showDetails")
	public ModelAndView viewMeterCutOffApplication(@RequestParam("appNo") final String serialNoModified,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final MeterCutOffEditDeleteModel meterCutOffEditDeleteModel = getModel();
		this.getModel().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setReferenceId(serialNoModified);
		String[] bits = serialNoModified.split("/");
		String updatedSerialNoModified = bits[bits.length - 1];
		Long cutOffEditId = null;
		cutOffEditId = Long.parseLong(updatedSerialNoModified);
		String conNo = bits[0];
		this.getModel().showPreviousAndEditedCutOffDetails(cutOffEditId);

		final TbWtCsmrInfoEntity consumerInfo = meterCutOffRestorationService
				.getConnectionDetailsByConcNoWithOutLocId(conNo);

		if (consumerInfo.getCsCodDwzId2() != null) {
			Long binderNumber = consumerInfo.getCsCodDwzId2();
			meterCutOffEditDeleteModel.setBinderNumber(binderNumber);

		}

		if (consumerInfo.getCsCodDwzId3() != null) {
			Long folioNumber = consumerInfo.getCsCodDwzId3();
			meterCutOffEditDeleteModel.setFolioNumber(folioNumber);
		}
		// this.getModel().getConnectionCutOffDetails(csCcn);
		return new ModelAndView("MeterCutOffEditView", MainetConstants.CommonConstants.COMMAND, getModel());
	}

	@RequestMapping(params = "saveDecision", method = RequestMethod.POST)
	public ModelAndView approvalMeterCutOffEditDecision(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		try {
			if (this.getModel().callWorkflow()) {

				if (this.getModel().getMeterCutOffEdit().getDecision()
						.equals(MainetConstants.Water.APPROVAL_STATUS_APPROVED)) {
				    waterService.sendDataToMyBMCAPP(this.getModel().getMeterCutOffRestorationDTO().getConnectionNo(), MainetConstants.FlagU);
					respObj = JsonViewObject.successResult(
							ApplicationSession.getInstance().getMessage("connCutOffEdit.approveSuccess"));
				} else if (this.getModel().getMeterCutOffEdit().getDecision()
						.equals(MainetConstants.Water.APPROVAL_STATUS_REJECT)) {
					return jsonResult(JsonViewObject.successResult(
							ApplicationSession.getInstance().getMessage("water.cutOff.rejectMsgEdit.msg")));
				}
			} else {
				respObj = JsonViewObject
						.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
			}
		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Taking Decision In Meter Cut-Off Edit has not been saved due to some technical problem.",
					e);
		}
		return jsonResult(respObj);
	}
}
