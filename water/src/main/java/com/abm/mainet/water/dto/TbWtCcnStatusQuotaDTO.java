package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;

public class TbWtCcnStatusQuotaDTO implements Serializable {

	private static final long serialVersionUID = 4352889054206885176L;

	private Long ccnStatusQuotaId;

	private Long csId;
	
	private Long csCcnIdnId;

	private String csCcn;

	private String csCcnStatus;

	private String oldCsCcnStatus;

	private Long csQuotaKl;

	private Long oldCsQuotaKl;

	private String statusQuotaFlag;

	private String isDeleted;

	private String aprvFlag;

	private Long aprvBy;

	private Date aprvDt;

	private Long createdAt;

	private Long createdBy;

	private Date createDateTime;

	private Long locId;

	private Long orgId;

	private Long deptId;

	private Long serviceId;

	private Long userId;
	
	private String refId;

	private String formUrl;

	private String workFlowStatus;

	private String serviceShortName;
	
	private Long sectionId;
	
	 private List<DocumentDetailsVO> documentList;
	 
	 private int langId;
	
	
	public Long getSectionId() {
		return sectionId;
	}

	public void setSectionId(Long sectionId) {
		this.sectionId = sectionId;
	}

	public String getServiceShortName() {
		return serviceShortName;
	}

	public void setServiceShortName(String serviceShortName) {
		this.serviceShortName = serviceShortName;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public Long getDeptId() {
		return deptId;
	}

	public void setDeptId(Long deptId) {
		this.deptId = deptId;
	}

	public Long getServiceId() {
		return serviceId;
	}

	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getCcnStatusQuotaId() {
		return ccnStatusQuotaId;
	}

	public void setCcnStatusQuotaId(Long ccnStatusQuotaId) {
		this.ccnStatusQuotaId = ccnStatusQuotaId;
	}

	public Long getCsId() {
		return csId;
	}

	public void setCsId(Long csId) {
		this.csId = csId;
	}

	public String getCsCcn() {
		return csCcn;
	}

	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}

	public String getCsCcnStatus() {
		return csCcnStatus;
	}

	public void setCsCcnStatus(String csCcnStatus) {
		this.csCcnStatus = csCcnStatus;
	}

	public String getOldCsCcnStatus() {
		return oldCsCcnStatus;
	}

	public void setOldCsCcnStatus(String oldCsCcnStatus) {
		this.oldCsCcnStatus = oldCsCcnStatus;
	}

	public Long getCsQuotaKl() {
		return csQuotaKl;
	}

	public void setCsQuotaKl(Long csQuotaKl) {
		this.csQuotaKl = csQuotaKl;
	}

	public Long getOldCsQuotaKl() {
		return oldCsQuotaKl;
	}

	public void setOldCsQuotaKl(Long oldCsQuotaKl) {
		this.oldCsQuotaKl = oldCsQuotaKl;
	}

	public String getStatusQuotaFlag() {
		return statusQuotaFlag;
	}

	public void setStatusQuotaFlag(String statusQuotaFlag) {
		this.statusQuotaFlag = statusQuotaFlag;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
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

	public Long getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreateDateTime() {
		return createDateTime;
	}

	public void setCreateDateTime(Date createDateTime) {
		this.createDateTime = createDateTime;
	}

	public String getRefId() {
		return refId;
	}

	public void setRefId(String refId) {
		this.refId = refId;
	}

	public String getFormUrl() {
		return formUrl;
	}

	public void setFormUrl(String formUrl) {
		this.formUrl = formUrl;
	}

	public String getWorkFlowStatus() {
		return workFlowStatus;
	}

	public void setWorkFlowStatus(String workFlowStatus) {
		this.workFlowStatus = workFlowStatus;
	}

	public Long getCsCcnIdnId() {
		return csCcnIdnId;
	}

	public void setCsCcnIdnId(Long csCcnIdnId) {
		this.csCcnIdnId = csCcnIdnId;
	}

	public List<DocumentDetailsVO> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<DocumentDetailsVO> documentList) {
		this.documentList = documentList;
	}

	public int getLangId() {
		return langId;
	}

	public void setLangId(int langId) {
		this.langId = langId;
	}
	
	
	

}
