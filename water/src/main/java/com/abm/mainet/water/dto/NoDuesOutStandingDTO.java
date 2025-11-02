package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class NoDuesOutStandingDTO implements Serializable{
    
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private Long auditId;
    private String ccnNo;
    private Double outStanding;
    private Double charges;
    private Double meterCharge;
    private Double waterCharge;
    private Double sewerageCharge;
    private Double additionalCharge;
    private Double surCharge;
    
    private String billCheck;
    private String description;
    
    private String applicationId;
    private String isDeleted;
    
    private Long orgId;
    private Long createdBy;
    private Long updatedBy;
    private Date createdDate;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    public Long getAuditId() {
        return auditId;
    }
    public String getCcnNo() {
        return ccnNo;
    }
    public Double getOutStanding() {
        return outStanding;
    }
    public Double getCharges() {
        return charges;
    }
    public String getBillCheck() {
        return billCheck;
    }
    public String getDescription() {
        return description;
    }
    public String getApplicationId() {
        return applicationId;
    }
    public String getIsDeleted() {
        return isDeleted;
    }
    public Long getOrgId() {
        return orgId;
    }
    public Long getCreatedBy() {
        return createdBy;
    }
    public Long getUpdatedBy() {
        return updatedBy;
    }
    public Date getCreatedDate() {
        return createdDate;
    }
    public Date getUpdatedDate() {
        return updatedDate;
    }
    public String getLgIpMac() {
        return lgIpMac;
    }
    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }
    public void setAuditId(Long auditId) {
        this.auditId = auditId;
    }
    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }
    public void setOutStanding(Double outStanding) {
        this.outStanding = outStanding;
    }
    public void setCharges(Double charges) {
        this.charges = charges;
    }
    public void setBillCheck(String billCheck) {
        this.billCheck = billCheck;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }
    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }
    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }
    public Double getMeterCharge() {
        return meterCharge;
    }
    public Double getWaterCharge() {
        return waterCharge;
    }
    public Double getSewerageCharge() {
        return sewerageCharge;
    }
    public Double getAdditionalCharge() {
        return additionalCharge;
    }
    public Double getSurCharge() {
        return surCharge;
    }
    public void setMeterCharge(Double meterCharge) {
        this.meterCharge = meterCharge;
    }
    public void setWaterCharge(Double waterCharge) {
        this.waterCharge = waterCharge;
    }
    public void setSewerageCharge(Double sewerageCharge) {
        this.sewerageCharge = sewerageCharge;
    }
    public void setAdditionalCharge(Double additionalCharge) {
        this.additionalCharge = additionalCharge;
    }
    public void setSurCharge(Double surCharge) {
        this.surCharge = surCharge;
    }
    
    
    

}
