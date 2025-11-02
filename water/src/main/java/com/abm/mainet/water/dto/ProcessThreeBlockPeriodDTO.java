package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class ProcessThreeBlockPeriodDTO implements Serializable {

    private static final long serialVersionUID = -1522374210184829793L;
    private Long nsconnescewcBlkPeriodpk;
    private Date grantWaterCon;
    private Date blockUpto;
    private Date cuttingConsttuct;
    private Date conStatusUpto;
    private Date ldUptoDate;
    private Date ldFromDate;
    private Long blockInYears;
    private Long monthsLdCon;
    private Long conDiameter;
    private Double monthlyCharge;
    private Double ldTotalCharge;
    private String aescReceiptNos;
    private String aewcReceiptNos;
    private Double aescReceiptAmnt;
    private Double aewcReceiptAmnt;
    private Double aescBalAmnt;
    private Double aewcBalAmnt;
    

    private String isDeleted;

    private String idnNo;
    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Date getGrantWaterCon() {
        return grantWaterCon;
    }

    public void setGrantWaterCon(Date grantWaterCon) {
        this.grantWaterCon = grantWaterCon;
    }

    public Date getBlockUpto() {
        return blockUpto;
    }

    public void setBlockUpto(Date blockUpto) {
        this.blockUpto = blockUpto;
    }

    public Date getCuttingConsttuct() {
        return cuttingConsttuct;
    }

    public void setCuttingConsttuct(Date cuttingConsttuct) {
        this.cuttingConsttuct = cuttingConsttuct;
    }

    public Date getConStatusUpto() {
        return conStatusUpto;
    }

    public void setConStatusUpto(Date conStatusUpto) {
        this.conStatusUpto = conStatusUpto;
    }

    public Date getLdFromDate() {
        return ldFromDate;
    }

    public void setLdFromDate(Date ldFromDate) {
        this.ldFromDate = ldFromDate;
    }

    public Date getLdUptoDate() {
        return ldUptoDate;
    }

    public void setLdUptoDate(Date ldUptoDate) {
        this.ldUptoDate = ldUptoDate;
    }

    public Long getBlockInYears() {
        return blockInYears;
    }

    public void setBlockInYears(Long blockInYears) {
        this.blockInYears = blockInYears;
    }

    public Long getMonthsLdCon() {
        return monthsLdCon;
    }

    public void setMonthsLdCon(Long monthsLdCon) {
        this.monthsLdCon = monthsLdCon;
    }

    public Long getConDiameter() {
        return conDiameter;
    }

    public void setConDiameter(Long conDiameter) {
        this.conDiameter = conDiameter;
    }

    public Double getMonthlyCharge() {
        return monthlyCharge;
    }

    public void setMonthlyCharge(Double monthlyCharge) {
        this.monthlyCharge = monthlyCharge;
    }

    public Double getLdTotalCharge() {
        return ldTotalCharge;
    }

    public void setLdTotalCharge(Double ldTotalCharge) {
        this.ldTotalCharge = ldTotalCharge;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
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

    public Long getNsconnescewcBlkPeriodpk() {
        return nsconnescewcBlkPeriodpk;
    }

    public void setNsconnescewcBlkPeriodpk(Long nsconnescewcBlkPeriodpk) {
        this.nsconnescewcBlkPeriodpk = nsconnescewcBlkPeriodpk;
    }

	public String getAescReceiptNos() {
		return aescReceiptNos;
	}

	public void setAescReceiptNos(String aescReceiptNos) {
		this.aescReceiptNos = aescReceiptNos;
	}

	public String getAewcReceiptNos() {
		return aewcReceiptNos;
	}

	public void setAewcReceiptNos(String aewcReceiptNos) {
		this.aewcReceiptNos = aewcReceiptNos;
	}

	public Double getAescReceiptAmnt() {
		return aescReceiptAmnt;
	}

	public void setAescReceiptAmnt(Double aescReceiptAmnt) {
		this.aescReceiptAmnt = aescReceiptAmnt;
	}

	public Double getAewcReceiptAmnt() {
		return aewcReceiptAmnt;
	}

	public void setAewcReceiptAmnt(Double aewcReceiptAmnt) {
		this.aewcReceiptAmnt = aewcReceiptAmnt;
	}

	public Double getAescBalAmnt() {
		return aescBalAmnt;
	}

	public void setAescBalAmnt(Double aescBalAmnt) {
		this.aescBalAmnt = aescBalAmnt;
	}

	public Double getAewcBalAmnt() {
		return aewcBalAmnt;
	}

	public void setAewcBalAmnt(Double aewcBalAmnt) {
		this.aewcBalAmnt = aewcBalAmnt;
	}

}
