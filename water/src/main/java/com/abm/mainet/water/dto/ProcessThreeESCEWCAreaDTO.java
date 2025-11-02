package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import org.codehaus.jackson.annotate.JsonIgnore;
import org.codehaus.jackson.annotate.JsonProperty;


public class ProcessThreeESCEWCAreaDTO implements Serializable {

    private static final long serialVersionUID = -306095891793883058L;

    @JsonIgnore
    private Long nsconnescewcpk;
    private String descOfPlan;
    private Date dateOfApprv;
    private Double resBuaArea;

    private Double resBasementArea;

    private Double resCoveredArea;
    private Double resEligibleArea;

    private Double resEwcRate;
    
    private Double escRate;

    private Double resEwcAmountPayable;

    private Double comBuaArea;

    private Double comBasementArea;

    private Double comCoveredArea;
    private Double comEligibleArea;

    private Double comEwcRate;

    private Double comEwcAmountPayable;

    private Double resEscAmountPayable;

    private Double comEscAmountPayable;
    
    @JsonIgnore
    private Long adcrId;

    @JsonIgnore
    private Long blockPeriodYear;
    @JsonIgnore
    private Long ewcChargesCutOff;
    @JsonIgnore
    private Long escChargesCutOff;

    private String receiptNo;

    private Double paymentMade;

    private Date paymentDate;

    private Double resPaymentBalance;

    private Double comPaymentBalance;
    
    private String flag;
    
    private String comments;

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

    public Double getResBuaArea() {
        return resBuaArea;
    }

    public void setResBuaArea(Double resBuaArea) {
        this.resBuaArea = resBuaArea;
    }

    public Double getResBasementArea() {
        return resBasementArea;
    }

    public void setResBasementArea(Double resBasementArea) {
        this.resBasementArea = resBasementArea;
    }

    public Double getResCoveredArea() {
        return resCoveredArea;
    }

    public void setResCoveredArea(Double resCoveredArea) {
        this.resCoveredArea = resCoveredArea;
    }

    public Double getResEligibleArea() {
        return resEligibleArea;
    }

    public void setResEligibleArea(Double resEligibleArea) {
        this.resEligibleArea = resEligibleArea;
    }

    public Double getResEwcRate() {
        return resEwcRate;
    }

    public void setResEwcRate(Double resEwcRate) {
        this.resEwcRate = resEwcRate;
    }

    public Double getResEwcAmountPayable() {
        return resEwcAmountPayable;
    }

    public void setResEwcAmountPayable(Double resEwcAmountPayable) {
        this.resEwcAmountPayable = resEwcAmountPayable;
    }

    public Double getComBuaArea() {
        return comBuaArea;
    }

    public void setComBuaArea(Double comBuaArea) {
        this.comBuaArea = comBuaArea;
    }

    public Double getComBasementArea() {
        return comBasementArea;
    }

    public void setComBasementArea(Double comBasementArea) {
        this.comBasementArea = comBasementArea;
    }

    public Double getComCoveredArea() {
        return comCoveredArea;
    }

    public void setComCoveredArea(Double comCoveredArea) {
        this.comCoveredArea = comCoveredArea;
    }

    public Double getComEligibleArea() {
        return comEligibleArea;
    }

    public void setComEligibleArea(Double comEligibleArea) {
        this.comEligibleArea = comEligibleArea;
    }

    public Double getComEwcRate() {
        return comEwcRate;
    }

    public void setComEwcRate(Double comEwcRate) {
        this.comEwcRate = comEwcRate;
    }

    public Double getComEwcAmountPayable() {
        return comEwcAmountPayable;
    }

    public void setComEwcAmountPayable(Double comEwcAmountPayable) {
        this.comEwcAmountPayable = comEwcAmountPayable;
    }

    public Long getBlockPeriodYear() {
        return blockPeriodYear;
    }

    public void setBlockPeriodYear(Long blockPeriodYear) {
        this.blockPeriodYear = blockPeriodYear;
    }

    public Long getEwcChargesCutOff() {
        return ewcChargesCutOff;
    }

    public void setEwcChargesCutOff(Long ewcChargesCutOff) {
        this.ewcChargesCutOff = ewcChargesCutOff;
    }

    public Long getEscChargesCutOff() {
        return escChargesCutOff;
    }

    public void setEscChargesCutOff(Long escChargesCutOff) {
        this.escChargesCutOff = escChargesCutOff;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public Double getPaymentMade() {
        return paymentMade;
    }

    public void setPaymentMade(Double paymentMade) {
        this.paymentMade = paymentMade;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Double getResPaymentBalance() {
        return resPaymentBalance;
    }

    public void setResPaymentBalance(Double resPaymentBalance) {
        this.resPaymentBalance = resPaymentBalance;
    }

    public Double getComPaymentBalance() {
        return comPaymentBalance;
    }

    public void setComPaymentBalance(Double comPaymentBalance) {
        this.comPaymentBalance = comPaymentBalance;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Double getResEscAmountPayable() {
        return resEscAmountPayable;
    }

    public void setResEscAmountPayable(Double resEscAmountPayable) {
        this.resEscAmountPayable = resEscAmountPayable;
    }

    public Double getComEscAmountPayable() {
        return comEscAmountPayable;
    }

    public void setComEscAmountPayable(Double comEscAmountPayable) {
        this.comEscAmountPayable = comEscAmountPayable;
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

    public Long getNsconnescewcpk() {
        return nsconnescewcpk;
    }

    public void setNsconnescewcpk(Long nsconnescewcpk) {
        this.nsconnescewcpk = nsconnescewcpk;
    }

    public Double getEscRate() {
        return escRate;
    }

    public void setEscRate(Double escRate) {
        this.escRate = escRate;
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
        return "ProcessThreeESCEWCAreaDTO [nsconnescewcpk=" + nsconnescewcpk + ", descOfPlan=" + descOfPlan + ", dateOfApprv="
                + dateOfApprv + ", resBuaArea=" + resBuaArea + ", resBasementArea=" + resBasementArea + ", resCoveredArea="
                + resCoveredArea + ", resEligibleArea=" + resEligibleArea + ", resEwcRate=" + resEwcRate + ", escRate=" + escRate
                + ", resEwcAmountPayable=" + resEwcAmountPayable + ", comBuaArea=" + comBuaArea + ", comBasementArea="
                + comBasementArea + ", comCoveredArea=" + comCoveredArea + ", comEligibleArea=" + comEligibleArea
                + ", comEwcRate=" + comEwcRate + ", comEwcAmountPayable=" + comEwcAmountPayable + ", resEscAmountPayable="
                + resEscAmountPayable + ", comEscAmountPayable=" + comEscAmountPayable + ", adcrId=" + adcrId
                + ", blockPeriodYear=" + blockPeriodYear + ", ewcChargesCutOff=" + ewcChargesCutOff + ", escChargesCutOff="
                + escChargesCutOff + ", receiptNo=" + receiptNo + ", paymentMade=" + paymentMade + ", paymentDate=" + paymentDate
                + ", resPaymentBalance=" + resPaymentBalance + ", comPaymentBalance=" + comPaymentBalance + ", flag=" + flag
                + ", comments=" + comments + ", isDeleted=" + isDeleted + ", idnNo=" + idnNo + ", orgId=" + orgId + ", createdBy="
                + createdBy + ", createdDate=" + createdDate + ", updatedBy=" + updatedBy + ", updatedDate=" + updatedDate
                + ", lgIpMac=" + lgIpMac + ", lgIpMacUpd=" + lgIpMacUpd + ", uid=" + uid + "]";
    }
    

}
