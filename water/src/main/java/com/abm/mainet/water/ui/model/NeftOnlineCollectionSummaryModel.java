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
public class NeftOnlineCollectionSummaryModel extends AbstractFormModel {
	  
	private static final long serialVersionUID = 1L;
	
//	private Date toDate;
	private Date tranDate;
//    private Date collectionDate;
    private String modeOfPayment;
    
	public Date getTranDate() {
		return tranDate;
	}
	public void setTranDate(Date tranDate) {
		this.tranDate = tranDate;
	}
	public String getModeOfPayment() {
		return modeOfPayment;
	}
	public void setModeOfPayment(String modeOfPayment) {
		this.modeOfPayment = modeOfPayment;
	}
    
	

}
