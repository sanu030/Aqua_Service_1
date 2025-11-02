package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.Date;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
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
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.PermanentlyCutOffLiveDTO;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.PermanentCutOffLiveService;

@Primary
@Component
@Scope("session")
public class PermanentCutOffModel extends AbstractFormModel implements Serializable {

	@Autowired
	private PermanentCutOffLiveService permanentCutOffLiveService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;
	private static final long serialVersionUID = -5360889102307129178L;

	private static final Logger LOGGER = Logger.getLogger(PermanentCutOffModel.class);

	private PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO = new PermanentlyCutOffLiveDTO();

	private TbWtCsmrInfoDTO tbWtCsmrInfoDTO = new TbWtCsmrInfoDTO();
	private String hasError = MainetConstants.MENU.N;
	private String validationFlag;
	private String viewFlag;
	private String flag;

	public boolean checkPendinStatusForPerCutOff(Long csId) {
		boolean returnFlag=false;
		boolean perApproval = permanentCutOffLiveService.getPerCutOffAprvStatus(csId);
		if(perApproval) {
			returnFlag=false;
		}else {
			returnFlag=true;
		}
		return returnFlag;
	}
	@Override
	public boolean saveForm() {
		UserSession session = UserSession.getCurrent();
		boolean status = false;
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.PERMANENT_CUT_OFF_SHORT_CODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		try {
			final boolean result = validateFormData(permanentlyCutOffLiveDTO);
			if (result || hasValidationErrors()) {
				hasError = MainetConstants.MENU.Y;
				return false;
			}
			permanentlyCutOffLiveDTO.setCreatedBy(UserSession.getCurrent().getEmployee().getEmpId());
			permanentlyCutOffLiveDTO.setCreatedAt(UserSession.getCurrent().getLoggedLocId());
			permanentlyCutOffLiveDTO.setServiceShortName(MainetConstants.Water.PERMANENT_CUT_OFF_SHORT_CODE);
			permanentlyCutOffLiveDTO.setPerCutStatus(MainetConstants.FlagC);
			permanentlyCutOffLiveDTO.setPerAprvStatus(MainetConstants.FlagP);
			permanentlyCutOffLiveDTO.setDeptId(deptId);
			permanentlyCutOffLiveDTO.setServiceId(sm.getSmServiceId());
			permanentlyCutOffLiveDTO.setOrgId(session.getOrganisation().getOrgid());
			permanentlyCutOffLiveDTO.setLocId(session.getLoggedLocId());
			permanentlyCutOffLiveDTO.setUserId(session.getEmployee().getEmpId());
			permanentCutOffLiveService.savePermanentCutOff(permanentlyCutOffLiveDTO);
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Permanent Cut-Off Form Save Successfully"));
			status = true;
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving Permanent Cut-Off Form", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving Permanent Cut-Off Form"));
			status = false;
		}

		return status;

	}
	
	public void viewPermanentlyCutOffDetails(Long perId,String ccnNumber) {
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		TbWtCsmrInfoDTO csmrInfoDto=getConnectionDetails(ccnNumber, orgId);
		PermanentlyCutOffLiveDTO dto=permanentCutOffLiveService.getPermanentCutOffDetailsByPerId(perId,orgId, csmrInfoDto.getCsIdn(),getPermanentlyCutOffLiveDTO());
		if(csmrInfoDto!=null && dto!=null) {
			setTbWtCsmrInfoDTO(csmrInfoDto);
			getOutStandingBillDetails(ccnNumber, csmrInfoDto.getCsIdn(),dto);	
			dto.setPerCcnId(csmrInfoDto.getCsIdn());
			dto.setConnectionNo(csmrInfoDto.getCsCcn());
			getCutOffDetails(csmrInfoDto.getCsIdn(),dto);
			dto.setOrgId(orgId);
			setPermanentlyCutOffLiveDTO(dto);
		}
	}

	/* Adding New Method Because We Need To Show Taxes And Outstanding */
	public void getOutStandingBillDetails(String ccn, Long csId,PermanentlyCutOffLiveDTO perDto) {
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		/*
		 * RefundAndAdjustmentDTO dto=refundAndAdjustmentService.
		 * getOutStandingBillDetails(ccn, orgId, locId);
		 */
		RefundAndAdjustmentDTO dto = permanentCutOffLiveService.getOutStandingBillDetails(ccn, csId, orgId, locId);
		if (dto != null) {
			perDto.setSecurityDeposit(dto.getSecDepAmnt());
			perDto.setTemporaryDeposit(dto.getTempDepAmnt());
			perDto.setExcessDeposit(dto.getExcessAmnt());
			perDto.setOutstanding(dto.getOutStandingAmnt());
		}
	}

	public TbWtCsmrInfoDTO getConnectionDetails(String connectionNumber, Long orgId) {
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		TbWtCsmrInfoDTO tbWtCsmrInfoDTO = null;
		tbWtCsmrInfoDTO = permanentCutOffLiveService.fetchConnectionDetailsByConnNo(orgId, connectionNumber, locId);
		if (tbWtCsmrInfoDTO != null) {
			permanentlyCutOffLiveDTO.setConsumerName(tbWtCsmrInfoDTO.getCsName());
		}
		return tbWtCsmrInfoDTO;

	}

	public PermanentlyCutOffLiveDTO getBillAndMeterReadingDetails(Long orgid, Long csIdn) {
		return permanentCutOffLiveService.getBillAndMeterReadingDetails(orgid, csIdn,getPermanentlyCutOffLiveDTO());
	}

	public MeterCutOffRestorationDTO getCutOffDetails(Long csIdn,PermanentlyCutOffLiveDTO dto) {
		MeterCutOffRestorationDTO meterCutOffRestorationDTO = null;
		meterCutOffRestorationDTO = permanentCutOffLiveService.getcutOffDetails(csIdn);
		if (meterCutOffRestorationDTO.getCutOffDate() != null) {
			dto.setCutDate(meterCutOffRestorationDTO.getCutOffDate());
		}
		return meterCutOffRestorationDTO;

	}

	private boolean validateFormData(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {

		boolean status = false;
		if ((permanentlyCutOffLiveDTO.getConnectionNo() == null)
				|| permanentlyCutOffLiveDTO.getConnectionNo().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("water.meterCutOff.validationMSG.connectionNo"));
			status = true;
		}

		if (permanentlyCutOffLiveDTO.getPerClosingDate() == null) {
			addValidationError(getAppSession().getMessage("permanent.cutoff.validation.permanentlyClosedDate"));
			status = true;
		}
		if (permanentlyCutOffLiveDTO.getPerSanctionDate() == null) {
			addValidationError(getAppSession().getMessage("permanent.cutoff.validation.sactionDate"));
			status = true;
		}

		if ((permanentlyCutOffLiveDTO.getPerSanctionNumber() == null)
				|| permanentlyCutOffLiveDTO.getPerSanctionNumber().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("permanent.cutoff.validation.sactionNumber"));
			status = true;
		}

		if ((permanentlyCutOffLiveDTO.getPerSanctionAuthority() == null)
				|| permanentlyCutOffLiveDTO.getPerSanctionAuthority().equals(MainetConstants.BLANK)) {
			addValidationError(getAppSession().getMessage("permanent.cutoff.validation.sactionAuthority"));
			status = true;
		}

		/*
		 * if ((permanentlyCutOffLiveDTO.getRemarks() == null) ||
		 * permanentlyCutOffLiveDTO.getRemarks().equals(MainetConstants.BLANK)) {
		 * addValidationError(getAppSession().getMessage(
		 * "permanent.cutoff.validation.remarks")); status = true; }
		 */

		return status;
	}
	
	public boolean callWorkflow() {
		UserSession session = UserSession.getCurrent();
		Long orgId = session.getOrganisation().getOrgid();
		Employee emp = session.getEmployee();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		workFlowActionDto.setOrgId(orgId);
		workFlowActionDto.setEmpId(emp.getEmpId());
		return permanentCutOffLiveService.saveDecisionAndPermanentCutAndLiveDetails(orgId, emp, workFlowActionDto,
				getPermanentlyCutOffLiveDTO(), MainetConstants.Water.PERMANENT_CUT_OFF_SHORT_CODE);
	}

	/*
	 * public void setPermanentCutOffDetailsInModel() { PermanentlyCutOffLiveDTO
	 * perCutOffDto= new PermanentlyCutOffLiveDTO();
	 * perCutOffDto.setConnectionNo(permanentlyCutOffLiveDTO.getConnectionNo());
	 * setPermanentlyCutOffLiveDTO(perCutOffDto); }
	 */

	public PermanentlyCutOffLiveDTO getPermanentlyCutOffLiveDTO() {
		return permanentlyCutOffLiveDTO;
	}

	public void setPermanentlyCutOffLiveDTO(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {
		this.permanentlyCutOffLiveDTO = permanentlyCutOffLiveDTO;
	}

	public TbWtCsmrInfoDTO getTbWtCsmrInfoDTO() {
		return tbWtCsmrInfoDTO;
	}

	public void setTbWtCsmrInfoDTO(TbWtCsmrInfoDTO tbWtCsmrInfoDTO) {
		this.tbWtCsmrInfoDTO = tbWtCsmrInfoDTO;
	}

	public String getHasError() {
		return hasError;
	}

	public void setHasError(String hasError) {
		this.hasError = hasError;
	}

	public String getValidationFlag() {
		return validationFlag;
	}

	public void setValidationFlag(String validationFlag) {
		this.validationFlag = validationFlag;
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
	
	public void CheckUnsettledRegisterDispute(Long CsID,Long orgId) {
		Boolean checkUnsettledRegister  = permanentCutOffLiveService.CheckUnsettledRegisterDispute(CsID,orgId);
		if(checkUnsettledRegister) {
			addValidationError("Only After Settlement of Disputed Bill, CCN Permanent Cut Off can be Processed");
		}
	}
	

}
