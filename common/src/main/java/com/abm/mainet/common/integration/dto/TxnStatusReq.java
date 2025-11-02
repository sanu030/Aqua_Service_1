package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "TxnStatusReq")
public class TxnStatusReq implements Serializable {

	String msgId;
	String  txnReferenceId;
	String  abmtxnNo;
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
	public String getAbmtxnNo() {
		return abmtxnNo;
	}
	public void setAbmtxnNo(String abmtxnNo) {
		this.abmtxnNo = abmtxnNo;
	}
	
	
}
