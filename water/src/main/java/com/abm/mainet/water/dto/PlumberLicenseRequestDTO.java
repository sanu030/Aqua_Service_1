package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.integration.dms.dto.CFCAttachmentsDTO;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;

@Primary
public class PlumberLicenseRequestDTO implements Serializable {

    private static final long serialVersionUID = -6658412878000776494L;

    private Long plumberId; 
    private String plumberLicenceNo;
    private String plumberFName;
    private String plumberMName;
    private String plumberLName;
    private String plumberFullName;
    private Date plumAppDate;
    private Long plumSex;
    private String plumDOB;
    private String plumContactPersonName;
    private String plumLicIssueFlag;
    private String plumLicIssueDate;
    private Date plumLicFromDate;
    private Date plumLicToDate;
    private Long userId;
    private Long langId;
    private Date lmoddate;
    private Long updatedBy;
    private Date updatedDate;
    private String plumInterviewRemark;
    private String plumInterviewClr;
    private String plumLicType;
    private String plumFatherName;
    private String plumContactNo;
    private String plumCpdTitle;
    private String plumAddress;
    private Date plumInterviewDate;
    private String plumOldLicNo;
    private String ported;
    private String lgIpMac;
    private String lgIpMacUpd;
    private String plumEntryFlag;
    private List<String> fileList;
    private Long applicationId;
    private Long serviceId;
    private List<String> fileCheckList;
    private List<DocumentDetailsVO> documentList;
    private String plumberImage;
    private Long orgId;
    private Long deptId;
    private int uploadedDocSize;
    private ApplicantDetailDTO applicant;
    private List<PlumberQualificationDTO> plumberQualificationDTOList = new ArrayList<>(0);
    private List<PlumberExperienceDTO> plumberExperienceDTOList;
    private String imageByteCode;
    private double amount;
    private Date plumRenewFromDate;
    private Date plumRenewToDate;

    private String receiptNo;

    private Long applicantTitle;

    private String emailId;

    private String flatBuildingNo;
    private String buildingName;
    private String roadName;
    private String blockName;
    private String areaName;
    private String villageTownSub;
    private Long pinCode;
    private String aadharNo;
    private String panNum;
    private String plumGender;
    private String flag;
    private String plumImage;
    private boolean dupStatus;
    private boolean loiStatus;
    private String formUrl;
    private String desgName;
    private String refNum;
    
    private boolean isDefaulter;
   
    private Long plumRnId;
    
    private byte[] bytes;
    
    private List<CFCAttachmentsDTO> uploadedDocumentList = new ArrayList<>();
    
    private String renewalFlag;
    
    private String isRenewalDateFlag;
	
	private String consultantNo;
    
	private Long receiptId;
	
	private String tenant;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Long getPlumberId() {
        return plumberId;
    }

    public void setPlumberId(final Long plumberId) {
        this.plumberId = plumberId;
    }

    public String getPlumberLicenceNo() {
        return plumberLicenceNo;
    }

    public void setPlumberLicenceNo(final String plumberLicenceNo) {
        this.plumberLicenceNo = plumberLicenceNo;
    }

    public String getPlumberFName() {
        return plumberFName;
    }

    public void setPlumberFName(final String plumberFName) {
        this.plumberFName = plumberFName;
    }

    public String getPlumberMName() {
        return plumberMName;
    }

    public void setPlumberMName(final String plumberMName) {
        this.plumberMName = plumberMName;
    }

    public String getPlumberLName() {
        return plumberLName;
    }

    public void setPlumberLName(final String plumberLName) {
        this.plumberLName = plumberLName;
    }

    public String getPlumberFullName() {
        return plumberFullName;
    }

    public void setPlumberFullName(final String plumberFullName) {
        this.plumberFullName = plumberFullName;
    }

    public Date getPlumAppDate() {
        return plumAppDate;
    }

    public void setPlumAppDate(final Date plumAppDate) {
        this.plumAppDate = plumAppDate;
    }

    public Long getPlumSex() {
        return plumSex;
    }

    public void setPlumSex(Long plumSex) {
        this.plumSex = plumSex;
    }

    public String getPlumDOB() {
        return plumDOB;
    }

    public void setPlumDOB(final String plumDOB) {
        this.plumDOB = plumDOB;
    }

    public String getPlumContactPersonName() {
        return plumContactPersonName;
    }

    public void setPlumContactPersonName(final String plumContactPersonName) {
        this.plumContactPersonName = plumContactPersonName;
    }

    public String getPlumLicIssueFlag() {
        return plumLicIssueFlag;
    }

