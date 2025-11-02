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

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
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
public class MeterCutOffEditDeleteModel extends AbstractFormModel {

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	private static final long serialVersionUID = 902083273507449333L;

	private static final Logger LOGGER = Logger.getLogger(MeterCutOffEditDeleteModel.class);

	private MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
	private MeterCutOffRestorationDTO meterCutOffEdit = new MeterCutOffRestorationDTO();
	private List<MeterCutOffRestorationDTO> meterCutOffList = new ArrayList<>();
	private String aprvFlag;
	private String wardStatus;
	private String pendingStatus;
	private Long binderNumber;
	private Long folioNumber;
	private String hasError = MainetConstants.MENU.N;
	private Date csDate; 
	

	public boolean getConnectionCutOffDetails(String csCcn) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();

		TbWtCsmrInfoEntity csmrInfo = meterCutOffRestorationService.getConnectionDetailsByConnNumber(csCcn, orgId,locId);
		if (csmrInfo.getCsCodDwzId2() != null) {
			binderNumber = csmrInfo.getCsCodDwzId2();
	         setBinderNumber(binderNumber);
		}
		if(csmrInfo.getCsCodDwzId3() !=null) {
			folioNumber= csmrInfo.getCsCodDwzId3();
			setFolioNumber(folioNumber);
		}
		if(csmrInfo.getCsDate() !=null) {
			setCsDate(csmrInfo.getCsDate());
			
		}
		
		
		List<MeterCutOffRestorationDTO> cutOffList = null;
		if (csmrInfo != null) {
			/*if (locId == csmrInfo.getLocId()) {*/
				setWardStatus(MainetConstants.Water.YES);
				boolean aprovalStatus = meterCutOffRestorationService
						.getCutOffAprvStatusInCutOffAprv(csmrInfo.getCsIdn(),MainetConstants.FlagE);
				if (!aprovalStatus) {
					this.setPendingStatus(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
					cutOffList = meterCutOffRestorationService.fetchConnectionCutOffDetails(csmrInfo.getCsIdn());
					if (cutOffList != null && !cutOffList.isEmpty()) {
					    setMeterCutOffList(cutOffList);
						return true;
					} else {
						setMeterCutOffList(cutOffList);
						return false;
					}
				} else {
					this.setPendingStatus(MainetConstants.Water.APPROVAL_STATUS_PENDING);
					setMeterCutOffList(cutOffList);
					return true;
				}
			/*} else {
				setWardStatus(MainetConstants.Water.NO);
				setMeterCutOffList(cutOffList);
				return true;
			}
*/
		} else {
			setWardStatus(MainetConstants.Water.NO);
			setMeterCutOffList(cutOffList);
			return false;
		}
	}

