package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigInteger;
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
 * The persistent class for the tb_wt_pform database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_pform")
@NamedQuery(name = "TbWtPform.findAll", query = "SELECT t FROM TbWtPform t")
public class TbWtPform implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "PFORMCOND_ID")
    private Long pformcondId;

    @Column(name = "CHECKFLAG")
    private String checkflag;

    @Column(name = "COND_NO")
    private BigInteger Long;

    @Column(name = "PFORMSLNO")
    private String pformslno;

    @Column(name = "WATER_CONN_TYPE")
    private Long waterConnType;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IDNNO")
    private String idnNo;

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
        return new String[] { "WT", "tb_wt_pform", "PFORMCOND_ID" };
    }

    public Long getPformcondId() {
        return pformcondId;
    }

    public void setPformcondId(Long pformcondId) {
        this.pformcondId = pformcondId;
    }

    public String getCheckflag() {
        return checkflag;
    }

    public void setCheckflag(String checkflag) {
        this.checkflag = checkflag;
    }

    public BigInteger getLong() {
        return Long;
    }

    public void setLong(BigInteger l) {
        Long = l;
    }

    public String getPformslno() {
        return pformslno;
    }

    public void setPformslno(String pformslno) {
        this.pformslno = pformslno;
    }

    public Long getWaterConnType() {
        return waterConnType;
    }

    public void setWaterConnType(Long waterConnType) {
        this.waterConnType = waterConnType;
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