package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;

public class PermanentlyCutOffLiveDTO implements Serializable {

	private static final long serialVersionUID = -63971220292825918L;

	private String connectionNo;

	private Long perId;

	private Long perCcnId;

	private String perOldStatus;

	private String perNewStatus;

	private Date perClosingDate;

	private String perSanctionNumber;

	private String perSanctionAuthority;

	private Long createdAt;

	private Long createdBy;

	private Date createdDateTime;

	private Long lastUpdatedAt;

	private Long lastUpdatedBy;

	private Date lastUpdatedDateTime;

	private String isDeleted;

	private String perExtra;

	private Date perSanctionDate;

	private Long outstandingAmount;

	private String consumerName;

	private BigDecimal securityDeposit = new BigDecimal(0);
	private BigDecimal temporaryDeposit = new BigDecimal(0);
	private BigDecimal excessDeposit = new BigDecimal(0);
	private BigDecimal outstanding = new BigDecimal(0);

	private String cutDate;

	private String lastBillGeneratedUpToDate;

	private String meterStatus;

	private String remarks;

	private String bmNo;

	private Date bmBilldt;

	private double bmTotalAmount;

	private Long bmBillType;

	private String cpdMetStatusDesc;

	private String cpdGap;

	private Date bmDuedate;

	private String bmbillDispute;

	private String bmbillStat;

	private String cycleDisplays;

	private Date faToDate;

	private Date faFromDate;

	private Date cmrLstReadingDate;

	private Long cpdMetStatus;

	private Long orgId;

	private String cutOffReason;

	private String ccnStatus;

	private String perLiveSanctionNumber;

	private String perLiveSanctionAuthority;

	private Date perLiveSanctionDate;

	private String perLiveNewStatus;

	private String perCutStatus;

	private String perLiveCutStatus;

	private String perAprvStatus;

	private String perLiveAprvStatus;
	
	private Long locId;

	private Long deptId;

	private Long serviceId;

	private Long userId;
	
	private String refId;

	private String formUrl;

	private String workFlowStatus;

	private String serviceShortName;
	

	public String getConnectionNo() {
		return connectionNo;
	}

	public void setConnectionNo(String connectionNo) {
		this.connectionNo = connectionNo;
	}

	public Long getPerId() {
		return perId;
	}

	public void setPerId(Long perId) {
		this.perId = perId;
	}

	public Long getPerCcnId() {
		return perCcnId;
	}

	public void setPerCcnId(Long perCcnId) {
		this.perCcnId = perCcnId;
	}

	public String getPerOldStatus() {
		return perOldStatus;
	}

	public void setPerOldStatus(String perOldStatus) {
		this.perOldStatus = perOldStatus;
	}

	public String getPerNewStatus() {
		return perNewStatus;
	}

	public void setPerNewStatus(String perNewStatus) {
		this.perNewStatus = perNewStatus;
	}

	public Date getPerClosingDate() {
		return perClosingDate;
	}

	public void setPerClosingDate(Date perClosingDate) {
		this.perClosingDate = perClosingDate;
	}

	public String getPerSanctionNumber() {
		return perSanctionNumber;
	}

	public void setPerSanctionNumber(String perSanctionNumber) {
		this.perSanctionNumber = perSanctionNumber;
	}

	public String getPerSanctionAuthority() {
		return perSanctionAuthority;
	}

