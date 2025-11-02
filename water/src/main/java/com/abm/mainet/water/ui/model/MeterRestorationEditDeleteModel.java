package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.MeterCutOffRestorationService;

/**
 * @author Manish.Chaurasiya
 *
 */
@Primary @Component
@Scope("session")
public class MeterRestorationEditDeleteModel extends AbstractFormModel {

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Autowired
	private HelpDeskService helpDeskService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	@Autowired
	private NewWaterRepository waterRepository;

	private static final long serialVersionUID = -8253477696270034730L;

	private MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
	private MeterCutOffRestorationDTO meterRestorationEdit = new MeterCutOffRestorationDTO();
	private List<MeterCutOffRestorationDTO> meterRestorationList = new ArrayList<>();
	private String aprvFlag;
	private String wardWiseStatus;
	private String pendingStatus;
	private String hasError = MainetConstants.MENU.N;
	private Long binderNumber;
	private Long folioNumber;

	/* Get List Of Restore Connection */

	public boolean getConnectionRestorationDetails(String csCcn) {
		List<MeterCutOffRestorationDTO> restoreConnectionList = null;
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		
		TbWtCsmrInfoEntity csmrInfo = meterCutOffRestorationService.getConnectionDetailsByConnNumber(csCcn, orgId,locId);/*waterRepository.getccnDataFromCsmrInfoBNyCcn(csCcn);*/
		if (csmrInfo != null) {
			if (csmrInfo.getCsCodDwzId2() != null) {
				Long binderNumber = csmrInfo.getCsCodDwzId2();
				setBinderNumber(binderNumber);

			}

			if (csmrInfo.getCsCodDwzId3() != null) {
				Long folioNumber = csmrInfo.getCsCodDwzId3();
			    setFolioNumber(folioNumber);
			}
			/*if (locId == csmrInfo.getLocId()) {*/
				setWardWiseStatus(MainetConstants.Water.YES);
				boolean aprovalStatus = meterCutOffRestorationService
						.isRestorationEditAprvStatusPending(csmrInfo.getCsIdn(),MainetConstants.FlagE);
				if (!aprovalStatus) {
					this.setPendingStatus(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
					restoreConnectionList = meterCutOffRestorationService
							.fetchConnectionRestoreDetails(csmrInfo.getCsIdn());
					if (restoreConnectionList != null && !restoreConnectionList.isEmpty()) {
						setMeterRestorationList(restoreConnectionList);
						return true;
					} else {
						setMeterRestorationList(restoreConnectionList);
						return false;
					}
				} else {
					this.setPendingStatus(MainetConstants.Water.APPROVAL_STATUS_PENDING);
					setMeterRestorationList(restoreConnectionList);
					return true;
				}
			/*} else {
				setWardWiseStatus(MainetConstants.Water.NO);
				setMeterRestorationList(restoreConnectionList);
				return true;
			}*/

		} else {
			setWardWiseStatus(MainetConstants.Water.NO);
			setMeterRestorationList(restoreConnectionList);
			return false;
		}

	}
	/* view Restore Details */

	public boolean viewRestoreDetails(Long restId, String conNo) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		MeterCutOffRestorationDTO restoreAprvCheckDTO = meterCutOffRestorationService
				.fetchRestorateEditDetailsByRestId(restId, MainetConstants.Water.RESTORATION_EDIT);
		if (restoreAprvCheckDTO != null) {
			setAprvFlag(restoreAprvCheckDTO.getAprvFlag());
		} else {
			setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_NEW);
		}
		final TbWtCsmrInfoEntity consumerInfo = meterCutOffRestorationService.getConnectionDetailsByConcNoWithOutLocId(conNo);
		
		if(consumerInfo.getCsCodDwzId2() !=null)
		{
			Long binderNumber = consumerInfo.getCsCodDwzId2();
			setBinderNumber(binderNumber);
		}
		
