package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "Txn")
//@XmlType(propOrder = {"ts","msgId"})
public class Txn implements Serializable{
	
	String ts;
	String msgId;
	String txnReferenceId;
	String type;
	String xchangeId;
	@XmlAttribute
	public String getTs() {
		return ts;
	}
	public void setTs(String ts) {
		this.ts = ts;
	}
	@XmlAttribute
	public String getMsgId() {
		return msgId;
	}
	public void setMsgId(String msgId) {
		this.msgId = msgId;
	}
	@XmlAttribute
	public String getTxnReferenceId() {
		return txnReferenceId;
	}
	public void setTxnReferenceId(String txnReferenceId) {
		this.txnReferenceId = txnReferenceId;
	}
	@XmlAttribute
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	@XmlAttribute
	public String getXchangeId() {
		return xchangeId;
	}
	public void setXchangeId(String xchangeId) {
		this.xchangeId = xchangeId;
	}
	
	
}
