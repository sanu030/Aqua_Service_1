package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * @author manish.chaurasiya
 *
 */
public class TbWtOldBillReceiptDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -2587181972866976794L;

    private Long receiptId;

    private String receiptCode;

    private Date receiptDate;

    private Double receiptAmount;

    private Long receiptPtId;

    private Long receiptCcnId;

    private String receiptRemarks;

    private Long receiptPayModeId;

    private Long updatedBy;

    private Date updatedDate;

    private Long createdBy;

    private Long createdAt;

    private Date createdDate;

    private String isdeleted;

    private String billNumber;

    private Double totalBillAmount;

    private Double rmDemand;
    
    private Long ccId;
    
    private String oldRcptno;

    private String recptCorrRemark;
    
    public Long getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(Long receiptId) {
        this.receiptId = receiptId;
    }

    public String getReceiptCode() {
        return receiptCode;
    }

    public void setReceiptCode(String receiptCode) {
        this.receiptCode = receiptCode;
    }

    public Date getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(Date receiptDate) {
        this.receiptDate = receiptDate;
    }

    public Double getReceiptAmount() {
        return receiptAmount;
    }

    public void setReceiptAmount(Double receiptAmount) {
        this.receiptAmount = receiptAmount;
    }

    public Long getReceiptPtId() {
        return receiptPtId;
    }

    public void setReceiptPtId(Long receiptPtId) {
        this.receiptPtId = receiptPtId;
    }

    public Long getReceiptCcnId() {
        return receiptCcnId;
    }

    public void setReceiptCcnId(Long receiptCcnId) {
        this.receiptCcnId = receiptCcnId;
    }

    public String getReceiptRemarks() {
        return receiptRemarks;
    }

    public void setReceiptRemarks(String receiptRemarks) {
        this.receiptRemarks = receiptRemarks;
    }

    public Long getReceiptPayModeId() {
        return receiptPayModeId;
    }

    public void setReceiptPayModeId(Long receiptPayModeId) {
        this.receiptPayModeId = receiptPayModeId;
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

    public String getIsdeleted() {
        return isdeleted;
    }

    public void setIsdeleted(String isdeleted) {
        this.isdeleted = isdeleted;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public Double getTotalBillAmount() {
        return totalBillAmount;
    }

    public void setTotalBillAmount(Double totalBillAmount) {
        this.totalBillAmount = totalBillAmount;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

	public Double getRmDemand() {
		return rmDemand;
	}

	public void setRmDemand(Double rmDemand) {
		this.rmDemand = rmDemand;
	}

	public Long getCcId() {
		return ccId;
	}

	public void setCcId(Long ccId) {
		this.ccId = ccId;
	}

	public String getOldRcptno() {
		return oldRcptno;
	}

	public void setOldRcptno(String oldRcptno) {
		this.oldRcptno = oldRcptno;
	}

	public String getRecptCorrRemark() {
		return recptCorrRemark;
	}

	public void setRecptCorrRemark(String recptCorrRemark) {
		this.recptCorrRemark = recptCorrRemark;
	}
	
	

}
