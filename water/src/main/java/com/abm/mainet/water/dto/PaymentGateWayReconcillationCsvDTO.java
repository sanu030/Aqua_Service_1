package com.abm.mainet.water.dto;

import java.io.Serializable;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class PaymentGateWayReconcillationCsvDTO implements Serializable {

	private static final long serialVersionUID = 6531836766901407824L;

	private Long srNo;

	@NotNull
	@NotEmpty
	private String bank;

	@NotNull
	@NotEmpty
	private String transactionDateTime;

	@NotNull
	@NotEmpty
	private String prnNo;

	@NotNull
	@NotEmpty
	private String bankRefNo;

	@NotNull
	private Double transactionAmnt;

	@NotNull
	@NotEmpty
	private String status;

	private String description;

	private String paymentGatewayFileName;

	private String errorMessage;

	public Long getSrNo() {
		return srNo;
	}

	public void setSrNo(Long srNo) {
		this.srNo = srNo;
	}

	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}

	public String getTransactionDateTime() {
		return transactionDateTime;
	}

	public void setTransactionDateTime(String transactionDateTime) {
		this.transactionDateTime = transactionDateTime;
	}

	public String getBankRefNo() {
		return bankRefNo;
	}

	public void setBankRefNo(String bankRefNo) {
		this.bankRefNo = bankRefNo;
	}

	public Double getTransactionAmnt() {
		return transactionAmnt;
	}

	public void setTransactionAmnt(Double transactionAmnt) {
		this.transactionAmnt = transactionAmnt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPaymentGatewayFileName() {
		return paymentGatewayFileName;
	}

	public void setPaymentGatewayFileName(String paymentGatewayFileName) {
		this.paymentGatewayFileName = paymentGatewayFileName;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getPrnNo() {
		return prnNo;
	}

	public void setPrnNo(String prnNo) {
		this.prnNo = prnNo;
	}

}
