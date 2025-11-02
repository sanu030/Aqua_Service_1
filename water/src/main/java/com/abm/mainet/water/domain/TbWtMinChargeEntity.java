package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_MINIMUM_CHARGE")
public class TbWtMinChargeEntity implements Serializable {

	private static final long serialVersionUID = -3755295946836317116L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CHARGE_ID", precision = 12, scale = 0, nullable = false)
	private Long chargeId;

	@Column(name = "CHARGE_METER_SIZE_ID", precision = 12, scale = 0, nullable = true)
	private Long meterSize;

	@Column(name = "CHARGE_CCN_CAT_ID", precision = 12, scale = 0, nullable = false)
	private Long ccnCategory;

	@Column(name = "CHARGE_AMOUNT", precision = 15, scale = 2, nullable = false)
	private Double minChargeAmt;

	@Column(name = "CHARGE_FROM_DATE", nullable = false)
	private Date minChargeFromDate;

	@Column(name = "CHARGE_TO_DATE", nullable = true)
	private Date minChargeToDate;

	@Column(name = "ISDELETED", length = 1, nullable = false)
	private String isDeleted;

	public Long getChargeId() {
		return chargeId;
	}

	public void setChargeId(Long chargeId) {
		this.chargeId = chargeId;
	}

	public Long getMeterSize() {
		return meterSize;
	}

	public void setMeterSize(Long meterSize) {
		this.meterSize = meterSize;
	}

	public Long getCcnCategory() {
		return ccnCategory;
	}

	public void setCcnCategory(Long ccnCategory) {
		this.ccnCategory = ccnCategory;
	}

	public Double getMinChargeAmt() {
		return minChargeAmt;
	}

	public void setMinChargeAmt(Double minChargeAmt) {
		this.minChargeAmt = minChargeAmt;
	}

	public Date getMinChargeFromDate() {
		return minChargeFromDate;
	}

	public void setMinChargeFromDate(Date minChargeFromDate) {
		this.minChargeFromDate = minChargeFromDate;
	}

	public Date getMinChargeToDate() {
		return minChargeToDate;
	}

	public void setMinChargeToDate(Date minChargeToDate) {
		this.minChargeToDate = minChargeToDate;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_MINIMUM_CHARGE", "CHARGE_ID" };
	}
}
