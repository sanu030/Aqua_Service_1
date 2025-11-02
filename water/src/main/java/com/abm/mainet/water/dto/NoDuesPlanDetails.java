package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class NoDuesPlanDetails implements Serializable {


    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Long planId;
    
    private Double totalBuaArea;

    private Double totalBasementArea;

    private Double totalCoverArea;

    private Double dpLength1;

    private Double dpLength2;

    private Double dpLength3;

    private Double dpLength4;   
    private Date planDate;
    
    private String flag;
    private String paymnetDetails;
    private String sourceOfwater;
    private String applicationId;
    private String isDeleted;
    private String planNo;
    private String descOfPlan;
    private String ccNo;
    private Date ccDate;
    private String nocIssued;
    private String noDuesIssued;
    
    private Long orgId;
    private Long createdBy;
    private Long updatedBy;
    private Date createdDate;
    private Date updatedDate;
    private String lgIpMac;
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
