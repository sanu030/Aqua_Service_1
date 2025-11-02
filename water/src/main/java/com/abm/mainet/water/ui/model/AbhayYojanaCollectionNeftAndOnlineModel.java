package com.abm.mainet.water.ui.model;



import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;

@Component @Primary
@Scope(WebApplicationContext.SCOPE_SESSION)
public class AbhayYojanaCollectionNeftAndOnlineModel extends AbstractFormModel 
{
	
	
	
	private static final long serialVersionUID = 1L;
	
	private String modeOfPayment;
	private Date toDate;
	private Date fromDate;
	
	
	public String getModeOfPayment() {
		return modeOfPayment;
	}
	public void setModeOfPayment(String modeOfPayment) {
		this.modeOfPayment = modeOfPayment;
	}
	public Date getToDate() {
		return toDate;
	}
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}
	public Date getFromDate() {
		return fromDate;
	}
	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}
	
		

}
