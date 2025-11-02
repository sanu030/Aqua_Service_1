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
 * The persistent class for the tb_wt_escewc_blk_period database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_escewc_blk_period")
@NamedQuery(name = "TbWtEscewcBlkPeriod.findAll", query = "SELECT t FROM TbWtEscewcBlkPeriod t")
@Where(clause = "isDeleted='N'")
public class TbWtEscewcBlkPeriod implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "NSCONNESCEWC_BLK_PERIODPK", precision = 12, scale = 0, nullable = false)
    private Long nsconnescewcBlkPeriodpk;

    @Column(name = "GRANT_WATER_CONN_DATE")
    private Date grantWaterCon;
    @Column(name = "FREE_BLOCK_PERIOD_UPTO")
    private Date blockUpto;
    @Column(name = "DATE_OFCUTTING_CONN")
    private Date cuttingConsttuct;
    @Column(name = "CONST_CONN_STATUS_UPTO")
    private Date conStatusUpto;
    @Column(name = "LDCONN_UPTO_DATE")
    private Date ldUptoDate;
    @Column(name = "LDCONN_FROM_DATE")
    private Date ldFromDate;
    @Column(name = "ADDITIONAL_BLOCK_PERIOD")
    private Long blockInYears;
    @Column(name = "LDCONN_MONTHS")
    private Long monthsLdCon;
    @Column(name = "CONNECTION_DIAMETER")
    private Long conDiameter;
    @Column(name = "LDMONTHLY_CHARGES")
    private Double monthlyCharge;
    @Column(name = "LDTOTAL_CHARGES")
    private Double ldTotalCharge;
    @Column(name = "AESC_RCPT_NOS")
    private String aescReceiptNos;
    @Column(name = "AEWC_RCPT_NOS")
    private String aewcReceiptNos;
    @Column(name = "AESC_RCPT_AMT ")
    private Double aescReceiptAmnt;
    @Column(name = "AEWC_RCPT_AMT ")
    private Double aewcReceiptAmnt;
    @Column(name = "AESC_PAYMENT_BAL ")
    private Double aescBalAmnt;
    @Column(name = "AEWC_PAYMENT_BAL ")
    private Double aewcBalAmnt;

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
        return new String[] { "WT", "tb_wt_escewc_blk_period", "NSCONNESCEWC_BLK_PERIODPK" };
    }

    public Long getNsconnescewcBlkPeriodpk() {
        return nsconnescewcBlkPeriodpk;
    }

    public void setNsconnescewcBlkPeriodpk(Long nsconnescewcBlkPeriodpk) {
        this.nsconnescewcBlkPeriodpk = nsconnescewcBlkPeriodpk;
    }

    public Date getGrantWaterCon() {
        return grantWaterCon;
    }

    public void setGrantWaterCon(Date grantWaterCon) {
        this.grantWaterCon = grantWaterCon;
    }

    public Date getBlockUpto() {
        return blockUpto;
    }

    public void setBlockUpto(Date blockUpto) {
        this.blockUpto = blockUpto;
    }

    public Date getCuttingConsttuct() {
        return cuttingConsttuct;
    }

    public void setCuttingConsttuct(Date cuttingConsttuct) {
        this.cuttingConsttuct = cuttingConsttuct;
    }

    public Date getConStatusUpto() {
        return conStatusUpto;
    }

    public void setConStatusUpto(Date conStatusUpto) {
        this.conStatusUpto = conStatusUpto;
    }

    public Date getLdUptoDate() {
        return ldUptoDate;
    }

    public void setLdUptoDate(Date ldUptoDate) {
        this.ldUptoDate = ldUptoDate;
    }

    public Date getLdFromDate() {
        return ldFromDate;
    }

    public void setLdFromDate(Date ldFromDate) {
        this.ldFromDate = ldFromDate;
    }

    public Long getBlockInYears() {
        return blockInYears;
    }

    public void setBlockInYears(Long blockInYears) {
        this.blockInYears = blockInYears;
    }

    public Long getMonthsLdCon() {
        return monthsLdCon;
    }

    public void setMonthsLdCon(Long monthsLdCon) {
        this.monthsLdCon = monthsLdCon;
    }

    public Long getConDiameter() {
        return conDiameter;
    }

    public void setConDiameter(Long conDiameter) {
        this.conDiameter = conDiameter;
    }

    public Double getMonthlyCharge() {
        return monthlyCharge;
    }

    public void setMonthlyCharge(Double monthlyCharge) {
        this.monthlyCharge = monthlyCharge;
    }

    public Double getLdTotalCharge() {
        return ldTotalCharge;
    }

    public void setLdTotalCharge(Double ldTotalCharge) {
        this.ldTotalCharge = ldTotalCharge;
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

	public String getAescReceiptNos() {
		return aescReceiptNos;
	}

	public void setAescReceiptNos(String aescReceiptNos) {
		this.aescReceiptNos = aescReceiptNos;
	}

	public String getAewcReceiptNos() {
		return aewcReceiptNos;
	}

	public void setAewcReceiptNos(String aewcReceiptNos) {
		this.aewcReceiptNos = aewcReceiptNos;
	}

	public Double getAescReceiptAmnt() {
		return aescReceiptAmnt;
	}

	public void setAescReceiptAmnt(Double aescReceiptAmnt) {
		this.aescReceiptAmnt = aescReceiptAmnt;
	}

	public Double getAewcReceiptAmnt() {
		return aewcReceiptAmnt;
	}

	public void setAewcReceiptAmnt(Double aewcReceiptAmnt) {
		this.aewcReceiptAmnt = aewcReceiptAmnt;
	}

	public Double getAescBalAmnt() {
		return aescBalAmnt;
	}

	public void setAescBalAmnt(Double aescBalAmnt) {
		this.aescBalAmnt = aescBalAmnt;
	}

	public Double getAewcBalAmnt() {
		return aewcBalAmnt;
	}

	public void setAewcBalAmnt(Double aewcBalAmnt) {
		this.aewcBalAmnt = aewcBalAmnt;
	}

}