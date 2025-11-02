package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dto.TelescopicStructureDto;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class TbWtCsmrInfoDTO implements Serializable {

    private static final long serialVersionUID = 8175849899023870623L;

    private Long csIdn;

    private String csCcn;

    private Long csCcnIdnId;

    private String csOldCcn;

    private String pmPropNo;

    private String csTitle;

    private String csName;

    private String csMname;

    private String csLname;

    private String csOldName;

    private String csOldContactPerson;

    private String csEmail;

    private String csIsBillingActive;

    private String csStatus;      // Should not be used.

    private Long csStatusType;    // Should not be used.

    private Long csCcnType;

    private Long csNoOfUsers;

    private Long csNoOfTaps;

    private Long csMeteredCcn;

    private String csFlag;

    private Date csDate;

    private Long plumId;

    private String csCcnStatus;  // MN01.....

    private Date csFromDt;

    private Date csToDt;

    private String csPorted;

    private Long csLiStatus;    // NOt in use

    private String csBulkEntry;   // NOt in use

    private String csGisRef;      // NOt in use

    private Long csUid;          // NOt in use

    private String csPtFlag;     // NOt in use

    private Date csTFromDate;    // NOt in use

    private Date csTToDate;     // NOt in use

    private String csBplFlag;   // NOt in use

    private String csBplNo;      // NOt in use

    private Long csCcnSize;         // Prefix

    private Long csNoOfFamlies;

    private Long csCpdApt;            // NOt in use

    private Double csEsWaterReq;  // TODO REMOVE

    private Double csDisCap;

    private String csSewrageId;

    private String csReason;

    private Long csServiceCharge;

    private Long csMeterId;

    private Long csType;

    private Long csTypeCategory;

    private Long csGroupId;          // NOt in use

    private Long csRateId;         // NOt in use

    private String csLink;         // PARENT CCN NUM

    private Long csQuotaKl;    // NOt in use

    private String csCaseN;

    private Long csSecId;

    private String csGstNo;          // NOt in use

    private Long csLpcd;

    private String csOwnOtion1;

    private Long csMeterSize;

    private String csCodDwzId1;           // WATER SUPPLY

    private Long csCodDwzId2;            // BINDER

    private Long csCodDwzId3;         // folio

    private Long csCodDwzId4;

    private Long csCodDwzId;

    private Long csTrmGroup1;                // TRF PREFIX

    private Long csTrmGroup2;

    private Long csTrmGroup3;

    private Long csTrmGroup4;

    private Long csTrmGroup5;

    private Long csCcnCategory1;         // NOT IN USE

    private Long csCcnCategory2;

    private Long csCcnCategory3;

    private Long csCcnCategory4;

    private Long csCcnCategory5;

    private Long fqID;              // FEQ PREFIX

    private String isDeleted;

    private Long locId;

    private Long apmApplicationId;

    private Date csApplDate;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private String binderNumber;

    private String folioNumber;

    private String locName;

    private String mmOwnerShip;

    private String mmMake;

    private char pcFlg;

    private String rule;
    // ----------------------------------
    private Long subRule;

    private String billingRule;

    private String rateCode;
    private String groupCode;
    private Long noOfFlats;
    private Long groupCategory;
    private String groupsCategory;

    private Long csRateCode;

    private Long sewerageChrAlwd;

    private Long slumNonSlum;

    private String fifo;

    private String frequency;

    private Long mmMtrSize;
    

    private List<AdditionalOwnerInfoDTO> ownerList = null;

    private TbWtCsmrAddDTO address = null;

    private String typeOfApplication;

    private String plumberNumber;

    private String meterNonMeter;

    private String meterNo;

    private String trmGroupDesc;

    private String ccnCategoryDesc;

    private String sectionDesc;

    private String cutStatus;

    private String ccnSizeDesc;

    private String groupCategoryDesc;

    private String oldNewConnFlag;

    private String seasonalActivity;

    private String csIdnNumber;

    private String nameOfCommiteeNal;// Defect #9479

    private Long initialReading;
    private Long actualReading;

    private String connectionDate;
    
    private String lattitude;
    
    private String longitude;
    
    private String authName;
    
    private String authMobileNo;
    
    private String authEmailId;
    
    private String archtName;
    
    private String archtEmailId;
    
    @org.codehaus.jackson.annotate.JsonIgnore
    private TelescopicStructureDto telescopicStructureDto;
    
    private Double securityDeposit;
    
    private Long editCsIdn;
    
	private Date approvalDate;
	
	private Long approvalBy;

	private String approvalStatus;

	private String remark;
	
	private Long parentId;
	
	private String receiptNo;

	private String editFlag = MainetConstants.FlagN;
	
	private Date cutOffDate;
	
	private String cutReason;
	
	private Long cutOffReading;
	
	private String billPrint;
	
	private String oldMtrNO;
	
	private Long oldMeterSize;
	
	private String oldMtrmake;
    
	private String oldOwnership;
	
	private String oldmeterNonMeter;
	
	private String sacAddress;
	
	private String manufacturingYear;
    /**
     * @return the groupCategory
     */
    public Long getGroupCategory() {
        return groupCategory;
    }

    /**
     * @param groupCategory the groupCategory to set
     */
    public void setGroupCategory(Long groupCategory) {
        this.groupCategory = groupCategory;
    }

    @JsonIgnore
    private WtMeterReadingDetDTO meterReadingDto;

    public String getRule() {
        return rule;
    }

    public void setRule(String rule) {
        this.rule = rule;
    }

    public Long getSubRule() {
        return subRule;
    }

    public void setSubRule(Long subRule) {
        this.subRule = subRule;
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

    public Long getCsCcnIdnId() {
        return csCcnIdnId;
    }

    public void setCsCcnIdnId(Long csCcnIdnId) {
        this.csCcnIdnId = csCcnIdnId;
    }

    public String getCsOldCcn() {
        return csOldCcn;
    }

    public void setCsOldCcn(String csOldCcn) {
        this.csOldCcn = csOldCcn;
    }

    public String getPmPropNo() {
        return pmPropNo;
    }

    public void setPmPropNo(String pmPropNo) {
        this.pmPropNo = pmPropNo;
    }

    public String getCsTitle() {
        return csTitle;
    }

    public void setCsTitle(String csTitle) {
        this.csTitle = csTitle;
    }

    public String getCsName() {
        return csName;
    }

    public void setCsName(String csName) {
        this.csName = csName;
    }

    public String getCsMname() {
        return csMname;
    }

    public void setCsMname(String csMname) {
        this.csMname = csMname;
    }

    public String getCsLname() {
        return csLname;
    }

    public void setCsLname(String csLname) {
        this.csLname = csLname;
    }

    public String getCsOldName() {
        return csOldName;
    }

    public void setCsOldName(String csOldName) {
        this.csOldName = csOldName;
    }

    public String getCsOldContactPerson() {
        return csOldContactPerson;
    }

    public void setCsOldContactPerson(String csOldContactPerson) {
        this.csOldContactPerson = csOldContactPerson;
    }

    public String getCsEmail() {
        return csEmail;
    }

    public void setCsEmail(String csEmail) {
        this.csEmail = csEmail;
    }

    public String getCsIsBillingActive() {
        return csIsBillingActive;
    }

    public void setCsIsBillingActive(String csIsBillingActive) {
        this.csIsBillingActive = csIsBillingActive;
    }

    public String getCsStatus() {
        return csStatus;
    }

    public void setCsStatus(String csStatus) {
        this.csStatus = csStatus;
    }

    public Long getCsStatusType() {
        return csStatusType;
    }

    public void setCsStatusType(Long csStatusType) {
        this.csStatusType = csStatusType;
    }

    public Long getCsCcnType() {
        return csCcnType;
    }

    public void setCsCcnType(Long csCcnType) {
        this.csCcnType = csCcnType;
    }

    public Long getCsNoOfUsers() {
        return csNoOfUsers;
    }

    public void setCsNoOfUsers(Long csNoOfUsers) {
        this.csNoOfUsers = csNoOfUsers;
    }

    public Long getCsNoOfTaps() {
        return csNoOfTaps;
    }

    public void setCsNoOfTaps(Long csNoOfTaps) {
        this.csNoOfTaps = csNoOfTaps;
    }

    public Long getCsMeteredCcn() {
        return csMeteredCcn;
    }

    public void setCsMeteredCcn(Long csMeteredCcn) {
        this.csMeteredCcn = csMeteredCcn;
    }

    public String getCsFlag() {
        return csFlag;
    }

    public void setCsFlag(String csFlag) {
        this.csFlag = csFlag;
    }

    public Date getCsDate() {
        return csDate;
    }

    public void setCsDate(Date csDate) {
        this.csDate = csDate;
    }

    public Long getPlumId() {
        return plumId;
    }

    public void setPlumId(Long plumId) {
        this.plumId = plumId;
    }

    public String getCsCcnStatus() {
        return csCcnStatus;
    }

    public void setCsCcnStatus(String csCcnStatus) {
        this.csCcnStatus = csCcnStatus;
    }

    public Date getCsFromDt() {
        return csFromDt;
    }

    public void setCsFromDt(Date csFromDt) {
        this.csFromDt = csFromDt;
    }

    public Date getCsToDt() {
        return csToDt;
    }

    public void setCsToDt(Date csToDt) {
        this.csToDt = csToDt;
    }

    public String getCsPorted() {
        return csPorted;
    }

    public void setCsPorted(String csPorted) {
        this.csPorted = csPorted;
    }

    public Long getCsLiStatus() {
        return csLiStatus;
    }

    public void setCsLiStatus(Long csLiStatus) {
        this.csLiStatus = csLiStatus;
    }

    public String getCsBulkEntry() {
        return csBulkEntry;
    }

    public void setCsBulkEntry(String csBulkEntry) {
        this.csBulkEntry = csBulkEntry;
    }

    public String getCsGisRef() {
        return csGisRef;
    }

    public void setCsGisRef(String csGisRef) {
        this.csGisRef = csGisRef;
    }

    public Long getCsUid() {
        return csUid;
    }

    public void setCsUid(Long csUid) {
        this.csUid = csUid;
    }

    public String getCsPtFlag() {
        return csPtFlag;
    }

    public void setCsPtFlag(String csPtFlag) {
        this.csPtFlag = csPtFlag;
    }

    public Double getCsDisCap() {
        return csDisCap;
    }

    public void setCsDisCap(Double csDisCap) {
        this.csDisCap = csDisCap;
    }

    public Date getCsTFromDate() {
        return csTFromDate;
    }

    public void setCsTFromDate(Date csTFromDate) {
        this.csTFromDate = csTFromDate;
    }

    public Date getCsTToDate() {
        return csTToDate;
    }

    public void setCsTToDate(Date csTToDate) {
        this.csTToDate = csTToDate;
    }

    public String getCsBplFlag() {
        return csBplFlag;
    }

    public void setCsBplFlag(String csBplFlag) {
        this.csBplFlag = csBplFlag;
    }

    public String getCsBplNo() {
        return csBplNo;
    }

    public void setCsBplNo(String csBplNo) {
        this.csBplNo = csBplNo;
    }

    public Long getCsCcnSize() {
        return csCcnSize;
    }

    public void setCsCcnSize(Long csCcnSize) {
        this.csCcnSize = csCcnSize;
    }

    public Long getCsNoOfFamlies() {
        return csNoOfFamlies;
    }

    public void setCsNoOfFamlies(Long csNoOfFamlies) {
        this.csNoOfFamlies = csNoOfFamlies;
    }

    public Long getCsCpdApt() {
        return csCpdApt;
    }

    public void setCsCpdApt(Long csCpdApt) {
        this.csCpdApt = csCpdApt;
    }

    public Double getCsEsWaterReq() {
        return csEsWaterReq;
    }

    public void setCsEsWaterReq(Double csEsWaterReq) {
        this.csEsWaterReq = csEsWaterReq;
    }

    public String getCsSewrageId() {
        return csSewrageId;
    }

    public void setCsSewrageId(String csSewrageId) {
        this.csSewrageId = csSewrageId;
    }

    public String getCsReason() {
        return csReason;
    }

    public void setCsReason(String csReason) {
        this.csReason = csReason;
    }

    public Long getCsServiceCharge() {
        return csServiceCharge;
    }

    public void setCsServiceCharge(Long csServiceCharge) {
        this.csServiceCharge = csServiceCharge;
    }

    public Long getCsMeterId() {
        return csMeterId;
    }

    public void setCsMeterId(Long csMeterId) {
        this.csMeterId = csMeterId;
    }

    public Long getCsType() {
        return csType;
    }

    public void setCsType(Long csType) {
        this.csType = csType;
    }

    public Long getCsTypeCategory() {
        return csTypeCategory;
    }

    public void setCsTypeCategory(Long csTypeCategory) {
        this.csTypeCategory = csTypeCategory;
    }

    public Long getCsGroupId() {
        return csGroupId;
    }

    public void setCsGroupId(Long csGroupId) {
        this.csGroupId = csGroupId;
    }

    public Long getCsRateId() {
        return csRateId;
    }

    public void setCsRateId(Long csRateId) {
        this.csRateId = csRateId;
    }

    public String getCsLink() {
        return csLink;
    }

    public void setCsLink(String csLink) {
        this.csLink = csLink;
    }

    public Long getCsQuotaKl() {
        return csQuotaKl;
    }

    public void setCsQuotaKl(Long csQuotaKl) {
        this.csQuotaKl = csQuotaKl;
    }

    public String getCsCaseN() {
        return csCaseN;
    }

    public void setCsCaseN(String csCaseN) {
        this.csCaseN = csCaseN;
    }

    public Long getCsSecId() {
        return csSecId;
    }

    public void setCsSecId(Long csSecId) {
        this.csSecId = csSecId;
    }

    public String getCsGstNo() {
        return csGstNo;
    }

    public void setCsGstNo(String csGstNo) {
        this.csGstNo = csGstNo;
    }

    public Long getCsLpcd() {
        return csLpcd;
    }

    public void setCsLpcd(Long csLpcd) {
        this.csLpcd = csLpcd;
    }

    public String getCsOwnOtion1() {
        return csOwnOtion1;
    }

    public void setCsOwnOtion1(String csOwnOtion1) {
        this.csOwnOtion1 = csOwnOtion1;
    }

    public Long getCsMeterSize() {
        return csMeterSize;
    }

    public void setCsMeterSize(Long csMeterSize) {
        this.csMeterSize = csMeterSize;
    }

    public String getCsCodDwzId1() {
        return csCodDwzId1;
    }

    public void setCsCodDwzId1(String csCodDwzId1) {
        this.csCodDwzId1 = csCodDwzId1;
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

    public Long getCsCodDwzId4() {
        return csCodDwzId4;
    }

    public void setCsCodDwzId4(Long csCodDwzId4) {
        this.csCodDwzId4 = csCodDwzId4;
    }

    public Long getCsCodDwzId() {
        return csCodDwzId;
    }

    public void setCsCodDwzId(Long csCodDwzId) {
        this.csCodDwzId = csCodDwzId;
    }

    public Long getCsTrmGroup1() {
        return csTrmGroup1;
    }

    public void setCsTrmGroup1(Long csTrmGroup1) {
        this.csTrmGroup1 = csTrmGroup1;
    }

    public Long getCsTrmGroup2() {
        return csTrmGroup2;
    }

    public void setCsTrmGroup2(Long csTrmGroup2) {
        this.csTrmGroup2 = csTrmGroup2;
    }

    public Long getCsTrmGroup3() {
        return csTrmGroup3;
    }

    public void setCsTrmGroup3(Long csTrmGroup3) {
        this.csTrmGroup3 = csTrmGroup3;
    }

    public Long getCsTrmGroup4() {
        return csTrmGroup4;
    }

    public void setCsTrmGroup4(Long csTrmGroup4) {
        this.csTrmGroup4 = csTrmGroup4;
    }

    public Long getCsTrmGroup5() {
        return csTrmGroup5;
    }

    public void setCsTrmGroup5(Long csTrmGroup5) {
        this.csTrmGroup5 = csTrmGroup5;
    }

    public Long getCsCcnCategory1() {
        return csCcnCategory1;
    }

    public void setCsCcnCategory1(Long csCcnCategory1) {
        this.csCcnCategory1 = csCcnCategory1;
    }

    public Long getCsCcnCategory2() {
        return csCcnCategory2;
    }

    public void setCsCcnCategory2(Long csCcnCategory2) {
        this.csCcnCategory2 = csCcnCategory2;
    }

    public Long getCsCcnCategory3() {
        return csCcnCategory3;
    }

    public void setCsCcnCategory3(Long csCcnCategory3) {
        this.csCcnCategory3 = csCcnCategory3;
    }

    public Long getCsCcnCategory4() {
        return csCcnCategory4;
    }

    public void setCsCcnCategory4(Long csCcnCategory4) {
        this.csCcnCategory4 = csCcnCategory4;
    }

    public Long getCsCcnCategory5() {
        return csCcnCategory5;
    }

    public void setCsCcnCategory5(Long csCcnCategory5) {
        this.csCcnCategory5 = csCcnCategory5;
    }

    public Long getFqID() {
        return fqID;
    }

    public void setFqID(Long fqID) {
        this.fqID = fqID;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public Long getLocId() {
        return locId;
    }

    public void setLocId(Long locId) {
        this.locId = locId;
    }

    public Long getApmApplicationId() {
        return apmApplicationId;
    }

    public void setApmApplicationId(Long apmApplicationId) {
        this.apmApplicationId = apmApplicationId;
    }

    public Date getCsApplDate() {
        return csApplDate;
    }

    public void setCsApplDate(Date csApplDate) {
        this.csApplDate = csApplDate;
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

    public String getBinderNumber() {
        return binderNumber;
    }

    public void setBinderNumber(String binderNumber) {
        this.binderNumber = binderNumber;
    }

    public String getFolioNumber() {
        return folioNumber;
    }

    public void setFolioNumber(String folioNumber) {
        this.folioNumber = folioNumber;
    }

    public String getBillingRule() {
        return billingRule;
    }

    public void setBillingRule(String billingRule) {
        this.billingRule = billingRule;
    }

    public WtMeterReadingDetDTO getMeterReadingDto() {
        return meterReadingDto;
    }

    public void setMeterReadingDto(WtMeterReadingDetDTO meterReadingDto) {
        this.meterReadingDto = meterReadingDto;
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

    public Long getNoOfFlats() {
        return noOfFlats;
    }

    public void setNoOfFlats(Long noOfFlats) {
        this.noOfFlats = noOfFlats;
    }

    public String getLocName() {
        return locName;
    }

    public void setLocName(String locName) {
        this.locName = locName;
    }

    public String getMmOwnerShip() {
        return mmOwnerShip;
    }

    public void setMmOwnerShip(String mmOwnerShip) {
        this.mmOwnerShip = mmOwnerShip;
    }

    public String getMmMake() {
        return mmMake;
    }

    public void setMmMake(String mmMake) {
        this.mmMake = mmMake;
    }

    public char getPcFlg() {
        return pcFlg;
    }

    public void setPcFlg(char pcFlg) {
        this.pcFlg = pcFlg;
    }

    public Long getSewerageChrAlwd() {
        return sewerageChrAlwd;
    }

    public void setSewerageChrAlwd(Long sewerageChrAlwd) {
        this.sewerageChrAlwd = sewerageChrAlwd;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public List<AdditionalOwnerInfoDTO> getOwnerList() {
        return ownerList;
    }
    
    public void setOwnerList(List<AdditionalOwnerInfoDTO> ownerList) {
        this.ownerList = ownerList;
    }

    public String getTypeOfApplication() {
        return typeOfApplication;
    }

    public void setTypeOfApplication(String typeOfApplication) {
        this.typeOfApplication = typeOfApplication;
    }

    public TbWtCsmrAddDTO getAddress() {
        return address;
    }

    public void setAddress(TbWtCsmrAddDTO address) {
        this.address = address;
    }

    public String getPlumberNumber() {
        return plumberNumber;
    }

    public void setPlumberNumber(String plumberNumber) {
        this.plumberNumber = plumberNumber;
    }

    public Long getSlumNonSlum() {
        return slumNonSlum;
    }

    public void setSlumNonSlum(Long slumNonSlum) {
        this.slumNonSlum = slumNonSlum;
    }

    public String getMeterNonMeter() {
        return meterNonMeter;
    }

    public void setMeterNonMeter(String meterNonMeter) {
        this.meterNonMeter = meterNonMeter;
    }

    public String getFifo() {
        return fifo;
    }

    public void setFifo(String fifo) {
        this.fifo = fifo;
    }

    public String getMeterNo() {
        return meterNo;
    }

    public void setMeterNo(String meterNo) {
        this.meterNo = meterNo;
    }

    public String getTrmGroupDesc() {
        return trmGroupDesc;
    }

    public void setTrmGroupDesc(String trmGroupDesc) {
        this.trmGroupDesc = trmGroupDesc;
    }

    public String getCcnCategoryDesc() {
        return ccnCategoryDesc;
    }

    public void setCcnCategoryDesc(String ccnCategoryDesc) {
        this.ccnCategoryDesc = ccnCategoryDesc;
    }

    public String getSectionDesc() {
        return sectionDesc;
    }

    public void setSectionDesc(String sectionDesc) {
        this.sectionDesc = sectionDesc;
    }

    public String getGroupCategoryDesc() {
        return groupCategoryDesc;
    }

    public void setGroupCategoryDesc(String groupCategoryDesc) {
        this.groupCategoryDesc = groupCategoryDesc;
    }

    public String getCutStatus() {
        return cutStatus;
    }

    public void setCutStatus(String cutStatus) {
        this.cutStatus = cutStatus;
    }

    public String getCcnSizeDesc() {
        return ccnSizeDesc;
    }

    public void setCcnSizeDesc(String ccnSizeDesc) {
        this.ccnSizeDesc = ccnSizeDesc;
    }

    public String getGroupsCategory() {
        return groupsCategory;
    }

    public void setGroupsCategory(String groupsCategory) {
        this.groupsCategory = groupsCategory;
    }

    public Long getCsRateCode() {
        return csRateCode;
    }

    public void setCsRateCode(Long csRateCode) {
        this.csRateCode = csRateCode;
    }

    public String getOldNewConnFlag() {
        return oldNewConnFlag;
    }

    public void setOldNewConnFlag(String oldNewConnFlag) {
        this.oldNewConnFlag = oldNewConnFlag;
    }

    public String getSeasonalActivity() {
        return seasonalActivity;
    }

    public void setSeasonalActivity(String seasonalActivity) {
        this.seasonalActivity = seasonalActivity;
    }

    public String getCsIdnNumber() {
        return csIdnNumber;
    }

    public void setCsIdnNumber(String csIdnNumber) {
        this.csIdnNumber = csIdnNumber;
    }

    public String getNameOfCommiteeNal() {
        return nameOfCommiteeNal;
    }

    public void setNameOfCommiteeNal(String nameOfCommiteeNal) {
        this.nameOfCommiteeNal = nameOfCommiteeNal;
    }

    public Long getMmMtrSize() {
        return mmMtrSize;
    }

    public void setMmMtrSize(Long mmMtrSize) {
        this.mmMtrSize = mmMtrSize;
    }

    public Long getInitialReading() {
        return initialReading;
    }

    public void setInitialReading(Long initialReading) {
        this.initialReading = initialReading;
    }

    public Long getActualReading() {
        return actualReading;
    }

    public void setActualReading(Long actualReading) {
        this.actualReading = actualReading;
    }

    public String getConnectionDate() {
        return connectionDate;
    }

    public void setConnectionDate(String connectionDate) {
        this.connectionDate = connectionDate;
    }

	public String getLattitude() {
		return lattitude;
	}

	public void setLattitude(String lattitude) {
		this.lattitude = lattitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getAuthName() {
		return authName;
	}

	public void setAuthName(String authName) {
		this.authName = authName;
	}

	public String getAuthMobileNo() {
		return authMobileNo;
	}

	public void setAuthMobileNo(String authMobileNo) {
		this.authMobileNo = authMobileNo;
	}

	public String getAuthEmailId() {
		return authEmailId;
	}

	public void setAuthEmailId(String authEmailId) {
		this.authEmailId = authEmailId;
	}

	public TelescopicStructureDto getTelescopicStructureDto() {
		return telescopicStructureDto;
	}

	public Double getSecurityDeposit() {
		return securityDeposit;
	}

	public void setTelescopicStructureDto(TelescopicStructureDto telescopicStructureDto) {
		this.telescopicStructureDto = telescopicStructureDto;
	}

	public void setSecurityDeposit(Double securityDeposit) {
		this.securityDeposit = securityDeposit;
	}

	public String getEditFlag() {
		return editFlag;
	}

	public void setEditFlag(String editFlag) {
		this.editFlag = editFlag;
	}

	public Date getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
	}

	public Long getApprovalBy() {
		return approvalBy;
	}

	public void setApprovalBy(Long approvalBy) {
		this.approvalBy = approvalBy;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Long getEditCsIdn() {
		return editCsIdn;
	}

	public void setEditCsIdn(Long editCsIdn) {
		this.editCsIdn = editCsIdn;
	}

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getArchtName() {
        return archtName;
    }

    public String getArchtEmailId() {
        return archtEmailId;
    }

    public void setArchtName(String archtName) {
        this.archtName = archtName;
    }

    public void setArchtEmailId(String archtEmailId) {
        this.archtEmailId = archtEmailId;
    }

	public Date getCutOffDate() {
		return cutOffDate;
	}

	public void setCutOffDate(Date cutOffDate) {
		this.cutOffDate = cutOffDate;
	}

	public String getCutReason() {
		return cutReason;
	}

	public void setCutReason(String cutReason) {
		this.cutReason = cutReason;
	}

	public Long getCutOffReading() {
		return cutOffReading;
	}

	public void setCutOffReading(Long cutOffReading) {
		this.cutOffReading = cutOffReading;
	}

    public String getBillPrint() {
        return billPrint;
    }

    public void setBillPrint(String billPrint) {
        this.billPrint = billPrint;
    }
     
	 public String getOldMtrNO() {
		return oldMtrNO;
	}

	public void setOldMtrNO(String oldMtrNO) {
		this.oldMtrNO = oldMtrNO;
	}

	public Long getOldMeterSize() {
		return oldMeterSize;
	}

	public void setOldMeterSize(Long oldMeterSize) {
		this.oldMeterSize = oldMeterSize;
	}

   
	public String getOldMtrmake() {
		return oldMtrmake;
	}

	public void setOldMtrmake(String oldMtrmake) {
		this.oldMtrmake = oldMtrmake;
	}

	public String getOldOwnership() {
		return oldOwnership;
	}

	public void setOldOwnership(String oldOwnership) {
		this.oldOwnership = oldOwnership;
	}

	public String getOldmeterNonMeter() {
		return oldmeterNonMeter;
	}

	public void setOldmeterNonMeter(String oldmeterNonMeter) {
		this.oldmeterNonMeter = oldmeterNonMeter;
	}

    public String getSacAddress() {
        return sacAddress;
    }

    public void setSacAddress(String sacAddress) {
        this.sacAddress = sacAddress;
    }

	public String getManufacturingYear() {
		return manufacturingYear;
	}

	public void setManufacturingYear(String manufacturingYear) {
		this.manufacturingYear = manufacturingYear;
	}
    

}
