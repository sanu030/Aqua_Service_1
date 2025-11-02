package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtCcnAq9ReadingDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long aqId;

    private Long aqBillId;

    private Long aqCmrId;

    private Long aqCycleId;

    private Long aqFyId;

    private String aqGapId;

    private Long aqLastReading;

    private Long aqMstatId;

    private Double aqNewConumption;

    private Long aqNewDays;

    private String aqSanctionNumber;

    private Date aqSanctionDate;

    private String aqSanctionAuthority;

    private Double waterCharges;

    private Double sewerageCharge;

    private Double meterRent;
    
    private Double surcharge;

    private Double additionalCharge;

    private String isDeleted;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private String crDr;

    private Double amount;

    private Double totalAmount;

    private Long csIdn;

    private Long billId;

    private String aqMstatDesc;

    private String billNo;

    private Double billedConsumption;
    
    private String selectedFlag;
    
    private String billingRule;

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

    public String getCrDr() {
        return crDr;
    }

    public void setCrDr(String crDr) {
        this.crDr = crDr;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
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

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(Long csIdn) {
        this.csIdn = csIdn;
    }

    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public String getAqMstatDesc() {
        return aqMstatDesc;
    }

    public void setAqMstatDesc(String aqMstatDesc) {
        this.aqMstatDesc = aqMstatDesc;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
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

    public String getSelectedFlag() {
        return selectedFlag;
    }

    public void setSelectedFlag(String selectedFlag) {
        this.selectedFlag = selectedFlag;
    }

    public String getBillingRule() {
        return billingRule;
    }

    public void setBillingRule(String billingRule) {
        this.billingRule = billingRule;
    }
}