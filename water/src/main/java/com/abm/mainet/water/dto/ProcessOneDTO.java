package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class ProcessOneDTO implements Serializable {

    private static final long serialVersionUID = 620195778432931222L;

    private Long nsConProc1;

    private String caseFileNo;

    private String iodNo;

    private Date iodDate;

    private String ccType;

    private String ccNo;

    private Date ccDate;

    private String ocType;

    private String ocNo;
    private Date ocDate;

    private String descBuilding;

    private String idnNo;

    private String ccPortion;
    private String ocPortion;
    private String isDeleted;

    private String iodFlag;
    private String fileName;
    private Date inspectionDate;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private String applicationType;
    
    private String siteAddress; // added for NO Dues
    
    private String wardName;// added for NO Dues
    
    private Long siteStatus;// added for NO Dues

    public Long getNsConProc1() {
        return nsConProc1;
    }

    public void setNsConProc1(Long nsConProc1) {
        this.nsConProc1 = nsConProc1;
    }

    public String getCaseFileNo() {
        return caseFileNo;
    }

    public void setCaseFileNo(String caseFileNo) {
        this.caseFileNo = caseFileNo;
    }

    public String getIodNo() {
        return iodNo;
    }

    public void setIodNo(String iodNo) {
        this.iodNo = iodNo;
    }

    public Date getIodDate() {
        return iodDate;
    }

    public void setIodDate(Date iodDate) {
        this.iodDate = iodDate;
    }

    public String getCcType() {
        return ccType;
    }

    public void setCcType(String ccType) {
        this.ccType = ccType;
    }

    public String getCcNo() {
        return ccNo;
    }

    public void setCcNo(String ccNo) {
        this.ccNo = ccNo;
    }

    public Date getCcDate() {
        return ccDate;
    }

    public void setCcDate(Date ccDate) {
        this.ccDate = ccDate;
    }

    public String getOcType() {
        return ocType;
    }

    public void setOcType(String ocType) {
        this.ocType = ocType;
    }

    public String getOcNo() {
        return ocNo;
    }

    public void setOcNo(String ocNo) {
        this.ocNo = ocNo;
    }

    public Date getOcDate() {
        return ocDate;
    }

    public void setOcDate(Date ocDate) {
        this.ocDate = ocDate;
    }

    public String getDescBuilding() {
        return descBuilding;
    }

    public void setDescBuilding(String descBuilding) {
        this.descBuilding = descBuilding;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public String getCcPortion() {
        return ccPortion;
    }

    public void setCcPortion(String ccPortion) {
        this.ccPortion = ccPortion;
    }

    public String getOcPortion() {
        return ocPortion;
    }

    public void setOcPortion(String ocPortion) {
        this.ocPortion = ocPortion;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIodFlag() {
        return iodFlag;
    }

    public void setIodFlag(String iodFlag) {
        this.iodFlag = iodFlag;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Date getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(Date inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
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

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getSiteAddress() {
        return siteAddress;
    }

    public String getWardName() {
        return wardName;
    }

    public void setSiteAddress(String siteAddress) {
        this.siteAddress = siteAddress;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public Long getSiteStatus() {
        return siteStatus;
    }

    public void setSiteStatus(Long siteStatus) {
        this.siteStatus = siteStatus;
    }
    

}
