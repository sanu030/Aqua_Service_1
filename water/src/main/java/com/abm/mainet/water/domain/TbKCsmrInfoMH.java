package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * @author jugnu.pandey
 * @since 01 Feb 2016
 * @comment This table stores Consumer Information.
 */
@Primary @Entity
@Table(name = "TB_CSMR_INFO")
public class TbKCsmrInfoMH implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 4393152421616898363L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "CS_IDN", nullable = false)
    private long csIdn;

    @Column(name = "CS_CCN", length = 20, nullable = true)
    private String csCcn;

    @Column(name = "CS_APLDATE", nullable = true)
    private Date csApldate;

    @Column(name = "CS_OLDCCN", length = 30, nullable = true)
    private String csOldccn;

    @Column(name = "PM_PROP_NO", length = 20, nullable = true)
    private String propertyNo;

    @Column(name = "CS_TITLE", length = 15, nullable = true)
    private String csTitle;

    @Column(name = "CS_NAME", length = 300, nullable = true)
    private String csName;

    @Column(name = "CS_MNAME", length = 300, nullable = true)
    private String csMname;

    @Column(name = "CS_LNAME", length = 300, nullable = true)
    private String csLname;

    @Column(name = "CS_ORG_NAME", length = 100, nullable = true)
    private String csOrgName;

    @Column(name = "CS_ADD", length = 500, nullable = true)
    private String csAdd;

    @Column(name = "CS_FLATNO", length = 10, nullable = true)
    private String csFlatno;

    @Column(name = "CS_BLDPLT", length = 150, nullable = true)
    private String csBldplt;

    @Column(name = "CS_LANEAR", length = 50, nullable = true)
    private String csLanear;

    @Column(name = "CS_RDCROSS", length = 100, nullable = true)
    private String csRdcross;

    @Column(name = "CS_CONTACTNO", length = 50, nullable = true)
    private String csContactno;

    @Column(name = "CS_OTITLE", length = 15, nullable = true)
    private String csOtitle;

    @Column(name = "CS_OGENDER", length = 10, nullable = true)
    private Long csOGender;

    @Column(name = "CS_ONAME", length = 300, nullable = true)
    private String csOname;

    @Column(name = "CS_OMNAME", length = 300, nullable = true)
    private String csOmname;

    @Column(name = "CS_OLNAME", length = 300, nullable = true)
    private String csOlname;

    @Column(name = "CS_OORG_NAME", length = 100, nullable = true)
    private String csOorgName;

    @Column(name = "CS_OADD", length = 500, nullable = true)
    private String csOadd;

    @Column(name = "CS_OFLATNO", length = 10, nullable = true)
    private String csOflatno;

    @Column(name = "CS_OBLDPLT", length = 150, nullable = true)
    private String csObldplt;

    @Column(name = "CS_OLANEAR", length = 50, nullable = true)
    private String csOlanear;

    @Column(name = "CS_ORDCROSS", length = 100, nullable = true)
    private String csOrdcross;

    @Column(name = "CS_OCONTACTNO", length = 50, nullable = true)
    private String csOcontactno;

    @Column(name = "CS_HOUSETYPE", precision = 12, scale = 0, nullable = true)
    private Long csHousetype;

    @Column(name = "CS_CCNTYPE", length = 1, nullable = true)
    private String csCcntype;

    @Column(name = "CS_NOOFUSERS", precision = 5, scale = 0, nullable = true)
    private Long csNoofusers;

    @Column(name = "CS_CCNSIZE", precision = 10, scale = 0, nullable = true)
    private Long csCcnsize;

    @Column(name = "CS_REMARK", length = 200, nullable = true)
    private String csRemark;

    @Column(name = "TRD_PREMISE", precision = 12, scale = 0, nullable = true)
    private Long trdPremise;

    @Column(name = "CS_NOOFTAPS", precision = 12, scale = 0, nullable = true)
    private Long csNooftaps;

    @Column(name = "CS_METEREDCCN", precision = 10, scale = 0, nullable = true)
    private Long csMeteredccn;

    @Column(name = "PC_FLG", length = 1, nullable = true)
    private String pcFlg;

    @Column(name = "PC_DATE", nullable = true)
    private Date pcDate;

    @Column(name = "PLUM_ID", precision = 12, scale = 0, nullable = true)
    private Long plumId;

    @Column(name = "CS_CCNSTATUS", length = 12, nullable = true)
    private Long csCcnstatus;

    @Column(name = "CS_FROMDT", nullable = true)
    private Date csFromdt;

    @Column(name = "CS_TODT", nullable = true)
    private Date csTodt;

    @JsonIgnore
    @JoinColumn(name = "ORGID", nullable = false, updatable = false)
    private Long orgId;

    @Column(name = "Created_By", nullable = false, updatable = false)
    private Long userId;

    @Column(name = "Created_date", nullable = true)
    private Date lmodDate;

    @Column(name = "UPDATED_BY", nullable = false)
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", nullable = true)
    private Date updatedDate;

    @Column(name = "CS_PREMISEDESC", length = 250, nullable = true)
    private String csPremisedesc;

    @Column(name = "CS_BBLDPLT", length = 150, nullable = true)
    private String csBbldplt;

    @Column(name = "CS_BLANEAR", length = 50, nullable = true)
    private String csBlanear;

    @Column(name = "CS_BRDCROSS", length = 100, nullable = true)
    private String csBrdcross;

    @Column(name = "CS_BADD", length = 500, nullable = true)
    private String csBadd;

    @Column(name = "REGNO", length = 50, nullable = true)
    private String regno;

    @Column(name = "METERREADER", precision = 12, scale = 0, nullable = true)
    private Long meterreader;

    @Column(name = "PORTED", length = 1, nullable = true)
    private String ported;

    @Column(name = "ELECTORAL_WARD", length = 5, nullable = true)
    private String electoralWard;

    @Column(name = "CS_LISTATUS", precision = 12, scale = 0, nullable = true)
    private Long csListatus;

    @Column(name = "COD_DWZID1", precision = 12, scale = 0, nullable = true)
    private Long codDwzid1;

    @Column(name = "COD_DWZID2", precision = 12, scale = 0, nullable = true)
    private Long codDwzid2;

    @Column(name = "COD_DWZID3", precision = 12, scale = 0, nullable = true)
    private Long codDwzid3;

    @Column(name = "COD_DWZID4", precision = 12, scale = 0, nullable = true)
    private Long codDwzid4;

    @Column(name = "COD_DWZID5", precision = 12, scale = 0, nullable = true)
    private Long codDwzid5;

    @Column(name = "CS_POWNER", length = 1, nullable = true)
    private String csPowner;

    @Column(name = "CPA_CSCID1", precision = 12, scale = 0, nullable = true)
    private Long cpaCscid1;

    @Column(name = "CPA_CSCID2", precision = 12, scale = 0, nullable = true)
    private Long cpaCscid2;

    @Column(name = "CPA_CSCID3", precision = 12, scale = 0, nullable = true)
    private Long cpaCscid3;

    @Column(name = "CPA_CSCID4", precision = 12, scale = 0, nullable = true)
    private Long cpaCscid4;

    @Column(name = "CPA_CSCID5", precision = 12, scale = 0, nullable = true)
    private Long cpaCscid5;

    @Column(name = "CPA_OCSCID1", precision = 12, scale = 0, nullable = true)
    private Long cpaOcscid1;

    @Column(name = "CPA_OCSCID2", precision = 12, scale = 0, nullable = true)
    private Long cpaOcscid2;

    @Column(name = "CPA_OCSCID3", precision = 12, scale = 0, nullable = true)
    private Long cpaOcscid3;

    @Column(name = "CPA_OCSCID4", precision = 12, scale = 0, nullable = true)
    private Long cpaOcscid4;

    @Column(name = "CPA_OCSCID5", precision = 12, scale = 0, nullable = true)
    private Long cpaOcscid5;

    @Column(name = "CPA_BCSCID1", precision = 12, scale = 0, nullable = true)
    private Long cpaBcscid1;

    @Column(name = "CPA_BCSCID2", precision = 12, scale = 0, nullable = true)
    private Long cpaBcscid2;

    @Column(name = "CPA_BCSCID3", precision = 12, scale = 0, nullable = true)
    private Long cpaBcscid3;

    @Column(name = "CPA_BCSCID4", precision = 12, scale = 0, nullable = true)
    private Long cpaBcscid4;

    @Column(name = "CPA_BCSCID5", precision = 12, scale = 0, nullable = true)
    private Long cpaBcscid5;

    @Column(name = "TRM_GROUP1", precision = 12, scale = 0, nullable = true)
    private Long trmGroup1;

    @Column(name = "TRM_GROUP2", precision = 12, scale = 0, nullable = true)
    private Long trmGroup2;

    @Column(name = "TRM_GROUP3", precision = 12, scale = 0, nullable = true)
    private Long trmGroup3;

    @Column(name = "TRM_GROUP4", precision = 12, scale = 0, nullable = true)
    private Long trmGroup4;

    @Column(name = "TRM_GROUP5", precision = 12, scale = 0, nullable = true)
    private Long trmGroup5;

    @Column(name = "CS_CCNCATEGORY1", precision = 12, scale = 0, nullable = true)
    private Long csCcncategory1;

    @Column(name = "CS_CCNCATEGORY2", precision = 12, scale = 0, nullable = true)
    private Long csCcncategory2;

    @Column(name = "CS_CCNCATEGORY3", precision = 12, scale = 0, nullable = true)
    private Long csCcncategory3;

    @Column(name = "CS_CCNCATEGORY4", precision = 12, scale = 0, nullable = true)
    private Long csCcncategory4;

    @Column(name = "CS_CCNCATEGORY5", precision = 12, scale = 0, nullable = true)
    private Long csCcncategory5;

    @Column(name = "LG_IP_MAC", length = 100, nullable = true)
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD", length = 100, nullable = true)
    private String lgIpMacUpd;

    @Column(name = "WT_V1", length = 100, nullable = true)
    private String wtV1;

    @Column(name = "CS_CFC_WARD", precision = 15, scale = 0, nullable = true)
    private Long csCfcWard;

    @Column(name = "WT_N2", precision = 15, scale = 0, nullable = true)
    private Long wtN2;

    @Column(name = "WT_D1", nullable = true)
    private Date wtD1;

    @Column(name = "WT_LO1", length = 1, nullable = true)
    private String wtLo1;

    @Column(name = "CS_BHANDWALI_FLAG", length = 1, nullable = true)
    private String csBhandwaliFlag;

    @Column(name = "CS_OLDPROPNO", length = 30, nullable = true)
    private String csOldpropno;

    @Column(name = "CS_SEQNO", precision = 12, scale = 2, nullable = true)
    private Double csSeqno;

    @Column(name = "CS_ENTRY_FLAG", length = 1, nullable = true)
    private String csEntryFlag;

    @Column(name = "CS_OPEN_SECDEPOSIT_AMT", precision = 12, scale = 2, nullable = true)
    private Double csOpenSecdepositAmt;

    @Column(name = "CS_BULK_ENTRY_FLAG", length = 1, nullable = true)
    private String csBulkEntryFlag;

    @Column(name = "GIS_REF", length = 20, nullable = true)
    private String gisRef;

    @Column(name = "CS_UID", precision = 12, scale = 0, nullable = true)
    private Long csUid;

    @Column(name = "APM_APPLICATION_ID", nullable = true)
    private Long applicationNo;

    @Column(name = "CS_P_T_FLAG", length = 1, nullable = true)
    private String typeOfApplication;

    @Column(name = "T_FROM_DATE", nullable = true)
    private Date fromDate;

    @Column(name = "T_TO_DATE", nullable = true)
    private Date toDate;

    @Column(name = "BPL_FLAG", length = 1, nullable = true)
    private String bplFlag;

    @Column(name = "BPL_NO", length = 20, nullable = true)
    private String bplNo;

    @Column(name = "CS_NO_OF_FAMILIES", precision = 5, scale = 0, nullable = true)
    private Long noOfFamilies;

    @Column(name = "CS_CPD_APT", precision = 10, scale = 0, nullable = true)
    private Long applicantType;

    @Column(name = "CS_IS_BILLING_ACTIVE", length = 1, nullable = true)
    private String csIsBillingActive;

    @Column(name = "CS_BCITY_NAME", length = 100, nullable = true)
    private String csBcityName;

    @Column(name = "CS_SEWARAGE_ID", length = 100, nullable = true)
    private String csSewerageId;

    @Column(name = "CS_REASON", length = 100, nullable = true)
    private String csReason;

    @Column(name = "CS_SERVICE_CHARGE", nullable = true)
    private Double csServiceCharge;

    @Column(name = "CS_EMAIL", length = 50, nullable = true)
    private String csEmail;

    @Column(name = "CS_ESWATERREQ", nullable = true)
    private Double waterRequirement;

    @Column(name = "CS_DISCAP", nullable = true)
    private Double dischargeCapacity;

    @Column(name = "LOC_ID", nullable = true)
    private Long loccationId;

    @Column(name = "CS_PINCODE", length = 50, nullable = true)
    private String opincode;

    @Column(name = "CS_BPINCODE", length = 50, nullable = true)
    private String bpincode;

    @Column(name = "CS_BILL_SCHEDULE_ID", length = 50, nullable = true)
    private String billScheduleId;

    public String getBillScheduleId() {
        return billScheduleId;
    }

    public void setBillScheduleId(String billScheduleId) {
        this.billScheduleId = billScheduleId;
    }

    @Transient
    private Integer size;

    @Transient
    private Integer ccnsize;

    @Transient
    private Long processSessionId;

    /**
     * @return the applicantType
     */
    public Long getApplicantType() {
        return applicantType;
    }

    /**
     * @param applicantType the applicantType to set
     */
    public void setApplicantType(final Long applicantType) {
        this.applicantType = applicantType;
    }

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "csIdn", cascade = CascadeType.ALL)
    private List<AdditionalOwnerInfo> ownerList = new ArrayList<>(0);

    @OneToOne(fetch = FetchType.EAGER, mappedBy = "csIdn", cascade = CascadeType.ALL)
    private TBCsmrrCmdMas distribution;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "crtCsIdn", cascade = CascadeType.ALL)
    private List<TbWtCsmrRoadTypes> roadList = new ArrayList<>(0);

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "csIdn", cascade = CascadeType.ALL)
    private List<TbKLinkCcn> linkDetails = new ArrayList<>(0);

    public long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(final long csIdn) {
        this.csIdn = csIdn;
    }

    public String getCsCcn() {
        return csCcn;
    }

    public void setCsCcn(final String csCcn) {
        this.csCcn = csCcn;
    }

    public Date getCsApldate() {
        return csApldate;
    }

    public void setCsApldate(final Date csApldate) {
        this.csApldate = csApldate;
    }

    public String getCsOldccn() {
        return csOldccn;
    }

    public void setCsOldccn(final String csOldccn) {
        this.csOldccn = csOldccn;
    }

    public String getCsTitle() {
        return csTitle;
    }

    public void setCsTitle(final String csTitle) {
        this.csTitle = csTitle;
    }

    public String getCsName() {
        return csName;
    }

    public void setCsName(final String csName) {
        this.csName = csName;
    }

    public String getCsMname() {
        return csMname;
    }

    public void setCsMname(final String csMname) {
        this.csMname = csMname;
    }

    public String getCsLname() {
        return csLname;
    }

    public void setCsLname(final String csLname) {
        this.csLname = csLname;
    }

    public String getCsOrgName() {
        return csOrgName;
    }

    public void setCsOrgName(final String csOrgName) {
        this.csOrgName = csOrgName;
    }

    public String getCsAdd() {
        return csAdd;
    }

    public void setCsAdd(final String csAdd) {
        this.csAdd = csAdd;
    }

    public String getCsFlatno() {
        return csFlatno;
    }

    public void setCsFlatno(final String csFlatno) {
        this.csFlatno = csFlatno;
    }

    public String getCsBldplt() {
        return csBldplt;
    }

    public void setCsBldplt(final String csBldplt) {
        this.csBldplt = csBldplt;
    }

    public String getCsLanear() {
        return csLanear;
    }

    public void setCsLanear(final String csLanear) {
        this.csLanear = csLanear;
    }

    public String getCsRdcross() {
        return csRdcross;
    }

    public void setCsRdcross(final String csRdcross) {
        this.csRdcross = csRdcross;
    }

    public String getCsContactno() {
        return csContactno;
    }

    public void setCsContactno(final String csContactno) {
        this.csContactno = csContactno;
    }

    public String getCsOtitle() {
        return csOtitle;
    }

    public void setCsOtitle(final String csOtitle) {
        this.csOtitle = csOtitle;
    }

    public String getCsOname() {
        return csOname;
    }

    public void setCsOname(final String csOname) {
        this.csOname = csOname;
    }

    public String getCsOmname() {
        return csOmname;
    }

    public void setCsOmname(final String csOmname) {
        this.csOmname = csOmname;
    }

    public String getCsOlname() {
        return csOlname;
    }

    public void setCsOlname(final String csOlname) {
        this.csOlname = csOlname;
    }

    public String getCsOorgName() {
        return csOorgName;
    }

    public void setCsOorgName(final String csOorgName) {
        this.csOorgName = csOorgName;
    }

    public String getCsOadd() {
        return csOadd;
    }

    public void setCsOadd(final String csOadd) {
        this.csOadd = csOadd;
    }

    public String getCsOflatno() {
        return csOflatno;
    }

    public void setCsOflatno(final String csOflatno) {
        this.csOflatno = csOflatno;
    }

    public String getCsObldplt() {
        return csObldplt;
    }

    public void setCsObldplt(final String csObldplt) {
        this.csObldplt = csObldplt;
    }

    public String getCsOlanear() {
        return csOlanear;
    }

    public void setCsOlanear(final String csOlanear) {
        this.csOlanear = csOlanear;
    }

    public String getCsOrdcross() {
        return csOrdcross;
    }

    public void setCsOrdcross(final String csOrdcross) {
        this.csOrdcross = csOrdcross;
    }

    public String getCsOcontactno() {
        return csOcontactno;
    }

    public void setCsOcontactno(final String csOcontactno) {
        this.csOcontactno = csOcontactno;
    }

    public Long getCsHousetype() {
        return csHousetype;
    }

    public void setCsHousetype(final Long csHousetype) {
        this.csHousetype = csHousetype;
    }

    public String getCsCcntype() {
        return csCcntype;
    }

    public void setCsCcntype(final String csCcntype) {
        this.csCcntype = csCcntype;
    }

    public Long getCsNoofusers() {
        return csNoofusers;
    }

    public void setCsNoofusers(final Long csNoofusers) {
        this.csNoofusers = csNoofusers;
    }

    public Long getCsCcnsize() {
        return csCcnsize;
    }

    public void setCsCcnsize(final Long csCcnsize) {
        this.csCcnsize = csCcnsize;
    }

    public String getCsRemark() {
        return csRemark;
    }

    public void setCsRemark(final String csRemark) {
        this.csRemark = csRemark;
    }

    public Long getTrdPremise() {
        return trdPremise;
    }

    public void setTrdPremise(final Long trdPremise) {
        this.trdPremise = trdPremise;
    }

    public Long getCsNooftaps() {
        return csNooftaps;
    }

    public void setCsNooftaps(final Long csNooftaps) {
        this.csNooftaps = csNooftaps;
    }

    public Long getCsMeteredccn() {
        return csMeteredccn;
    }

    public void setCsMeteredccn(final Long csMeteredccn) {
        this.csMeteredccn = csMeteredccn;
    }

    public String getPcFlg() {
        return pcFlg;
    }

    public void setPcFlg(final String pcFlg) {
        this.pcFlg = pcFlg;
    }

    public Date getPcDate() {
        return pcDate;
    }

    public void setPcDate(final Date pcDate) {
        this.pcDate = pcDate;
    }

    public Long getPlumId() {
        return plumId;
    }

    public void setPlumId(final Long plumId) {
        this.plumId = plumId;
    }

    public Long getCsCcnstatus() {
        return csCcnstatus;
    }

    public void setCsCcnstatus(final Long csCcnstatus) {
        this.csCcnstatus = csCcnstatus;
    }

    public Date getCsFromdt() {
        return csFromdt;
    }

    public void setCsFromdt(final Date csFromdt) {
        this.csFromdt = csFromdt;
    }

    public Date getCsTodt() {
        return csTodt;
    }

    public void setCsTodt(final Date csTodt) {
        this.csTodt = csTodt;
    }

    public String getCsPremisedesc() {
        return csPremisedesc;
    }

    public void setCsPremisedesc(final String csPremisedesc) {
        this.csPremisedesc = csPremisedesc;
    }

    public String getCsBbldplt() {
        return csBbldplt;
    }

    public void setCsBbldplt(final String csBbldplt) {
        this.csBbldplt = csBbldplt;
    }

    public String getCsBlanear() {
        return csBlanear;
    }

    public void setCsBlanear(final String csBlanear) {
        this.csBlanear = csBlanear;
    }

    public String getCsBrdcross() {
        return csBrdcross;
    }

    public void setCsBrdcross(final String csBrdcross) {
        this.csBrdcross = csBrdcross;
    }

    public String getCsBadd() {
        return csBadd;
    }

    public void setCsBadd(final String csBadd) {
        this.csBadd = csBadd;
    }

    public String getRegno() {
        return regno;
    }

    public void setRegno(final String regno) {
        this.regno = regno;
    }

    public Long getMeterreader() {
        return meterreader;
    }

    public void setMeterreader(final Long meterreader) {
        this.meterreader = meterreader;
    }

    public String getPorted() {
        return ported;
    }

    public void setPorted(final String ported) {
        this.ported = ported;
    }

    public String getElectoralWard() {
        return electoralWard;
    }

    public void setElectoralWard(final String electoralWard) {
        this.electoralWard = electoralWard;
    }

    public Long getCsListatus() {
        return csListatus;
    }

    public void setCsListatus(final Long csListatus) {
        this.csListatus = csListatus;
    }

    public Long getCodDwzid1() {
        return codDwzid1;
    }

    public void setCodDwzid1(final Long codDwzid1) {
        this.codDwzid1 = codDwzid1;
    }

    public Long getCodDwzid2() {
        return codDwzid2;
    }

    public void setCodDwzid2(final Long codDwzid2) {
        this.codDwzid2 = codDwzid2;
    }

    public Long getCodDwzid3() {
        return codDwzid3;
    }

    public void setCodDwzid3(final Long codDwzid3) {
        this.codDwzid3 = codDwzid3;
    }

    public Long getCodDwzid4() {
        return codDwzid4;
    }

    public void setCodDwzid4(final Long codDwzid4) {
        this.codDwzid4 = codDwzid4;
    }

    public Long getCodDwzid5() {
        return codDwzid5;
    }

    public void setCodDwzid5(final Long codDwzid5) {
        this.codDwzid5 = codDwzid5;
    }

    public String getCsPowner() {
        return csPowner;
    }

    public void setCsPowner(final String csPowner) {
        this.csPowner = csPowner;
    }

    public Long getCpaCscid1() {
        return cpaCscid1;
    }

    public void setCpaCscid1(final Long cpaCscid1) {
        this.cpaCscid1 = cpaCscid1;
    }

    public Long getCpaCscid2() {
        return cpaCscid2;
    }

    public void setCpaCscid2(final Long cpaCscid2) {
        this.cpaCscid2 = cpaCscid2;
    }

    public Long getCpaCscid3() {
        return cpaCscid3;
    }

    public void setCpaCscid3(final Long cpaCscid3) {
        this.cpaCscid3 = cpaCscid3;
    }

    public Long getCpaCscid4() {
        return cpaCscid4;
    }

    public void setCpaCscid4(final Long cpaCscid4) {
        this.cpaCscid4 = cpaCscid4;
    }

    public Long getCpaCscid5() {
        return cpaCscid5;
    }

    public void setCpaCscid5(final Long cpaCscid5) {
        this.cpaCscid5 = cpaCscid5;
    }

    public Long getCpaOcscid1() {
        return cpaOcscid1;
    }

    public void setCpaOcscid1(final Long cpaOcscid1) {
        this.cpaOcscid1 = cpaOcscid1;
    }

    public Long getCpaOcscid2() {
        return cpaOcscid2;
    }

    public void setCpaOcscid2(final Long cpaOcscid2) {
        this.cpaOcscid2 = cpaOcscid2;
    }

    public Long getCpaOcscid3() {
        return cpaOcscid3;
    }

    public void setCpaOcscid3(final Long cpaOcscid3) {
        this.cpaOcscid3 = cpaOcscid3;
    }

    public Long getCpaOcscid4() {
        return cpaOcscid4;
    }

    public void setCpaOcscid4(final Long cpaOcscid4) {
        this.cpaOcscid4 = cpaOcscid4;
    }

    public Long getCpaOcscid5() {
        return cpaOcscid5;
    }

    public void setCpaOcscid5(final Long cpaOcscid5) {
        this.cpaOcscid5 = cpaOcscid5;
    }

    public Long getCpaBcscid1() {
        return cpaBcscid1;
    }

    public void setCpaBcscid1(final Long cpaBcscid1) {
        this.cpaBcscid1 = cpaBcscid1;
    }

    public Long getCpaBcscid2() {
        return cpaBcscid2;
    }

    public void setCpaBcscid2(final Long cpaBcscid2) {
        this.cpaBcscid2 = cpaBcscid2;
    }

    public Long getCpaBcscid3() {
        return cpaBcscid3;
    }

    public void setCpaBcscid3(final Long cpaBcscid3) {
        this.cpaBcscid3 = cpaBcscid3;
    }

    public Long getCpaBcscid4() {
        return cpaBcscid4;
    }

    public void setCpaBcscid4(final Long cpaBcscid4) {
        this.cpaBcscid4 = cpaBcscid4;
    }

    public Long getCpaBcscid5() {
        return cpaBcscid5;
    }

    public void setCpaBcscid5(final Long cpaBcscid5) {
        this.cpaBcscid5 = cpaBcscid5;
    }

    public Long getTrmGroup1() {
        return trmGroup1;
    }

    public void setTrmGroup1(final Long trmGroup1) {
        this.trmGroup1 = trmGroup1;
    }

    public Long getTrmGroup2() {
        return trmGroup2;
    }

    public void setTrmGroup2(final Long trmGroup2) {
        this.trmGroup2 = trmGroup2;
    }

    public Long getTrmGroup3() {
        return trmGroup3;
    }

    public void setTrmGroup3(final Long trmGroup3) {
        this.trmGroup3 = trmGroup3;
    }

    public Long getTrmGroup4() {
        return trmGroup4;
    }

    public void setTrmGroup4(final Long trmGroup4) {
        this.trmGroup4 = trmGroup4;
    }

    public Long getTrmGroup5() {
        return trmGroup5;
    }

    public void setTrmGroup5(final Long trmGroup5) {
        this.trmGroup5 = trmGroup5;
    }

    public Long getCsCcncategory1() {
        return csCcncategory1;
    }

    public void setCsCcncategory1(final Long csCcncategory1) {
        this.csCcncategory1 = csCcncategory1;
    }

    public Long getCsCcncategory2() {
        return csCcncategory2;
    }

    public void setCsCcncategory2(final Long csCcncategory2) {
        this.csCcncategory2 = csCcncategory2;
    }

    public Long getCsCcncategory3() {
        return csCcncategory3;
    }

    public void setCsCcncategory3(final Long csCcncategory3) {
        this.csCcncategory3 = csCcncategory3;
    }

    public Long getCsCcncategory4() {
        return csCcncategory4;
    }

    public void setCsCcncategory4(final Long csCcncategory4) {
        this.csCcncategory4 = csCcncategory4;
    }

    public Long getCsCcncategory5() {
        return csCcncategory5;
    }

    public void setCsCcncategory5(final Long csCcncategory5) {
        this.csCcncategory5 = csCcncategory5;
    }

    public String getWtV1() {
        return wtV1;
    }

    public void setWtV1(final String wtV1) {
        this.wtV1 = wtV1;
    }

    public Long getCsCfcWard() {
        return csCfcWard;
    }

    public void setCsCfcWard(final Long csCfcWard) {
        this.csCfcWard = csCfcWard;
    }

    public Long getWtN2() {
        return wtN2;
    }

    public void setWtN2(final Long wtN2) {
        this.wtN2 = wtN2;
    }

    public Date getWtD1() {
        return wtD1;
    }

    public void setWtD1(final Date wtD1) {
        this.wtD1 = wtD1;
    }

    public String getWtLo1() {
        return wtLo1;
    }

    public void setWtLo1(final String wtLo1) {
        this.wtLo1 = wtLo1;
    }

    public String getCsBhandwaliFlag() {
        return csBhandwaliFlag;
    }

    public void setCsBhandwaliFlag(final String csBhandwaliFlag) {
        this.csBhandwaliFlag = csBhandwaliFlag;
    }

    public String getCsOldpropno() {
        return csOldpropno;
    }

    public void setCsOldpropno(final String csOldpropno) {
        this.csOldpropno = csOldpropno;
    }

    public Double getCsSeqno() {
        return csSeqno;
    }

    public void setCsSeqno(final Double csSeqno) {
        this.csSeqno = csSeqno;
    }

    public String getCsEntryFlag() {
        return csEntryFlag;
    }

    public void setCsEntryFlag(final String csEntryFlag) {
        this.csEntryFlag = csEntryFlag;
    }

    public Double getCsOpenSecdepositAmt() {
        return csOpenSecdepositAmt;
    }

    public void setCsOpenSecdepositAmt(final Double csOpenSecdepositAmt) {
        this.csOpenSecdepositAmt = csOpenSecdepositAmt;
    }

    public String getCsBulkEntryFlag() {
        return csBulkEntryFlag;
    }

    public void setCsBulkEntryFlag(final String csBulkEntryFlag) {
        this.csBulkEntryFlag = csBulkEntryFlag;
    }

    public String getGisRef() {
        return gisRef;
    }

    public void setGisRef(final String gisRef) {
        this.gisRef = gisRef;
    }

    public Long getCsUid() {
        return csUid;
    }

    public void setCsUid(final Long csUid) {
        this.csUid = csUid;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(final Integer size) {
        this.size = size;
    }

    public Integer getCcnsize() {
        return ccnsize;
    }

    public void setCcnsize(final Integer ccnsize) {
        this.ccnsize = ccnsize;
    }

    public String[] getPkValues() {
        return new String[] { "WT", "TB_CSMR_INFO", "CS_IDN" };
        /*
         * return new String[] { "WT", "TB_CSMR_INFO", "CS_IDN", Long.toString(this.getOrgId()),"C",null };
         */
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    public Date getLmodDate() {
        return lmodDate;
    }

    public void setLmodDate(final Date lmodDate) {
        this.lmodDate = lmodDate;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(final Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(final Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public void setLgIpMac(final String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public void setLgIpMacUpd(final String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public Long getApplicationNo() {
        return applicationNo;
    }

    public void setApplicationNo(final Long applicationNo) {
        this.applicationNo = applicationNo;
    }

    public List<AdditionalOwnerInfo> getOwnerList() {
        return ownerList;
    }

    public void setOwnerList(final List<AdditionalOwnerInfo> ownerList) {
        this.ownerList = ownerList;
    }

    /**
     * @return the distribution
     */
    public TBCsmrrCmdMas getDistribution() {
        return distribution;
    }

    /**
     * @param distribution the distribution to set
     */
    public void setDistribution(final TBCsmrrCmdMas distribution) {
        this.distribution = distribution;
    }

    /**
     * @return the roadList
     */
    public List<TbWtCsmrRoadTypes> getRoadList() {
        return roadList;
    }

    /**
     * @param roadList the roadList to set
     */
    public void setRoadList(final List<TbWtCsmrRoadTypes> roadList) {
        this.roadList = roadList;
    }

    public String getTypeOfApplication() {
        return typeOfApplication;
    }

    public void setTypeOfApplication(final String typeOfApplication) {
        this.typeOfApplication = typeOfApplication;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(final Date fromDate) {
        this.fromDate = fromDate;
    }

    public Date getToDate() {
        return toDate;
    }

    public void setToDate(final Date toDate) {
        this.toDate = toDate;
    }

    public String getBplFlag() {
        return bplFlag;
    }

    public void setBplFlag(final String bplFlag) {
        this.bplFlag = bplFlag;
    }

    public String getBplNo() {
        return bplNo;
    }

    public void setBplNo(final String bplNo) {
        this.bplNo = bplNo;
    }

    public List<TbKLinkCcn> getLinkDetails() {
        return linkDetails;
    }

    public void setLinkDetails(final List<TbKLinkCcn> linkDetails) {
        this.linkDetails = linkDetails;
    }

    public Long getNoOfFamilies() {
        return noOfFamilies;
    }

    public void setNoOfFamilies(final Long noOfFamilies) {
        this.noOfFamilies = noOfFamilies;
    }

    public Long getCsOGender() {
        return csOGender;
    }

    public void setCsOGender(final Long csOGender) {
        this.csOGender = csOGender;
    }

    /**
     * @return the csIsBillingActive
     */
    public String getCsIsBillingActive() {
        return csIsBillingActive;
    }

    /**
     * @param csIsBillingActive the csIsBillingActive to set
     */
    public void setCsIsBillingActive(final String csIsBillingActive) {
        this.csIsBillingActive = csIsBillingActive;
    }

    /**
     * @return the csBcityName
     */
    public String getCsBcityName() {
        return csBcityName;
    }

    /**
     * @param csBcityName the csBcityName to set
     */
    public void setCsBcityName(final String csBcityName) {
        this.csBcityName = csBcityName;
    }

    public Long getProcessSessionId() {
        return processSessionId;
    }

    public void setProcessSessionId(final Long processSessionId) {
        this.processSessionId = processSessionId;
    }

    public String getPropertyNo() {
        return propertyNo;
    }

    public void setPropertyNo(String propertyNo) {
        this.propertyNo = propertyNo;
    }

    public String getCsSewerageId() {
        return csSewerageId;
    }

    public void setCsSewerageId(String csSewerageId) {
        this.csSewerageId = csSewerageId;
    }

    public String getCsReason() {
        return csReason;
    }

    public void setCsReason(String csReason) {
        this.csReason = csReason;
    }

    public Double getCsServiceCharge() {
        return csServiceCharge;
    }

    public void setCsServiceCharge(Double csServiceCharge) {
        this.csServiceCharge = csServiceCharge;
    }

    public String getCsEmail() {
        return csEmail;
    }

    public void setCsEmail(String csEmail) {
        this.csEmail = csEmail;
    }

    public Double getWaterRequirement() {
        return waterRequirement;
    }

    public void setWaterRequirement(Double waterRequirement) {
        this.waterRequirement = waterRequirement;
    }

    public Double getDischargeCapacity() {
        return dischargeCapacity;
    }

    public void setDischargeCapacity(Double dischargeCapacity) {
        this.dischargeCapacity = dischargeCapacity;
    }

    public Long getLoccationId() {
        return loccationId;
    }

    public void setLoccationId(Long loccationId) {
        this.loccationId = loccationId;
    }

    public String getOpincode() {
        return opincode;
    }

    public void setOpincode(String opincode) {
        this.opincode = opincode;
    }

    public String getBpincode() {
        return bpincode;
    }

    public void setBpincode(String bpincode) {
        this.bpincode = bpincode;
    }

}