package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * The persistent class for the tb_wt_storages_tank database table.
 * 
 */
public class TbWtStoragesTankDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long storagesTankId;

    private Long calcuTypeFkid;

    private Double domOhComm;

    private Double domOhResi;

    private Double domOhTotal;

    private Double domSuctComm;

    private Double domSuctResi;

    private Double domSuctTotal;

    private Double flushOhComm;

    private Double flushOhResi;

    private Double flushOhTotal;

    private Double flushSuctComm;

    private Double flushSuctResi;

    private Double flushSuctTotal;

    private Double hydroOhTotal;

    private Double hydroSuctTotal;

    private String isDeleted;

    private String idnNo;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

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