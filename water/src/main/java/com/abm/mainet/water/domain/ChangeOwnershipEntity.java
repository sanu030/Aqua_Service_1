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
@Table(name = "TB_WT_RTS_CHNG_OWNERSHIP")
public class ChangeOwnershipEntity implements Serializable {
    
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "COWNRSHIP_ID", nullable = false)
    private Long changeOwnrshpId;
    
    @Column(name = "PRIOR2001_AMNT")
    private BigDecimal prior2001Amnt;
    @Column(name = "AFTER2001_AMNT")
    private BigDecimal after2001Amnt;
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
    
    @Column(name = "CS_CCN")
    private String csCcn; 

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
    
    
    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_RTS_CHNG_OWNERSHIP", "COWNRSHIP_ID" };
    }
    
    public Long getChangeOwnrshpId() {
        return changeOwnrshpId;
    }
    public BigDecimal getPrior2001Amnt() {
        return prior2001Amnt;
    }
    public BigDecimal getAfter2001Amnt() {
        return after2001Amnt;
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
    public String getCsCcn() {
        return csCcn;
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
    public void setChangeOwnrshpId(Long changeOwnrshpId) {
        this.changeOwnrshpId = changeOwnrshpId;
    }
    public void setPrior2001Amnt(BigDecimal prior2001Amnt) {
        this.prior2001Amnt = prior2001Amnt;
    }
    public void setAfter2001Amnt(BigDecimal after2001Amnt) {
        this.after2001Amnt = after2001Amnt;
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
    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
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
