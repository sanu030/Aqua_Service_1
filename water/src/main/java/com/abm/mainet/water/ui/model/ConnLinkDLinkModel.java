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
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.TbWtCcnLinkInfoDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Component
@Scope("session")
public class ConnLinkDLinkModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 6444561445933109023L;
	private static final Logger LOGGER = Logger.getLogger(ConnLinkDLinkModel.class);

	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;
	
	@Autowired
	ILocationMasService locService;

	private TbWtCsmrInfoDTO csmrInfo = null;
	private TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO = new TbWtCcnLinkInfoDTO();
	private Long linkDlinkId;
	private String parentCcnNumber;
	private String parentCcnLinkNumber;
	private String flag;

	public TbWtCsmrInfoDTO fetchCcDataByCcn(String ccn, Long locId) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCcDataByCcn(ccn, locId);
		if (ccnMaster != null) {
			if (ccnMaster.getBillingRule() != null && ccnMaster.getCsCcnStatus() != null) {
				String status = ccnMaster.getCsCcnStatus().substring(0, ccnMaster.getCsCcnStatus().length() - 2);
				String msp = ccnMaster.getCsCcnStatus().substring(0, ccnMaster.getCsCcnStatus().length() - 1);
				if ((ccnMaster.getBillingRule() != null
						&& ccnMaster.getBillingRule().equalsIgnoreCase("Fixed Bill as per month"))
						|| msp.equals("MSP") && !ccnMaster.getCsCcnStatus().equals("MN00")) {
					addValidationError(ApplicationSession.getInstance()
							.getMessage("CP39 To CP75 And MSP And Main Connection Can Not Link-DLink"));
				} else if (status.equals("MN") && !ccnMaster.getCsCcnStatus().equals("MN00")) {
					addValidationError(
							ApplicationSession.getInstance().getMessage("Main Connection Can Not Link-DLink"));
				} else if (status.matches("M[A-Z&&[^N]].*")
						|| ccnMaster.getBillingRule().equalsIgnoreCase("Water Requirement")
						|| ccnMaster.getBillingRule().equalsIgnoreCase("Normal")
						|| ccnMaster.getBillingRule().equalsIgnoreCase("Humanitary Telescopic")
						|| ccnMaster.getBillingRule().equalsIgnoreCase("Telescopic")
						|| ccnMaster.getBillingRule().equalsIgnoreCase("Fixed Bill as per month")) {
					
					String ward=locService.getLocationNameById(locId, orgId);
					ccnMaster.setLocName(ward);
					setCsmrInfo(ccnMaster);
					setCcnLinkInfoDTO(ccnMaster);
					this.setFlag(MainetConstants.FlagY);
				}
			} else {
				addValidationError(ApplicationSession.getInstance()
						.getMessage("Billing Rule OR CCN Status Can Not Be Null Please Change!!!"));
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
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(MainetConstants.Water.CONN_LINK_SHORTCODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		try {
			UserSession session = UserSession.getCurrent();
			final boolean result = validateFormData(tbWtCcnLinkInfoDTO);
			if (result || hasValidationErrors()) {
				return status;
			}
			tbWtCcnLinkInfoDTO.setIsDeleted(MainetConstants.FlagN);
			tbWtCcnLinkInfoDTO.setAprvFlag(MainetConstants.FlagP);
			tbWtCcnLinkInfoDTO.setCreatedAt(session.getLoggedLocId());
			tbWtCcnLinkInfoDTO.setCreatedBy(session.getEmployee().getEmpId());
			tbWtCcnLinkInfoDTO.setCreateDateTime(currentDate);
			tbWtCcnLinkInfoDTO.setDeptId(deptId);
			tbWtCcnLinkInfoDTO.setServiceId(sm.getSmServiceId());
			tbWtCcnLinkInfoDTO.setOrgId(session.getOrganisation().getOrgid());
			tbWtCcnLinkInfoDTO.setLocId(session.getLoggedLocId());
			tbWtCcnLinkInfoDTO.setUserId(session.getEmployee().getEmpId());
			newWaterConnectionService.saveConnLinkDLinkDetails(tbWtCcnLinkInfoDTO);
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Conn Link-Dlink Save Successfully"));
			status = true;
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving Conn Link-Dlink :", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving Conn Link-Dlink"));
			status = false;
		}
		return status;
	}

	public void setCcnLinkInfoDTO(TbWtCsmrInfoDTO csmrInfo) {
		if (csmrInfo.getCsIdn() != null) {
			tbWtCcnLinkInfoDTO.setCsId(csmrInfo.getCsIdn());
		}
		if (csmrInfo.getCsCcn() != null && !csmrInfo.getCsCcn().isEmpty()) {
			tbWtCcnLinkInfoDTO.setCcnNumber(csmrInfo.getCsCcn());
		}

		if (csmrInfo.getCsCcnIdnId() != null) {
			tbWtCcnLinkInfoDTO.setCsCcnIdnId(csmrInfo.getCsCcnIdnId());
		}

		if (csmrInfo.getCsCcnStatus() != null) {
			tbWtCcnLinkInfoDTO.setCsCcnStatus(csmrInfo.getCsCcnStatus());
		}
		if (csmrInfo.getCsLink() != null) {
			setParentCcnLinkNumber(csmrInfo.getCsLink());
			tbWtCcnLinkInfoDTO.setCsLink(csmrInfo.getCsLink());
		}
		
		if(csmrInfo.getParentId() != null) {
		    tbWtCcnLinkInfoDTO.setCsLinkCsId(csmrInfo.getParentId());
		}
	}

	public boolean checkParentConnection(String parentCcnNumber) {
		Long locId = UserSession.getCurrent().getLoggedLocId();
		boolean checkParent = false;
		TbWtCsmrInfoDTO csmrInfo = newWaterConnectionService.fetchCcDataByCcn(parentCcnNumber, locId);
		if (csmrInfo != null) {
		    String status = csmrInfo.getCsCcnStatus().substring(0, 2);//Defect. #126377
			if (csmrInfo.getCsCcnStatus().equals("MN00") || csmrInfo.getCsCcnStatus().equals("MSP0") || status.equals(MainetConstants.CCN_STATUS.SUB) || status.equals(MainetConstants.CCN_STATUS.CP)) {
				addValidationError(getAppSession().getMessage("No Record Found For Entered Parent Connection"));
			} else {
				tbWtCcnLinkInfoDTO.setParentcsCcnStatus(csmrInfo.getCsCcnStatus());
				tbWtCcnLinkInfoDTO.setCsLink(csmrInfo.getCsCcn());
				tbWtCcnLinkInfoDTO.setCsLinkCsId(csmrInfo.getCsIdn());
				checkParent = true;
			}
		} else {
			addValidationError(getAppSession().getMessage("No Record Found For Entered Parent Connection"));
		}
		return checkParent;
	}

	public boolean callWorkflow() {
		UserSession session = UserSession.getCurrent();
		Long orgId = session.getOrganisation().getOrgid();
		Employee emp = session.getEmployee();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		workFlowActionDto.setOrgId(orgId);
		workFlowActionDto.setEmpId(emp.getEmpId());
		return newWaterConnectionService.saveDecision(orgId, emp, workFlowActionDto, getTbWtCcnLinkInfoDTO());
	}

	private boolean validateFormData(final TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO) {
		boolean status = false;
		final Organisation organisation = UserSession.getCurrent().getOrganisation();
		final String addRemove = CommonMasterUtility
				.getNonHierarchicalLookUpObject(tbWtCcnLinkInfoDTO.getAddRemoveId(), organisation).getLookUpCode();
		if (addRemove.equals(MainetConstants.FlagA) && parentCcnLinkNumber != null) {
			status = true;
			addValidationError(getAppSession().getMessage("Connection Is Already Link With Some Other Connection"));
		}

		if (addRemove.equals(MainetConstants.FlagA) && tbWtCcnLinkInfoDTO.getCsCcnStatus().equals("MN00")) {
			status = true;
			addValidationError(getAppSession().getMessage("Main Connection Can Not Link To Some Other Connection"));
		}

		if (addRemove.equals(MainetConstants.FlagR) && !tbWtCcnLinkInfoDTO.getCsCcnStatus().equals("MN00")
				&& !tbWtCcnLinkInfoDTO.getCsCcnStatus().equals("SBCX")
				&& !tbWtCcnLinkInfoDTO.getCsCcnStatus().equals("CPCX")
				&& !tbWtCcnLinkInfoDTO.getCsCcnStatus().equals("CPXX")) {
			status = true;
			addValidationError(getAppSession().getMessage("Please Change CCN Status"));
		}
		if (addRemove.equals(MainetConstants.FlagR)) {
		    setCcnLinkInfoDTO(getCsmrInfo());
		}

		return status;
	}

	public TbWtCsmrInfoDTO getCsmrInfo() {
		return csmrInfo;
	}

	public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
		this.csmrInfo = csmrInfo;
	}

	public Long getLinkDlinkId() {
		return linkDlinkId;
	}

	public void setLinkDlinkId(Long linkDlinkId) {
		this.linkDlinkId = linkDlinkId;
	}

	public String getParentCcnNumber() {
		return parentCcnNumber;
	}

	public void setParentCcnNumber(String parentCcnNumber) {
		this.parentCcnNumber = parentCcnNumber;
	}

	public TbWtCcnLinkInfoDTO getTbWtCcnLinkInfoDTO() {
		return tbWtCcnLinkInfoDTO;
	}

	public void setTbWtCcnLinkInfoDTO(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO) {
		this.tbWtCcnLinkInfoDTO = tbWtCcnLinkInfoDTO;
	}

	public String getParentCcnLinkNumber() {
		return parentCcnLinkNumber;
	}

	public void setParentCcnLinkNumber(String parentCcnLinkNumber) {
		this.parentCcnLinkNumber = parentCcnLinkNumber;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

}
