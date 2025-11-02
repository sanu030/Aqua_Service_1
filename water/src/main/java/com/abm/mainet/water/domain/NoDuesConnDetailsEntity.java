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
@Table(name = "TB_WT_NODUES_CONN_DETAILS")
public class NoDuesConnDetailsEntity implements Serializable{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "NODUESCONN_ID", nullable = false)
    private Long noDuesConId;
    
    @Column(name = "CCN_NO")
    private String ccnNo;
    
    @Column(name = "CON_SIZE")
    private String conSize;
    
    @Column(name = "NO_OF_CONN")
    private String noOfConn;
    
    @Column(name = "FLAG")
    private String flag;
    
    @Column(name = "APM_APPLICATION_ID")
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

    public Long getNoDuesConId() {
        return noDuesConId;
    }

    public void setNoDuesConId(Long noDuesConId) {
        this.noDuesConId = noDuesConId;
    }

    public String getCcnNo() {
        return ccnNo;
    }

    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }

    public String getConSize() {
        return conSize;
    }

    public void setConSize(String conSize) {
        this.conSize = conSize;
    }

    public String getNoOfConn() {
        return noOfConn;
    }

    public void setNoOfConn(String noOfConn) {
        this.noOfConn = noOfConn;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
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

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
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
    
    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_NODUES_CONN_DETAILS", "NODUESCONN_ID" };
    }
}
