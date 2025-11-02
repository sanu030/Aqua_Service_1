package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class WtOldCcnDetailsDTO implements Serializable {

    private static final long serialVersionUID = -6658412878000776494L;

    private Long oldCcnId;

    private String oldCcnNumber;

    private Long oldCcnLocation;

    private Long oldCcnBinder;

    private Long oldCcnFolio;

    private String oldCcnStatus;

    private Long oldCcnphoneNum1;

    private Long oldCcnphoneNum2;

    private Long oldCcnMobile;

    private Long oldCcnFax;

    private String oldCcnEmail;

    private String CreatedAt;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private String isDeleted;

    private String oldCcnName;

    private Date oldCcnCutdate;

    private String oldCcnDate;

    private Long oldAddrId;

    private Long orgId;

    private Long oldPostAddrId;

    private String oldCcnContactName;

    private String oldccnNameForContact;

    private Long oldSecId;

    private String addressFlag;

    private String oldSecCode;

    private String oldSacNo;

    private Long updateOldCcnBinder;

    private Long updatedOldCcnFolio;

    private String auditNumber;

    private Date auditDate;

    private String completeAddress;

    private List<WtOldCcnAddressDTO> ccnAddressDetails = new ArrayList<>(0);

    @Override
    public String toString() {
        return "WtOldCcnDetailsDTO [oldCcnId=" + oldCcnId + ", oldCcnNumber=" + oldCcnNumber + ", oldCcnLocation="
                + oldCcnLocation + ", oldCcnBinder=" + oldCcnBinder + ", oldCcnFolio=" + oldCcnFolio + ", oldCcnStatus="
                + oldCcnStatus + ", oldCcnphoneNum1=" + oldCcnphoneNum1 + ", oldCcnphoneNum2=" + oldCcnphoneNum2
                + ", oldCcnMobile=" + oldCcnMobile + ", oldCcnFax=" + oldCcnFax + ", oldCcnEmail=" + oldCcnEmail + ", CreatedAt="
                + CreatedAt + ", createdBy=" + createdBy + ", createdDate=" + createdDate + ", updatedBy=" + updatedBy
                + ", updatedDate=" + updatedDate + ", lgIpMac=" + lgIpMac + ", lgIpMacUpd=" + lgIpMacUpd + ", isDeleted="
                + isDeleted + ", oldCcnName=" + oldCcnName + ", oldCcnCutdate=" + oldCcnCutdate + ", oldCcnDate=" + oldCcnDate
                + ", oldAddrId=" + oldAddrId + ", oldPostAddrId=" + oldPostAddrId + ", oldCcnContactName=" + oldCcnContactName
                + ", oldSecId=" + oldSecId + ", oldSacNo=" + oldSacNo + "]";
    }

    public Long getOldCcnId() {
        return oldCcnId;
    }

    public void setOldCcnId(Long oldCcnId) {
        this.oldCcnId = oldCcnId;
    }

    public String getOldCcnNumber() {
        return oldCcnNumber;
    }

    public void setOldCcnNumber(String oldCcnNumber) {
        this.oldCcnNumber = oldCcnNumber;
    }

    public Long getOldCcnLocation() {
        return oldCcnLocation;
    }

    public void setOldCcnLocation(Long oldCcnLocation) {
        this.oldCcnLocation = oldCcnLocation;
    }

    public Long getOldCcnBinder() {
        return oldCcnBinder;
    }

    public void setOldCcnBinder(Long oldCcnBinder) {
        this.oldCcnBinder = oldCcnBinder;
    }

    public Long getOldCcnFolio() {
        return oldCcnFolio;
    }

    public void setOldCcnFolio(Long oldCcnFolio) {
        this.oldCcnFolio = oldCcnFolio;
    }

    public String getOldCcnStatus() {
        return oldCcnStatus;
    }

    public void setOldCcnStatus(String oldCcnStatus) {
        this.oldCcnStatus = oldCcnStatus;
    }

    public Long getOldCcnphoneNum1() {
        return oldCcnphoneNum1;
    }

    public void setOldCcnphoneNum1(Long oldCcnphoneNum1) {
        this.oldCcnphoneNum1 = oldCcnphoneNum1;
    }

    public Long getOldCcnphoneNum2() {
        return oldCcnphoneNum2;
    }

    public void setOldCcnphoneNum2(Long oldCcnphoneNum2) {
        this.oldCcnphoneNum2 = oldCcnphoneNum2;
    }

    public Long getOldCcnMobile() {
        return oldCcnMobile;
    }

    public void setOldCcnMobile(Long oldCcnMobile) {
        this.oldCcnMobile = oldCcnMobile;
    }

    public Long getOldCcnFax() {
        return oldCcnFax;
    }

    public void setOldCcnFax(Long oldCcnFax) {
        this.oldCcnFax = oldCcnFax;
    }

    public String getOldCcnEmail() {
        return oldCcnEmail;
    }

    public void setOldCcnEmail(String oldCcnEmail) {
        this.oldCcnEmail = oldCcnEmail;
    }

    public String getCreatedAt() {
        return CreatedAt;
    }

    public void setCreatedAt(String createdAt) {
        CreatedAt = createdAt;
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

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getOldCcnName() {
        return oldCcnName;
    }

    public void setOldCcnName(String oldCcnName) {
        this.oldCcnName = oldCcnName;
    }

    public Date getOldCcnCutdate() {
        return oldCcnCutdate;
    }

    public void setOldCcnCutdate(Date oldCcnCutdate) {
        this.oldCcnCutdate = oldCcnCutdate;
    }

    public String getOldCcnDate() {
        return oldCcnDate;
    }

    public void setOldCcnDate(String oldCcnDate) {
        this.oldCcnDate = oldCcnDate;
    }

    public Long getOldAddrId() {
        return oldAddrId;
    }

    public void setOldAddrId(Long oldAddrId) {
        this.oldAddrId = oldAddrId;
    }

    public Long getOldPostAddrId() {
        return oldPostAddrId;
    }

    public void setOldPostAddrId(Long oldPostAddrId) {
        this.oldPostAddrId = oldPostAddrId;
    }

    public String getOldCcnContactName() {
        return oldCcnContactName;
    }

    public void setOldCcnContactName(String oldCcnContactName) {
        this.oldCcnContactName = oldCcnContactName;
    }

    public Long getOldSecId() {
        return oldSecId;
    }

    public void setOldSecId(Long oldSecId) {
        this.oldSecId = oldSecId;
    }

    public String getOldSacNo() {
        return oldSacNo;
    }

    public void setOldSacNo(String oldSacNo) {
        this.oldSacNo = oldSacNo;
    }

    public List<WtOldCcnAddressDTO> getCcnAddressDetails() {
        return ccnAddressDetails;
    }

    public void setCcnAddressDetails(List<WtOldCcnAddressDTO> ccnAddressDetails) {
        this.ccnAddressDetails = ccnAddressDetails;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public String getAddressFlag() {
        return addressFlag;
    }

    public void setAddressFlag(String addressFlag) {
        this.addressFlag = addressFlag;
    }

    public String getOldSecCode() {
        return oldSecCode;
    }

    public void setOldSecCode(String oldSecCode) {
        this.oldSecCode = oldSecCode;
    }

    public Long getUpdateOldCcnBinder() {
        return updateOldCcnBinder;
    }

    public void setUpdateOldCcnBinder(Long updateOldCcnBinder) {
        this.updateOldCcnBinder = updateOldCcnBinder;
    }

    public Long getUpdatedOldCcnFolio() {
        return updatedOldCcnFolio;
    }

    public void setUpdatedOldCcnFolio(Long updatedOldCcnFolio) {
        this.updatedOldCcnFolio = updatedOldCcnFolio;
    }

    public String getAuditNumber() {
        return auditNumber;
    }

    public void setAuditNumber(String auditNumber) {
        this.auditNumber = auditNumber;
    }

    public Date getAuditDate() {
        return auditDate;
    }

    public void setAuditDate(Date auditDate) {
        this.auditDate = auditDate;
    }

    public String getCompleteAddress() {
        return completeAddress;
    }

    public void setCompleteAddress(String completeAddress) {
        this.completeAddress = completeAddress;
    }

    public String getOldccnNameForContact() {
        return oldccnNameForContact;
    }

    public void setOldccnNameForContact(String oldccnNameForContact) {
        this.oldccnNameForContact = oldccnNameForContact;
    }

}
