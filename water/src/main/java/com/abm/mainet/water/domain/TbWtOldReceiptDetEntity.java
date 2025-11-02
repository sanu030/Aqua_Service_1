package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_OLD_RECEIPT_DET")

public class TbWtOldReceiptDetEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -6025725835625879106L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "RC_DET_ID", nullable = false)
    private Long rcptId;

    @Column(name = "OLD_BILL_ID")
    private Long oldBillId;

    @Column(name = "PAID_AMOUNT")
    private BigDecimal paidAmount;

    
    @Column(name = "RM_DEMAND")
    private Double rmDemand;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "OLD_RCPT_ID", nullable = false, referencedColumnName = "RECEIPT_ID")
    private TbWtOldBillReceiptEntity oldRcptId;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "CREATED_DATE", columnDefinition = "datetime")
    private Date createdDate;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", columnDefinition = "datetime")
    private Date updatedDate;
    
    @Column(name = "ADDITIONAL")
    private BigDecimal paidAddCharge;

    @Column(name = "RENT")
    private BigDecimal paidMrentCharge;

    @Column(name = "SEWERAGE")
    private BigDecimal paidSewCharge;

    @Column(name = "WATER")
    private BigDecimal paidWaterCharge;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_OLD_RECEIPT_DET", "RC_DET_ID" };
    }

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

    public TbWtOldBillReceiptEntity getOldRcptId() {
        return oldRcptId;
    }

    public void setOldRcptId(TbWtOldBillReceiptEntity oldRcptId) {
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

}
