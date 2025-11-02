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
 * The persistent class for the tb_wt_proc4j database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_proc4j")
@NamedQuery(name = "TbWtProc4j.findAll", query = "SELECT t FROM TbWtProc4j t")
@Where(clause = "isDeleted='N'")
public class TbWtProc4j implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ABM_PROC4J_ID")
    private Long abmProc4jId;

    @Column(name = "ABM_CONN_TYPE")
    private Long abmConnType;

    @Column(name = "ABM_IDN_NO")
    private String idnNo;

    @Column(name = "ABM_N_FLAG")
    private String abmNFlag;

    @Column(name = "ABM_RC_FLAG")
    private String abmRcFlag;

    @Column(name = "ABM_T_FLAG")
    private String abmTFlag;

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
        return new String[] { "WT", "tb_wt_proc4j", "ABM_PROC4J_ID" };
    }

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