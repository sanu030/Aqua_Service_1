package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_EXCESS_AMT_DET")
public class TbWtExcessAmtDet implements Serializable {

    private static final long serialVersionUID = 6414163303205859481L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "EXCESS_DET_ID", precision = 12, scale = 0, nullable = false)
    private Long excessDetId;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "EXCESS_ID")
    private TbWtExcessAmt excessId;

    @Column(name = "BM_IDNO", precision = 12, scale = 0, nullable = false)
    private Long bmIdno;

    @Column(name = "BM_NO", precision = 12, scale = 0, nullable = true)
    private String bmNo;

    @Column(name = "BILL_ADJUSTED", precision = 12, scale = 2, nullable = false)
    private double billAdjustedAmt;

    @Column(name = "ORGID", precision = 12, scale = 0, nullable = false)
    private Long orgId;

    @Column(name = "CREATED_BY", precision = 12, scale = 0, nullable = false)
    private Long createdBy;

    @Column(name = "CREATED_DATE", nullable = false)
    private Date createdDate;

    @Column(name = "UPDATED_BY", nullable = false, updatable = false)
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", nullable = true)
    private Date updatedDate;

    @Column(name = "LG_IP_MAC", length = 100, nullable = true)
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD", length = 100, nullable = true)
    private String lgIpMacUpd;

    public Long getExcessDetId() {
        return excessDetId;
    }

    public void setExcessDetId(Long excessDetId) {
        this.excessDetId = excessDetId;
    }

    public Long getBmIdno() {
        return bmIdno;
    }

    public void setBmIdno(Long bmIdno) {
        this.bmIdno = bmIdno;
    }

    public String getBmNo() {
        return bmNo;
    }

    public void setBmNo(String bmNo) {
        this.bmNo = bmNo;
    }

    public double getBillAdjustedAmt() {
        return billAdjustedAmt;
    }

    public void setBillAdjustedAmt(double billAdjustedAmt) {
        this.billAdjustedAmt = billAdjustedAmt;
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

    public TbWtExcessAmt getExcessId() {
        return excessId;
    }

    public void setExcessId(TbWtExcessAmt excessId) {
        this.excessId = excessId;
    }

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_EXCESS_AMT_DET", "EXCESS_DET_ID" };
    }

}
