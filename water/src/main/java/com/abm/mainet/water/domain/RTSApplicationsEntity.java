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
@Table(name = "TB_WT_RTS_APPLICATION")
public class RTSApplicationsEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "RTS_ID", nullable = false)
    private Long rtsId;

    @Column(name = "CS_CCN")
    private String csCcn;
    @Column(name = "APPLICANT_TITLE")
    private Long applicantTitle;
    @Column(name = "APPLICANT_F_NAME")
    private String applicantFirstName;
    @Column(name = "APPLICANT_M_NAME")
    private String applicantMiddleName;
    @Column(name = "APPLICANT_L_NAME")
    private String applicantLastName;
    @Column(name = "SAC_NO")
    private String sacNo;
    @Column(name = "MOBILE_NO")
    private String mobileNo;
    @Column(name = "EMAIL_ID")
    private String emailId;
    @Column(name = "APPLICATION_ID")
    private Long applicationId;
    @Column(name = "APPLICATION_TYPE")
    private Long applicationType;
    @Column(name = "CYCLE")
    private String cycle;
    @Column(name = "F_YEAR")
    private String fyear;
    @Column(name = "FROM_DATE")
    private Date fromDate;
    @Column(name = "TO_DATE")
    private Date toDate;
    
    @Column(name = "REMARK_ID")
    private Long remarkId;
    @Column(name = "PENDING_REASON_ID")
    private Long pendingReasonId;
    @Column(name = "FINAL_REMARK")
    private String finalRemark;
    @Column(name = "SERVICE_ID")
    private Long serviceId;
    
    @Column(name = "DOCUMENT_PATH")
    private String documentPath;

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
    @Column(name = "CUTOFF_DATE")
    private Date cutOffDate;
    @Column(name = "UWC_Comment")
    private String uwcComment;
    @Column(name = "LOC_ID")
    private Long locationId;
    @Column(name = "FINAL_APPROVAL")
    private Long finalApproval;
    @Column(name = "FINAL_APPROVAL_DATE")
    private Date finalApprovalDate;
    
    @Column(name = "IDN_ID")
    private Long csCcnIdnId;
    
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
        return new String[] { "WT", "TB_WT_RTS_APPLICATION", "RTS_ID" };
    }
    public Long getRemarkId() {
        return remarkId;
    }
    public Long getPendingReasonId() {
        return pendingReasonId;
    }
    public String getFinalRemark() {
        return finalRemark;
    }
    public Long getServiceId() {
        return serviceId;
    }
    public String getDocumentPath() {
        return documentPath;
    }
    public void setRemarkId(Long remarkId) {
        this.remarkId = remarkId;
    }
    public void setPendingReasonId(Long pendingReasonId) {
        this.pendingReasonId = pendingReasonId;
    }
    public void setFinalRemark(String finalRemark) {
        this.finalRemark = finalRemark;
    }
    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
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
