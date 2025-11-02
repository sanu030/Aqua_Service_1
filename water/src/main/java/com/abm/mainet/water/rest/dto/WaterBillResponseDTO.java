package com.abm.mainet.water.rest.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.water.dto.WaterBillTaxDTO;

/**
 * @author Rahul.Yadav
 *
 */
public class WaterBillResponseDTO implements Serializable {

    private static final long serialVersionUID = 363628731673659628L;

    private double rebateAmount;

    private double excessAmount;

    private double balanceExcessAmount;

    public double getBalanceExcessAmount() {
        return balanceExcessAmount;
    }

    public void setBalanceExcessAmount(final double balanceExcessAmount) {
        this.balanceExcessAmount = balanceExcessAmount;
    }

    private Map<Long, Double> details = new HashMap<>(0);

    private Map<Long, Long> billdetailsId = new HashMap<>(0);

    private String status;

    private Long csIdn;

    private double totalPayableAmount;

    private long applicationNumber;

    private String receiptNo;

    private List<WaterBillTaxDTO> taxes = new ArrayList<>(0);

    private ApplicantDetailDTO applicantDto = new ApplicantDetailDTO();

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public Map<Long, Double> getDetails() {
        return details;
    }

    public void setDetails(final Map<Long, Double> details) {
        this.details = details;
    }

    public Long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(final Long csIdn) {
        this.csIdn = csIdn;
    }

    public double getTotalPayableAmount() {
        return totalPayableAmount;
    }

    public void setTotalPayableAmount(final double totalPayableAmount) {
        this.totalPayableAmount = totalPayableAmount;
    }

    public Map<Long, Long> getBilldetailsId() {
        return billdetailsId;
    }

    public void setBilldetailsId(final Map<Long, Long> billdetailsId) {
        this.billdetailsId = billdetailsId;
    }

    public long getApplicationNumber() {
        return applicationNumber;
    }

    public void setApplicationNumber(final long applicationNumber) {
        this.applicationNumber = applicationNumber;
    }

    public double getRebateAmount() {
        return rebateAmount;
    }

    public void setRebateAmount(final double rebateAmount) {
        this.rebateAmount = rebateAmount;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public double getExcessAmount() {
        return excessAmount;
    }

    public void setExcessAmount(final double excessAmount) {
        this.excessAmount = excessAmount;
    }

    public List<WaterBillTaxDTO> getTaxes() {
        return taxes;
    }

    public void setTaxes(final List<WaterBillTaxDTO> taxes) {
        this.taxes = taxes;
    }

    public ApplicantDetailDTO getApplicantDto() {
        return applicantDto;
    }

    public void setApplicantDto(final ApplicantDetailDTO applicantDto) {
        this.applicantDto = applicantDto;
    }

}
