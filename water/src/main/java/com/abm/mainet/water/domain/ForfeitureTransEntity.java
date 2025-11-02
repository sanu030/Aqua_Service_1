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
@Table(name = "TB_WT_IDN_FORFEITURE_TRANS")
public class ForfeitureTransEntity implements Serializable {   
    
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "F_IDN_ID", nullable = false)
    private Long fTransIdn;
    
    @Column(name = "IDN_NO")
    private String idnNo;
    
    @Column(name = "IDN_OWNR_NAME")
    private String ownerName;
    
    @Column(name = "TOTAL_AMT_ADJUST")
    private BigDecimal totalAdjAmnt;
    
    @Column(name = "ORGID") 
    private Long orgId;
    
    @Column(name = "CLOSE") 
    private String isClosed;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SACTIONDATE")
    private Date sanctionDate;
    
    @Column(name = "SANCTION_NO")
    private String sanctionNo;    

    @Column(name = "REASION_FOR_FORFEITURE")
    private String reasonOfForfeiture;

    @Column(name = "IS_DELETED")
    private String isDeleted;

    @Column(name = "ISAPPROVED")
    private String isApproved;

    @Column(name = "FIRST_REMARK_AEWW")
    private String firstRemark;

    @Column(name = "SECOND_REMARK_AEWW")
    private String secondRemark;

    @Column(name = "REMARK_AO")
    private String aoRemark;

    @Column(name = "CREATEDBY", nullable = false)
    private Long createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDDATETIME", nullable = false)
    private Date createdDate;

    @Column(name = "LASTUPDATEDBY")
    private Long updatedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LASTUPDATEDDATETIME")
    private Date updatedDate;

    public Long getfTransIdn() {
        return fTransIdn;
    }

    public void setfTransIdn(Long fTransIdn) {
        this.fTransIdn = fTransIdn;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getTotalAdjAmnt() {
        return totalAdjAmnt;
    }

    public void setTotalAdjAmnt(BigDecimal totalAdjAmnt) {
        this.totalAdjAmnt = totalAdjAmnt;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public String getIsClosed() {
        return isClosed;
    }

    public void setIsClosed(String isClosed) {
        this.isClosed = isClosed;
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

    public String getReasonOfForfeiture() {
        return reasonOfForfeiture;
    }

    public void setReasonOfForfeiture(String reasonOfForfeiture) {
        this.reasonOfForfeiture = reasonOfForfeiture;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(String isApproved) {
        this.isApproved = isApproved;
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

    public String getAoRemark() {
        return aoRemark;
    }

    public void setAoRemark(String aoRemark) {
        this.aoRemark = aoRemark;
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

    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_IDN_FORFEITURE_TRANS", "F_IDN_ID" };
    }   
    
}
