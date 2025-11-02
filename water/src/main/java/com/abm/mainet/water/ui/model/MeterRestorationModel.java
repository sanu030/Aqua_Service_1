package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.master.dto.TbDepartment;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.service.IOrganisationService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.water.dao.MeterCutOffRestorationRepository;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWaterRestorationEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.service.CutOffRestorationWorkflowService;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.WaterCommonService;
import com.ibm.icu.text.SimpleDateFormat;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Component
@Scope("session")
public class MeterRestorationModel extends AbstractFormModel {

	private static final long serialVersionUID = 6916041868854055078L;

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Resource
	private TbDepartmentService iTbDepartmentService;

	@Resource
	private IWorkflowTyepResolverService iWorkflowTyepResolverService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	@Autowired
	private SeqGenFunctionUtility seqGenFunctionUtility;

	@Autowired
	private IOrganisationService organisationService;

	@Autowired
	private WaterCommonService waterCommonService;

	@Resource
	private MeterCutOffRestorationRepository meterCutOffRestorationRepository;

	@Autowired
	private IWorkflowActionService iWorkflowActionService;

	@Autowired
	private CutOffRestorationWorkflowService cutOffRestorationWorkflowService;

	@Autowired
	private IWorkflowRequestService workflowRequestService;

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private IChecklistVerificationService iChecklistVerificationService;

	private TbMeterMas meterMasPreviousDetailDTO = new TbMeterMas();
	private TbMeterMas newMeterMasDTO = new TbMeterMas();
	private MeterCutOffRestorationDTO meterCutOffResDTO = new MeterCutOffRestorationDTO();
	private List<MeterCutOffRestorationDTO> cutOffRestorationDTO = new ArrayList<>(0);
	private MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
	private List<LookUp> restorationReason;
	private List<CFCAttachment> documentList = new ArrayList<>();
	private String meteredFlag;
	private String hasError = MainetConstants.MENU.N;
	private String premiseType;
	private String tarrifCategory;
	private String connectionSize;
	private String consumerName;
	private String newMeterResFlag;
	private String newMeterValidation;
	private String meterCutOffReason;
	private String meterCutOffReading;
	private String cutOffDate;
	private String approvalViewFlag;
	private String appovalStatus;
	private String approvalProcess = "N";
	private String aprvFlag;
	private String cutStatus;
	private String meterSize;
	private String meterNumber;
	private String csmrCutStatus;
	private String sendBackEdit;
	private Long binderNumber;
	private Long folioNumber;

