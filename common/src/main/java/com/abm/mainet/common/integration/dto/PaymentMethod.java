package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PaymentMethod")
public class PaymentMethod implements Serializable{
	
	String quickPay;
	String OFFUSPay;
	String  paymentMode;
	@XmlAttribute
	public String getQuickPay() {
		return quickPay;
	}
	public void setQuickPay(String quickPay) {
		this.quickPay = quickPay;
	}
	@XmlAttribute
	public String getOFFUSPay() {
		return OFFUSPay;
	}
	public void setOFFUSPay(String oFFUSPay) {
		OFFUSPay = oFFUSPay;
	}
	@XmlAttribute
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	
	

}
