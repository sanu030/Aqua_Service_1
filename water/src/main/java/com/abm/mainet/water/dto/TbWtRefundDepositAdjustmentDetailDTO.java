package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class TbWtRefundDepositAdjustmentDetailDTO implements Serializable {

    private static final long serialVersionUID = 4293124239244310911L;

    private Long rAdjustmentId;
    private Long csId;
    private Long billId;
    private Long raId;
    private BigDecimal addChargeAmnt = null;
    private BigDecimal menterRentAmnt = null;
    private BigDecimal waterChargeAmnt = null;
    private BigDecimal sewChargeAmnt = null;
    private BigDecimal surChargeAmnt = null;
    private BigDecimal totalAdjustmntAmnt = null;
    private BigDecimal secDepAdjustmntAmnt = null;
    private BigDecimal tempDepAdjustmntAmnt = null;
    private BigDecimal advanceAdjustmntAmnt = null;    
    private BigDecimal totalAdjustmntBalAmnt = null;
    private Date sanctionDate;
    private String sanctionNo;
    private String sanctionAuthority;
    private String aoRemark;
    private String isDeleted;
    private Long createdAt;
    private Long createdBy;
    private Date createdDate;
    private Long updatedAt;
    private Long updatedBy;
    private Date updatedDate;
   

    public TbWtRefundDepositAdjustmentDetailDTO() {
        super();
        this.addChargeAmnt = new BigDecimal("0");
        this.menterRentAmnt = new BigDecimal("0");
        this.waterChargeAmnt = new BigDecimal("0");
        this.sewChargeAmnt = new BigDecimal("0");
        this.surChargeAmnt = new BigDecimal("0");
        this.totalAdjustmntAmnt = new BigDecimal("0");
        this.secDepAdjustmntAmnt = new BigDecimal("0");
        this.tempDepAdjustmntAmnt = new BigDecimal("0");
        this.advanceAdjustmntAmnt = new BigDecimal("0");    
        this.totalAdjustmntBalAmnt = new BigDecimal("0");
    }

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

    public BigDecimal getTotalAdjustmntBalAmnt() {
        return totalAdjustmntBalAmnt;
    }

    public void setTotalAdjustmntBalAmnt(BigDecimal totalAdjustmntBalAmnt) {
        this.totalAdjustmntBalAmnt = totalAdjustmntBalAmnt;
    }

    public BigDecimal getSurChargeAmnt() {
        return surChargeAmnt;
    }

    public void setSurChargeAmnt(BigDecimal surChargeAmnt) {
        this.surChargeAmnt = surChargeAmnt;
    }

}
