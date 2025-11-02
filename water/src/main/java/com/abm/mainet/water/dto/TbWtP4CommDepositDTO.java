package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtP4CommDepositDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long commDepositId;

    private Long calculationtypefkid;

    private String commDepositType;

    private Double commQuntinLpd;

    private Double commRate;

    private Double commSecurityDeposit;

    private Long commWaterChargRule;

    private String isDeleted;

    private String idnNo;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Long getCommDepositId() {
        return commDepositId;
    }

    public void setCommDepositId(Long commDepositId) {
        this.commDepositId = commDepositId;
    }

    public Long getCalculationtypefkid() {
        return calculationtypefkid;
    }

    public void setCalculationtypefkid(Long calculationtypefkid) {
        this.calculationtypefkid = calculationtypefkid;
    }

    public String getCommDepositType() {
        return commDepositType;
    }

    public void setCommDepositType(String commDepositType) {
        this.commDepositType = commDepositType;
    }

    public Double getCommQuntinLpd() {
        return commQuntinLpd;
    }

    public void setCommQuntinLpd(Double commQuntinLpd) {
        this.commQuntinLpd = commQuntinLpd;
    }

    public Double getCommRate() {
        return commRate;
    }

    public void setCommRate(Double commRate) {
        this.commRate = commRate;
    }

    public Double getCommSecurityDeposit() {
        return commSecurityDeposit;
    }

    public void setCommSecurityDeposit(Double commSecurityDeposit) {
        this.commSecurityDeposit = commSecurityDeposit;
    }

    public Long getCommWaterChargRule() {
        return commWaterChargRule;
    }

    public void setCommWaterChargRule(Long commWaterChargRule) {
        this.commWaterChargRule = commWaterChargRule;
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