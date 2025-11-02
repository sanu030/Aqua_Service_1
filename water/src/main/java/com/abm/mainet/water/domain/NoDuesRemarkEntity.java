package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_ND_REMARKS")
public class NoDuesRemarkEntity implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "REMARK_ID", nullable = false)
    private Long remarkId;

    @Column(name = "PRIOR_BILL_PAID_CHK")    
    private String priorBillPaidChk;
    
    @Column(name = "AFTER_BILL_PAID_CHK")    
    private String afterBillPaidChk;
    
    @Column(name = "SUPP_BILL_PAID_CHK")    
    private String suppBillPaidChk;

    @Column(name = "HCB_REMARK")    
    private String hcbRemark;

    @Column(name = "APPROVED_DATE")
    private Date approvedDate;
    
    @Column(name = "APPROVAL_REMARK")    
    private String aewwRemark;
    
    @Column(name = "APPROVED_BY")    
    private Long approvedBy;    

    @Column(name = "APPLICATIONID")
    private String applicationId;
    
    @Column(name = "ISDELETED")
    private String isDeleted;
    
    @Column(name = "ORGID")
    private Long orgId;
    
    @Column(name = "CREATED_BY")
    private Long createdBy;
    
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE")
    private Date createdDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;
    
    @Column(name = "LG_IP_MAC")
    private String lgIpMac;
    
    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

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

    public String getHcbRemark() {
        return hcbRemark;
    }

    public Date getApprovedDate() {
        return approvedDate;
    }

    public String getAewwRemark() {
        return aewwRemark;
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

    public void setHcbRemark(String hcbRemark) {
        this.hcbRemark = hcbRemark;
    }

    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }

    public void setAewwRemark(String aewwRemark) {
        this.aewwRemark = aewwRemark;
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
    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_ND_REMARKS", "REMARK_ID" };
    }

}
