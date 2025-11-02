package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;

/**
 * @author Arun.Chavda
 *
 */
public class MeterCutOffRestorationDTO implements Serializable {

    private static final long serialVersionUID = 4864625791725539045L;

    private Long mcrId;

    private Long mmMtnid;

    private String cutResDate;

    private Long cutResRead;

    private String cutResRemark;

    private String mmCutResFlag;

    private String mmBulkEntryFlag;

    private Long plumId;

    private Long csIdn;

    private String mmWtSupply;

    private String mmEntryFlag;

    private String mmPorted;

    private String remark;

    private Long orgId;

    private Long userId;

    private int langId;

    private Date lmodDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private Long meterStatus;

    private String connectionNo;

    private String meterNo;

    private String ownership;

    private String cutOffDate;

    private String approvedBy;

    private String meterBillingFlag;

    private String meteredFlag;
    
    private Long meterCutOffReason;
    
    private Long meterCutOffReading;
    
    private Integer locId;
    
    private String sanctionNumber;
    
    private String urlParam;
    
    private String cutOffRestoreCode;
    
    private String aprvFlag;

    private Long meterId;
    
    private String restoreAprvFlag;
    
    private String cutOffReasonDesc;
    
    private String crStatus;
    
    private Long meterCutId;
    
    private String newMeterflag;
    
    private Long meterRestoreReason;
    
    private String meterRestoreReasonDesc;
    
    private Long cutReasonAqId;
    
    private Date meterCutOffDate;
    
    private Date meterRestoreDate;
    
    private Date beforeDate;
    
    private Date afterDate;
    
    private String cutRestoreStatus;
    
    private List<DocumentDetailsVO> documentList;
    
    private String cutOffEditApplicationId;
    
    private String restoreEditReffId;
    
    private Long serviceId;
    
    private Long deptId;
    
    private Long cutAprvId;
    
    private Long restId;
    
    private Long restAprvId;
    
    private String decision;
    
    private String documents;
    
    private String docByteCode;
    
    private String docs;
    
    private String cutUpdatedIp;
    
    private Integer updatedAt;
    
    private Integer updateBy;
    
    private String firstRemark;
    
    private String workFlowStatus;
    
    private List<String> remarks = new ArrayList<>();
    private List<String> userDecision = new ArrayList<>();
    private List<String> remarkDate = new ArrayList<>();
    private List<String> remarkBy = new ArrayList<>();
    
    /*new field added for New  Meter--Start */
    private String mmMtrNo;
    private Long mmMeterSizeId;
    private String mmMtrMake;
    private String mmOwnership;
    private Long mmMtrCost;
    private Integer mmMaxReading;
    private String mmEditFlag;
    private Long consumerMeterId;
    private String consumerName;
    private String tarrifCategory;
    private String  consumerMeterSize;
    private String isDeleted;
    /*new field added for New  Meter--End */
    
    private Long manufacturingYearId;
    
    /**
     * @return the mcrId
     */
    public Long getMcrId() {
        return mcrId;
    }

    /**
     * @param mcrId the mcrId to set
     */
    public void setMcrId(final Long mcrId) {
        this.mcrId = mcrId;
    }

    /**
     * @return the mmMtnid
     */
    public Long getMmMtnid() {
        return mmMtnid;
    }

    /**
     * @param mmMtnid the mmMtnid to set
     */
    public void setMmMtnid(final Long mmMtnid) {
        this.mmMtnid = mmMtnid;
    }

    /**
     * @return the mmCutResFlag
     */
    public String getMmCutResFlag() {
        return mmCutResFlag;
    }

    /**
     * @param mmCutResFlag the mmCutResFlag to set
     */
    public void setMmCutResFlag(final String mmCutResFlag) {
        this.mmCutResFlag = mmCutResFlag;
    }

    /**
     * @return the mmBulkEntryFlag
     */
    public String getMmBulkEntryFlag() {
        return mmBulkEntryFlag;
    }

    /**
     * @param mmBulkEntryFlag the mmBulkEntryFlag to set
     */
    public void setMmBulkEntryFlag(final String mmBulkEntryFlag) {
        this.mmBulkEntryFlag = mmBulkEntryFlag;
    }

    /**
     * @return the plumId
     */
    public Long getPlumId() {
        return plumId;
    }

    /**
     * @param plumId the plumId to set
     */
    public void setPlumId(final Long plumId) {
        this.plumId = plumId;
    }

    /**
     * @return the csIdn
     */
    public Long getCsIdn() {
        return csIdn;
    }

