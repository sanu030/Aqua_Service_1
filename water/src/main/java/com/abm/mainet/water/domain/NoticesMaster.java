package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "TB_WT_NOTICES")
public class NoticesMaster implements Serializable {

	private static final long serialVersionUID = 2097677752776244932L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "NO_ID", precision = 20, scale = 0, nullable = false)
	// comments : Primary key of this table,one up generation no.
	private long noId;

	@Column(name = "CS_CCN")
	private String csCcn;

	@Column(name = "NOTICE_NO")
	private String noticeNo;

	@Column(name = "SAC_NO")
	private String sacNo;

	@Column(name = "SUBJECT")
	private String subject;

	@Column(name = "REFERENCE")
	private String reference;

	@Column(name = "REMINDER_LETTER_1")
	private String reminderLetter1;

	@Column(name = "REMINDER_LETTER_2")
	private String reminderLetter2;

	@Column(name = "REMINDER_LETTER_3")
	private String reminderLetter3;

	@Column(name = "FROM_DATE", nullable = true)
	private Date formDate;

	@Column(name = "TO_DATE", nullable = true)
	private Date toDate;

	@Column(name = "REFERENCE_DATE", nullable = true)
	private Date referenceDate;

	@Column(name = "MR2_DATE", nullable = true)
	private Date mr2Date;

	@Column(name = "CHANGE_IN_NAME", nullable = true)
	private String changeInName;

	@Column(name = "GUARANTOR_1", nullable = true)
	private String guarantor1;

	@Column(name = "GUARANTOR_2", nullable = true)
	private String guarantor2;

	@Column(name = "GUARANTOR_3", nullable = true)
	private String guarantor3;

	@Column(name = "GUARANTOR_4", nullable = true)
	private String guarantor4;

	@Column(name = "EXISTING_METER_CONDITION", nullable = true)
	private String existingMeterCondition;

	@Column(name = "NEW_METER_SIZE", nullable = false)
	private Long newMeterSize;

	@Column(name = "METER_DIAMETER", nullable = false)
	private Long meterDiameter;

	@Column(name = "BILL_CYCLE_ID", nullable = false)
	private Long billCyleId;

	@Column(name = "DD_AMOUNT", nullable = true)
	private BigDecimal ddAmount;

	@Column(name = "CONNBRK_RECONNECTION_AMT", nullable = true)
	private BigDecimal connbrkReconnectionAmt;

	@Column(name = "ADDITIONAL_DEPOSIT_AMT", nullable = true)
	private BigDecimal additionalDepositAmt;

	@Column(name = "OUTSTANDING_AMT", nullable = true)
	private BigDecimal outstandingAmt;

	@Column(name = "BEFORE_2001_AMT", nullable = true)
	private BigDecimal before2001Amt;

	@Column(name = "AFTER_2001_AMT", nullable = true)
	private BigDecimal after2001Amt;

	@Column(name = "TOTAL_DUE_AMT", nullable = true)
	private BigDecimal totalDueAmt;

	@Column(name = "FLAG", nullable = true)
	private String flag;

	@Column(name = "CREATED_BY", precision = 7, scale = 0, nullable = true)
	// comments : User id who update the data
	private Long createdBy;

	@Column(name = "CREATED_DATE", nullable = true)
	// comments : Date on which data is going to update
	private Date createdDate;

	@Column(name = "UPDATED_BY", precision = 7, scale = 0, nullable = true)
	// comments : User id who update the data
	private Long updatedBy;

	@Column(name = "UPDATED_DATE", nullable = true)
	// comments : Date on which data is going to update
	private Date updatedDate;

	@Column(name = "CS_NAME")
	private String csName;

	@Column(name = "CS_MNAME")
	private String csMname;

	@Column(name = "CS_LNAME")
	private String csLname;

	@Column(name = "MM_MTRNO", nullable = true)
	private String mmMtrNo;

	@Column(name = "MM_METER_SIZE_ID", nullable = true)
	private Long mmMeterSizeId;

	@Column(name = "MM_MTRMAKE", nullable = true)
	private String mmMtrMake;

	@Column(name = "LOC_ID", nullable = true)
	private Long locId;

	@Column(name = "LOC_NAME_ENG", nullable = true)
	private String locNameEng;

	@Column(name = "LOC_ADDRESS", nullable = true)
	private String locAddress;

	@Column(name = "LOC_PHONE1", nullable = true)
	private String locPhone1;

	@Column(name = "LOC_EMAIL", nullable = true)
	private String locEmail;

	@Column(name = "CS_COD_DWZID2", nullable = true)
	private Long csCodDwid2;

	@Column(name = "CS_COD_DWZID3", nullable = true)
	private Long csCodDwzid3;

	@Column(name = "CS_ADDRESS_LINE1", nullable = true)
	private String csAddressLine1;

	@Column(name = "CS_ADDRESS_LINE2", nullable = true)
	private String csAddressLine2;

	@Column(name = "CS_ADDRESS_LINE3", nullable = true)
	private String csAddressLine3;

	@Column(name = "CS_ADDRESS_LINE4", nullable = true)
	private String csAddressLine4;

	@Column(name = "COND_NO1", nullable = true)
	private String condNo1;

	@Column(name = "COND_NO2", nullable = true)
	private String condNo2;

	@Column(name = "COND_NO3", nullable = true)
	private String condNo3;

	@Column(name = "COND_NO4", nullable = true)
	private String condNo4;

	@Column(name = "COND_NO5", nullable = true)
	private String condNo5;

	@Column(name = "COND_NO6", nullable = true)
	private String condNo6;

	@Column(name = "COND_NO8", nullable = true)
	private String condNo8;

	@Column(name = "REMARK", nullable = true)
	private String remark;

	@Column(name = "REMARK2", nullable = true)
	private String remark2;

	@Column(name = "TOTAL_AMOUNT_IN_words", nullable = true)
	private String totalAmountInWords;

	public long getNoId() {
		return noId;
	}

	public void setNoId(long noId) {
		this.noId = noId;
	}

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

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_NOTICES", "NO_ID" };
	}

}
