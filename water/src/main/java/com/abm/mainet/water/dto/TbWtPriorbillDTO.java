package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;

public class TbWtPriorbillDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 7642440478633816525L;

    private Long priorbillId;

    private BigDecimal additionalCharge;

    private Date auditdate;

    private String auditnumber;

    private String ccnNumber;

    private String ccnSacN;

    private Long createdBy;

    private Date createdDate;

    private String demandRegister;

    private String isbillpaid;

    private String isdeleted;

    private String isupload;

    private String lgIpMac;

    private String lgIpMacUpd;

    private BigDecimal meterRent;

    private String oldbinderno;

    private String oldfoliono;

    private Long orgid;

    private BigDecimal paidAddCharge;

    private BigDecimal paidMrentCharge;

    private BigDecimal paidSewCharge;

    private BigDecimal paidWaterCharge;

    private BigDecimal paidamount;

    private String period;

    private double secId;

    private BigDecimal sewerageCharges;

    private BigDecimal totalAmount;

    private Long updatedBy;

    private Date updatedDate;

    private BigDecimal waterCharges;

    private Long billYear;

    private Long billMonth;

    private Long billType;

    private String outStandBillType;

    private Long totalWaterCharge;

    private Long totalSewrageCharge;

    private Long totalMeterRent;

    private Long totalAdditionalCharge;

    private Long totalOutstandingAmount;

    private String checkFlag;

    private String csName;
    
    private String referenceId;
    
    private String workFlowRefId;
    
    private Long serviceId;
    
    private Long deptId;
    
    private Long priorBillUpdateId;
    
	private Date aprvDate;

	private Long aprvBy;

	private Date rejectDate;

	private Long rejectedBy;

	private String aprvRemarks;
	
	private String aprvFlag;
    
    private List<DocumentDetailsVO> documentList;
    
	private List<CFCAttachment> uploadedDocumentList = new ArrayList<>();
	
	private Long sectionAct;
	
	private String formUrl;
	 
	private String desgName;
	
	private String billDeleteId="N";
	
    private String dishonorFlag;
    
    private Long locId;
    
    private String acRemarks;
    
    public Long getPriorbillId() {
        return priorbillId;
    }

    public void setPriorbillId(Long priorbillId) {
        this.priorbillId = priorbillId;
    }

    public BigDecimal getAdditionalCharge() {
        return additionalCharge;
    }

    public void setAdditionalCharge(BigDecimal additionalCharge) {
        this.additionalCharge = additionalCharge;
    }

    public Date getAuditdate() {
        return auditdate;
    }

    public void setAuditdate(Date auditdate) {
        this.auditdate = auditdate;
    }

    public String getAuditnumber() {
        return auditnumber;
    }

    public void setAuditnumber(String auditnumber) {
        this.auditnumber = auditnumber;
    }

    public String getCcnNumber() {
        return ccnNumber;
    }

    public void setCcnNumber(String ccnNumber) {
        this.ccnNumber = ccnNumber;
    }

    public String getCcnSacN() {
        return ccnSacN;
    }

    public void setCcnSacN(String ccnSacN) {
        this.ccnSacN = ccnSacN;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String getDemandRegister() {
        return demandRegister;
    }

    public void setDemandRegister(String demandRegister) {
        this.demandRegister = demandRegister;
    }

    public String getIsbillpaid() {
        return isbillpaid;
    }

    public void setIsbillpaid(String isbillpaid) {
        this.isbillpaid = isbillpaid;
    }

    public String getIsdeleted() {
        return isdeleted;
    }

    public void setIsdeleted(String isdeleted) {
        this.isdeleted = isdeleted;
    }

    public String getIsupload() {
        return isupload;
    }

    public void setIsupload(String isupload) {
        this.isupload = isupload;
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

    public BigDecimal getMeterRent() {
        return meterRent;
    }

    public void setMeterRent(BigDecimal meterRent) {
        this.meterRent = meterRent;
    }

    public String getOldbinderno() {
        return oldbinderno;
    }

    public void setOldbinderno(String oldbinderno) {
        this.oldbinderno = oldbinderno;
    }

    public String getOldfoliono() {
        return oldfoliono;
    }

    public void setOldfoliono(String oldfoliono) {
        this.oldfoliono = oldfoliono;
    }

    public Long getOrgid() {
        return orgid;
    }

    public void setOrgid(Long orgid) {
        this.orgid = orgid;
    }

    public BigDecimal getPaidAddCharge() {
        return paidAddCharge;
    }

    public void setPaidAddCharge(BigDecimal paidAddCharge) {
        this.paidAddCharge = paidAddCharge;
    }

    public BigDecimal getPaidMrentCharge() {
        return paidMrentCharge;
    }

    public void setPaidMrentCharge(BigDecimal paidMrentCharge) {
        this.paidMrentCharge = paidMrentCharge;
    }

    public BigDecimal getPaidSewCharge() {
        return paidSewCharge;
    }

    public void setPaidSewCharge(BigDecimal paidSewCharge) {
        this.paidSewCharge = paidSewCharge;
    }

    public BigDecimal getPaidWaterCharge() {
        return paidWaterCharge;
    }

    public void setPaidWaterCharge(BigDecimal paidWaterCharge) {
        this.paidWaterCharge = paidWaterCharge;
    }

    public BigDecimal getPaidamount() {
        return paidamount;
    }

    public void setPaidamount(BigDecimal paidamount) {
        this.paidamount = paidamount;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public double getSecId() {
        return secId;
    }

    public void setSecId(double secId) {
        this.secId = secId;
    }

    public BigDecimal getSewerageCharges() {
        return sewerageCharges;
    }

    public void setSewerageCharges(BigDecimal sewerageCharges) {
        this.sewerageCharges = sewerageCharges;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public BigDecimal getWaterCharges() {
        return waterCharges;
    }

    public void setWaterCharges(BigDecimal waterCharges) {
        this.waterCharges = waterCharges;
    }

    public Long getBillYear() {
        return billYear;
    }

    public void setBillYear(Long billYear) {
        this.billYear = billYear;
    }

    public Long getBillMonth() {
        return billMonth;
    }

    public void setBillMonth(Long billMonth) {
        this.billMonth = billMonth;
    }

    public Long getBillType() {
        return billType;
    }

    public void setBillType(Long billType) {
        this.billType = billType;
    }

    public String getOutStandBillType() {
        return outStandBillType;
    }

    public void setOutStandBillType(String outStandBillType) {
        this.outStandBillType = outStandBillType;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getTotalWaterCharge() {
        return totalWaterCharge;
    }

    public void setTotalWaterCharge(Long totalWaterCharge) {
        this.totalWaterCharge = totalWaterCharge;
    }

    public Long getTotalSewrageCharge() {
        return totalSewrageCharge;
    }

    public void setTotalSewrageCharge(Long totalSewrageCharge) {
        this.totalSewrageCharge = totalSewrageCharge;
    }

    public Long getTotalMeterRent() {
        return totalMeterRent;
    }

    public void setTotalMeterRent(Long totalMeterRent) {
        this.totalMeterRent = totalMeterRent;
    }

    public Long getTotalAdditionalCharge() {
        return totalAdditionalCharge;
    }

    public void setTotalAdditionalCharge(Long totalAdditionalCharge) {
        this.totalAdditionalCharge = totalAdditionalCharge;
    }

    public Long getTotalOutstandingAmount() {
        return totalOutstandingAmount;
    }

    public void setTotalOutstandingAmount(Long totalOutstandingAmount) {
        this.totalOutstandingAmount = totalOutstandingAmount;
    }

    public String getCsName() {
        return csName;
    }

    public void setCsName(String csName) {
        this.csName = csName;
    }

    public String getCheckFlag() {
        return checkFlag;
    }

    public void setCheckFlag(String checkFlag) {
        this.checkFlag = checkFlag;
    }

	public List<DocumentDetailsVO> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<DocumentDetailsVO> documentList) {
		this.documentList = documentList;
	}

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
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

	public String getWorkFlowRefId() {
		return workFlowRefId;
	}

	public void setWorkFlowRefId(String workFlowRefId) {
		this.workFlowRefId = workFlowRefId;
	}

	public Long getPriorBillUpdateId() {
		return priorBillUpdateId;
	}

	public void setPriorBillUpdateId(Long priorBillUpdateId) {
		this.priorBillUpdateId = priorBillUpdateId;
	}

	public List<CFCAttachment> getUploadedDocumentList() {
		return uploadedDocumentList;
	}

	public void setUploadedDocumentList(List<CFCAttachment> uploadedDocumentList) {
		this.uploadedDocumentList = uploadedDocumentList;
	}

	public Date getAprvDate() {
		return aprvDate;
	}

	public void setAprvDate(Date aprvDate) {
		this.aprvDate = aprvDate;
	}

	public Long getAprvBy() {
		return aprvBy;
	}

	public void setAprvBy(Long aprvBy) {
		this.aprvBy = aprvBy;
	}

	public Date getRejectDate() {
		return rejectDate;
	}

	public void setRejectDate(Date rejectDate) {
		this.rejectDate = rejectDate;
	}

	public Long getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(Long rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public String getAprvRemarks() {
		return aprvRemarks;
	}

	public void setAprvRemarks(String aprvRemarks) {
		this.aprvRemarks = aprvRemarks;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public Long getSectionAct() {
		return sectionAct;
	}

	public void setSectionAct(Long sectionAct) {
		this.sectionAct = sectionAct;
	}

	public String getFormUrl() {
		return formUrl;
	}

	public void setFormUrl(String formUrl) {
		this.formUrl = formUrl;
	}

	public String getDesgName() {
		return desgName;
	}

	public void setDesgName(String desgName) {
		this.desgName = desgName;
	}

	public String getBillDeleteId() {
		return billDeleteId;
	}

	public void setBillDeleteId(String billDeleteId) {
		this.billDeleteId = billDeleteId;
	}

	public String getDishonorFlag() {
		return dishonorFlag;
	}

	public void setDishonorFlag(String dishonorFlag) {
		this.dishonorFlag = dishonorFlag;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public String getAcRemarks() {
		return acRemarks;
	}

	public void setAcRemarks(String acRemarks) {
		this.acRemarks = acRemarks;
	}
	
}
