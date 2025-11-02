package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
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

@Primary @Entity
@Table(name = "TB_WT_METER_MAS_EDIT")
public class TbMeterMasEditEntity implements Serializable {
    
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "EDIT_METER_ID", nullable = false)
    private Long editMrdId;

    
    @Column(name = "METER_ID", nullable = false)
    private Long mmMtnid;

    @Column(name = "ORGID", nullable = false)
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

    @Column(name = "MM_ENTRY_FLAG", length = 1)           
    private String mmEntryFlag;

    @Column(name = "MM_PORTED", length = 1)             
    private String mmPorted;

    @Column(name = "MM_BULK_ENTRY_FLAG", length = 1)
    private String mmBulkEntryFlag;                         

    @Column(name = "MM_INITIAL_READING")
    private BigDecimal mmInitialReading;

    @Temporal(TemporalType.TIMESTAMP)               
    @Column(name = "MM_INSTALL_DATE")
    private Date mmInstallDate;

    @Column(name = "CREATED_BY", length = 11, nullable = true)
    private Long createdBy;

    @Column(name = "CREATED_DATE", nullable = true)
    private Date createDate;
    
    @Column(name = "APRVDT")
    private Date approvalDate;
    
    @Column(name = "APRVBY")
    private Long approvalBy;

    @Column(name = "APRV_FLAG")
    private String approvalStatus;
    
    @Column(name = "REMARK")
    private String remark;
    
    @Column(name = "CS_CCN")
    private String csCcn;
    
    @Column(name = "MM_MANUFACTURING_YEAR_ID")
	private Long manufacturingYearId;

    public Long getEditMrdId() {
        return editMrdId;
    }

    public Long getMmMtnid() {
        return mmMtnid;
    }

    public Long getOrgid() {
        return orgid;
    }

    public String getMmMtrno() {
        return mmMtrno;
    }

    public String getMmMtrmake() {
        return mmMtrmake;
    }

    public Long getMmOwnership() {
        return mmOwnership;
    }

    public BigDecimal getMmMtrcost() {
        return mmMtrcost;
    }

    public String getMmStatus() {
        return mmStatus;
    }

    public String getMmAuthorised() {
        return mmAuthorised;
    }

    public Long getMmMeterSizeId() {
        return mmMeterSizeId;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public BigDecimal getMaxMeterRead() {
        return maxMeterRead;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public String getMmEntryFlag() {
        return mmEntryFlag;
    }

    public String getMmPorted() {
        return mmPorted;
    }

    public String getMmBulkEntryFlag() {
        return mmBulkEntryFlag;
    }

    public BigDecimal getMmInitialReading() {
        return mmInitialReading;
    }

    public Date getMmInstallDate() {
        return mmInstallDate;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public Long getApprovalBy() {
        return approvalBy;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public String getRemark() {
        return remark;
    }

    public String getCsCcn() {
        return csCcn;
    }

    public void setEditMrdId(Long editMrdId) {
        this.editMrdId = editMrdId;
    }

    public void setMmMtnid(Long mmMtnid) {
        this.mmMtnid = mmMtnid;
    }

    public void setOrgid(Long orgid) {
        this.orgid = orgid;
    }

    public void setMmMtrno(String mmMtrno) {
        this.mmMtrno = mmMtrno;
    }

    public void setMmMtrmake(String mmMtrmake) {
        this.mmMtrmake = mmMtrmake;
    }

    public void setMmOwnership(Long mmOwnership) {
        this.mmOwnership = mmOwnership;
    }

    public void setMmMtrcost(BigDecimal mmMtrcost) {
        this.mmMtrcost = mmMtrcost;
    }

    public void setMmStatus(String mmStatus) {
        this.mmStatus = mmStatus;
    }

    public void setMmAuthorised(String mmAuthorised) {
        this.mmAuthorised = mmAuthorised;
    }

    public void setMmMeterSizeId(Long mmMeterSizeId) {
        this.mmMeterSizeId = mmMeterSizeId;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void setMaxMeterRead(BigDecimal maxMeterRead) {
        this.maxMeterRead = maxMeterRead;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public void setMmEntryFlag(String mmEntryFlag) {
        this.mmEntryFlag = mmEntryFlag;
    }

    public void setMmPorted(String mmPorted) {
        this.mmPorted = mmPorted;
    }

    public void setMmBulkEntryFlag(String mmBulkEntryFlag) {
        this.mmBulkEntryFlag = mmBulkEntryFlag;
    }

    public void setMmInitialReading(BigDecimal mmInitialReading) {
        this.mmInitialReading = mmInitialReading;
    }

    public void setMmInstallDate(Date mmInstallDate) {
        this.mmInstallDate = mmInstallDate;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    public void setApprovalBy(Long approvalBy) {
        this.approvalBy = approvalBy;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }
    
    public Long getManufacturingYearId() {
		return manufacturingYearId;
	}

	public void setManufacturingYearId(Long manufacturingYearId) {
		this.manufacturingYearId = manufacturingYearId;
	}

	public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_METER_MAS_EDIT", "EDIT_METER_ID" };
    }
    
    
}
