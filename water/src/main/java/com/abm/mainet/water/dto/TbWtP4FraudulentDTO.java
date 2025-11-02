package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtP4FraudulentDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long fraudulentId;

    private Long calculationtypefkid;

    private Double frudAmount;

    private String frudApplicablerate;

    private Double frudApplperiod;

    private Long frudConnsize;

    private Double frudDischarge;

    private Double frudPercentage;

    private String frudRemark;

    private Date fromDate;

    private Date toDate;
    
    private Long NoOfDisconn;

    private String isDeleted;

    private String idnNo;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Long getFraudulentId() {
        return fraudulentId;
    }

    public void setFraudulentId(Long fraudulentId) {
        this.fraudulentId = fraudulentId;
    }

    public Double getFrudAmount() {
        return frudAmount;
    }

    public void setFrudAmount(Double frudAmount) {
        this.frudAmount = frudAmount;
    }

    public String getFrudApplicablerate() {
        return frudApplicablerate;
    }

    public void setFrudApplicablerate(String frudApplicablerate) {
        this.frudApplicablerate = frudApplicablerate;
    }

    public Double getFrudApplperiod() {
        return frudApplperiod;
    }

    public void setFrudApplperiod(Double frudApplperiod) {
        this.frudApplperiod = frudApplperiod;
    }

    public Long getFrudConnsize() {
        return frudConnsize;
    }

    public void setFrudConnsize(Long frudConnsize) {
        this.frudConnsize = frudConnsize;
    }

    public Double getFrudDischarge() {
        return frudDischarge;
    }

    public void setFrudDischarge(Double frudDischarge) {
        this.frudDischarge = frudDischarge;
    }

    public Double getFrudPercentage() {
        return frudPercentage;
    }

    public void setFrudPercentage(Double frudPercentage) {
        this.frudPercentage = frudPercentage;
    }

    public String getFrudRemark() {
        return frudRemark;
    }

    public void setFrudRemark(String frudRemark) {
        this.frudRemark = frudRemark;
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

    public Long getCalculationtypefkid() {
        return calculationtypefkid;
    }

    public void setCalculationtypefkid(Long calculationtypefkid) {
        this.calculationtypefkid = calculationtypefkid;
    }

	public Long getNoOfDisconn() {
		return NoOfDisconn;
	}

	public void setNoOfDisconn(Long noOfDisconn) {
		NoOfDisconn = noOfDisconn;
	}

}