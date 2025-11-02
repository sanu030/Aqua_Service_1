package com.abm.mainet.common.master.dto;

import java.io.Serializable;
import java.util.Date;

public class TrasactionReversalDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 7748680201361585879L;

    private Date transactionDate;
    private String transactionNo;
    private String transactionType;
    private String referenceNo;
    private Long locId;
    private String locName;
    private String reasonOfCancellation;
    
    private String isChargeBack;
    
    public Date getTransactionDate() {
        return transactionDate;
    }
    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }
    public String getTransactionNo() {
        return transactionNo;
    }
    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }
    public String getTransactionType() {
        return transactionType;
    }
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
    public String getReferenceNo() {
        return referenceNo;
    }
    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }
    public Long getLocId() {
        return locId;
    }
    public void setLocId(Long locId) {
        this.locId = locId;
    }
    public String getLocName() {
        return locName;
    }
    public void setLocName(String locName) {
        this.locName = locName;
    }
    public String getReasonOfCancellation() {
        return reasonOfCancellation;
    }
    public void setReasonOfCancellation(String reasonOfCancellation) {
        this.reasonOfCancellation = reasonOfCancellation;
    }
	public String getIsChargeBack() {
		return isChargeBack;
	}
	public void setIsChargeBack(String isChargeBack) {
		this.isChargeBack = isChargeBack;
	}

   
}