	public void setPerSanctionAuthority(String perSanctionAuthority) {
		this.perSanctionAuthority = perSanctionAuthority;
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

	public Date getCreatedDateTime() {
		return createdDateTime;
	}

	public void setCreatedDateTime(Date createdDateTime) {
		this.createdDateTime = createdDateTime;
	}

	public Long getLastUpdatedAt() {
		return lastUpdatedAt;
	}

	public void setLastUpdatedAt(Long lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}

	public Long getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(Long lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}

	public void setLastUpdatedDateTime(Date lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getPerExtra() {
		return perExtra;
	}

	public void setPerExtra(String perExtra) {
		this.perExtra = perExtra;
	}

	public Date getPerSanctionDate() {
		return perSanctionDate;
	}

	public void setPerSanctionDate(Date perSanctionDate) {
		this.perSanctionDate = perSanctionDate;
	}

	public Long getOutstandingAmount() {
		return outstandingAmount;
	}

	public void setOutstandingAmount(Long outstandingAmount) {
		this.outstandingAmount = outstandingAmount;
	}

	public String getConsumerName() {
		return consumerName;
	}

	public void setConsumerName(String consumerName) {
		this.consumerName = consumerName;
	}

	public BigDecimal getSecurityDeposit() {
		return securityDeposit;
	}

	public void setSecurityDeposit(BigDecimal securityDeposit) {
		this.securityDeposit = securityDeposit;
	}

	public BigDecimal getTemporaryDeposit() {
		return temporaryDeposit;
	}

	public void setTemporaryDeposit(BigDecimal temporaryDeposit) {
		this.temporaryDeposit = temporaryDeposit;
	}

	public BigDecimal getExcessDeposit() {
		return excessDeposit;
	}

	public void setExcessDeposit(BigDecimal excessDeposit) {
		this.excessDeposit = excessDeposit;
	}

	public BigDecimal getOutstanding() {
		return outstanding;
	}

	public void setOutstanding(BigDecimal outstanding) {
		this.outstanding = outstanding;
	}

	public String getCutDate() {
		return cutDate;
	}

	public void setCutDate(String cutDate) {
		this.cutDate = cutDate;
	}

	public String getLastBillGeneratedUpToDate() {
		return lastBillGeneratedUpToDate;
	}

	public void setLastBillGeneratedUpToDate(String lastBillGeneratedUpToDate) {
		this.lastBillGeneratedUpToDate = lastBillGeneratedUpToDate;
	}

	public String getMeterStatus() {
		return meterStatus;
	}

	public void setMeterStatus(String meterStatus) {
		this.meterStatus = meterStatus;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getBmNo() {
		return bmNo;
	}

	public void setBmNo(String bmNo) {
		this.bmNo = bmNo;
	}

	public Date getBmBilldt() {
		return bmBilldt;
	}

	public void setBmBilldt(Date bmBilldt) {
		this.bmBilldt = bmBilldt;
	}

	public double getBmTotalAmount() {
		return bmTotalAmount;
	}

	public void setBmTotalAmount(double bmTotalAmount) {
		this.bmTotalAmount = bmTotalAmount;
	}

	public Long getBmBillType() {
		return bmBillType;
	}

	public void setBmBillType(Long bmBillType) {
		this.bmBillType = bmBillType;
	}

	public String getCpdGap() {
		return cpdGap;
	}

	public void setCpdGap(String cpdGap) {
		this.cpdGap = cpdGap;
	}

	public Date getBmDuedate() {
		return bmDuedate;
	}

	public void setBmDuedate(Date bmDuedate) {
		this.bmDuedate = bmDuedate;
	}

	public String getBmbillDispute() {
		return bmbillDispute;
	}

	public void setBmbillDispute(String bmbillDispute) {
		this.bmbillDispute = bmbillDispute;
	}

	public String getBmbillStat() {
		return bmbillStat;
	}

	public void setBmbillStat(String bmbillStat) {
		this.bmbillStat = bmbillStat;
	}

	public String getCycleDisplays() {
		return cycleDisplays;
	}

	public void setCycleDisplays(String cycleDisplays) {
		this.cycleDisplays = cycleDisplays;
	}

	public Date getFaToDate() {
		return faToDate;
	}

	public void setFaToDate(Date faToDate) {
		this.faToDate = faToDate;
	}

	public Date getFaFromDate() {
		return faFromDate;
	}

	public void setFaFromDate(Date faFromDate) {
		this.faFromDate = faFromDate;
	}

	public Date getCmrLstReadingDate() {
		return cmrLstReadingDate;
	}

	public void setCmrLstReadingDate(Date cmrLstReadingDate) {
		this.cmrLstReadingDate = cmrLstReadingDate;
	}

	public String getCpdMetStatusDesc() {
		return cpdMetStatusDesc;
	}

	public void setCpdMetStatusDesc(String cpdMetStatusDesc) {
		this.cpdMetStatusDesc = cpdMetStatusDesc;
	}

	public Long getCpdMetStatus() {
		return cpdMetStatus;
	}

	public void setCpdMetStatus(Long cpdMetStatus) {
		this.cpdMetStatus = cpdMetStatus;
	}

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public String getCutOffReason() {
		return cutOffReason;
	}

	public void setCutOffReason(String cutOffReason) {
		this.cutOffReason = cutOffReason;
	}

	public String getCcnStatus() {
		return ccnStatus;
	}

	public void setCcnStatus(String ccnStatus) {
		this.ccnStatus = ccnStatus;
	}

	public String getPerLiveSanctionNumber() {
		return perLiveSanctionNumber;
	}

	public void setPerLiveSanctionNumber(String perLiveSanctionNumber) {
		this.perLiveSanctionNumber = perLiveSanctionNumber;
	}

	public String getPerLiveSanctionAuthority() {
		return perLiveSanctionAuthority;
	}

	public void setPerLiveSanctionAuthority(String perLiveSanctionAuthority) {
		this.perLiveSanctionAuthority = perLiveSanctionAuthority;
	}

	public Date getPerLiveSanctionDate() {
		return perLiveSanctionDate;
	}

	public void setPerLiveSanctionDate(Date perLiveSanctionDate) {
		this.perLiveSanctionDate = perLiveSanctionDate;
	}

	public String getPerLiveNewStatus() {
		return perLiveNewStatus;
	}

	public void setPerLiveNewStatus(String perLiveNewStatus) {
		this.perLiveNewStatus = perLiveNewStatus;
	}

	public String getPerCutStatus() {
		return perCutStatus;
	}

	public void setPerCutStatus(String perCutStatus) {
		this.perCutStatus = perCutStatus;
	}

	public String getPerLiveCutStatus() {
		return perLiveCutStatus;
	}

	public void setPerLiveCutStatus(String perLiveCutStatus) {
		this.perLiveCutStatus = perLiveCutStatus;
	}

	public String getPerAprvStatus() {
		return perAprvStatus;
	}

	public void setPerAprvStatus(String perAprvStatus) {
		this.perAprvStatus = perAprvStatus;
	}

	public String getPerLiveAprvStatus() {
		return perLiveAprvStatus;
	}

	public void setPerLiveAprvStatus(String perLiveAprvStatus) {
		this.perLiveAprvStatus = perLiveAprvStatus;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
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

	public String getServiceShortName() {
		return serviceShortName;
	}

	public void setServiceShortName(String serviceShortName) {
		this.serviceShortName = serviceShortName;
	}

	
}
