package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class NoDuesHcbVerificationDetailsDTO implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private Long remarkDetId;
    private String receiptNo;
    private String receiptName;
    private Double receiptAmnt;
    private Date receiptDate;
    
    private String flag;
    
    private Long remarkId;
    private String applicationId;
    private String isDeleted;

    private Long orgId;
    private Long createdBy;
    private Long updatedBy;
    private Date createdDate;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    
    public Long getRemarkDetId() {
        return remarkDetId;
    }
    public String getReceiptNo() {
        return receiptNo;
    }
    public String getFlag() {
        return flag;
    }
    public Long getRemarkId() {
        return remarkId;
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
    public void setRemarkDetId(Long remarkDetId) {
        this.remarkDetId = remarkDetId;
    }
    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
    public void setRemarkId(Long remarkId) {
        this.remarkId = remarkId;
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
    public String getReceiptName() {
        return receiptName;
    }
    public Double getReceiptAmnt() {
        return receiptAmnt;
    }
    public Date getReceiptDate() {
        return receiptDate;
    }
    public void setReceiptName(String receiptName) {
        this.receiptName = receiptName;
    }
    public void setReceiptAmnt(Double receiptAmnt) {
        this.receiptAmnt = receiptAmnt;
    }
    public void setReceiptDate(Date receiptDate) {
        this.receiptDate = receiptDate;
    }
    
    

}
