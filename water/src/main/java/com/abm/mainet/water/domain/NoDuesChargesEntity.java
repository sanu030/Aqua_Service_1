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
@Table(name = "TB_WT_ND_CHARGE_DETAILS")
public class NoDuesChargesEntity implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ND_CHARGE_ID", nullable = false)
    private Long cnCutOffId;
    
    @Column(name = "CCN_NO")
    private String ccnNo;
    
    @Column(name = "CON_SIZE")
    private String conSize;
    
    @Column(name = "NO_OF_CONN")
    private String noOfConn;
    
    @Column(name = "FLAG")
    private String flag;
    
    @Column(name = "CUT_CHARGE")
    private Double cutCharge;
    
    @Column(name = "MTR_REMOVAL_CHRGE")
    private Double mtrRemovalChrge;
    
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

    public Long getCnCutOffId() {
        return cnCutOffId;
    }

    public String getCcnNo() {
        return ccnNo;
    }

    public String getConSize() {
        return conSize;
    }

    public String getNoOfConn() {
        return noOfConn;
    }

    public String getFlag() {
        return flag;
    }

    public Double getCutCharge() {
        return cutCharge;
    }

    public Double getMtrRemovalChrge() {
        return mtrRemovalChrge;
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

    public void setCnCutOffId(Long cnCutOffId) {
        this.cnCutOffId = cnCutOffId;
    }

    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }

    public void setConSize(String conSize) {
        this.conSize = conSize;
    }

    public void setNoOfConn(String noOfConn) {
        this.noOfConn = noOfConn;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public void setCutCharge(Double cutCharge) {
        this.cutCharge = cutCharge;
    }

    public void setMtrRemovalChrge(Double mtrRemovalChrge) {
        this.mtrRemovalChrge = mtrRemovalChrge;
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
        return new String[] { "WT", "TB_WT_ND_CHARGE_DETAILS", "ND_CHARGE_ID" };
    }

}
