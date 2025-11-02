package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class NoDuesChargeDTO implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private Long chargeId;
    private Long taxId;
    private Double chargeAmt;
    private String description;
    
    private String applicationId;
    private String isDeleted;    

    private Long approvedBy;
    private Date approvedDate;
    
    private Date issuedDate; 
    
    private Long orgId;
    private Long createdBy;
    private Long updatedBy;
    private Date createdDate;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    
    public Long getChargeId() {
        return chargeId;
    }
    public Long getTaxId() {
        return taxId;
    }
    public Double getChargeAmt() {
        return chargeAmt;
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
   
    public void setChargeId(Long chargeId) {
        this.chargeId = chargeId;
    }
    public void setTaxId(Long taxId) {
        this.taxId = taxId;
    }
    public void setChargeAmt(Double chargeAmt) {
        this.chargeAmt = chargeAmt;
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
    public Long getApprovedBy() {
        return approvedBy;
    }
    public Date getApprovedDate() {
        return approvedDate;
    }
    public void setApprovedBy(Long approvedBy) {
        this.approvedBy = approvedBy;
    }
    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }
    public Date getIssuedDate() {
        return issuedDate;
    }
    public void setIssuedDate(Date issuedDate) {
        this.issuedDate = issuedDate;
    }
    
    
    

}
