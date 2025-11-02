package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

/**
 * @author : Himanshu Bhavsar
 * @since : 10 August 2020
 * @comment : Entity class for Mobile Meter Reading Module
 */

@Primary
@Entity
@Table(name = "TB_WT_MOBILE_METER_READING")
public class MblMtrReadingEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CMR_ID", nullable = false)
	private Long cmrMobileId;

	@Column(name = "CS_ID", unique = true, nullable = false)
	private Long csId;

	@Column(name = "CS_CCN", nullable = false)
	private String csCcn;

	@Column(name = "BINDER_NUMBER")
	private Long binderNumber;

	@Column(name = "CMR_CR_RDG", nullable = false)
	private Long currentMeterReading;

	@Column(name = "CMR_CR_STATUS")
	private Long currentMeterStatus;

	@Column(name = "CMR_CR_RDG_DATE", nullable = false)
	private Date currentReadingDate;

	@Column(name = "CMR_CYCLE_ID")
	private Long cmrCycleId;

	@Column(name = "CMR_FQ_ID")
	private Long frequencyId;

	@Column(name = "CMR_FY_ID")
	private Long financialYearId;

	@Column(name = "CMR_METER_ID")
	private Long cmrMeterId;

	@Column(name = "CREATED_BY")
	private Long createdBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CREATED_DATE")
	private Date createdDate;

	@Column(name = "FILE_PATH")
	private String fileUploadPath;

	@Column(name = "FOLIO_NUMBER")
	private Long folioNumber;

	@Column(name = "ISDELETED")
	private String isDeleted;

	@Column(name = "LATITUDE")
	private Double latitude;

	@Column(name = "LONGITUDE")
	private Double longitude;

	@Column(name = "MOB_NUMBER")
	private String mobileNumber;

	@Column(name = "ORGID", nullable = false)
	private Long orgId;

	@Column(name = "REMARKS")
	private String remarks;

	@Column(name = "UPDATED_BY")
	private Long updatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "UPDATED_DATE")
	private Date updatedDate;

	@Column(name = "WATER_SPL_ZONE")
	private String waterSupplyZone;

	public Long getCmrMobileId() {
		return cmrMobileId;
	}

	public void setCmrMobileId(Long cmrMobileId) {
		this.cmrMobileId = cmrMobileId;
	}

	public Long getCsId() {
		return csId;
	}

	public void setCsId(Long csId) {
		this.csId = csId;
	}

	public String getCsCcn() {
		return csCcn;
	}

	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}

	public Long getBinderNumber() {
		return binderNumber;
	}

	public void setBinderNumber(Long binderNumber) {
		this.binderNumber = binderNumber;
	}

	public Long getCurrentMeterReading() {
		return currentMeterReading;
	}

	public void setCurrentMeterReading(Long currentMeterReading) {
		this.currentMeterReading = currentMeterReading;
	}

	public Long getCurrentMeterStatus() {
		return currentMeterStatus;
	}

	public void setCurrentMeterStatus(Long currentMeterStatus) {
		this.currentMeterStatus = currentMeterStatus;
	}

	public Date getCurrentReadingDate() {
		return currentReadingDate;
	}

	public void setCurrentReadingDate(Date currentReadingDate) {
		this.currentReadingDate = currentReadingDate;
	}

	public Long getCmrCycleId() {
		return cmrCycleId;
	}

	public void setCmrCycleId(Long cmrCycleId) {
		this.cmrCycleId = cmrCycleId;
	}

	public Long getFrequencyId() {
		return frequencyId;
	}

	public void setFrequencyId(Long frequencyId) {
		this.frequencyId = frequencyId;
	}

	public Long getFinancialYearId() {
		return financialYearId;
	}

	public void setFinancialYearId(Long financialYearId) {
		this.financialYearId = financialYearId;
	}

	public Long getCmrMeterId() {
		return cmrMeterId;
	}

	public void setCmrMeterId(Long cmrMeterId) {
		this.cmrMeterId = cmrMeterId;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getFileUploadPath() {
		return fileUploadPath;
	}

	public void setFileUploadPath(String fileUploadPath) {
		this.fileUploadPath = fileUploadPath;
	}

	public Long getFolioNumber() {
		return folioNumber;
	}

	public void setFolioNumber(Long folioNumber) {
		this.folioNumber = folioNumber;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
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

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Long getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Long updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getWaterSupplyZone() {
		return waterSupplyZone;
	}

	public void setWaterSupplyZone(String waterSupplyZone) {
		this.waterSupplyZone = waterSupplyZone;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_MOBILE_METER_READING", "CS_ID" };
	}
}
