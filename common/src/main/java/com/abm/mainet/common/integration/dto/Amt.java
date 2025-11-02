package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Amt")
public class Amt implements Serializable {
	
	String amount;
	String custConvFee;
	String currency;
	
	@XmlAttribute
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	
	@XmlAttribute
	public String getCustConvFee() {
		return custConvFee;
	}
	public void setCustConvFee(String custConvFee) {
		this.custConvFee = custConvFee;
	}
	
	@XmlAttribute
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	
	

}
