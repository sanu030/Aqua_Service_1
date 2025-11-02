package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_ND_AUDIT_NOTE_DETAILS")
public class NoDuesAuditNoteEntity implements Serializable {

    /**
         * 
         */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "AUDIT_ID", nullable = false)
    private Long auditId;

    @Column(name = "CCN_NO")
    private String ccnNo;

    @Column(name = "TAXID")
    private Long taxId;

    @Column(name = "CHARGE_AMT")
    private Double charges;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "APPLICATIONID")
    private String applicationId;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE")
    private Date createdDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC")
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    public Long getAuditId() {
        return auditId;
    }

    public String getCcnNo() {
        return ccnNo;
    }

    public Long getTaxId() {
        return taxId;
    }

    public Double getCharges() {
        return charges;
    }

    public String getDescription() {
        return description;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public Long getOrgId() {
        return orgId;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public void setAuditId(Long auditId) {
        this.auditId = auditId;
    }

    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }

    public void setTaxId(Long taxId) {
        this.taxId = taxId;
    }

    public void setCharges(Double charges) {
        this.charges = charges;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }
    
    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_ND_AUDIT_NOTE_DETAILS", "AUDIT_ID" };
    }
}
