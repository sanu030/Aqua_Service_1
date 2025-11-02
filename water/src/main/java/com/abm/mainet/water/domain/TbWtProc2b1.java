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
 * The persistent class for the tb_wt_proc2b1 database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_proc2b1")
@NamedQuery(name = "TbWtProc2b1.findAll", query = "SELECT t FROM TbWtProc2b1 t")
@Where(clause = "isDeleted='N'")
public class TbWtProc2b1 implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "NSCONNPROC2B1", precision = 12, scale = 0, nullable = false)
    private Long nsconnproc2b1;

    @Column(name = "TOTALBUAAREA")
    private Double totalBuaArea;
    @Column(name = "TOTALBASEMENTAREA")
    private Double totalBasementArea;
    @Column(name = "TOTALBUABASEMENTAREA")
    private Double totalBuaPlusBasement;
    @Column(name = "TOTALCOVEREDAREA")
    private Double totalCoveredArea;
    @Column(name = "ADDITIONALAREATOTAL")
    private Double totalAdditionalArea;
    @Column(name = "AMOUNTPAYABLETOTAL")
    private Double totalAmountPayable;
    /*
     * @Column(name = "NSCONNPROC2B1") private Double totalEwcAmountPayable;
     * @Column(name = "NSCONNPROC2B1") private Double totalEscAmountPayable;
     */
    @Column(name = "PAYMENTMADETOTAL")
    private Double totalPaymentMade;
    @Column(name = "PAYMENTBALANCETOTAL")
    private Double totalPaymentBalance;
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
        return new String[] { "WT", "tb_wt_proc2b1", "NSCONNPROC2B1" };
    }

    public Long getNsconnproc2b1() {
        return nsconnproc2b1;
    }

    public void setNsconnproc2b1(Long nsconnproc2b1) {
        this.nsconnproc2b1 = nsconnproc2b1;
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

    public Double getTotalBuaPlusBasement() {
        return totalBuaPlusBasement;
    }

    public void setTotalBuaPlusBasement(Double totalBuaPlusBasement) {
        this.totalBuaPlusBasement = totalBuaPlusBasement;
    }

    public Double getTotalCoveredArea() {
        return totalCoveredArea;
    }

    public void setTotalCoveredArea(Double totalCoveredArea) {
        this.totalCoveredArea = totalCoveredArea;
    }

    public Double getTotalAdditionalArea() {
        return totalAdditionalArea;
    }

    public void setTotalAdditionalArea(Double totalAdditionalArea) {
        this.totalAdditionalArea = totalAdditionalArea;
    }

    public Double getTotalAmountPayable() {
        return totalAmountPayable;
    }

    public void setTotalAmountPayable(Double totalAmountPayable) {
        this.totalAmountPayable = totalAmountPayable;
    }

    public Double getTotalPaymentMade() {
        return totalPaymentMade;
    }

    public void setTotalPaymentMade(Double totalPaymentMade) {
        this.totalPaymentMade = totalPaymentMade;
    }

    public Double getTotalPaymentBalance() {
        return totalPaymentBalance;
    }

    public void setTotalPaymentBalance(Double totalPaymentBalance) {
        this.totalPaymentBalance = totalPaymentBalance;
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

}