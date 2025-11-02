package com.abm.mainet.common.master.dto;

import java.io.Serializable;

public class BillDetailsDTO implements Serializable
{
	
	
	
	private static final long serialVersionUID = -5110208273607637723L;

	long   billId;

	String billNo;
	String date;
	
	double interest;
	double totalAmount;
	double bmTotalOutstanding;
	String cycle;
	String Status;
	String fyear;
	String consumption;
	
	BillOwnerDetails billOwnerDetails =new BillOwnerDetails();
	
	private Long empId;
	
	public BillOwnerDetails getBillOwnerDetails() {
		return billOwnerDetails;
	}
	public void setBillOwnerDetails(BillOwnerDetails billOwnerDetails) {
		this.billOwnerDetails = billOwnerDetails;
	}
	public long getBillId() {
		return billId;
	}
	public void setBillId(long billId) {
		this.billId = billId;
	}
	public String getBillNo() {
		return billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
	public double getInterest() {
		return interest;
	}
	public void setInterest(double interest) {
		this.interest = interest;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	public String getFyear() {
		return fyear;
	}
	public void setFyear(String fyear) {
		this.fyear = fyear;
	}
	public String getConsumption() {
		return consumption;
	}
	public void setConsumption(String consumption) {
		this.consumption = consumption;
	}
	public double getBmTotalOutstanding() {
		return bmTotalOutstanding;
	}
	public void setBmTotalOutstanding(double bmTotalOutstanding) {
		this.bmTotalOutstanding = bmTotalOutstanding;
	}
	public Long getEmpId() {
		return empId;
	}
	public void setEmpId(Long empId) {
		this.empId = empId;
	}
	
	
}
