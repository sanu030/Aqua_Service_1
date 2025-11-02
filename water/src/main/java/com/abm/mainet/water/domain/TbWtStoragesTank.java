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
 * The persistent class for the tb_wt_storages_tank database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_storages_tank")
@NamedQuery(name = "TbWtStoragesTank.findAll", query = "SELECT t FROM TbWtStoragesTank t")
public class TbWtStoragesTank implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "STORAGES_TANK_ID")
    private Long storagesTankId;

    @Column(name = "CALCU_TYPE_FKID")
    private Long calcuTypeFkid;

    @Column(name = "DOM_OH_COMM")
    private Double domOhComm;

    @Column(name = "DOM_OH_RESI")
    private Double domOhResi;

    @Column(name = "DOM_OH_TOTAL")
    private Double domOhTotal;

    @Column(name = "DOM_SUCT_COMM")
    private Double domSuctComm;

    @Column(name = "DOM_SUCT_RESI")
    private Double domSuctResi;

    @Column(name = "DOM_SUCT_TOTAL")
    private Double domSuctTotal;

    @Column(name = "FLUSH_OH_COMM")
    private Double flushOhComm;

    @Column(name = "FLUSH_OH_RESI")
    private Double flushOhResi;

    @Column(name = "FLUSH_OH_TOTAL")
    private Double flushOhTotal;

    @Column(name = "FLUSH_SUCT_COMM")
    private Double flushSuctComm;

    @Column(name = "FLUSH_SUCT_RESI")
    private Double flushSuctResi;

    @Column(name = "FLUSH_SUCT_TOTAL")
    private Double flushSuctTotal;

    @Column(name = "HYDRO_OH_TOTAL")
    private Double hydroOhTotal;

    @Column(name = "HYDRO_SUCT_TOTAL")
    private Double hydroSuctTotal;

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
        return new String[] { "WT", "tb_wt_storages_tank", "STORAGES_TANK_ID" };
    }

    public Long getStoragesTankId() {
        return storagesTankId;
    }

    public void setStoragesTankId(Long storagesTankId) {
        this.storagesTankId = storagesTankId;
    }

    public Long getCalcuTypeFkid() {
        return calcuTypeFkid;
    }

    public void setCalcuTypeFkid(Long calcuTypeFkid) {
        this.calcuTypeFkid = calcuTypeFkid;
    }

    public Double getDomOhComm() {
        return domOhComm;
    }

    public void setDomOhComm(Double domOhComm) {
        this.domOhComm = domOhComm;
    }

    public Double getDomOhResi() {
        return domOhResi;
    }

    public void setDomOhResi(Double domOhResi) {
        this.domOhResi = domOhResi;
    }

    public Double getDomOhTotal() {
        return domOhTotal;
    }

    public void setDomOhTotal(Double domOhTotal) {
        this.domOhTotal = domOhTotal;
    }

    public Double getDomSuctComm() {
        return domSuctComm;
    }

    public void setDomSuctComm(Double domSuctComm) {
        this.domSuctComm = domSuctComm;
    }

    public Double getDomSuctResi() {
        return domSuctResi;
    }

    public void setDomSuctResi(Double domSuctResi) {
        this.domSuctResi = domSuctResi;
    }

    public Double getDomSuctTotal() {
        return domSuctTotal;
    }

    public void setDomSuctTotal(Double domSuctTotal) {
        this.domSuctTotal = domSuctTotal;
    }

    public Double getFlushOhComm() {
        return flushOhComm;
    }

    public void setFlushOhComm(Double flushOhComm) {
        this.flushOhComm = flushOhComm;
    }

    public Double getFlushOhResi() {
        return flushOhResi;
    }

    public void setFlushOhResi(Double flushOhResi) {
        this.flushOhResi = flushOhResi;
    }

    public Double getFlushOhTotal() {
        return flushOhTotal;
    }

    public void setFlushOhTotal(Double flushOhTotal) {
        this.flushOhTotal = flushOhTotal;
    }

    public Double getFlushSuctComm() {
        return flushSuctComm;
    }

    public void setFlushSuctComm(Double flushSuctComm) {
        this.flushSuctComm = flushSuctComm;
    }

    public Double getFlushSuctResi() {
        return flushSuctResi;
    }

    public void setFlushSuctResi(Double flushSuctResi) {
        this.flushSuctResi = flushSuctResi;
    }

    public Double getFlushSuctTotal() {
        return flushSuctTotal;
    }

    public void setFlushSuctTotal(Double flushSuctTotal) {
        this.flushSuctTotal = flushSuctTotal;
    }

    public Double getHydroOhTotal() {
        return hydroOhTotal;
    }

    public void setHydroOhTotal(Double hydroOhTotal) {
        this.hydroOhTotal = hydroOhTotal;
    }

    public Double getHydroSuctTotal() {
        return hydroSuctTotal;
    }

    public void setHydroSuctTotal(Double hydroSuctTotal) {
        this.hydroSuctTotal = hydroSuctTotal;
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