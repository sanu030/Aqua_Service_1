package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWaterRestorationEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.MeterRestorationModel;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Controller
@RequestMapping("/MeterRestoration.html")
public class MeterRestorationController extends AbstractFormController<MeterRestorationModel> {

	private static final Logger LOGGER = Logger.getLogger(MeterRestorationModel.class);

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Autowired
	private IFileUploadService fileUpload;
	
	@Autowired
        private NewWaterConnectionService newWaterConnectionService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		getModel().bind(httpServletRequest);
		final MeterRestorationModel model = getModel();
		ModelAndView mv = null;
		mv = new ModelAndView("MeterRestoration", MainetConstants.FORM_NAME, model);
		mv.addObject(MainetConstants.CommonConstants.COMMAND, model);
		return mv;

	}

	@RequestMapping(method = RequestMethod.POST, params = "getConnectionDetails")
	public @ResponseBody String getConnectionDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("connectionNo") final String connectionNo) {
		bindModel(httpServletRequest);
		// this.sessionCleanup(httpServletRequest);
		final MeterRestorationModel meterRestorationModel = this.getModel();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		// BindingResult bindingResult = meterRestorationModel.getBindingResult();

		final Organisation organisation = UserSession.getCurrent().getOrganisation();
		/*
		 * final TbWtCsmrInfoEntity consumerInfo =
		 * waterCommonService.getConnectionDetail(organisation.getOrgid(),
		 * connectionNo);
		 */
		final TbWtCsmrInfoEntity consumerInfo = meterCutOffRestorationService
				.getConnectionDetailsByConnNumber(connectionNo, organisation.getOrgid(),locId);
		final StringBuilder builder = new StringBuilder();

		// MeterCutOffRestorationDTO cutOffDTO = new MeterCutOffRestorationDTO();
		TbWaterRestorationEntity tbWaterRestorationEntity = null;
		if (null != consumerInfo) {
			meterRestorationModel.getMeterCutOffResDTO().setCsIdn(consumerInfo.getCsIdn());
			String premiseType = MainetConstants.BLANK;
			String tarrifCategory = MainetConstants.BLANK;
			String connectionSize = MainetConstants.BLANK;
			String status = MainetConstants.BLANK;
			String mtrFlag = MainetConstants.BLANK;
			String meterCutOffReason = MainetConstants.BLANK;
			String meterCutOffReading = MainetConstants.BLANK;
			String cutOffDate = MainetConstants.BLANK;
			String approveFlag = MainetConstants.BLANK;
			String cutStatus = MainetConstants.BLANK;
			String restoreAprvFlag = MainetConstants.BLANK;
			String meterSize = MainetConstants.BLANK;
			String meterNumber = MainetConstants.BLANK;
			String csmrCutStatus = MainetConstants.BLANK;
			String wardWiseStatus = MainetConstants.BLANK;
			Long binderNumber = MainetConstants.ZERO_LONG;
			Long folioNumber = MainetConstants.ZERO_LONG;

			if (locId == consumerInfo.getLocId()) {
				wardWiseStatus = MainetConstants.Water.YES;
			} else {
				wardWiseStatus = MainetConstants.Water.NO;
			}

			meterRestorationModel.setConsumerName(consumerInfo.getCsName());
			if (consumerInfo.getCutStatus() != null) {
				csmrCutStatus = consumerInfo.getCutStatus();
				meterRestorationModel.setCsmrCutStatus(csmrCutStatus);
			}
			final Long consumerInfoId = meterRestorationModel.getMeterCutOffResDTO().getCsIdn();
			final TbMeterMasEntity tbMeterMasEntity = meterCutOffRestorationService
					.getMeterDetails(consumerInfo.getCsMeterId(), organisation.getOrgid());
			if (null != tbMeterMasEntity) {
				meterRestorationModel.getMeterMasPreviousDetailDTO().setMmMtnid(tbMeterMasEntity.getMmMtnid());
				meterRestorationModel.getMeterMasPreviousDetailDTO().setMmMtrno(tbMeterMasEntity.getMmMtrno());
				// LookUp lookUp
				meterRestorationModel.getMeterMasPreviousDetailDTO().setMmOwnership(tbMeterMasEntity.getMmOwnership());
				meterRestorationModel.getMeterMasPreviousDetailDTO().setMmMtrcost(tbMeterMasEntity.getMmMtrcost());
				final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FORMAT);

				meterRestorationModel.getMeterMasPreviousDetailDTO().setMmMtrmake(tbMeterMasEntity.getMmMtrmake());
				meterRestorationModel.getMeterMasPreviousDetailDTO()
						.setMaxMeterRead(tbMeterMasEntity.getMaxMeterRead());
				meterRestorationModel.getMeterMasPreviousDetailDTO()
						.setMmInitialReading(tbMeterMasEntity.getMmInitialReading());
			}

			final TbWaterCutOffEntity tbWaterCutOffEntity = meterCutOffRestorationService
					.getcutOffDetails(consumerInfoId);

			if (null != tbWaterCutOffEntity) {
				// cutOffDTO.setAprvFlag(tbWaterCutOffEntity.getAprvFlag());
				meterRestorationModel.setAprvFlag(tbWaterCutOffEntity.getAprvFlag());
				approveFlag = meterRestorationModel.getAprvFlag();
				meterRestorationModel.setCutStatus(tbWaterCutOffEntity.getCutStatus());
				cutStatus = meterRestorationModel.getCutStatus();
				meterRestorationModel.getMeterCutOffResDTO()
						.setMeterCutOffReason(tbWaterCutOffEntity.getCutReasonAqId());
				meterRestorationModel.getMeterCutOffResDTO()
						.setMeterCutOffReading(tbWaterCutOffEntity.getCutCutOffRdg());
				final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
				meterRestorationModel.getMeterCutOffResDTO()
						.setCutOffDate(simpleDateFormat.format(tbWaterCutOffEntity.getCutCutoffDate()));

				/* Find Restore Details */

				/*
				 * tbWaterRestorationEntity = meterCutOffRestorationService
				 * .getRestoreDetails(tbWaterCutOffEntity.getCutId());
				 */
				String approvalStatus = meterCutOffRestorationService
						.getRestorationAprvDetails(MainetConstants.Water.RESTORATION_NEW, consumerInfoId);
				/*
				 * if (null != tbWaterRestorationEntity) {
				 * meterRestorationModel.getMeterCutOffResDTO()
				 * .setRestoreAprvFlag(tbWaterRestorationEntity.getAprvFlag()); restoreAprvFlag
				 * = meterRestorationModel.getMeterCutOffResDTO().getRestoreAprvFlag(); }
				 */
				if (approvalStatus != null) {
					meterRestorationModel.getMeterCutOffResDTO().setRestoreAprvFlag(approvalStatus);
					restoreAprvFlag = meterRestorationModel.getMeterCutOffResDTO().getRestoreAprvFlag();
				}
			}

			if (consumerInfo.getCsMeterId() != null) {
				if (tbMeterMasEntity.getMmMeterSizeId() != null) {
					final LookUp mtrSize = CommonMasterUtility
							.getNonHierarchicalLookUpObject(tbMeterMasEntity.getMmMeterSizeId(), organisation);
					meterSize = mtrSize.getLookUpDesc();
					meterRestorationModel.setMeterSize(meterSize);
				}
			}

			if (consumerInfo.getCsTrmGroup1() != null) {
				final LookUp tarrifCate = CommonMasterUtility.getHierarchicalLookUp(consumerInfo.getCsTrmGroup1(),
						organisation);
				tarrifCategory = tarrifCate.getLookUpDesc();
				meterRestorationModel.setTarrifCategory(tarrifCategory);
			}

			if (consumerInfo.getCsMeteredCcn() != null) {
				final LookUp connectionType = CommonMasterUtility
						.getNonHierarchicalLookUpObject(consumerInfo.getCsMeteredCcn(), organisation);
				status = connectionType.getLookUpCode();
				// meterRestorationModel.setMeteredFlag(status);
				if (status != null && status.equals(MainetConstants.Water.MTR)) {
					mtrFlag = MainetConstants.Water.YES;
				} else {
					mtrFlag = MainetConstants.Water.NO;
				}
				meterRestorationModel.setMeteredFlag(mtrFlag);
			}
			if (meterRestorationModel.getMeterCutOffResDTO().getMeterCutOffReason() != null) {
				final LookUp connectionType = CommonMasterUtility.getNonHierarchicalLookUpObject(
						meterRestorationModel.getMeterCutOffResDTO().getMeterCutOffReason(), organisation);
				meterCutOffReason = connectionType.getLookUpDesc();
				meterRestorationModel.setMeterCutOffReason(meterCutOffReason);
			}
			if (meterRestorationModel.getMeterCutOffResDTO().getCutOffDate() != null) {
				cutOffDate = meterRestorationModel.getMeterCutOffResDTO().getCutOffDate();
				meterRestorationModel.setCutOffDate(cutOffDate);
			}
			if (meterRestorationModel.getMeterCutOffResDTO().getMeterCutOffReading() != null) {
				meterCutOffReading = String
						.valueOf(meterRestorationModel.getMeterCutOffResDTO().getMeterCutOffReading());
				meterRestorationModel.setMeterCutOffReading(meterCutOffReading);
				// meterRestorationModel.setMeterCutOffReason(meterCutOffReason);

			}
			if (consumerInfo.getCsMeterId() != null) {
				meterNumber = tbMeterMasEntity.getMmMtrno();
				meterRestorationModel.setMeterNumber(meterNumber);

			}
			if(consumerInfo.getCsCodDwzId2() !=null)
			{
				binderNumber = consumerInfo.getCsCodDwzId2();
				meterRestorationModel.setBinderNumber(binderNumber);
			}
			
			if(consumerInfo.getCsCodDwzId3() !=null) {
				folioNumber= consumerInfo.getCsCodDwzId3();
				meterRestorationModel.setFolioNumber(folioNumber);
			}

			List<LookUp> restorationReason = CommonMasterUtility.getListLookup(PrefixConstants.WATERMODULEPREFIX.RTR,
					organisation);
			if (mtrFlag == MainetConstants.Water.NO) {
				restorationReason = restorationReason.stream()
						.filter(l -> l.getLookUpCode() != "NEW" && l.getLookUpCode() != "SRN" && l.getLookUpCode() != "CRP" )
						.collect(Collectors.toList());
				// meterRestorationModel.setRestorationReason(restorationReason);
			}
			meterRestorationModel.setRestorationReason(restorationReason);

			builder.append(consumerInfo.getCsName());
			builder.append(MainetConstants.operator.TILDE);
			builder.append(tarrifCategory);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(premiseType);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(meterSize);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(meterCutOffReason);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(cutOffDate);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(meterCutOffReading);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(mtrFlag);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(approveFlag);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(cutStatus);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(restoreAprvFlag);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(meterNumber);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(csmrCutStatus);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(wardWiseStatus);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(binderNumber);
			builder.append(MainetConstants.operator.TILDE);
			builder.append(folioNumber);
		} else {
			builder.append("N");
		}
		return builder.toString();
	}

	/* not used */
	@RequestMapping(method = RequestMethod.POST, params = "getMeterDetails")
	public ModelAndView getMeterDetails(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		ModelAndView mv = null;
		mv = new ModelAndView("MeterDetails", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	/* not used */
	@RequestMapping(method = RequestMethod.POST, params = "getPreviousMeterCutOff")
	public ModelAndView getPreviousMeterDetails(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		ModelAndView mv = null;
		final Long meterId = getModel().getMeterMasPreviousDetailDTO().getMmMtnid();
		final Long consumerId = getModel().getMeterCutOffResDTO().getCsIdn();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final String cutOffResFlag = MainetConstants.MeterCutOffRestoration.METER_RESTORATION;
		List<MeterCutOffRestorationDTO> meterCutResHitsDTO = null;
		if (MainetConstants.RnLCommon.Y_FLAG.equals(getModel().getMeteredFlag())) {
			meterCutResHitsDTO = meterCutOffRestorationService.getPreviousMeterCutOffDetails(meterId, consumerId, orgId,
					cutOffResFlag);
		} else if (MainetConstants.RnLCommon.N_FLAG.equals(getModel().getMeteredFlag())) {
			meterCutResHitsDTO = meterCutOffRestorationService.getNonMeterPreviousDetails(consumerId, orgId,
					cutOffResFlag);
		}

		getModel().setCutOffRestorationDTO(meterCutResHitsDTO);
		mv = new ModelAndView("PreviousMeterRestoration", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final MeterRestorationModel model = getModel();
		List<DocumentDetailsVO> docs = new ArrayList<>();
		try {
			docs = fileUpload.prepareFileUpload(model.getMeterCutOffResDTO().getDocumentList());
			model.getMeterCutOffResDTO().setDocumentList(docs);
			if (model.saveForm()) {
				return jsonResult(JsonViewObject.successResult(
						getApplicationSession().getMessage("water.meterRes.MSG.meterRestorationDetailSaved")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured during Saved Meter Restoration data.", ex);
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
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		final MeterRestorationModel meterRestorationModel = getModel();

		this.getModel().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setReferenceId(serialNoModified);
		this.getModel().getMeterCutOffResDTO().setCutOffEditApplicationId(serialNoModified);
		String[] bits = serialNoModified.split("/");
		String restoreIdWithSerialNumber = bits[bits.length - 1];
		Long restoreId = null;
		Long cutOffId = null;
		restoreId = Long.parseLong(restoreIdWithSerialNumber);
		String conNo = bits[0];
		if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
			meterRestorationModel.getMeterCutOffResDTO()
					.setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.INITIATOR);
			meterRestorationModel.setSendBackEdit("Y");
		} else {
			meterRestorationModel.getMeterCutOffResDTO().setWorkFlowStatus(MainetConstants.WorkFlow.EventNames.CHECKER);
			meterRestorationModel.setSendBackEdit("N");
		}
	
	final TbWtCsmrInfoEntity consumerInfo = meterCutOffRestorationService.getConnectionDetailsByConcNoWithOutLocId(conNo);
	
	if(consumerInfo.getCsCodDwzId2() !=null)
	{
		Long binderNumber = consumerInfo.getCsCodDwzId2();
		meterRestorationModel.setBinderNumber(binderNumber);
	}
	
	if(consumerInfo.getCsCodDwzId3() !=null) {
		Long folioNumber = consumerInfo.getCsCodDwzId3();
		meterRestorationModel.setFolioNumber(folioNumber);
	}
	  //  this.getModel().getConnectionCsmrInfo(restoreId, orgId);
		this.getModel().viewRestorationDetails(restoreId, conNo);
		return new ModelAndView("MeterRestorationView", MainetConstants.CommonConstants.COMMAND, getModel());
	}

	@RequestMapping(params = "saveDecision", method = RequestMethod.POST)
	public ModelAndView approvalMeterRestorationDecision(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		final MeterRestorationModel meterRestorationModel = getModel();
		try {
			String decision = meterRestorationModel.getWorkflowActionDto().getDecision();
			if (this.getModel().callWorkflow()) {
				if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
				    newWaterConnectionService.sendDataToMyBMCAPP(meterRestorationModel.getMeterCutOffResDTO().getConnectionNo(), MainetConstants.FlagU);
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
			throw new FrameworkException(
					"Sorry,Your application for Taking Decision In Meter Restore has not been saved due to some technical problem.",
					e);
		}
		return jsonResult(respObj);
	}

}