		if(consumerInfo.getCsCodDwzId3() !=null) {
			Long folioNumber = consumerInfo.getCsCodDwzId3();
		     setFolioNumber(folioNumber);
		}
		MeterCutOffRestorationDTO meterRestore = meterCutOffRestorationService.viewRestoreDetails(restId, orgId, conNo,locId);
		if (meterRestore != null) {
			meterRestore.setRestId(restId);
			setMeterCutOffRestorationDTO(meterRestore);
			return true;
		}
		return false;
	}

	@Override
	public boolean saveForm() {
		final boolean result = validateData(meterCutOffRestorationDTO);
		if (!result ||hasValidationErrors()) {
			hasError = MainetConstants.MENU.Y;
			return false;
		}
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		meterCutOffRestorationDTO.setOrgId(orgId);
		meterCutOffRestorationDTO.setLangId(UserSession.getCurrent().getLanguageId());
		meterCutOffRestorationDTO.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		meterCutOffRestorationDTO.setLmodDate(new Date());
		meterCutOffRestorationDTO.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
		meterCutOffRestorationDTO.setDeptId(deptId);
		meterCutOffRestorationDTO.setLocId(Integer.parseInt(locId.toString()));
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.WATER_RESTORE_EDIT_SHORTCODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		meterCutOffRestorationDTO.setServiceId(sm.getSmServiceId());
		try {
			meterCutOffRestorationService.saveRestorationEditDetails(meterCutOffRestorationDTO);
			return true;
		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Saving  Meter Restoration has not been saved due to some technical problem.",
					e);
		}

	}

	private boolean validateData(final MeterCutOffRestorationDTO dto) {
		boolean status = false;
		status = meterCutOffRestorationService.compareOldAndNewRestorationEditEntry(dto);
		if(!status) {
			addValidationError(getAppSession().getMessage("You Didn't Change Anything! Please Update"));
		}
		return status;
	}

	public boolean showPreviousAndUpdatedRestoreDetails(Long restAprvId, String csCcn) {
		boolean status = false;
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		MeterCutOffRestorationDTO meterRestoreEdited = meterCutOffRestorationService
				.fetchRestoreEditDetailsByCutAprvId(restAprvId);
		if (meterRestoreEdited != null) {
			status = true;
			setMeterRestorationEdit(meterRestoreEdited);
			MeterCutOffRestorationDTO meterCutOffPrevious = meterCutOffRestorationService
					.viewRestoreDetails(meterRestoreEdited.getRestId(), orgId, csCcn,locId);
			if (meterCutOffPrevious != null) {
				setMeterCutOffRestorationDTO(meterCutOffPrevious);
				status = true;
			}
		}
		return status;
	}

	public boolean callWorkflow() {
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		Employee emp = UserSession.getCurrent().getEmployee();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		Integer aprvBy = (int) (long) locId;
		workFlowActionDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		workFlowActionDto.setEmpId(emp.getEmpId());
		return meterCutOffRestorationService.saveRestoreEditDecision(meterRestorationEdit.getRestAprvId(), orgId, emp,
				workFlowActionDto, aprvBy, meterRestorationEdit);
	}

	/* Getter And Setter */

	public MeterCutOffRestorationDTO getMeterCutOffRestorationDTO() {
		return meterCutOffRestorationDTO;
	}

	public String getWardWiseStatus() {
		return wardWiseStatus;
	}

	public void setWardWiseStatus(String wardWiseStatus) {
		this.wardWiseStatus = wardWiseStatus;
	}

	public void setMeterCutOffRestorationDTO(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		this.meterCutOffRestorationDTO = meterCutOffRestorationDTO;
	}

	public MeterCutOffRestorationDTO getMeterRestorationEdit() {
		return meterRestorationEdit;
	}

	public void setMeterRestorationEdit(MeterCutOffRestorationDTO meterRestorationEdit) {
		this.meterRestorationEdit = meterRestorationEdit;
	}

	public List<MeterCutOffRestorationDTO> getMeterRestorationList() {
		return meterRestorationList;
	}

	public void setMeterRestorationList(List<MeterCutOffRestorationDTO> meterRestorationList) {
		this.meterRestorationList = meterRestorationList;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public String getPendingStatus() {
		return pendingStatus;
	}

	public void setPendingStatus(String pendingStatus) {
		this.pendingStatus = pendingStatus;
	}

	public String getHasError() {
		return hasError;
	}

	public void setHasError(String hasError) {
		this.hasError = hasError;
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
