package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtProc4jDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long abmProc4jId;

    private Long abmConnType;

    private String abmIdnNo;

    private String abmNFlag;

    private String abmRcFlag;

    private String abmTFlag;

    private String isDeleted;

    private String idnNo;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Long getAbmProc4jId() {
        return abmProc4jId;
    }

    public void setAbmProc4jId(Long abmProc4jId) {
        this.abmProc4jId = abmProc4jId;
    }

    public Long getAbmConnType() {
        return abmConnType;
    }

    public void setAbmConnType(Long abmConnType) {
        this.abmConnType = abmConnType;
    }

    public String getAbmIdnNo() {
        return abmIdnNo;
    }

    public void setAbmIdnNo(String abmIdnNo) {
        this.abmIdnNo = abmIdnNo;
    }

    public String getAbmNFlag() {
        return abmNFlag;
    }

    public void setAbmNFlag(String abmNFlag) {
        this.abmNFlag = abmNFlag;
    }

    public String getAbmRcFlag() {
        return abmRcFlag;
    }

    public void setAbmRcFlag(String abmRcFlag) {
        this.abmRcFlag = abmRcFlag;
    }

    public String getAbmTFlag() {
        return abmTFlag;
    }

    public void setAbmTFlag(String abmTFlag) {
        this.abmTFlag = abmTFlag;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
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

}