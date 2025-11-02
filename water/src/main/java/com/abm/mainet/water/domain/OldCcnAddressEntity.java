package com.abm.mainet.water.domain;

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
import org.springframework.context.annotation.Primary;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Primary @Entity
@Table(name = "TB_WT_OLD_CSMR_ADD")
public class OldCcnAddressEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -3218397753700227537L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "CS_OLD_ADD_ID", nullable = false)
    private Long oldAddId;

    // @Column(name = "CS_OLD_ID")
    // private Long oldCsId;

    @Column(name = "CS_OLD_ADDRESS_LINE1")
    private String csOldAddLine1;

    @Column(name = "CS_OLD_ADDRESS_LINE2")
    private String csOldAddLine2;

    @Column(name = "CS_OLD_ADDRESS_LINE3")
    private String csOldAddLine3;

    @Column(name = "CS_OLD_ADDRESS_LINE4")
    private String csOldAddLine4;

    @Column(name = "CS_OLD_CCN_SITE")
    private String csOldCcnSite;

    @Column(name = "CS_OLD_POSTAL_ADDRESS_LINE1")
    private String csOldPostalAddLine1;

    @Column(name = "CS_OLD_POSTAL_ADDRESS_LINE2")
    private String csOldPostalAddLine2;

    @Column(name = "CS_OLD_POSTAL_ADDRESS_LINE3")
    private String csOldPostalAddLine3;

    @Column(name = "CS_OLD_POSTAL_ADDRESS_LINE4")
    private String csOldPostalAddLine4;

    @Column(name = "CS_OLD_CITY")
    private String csOldCity;

    @Column(name = "CS_OLD_PINCODE")
    private String csOldPinCode;

    @Column(name = "CS_OLD_PINCODE_POSTAL")
    private String csOldPinCodePostal;

    @Column(name = "CS_OLD_PHONE_NO")
    private Long csOldPhoneNo;

    @Column(name = "CS_OLD_ALT_MOBILE_NO")
    private Long csOldAltMobileNo;

    @Column(name = "CS_OLD_PHONE_NO2")
    private Long csOldPhoneNo2;

    @Column(name = "CS_OLD_FAX")
    private String csOldFaxId;

    @Column(name = "CS_OLD_EMAILID")
    private String csOldEmailId;

    @Column(name = "CS_OLD_EMAILID1")
    private String csOldEmailId1;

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

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CS_OLD_ID", referencedColumnName = "OLD_CCN_ID", nullable = false)
    private TbWtOldCcnMasterEntity oldCcnId;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_OLD_CSMR_ADD", "CS_OLD_ADD_ID" };
    }

    public Long getOldAddId() {
        return oldAddId;
    }

    public void setOldAddId(Long oldAddId) {
        this.oldAddId = oldAddId;
    }

    public String getCsOldAddLine1() {
        return csOldAddLine1;
    }

    public void setCsOldAddLine1(String csOldAddLine1) {
        this.csOldAddLine1 = csOldAddLine1;
    }

    public String getCsOldAddLine2() {
        return csOldAddLine2;
    }

    public void setCsOldAddLine2(String csOldAddLine2) {
        this.csOldAddLine2 = csOldAddLine2;
    }

    public String getCsOldAddLine3() {
        return csOldAddLine3;
    }

    public void setCsOldAddLine3(String csOldAddLine3) {
        this.csOldAddLine3 = csOldAddLine3;
    }

    public String getCsOldAddLine4() {
        return csOldAddLine4;
    }

    public void setCsOldAddLine4(String csOldAddLine4) {
        this.csOldAddLine4 = csOldAddLine4;
    }

    public String getCsOldCcnSite() {
        return csOldCcnSite;
    }

    public void setCsOldCcnSite(String csOldCcnSite) {
        this.csOldCcnSite = csOldCcnSite;
    }

    public String getCsOldPostalAddLine1() {
        return csOldPostalAddLine1;
    }

    public void setCsOldPostalAddLine1(String csOldPostalAddLine1) {
        this.csOldPostalAddLine1 = csOldPostalAddLine1;
    }

    public String getCsOldPostalAddLine2() {
        return csOldPostalAddLine2;
    }

    public void setCsOldPostalAddLine2(String csOldPostalAddLine2) {
        this.csOldPostalAddLine2 = csOldPostalAddLine2;
    }

    public String getCsOldPostalAddLine3() {
        return csOldPostalAddLine3;
    }

    public void setCsOldPostalAddLine3(String csOldPostalAddLine3) {
        this.csOldPostalAddLine3 = csOldPostalAddLine3;
    }

    public String getCsOldPostalAddLine4() {
        return csOldPostalAddLine4;
    }

    public void setCsOldPostalAddLine4(String csOldPostalAddLine4) {
        this.csOldPostalAddLine4 = csOldPostalAddLine4;
    }

    public String getCsOldCity() {
        return csOldCity;
    }

    public void setCsOldCity(String csOldCity) {
        this.csOldCity = csOldCity;
    }

    public String getCsOldPinCode() {
        return csOldPinCode;
    }

    public void setCsOldPinCode(String csOldPinCode) {
        this.csOldPinCode = csOldPinCode;
    }

    public String getCsOldPinCodePostal() {
        return csOldPinCodePostal;
    }

    public void setCsOldPinCodePostal(String csOldPinCodePostal) {
        this.csOldPinCodePostal = csOldPinCodePostal;
    }

    public Long getCsOldPhoneNo() {
        return csOldPhoneNo;
    }

    public void setCsOldPhoneNo(Long csOldPhoneNo) {
        this.csOldPhoneNo = csOldPhoneNo;
    }

    public Long getCsOldAltMobileNo() {
        return csOldAltMobileNo;
    }

    public void setCsOldAltMobileNo(Long csOldAltMobileNo) {
        this.csOldAltMobileNo = csOldAltMobileNo;
    }

    public Long getCsOldPhoneNo2() {
        return csOldPhoneNo2;
    }

    public void setCsOldPhoneNo2(Long csOldPhoneNo2) {
        this.csOldPhoneNo2 = csOldPhoneNo2;
    }

    public String getCsOldFaxId() {
        return csOldFaxId;
    }

    public void setCsOldFaxId(String csOldFaxId) {
        this.csOldFaxId = csOldFaxId;
    }

    public String getCsOldEmailId() {
        return csOldEmailId;
    }

    public void setCsOldEmailId(String csOldEmailId) {
        this.csOldEmailId = csOldEmailId;
    }

    public String getCsOldEmailId1() {
        return csOldEmailId1;
    }

    public void setCsOldEmailId1(String csOldEmailId1) {
        this.csOldEmailId1 = csOldEmailId1;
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

    public TbWtOldCcnMasterEntity getOldCcnId() {
        return oldCcnId;
    }

    public void setOldCcnId(TbWtOldCcnMasterEntity oldCcnId) {
        this.oldCcnId = oldCcnId;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

}
