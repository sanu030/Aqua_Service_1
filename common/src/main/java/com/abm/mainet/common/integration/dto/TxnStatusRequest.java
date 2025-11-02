package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TxnStatusRequest")
public class TxnStatusRequest implements Serializable {

	Head head;
	Txn txn;
	TxnStatusReq txnStatusReq;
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
	 @XmlElement(name="TxnStatusReq")
	public TxnStatusReq getTxnStatusReq() {
		return txnStatusReq;
	}
	public void setTxnStatusReq(TxnStatusReq txnStatusReq) {
		this.txnStatusReq = txnStatusReq;
	}
	
	
}
