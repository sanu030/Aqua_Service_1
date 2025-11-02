package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.service.ManuallyBillPrintingService;

@Component
@Scope("session")
public class ManuallyBillPrintingModel extends AbstractFormModel implements Serializable{

	private static final long serialVersionUID = 6971304024134926083L;
	
	@Autowired
	private ManuallyBillPrintingService manuallyBillPrintingService;
	
	private Date approvalDate;
	
	@Override
	public boolean saveForm() {
		return	manuallyBillPrintingService.billPrinting(approvalDate);
	}

	public Date getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
	}

	
	
	

}
