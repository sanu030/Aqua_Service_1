package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;

import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_PRIORBILL_UPDATE")
public class TbWtPriorBillUpdate implements Serializable {

	private static final long serialVersionUID = 7115892644731933299L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "PRIORBILL_UPDATE_ID")
	private Long priorBillUpdateId;

	@Column(name = "PRIORBILL_ID")
	private Long priorbillId;

	@Column(name = "CCN_NUMBER")
	private String ccnNumber;

	@Column(name = "PERIOD")
	private String period;

	@Column(name = "ADDITIONAL_CHARGE")
	private BigDecimal additionalCharge;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "AUDITDATE")
	private Date auditdate;

	@Column(name = "AUDITNUMBER")
	private String auditnumber;

	@Column(name = "CCN_SAC_N")
	private String ccnSacN;

	@Column(name = "CREATED_BY")
	private Long createdBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CREATED_DATE")
	private Date createdDate;

	@Column(name = "DEMAND_REGISTER")
	private String demandRegister;

	@Column(name = "ISBILLPAID")
	private String isbillpaid;

	@Column(name = "ISDELETED")
	private String isdeleted;

	@Column(name = "ISUPLOAD")
	private String isupload;

	@Column(name = "LG_IP_MAC")
	private String lgIpMac;

	@Column(name = "LG_IP_MAC_UPD")
	private String lgIpMacUpd;

	@Column(name = "METER_RENT")
	private BigDecimal meterRent;

	@Column(name = "OLDBINDERNO")
	private String oldbinderno;

	@Column(name = "OLDFOLIONO")
	private String oldfoliono;

	@Column(name = "ORGID")
	private Long orgid;

	@Column(name = "PAID_ADD_CHARGE")
	private BigDecimal paidAddCharge;

	@Column(name = "PAID_MRENT_CHARGE")
	private BigDecimal paidMrentCharge;

	@Column(name = "PAID_SEW_CHARGE")
	private BigDecimal paidSewCharge;

	@Column(name = "PAID_WATER_CHARGE")
	private BigDecimal paidWaterCharge;

	@Column(name = "PAIDAMOUNT")
	private BigDecimal paidamount;

	@Column(name = "SEC_ID")
	private Long secId;

	@Column(name = "SEWERAGE_CHARGES")
	private BigDecimal sewerageCharges;

	@Column(name = "TOTAL_AMOUNT")
	private BigDecimal totalAmount;

	@Column(name = "UPDATED_BY")
	private Long updatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "UPDATED_DATE")
	private Date updatedDate;

	@Column(name = "WATER_CHARGES")
	private BigDecimal waterCharges;

	@Column(name = "APROVAL_FLAG")
	private String aprvFlag;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "INITT_DATE")
	private Date initDate;

	@Column(name = "INITT_BY")
	private Long initBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "APROVE_DATE")
	private Date aprvDate;

	@Column(name = "APROVE_BY")
	private Long aprvBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "REJECT_DATE")
	private Date rejectDate;

	@Column(name = "REJECT_BY")
	private Long rejectedBy;

	@Column(name = "APPROVAL_REMARKS")
	private String aprvRemarks;

	@Column(name = "GROUP_REFF")
	private Long groupReff;
	
	@Column(name = "AC_REMARKS")
	private String acRemarks;
	
	@Column(name = "AO_REMARKS")
	private String aoRemarks;

	public Long getPriorBillUpdateId() {
		return priorBillUpdateId;
	}

	public void setPriorBillUpdateId(Long priorBillUpdateId) {
		this.priorBillUpdateId = priorBillUpdateId;
	}

	public Long getPriorbillId() {
		return priorbillId;
	}

	public void setPriorbillId(Long priorbillId) {
		this.priorbillId = priorbillId;
	}

	public String getCcnNumber() {
		return ccnNumber;
	}

	public void setCcnNumber(String ccnNumber) {
		this.ccnNumber = ccnNumber;
	}

	public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public BigDecimal getAdditionalCharge() {
		return additionalCharge;
	}

	public void setAdditionalCharge(BigDecimal additionalCharge) {
		this.additionalCharge = additionalCharge;
	}

	public Date getAuditdate() {
		return auditdate;
	}

	public void setAuditdate(Date auditdate) {
		this.auditdate = auditdate;
	}

	public String getAuditnumber() {
		return auditnumber;
	}

	public void setAuditnumber(String auditnumber) {
		this.auditnumber = auditnumber;
	}

	public String getCcnSacN() {
		return ccnSacN;
	}

	public void setCcnSacN(String ccnSacN) {
		this.ccnSacN = ccnSacN;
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

	public String getDemandRegister() {
		return demandRegister;
	}

	public void setDemandRegister(String demandRegister) {
		this.demandRegister = demandRegister;
	}

	public String getIsbillpaid() {
		return isbillpaid;
	}

	public void setIsbillpaid(String isbillpaid) {
		this.isbillpaid = isbillpaid;
	}

	public String getIsdeleted() {
		return isdeleted;
	}

	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}

	public String getIsupload() {
		return isupload;
	}

	public void setIsupload(String isupload) {
		this.isupload = isupload;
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

	public BigDecimal getMeterRent() {
		return meterRent;
	}

	public void setMeterRent(BigDecimal meterRent) {
		this.meterRent = meterRent;
	}

	public String getOldbinderno() {
		return oldbinderno;
	}

	public void setOldbinderno(String oldbinderno) {
		this.oldbinderno = oldbinderno;
	}

	public String getOldfoliono() {
		return oldfoliono;
	}

	public void setOldfoliono(String oldfoliono) {
		this.oldfoliono = oldfoliono;
	}

	public Long getOrgid() {
		return orgid;
	}

	public void setOrgid(Long orgid) {
		this.orgid = orgid;
	}

	public BigDecimal getPaidAddCharge() {
		return paidAddCharge;
	}

	public void setPaidAddCharge(BigDecimal paidAddCharge) {
		this.paidAddCharge = paidAddCharge;
	}

	public BigDecimal getPaidMrentCharge() {
		return paidMrentCharge;
	}

	public void setPaidMrentCharge(BigDecimal paidMrentCharge) {
		this.paidMrentCharge = paidMrentCharge;
	}

	public BigDecimal getPaidSewCharge() {
		return paidSewCharge;
	}

	public void setPaidSewCharge(BigDecimal paidSewCharge) {
		this.paidSewCharge = paidSewCharge;
	}

	public BigDecimal getPaidWaterCharge() {
		return paidWaterCharge;
	}

	public void setPaidWaterCharge(BigDecimal paidWaterCharge) {
		this.paidWaterCharge = paidWaterCharge;
	}

	public BigDecimal getPaidamount() {
		return paidamount;
	}

	public void setPaidamount(BigDecimal paidamount) {
		this.paidamount = paidamount;
	}

	public Long getSecId() {
		return secId;
	}

	public void setSecId(Long secId) {
		this.secId = secId;
	}

	public BigDecimal getSewerageCharges() {
		return sewerageCharges;
	}

	public void setSewerageCharges(BigDecimal sewerageCharges) {
		this.sewerageCharges = sewerageCharges;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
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

	public BigDecimal getWaterCharges() {
		return waterCharges;
	}

	public void setWaterCharges(BigDecimal waterCharges) {
		this.waterCharges = waterCharges;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public Date getInitDate() {
		return initDate;
	}

	public void setInitDate(Date initDate) {
		this.initDate = initDate;
	}

	public Long getInitBy() {
		return initBy;
	}

	public void setInitBy(Long initBy) {
		this.initBy = initBy;
	}

	public Date getAprvDate() {
		return aprvDate;
	}

	public void setAprvDate(Date aprvDate) {
		this.aprvDate = aprvDate;
	}

	public Long getAprvBy() {
		return aprvBy;
	}

	public void setAprvBy(Long aprvBy) {
		this.aprvBy = aprvBy;
	}

	public Date getRejectDate() {
		return rejectDate;
	}

	public void setRejectDate(Date rejectDate) {
		this.rejectDate = rejectDate;
	}

	public Long getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(Long rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public String getAprvRemarks() {
		return aprvRemarks;
	}

	public void setAprvRemarks(String aprvRemarks) {
		this.aprvRemarks = aprvRemarks;
	}
	public Long getGroupReff() {
		return groupReff;
	}
	public void setGroupReff(Long groupReff) {
		this.groupReff = groupReff;
	}
	

	public String getAcRemarks() {
		return acRemarks;
	}

	public void setAcRemarks(String acRemarks) {
		this.acRemarks = acRemarks;
	}

	public String getAoRemarks() {
		return aoRemarks;
	}

	public void setAoRemarks(String aoRemarks) {
		this.aoRemarks = aoRemarks;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_PRIORBILL_UPDATE", "PRIORBILL_UPDATE_ID" };

	}

}
