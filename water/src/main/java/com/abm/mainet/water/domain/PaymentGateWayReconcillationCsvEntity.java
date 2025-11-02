package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary
@Entity
@Table(name = "TB_WT_PGRCSV_DATA")
public class PaymentGateWayReconcillationCsvEntity implements Serializable {

	private static final long serialVersionUID = -2451439907236390029L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "ABM_PGRCSV_SR_NO", nullable = false)
	// comments : Primary key of this table,one up generation no.
	private Long abmPgrcsvSrNo;

	@Column(name = "ABM_PGRCSV_BANK")
	private String bank;

	@Column(name = "ABM_PGRCSV_DATETIME")
	private String abmPgrcsvDatetime;

	@Column(name = "ABM_PGRCSV_TRANSACTION_NO")
	private String prnNo;

	@Column(name = "ABM_PGRCSV_BANK_REF_NO")
	private String bankRefNo;

	@Column(name = "ABM_PGRCSV_TRANSACTION_AMNT")
	private double transactionAmnt;

	@Column(name = "ABM_PGRCSV_STATUS")
	private String status;

	@Column(name = "PAYMENT_GATEWAY_FILENAME")
	private String paymentGatewayFileName;

	@Column(name = "ABM_PGRCSV_ISDONE")
	private String abmPgrcsvIsdone;

	@Column(name = "DATETIME")
	private Date dateTime;

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_PGRCSV_DATA", "ABM_PGRCSV_SR_NO" };
	}

	public Long getAbmPgrcsvSrNo() {
		return abmPgrcsvSrNo;
	}

	public void setAbmPgrcsvSrNo(Long abmPgrcsvSrNo) {
		this.abmPgrcsvSrNo = abmPgrcsvSrNo;
	}

	public String getAbmPgrcsvDatetime() {
		return abmPgrcsvDatetime;
	}

	public void setAbmPgrcsvDatetime(String abmPgrcsvDatetime) {
		this.abmPgrcsvDatetime = abmPgrcsvDatetime;
	}

	public String getPaymentGatewayFileName() {
		return paymentGatewayFileName;
	}

	public void setPaymentGatewayFileName(String paymentGatewayFileName) {
		this.paymentGatewayFileName = paymentGatewayFileName;
	}

	public String getAbmPgrcsvIsdone() {
		return abmPgrcsvIsdone;
	}

	public void setAbmPgrcsvIsdone(String abmPgrcsvIsdone) {
		this.abmPgrcsvIsdone = abmPgrcsvIsdone;
	}

	public Date getDateTime() {
		return dateTime;
	}

	public void setDateTime(Date dateTime) {
		this.dateTime = dateTime;
	}

	public String getBank() {
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}

	public String getPrnNo() {
		return prnNo;
	}

	public void setPrnNo(String prnNo) {
		this.prnNo = prnNo;
	}

	public String getBankRefNo() {
		return bankRefNo;
	}

	public void setBankRefNo(String bankRefNo) {
		this.bankRefNo = bankRefNo;
	}

	public double getTransactionAmnt() {
		return transactionAmnt;
	}

	public void setTransactionAmnt(double transactionAmnt) {
		this.transactionAmnt = transactionAmnt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
