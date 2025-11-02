package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtProc3iDTO implements Serializable {

    private static final long serialVersionUID = -1515870301538741086L;

    private long abmProc3iId;

    private String abmFilename;

    private String abmIdnno;

    private String abmIsbysystem;

    private String abmRemark;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public long getAbmProc3iId() {
        return abmProc3iId;
    }

    public void setAbmProc3iId(long abmProc3iId) {
        this.abmProc3iId = abmProc3iId;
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
