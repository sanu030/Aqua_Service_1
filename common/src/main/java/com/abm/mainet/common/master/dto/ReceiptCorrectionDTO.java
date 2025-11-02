package com.abm.mainet.common.master.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class ReceiptCorrectionDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -5260878910501461028L;
    private String receiptId;
    private String receiptNo;
    private Date receiptDate;
    private String referenceNo;
    private List<String> billNoList;
    private String errorStr;
    private Map<String, BigDecimal> modeDetMap;
    private Date createdDate;

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public Date getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(Date receiptDate) {
        this.receiptDate = receiptDate;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public Map<String, BigDecimal> getModeDetMap() {
        return modeDetMap;
    }

    public void setModeDetMap(Map<String, BigDecimal> modeDetMap) {
        this.modeDetMap = modeDetMap;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(String receiptId) {
        this.receiptId = receiptId;
    }

    public List<String> getBillNoList() {
        return billNoList;
    }

    public void setBillNoList(List<String> billNoList) {
        this.billNoList = billNoList;
    }

    public String getErrorStr() {
        return errorStr;
    }

    public void setErrorStr(String errorStr) {
        this.errorStr = errorStr;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

}
