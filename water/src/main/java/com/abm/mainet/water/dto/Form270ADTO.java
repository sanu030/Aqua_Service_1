package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class Form270ADTO implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = -4755051706057967847L;
    
    private Long formId;
    private String premise;
    private String premiseDescription;
    private String ward;
    private String wardNo;
    private String sacNo;
    private String applicantName;
    private String natureOfOccupncy;
    private String remark1;
    private String remark2;
    private String condition1;
    private String condition2;
    private String pformNo;
    private String pformDate;
    private Double OHDomTank;
    private Double OHFlushTank;
    private Double UGDomTank;
    private Double UGFlushTank;
    private String referenceNo;
    private String ccn;
    
    private Long orgId;
    private String isDeleted;
    private String lpIpMac;
    private String lpIPMacUpd;
    private Long createdBy;
    private Long updatedBy;
    private Date createDate;
    private Date updateDate;
    
    
    public Long getFormId() {
        return formId;
    }
    public void setFormId(Long formId) {
        this.formId = formId;
    }
    public String getPremise() {
        return premise;
    }
    public void setPremise(String premise) {
        this.premise = premise;
    }
    public String getPremiseDescription() {
        return premiseDescription;
    }
    public void setPremiseDescription(String premiseDescription) {
        this.premiseDescription = premiseDescription;
    }
    public String getWard() {
        return ward;
    }
    public void setWard(String ward) {
        this.ward = ward;
    }
    public String getWardNo() {
        return wardNo;
    }
    public void setWardNo(String wardNo) {
        this.wardNo = wardNo;
    }
    public String getSacNo() {
        return sacNo;
    }
    public void setSacNo(String sacNo) {
        this.sacNo = sacNo;
    }
    public String getApplicantName() {
        return applicantName;
    }
    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }
    public String getNatureOfOccupncy() {
        return natureOfOccupncy;
    }
    public void setNatureOfOccupncy(String natureOfOccupncy) {
        this.natureOfOccupncy = natureOfOccupncy;
    }
    public String getRemark1() {
        return remark1;
    }
    public void setRemark1(String remark1) {
        this.remark1 = remark1;
    }
    public String getRemark2() {
        return remark2;
    }
    public void setRemark2(String remark2) {
        this.remark2 = remark2;
    }
    public String getCondition1() {
        return condition1;
    }
    public void setCondition1(String condition1) {
        this.condition1 = condition1;
    }
    public String getCondition2() {
        return condition2;
    }
    public void setCondition2(String condition2) {
        this.condition2 = condition2;
    }
    public String getPformNo() {
        return pformNo;
    }
    public void setPformNo(String pformNo) {
        this.pformNo = pformNo;
    }
    public String getPformDate() {
        return pformDate;
    }
    public void setPformDate(String pformDate) {
        this.pformDate = pformDate;
    }
    public Double getOHDomTank() {
        return OHDomTank;
    }
    public void setOHDomTank(Double oHDomTank) {
        OHDomTank = oHDomTank;
    }
    public Double getOHFlushTank() {
        return OHFlushTank;
    }
    public void setOHFlushTank(Double oHFlushTank) {
        OHFlushTank = oHFlushTank;
    }
    public Double getUGDomTank() {
        return UGDomTank;
    }
    public void setUGDomTank(Double uGDomTank) {
        UGDomTank = uGDomTank;
    }
    public Double getUGFlushTank() {
        return UGFlushTank;
    }
    public void setUGFlushTank(Double uGFlushTank) {
        UGFlushTank = uGFlushTank;
    }
    public String getReferenceNo() {
        return referenceNo;
    }
    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }
    public String getIsDeleted() {
        return isDeleted;
    }
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }
    public String getLpIpMac() {
        return lpIpMac;
    }
    public void setLpIpMac(String lpIpMac) {
        this.lpIpMac = lpIpMac;
    }
    public String getLpIPMacUpd() {
        return lpIPMacUpd;
    }
    public void setLpIPMacUpd(String lpIPMacUpd) {
        this.lpIPMacUpd = lpIPMacUpd;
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
    public Date getCreateDate() {
        return createDate;
    }
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
    public Date getUpdateDate() {
        return updateDate;
    }
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
    public Long getOrgId() {
        return orgId;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
    public String getCcn() {
        return ccn;
    }
    public void setCcn(String ccn) {
        this.ccn = ccn;
    }

}
