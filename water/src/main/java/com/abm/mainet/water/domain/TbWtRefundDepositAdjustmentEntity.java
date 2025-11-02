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
@Table(name = "TB_WT_REFUND_DEPOSIT_ADJUSTMENT")
public class TbWtRefundDepositAdjustmentEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ABM_ADJUSTMENT_ID")
    private Long rAdjustmentId;

    @Column(name = "ABM_ADJUSTMENT_CCN_ID")
    private Long csId;
    
    @Column(name = "ABM_ADJUSTMENT_BILL_ID")
    private Long billId;
    
    @Column(name = "ABM_ADJUSTMENT_ADDL_CHRG")
    private BigDecimal addChargeAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_RENT_CHRG")
    private BigDecimal menterRentAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_WATER_CHRG")
    private BigDecimal waterChargeAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_SEWRAGE_CHRG")
    private BigDecimal sewChargeAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_SURCHRG")
    private BigDecimal surChargeAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_TOTAL")
    private BigDecimal totalAdjustmntAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_SEC_DEP_AMT")
    private BigDecimal secDepAdjustmntAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_TEMP_DEP_AMT")
    private BigDecimal tempDepAdjustmntAmnt;
    
    @Column(name = "ABM_ADJUSTMENT_EXCESS_AMT")
    private BigDecimal advanceAdjustmntAmnt;  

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

    @Column(name = "ABM_ADJUSTMENT_RD_SR_ID")
    private Long raId;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ABM_SANCTION_DATE")
    private Date sanctionDate;
    
    @Column(name = "ABM_SANCTION_NO")
    private String sanctionNo;
    
    @Column(name = "ABM_SANCTION_AUTHORITY")
    private String sanctionAuthority;

    @Column(name = "ABM_ADJUSTMENT_REMARK_AO")
    private String aoRemark;

    public Long getrAdjustmentId() {
        return rAdjustmentId;
    }

    public void setrAdjustmentId(Long rAdjustmentId) {
        this.rAdjustmentId = rAdjustmentId;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public BigDecimal getAddChargeAmnt() {
        return addChargeAmnt;
    }

    public void setAddChargeAmnt(BigDecimal addChargeAmnt) {
        this.addChargeAmnt = addChargeAmnt;
    }

    public BigDecimal getMenterRentAmnt() {
        return menterRentAmnt;
    }

    public void setMenterRentAmnt(BigDecimal menterRentAmnt) {
        this.menterRentAmnt = menterRentAmnt;
    }

    public BigDecimal getWaterChargeAmnt() {
        return waterChargeAmnt;
    }

    public void setWaterChargeAmnt(BigDecimal waterChargeAmnt) {
        this.waterChargeAmnt = waterChargeAmnt;
    }

    public BigDecimal getSewChargeAmnt() {
        return sewChargeAmnt;
    }

    public void setSewChargeAmnt(BigDecimal sewChargeAmnt) {
        this.sewChargeAmnt = sewChargeAmnt;
    }

    public BigDecimal getTotalAdjustmntAmnt() {
        return totalAdjustmntAmnt;
    }

    public void setTotalAdjustmntAmnt(BigDecimal totalAdjustmntAmnt) {
        this.totalAdjustmntAmnt = totalAdjustmntAmnt;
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

    public String getSanctionAuthority() {
        return sanctionAuthority;
    }

    public void setSanctionAuthority(String sanctionAuthority) {
        this.sanctionAuthority = sanctionAuthority;
    }

    public String getAoRemark() {
        return aoRemark;
    }

    public void setAoRemark(String aoRemark) {
        this.aoRemark = aoRemark;
    }

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_REFUND_DEPOSIT_ADJUSTMENT", "ABM_ADJUSTMENT_ID" };
    }

    public BigDecimal getSecDepAdjustmntAmnt() {
        return secDepAdjustmntAmnt;
    }

    public BigDecimal getTempDepAdjustmntAmnt() {
        return tempDepAdjustmntAmnt;
    }

    public BigDecimal getAdvanceAdjustmntAmnt() {
        return advanceAdjustmntAmnt;
    }

    public void setSecDepAdjustmntAmnt(BigDecimal secDepAdjustmntAmnt) {
        this.secDepAdjustmntAmnt = secDepAdjustmntAmnt;
    }

    public void setTempDepAdjustmntAmnt(BigDecimal tempDepAdjustmntAmnt) {
        this.tempDepAdjustmntAmnt = tempDepAdjustmntAmnt;
    }

    public void setAdvanceAdjustmntAmnt(BigDecimal advanceAdjustmntAmnt) {
        this.advanceAdjustmntAmnt = advanceAdjustmntAmnt;
    }

    public BigDecimal getSurChargeAmnt() {
        return surChargeAmnt;
    }

    public void setSurChargeAmnt(BigDecimal surChargeAmnt) {
        this.surChargeAmnt = surChargeAmnt;
    }


}
