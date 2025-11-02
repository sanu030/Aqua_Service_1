package com.abm.mainet.water.ui.model;

import java.util.Date;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class CompareDemandRecoveryModel extends AbstractFormModel {
	
	private static final long serialVersionUID = 1L;
	
	 private Date toDate;
	 private Date fromDate;
	 private String reportType;
	 private String l_fromDate;
	 private String l_toDate;
	 
	public String getReportType() {
		return reportType;
	}
	public String getL_fromDate() {
		return l_fromDate;
	}
	public void setL_fromDate(String l_fromDate) {
		this.l_fromDate = l_fromDate;
	}
	public String getL_toDate() {
		return l_toDate;
	}
	public void setL_toDate(String l_toDate) {
		this.l_toDate = l_toDate;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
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
