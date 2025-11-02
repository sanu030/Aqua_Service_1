package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.service.PriorTo2001BillDetailService;

@Primary @Component
@Scope("session")
public class PriorTo2001BillDetailModel extends AbstractFormModel implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -2631759906332076142L;

    @Autowired
    PriorTo2001BillDetailService priorTo2001BillDetailService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;

    private WtOldCcnDetailsDTO oldCcnMaster = new WtOldCcnDetailsDTO();
    private TbWtPriorbillDTO tbWtPriorbillDTO = new TbWtPriorbillDTO();

    String hideflag;
    private String sectionActName;

	private String remarks;
	private String aprvStatus;

    List<TbWtPriorbillDTO> billList = new ArrayList<>();
    List<TbWtPriorbill> priorBllEntityList  = new ArrayList<>();  

	List<TbWtPriorBillUpdate> updateBillEntityList= new ArrayList<>();

    public boolean saveForm() {
    	Organisation org = UserSession.getCurrent().getOrganisation();
		UserSession userSession = UserSession.getCurrent();
		
        if (this.getBillList() != null && !this.getBillList().isEmpty()) {
            TbWtPriorbillDTO enteredBillData = getBillList().get(0);
            BigDecimal temp = new BigDecimal(0);
            if (enteredBillData.getTotalAmount() == null) {

                addValidationError("Please Enter Atleast single Bill");
            } else if (enteredBillData.getTotalAmount().compareTo(temp) <= 0) {
                addValidationError("Entered Bill Should not be Zero");
            }
        }
        if (hasValidationErrors()) {
            return false;
        }
        List<String> period = priorTo2001BillDetailService.getBillPeriodByCcnNum(getOldCcnMaster().getOldCcnNumber());
        if (!period.isEmpty()) {
            List<TbWtPriorbillDTO> billList = getBillList();
            List<String> enteredPeroid = new ArrayList<>();
            HashSet<String> billPeriod = new HashSet<>();
            for (TbWtPriorbillDTO getPeriod : billList) {
                String comparePeriod = "";
                String lookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(getPeriod.getBillType(),
                        org).getLookUpCode();

                String monthLookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(getPeriod.getBillMonth(),
                        org).getLookUpCode();

                if (lookupCode.equals(MainetConstants.WB)) {
                    comparePeriod = MainetConstants.FlagW + getPeriod.getBillYear() + monthLookupCode;
                } else if (lookupCode.equals(MainetConstants.SB)) {
                    comparePeriod = MainetConstants.FlagS + getPeriod.getBillYear() + monthLookupCode;
                }
                enteredPeroid.add(comparePeriod);
                billPeriod.add(comparePeriod);
            }
            int enteredPeroidSize = enteredPeroid.size();
            int billPeriodSize = billPeriod.size();
            if (enteredPeroidSize != billPeriodSize) {
                addValidationError(getAppSession().getMessage("water.duplicate.bills.same.period"));
            }
            enteredPeroid.removeAll(period);
            int periodSizeAterRemove = enteredPeroid.size();
            if (enteredPeroidSize != periodSizeAterRemove) {
                addValidationError(getAppSession().getMessage(
                        "water.duplicate.bills.period"));
            }
        }
        if (hasValidationErrors()) {
            return false;
        }
      //Setting Some Parameter Into A DTO  For Initiating Workflow..Manish Chaurasiya
        final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		tbWtPriorbillDTO.setDeptId(deptId);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.PRIOR_TO_2001_BILL_SHORT_CODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
        Long empId = userSession.getEmployee().getEmpId();
        Long orgId = userSession.getOrganisation().getOrgid();
        tbWtPriorbillDTO.setCcnNumber(getOldCcnMaster().getOldCcnNumber());
        tbWtPriorbillDTO.setCreatedDate(new Date());
        tbWtPriorbillDTO.setCreatedBy(empId);
        tbWtPriorbillDTO.setUpdatedBy(empId);
        tbWtPriorbillDTO.setUpdatedDate(new Date());
        tbWtPriorbillDTO.setOrgid(orgId);
        tbWtPriorbillDTO.setServiceId(sm.getSmServiceId());
		tbWtPriorbillDTO.setAprvRemarks(this.getRemarks());
		if(this.getOldCcnMaster().getOldSecId()!=null) {
			tbWtPriorbillDTO.setSectionAct(getOldCcnMaster().getOldSecId());
		}
		tbWtPriorbillDTO.setLocId(UserSession.getCurrent().getLoggedLocId());
		/*setSectionActName(CommonMasterUtility.getNonHierarchicalLookUpObject(getOldCcnMaster().getOldSecId(), org)
				.getLookUpDesc());*/
		
        try {
            priorTo2001BillDetailService.saveOldCcnData(this.getBillList(), this.getTbWtPriorbillDTO());
            setSuccessMessage(getAppSession().getMessage("water.prior2001.billSucess") + getOldCcnMaster().getOldCcnNumber());
        } catch (Exception e) {
            throw new FrameworkException("Exception-Saving Or Initiate Workflow For Free Service",e);
        }
     /*
        if (getSectionActName()!= null && (getSectionActName().equals(MainetConstants.Water.sectionActGPR) || getSectionActName().equals(MainetConstants.Water.sectionAct169))) {
			setSuccessMessage(getAppSession().getMessage("water.prior2001.approveSuccessForAandC") + getOldCcnMaster().getOldCcnNumber());
		} else if (getSectionActName()!= null && (getSectionActName().equals(MainetConstants.Water.sectionAct92) || getSectionActName().equals(MainetConstants.Water.sectionAct288))) {
			setSuccessMessage(getAppSession().getMessage("water.prior2001.approveSuccessForAOU51") + getOldCcnMaster().getOldCcnNumber());
		}else {
			setSuccessMessage(getAppSession().getMessage("water.prior2001.billSucess") + getOldCcnMaster().getOldCcnNumber());
		}*/

        return true;

    }

    
	public boolean callWorkflow(String desgName) {
		TbWtPriorbillDTO billDto = new TbWtPriorbillDTO();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		Employee emp = UserSession.getCurrent().getEmployee();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		workFlowActionDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		workFlowActionDto.setEmpId(emp.getEmpId());
		billDto.setAprvDate(new Date());
		billDto.setAprvBy(emp.getEmpId());//Enhancement #148571
		billDto.setAprvRemarks(workFlowActionDto.getComments());
		billDto.setRejectDate(new Date());
		billDto.setRejectedBy(emp.getEmpId());//Enhancement #148571

		boolean status = priorTo2001BillDetailService.saveDecision(orgId, emp, workFlowActionDto, getUpdateBillEntityList(), billDto,getPriorBllEntityList(), desgName);
		if (status) {
			if (workFlowActionDto.getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
				setAprvStatus(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
			} else if (workFlowActionDto.getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
				setAprvStatus(MainetConstants.Water.APPROVAL_STATUS_REJECT);
			}
		}
		return status;
	}
	
	
    public WtOldCcnDetailsDTO getOldCcnMaster() {
        return oldCcnMaster;
    }

    public void setOldCcnMaster(WtOldCcnDetailsDTO oldCcnMaster) {
        this.oldCcnMaster = oldCcnMaster;
    }

    public TbWtPriorbillDTO getTbWtPriorbillDTO() {
        return tbWtPriorbillDTO;
    }

    public void setTbWtPriorbillDTO(TbWtPriorbillDTO tbWtPriorbillDTO) {
        this.tbWtPriorbillDTO = tbWtPriorbillDTO;
    }

    public List<TbWtPriorbillDTO> getBillList() {
        return billList;
    }

    public void setBillList(List<TbWtPriorbillDTO> billList) {
        this.billList = billList;
    }

    public String getHideflag() {
        return hideflag;
    }

    public void setHideflag(String hideflag) {
        this.hideflag = hideflag;
    }

	public String getSectionActName() {
		return sectionActName;
	}

	public void setSectionActName(String sectionActName) {
		this.sectionActName = sectionActName;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<TbWtPriorbill> getPriorBllEntityList() {
		return priorBllEntityList;
	}

	public void setPriorBllEntityList(List<TbWtPriorbill> priorBllEntityList) {
		this.priorBllEntityList = priorBllEntityList;
	}


	public List<TbWtPriorBillUpdate> getUpdateBillEntityList() {
		return updateBillEntityList;
	}


	public void setUpdateBillEntityList(List<TbWtPriorBillUpdate> updateBillEntityList) {
		this.updateBillEntityList = updateBillEntityList;
	}


	public String getAprvStatus() {
		return aprvStatus;
	}


	public void setAprvStatus(String aprvStatus) {
		this.aprvStatus = aprvStatus;
	}

}
