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
@Table(name = "TB_WT_CCN_LINK_INFO")
public class TbWtCcnLinkInfo implements Serializable {

	private static final long serialVersionUID = 7613760475357979695L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CCN_LINK_DLINK_ID", precision = 20, scale = 0, nullable = false)
	private Long ccnLinkDlinkId;

	@Column(name = "CS_ID", precision = 20, scale = 0, nullable = false)
	private Long csId;

	@Column(name = "CS_CCN_IDN_ID", precision = 20, scale = 0, nullable = true)
	private Long csCcnIdnId;

	@Column(name = "CS_CCNSTATUS", precision = 100, scale = 0, nullable = true)
	private String csCcnStatus;

	@Column(name = "CS_LINK", precision = 10, scale = 0, nullable = true)
	private String csLink;

	@Column(name = "CS_LINK_CS_ID", precision = 20, scale = 0, nullable = true)
	private Long csLinkCsId;
	
	@Column(name = "ADD_REMOVE_ID", precision = 20, scale = 0, nullable = false)
	private Long addRemoveId;
	
	

	@Column(name = "ISDELETED", precision = 1, scale = 0, nullable = false)
	private String isDeleted;

	@Column(name = "APRV_FLAG", precision = 1, scale = 0, nullable = true)
	private String aprvFlag;

	@Column(name = "APRVBY", precision = 11, scale = 0, nullable = true)
	private Long aprvBy;

	@Column(name = "APRVDT", nullable = true)
	private Date aprvDt;

	@Column(name = "CREATEDAT", length = 11, nullable = false)
	private Long createdAt;

	@Column(name = "CREATEDBY", length = 11, nullable = false)
	private Long createdBy;

	@Column(name = "CREATEDDATETIME", nullable = true)
	private Date createDateTime;

	@Column(name = "LASTUPDATEDBY", length = 11, nullable = true)
	private Long lastUpdatedBy;

	@Column(name = "LASTUPDATEDAT", length = 11, nullable = true)
	private Long lastUpdatedAt;

	@Column(name = "LASTUPDATEDDATETIME", nullable = true)
	private Date lastUpdatedDateTime;

	public Long getCcnLinkDlinkId() {
		return ccnLinkDlinkId;
	}

	public void setCcnLinkDlinkId(Long ccnLinkDlinkId) {
		this.ccnLinkDlinkId = ccnLinkDlinkId;
	}

	public Long getCsId() {
		return csId;
	}

	public void setCsId(Long csId) {
		this.csId = csId;
	}

	public Long getCsCcnIdnId() {
		return csCcnIdnId;
	}

	public void setCsCcnIdnId(Long csCcnIdnId) {
		this.csCcnIdnId = csCcnIdnId;
	}

	public String getCsCcnStatus() {
		return csCcnStatus;
	}

	public void setCsCcnStatus(String csCcnStatus) {
		this.csCcnStatus = csCcnStatus;
	}

	public String getCsLink() {
		return csLink;
	}

	public void setCsLink(String csLink) {
		this.csLink = csLink;
	}

	public Long getCsLinkCsId() {
		return csLinkCsId;
	}

	public void setCsLinkCsId(Long csLinkCsId) {
		this.csLinkCsId = csLinkCsId;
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

	public Long getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(Long lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Long getLastUpdatedAt() {
		return lastUpdatedAt;
	}

	public void setLastUpdatedAt(Long lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}

	public Date getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}

	public void setLastUpdatedDateTime(Date lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}
	
    public Long getAddRemoveId() {
		return addRemoveId;
	}

	public void setAddRemoveId(Long addRemoveId) {
		this.addRemoveId = addRemoveId;
	}

	public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_CCN_LINK_INFO", "CCN_LINK_DLINK_ID"};
    }
	

}
