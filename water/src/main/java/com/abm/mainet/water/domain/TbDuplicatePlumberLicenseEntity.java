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
@Table(name = "TB_WT_PLUM_MAS_DUP")

public class TbDuplicatePlumberLicenseEntity implements Serializable {

	private static final long serialVersionUID = -4053720963111771089L;
	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "APP_PLUM_ID", precision = 12, scale = 0, nullable = false)
	private Long appPlumId;

	@Column(name = "PLUM_ID", precision = 12, scale = 0, nullable = false)
	private Long plumId;

	@Column(name = "ISSUE_DATE", nullable = true)
	private Date issueDate;

	@Column(name = "APPROVAL_DATE", nullable = true)
	private Date approvalDate;

	@Column(name = "APPROVAL_FLG", precision = 1, scale = 0, nullable = true)
	private String approvalFlag;

	@Column(name = "APM_APPLICATION_ID", precision = 12, scale = 0, nullable = true)
	private Long apmApplicationId;

	@Column(name = "ORGID", precision = 12, scale = 0, nullable = true)
	private Long orgId;

	@Column(name = "CREATED_BY", precision = 12, scale = 0, nullable = true)
	private Long createdBy;

	@Column(name = "CREATED_DATE", nullable = false)
	private Date createdDate;

	@Column(name = "UPDATED_BY", precision = 12, scale = 0, nullable = true)
	private Long updatedBy;

	@Column(name = "UPDATED_DATE", precision = 12, scale = 0, nullable = true)
	private Date updatedDate;

	@Column(name = "LG_IP_MAC", precision = 100, scale = 0, nullable = true)
	private String lgIpMac;

	@Column(name = "LG_IP_MAC_UPD", precision = 100, scale = 0, nullable = true)
	private String lgIpMacUpd;

	public Long getAppPlumId() {
		return appPlumId;
	}

	public void setAppPlumId(Long appPlumId) {
		this.appPlumId = appPlumId;
	}

	public Long getPlumId() {
		return plumId;
	}

	public void setPlumId(Long plumId) {
		this.plumId = plumId;
	}

	public Date getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public Date getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
	}

	public String getApprovalFlag() {
		return approvalFlag;
	}

	public void setApprovalFlag(String approvalFlag) {
		this.approvalFlag = approvalFlag;
	}

	public Long getApmApplicationId() {
		return apmApplicationId;
	}

	public void setApmApplicationId(Long apmApplicationId) {
		this.apmApplicationId = apmApplicationId;
	}

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Long getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Long updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getLgIpMac() {
		return lgIpMac;
	}

	public void setLgIpMac(String lgIpMac) {
		this.lgIpMac = lgIpMac;
	}

	public String getLgIpMacUpd() {
		return lgIpMacUpd;
	}

	public void setLgIpMacUpd(String lgIpMacUpd) {
		this.lgIpMacUpd = lgIpMacUpd;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_PLUM_MAS_DUP", "APP_PLUM_ID" };
	}

}
