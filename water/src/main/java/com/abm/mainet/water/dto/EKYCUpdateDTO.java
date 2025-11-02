package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import com.abm.mainet.common.integration.dto.RequestDTO;

public class EKYCUpdateDTO extends RequestDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Long eKycId;
    private String csTitle;
    private String csName;
    private String csMname;
    private String csLname;
    private String csAddressLine1;
    private String csAddressLine2;
    private String csAddressLine3;
    private String csAddressLine4;
    private String csPinCode;
    private Long csPhoneNo;
    private String csEmailId;
    private String csCcn;

    private Long applicationId;

    private String billPrint;
    private String category;

    private String isDeleted;
    private Long orgId;
    private Long createdBy;
    private Date createdDate;
    private Long updatedBy;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;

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

    public String getCsAddressLine1() {
        return csAddressLine1;
    }

    public void setCsAddressLine1(String csAddressLine1) {
        this.csAddressLine1 = csAddressLine1;
    }

    public String getCsAddressLine2() {
        return csAddressLine2;
    }

    public void setCsAddressLine2(String csAddressLine2) {
        this.csAddressLine2 = csAddressLine2;
    }

    public String getCsAddressLine3() {
        return csAddressLine3;
    }

    public void setCsAddressLine3(String csAddressLine3) {
        this.csAddressLine3 = csAddressLine3;
    }

    public String getCsAddressLine4() {
        return csAddressLine4;
    }

    public void setCsAddressLine4(String csAddressLine4) {
        this.csAddressLine4 = csAddressLine4;
    }

    public String getCsPinCode() {
        return csPinCode;
    }

    public void setCsPinCode(String csPinCode) {
        this.csPinCode = csPinCode;
    }

    public Long getCsPhoneNo() {
        return csPhoneNo;
    }

    public void setCsPhoneNo(Long csPhoneNo) {
        this.csPhoneNo = csPhoneNo;
    }

    public String getCsEmailId() {
        return csEmailId;
    }

    public void setCsEmailId(String csEmailId) {
        this.csEmailId = csEmailId;
    }

    public String getBillPrint() {
        return billPrint;
    }

    public void setBillPrint(String billPrint) {
        this.billPrint = billPrint;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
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

    public Long geteKycId() {
        return eKycId;
    }

    public void seteKycId(Long eKycId) {
        this.eKycId = eKycId;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getCsCcn() {
        return csCcn;
    }

    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

}
