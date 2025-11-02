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
@Table(name = "TB_WT_CCN_CUTOFF_APRV")
public class TbWaterCutOffEntityApprove implements Serializable {
	/**
	 * @author Manish.Chaurasiya
	 *
	 */
	private static final long serialVersionUID = -8978600289240478470L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")

	@Column(name = "CUT_APRV_ID" + "", precision = 12, scale = 0, nullable = false)
	private Long cutAprvId;

	@Column(name = "CUT_ID", precision = 12, scale = 0, nullable = false)
	private Long cutId;

	@Column(name = "CUT_CCN_ID", precision = 12, scale = 0, nullable = false)
	private Long cutCcnId;

	@Column(name = "CUT_METER_ID", precision = 12, scale = 0, nullable = true)
	private Long cutMeterId;

	@Column(name = "CUT_REASON_AQ8_ID", precision = 12, scale = 0, nullable = true)
	private Long cutReasonAqId;

	@Column(name = "CUT_CUTOFF_RDG", precision = 12, scale = 0, nullable = true)
	private Long cutCutOffRdg;

	@Column(name = "CUT_CUTOFF_DATE", nullable = true)
	private Date cutCutoffDate;

	@Column(name = "CUT_SANCTION_N", length = 50, nullable = true)
	private String cutSanctionN;

	@Column(name = "CREATEDAT", length = 11, nullable = true)
	private Integer createdAt;

	@Column(name = "CREATEDBY", length = 11, nullable = true)
	private Integer createdBy;

	@Column(name = "CREATEDDATETIME", nullable = true)
	private Date createdDateTime;

	@Column(name = "LASTUPDATEDAT", length = 11, nullable = true)
	private Integer lastUpdatedAt;

	@Column(name = "LASTUPDATEDBY", length = 11, nullable = true)
	private Integer lastUpdatedBy;

	@Column(name = "LASTUPDATEDDATETIME", nullable = true)
	private Date lastUpdateDateTime;

	@Column(name = "ISDELETED", length = 1, nullable = true)
	private String IsDeleted;

	@Column(name = "CUT_STATUS", length = 1, nullable = true)
	private String cutStatus;

	@Column(name = "CUT_CREATEDAT_MAC", length = 20, nullable = true)
	private String cutCreatedAtMac;

	@Column(name = "CUT_UPDATEDAT_MAC", length = 20, nullable = true)
	private String cutUpdatedAtMac;

	@Column(name = "CUT_CREATEDAT_IP", length = 20, nullable = true)
	private String cutCreatedAtIp;

	@Column(name = "CUT_UPDATEDAT_IP", length = 20, nullable = true)
	private String cutUpdatedAtIp;

	@Column(name = "APRV_FLAG", length = 1, nullable = true)
	private String aprvFlag;

	@Column(name = "APRVDT", nullable = true)
	private Date aprvDt;

	@Column(name = "APRVBY", length = 11, nullable = true)
	private Integer aprvBy;
	
	@Column(name = "CUT_TYPE", length = 1, nullable = true)
	private String cutType;
	

	public String getCutType() {
		return cutType;
	}

	public void setCutType(String cutType) {
		this.cutType = cutType;
	}

	public Long getCutAprvId() {
		return cutAprvId;
	}

	public void setCutAprvId(Long cutAprvId) {
		this.cutAprvId = cutAprvId;
	}
	public Long getCutId() {
		return cutId;
	}

	public void setCutId(Long cutId) {
		this.cutId = cutId;
	}

	public Long getCutCcnId() {
		return cutCcnId;
	}

	public void setCutCcnId(Long cutCcnId) {
		this.cutCcnId = cutCcnId;
	}

	public Long getCutMeterId() {
		return cutMeterId;
	}

	public void setCutMeterId(Long cutMeterId) {
		this.cutMeterId = cutMeterId;
	}

	public Long getCutReasonAqId() {
		return cutReasonAqId;
	}

	public void setCutReasonAqId(Long cutReasonAqId) {
		this.cutReasonAqId = cutReasonAqId;
	}

	public Long getCutCutOffRdg() {
		return cutCutOffRdg;
	}

	public void setCutCutOffRdg(Long cutCutOffRdg) {
		this.cutCutOffRdg = cutCutOffRdg;
	}

	public Date getCutCutoffDate() {
		return cutCutoffDate;
	}

	public void setCutCutoffDate(Date cutCutoffDate) {
		this.cutCutoffDate = cutCutoffDate;
	}

	public String getCutSanctionN() {
		return cutSanctionN;
	}

	public void setCutSanctionN(String cutSanctionN) {
		this.cutSanctionN = cutSanctionN;
	}

	public Integer getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Integer createdAt) {
		this.createdAt = createdAt;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDateTime() {
		return createdDateTime;
	}

	public void setCreatedDateTime(Date createdDateTime) {
		this.createdDateTime = createdDateTime;
	}

	public Integer getLastUpdatedAt() {
		return lastUpdatedAt;
	}

	public void setLastUpdatedAt(Integer lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}

	public Integer getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(Integer lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdateDateTime() {
		return lastUpdateDateTime;
	}

	public void setLastUpdateDateTime(Date lastUpdateDateTime) {
		this.lastUpdateDateTime = lastUpdateDateTime;
	}

	public String getIsDeleted() {
		return IsDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		IsDeleted = isDeleted;
	}

	public String getCutStatus() {
		return cutStatus;
	}

	public void setCutStatus(String cutStatus) {
		this.cutStatus = cutStatus;
	}

	public String getCutCreatedAtMac() {
		return cutCreatedAtMac;
	}

	public void setCutCreatedAtMac(String cutCreatedAtMac) {
		this.cutCreatedAtMac = cutCreatedAtMac;
	}

	public String getCutUpdatedAtMac() {
		return cutUpdatedAtMac;
	}

	public void setCutUpdatedAtMac(String cutUpdatedAtMac) {
		this.cutUpdatedAtMac = cutUpdatedAtMac;
	}

	public String getCutCreatedAtIp() {
		return cutCreatedAtIp;
	}

	public void setCutCreatedAtIp(String cutCreatedAtIp) {
		this.cutCreatedAtIp = cutCreatedAtIp;
	}

	public String getCutUpdatedAtIp() {
		return cutUpdatedAtIp;
	}

	public void setCutUpdatedAtIp(String cutUpdatedAtIp) {
		this.cutUpdatedAtIp = cutUpdatedAtIp;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public Date getAprvDt() {
		return aprvDt;
	}

	public void setAprvDt(Date aprvDt) {
		this.aprvDt = aprvDt;
	}

	public Integer getAprvBy() {
		return aprvBy;
	}

	public void setAprvBy(Integer aprvBy) {
		this.aprvBy = aprvBy;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_CCN_CUTOFF_APRV", "CUT_APRV_ID" };
	}

}
