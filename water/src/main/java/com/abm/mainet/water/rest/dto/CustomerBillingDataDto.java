package com.abm.mainet.water.rest.dto;

import java.math.BigDecimal;
import java.util.Date;

import com.abm.mainet.water.dto.TbWtCsmrAddDTO;

public class CustomerBillingDataDto {
	
	private static final long serialVersionUID = 363628731673659628L;

	private Integer srNo;

	private String ward;

	private Long csIdn;

	private String csCcn;

	private Long csCodDwzId2;            // BINDER

    private Long csCodDwzId3;   // folio
	
	private String csName;
	
	private String addressStr;
	
	
	private Long CcnMobileNo;

	private String CcnEmailId;

	private String csCodDwzId1;           //CCN_WATER_SUPP_ZONE

	private String csCcnStatus;  // MN01.....

	private String meterNo;

	private String mmOwnerShip;
	
	private String csGisRef;

	//CCN_CAT_CATEGORY

	 private String rateCode;
    private String groupCode;

    private Double rateCharge;

	//CCN_EFFECT_DATE

	private Double csEsWaterReq;  

	private Long noOfFlats;
	private String frequency;
	//METER_STATUS
	private String meterStatus;
	


	private Long slumNonSlum;

	//WORKING_NONWORKING

	private String cutOffDate;


	

	private String pmPropNo;
	//GCAT_CATEGORY
	private String ccnCategoryDesc;
	
	private BigDecimal totalOutstandingAmount;
	private Long groupCategory;
    private String groupsCategory;
    
    
    
	
	public BigDecimal getTotalOutstandingAmount() {
		return totalOutstandingAmount;
	}


	public void setTotalOutstandingAmount(BigDecimal totalOutstandingAmount) {
		this.totalOutstandingAmount = totalOutstandingAmount;
	}


	public Long getGroupCategory() {
		return groupCategory;
	}


	public void setGroupCategory(Long groupCategory) {
		this.groupCategory = groupCategory;
	}


	public String getGroupsCategory() {
		return groupsCategory;
	}


	public void setGroupsCategory(String groupsCategory) {
		this.groupsCategory = groupsCategory;
	}


	public Integer getSrNo() {
		return srNo;
	}


	public void setSrNo(Integer srNo) {
		this.srNo = srNo;
	}
	
	public String getAddressStr() {
		return addressStr;
	}


	public void setAddressStr(String addressStr) {
		this.addressStr = addressStr;
	}

	
	public Long getCcnMobileNo() {
		return CcnMobileNo;
	}


	public void setCcnMobileNo(Long ccnMobileNo) {
		CcnMobileNo = ccnMobileNo;
	}
	
	public String getMeterStatus() {
		return meterStatus;
	}


	public void setMeterStatus(String meterStatus) {
		this.meterStatus = meterStatus;
	}

	public String getCcnCategoryDesc() {
		return ccnCategoryDesc;
	}


	public void setCcnCategoryDesc(String ccnCategoryDesc) {
		this.ccnCategoryDesc = ccnCategoryDesc;
	}


	

	public String getWard() {
		return ward;
	}


	public void setWard(String ward) {
		this.ward = ward;
	}


	public Long getCsIdn() {
		return csIdn;
	}


	public void setCsIdn(Long csIdn) {
		this.csIdn = csIdn;
	}


	public String getCsCcn() {
		return csCcn;
	}


	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}


	public Long getCsCodDwzId2() {
		return csCodDwzId2;
	}


	public void setCsCodDwzId2(Long csCodDwzId2) {
		this.csCodDwzId2 = csCodDwzId2;
	}


	public Long getCsCodDwzId3() {
		return csCodDwzId3;
	}


	public void setCsCodDwzId3(Long csCodDwzId3) {
		this.csCodDwzId3 = csCodDwzId3;
	}


	public String getCsName() {
		return csName;
	}


	public void setCsName(String csName) {
		this.csName = csName;
	}


	

	

	


	public String getCcnEmailId() {
		return CcnEmailId;
	}


	public void setCcnEmailId(String ccnEmailId) {
		CcnEmailId = ccnEmailId;
	}


	public String getCsCodDwzId1() {
		return csCodDwzId1;
	}


	public void setCsCodDwzId1(String csCodDwzId1) {
		this.csCodDwzId1 = csCodDwzId1;
	}


	public String getCsCcnStatus() {
		return csCcnStatus;
	}


	public void setCsCcnStatus(String csCcnStatus) {
		this.csCcnStatus = csCcnStatus;
	}


	public String getMeterNo() {
		return meterNo;
	}


	public void setMeterNo(String meterNo) {
		this.meterNo = meterNo;
	}


	public String getMmOwnerShip() {
		return mmOwnerShip;
	}


	public void setMmOwnerShip(String mmOwnerShip) {
		this.mmOwnerShip = mmOwnerShip;
	}


	public String getCsGisRef() {
		return csGisRef;
	}


	public void setCsGisRef(String csGisRef) {
		this.csGisRef = csGisRef;
	}


	public String getRateCode() {
		return rateCode;
	}


	public void setRateCode(String rateCode) {
		this.rateCode = rateCode;
	}


	public String getGroupCode() {
		return groupCode;
	}


	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}


	public Double getRateCharge() {
		return rateCharge;
	}


	public void setRateCharge(Double rateCharge) {
		this.rateCharge = rateCharge;
	}


	public Double getCsEsWaterReq() {
		return csEsWaterReq;
	}


	public void setCsEsWaterReq(Double csEsWaterReq) {
		this.csEsWaterReq = csEsWaterReq;
	}


	public Long getNoOfFlats() {
		return noOfFlats;
	}


	public void setNoOfFlats(Long noOfFlats) {
		this.noOfFlats = noOfFlats;
	}


	public String getFrequency() {
		return frequency;
	}


	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}


	public Long getSlumNonSlum() {
		return slumNonSlum;
	}


	public void setSlumNonSlum(Long slumNonSlum) {
		this.slumNonSlum = slumNonSlum;
	}


	public String getCutOffDate() {
		return cutOffDate;
	}


	public void setCutOffDate(String cutOffDate) {
		this.cutOffDate = cutOffDate;
	}


	public String getPmPropNo() {
		return pmPropNo;
	}


	public void setPmPropNo(String pmPropNo) {
		this.pmPropNo = pmPropNo;
	}


	

}
