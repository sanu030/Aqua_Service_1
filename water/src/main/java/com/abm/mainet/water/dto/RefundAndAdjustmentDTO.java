package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class RefundAndAdjustmentDTO implements Serializable {

    private static final long serialVersionUID = 6901995220651930551L;

    private Long raId; // refund_deposit_id
    private Long rDepositMstId;
    private Long csId;
    private String ccnNo;
    private String ownerName;
    private BigDecimal outStandingAmnt;
    private String ccnStatus;
    private Long noOfBills;
    private String caseNo;
    private BigDecimal secDepAmnt = new BigDecimal("0");
    private BigDecimal tempDepAmnt = new BigDecimal("0");
    private BigDecimal advanceAmnt = new BigDecimal("0");
    private BigDecimal excessAmnt = new BigDecimal("0");
    private BigDecimal orgExcessAmnt = new BigDecimal("0");
    private BigDecimal subTotal = new BigDecimal("0");
    private BigDecimal refundAmnt;
    private BigDecimal adjustmntAmnt;
    private String refNumber;
    private BigDecimal refundSecDepAmnt;
    private BigDecimal refundExcessAmnt;
    private BigDecimal refundTempDepAmnt;
    private BigDecimal balSecDepAmnt;
    private BigDecimal balExcessAmnt;
    private BigDecimal balTempDepAmnt;

    private Long orgId;
    private Long langId;
    private Date sanctionDate;
    private String sanctionNo;
    private String sanctionAuthority;
    private String firstRemark;
    private String secondRemark;
    private String reasonOfRefund;
    private String aoRemark;
    private String isDeleted;
    private String isAdjustment;
    private String isRefund;
    private String isApproved;
    private Long createdBy;
    private Date createdDate;
    private Long updatedBy;
    private Date updatedDate;
    private String formUrl;
    private String saveMode;
    private Long locId;
    private Long depAccCode;
    private String sendBackTo;    
  
    private Long receiptId;
    private String regPageNo;
    private Long billType;
    private Long rdSbId;

    private String bankName;
    private String branchName;
    private Long micrCode;
    private String ifscCode;
    private Long bankType;
    private Long accountNo;
    private String workFlowStatus;

    private String abmRdAdjRejRemark;
    private String abmRdRedRejRemark;
    private String abmRdCsvName;
    private String abmRdDocNo;
    private Long createdAt;
    private Long updatedAt;
    private String lgIpMacUpd;
    private ConcurrentHashMap<Long, Long> taxIdreceiptIdMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Long, BigDecimal> taxIdAmountMap = new ConcurrentHashMap<>();
    private Set<Long> suppBillIdList = new HashSet<>();
    private List<String> remarksAEWW = new ArrayList<>();
    private List<String> remarksAO = new ArrayList<>();
    private String moveToMcgmFlag;
    private String adjustmentOnly;
    private ConcurrentHashMap<Long, List<ConcurrentHashMap<Long,BigDecimal>>> taxIdBillDetIdBalAmnt =null;
    private ConcurrentHashMap<String, BigDecimal> taxNameAdjstedAmountMap = new ConcurrentHashMap<>();
    private Long advancedTaxId;
    private Long secDeptTaxId;
    private Long tempDeptTaxId;
    
    public String getMoveToMcgmFlag() {
        return moveToMcgmFlag;
    }

    public void setMoveToMcgmFlag(String moveToMcgmFlag) {
        this.moveToMcgmFlag = moveToMcgmFlag;
    }

    public String getCcnNo() {
        return ccnNo;
    }

    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getOutStandingAmnt() {
        return outStandingAmnt;
    }

    public void setOutStandingAmnt(BigDecimal outStandingAmnt) {
        this.outStandingAmnt = outStandingAmnt;
    }

    public String getCcnStatus() {
        return ccnStatus;
    }

    public void setCcnStatus(String ccnStatus) {
        this.ccnStatus = ccnStatus;
    }

    public Long getNoOfBills() {
        return noOfBills;
    }

    public void setNoOfBills(Long noOfBills) {
        this.noOfBills = noOfBills;
    }

    public String getCaseNo() {
        return caseNo;
    }

    public void setCaseNo(String caseNo) {
        this.caseNo = caseNo;
    }

    public BigDecimal getSecDepAmnt() {
        return secDepAmnt;
    }

    public void setSecDepAmnt(BigDecimal secDepAmnt) {
        this.secDepAmnt = secDepAmnt;
    }

    public BigDecimal getTempDepAmnt() {
        return tempDepAmnt;
    }

    public void setTempDepAmnt(BigDecimal tempDepAmnt) {
        this.tempDepAmnt = tempDepAmnt;
    }

    public BigDecimal getAdvanceAmnt() {
        return advanceAmnt;
    }

    public void setAdvanceAmnt(BigDecimal advanceAmnt) {
        this.advanceAmnt = advanceAmnt;
    }

    public BigDecimal getExcessAmnt() {
        return excessAmnt;
    }

    public void setExcessAmnt(BigDecimal excessAmnt) {
        this.excessAmnt = excessAmnt;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(BigDecimal subTotal) {
        this.subTotal = subTotal;
    }

    public BigDecimal getRefundAmnt() {
        return refundAmnt;
    }

    public void setRefundAmnt(BigDecimal refundAmnt) {
        this.refundAmnt = refundAmnt;
    }

    public BigDecimal getAdjustmntAmnt() {
        return adjustmntAmnt;
    }

    public void setAdjustmntAmnt(BigDecimal adjustmntAmnt) {
        this.adjustmntAmnt = adjustmntAmnt;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(Long langId) {
        this.langId = langId;
    }

    public Date getSanctionDate() {
        return sanctionDate;
    }

    public void setSanctionDate(Date sanctionDate) {
        this.sanctionDate = sanctionDate;
    }

    public String getSanctionNo() {
        return sanctionNo;
    }

    public void setSanctionNo(String sanctionNo) {
        this.sanctionNo = sanctionNo;
    }

    public String getFirstRemark() {
        return firstRemark;
    }

    public void setFirstRemark(String firstRemark) {
        this.firstRemark = firstRemark;
    }

    public String getSecondRemark() {
        return secondRemark;
    }

    public void setSecondRemark(String secondRemark) {
        this.secondRemark = secondRemark;
    }

    public String getAoRemark() {
        return aoRemark;
    }

    public void setAoRemark(String aoRemark) {
        this.aoRemark = aoRemark;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIsApproved() {
        return isApproved;
    }

    public void setIsApproved(String isApproved) {
        this.isApproved = isApproved;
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

    public String getFormUrl() {
        return formUrl;
    }

    public void setFormUrl(String formUrl) {
        this.formUrl = formUrl;
    }

    public String getSaveMode() {
        return saveMode;
    }

    public void setSaveMode(String saveMode) {
        this.saveMode = saveMode;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Long getMicrCode() {
        return micrCode;
    }

    public void setMicrCode(Long micrCode) {
        this.micrCode = micrCode;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public Long getBankType() {
        return bankType;
    }

    public void setBankType(Long bankType) {
        this.bankType = bankType;
    }

    public Long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
    }

    public Long getCsId() {
        return csId;
    }

    public void setCsId(Long csId) {
        this.csId = csId;
    }

    public String getReasonOfRefund() {
        return reasonOfRefund;
    }

    public void setReasonOfRefund(String reasonOfRefund) {
        this.reasonOfRefund = reasonOfRefund;
    }

    public String getIsAdjustment() {
        return isAdjustment;
    }

    public void setIsAdjustment(String isAdjustment) {
        this.isAdjustment = isAdjustment;
    }

    public String getIsRefund() {
        return isRefund;
    }

    public void setIsRefund(String isRefund) {
        this.isRefund = isRefund;
    }

    public String getWorkFlowStatus() {
        return workFlowStatus;
    }

    public void setWorkFlowStatus(String workFlowStatus) {
        this.workFlowStatus = workFlowStatus;
    }

    public Long getRaId() {
        return raId;
    }

    public void setRaId(Long raId) {
        this.raId = raId;
    }

    public String getAbmRdAdjRejRemark() {
        return abmRdAdjRejRemark;
    }

    public void setAbmRdAdjRejRemark(String abmRdAdjRejRemark) {
        this.abmRdAdjRejRemark = abmRdAdjRejRemark;
    }

    public String getAbmRdRedRejRemark() {
        return abmRdRedRejRemark;
    }

    public void setAbmRdRedRejRemark(String abmRdRedRejRemark) {
        this.abmRdRedRejRemark = abmRdRedRejRemark;
    }

    public String getAbmRdCsvName() {
        return abmRdCsvName;
    }

    public void setAbmRdCsvName(String abmRdCsvName) {
        this.abmRdCsvName = abmRdCsvName;
    }

    public String getAbmRdDocNo() {
        return abmRdDocNo;
    }

    public void setAbmRdDocNo(String abmRdDocNo) {
        this.abmRdDocNo = abmRdDocNo;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getRefNumber() {
        return refNumber;
    }

    public void setRefNumber(String refNumber) {
        this.refNumber = refNumber;
    }

    public List<String> getRemarksAEWW() {
        return remarksAEWW;
    }

    public void setRemarksAEWW(List<String> remarksAEWW) {
        this.remarksAEWW = remarksAEWW;
    }

    public List<String> getRemarksAO() {
        return remarksAO;
    }

    public void setRemarksAO(List<String> remarksAO) {
        this.remarksAO = remarksAO;
    }

    public String getSanctionAuthority() {
        return sanctionAuthority;
    }

    public void setSanctionAuthority(String sanctionAuthority) {
        this.sanctionAuthority = sanctionAuthority;
    }

    public Long getLocId() {
        return locId;
    }

    public void setLocId(Long locId) {
        this.locId = locId;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public Set<Long> getSuppBillIdList() {
        return suppBillIdList;
    }

    public void setSuppBillIdList(Set<Long> suppBillIdList) {
        this.suppBillIdList = suppBillIdList;
    }

    public Long getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(Long receiptId) {
        this.receiptId = receiptId;
    }

    public String getRegPageNo() {
        return regPageNo;
    }

    public void setRegPageNo(String regPageNo) {
        this.regPageNo = regPageNo;
    }

    public Long getBillType() {
        return billType;
    }

    public void setBillType(Long billType) {
        this.billType = billType;
    }

    public Long getRdSbId() {
        return rdSbId;
    }

    public void setRdSbId(Long rdSbId) {
        this.rdSbId = rdSbId;
    }

    public Long getrDepositMstId() {
        return rDepositMstId;
    }

    public void setrDepositMstId(Long rDepositMstId) {
        this.rDepositMstId = rDepositMstId;
    }

    public Long getDepAccCode() {
        return depAccCode;
    }

    public void setDepAccCode(Long depAccCode) {
        this.depAccCode = depAccCode;
    }

    public String getSendBackTo() {
        return sendBackTo;
    }

    public void setSendBackTo(String sendBackTo) {
        this.sendBackTo = sendBackTo;
    }

    public ConcurrentHashMap<Long, Long> getTaxIdreceiptIdMap() {
        return taxIdreceiptIdMap;
    }

    public void setTaxIdreceiptIdMap(ConcurrentHashMap<Long, Long> taxIdreceiptIdMap) {
        this.taxIdreceiptIdMap = taxIdreceiptIdMap;
    }

    public ConcurrentHashMap<Long, BigDecimal> getTaxIdAmountMap() {
        return taxIdAmountMap;
    }

    public void setTaxIdAmountMap(ConcurrentHashMap<Long, BigDecimal> taxIdAmountMap) {
        this.taxIdAmountMap = taxIdAmountMap;
    }

    public BigDecimal getOrgExcessAmnt() {
        return orgExcessAmnt;
    }

    public void setOrgExcessAmnt(BigDecimal orgExcessAmnt) {
        this.orgExcessAmnt = orgExcessAmnt;
    }

    public BigDecimal getRefundSecDepAmnt() {
        return refundSecDepAmnt;
    }

    public BigDecimal getRefundExcessAmnt() {
        return refundExcessAmnt;
    }

    public BigDecimal getRefundTempDepAmnt() {
        return refundTempDepAmnt;
    }

    public void setRefundSecDepAmnt(BigDecimal refundSecDepAmnt) {
        this.refundSecDepAmnt = refundSecDepAmnt;
    }

    public void setRefundExcessAmnt(BigDecimal refundExcessAmnt) {
        this.refundExcessAmnt = refundExcessAmnt;
    }

    public void setRefundTempDepAmnt(BigDecimal refundTempDepAmnt) {
        this.refundTempDepAmnt = refundTempDepAmnt;
    }

    public String getAdjustmentOnly() {
        return adjustmentOnly;
    }

    public void setAdjustmentOnly(String adjustmentOnly) {
        this.adjustmentOnly = adjustmentOnly;
    }

    public ConcurrentHashMap<Long, List<ConcurrentHashMap<Long, BigDecimal>>> getTaxIdBillDetIdBalAmnt() {
        return taxIdBillDetIdBalAmnt;
    }

    public void setTaxIdBillDetIdBalAmnt(ConcurrentHashMap<Long, List<ConcurrentHashMap<Long, BigDecimal>>> taxIdBillDetIdBalAmnt) {
        this.taxIdBillDetIdBalAmnt = taxIdBillDetIdBalAmnt;
    }

    public ConcurrentHashMap<String, BigDecimal> getTaxNameAdjstedAmountMap() {
        return taxNameAdjstedAmountMap;
    }

    public void setTaxNameAdjstedAmountMap(ConcurrentHashMap<String, BigDecimal> taxNameAdjstedAmountMap) {
        this.taxNameAdjstedAmountMap = taxNameAdjstedAmountMap;
    }

    public Long getAdvancedTaxId() {
        return advancedTaxId;
    }

    public Long getSecDeptTaxId() {
        return secDeptTaxId;
    }

    public Long getTempDeptTaxId() {
        return tempDeptTaxId;
    }

    public void setAdvancedTaxId(Long advancedTaxId) {
        this.advancedTaxId = advancedTaxId;
    }

    public void setSecDeptTaxId(Long secDeptTaxId) {
        this.secDeptTaxId = secDeptTaxId;
    }

    public void setTempDeptTaxId(Long tempDeptTaxId) {
        this.tempDeptTaxId = tempDeptTaxId;
    }

    public BigDecimal getBalSecDepAmnt() {
        return balSecDepAmnt;
    }

    public BigDecimal getBalExcessAmnt() {
        return balExcessAmnt;
    }

    public BigDecimal getBalTempDepAmnt() {
        return balTempDepAmnt;
    }

    public void setBalSecDepAmnt(BigDecimal balSecDepAmnt) {
        this.balSecDepAmnt = balSecDepAmnt;
    }

    public void setBalExcessAmnt(BigDecimal balExcessAmnt) {
        this.balExcessAmnt = balExcessAmnt;
    }

    public void setBalTempDepAmnt(BigDecimal balTempDepAmnt) {
        this.balTempDepAmnt = balTempDepAmnt;
    }

 

}
