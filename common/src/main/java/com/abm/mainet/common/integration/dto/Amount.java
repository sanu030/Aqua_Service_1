package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Amount")
public class Amount implements Serializable {
	
	Amt amt;
	List<Txn> txn;
	@XmlElement(name="Amt")
	public Amt getAmt() {
		return amt;
	}
	public void setAmt(Amt amt) {
		this.amt = amt;
	}
	@XmlElement(name="Txn")
	public List<Txn> getTxn() {
		return txn;
	}
	public void setTxn(List<Txn> txn) {
		this.txn = txn;
	}
	
	
	

}
