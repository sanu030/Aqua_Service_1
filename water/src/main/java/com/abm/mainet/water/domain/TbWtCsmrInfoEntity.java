package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.SortNatural;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

/**
 * @author Kemburu.Jagadeesh
 * @since 02 Nov 2018
 * @comment This table stores Consumer Information.
 */
@Primary @Entity
@Table(name = "TB_WT_CSMR_INFO")
public class TbWtCsmrInfoEntity implements Serializable, Comparable<TbWtCsmrInfoEntity> {


    /**
	 * 
	 */
	private static final long serialVersionUID = -204176234004182192L;

	@Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "CS_ID", nullable = false)
    private Long csIdn;

    @Column(name = "CS_CCN")
    private String csCcn;

    @Column(name = "CS_CCN_IDN_ID")
    private Long csCcnIdnId;

    @Column(name = "CS_OLDCCN")
    private String csOldCcn;

    @Column(name = "MM_MTRID")      // NOt In Use
    private Long mmMtrId;

    @Column(name = "PM_PROP_NO")      // Not In USE
    private String pmPropNo;

    @Column(name = "CS_TITLE")
    private String csTitle;

    @Column(name = "CS_NAME")
    private String csName;

    @Column(name = "CS_MNAME")
    private String csMname;

    @Column(name = "CS_LNAME")
    private String csLname;

    @Column(name = "CS_OLD_NAME")
    private String csOldName;

    @Column(name = "CS_OLD_CONTACT_PERSON")
    private String csOldContactPerson;

    @Column(name = "CS_EMAIL")
    private String csEmail;

    @Column(name = "CS_IS_BILLING_ACTIVE")
    private String csIsBillingActive;

    @Column(name = "CS_STATUS")
    private String csStatus;             // Should not be used.

    @Column(name = "CS_STATUS_TYPE")
    private Long csStatusType;           // Should not be used.

    @Column(name = "CS_CCNTYPE")
    private Long csCcnType;

    @Column(name = "CS_NOOFUSERS")
    private Long csNoOfUsers;

    @Column(name = "CS_NOOFTAPS")
    private Long csNoOfTaps;

    @Column(name = "CS_METEREDCCN")
    private Long csMeteredCcn;

    @Column(name = "CS_FLG")
    private Long csFlag;

    @Column(name = "CS_DATE", columnDefinition = "datetime")
    private Date csDate;             // Installation Date

    @Column(name = "PLUM_ID")
    private Long plumId;

    @Column(name = "CS_CCNSTATUS")    // MN00,MN01.....
    private String csCcnStatus;

    @Column(name = "CS_FROMDT", columnDefinition = "datetime")
    private Date csFromDt;             // Installation Date

    @Column(name = "CS_TODT", columnDefinition = "datetime")
    private Date csToDt;

    @Column(name = "CS_PORTED")
    private String csPorted;

    @Column(name = "CS_LISTATUS")            // Should not be used
    private Long csLiStatus;

    @Column(name = "CS_BULK_ENTRY_FLAG")
    private String csBulkEntry;

    @Column(name = "CS_GIS_REF")          // Should not be used
    private String csGisRef;

    @Column(name = "CS_UID")                 // For Aadhar Num
    private Long csUid;

    @Column(name = "CS_P_T_FLAG")           // Should not be used
    private String csPtFlag;

    @Column(name = "CS_T_FROM_DATE", columnDefinition = "datetime")        // Should not be used
    private Date csTFromDate;

    @Column(name = "CS_T_TO_DATE", columnDefinition = "datetime")        // Should not be used
    private Date csTToDate;

    @Column(name = "CS_BPL_FLAG")                  // Should not be used
    private String csBplFlag;

    @Column(name = "CS_BPL_NO")             // Should not be used
    private String csBplNo;

    @Column(name = "CS_CCNSIZE")
    private Long csCcnSize;

    @Column(name = "CS_NO_OF_FAMILIES")
    private Long csNoOfFamlies;             // Should not be used

    @Column(name = "CS_CPD_APT")               // Should not be used
    private Long csCpdApt;

    @Column(name = "CS_ESWATERREQ")       // Assuming ESTWREQ is always rounded to whole num
    private Long csEsWaterReq;

    @Column(name = "CS_DISCAP")
    private Long csDisCap;

    @Column(name = "CS_SEWARAGE_ID")
    private String csSewrageId;             // Mapped With abm_sewerage_code_master.SCM_ID

    @Column(name = "CS_REASON")
    private String csReason;

    @Column(name = "CS_SERVICE_CHARGE")           // Should Not be Used
    private Long csServiceCharge;

    @Column(name = "CS_METER_ID")
    private Long csMeterId;              // Meter Master Primary Key

    @Column(name = "CS_TYPE")            // Slum/Non Slum
    private Long csType;

    @Column(name = "CS_TYPE_CATEGORY")      // Residential....
    private Long csTypeCategory;

    @Column(name = "CS_GROUP_ID")             // Should Not be Used
    private Long csGroupId;

    @Column(name = "CS_RATE_ID")         // Should Not be Used
    private Long csRateId;

    @Column(name = "CS_LINK") // Parent Connection private String csLink;
    private String csLink;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CS_LINK_CS_ID")
    private TbWtCsmrInfoEntity csParentId;

    @OneToMany(mappedBy = "csParentId", fetch = FetchType.EAGER)
    @Where(clause = "isDeleted = 'N' ")
    @SortNatural
    private SortedSet<TbWtCsmrInfoEntity> parentList = new TreeSet<TbWtCsmrInfoEntity>();
    /* @Where(clause = "isdeleted = '0'") */

    @Column(name = "CS_QUOTA_KL")       // NOt In Use
    private Long csQuotaKl;

    @Column(name = "CS_CASE_N")       // Directory
    private String csCaseN;

    @Column(name = "CS_SEC_ID")        // ABM Section abm_section_act.CCN_SEC_ID
    private Long csSecId;

    @Column(name = "CS_GST_NO")            // Not In USe
    private String csGstNo;

    @Column(name = "CS_LPCD")
    private Long csLpcd;

    @Column(name = "CS_OWN_OPTION1")
    private String csOwnOtion1;

    @Column(name = "CS_METER_SIZE")
    private Long csMeterSize;

    @Column(name = "CS_COD_DWZID1")
    private String csCodDwzId1;

    @Column(name = "CS_COD_DWZID2")
    private Long csCodDwzId2;

    @Column(name = "CS_COD_DWZID3")
    private Long csCodDwzId3;

    @Column(name = "CS_COD_DWZID4")
    private Long csCodDwzId4;

    @Column(name = "CS_COD_DWZID5")
    private Long csCodDwzId;

    @Column(name = "CS_TRM_GROUP1")          // TRF Prefix
    private Long csTrmGroup1;

    @Column(name = "CS_TRM_GROUP2")
    private Long csTrmGroup2;

    @Column(name = "CS_TRM_GROUP3")
    private Long csTrmGroup3;

    @Column(name = "CS_TRM_GROUP4")
    private Long csTrmGroup4;

    @Column(name = "CS_TRM_GROUP5")
    private Long csTrmGroup5;

    @Column(name = "CS_CCNCATEGORY1")  // Not in use
    private Long csCcnCategory1;

    @Column(name = "CS_CCNCATEGORY2")
    private Long csCcnCategory2;

    @Column(name = "CS_CCNCATEGORY3")
    private Long csCcnCategory3;

    @Column(name = "CS_CCNCATEGORY4")
    private Long csCcnCategory4;

    @Column(name = "CS_CCNCATEGORY5")
    private Long csCcnCategory5;

    @Column(name = "FQ_ID")
    private Long csBillScheduleId;     // FEQFrequency

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "LOC_ID")
    private Long locId;                // Location master ID

    @Column(name = "APM_APPLICATION_ID")
    private Long apmApplicationId;

    @Column(name = "CS_APLDATE", columnDefinition = "datetime")
    private Date csApplDate;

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

    @Column(name = "NO_OF_FLATS")
    private Long noOfFlats;

    @Column(name = "GROUP_CODE")
    private String groupCode;

    @Column(name = "CS_RATE_CODE")
    private Long csRateCode;

    @Column(name = "GROUP_CATEGORY")
    private Long groupCategory;

    @Column(name = "RULE")
    private String rule;

    @Column(name = "SUB_RULE")
    private Long subRule;

    @Column(name = "BILLING_RULE")
    private String billingRule;

    @Column(name = "SEWERAGE_CHR_ALWD")
    private Long sewerageChrAlwd;

    @Column(name = "FIFO")
    private String fifo;

    @Column(name = "CUT_STATUS")     // Meter Cut-Off Restoration Status
    private String cutStatus;

    @Column(name = "SLUM_N_NSLUM")
    private Long slumNonSlum;

    @Column(name = "SEASONAL_ACTIVITY")
    private String seasonalActivity;

    @Column(name = "propose_nal_commitee")
    private String nameOfCommiteeNal;
    
    @Column(name = "LATTITUDE")
    private String lattitude;
    
    @Column(name = "LONGITUDE")
    private String longitude;
    
    @Column(name = "AUTH_NAME")
    private String authName;
    
    @Column(name = "AUTH_MOBILE_NO")
    private String authMobileNo;
    
    @Column(name = "AUTH_EMAIL_ID")
    private String authEmailId;
    
    @Column(name = "ARCHITECH_NAME")
    private String archtName;
    
    @Column(name = "ARCHITECH_EMAIL_ID")
    private String archtEmailId;
    
    @Column(name = "SECURITY_DEPOSIT")
    private Double securityDeposit;
    
    @Column(name = "CS_REMARK")
    private String remark;
    
    @Column(name = "APRVL_DATE")
    private Date approvalDate;
    
    @Column(name = "RCPT_NO")
    private String receiptNo;
    
    
    @Column(name = "BILL_PRINT")
    private String billPrint;
    
    @Column(name = "PROP_ADDRESS")
    private String sacAddress;

    // ----------------------------------------------------------------------
    // ENTITY LINKS ( RELATIONSHIP )
    // ----------------------------------------------------------------------

    /*
     * @OneToOne(fetch=FetchType.LAZY, mappedBy = "csIdn", cascade = CascadeType.ALL) private List<WtMeterReadingMasEntity>
     * wtMtrReadMasEntity = new ArrayList<>(0);
     */

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "csIdn", cascade = CascadeType.ALL)
    private List<AdditionalOwnerInfo> ownerList = new ArrayList<>(0);

    @OneToOne(fetch = FetchType.LAZY, mappedBy = "csIdn", cascade = CascadeType.ALL)
    private TbWtCsmrAddEntity address;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_CSMR_INFO", "CS_ID" };
        /*
         * return new String[] { "WT", "TB_CSMR_INFO", "CS_IDN", Long.toString(this.getOrgId()),"C",null };
         */
    }

    @Override
    public int compareTo(TbWtCsmrInfoEntity ccnMaster) {
        return csCodDwzId3.compareTo(ccnMaster.getCsCodDwzId3());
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

    public Long getMmMtrId() {
        return mmMtrId;
    }

    public void setMmMtrId(Long mmMtrId) {
        this.mmMtrId = mmMtrId;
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

    public Long getCsFlag() {
        return csFlag;
    }

    public void setCsFlag(Long csFlag) {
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

    public Long getCsEsWaterReq() {
        return csEsWaterReq;
    }

    public void setCsEsWaterReq(Long csEsWaterReq) {
        this.csEsWaterReq = csEsWaterReq;
    }

    public Long getCsDisCap() {
        return csDisCap;
    }

    public void setCsDisCap(Long csDisCap) {
        this.csDisCap = csDisCap;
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

    /*
     * public String getCsLink() { return csLink; } public void setCsLink(String csLink) { this.csLink = csLink; }
     */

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

    public Long getCsBillScheduleId() {
        return csBillScheduleId;
    }

    public void setCsBillScheduleId(Long csBillScheduleId) {
        this.csBillScheduleId = csBillScheduleId;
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

    public Long getNoOfFlats() {
        return noOfFlats;
    }

    public void setNoOfFlats(Long noOfFlats) {
        this.noOfFlats = noOfFlats;
    }

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public Long getCsRateCode() {
        return csRateCode;
    }

    public void setCsRateCode(Long csRateCode) {
        this.csRateCode = csRateCode;
    }

    public Long getGroupCategory() {
        return groupCategory;
    }

    public void setGroupCategory(Long groupCategory) {
        this.groupCategory = groupCategory;
    }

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

    public String getBillingRule() {
        return billingRule;
    }

    public void setBillingRule(String billingRule) {
        this.billingRule = billingRule;
    }

    public TbWtCsmrInfoEntity getCsParentId() {
        return csParentId;
    }

    public void setCsParentId(TbWtCsmrInfoEntity csParentId) {
        this.csParentId = csParentId;
    }

    public String getCsLink() {
        return csLink;
    }

    public void setCsLink(String csLink) {
        this.csLink = csLink;
    }

    public Long getSewerageChrAlwd() {
        return sewerageChrAlwd;
    }

    public void setSewerageChrAlwd(Long sewerageChrAlwd) {
        this.sewerageChrAlwd = sewerageChrAlwd;
    }

    public List<AdditionalOwnerInfo> getOwnerList() {
        return ownerList;
    }

    public void setOwnerList(List<AdditionalOwnerInfo> ownerList) {
        this.ownerList = ownerList;
    }

    public TbWtCsmrAddEntity getAddress() {
        return address;
    }

    public void setAddress(TbWtCsmrAddEntity address) {
        this.address = address;
    }

    public Long getSlumNonSlum() {
        return slumNonSlum;
    }

    public void setSlumNonSlum(Long slumNonSlum) {
        this.slumNonSlum = slumNonSlum;
    }

    public String getFifo() {
        return fifo;
    }

    public void setFifo(String fifo) {
        this.fifo = fifo;
    }

    public String getCutStatus() {
        return cutStatus;
    }

    public void setCutStatus(String cutStatus) {
        this.cutStatus = cutStatus;
    }

    public Long getCsRateId() {
        return csRateId;
    }

    public void setCsRateId(Long csRateId) {
        this.csRateId = csRateId;
    }

    public String getSeasonalActivity() {
        return seasonalActivity;
    }

    public void setSeasonalActivity(String seasonalActivity) {
        this.seasonalActivity = seasonalActivity;
    }

    public SortedSet<TbWtCsmrInfoEntity> getParentList() {
        return parentList;
    }

    public void setParentList(SortedSet<TbWtCsmrInfoEntity> parentList) {
        this.parentList = parentList;
    }

    public String getNameOfCommiteeNal() {
        return nameOfCommiteeNal;
    }

    public void setNameOfCommiteeNal(String nameOfCommiteeNal) {
        this.nameOfCommiteeNal = nameOfCommiteeNal;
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

	public Double getSecurityDeposit() {
		return securityDeposit;
	}

	public void setSecurityDeposit(Double securityDeposit) {
		this.securityDeposit = securityDeposit;
	}

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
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

    public String getBillPrint() {
        return billPrint;
    }

    public void setBillPrint(String billPrint) {
        this.billPrint = billPrint;
    }

    public String getSacAddress() {
        return sacAddress;
    }

    public void setSacAddress(String sacAddress) {
        this.sacAddress = sacAddress;
    }



}