package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Reason")
public class Reason implements Serializable {
	String approvalRefNum;
	String responseCode;
	String responseReason;
	String complianceReason;
	
	@XmlAttribute
	public String getApprovalRefNum() {
		return approvalRefNum;
	}
	public void setApprovalRefNum(String approvalRefNum) {
		this.approvalRefNum = approvalRefNum;
	}
	@XmlAttribute
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	@XmlAttribute
	public String getResponseReason() {
		return responseReason;
	}
	public void setResponseReason(String responseReason) {
		this.responseReason = responseReason;
	}
	@XmlAttribute
	public String getComplianceReason() {
		return complianceReason;
	}
	public void setComplianceReason(String complianceReason) {
		this.complianceReason = complianceReason;
	}
	
	
	

}
