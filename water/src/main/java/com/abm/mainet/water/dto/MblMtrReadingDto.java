package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.map.annotate.JsonDeserialize;
import org.codehaus.jackson.map.annotate.JsonSerialize;
import org.springframework.context.annotation.Primary;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * @author : Himanshu Bhavsar
 * @since : 08 January 2020
 * @comment : DTO class for Mobile Meter Reading Module
 */

@Primary
@JsonAutoDetect
@JsonSerialize
@JsonDeserialize
@JsonPropertyOrder(alphabetic = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MblMtrReadingDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long csId;

	private Long binderNumber;

	private Long cmrCycleId;

	private Long cmrMeterId;

	private String connectionCategory;

	private String connectionName;

	private String connectionNumber;

	private String connectionSize;

	private String cycle;

	private String empDesignation;
	
	private String empId;

	private String financialYear;

	private Long financialYearId;

	private Long folioNumber;

	private String frequency;

	private Long frequencyId;

	private String imageByteCode;

	private Double latitude;

	private Double longitude;

	private String message;

	private String meterImageName;

	private String meterMake;

	private String meterNumber;

	private Long meterReading;

	private String meterSize;

	private String meterStatus; // String due to Mobile Display

	private Long mobileId;

	private String mobileNumber;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date mobileReadingDate;

	private Long orgId;

	private String previousGapCode;

	private String previousMeterStatus;

	private Long previousReading;

	private String previousReadingDate;

	private String remarks;

	private String waterSupplyZone;

	public Long getCsId() {
		return csId;
	}

	public void setCsId(Long csId) {
		this.csId = csId;
	}

	public Long getBinderNumber() {
		return binderNumber;
	}

	public void setBinderNumber(Long binderNumber) {
		this.binderNumber = binderNumber;
	}

	public Long getCmrCycleId() {
		return cmrCycleId;
	}

	public void setCmrCycleId(Long cmrCycleId) {
		this.cmrCycleId = cmrCycleId;
	}

	public Long getCmrMeterId() {
		return cmrMeterId;
	}

	public void setCmrMeterId(Long cmrMeterId) {
		this.cmrMeterId = cmrMeterId;
	}

	public String getConnectionCategory() {
		return connectionCategory;
	}

	public void setConnectionCategory(String connectionCategory) {
		this.connectionCategory = connectionCategory;
	}

	public String getConnectionName() {
		return connectionName;
	}

	public void setConnectionName(String connectionName) {
		this.connectionName = connectionName;
	}

	public String getConnectionNumber() {
		return connectionNumber;
	}

	public void setConnectionNumber(String connectionNumber) {
		this.connectionNumber = connectionNumber;
	}

	public String getConnectionSize() {
		return connectionSize;
	}

	public void setConnectionSize(String connectionSize) {
		this.connectionSize = connectionSize;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public String getEmpDesignation() {
		return empDesignation;
	}

	public void setEmpDesignation(String empDesignation) {
		this.empDesignation = empDesignation;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
	}

	public Long getFinancialYearId() {
		return financialYearId;
	}

	public void setFinancialYearId(Long financialYearId) {
		this.financialYearId = financialYearId;
	}

	public Long getFolioNumber() {
		return folioNumber;
	}

	public void setFolioNumber(Long folioNumber) {
		this.folioNumber = folioNumber;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	public Long getFrequencyId() {
		return frequencyId;
	}

	public void setFrequencyId(Long frequencyId) {
		this.frequencyId = frequencyId;
	}

	public String getImageByteCode() {
		return imageByteCode;
	}

	public void setImageByteCode(String imageByteCode) {
		this.imageByteCode = imageByteCode;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getMeterImageName() {
		return meterImageName;
	}

	public void setMeterImageName(String meterImageName) {
		this.meterImageName = meterImageName;
	}

	public String getMeterMake() {
		return meterMake;
	}

	public void setMeterMake(String meterMake) {
		this.meterMake = meterMake;
	}

	public String getMeterNumber() {
		return meterNumber;
	}

	public void setMeterNumber(String meterNumber) {
		this.meterNumber = meterNumber;
	}

	public Long getMeterReading() {
		return meterReading;
	}

	public void setMeterReading(Long meterReading) {
		this.meterReading = meterReading;
	}

	public String getMeterSize() {
		return meterSize;
	}

	public void setMeterSize(String meterSize) {
		this.meterSize = meterSize;
	}

	public String getMeterStatus() {
		return meterStatus;
	}

	public void setMeterStatus(String meterStatus) {
		this.meterStatus = meterStatus;
	}

	public Long getMobileId() {
		return mobileId;
	}

	public void setMobileId(Long mobileId) {
		this.mobileId = mobileId;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Date getMobileReadingDate() {
		return mobileReadingDate;
	}

	public void setMobileReadingDate(Date mobileReadingDate) {
		this.mobileReadingDate = mobileReadingDate;
	}

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public String getPreviousGapCode() {
		return previousGapCode;
	}

	public void setPreviousGapCode(String previousGapCode) {
		this.previousGapCode = previousGapCode;
	}

	public String getPreviousMeterStatus() {
		return previousMeterStatus;
	}

	public void setPreviousMeterStatus(String previousMeterStatus) {
		this.previousMeterStatus = previousMeterStatus;
	}

	public Long getPreviousReading() {
		return previousReading;
	}

	public void setPreviousReading(Long previousReading) {
		this.previousReading = previousReading;
	}

	public String getPreviousReadingDate() {
		return previousReadingDate;
	}

	public void setPreviousReadingDate(String previousReadingDate) {
		this.previousReadingDate = previousReadingDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getWaterSupplyZone() {
		return waterSupplyZone;
	}

	public void setWaterSupplyZone(String waterSupplyZone) {
		this.waterSupplyZone = waterSupplyZone;
	}

}