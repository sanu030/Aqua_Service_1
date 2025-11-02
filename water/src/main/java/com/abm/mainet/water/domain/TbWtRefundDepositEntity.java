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
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_REFUND_DEPOSIT")
public class TbWtRefundDepositEntity implements Serializable {

    private static final long serialVersionUID = 7376622641119327614L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ABM_RD_SR_ID")
    private Long raId;

    @Column(name = "ABM_RD_CCN_ID")
    private Long csId;

    @Column(name = "ISDELETED", length = 1, nullable = true)
    private String isDeleted;

    @Column(name = "ISADJUSTMENT", length = 1, nullable = true)
    private String isAdjustment;

    @Column(name = "ISREFUND", length = 1, nullable = true)
    private String isRefund;

    @Column(name = "ISAPPROVED", length = 1, nullable = true)
    private String isApproved;

    @Column(name = "ABM_RD_ADJ_REJ_REMARK")
    private String abmRdAdjRejRemark;

    @Column(name = "ABM_RD_REF_REJ_REMARK")
    private String abmRdRedRejRemark;

    @Column(name = "ABM_RD_CSVNAME")
    private String abmRdCsvName;

    @Column(name = "ABM_RD_DOCNO")
    private String abmRdDocNo;

    @Column(name = "REMARK_BY_AO")
    private String aoRemark;

    @Column(name = "FIRST_REMARK_BY_AEWW")
    private String firstRemark;

    @Column(name = "SECOND_REMARK_BY_AEWW")
    private String secondRemark;

    @Column(name = "BANK_NAME")
    private String bankName;

    @Column(name = "BANK_BRANCH_NAME")
    private String branchName;

    @Column(name = "BANK_MICR_CODE")
    private Long micrCode;

    @Column(name = "BANK_IFSC_CODE")
    private String ifscCode;

    @Column(name = "BANK_ACC_TYPE")
    private Long bankType;

    @Column(name = "BANK_ACCOUNT_NO")
    private Long accountNo;

    @Column(name = "REASON_OF_REFUND")
    private String reasonOfRefund;

    @Column(name = "CREATEDAT")
    private Long createdAt;

    @Column(name = "CREATEDBY")
    private Long createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDDATETIME")
    private Date createdDate;

    @Column(name = "LASTUPDATEDAT")
    private Long updatedAt;

    @Column(name = "LASTUPDATEDBY")
    private Long updatedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LASTUPDATEDDATETIME")
    private Date updatedDate;
    
    @Column(name = "IS_MOVE_TO_MCGM")
    private String moveToMcgmFlag;
    
    @Column(name = "ADJUSTMENT_ONLY")
    private String adjustmentOnly;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_REFUND_DEPOSIT", "ABM_RD_SR_ID" };
    }
    /* GETTER AND SETTER START */

    public Long getRaId() {
        return raId;
    }

    public void setRaId(Long raId) {
        this.raId = raId;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIsAdjustment() {
        return isAdjustment;
    }

    public void setIsAdjustment(String isAdjustment) {
        this.isAdjustment = isAdjustment;
    }

    public String getIsRefund() {
        return isRefund;
    }

    public void setIsRefund(String isRefund) {
        this.isRefund = isRefund;
    }

    public String getAbmRdAdjRejRemark() {
        return abmRdAdjRejRemark;
    }

    public void setAbmRdAdjRejRemark(String abmRdAdjRejRemark) {
        this.abmRdAdjRejRemark = abmRdAdjRejRemark;
    }

    public String getAbmRdRedRejRemark() {
        return abmRdRedRejRemark;
    }

    public void setAbmRdRedRejRemark(String abmRdRedRejRemark) {
        this.abmRdRedRejRemark = abmRdRedRejRemark;
    }

    public String getAbmRdCsvName() {
        return abmRdCsvName;
    }

    public void setAbmRdCsvName(String abmRdCsvName) {
        this.abmRdCsvName = abmRdCsvName;
    }

    public String getAbmRdDocNo() {
        return abmRdDocNo;
    }

    public void setAbmRdDocNo(String abmRdDocNo) {
        this.abmRdDocNo = abmRdDocNo;
    }

    public String getAoRemark() {
        return aoRemark;
    }

    public void setAoRemark(String aoRemark) {
        this.aoRemark = aoRemark;
    }

    public String getFirstRemark() {
        return firstRemark;
    }

    public void setFirstRemark(String firstRemark) {
        this.firstRemark = firstRemark;
    }

    public String getSecondRemark() {
        return secondRemark;
    }

    public void setSecondRemark(String secondRemark) {
        this.secondRemark = secondRemark;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Long getMicrCode() {
        return micrCode;
    }

    public void setMicrCode(Long micrCode) {
        this.micrCode = micrCode;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public Long getBankType() {
        return bankType;
    }

    public void setBankType(Long bankType) {
        this.bankType = bankType;
    }

    public Long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
    }

    public String getReasonOfRefund() {
        return reasonOfRefund;
    }

    public void setReasonOfRefund(String reasonOfRefund) {
        this.reasonOfRefund = reasonOfRefund;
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

    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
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

    public String getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(String isApproved) {
        this.isApproved = isApproved;
    }

	public String getMoveToMcgmFlag() {
		return moveToMcgmFlag;
	}

	public void setMoveToMcgmFlag(String moveToMcgmFlag) {
		this.moveToMcgmFlag = moveToMcgmFlag;
	}

    public String getAdjustmentOnly() {
        return adjustmentOnly;
    }

    public void setAdjustmentOnly(String adjustmentOnly) {
        this.adjustmentOnly = adjustmentOnly;
    }

    
    /* END */

}
