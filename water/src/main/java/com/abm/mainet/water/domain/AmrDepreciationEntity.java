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

@Primary
@Entity
@Table(name = "TB_WT_AMR_DEPRECIATION")
public class AmrDepreciationEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "AMR_DEP_ID", nullable = false)
    private Long amrDepId;
    @Column(name = "CS_CCN")
    private String csCcn;
    @Column(name = "REMARK")
    private String remark;
    @Column(name = "DEPRECIATION_MODE")
    private String depreciationMode;
    @Column(name = "DEPRECIATION_REASON")
    private String depreciationReason;
    @Column(name = "METER_NO")
    private String meterNo;
    @Column(name = "MTR_MAKE")
    private Long mtrMake;
    @Column(name = "MTR_SIZE")
    private Long mtrSize;
    @Column(name = "LATEST_MTR_STATUS")
    private Long latestmtrStatus;
    @Column(name = "MTR_AGE")
    private Long mtrAge;
    @Column(name = "MTR_OWNRSHIP")
    private Long mtrOwnrship;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MTR_INSTALLATION_DATE")
    private Date mtrInstallationDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MTR_INSPECTION_DATE")
    private Date mtrInspectionDate;

    @Column(name = "DEPRECIATION_COST")
    private double depreciationCost;

    @Column(name = "ORGID")
    private Long orgId;
    @Column(name = "ISDELETED")
    private String isDeleted;
    @Column(name = "LPIPMAC")
    private String lpIpMac;
    @Column(name = "LPIPMACUPD")
    private String lpIPMacUpd;
    @Column(name = "CREATED_BY")
    private Long createdBy;
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE")
    private Date createDate;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updateDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CONNECTION_DATE")
    private Date csDate;
    
    public Long getAmrDepId() {
        return amrDepId;
    }
    public String getCsCcn() {
        return csCcn;
    }
    public String getRemark() {
        return remark;
    }
    public String getDepreciationMode() {
        return depreciationMode;
    }
    public String getDepreciationReason() {
        return depreciationReason;
    }
    public String getMeterNo() {
        return meterNo;
    }
    public Long getMtrMake() {
        return mtrMake;
    }
    public Long getMtrSize() {
        return mtrSize;
    }
    public Long getLatestmtrStatus() {
        return latestmtrStatus;
    }
    public Long getMtrAge() {
        return mtrAge;
    }
    public Long getMtrOwnrship() {
        return mtrOwnrship;
    }  
    public Date getMtrInspectionDate() {
        return mtrInspectionDate;
    }
    public double getDepreciationCost() {
        return depreciationCost;
    }
    public Long getOrgId() {
        return orgId;
    }
    public String getIsDeleted() {
        return isDeleted;
    }
    public String getLpIpMac() {
        return lpIpMac;
    }
    public String getLpIPMacUpd() {
        return lpIPMacUpd;
    }
    public Long getCreatedBy() {
        return createdBy;
    }
    public Long getUpdatedBy() {
        return updatedBy;
    }
    public Date getCreateDate() {
        return createDate;
    }
    public Date getUpdateDate() {
        return updateDate;
    }
    public void setAmrDepId(Long amrDepId) {
        this.amrDepId = amrDepId;
    }
    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }
    public void setRemark(String remark) {
        this.remark = remark;
    }
    public void setDepreciationMode(String depreciationMode) {
        this.depreciationMode = depreciationMode;
    }
    public void setDepreciationReason(String depreciationReason) {
        this.depreciationReason = depreciationReason;
    }
    public void setMeterNo(String meterNo) {
        this.meterNo = meterNo;
    }
    public void setMtrMake(Long mtrMake) {
        this.mtrMake = mtrMake;
    }
    public void setMtrSize(Long mtrSize) {
        this.mtrSize = mtrSize;
    }
    public void setLatestmtrStatus(Long latestmtrStatus) {
        this.latestmtrStatus = latestmtrStatus;
    }
    public void setMtrAge(Long mtrAge) {
        this.mtrAge = mtrAge;
    }
    public void setMtrOwnrship(Long mtrOwnrship) {
        this.mtrOwnrship = mtrOwnrship;
    }
    public void setMtrInspectionDate(Date mtrInspectionDate) {
        this.mtrInspectionDate = mtrInspectionDate;
    }
    public void setDepreciationCost(double depreciationCost) {
        this.depreciationCost = depreciationCost;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }
    public void setLpIpMac(String lpIpMac) {
        this.lpIpMac = lpIpMac;
    }
    public void setLpIPMacUpd(String lpIPMacUpd) {
        this.lpIPMacUpd = lpIPMacUpd;
    }
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
    public Date getMtrInstallationDate() {
        return mtrInstallationDate;
    }
    public void setMtrInstallationDate(Date mtrInstallationDate) {
        this.mtrInstallationDate = mtrInstallationDate;
    }
    
    public Date getCsDate() {
		return csDate;
	}
	public void setCsDate(Date csDate) {
		this.csDate = csDate;
	}
	public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_AMR_DEPRECIATION", "AMR_DEP_ID" };
    }

}
