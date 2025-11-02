package com.abm.mainet.water.ui.model;

import java.util.Date;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;

@Primary
@Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class DuplicatePlumbingLicenceReportModel extends AbstractFormModel {
	
	private static final long serialVersionUID = 1L;

	private Date toDate;
	private Date fromDate;
	private String plumLicNo;
	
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
	public String getPlumLicNo() {
		return plumLicNo;
	}
	public void setPlumLicNo(String plumLicNo) {
		this.plumLicNo = plumLicNo;
	}
	
	

}
