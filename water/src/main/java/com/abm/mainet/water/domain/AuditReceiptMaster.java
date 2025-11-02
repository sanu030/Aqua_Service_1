package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

/**
 * @author dipesh.mapare
 *
 */

@Entity
@Table(name = "TB_WT_AUDIT_RECEIPT")
public class AuditReceiptMaster  implements Serializable{

	
	private static final long serialVersionUID = 2097677752776244932L;
	
	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "AUDIT_RECEIPT_ID", precision = 20, scale = 0, nullable = false)
	// comments : Primary key of this table,one up generation no.
	private long auditReceiptId;
	
	@Column(name = "ADDITIONAL_REF_NO", nullable = true)
	private String additionalRefNo ; 
    
	@Column(name = "RM_RECEIPT_ID", nullable = true)
    private Long rmRcptid;
	
	@Column(name = "RM_DATE", nullable = true)
	private Date rmDate;
	
	@Column(name = "RM_AMOUNT", nullable = true)
	private String rmAmount;
	
	@Column(name = "RECEIPT_NUMBER", nullable = true)
	private String receiptNumber;
	
	@Column(name = "LOC_ID", nullable = true)
	private Long locId;
	
	@Column(name = "SM_SERVICE_ID", nullable = true)
	private Long smServiceId;
	
	@Column(name = "REV_AUDIT", nullable = true)
	private String revAudit;
	
	@Column(name = "REV_AUDITOR_ID", nullable = true)
	private String revAuditorID;
	
	@Column(name = "REV_AUDITOR_COMMENTS", nullable = true)
	private String revAuditorComments;
	
	@Column(name = "REV_AUDITOR_CHANGE_TIME", nullable = true)
	private Date revAuditorChangeTime;
	
	@Column(name = "MCA_AUDIT", nullable = true)
	private String mcaAudit;
	
	@Column(name = "MCA_AUDITOR_ID", nullable = true)
	private String mcaAuditorID;
	
	@Column(name = "MCA_AUDITOR_COMMENTS", nullable = true)
	private String mcaAuditorComments;
	
	@Column(name = "MCA_AUDITOR_CHANGE_TIME", nullable = true)
	private Date mcaAuditorChangeTime;
	
	@Column(name = "CAG_AUDIT", nullable = true)
	private String cagAudit;
	
	@Column(name = "CAG_AUDITOR_ID", nullable = true)
	private String cagAuditorID;
	
	@Column(name = "CAG_AUDITOR_COMMENTS", nullable = true)
	private String cagAuditorComments;
	
	@Column(name = "CAG_AUDITOR_CHANGE_TIME", nullable = true)
	private Date cagAuditorChangeTime;
	
	@Column(name = "CREATED_BY", nullable = true)
	private String createdBy ;
	
	@Column(name = "CREATED_DATE", nullable = true)
	private Date createdDate ;
	
	@Column(name = "UPDATED_BY", nullable = true)
	private Long updatedBy ; 
	
	@Column(name = "UPDATED_DATE", nullable = true)
	private Date updatedDate ;
	
	@Column(name = "LG_IP_MAC", nullable = true)
	private String lgIpMac;
	
	@Column(name = "LG_IP_MAC_UPD", nullable = true)
    private String lgIpMacUpd;
    
	public long getAuditReceiptId() {
		return auditReceiptId;
	}

	public void setAuditReceiptId(long auditReceiptId) {
		this.auditReceiptId = auditReceiptId;
	}

	public String getAdditionalRefNo() {
		return additionalRefNo;
	}

	public void setAdditionalRefNo(String additionalRefNo) {
		this.additionalRefNo = additionalRefNo;
	}

	public Long getRmRcptid() {
		return rmRcptid;
	}

	public void setRmRcptid(Long rmRcptid) {
		this.rmRcptid = rmRcptid;
	}

	public Date getRmDate() {
		return rmDate;
	}

	public void setRmDate(Date rmDate) {
		this.rmDate = rmDate;
	}

	public String getRmAmount() {
		return rmAmount;
	}

	public void setRmAmount(String rmAmount) {
		this.rmAmount = rmAmount;
	}

	public String getReceiptNumber() {
		return receiptNumber;
	}

	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public Long getSmServiceId() {
		return smServiceId;
	}

	public void setSmServiceId(Long smServiceId) {
		this.smServiceId = smServiceId;
	}

	public String getRevAudit() {
		return revAudit;
	}

	public void setRevAudit(String revAudit) {
		this.revAudit = revAudit;
	}

	public String getRevAuditorID() {
		return revAuditorID;
	}

	public void setRevAuditorID(String revAuditorID) {
		this.revAuditorID = revAuditorID;
	}

	public String getRevAuditorComments() {
		return revAuditorComments;
	}

	public void setRevAuditorComments(String revAuditorComments) {
		this.revAuditorComments = revAuditorComments;
	}

	public String getMcaAudit() {
		return mcaAudit;
	}

	public void setMcaAudit(String mcaAudit) {
		this.mcaAudit = mcaAudit;
	}

	public String getMcaAuditorID() {
		return mcaAuditorID;
	}

	public void setMcaAuditorID(String mcaAuditorID) {
		this.mcaAuditorID = mcaAuditorID;
	}

	public String getMcaAuditorComments() {
		return mcaAuditorComments;
	}

	public void setMcaAuditorComments(String mcaAuditorComments) {
		this.mcaAuditorComments = mcaAuditorComments;
	}

	public String getCagAudit() {
		return cagAudit;
	}

	public void setCagAudit(String cagAudit) {
		this.cagAudit = cagAudit;
	}

	public String getCagAuditorID() {
		return cagAuditorID;
	}

	public void setCagAuditorID(String cagAuditorID) {
		this.cagAuditorID = cagAuditorID;
	}

	public String getCagAuditorComments() {
		return cagAuditorComments;
	}

	public void setCagAuditorComments(String cagAuditorComments) {
		this.cagAuditorComments = cagAuditorComments;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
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

	public Date getRevAuditorChangeTime() {
		return revAuditorChangeTime;
	}

	public void setRevAuditorChangeTime(Date revAuditorChangeTime) {
		this.revAuditorChangeTime = revAuditorChangeTime;
	}

	public Date getMcaAuditorChangeTime() {
		return mcaAuditorChangeTime;
	}

	public void setMcaAuditorChangeTime(Date mcaAuditorChangeTime) {
		this.mcaAuditorChangeTime = mcaAuditorChangeTime;
	}

	public Date getCagAuditorChangeTime() {
		return cagAuditorChangeTime;
	}

	public void setCagAuditorChangeTime(Date cagAuditorChangeTime) {
		this.cagAuditorChangeTime = cagAuditorChangeTime;
	}


    public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_AUDIT_RECEIPT", "AUDIT_RECEIPT_ID" };
	}
}
