package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtP4MisuseDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long misuseId;

    private Long calculationtypefkid;

    private Double misuseAmount;

    private Double misuseAppperiod;

    private Double misuseApprate;

    private String misuseCcn;

    private Long misuseConnsize;

    private Double misuseConsump;

    private Date fromDate;

    private Date toDate;

    private String misuseMrbfolio;

    private Double misusePercentage;

    private String misuseRemark;

    private String misuseUsepermit;

    private String misuseWcr;
    
    private String misuseWcrProposed;
    
    private Double waterCharge;
    
    private Double sewarageCharge;

    private String isDeleted;

    private String idnNo;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;


    public Long getCalculationtypefkid() {
        return calculationtypefkid;
    }

    public void setCalculationtypefkid(Long calculationtypefkid) {
        this.calculationtypefkid = calculationtypefkid;
    }

    public Double getMisuseAmount() {
        return misuseAmount;
    }

    public void setMisuseAmount(Double misuseAmount) {
        this.misuseAmount = misuseAmount;
    }

    public Double getMisuseAppperiod() {
        return misuseAppperiod;
    }

    public void setMisuseAppperiod(Double misuseAppperiod) {
        this.misuseAppperiod = misuseAppperiod;
    }

    public Double getMisuseApprate() {
        return misuseApprate;
    }

    public void setMisuseApprate(Double misuseApprate) {
        this.misuseApprate = misuseApprate;
    }

    public String getMisuseCcn() {
        return misuseCcn;
    }

    public void setMisuseCcn(String misuseCcn) {
        this.misuseCcn = misuseCcn;
    }

    public Long getMisuseConnsize() {
        return misuseConnsize;
    }

    public void setMisuseConnsize(Long misuseConnsize) {
        this.misuseConnsize = misuseConnsize;
    }

    public Double getMisuseConsump() {
        return misuseConsump;
    }

    public void setMisuseConsump(Double misuseConsump) {
        this.misuseConsump = misuseConsump;
    }

    public String getMisuseMrbfolio() {
        return misuseMrbfolio;
    }

    public void setMisuseMrbfolio(String misuseMrbfolio) {
        this.misuseMrbfolio = misuseMrbfolio;
    }

    public Double getMisusePercentage() {
        return misusePercentage;
    }

    public void setMisusePercentage(Double misusePercentage) {
        this.misusePercentage = misusePercentage;
    }

    public String getMisuseRemark() {
        return misuseRemark;
    }

    public void setMisuseRemark(String misuseRemark) {
        this.misuseRemark = misuseRemark;
    }

    public String getMisuseUsepermit() {
        return misuseUsepermit;
    }

    public void setMisuseUsepermit(String misuseUsepermit) {
        this.misuseUsepermit = misuseUsepermit;
    }

    public String getMisuseWcr() {
        return misuseWcr;
    }

    public void setMisuseWcr(String misuseWcr) {
        this.misuseWcr = misuseWcr;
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

	public String getMisuseWcrProposed() {
		return misuseWcrProposed;
	}

	public void setMisuseWcrProposed(String misuseWcrProposed) {
		this.misuseWcrProposed = misuseWcrProposed;
	}

	public Double getWaterCharge() {
		return waterCharge;
	}

	public void setWaterCharge(Double waterCharge) {
		this.waterCharge = waterCharge;
	}

	public Double getSewarageCharge() {
		return sewarageCharge;
	}

	public void setSewarageCharge(Double sewarageCharge) {
		this.sewarageCharge = sewarageCharge;
	}

	public Long getMisuseId() {
		return misuseId;
	}

	public void setMisuseId(Long misuseId) {
		this.misuseId = misuseId;
	}

}