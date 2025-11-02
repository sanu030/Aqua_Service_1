package com.abm.mainet.water.ui.model;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;

@Component @Primary
@Scope(WebApplicationContext.SCOPE_SESSION)
public class ReceiptcancellationGSTModel extends AbstractFormModel {
	
	private static final long serialVersionUID = 1L;
	private String billDate;
	private String billDateTo;
	
	public String getBillDate() {
		return billDate;
	}
	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}
	public String getBillDateTo() {
		return billDateTo;
	}
	public void setBillDateTo(String billDateTo) {
		this.billDateTo = billDateTo;
	}
	

}
