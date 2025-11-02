package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_OLDBILL_RECEIPT")
@NamedQuery(name = "TbWtOldBillReceiptEntity.findAll", query = "SELECT t FROM TbWtOldBillReceiptEntity t")
public class TbWtOldBillReceiptEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -1829206983320382081L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "RECEIPT_ID")
    private Long receiptId;

    @Column(name = "RECEIPT_CODE")
    private String receiptCode;

    @Temporal(TemporalType.DATE)
    @Column(name = "RECEIPT_DATE")
    private Date receiptDate;

    @Column(name = "RECEIPT_AMOUNT")
    private Double receiptAmount;

    @Column(name = "RM_DEMAND")
    private Double rmDemand;

    @Column(name = "RECEIPT_PT_ID")
    private Long receiptPtId;

    @Column(name = "RECEIPT_CCN_ID")
    private Long receiptCcnId;

    @Column(name = "RECEIPT_REMARKS")
    private String receiptRemarks;

    @Column(name = "RECEIPT_PAYMENT_MODE_ID")
    private Long receiptPayModeId;

    @Column(name = "LASTUPDATEDBY")
    private Long updatedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LASTUPDATEDDATETIME")
    private Date updatedDate;

    @Column(name = "CREATEDBY")
    private Long createdBy;

    @Column(name = "CREATEDAT")
    private Long createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATEDDATETIME")
    private Date createdDate;

    @Column(name = "ISDELETED")
    private String isdeleted;
    
    @Column(name = "CC_ID")
    private Long ccId;;
    
    @Column(name = "OLD_RECEIPT_NO")
    private String oldRcptno;
    
    @Column(name = "RECEIPT_CORR_REMARK")
    private String recptCorrRemark;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_OLDBILL_RECEIPT", "RECEIPT_ID" };

    }

    @OneToMany(mappedBy = "receiptId", targetEntity = TbWtOldBillReceiptModeEntity.class, fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<TbWtOldBillReceiptModeEntity> receiptModeDetail;

    @OneToMany(mappedBy = "oldRcptId", targetEntity = TbWtOldReceiptDetEntity.class, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<TbWtOldReceiptDetEntity> receiptDetailList;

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

    public List<TbWtOldBillReceiptModeEntity> getReceiptModeDetail() {
        return receiptModeDetail;
    }

    public void setReceiptModeDetail(List<TbWtOldBillReceiptModeEntity> receiptModeDetail) {
        this.receiptModeDetail = receiptModeDetail;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    public List<TbWtOldReceiptDetEntity> getReceiptDetailList() {
        return receiptDetailList;
    }

    public void setReceiptDetailList(List<TbWtOldReceiptDetEntity> receiptDetailList) {
        this.receiptDetailList = receiptDetailList;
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
