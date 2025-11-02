package com.abm.mainet.water.ui.model;


import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;


@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class CounterwiseReceiptRegisterReportModel extends AbstractFormModel
{
private static final long serialVersionUID = 1L;
	
	private Date pDate;
	private String reportType;
	private Long counter;
	private String shift;
	private List<LookUp> counterList;
	
	public Long getCounter() {
		return counter;
	}
	public List<LookUp> getCounterList() {
		return counterList;
	}
	public void setCounterList(List<LookUp> counterList) {
		this.counterList = counterList;
	}
	public void setCounter(Long counter) {
		this.counter = counter;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	
	public Date getpDate() {
		return pDate;
	}
	public void setpDate(Date pDate) {
		this.pDate = pDate;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
}
