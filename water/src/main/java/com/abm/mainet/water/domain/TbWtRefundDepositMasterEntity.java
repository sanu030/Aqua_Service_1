package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "TB_WT_REFUND_DEPOSITE_MST")
public class TbWtRefundDepositMasterEntity implements Serializable {

    private static final long serialVersionUID = 5811325411204419067L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "REF_DEP_ID")
    private Long rDepositMstId;

    @Column(name = "REF_DEP_CCN_ID")
    private Long csId;

    @Column(name = "REF_DEP_OUTSTANDING")
    private BigDecimal outStandingAmnt;
    
    @Column(name = "REF_DEP_TAX_AMT")
    private BigDecimal taxAmnt;

    @Column(name = "REF_DEP_NOOFBILL")
    private Long noOfBills;

    @Column(name = "ISDELETED", length = 1, nullable = true)
    private String isDeleted;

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

    @Column(name = "REF_DEP_SR_ID")
    private Long raId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DEP_SANCTION_DATE")
    private Date sanctionDate;

    @Column(name = "DEP_SANCTION_NO")
    private String sanctionNo;

    @Column(name = "REF_DEP_REMARK")
    private String firstRemark;

    @Column(name = "REF_DEP_BANK_NAME")
    private String bankName;

    @Column(name = "REF_DEP_BRANCH_NAME")
    private String branchName;

    @Column(name = "REF_DEP_MICR_CODE")
    private Long micrCode;

    @Column(name = "REF_DEP_IFSC_CODE")
    private String ifscCode;

    @Column(name = "REF_DEP_ACCOUNT_CODE")
    private Long depAccCode;

    @Column(name = "REF_DEP_ACC_NUMBER")
    private Long accountNo;

    @Column(name = "REF_DEP_REASON")
    private String reasonOfRefund;

    @Column(name = "REF_DEP_APPROVED", length = 1, nullable = true)
    private String isApproved;

    @Column(name = "REF_DEP_SB_ID")
    private Long rdSbId;

    @Column(name = "REF_DEP_RECEIPT_ID")
    private Long receiptId;

    @Column(name = "REF_DEP_REGPAGE_NO")
    private String regPageNo;

    @Column(name = "REF_DEP_BTYPE")
    private Long billType;

    @Column(name = "REF_DEP_SECOND_REMARK")
    private String secondRemark;

    @Column(name = "REF_DEP_SECOND_REMARK_REFUND")
    private String aoRemark;

    public Long getrDepositMstId() {
        return rDepositMstId;
    }

    public void setrDepositMstId(Long rDepositMstId) {
        this.rDepositMstId = rDepositMstId;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public BigDecimal getOutStandingAmnt() {
        return outStandingAmnt;
    }

    public void setOutStandingAmnt(BigDecimal outStandingAmnt) {
        this.outStandingAmnt = outStandingAmnt;
    }

    public Long getNoOfBills() {
        return noOfBills;
    }

    public void setNoOfBills(Long noOfBills) {
        this.noOfBills = noOfBills;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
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

    public Long getRaId() {
        return raId;
    }

    public void setRaId(Long raId) {
        this.raId = raId;
    }

    public Date getSanctionDate() {
        return sanctionDate;
    }

    public void setSanctionDate(Date sanctionDate) {
        this.sanctionDate = sanctionDate;
    }

    public String getSanctionNo() {
        return sanctionNo;
    }

    public void setSanctionNo(String sanctionNo) {
        this.sanctionNo = sanctionNo;
    }

    public String getFirstRemark() {
        return firstRemark;
    }

    public void setFirstRemark(String firstRemark) {
        this.firstRemark = firstRemark;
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

    public Long getDepAccCode() {
        return depAccCode;
    }

    public void setDepAccCode(Long depAccCode) {
        this.depAccCode = depAccCode;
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

    public String getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(String isApproved) {
        this.isApproved = isApproved;
    }

    public Long getRdSbId() {
        return rdSbId;
    }

    public void setRdSbId(Long rdSbId) {
        this.rdSbId = rdSbId;
    }

    public Long getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(Long receiptId) {
        this.receiptId = receiptId;
    }

    public String getRegPageNo() {
        return regPageNo;
    }

    public void setRegPageNo(String regPageNo) {
        this.regPageNo = regPageNo;
    }

    public Long getBillType() {
        return billType;
    }

    public void setBillType(Long billType) {
        this.billType = billType;
    }

    public String getSecondRemark() {
        return secondRemark;
    }

    public void setSecondRemark(String secondRemark) {
        this.secondRemark = secondRemark;
    }

    public String getAoRemark() {
        return aoRemark;
    }

    public void setAoRemark(String aoRemark) {
        this.aoRemark = aoRemark;
    }

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_REFUND_DEPOSITE_MST", "REF_DEP_ID" };
    }

    public BigDecimal getTaxAmnt() {
        return taxAmnt;
    }

    public void setTaxAmnt(BigDecimal taxAmnt) {
        this.taxAmnt = taxAmnt;
    }

}
