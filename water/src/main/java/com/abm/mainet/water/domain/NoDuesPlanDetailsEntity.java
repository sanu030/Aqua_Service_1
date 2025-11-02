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
@Table(name = "TB_WT_NODUES_PLAN_DETAILS")
public class NoDuesPlanDetailsEntity implements Serializable{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "PLAN_ID", nullable = false)
    private Long planId;

    @Column(name = "TOTALBUA")
    private Double totalBuaArea;

    @Column(name = "BASEMENT")
    private Double totalBasementArea;

    @Column(name = "TOTALCOVERED")
    private Double totalCoverArea;

    @Column(name = "DP_LENGTH1")
    private Double dpLength1;

    @Column(name = "DP_LENGTH2")
    private Double dpLength2;

    @Column(name = "DP_LENGTH3")
    private Double dpLength3;

    @Column(name = "DP_LENGTH4")
    private Double dpLength4;
    
    @Column(name = "PLAN_DATE")
    private Date planDate;

    @Column(name = "FLAG")
    private String flag;
    
    @Column(name = "PAYMENT_DETAILS")
    private String paymnetDetails;
    
    @Column(name = "SOURCE_OF_WATER")
    private String sourceOfwater;

    @Column(name = "APM_APPLICATION_ID")
    private String applicationId;
    
    @Column(name = "ISDELETED")
    private String isDeleted;
    
    @Column(name = "PLAN_NO")
    private String planNo;
    
    @Column(name = "DESCRPLAN")
    private String descOfPlan;
    
    @Column(name = "CC_NO")
    private String ccNo;
    
    @Column(name = "CC_DATE")
    private Date ccDate;
    
    @Column(name = "NOC_ISSUED")
    private String nocIssued;
    
    @Column(name = "NO_DUES_ISSUED")
    private String noDuesIssued;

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

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public Double getTotalBuaArea() {
        return totalBuaArea;
    }

    public void setTotalBuaArea(Double totalBuaArea) {
        this.totalBuaArea = totalBuaArea;
    }

    public Double getTotalBasementArea() {
        return totalBasementArea;
    }

    public void setTotalBasementArea(Double totalBasementArea) {
        this.totalBasementArea = totalBasementArea;
    }

    public Double getTotalCoverArea() {
        return totalCoverArea;
    }

    public void setTotalCoverArea(Double totalCoverArea) {
        this.totalCoverArea = totalCoverArea;
    }

    public Double getDpLength1() {
        return dpLength1;
    }

    public void setDpLength1(Double dpLength1) {
        this.dpLength1 = dpLength1;
    }

    public Double getDpLength2() {
        return dpLength2;
    }

    public void setDpLength2(Double dpLength2) {
        this.dpLength2 = dpLength2;
    }

    public Double getDpLength3() {
        return dpLength3;
    }

    public void setDpLength3(Double dpLength3) {
        this.dpLength3 = dpLength3;
    }

    public Double getDpLength4() {
        return dpLength4;
    }

    public void setDpLength4(Double dpLength4) {
        this.dpLength4 = dpLength4;
    }

    public Date getPlanDate() {
        return planDate;
    }

    public void setPlanDate(Date planDate) {
        this.planDate = planDate;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getPaymnetDetails() {
        return paymnetDetails;
    }

    public void setPaymnetDetails(String paymnetDetails) {
        this.paymnetDetails = paymnetDetails;
    }

    public String getSourceOfwater() {
        return sourceOfwater;
    }

    public void setSourceOfwater(String sourceOfwater) {
        this.sourceOfwater = sourceOfwater;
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

    public String getPlanNo() {
        return planNo;
    }

    public void setPlanNo(String planNo) {
        this.planNo = planNo;
    }

    public String getDescOfPlan() {
        return descOfPlan;
    }

    public void setDescOfPlan(String descOfPlan) {
        this.descOfPlan = descOfPlan;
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

        return new String[] { "WT", "TB_WT_NODUES_PLAN_DETAILS", "PLAN_ID" };
    }

    public String getCcNo() {
        return ccNo;
    }

    public Date getCcDate() {
        return ccDate;
    }

    public String getNocIssued() {
        return nocIssued;
    }

    public String getNoDuesIssued() {
        return noDuesIssued;
    }

    public void setCcNo(String ccNo) {
        this.ccNo = ccNo;
    }

    public void setCcDate(Date ccDate) {
        this.ccDate = ccDate;
    }

    public void setNocIssued(String nocIssued) {
        this.nocIssued = nocIssued;
    }

    public void setNoDuesIssued(String noDuesIssued) {
        this.noDuesIssued = noDuesIssued;
    }
    

}
