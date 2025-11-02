package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class NoDuesConnCutOffDetailsDTO implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private Long cnCutOffId;
    private String ccnNo;
    private String conSize;
    private String noOfConn;
    private String flag;
    private Double cutCharge;
    private Double mtrRemovalChrge;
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
    
    public Long getCnCutOffId() {
        return cnCutOffId;
    }
    public String getCcnNo() {
        return ccnNo;
    }
    public String getConSize() {
        return conSize;
    }
    public String getNoOfConn() {
        return noOfConn;
    }
    public String getFlag() {
        return flag;
    }
    public Double getCutCharge() {
        return cutCharge;
    }
    public Double getMtrRemovalChrge() {
        return mtrRemovalChrge;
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
    public void setCnCutOffId(Long cnCutOffId) {
        this.cnCutOffId = cnCutOffId;
    }
    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }
    public void setConSize(String conSize) {
        this.conSize = conSize;
    }
    public void setNoOfConn(String noOfConn) {
        this.noOfConn = noOfConn;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
    public void setCutCharge(Double cutCharge) {
        this.cutCharge = cutCharge;
    }
    public void setMtrRemovalChrge(Double mtrRemovalChrge) {
        this.mtrRemovalChrge = mtrRemovalChrge;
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

}
