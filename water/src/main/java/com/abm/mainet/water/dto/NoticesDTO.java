package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import org.springframework.context.annotation.Primary;

@Primary
public class NoticesDTO implements Serializable {
	/**
	 * @author dipesh mapare
	 */
	private static final long serialVersionUID = -926853055974764768L;

	private String csCcn;

	private String noticeNo;

	private String sacNo;

	private String subject;

	private String reference;

	private String reminderLetter1;

	private String reminderLetter2;

	private String reminderLetter3;

	private Date formDate;

	private Date toDate;

	private Date referenceDate;

	private Date mr2Date;

	private String changeInName;

	private String guarantor1;

	private String guarantor2;

	private String guarantor3;

	private String guarantor4;

	private String existingMeterCondition;

	private Long newMeterSize;

	private Long meterDiameter;

	private Long billCyleId;

	private BigDecimal ddAmount;

	private BigDecimal connbrkReconnectionAmt;

	private BigDecimal additionalDepositAmt;

	private BigDecimal outstandingAmt;

	private BigDecimal before2001Amt;

	private BigDecimal after2001Amt;

	private BigDecimal totalDueAmt;

	private String flag;

	private Long createdBy;

	private Date createdDate;

	private Long updatedBy;

	private Date updatedDate;

	private String csName;

	private String csMname;

	private String csLname;

	private String mmMtrNo;

	private Long mmMeterSizeId;

	private String mmMtrMake;

	private Long locId;

	private String locNameEng;

	private String locAddress;

	private String locPhone1;

	private String locEmail;

	private Long csCodDwid2;

	private Long csCodDwzid3;

	private String csAddressLine1;

	private String csAddressLine2;

	private String csAddressLine3;

	private String csAddressLine4;

	private String condNo1;

	private String condNo2;

	private String condNo3;

	private String condNo4;

	private String condNo5;

	private String condNo6;

	private String condNo8;

	private String remark;

	private String remark2;

	private String totalAmountInWords;

