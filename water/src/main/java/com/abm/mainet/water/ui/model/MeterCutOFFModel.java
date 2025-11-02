package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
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
import com.abm.mainet.common.integration.dms.domain.AttachDocs;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.master.dto.TbDepartment;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.water.dao.MeterCutOffRestorationRepository;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.ibm.icu.text.SimpleDateFormat;

/**
 * @author Arun.Chavda
 *
 */

@Primary @Component
@Scope("session")
public class MeterCutOFFModel extends AbstractFormModel {

	private static final long serialVersionUID = 1426673231439790393L;
	private static final Logger LOGGER = Logger.getLogger(MeterCutOFFModel.class);
	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Resource
	private TbDepartmentService iTbDepartmentService;

	@Resource
	private IWorkflowTyepResolverService iWorkflowTyepResolverService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	@Autowired
	private WaterCommonService waterCommonService;

	@Resource
	private MeterCutOffRestorationRepository meterCutOffRestorationRepository;

	@Autowired
	private TbMrdataService tbMrdataService;

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private IChecklistVerificationService iChecklistVerificationService;

	private TbMeterMas meterMasPreviousDetailDTO = new TbMeterMas();
	private MeterCutOffRestorationDTO meterCutOffResDTO = new MeterCutOffRestorationDTO();
	private List<MeterCutOffRestorationDTO> cutOffRestorationDTO = new ArrayList<>(0);

	private List<TbDepartment> departmentsList;
	private List<TbLocationMas> locList = new ArrayList<>();
	private List<EmployeeBean> empList = new ArrayList<>();
	private List<AttachDocs> attachDocsList = new ArrayList<>();
	private List<CFCAttachment> documentList = new ArrayList<>();

	private String meteredFlag;
	private String hasError = MainetConstants.MENU.N;
	private String premiseType;
	private String tarrifCategory;
	private String connectionSize;
	private String consumerName;
	private String billingActiveFlag;
	private Long binderNumber;
	private String wardName;
	private Long cutOffReading;
	private String meterNumber;
	private String approvalProcess = "N";
	private String modeType;
	private String approvalViewFlag;
	private String appovalStatus;
	private Long serviceId;
	private String aprvFlag;
	private String cutStatus;
	private String meterSize;
	private String meterReadingStatus;
	private String csmrCutOffStatus;
	private String noMeterReading;
	private String sendBackEdit;
	private Date lastCutDate;
	private Long folioNumber;
	private Date csDate;  

	@Override
	public boolean saveForm() {

		final boolean result = validateFormData(meterCutOffResDTO, meteredFlag);
		if (result || hasValidationErrors()) {
			hasError = MainetConstants.MENU.Y;
			return false;
		}
		boolean status;
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		meterCutOffResDTO.setDeptId(deptId);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.WATER_CUTOFF_SHORTCODE, UserSession.getCurrent().getOrganisation().getOrgid());
		meterCutOffResDTO.setServiceId(sm.getSmServiceId());

