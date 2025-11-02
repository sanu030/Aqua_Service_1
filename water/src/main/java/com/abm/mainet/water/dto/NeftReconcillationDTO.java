package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

public class NeftReconcillationDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 6531836766901407824L;

     private Long  srNo;
     private String   product;	
     @NotNull
     @NotEmpty
     private String  abmNeftUtrNo;
     @NotNull
     @NotEmpty
     private String   abmNeftBankAccNo;
     private String corporateLocation;
     @NotNull
     private Double   abmNeftCollAmnt;
     private Long depositBranchCode;
     private String depositBranchName;
     private String  abmNeftDateTime;
     private String   journalNumberUtr;
     private String  returnReason;
     private String    dealerCode;
     private String  dealerName;
     private Long  pinCode;
     private String   regionName;
     private String  district;
     private String   location;
     private String   additionalField1;
     private String   additionalField2;	
     private String   additionalField3;
     private String  additionalField4;
     private String  additionalField5;
     private String   additionalField6;
     private String   additionalField7;
     private String   additionalField8;
     private String   additionalField9;
     private String   additionalField10;
     private Long creditAccountNumber;
     private String abmNeftFileName;
     private Long abmtranId;
     private String abmNeftIfscCode;
     private String abmNeftRemitter;
     private Long csvType;
     
     
     
     private String errorMessage;
     
	public Long getSrNo() {
		return srNo;
	}
	public void setSrNo(Long srNo) {
		this.srNo = srNo;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	
	public String getAbmNeftUtrNo() {
		return abmNeftUtrNo;
	}
	public void setAbmNeftUtrNo(String abmNeftUtrNo) {
		this.abmNeftUtrNo = abmNeftUtrNo;
	}
	 
	 
	public Long getDepositBranchCode() {
		return depositBranchCode;
	}
	public void setDepositBranchCode(Long depositBranchCode) {
		this.depositBranchCode = depositBranchCode;
	}
	public String getDepositBranchName() {
		return depositBranchName;
	}
	public void setDepositBranchName(String depositBranchName) {
		this.depositBranchName = depositBranchName;
	}
	
	 
	 
	public String getCorporateLocation() {
		return corporateLocation;
	}
	public void setCorporateLocation(String corporateLocation) {
		this.corporateLocation = corporateLocation;
	}
	public String getAbmNeftBankAccNo() {
		return abmNeftBankAccNo;
	}
	public void setAbmNeftBankAccNo(String abmNeftBankAccNo) {
		this.abmNeftBankAccNo = abmNeftBankAccNo;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getAbmNeftDateTime() {
		return abmNeftDateTime;
	}
	public void setAbmNeftDateTime(String abmNeftDateTime) {
		this.abmNeftDateTime = abmNeftDateTime;
	}
	public String getJournalNumberUtr() {
		return journalNumberUtr;
	}
	public void setJournalNumberUtr(String journalNumberUtr) {
		this.journalNumberUtr = journalNumberUtr;
	}
	public String getReturnReason() {
		return returnReason;
	}
	public void setReturnReason(String returnReason) {
		this.returnReason = returnReason;
	}
	public String getDealerCode() {
		return dealerCode;
	}
	public void setDealerCode(String dealerCode) {
		this.dealerCode = dealerCode;
	}
	public String getDealerName() {
		return dealerName;
	}
	public void setDealerName(String dealerName) {
		this.dealerName = dealerName;
	}
	public Long getPinCode() {
		return pinCode;
	}
	public void setPinCode(Long pinCode) {
		this.pinCode = pinCode;
	}
	public String getRegionName() {
		return regionName;
	}
	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getAdditionalField1() {
		return additionalField1;
	}
	public void setAdditionalField1(String additionalField1) {
		this.additionalField1 = additionalField1;
	}
	public String getAdditionalField2() {
		return additionalField2;
	}
	public void setAdditionalField2(String additionalField2) {
		this.additionalField2 = additionalField2;
	}
	public String getAdditionalField3() {
		return additionalField3;
	}
	public void setAdditionalField3(String additionalField3) {
		this.additionalField3 = additionalField3;
	}
	public String getAdditionalField4() {
		return additionalField4;
	}
	public void setAdditionalField4(String additionalField4) {
		this.additionalField4 = additionalField4;
	}
	public String getAdditionalField5() {
		return additionalField5;
	}
	public void setAdditionalField5(String additionalField5) {
		this.additionalField5 = additionalField5;
	}
	public String getAdditionalField6() {
		return additionalField6;
	}
	public void setAdditionalField6(String additionalField6) {
		this.additionalField6 = additionalField6;
	}
	public String getAdditionalField7() {
		return additionalField7;
	}
	public void setAdditionalField7(String additionalField7) {
		this.additionalField7 = additionalField7;
	}
	public String getAdditionalField8() {
		return additionalField8;
	}
	public void setAdditionalField8(String additionalField8) {
		this.additionalField8 = additionalField8;
	}
	public String getAdditionalField9() {
		return additionalField9;
	}
	public void setAdditionalField9(String additionalField9) {
		this.additionalField9 = additionalField9;
	}
	public String getAdditionalField10() {
		return additionalField10;
	}
	public void setAdditionalField10(String additionalField10) {
		this.additionalField10 = additionalField10;
	}
	public Long getCreditAccountNumber() {
		return creditAccountNumber;
	}
	public void setCreditAccountNumber(Long creditAccountNumber) {
		this.creditAccountNumber = creditAccountNumber;
	}
	public String getAbmNeftFileName() {
		return abmNeftFileName;
	}
	public void setAbmNeftFileName(String abmNeftFileName) {
		this.abmNeftFileName = abmNeftFileName;
	}
	 
	public Double getAbmNeftCollAmnt() {
		return abmNeftCollAmnt;
	}
	public void setAbmNeftCollAmnt(Double abmNeftCollAmnt) {
		this.abmNeftCollAmnt = abmNeftCollAmnt;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public Long getAbmtranId() {
		return abmtranId;
	}
	public void setAbmtranId(Long abmtranId) {
		this.abmtranId = abmtranId;
	}
	public String getAbmNeftIfscCode() {
		return abmNeftIfscCode;
	}
	public void setAbmNeftIfscCode(String abmNeftIfscCode) {
		this.abmNeftIfscCode = abmNeftIfscCode;
	}
	public String getAbmNeftRemitter() {
		return abmNeftRemitter;
	}
	public void setAbmNeftRemitter(String abmNeftRemitter) {
		this.abmNeftRemitter = abmNeftRemitter;
	}
	public Long getCsvType() {
		return csvType;
	}
	public void setCsvType(Long csvType) {
		this.csvType = csvType;
	}
  

}
