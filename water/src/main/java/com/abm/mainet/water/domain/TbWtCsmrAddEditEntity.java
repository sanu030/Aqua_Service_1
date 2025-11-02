package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary
@Entity
@Table(name = "TB_WT_CSMR_ADD_EDIT")
public class TbWtCsmrAddEditEntity implements Serializable {

	private static final long serialVersionUID = -827589511176850459L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CS_ADD_EDIT_ID", precision = 12, scale = 0, nullable = false)
	private Long csAddEditId;

	@Column(name = "CS_ID")
	private Long csIdn;

	@Column(name = "CS_ADD_ID")
	private Long csAddId;

	@Column(name = "CS_ADDRESS_LINE1")
	private String csAddressLine1;

	@Column(name = "CS_ADDRESS_LINE2")
	private String csAddressLine2;

	@Column(name = "CS_ADDRESS_LINE3")
	private String csAddressLine3;

	@Column(name = "CS_ADDRESS_LINE4")
	private String csAddressLine4;

	@Column(name = "CS_CCN_SITE")
	private String csCcnSite;

	@Column(name = "CS_POSTAL_ADDRESS_LINE1")
	private String csPostalAddressLine1;

	@Column(name = "CS_POSTAL_ADDRESS_LINE2")
	private String csPostalAddressLine2;

	@Column(name = "CS_POSTAL_ADDRESS_LINE3")
	private String csPostalAddressLine3;

	@Column(name = "CS_POSTAL_ADDRESS_LINE4")
	private String csPostalAddressLine4;

	@Column(name = "CS_CITY")
	private String csCity;

	@Column(name = "CS_PINCODE")
	private String csPinCode;

	@Column(name = "CS_PINCODE_POSTAL")
	private String csPostalPinCode;

	@Column(name = "CS_PHONE_NO")
	private Long csPhoneNo;

	@Column(name = "CS_ALT_MOBILE_NO")
	private Long csAltMobNo;

	@Column(name = "CS_PHONE_NO2")
	private Long csPhoneNo2;

	@Column(name = "CS_FAX")
	private String csFax;

	@Column(name = "CS_EMAILID")
	private String csEmailId;

	@Column(name = "CS_EMAILID1")
	private String csEmailId1;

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

	@Column(name = "APRV_FLAG")
	private String aprvFlag;

	@Column(name = "APRVBY")
	private Long aprvBy;

	@Column(name = "APRVDT")
	private Date aprvDt;

	@Column(name = "Remark")
	private String remark;
	
	@Column(name = "CS_TITLE")
	private String csTitle; //Enhancement #127269
	
	@Column(name = "CS_NAME")
	private String csName;

	@Column(name = "SAC_NUMBER")
	private String sacNumber;
	
	@Column(name = "CS_MNAME")
	private String csMname;
	
	@Column(name = "CS_LNAME")
	private String csLname;
	
	@Column(name = "CS_OLD_CONTACT_PERSON")
        private String csOldContactPerson;//Enhancement #144482
	
	@Column(name = "PROP_ADDRESS")
	private String sacAddress;

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_CSMR_ADD_EDIT", "CS_ADD_EDIT_ID" };
	}

	public Long getCsAddEditId() {
		return csAddEditId;
	}

	public void setCsAddEditId(Long csAddEditId) {
		this.csAddEditId = csAddEditId;
	}

	public Long getCsIdn() {
		return csIdn;
	}

	public void setCsIdn(Long csIdn) {
		this.csIdn = csIdn;
	}

	public Long getCsAddId() {
		return csAddId;
	}

	public void setCsAddId(Long csAddId) {
		this.csAddId = csAddId;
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

	public String getCsCcnSite() {
		return csCcnSite;
	}

	public void setCsCcnSite(String csCcnSite) {
		this.csCcnSite = csCcnSite;
	}

	public String getCsPostalAddressLine1() {
		return csPostalAddressLine1;
	}

	public void setCsPostalAddressLine1(String csPostalAddressLine1) {
		this.csPostalAddressLine1 = csPostalAddressLine1;
	}

	public String getCsPostalAddressLine2() {
		return csPostalAddressLine2;
	}

	public void setCsPostalAddressLine2(String csPostalAddressLine2) {
		this.csPostalAddressLine2 = csPostalAddressLine2;
	}

	public String getCsPostalAddressLine3() {
		return csPostalAddressLine3;
	}

	public void setCsPostalAddressLine3(String csPostalAddressLine3) {
		this.csPostalAddressLine3 = csPostalAddressLine3;
	}

	public String getCsPostalAddressLine4() {
		return csPostalAddressLine4;
	}

	public void setCsPostalAddressLine4(String csPostalAddressLine4) {
		this.csPostalAddressLine4 = csPostalAddressLine4;
	}

	public String getCsCity() {
		return csCity;
	}

	public void setCsCity(String csCity) {
		this.csCity = csCity;
	}

	public String getCsPinCode() {
		return csPinCode;
	}

	public void setCsPinCode(String csPinCode) {
		this.csPinCode = csPinCode;
	}

	public String getCsPostalPinCode() {
		return csPostalPinCode;
	}

	public void setCsPostalPinCode(String csPostalPinCode) {
		this.csPostalPinCode = csPostalPinCode;
	}

	public Long getCsPhoneNo() {
		return csPhoneNo;
	}

	public void setCsPhoneNo(Long csPhoneNo) {
		this.csPhoneNo = csPhoneNo;
	}

	public Long getCsAltMobNo() {
		return csAltMobNo;
	}

	public void setCsAltMobNo(Long csAltMobNo) {
		this.csAltMobNo = csAltMobNo;
	}

	public Long getCsPhoneNo2() {
		return csPhoneNo2;
	}

	public void setCsPhoneNo2(Long csPhoneNo2) {
		this.csPhoneNo2 = csPhoneNo2;
	}

	public String getCsFax() {
		return csFax;
	}

	public void setCsFax(String csFax) {
		this.csFax = csFax;
	}

	public String getCsEmailId() {
		return csEmailId;
	}

	public void setCsEmailId(String csEmailId) {
		this.csEmailId = csEmailId;
	}

	public String getCsEmailId1() {
		return csEmailId1;
	}

	public void setCsEmailId1(String csEmailId1) {
		this.csEmailId1 = csEmailId1;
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

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public Long getAprvBy() {
		return aprvBy;
	}

	public void setAprvBy(Long aprvBy) {
		this.aprvBy = aprvBy;
	}

	public Date getAprvDt() {
		return aprvDt;
	}

	public void setAprvDt(Date aprvDt) {
		this.aprvDt = aprvDt;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getCsName() {
		return csName;
	}

	public void setCsName(String csName) {
		this.csName = csName;
	}

	public String getSacNumber() {
		return sacNumber;
	}

	public void setSacNumber(String sacNumber) {
		this.sacNumber = sacNumber;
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

    public String getCsTitle() {
        return csTitle;
    }

    public void setCsTitle(String csTitle) {
        this.csTitle = csTitle;
    }

	public String getCsOldContactPerson() {
		return csOldContactPerson;
	}

	public void setCsOldContactPerson(String csOldContactPerson) {
		this.csOldContactPerson = csOldContactPerson;
	}

    public String getSacAddress() {
        return sacAddress;
    }

    public void setSacAddress(String sacAddress) {
        this.sacAddress = sacAddress;
    }

}
