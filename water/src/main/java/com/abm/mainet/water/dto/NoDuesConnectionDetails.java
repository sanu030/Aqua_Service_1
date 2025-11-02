package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class NoDuesConnectionDetails implements Serializable {
    

    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private Long noDuesConId;
    private String ccnNo;
    private String conSize;
    private String noOfConn;
    private String flag;
    
    private String applicationId;
    private String isDeleted;
    
    private Long orgId;
    private Long createdBy;
    private Long updatedBy;
    private Date createdDate;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    
    public Long getNoDuesConId() {
        return noDuesConId;
    }
    public void setNoDuesConId(Long noDuesConId) {
        this.noDuesConId = noDuesConId;
    }
    public String getCcnNo() {
        return ccnNo;
    }
    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }
    public String getConSize() {
        return conSize;
    }
    public void setConSize(String conSize) {
        this.conSize = conSize;
    }
    public String getNoOfConn() {
        return noOfConn;
    }
    public void setNoOfConn(String noOfConn) {
        this.noOfConn = noOfConn;
    }
    public String getFlag() {
        return flag;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
    public String getApplicationId() {
        return applicationId;
    }
    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }
    public String getIsDeleted() {
        return isDeleted;
    }
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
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
    public Long getUpdatedBy() {
        return updatedBy;
    }
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }
    public Date getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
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

}
