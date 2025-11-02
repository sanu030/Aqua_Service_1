package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

import org.springframework.stereotype.Component;


@XmlRootElement(name = "Head")
//@XmlType(propOrder = {"ver", "ts","origInst", "refId"})
public class Head implements Serializable{
	
	String ver;
	
	String ts;
	
	String origInst;
	
	String refId;
	
	@XmlAttribute
	public String getVer() {
		return ver;
	}
	public void setVer(String ver) {
		this.ver = ver;
	}
	
	@XmlAttribute
	public String getTs() {
		return ts;
	}
	public void setTs(String ts) {
		this.ts = ts;
	}
	
	@XmlAttribute
	public String getOrigInst() {
		return origInst;
	}
	public void setOrigInst(String origInst) {
		this.origInst = origInst;
	}
	
	@XmlAttribute
	public String getRefId() {
		return refId;
	}
	public void setRefId(String refId) {
		this.refId = refId;
	}
	
}
