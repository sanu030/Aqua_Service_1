package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ForfeitureAdjustmentDto implements Serializable {

    private static final long serialVersionUID = -6604283979861662351L;
    
    private Long fIdn;
    private Long fTransIdn;
    private String idnNo;
    private String ownerName;
    private String mobileNo;
    private BigDecimal totalAdjAmnt;
    private BigDecimal tax1Amount = new BigDecimal("0");
    private BigDecimal tax2Amount = new BigDecimal("0");
    private BigDecimal tax3Amount = new BigDecimal("0");
    private String tax1Desc;
    private String tax2Desc;
    private String tax3Desc;
    private Long inititorRole;
    private String reasonOfForfeiture;
    private Long applicationId;
    private String RefNumber;
    private Long serviceId;
    private Long deptId;
    private Long orgId;
    private Long langId;
    private Date sanctionDate;
    private String sanctionNo;
    private String firstRemark;
    private String secondRemark;
    private String aoRemark;
    private String isDeleted;
    private String isApproved;
    private String isClosed;
    private Long createdBy;
    private Date createdDate;
    private Long updatedBy;
    private Date updatedDate;
    private String formUrl;
    private String saveMode;
    private List<String> remarksAEWW = new ArrayList<>();
    private List<String> remarksAO = new ArrayList<>();
    private Long locId;
    private String bmId;

    public Long getInititorRole() {
        return inititorRole;
    }

    public void setInititorRole(Long inititorRole) {
        this.inititorRole = inititorRole;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getTotalAdjAmnt() {
        return totalAdjAmnt;
    }

    public void setTotalAdjAmnt(BigDecimal totalAdjAmnt) {
        this.totalAdjAmnt = totalAdjAmnt;
    }

    public String getReasonOfForfeiture() {
        return reasonOfForfeiture;
    }

    public void setReasonOfForfeiture(String reasonOfForfeiture) {
        this.reasonOfForfeiture = reasonOfForfeiture;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(Long langId) {
        this.langId = langId;
    }

    public Date getSanctionDate() {
        return sanctionDate;
    }

    public void setSanctionDate(Date sanctionDate) {
        this.sanctionDate = sanctionDate;
    }

    public String getSanctionNo() {
        return sanctionNo;
    }

    public void setSanctionNo(String sanctionNo) {
        this.sanctionNo = sanctionNo;
    }

    public BigDecimal getTax1Amount() {
        return tax1Amount;
    }

    public void setTax1Amount(BigDecimal tax1Amount) {
        this.tax1Amount = tax1Amount;
    }

    public BigDecimal getTax2Amount() {
        return tax2Amount;
    }

    public void setTax2Amount(BigDecimal tax2Amount) {
        this.tax2Amount = tax2Amount;
    }

    public String getTax1Desc() {
        return tax1Desc;
    }

    public void setTax1Desc(String tax1Desc) {
        this.tax1Desc = tax1Desc;
    }

    public String getTax2Desc() {
        return tax2Desc;
    }

    public void setTax2Desc(String tax2Desc) {
        this.tax2Desc = tax2Desc;
    }

    public String getFirstRemark() {
        return firstRemark;
    }

    public void setFirstRemark(String firstRemark) {
        this.firstRemark = firstRemark;
    }

    public String getSecondRemark() {
        return secondRemark;
    }

    public void setSecondRemark(String secondRemark) {
        this.secondRemark = secondRemark;
    }

    public String getAoRemark() {
        return aoRemark;
    }

    public void setAoRemark(String aoRemark) {
        this.aoRemark = aoRemark;
    }

    public Long getfIdn() {
        return fIdn;
    }

    public void setfIdn(Long fIdn) {
        this.fIdn = fIdn;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(String isApproved) {
        this.isApproved = isApproved;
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

    public Long getfTransIdn() {
        return fTransIdn;
    }

    public void setfTransIdn(Long fTransIdn) {
        this.fTransIdn = fTransIdn;
    }

    public String getIsClosed() {
        return isClosed;
    }

    public void setIsClosed(String isClosed) {
        this.isClosed = isClosed;
    }

    public String getRefNumber() {
        return RefNumber;
    }

    public void setRefNumber(String refNumber) {
        RefNumber = refNumber;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getFormUrl() {
        return formUrl;
    }

    public void setFormUrl(String formUrl) {
        this.formUrl = formUrl;
    }

    public List<String> getRemarksAEWW() {
        return remarksAEWW;
    }

    public void setRemarksAEWW(List<String> remarksAEWW) {
        this.remarksAEWW = remarksAEWW;
    }

    public List<String> getRemarksAO() {
        return remarksAO;
    }

    public void setRemarksAO(List<String> remarksAO) {
        this.remarksAO = remarksAO;
    }

    public String getSaveMode() {
        return saveMode;
    }

    public void setSaveMode(String saveMode) {
        this.saveMode = saveMode;
    }

	public BigDecimal getTax3Amount() {
		return tax3Amount;
	}

	public void setTax3Amount(BigDecimal tax3Amount) {
		this.tax3Amount = tax3Amount;
	}

	public String getTax3Desc() {
		return tax3Desc;
	}

	public void setTax3Desc(String tax3Desc) {
		this.tax3Desc = tax3Desc;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public String getBmId() {
		return bmId;
	}

	public void setBmId(String bmId) {
		this.bmId = bmId;
	}
    

}
