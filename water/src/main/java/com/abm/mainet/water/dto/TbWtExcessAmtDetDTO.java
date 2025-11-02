package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtExcessAmtDetDTO implements Serializable {

	private static final long serialVersionUID = -7445950491909231887L;

	private Long excessDetId;

	private Long excessId;

	private Long bmIdno;

	private String bmNo;

	private double billAdjustedAmt;
	
	private double billAdvActualAmt;

	private Long orgId;

	private Long createdBy;

	private Date createdDate;

	private Long updatedBy;

	private Date updatedDate;

	private String lgIpMac;

	private String lgIpMacUpd;

	public Long getExcessDetId() {
		return excessDetId;
	}

	public void setExcessDetId(Long excessDetId) {
		this.excessDetId = excessDetId;
	}

	public Long getExcessId() {
		return excessId;
	}

	public void setExcessId(Long excessId) {
		this.excessId = excessId;
	}

	public Long getBmIdno() {
		return bmIdno;
	}

	public void setBmIdno(Long bmIdno) {
		this.bmIdno = bmIdno;
	}

	public String getBmNo() {
		return bmNo;
	}

	public void setBmNo(String bmNo) {
		this.bmNo = bmNo;
	}

	public double getBillAdjustedAmt() {
		return billAdjustedAmt;
	}

	public void setBillAdjustedAmt(double billAdjustedAmt) {
		this.billAdjustedAmt = billAdjustedAmt;
	}

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Long getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Long updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getLgIpMac() {
		return lgIpMac;
	}

	public void setLgIpMac(String lgIpMac) {
		this.lgIpMac = lgIpMac;
	}

	public String getLgIpMacUpd() {
		return lgIpMacUpd;
	}

	public void setLgIpMacUpd(String lgIpMacUpd) {
		this.lgIpMacUpd = lgIpMacUpd;
	}

    public double getBillAdvActualAmt() {
        return billAdvActualAmt;
    }

    public void setBillAdvActualAmt(double billAdvActualAmt) {
        this.billAdvActualAmt = billAdvActualAmt;
    }

	
}
