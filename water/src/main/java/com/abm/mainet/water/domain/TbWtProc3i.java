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
import org.springframework.context.annotation.Primary;

/**
 * The persistent class for the tb_wt_proc3i database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_proc3i")
@NamedQuery(name = "TbWtProc3i.findAll", query = "SELECT t FROM TbWtProc3i t")
public class TbWtProc3i implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ABM_PROC3I_ID", precision = 12, scale = 0, nullable = false)
    private long abmProc3iId;

    @Column(name = "ABM_FILENAME")
    private String abmFilename;

    @Column(name = "ABM_IDNNO")
    private String abmIdnno;

    @Column(name = "ABM_ISBYSYSTEM")
    private String abmIsbysystem;

    @Column(name = "ABM_REMARK")
    private String abmRemark;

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
        return new String[] { "WT", "tb_wt_proc3i", "ABM_PROC3I_ID" };
    }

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