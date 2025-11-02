package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class TbWtOldReceiptDetDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 7131092207883594481L;

    private Long rcptId;

    private Long oldBillId;

    private BigDecimal paidAmount;

    private Long oldRcptId;

    private Long createdBy;

    private Long orgId;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private Double rmDemand;

    private String billNo;
    
    private BigDecimal paidAddCharge;

    private BigDecimal paidMrentCharge;

    private BigDecimal paidSewCharge;

    private BigDecimal paidWaterCharge;
    
    private BigDecimal addCharge;

    private BigDecimal mrentCharge;

    private BigDecimal sewCharge;

    private BigDecimal waterCharge;
    
    

    public Long getRcptId() {
        return rcptId;
    }

    public void setRcptId(Long rcptId) {
        this.rcptId = rcptId;
    }

    public Long getOldBillId() {
        return oldBillId;
    }

    public void setOldBillId(Long oldBillId) {
        this.oldBillId = oldBillId;
    }

    public BigDecimal getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(BigDecimal paidAmount) {
        this.paidAmount = paidAmount;
    }

    public Long getOldRcptId() {
        return oldRcptId;
    }

    public void setOldRcptId(Long oldRcptId) {
        this.oldRcptId = oldRcptId;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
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

	public Double getRmDemand() {
		return rmDemand;
	}

	public void setRmDemand(Double rmDemand) {
		this.rmDemand = rmDemand;
	}

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public BigDecimal getPaidAddCharge() {
        return paidAddCharge;
    }

    public BigDecimal getPaidMrentCharge() {
        return paidMrentCharge;
    }

    public BigDecimal getPaidSewCharge() {
        return paidSewCharge;
    }

    public BigDecimal getPaidWaterCharge() {
        return paidWaterCharge;
    }

    public BigDecimal getAddCharge() {
        return addCharge;
    }

    public BigDecimal getMrentCharge() {
        return mrentCharge;
    }

    public BigDecimal getSewCharge() {
        return sewCharge;
    }

    public BigDecimal getWaterCharge() {
        return waterCharge;
    }

    public void setPaidAddCharge(BigDecimal paidAddCharge) {
        this.paidAddCharge = paidAddCharge;
    }

    public void setPaidMrentCharge(BigDecimal paidMrentCharge) {
        this.paidMrentCharge = paidMrentCharge;
    }

    public void setPaidSewCharge(BigDecimal paidSewCharge) {
        this.paidSewCharge = paidSewCharge;
    }

    public void setPaidWaterCharge(BigDecimal paidWaterCharge) {
        this.paidWaterCharge = paidWaterCharge;
    }

    public void setAddCharge(BigDecimal addCharge) {
        this.addCharge = addCharge;
    }

    public void setMrentCharge(BigDecimal mrentCharge) {
        this.mrentCharge = mrentCharge;
    }

    public void setSewCharge(BigDecimal sewCharge) {
        this.sewCharge = sewCharge;
    }

    public void setWaterCharge(BigDecimal waterCharge) {
        this.waterCharge = waterCharge;
    }

}
