package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;

public class TelescopicStructureDto implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -2834262668968586145L;
	
	private String telId;
	private Long billId;
	private Long csIdn;
	private Long mtrId;
	private double consumption1;
	private double consumption2;
	private double consumption3;
	private double consumption4;
	private double waterCharge1;
	private double waterCharge2;
	private double waterCharge3;
	private double waterCharge4;
	private String telescopicFlag;
	private String telExtraChar;
	private Date telExtraDate;
	private Long telExtraNumber;
	private String telExtraString;
	private Long createdAt;
	private Long createdbBy;
	private Date createdDateTime;
	private String isDeleted;
	private Long lastUpdateDate;
	private Long lastUpdateby;
	private Date lastUpdateDateTime;
	
	public double getConsumption1() {
		return consumption1;
	}
	public void setConsumption1(double consumption1) {
		this.consumption1 = consumption1;
	}
	public double getConsumption2() {
		return consumption2;
	}
	public void setConsumption2(double consumption2) {
		this.consumption2 = consumption2;
	}
	public double getConsumption3() {
		return consumption3;
	}
	public void setConsumption3(double consumption3) {
		this.consumption3 = consumption3;
	}
	public double getConsumption4() {
		return consumption4;
	}
	public void setConsumption4(double consumption4) {
		this.consumption4 = consumption4;
	}
	public double getWaterCharge1() {
		return waterCharge1;
	}
	public void setWaterCharge1(double waterCharge1) {
		this.waterCharge1 = waterCharge1;
	}
	public double getWaterCharge2() {
		return waterCharge2;
	}
	public void setWaterCharge2(double waterCharge2) {
		this.waterCharge2 = waterCharge2;
	}
	public double getWaterCharge3() {
		return waterCharge3;
	}
	public void setWaterCharge3(double waterCharge3) {
		this.waterCharge3 = waterCharge3;
	}
	public double getWaterCharge4() {
		return waterCharge4;
	}
	public void setWaterCharge4(double waterCharge4) {
		this.waterCharge4 = waterCharge4;
	}
	public String getTelescopicFlag() {
		return telescopicFlag;
	}
	public void setTelescopicFlag(String telescopicFlag) {
		this.telescopicFlag = telescopicFlag;
	}
	public String getTelId() {
		return telId;
	}
	public void setTelId(String telId) {
		this.telId = telId;
	}
	public Long getBillId() {
		return billId;
	}
	public void setBillId(Long billId) {
		this.billId = billId;
	}
	public Long getCsIdn() {
		return csIdn;
	}
	public void setCsIdn(Long csIdn) {
		this.csIdn = csIdn;
	}
	public Long getMtrId() {
		return mtrId;
	}
	public void setMtrId(Long mtrId) {
		this.mtrId = mtrId;
	}
	public String getTelExtraChar() {
		return telExtraChar;
	}
	public void setTelExtraChar(String telExtraChar) {
		this.telExtraChar = telExtraChar;
	}
	public Date getTelExtraDate() {
		return telExtraDate;
	}
	public void setTelExtraDate(Date telExtraDate) {
		this.telExtraDate = telExtraDate;
	}
	public Long getTelExtraNumber() {
		return telExtraNumber;
	}
	public void setTelExtraNumber(Long telExtraNumber) {
		this.telExtraNumber = telExtraNumber;
	}
	public String getTelExtraString() {
		return telExtraString;
	}
	public void setTelExtraString(String telExtraString) {
		this.telExtraString = telExtraString;
	}
	public Long getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}
	public Long getCreatedbBy() {
		return createdbBy;
	}
	public void setCreatedbBy(Long createdbBy) {
		this.createdbBy = createdbBy;
	}
	public Date getCreatedDateTime() {
		return createdDateTime;
	}
	public void setCreatedDateTime(Date createdDateTime) {
		this.createdDateTime = createdDateTime;
	}
	public String getIsDeleted() {
		return isDeleted;
	}
	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}
	public Long getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Long lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	public Long getLastUpdateby() {
		return lastUpdateby;
	}
	public void setLastUpdateby(Long lastUpdateby) {
		this.lastUpdateby = lastUpdateby;
	}
	public Date getLastUpdateDateTime() {
		return lastUpdateDateTime;
	}
	public void setLastUpdateDateTime(Date lastUpdateDateTime) {
		this.lastUpdateDateTime = lastUpdateDateTime;
	}
	
	
	

}
