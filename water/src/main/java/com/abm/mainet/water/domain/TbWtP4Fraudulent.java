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
 * The persistent class for the tb_wt_p4_fraudulent database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_p4_fraudulent")
@NamedQuery(name = "TbWtP4Fraudulent.findAll", query = "SELECT t FROM TbWtP4Fraudulent t")
@Where(clause = "isDeleted='N'")
public class TbWtP4Fraudulent implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "FRAUDULENT_ID")
    private Long fraudulentId;

    @Column(name = "CALCULATIONTYPEFKID")
    private Long calculationtypefkid;

    @Column(name = "FRUD_AMOUNT")
    private Double frudAmount;

    @Column(name = "FRUD_APPLICABLERATE")
    private String frudApplicablerate;

    @Column(name = "FRUD_APPLPERIOD")
    private Double frudApplperiod;

    @Column(name = "FRUD_CONNSIZE")
    private Long frudConnsize;

    @Column(name = "FRUD_DISCHARGE")
    private Double frudDischarge;

    @Column(name = "FROMDATE")
    private Date fromDate;

    @Column(name = "TODATE")
    private Date toDate;
    
    @Column(name = "NO_OF_DISCONNECTION")
    private Long NoOfDisconn;

    @Column(name = "FRUD_PERCENTAGE")
    private Double frudPercentage;

    @Column(name = "FRUD_REMARK")
    private String frudRemark;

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
        return new String[] { "WT", "tb_wt_p4_fraudulent", "FRAUDULENT_ID" };
    }

    public Long getFraudulentId() {
        return fraudulentId;
    }

    public void setFraudulentId(Long fraudulentId) {
        this.fraudulentId = fraudulentId;
    }

    public Double getFrudAmount() {
        return frudAmount;
    }

    public void setFrudAmount(Double frudAmount) {
        this.frudAmount = frudAmount;
    }

    public String getFrudApplicablerate() {
        return frudApplicablerate;
    }

    public void setFrudApplicablerate(String frudApplicablerate) {
        this.frudApplicablerate = frudApplicablerate;
    }

    public Double getFrudApplperiod() {
        return frudApplperiod;
    }

    public void setFrudApplperiod(Double frudApplperiod) {
        this.frudApplperiod = frudApplperiod;
    }

    public Long getFrudConnsize() {
        return frudConnsize;
    }

    public void setFrudConnsize(Long frudConnsize) {
        this.frudConnsize = frudConnsize;
    }

    public Double getFrudDischarge() {
        return frudDischarge;
    }

    public void setFrudDischarge(Double frudDischarge) {
        this.frudDischarge = frudDischarge;
    }

    public Double getFrudPercentage() {
        return frudPercentage;
    }

    public void setFrudPercentage(Double frudPercentage) {
        this.frudPercentage = frudPercentage;
    }

    public String getFrudRemark() {
        return frudRemark;
    }

    public void setFrudRemark(String frudRemark) {
        this.frudRemark = frudRemark;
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

    public Long getCalculationtypefkid() {
        return calculationtypefkid;
    }

    public void setCalculationtypefkid(Long calculationtypefkid) {
        this.calculationtypefkid = calculationtypefkid;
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

	public Long getNoOfDisconn() {
		return NoOfDisconn;
	}

	public void setNoOfDisconn(Long noOfDisconn) {
		NoOfDisconn = noOfDisconn;
	}

}