	public String getCsCcn() {
		return csCcn;
	}

	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}

	public String getNoticeNo() {
		return noticeNo;
	}

	public void setNoticeNo(String noticeNo) {
		this.noticeNo = noticeNo;
	}

	public String getSacNo() {
		return sacNo;
	}

	public void setSacNo(String sacNo) {
		this.sacNo = sacNo;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getReminderLetter1() {
		return reminderLetter1;
	}

	public void setReminderLetter1(String reminderLetter1) {
		this.reminderLetter1 = reminderLetter1;
	}

	public String getReminderLetter2() {
		return reminderLetter2;
	}

	public void setReminderLetter2(String reminderLetter2) {
		this.reminderLetter2 = reminderLetter2;
	}

	public String getReminderLetter3() {
		return reminderLetter3;
	}

	public void setReminderLetter3(String reminderLetter3) {
		this.reminderLetter3 = reminderLetter3;
	}

	public Date getFormDate() {
		return formDate;
	}

	public void setFormDate(Date formDate) {
		this.formDate = formDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public Date getReferenceDate() {
		return referenceDate;
	}

	public void setReferenceDate(Date referenceDate) {
		this.referenceDate = referenceDate;
	}

	public Date getMr2Date() {
		return mr2Date;
	}

	public void setMr2Date(Date mr2Date) {
		this.mr2Date = mr2Date;
	}

	public String getChangeInName() {
		return changeInName;
	}

	public void setChangeInName(String changeInName) {
		this.changeInName = changeInName;
	}

	public String getGuarantor1() {
		return guarantor1;
	}

	public void setGuarantor1(String guarantor1) {
		this.guarantor1 = guarantor1;
	}

	public String getGuarantor2() {
		return guarantor2;
	}

	public void setGuarantor2(String guarantor2) {
		this.guarantor2 = guarantor2;
	}

	public String getGuarantor3() {
		return guarantor3;
	}

	public void setGuarantor3(String guarantor3) {
		this.guarantor3 = guarantor3;
	}

	public String getGuarantor4() {
		return guarantor4;
	}

	public void setGuarantor4(String guarantor4) {
		this.guarantor4 = guarantor4;
	}

	public String getExistingMeterCondition() {
		return existingMeterCondition;
	}

	public void setExistingMeterCondition(String existingMeterCondition) {
		this.existingMeterCondition = existingMeterCondition;
	}

	public Long getNewMeterSize() {
		return newMeterSize;
	}

	public void setNewMeterSize(Long newMeterSize) {
		this.newMeterSize = newMeterSize;
	}

	public Long getMeterDiameter() {
		return meterDiameter;
	}

	public void setMeterDiameter(Long meterDiameter) {
		this.meterDiameter = meterDiameter;
	}

	public Long getBillCyleId() {
		return billCyleId;
	}

	public void setBillCyleId(Long billCyleId) {
		this.billCyleId = billCyleId;
	}

	public BigDecimal getDdAmount() {
		return ddAmount;
	}

	public void setDdAmount(BigDecimal ddAmount) {
		this.ddAmount = ddAmount;
	}

	public BigDecimal getConnbrkReconnectionAmt() {
		return connbrkReconnectionAmt;
	}

	public void setConnbrkReconnectionAmt(BigDecimal connbrkReconnectionAmt) {
		this.connbrkReconnectionAmt = connbrkReconnectionAmt;
	}

	public BigDecimal getAdditionalDepositAmt() {
		return additionalDepositAmt;
	}

	public void setAdditionalDepositAmt(BigDecimal additionalDepositAmt) {
		this.additionalDepositAmt = additionalDepositAmt;
	}

	public BigDecimal getOutstandingAmt() {
		return outstandingAmt;
	}

	public void setOutstandingAmt(BigDecimal outstandingAmt) {
		this.outstandingAmt = outstandingAmt;
	}

	public BigDecimal getBefore2001Amt() {
		return before2001Amt;
	}

	public void setBefore2001Amt(BigDecimal before2001Amt) {
		this.before2001Amt = before2001Amt;
	}

	public BigDecimal getAfter2001Amt() {
		return after2001Amt;
	}

	public void setAfter2001Amt(BigDecimal after2001Amt) {
		this.after2001Amt = after2001Amt;
	}

	public BigDecimal getTotalDueAmt() {
		return totalDueAmt;
	}

	public void setTotalDueAmt(BigDecimal totalDueAmt) {
		this.totalDueAmt = totalDueAmt;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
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

	public String getCsName() {
		return csName;
	}

	public void setCsName(String csName) {
		this.csName = csName;
	}

	public String getCsMname() {
		return csMname;
	}

	public void setCsMname(String csMname) {
		this.csMname = csMname;
	}

	public String getCsLname() {
		return csLname;
	}

	public void setCsLname(String csLname) {
		this.csLname = csLname;
	}

	public String getMmMtrNo() {
		return mmMtrNo;
	}

	public void setMmMtrNo(String mmMtrNo) {
		this.mmMtrNo = mmMtrNo;
	}

	public Long getMmMeterSizeId() {
		return mmMeterSizeId;
	}

	public void setMmMeterSizeId(Long mmMeterSizeId) {
		this.mmMeterSizeId = mmMeterSizeId;
	}

	public String getMmMtrMake() {
		return mmMtrMake;
	}

	public void setMmMtrMake(String mmMtrMake) {
		this.mmMtrMake = mmMtrMake;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public String getLocNameEng() {
		return locNameEng;
	}

	public void setLocNameEng(String locNameEng) {
		this.locNameEng = locNameEng;
	}

	public String getLocAddress() {
		return locAddress;
	}

	public void setLocAddress(String locAddress) {
		this.locAddress = locAddress;
	}

	public String getLocPhone1() {
		return locPhone1;
	}

	public void setLocPhone1(String locPhone1) {
		this.locPhone1 = locPhone1;
	}

	public String getLocEmail() {
		return locEmail;
	}

	public void setLocEmail(String locEmail) {
		this.locEmail = locEmail;
	}

	public Long getCsCodDwid2() {
		return csCodDwid2;
	}

	public void setCsCodDwid2(Long csCodDwid2) {
		this.csCodDwid2 = csCodDwid2;
	}

	public Long getCsCodDwzid3() {
		return csCodDwzid3;
	}

	public void setCsCodDwzid3(Long csCodDwzid3) {
		this.csCodDwzid3 = csCodDwzid3;
	}

	public String getCsAddressLine1() {
		return csAddressLine1;
	}

	public void setCsAddressLine1(String csAddressLine1) {
		this.csAddressLine1 = csAddressLine1;
	}

	public String getCsAddressLine2() {
		return csAddressLine2;
	}

	public void setCsAddressLine2(String csAddressLine2) {
		this.csAddressLine2 = csAddressLine2;
	}

	public String getCsAddressLine3() {
		return csAddressLine3;
	}

	public void setCsAddressLine3(String csAddressLine3) {
		this.csAddressLine3 = csAddressLine3;
	}

	public String getCsAddressLine4() {
		return csAddressLine4;
	}

	public void setCsAddressLine4(String csAddressLine4) {
		this.csAddressLine4 = csAddressLine4;
	}

	public String getCondNo1() {
		return condNo1;
	}

	public void setCondNo1(String condNo1) {
		this.condNo1 = condNo1;
	}

	public String getCondNo2() {
		return condNo2;
	}

	public void setCondNo2(String condNo2) {
		this.condNo2 = condNo2;
	}

	public String getCondNo3() {
		return condNo3;
	}

	public void setCondNo3(String condNo3) {
		this.condNo3 = condNo3;
	}

	public String getCondNo4() {
		return condNo4;
	}

	public void setCondNo4(String condNo4) {
		this.condNo4 = condNo4;
	}

	public String getCondNo5() {
		return condNo5;
	}

	public void setCondNo5(String condNo5) {
		this.condNo5 = condNo5;
	}

	public String getCondNo6() {
		return condNo6;
	}

	public void setCondNo6(String condNo6) {
		this.condNo6 = condNo6;
	}

	public String getCondNo8() {
		return condNo8;
	}

	public void setCondNo8(String condNo8) {
		this.condNo8 = condNo8;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getRemark2() {
		return remark2;
	}

	public void setRemark2(String remark2) {
		this.remark2 = remark2;
	}

	public String getTotalAmountInWords() {
		return totalAmountInWords;
	}

	public void setTotalAmountInWords(String totalAmountInWords) {
		this.totalAmountInWords = totalAmountInWords;
	}
	
	

}
