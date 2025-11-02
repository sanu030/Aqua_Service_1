package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_METER_MAS_HIST")
@NamedQueries({
		@NamedQuery(name = "TbMeterMasHistEntity.countAll", query = "SELECT COUNT(x) FROM TbMeterMasHistEntity x") })
public class TbMeterMasHistEntity implements Serializable {

	private static final long serialVersionUID = 5944650805861706584L;
	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "H_METER_ID", precision = 12, scale = 0, nullable = false)
	private Long hMmMtnid;

	@Column(name = "METER_ID", precision = 12, scale = 0, nullable = false)
	private Long mmMtnid;

	@Column(name = "ORGID", precision = 12, scale = 0, nullable = true)
	private Long orgid;

	@Column(name = "MM_MTRNO")
	private String mmMtrno;

	@Column(name = "MM_MTRMAKE")
	private String mmMtrmake;

	@Column(name = "MM_OWNERSHIP")
	private Long mmOwnership;

	@Column(name = "MM_MTRCOST")
	private BigDecimal mmMtrcost;

	@Column(name = "MM_STATUS")
	private String mmStatus;

	@Column(name = "MM_AUTHORISED")
	private String mmAuthorised;

	@Column(name = "MM_METER_SIZE_ID", nullable = false)
	private Long mmMeterSizeId;

	@Column(name = "UPDATED_BY")
	private Long updatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "UPDATED_DATE")
	private Date updatedDate;

	@Column(name = "MM_MAX_READING")
	private BigDecimal maxMeterRead;

	@Column(name = "LG_IP_MAC", length = 100)
	private String lgIpMac;

	@Column(name = "LG_IP_MAC_UPD", length = 100)
	private String lgIpMacUpd;

	@Column(name = "MM_ENTRY_FLAG", length = 1) // No Use In AQUA
	private String mmEntryFlag;

	@Column(name = "MM_PORTED", length = 1) // No Use In AQUA
	private String mmPorted;

	@Column(name = "MM_BULK_ENTRY_FLAG", length = 1)
	private String mmBulkEntryFlag; // No Use In AQUA

	@Column(name = "MM_INITIAL_READING")
	private String mmInitialReading;

	@Temporal(TemporalType.TIMESTAMP) // No Use In AQUA
	@Column(name = "MM_INSTALL_DATE")
	private Date mmInstallDate;

	@Column(name = "CREATED_BY", length = 11, nullable = true)
	private Long createdBy;

	@Column(name = "CREATED_DATE", nullable = true)
	private Date createDate;

	@Column(name = "H_STATUS", length = 2, nullable = true)
	private String hStatus;
	
	@Column(name = "MM_MANUFACTURING_YEAR_ID")
	private Long manufacturingYearId;

	// ----------------------------------------------------------------------
	// CONSTRUCTOR(S)
	// ----------------------------------------------------------------------
	public TbMeterMasHistEntity() {
		super();
	}

	// ----------------------------------------------------------------------
	// GETTERS & SETTERS FOR FIELDS
	// ----------------------------------------------------------------------
	public Long gethMmMtnid() {
		return hMmMtnid;
	}

	public void sethMmMtnid(Long hMmMtnid) {
		this.hMmMtnid = hMmMtnid;
	}

	public Long getMmMtnid() {
		return mmMtnid;
	}

	public void setMmMtnid(Long mmMtnid) {
		this.mmMtnid = mmMtnid;
	}

	public Long getOrgid() {
		return orgid;
	}

	public void setOrgid(Long orgid) {
		this.orgid = orgid;
	}

	public String getMmMtrno() {
		return mmMtrno;
	}

	public void setMmMtrno(String mmMtrno) {
		this.mmMtrno = mmMtrno;
	}

	public String getMmMtrmake() {
		return mmMtrmake;
	}

	public void setMmMtrmake(String mmMtrmake) {
		this.mmMtrmake = mmMtrmake;
	}

	public Long getMmOwnership() {
		return mmOwnership;
	}

	public void setMmOwnership(Long mmOwnership) {
		this.mmOwnership = mmOwnership;
	}

	public BigDecimal getMmMtrcost() {
		return mmMtrcost;
	}

	public void setMmMtrcost(BigDecimal mmMtrcost) {
		this.mmMtrcost = mmMtrcost;
	}

	public String getMmStatus() {
		return mmStatus;
	}

	public void setMmStatus(String mmStatus) {
		this.mmStatus = mmStatus;
	}

	public String getMmAuthorised() {
		return mmAuthorised;
	}

	public void setMmAuthorised(String mmAuthorised) {
		this.mmAuthorised = mmAuthorised;
	}

	public Long getMmMeterSizeId() {
		return mmMeterSizeId;
	}

	public void setMmMeterSizeId(Long mmMeterSizeId) {
		this.mmMeterSizeId = mmMeterSizeId;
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

	public BigDecimal getMaxMeterRead() {
		return maxMeterRead;
	}

	public void setMaxMeterRead(BigDecimal maxMeterRead) {
		this.maxMeterRead = maxMeterRead;
	}

	public String getLgIpMac() {
		return lgIpMac;
	}

	public void setLgIpMac(String lgIpMac) {
		this.lgIpMac = lgIpMac;
	}

	public String getLgIpMacUpd() {
		return lgIpMacUpd;
	}

	public void setLgIpMacUpd(String lgIpMacUpd) {
		this.lgIpMacUpd = lgIpMacUpd;
	}

	public String getMmEntryFlag() {
		return mmEntryFlag;
	}

	public void setMmEntryFlag(String mmEntryFlag) {
		this.mmEntryFlag = mmEntryFlag;
	}

	public String getMmPorted() {
		return mmPorted;
	}

	public void setMmPorted(String mmPorted) {
		this.mmPorted = mmPorted;
	}

	public String getMmBulkEntryFlag() {
		return mmBulkEntryFlag;
	}

	public void setMmBulkEntryFlag(String mmBulkEntryFlag) {
		this.mmBulkEntryFlag = mmBulkEntryFlag;
	}

	public String getMmInitialReading() {
		return mmInitialReading;
	}

	public void setMmInitialReading(String mmInitialReading) {
		this.mmInitialReading = mmInitialReading;
	}

	public Date getMmInstallDate() {
		return mmInstallDate;
	}

	public void setMmInstallDate(Date mmInstallDate) {
		this.mmInstallDate = mmInstallDate;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String gethStatus() {
		return hStatus;
	}

	public void sethStatus(String hStatus) {
		this.hStatus = hStatus;
	}

	public Long getManufacturingYearId() {
		return manufacturingYearId;
	}

	public void setManufacturingYearId(Long manufacturingYearId) {
		this.manufacturingYearId = manufacturingYearId;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_METER_MAS_HIST", "H_METER_ID" };
	}
}
