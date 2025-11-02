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
@Table(name = "TB_WT_ADCR_RECEIPT")
public class AutoDCRReceiptEntity implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ADCR_RECEIPT_ID", nullable = false)
    private Long adcrReceiptId;
    
    @Column(name = "MODE")
    private String mode;
    
    @Column(name = "RECEIPT_AMOUNT")
    private double totalAmount;
    
    @Column(name = "ESC_AMOUNT")    
    private double escAmount;
    
    @Column(name = "EWC_AMOUNT")
    private double ewcAmount;
    
    @Column(name = "AUTODCR_UID")
    private String uid; // autodcr Id
    
    @Column(name = "STATUS")
    private String status;

    @Column(name = "FAILURE_REASON")
    private String failureReason;
    
    @Column(name = "RECEIPT_NO")
    private String receiptNo;
    
    @Column(name = "RECEIPT_DATE", nullable = false)
    private Date receiptDate;
    
    @Column(name = "REF_NO")
    private String refNumber;
    
    @Column(name = "CHALLAN_NO")
    private String challanNumber;
    
    @Column(name = "PAYMENT_MODE")
    private String paymentMode;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE", nullable = false)
    private Date createdDate;
    
    @Column(name = "LG_IP_MAC")
    private String lpIpMac;
    
    @Column(name = "CREATED_BY")
    private Long createdBy;

    public Long getAdcrReceiptId() {
        return adcrReceiptId;
    }

    public String getMode() {
        return mode;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getEscAmount() {
        return escAmount;
    }

    public double getEwcAmount() {
        return ewcAmount;
    }

    public String getUid() {
        return uid;
    }

    public String getStatus() {
        return status;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public Date getReceiptDate() {
        return receiptDate;
    }

    public String getRefNumber() {
        return refNumber;
    }

    public String getChallanNumber() {
        return challanNumber;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public String getLpIpMac() {
        return lpIpMac;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setAdcrReceiptId(Long adcrReceiptId) {
        this.adcrReceiptId = adcrReceiptId;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setEscAmount(double escAmount) {
        this.escAmount = escAmount;
    }

    public void setEwcAmount(double ewcAmount) {
        this.ewcAmount = ewcAmount;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public void setReceiptDate(Date receiptDate) {
        this.receiptDate = receiptDate;
    }

    public void setRefNumber(String refNumber) {
        this.refNumber = refNumber;
    }

    public void setChallanNumber(String challanNumber) {
        this.challanNumber = challanNumber;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setLpIpMac(String lpIpMac) {
        this.lpIpMac = lpIpMac;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
    
    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_ADCR_RECEIPT", "ADCR_RECEIPT_ID" };
    }

    @Override
    public String toString() {
        return "AutoDCRReceiptEntity [adcrReceiptId=" + adcrReceiptId + ", mode=" + mode + ", totalAmount=" + totalAmount
                + ", escAmount=" + escAmount + ", ewcAmount=" + ewcAmount + ", uid=" + uid + ", status=" + status
                + ", failureReason=" + failureReason + ", receiptNo=" + receiptNo + ", receiptDate=" + receiptDate
                + ", refNumber=" + refNumber + ", challanNumber=" + challanNumber + ", paymentMode=" + paymentMode
                + ", createdDate=" + createdDate + ", lpIpMac=" + lpIpMac + ", createdBy=" + createdBy + "]";
    }
    

}
