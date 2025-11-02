package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class AmrDepreciationDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Long amrDepId;
    private String csCcn;
    private String remark;
    private String depreciationMode;
    private String depreciationReason;

    private String meterNo;
    private Long mtrMake;
    private Long mtrSize;
    private Long latestmtrStatus;
    private Long mtrAge;
    private Long mtrOwnrship;

    private Date mtrInstallationDate;
    private Date mtrInspectionDate;

    private double depreciationCost;
    
    private Long locId;
    private String refNo;
    
    private String csMobNo;
    private String csEmailId;
    private String csName;
    private String billNo;
    private String billId;

    private Long orgId;
    private String isDeleted;
    private String lpIpMac;
    private String lpIPMacUpd;
    private Long createdBy;
    private Long updatedBy;
    private Date createDate;
    private Date updateDate;
    private Date csDate;
    private List<Object[]> meterHistory;
    private Date previousMeterDate;
    
    public Long getAmrDepId() {
        return amrDepId;
    }

    public String getCsCcn() {
        return csCcn;
    }

    public String getRemark() {
        return remark;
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

    public Date getMtrInstallationDate() {
        return mtrInstallationDate;
    }

    public Date getMtrInspectionDate() {
        return mtrInspectionDate;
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

    public void setMtrInstallationDate(Date mtrInstallationDate) {
        this.mtrInstallationDate = mtrInstallationDate;
    }

    public void setMtrInspectionDate(Date mtrInspectionDate) {
        this.mtrInspectionDate = mtrInspectionDate;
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

    public double getDepreciationCost() {
        return depreciationCost;
    }

    public void setDepreciationCost(double depreciationCost) {
        this.depreciationCost = depreciationCost;
    }

    public String getDepreciationMode() {
        return depreciationMode;
    }

    public String getDepreciationReason() {
        return depreciationReason;
    }

    public void setDepreciationMode(String depreciationMode) {
        this.depreciationMode = depreciationMode;
    }

    public void setDepreciationReason(String depreciationReason) {
        this.depreciationReason = depreciationReason;
    }

    public Long getLocId() {
        return locId;
    }

    public void setLocId(Long locId) {
        this.locId = locId;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }

    public String getCsMobNo() {
        return csMobNo;
    }

    public String getCsEmailId() {
        return csEmailId;
    }

    public String getCsName() {
        return csName;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setCsMobNo(String csMobNo) {
        this.csMobNo = csMobNo;
    }

    public void setCsEmailId(String csEmailId) {
        this.csEmailId = csEmailId;
    }

    public void setCsName(String csName) {
        this.csName = csName;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

	public Date getCsDate() {
		return csDate;
	}

	public void setCsDate(Date csDate) {
		this.csDate = csDate;
	}

	public List<Object[]> getMeterHistory() {
		return meterHistory;
	}

	public void setMeterHistory(List<Object[]> meterHistory) {
		this.meterHistory = meterHistory;
	}

	public Date getPreviousMeterDate() {
		return previousMeterDate;
	}

	public void setPreviousMeterDate(Date previousMeterDate) {
		this.previousMeterDate = previousMeterDate;
	}
	
    
}
