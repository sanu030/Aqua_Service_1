package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

/**
 * The persistent class for the tb_wt_p3_eligibility database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_p3_eligibility")
@NamedQuery(name = "TbWtP3Eligibility.findAll", query = "SELECT t FROM TbWtP3Eligibility t")
@Where(clause = "isDeleted='N'")
public class TbWtP3Eligibility implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ELIGIBILITY_ID", precision = 12, scale = 0, nullable = false)
    private Long eligibilityId;

    @Column(name = "LATEST_CC_DATE")
    private Date endorsmentDate;

    @Column(name = "APPROVED_PLAN_DATE")
    private Date planDate;

    @Column(name = "STRUCT_ENDORSED")
    private String portionCC;

    @Column(name = "STRUCT_WATER_SUPPLY")
    private String portionWaterSupply;
    @Column(name = "STRUCT_DESIGNED")
    private String portionSupplyDesign;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IDNNO")
    private String idnNo;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "CREATED_DATE", columnDefinition = "datetime")
    private Date createdDate;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", columnDefinition = "datetime")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC")
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_P3_ELIGIBILITY",
                "ELIGIBILITY_ID" };
    }

    public Long getEligibilityId() {
        return eligibilityId;
    }

    public void setEligibilityId(Long eligibilityId) {
        this.eligibilityId = eligibilityId;
    }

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

    public String getPortionCC() {
        return portionCC;
    }

    public void setPortionCC(String portionCC) {
        this.portionCC = portionCC;
    }

}