    public void setPlumLicIssueFlag(final String plumLicIssueFlag) {
        this.plumLicIssueFlag = plumLicIssueFlag;
    }

    public String getPlumLicIssueDate() {
        return plumLicIssueDate;
    }

    public void setPlumLicIssueDate(final String plumLicIssueDate) {
        this.plumLicIssueDate = plumLicIssueDate;
    }

    public Date getPlumLicFromDate() {
        return plumLicFromDate;
    }

    public void setPlumLicFromDate(final Date plumLicFromDate) {
        this.plumLicFromDate = plumLicFromDate;
    }

    public Date getPlumLicToDate() {
        return plumLicToDate;
    }

    public void setPlumLicToDate(final Date plumLicToDate) {
        this.plumLicToDate = plumLicToDate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(final Long langId) {
        this.langId = langId;
    }

    public Date getLmoddate() {
        return lmoddate;
    }

    public void setLmoddate(final Date lmoddate) {
        this.lmoddate = lmoddate;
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

    public String getPlumInterviewRemark() {
        return plumInterviewRemark;
    }

    public void setPlumInterviewRemark(final String plumInterviewRemark) {
        this.plumInterviewRemark = plumInterviewRemark;
    }

    public String getPlumInterviewClr() {
        return plumInterviewClr;
    }

    public void setPlumInterviewClr(final String plumInterviewClr) {
        this.plumInterviewClr = plumInterviewClr;
    }

    public String getPlumLicType() {
        return plumLicType;
    }

    public void setPlumLicType(final String plumLicType) {
        this.plumLicType = plumLicType;
    }

    public String getPlumFatherName() {
        return plumFatherName;
    }

    public void setPlumFatherName(final String plumFatherName) {
        this.plumFatherName = plumFatherName;
    }

    public String getPlumContactNo() {
        return plumContactNo;
    }

    public void setPlumContactNo(final String plumContactNo) {
        this.plumContactNo = plumContactNo;
    }

    public String getPlumCpdTitle() {
        return plumCpdTitle;
    }

    public void setPlumCpdTitle(final String plumCpdTitle) {
        this.plumCpdTitle = plumCpdTitle;
    }

    public String getPlumAddress() {
        return plumAddress;
    }

    public void setPlumAddress(final String plumAddress) {
        this.plumAddress = plumAddress;
    }

    public Date getPlumInterviewDate() {
        return plumInterviewDate;
    }

    public void setPlumInterviewDate(final Date plumInterviewDate) {
        this.plumInterviewDate = plumInterviewDate;
    }

    public String getPlumOldLicNo() {
        return plumOldLicNo;
    }

    public void setPlumOldLicNo(final String plumOldLicNo) {
        this.plumOldLicNo = plumOldLicNo;
    }

    public String getPorted() {
        return ported;
    }

    public void setPorted(final String ported) {
        this.ported = ported;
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

    public String getPlumEntryFlag() {
        return plumEntryFlag;
    }

    public void setPlumEntryFlag(final String plumEntryFlag) {
        this.plumEntryFlag = plumEntryFlag;
    }

    public List<String> getFileList() {
        return fileList;
    }

    public void setFileList(final List<String> fileList) {
        this.fileList = fileList;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    public List<String> getFileCheckList() {
        return fileCheckList;
    }

    public void setFileCheckList(final List<String> fileCheckList) {
        this.fileCheckList = fileCheckList;
    }

    public List<DocumentDetailsVO> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(final List<DocumentDetailsVO> documentList) {
        this.documentList = documentList;
    }

    public String getPlumberImage() {
        return plumberImage;
    }

    public void setPlumberImage(final String plumberImage) {
        this.plumberImage = plumberImage;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    public int getUploadedDocSize() {
        return uploadedDocSize;
    }

    public void setUploadedDocSize(final int uploadedDocSize) {
        this.uploadedDocSize = uploadedDocSize;
    }

    public ApplicantDetailDTO getApplicant() {
        return applicant;
    }

    public void setApplicant(final ApplicantDetailDTO applicant) {
        this.applicant = applicant;
    }

    public List<PlumberExperienceDTO> getPlumberExperienceDTOList() {
        return plumberExperienceDTOList;
    }

    public void setPlumberExperienceDTOList(final List<PlumberExperienceDTO> plumberExperienceDTOList) {
        this.plumberExperienceDTOList = plumberExperienceDTOList;
    }

    public String getImageByteCode() {
        return imageByteCode;
    }

    public void setImageByteCode(final String imageByteCode) {
        this.imageByteCode = imageByteCode;
    }

    public String getPlumImage() {
        return plumImage;
    }

    public void setPlumImage(String plumImage) {
        this.plumImage = plumImage;
    }

    public Long getApplicantTitle() {
        return applicantTitle;
    }

    public void setApplicantTitle(Long applicantTitle) {
        this.applicantTitle = applicantTitle;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getFlatBuildingNo() {
        return flatBuildingNo;
    }

    public void setFlatBuildingNo(String flatBuildingNo) {
        this.flatBuildingNo = flatBuildingNo;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getRoadName() {
        return roadName;
    }

    public void setRoadName(String roadName) {
        this.roadName = roadName;
    }

    public String getBlockName() {
        return blockName;
    }

    public void setBlockName(String blockName) {
        this.blockName = blockName;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getVillageTownSub() {
        return villageTownSub;
    }

    public void setVillageTownSub(String villageTownSub) {
        this.villageTownSub = villageTownSub;
    }

    public Long getPinCode() {
        return pinCode;
    }

    public void setPinCode(Long pinCode) {
        this.pinCode = pinCode;
    }

    public String getAadharNo() {
        return aadharNo;
    }

    public void setAadharNo(String aadharNo) {
        this.aadharNo = aadharNo;
    }

    public String getPanNum() {
        return panNum;
    }

    public void setPanNum(String panNum) {
        this.panNum = panNum;
    }

    public String getPlumGender() {
        return plumGender;
    }

    public void setPlumGender(String plumGender) {
        this.plumGender = plumGender;
    }

    public List<PlumberQualificationDTO> getPlumberQualificationDTOList() {
        return plumberQualificationDTOList;
    }

    public void setPlumberQualificationDTOList(List<PlumberQualificationDTO> plumberQualificationDTOList) {
        this.plumberQualificationDTOList = plumberQualificationDTOList;
    }



    public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public Date getPlumRenewFromDate() {
        return plumRenewFromDate;
    }

    public void setPlumRenewFromDate(Date plumRenewFromDate) {
        this.plumRenewFromDate = plumRenewFromDate;
    }

    public Date getPlumRenewToDate() {
        return plumRenewToDate;
    }

    public void setPlumRenewToDate(Date plumRenewToDate) {
        this.plumRenewToDate = plumRenewToDate;
    }

    public boolean isDupStatus() {
        return dupStatus;
    }

    public void setDupStatus(boolean dupStatus) {
        this.dupStatus = dupStatus;
    }

    public boolean isLoiStatus() {
        return loiStatus;
    }

    public void setLoiStatus(boolean loiStatus) {
        this.loiStatus = loiStatus;
    }

    public String getFormUrl() {
        return formUrl;
    }

    public void setFormUrl(String formUrl) {
        this.formUrl = formUrl;
    }

    public String getDesgName() {
        return desgName;
    }

    public void setDesgName(String desgName) {
        this.desgName = desgName;
    }



	public List<CFCAttachmentsDTO> getUploadedDocumentList() {
		return uploadedDocumentList;
	}

	public void setUploadedDocumentList(List<CFCAttachmentsDTO> uploadedDocumentList) {
		this.uploadedDocumentList = uploadedDocumentList;
	}

	public String getRefNum() {
		return refNum;
	}

	public void setRefNum(String refNum) {
		this.refNum = refNum;
	}

	public boolean isDefaulter() {
		return isDefaulter;
	}

	public void setDefaulter(boolean isDefaulter) {
		this.isDefaulter = isDefaulter;
	}

	public byte[] getBytes() {
		return bytes;
	}

	public void setBytes(byte[] bytes) {
		this.bytes = bytes;
	}

	public String getRenewalFlag() {
		return renewalFlag;
	}

	public void setRenewalFlag(String renewalFlag) {
		this.renewalFlag = renewalFlag;
	}

	public String getIsRenewalDateFlag() {
		return isRenewalDateFlag;
	}

	public void setIsRenewalDateFlag(String isRenewalDateFlag) {
		this.isRenewalDateFlag = isRenewalDateFlag;
	}

	public Long getPlumRnId() {
		return plumRnId;
	}

	public void setPlumRnId(Long plumRnId) {
		this.plumRnId = plumRnId;
	}
	
	public String getConsultantNo() {
		return consultantNo;
	}

	public void setConsultantNo(String consultantNo) {
		this.consultantNo = consultantNo;
	}

	public Long getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(Long receiptId) {
		this.receiptId = receiptId;
	}

	public String getTenant() {
		return tenant;
	}

	public void setTenant(String tenant) {
		this.tenant = tenant;
	}
	
	

}
