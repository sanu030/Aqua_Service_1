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
@Table(name = "TB_WT_ADCR_ESCEWC_DET_HIST")
public class TbWtAdcrEscEwcDetHistEntity implements Serializable{

    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "H_ESCEWC_ID", precision = 12, scale = 0, nullable = false)
    private Long histId;
    
    @Column(name = "ESCEWC_ID")
    private Long nsconnescewcpk;

    @Column(name = "ADCR_ID")
    private Long adcrId;

    @Column(name = "DESCOF_PLAN")
    private String descOfPlan;
    @Column(name = "DATE_OF_APPROVAL")
    private Date dateOfApprv;
    @Column(name = "RESI_BUA")
    private Double resBuaArea;
    @Column(name = "RESI_BASE_AREA")
    private Double resBasementArea;
    @Column(name = "RESI_COVERED_AREA")
    private Double resCoveredArea;
    @Column(name = "RESI_ELIGIBLE_LEVY")
    private Double resEligibleArea;
    @Column(name = "RESI_EWC_RATE")
    private Double resEwcRate;
    @Column(name = "RESI_EWC_AMT_PAY")
    private Double resEwcAmountPayable;
    @Column(name = "COMM_BUA")
    private Double comBuaArea;
    @Column(name = "COMM_BASE_AREA")
    private Double comBasementArea;
    @Column(name = "COMM_COVERED_AREA")
    private Double comCoveredArea;
    @Column(name = "COMM_ELIGIBLE_LEVY")
    private Double comEligibleArea;
    @Column(name = "COMM_EWC_RATE")
    private Double comEwcRate;
    @Column(name = "COMM_EWC_AMT_PAY")
    private Double comEwcAmountPayable;

    @Column(name = "TOTAL_BUA")
    private Double totalBuaArea;
    @Column(name = "TOTAL_BASE_AREA")
    private Double totalBasementArea;

    @Column(name = "TOTAL_COVERED_AREA")
    private Double totalCoveredArea;
    @Column(name = "TOTAL_ELIGIBLE_LEVY")
    private Double totalBuaPlusBasement;

    @Column(name = "TOTAL_EWC_AMT_PAY")
    private Double totalEwcAmountPayable;
    @Column(name = "ESC_AMT_PAY")
    private Double totalEscAmountPayable;
    @Column(name = "TOTAL_PAYMENT_BAL")
    private Double totalPaymentBalance;

    @Column(name = "ADD_BLOCK_PERIOD")
    private Long blockPeriodYear;
    @Column(name = "EWC_ADD_BLOCK_CHARGES")
    private Long ewcChargesCutOff;
    @Column(name = "ESC_ADD_BLOCK_CHARGE")
    private Long escChargesCutOff;
    @Column(name = "RECEIPT_NO")
    private String receiptNo;
    @Column(name = "PAYMENT_MADE_AMT")
    private Double paymentMade;
    @Column(name = "PAYED_AMT_DATE")
    private Date paymentDate;
    @Column(name = "RESI_PAYMENT_BAL")
    private Double resPaymentBalance;
    @Column(name = "COMM_PAYMENT_BAL")
    private Double comPaymentBalance;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IDNNO")
    private String idnNo;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "CREATED_DATE", columnDefinition = "datetime")
    private Date createdDate;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", columnDefinition = "datetime")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC")
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    @Column(name = "UID")
    private String uid;

    @Column(name = "FLAG")
    private String flag;
    
    @Column(name = "H_STATUS")
    private String hStatus;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_ADCR_ESCEWC_DET_HIST", "H_ESCEWC_ID" };
    }

    public Long getHistId() {
        return histId;
    }

    public Long getNsconnescewcpk() {
        return nsconnescewcpk;
    }

    public Long getAdcrId() {
        return adcrId;
    }

    public String getDescOfPlan() {
        return descOfPlan;
    }

    public Date getDateOfApprv() {
        return dateOfApprv;
    }

    public Double getResBuaArea() {
        return resBuaArea;
    }

    public Double getResBasementArea() {
        return resBasementArea;
    }

    public Double getResCoveredArea() {
        return resCoveredArea;
    }

    public Double getResEligibleArea() {
        return resEligibleArea;
    }

    public Double getResEwcRate() {
        return resEwcRate;
    }

    public Double getResEwcAmountPayable() {
        return resEwcAmountPayable;
    }

    public Double getComBuaArea() {
        return comBuaArea;
    }

    public Double getComBasementArea() {
        return comBasementArea;
    }

    public Double getComCoveredArea() {
        return comCoveredArea;
    }

    public Double getComEligibleArea() {
        return comEligibleArea;
    }

    public Double getComEwcRate() {
        return comEwcRate;
    }

    public Double getComEwcAmountPayable() {
        return comEwcAmountPayable;
    }

    public Double getTotalBuaArea() {
        return totalBuaArea;
    }

    public Double getTotalBasementArea() {
        return totalBasementArea;
    }

    public Double getTotalCoveredArea() {
        return totalCoveredArea;
    }

    public Double getTotalBuaPlusBasement() {
        return totalBuaPlusBasement;
    }

    public Double getTotalEwcAmountPayable() {
        return totalEwcAmountPayable;
    }

    public Double getTotalEscAmountPayable() {
        return totalEscAmountPayable;
    }

    public Double getTotalPaymentBalance() {
        return totalPaymentBalance;
    }

    public Long getBlockPeriodYear() {
        return blockPeriodYear;
    }

    public Long getEwcChargesCutOff() {
        return ewcChargesCutOff;
    }

    public Long getEscChargesCutOff() {
        return escChargesCutOff;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public Double getPaymentMade() {
        return paymentMade;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public Double getResPaymentBalance() {
        return resPaymentBalance;
    }

    public Double getComPaymentBalance() {
        return comPaymentBalance;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public Long getOrgId() {
        return orgId;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public String getUid() {
        return uid;
    }

    public String getFlag() {
        return flag;
    }

    public String gethStatus() {
        return hStatus;
    }

    public void setHistId(Long histId) {
        this.histId = histId;
    }

    public void setNsconnescewcpk(Long nsconnescewcpk) {
        this.nsconnescewcpk = nsconnescewcpk;
    }

    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    }

    public void setDescOfPlan(String descOfPlan) {
        this.descOfPlan = descOfPlan;
    }

    public void setDateOfApprv(Date dateOfApprv) {
        this.dateOfApprv = dateOfApprv;
    }

    public void setResBuaArea(Double resBuaArea) {
        this.resBuaArea = resBuaArea;
    }

    public void setResBasementArea(Double resBasementArea) {
        this.resBasementArea = resBasementArea;
    }

    public void setResCoveredArea(Double resCoveredArea) {
        this.resCoveredArea = resCoveredArea;
    }

    public void setResEligibleArea(Double resEligibleArea) {
        this.resEligibleArea = resEligibleArea;
    }

    public void setResEwcRate(Double resEwcRate) {
        this.resEwcRate = resEwcRate;
    }

    public void setResEwcAmountPayable(Double resEwcAmountPayable) {
        this.resEwcAmountPayable = resEwcAmountPayable;
    }

    public void setComBuaArea(Double comBuaArea) {
        this.comBuaArea = comBuaArea;
    }

    public void setComBasementArea(Double comBasementArea) {
        this.comBasementArea = comBasementArea;
    }

    public void setComCoveredArea(Double comCoveredArea) {
        this.comCoveredArea = comCoveredArea;
    }

    public void setComEligibleArea(Double comEligibleArea) {
        this.comEligibleArea = comEligibleArea;
    }

    public void setComEwcRate(Double comEwcRate) {
        this.comEwcRate = comEwcRate;
    }

    public void setComEwcAmountPayable(Double comEwcAmountPayable) {
        this.comEwcAmountPayable = comEwcAmountPayable;
    }

    public void setTotalBuaArea(Double totalBuaArea) {
        this.totalBuaArea = totalBuaArea;
    }

    public void setTotalBasementArea(Double totalBasementArea) {
        this.totalBasementArea = totalBasementArea;
    }

    public void setTotalCoveredArea(Double totalCoveredArea) {
        this.totalCoveredArea = totalCoveredArea;
    }

    public void setTotalBuaPlusBasement(Double totalBuaPlusBasement) {
        this.totalBuaPlusBasement = totalBuaPlusBasement;
    }

    public void setTotalEwcAmountPayable(Double totalEwcAmountPayable) {
        this.totalEwcAmountPayable = totalEwcAmountPayable;
    }

    public void setTotalEscAmountPayable(Double totalEscAmountPayable) {
        this.totalEscAmountPayable = totalEscAmountPayable;
    }

    public void setTotalPaymentBalance(Double totalPaymentBalance) {
        this.totalPaymentBalance = totalPaymentBalance;
    }

    public void setBlockPeriodYear(Long blockPeriodYear) {
        this.blockPeriodYear = blockPeriodYear;
    }

    public void setEwcChargesCutOff(Long ewcChargesCutOff) {
        this.ewcChargesCutOff = ewcChargesCutOff;
    }

    public void setEscChargesCutOff(Long escChargesCutOff) {
        this.escChargesCutOff = escChargesCutOff;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public void setPaymentMade(Double paymentMade) {
        this.paymentMade = paymentMade;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void setResPaymentBalance(Double resPaymentBalance) {
        this.resPaymentBalance = resPaymentBalance;
    }

    public void setComPaymentBalance(Double comPaymentBalance) {
        this.comPaymentBalance = comPaymentBalance;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public void sethStatus(String hStatus) {
        this.hStatus = hStatus;
    }

}
