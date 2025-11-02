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
 * The persistent class for the tb_wt_p4_misuse database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_p4_misuse")
@NamedQuery(name = "TbWtP4Misuse.findAll", query = "SELECT t FROM TbWtP4Misuse t")
@Where(clause = "isDeleted='N'")
public class TbWtP4Misuse implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "MISUSE_ID")
    private Long misuseId;

    @Column(name = "CALCULATIONTYPEFKID")
    private Long calculationtypefkid;

    @Column(name = "MISUSE_AMOUNT")
    private Double misuseAmount;

    @Column(name = "MISUSE_APPPERIOD")
    private Double misuseAppperiod;

    @Column(name = "MISUSE_APPRATE")
    private Double misuseApprate;

    @Column(name = "MISUSE_CCN")
    private String misuseCcn;

    @Column(name = "MISUSE_CONNSIZE")
    private Long misuseConnsize;

    @Column(name = "MISUSE_CONSUMP")
    private Double misuseConsump;

    @Column(name = "MISUSE_MRBFOLIO")
    private String misuseMrbfolio;

    @Column(name = "MISUSE_PERCENTAGE")
    private Double misusePercentage;

    @Column(name = "MISUSE_REMARK")
    private String misuseRemark;

    @Column(name = "FROMDATE")
    private Date fromDate;

    @Column(name = "TODATE")
    private Date toDate;

    @Column(name = "MISUSE_USEPERMIT")
    private String misuseUsepermit;

    @Column(name = "MISUSE_WCR")
    private String misuseWcr;
    
    @Column(name = "MISUSE_WCR_PROPOSED")
    private String misuseWcrProposed;
    
    @Column(name = "WATER_CHARGE")
    private Double waterCharge;
    
    @Column(name = "SEWARAGE_CHARGE")
    private Double sewarageCharge;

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
        return new String[] { "WT", "tb_wt_p4_misuse", "MISUSE_ID" };
    }

    public Long getCalculationtypefkid() {
        return calculationtypefkid;
    }

    public void setCalculationtypefkid(Long calculationtypefkid) {
        this.calculationtypefkid = calculationtypefkid;
    }

    public Double getMisuseAmount() {
        return misuseAmount;
    }

    public void setMisuseAmount(Double misuseAmount) {
        this.misuseAmount = misuseAmount;
    }

    public Double getMisuseAppperiod() {
        return misuseAppperiod;
    }

    public void setMisuseAppperiod(Double misuseAppperiod) {
        this.misuseAppperiod = misuseAppperiod;
    }

    public Double getMisuseApprate() {
        return misuseApprate;
    }

    public void setMisuseApprate(Double misuseApprate) {
        this.misuseApprate = misuseApprate;
    }

    public String getMisuseCcn() {
        return misuseCcn;
    }

    public void setMisuseCcn(String misuseCcn) {
        this.misuseCcn = misuseCcn;
    }

    public Long getMisuseConnsize() {
        return misuseConnsize;
    }

    public void setMisuseConnsize(Long misuseConnsize) {
        this.misuseConnsize = misuseConnsize;
    }

    public Double getMisuseConsump() {
        return misuseConsump;
    }

    public void setMisuseConsump(Double misuseConsump) {
        this.misuseConsump = misuseConsump;
    }

    public String getMisuseMrbfolio() {
        return misuseMrbfolio;
    }

    public void setMisuseMrbfolio(String misuseMrbfolio) {
        this.misuseMrbfolio = misuseMrbfolio;
    }

    public Double getMisusePercentage() {
        return misusePercentage;
    }

    public void setMisusePercentage(Double misusePercentage) {
        this.misusePercentage = misusePercentage;
    }

    public String getMisuseRemark() {
        return misuseRemark;
    }

    public void setMisuseRemark(String misuseRemark) {
        this.misuseRemark = misuseRemark;
    }

    public String getMisuseUsepermit() {
        return misuseUsepermit;
    }

    public void setMisuseUsepermit(String misuseUsepermit) {
        this.misuseUsepermit = misuseUsepermit;
    }

    public String getMisuseWcr() {
        return misuseWcr;
    }

    public void setMisuseWcr(String misuseWcr) {
        this.misuseWcr = misuseWcr;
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

    public Long getMisuseId() {
        return misuseId;
    }

    public void setMisuseId(Long misuseId) {
        this.misuseId = misuseId;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }

    public Date getToDate() {
        return toDate;
    }

    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }

	public String getMisuseWcrProposed() {
		return misuseWcrProposed;
	}

	public void setMisuseWcrProposed(String misuseWcrProposed) {
		this.misuseWcrProposed = misuseWcrProposed;
	}

	public Double getWaterCharge() {
		return waterCharge;
	}

	public void setWaterCharge(Double waterCharge) {
		this.waterCharge = waterCharge;
	}

	public Double getSewarageCharge() {
		return sewarageCharge;
	}

	public void setSewarageCharge(Double sewarageCharge) {
		this.sewarageCharge = sewarageCharge;
	}

}