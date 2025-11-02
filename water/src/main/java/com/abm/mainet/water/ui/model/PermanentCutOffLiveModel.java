package com.abm.mainet.water.ui.model;

import java.io.Serializable;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.PermanentlyCutOffLiveDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.PermanentCutOffLiveService;

@Primary
@Component
@Scope("session")
public class PermanentCutOffLiveModel extends AbstractFormModel implements Serializable {

	@Autowired
	private PermanentCutOffLiveService permanentCutOffLiveService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	private static final long serialVersionUID = -2979452042458791686L;

	private PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO = new PermanentlyCutOffLiveDTO();
	private String hasError = MainetConstants.MENU.N;
	private String validFlag;
	private String viewFlag;
	private String flag;

	public void viewPermanentlyCutOffLiveDetails(Long perId, String ccnNumber) {
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		TbWtCsmrInfoDTO csmrInfoDto = getConnectionDetails(ccnNumber, orgId);
		PermanentlyCutOffLiveDTO dto = permanentCutOffLiveService.getPermanentCutOffLiveDetailsByPerId(perId);
		if (csmrInfoDto != null && dto != null) {
			getCutOffDetails(csmrInfoDto.getCsIdn(), dto);
			dto.setConsumerName(csmrInfoDto.getCsName());
			dto.setCcnStatus(csmrInfoDto.getCsCcnStatus());
			dto.setConnectionNo(csmrInfoDto.getCsCcn());
			dto.setOrgId(orgId);
			setPermanentlyCutOffLiveDTO(dto);
		}
	}
	public boolean callWorkflow() {
		UserSession session = UserSession.getCurrent();
		Long orgId = session.getOrganisation().getOrgid();
		Employee emp = session.getEmployee();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		workFlowActionDto.setOrgId(orgId);
		workFlowActionDto.setEmpId(emp.getEmpId());
		return permanentCutOffLiveService.saveDecisionAndPermanentCutAndLiveDetails(orgId, emp, workFlowActionDto,
				getPermanentlyCutOffLiveDTO(), MainetConstants.Water.PERMANENT_CUT_OFF_LIVE_SHORT_CODE);
	}

	/* Changes -connection should cut based on ward specific */
	/* 04-06-2019-Manish Chaurasiya */
	public TbWtCsmrInfoDTO getConnectionDetails(String connectionNumber, Long orgId) {
		TbWtCsmrInfoDTO tbWtCsmrInfoDTO = null;
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		tbWtCsmrInfoDTO = permanentCutOffLiveService.fetchConnectionDetailsByConnNo(orgId, connectionNumber, locId);
		if (tbWtCsmrInfoDTO != null) {
			permanentlyCutOffLiveDTO.setConsumerName(tbWtCsmrInfoDTO.getCsName());
			if (tbWtCsmrInfoDTO.getCsCcnStatus() != null) {
				permanentlyCutOffLiveDTO.setCcnStatus(tbWtCsmrInfoDTO.getCsCcnStatus());
			}
			if (tbWtCsmrInfoDTO.getCsCcnIdnId() != null) {
				permanentlyCutOffLiveDTO.setPerCcnId(tbWtCsmrInfoDTO.getCsCcnIdnId());
			}
			if (tbWtCsmrInfoDTO.getOrgId() != null) {
				permanentlyCutOffLiveDTO.setOrgId(tbWtCsmrInfoDTO.getOrgId());
			}
		}
		return tbWtCsmrInfoDTO;
	}

	public MeterCutOffRestorationDTO getCutOffDetails(Long csIdn, PermanentlyCutOffLiveDTO dto) {
		Organisation organisation = new Organisation();
		MeterCutOffRestorationDTO meterCutOffRestorationDTO = null;
		meterCutOffRestorationDTO = permanentCutOffLiveService.getcutOffDetails(csIdn);
		if (meterCutOffRestorationDTO.getCutOffDate() != null) {
			dto.setCutDate(meterCutOffRestorationDTO.getCutOffDate());
			if (meterCutOffRestorationDTO.getMeterCutOffReason() != null) {
				String cutOffReason = CommonMasterUtility
						.getNonHierarchicalLookUpObject(meterCutOffRestorationDTO.getMeterCutOffReason(), organisation)
						.getLookUpDesc();
				meterCutOffRestorationDTO.setCutOffReasonDesc(cutOffReason);
				dto.setCutOffReason(meterCutOffRestorationDTO.getCutOffReasonDesc());
			}

		}
		return meterCutOffRestorationDTO;

	}

