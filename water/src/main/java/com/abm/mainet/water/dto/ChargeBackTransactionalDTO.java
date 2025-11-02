package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class ChargeBackTransactionalDTO implements Serializable  {

	
	private static final long serialVersionUID = 7748680201361585879L;
	private Date transactionDate;
    private String transactionNo;
    
    private String referenceNo;
    private Long locId;
    private String locName;
    private Date chargeBackDate;
    private String reasonOfCancellation;
    private String isChargeBack;
    private String wardOnline;
    private String pgSource;
    
    
    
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

	public Date getChargeBackDate() {
		return chargeBackDate;
	}

	public void setChargeBackDate(Date chargeBackDate) {
		this.chargeBackDate = chargeBackDate;
	}

	public String getWardOnline() {
		return wardOnline;
	}

	public void setWardOnline(String wardOnline) {
		this.wardOnline = wardOnline;
	}

	public String getPgSource() {
		return pgSource;
	}

	public void setPgSource(String pgSource) {
		this.pgSource = pgSource;
	}

	
    
   
    
    
    
}
