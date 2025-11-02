package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "BillPaymentRequest")
public class BillPaymentRequest  implements Serializable  {
	
	 Head head;
	Txn txn;
	Customer customer;
	Agent agent;
	BillDetails billdetails;
	AdditionalInfo additionalInfo;
	BillerResponse billerResponse;
	PaymentMethod paymentMethod;
	Amount amount;
	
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
	 @XmlElement(name="Agent")
	public Agent getAgent() {
		return agent;
	}
	public void setAgent(Agent agent) {
		this.agent = agent;
	}
	 @XmlElement(name="BillDetails")
	public BillDetails getBilldetails() {
		return billdetails;
	}
	public void setBilldetails(BillDetails billdetails) {
		this.billdetails = billdetails;
	}
	
	@XmlElement(name="AdditionalInfo")
	public AdditionalInfo getAdditionalInfo() {
		return additionalInfo;
	}
	public void setAdditionalInfo(AdditionalInfo additionalInfo) {
		this.additionalInfo = additionalInfo;
	}
	
	@XmlElement(name="BillerResponse")
	public BillerResponse getBillerResponse() {
		return billerResponse;
	}
	public void setBillerResponse(BillerResponse billerResponse) {
		this.billerResponse = billerResponse;
	}
	
	@XmlElement(name="PaymentMethod")
	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	@XmlElement(name="Amount")
	public Amount getAmount() {
		return amount;
	}
	public void setAmount(Amount amount) {
		this.amount = amount;
	}
	
	
	
}
