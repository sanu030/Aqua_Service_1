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
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Component
@Scope("session")
public class MeterCutRestoreDeleteModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 5725702888070091877L;
	private static final Logger LOGGER = Logger.getLogger(MeterCutRestoreDeleteModel.class);

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;
	
	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	private MeterCutOffRestorationDTO dto = new MeterCutOffRestorationDTO();

	private String viewFlag;

	@Override
	public boolean saveForm() {
		boolean status = false;

		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		dto.setOrgId(orgId);
		dto.setLangId(UserSession.getCurrent().getLanguageId());
		dto.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		dto.setLmodDate(new Date());
		dto.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
		dto.setDeptId(deptId);
		dto.setLocId(Integer.parseInt(locId.toString()));
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.CUTOFF_RESTORE_DELETE_SHORTCODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		dto.setServiceId(sm.getSmServiceId());

		try {
			meterCutOffRestorationService.saveCutRestoreDeleteDetails(dto);
			status = true;
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Cut Restore Deleted Successfully!!!"));
			/*
			 * dto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
			 * dto.setLocId(Integer.valueOf(UserSession.getCurrent().getLoggedLocId().
			 * intValue())); dto.setIsDeleted(MainetConstants.Water.IS_DELETED_YES); boolean
			 * flag=meterCutOffRestorationService.deleteMeterCutOffRestore(dto); if(flag) {
			 * status = true; setSuccessMessage(ApplicationSession.getInstance().
			 * getMessage("Cut Restore Deleted Successfully!!!")); }
			 */
		} catch (Exception e) {
			LOGGER.error("Exception occured while Deleting Cut-Off Restore Entry:", e);
			addValidationError(getAppSession().getMessage("Exception occured while Deleting Cut-Off Restore Entry"));
			status = false;
		}
		return status;

	}
public boolean checkPendinStatus(TbWtCsmrInfoDTO ccnMaster) {
	boolean returnFlag=false;
	boolean deleteCutOffApproval = meterCutOffRestorationService.getCutOffAprvStatusInCutOffAprv(ccnMaster.getCsIdn(),MainetConstants.FlagD);
	boolean deleteRestoreApproval = meterCutOffRestorationService.isRestorationEditAprvStatusPending(ccnMaster.getCsIdn(),MainetConstants.FlagD);
	if(deleteCutOffApproval || deleteRestoreApproval) {
		returnFlag=false;
	}else {
		returnFlag=true;
	}
	return returnFlag;
}
	public void showCutRestoreDeleteDetails(String refNumber) {
		UserSession session = UserSession.getCurrent();
		Long orgId = session.getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		String[] bits = refNumber.split("/");
		String crdId = bits[bits.length - 1];
		Long cutRestoreDeleteId = null;
		cutRestoreDeleteId = Long.parseLong(crdId);
		String conNo = bits[0];
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCcDataByCcn(conNo, locId);
		dto = meterCutOffRestorationService.getCutOffRestoreDetailByCcnNumber(ccnMaster,conNo, orgId, locId);
		dto.setCutAprvId(cutRestoreDeleteId);
		if (dto != null && !dto.getRemark().equals("NOCONNECTION")) {
			this.setDto(dto);
		}
	}

	public boolean callWorkflow() {
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		Employee emp = UserSession.getCurrent().getEmployee();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		Integer aprvBy = (int) (long) locId;
		workFlowActionDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		workFlowActionDto.setEmpId(emp.getEmpId());
		/* Update Date And Update by Added...It will update in TB_WT_CCN_CUTOFF TABLE */
		dto.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		dto.setUpdatedAt(
				Integer.parseInt(UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId().toString()));
		dto.setUpdatedDate(new Date());
		dto.setCutUpdatedIp(UserSession.getCurrent().getEmployee().getEmppiservername());
		dto.setLocId(aprvBy);
		dto.setOrgId(orgId);
		dto.setApprovedBy(String.valueOf(UserSession.getCurrent().getEmployee().getEmpId()));
		dto.setIsDeleted(MainetConstants.FlagY);
		boolean flag =  meterCutOffRestorationService.saveDecisionForCutRestoreDelete(dto.getCutAprvId(), orgId, emp, workFlowActionDto,aprvBy, dto); 
		if (flag) {
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Cut Restore Deleted Successfully!!!"));
		}
		return flag;
		

	}

	public MeterCutOffRestorationDTO getDto() {
		return dto;
	}

	public void setDto(MeterCutOffRestorationDTO dto) {
		this.dto = dto;
	}

	public String getViewFlag() {
		return viewFlag;
	}

	public void setViewFlag(String viewFlag) {
		this.viewFlag = viewFlag;
	}

}
