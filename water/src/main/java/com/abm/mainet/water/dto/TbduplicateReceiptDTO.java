package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbduplicateReceiptDTO implements Serializable{
	
	private String receiptNumber;
    private Date rmDate;
	private String receiptAmount;
    private String billNumber;
    private Date billDate;
    private Double billAmount;
	private Long rmRcptid;
	private Long rebate;
	private byte[] bytes;
	private Long billReceiptId;
	private String flag;
	private Long faYearid;
	private Long locationId;
	private String csCcn;
    private String wardName;
    private String dupReceiptId;
    private String applicationType;
    private Long serviceId;
	
	public String getWardName() {
		return wardName;
	}
	public void setWardName(String wardName) {
		this.wardName = wardName;
	}
	
	public String getReceiptNumber() {
		return receiptNumber;
	}
	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}
	public Date getRmDate() {
		return rmDate;
	}
	public void setRmDate(Date rmDate) {
		this.rmDate = rmDate;
	}
	public String getReceiptAmount() {
		return receiptAmount;
	}
	public void setReceiptAmount(String receiptAmount) {
		this.receiptAmount = receiptAmount;
	}
	public String getBillNumber() {
		return billNumber;
	}
	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}
	public Date getBillDate() {
		return billDate;
	}
	public void setBillDate(Date billDate) {
		this.billDate = billDate;
	}
	public Double getBillAmount() {
		return billAmount;
	}
	public void setBillAmount(Double billAmount) {
		this.billAmount = billAmount;
	}
	public Long getRmRcptid() {
		return rmRcptid;
	}
	public void setRmRcptid(Long rmRcptid) {
		this.rmRcptid = rmRcptid;
	}
	public Long getRebate() {
		return rebate;
	}
	public void setRebate(Long rebate) {
		this.rebate = rebate;
	}
	public byte[] getBytes() {
		return bytes;
	}
	public void setBytes(byte[] bytes) {
		this.bytes = bytes;
	}
	
	
	public Long getBillReceiptId() {
		return billReceiptId;
	}
	public void setBillReceiptId(Long billReceiptId) {
		this.billReceiptId = billReceiptId;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public Long getFaYearid() {
		return faYearid;
	}
	public void setFaYearid(Long faYearid) {
		this.faYearid = faYearid;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	public String getCsCcn() {
		return csCcn;
	}
	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}
	public String getDupReceiptId() {
		return dupReceiptId;
	}
	public void setDupReceiptId(String dupReceiptId) {
		this.dupReceiptId = dupReceiptId;
	}
	public String getApplicationType() {
		return applicationType;
	}
	public void setApplicationType(String applicationType) {
		this.applicationType = applicationType;
	}
	public Long getServiceId() {
		return serviceId;
	}
	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}
	
	
	 
	

}
