package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "BillPaymentRequest")
public class BillPaymentResponse implements Serializable {

	Head head=new Head();
	Txn txn=new Txn();
	Customer customer=new Customer();
	BillDetails billdetails=new BillDetails();
	BillerResponse billerResponse=new BillerResponse();
	Reason reason=new Reason();
	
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
	@XmlElement(name="Customer")
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	@XmlElement(name="BillDetails")
	public BillDetails getBilldetails() {
		return billdetails;
	}
	public void setBilldetails(BillDetails billdetails) {
		this.billdetails = billdetails;
	}
	@XmlElement(name="BillerResponse")
	public BillerResponse getBillerResponse() {
		return billerResponse;
	}
	public void setBillerResponse(BillerResponse billerResponse) {
		this.billerResponse = billerResponse;
	}
	@XmlElement(name="Reason")
	public Reason getReason() {
		return reason;
	}
	public void setReason(Reason reason) {
		this.reason = reason;
	}
	
	
}
