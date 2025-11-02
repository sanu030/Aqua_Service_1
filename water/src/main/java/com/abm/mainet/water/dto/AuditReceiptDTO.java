package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import org.springframework.context.annotation.Primary;
@Primary
public class AuditReceiptDTO  implements Serializable {
	
	/**
	 * @author dipesh mapare
	 */
	private static final long serialVersionUID = -926853055974764768L;
	
	
	private String additionalRefNo ; 
    
    private Long rmRcptid;
	
	private Date rmDate;
	
	private String rmAmount;
	
	private String receiptNumber;
	
	private Long locId;
	
	private Long smServiceId;
	
	private String revAudit;
	
	private String revAuditorID;
	
	private String revAuditorComments;
	
	private Date revAuditorChangeTime;
	
	private String mcaAudit;
	
	private String mcaAuditorID;
	
	private String mcaAuditorComments;
	
	private Date mcaAuditorChangeTime;
	
	private String cagAudit;
	
	private String cagAuditorID;
	
	private String cagAuditorComments;
	
	private Date cagAuditorChangeTime;
	
	private String createdBy ;
	
	private Date createdDate ;
	
	private Long updatedBy ; 
	
	private Date updatedDate ;
	
	private String lgIpMac;
	
    private String lgIpMacUpd;
    
    private String auditRevFlag;
	
	private String auditMcaFlag;
	
	private String auditCagFlag;
	
	private String auditRecieptSubmitFlag;
	
	private String saveDecisionFlag;
	
	private String revAuditorDisplayDate;
	
	private String mcaAuditorDisplayDate;
	
	private String cagAuditorDisplayDate;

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

	public String getRevAuditorDisplayDate() {
		return revAuditorDisplayDate;
	}

	public void setRevAuditorDisplayDate(String revAuditorDisplayDate) {
		this.revAuditorDisplayDate = revAuditorDisplayDate;
	}

	public String getMcaAuditorDisplayDate() {
		return mcaAuditorDisplayDate;
	}

	public void setMcaAuditorDisplayDate(String mcaAuditorDisplayDate) {
		this.mcaAuditorDisplayDate = mcaAuditorDisplayDate;
	}

	public String getCagAuditorDisplayDate() {
		return cagAuditorDisplayDate;
	}

	public void setCagAuditorDisplayDate(String cagAuditorDisplayDate) {
		this.cagAuditorDisplayDate = cagAuditorDisplayDate;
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

	public String getAuditRevFlag() {
		return auditRevFlag;
	}

	public void setAuditRevFlag(String auditRevFlag) {
		this.auditRevFlag = auditRevFlag;
	}

	public String getAuditMcaFlag() {
		return auditMcaFlag;
	}

	public void setAuditMcaFlag(String auditMcaFlag) {
		this.auditMcaFlag = auditMcaFlag;
	}

	public String getAuditCagFlag() {
		return auditCagFlag;
	}

	public void setAuditCagFlag(String auditCagFlag) {
		this.auditCagFlag = auditCagFlag;
	}

	public String getAuditRecieptSubmitFlag() {
		return auditRecieptSubmitFlag;
	}

	public void setAuditRecieptSubmitFlag(String auditRecieptSubmitFlag) {
		this.auditRecieptSubmitFlag = auditRecieptSubmitFlag;
	}

	public String getSaveDecisionFlag() {
		return saveDecisionFlag;
	}

	public void setSaveDecisionFlag(String saveDecisionFlag) {
		this.saveDecisionFlag = saveDecisionFlag;
	}
	
	
	

}
