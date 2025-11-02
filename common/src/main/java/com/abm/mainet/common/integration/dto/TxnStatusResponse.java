package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TxnStatusResponse")
public class TxnStatusResponse implements Serializable {

	Head head=new Head();
	Txn txn=new Txn();
	Reason reason=new Reason();
	BillDetails billDetails=new BillDetails();
	BillerResponse billerResponse=new BillerResponse();
	
	 @XmlElement(name="Head")
	public Head getHead() {
		return head;
	}
	public void setHead(Head head) {
		this.head = head;
	}
	 @XmlElement(name="Txn")
	public Txn getTxn() {
		return txn;
	}
	public void setTxn(Txn txn) {
		this.txn = txn;
	}
	@XmlElement(name="Reason")
	public Reason getReason() {
		return reason;
	}
	public void setReason(Reason reason) {
		this.reason = reason;
	}
	@XmlElement(name="BillDetails")
	public BillDetails getBillDetails() {
		return billDetails;
	}
	public void setBillDetails(BillDetails billDetails) {
		this.billDetails = billDetails;
	}
	@XmlElement(name="BillerResponse")
	public BillerResponse getBillerResponse() {
		return billerResponse;
	}
	public void setBillerResponse(BillerResponse billerResponse) {
		this.billerResponse = billerResponse;
	}
	
	
}
