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

@Primary @Entity
@Table(name = "TB_WT_PER_CLOSE")
public class TbPermanentlyCutOffEntity implements Serializable {

	private static final long serialVersionUID = -6766110540168141140L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "PER_ID", precision = 12, scale = 0, nullable = false)
	private Long perId;

	@Column(name = "PER_CCN_ID", precision = 12, scale = 0, nullable = false)
	private Long perCcnId;

	@Column(name = "PER_OLD_STATUS", precision = 8, scale = 0, nullable = false)
	private String perOldStatus;

	@Column(name = "PER_NEW_STATUS", precision = 8, scale = 0, nullable = false)
	private String perNewStatus;

	@Column(name = "PER_CLOSING_DATE", nullable = false)
	private Date perClosingDate;

	@Column(name = "PER_SANCTION_NUMBER", precision = 24, scale = 0, nullable = false)
	private String perSanctionNumber;

	@Column(name = "PER_SANCTION_AUTHORITY", precision = 24, scale = 0, nullable = false)
	private String perSanctionAuthority;

	@Column(name = "CREATEDAT", precision = 12, scale = 0, nullable = true)
	private Long createdAt;

	@Column(name = "CREATEDBY", precision = 12, scale = 0, nullable = true)
	private Long createdBy;

	@Column(name = "CREATEDDATETIME", nullable = true)
	private Date createdDateTime;

	@Column(name = "LASTUPDATEDAT", precision = 12, scale = 0, nullable = true)
	private Long lastUpdatedAt;

	@Column(name = "LASTUPDATEDBY", precision = 12, scale = 0, nullable = true)
	private Long lastUpdatedBy;

	@Column(name = "LASTUPDATEDDATETIME", nullable = true)
	private Date lastUpdatedDateTime;

	@Column(name = "ISDELETED", precision = 1, scale = 0, nullable = false)
	private String isDeleted;

	@Column(name = "PER_EXTRA", precision = 20, scale = 0, nullable = true)
	private String perExtra;

	@Column(name = "PER_SANCTION_DATE", nullable = false)
	private Date perSanctionDate;

	@Column(name = "OUTSTANDING_AMOUNT", precision = 12, scale = 0, nullable = true)
	private Long outstandingAmount;

	@Column(name = "REMARKS", precision = 200, scale = 0, nullable = true)
	private String remarks;

	@Column(name = "PER_LIVE_SANCTION_NUMBER", precision = 50, scale = 0, nullable = true)
	private String perLiveSanctionNumber;

	@Column(name = "PER_LIVE_SANCTION_AUTHORITY", precision = 50, scale = 0, nullable = true)
	private String perLiveSanctionAuthority;

	@Column(name = "PER_LIVE_SANCTION_DATE", nullable = true)
	private Date perLiveSanctionDate;

	@Column(name = "PER_LIVE_NEW_STATUS", precision = 50, scale = 0, nullable = true)
	private String perLiveNewStatus;

	@Column(name = "PER_CUT_STATUS")
	private String perCutStatus;
	
	@Column(name = "PER_LIVE_STATUS")
	private String perLiveCutStatus;
	
	@Column(name = "PER_APRV_STATUS")
	private String perAprvStatus;
	
	@Column(name = "PER_LIVE_APRV_STATUS")
	private String perLiveAprvStatus;
	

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
	
	

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_PER_CLOSE", "PER_ID" };
	}

}
