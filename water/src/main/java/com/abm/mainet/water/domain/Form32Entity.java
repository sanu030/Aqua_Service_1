package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "TB_WT_FORM_32")
public class Form32Entity implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = 4861457271096776025L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "form32Id", nullable = false)
    private Long form32Id;
    
    @Column(name = "compRateCode")
    private String compRateCode;
    
    @Column(name = "compRequirement")
    private String compRequirement;
    
    @Column(name = "proRateCode")
    private String proRateCode;
    
    @Column(name = "proRequirement")
    private String proRequirement;
    
    @Column(name = "connToTank")
    private String connToTank;
    
    @Column(name = "floor")
    private String floor;
    
    @Column(name = "enhancedRateApplicable")
    private String enhancedRateApplicable;
    
    @Column(name = "connGrantedFrom")
    private String connGrantedFrom;
    
    @Column(name = "builtupAreaRes")
    private String builtupAreaRes;
    
    @Column(name = "builtupAreaNonRes")
    private String builtupAreaNonRes;
    
    @Column(name = "secuReceiptNo")
    private String secuReceiptNo;
    
    @Column(name = "meterReceiptNo")
    private String meterReceiptNo;
    
    @Column(name = "otherReceiptNo")
    private String otherReceiptNo;
    
    @Column(name = "connGrantOn")
    private String connGrantOn;
    
    @Column(name = "ccnLinks")
    private String ccnLinks;
    
    @Column(name = "REMARK1")
    private String remark1;
    
    @Column(name = "REMARK2")
    private String remark2;
    
    @JsonIgnore
    @OneToMany(mappedBy = "form32", cascade = CascadeType.ALL, fetch = FetchType.EAGER )
    private List<Form32DetEntity> form32DetList = new ArrayList<>();
    
    @Column(name = "refNo")
    private String refNo;
    
    @Column(name = "applcationId")
    private Long applcationId;
    
    @Column(name = "csId")
    private Long csId;
    
    @Column(name = "ORGID")
    private Long orgId;
    
    @Column(name = "isDeleted")
    private String isDeleted;
    
    @Column(name = "LG_IP_MAC")
    private String lpIpMac;
    
    @Column(name = "LG_IP_MAC_UPD")
    private String lpIPMacUpd;
    
    @Column(name = "CREATED_BY")
    private Long createdBy;
    
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE", nullable = false)
    private Date createDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updateDate;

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

    public String getConnGrantOn() {
        return connGrantOn;
    }

    public void setConnGrantOn(String connGrantOn) {
        this.connGrantOn = connGrantOn;
    }

    public String getCcnLinks() {
        return ccnLinks;
    }

    public void setCcnLinks(String ccnLinks) {
        this.ccnLinks = ccnLinks;
    }

    public List<Form32DetEntity> getForm32DetList() {
        return form32DetList;
    }

    public void setForm32DetList(List<Form32DetEntity> form32DetList) {
        this.form32DetList = form32DetList;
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
    
    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_FORM_32", "form32Id" };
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
