package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class ProcessTwoMasDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 2344031295849384891L;

    private Long heNocId;

    private String heNocNo;

    private Date heNocDate;

    private String tempheDate;

    private String revalidationNoc;

    private String isDeleted;

    private String idnNo;

    private String extraDetails;
    private String supZone;
    private String manuallyCalculated;
    private String processFlag;
    private String fileName;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Long getHeNocId() {
        return heNocId;
    }

    public void setHeNocId(Long heNocId) {
        this.heNocId = heNocId;
    }

    public String getHeNocNo() {
        return heNocNo;
    }

    public void setHeNocNo(String heNocNo) {
        this.heNocNo = heNocNo;
    }

    public Date getHeNocDate() {
        return heNocDate;
    }

    public void setHeNocDate(Date heNocDate) {
        this.heNocDate = heNocDate;
    }

    public String getRevalidationNoc() {
        return revalidationNoc;
    }

    public void setRevalidationNoc(String revalidationNoc) {
        this.revalidationNoc = revalidationNoc;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getExtraDetails() {
        return extraDetails;
    }

    public void setExtraDetails(String extraDetails) {
        this.extraDetails = extraDetails;
    }

    public String getSupZone() {
        return supZone;
    }

    public void setSupZone(String supZone) {
        this.supZone = supZone;
    }

    public String getManuallyCalculated() {
        return manuallyCalculated;
    }

    public void setManuallyCalculated(String manuallyCalculated) {
        this.manuallyCalculated = manuallyCalculated;
    }

    public String getProcessFlag() {
        return processFlag;
    }

    public void setProcessFlag(String processFlag) {
        this.processFlag = processFlag;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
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

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public String getTempheDate() {
        return tempheDate;
    }

    public void setTempheDate(String tempheDate) {
        this.tempheDate = tempheDate;
    }

}
