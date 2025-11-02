package com.abm.mainet.common.master.ui.model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.master.dto.BillDetailsDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;

@Primary @Component
@Scope(value ="session")
public class BillDeletionModel extends AbstractFormModel
{

	
	private static final long serialVersionUID = 1192905955898532841L;

	LookUp dept = new LookUp();
	
	BillDetailsDTO billDetailsDTO =new BillDetailsDTO();
	
	public BillDetailsDTO getBillDetailsDTO() {
		return billDetailsDTO;
	}

	public void setBillDetailsDTO(BillDetailsDTO billDetailsDTO) {
		this.billDetailsDTO = billDetailsDTO;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	String referenceNo=null;
	
	String deleteReason=null;
	
	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public LookUp getDept() {
		return dept;
	}

	public void setDept(LookUp dept) {
		this.dept = dept;
	}

	public String getDeleteReason() {
		return deleteReason;
	}

	public void setDeleteReason(String deleteReason) {
		this.deleteReason = deleteReason;
	}
	
	
}
