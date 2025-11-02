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
@Table(name = "TB_WT_BULLETON_BOARD")
public class TbWtBulletinBoard implements Serializable {
	/**
	 * @author dipesh.mapare
	 */

	private static final long serialVersionUID = -7765077151299764238L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "BB_BULLETON_ID", nullable = false)
	private Long bulletinNo;

	@Column(name = "BB_ISSUE_DATE")
	private Date issueDate;

	@Column(name = "BB_MESSAGE")
	private String message;

	@Column(name = "BB_MODULE_NAME")
	private String moduleName;

	@Column(name = "BB_FUNCTION_NAME")
	private String functionName;

	@Column(name = "BB_CREATEDDATETIME")
	private Date createdDateTime;

	@Column(name = "BB_ISDELETED", precision = 1, scale = 0, nullable = true)
	private String isDeleted;

	@Column(name = "BB_BULLETON_DOCUMENT")
	private String bulletinDocument;

	public Long getBulletinNo() {
		return bulletinNo;
	}

	public void setBulletinNo(Long bulletinNo) {
		this.bulletinNo = bulletinNo;
	}

	public Date getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	public String getFunctionName() {
		return functionName;
	}

	public void setFunctionName(String functionName) {
		this.functionName = functionName;
	}

	public Date getCreatedDateTime() {
		return createdDateTime;
	}

	public void setCreatedDateTime(Date createdDateTime) {
		this.createdDateTime = createdDateTime;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getBulletinDocument() {
		return bulletinDocument;
	}

	public void setBulletinDocument(String bulletinDocument) {
		this.bulletinDocument = bulletinDocument;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_BULLETON_BOARD", "BB_BULLETON_ID" };
	}

}
