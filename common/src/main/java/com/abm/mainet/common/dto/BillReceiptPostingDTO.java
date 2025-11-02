package com.abm.mainet.common.dto;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class BillReceiptPostingDTO {

    private Long taxId;

    private double taxAmount;

    private Long yearId;

    private Long billDetId;

    private Long billMasId;

    private Long taxCategory;

    private double payableAmount;

    private Double totalDetAmount;

    private String rmNarration;

    private String billNO;
    private Date billDate;
    private Double billOutStanding;
    private Double demandDetail;
    private String ccnNum;

    private double totalDemand;

    private List<Map<Long, Double>> rebateDetails = null;

    public List<Map<Long, Double>> getRebateDetails() {
        return rebateDetails;
    }

    public void setRebateDetails(List<Map<Long, Double>> rebateDetails) {
        this.rebateDetails = rebateDetails;
    }

    public Long getTaxId() {
        return taxId;
    }

    public void setTaxId(Long taxId) {
        this.taxId = taxId;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Long getYearId() {
        return yearId;
    }

    public void setYearId(Long yearId) {
        this.yearId = yearId;
    }

    public Long getBillDetId() {
        return billDetId;
    }

    public void setBillDetId(Long billDetId) {
        this.billDetId = billDetId;
    }

    public Long getBillMasId() {
        return billMasId;
    }

    public void setBillMasId(Long billMasId) {
        this.billMasId = billMasId;
    }

    public Long getTaxCategory() {
        return taxCategory;
    }

    public void setTaxCategory(Long taxCategory) {
        this.taxCategory = taxCategory;
    }

    public String getRmNarration() {
        return rmNarration;
    }

    public void setRmNarration(String rmNarration) {
        this.rmNarration = rmNarration;
    }

    public Double getTotalDetAmount() {
        return totalDetAmount;
    }

    public void setTotalDetAmount(Double totalDetAmount) {
        this.totalDetAmount = totalDetAmount;
    }

    public double getTotalDemand() {
        return totalDemand;
    }

    public void setTotalDemand(double totalDemand) {
        this.totalDemand = totalDemand;
    }

    public String getCcnNum() {
        return ccnNum;
    }

    public void setCcnNum(String ccnNum) {
        this.ccnNum = ccnNum;
    }

    public String getBillNO() {
        return billNO;
    }

    public void setBillNO(String billNO) {
        this.billNO = billNO;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Double getBillOutStanding() {
        return billOutStanding;
    }

    public void setBillOutStanding(Double billOutStanding) {
        this.billOutStanding = billOutStanding;
    }

    public double getPayableAmount() {
        return payableAmount;
    }

    public void setPayableAmount(double payableAmount) {
        this.payableAmount = payableAmount;
    }

    public Double getDemandDetail() {
        return demandDetail;
    }

    public void setDemandDetail(Double demandDetail) {
        this.demandDetail = demandDetail;
    }

}
