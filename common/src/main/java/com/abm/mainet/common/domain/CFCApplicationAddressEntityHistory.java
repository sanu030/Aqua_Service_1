package com.abm.mainet.common.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonIgnore;

import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_CFC_APPLICATION_ADDRESS_HIST")
public class CFCApplicationAddressEntityHistory implements Serializable {
   
    private static final long serialVersionUID = 1L;
    
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "H_APM_APPLICATIONID", nullable = false)
    private Long apmApplicationIdH;    
  
    @Column(name = "APM_APPLICATION_ID", precision = 16, scale = 0, nullable = false)
    private long apmApplicationId;

    @Column(name = "APA_BLOCKNO", length = 10, nullable = true)
    private String apaBlockno;

    @Column(name = "APA_FLOOR", length = 10, nullable = true)
    private String apaFloor;

    @Column(name = "APA_WING", length = 10, nullable = true)
    private String apaWing;

    @Column(name = "APA_BLDGNM", length = 150, nullable = true)
    private String apaBldgnm;

    @Column(name = "APA_HSG_CMPLXNM", length = 150, nullable = true)
    private String apaHsgCmplxnm;

    @Column(name = "APA_ROADNM", length = 150, nullable = true)
    private String apaRoadnm;

    @Column(name = "APA_AREANM", length = 150, nullable = true)
    private String apaAreanm;

    @Column(name = "APA_PINCODE", precision = 6, scale = 0, nullable = true)
    private Long apaPincode;

    @Column(name = "APA_PHONE1", length = 25, nullable = true)
    private String apaPhone1;

    @Column(name = "APA_PHONE2", length = 25, nullable = true)
    private String apaPhone2;

    @Column(name = "APA_CONTACT_PERSONNM", length = 100, nullable = true)
    private String apaContactPersonnm;

    @Column(name = "APA_EMAIL", length = 100, nullable = true)
    private String apaEmail;

    @Column(name = "APA_PAGERNO", length = 20, nullable = true)
    private String apaPagerno;

    @Column(name = "APA_MOBILNO", length = 20, nullable = true)
    private String apaMobilno;

    @Column(name = "APA_WARD_NO", precision = 12, scale = 0, nullable = true)
    private Long apaWardNo;

    @Column(name = "APA_ELECTORAL_WARD", length = 5, nullable = true)
    private String apaElectoralWard;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ORGID", nullable = false, updatable = false)
    private Organisation orgId;

    @JsonIgnore
    @Column(name = "USER_ID", nullable = false, updatable = false)
    private Long userId;

    @Column(name = "LANG_ID", precision = 7, scale = 0, nullable = false)
    private Long langId;

    @Column(name = "LMODDATE", nullable = false)
    private Date lmodDate;

    @Column(name = "APA_CITY_ID", precision = 12, scale = 0, nullable = true)
    private Long apaCityId;

    @Column(name = "APA_DISTRICT_ID", precision = 12, scale = 0, nullable = true)
    private Long apaDistrictId;

    @Column(name = "APA_STATE_ID", precision = 12, scale = 0, nullable = true)
    private Long apaStateId;

    @JsonIgnore
    @Column(name = "UPDATED_BY", nullable = false, updatable = false)
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", nullable = true)
    private Date updatedDate;

    @Column(name = "APA_TALUKA_ID", precision = 12, scale = 0, nullable = true)
    private Long apaTalukaId;

    @Column(name = "APA_COUNTRY_ID", precision = 12, scale = 0, nullable = true)
    private Long apaCountryId;

    @Column(name = "LG_IP_MAC", length = 100, nullable = true)
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD", length = 100, nullable = true)
    private String lgIpMacUpd;

    @Column(name = "APA_LANDMARK", length = 150, nullable = true)
    private String apaLandmark;

    @Column(name = "APA_ZONE_NO", length = 12, nullable = true)
    private Long apaZoneNo;

    @Column(name = "APA_BLOCK_NAME", length = 50, nullable = true)
    private String apaBlockName;

    @Column(name = "APA_FLAT_BUILDING_NO", length = 20, nullable = true)
    private String apaFlatBuildingNo;

    @Column(name = "APA_CITY_NAME", length = 50, nullable = true)
    private String apaCityName;
    
    @Column(name = "H_STATUS")
    private String hStatus;
    
    @Column(name = "APA_POSTAL_ADDRESS_LINE1", length = 100, nullable = true)
    private String apmPostalAddress1;
    
    @Column(name = "APA_POSTAL_ADDRESS_LINE2", length = 100, nullable = true)
    private String apmPostalAddress2;
    
    @Column(name = "APA_POSTAL_ADDRESS_LINE3", length = 100, nullable = true)
    private String apmPostalAddress3;
    
    @Column(name = "APA_POSTAL_ADDRESS_LINE4", length = 100, nullable = true)
    private String apmPostalAddress4;
    
    @Column(name = "APA_PINCODE_POSTAL", length = 50, nullable = true)
    private Long apaPostalPincode;
    
    @Column(name = "APA_CCN_SITE", length = 400, nullable = true)
    private String apaSiteAddress;

    public Long getApmApplicationIdH() {
        return apmApplicationIdH;
    }

    public void setApmApplicationIdH(Long apmApplicationIdH) {
        this.apmApplicationIdH = apmApplicationIdH;
    }

    public long getApmApplicationId() {
        return apmApplicationId;
    }

    public void setApmApplicationId(long apmApplicationId) {
        this.apmApplicationId = apmApplicationId;
    }

    public String getApaBlockno() {
        return apaBlockno;
    }

    public void setApaBlockno(String apaBlockno) {
        this.apaBlockno = apaBlockno;
    }

    public String getApaFloor() {
        return apaFloor;
    }

    public void setApaFloor(String apaFloor) {
        this.apaFloor = apaFloor;
    }

    public String getApaWing() {
        return apaWing;
    }

    public void setApaWing(String apaWing) {
        this.apaWing = apaWing;
    }

    public String getApaBldgnm() {
        return apaBldgnm;
    }

    public void setApaBldgnm(String apaBldgnm) {
        this.apaBldgnm = apaBldgnm;
    }

    public String getApaHsgCmplxnm() {
        return apaHsgCmplxnm;
    }

    public void setApaHsgCmplxnm(String apaHsgCmplxnm) {
        this.apaHsgCmplxnm = apaHsgCmplxnm;
    }

    public String getApaRoadnm() {
        return apaRoadnm;
    }

    public void setApaRoadnm(String apaRoadnm) {
        this.apaRoadnm = apaRoadnm;
    }

    public String getApaAreanm() {
        return apaAreanm;
    }

    public void setApaAreanm(String apaAreanm) {
        this.apaAreanm = apaAreanm;
    }

    public Long getApaPincode() {
        return apaPincode;
    }

    public void setApaPincode(Long apaPincode) {
        this.apaPincode = apaPincode;
    }

    public String getApaPhone1() {
        return apaPhone1;
    }

    public void setApaPhone1(String apaPhone1) {
        this.apaPhone1 = apaPhone1;
    }

    public String getApaPhone2() {
        return apaPhone2;
    }

    public void setApaPhone2(String apaPhone2) {
        this.apaPhone2 = apaPhone2;
    }

    public String getApaContactPersonnm() {
        return apaContactPersonnm;
    }

    public void setApaContactPersonnm(String apaContactPersonnm) {
        this.apaContactPersonnm = apaContactPersonnm;
    }

    public String getApaEmail() {
        return apaEmail;
    }

    public void setApaEmail(String apaEmail) {
        this.apaEmail = apaEmail;
    }

    public String getApaPagerno() {
        return apaPagerno;
    }

    public void setApaPagerno(String apaPagerno) {
        this.apaPagerno = apaPagerno;
    }

    public String getApaMobilno() {
        return apaMobilno;
    }

    public void setApaMobilno(String apaMobilno) {
        this.apaMobilno = apaMobilno;
    }

    public Long getApaWardNo() {
        return apaWardNo;
    }

    public void setApaWardNo(Long apaWardNo) {
        this.apaWardNo = apaWardNo;
    }

    public String getApaElectoralWard() {
        return apaElectoralWard;
    }

    public void setApaElectoralWard(String apaElectoralWard) {
        this.apaElectoralWard = apaElectoralWard;
    }

    public Organisation getOrgId() {
        return orgId;
    }

    public void setOrgId(Organisation orgId) {
        this.orgId = orgId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(Long langId) {
        this.langId = langId;
    }

    public Date getLmodDate() {
        return lmodDate;
    }

    public void setLmodDate(Date lmodDate) {
        this.lmodDate = lmodDate;
    }

    public Long getApaCityId() {
        return apaCityId;
    }

    public void setApaCityId(Long apaCityId) {
        this.apaCityId = apaCityId;
    }

    public Long getApaDistrictId() {
        return apaDistrictId;
    }

    public void setApaDistrictId(Long apaDistrictId) {
        this.apaDistrictId = apaDistrictId;
    }

    public Long getApaStateId() {
        return apaStateId;
    }

    public void setApaStateId(Long apaStateId) {
        this.apaStateId = apaStateId;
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

    public Long getApaTalukaId() {
        return apaTalukaId;
    }

    public void setApaTalukaId(Long apaTalukaId) {
        this.apaTalukaId = apaTalukaId;
    }

    public Long getApaCountryId() {
        return apaCountryId;
    }

    public void setApaCountryId(Long apaCountryId) {
        this.apaCountryId = apaCountryId;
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

    public String getApaLandmark() {
        return apaLandmark;
    }

    public void setApaLandmark(String apaLandmark) {
        this.apaLandmark = apaLandmark;
    }

    public Long getApaZoneNo() {
        return apaZoneNo;
    }

    public void setApaZoneNo(Long apaZoneNo) {
        this.apaZoneNo = apaZoneNo;
    }

    public String getApaBlockName() {
        return apaBlockName;
    }

    public void setApaBlockName(String apaBlockName) {
        this.apaBlockName = apaBlockName;
    }

    public String getApaFlatBuildingNo() {
        return apaFlatBuildingNo;
    }

    public void setApaFlatBuildingNo(String apaFlatBuildingNo) {
        this.apaFlatBuildingNo = apaFlatBuildingNo;
    }

    public String getApaCityName() {
        return apaCityName;
    }

    public void setApaCityName(String apaCityName) {
        this.apaCityName = apaCityName;
    }

    public String gethStatus() {
        return hStatus;
    }

    public void sethStatus(String hStatus) {
        this.hStatus = hStatus;
    }

    public CFCApplicationAddressEntityHistory() {
        super();      
    }
    
    public String[] getPkValues() {
        return new String[] { "CFC", "TB_CFC_APPLICATION_ADDRESS_HIST", "H_APM_APPLICATIONID" };
    }

    public String getApmPostalAddress1() {
        return apmPostalAddress1;
    }

    public void setApmPostalAddress1(String apmPostalAddress1) {
        this.apmPostalAddress1 = apmPostalAddress1;
    }

    public String getApmPostalAddress2() {
        return apmPostalAddress2;
    }

    public void setApmPostalAddress2(String apmPostalAddress2) {
        this.apmPostalAddress2 = apmPostalAddress2;
    }

    public String getApmPostalAddress3() {
        return apmPostalAddress3;
    }

    public void setApmPostalAddress3(String apmPostalAddress3) {
        this.apmPostalAddress3 = apmPostalAddress3;
    }

    public String getApmPostalAddress4() {
        return apmPostalAddress4;
    }

    public void setApmPostalAddress4(String apmPostalAddress4) {
        this.apmPostalAddress4 = apmPostalAddress4;
    }

    public Long getApaPostalPincode() {
        return apaPostalPincode;
    }

    public void setApaPostalPincode(Long apaPostalPincode) {
        this.apaPostalPincode = apaPostalPincode;
    }

    public String getApaSiteAddress() {
        return apaSiteAddress;
    }

    public void setApaSiteAddress(String apaSiteAddress) {
        this.apaSiteAddress = apaSiteAddress;
    }

}
