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
public class MeterCutRestortionReportModel extends AbstractFormModel {
	
private static final long serialVersionUID = 1L;
	
	private List<LookUp> location;
	public List<LookUp> getLocation() {
		return location;
	}
	public void setLocation(List<LookUp> location) {
		this.location = location;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	public Long getBinderId() {
		return binderId;
	}
	public void setBinderId(Long binderId) {
		this.binderId = binderId;
	}
	public List<LookUp> getBinderList() {
		return binderList;
	}
	public void setBinderList(List<LookUp> binderList) {
		this.binderList = binderList;
	}
	public String getReportType() {
		return reportType;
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
	private Long locationId;
	private Long binderId;
	private List<LookUp> binderList;
	private String reportType;
	private Date toDate;
	private Date fromDate;

}