	public PermanentlyCutOffLiveDTO getPermanentCutOffDetails(Long perCcnId,Long orgId) {
		permanentlyCutOffLiveDTO = permanentCutOffLiveService.getPermanentCutOffDetails(perCcnId,orgId);
		return permanentlyCutOffLiveDTO;

	}

	@Override
	public boolean saveForm() {

		UserSession session = UserSession.getCurrent();
		boolean status = false;
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.PERMANENT_CUT_OFF_LIVE_SHORT_CODE,
				UserSession.getCurrent().getOrganisation().getOrgid());

		try {
			/*
			 * permanentlyCutOffLiveDTO.setLastUpdatedBy(UserSession.getCurrent().
			 * getEmployee().getEmpId());
			 * permanentlyCutOffLiveDTO.setLastUpdatedAt(UserSession.getCurrent().
			 * getLoggedLocId()); permanentlyCutOffLiveDTO.setLastUpdatedDateTime(new
			 * Date());
			 */
			permanentlyCutOffLiveDTO.setPerLiveCutStatus(MainetConstants.FlagL);
			permanentlyCutOffLiveDTO.setPerLiveAprvStatus(MainetConstants.FlagP);
			permanentlyCutOffLiveDTO.setDeptId(deptId);
			permanentlyCutOffLiveDTO.setServiceId(sm.getSmServiceId());
			permanentlyCutOffLiveDTO.setOrgId(session.getOrganisation().getOrgid());
			permanentlyCutOffLiveDTO.setLocId(session.getLoggedLocId());
			permanentlyCutOffLiveDTO.setUserId(session.getEmployee().getEmpId());
			permanentlyCutOffLiveDTO.setServiceShortName(MainetConstants.Water.PERMANENT_CUT_OFF_LIVE_SHORT_CODE);
			if (permanentlyCutOffLiveDTO.getPerNewStatus().contains("CX")) {
				permanentlyCutOffLiveDTO.setPerLiveNewStatus(permanentlyCutOffLiveDTO.getPerOldStatus());
			}
			// boolean updateFlag =
			// permanentCutOffLiveService.updatePermanentCutOffLive(permanentlyCutOffLiveDTO);
			permanentCutOffLiveService.savePermanentLive(permanentlyCutOffLiveDTO);
			setSuccessMessage(
					ApplicationSession.getInstance().getMessage("Permanent Cut-Off Live Form Save Successfully"));
			status = true;

		} catch (Exception e) {
			logger.error("Exception occured while Saving Permanent Cut-Off Live Form", e);
			addValidationError(
					getAppSession().getMessage("Exception occured while Saving Permanent Cut-Off Live Form"));
			status = false;
		}

		return status;
	}

	public boolean checkPendinStatusForPerCutOffLive(Long csId) {
		boolean returnFlag=false;
		boolean perApproval = permanentCutOffLiveService.getPerCutOffLiveAprvStatus(csId);
		if(perApproval) {
			returnFlag=false;
		}else {
			returnFlag=true;
		}
		return returnFlag;
	}
	/*
	 * private boolean validateFormData(PermanentlyCutOffLiveDTO
	 * permanentlyCutOffLiveDTO) {
	 * 
	 * boolean status = false; return status; }
	 */

	public PermanentlyCutOffLiveDTO getPermanentlyCutOffLiveDTO() {
		return permanentlyCutOffLiveDTO;
	}

	public void setPermanentlyCutOffLiveDTO(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {
		this.permanentlyCutOffLiveDTO = permanentlyCutOffLiveDTO;
	}

	public String getHasError() {
		return hasError;
	}

	public void setHasError(String hasError) {
		this.hasError = hasError;
	}

	public String getValidFlag() {
		return validFlag;
	}

	public void setValidFlag(String validFlag) {
		this.validFlag = validFlag;
	}

	public String getViewFlag() {
		return viewFlag;
	}

	public void setViewFlag(String viewFlag) {
		this.viewFlag = viewFlag;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

}
