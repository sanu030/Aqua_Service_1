package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_ADCR_ESC_DET_HIST")
public class TbWtAdcrEscDetHistEntity implements Serializable{
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "H_ESCCAL_ID", precision = 12, scale = 0, nullable = false)
    private Long histId;
    
    @Column(name = "ESCCAL_ID")
    private Long nsconnproc2b;
    
    @Column(name = "ADCR_ID")
    private Long adcrId;

    @Column(name = "DESCRPLAN")
    private String descOfPlan;

    @Column(name = "DATEOFAPPR")
    private Date dateOfApprv;
    @Column(name = "TOTALBUA")
    private Double buaArea;
    @Column(name = "BASEMENT")
    private Double basementArea;
    @Column(name = "TOTALBUABASEMENT")
    private Double buaPlusBasement;    
    @Column(name = "TOTALCOVERED")
    private Double coveredArea;

    @Column(name = "ADDITIONALAREA")
    private Double additionalArea;
    @Column(name = "ESCRATE")
    private Double escRate;
    @Column(name = "AMOUNTPAYBLE")
    private Double amountPayable;
    @Column(name = "RECEIPTNO")
    private String receiptNo;
    @Column(name = "PAYMENTMADE")
    private Double paymentMade;
    @Column(name = "RECEIPTDATE")
    private Date paymentDate;
    @Column(name = "PAYMENTBALANCE")
    private Double paymentBalance;
    @Column(name = "ESCCOMMENTS")
    private String comments;

    @Column(name = "PLANAUTHORITYNO")
    private String planAuthorityNo;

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
    
    @Column(name = "UID")
    private String uid;

    @Column(name = "FLAG")
    private String flag;
    
    @Column(name = "H_STATUS")
    private String hStatus;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_ADCR_ESC_DET_HIST", "H_ESCCAL_ID" };
    }

    public Long getHistId() {
        return histId;
    }

    public Long getNsconnproc2b() {
        return nsconnproc2b;
    }

    public Long getAdcrId() {
        return adcrId;
    }

    public String getDescOfPlan() {
        return descOfPlan;
    }

    public Date getDateOfApprv() {
        return dateOfApprv;
    }

    public Double getBuaArea() {
        return buaArea;
    }

    public Double getBasementArea() {
        return basementArea;
    }

    public Double getBuaPlusBasement() {
        return buaPlusBasement;
    }

    public Double getCoveredArea() {
        return coveredArea;
    }

    public Double getAdditionalArea() {
        return additionalArea;
    }

    public Double getEscRate() {
        return escRate;
    }

    public Double getAmountPayable() {
        return amountPayable;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public Double getPaymentMade() {
        return paymentMade;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public Double getPaymentBalance() {
        return paymentBalance;
    }

    public String getComments() {
        return comments;
    }

    public String getPlanAuthorityNo() {
        return planAuthorityNo;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public Long getOrgId() {
        return orgId;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public String getUid() {
        return uid;
    }

    public String getFlag() {
        return flag;
    }

    public String gethStatus() {
        return hStatus;
    }

    public void setHistId(Long histId) {
        this.histId = histId;
    }

    public void setNsconnproc2b(Long nsconnproc2b) {
        this.nsconnproc2b = nsconnproc2b;
    }

    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    }

    public void setDescOfPlan(String descOfPlan) {
        this.descOfPlan = descOfPlan;
    }

    public void setDateOfApprv(Date dateOfApprv) {
        this.dateOfApprv = dateOfApprv;
    }

    public void setBuaArea(Double buaArea) {
        this.buaArea = buaArea;
    }

    public void setBasementArea(Double basementArea) {
        this.basementArea = basementArea;
    }

    public void setBuaPlusBasement(Double buaPlusBasement) {
        this.buaPlusBasement = buaPlusBasement;
    }

    public void setCoveredArea(Double coveredArea) {
        this.coveredArea = coveredArea;
    }

    public void setAdditionalArea(Double additionalArea) {
        this.additionalArea = additionalArea;
    }

    public void setEscRate(Double escRate) {
        this.escRate = escRate;
    }

    public void setAmountPayable(Double amountPayable) {
        this.amountPayable = amountPayable;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public void setPaymentMade(Double paymentMade) {
        this.paymentMade = paymentMade;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void setPaymentBalance(Double paymentBalance) {
        this.paymentBalance = paymentBalance;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setPlanAuthorityNo(String planAuthorityNo) {
        this.planAuthorityNo = planAuthorityNo;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public void sethStatus(String hStatus) {
        this.hStatus = hStatus;
    }
    
    
}
