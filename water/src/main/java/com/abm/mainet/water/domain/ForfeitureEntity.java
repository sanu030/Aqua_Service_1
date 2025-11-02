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
@Table(name = "TB_WT_IDN_FORFEITURE")
public class ForfeitureEntity implements Serializable {

    
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "IDN_F_ID", nullable = false)
    private Long fIdn;

    @Column(name = "IDN_NO")
    private String idnNo;

    @Column(name = "IDN_OWNR_NAME")
    private String ownerName;

    @Column(name = "AMT_DEPST_OTR_TEM")
    private BigDecimal tax1Amount;

    @Column(name = "AMT_DEPST_A_FAILURE")
    private BigDecimal tax2Amount;
    
    @Column(name = "AMT_TEMP_DEPST_PLUG")
    private BigDecimal tax3Amount;

    @Column(name = "REASION_F_FORFEITURE")
    private String reasonOfForfeiture;

    @Column(name = "IS_DELETED")
    private String isDeleted;

    @Column(name = "IS_APPROVED")
    private String isApproved;

    @Column(name = "FIRST_REMARK_AEWW")
    private String firstRemark;

    @Column(name = "SECOND_REMARK_AEWW")
    private String secondRemark;

    @Column(name = "REMARK_AO")
    private String aoRemark;
    
    @Column(name = "ORGID") 
    private Long orgId;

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
    
    @Column(name = "BM_ID")
    private String bmId;

    public Long getfIdn() {
        return fIdn;
    }

    public void setfIdn(Long fIdn) {
        this.fIdn = fIdn;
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

    public BigDecimal getTax1Amount() {
        return tax1Amount;
    }

    public void setTax1Amount(BigDecimal tax1Amount) {
        this.tax1Amount = tax1Amount;
    }

    public BigDecimal getTax2Amount() {
        return tax2Amount;
    }

    public void setTax2Amount(BigDecimal tax2Amount) {
        this.tax2Amount = tax2Amount;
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
    
    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_IDN_FORFEITURE", "IDN_F_ID" };
    }

	public BigDecimal getTax3Amount() {
		return tax3Amount;
	}

	public void setTax3Amount(BigDecimal tax3Amount) {
		this.tax3Amount = tax3Amount;
	}

	public String getBmId() {
		return bmId;
	}

	public void setBmId(String bmId) {
		this.bmId = bmId;
	}


}