	@Override
	public boolean saveForm() {

		final boolean result = validateFormData(getMeterCutOffResDTO(), getNewMeterMasDTO(), meteredFlag,
				newMeterResFlag);
		if (result || hasValidationErrors()) {
			hasError = MainetConstants.MENU.Y;
			return false;
		}
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long consumerInfoId = getMeterCutOffResDTO().getCsIdn();

		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		meterCutOffResDTO.setDeptId(deptId);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.WATER_RESTORE_SHORTCODE, UserSession.getCurrent().getOrganisation().getOrgid());
		meterCutOffResDTO.setServiceId(sm.getSmServiceId());
		final TbWaterCutOffEntity tbWaterCutOffEntity = meterCutOffRestorationService.getcutOffDetails(consumerInfoId);
		meterCutOffResDTO.setOrgId(orgId);
		meterCutOffResDTO.setLangId(UserSession.getCurrent().getLanguageId());
		meterCutOffResDTO.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		meterCutOffResDTO.setLmodDate(new Date());
		meterCutOffResDTO.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
		meterCutOffResDTO.setMmMtnid(getMeterMasPreviousDetailDTO().getMmMtnid());
		meterCutOffResDTO.setMeteredFlag(getMeteredFlag());
		meterCutOffResDTO.setNewMeterflag(getNewMeterValidation());
		meterCutOffResDTO.setLocId(UserSession.getCurrent().getLoggedLocId().intValue());
		if (tbWaterCutOffEntity != null) {
			if (tbWaterCutOffEntity.getCutId() != null) {
				meterCutOffResDTO.setMeterCutId(tbWaterCutOffEntity.getCutId());
			}
		}
		if (StringUtils.isEmpty(getNewMeterResFlag())) {
			setNewMeterResFlag("N");
		}
		meterCutOffResDTO.setMeterBillingFlag(MainetConstants.MeterCutOffRestoration.BILLING_STATUS_ACTIVE);
		try {
			/*
			 * meterCutOffRestorationService.saveRestorationDetails(meterCutOffResDTO,
			 * newMeterMasDTO, newMeterResFlag,
			 * MainetConstants.MeterCutOffRestoration.METER_RESTORATION,
			 * MainetConstants.MeterCutOffRestoration.METER_STATUS_ACTIVE);
			 */
			meterCutOffRestorationService.saveRestoration(meterCutOffResDTO);
			return true;

		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Taking Decision In Meter Cut-Off has not been saved due to some technical problem.",
					e);
		}

	}

	private boolean validateFormData(final MeterCutOffRestorationDTO cutOffRestorationDTO,
			final TbMeterMas newMeterMasDTO, final String meteredFlag, final String newMeterResFlag) {
		Organisation organisation = new Organisation();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		organisation.setOrgid(orgId);
		boolean status = false;
		if ((cutOffRestorationDTO.getConnectionNo() == null)
				|| cutOffRestorationDTO.getConnectionNo().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectionNo"));
			status = true;
		}
		if ((cutOffRestorationDTO.getMeterRestoreReason() == null)
				|| cutOffRestorationDTO.getMeterRestoreReason().longValue() == 0l) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.reason"));
			status = true;
		}

		if (cutOffRestorationDTO.getMeterRestoreDate() == null) {
			addValidationError(getAppSession().getMessage("water.meterRes.validationMSG.resDate"));
			status = true;
		}
		/*
		 * if (MainetConstants.MENU.Y.equals(meteredFlag)) { if
		 * ((cutOffRestorationDTO.getCutResRead() == null) ||
		 * (cutOffRestorationDTO.getCutResRead().longValue() == 0l)) {
		 * addValidationError(getAppSession().getMessage(
		 * "water.meterRes.validationMSG.resReading")); status = true; } }
		 */

		if (MainetConstants.MENU.Y.equals(newMeterValidation)) {
			if (StringUtils.isEmpty(cutOffRestorationDTO.getMmOwnership())
					|| StringUtils.isBlank(cutOffRestorationDTO.getMmOwnership())) {
				addValidationError(getAppSession().getMessage("water.meterRes.validationMSG.meterOwnership"));
				status = true;
			}
			if ((cutOffRestorationDTO.getMmMtrNo() == null)
					|| cutOffRestorationDTO.getMmMtrNo().equals(MainetConstants.BLANK)) {
				addValidationError(getAppSession().getMessage("water.meterRes.validationMSG.newMeterNo"));
				status = true;
			}
			if (cutOffRestorationDTO.getMmOwnership() != null && !cutOffRestorationDTO.getMmOwnership().isEmpty()) {

				String ownership = CommonMasterUtility.getNonHierarchicalLookUpObject(
						Long.valueOf(cutOffRestorationDTO.getMmOwnership()), organisation).getLookUpCode();
				if (ownership.equals("M") || ownership.equals("A") || ownership.equals("U")) {

					if ((cutOffRestorationDTO.getMmMtrCost() == null)
							|| (cutOffRestorationDTO.getMmMtrCost().longValue() == 0l)) {
						addValidationError(getAppSession().getMessage("water.meterRes.validationMSG.newMeterCost"));
						status = true;
					}
				}
			}

			if (StringUtils.isEmpty(cutOffRestorationDTO.getMmMtrMake())
					|| StringUtils.isBlank(cutOffRestorationDTO.getMmMtrMake())) {
				addValidationError(getAppSession().getMessage("water.meterRes.validationMSG.newMeterMake"));
				status = true;
			}
			if ((cutOffRestorationDTO.getMmMaxReading() == null) || (cutOffRestorationDTO.getMmMaxReading() == 0l)) {
				addValidationError(getAppSession().getMessage("water.meterRes.validationMSG.maxReading"));
				status = true;
			}

			if ((cutOffRestorationDTO.getMmMeterSizeId() == null) || (cutOffRestorationDTO.getMmMeterSizeId() == 0l)) {
				addValidationError(getAppSession().getMessage("water.meterRes.validationMSG.size"));
				status = true;
			}
			boolean meterStatus = meterCutOffRestorationService.getMeterDetailStatus(
					Long.valueOf(cutOffRestorationDTO.getMmOwnership()), cutOffRestorationDTO.getMmMtrMake(),
					cutOffRestorationDTO.getMmMeterSizeId(), cutOffRestorationDTO.getMmMtrNo(), cutOffRestorationDTO.getManufacturingYearId());
			if (meterStatus == false) {
				addValidationError(getAppSession().getMessage("water.meter.validation.msg"));
				status = true;
			}

		}
