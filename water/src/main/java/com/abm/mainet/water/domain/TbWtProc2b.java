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
 * The persistent class for the tb_wt_proc2b database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_proc2b")
@NamedQuery(name = "TbWtProc2b.findAll", query = "SELECT t FROM TbWtProc2b t")
@Where(clause = "isDeleted='N'")
public class TbWtProc2b implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "NSCONNPROC2B", precision = 12, scale = 0, nullable = false)
    private Long nsconnproc2b;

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

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_proc2b", "NSCONNPROC2B" };
    }

    public Long getNsconnproc2b() {
        return nsconnproc2b;
    }

    public void setNsconnproc2b(Long nsconnproc2b) {
        this.nsconnproc2b = nsconnproc2b;
    }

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

    public String getPlanAuthorityNo() {
        return planAuthorityNo;
    }

    public void setPlanAuthorityNo(String planAuthorityNo) {
        this.planAuthorityNo = planAuthorityNo;
    }

	public Double getCoveredArea() {
		return coveredArea;
	}

	public void setCoveredArea(Double coveredArea) {
		this.coveredArea = coveredArea;
	}

}