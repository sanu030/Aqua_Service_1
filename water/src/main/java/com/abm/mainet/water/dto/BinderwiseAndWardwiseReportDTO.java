package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class BinderwiseAndWardwiseReportDTO implements Serializable {

	private static final long serialVersionUID = 5756531705354143229L;

	private String reportType;

	private Long wardId;

	private Long userId;
	
	private Long locId;
	
	private Date fromDate;
	
	private Date toDate;
	
	private String billApproved;
	
	private String cycle;
	
	private Long faYearid;
	
	private Long frquency;
	
	private Long cycleId;
	
	private Long binderNumber;

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	public Long getWardId() {
		return wardId;
	}

	public void setWardId(Long wardId) {
		this.wardId = wardId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public String getBillApproved() {
		return billApproved;
	}

	public void setBillApproved(String billApproved) {
		this.billApproved = billApproved;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public Long getFaYearid() {
		return faYearid;
	}

	public void setFaYearid(Long faYearid) {
		this.faYearid = faYearid;
	}

	public Long getFrquency() {
		return frquency;
	}

	public void setFrquency(Long frquency) {
		this.frquency = frquency;
	}

	public Long getCycleId() {
		return cycleId;
	}

	public void setCycleId(Long cycleId) {
		this.cycleId = cycleId;
	}

	public Long getBinderNumber() {
		return binderNumber;
	}

	public void setBinderNumber(Long binderNumber) {
		this.binderNumber = binderNumber;
	}

}
