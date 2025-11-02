package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.service.PriorTo2001BillEditDetailService;

@Primary @Component
@Scope("session")
public class PriorTo2001BillDetailEditModel extends AbstractFormModel implements Serializable {
	private static final long serialVersionUID = -6207149084694170534L;

	@Autowired
	private PriorTo2001BillEditDetailService priorTo2001BillEditDetailService;

	@Autowired
	private IFileUploadService fileUpload;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;

	private WtOldCcnDetailsDTO oldCcnMaster = new WtOldCcnDetailsDTO();
	private TbWtPriorbillDTO tbWtPriorbillDTO = new TbWtPriorbillDTO();
	private List<DocumentDetailsVO> documentList;
	List<TbWtPriorbillDTO> billList = new ArrayList<>();
	List<TbWtPriorbillDTO> billListView = new ArrayList<>();
	private List<Long> updateBillId = new ArrayList<>();
	private List<Long> oldBillIdList = new ArrayList<>();
	List<DocumentDetailsVO> documents = new ArrayList<>();

	private Long listSize;
	private Long previousBillListSize;
	private String connNumber;
	private String aprvStatus;
	private String flag;
	private String remarks;
	private String saveMode;
	private String sectionActName;
	private String acRemarks;
	
	

	@Override
	public boolean saveForm() {
		boolean status = false;
		Organisation org = UserSession.getCurrent().getOrganisation();
		UserSession userSession = UserSession.getCurrent();
		Long empId = userSession.getEmployee().getEmpId();
		Long orgId = userSession.getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		tbWtPriorbillDTO.setDeptId(deptId);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.PRIOR_TO_2001_2002_BILL_SHORT_CODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		tbWtPriorbillDTO.setServiceId(sm.getSmServiceId());
		tbWtPriorbillDTO.setCcnNumber(getOldCcnMaster().getOldCcnNumber());
		tbWtPriorbillDTO.setCreatedDate(new Date());
		tbWtPriorbillDTO.setCreatedBy(empId);
		tbWtPriorbillDTO.setUpdatedBy(empId);
		tbWtPriorbillDTO.setUpdatedDate(new Date());
		tbWtPriorbillDTO.setOrgid(orgId);
		tbWtPriorbillDTO.setAprvRemarks(this.getRemarks());
		tbWtPriorbillDTO.setSectionAct(getOldCcnMaster().getOldSecId());
		tbWtPriorbillDTO.setLocId(UserSession.getCurrent().getLoggedLocId());
		setSectionActName(CommonMasterUtility.getNonHierarchicalLookUpObject(getOldCcnMaster().getOldSecId(), org)
				.getLookUpDesc());
		List<TbWtPriorbillDTO> priorBillOld = null;
		priorBillOld = priorTo2001BillEditDetailService.getPriorBills(tbWtPriorbillDTO.getCcnNumber(), orgId);
		List<TbWtPriorbillDTO> newListForSave = new ArrayList<>();
		List<TbWtPriorBillUpdate> deletedBillList=new ArrayList<>();
		/*
		 * Compare Edited Bill With Old Bill--Because We Want To Save Only Edited Bill
		 * In DB
		 */
		int count = 0;
		for (TbWtPriorbillDTO newBillDto : billList) {
			final boolean result = validateFormData(newBillDto);
			if (result || hasValidationErrors()) {
				return status;
			}
			count = compareEditedBillWithOldBill(status, priorBillOld, newListForSave, count, newBillDto,deletedBillList);
		}
		try {
			// remove bill amount zero validation
			if ((!newListForSave.isEmpty()) ||(!deletedBillList.isEmpty())) {
				priorTo2001BillEditDetailService.saveOldCcnData(newListForSave, this.getTbWtPriorbillDTO(),deletedBillList);
			} else {
				addValidationError("Please Update Bill ! You Didn't Update Any Bills");
			}
			if (hasValidationErrors()) {
				tbWtPriorbillDTO.setCcnNumber(tbWtPriorbillDTO.getCcnNumber());
				return false;
			}
		} catch (Exception e) {
			throw new FrameworkException("Exception occured while Saving Prior To 2001 Bill Edit", e);
		}
		if (getSectionActName()!= null && (getSectionActName().equals(MainetConstants.Water.sectionActGPR) )) {
			setSuccessMessage(getAppSession().getMessage("water.prior2001.approveSuccessForAandC") + getOldCcnMaster().getOldCcnNumber());
		}else if ( getSectionActName().equals(MainetConstants.Water.sectionAct169)){
			setSuccessMessage(getAppSession().getMessage("water.prior2001.approveSuccessFor169AandC") + getOldCcnMaster().getOldCcnNumber());
			
		}else if (getSectionActName()!= null && (getSectionActName().equals(MainetConstants.Water.sectionAct92) || getSectionActName().equals(MainetConstants.Water.sectionAct288))) {
			setSuccessMessage(getAppSession().getMessage("water.prior2001.approveSuccessForAOU51") + getOldCcnMaster().getOldCcnNumber());
		}else {
			setSuccessMessage(getAppSession().getMessage("water.prior2001.billSucess") + getOldCcnMaster().getOldCcnNumber());
		}

		return true;
	}

