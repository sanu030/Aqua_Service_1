package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;



@XmlRootElement(name = "BillFetchRequest")
//@XmlType(propOrder = {"head", "txn", "customer", "agent","billdetails"})

public class BillFetchRequest implements Serializable  {
	
	 
	 Head head;
	Txn txn;
	Customer customer;
	Agent agent;
	BillDetails billdetails;
	
	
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
	
	
	
}
















