package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;

public class TbWtAdcrPaymentRequestDto implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private String mode;
    private double totalAmount;
    private double escAmount;
    private double ewcAmount;
    private String uid; // autodcr Id 
    private String status;
    private String failureReason;    
    private String receiptNo;
    private Date receiptDate;
    private String refNumber;
    private String challanNumber;
    private String paymentMode;
    private List<DocumentDetailsVO> documentList = new ArrayList<>();
    
    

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
    public List<DocumentDetailsVO> getDocumentList() {
        return documentList;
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
    public void setDocumentList(List<DocumentDetailsVO> documentList) {
        this.documentList = documentList;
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
    
    

}
