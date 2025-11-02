package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;

public class WtLocationMasDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -698656901744828635L;
	
	 private Long locId;
	
	 private String locCode;
	 
	 private String locName;
	 
	 private String locAbbrevation;
	 
	 private Long locationType;
	 
	 private Long underLocation;
	 
	 private String locStreet1;
	 
	 private String locStreet2;
	 
	 private Long locTalId;
	 
	 private String locCity;
	 
	 private Long locPhone1;
	 
	 private Long locPhone2;
	 
	 private Long locPin;
	 
	 private String locFax;
	 
	 private String locEmail;
	 
	 private String locStatus;
	 
	 private Long locContactPerson;
	 
	 private Long createdAt;
	 
	 private Long createdBy;
	 
	 private Date createdDateTime;
	 
	 private Long lastUpdatedAt;
	 
	 private Long lastUpdatedBy;
	 
	 private Date lastUpdatedDateTime;
	 
	 private String isdeleted;
	 
	 private String isCallExist;
	 
	 private Date ActiveDate;
	 
	 private String locAddress;
	 
	 
	 
	 // Generate Getters And Setters
	 
	 
	 

	public String getLocCode() {
		return locCode;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public void setLocCode(String locCode) {
		this.locCode = locCode;
	}

	public String getLocName() {
		return locName;
	}

	public void setLocName(String locName) {
		this.locName = locName;
	}

	public String getLocAbbrevation() {
		return locAbbrevation;
	}

	public void setLocAbbrevation(String locAbbrevation) {
		this.locAbbrevation = locAbbrevation;
	}

	public Long getLocationType() {
		return locationType;
	}

	public void setLocationType(Long locationType) {
		this.locationType = locationType;
	}

	public Long getUnderLocation() {
		return underLocation;
	}

	public void setUnderLocation(Long underLocation) {
		this.underLocation = underLocation;
	}

	public String getLocStreet1() {
		return locStreet1;
	}

	public void setLocStreet1(String locStreet1) {
		this.locStreet1 = locStreet1;
	}

	public String getLocStreet2() {
		return locStreet2;
	}

	public void setLocStreet2(String locStreet2) {
		this.locStreet2 = locStreet2;
	}

	public Long getLocTalId() {
		return locTalId;
	}

	public void setLocTalId(Long locTalId) {
		this.locTalId = locTalId;
	}

	public String getLocCity() {
		return locCity;
	}

	public void setLocCity(String locCity) {
		this.locCity = locCity;
	}

	public Long getLocPhone1() {
		return locPhone1;
	}

	public void setLocPhone1(Long locPhone1) {
		this.locPhone1 = locPhone1;
	}

	public Long getLocPhone2() {
		return locPhone2;
	}

	public void setLocPhone2(Long locPhone2) {
		this.locPhone2 = locPhone2;
	}

	public Long getLocPin() {
		return locPin;
	}

	public void setLocPin(Long locPin) {
		this.locPin = locPin;
	}

	public String getLocFax() {
		return locFax;
	}

	public void setLocFax(String locFax) {
		this.locFax = locFax;
	}

	public String getLocEmail() {
		return locEmail;
	}

	public void setLocEmail(String locEmail) {
		this.locEmail = locEmail;
	}

	public String getLocStatus() {
		return locStatus;
	}

	public void setLocStatus(String locStatus) {
		this.locStatus = locStatus;
	}

	public Long getLocContactPerson() {
		return locContactPerson;
	}

	public void setLocContactPerson(Long locContactPerson) {
		this.locContactPerson = locContactPerson;
	}

	public Long getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDateTime() {
		return createdDateTime;
	}

	public void setCreatedDateTime(Date createdDateTime) {
		this.createdDateTime = createdDateTime;
	}

	public Long getLastUpdatedAt() {
		return lastUpdatedAt;
	}

	public void setLastUpdatedAt(Long lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}

	public Long getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(Long lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}

	public void setLastUpdatedDateTime(Date lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}

	public String getIsdeleted() {
		return isdeleted;
	}

	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}

	public String getIsCallExist() {
		return isCallExist;
	}

	public void setIsCallExist(String isCallExist) {
		this.isCallExist = isCallExist;
	}

	public Date getActiveDate() {
		return ActiveDate;
	}

	public void setActiveDate(Date activeDate) {
		ActiveDate = activeDate;
	}

	public String getLocAddress() {
		return locAddress;
	}

	public void setLocAddress(String locAddress) {
		this.locAddress = locAddress;
	}
	 
	 
	 
	 
	

}
