package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Form32DTO implements Serializable{
    /**
     * 
     */
    private static final long serialVersionUID = -905579491753382209L;
    
    private Long form32Id;
    private String compRateCode;
    private String compRequirement;
    private String proRateCode;
    private String proRequirement;
    private String connToTank;
    private String floor;
    private String enhancedRateApplicable;
    private String connGrantedFrom;
    private String builtupAreaRes;
    private String builtupAreaNonRes;
    private String secuReceiptNo;
    private String meterReceiptNo;
    private String otherReceiptNo;
    private String connGrantOn;
    private String ccnLinks;
    private String remark1;
    private String remark2;
    private List<Form32DetDTO> form32DetList = new ArrayList<>();
    
    private String refNo;
    private Long applcationId;
    private Long csId;
    private Long orgId;
    private String isDeleted;
    private String lpIpMac;
    private String lpIPMacUpd;
    private Long createdBy;
    private Long updatedBy;
    private Date createDate;
    private Date updateDate;
    
    
    public Form32DTO() {
        super();
    }
    
    public Long getForm32Id() {
        return form32Id;
    }
    public void setForm32Id(Long form32Id) {
        this.form32Id = form32Id;
    }
    public String getCompRateCode() {
        return compRateCode;
    }
    public void setCompRateCode(String compRateCode) {
        this.compRateCode = compRateCode;
    }
    public String getCompRequirement() {
        return compRequirement;
    }
    public void setCompRequirement(String compRequirement) {
        this.compRequirement = compRequirement;
    }
    public String getProRateCode() {
        return proRateCode;
    }
    public void setProRateCode(String proRateCode) {
        this.proRateCode = proRateCode;
    }
    public String getProRequirement() {
        return proRequirement;
    }
    public void setProRequirement(String proRequirement) {
        this.proRequirement = proRequirement;
    }
    public String getConnToTank() {
        return connToTank;
    }
    public void setConnToTank(String connToTank) {
        this.connToTank = connToTank;
    }
    public String getFloor() {
        return floor;
    }
    public void setFloor(String floor) {
        this.floor = floor;
    }
    public String getEnhancedRateApplicable() {
        return enhancedRateApplicable;
    }
    public void setEnhancedRateApplicable(String enhancedRateApplicable) {
        this.enhancedRateApplicable = enhancedRateApplicable;
    }
    public String getConnGrantedFrom() {
        return connGrantedFrom;
    }
    public void setConnGrantedFrom(String connGrantedFrom) {
        this.connGrantedFrom = connGrantedFrom;
    }
    public String getBuiltupAreaRes() {
        return builtupAreaRes;
    }
    public void setBuiltupAreaRes(String builtupAreaRes) {
        this.builtupAreaRes = builtupAreaRes;
    }
    public String getBuiltupAreaNonRes() {
        return builtupAreaNonRes;
    }
    public void setBuiltupAreaNonRes(String builtupAreaNonRes) {
        this.builtupAreaNonRes = builtupAreaNonRes;
    }
    public String getSecuReceiptNo() {
        return secuReceiptNo;
    }
    public void setSecuReceiptNo(String secuReceiptNo) {
        this.secuReceiptNo = secuReceiptNo;
    }
    public String getMeterReceiptNo() {
        return meterReceiptNo;
    }
    public void setMeterReceiptNo(String meterReceiptNo) {
        this.meterReceiptNo = meterReceiptNo;
    }
    public String getOtherReceiptNo() {
        return otherReceiptNo;
    }
    public void setOtherReceiptNo(String otherReceiptNo) {
        this.otherReceiptNo = otherReceiptNo;
    }
    
    public String getRefNo() {
        return refNo;
    }
    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }
    public Long getApplcationId() {
        return applcationId;
    }
    public void setApplcationId(Long applcationId) {
        this.applcationId = applcationId;
    }
    public Long getCsId() {
        return csId;
    }
    public void setCsId(Long csId) {
        this.csId = csId;
    }
    public Long getOrgId() {
        return orgId;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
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
    public String getCcnLinks() {
        return ccnLinks;
    }
    public void setCcnLinks(String ccnLinks) {
        this.ccnLinks = ccnLinks;
    }
    public String getConnGrantOn() {
        return connGrantOn;
    }
    public void setConnGrantOn(String connGrantOn) {
        this.connGrantOn = connGrantOn;
    }
    public List<Form32DetDTO> getForm32DetList() {
        return form32DetList;
    }
    public void setForm32DetList(List<Form32DetDTO> form32DetList) {
        this.form32DetList = form32DetList;
    }

    public String getRemark1() {
        return remark1;
    }

    public String getRemark2() {
        return remark2;
    }

    public void setRemark1(String remark1) {
        this.remark1 = remark1;
    }

    public void setRemark2(String remark2) {
        this.remark2 = remark2;
    }
    
    
}
