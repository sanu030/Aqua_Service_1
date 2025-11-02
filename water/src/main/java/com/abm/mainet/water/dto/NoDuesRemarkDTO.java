package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class NoDuesRemarkDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1416508330860492199L;

    private Long remarkId;

    private String priorBillPaidChk;
    private String afterBillPaidChk;
    private String suppBillPaidChk;

    private String hcbRemark;

    private Date approvedDate;
    private String aewwRemark;
    private Long approvedBy;

    private String applicationId;
    private String isDeleted;
    
    private List<NoDuesHcbVerificationDetailsDTO> receiptDetails = null;
    private List<NoDuesHcbVerificationDetailsDTO> priorReceiptDetails = null;

    private Long orgId;
    private Long createdBy;
    private Long updatedBy;
    private Date createdDate;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    private String appDate;

    public Long getRemarkId() {
        return remarkId;
    }

    public String getPriorBillPaidChk() {
        return priorBillPaidChk;
    }

    public String getAfterBillPaidChk() {
        return afterBillPaidChk;
    }

    public String getSuppBillPaidChk() {
        return suppBillPaidChk;
    }

    public Long getApprovedBy() {
        return approvedBy;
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

    public void setRemarkId(Long remarkId) {
        this.remarkId = remarkId;
    }

    public void setPriorBillPaidChk(String priorBillPaidChk) {
        this.priorBillPaidChk = priorBillPaidChk;
    }

    public void setAfterBillPaidChk(String afterBillPaidChk) {
        this.afterBillPaidChk = afterBillPaidChk;
    }

    public void setSuppBillPaidChk(String suppBillPaidChk) {
        this.suppBillPaidChk = suppBillPaidChk;
    }


    public void setApprovedBy(Long approvedBy) {
        this.approvedBy = approvedBy;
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

    public String getHcbRemark() {
        return hcbRemark;
    }

    public String getAewwRemark() {
        return aewwRemark;
    }

    public void setHcbRemark(String hcbRemark) {
        this.hcbRemark = hcbRemark;
    }

    public void setAewwRemark(String aewwRemark) {
        this.aewwRemark = aewwRemark;
    }

    public Date getApprovedDate() {
        return approvedDate;
    }

    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }

    public List<NoDuesHcbVerificationDetailsDTO> getReceiptDetails() {
        return receiptDetails;
    }

    public List<NoDuesHcbVerificationDetailsDTO> getPriorReceiptDetails() {
        return priorReceiptDetails;
    }

    public void setReceiptDetails(List<NoDuesHcbVerificationDetailsDTO> receiptDetails) {
        this.receiptDetails = receiptDetails;
    }

    public void setPriorReceiptDetails(List<NoDuesHcbVerificationDetailsDTO> priorReceiptDetails) {
        this.priorReceiptDetails = priorReceiptDetails;
    }

    public String getAppDate() {
        return appDate;
    }

    public void setAppDate(String appDate) {
        this.appDate = appDate;
    }

 
    

}
