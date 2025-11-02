package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_EKYC_UPDATE")
public class EKYCUpdateEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -7746772775047731082L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "EKYC_ID", nullable = false)
    private Long eKycId;
    @Column(name = "CS_TITLE")
    private String csTitle;
    @Column(name = "CS_NAME")
    private String csName;
    @Column(name = "CS_MNAME")
    private String csMname;
    @Column(name = "CS_LNAME")
    private String csLname;
    @Column(name = "CS_ADDRESSLINE1")
    private String csAddressLine1;
    @Column(name = "CS_ADDRESSLINE2")
    private String csAddressLine2;
    @Column(name = "CS_ADDRESSLINE3")
    private String csAddressLine3;
    @Column(name = "CS_ADDRESSLINE4")
    private String csAddressLine4;
    @Column(name = "CS_PINCODE")
    private String csPinCode;
    @Column(name = "CS_PHONENO")
    private Long csPhoneNo;
    @Column(name = "CS_EMAILID")
    private String csEmailId;
    @Column(name = "CS_CCN")
    private String csCcn;
    @Column(name = "APPLICATION_ID")
    private Long applicationId;
    @Column(name = "BILL_PRINT")
    private String billPrint;
    @Column(name = "CATEGORY")
    private String category;
    @Column(name = "ISDELETED")
    private String isDeleted;
    @Column(name = "ORG_ID")
    private Long orgId;
    @Column(name = "CREATED_BY")
    private Long createdBy;
    @Column(name = "CREATED_DATE")
    private Date createdDate;
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;
    @Column(name = "LG_IP_MAC")
    private String lgIpMac;
    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;
    public Long geteKycId() {
        return eKycId;
    }
    public String getCsTitle() {
        return csTitle;
    }
    public String getCsName() {
        return csName;
    }
    public String getCsMname() {
        return csMname;
    }
    public String getCsLname() {
        return csLname;
    }
    public String getCsAddressLine1() {
        return csAddressLine1;
    }
    public String getCsAddressLine2() {
        return csAddressLine2;
    }
    public String getCsAddressLine3() {
        return csAddressLine3;
    }
    public String getCsAddressLine4() {
        return csAddressLine4;
    }
    public String getCsPinCode() {
        return csPinCode;
    }
    public Long getCsPhoneNo() {
        return csPhoneNo;
    }
    public String getCsEmailId() {
        return csEmailId;
    }
    public String getCsCcn() {
        return csCcn;
    }
    public Long getApplicationId() {
        return applicationId;
    }
    public String getBillPrint() {
        return billPrint;
    }
    public String getIsDeleted() {
        return isDeleted;
    }
    public Long getOrgId() {
        return orgId;
    }
    public Long getCreatedBy() {
        return createdBy;
    }
    public Date getCreatedDate() {
        return createdDate;
    }
    public Long getUpdatedBy() {
        return updatedBy;
    }
    public Date getUpdatedDate() {
        return updatedDate;
    }
    public String getLgIpMac() {
        return lgIpMac;
    }
    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }
    public void seteKycId(Long eKycId) {
        this.eKycId = eKycId;
    }
    public void setCsTitle(String csTitle) {
        this.csTitle = csTitle;
    }
    public void setCsName(String csName) {
        this.csName = csName;
    }
    public void setCsMname(String csMname) {
        this.csMname = csMname;
    }
    public void setCsLname(String csLname) {
        this.csLname = csLname;
    }
    public void setCsAddressLine1(String csAddressLine1) {
        this.csAddressLine1 = csAddressLine1;
    }
    public void setCsAddressLine2(String csAddressLine2) {
        this.csAddressLine2 = csAddressLine2;
    }
    public void setCsAddressLine3(String csAddressLine3) {
        this.csAddressLine3 = csAddressLine3;
    }
    public void setCsAddressLine4(String csAddressLine4) {
        this.csAddressLine4 = csAddressLine4;
    }
    public void setCsPinCode(String csPinCode) {
        this.csPinCode = csPinCode;
    }
    public void setCsPhoneNo(Long csPhoneNo) {
        this.csPhoneNo = csPhoneNo;
    }
    public void setCsEmailId(String csEmailId) {
        this.csEmailId = csEmailId;
    }
    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }
    public void setBillPrint(String billPrint) {
        this.billPrint = billPrint;
    }
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }
    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }
    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }
    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }
    
    
    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_EKYC_UPDATE", "EKYC_ID" };
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    
   
                   


}
