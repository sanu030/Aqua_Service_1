package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_REJECTED_BILL")
public class BillRejectedEntity implements Serializable {

    private static final long serialVersionUID = -1647078017847661420L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "R_BILL_ID", precision = 12, scale = 0, nullable = false)
    private long rejId;

    @Column(name = "BILL_ID")
    private Long billId;

    @Column(name = "BINDER_NO")
    private String bindetNo;

    @Column(name = "GAP_CODE")
    private String gapCode;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "CREATEDAT")
    private Long createdAt;
    @Column(name = "CREATEDBY")
    private Long createdBy;

    @Column(name = "CREATEDDATETIME")
    private Date createdDate;

    @Column(name = "LASTUPDATEDAT")
    private Long lastUpdatedAt;
    @Column(name = "LASTUPDATEDBY")
    private Long updatedBy;

    @Column(name = "LASTUPDATEDDATETIME")
    private Date updatedDate;

    @Column(name = "ISDELETED")
    private String isDeleted;
    @Column(name = "MSREMARK")
    private String msRemark;
    @Column(name = "BILLREJECTED")
    private String billRejected;
    @Column(name = "BILL_FORWARD_TO")
    private String billForwardTo;
    @Column(name = "REJECTEDBY")
    private String rejectedBy;
    @Column(name = "AEWWREMARK")
    private String aewwRemark;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_REJECTED_BILL", "R_BILL_ID" };
    }

    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public String getBindetNo() {
        return bindetNo;
    }

    public void setBindetNo(String bindetNo) {
        this.bindetNo = bindetNo;
    }

    public String getGapCode() {
        return gapCode;
    }

    public void setGapCode(String gapCode) {
        this.gapCode = gapCode;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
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

    public Long getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(Long lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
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

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getMsRemark() {
        return msRemark;
    }

    public void setMsRemark(String msRemark) {
        this.msRemark = msRemark;
    }

    public String getBillRejected() {
        return billRejected;
    }

    public void setBillRejected(String billRejected) {
        this.billRejected = billRejected;
    }

    public String getBillForwardTo() {
        return billForwardTo;
    }

    public void setBillForwardTo(String billForwardTo) {
        this.billForwardTo = billForwardTo;
    }

    public String getRejectedBy() {
        return rejectedBy;
    }

    public void setRejectedBy(String rejectedBy) {
        this.rejectedBy = rejectedBy;
    }

    public String getAewwRemark() {
        return aewwRemark;
    }

    public void setAewwRemark(String aewwRemark) {
        this.aewwRemark = aewwRemark;
    }

    public long getRejId() {
        return rejId;
    }

    public void setRejId(long rejId) {
        this.rejId = rejId;
    }

}