/////
		final Long consumerInfoId = getMeterCutOffResDTO().getCsIdn();
		final TbWaterCutOffEntity tbWaterCutOffEntity = meterCutOffRestorationService.getcutOffDetails(consumerInfoId);
		if (null != tbWaterCutOffEntity
				&& tbWaterCutOffEntity.getCutStatus().equals(MainetConstants.Water.RESTORE_STATUS)) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectionAlreadyRestore"));
			status = true;
		} else {
			status = false;
		}

		if ((cutOffRestorationDTO.getSanctionNumber() == null)
				|| cutOffRestorationDTO.getSanctionNumber().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.sanctionNo"));
			status = true;
		}

		if (MainetConstants.MENU.Y.equals(meteredFlag)) {
			if (cutOffRestorationDTO.getCutResRead() == null) {
				addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.restoreReading"));
				status = true;
			}
		}

		return status;
	}

	public boolean viewRestorationDetails(Long restAprvId, String conNo) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Organisation org = new Organisation();
		org.setOrgid(orgId);

		meterCutOffResDTO.setRestAprvId(restAprvId);
		meterCutOffResDTO.setConnectionNo(conNo);
		MeterCutOffRestorationDTO restoreDto = meterCutOffRestorationService.viewRestorationDetails(meterCutOffResDTO,
				org);
		restoreDto.setOrgId(orgId);
		restoreDto.setLangId(UserSession.getCurrent().getLanguageId());
		restoreDto.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		restoreDto.setLmodDate(new Date());
		restoreDto.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
		restoreDto.setLocId(UserSession.getCurrent().getLoggedLocId().intValue());

		if (restoreDto.getMmMtrNo() != null) {
			setNewMeterResFlag("Y");
		} else {
			setNewMeterResFlag("N");
		}
		setDocumentList(iChecklistVerificationService
				.getDocumentUploadedByRefNo(meterCutOffResDTO.getCutOffEditApplicationId(), orgId));
		this.setMeterCutOffResDTO(restoreDto);
		return true;
	}

	/* Get CSMR INFO */
	/*Not Used*/
	@SuppressWarnings("unused")
	public String getConnectionCsmrInfo(Long restoreId, Long orgId) {

		final Organisation organisation = UserSession.getCurrent().getOrganisation();

		final TbWaterRestorationEntity tbWaterRestorationEntity = meterCutOffRestorationRepository
				.getRestoreDetailByRestId(restoreId);
		if (tbWaterRestorationEntity != null) {
			getMeterCutOffResDTO().setMeterCutId(tbWaterRestorationEntity.getRestCutId());
		}
		TbWaterCutOffEntity cutOffEntity = meterCutOffRestorationRepository
				.getCutOffDetailByCutOffId(getMeterCutOffResDTO().getMeterCutId(), orgId);
		final TbWtCsmrInfoEntity consumerInfo = waterCommonService
				.getTbWaterConnectionDetailsById(cutOffEntity.getCutCcnId(), orgId);

		final TbMeterMasEntity tbMeterMasEntity = meterCutOffRestorationRepository
				.getMeterDetails(consumerInfo.getCsMeterId(), organisation.getOrgid());

		final StringBuilder builder = new StringBuilder();
		String premiseType = MainetConstants.BLANK;
		String tarrifCategory = MainetConstants.BLANK;
		String connectionSize = MainetConstants.BLANK;
		String status = MainetConstants.BLANK;
		String meterNumber = MainetConstants.BLANK;
		String mtrFlag = MainetConstants.BLANK;
		String meterCutOffReason = MainetConstants.BLANK;
		String meterCutOffReading = MainetConstants.BLANK;
		String cutOffDate = MainetConstants.BLANK;
		String meterOwnership = MainetConstants.BLANK;
		String meterSize = MainetConstants.BLANK;
		Long binderNumber = MainetConstants.ZERO_LONG;
		Long folioNumber = MainetConstants.ZERO_LONG;

		final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FRMAT);
		// meterCutOffResDTO.setMeterCutOffReason(cutOffEntity.getCutReasonAqId());
		// meterCutOffResDTO.setCutResDate(simpleDateFormat.format(cutOffEntity.getCutCutoffDate()));

		/* Restore Information */
		if (tbWaterRestorationEntity != null) {
			meterCutOffResDTO.setMeterRestoreReason(tbWaterRestorationEntity.getRestReasonAq8Id());
			meterCutOffResDTO.setCutResDate(simpleDateFormat.format(tbWaterRestorationEntity.getRestRestoreDate()));
			meterCutOffResDTO.setCutResRead(tbWaterRestorationEntity.getRestRestoreRdg());
			meterCutOffResDTO.setSanctionNumber(tbWaterRestorationEntity.getRestSanctionN());
		}

		/* Set CSMR Info */
		if (cutOffEntity.getCutReasonAqId() != null) {
			final LookUp connectionType = CommonMasterUtility
					.getNonHierarchicalLookUpObject(cutOffEntity.getCutReasonAqId(), organisation);
			meterCutOffReason = connectionType.getLookUpDesc();
			setMeterCutOffReason(meterCutOffReason);
		}
		setCutOffDate(simpleDateFormat.format(cutOffEntity.getCutCutoffDate()));
		if (cutOffEntity.getCutCutOffRdg() == null) {
			setMeterCutOffReading(String.valueOf(""));
		} else {
			setMeterCutOffReading(String.valueOf(cutOffEntity.getCutCutOffRdg()));
		}
		/* for approval flag and approval status */
		/*
		 * setAprvFlag(cutOffEntity.getAprvFlag());
		 * setAppovalStatus(cutOffEntity.getCutStatus());
		 */
		/********************************************/

		if (null != consumerInfo) {
			getMeterCutOffResDTO().setCsIdn(consumerInfo.getCsIdn());
			getMeterCutOffResDTO().setConnectionNo(consumerInfo.getCsCcn());
			setConsumerName(consumerInfo.getCsName());

			if (consumerInfo.getCsMeterId() != null) {
				if (tbMeterMasEntity.getMmMeterSizeId() != null) {
					final LookUp mtrSize = CommonMasterUtility
							.getNonHierarchicalLookUpObject(tbMeterMasEntity.getMmMeterSizeId(), organisation);
					meterSize = mtrSize.getLookUpDesc();
					setMeterSize(meterSize);
				}
			}

			if (consumerInfo.getCsTrmGroup1() != null) {
				final LookUp tarrifCate = CommonMasterUtility.getHierarchicalLookUp(consumerInfo.getCsTrmGroup1(),
						organisation);
				tarrifCategory = tarrifCate.getLookUpDesc();
				setTarrifCategory(tarrifCategory);
			}
			if (consumerInfo.getCsMeteredCcn() != null) {
				final LookUp connectionType2 = CommonMasterUtility
						.getNonHierarchicalLookUpObject(consumerInfo.getCsMeteredCcn(), organisation);
				status = connectionType2.getLookUpCode();
				setMeteredFlag(status);
				meterCutOffResDTO.setMeteredFlag(mtrFlag);
				if (status != null && status.equals(MainetConstants.Water.MTR)) {
					mtrFlag = MainetConstants.Water.YES;
				} else {
					mtrFlag = MainetConstants.Water.NO;
				}
				setMeteredFlag(mtrFlag);
			}

			if (consumerInfo.getCsMeterId() != null) {
				meterNumber = tbMeterMasEntity.getMmMtrno();
				setMeterNumber(meterNumber);

			}
			
			if(consumerInfo.getCsCodDwzId2() !=null)
			{
				binderNumber = consumerInfo.getCsCodDwzId2();
				setBinderNumber(binderNumber);
			}
			
			if(consumerInfo.getCsCodDwzId3() !=null) {
				folioNumber= consumerInfo.getCsCodDwzId3();
				setFolioNumber(folioNumber);
			}
			setDocumentList(iChecklistVerificationService
					.getDocumentUploadedByRefNo(meterCutOffResDTO.getCutOffEditApplicationId(), orgId));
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
		    builder.append(folioNumber);
			builder.append(MainetConstants.operator.TILDE);
			// builder.append(wardName);
		} else {
			builder.append("N");
		}
		/* NEW Meter Detail */
		if (StringUtils.isEmpty(getNewMeterResFlag())) {
			setNewMeterResFlag("N");
		}
		if (tbMeterMasEntity != null && getNewMeterResFlag().equals("Y")) {
			newMeterMasDTO.setCsIdn(tbMeterMasEntity.getMmMtnid());
			if (tbMeterMasEntity.getMmOwnership() != null) {
				final LookUp meterOwnerShip = CommonMasterUtility
						.getNonHierarchicalLookUpObject(tbMeterMasEntity.getMmOwnership(), organisation);
				meterOwnership = meterOwnerShip.getLookUpDesc();
				newMeterMasDTO.setMeterOwnerShip(meterOwnership);
			}
			newMeterMasDTO.setMmMtrcost(tbMeterMasEntity.getMmMtrcost());
			newMeterMasDTO.setMmMtrmake(tbMeterMasEntity.getMmMtrmake());
			newMeterMasDTO.setMaxMeterRead(tbMeterMasEntity.getMaxMeterRead());

		}

		return builder.toString();
	}

	/* Work Flow */
	private void initiateWorkFlow(Long orgId, String restoreCode, Long revId, Long cutOffId, boolean isNew,
			String sendBackflag, String connectionNumber, Long restoreId) {
		TbDepartment deptObj = iTbDepartmentService.findDeptByCode(orgId, MainetConstants.FlagA,
				MainetConstants.Water.WATER);
		ServiceMaster sm = iServiceMasterService
				.getServiceMasterByShortCode(MainetConstants.Water.WATER_RESTORE_SHORTCODE, orgId);
		// Code related to work flow
		WorkflowMas workFlowMas = iWorkflowTyepResolverService.resolveServiceWorkflowType(orgId, deptObj.getDpDeptid(),
				sm.getSmServiceId(), null, null, null, null, null);
		if (revId == null) {
			revId = 0l;
		}
		if (restoreCode == null || restoreCode.isEmpty()) {
			restoreCode = MainetConstants.Water.WATER_RESTORE_SHORTCODE;
			String restoreRefferenceId = null;
			Organisation org = organisationService.getOrganisationById(orgId);
			if (isNew) {
				Long sequenceNo = seqGenFunctionUtility.generateSequenceNo("WT", "TB_WT_CCN_RESTORATION", "REST_ID",
						orgId, MainetConstants.FlagC, restoreId);
				restoreRefferenceId = org.getOrgShortNm() + MainetConstants.WINDOWS_SLASH + restoreCode
						+ MainetConstants.WINDOWS_SLASH + cutOffId + MainetConstants.WINDOWS_SLASH + restoreId
						+ MainetConstants.WINDOWS_SLASH + String.format("%03d", sequenceNo);

			} else {
				Long sequenceNo = seqGenFunctionUtility.generateSequenceNo("WT", "TB_WT_CCN_RESTORATION", "REST_ID",
						orgId, MainetConstants.FlagC, revId);
				restoreRefferenceId = org.getOrgShortNm() + MainetConstants.WINDOWS_SLASH + restoreCode
						+ MainetConstants.WINDOWS_SLASH + cutOffId + MainetConstants.WINDOWS_SLASH + revId
						+ MainetConstants.WINDOWS_SLASH + String.format("%03d", sequenceNo);

			}
			WorkflowTaskAction prepareWorkFlowTaskAction = null;
			Long taskId = null;
			if (sendBackflag.equals(MainetConstants.FlagU)) {
				prepareWorkFlowTaskAction = prepareWorkFlowTaskActionUpdate(getWorkflowActionDto());
				prepareWorkFlowTaskAction.setDecision(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
				taskId = getTaskId();
			} else {
				prepareWorkFlowTaskAction = prepareWorkFlowTaskActionCreate(restoreRefferenceId);
				taskId = workFlowMas.getWfId();
			}
			cutOffRestorationWorkflowService.initiateWorkFlowCutOffService(prepareWorkFlowTaskAction, taskId,
					"MeterRestoration.html", sendBackflag, MainetConstants.Water.WATER_RESTORE_SHORTCODE);
		}
	}

	/*
	 * public boolean callWorkflow() {
	 * 
	 * WorkflowTaskAction workFlowActionDto = getWorkflowActionDto(); Employee emp =
	 * UserSession.getCurrent().getEmployee(); ServiceMaster sm =
	 * iServiceMasterService.getServiceMasterByShortCode(
	 * MainetConstants.Water.WATER_RESTORE_SHORTCODE,
	 * UserSession.getCurrent().getOrganisation().getOrgid());
	 * iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp,
	 * UserSession.getCurrent().getOrganisation().getOrgid(), sm.getSmServiceId());
	 * WorkflowRequest workflowRequest =
	 * workflowRequestService.getWorkflowRequestByAppIdOrRefId(
	 * workFlowActionDto.getApplicationId(), workFlowActionDto.getReferenceId(),
	 * UserSession.getCurrent().getOrganisation().getOrgid()); final Long
	 * consumerInfoId = getMeterCutOffResDTO().getCsIdn(); final TbWaterCutOffEntity
	 * tbWaterCutOffEntity =
	 * meterCutOffRestorationService.getcutOffDetails(consumerInfoId);
	 * 
	 * if(getAprvFlag().equals("A") && !getAppovalStatus().equals("R")) {
	 * 
	 * if (workflowRequest != null &&
	 * workflowRequest.getStatus().equals(MainetConstants.WorkFlow.Status.CLOSED)) {
	 * if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.
	 * APPROVED)) { meterCutOffRestorationService.updateCutOffStatus(consumerInfoId,
	 * MainetConstants.Water.RESTORE_STATUS);
	 * 
	 * meterCutOffRestorationService.updateCutoffRestoreStatusInCsmrInfo(
	 * meterCutOffResDTO.getCsIdn(),
	 * UserSession.getCurrent().getOrganisation().getOrgid(),
	 * MainetConstants.Water.RESTORE_STATUS);
	 * 
	 * meterCutOffRestorationService.updateRestoreAprvFlag(tbWaterCutOffEntity.
	 * getCutId(), MainetConstants.Water.APPROVAL_STATUS_APPROVED);
	 * setAppovalStatus(MainetConstants.Water.APPROVAL_STATUS_APPROVED); } else {
	 * setAppovalStatus(MainetConstants.Water.APPROVAL_STATUS_REJECT);
	 * meterCutOffRestorationService.updateRestoreAprvFlag(tbWaterCutOffEntity.
	 * getCutId(), MainetConstants.Water.APPROVAL_STATUS_REJECT);
	 * 
	 * } } }
	 * 
	 * return true;
	 * 
	 * }
	 */

	public boolean callWorkflow() {
		final boolean result = validateFormData(getMeterCutOffResDTO(), getNewMeterMasDTO(), meteredFlag,
				newMeterResFlag);
		if (result || hasValidationErrors()) {
			hasError = MainetConstants.MENU.Y;
			return false;
		}
		Organisation organisation = new Organisation();
		organisation.setOrgid(UserSession.getCurrent().getOrganisation().getOrgid());
		meterCutOffResDTO.setOrgId(organisation.getOrgid());
		
		final Long consumerInfoId = getMeterCutOffResDTO().getCsIdn();
		meterCutOffRestorationDTO.setCsIdn(consumerInfoId);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		Employee emp = UserSession.getCurrent().getEmployee();
		workFlowActionDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		workFlowActionDto.setEmpId(emp.getEmpId());
		if(workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
			workFlowActionDto.setSendBackToGroup(0);
			workFlowActionDto.setSendBackToLevel(0);
		}
		return meterCutOffRestorationService.saveMeterRestoreDecision(meterCutOffResDTO.getRestId(),
				meterCutOffResDTO.getMeterCutId(), orgId, emp, workFlowActionDto, meterCutOffResDTO, organisation);
	}

	/**
	 * @param workflowActionDto
	 */
	private WorkflowTaskAction prepareWorkFlowTaskActionUpdate(WorkflowTaskAction workflowActionDto) {

		getWorkflowActionDto().setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		workflowActionDto.setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
		workflowActionDto.setEmpType(UserSession.getCurrent().getEmployee().getEmplType());
		workflowActionDto.setEmpName(UserSession.getCurrent().getEmployee().getEmplname());
		workflowActionDto.setEmpEmail(UserSession.getCurrent().getEmployee().getEmpemail());

		workflowActionDto.setDateOfAction(new Date());
		workflowActionDto.setCreatedDate(new Date());
		workflowActionDto.setCreatedBy(UserSession.getCurrent().getEmployee().getEmpId());
		workflowActionDto.setReferenceId(getWorkflowActionDto().getReferenceId());
		workflowActionDto.setPaymentMode(MainetConstants.FlagF);
		workflowActionDto.setIsFinalApproval(false);
		workflowActionDto.setTaskId(getTaskId());
		return workflowActionDto;

	}

	// set all relevant Work flow Task Action Data For initiating Work Flow -initial
	// request
	public WorkflowTaskAction prepareWorkFlowTaskActionCreate(String serialNo) {
		WorkflowTaskAction taskAction = new WorkflowTaskAction();
		taskAction.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		taskAction.setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
		taskAction.setEmpType(UserSession.getCurrent().getEmployee().getEmplType());
		taskAction.setDateOfAction(new Date());
		taskAction.setCreatedDate(new Date());
		taskAction.setCreatedBy(UserSession.getCurrent().getEmployee().getEmpId());
		taskAction.setEmpName(UserSession.getCurrent().getEmployee().getEmplname());
		taskAction.setEmpEmail(UserSession.getCurrent().getEmployee().getEmpemail());
		taskAction.setReferenceId(serialNo);
		taskAction.setPaymentMode(MainetConstants.FlagF);
		return taskAction;
	}
	
	public List<LookUp> getReversedLevelData(String baseLookupCode) { 
    	List<LookUp> levelData = getLevelData(baseLookupCode); 
    	Collections.reverse(levelData); 
    	return levelData; 
    }

	public TbMeterMas getMeterMasPreviousDetailDTO() {
		return meterMasPreviousDetailDTO;
	}

	public void setMeterMasPreviousDetailDTO(final TbMeterMas meterMasPreviousDetailDTO) {
		this.meterMasPreviousDetailDTO = meterMasPreviousDetailDTO;
	}

	public MeterCutOffRestorationDTO getMeterCutOffResDTO() {
		return meterCutOffResDTO;
	}

	public void setMeterCutOffResDTO(final MeterCutOffRestorationDTO meterCutOffResDTO) {
		this.meterCutOffResDTO = meterCutOffResDTO;
	}

	public List<MeterCutOffRestorationDTO> getCutOffRestorationDTO() {
		return cutOffRestorationDTO;
	}

	public void setCutOffRestorationDTO(final List<MeterCutOffRestorationDTO> cutOffRestorationDTO) {
		this.cutOffRestorationDTO = cutOffRestorationDTO;
	}

	public String getMeteredFlag() {
		return meteredFlag;
	}

	public void setMeteredFlag(final String meteredFlag) {
		this.meteredFlag = meteredFlag;
	}

	public String getHasError() {
		return hasError;
	}

	public void setHasError(final String hasError) {
		this.hasError = hasError;
	}

	public String getPremiseType() {
		return premiseType;
	}

	public void setPremiseType(final String premiseType) {
		this.premiseType = premiseType;
	}

	public String getTarrifCategory() {
		return tarrifCategory;
	}

	public void setTarrifCategory(final String tarrifCategory) {
		this.tarrifCategory = tarrifCategory;
	}

	public String getConnectionSize() {
		return connectionSize;
	}

	public void setConnectionSize(final String connectionSize) {
		this.connectionSize = connectionSize;
	}

	public String getConsumerName() {
		return consumerName;
	}

	public void setConsumerName(final String consumerName) {
		this.consumerName = consumerName;
	}

	public String getNewMeterResFlag() {
		return newMeterResFlag;
	}

	public void setNewMeterResFlag(final String newMeterResFlag) {
		this.newMeterResFlag = newMeterResFlag;
	}

	/**
	 * @return the newMeterValidation
	 */
	public String getNewMeterValidation() {
		return newMeterValidation;
	}

	/**
	 * @param newMeterValidation
	 *            the newMeterValidation to set
	 */
	public void setNewMeterValidation(final String newMeterValidation) {
		this.newMeterValidation = newMeterValidation;
	}

	/**
	 * @return the newMeterMasDTO
	 */
	public TbMeterMas getNewMeterMasDTO() {
		return newMeterMasDTO;
	}

	/**
	 * @param newMeterMasDTO
	 *            the newMeterMasDTO to set
	 */
	public void setNewMeterMasDTO(final TbMeterMas newMeterMasDTO) {
		this.newMeterMasDTO = newMeterMasDTO;
	}

	public String getCutOffDate() {
		return cutOffDate;
	}

	public void setCutOffDate(String cutOffDate) {
		this.cutOffDate = cutOffDate;
	}

	public String getMeterCutOffReason() {
		return meterCutOffReason;
	}

	public void setMeterCutOffReason(String meterCutOffReason) {
		this.meterCutOffReason = meterCutOffReason;
	}

	public String getMeterCutOffReading() {
		return meterCutOffReading;
	}

	public void setMeterCutOffReading(String meterCutOffReading) {
		this.meterCutOffReading = meterCutOffReading;
	}

	public MeterCutOffRestorationDTO getMeterCutOffRestorationDTO() {
		return meterCutOffRestorationDTO;
	}

	public void setMeterCutOffRestorationDTO(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		this.meterCutOffRestorationDTO = meterCutOffRestorationDTO;
	}

	public String getApprovalViewFlag() {
		return approvalViewFlag;
	}

	public void setApprovalViewFlag(String approvalViewFlag) {
		this.approvalViewFlag = approvalViewFlag;
	}

	public String getAppovalStatus() {
		return appovalStatus;
	}

	public void setAppovalStatus(String appovalStatus) {
		this.appovalStatus = appovalStatus;
	}

	public String getApprovalProcess() {
		return approvalProcess;
	}

	public void setApprovalProcess(String approvalProcess) {
		this.approvalProcess = approvalProcess;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public String getCutStatus() {
		return cutStatus;
	}

	public void setCutStatus(String cutStatus) {
		this.cutStatus = cutStatus;
	}

	public String getMeterSize() {
		return meterSize;
	}

	public void setMeterSize(String meterSize) {
		this.meterSize = meterSize;
	}

	public String getMeterNumber() {
		return meterNumber;
	}

	public void setMeterNumber(String meterNumber) {
		this.meterNumber = meterNumber;
	}

	public String getCsmrCutStatus() {
		return csmrCutStatus;
	}

	public void setCsmrCutStatus(String csmrCutStatus) {
		this.csmrCutStatus = csmrCutStatus;
	}

	public List<LookUp> getRestorationReason() {
		return restorationReason;
	}

	public void setRestorationReason(List<LookUp> restorationReason) {
		this.restorationReason = restorationReason;
	}

	public List<CFCAttachment> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<CFCAttachment> documentList) {
		this.documentList = documentList;
	}

	public String getSendBackEdit() {
		return sendBackEdit;
	}

	public void setSendBackEdit(String sendBackEdit) {
		this.sendBackEdit = sendBackEdit;
	}

	public Long getBinderNumber() {
		return binderNumber;
	}

	public void setBinderNumber(Long binderNumber) {
		this.binderNumber = binderNumber;
	}

	public Long getFolioNumber() {
		return folioNumber;
	}

	public void setFolioNumber(Long folioNumber) {
		this.folioNumber = folioNumber;
	}
	
	

}
