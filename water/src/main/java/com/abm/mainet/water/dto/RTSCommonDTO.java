package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class RTSCommonDTO  implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Long rtsId;
    
    private String csCcn;
    private Long csCcnIdnId;
    private Long applicantTitle;
    private String applicantFirstName;
    private String applicantMiddleName;
    private String applicantLastName;
    private String sacNo;    
    private String mobileNo;
    private String emailId;
    private Long applicationId;
    
    private Long applicationType;
    
    private String cycle;
    private String fyear;
    private Date fromDate;
    private Date toDate;
    private String wardName;
    private String slumOrNonSlum;
    
    private Long remarkId;
    private Long pendingReasonId;
    private String finalRemark;
    private String documentPath;
    private Long serviceId;
    
    
    private String isDeleted;
    private Long orgId;
    private Long createdBy;
    private Date createdDate;
    private Long updatedBy;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    private Date cutOffDate;
    private String uwcComment;
    private Long locationId;
    private Long finalApproval;
    private Date finalApprovalDate;
    
    private List<String> fileCheckList;
    private String changeInUseImage;
	private String imageByteCode;
   
    
    public Long getRtsId() {
        return rtsId;
    }
    public String getCsCcn() {
        return csCcn;
    }
    public Long getApplicantTitle() {
        return applicantTitle;
    }
    public String getApplicantFirstName() {
        return applicantFirstName;
    }
    public String getApplicantMiddleName() {
        return applicantMiddleName;
    }
    public String getApplicantLastName() {
        return applicantLastName;
    }
    public String getSacNo() {
        return sacNo;
    }
    public String getMobileNo() {
        return mobileNo;
    }
    public String getEmailId() {
        return emailId;
    }
    public Long getApplicationId() {
        return applicationId;
    }
    public Long getApplicationType() {
        return applicationType;
    }
    public String getCycle() {
        return cycle;
    }
    public String getFyear() {
        return fyear;
    }
    public Date getFromDate() {
        return fromDate;
    }
    public Date getToDate() {
        return toDate;
    }
    public String getWardName() {
        return wardName;
    }
    public String getSlumOrNonSlum() {
        return slumOrNonSlum;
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
    public void setRtsId(Long rtsId) {
        this.rtsId = rtsId;
    }
    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }
    public void setApplicantTitle(Long applicantTitle) {
        this.applicantTitle = applicantTitle;
    }
    public void setApplicantFirstName(String applicantFirstName) {
        this.applicantFirstName = applicantFirstName;
    }
    public void setApplicantMiddleName(String applicantMiddleName) {
        this.applicantMiddleName = applicantMiddleName;
    }
    public void setApplicantLastName(String applicantLastName) {
        this.applicantLastName = applicantLastName;
    }
    public void setSacNo(String sacNo) {
        this.sacNo = sacNo;
    }
    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }
    public void setApplicationType(Long applicationType) {
        this.applicationType = applicationType;
    }
    public void setCycle(String cycle) {
        this.cycle = cycle;
    }
    public void setFyear(String fyear) {
        this.fyear = fyear;
    }
    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }
    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }
    public void setWardName(String wardName) {
        this.wardName = wardName;
    }
    public void setSlumOrNonSlum(String slumOrNonSlum) {
        this.slumOrNonSlum = slumOrNonSlum;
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

    public Long getPendingReasonId() {
        return pendingReasonId;
    }
    public void setPendingReasonId(Long pendingReasonId) {
        this.pendingReasonId = pendingReasonId;
    }
    public Long getRemarkId() {
        return remarkId;
    }
    public String getFinalRemark() {
        return finalRemark;
    }
    public void setRemarkId(Long remarkId) {
        this.remarkId = remarkId;
    }
    public void setFinalRemark(String finalRemark) {
        this.finalRemark = finalRemark;
    }
    public Long getServiceId() {
        return serviceId;
    }
    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }
    public String getDocumentPath() {
        return documentPath;
    }
    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }
	public Date getCutOffDate() {
		return cutOffDate;
	}
	public void setCutOffDate(Date cutOffDate) {
		this.cutOffDate = cutOffDate;
	}
	public String getUwcComment() {
		return uwcComment;
	}
	public void setUwcComment(String uwcComment) {
		this.uwcComment = uwcComment;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	public List<String> getFileCheckList() {
		return fileCheckList;
	}
	public void setFileCheckList(List<String> fileCheckList) {
		this.fileCheckList = fileCheckList;
	}
	public String getChangeInUseImage() {
		return changeInUseImage;
	}
	public void setChangeInUseImage(String changeInUseImage) {
		this.changeInUseImage = changeInUseImage;
	}
	public String getImageByteCode() {
		return imageByteCode;
	}
	public void setImageByteCode(String imageByteCode) {
		this.imageByteCode = imageByteCode;
	}
    public Long getFinalApproval() {
        return finalApproval;
    }
    public Date getFinalApprovalDate() {
        return finalApprovalDate;
    }
    public void setFinalApproval(Long finalApproval) {
        this.finalApproval = finalApproval;
    }
    public void setFinalApprovalDate(Date finalApprovalDate) {
        this.finalApprovalDate = finalApprovalDate;
    }
	public Long getCsCcnIdnId() {
		return csCcnIdnId;
	}
	public void setCsCcnIdnId(Long csCcnIdnId) {
		this.csCcnIdnId = csCcnIdnId;
	}

    
}