		meterCutOffResDTO.setOrgId(orgId);
		meterCutOffResDTO.setLangId(UserSession.getCurrent().getLanguageId());
		meterCutOffResDTO.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		meterCutOffResDTO.setLmodDate(new Date());
		meterCutOffResDTO.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
		meterCutOffResDTO.setMmMtnid(getMeterMasPreviousDetailDTO().getMmMtnid());
		if (null != billingActiveFlag) {
			meterCutOffResDTO.setMeterBillingFlag(MainetConstants.MeterCutOffRestoration.BILLING_STATUS_ACTIVE);
		} else {
			meterCutOffResDTO.setMeterBillingFlag(MainetConstants.MeterCutOffRestoration.BILLING_STATUS_INACTIVE);
		}
		meterCutOffResDTO.setMeteredFlag(getMeteredFlag());
		try {
			meterCutOffRestorationService.saveCutOffRestorationDetails(meterCutOffResDTO, null, MainetConstants.BLANK,
					MainetConstants.MeterCutOffRestoration.METER_CUTOFF,
					MainetConstants.MeterCutOffRestoration.METER_STATUS_INACTIVE);
			return true;
		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Meter Cut-Off has not been saved due to some technical problem.", e);
		}
	}

	private boolean validateFormData(final MeterCutOffRestorationDTO cutOffRestorationDTO, final String meteredFlag) {

		boolean status = false;

		if ((cutOffRestorationDTO.getConnectionNo() == null)
				|| cutOffRestorationDTO.getConnectionNo().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectionNo"));
			status = true;
		}
		 
		Date cutDate = Utility.stringToDate(cutOffRestorationDTO.getCutResDate());
		if ((cutOffRestorationDTO.getCutResDate() == null)|| cutOffRestorationDTO.getCutResDate().equals(MainetConstants.BLANK)||cutDate.compareTo(getCsDate()) < 0) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectiondate"));
			status = true;
        } 
		

		if ((cutOffRestorationDTO.getMeterCutOffReason() == null)
				|| cutOffRestorationDTO.getMeterCutOffReason().longValue() == 0l) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.reason"));
			status = true;
		}

		if ((cutOffRestorationDTO.getCutResDate() == null)
				|| cutOffRestorationDTO.getCutResDate().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.date"));
			status = true;
		}
		if (getNoMeterReading() == null) {
			setNoMeterReading("N");
		} else {
			setNoMeterReading("Y");
		}

		if ((cutOffRestorationDTO.getSanctionNumber() == null)
				|| cutOffRestorationDTO.getSanctionNumber().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.sanctionNo"));
			status = true;
		}

		if (MainetConstants.MENU.Y.equals(meteredFlag)) {

			if (!getNoMeterReading().equals("Y")) {
				if ((cutOffRestorationDTO.getMeterCutOffReading() == null)
						|| (cutOffRestorationDTO.getMeterCutOffReading().longValue() == 0l)) {
					addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.meterReading"));
					status = true;
				}
			}
		}

		return status;
	}

	@SuppressWarnings("unused")
	public String getConnectionCsmrInfo(Long cutOffId, Long orgId, Long locId) {

		final Organisation organisation = UserSession.getCurrent().getOrganisation();
		TbWaterCutOffEntity cutOffEntity = meterCutOffRestorationService.getCutOffDetailByCutOffId(cutOffId, orgId);
		final TbWtCsmrInfoEntity consumerInfo = waterCommonService
				.getTbWaterConnectionDetailsById(cutOffEntity.getCutCcnId(), orgId);
		final TbMeterMasEntity tbMeterMasEntity = meterCutOffRestorationService
				.getMeterDetails(consumerInfo.getCsMeterId(), organisation.getOrgid());
		final StringBuilder builder = new StringBuilder();
		String premiseType = MainetConstants.BLANK;
		String tarrifCategory = MainetConstants.BLANK;
		String connectionSize = MainetConstants.BLANK;
		String meterSize = MainetConstants.BLANK;
		String status = MainetConstants.BLANK;
		Long binderNumber = MainetConstants.ZERO_LONG;
		String wardName = MainetConstants.BLANK;
		String meterNumber = MainetConstants.BLANK;
		String mtrFlag = MainetConstants.BLANK;
		String mtrRdgSts = MainetConstants.BLANK;
		Long folioNumber = MainetConstants.ZERO_LONG;

		final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FRMAT);
		meterCutOffResDTO.setMeterCutOffReason(cutOffEntity.getCutReasonAqId());
		meterCutOffResDTO.setMeterCutOffDate(cutOffEntity.getCutCutoffDate());
		meterCutOffResDTO.setMeterCutOffReading(cutOffEntity.getCutCutOffRdg());
		meterCutOffResDTO.setSanctionNumber(cutOffEntity.getCutSanctionN());
		meterCutOffResDTO.setCsIdn(cutOffEntity.getCutCcnId());
		if (null != consumerInfo) {
			getMeterCutOffResDTO().setConnectionNo(consumerInfo.getCsCcn());
			setConsumerName(consumerInfo.getCsName());
			if (consumerInfo.getCsTrmGroup1() != null) {
				final LookUp tarrifCate = CommonMasterUtility.getHierarchicalLookUp(consumerInfo.getCsTrmGroup1(),
						organisation);
				tarrifCategory = tarrifCate.getLookUpDesc();
				setTarrifCategory(tarrifCategory);
			}
			if (consumerInfo.getCsMeteredCcn() != null) {
				final LookUp connectionType = CommonMasterUtility
						.getNonHierarchicalLookUpObject(consumerInfo.getCsMeteredCcn(), organisation);
				status = connectionType.getLookUpCode();
				// setMeteredFlag(status);
				if (status != null && status.equals(MainetConstants.Water.MTR)) {
					mtrFlag = MainetConstants.Water.YES;
					setNoMeterReading("Y");
				} else {
					mtrFlag = MainetConstants.Water.NO;
				}
				setMeteredFlag(mtrFlag);
				setNoMeterReading("N");
			}
			if (consumerInfo.getCsCodDwzId2() != null) {
				binderNumber = consumerInfo.getCsCodDwzId2();
				setBinderNumber(binderNumber);
			}
			if(consumerInfo.getCsCodDwzId3() !=null) {
				folioNumber= consumerInfo.getCsCodDwzId3();
				setFolioNumber(folioNumber);
			}
			if (consumerInfo.getCsMeterId() != null) {
				meterNumber = tbMeterMasEntity.getMmMtrno();
				setMeterNumber(meterNumber);

			}
			if (consumerInfo.getCsMeterId() != null) {
				if (tbMeterMasEntity.getMmMeterSizeId() != null) {
					final LookUp mtrSize = CommonMasterUtility
							.getNonHierarchicalLookUpObject(tbMeterMasEntity.getMmMeterSizeId(), organisation);
					meterSize = mtrSize.getLookUpDesc();
					setMeterSize(meterSize);
				}
			}

			if (consumerInfo.getLocId() != null) {
				wardName = tbMrdataService.findWardNameWise(consumerInfo.getLocId());
				setWardName(wardName);
				meterCutOffResDTO.setLocId((int) (long) consumerInfo.getLocId());

			}

			setDocumentList(iChecklistVerificationService
					.getDocumentUploadedByRefNo(meterCutOffResDTO.getCutOffEditApplicationId(), orgId));

			MeterCutOffRestorationDTO dto = meterCutOffRestorationService.getAllRemarksFromWorkFlow(meterCutOffResDTO);
			if (dto != null) {
				meterCutOffResDTO.setRemarks(dto.getRemarks());
			}
			Date lastcutDate = meterCutOffRestorationService.getLastCutOFFDateByCsId(meterCutOffResDTO.getCsIdn());
			if (lastcutDate != null) {
				setLastCutDate(lastcutDate);
			}
			/*
			 * if(!StringUtils.equals(lastcutDate.toString(),null)) {
			 * setLastCutDate(lastcutDate); }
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
		} else {
			builder.append("N");
		}
		return builder.toString();
	}

	public boolean callWorkflow() {
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		Employee emp = UserSession.getCurrent().getEmployee();
		workFlowActionDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		workFlowActionDto.setEmpId(emp.getEmpId());
		if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
			workFlowActionDto.setSendBackToGroup(0);
			workFlowActionDto.setSendBackToLevel(0);
		}
		return meterCutOffRestorationService.saveMeterCutOffDecision(meterCutOffResDTO.getMeterCutId(), orgId, emp,
				workFlowActionDto, meterCutOffResDTO);
	}

	public TbMeterMas getMeterMasPreviousDetailDTO() {
		return meterMasPreviousDetailDTO;
	}

	public void setMeterMasPreviousDetailDTO(final TbMeterMas meterMasPreviousDetailDTO) {
		this.meterMasPreviousDetailDTO = meterMasPreviousDetailDTO;
	}

	/**
	 * @return the meteredFlag
	 */
	public String getMeteredFlag() {
		return meteredFlag;
	}

	/**
	 * @param meteredFlag
	 *            the meteredFlag to set
	 */
	public void setMeteredFlag(final String meteredFlag) {
		this.meteredFlag = meteredFlag;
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

	/**
	 * @return the hasError
	 */
	public String getHasError() {
		return hasError;
	}

	/**
	 * @param hasError
	 *            the hasError to set
	 */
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

	public String getBillingActiveFlag() {
		return billingActiveFlag;
	}

	public void setBillingActiveFlag(final String billingActiveFlag) {
		this.billingActiveFlag = billingActiveFlag;
	}

	public Long getBinderNumber() {
		return binderNumber;
	}

	public void setBinderNumber(Long binderNumber) {
		this.binderNumber = binderNumber;
	}

	public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public Long getCutOffReading() {
		return cutOffReading;
	}

	public void setCutOffReading(Long cutOffReading) {
		this.cutOffReading = cutOffReading;
	}

	public String getMeterNumber() {
		return meterNumber;
	}

	public void setMeterNumber(String meterNumber) {
		this.meterNumber = meterNumber;
	}

	public String getApprovalProcess() {
		return approvalProcess;
	}

	public void setApprovalProcess(String approvalProcess) {
		this.approvalProcess = approvalProcess;
	}

	public List<TbDepartment> getDepartmentsList() {
		return departmentsList;
	}

	public void setDepartmentsList(List<TbDepartment> departmentsList) {
		this.departmentsList = departmentsList;
	}

	public List<TbLocationMas> getLocList() {
		return locList;
	}

	public void setLocList(List<TbLocationMas> locList) {
		this.locList = locList;
	}

	public List<EmployeeBean> getEmpList() {
		return empList;
	}

	public void setEmpList(List<EmployeeBean> empList) {
		this.empList = empList;
	}

	public String getModeType() {
		return modeType;
	}

	public void setModeType(String modeType) {
		this.modeType = modeType;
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

	public Long getServiceId() {
		return serviceId;
	}

	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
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

	public String getMeterReadingStatus() {
		return meterReadingStatus;
	}

	public void setMeterReadingStatus(String meterReadingStatus) {
		this.meterReadingStatus = meterReadingStatus;
	}

	public String getCsmrCutOffStatus() {
		return csmrCutOffStatus;
	}

	public void setCsmrCutOffStatus(String csmrCutOffStatus) {
		this.csmrCutOffStatus = csmrCutOffStatus;
	}

	public String getNoMeterReading() {
		return noMeterReading;
	}

	public void setNoMeterReading(String noMeterReading) {
		this.noMeterReading = noMeterReading;
	}

	public List<AttachDocs> getAttachDocsList() {
		return attachDocsList;
	}

	public void setAttachDocsList(List<AttachDocs> attachDocsList) {
		this.attachDocsList = attachDocsList;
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

	public Date getLastCutDate() {
		return lastCutDate;
	}

	public void setLastCutDate(Date lastCutDate) {
		this.lastCutDate = lastCutDate;
	}

	public Long getFolioNumber() {
		return folioNumber;
	}

	public void setFolioNumber(Long folioNumber) {
		this.folioNumber = folioNumber;
	}

	public Date getCsDate() {
		return csDate;
	}

	public void setCsDate(Date csDate) {
		this.csDate = csDate;
	}
	

}
