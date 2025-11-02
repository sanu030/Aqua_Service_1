package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtMinChargeDTO implements Serializable{
	
	private static final long serialVersionUID = -6904731975890175312L;

	private Long chargeId;

	private Long meterSize;

	private Long ccnCategory;

	private Double minChargeAmt;

	private Date minChargeFromDate;

	private Date minChargeToDate;

	private String isDeleted;

	public Long getChargeId() {
		return chargeId;
	}

	public void setChargeId(Long chargeId) {
		this.chargeId = chargeId;
	}

	public Long getMeterSize() {
		return meterSize;
	}

	public void setMeterSize(Long meterSize) {
		this.meterSize = meterSize;
	}

	public Long getCcnCategory() {
		return ccnCategory;
	}

	public void setCcnCategory(Long ccnCategory) {
		this.ccnCategory = ccnCategory;
	}

	public Double getMinChargeAmt() {
		return minChargeAmt;
	}

	public void setMinChargeAmt(Double minChargeAmt) {
		this.minChargeAmt = minChargeAmt;
	}

	public Date getMinChargeFromDate() {
		return minChargeFromDate;
	}

	public void setMinChargeFromDate(Date minChargeFromDate) {
		this.minChargeFromDate = minChargeFromDate;
	}

	public Date getMinChargeToDate() {
		return minChargeToDate;
	}

	public void setMinChargeToDate(Date minChargeToDate) {
		this.minChargeToDate = minChargeToDate;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}
}
