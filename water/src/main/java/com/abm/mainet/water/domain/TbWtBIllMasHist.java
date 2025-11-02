package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

/**
 * @author Rahul.Yadav
 * @since 17 Jan 2017
 */
@Primary @Entity
@Table(name = "TB_WT_BILL_MAS_HIST")
public class TbWtBIllMasHist implements Serializable {
    private static final long serialVersionUID = 8055787525124886741L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "H_BMIDNO", precision = 12, scale = 0, nullable = false)
    private long hBmidno;

    @Column(name = "BM_IDNO", nullable = false)
    private long bmIdno;

    // ----------------------------------------------------------------------
    // ENTITY DATA FIELDS
    // ----------------------------------------------------------------------
    @Column(name = "CS_ID", nullable = false)
    private Long csIdn;

    @Column(name = "BM_YEAR", nullable = false)
    private Long bmYear;

    @Temporal(TemporalType.DATE)
    @Column(name = "BM_BILLDT")
    private Date bmBilldt;

    @Temporal(TemporalType.DATE)
    @Column(name = "BM_FROMDT", nullable = false)
    private Date bmFromdt;

    @Temporal(TemporalType.DATE)
    @Column(name = "BM_TODT", nullable = false)
    private Date bmTodt;

    @Temporal(TemporalType.DATE)
    @Column(name = "BM_DUEDATE")
    private Date bmDuedate;

    @Column(name = "BM_TOTAL_AMOUNT")
    private double bmTotalAmount;

    @Column(name = "BM_TOTAL_BAL_AMOUNT")
    private double bmTotalBalAmount;

    @Column(name = "BM_INT_VALUE")
    private double bmIntValue;

    @Column(name = "BM_TOTAL_ARREARS")
    private double bmTotalArrears;

    @Column(name = "BM_TOTAL_OUTSTANDING")
    private double bmTotalOutstanding;

    @Column(name = "BM_TOTAL_ARREARS_WITHOUT_INT")
    private double bmTotalArrearsWithoutInt;

    @Column(name = "BM_TOTAL_CUM_INT_ARREARS")
    private double bmTotalCumIntArrears;

    @Column(name = "BM_TOATL_INT")
    private double bmToatlInt;

    @Column(name = "BM_LAST_RCPTAMT")
    private double bmLastRcptamt;

    @Temporal(TemporalType.DATE)
    @Column(name = "BM_LAST_RCPTDT")
    private Date bmLastRcptdt;

    @Column(name = "BM_TOATL_REBATE")
    private double bmToatlRebate;

    @Column(name = "BM_PAID_FLAG", length = 1)
    private String bmPaidFlag;

    @Column(name = "BM_FLAG_JV_POST", length = 1)
    private String flagJvPost;

    @Temporal(TemporalType.DATE)
    @Column(name = "BM_DIST_DATE")
    private Date distDate;

    @Column(name = "BM_REMARKS")
    private String bmRemarks;

    @Temporal(TemporalType.DATE)
    @Column(name = "BM_PRINTDATE")
    private Date bmPrintdate;

    @Column(name = "WT_V1")
    private String wtV1;

    @Column(name = "WT_N1")
    private BigDecimal wtN1;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "WT_D1")
    private Date wtD1;

    @Column(name = "WT_LO1", length = 1)
    private String wtLo1;

    @Column(name = "ORGID", nullable = false)
    private Long orgid;

    @Column(name = "CREATED_BY", nullable = false)
    private Long userId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE", nullable = false)
    private Date lmoddate;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC", length = 100)
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD", length = 100)
    private String lgIpMacUpd;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "BM_INT_FROM")
    private Date intFrom;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "BM_INT_TO")
    private Date intTo;

    @Column(name = "RM_RCPTID")
    private Long rmRcptid;

    @Column(name = "BM_NO")
    private String bmNo;

    @Column(name = "BM_GEN_FLAG", length = 1)
    private String genFlag;

    @Column(name = "BM_ACTUAL_ARR_AMOUNT")
    private double bmActualArrearsAmt;

    @Column(name = "BM_BILL_APPROVED", length = 1)
    private String bmAuthFlag;

    @Column(name = "BM_BILL_APPROVED_BY")
    private String bmBillApproveBy;

    @Column(name = "BM_BILL_APPROVAL_DATE")
    private Date bmBillApproveDate;

    @Column(name = "BM_CYCLE_ID")
    private Long cycleId;

    @Column(name = "BM_CMR_ID")
    private Long mtrReadingId;

    @Column(name = "BM_BILL_TYPE")
    private Long bmBillType;

    @Column(name = "BM_BILL_CONSUMPTION")
    private double bmBillConsumption;

    @Column(name = "BM_BILL_CONSUMPTION_DAYS")
    private double bmBillConsumptionDays;

    @Column(name = "BM_BILL_DISPUTE")
    private String bmbillDispute;

    @Column(name = "BM_BILL_PRINT")
    private String bmbillPrint;

    @Column(name = "BM_BILL_STAT")
    private String bmbillStat;

    @Column(name = "BM_BILL_DELAY")
    private String bmbillDelay;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "H_STATUS", length = 1, nullable = true)
    private String hStatus;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_BILL_MAS_HIST", "H_BMIDNO" };
    }

    public long gethBmidno() {
        return hBmidno;
    }

    public void sethBmidno(final long hBmidno) {
        this.hBmidno = hBmidno;
    }

    public long getBmIdno() {
        return bmIdno;
    }

    public void setBmIdno(final long bmIdno) {
        this.bmIdno = bmIdno;
    }

    public Long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(final Long csIdn) {
        this.csIdn = csIdn;
    }

    public Long getBmYear() {
        return bmYear;
    }

    public void setBmYear(final Long bmYear) {
        this.bmYear = bmYear;
    }

    public Date getBmBilldt() {
        return bmBilldt;
    }

    public void setBmBilldt(final Date bmBilldt) {
        this.bmBilldt = bmBilldt;
    }

    public Date getBmFromdt() {
        return bmFromdt;
    }

    public void setBmFromdt(final Date bmFromdt) {
        this.bmFromdt = bmFromdt;
    }

    public Date getBmTodt() {
        return bmTodt;
    }

    public void setBmTodt(final Date bmTodt) {
        this.bmTodt = bmTodt;
    }

    public Date getBmDuedate() {
        return bmDuedate;
    }

    public void setBmDuedate(final Date bmDuedate) {
        this.bmDuedate = bmDuedate;
    }

    public Double getBmTotalAmount() {
        return bmTotalAmount;
    }

    public void setBmTotalAmount(final Double bmTotalAmount) {
        this.bmTotalAmount = bmTotalAmount;
    }

    public Double getBmTotalBalAmount() {
        return bmTotalBalAmount;
    }

    public void setBmTotalBalAmount(final Double bmTotalBalAmount) {
        this.bmTotalBalAmount = bmTotalBalAmount;
    }

    public Double getBmIntValue() {
        return bmIntValue;
    }

    public void setBmIntValue(final Double bmIntValue) {
        this.bmIntValue = bmIntValue;
    }

    public Double getBmTotalArrears() {
        return bmTotalArrears;
    }

    public void setBmTotalArrears(final Double bmTotalArrears) {
        this.bmTotalArrears = bmTotalArrears;
    }

    public Double getBmTotalOutstanding() {
        return bmTotalOutstanding;
    }

    public void setBmTotalOutstanding(final Double bmTotalOutstanding) {
        this.bmTotalOutstanding = bmTotalOutstanding;
    }

    public Double getBmTotalArrearsWithoutInt() {
        return bmTotalArrearsWithoutInt;
    }

    public void setBmTotalArrearsWithoutInt(final Double bmTotalArrearsWithoutInt) {
        this.bmTotalArrearsWithoutInt = bmTotalArrearsWithoutInt;
    }

    public Double getBmTotalCumIntArrears() {
        return bmTotalCumIntArrears;
    }

    public void setBmTotalCumIntArrears(final Double bmTotalCumIntArrears) {
        this.bmTotalCumIntArrears = bmTotalCumIntArrears;
    }

    public Double getBmToatlInt() {
        return bmToatlInt;
    }

    public void setBmToatlInt(final Double bmToatlInt) {
        this.bmToatlInt = bmToatlInt;
    }

    public Double getBmLastRcptamt() {
        return bmLastRcptamt;
    }

    public void setBmLastRcptamt(final Double bmLastRcptamt) {
        this.bmLastRcptamt = bmLastRcptamt;
    }

    public Date getBmLastRcptdt() {
        return bmLastRcptdt;
    }

    public void setBmLastRcptdt(final Date bmLastRcptdt) {
        this.bmLastRcptdt = bmLastRcptdt;
    }

    public Double getBmToatlRebate() {
        return bmToatlRebate;
    }

    public void setBmToatlRebate(final Double bmToatlRebate) {
        this.bmToatlRebate = bmToatlRebate;
    }

    public String getBmPaidFlag() {
        return bmPaidFlag;
    }

    public void setBmPaidFlag(final String bmPaidFlag) {
        this.bmPaidFlag = bmPaidFlag;
    }

    public String getFlagJvPost() {
        return flagJvPost;
    }

    public void setFlagJvPost(String flagJvPost) {
        this.flagJvPost = flagJvPost;
    }

    public Date getDistDate() {
        return distDate;
    }

    public void setDistDate(Date distDate) {
        this.distDate = distDate;
    }

    public String getBmRemarks() {
        return bmRemarks;
    }

    public void setBmRemarks(String bmRemarks) {
        this.bmRemarks = bmRemarks;
    }

    public Date getBmPrintdate() {
        return bmPrintdate;
    }

    public void setBmPrintdate(Date bmPrintdate) {
        this.bmPrintdate = bmPrintdate;
    }

    public String getWtV1() {
        return wtV1;
    }

    public void setWtV1(String wtV1) {
        this.wtV1 = wtV1;
    }

    public BigDecimal getWtN1() {
        return wtN1;
    }

    public void setWtN1(BigDecimal wtN1) {
        this.wtN1 = wtN1;
    }

    public Date getWtD1() {
        return wtD1;
    }

    public void setWtD1(Date wtD1) {
        this.wtD1 = wtD1;
    }

    public String getWtLo1() {
        return wtLo1;
    }

    public void setWtLo1(String wtLo1) {
        this.wtLo1 = wtLo1;
    }

    public Long getOrgid() {
        return orgid;
    }

    public void setOrgid(Long orgid) {
        this.orgid = orgid;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Date getLmoddate() {
        return lmoddate;
    }

    public void setLmoddate(Date lmoddate) {
        this.lmoddate = lmoddate;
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

    public Date getIntFrom() {
        return intFrom;
    }

    public void setIntFrom(Date intFrom) {
        this.intFrom = intFrom;
    }

    public Date getIntTo() {
        return intTo;
    }

    public void setIntTo(Date intTo) {
        this.intTo = intTo;
    }

    public Long getRmRcptid() {
        return rmRcptid;
    }

    public void setRmRcptid(Long rmRcptid) {
        this.rmRcptid = rmRcptid;
    }

    public String getBmNo() {
        return bmNo;
    }

    public void setBmNo(String bmNo) {
        this.bmNo = bmNo;
    }

    public String getGenFlag() {
        return genFlag;
    }

    public void setGenFlag(String genFlag) {
        this.genFlag = genFlag;
    }

    public double getBmActualArrearsAmt() {
        return bmActualArrearsAmt;
    }

    public void setBmActualArrearsAmt(double bmActualArrearsAmt) {
        this.bmActualArrearsAmt = bmActualArrearsAmt;
    }

    public String getBmAuthFlag() {
        return bmAuthFlag;
    }

    public void setBmAuthFlag(String bmAuthFlag) {
        this.bmAuthFlag = bmAuthFlag;
    }

    public String getBmBillApproveBy() {
        return bmBillApproveBy;
    }

    public void setBmBillApproveBy(String bmBillApproveBy) {
        this.bmBillApproveBy = bmBillApproveBy;
    }

    public Date getBmBillApproveDate() {
        return bmBillApproveDate;
    }

    public void setBmBillApproveDate(Date bmBillApproveDate) {
        this.bmBillApproveDate = bmBillApproveDate;
    }

    public Long getCycleId() {
        return cycleId;
    }

    public void setCycleId(Long cycleId) {
        this.cycleId = cycleId;
    }

    public Long getMtrReadingId() {
        return mtrReadingId;
    }

    public void setMtrReadingId(Long mtrReadingId) {
        this.mtrReadingId = mtrReadingId;
    }

    public Long getBmBillType() {
        return bmBillType;
    }

    public void setBmBillType(Long bmBillType) {
        this.bmBillType = bmBillType;
    }

    public double getBmBillConsumption() {
        return bmBillConsumption;
    }

    public void setBmBillConsumption(double bmBillConsumption) {
        this.bmBillConsumption = bmBillConsumption;
    }

    public double getBmBillConsumptionDays() {
        return bmBillConsumptionDays;
    }

    public void setBmBillConsumptionDays(double bmBillConsumptionDays) {
        this.bmBillConsumptionDays = bmBillConsumptionDays;
    }

    public String getBmbillDispute() {
        return bmbillDispute;
    }

    public void setBmbillDispute(String bmbillDispute) {
        this.bmbillDispute = bmbillDispute;
    }

    public String getBmbillPrint() {
        return bmbillPrint;
    }

    public void setBmbillPrint(String bmbillPrint) {
        this.bmbillPrint = bmbillPrint;
    }

    public String getBmbillStat() {
        return bmbillStat;
    }

    public void setBmbillStat(String bmbillStat) {
        this.bmbillStat = bmbillStat;
    }

    public String getBmbillDelay() {
        return bmbillDelay;
    }

    public void setBmbillDelay(String bmbillDelay) {
        this.bmbillDelay = bmbillDelay;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String gethStatus() {
        return hStatus;
    }

    public void sethStatus(String hStatus) {
        this.hStatus = hStatus;
    }

    public void setBmTotalAmount(double bmTotalAmount) {
        this.bmTotalAmount = bmTotalAmount;
    }

    public void setBmTotalBalAmount(double bmTotalBalAmount) {
        this.bmTotalBalAmount = bmTotalBalAmount;
    }

    public void setBmIntValue(double bmIntValue) {
        this.bmIntValue = bmIntValue;
    }

    public void setBmTotalArrears(double bmTotalArrears) {
        this.bmTotalArrears = bmTotalArrears;
    }

    public void setBmTotalOutstanding(double bmTotalOutstanding) {
        this.bmTotalOutstanding = bmTotalOutstanding;
    }

    public void setBmTotalArrearsWithoutInt(double bmTotalArrearsWithoutInt) {
        this.bmTotalArrearsWithoutInt = bmTotalArrearsWithoutInt;
    }

    public void setBmTotalCumIntArrears(double bmTotalCumIntArrears) {
        this.bmTotalCumIntArrears = bmTotalCumIntArrears;
    }

    public void setBmToatlInt(double bmToatlInt) {
        this.bmToatlInt = bmToatlInt;
    }

    public void setBmLastRcptamt(double bmLastRcptamt) {
        this.bmLastRcptamt = bmLastRcptamt;
    }

    public void setBmToatlRebate(double bmToatlRebate) {
        this.bmToatlRebate = bmToatlRebate;
    }

}