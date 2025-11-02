package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "BillFetchResponse")
public class BillFetchResponse implements Serializable {

	 Head head=new Head();
		Txn txn=new Txn();
		BillDetails billdetails=new BillDetails();
		Reason reason=new Reason();
		AdditionalInfo additionalInfo=new AdditionalInfo();
		BillerResponse billerResponse=new BillerResponse();
		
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
			
			 @XmlElement(name="BillDetails")
			public BillDetails getBilldetails() {
				return billdetails;
			}
			public void setBilldetails(BillDetails billdetails) {
				this.billdetails = billdetails;
			}
			@XmlElement(name="Reason")
			public Reason getReason() {
				return reason;
			}
			public void setReason(Reason reason) {
				this.reason = reason;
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
			
			
}
