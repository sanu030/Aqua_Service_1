package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class DepositRegisterReportDTO implements Serializable{

	private static final long serialVersionUID = 6797087414690326123L;
  
    private Long csId;
    private String ccnNo;
    private String receiptNumber;
    private Date receiptDate;
    private String glCode;
    private String accDesc;
    private String refundFlag;
    private String adjustmentFlag;
    private BigDecimal secDepAmnt = new BigDecimal("0");
    private BigDecimal tempDepAmnt = new BigDecimal("0");
    private BigDecimal otherAmnt = new BigDecimal("0");
    private BigDecimal excessAmnt = new BigDecimal("0");
    private BigDecimal excessThroughAdjAmnt = new BigDecimal("0");
    private BigDecimal receiptAmnt = new BigDecimal("0");
    private BigDecimal balDepositeAmnt =new BigDecimal("0");
    private String isChargeBackFlag;
	
    public Long getCsId() {
		return csId;
	}
	public void setCsId(Long csId) {
		this.csId = csId;
	}
	public String getCcnNo() {
		return ccnNo;
	}
	public void setCcnNo(String ccnNo) {
		this.ccnNo = ccnNo;
	}
	public String getReceiptNumber() {
		return receiptNumber;
	}
	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
	}
	public Date getReceiptDate() {
		return receiptDate;
	}
	public void setReceiptDate(Date receiptDate) {
		this.receiptDate = receiptDate;
	}
	public String getGlCode() {
		return glCode;
	}
	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
	public String getAccDesc() {
		return accDesc;
	}
	public void setAccDesc(String accDesc) {
		this.accDesc = accDesc;
	}
	public String getRefundFlag() {
		return refundFlag;
	}
	public void setRefundFlag(String refundFlag) {
		this.refundFlag = refundFlag;
	}
	public String getAdjustmentFlag() {
		return adjustmentFlag;
	}
	public void setAdjustmentFlag(String adjustmentFlag) {
		this.adjustmentFlag = adjustmentFlag;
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
	public BigDecimal getOtherAmnt() {
		return otherAmnt;
	}
	public void setOtherAmnt(BigDecimal otherAmnt) {
		this.otherAmnt = otherAmnt;
	}
	public BigDecimal getExcessAmnt() {
		return excessAmnt;
	}
	public void setExcessAmnt(BigDecimal excessAmnt) {
		this.excessAmnt = excessAmnt;
	}
	public BigDecimal getExcessThroughAdjAmnt() {
		return excessThroughAdjAmnt;
	}
	public void setExcessThroughAdjAmnt(BigDecimal excessThroughAdjAmnt) {
		this.excessThroughAdjAmnt = excessThroughAdjAmnt;
	}
	public BigDecimal getReceiptAmnt() {
		return receiptAmnt;
	}
	public void setReceiptAmnt(BigDecimal receiptAmnt) {
		this.receiptAmnt = receiptAmnt;
	}
	public String getIsChargeBackFlag() {
		return isChargeBackFlag;
	}
	public void setIsChargeBackFlag(String isChargeBackFlag) {
		this.isChargeBackFlag = isChargeBackFlag;
	}
    public BigDecimal getBalDepositeAmnt() {
        return balDepositeAmnt;
    }
    public void setBalDepositeAmnt(BigDecimal balDepositeAmnt) {
        this.balDepositeAmnt = balDepositeAmnt;
    } 
	
}
