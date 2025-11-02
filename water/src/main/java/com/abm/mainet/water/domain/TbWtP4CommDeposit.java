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
 * The persistent class for the tb_wt_p4_comm_deposit database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_p4_comm_deposit")
@NamedQuery(name = "TbWtP4CommDeposit.findAll", query = "SELECT t FROM TbWtP4CommDeposit t")
@Where(clause = "isDeleted='N'")
public class TbWtP4CommDeposit implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "COMM_DEPOSIT_ID")
    private Long commDepositId;

    @Column(name = "CALCULATIONTYPEFKID")
    private Long calculationtypefkid;

    @Column(name = "COMM_DEPOSIT_TYPE")
    private String commDepositType;

    @Column(name = "COMM_QUNTIN_LPD")
    private Double commQuntinLpd;

    @Column(name = "COMM_RATE")
    private Double commRate;

    @Column(name = "COMM_SECURITY_DEPOSIT")
    private Double commSecurityDeposit;

    @Column(name = "COMM_WATER_CHARG_RULE")
    private Long commWaterChargRule;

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
        return new String[] { "WT", "tb_wt_p4_comm_deposit", "COMM_DEPOSIT_ID" };
    }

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