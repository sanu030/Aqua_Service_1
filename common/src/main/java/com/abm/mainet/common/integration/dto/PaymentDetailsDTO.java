package com.abm.mainet.common.integration.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PaymentDetailsDTO {
	private String billIdentifier;
	private String plTransactionId;
	private String applNo;
	private String paymentMode;
   private String transactionTime;
   private String transactionAmount;
   private String payeeMobileNo;
   private Object cashModeInfo;
   private Object cardModeInfo;
   private Object qrBasedModeInfo;
   /*private Object chequeModeInfo;   
   private Object voucherModeInfo;
   */
   private Object walletModeInfo;
   private Object additionalInfoMap;

/*   private String responseCode = "";
	private String responseMessage = "";
	private String errorCode = "";
	private String errorDesc = "";*/
   private String billINumber;
   private String billPeriod;
   private String payeeName;
	private String payeeEmail;
	
	
	

   public String getApplNo() {
		return applNo;
	}
	public void setApplNo(String applNo) {
		this.applNo = applNo;
	}
public String getBillIdentifier() {
	return billIdentifier;
}
public void setBillIdentifier(String billIdentifier) {
	this.billIdentifier = billIdentifier;
}
public String getPlTransactionId() {
	return plTransactionId;
}
public void setPlTransactionId(String plTransactionId) {
	this.plTransactionId = plTransactionId;
}
public String getPaymentMode() {
	return paymentMode;
}
public void setPaymentMode(String paymentMode) {
	this.paymentMode = paymentMode;
}
public String getTransactionTime() {
	return transactionTime;
}
public void setTransactionTime(String transactionTime) {
	this.transactionTime = transactionTime;
}
public String getTransactionAmount() {
	return transactionAmount;
}
public void setTransactionAmount(String transactionAmount) {
	this.transactionAmount = transactionAmount;
}
public String getBillINumber() {
	return billINumber;
}
public void setBillINumber(String billINumber) {
	this.billINumber = billINumber;
}
public String getBillPeriod() {
	return billPeriod;
}
public void setBillPeriod(String billPeriod) {
	this.billPeriod = billPeriod;
}
public Object getCashModeInfo() {
	return cashModeInfo;
}
public void setCashModeInfo(Object cashModeInfo) {
	this.cashModeInfo = cashModeInfo;
}

public Object getAdditionalInfoMap() {
	return additionalInfoMap;
}
public void setAdditionalInfoMap(Object additionalInfoMap) {
	this.additionalInfoMap = additionalInfoMap;
}
public String getPayeeMobileNo() {
	return payeeMobileNo;
}
public void setPayeeMobileNo(String payeeMobileNo) {
	this.payeeMobileNo = payeeMobileNo;
}
public String getPayeeName() {
	return payeeName;
}
public void setPayeeName(String payeeName) {
	this.payeeName = payeeName;
}
public String getPayeeEmail() {
	return payeeEmail;
}
public void setPayeeEmail(String payeeEmail) {
	this.payeeEmail = payeeEmail;
}
public Object getCardModeInfo() {
    return cardModeInfo;
}
public void setCardModeInfo(Object cardModeInfo) {
    this.cardModeInfo = cardModeInfo;
}
public Object getQrBasedModeInfo() {
    return qrBasedModeInfo;
}
public void setQrBasedModeInfo(Object qrBasedModeInfo) {
    this.qrBasedModeInfo = qrBasedModeInfo;
}
public Object getWalletModeInfo() {
    return walletModeInfo;
}
public void setWalletModeInfo(Object walletModeInfo) {
    this.walletModeInfo = walletModeInfo;
}
   
   
   

}