	/**
	 * @param status
	 * @param priorBillOld
	 * @param newListForSave
	 * @param count
	 * @param newBillDto
	 * @return
	 */
	private int compareEditedBillWithOldBill(boolean status, List<TbWtPriorbillDTO> priorBillOld,
			List<TbWtPriorbillDTO> priorBillDTOListForSave, int count, TbWtPriorbillDTO newBillDto,List<TbWtPriorBillUpdate> deletedBillList) {
		if (!status) {
			for (TbWtPriorbillDTO oldBillDto : priorBillOld) {
				if (compareListData(newBillDto, oldBillDto,deletedBillList)) {
					List<DocumentDetailsVO> docs = new ArrayList<>();
					List<DocumentDetailsVO> dcmnt = new ArrayList<>();
					newBillDto.getDocumentList().get(count).setAttachmentId(newBillDto.getPriorbillId());
					dcmnt.addAll(newBillDto.getDocumentList());
					// documents.addAll(newBillDto.getDocumentList().get(0));
					docs = fileUpload.prepareFileUpload(dcmnt);
					newBillDto.setDocumentList(docs);
					priorBillDTOListForSave.add(newBillDto);
				}
			}
			count++;
		}
		return count;
	}

	// add validation for water,sew, and meter rent
	private boolean validateFormData(final TbWtPriorbillDTO dto) {
		boolean status = false;

		if (dto.getWaterCharges() == null) {
			addValidationError(getAppSession().getMessage("water.prior2001.validation.waterCharge"));
			status = true;
		}

		if (dto.getMeterRent() == null) {
			addValidationError(getAppSession().getMessage("water.prior2001.validation.meterRent"));
			status = true;
		}

		if (dto.getSewerageCharges() == null) {
			addValidationError(getAppSession().getMessage("water.prior2001.validation.sewCharge"));
			status = true;
		}
		return status;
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
		billDto.setAprvBy(emp.getEmpId());
		billDto.setAprvRemarks(workFlowActionDto.getComments());
		billDto.setRejectDate(new Date());
		billDto.setRejectedBy(emp.getEmpId());

		boolean status = priorTo2001BillEditDetailService.saveDecision(orgId, emp, workFlowActionDto, billList, billDto,
				updateBillId, oldBillIdList, desgName);
		if (status) {
			if (workFlowActionDto.getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
				setAprvStatus(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
			} else if (workFlowActionDto.getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
				setAprvStatus(MainetConstants.Water.APPROVAL_STATUS_REJECT);
			}
		}
		return status;
	}

	public boolean compareListData(TbWtPriorbillDTO dto1, TbWtPriorbillDTO dto2,List<TbWtPriorBillUpdate> deletedBillList) {
		Long billId = 0l;
		if(dto1.getPriorbillId().equals(dto2.getPriorbillId()) && (dto1.getBillDeleteId()!=null && dto1.getBillDeleteId().equals(MainetConstants.Y_FLAG))) {
			billId = setDeletedBillEntityList(dto1, dto2, deletedBillList);
		}
		if (dto2.getWaterCharges() == null || dto2.getSewerageCharges() == null || dto2.getMeterRent() == null) {
			return true;
		} else if (dto1.getPriorbillId().equals(dto2.getPriorbillId()) && !billId.equals(dto1.getPriorbillId()) && (!dto1.getWaterCharges().toBigInteger()
				.toString().equals(dto2.getWaterCharges().toBigInteger().toString())
				|| !dto1.getSewerageCharges().toBigInteger().toString()
						.equals(dto2.getSewerageCharges().toBigInteger().toString())
				|| !dto1.getMeterRent().toBigInteger().toString()
						.equals(dto2.getMeterRent().toBigInteger().toString()))) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * @param dto1
	 * @param dto2
	 * @param deletedBillList
	 * @return
	 */
	private Long setDeletedBillEntityList(TbWtPriorbillDTO dto1, TbWtPriorbillDTO dto2,
			List<TbWtPriorBillUpdate> deletedBillList) {
		Long billId;
		final TbWtPriorBillUpdate entity=new TbWtPriorBillUpdate();
		BeanUtils.copyProperties(dto2, entity);
		entity.setIsdeleted(MainetConstants.Y_FLAG);
		entity.setIsbillpaid(MainetConstants.FlagN);
		entity.setOrgid(this.getTbWtPriorbillDTO().getOrgid());
		entity.setCreatedBy(this.getTbWtPriorbillDTO().getCreatedBy());
		entity.setCreatedDate(this.getTbWtPriorbillDTO().getCreatedDate());
		entity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
		entity.setInitDate(new Date());
		entity.setInitBy(this.getTbWtPriorbillDTO().getCreatedBy());
		entity.setCcnNumber(this.getTbWtPriorbillDTO().getCcnNumber());
		entity.setAprvRemarks(this.getTbWtPriorbillDTO().getAprvRemarks());
		deletedBillList.add(entity);
		billId=dto1.getPriorbillId();
		return billId;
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

	public Long getListSize() {
		return listSize;
	}

	public void setListSize(Long listSize) {
		this.listSize = listSize;
	}

	public List<DocumentDetailsVO> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<DocumentDetailsVO> documentList) {
		this.documentList = documentList;
	}

	public List<TbWtPriorbillDTO> getBillListView() {
		return billListView;
	}

	public void setBillListView(List<TbWtPriorbillDTO> billListView) {
		this.billListView = billListView;
	}

	public String getConnNumber() {
		return connNumber;
	}

	public void setConnNumber(String connNumber) {
		this.connNumber = connNumber;
	}

	public Long getPreviousBillListSize() {
		return previousBillListSize;
	}

	public void setPreviousBillListSize(Long previousBillListSize) {
		this.previousBillListSize = previousBillListSize;
	}

	public List<Long> getUpdateBillId() {
		return updateBillId;
	}

	public void setUpdateBillId(List<Long> updateBillId) {
		this.updateBillId = updateBillId;
	}

	public String getAprvStatus() {
		return aprvStatus;
	}

	public void setAprvStatus(String aprvStatus) {
		this.aprvStatus = aprvStatus;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getSaveMode() {
		return saveMode;
	}

	public void setSaveMode(String saveMode) {
		this.saveMode = saveMode;
	}

	public List<Long> getOldBillIdList() {
		return oldBillIdList;
	}

	public void setOldBillIdList(List<Long> oldBillIdList) {
		this.oldBillIdList = oldBillIdList;
	}

	public String getSectionActName() {
		return sectionActName;
	}

	public void setSectionActName(String sectionActName) {
		this.sectionActName = sectionActName;
	}

	public String getAcRemarks() {
		return acRemarks;
	}

	public void setAcRemarks(String acRemarks) {
		this.acRemarks = acRemarks;
	}
     
}
