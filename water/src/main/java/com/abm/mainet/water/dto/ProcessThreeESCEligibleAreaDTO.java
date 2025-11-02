package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import org.codehaus.jackson.annotate.JsonIgnore;
import org.codehaus.jackson.annotate.JsonProperty;



public class ProcessThreeESCEligibleAreaDTO implements Serializable {

    private static final long serialVersionUID = 4585417658458907659L;

    @JsonIgnore
    private Long nsconnproc2b;
    private String descOfPlan;

    private String planAuthorityNo;
    private Date dateOfApprv;
    private Double buaArea;

    private Double basementArea;

    private Double buaPlusBasement;

    private Double coveredArea;
    private Double additionalArea;

    private Double escRate;

    private Double amountPayable;

    private String receiptNo;

    private Double paymentMade;

    private Date paymentDate;

    private Double paymentBalance;

    private String comments;
    
    private String flag;
    
    @JsonIgnore
    private Long adcrId;

    @JsonIgnore
    private String isDeleted;

    @JsonProperty("aquaId")
    private String idnNo;
    
    @JsonIgnore
    private Long orgId;

    @JsonIgnore
    private Long createdBy;

    @JsonIgnore
    private Date createdDate;

    @JsonIgnore
    private Long updatedBy;

    @JsonIgnore
    private Date updatedDate;

    @JsonIgnore
    private String lgIpMac;

    @JsonIgnore
    private String lgIpMacUpd;
    
    private String uid;

    public String getDescOfPlan() {
        return descOfPlan;
    }

    public void setDescOfPlan(String descOfPlan) {
        this.descOfPlan = descOfPlan;
    }

    public Date getDateOfApprv() {
        return dateOfApprv;
    }

    public void setDateOfApprv(Date dateOfApprv) {
        this.dateOfApprv = dateOfApprv;
    }

    public Double getBuaArea() {
        return buaArea;
    }

    public void setBuaArea(Double buaArea) {
        this.buaArea = buaArea;
    }

    public Double getBasementArea() {
        return basementArea;
    }

    public void setBasementArea(Double basementArea) {
        this.basementArea = basementArea;
    }

    public Double getBuaPlusBasement() {
        return buaPlusBasement;
    }

    public void setBuaPlusBasement(Double buaPlusBasement) {
        this.buaPlusBasement = buaPlusBasement;
    }

    public Double getCoveredArea() {
        return coveredArea;
    }

    public void setCoveredArea(Double coveredArea) {
        this.coveredArea = coveredArea;
    }

    public Double getAdditionalArea() {
        return additionalArea;
    }

    public void setAdditionalArea(Double additionalArea) {
        this.additionalArea = additionalArea;
    }

    public Double getEscRate() {
        return escRate;
    }

    public void setEscRate(Double escRate) {
        this.escRate = escRate;
    }

    public Double getAmountPayable() {
        return amountPayable;
    }

    public void setAmountPayable(Double amountPayable) {
        this.amountPayable = amountPayable;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Double getPaymentBalance() {
        return paymentBalance;
    }

    public void setPaymentBalance(Double paymentBalance) {
        this.paymentBalance = paymentBalance;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Double getPaymentMade() {
        return paymentMade;
    }

    public void setPaymentMade(Double paymentMade) {
        this.paymentMade = paymentMade;
    }

    public String getPlanAuthorityNo() {
        return planAuthorityNo;
    }

    public void setPlanAuthorityNo(String planAuthorityNo) {
        this.planAuthorityNo = planAuthorityNo;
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

    public Long getNsconnproc2b() {
        return nsconnproc2b;
    }

    public void setNsconnproc2b(Long nsconnproc2b) {
        this.nsconnproc2b = nsconnproc2b;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public Long getAdcrId() {
        return adcrId;
    }

    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    }

    @Override
    public String toString() {
        return "ProcessThreeESCEligibleAreaDTO [nsconnproc2b=" + nsconnproc2b + ", descOfPlan=" + descOfPlan
                + ", planAuthorityNo=" + planAuthorityNo + ", dateOfApprv=" + dateOfApprv + ", buaArea=" + buaArea
                + ", basementArea=" + basementArea + ", buaPlusBasement=" + buaPlusBasement + ", coveredArea=" + coveredArea
                + ", additionalArea=" + additionalArea + ", escRate=" + escRate + ", amountPayable=" + amountPayable
                + ", receiptNo=" + receiptNo + ", paymentMade=" + paymentMade + ", paymentDate=" + paymentDate
                + ", paymentBalance=" + paymentBalance + ", comments=" + comments + ", flag=" + flag + ", adcrId=" + adcrId
                + ", isDeleted=" + isDeleted + ", idnNo=" + idnNo + ", orgId=" + orgId + ", createdBy=" + createdBy
                + ", createdDate=" + createdDate + ", updatedBy=" + updatedBy + ", updatedDate=" + updatedDate + ", lgIpMac="
                + lgIpMac + ", lgIpMacUpd=" + lgIpMacUpd + ", uid=" + uid + "]";
    }
    
    

}
