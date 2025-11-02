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
import org.springframework.context.annotation.Primary;

/**
 * The persistent class for the tb_wt_ccn_aq9_reading database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_ccn_aq9_reading")
@NamedQuery(name = "TbWtCcnAq9Reading.findAll", query = "SELECT t FROM TbWtCcnAq9Reading t")
public class TbWtCcnAq9Reading implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "AQ_ID")
    private Long aqId;

    @Column(name = "AQ_BILL_ID")
    private Long aqBillId;

    @Column(name = "AQ_CMR_ID")
    private Long aqCmrId;

    @Column(name = "AQ_CYCLE_ID")
    private Long aqCycleId;

    @Column(name = "AQ_FY_ID")
    private Long aqFyId;

    @Column(name = "AQ_GAP_ID")
    private String aqGapId;

    @Column(name = "AQ_LAST_READING")
    private Long aqLastReading;

    @Column(name = "AQ_MSTAT_ID")
    private Long aqMstatId;

    @Column(name = "AQ_NEW_CONUMPTION")
    private Double aqNewConumption;

    @Column(name = "AQ_NEW_CONUMPTION_BILLED")
    private Double billedConsumption;

    @Column(name = "AQ_NEW_DAYS")
    private Long aqNewDays;

    @Column(name = "AQ_SANCTION_NUMBER")
    private String aqSanctionNumber;

    @Column(name = "AQ_Sanction_Date")
    private Date aqSanctionDate;

    @Column(name = "AQ_Sanction_Authority")
    private String aqSanctionAuthority;

    @Column(name = "water_charge")
    private Double waterCharges;

    @Column(name = "sewerage_charge")
    private Double sewerageCharge;

    @Column(name = "meter_charge")
    private Double meterRent;
    
    @Column(name = "surcharge")
    private Double surcharge;
    
    @Column(name = "additional_charge")
    private Double additionalCharge;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "CREATEDAT")
    private Long orgId;

    @Column(name = "CREATEDBY")
    private Long createdBy;

    @Column(name = "CREATEDDATETIME", columnDefinition = "datetime")
    private Date createdDate;

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_ccn_aq9_reading", "AQ_ID" };
    }

    public Long getAqId() {
        return aqId;
    }

    public void setAqId(Long aqId) {
        this.aqId = aqId;
    }

    public Long getAqBillId() {
        return aqBillId;
    }

    public void setAqBillId(Long aqBillId) {
        this.aqBillId = aqBillId;
    }

    public Long getAqCmrId() {
        return aqCmrId;
    }

    public void setAqCmrId(Long aqCmrId) {
        this.aqCmrId = aqCmrId;
    }

    public Long getAqCycleId() {
        return aqCycleId;
    }

    public void setAqCycleId(Long aqCycleId) {
        this.aqCycleId = aqCycleId;
    }

    public Long getAqFyId() {
        return aqFyId;
    }

    public void setAqFyId(Long aqFyId) {
        this.aqFyId = aqFyId;
    }

    public String getAqGapId() {
        return aqGapId;
    }

    public void setAqGapId(String aqGapId) {
        this.aqGapId = aqGapId;
    }

    public Long getAqLastReading() {
        return aqLastReading;
    }

    public void setAqLastReading(Long aqLastReading) {
        this.aqLastReading = aqLastReading;
    }

    public Long getAqMstatId() {
        return aqMstatId;
    }

    public void setAqMstatId(Long aqMstatId) {
        this.aqMstatId = aqMstatId;
    }

    public Double getAqNewConumption() {
        return aqNewConumption;
    }

    public void setAqNewConumption(Double aqNewConumption) {
        this.aqNewConumption = aqNewConumption;
    }

    public Long getAqNewDays() {
        return aqNewDays;
    }

    public void setAqNewDays(Long aqNewDays) {
        this.aqNewDays = aqNewDays;
    }

    public String getAqSanctionNumber() {
        return aqSanctionNumber;
    }

    public void setAqSanctionNumber(String aqSanctionNumber) {
        this.aqSanctionNumber = aqSanctionNumber;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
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

    public Date getAqSanctionDate() {
        return aqSanctionDate;
    }

    public void setAqSanctionDate(Date aqSanctionDate) {
        this.aqSanctionDate = aqSanctionDate;
    }

    public String getAqSanctionAuthority() {
        return aqSanctionAuthority;
    }

    public void setAqSanctionAuthority(String aqSanctionAuthority) {
        this.aqSanctionAuthority = aqSanctionAuthority;
    }

    public Double getWaterCharges() {
        return waterCharges;
    }

    public void setWaterCharges(Double waterCharges) {
        this.waterCharges = waterCharges;
    }

    public Double getSewerageCharge() {
        return sewerageCharge;
    }

    public void setSewerageCharge(Double sewerageCharge) {
        this.sewerageCharge = sewerageCharge;
    }

    public Double getMeterRent() {
        return meterRent;
    }

    public void setMeterRent(Double meterRent) {
        this.meterRent = meterRent;
    }

    public Double getAdditionalCharge() {
        return additionalCharge;
    }

    public void setAdditionalCharge(Double additionalCharge) {
        this.additionalCharge = additionalCharge;
    }

    public Double getBilledConsumption() {
        return billedConsumption;
    }

    public void setBilledConsumption(Double billedConsumption) {
        this.billedConsumption = billedConsumption;
    }

	public Double getSurcharge() {
		return surcharge;
	}

	public void setSurcharge(Double surcharge) {
		this.surcharge = surcharge;
	}

}