    /**
     * @param csIdn the csIdn to set
     */
    public void setCsIdn(final Long csIdn) {
        this.csIdn = csIdn;
    }

    /**
     * @return the mmWtSupply
     */
    public String getMmWtSupply() {
        return mmWtSupply;
    }

    /**
     * @param mmWtSupply the mmWtSupply to set
     */
    public void setMmWtSupply(final String mmWtSupply) {
        this.mmWtSupply = mmWtSupply;
    }

    /**
     * @return the mmEntryFlag
     */
    public String getMmEntryFlag() {
        return mmEntryFlag;
    }

    /**
     * @param mmEntryFlag the mmEntryFlag to set
     */
    public void setMmEntryFlag(final String mmEntryFlag) {
        this.mmEntryFlag = mmEntryFlag;
    }

    /**
     * @return the mmPorted
     */
    public String getMmPorted() {
        return mmPorted;
    }

    /**
     * @param mmPorted the mmPorted to set
     */
    public void setMmPorted(final String mmPorted) {
        this.mmPorted = mmPorted;
    }

    /**
     * @return the remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * @param remark the remark to set
     */
    public void setRemark(final String remark) {
        this.remark = remark;
    }

    /**
     * @return the orgId
     */
    public Long getOrgId() {
        return orgId;
    }

    /**
     * @param orgId the orgId to set
     */
    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    /**
     * @return the userId
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * @param userId the userId to set
     */
    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    /**
     * @return the langId
     */
    public int getLangId() {
        return langId;
    }

    /**
     * @param langId the langId to set
     */
    public void setLangId(final int langId) {
        this.langId = langId;
    }

    /**
     * @return the lmodDate
     */
    public Date getLmodDate() {
        return lmodDate;
    }

    /**
     * @param lmodDate the lmodDate to set
     */
    public void setLmodDate(final Date lmodDate) {
        this.lmodDate = lmodDate;
    }

    /**
     * @return the updatedBy
     */
    public Long getUpdatedBy() {
        return updatedBy;
    }

