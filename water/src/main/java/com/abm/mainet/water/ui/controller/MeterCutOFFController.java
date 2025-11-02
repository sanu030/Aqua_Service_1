package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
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
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.MeterCutOFFModel;

/**
 * @author Arun.Chavda
 *
 */

@Primary @Controller
@RequestMapping("/MeterCutOFF.html")
public class MeterCutOFFController extends AbstractFormController<MeterCutOFFModel> {

	private static final Logger LOGGER = Logger.getLogger(MeterCutOFFController.class);

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Autowired
	private TbMrdataService tbMrdataService;

	@Resource
	private TbDepartmentService iTbDepartmentService;

	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private IFileUploadService fileUpload;
	
	@Autowired
	private NewWaterConnectionService waterService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		getModel().bind(httpServletRequest);
		final MeterCutOFFModel model = getModel();
		ModelAndView mv = null;
		mv = new ModelAndView("MeterCutOFF", MainetConstants.FORM_NAME, model);
		mv.addObject(MainetConstants.CommonConstants.COMMAND, model);
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getMeterDetails")
	public ModelAndView getMeterDetails(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		ModelAndView mv = null;
		mv = new ModelAndView("MeterDetails", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getPreviousMeterCutOff")
	public ModelAndView getPreviousMeterDetails(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		ModelAndView mv = null;
		final Long meterId = getModel().getMeterMasPreviousDetailDTO().getMmMtnid();
		final Long consumerId = getModel().getMeterCutOffResDTO().getCsIdn();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();

		final String cutOffResFlag = MainetConstants.RnLCommon.Flag_C;
		List<MeterCutOffRestorationDTO> meterCutResHitsDTO = null;
		if (MainetConstants.RnLCommon.Y_FLAG.equals(getModel().getMeteredFlag())) {
			meterCutResHitsDTO = meterCutOffRestorationService.getPreviousMeterCutOffDetails(meterId, consumerId, orgId,
					cutOffResFlag);
		} else if (MainetConstants.RnLCommon.N_FLAG.equals(getModel().getMeteredFlag())) {
			meterCutResHitsDTO = meterCutOffRestorationService.getNonMeterPreviousDetails(consumerId, orgId,
					cutOffResFlag);
		}

		getModel().setCutOffRestorationDTO(meterCutResHitsDTO);
		mv = new ModelAndView("PreviousMeterCutOff", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	@SuppressWarnings("unused")
	@RequestMapping(method = RequestMethod.POST, params = "getConnectionDetails")
	public @ResponseBody String getConnectionDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("connectionNo") final String connectionNo) {
		bindModel(httpServletRequest);
		final MeterCutOFFModel meterCutOFFModel = getModel();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		final Organisation organisation = UserSession.getCurrent().getOrganisation();
		TbWaterCutOffEntity tbWaterCutOffEntity = null;
		final TbWtCsmrInfoEntity consumerInfo = meterCutOffRestorationService
				.getConnectionDetailsByConnNumber(connectionNo, organisation.getOrgid(),locId);
		if (consumerInfo != null) {
			tbWaterCutOffEntity = meterCutOffRestorationService.getcutOffDetails(consumerInfo.getCsIdn());

		}
		final StringBuilder builder = new StringBuilder();
		if (null != consumerInfo) {
			getModel().getMeterCutOffResDTO().setCsIdn(consumerInfo.getCsIdn());
			String premiseType = MainetConstants.BLANK;
			String tarrifCategory = MainetConstants.BLANK;
			String connectionSize = MainetConstants.BLANK;
			String status = MainetConstants.BLANK;
			Long binderNumber = MainetConstants.ZERO_LONG;
			String wardName = MainetConstants.BLANK;
			String meterNumber = MainetConstants.BLANK;
			String mtrFlag = MainetConstants.BLANK;
			String aprvStatus = MainetConstants.BLANK;
			String cutStatus = MainetConstants.BLANK;
			String meterSize = MainetConstants.BLANK;
			String csmrCutStatus = MainetConstants.BLANK;
			String wardWiseStatus = MainetConstants.BLANK;
			String cutOffDate = MainetConstants.BLANK;
			Long folioNumber = MainetConstants.ZERO_LONG;

			meterCutOFFModel.setConsumerName(consumerInfo.getCsName());
			meterCutOFFModel.setCsDate(consumerInfo.getCsDate());

			if (null != tbWaterCutOffEntity) {
				meterCutOFFModel.setAprvFlag(tbWaterCutOffEntity.getAprvFlag());
				aprvStatus = meterCutOFFModel.getAprvFlag();
				meterCutOFFModel.setCutStatus(tbWaterCutOffEntity.getCutStatus());
				cutStatus = meterCutOFFModel.getCutStatus();
				cutOffDate=Utility.dateToString(tbWaterCutOffEntity.getCutCutoffDate());
			}
			final TbMeterMasEntity tbMeterMasEntity = meterCutOffRestorationService
					.getMeterDetails(consumerInfo.getCsMeterId(), organisation.getOrgid());
			if (null != tbMeterMasEntity) {
				meterCutOFFModel.getMeterMasPreviousDetailDTO().setMmMtnid(tbMeterMasEntity.getMmMtnid());
				meterCutOFFModel.getMeterMasPreviousDetailDTO().setMmMtrno(tbMeterMasEntity.getMmMtrno());
				// LookUp lookUp
				meterCutOFFModel.getMeterMasPreviousDetailDTO().setMmOwnership(tbMeterMasEntity.getMmOwnership());
				meterCutOFFModel.getMeterMasPreviousDetailDTO().setMmMtrcost(tbMeterMasEntity.getMmMtrcost());

				meterCutOFFModel.getMeterMasPreviousDetailDTO().setMmMtrmake(tbMeterMasEntity.getMmMtrmake());
				meterCutOFFModel.getMeterMasPreviousDetailDTO().setMaxMeterRead(tbMeterMasEntity.getMaxMeterRead());
				meterCutOFFModel.getMeterMasPreviousDetailDTO()
						.setMmInitialReading(tbMeterMasEntity.getMmInitialReading());
			}
			if (consumerInfo.getCsMeterId() != null) {
				if (tbMeterMasEntity.getMmMeterSizeId() != null) {
					final LookUp mtrSize = CommonMasterUtility
							.getNonHierarchicalLookUpObject(tbMeterMasEntity.getMmMeterSizeId(), organisation);
					meterSize = mtrSize.getLookUpDesc();
					meterCutOFFModel.setMeterSize(meterSize);
				}
			}
			if (consumerInfo.getCsTrmGroup1() != null) {
				final LookUp tarrifCate = CommonMasterUtility.getHierarchicalLookUp(consumerInfo.getCsTrmGroup1(),
						organisation);
				tarrifCategory = tarrifCate.getLookUpDesc();
				meterCutOFFModel.setTarrifCategory(tarrifCategory);
			}

			if (consumerInfo.getCsMeteredCcn() != null) {
				final LookUp connectionType = CommonMasterUtility
						.getNonHierarchicalLookUpObject(consumerInfo.getCsMeteredCcn(), organisation);
				status = connectionType.getLookUpCode();
				meterCutOFFModel.setMeteredFlag(status);
				if (status != null && status.equals(MainetConstants.Water.MTR)) {
					mtrFlag = MainetConstants.Water.YES;
				} else {
					mtrFlag = MainetConstants.Water.NO;
				}
				meterCutOFFModel.setMeteredFlag(mtrFlag);
			}

			if (consumerInfo.getCsCodDwzId2() != null) {
				binderNumber = consumerInfo.getCsCodDwzId2();
				meterCutOFFModel.setBinderNumber(binderNumber);
			}
			if(consumerInfo.getCsCodDwzId3() !=null) {
				folioNumber= consumerInfo.getCsCodDwzId3();
				meterCutOFFModel.setFolioNumber(folioNumber);
				
			}
			if (consumerInfo.getCsMeterId() != null) {
				meterNumber = tbMeterMasEntity.getMmMtrno();
				meterCutOFFModel.setMeterNumber(meterNumber);

			}

			if (consumerInfo.getLocId() != null) {
				wardName = tbMrdataService.findWardNameWise(consumerInfo.getLocId());
				meterCutOFFModel.setWardName(wardName);
				getModel().getMeterCutOffResDTO().setLocId((int) (long) consumerInfo.getLocId());

				if (locId == consumerInfo.getLocId()) {
					wardWiseStatus = MainetConstants.Water.YES;
				} else {
					wardWiseStatus = MainetConstants.Water.NO;
				}
			}

			if (consumerInfo.getCutStatus() != null) {
				csmrCutStatus = consumerInfo.getCutStatus();
				meterCutOFFModel.setCsmrCutOffStatus(csmrCutStatus);
			}

			// MOT AND MOK STATUS
			/*
			 * Integer mtrRdgStatus =
			 * meterCutOffRestorationService.getMeterConnectionStatus(consumerInfo.getCsIdn(
			 * )); if (mtrRdgStatus != null) { final LookUp mtrStatus =
			 * CommonMasterUtility.getNonHierarchicalLookUpObject(mtrRdgStatus,
			 * organisation); String mtrRdgSts = mtrStatus.getLookUpDesc(); if
			 * (mtrRdgSts.equals("MOT") || mtrRdgSts.equals("MOK")) {
			 * getModel().setMeterReadingStatus(MainetConstants.Water.YES); } else {
			 * getModel().setMeterReadingStatus(MainetConstants.Water.NO); } }
			 */
			builder.append(consumerInfo.getCsName());
			builder.append(MainetConstants.operator.TILDE);
			builder.append(tarrifCategory);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(premiseType);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(meterSize);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(mtrFlag);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(meterNumber);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(binderNumber);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(wardName);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(aprvStatus);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(cutStatus);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(csmrCutStatus);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(wardWiseStatus);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(cutOffDate);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(folioNumber);
			
			
		} else {
			builder.append("N");
		}
		return builder.toString();
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		try {
			bindModel(httpServletRequest);
			final MeterCutOFFModel model = getModel();
			List<DocumentDetailsVO> docs = new ArrayList<>();

			docs = fileUpload.prepareFileUpload(model.getMeterCutOffResDTO().getDocumentList());
			model.getMeterCutOffResDTO().setDocumentList(docs);
			if (model.saveForm()) {
				return jsonResult(JsonViewObject
						.successResult(getApplicationSession().getMessage("water.meterCutOff.MSG.meterDetailsSaved")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured during Saved Meter Cut-Off data.", ex);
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
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final MeterCutOFFModel meterCutOFFModel = getModel();
		this.getModel().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setReferenceId(serialNoModified);
		String[] bits = serialNoModified.split("/");
		String updatedSerialNoModified = bits[bits.length - 1];
		Long cutOffId = null;
		cutOffId = Long.parseLong(updatedSerialNoModified);
		meterCutOFFModel.getMeterCutOffResDTO().setMeterCutId(cutOffId);
		meterCutOFFModel.getMeterCutOffResDTO().setCutOffEditApplicationId(serialNoModified);

		if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
			meterCutOFFModel.getMeterCutOffResDTO().setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.INITIATOR);
			meterCutOFFModel.setSendBackEdit("Y");
		} else {
			meterCutOFFModel.getMeterCutOffResDTO().setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.CHECKER);
			meterCutOFFModel.setSendBackEdit("N");
		}
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		this.getModel().getConnectionCsmrInfo(cutOffId, orgId, locId);
		return new ModelAndView("MeterCutOffView", MainetConstants.CommonConstants.COMMAND, getModel());
	}

	@RequestMapping(params = "saveDecision", method = RequestMethod.POST)
	public ModelAndView approvalMeterCutOfflDecision(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		final MeterCutOFFModel meterCutOFFModel = getModel();
		try {
			String decision = meterCutOFFModel.getWorkflowActionDto().getDecision();

			if (this.getModel().callWorkflow()) {
				if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
				    waterService.sendDataToMyBMCAPP(meterCutOFFModel.getMeterCutOffResDTO().getConnectionNo(), MainetConstants.FlagU);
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
			LOGGER.error("Exception occured while saving Refund Adjusment Form in WorkFlow:", e);
			respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
					.getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE_WITH_EXCEPTION));
			throw new FrameworkException("Exception occured while saving Refund Adjusment Form in WorkFlow:", e);
		}
		return jsonResult(respObj);

		/*
		 * try { if (this.getModel().callWorkflow()) { if
		 * (this.getModel().getMeterCutOffResDTO().getDecision()
		 * .equals(MainetConstants.Water.APPROVAL_STATUS_APPROVED)) { respObj =
		 * JsonViewObject .successResult(ApplicationSession.getInstance().getMessage(
		 * "water.cutOff.successMsg.msg")); } else if
		 * (this.getModel().getMeterCutOffResDTO().getDecision()
		 * .equals(MainetConstants.Water.APPROVAL_STATUS_REJECT)) { respObj =
		 * JsonViewObject .successResult(ApplicationSession.getInstance().getMessage(
		 * "water.cutOff.rejectMsg.msg")); } } else { respObj = JsonViewObject
		 * .successResult(ApplicationSession.getInstance().getMessage(
		 * "water.application.failure")); } } catch (Exception e) { throw new
		 * FrameworkException(
		 * "Sorry,Your application for Taking Decision In Meter Cut-Off has not been saved due to some technical problem."
		 * , e); } return jsonResult(respObj);
		 */
	}
}
