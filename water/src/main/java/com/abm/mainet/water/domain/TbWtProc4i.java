package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

/**
 * The persistent class for the tb_wt_proc4i database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_proc4i")
@NamedQuery(name = "TbWtProc4i.findAll", query = "SELECT t FROM TbWtProc4i t")
@Where(clause = "isDeleted='N'")
public class TbWtProc4i implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ABM_PROC4I_ID")
    private Long abmProc4iId;

    @Column(name = "ABM_CONNTYPE_ID")
    private Long abmConntypeId;

    @Column(name = "ABM_FILENAME")
    private String abmFilename;

    @Column(name = "ABM_IDNNO")
    private String idnNo;

    @Column(name = "ABM_ISBYSYSTEM")
    private String abmIsbysystem;

    @Column(name = "ABM_REMARK")
    private String abmRemark;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "CREATED_DATE", columnDefinition = "datetime")
    private Date createdDate;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", columnDefinition = "datetime")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC")
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_proc4i", "ABM_PROC4I_ID" };
    }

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