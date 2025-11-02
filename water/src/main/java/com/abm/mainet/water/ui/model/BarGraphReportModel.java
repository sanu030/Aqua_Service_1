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
public class BarGraphReportModel extends AbstractFormModel{

private static final long serialVersionUID = 1L; 
	
	private List<LookUp> location;
	private Long locationId;
	private Long binderNumber;
	private String reportType;
	private String connectionNo;
	
	private Date csFromdt;
	private Date csTodt;
	public List<LookUp> getLocation() {
		return location;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	public Long getBinderNumber() {
		return binderNumber;
	}
	public void setBinderNumber(Long binderNumber) {
		this.binderNumber = binderNumber;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public String getConnectionNo() {
		return connectionNo;
	}
	public void setConnectionNo(String connectionNo) {
		this.connectionNo = connectionNo;
	}
	public void setLocation(List<LookUp> location) {
		this.location = location;
	}
	public Date getCsFromdt() {
		return csFromdt;
	}
	public void setCsFromdt(Date csFromdt) {
		this.csFromdt = csFromdt;
	}
	public Date getCsTodt() {
		return csTodt;
	}
	public void setCsTodt(Date csTodt) {
		this.csTodt = csTodt;
	}
	

	
}