	public boolean viewCutOffDetails(Long cutOffId) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		MeterCutOffRestorationDTO cutAprvCheckDTO = meterCutOffRestorationService
				.fetchCutOffEditDetailsByCutId(cutOffId,MainetConstants.FlagE);
		if (cutAprvCheckDTO != null) {
			setAprvFlag(cutAprvCheckDTO.getAprvFlag());
		} else {
			setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_NEW);
		}
		MeterCutOffRestorationDTO meterCutOff = meterCutOffRestorationService.viewCutOffDetails(cutOffId, orgId);
		if(meterCutOff != null) {
			
			
			final TbWtCsmrInfoEntity consumerInfo = meterCutOffRestorationService.getConnectionDetailsByConcNoWithOutLocId(meterCutOff.getConnectionNo());
			
			if(consumerInfo.getCsCodDwzId2() !=null)
			{
				Long binderNumber = consumerInfo.getCsCodDwzId2();
				setBinderNumber(binderNumber);
			}
			
			if(consumerInfo.getCsCodDwzId3() !=null) {
				Long folioNumber = consumerInfo.getCsCodDwzId3();
			     setFolioNumber(folioNumber);
			}
		}
		if (meterCutOff != null) {
			setMeterCutOffRestorationDTO(meterCutOff);
			return true;
		}
		return false;
	}

	@Override
	public boolean saveForm() {
		
		final boolean result = validateFormData(meterCutOffRestorationDTO);
		if (result || hasValidationErrors()) {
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
				MainetConstants.Water.WATER_CUTOFF_EDIT_SHORTCODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		meterCutOffRestorationDTO.setServiceId(sm.getSmServiceId());
		try {
			meterCutOffRestorationService.saveCutOffEditDetails(meterCutOffRestorationDTO);
			return true;
		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Saving  Meter Cut-Off has not been saved due to some technical problem.",
					e);
		}
	}
	
	private boolean validateFormData(final MeterCutOffRestorationDTO cutOffRestorationDTO) {

		boolean status = false;
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();

		TbWtCsmrInfoEntity csmrInfo = meterCutOffRestorationService.getConnectionDetailsByConnNumber(cutOffRestorationDTO.getConnectionNo(), orgId,locId);
		//Date cutDate = Utility.stringToDate(cutOffRestorationDTO.getMeterCutOffDate());
		if(csmrInfo != null && csmrInfo.getCsDate() != null) {
		 if ((cutOffRestorationDTO.getMeterCutOffDate() == null)|| cutOffRestorationDTO.getMeterCutOffDate().equals(MainetConstants.BLANK)) {
		    addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectiondate"));
			status = true;
           }else if(cutOffRestorationDTO.getMeterCutOffDate().compareTo(csmrInfo.getCsDate()) < 0) {
        	addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectiondate"));
			status = true;
            }
		 }else {
			 addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectionNull"));
			 status = true;
		}
	
		return status;
	}
	

	public boolean showPreviousAndEditedCutOffDetails(Long cutOffAprvId) {
		boolean status = false;
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		MeterCutOffRestorationDTO meterCutOffEdited = meterCutOffRestorationService
				.fetchCutOffEditDetailsByCutAprvId(cutOffAprvId);
		if (meterCutOffEdited != null) {
			setMeterCutOffEdit(meterCutOffEdited);
			MeterCutOffRestorationDTO meterCutOffPrevious = meterCutOffRestorationService
					.viewCutOffDetails(meterCutOffEdited.getMeterCutId(), orgId);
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
		/*Update Date And Update by Added...It will update in TB_WT_CCN_CUTOFF TABLE*/
		meterCutOffEdit.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		meterCutOffEdit.setUpdatedAt(Integer.parseInt(UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId().toString()));
		meterCutOffEdit.setUpdateBy(Integer.parseInt(meterCutOffEdit.getUserId().toString()));
		meterCutOffEdit.setUpdatedDate(new Date());
		meterCutOffEdit.setCutUpdatedIp(UserSession.getCurrent().getEmployee().getEmppiservername());
		return meterCutOffRestorationService.saveDecision(meterCutOffEdit.getCutAprvId(), orgId, emp, workFlowActionDto,
				aprvBy, meterCutOffEdit);
	}

	/* Getter And Setter */

	public MeterCutOffRestorationDTO getMeterCutOffRestorationDTO() {
		return meterCutOffRestorationDTO;
	}

	public void setMeterCutOffRestorationDTO(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		this.meterCutOffRestorationDTO = meterCutOffRestorationDTO;
	}

	public List<MeterCutOffRestorationDTO> getMeterCutOffList() {
		return meterCutOffList;
	}

	public void setMeterCutOffList(List<MeterCutOffRestorationDTO> meterCutOffList) {
		this.meterCutOffList = meterCutOffList;
	}

	public MeterCutOffRestorationDTO getMeterCutOffEdit() {
		return meterCutOffEdit;
	}

	public void setMeterCutOffEdit(MeterCutOffRestorationDTO meterCutOffEdit) {
		this.meterCutOffEdit = meterCutOffEdit;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public String getWardStatus() {
		return wardStatus;
	}

	public void setWardStatus(String wardStatus) {
		this.wardStatus = wardStatus;
	}

	public String getPendingStatus() {
		return pendingStatus;
	}

	public void setPendingStatus(String pendingStatus) {
		this.pendingStatus = pendingStatus;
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

	public String getHasError() {
		return hasError;
	}

	public void setHasError(String hasError) {
		this.hasError = hasError;
	}

	public Date getCsDate() {
		return csDate;
	}

	public void setCsDate(Date csDate) {
		this.csDate = csDate;
	}

}