    /**
     * @param updatedBy the updatedBy to set
     */
    public void setUpdatedBy(final Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    /**
     * @return the updatedDate
     */
    public Date getUpdatedDate() {
        return updatedDate;
    }

    /**
     * @param updatedDate the updatedDate to set
     */
    public void setUpdatedDate(final Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    /**
     * @return the lgIpMac
     */
    public String getLgIpMac() {
        return lgIpMac;
    }

    /**
     * @param lgIpMac the lgIpMac to set
     */
    public void setLgIpMac(final String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    /**
     * @return the lgIpMacUpd
     */
    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    /**
     * @param lgIpMacUpd the lgIpMacUpd to set
     */
    public void setLgIpMacUpd(final String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public Long getMeterStatus() {
        return meterStatus;
    }

    public void setMeterStatus(final Long meterStatus) {
        this.meterStatus = meterStatus;
    }

    public String getConnectionNo() {
        return connectionNo;
    }

    public void setConnectionNo(final String connectionNo) {
        this.connectionNo = connectionNo;
    }

    public String getCutResDate() {
        return cutResDate;
    }

    public void setCutResDate(final String cutResDate) {
        this.cutResDate = cutResDate;
    }

	public Long getCutResRead() {
		return cutResRead;
	}

	public void setCutResRead(Long cutResRead) {
		this.cutResRead = cutResRead;
	}

	public String getCutResRemark() {
        return cutResRemark;
    }

    public void setCutResRemark(final String cutResRemark) {
        this.cutResRemark = cutResRemark;
    }

    public String getMeterNo() {
        return meterNo;
    }

    public void setMeterNo(final String meterNo) {
        this.meterNo = meterNo;
    }

    public String getOwnership() {
        return ownership;
    }

    public void setOwnership(final String ownership) {
        this.ownership = ownership;
    }

    /**
     * @return the cutOffDate
     */
    public String getCutOffDate() {
        return cutOffDate;
    }

    /**
     * @param cutOffDate the cutOffDate to set
     */
    public void setCutOffDate(final String cutOffDate) {
        this.cutOffDate = cutOffDate;
    }

    /**
     * @return the approvedBy
     */
    public String getApprovedBy() {
        return approvedBy;
    }

    /**
     * @param approvedBy the approvedBy to set
     */
    public void setApprovedBy(final String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public String getMeterBillingFlag() {
        return meterBillingFlag;
    }

    public void setMeterBillingFlag(final String meterBillingFlag) {
        this.meterBillingFlag = meterBillingFlag;
    }

    /**
     * @return the meteredFlag
     */
    public String getMeteredFlag() {
        return meteredFlag;
    }

    /**
     * @param meteredFlag the meteredFlag to set
     */
    public void setMeteredFlag(final String meteredFlag) {
        this.meteredFlag = meteredFlag;
    }

	public Long getMeterCutOffReason() {
		return meterCutOffReason;
	}

	public void setMeterCutOffReason(Long meterCutOffReason) {
		this.meterCutOffReason = meterCutOffReason;
	}
	
	public Long getMeterCutOffReading() {
		return meterCutOffReading;
	}

	public void setMeterCutOffReading(Long meterCutOffReading) {
		this.meterCutOffReading = meterCutOffReading;
	}

	public Integer getLocId() {
		return locId;
	}

	public void setLocId(Integer locId) {
		this.locId = locId;
	}

	public String getSanctionNumber() {
		return sanctionNumber;
	}

	public void setSanctionNumber(String sanctionNumber) {
		this.sanctionNumber = sanctionNumber;
	}

	public String getUrlParam() {
		return urlParam;
	}

	public void setUrlParam(String urlParam) {
		this.urlParam = urlParam;
	}

	

	public String getCutOffRestoreCode() {
		return cutOffRestoreCode;
	}

	public void setCutOffRestoreCode(String cutOffRestoreCode) {
		this.cutOffRestoreCode = cutOffRestoreCode;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public Long getMeterId() {
		return meterId;
	}

	public void setMeterId(Long meterId) {
		this.meterId = meterId;
	}

	public String getRestoreAprvFlag() {
		return restoreAprvFlag;
	}

	public void setRestoreAprvFlag(String restoreAprvFlag) {
		this.restoreAprvFlag = restoreAprvFlag;
	}

	public String getCutOffReasonDesc() {
		return cutOffReasonDesc;
	}

	public void setCutOffReasonDesc(String cutOffReasonDesc) {
		this.cutOffReasonDesc = cutOffReasonDesc;
	}

	public String getCrStatus() {
		return crStatus;
	}

	public void setCrStatus(String crStatus) {
		this.crStatus = crStatus;
	}

	public Long getMeterCutId() {
		return meterCutId;
	}

	public void setMeterCutId(Long meterCutId) {
		this.meterCutId = meterCutId;
	}

	public String getNewMeterflag() {
		return newMeterflag;
	}

	public void setNewMeterflag(String newMeterflag) {
		this.newMeterflag = newMeterflag;
	}

	public Long getMeterRestoreReason() {
		return meterRestoreReason;
	}

	public void setMeterRestoreReason(Long meterRestoreReason) {
		this.meterRestoreReason = meterRestoreReason;
	}

	public String getMeterRestoreReasonDesc() {
		return meterRestoreReasonDesc;
	}

	public void setMeterRestoreReasonDesc(String meterRestoreReasonDesc) {
		this.meterRestoreReasonDesc = meterRestoreReasonDesc;
	}

	public Long getCutReasonAqId() {
		return cutReasonAqId;
	}

	public void setCutReasonAqId(Long cutReasonAqId) {
		this.cutReasonAqId = cutReasonAqId;
	}



	public Date getMeterCutOffDate() {
		return meterCutOffDate;
	}

	public void setMeterCutOffDate(Date meterCutOffDate) {
		this.meterCutOffDate = meterCutOffDate;
	}

	public Date getMeterRestoreDate() {
		return meterRestoreDate;
	}

	public void setMeterRestoreDate(Date meterRestoreDate) {
		this.meterRestoreDate = meterRestoreDate;
	}

	public Date getBeforeDate() {
		return beforeDate;
	}

	public void setBeforeDate(Date beforeDate) {
		this.beforeDate = beforeDate;
	}

	public Date getAfterDate() {
		return afterDate;
	}

	public void setAfterDate(Date afterDate) {
		this.afterDate = afterDate;
	}

	public String getCutRestoreStatus() {
		return cutRestoreStatus;
	}

	public void setCutRestoreStatus(String cutRestoreStatus) {
		this.cutRestoreStatus = cutRestoreStatus;
	}

	public List<DocumentDetailsVO> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<DocumentDetailsVO> documentList) {
		this.documentList = documentList;
	}

	public String getCutOffEditApplicationId() {
		return cutOffEditApplicationId;
	}

	public void setCutOffEditApplicationId(String cutOffEditApplicationId) {
		this.cutOffEditApplicationId = cutOffEditApplicationId;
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

	public Long getCutAprvId() {
		return cutAprvId;
	}

	public void setCutAprvId(Long cutAprvId) {
		this.cutAprvId = cutAprvId;
	}

	public Long getRestId() {
		return restId;
	}

	public void setRestId(Long restId) {
		this.restId = restId;
	}

	public String getRestoreEditReffId() {
		return restoreEditReffId;
	}

	public void setRestoreEditReffId(String restoreEditReffId) {
		this.restoreEditReffId = restoreEditReffId;
	}

	public Long getRestAprvId() {
		return restAprvId;
	}

	public void setRestAprvId(Long restAprvId) {
		this.restAprvId = restAprvId;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}

	public String getDocuments() {
		return documents;
	}

	public void setDocuments(String documents) {
		this.documents = documents;
	}

	public String getDocByteCode() {
		return docByteCode;
	}

	public void setDocByteCode(String docByteCode) {
		this.docByteCode = docByteCode;
	}

	public String getDocs() {
		return docs;
	}

	public void setDocs(String docs) {
		this.docs = docs;
	}

	public String getCutUpdatedIp() {
		return cutUpdatedIp;
	}

	public void setCutUpdatedIp(String cutUpdatedIp) {
		this.cutUpdatedIp = cutUpdatedIp;
	}
	public Integer getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Integer updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Integer getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(Integer updateBy) {
		this.updateBy = updateBy;
	}

	public String getFirstRemark() {
		return firstRemark;
	}

	public void setFirstRemark(String firstRemark) {
		this.firstRemark = firstRemark;
	}

	public String getWorkFlowStatus() {
		return workFlowStatus;
	}

	public void setWorkFlowStatus(String workFlowStatus) {
		this.workFlowStatus = workFlowStatus;
	}

	public List<String> getRemarks() {
		return remarks;
	}

	public void setRemarks(List<String> remarks) {
		this.remarks = remarks;
	}

	public List<String> getUserDecision() {
		return userDecision;
	}

	public void setUserDecision(List<String> userDecision) {
		this.userDecision = userDecision;
	}

	public List<String> getRemarkDate() {
		return remarkDate;
	}

	public void setRemarkDate(List<String> remarkDate) {
		this.remarkDate = remarkDate;
	}

	public List<String> getRemarkBy() {
		return remarkBy;
	}

	public void setRemarkBy(List<String> remarkBy) {
		this.remarkBy = remarkBy;
	}

	public String getMmMtrNo() {
		return mmMtrNo;
	}

	public void setMmMtrNo(String mmMtrNo) {
		this.mmMtrNo = mmMtrNo;
	}

	public Long getMmMeterSizeId() {
		return mmMeterSizeId;
	}

	public void setMmMeterSizeId(Long mmMeterSizeId) {
		this.mmMeterSizeId = mmMeterSizeId;
	}



	public String getMmMtrMake() {
		return mmMtrMake;
	}

	public void setMmMtrMake(String mmMtrMake) {
		this.mmMtrMake = mmMtrMake;
	}


	public String getMmOwnership() {
		return mmOwnership;
	}

	public void setMmOwnership(String mmOwnership) {
		this.mmOwnership = mmOwnership;
	}

	public Long getMmMtrCost() {
		return mmMtrCost;
	}

	public void setMmMtrCost(Long mmMtrCost) {
		this.mmMtrCost = mmMtrCost;
	}

	public Integer getMmMaxReading() {
		return mmMaxReading;
	}

	public void setMmMaxReading(Integer mmMaxReading) {
		this.mmMaxReading = mmMaxReading;
	}

	public String getMmEditFlag() {
		return mmEditFlag;
	}

	public void setMmEditFlag(String mmEditFlag) {
		this.mmEditFlag = mmEditFlag;
	}

	public Long getConsumerMeterId() {
		return consumerMeterId;
	}

	public void setConsumerMeterId(Long consumerMeterId) {
		this.consumerMeterId = consumerMeterId;
	}

	public String getConsumerName() {
		return consumerName;
	}

	public void setConsumerName(String consumerName) {
		this.consumerName = consumerName;
	}

	public String getTarrifCategory() {
		return tarrifCategory;
	}

	public void setTarrifCategory(String tarrifCategory) {
		this.tarrifCategory = tarrifCategory;
	}

	public String getConsumerMeterSize() {
		return consumerMeterSize;
	}

	public void setConsumerMeterSize(String consumerMeterSize) {
		this.consumerMeterSize = consumerMeterSize;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Long getManufacturingYearId() {
		return manufacturingYearId;
	}

	public void setManufacturingYearId(Long manufacturingYearId) {
		this.manufacturingYearId = manufacturingYearId;
	}
	
	 
}
