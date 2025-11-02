package com.abm.mainet.common.integration.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BillFetchRequestDTO  implements Serializable  {
	String head;
	String txnst;
	String customer;
	String agent;
	String billdetails;
	String origInst;
	String refId;
	String msgId;
	String Customermobile;
	String CustomerEMAIL;
	
	String AgentId;
	String DeviceMobile;
	String DeviceIp;
	String DeviceMobileINITIATING_CHANNEL;
	String DeviceTERMINAL_ID;
	String DeviceBillerId;
	String CustomerParamsRefFld1;
	String CustomerParamsRefFld2;
	String CustomerParamsRefFld3;
	String CustomerParamsRefFld4;
	String ConnectionNo;
	
	public String getHead() {
		return head;
	}
	public void setHead(String head) {
		this.head = head;
	}
	public String getTxnst() {
		return txnst;
	}
	public void setTxnst(String txnst) {
		this.txnst = txnst;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getBilldetails() {
		return billdetails;
	}
	public void setBilldetails(String billdetails) {
		this.billdetails = billdetails;
	}
	public String getOrigInst() {
		return origInst;
	}
	public void setOrigInst(String origInst) {
		this.origInst = origInst;
	}
	public String getRefId() {
		return refId;
	}
	public void setRefId(String refId) {
		this.refId = refId;
	}
	public String getMsgId() {
		return msgId;
	}
	public void setMsgId(String msgId) {
		this.msgId = msgId;
	}
	public String getCustomermobile() {
		return Customermobile;
	}
	public void setCustomermobile(String customermobile) {
		Customermobile = customermobile;
	}
	public String getCustomerEMAIL() {
		return CustomerEMAIL;
	}
	public void setCustomerEMAIL(String customerEMAIL) {
		CustomerEMAIL = customerEMAIL;
	}
	public String getAgentId() {
		return AgentId;
	}
	public void setAgentId(String agentId) {
		AgentId = agentId;
	}
	public String getDeviceMobile() {
		return DeviceMobile;
	}
	public void setDeviceMobile(String deviceMobile) {
		DeviceMobile = deviceMobile;
	}
	public String getDeviceIp() {
		return DeviceIp;
	}
	public void setDeviceIp(String deviceIp) {
		DeviceIp = deviceIp;
	}
	public String getDeviceMobileINITIATING_CHANNEL() {
		return DeviceMobileINITIATING_CHANNEL;
	}
	public void setDeviceMobileINITIATING_CHANNEL(String deviceMobileINITIATING_CHANNEL) {
		DeviceMobileINITIATING_CHANNEL = deviceMobileINITIATING_CHANNEL;
	}
	public String getDeviceTERMINAL_ID() {
		return DeviceTERMINAL_ID;
	}
	public void setDeviceTERMINAL_ID(String deviceTERMINAL_ID) {
		DeviceTERMINAL_ID = deviceTERMINAL_ID;
	}
	public String getDeviceBillerId() {
		return DeviceBillerId;
	}
	public void setDeviceBillerId(String deviceBillerId) {
		DeviceBillerId = deviceBillerId;
	}
	public String getCustomerParamsRefFld1() {
		return CustomerParamsRefFld1;
	}
	public void setCustomerParamsRefFld1(String customerParamsRefFld1) {
		CustomerParamsRefFld1 = customerParamsRefFld1;
	}
	public String getCustomerParamsRefFld2() {
		return CustomerParamsRefFld2;
	}
	public void setCustomerParamsRefFld2(String customerParamsRefFld2) {
		CustomerParamsRefFld2 = customerParamsRefFld2;
	}
	public String getCustomerParamsRefFld3() {
		return CustomerParamsRefFld3;
	}
	public void setCustomerParamsRefFld3(String customerParamsRefFld3) {
		CustomerParamsRefFld3 = customerParamsRefFld3;
	}
	public String getCustomerParamsRefFld4() {
		return CustomerParamsRefFld4;
	}
	public void setCustomerParamsRefFld4(String customerParamsRefFld4) {
		CustomerParamsRefFld4 = customerParamsRefFld4;
	}
	public String getConnectionNo() {
		return ConnectionNo;
	}
	public void setConnectionNo(String connectionNo) {
		ConnectionNo = connectionNo;
	}
	
	
	
}
