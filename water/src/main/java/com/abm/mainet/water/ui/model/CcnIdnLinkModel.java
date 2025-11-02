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
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Component
@Scope("session")
public class CcnIdnLinkModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = -5678926256686147009L;
	private static final Logger LOGGER = Logger.getLogger(CcnIdnLinkModel.class);

	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	@Autowired
	HelpDeskService helpDesk;

	@Autowired
	ILocationMasService locService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	private TbWtCsmrInfoDTO cfcApplicationDetails = new TbWtCsmrInfoDTO();

	private String idnNumber;

	private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();
	private String viewFlag;
	private String flag;

	private TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO = new TbWtCcnStatusQuotaDTO();

	public TbWtCsmrInfoDTO fetchCcDataByCcn(String ccn, Long locId) {

		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCcDataByCcn(ccn, locId);
		if (ccnMaster != null) {
			if (ccnMaster.getCsCcnIdnId() != null) {
				String idnNumber = helpDesk.fetchIdnNumberByIdnId(ccnMaster.getCsCcnIdnId());
				addValidationError(ApplicationSession.getInstance().getMessage("Connection Is Already Link With Idn-")
						+ idnNumber);
			} else {
				String ward = locService.getLocationNameById(locId, orgId);
				ccnMaster.setLocName(ward);
				setCsmrInfo(ccnMaster);
				setViewFlag(MainetConstants.FlagN);
			}
		} else {
			addValidationError(
					ApplicationSession.getInstance().getMessage("No Record Found For Entered Connection-") + ccn);
		}
		return getCsmrInfo();
	}

	public TbWtCsmrInfoDTO fetchIdnDetails(String idnNumber, Long locId) {
		Object ccnNumber = newWaterConnectionService.fetchConnectionByIdnNumber(idnNumber);
		if (ccnNumber != null && !ccnNumber.toString().isEmpty()) {
			addValidationError(ApplicationSession.getInstance().getMessage("IDN Is Already Link With CCN Number-")
					+ ccnNumber.toString());
			cfcApplicationDetails.setCsCcn(ccnNumber.toString());
		} else {
			TbCfcApplicationMstEntity cfcApplicationMst = newWaterConnectionService.fetchIdnDetails(idnNumber, locId);
			if (cfcApplicationMst != null) {
				if (newWaterConnectionService.getCcnIdnApprovalStatus(
						cfcApplicationMst.getApmApplicationId().toString(), MainetConstants.FlagI)) {
					cfcApplicationDetails.setCsStatus(MainetConstants.FlagP);
					addValidationError(
							ApplicationSession.getInstance().getMessage("IDN Number Is Pending For Approval"));
				} else {
					StringBuffer applicantName = new StringBuffer();
					if (cfcApplicationMst.getApmFname() != null && !cfcApplicationMst.getApmFname().isEmpty()) {
						applicantName.append(cfcApplicationMst.getApmFname()).append(MainetConstants.BLANK);
					}
					if (cfcApplicationMst.getApmMname() != null && !cfcApplicationMst.getApmMname().isEmpty()) {
						applicantName.append(cfcApplicationMst.getApmMname()).append(MainetConstants.BLANK);
					}
					if (cfcApplicationMst.getApmLname() != null && !cfcApplicationMst.getApmLname().isEmpty()) {
						applicantName.append(cfcApplicationMst.getApmLname()).append(MainetConstants.BLANK);
					}
					cfcApplicationDetails.setCsName(applicantName.toString());
					cfcApplicationDetails.setCsIdnNumber(cfcApplicationMst.getApmApplicationId().toString());
					cfcApplicationDetails.setCsCcn(null);
					this.setViewFlag(MainetConstants.FlagN);
					this.setFlag(MainetConstants.FlagY);
				}
			} else {
				addValidationError(
						ApplicationSession.getInstance().getMessage("No Record Found For Entered IDN-") + idnNumber);
			}
		}
		return getCfcApplicationDetails();
	}

	@Override
	public boolean saveForm() {
		boolean status = false;
		Date currentDate = new Date();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.CCN_IDN_LINK_SHORT_CODE, UserSession.getCurrent().getOrganisation().getOrgid());
		tbWtCcnStatusQuotaDTO.setCsCcnIdnId(Long.valueOf(getCfcApplicationDetails().getCsIdnNumber()));
		try {
			final boolean result = validateFormData(tbWtCcnStatusQuotaDTO);
			if (result || hasValidationErrors()) {
				return status;
			}
			UserSession session = UserSession.getCurrent();
			tbWtCcnStatusQuotaDTO.setServiceShortName(MainetConstants.Water.CCN_IDN_LINK_SHORT_CODE);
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
			tbWtCcnStatusQuotaDTO.setStatusQuotaFlag(MainetConstants.FlagI);
			tbWtCcnStatusQuotaDTO.setCsId(getCsmrInfo().getCsIdn());
			tbWtCcnStatusQuotaDTO.setCsCcn(getCsmrInfo().getCsCcn());
			newWaterConnectionService.saveCcnStatusDetails(tbWtCcnStatusQuotaDTO);
			setSuccessMessage(ApplicationSession.getInstance().getMessage("CCN-IDN Link Form Save Successfully"));
			status = true;
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving CCN-IDN Link Form", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving CCN-IDN Link Form"));
			status = false;
		}
		return status;

		/*
		 * boolean flag = false; try { flag =
		 * newWaterConnectionService.updateCcnIdnNumber(getCsmrInfo().getCsCcn(),
		 * Long.valueOf(getCfcApplicationDetails().getCsIdnNumber())); if (!flag) {
		 * addValidationError(ApplicationSession.getInstance().
		 * getMessage("Not Save Becuase Of Some Problem")); } if (hasValidationErrors())
		 * { return false; } } catch (Exception e) { throw new
		 * FrameworkException("Exception occured while Linking CCN-IDN", e); }
		 * setSuccessMessage(getAppSession().getMessage("SuccessFully Updated")); return
		 * true;
		 */
	}

	private boolean validateFormData(final TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		boolean status = false;
		if (tbWtCcnStatusQuotaDTO.getCsCcnIdnId() == null || tbWtCcnStatusQuotaDTO.getCsCcnIdnId() == 0l) {
			addValidationError(getAppSession().getMessage("Please Enter Idn Number Value"));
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
				getTbWtCcnStatusQuotaDTO(), MainetConstants.Water.CCN_IDN_LINK_SHORT_CODE);
	}

	public void setCfcApplicationMaster(String AppId) {
		TbCfcApplicationMstEntity cfcApplicationMst = newWaterConnectionService.getApplicantDetailsByAppID(AppId);
		if (cfcApplicationMst != null) {

			StringBuffer applicantName = new StringBuffer();
			if (cfcApplicationMst.getApmFname() != null && !cfcApplicationMst.getApmFname().isEmpty()) {
				applicantName.append(cfcApplicationMst.getApmFname()).append(MainetConstants.BLANK);
			}
			if (cfcApplicationMst.getApmMname() != null && !cfcApplicationMst.getApmMname().isEmpty()) {
				applicantName.append(cfcApplicationMst.getApmMname()).append(MainetConstants.BLANK);
			}
			if (cfcApplicationMst.getApmLname() != null && !cfcApplicationMst.getApmLname().isEmpty()) {
				applicantName.append(cfcApplicationMst.getApmLname()).append(MainetConstants.BLANK);
			}
			cfcApplicationDetails.setCsName(applicantName.toString());
			cfcApplicationDetails.setCsIdnNumber(cfcApplicationMst.getRefNo());
			this.setIdnNumber(cfcApplicationMst.getRefNo());
		}
	}

	public TbWtCsmrInfoDTO getCsmrInfo() {
		return csmrInfo;
	}

	public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
		this.csmrInfo = csmrInfo;
	}

	public String getIdnNumber() {
		return idnNumber;
	}

	public void setIdnNumber(String idnNumber) {
		this.idnNumber = idnNumber;
	}

	public TbWtCsmrInfoDTO getCfcApplicationDetails() {
		return cfcApplicationDetails;
	}

	public void setCfcApplicationDetails(TbWtCsmrInfoDTO cfcApplicationDetails) {
		this.cfcApplicationDetails = cfcApplicationDetails;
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
