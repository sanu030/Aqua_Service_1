package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_RTS_CON_RESTORATION")
public class ConnectionRestorationEntity implements Serializable {

    /**
     * 
     */

    private static final long serialVersionUID = 1L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "CONN_REST_ID", nullable = false)
    private Long connRestId;
    @Column(name = "TAX1_AMNT")
    private BigDecimal tax1Amnt;
    @Column(name = "TAX2_AMNT")
    private BigDecimal tax2Amnt;
    @Column(name = "TAX3_AMNT")
    private BigDecimal tax3Amnt;
    @Column(name = "TAX4_AMNT")
    private BigDecimal tax4Amnt;
    @Column(name = "TAX1_ID")
    private Long tax1Id;
    @Column(name = "TAX2_ID")
    private Long tax2Id;
    @Column(name = "TAX3_ID")
    private Long tax3Id;
    @Column(name = "TAX4_ID")
    private Long tax4Id;

    @Column(name = "TAX5_ID")
    private Long tax5Id;
    @Column(name = "TAX6_ID")
    private Long tax6Id;

    @Column(name = "TAX5_AMNT")
    private BigDecimal tax5Amnt;
    @Column(name = "TAX6_AMNT")
    private BigDecimal tax6Amnt;

    @Column(name = "RESTORATION_DATE")
    private Date restorationDate;
    @Column(name = "APPROVED_BY")
    private Long approvedBy;
    @Column(name = "APPROVED_DATE")
    private Date approvedDate;

    @Column(name = "APPLICATION_ID")
    private Long applicationId;

    @Column(name = "ISDELETED")
    private String isDeleted;
    @Column(name = "ORG_ID")
    private Long orgId;
    @Column(name = "CREATED_BY")
    private Long createdBy;
    @Column(name = "CREATED_DATE")
    private Date createdDate;
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;
    @Column(name = "LG_IP_MAC")
    private String lgIpMac;
    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;
    public Long getConnRestId() {
        return connRestId;
    }
    public BigDecimal getTax1Amnt() {
        return tax1Amnt;
    }
    public BigDecimal getTax2Amnt() {
        return tax2Amnt;
    }
    public BigDecimal getTax3Amnt() {
        return tax3Amnt;
    }
    public BigDecimal getTax4Amnt() {
        return tax4Amnt;
    }
    public Long getTax1Id() {
        return tax1Id;
    }
    public Long getTax2Id() {
        return tax2Id;
    }
    public Long getTax3Id() {
        return tax3Id;
    }
    public Long getTax4Id() {
        return tax4Id;
    }
    public Long getTax5Id() {
        return tax5Id;
    }
    public Long getTax6Id() {
        return tax6Id;
    }
    public BigDecimal getTax5Amnt() {
        return tax5Amnt;
    }
    public BigDecimal getTax6Amnt() {
        return tax6Amnt;
    }
    public Date getRestorationDate() {
        return restorationDate;
    }
    public Long getApprovedBy() {
        return approvedBy;
    }
    public Date getApprovedDate() {
        return approvedDate;
    }
    public Long getApplicationId() {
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
    public Date getCreatedDate() {
        return createdDate;
    }
    public Long getUpdatedBy() {
        return updatedBy;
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
    public void setConnRestId(Long connRestId) {
        this.connRestId = connRestId;
    }
    public void setTax1Amnt(BigDecimal tax1Amnt) {
        this.tax1Amnt = tax1Amnt;
    }
    public void setTax2Amnt(BigDecimal tax2Amnt) {
        this.tax2Amnt = tax2Amnt;
    }
    public void setTax3Amnt(BigDecimal tax3Amnt) {
        this.tax3Amnt = tax3Amnt;
    }
    public void setTax4Amnt(BigDecimal tax4Amnt) {
        this.tax4Amnt = tax4Amnt;
    }
    public void setTax1Id(Long tax1Id) {
        this.tax1Id = tax1Id;
    }
    public void setTax2Id(Long tax2Id) {
        this.tax2Id = tax2Id;
    }
    public void setTax3Id(Long tax3Id) {
        this.tax3Id = tax3Id;
    }
    public void setTax4Id(Long tax4Id) {
        this.tax4Id = tax4Id;
    }
    public void setTax5Id(Long tax5Id) {
        this.tax5Id = tax5Id;
    }
    public void setTax6Id(Long tax6Id) {
        this.tax6Id = tax6Id;
    }
    public void setTax5Amnt(BigDecimal tax5Amnt) {
        this.tax5Amnt = tax5Amnt;
    }
    public void setTax6Amnt(BigDecimal tax6Amnt) {
        this.tax6Amnt = tax6Amnt;
    }
    public void setRestorationDate(Date restorationDate) {
        this.restorationDate = restorationDate;
    }
    public void setApprovedBy(Long approvedBy) {
        this.approvedBy = approvedBy;
    }
    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }
    public void setApplicationId(Long applicationId) {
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
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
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
        return new String[] { "WT", "TB_WT_RTS_CON_RESTORATION", "CONN_REST_ID" };
    }
    
}
