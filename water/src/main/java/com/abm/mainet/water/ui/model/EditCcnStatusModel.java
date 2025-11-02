package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.Date;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.TbWtCcnLinkInfoDTO;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Component
@Scope("session")
public class EditCcnStatusModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = -1953270531659309215L;
	private static final Logger LOGGER = Logger.getLogger(EditCcnStatusModel.class);

	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;
	
	@Autowired
	ILocationMasService locService;

	private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();
	private String viewFlag;
	private String flag;

	private TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO = new TbWtCcnStatusQuotaDTO();

	public TbWtCsmrInfoDTO fetchCcDataByCcn(String ccn, Long locId) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		boolean permanentCutOffFlag = false;
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCCNConsumerDataByCcn(ccn, locId);
		if (ccnMaster != null) {
			if (ccnMaster.getCsCcnStatus() != null && !ccnMaster.getCsCcnStatus().isEmpty()) {
				tbWtCcnStatusQuotaDTO.setOldCsCcnStatus(ccnMaster.getCsCcnStatus());
				if (ccnMaster.getCsCcnStatus().contains("CX")) {
					permanentCutOffFlag = true;
					addValidationError(ApplicationSession.getInstance()
							.getMessage("Connection Is Permanetly Cut-Off Can't Change CCN-Status"));
				}
			}
			if (!permanentCutOffFlag) {
				String ward = locService.getLocationNameById(locId, orgId);
				ccnMaster.setLocName(ward);
				setCsmrInfo(ccnMaster);
				this.setFlag(MainetConstants.FlagY);
			}
		} else {
			addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
		}
		return getCsmrInfo();
	}

	@Override
	public boolean saveForm() {
		boolean status = false;
		Date currentDate = new Date();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.EDIT_CCN_STATUS_SHORT_CODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		tbWtCcnStatusQuotaDTO.setCsCcnStatus(getCsmrInfo().getCsCcnStatus());
		try {
			final boolean result = validateFormData(tbWtCcnStatusQuotaDTO);
			if (result || hasValidationErrors()) {
				return status;
			}
			
			UserSession session = UserSession.getCurrent();
			tbWtCcnStatusQuotaDTO.setServiceShortName(MainetConstants.Water.EDIT_CCN_STATUS_SHORT_CODE);
			tbWtCcnStatusQuotaDTO.setIsDeleted(MainetConstants.FlagN);
			tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagP);
			tbWtCcnStatusQuotaDTO.setCreatedAt(session.getLoggedLocId());
			tbWtCcnStatusQuotaDTO.setCreatedBy(session.getEmployee().getEmpId());
			tbWtCcnStatusQuotaDTO.setCreateDateTime(currentDate);
			tbWtCcnStatusQuotaDTO.setDeptId(deptId);
			tbWtCcnStatusQuotaDTO.setServiceId(sm.getSmServiceId());
			tbWtCcnStatusQuotaDTO.setOrgId(session.getOrganisation().getOrgid());
			tbWtCcnStatusQuotaDTO.setLocId(session.getLoggedLocId());
			tbWtCcnStatusQuotaDTO.setUserId(session.getEmployee().getEmpId());
			tbWtCcnStatusQuotaDTO.setStatusQuotaFlag(MainetConstants.FlagS);
		;
			tbWtCcnStatusQuotaDTO.setCsId(getCsmrInfo().getCsIdn());
			tbWtCcnStatusQuotaDTO.setCsCcn(getCsmrInfo().getCsCcn());
			newWaterConnectionService.saveCcnStatusDetails(tbWtCcnStatusQuotaDTO);
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Ccn Status Form Save Successfully"));
			status = true;
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving CCN Status Form", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving CCN Status Form"));
			status = false;
		}
		return status;
	}
	
	private boolean validateFormData(final TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		boolean status = false;
		if (tbWtCcnStatusQuotaDTO.getCsCcnStatus() == null || tbWtCcnStatusQuotaDTO.getCsCcnStatus().isEmpty()) {
			addValidationError(getAppSession().getMessage("Please Enter CCN Status"));
			status = true;
		} else if (tbWtCcnStatusQuotaDTO.getCsCcnStatus().equals(tbWtCcnStatusQuotaDTO.getOldCsCcnStatus())) {
			addValidationError(getAppSession().getMessage("Please Change CCn Status Value.."));
			status = true;
		}
		return status;
	}

	public boolean callWorkflow() {
		UserSession session = UserSession.getCurrent();
		Long orgId = session.getOrganisation().getOrgid();
		Employee emp = session.getEmployee();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		workFlowActionDto.setOrgId(orgId);
		workFlowActionDto.setEmpId(emp.getEmpId());
		return newWaterConnectionService.saveDecisionAndCcnStatusQuotaDetails(orgId, emp, workFlowActionDto,
				getTbWtCcnStatusQuotaDTO(),MainetConstants.Water.EDIT_CCN_STATUS_SHORT_CODE);
	}

	public TbWtCsmrInfoDTO getCsmrInfo() {
		return csmrInfo;
	}

	public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
		this.csmrInfo = csmrInfo;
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

	public TbWtCcnStatusQuotaDTO getTbWtCcnStatusQuotaDTO() {
		return tbWtCcnStatusQuotaDTO;
	}

	public void setTbWtCcnStatusQuotaDTO(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		this.tbWtCcnStatusQuotaDTO = tbWtCcnStatusQuotaDTO;
	}

}
