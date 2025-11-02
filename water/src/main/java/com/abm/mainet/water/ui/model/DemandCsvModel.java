package com.abm.mainet.water.ui.model;

import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;

@Primary
@Component
@Scope("session")
public class DemandCsvModel extends AbstractFormModel {

	private static final long serialVersionUID = 1L;

	private String reportType;
	private String billDate;
	private String billDateTo;

	private List<LookUp> location;
	private Long locationId;
	private Long binderId;
	private List<LookUp> binderList;

	public String getBillDateTo() {
		return billDateTo;
	}

	public void setBillDateTo(String billDateTo) {
		this.billDateTo = billDateTo;
	}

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

	public String getBillDate() {
		return billDate;
	}

	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

}
