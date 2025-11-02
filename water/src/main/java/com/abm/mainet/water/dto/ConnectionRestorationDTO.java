package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class ConnectionRestorationDTO implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private Long connRestId;
    private BigDecimal tax1Amnt;
    private BigDecimal tax2Amnt;
    private BigDecimal tax3Amnt;
    private BigDecimal tax4Amnt;
    private BigDecimal tax5Amnt;
    private BigDecimal tax6Amnt;
    
    private Long tax1Id;
    private Long tax2Id;
    private Long tax3Id;
    private Long tax4Id;    
    private Long tax5Id;    
    private Long tax6Id; 
    
    private Date restorationDate;
    private Long approvedBy;
    private Date approvedDate;
    
    private Long applicationId;
    
    private String isDeleted;
    private Long orgId;
    private Long createdBy;
    private Date createdDate;
    private Long updatedBy;
    private Date updatedDate;
    private String lgIpMac;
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
    public BigDecimal getTax5Amnt() {
        return tax5Amnt;
    }
    public BigDecimal getTax6Amnt() {
        return tax6Amnt;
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
    public void setTax5Amnt(BigDecimal tax5Amnt) {
        this.tax5Amnt = tax5Amnt;
    }
    public void setTax6Amnt(BigDecimal tax6Amnt) {
        this.tax6Amnt = tax6Amnt;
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

}
