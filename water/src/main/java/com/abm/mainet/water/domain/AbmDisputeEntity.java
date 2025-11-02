package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Table(name="abm_dispute")
@Entity
public class AbmDisputeEntity implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1331504220686158312L;

	/**
	 * 
	 */

	@Column(name="DISP_ID")
	@Id	    
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
	private Long dispId;
	
	@Column(name="CREATEDAT")
	private Long createdat;

	@Column(name="CREATEDBY")
	private Long createdby;

	@Column(name="CREATEDDATETIME")
	private Date createddatetime;

	@Column(name="DISP_ADDTL_CHARGE")
	private Double dispAddtlCharge;

	@Column(name="DISP_BILL_ID")
	private Long dispBillId;

	@Column(name="DISP_CASE_N")
	private String dispCaseN;

	@Column(name="DISP_CORR_AMT")
	private Double dispCorrAmt;

	@Column(name="DISP_CR_DR_ID")
	private Long dispCrDrId;

	@Column(name="DISP_DATEX")
	private Date dispDatex;

	@Column(name="DISP_DATEY")
	private Date dispDatey;

	@Column(name="DISP_DISPUTE_DATE")
	private Date dispDisputeDate;

	@Column(name="DISP_DISPUTE_REASON")
	private String dispDisputeReason;

	@Column(name="DISP_NEW_CSMP_BILLED")
	private Long dispNewCsmpBilled;

	@Column(name="DISP_NEW_CSMP_KL")
	private Long dispNewCsmpKl;

	@Column(name="DISP_READING_X")
	private Long dispReadingX;

	@Column(name="DISP_READING_Y")
	private Long dispReadingY;

	@Column(name="DISP_REASON_ID")
	private Long dispReasonId;

	@Column(name="DISP_RECEIPT_ID")
	private Double dispReceiptId;

	@Column(name="DISP_SANCTION_N")
	private String dispSanctionN;

	@Column(name="DISP_STATUS_ID")
	private Long dispStatusId;

	@Column(name="DISP_STL_GAP_ID")
	private Double dispStlGapId;

	@Column(name="DISP_STL_MSTAT_ID")
	private Double dispStlMstatId;

	@Column(name="DISP_STLMNT_DATE")
	private Date dispStlmntDate;
	
	@Column(name="ISDELETED")
	private String isdeleted;

	@Column(name="LASTUPDATEDAT")
	private Long lastupdatedat;

	@Column(name="LASTUPDATEDBY")
	private Long lastupdatedby;

	@Column(name="LASTUPDATEDDATETIME")
	private Date lastupdateddatetime;

	public Long getDispId() {
		return dispId;
	}

	public void setDispId(Long dispId) {
		this.dispId = dispId;
	}

	public Long getCreatedat() {
		return createdat;
	}

	public void setCreatedat(Long createdat) {
		this.createdat = createdat;
	}

	public Long getCreatedby() {
		return createdby;
	}

	public void setCreatedby(Long createdby) {
		this.createdby = createdby;
	}

	public Date getCreateddatetime() {
		return createddatetime;
	}

	public void setCreateddatetime(Date createddatetime) {
		this.createddatetime = createddatetime;
	}

	public Double getDispAddtlCharge() {
		return dispAddtlCharge;
	}

	public void setDispAddtlCharge(Double dispAddtlCharge) {
		this.dispAddtlCharge = dispAddtlCharge;
	}

	public Long getDispBillId() {
		return dispBillId;
	}

	public void setDispBillId(Long dispBillId) {
		this.dispBillId = dispBillId;
	}

	public String getDispCaseN() {
		return dispCaseN;
	}

	public void setDispCaseN(String dispCaseN) {
		this.dispCaseN = dispCaseN;
	}

	public Double getDispCorrAmt() {
		return dispCorrAmt;
	}

	public void setDispCorrAmt(Double dispCorrAmt) {
		this.dispCorrAmt = dispCorrAmt;
	}

	public Long getDispCrDrId() {
		return dispCrDrId;
	}

	public void setDispCrDrId(Long dispCrDrId) {
		this.dispCrDrId = dispCrDrId;
	}

	public Date getDispDatex() {
		return dispDatex;
	}

	public void setDispDatex(Date dispDatex) {
		this.dispDatex = dispDatex;
	}

	public Date getDispDatey() {
		return dispDatey;
	}

	public void setDispDatey(Date dispDatey) {
		this.dispDatey = dispDatey;
	}

	public Date getDispDisputeDate() {
		return dispDisputeDate;
	}

	public void setDispDisputeDate(Date dispDisputeDate) {
		this.dispDisputeDate = dispDisputeDate;
	}

	public String getDispDisputeReason() {
		return dispDisputeReason;
	}

	public void setDispDisputeReason(String dispDisputeReason) {
		this.dispDisputeReason = dispDisputeReason;
	}

	public Long getDispNewCsmpBilled() {
		return dispNewCsmpBilled;
	}

	public void setDispNewCsmpBilled(Long dispNewCsmpBilled) {
		this.dispNewCsmpBilled = dispNewCsmpBilled;
	}

	public Long getDispNewCsmpKl() {
		return dispNewCsmpKl;
	}

	public void setDispNewCsmpKl(Long dispNewCsmpKl) {
		this.dispNewCsmpKl = dispNewCsmpKl;
	}

	public Long getDispReadingX() {
		return dispReadingX;
	}

	public void setDispReadingX(Long dispReadingX) {
		this.dispReadingX = dispReadingX;
	}

	public Long getDispReadingY() {
		return dispReadingY;
	}

	public void setDispReadingY(Long dispReadingY) {
		this.dispReadingY = dispReadingY;
	}

	public Long getDispReasonId() {
		return dispReasonId;
	}

	public void setDispReasonId(Long dispReasonId) {
		this.dispReasonId = dispReasonId;
	}

	public Double getDispReceiptId() {
		return dispReceiptId;
	}

	public void setDispReceiptId(Double dispReceiptId) {
		this.dispReceiptId = dispReceiptId;
	}

	public String getDispSanctionN() {
		return dispSanctionN;
	}

	public void setDispSanctionN(String dispSanctionN) {
		this.dispSanctionN = dispSanctionN;
	}

	public Long getDispStatusId() {
		return dispStatusId;
	}

	public void setDispStatusId(Long dispStatusId) {
		this.dispStatusId = dispStatusId;
	}

	public Double getDispStlGapId() {
		return dispStlGapId;
	}

	public void setDispStlGapId(Double dispStlGapId) {
		this.dispStlGapId = dispStlGapId;
	}

	public Double getDispStlMstatId() {
		return dispStlMstatId;
	}

	public void setDispStlMstatId(Double dispStlMstatId) {
		this.dispStlMstatId = dispStlMstatId;
	}

	public Date getDispStlmntDate() {
		return dispStlmntDate;
	}

	public void setDispStlmntDate(Date dispStlmntDate) {
		this.dispStlmntDate = dispStlmntDate;
	}

	public String getIsdeleted() {
		return isdeleted;
	}

	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}

	public Long getLastupdatedat() {
		return lastupdatedat;
	}

	public void setLastupdatedat(Long lastupdatedat) {
		this.lastupdatedat = lastupdatedat;
	}

	public Long getLastupdatedby() {
		return lastupdatedby;
	}

	public void setLastupdatedby(Long lastupdatedby) {
		this.lastupdatedby = lastupdatedby;
	}

	public Date getLastupdateddatetime() {
		return lastupdateddatetime;
	}

	public void setLastupdateddatetime(Date lastupdateddatetime) {
		this.lastupdateddatetime = lastupdateddatetime;
	}
	
	
}
