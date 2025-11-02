package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class ProcessThreeEligibilityDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1266716880649434144L;
    private Long eligibilityId;
    private Date endorsmentDate;

    private Date planDate;

    private String portionCC;

    private String portionWaterSupply;

    private String portionSupplyDesign;

    private String isDeleted;

    private String idnNo;
    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Date getEndorsmentDate() {
        return endorsmentDate;
    }

    public void setEndorsmentDate(Date endorsmentDate) {
        this.endorsmentDate = endorsmentDate;
    }

    public Date getPlanDate() {
        return planDate;
    }

    public void setPlanDate(Date planDate) {
        this.planDate = planDate;
    }

    public String getPortionCC() {
        return portionCC;
    }

    public void setPortionCC(String portionCC) {
        this.portionCC = portionCC;
    }

    public String getPortionWaterSupply() {
        return portionWaterSupply;
    }

    public void setPortionWaterSupply(String portionWaterSupply) {
        this.portionWaterSupply = portionWaterSupply;
    }

    public String getPortionSupplyDesign() {
        return portionSupplyDesign;
    }

    public void setPortionSupplyDesign(String portionSupplyDesign) {
        this.portionSupplyDesign = portionSupplyDesign;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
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

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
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

    public Long getEligibilityId() {
        return eligibilityId;
    }

    public void setEligibilityId(Long eligibilityId) {
        this.eligibilityId = eligibilityId;
    }

}
