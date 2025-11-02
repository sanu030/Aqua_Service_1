package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.TbWtBinderMappingDto;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Component
@Scope("session")
public class EditCcnC10ValueModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 8602133092169122159L;
	private static final Logger LOGGER = Logger.getLogger(EditCcnC10ValueModel.class);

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
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCCNConsumerDataByCcn(ccn, locId);
		if (ccnMaster != null) {
			tbWtCcnStatusQuotaDTO.setOldCsQuotaKl(ccnMaster.getCsQuotaKl());
			String ward = locService.getLocationNameById(locId, orgId);
			ccnMaster.setLocName(ward);
			setCsmrInfo(ccnMaster);
			this.setFlag(MainetConstants.FlagY);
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
				MainetConstants.Water.EDIT_CCN_C10_VALUE_SHORT_CODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		tbWtCcnStatusQuotaDTO.setCsQuotaKl(getCsmrInfo().getCsQuotaKl());
		try {
			final boolean result = validateFormData(tbWtCcnStatusQuotaDTO);
			if (result || hasValidationErrors()) {
				return status;
			}
			UserSession session = UserSession.getCurrent();
			tbWtCcnStatusQuotaDTO.setServiceShortName(MainetConstants.Water.EDIT_CCN_C10_VALUE_SHORT_CODE);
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
			tbWtCcnStatusQuotaDTO.setStatusQuotaFlag(MainetConstants.FlagC);

			tbWtCcnStatusQuotaDTO.setCsId(getCsmrInfo().getCsIdn());
			tbWtCcnStatusQuotaDTO.setCsCcn(getCsmrInfo().getCsCcn());

			newWaterConnectionService.saveCcnStatusDetails(tbWtCcnStatusQuotaDTO);
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Ccn C10 Edit Form Save Successfully"));
			status = true;
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving CCN  C10 Edit Form", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving CCN  C10 Edit Form"));
			status = false;
		}
		return status;
	}

	private boolean validateFormData(final TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		boolean status = false;
		String c10Flag;
		UserSession session = UserSession.getCurrent();
		Employee emp = session.getEmployee();

		if (tbWtCcnStatusQuotaDTO.getCsQuotaKl() == null || tbWtCcnStatusQuotaDTO.getCsQuotaKl() == 0l) {
			addValidationError(getAppSession().getMessage("Please Enter C10 Value"));
			status = true;
		} else if (tbWtCcnStatusQuotaDTO.getCsQuotaKl().equals(tbWtCcnStatusQuotaDTO.getOldCsQuotaKl())) {
			addValidationError(getAppSession().getMessage("Please Change C10 Value.."));
			status = true;
		}
		if (tbWtCcnStatusQuotaDTO.getOldCsQuotaKl() != null) {
			if (tbWtCcnStatusQuotaDTO.getCsQuotaKl() > tbWtCcnStatusQuotaDTO.getOldCsQuotaKl()) {
				tbWtCcnStatusQuotaDTO.setSectionId(CommonMasterUtility
						.getValueFromPrefixLookUp("I", "WSC", UserSession.getCurrent().getOrganisation())
						.getLookUpId());
				c10Flag = "I";
			} else {
				tbWtCcnStatusQuotaDTO.setSectionId(CommonMasterUtility
						.getValueFromPrefixLookUp("D", "WSC", UserSession.getCurrent().getOrganisation())
						.getLookUpId());
				c10Flag = "D";
			}
		} else {
			tbWtCcnStatusQuotaDTO.setSectionId(CommonMasterUtility
					.getValueFromPrefixLookUp("I", "WSC", UserSession.getCurrent().getOrganisation()).getLookUpId());
			c10Flag = "I";
		}
		if (c10Flag.equals("I")) {
			if (!emp.getDesignation().getDsgshortname().equals(getAppSession().getMessage("AO"))) {
				addValidationError(getAppSession().getMessage("For Increase C10 Maker Should Be Adminstrative Officer"));
				status = true;
			}
		}
		if (c10Flag.equals("D")) {
			if (!emp.getDesignation().getDsgshortname().equals(getAppSession().getMessage("AEWW"))) {
				addValidationError(getAppSession().getMessage("For Decrease C10 Maker Should Be AEWW"));
				status = true;
			}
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
				getTbWtCcnStatusQuotaDTO(), MainetConstants.Water.EDIT_CCN_C10_VALUE_SHORT_CODE);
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

	public TbWtCcnStatusQuotaDTO getTbWtCcnStatusQuotaDTO() {
		return tbWtCcnStatusQuotaDTO;
	}

	public void setTbWtCcnStatusQuotaDTO(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		this.tbWtCcnStatusQuotaDTO = tbWtCcnStatusQuotaDTO;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

}
