package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "ABM_LOCATION")

public class WtLocationMasEntity implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
  /*  @Column(name = "LOC_ID", nullable = false)
    private Long locId;*/
	 
	 @Column(name = "LOC_CODE")
	 private String locCode;
	 
	 @Column(name = "LOC_NAME")
	 private String locName;
	 
	 @Column(name = "LOC_ABBREVIATION")
	 private String locAbbrevation;
	 
	 @Column(name = "LOC_LOCATION_TYPE")
	 private Long locationType;
	 
	 @Column(name = "LOC_UNDER_LOCATION")
	 private Long underLocation;
	 
	 @Column(name = "LOC_STREET1")
	 private String locStreet1;
	 
	 @Column(name = "LOC_STREET2")
	 private String locStreet2;
	 
	 @Column(name = "LOC_TAL_ID")
	 private Long locTalId;
	 
	 @Column(name = "LOC_CITY")
	 private String locCity;
	 
	 @Column(name = "LOC_PHONE1")
	 private Long locPhone1;
	 
	 @Column(name = "LOC_PHONE2")
	 private Long locPhone2;
	 
	 @Column(name = "LOC_PIN")
	 private Long locPin;
	 
	 @Column(name = "LOC_FAX")
	 private String locFax;
	 
	 @Column(name = "LOC_EMAIL")
	 private String locEmail;
	 
	 @Column(name = "LOC_STATUS")
	 private String locStatus;
	 
	 @Column(name = "LOC_CONTACT_PERSON")
	 private Long locContactPerson;
	 
	 @Column(name = "CREATEDAT")
	 private Long createdAt;
	 
	 @Column(name = "CREATEDBY")
	 private Long createdBy;
	 
	 @Column(name = "CREATEDDATETIME")
	 private Date createdDateTime;
	 
	 @Column(name = "LASTUPDATEDAT")
	 private Long lastUpdatedAt;
	 
	 @Column(name = "LASTUPDATEDBY")
	 private Long lastUpdatedBy;
	 
	 @Column(name = "LASTUPDATEDDATETIME")
	 private Date lastUpdatedDateTime;
	 
	 @Column(name = "ISDELETED")
	 private String isdeleted;
	 
	 @Column(name = "IS_CALL_EXIST")
	 private String isCallExist;
	 
	 @Column(name = "ACTIVE_DATE")
	 private Date ActiveDate;
	 
	 @Column(name = "LOC_ADDRESS")
	 private String locAddress;
	 
	//--------------------------------
	//Generating PK Values
	//--------------------------------- 
	 
	 public String[] getPkValues() {
	    return new String[] { "WT", "ABM_LOCATION",
	            "LOC_ID" };
	 }
	 
	  //--------------------------------
	  //Entity RelationShips
	 //----------------------------------
	 
	   @ManyToOne
	    @JoinColumn(name = "LOC_ID", referencedColumnName = "LOC_ID")
	    private TbWtCsmrInfoEntity locId;
	 
	 //--------------------------------
	 //Generating Getters And Setters
	 //----------------------------------
	 
	 

	 

	public String getLocCode() {
		return locCode;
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

	public TbWtCsmrInfoEntity getLocId() {
		return locId;
	}

	public void setLocId(TbWtCsmrInfoEntity locId) {
		this.locId = locId;
	}

	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 

	
	
	
	
	

}
