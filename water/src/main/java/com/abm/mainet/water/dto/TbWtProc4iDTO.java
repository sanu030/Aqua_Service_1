package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtProc4iDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long abmProc4iId;

    private Long abmConntypeId;

    private String abmFilename;

    private String abmIdnno;

    private String abmIsbysystem;

    private String abmRemark;

    private String isDeleted;

    private String idnNo;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Long getAbmProc4iId() {
        return abmProc4iId;
    }

    public void setAbmProc4iId(Long abmProc4iId) {
        this.abmProc4iId = abmProc4iId;
    }

    public Long getAbmConntypeId() {
        return abmConntypeId;
    }

    public void setAbmConntypeId(Long abmConntypeId) {
        this.abmConntypeId = abmConntypeId;
    }

    public String getAbmFilename() {
        return abmFilename;
    }

    public void setAbmFilename(String abmFilename) {
        this.abmFilename = abmFilename;
    }

    public String getAbmIdnno() {
        return abmIdnno;
    }

    public void setAbmIdnno(String abmIdnno) {
        this.abmIdnno = abmIdnno;
    }

    public String getAbmIsbysystem() {
        return abmIsbysystem;
    }

    public void setAbmIsbysystem(String abmIsbysystem) {
        this.abmIsbysystem = abmIsbysystem;
    }

    public String getAbmRemark() {
        return abmRemark;
    }

    public void setAbmRemark(String abmRemark) {
        this.abmRemark = abmRemark;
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