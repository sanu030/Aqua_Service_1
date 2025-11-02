package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtP4ResiDepositDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long residepositid;

    private Long calculationtypefkid;

    private Double resiSecurityDeposit;

    private Long resiWaterChargRule;

    private String resiquntinlpd;

    private Double resirate;

    private String isDeleted;

    private String idnNo;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Long getResidepositid() {
        return residepositid;
    }

    public void setResidepositid(Long residepositid) {
        this.residepositid = residepositid;
    }

    public Long getCalculationtypefkid() {
        return calculationtypefkid;
    }

    public void setCalculationtypefkid(Long calculationtypefkid) {
        this.calculationtypefkid = calculationtypefkid;
    }

    public Double getResiSecurityDeposit() {
        return resiSecurityDeposit;
    }

    public void setResiSecurityDeposit(Double resiSecurityDeposit) {
        this.resiSecurityDeposit = resiSecurityDeposit;
    }

    public Long getResiWaterChargRule() {
        return resiWaterChargRule;
    }

    public void setResiWaterChargRule(Long resiWaterChargRule) {
        this.resiWaterChargRule = resiWaterChargRule;
    }

    public String getResiquntinlpd() {
        return resiquntinlpd;
    }

    public void setResiquntinlpd(String resiquntinlpd) {
        this.resiquntinlpd = resiquntinlpd;
    }

    public Double getResirate() {
        return resirate;
    }

    public void setResirate(Double resirate) {
        this.resirate = resirate;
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