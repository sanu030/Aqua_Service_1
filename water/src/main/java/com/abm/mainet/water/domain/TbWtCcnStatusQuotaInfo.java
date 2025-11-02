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
@Table(name = "TB_WT_CCN_STATUS_QUOTA_INFO")
public class TbWtCcnStatusQuotaInfo implements Serializable {

	private static final long serialVersionUID = 3410959298006570943L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CCN_STATUS_QUOTA_ID", precision = 20, scale = 0, nullable = false)
	private Long ccnStatusQuotaId;

	@Column(name = "CS_ID")
	private Long csId;

	@Column(name = "CS_CCN")
	private String csCcn;

	@Column(name = "CS_CCN_IDN_ID")
	private Long csCcnIdnId;

	@Column(name = "CS_CCNSTATUS")
	private String csCcnStatus;

	@Column(name = "OLD_CS_CCNSTATUS")
	private String oldCsCcnStatus;

	@Column(name = "CS_QUOTA_KL")
	private Long csQuotaKl;

	@Column(name = "OLD_CS_QUOTA_KL")
	private Long oldCsQuotaKl;

	@Column(name = "STATUS_QUOTA_FLAG")
	private String statusQuotaFlag;

	@Column(name = "ISDELETED")
	private String isDeleted;

	@Column(name = "APRV_FLAG")
	private String aprvFlag;

	@Column(name = "APRVBY")
	private Long aprvBy;

	@Column(name = "APRVDT")
	private Date aprvDt;

	@Column(name = "CREATEDAT")
	private Long createdAt;

	@Column(name = "CREATEDBY")
	private Long createdBy;

	@Column(name = "CREATEDDATETIME")
	private Date createDateTime;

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

	
	public Long getCsCcnIdnId() {
		return csCcnIdnId;
	}

	public void setCsCcnIdnId(Long csCcnIdnId) {
		this.csCcnIdnId = csCcnIdnId;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_CCN_STATUS_QUOTA_INFO", "CCN_STATUS_QUOTA_ID" };
	}

}
