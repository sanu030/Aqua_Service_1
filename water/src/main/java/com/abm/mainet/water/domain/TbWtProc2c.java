package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

/**
 * The persistent class for the tb_wt_proc2c database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_proc2c")
@NamedQuery(name = "TbWtProc2c.findAll", query = "SELECT t FROM TbWtProc2c t")
@Where(clause = "isDeleted='N'")
public class TbWtProc2c implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "NSCONNPROC2C", precision = 12, scale = 0, nullable = false)
    private Long nsconnproc2c;

    @Column(name = "DPROADDESCR")
    private String descDpRoad;
    @Column(name = "EXISTIODIOA")
    private String priorIodIoa;
    @Column(name = "DPROADLENGTH")
    private String partyLayLength;
    @Column(name = "DPROADTOTALLENGTH")
    private Double lengthOfRoad;
    @Column(name = "PRORATACHARGES")
    private Double proRataAmountPayable;
    @Column(name = "DPRECEIPTNO")
    private String receiptNo;
    /*
     * @Column(name = "ISDELETED") private String amountPaid;
     */
    @Column(name = "DPRECEIPTDATE")
    private Date paymentDate;
    @Column(name = "DPBALAMOUNT")
    private Double balanceAmount;
    @Column(name = "SKETCHATTACHED")
    private String fileName;
    @Column(name = "WORKCOMCERT")
    private String workCompCert;
    @Column(name = "DPROADNOTE")
    private String roadNote;
    @Column(name = "DPROADPFORMCOND")
    private String condnMsg;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "SURFACETYPE")
    private String roadType;
    
    @Column(name = "REQUWATERMAIN")
    private String sizeWaterMain;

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
    
    @Column(name = "Receipt_Remark")
    private String receiptRemark;

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_proc2c", "nsconnproc2c" };
    }

    public Long getNsconnproc2c() {
        return nsconnproc2c;
    }

    public void setNsconnproc2c(Long nsconnproc2c) {
        this.nsconnproc2c = nsconnproc2c;
    }

    public String getDescDpRoad() {
        return descDpRoad;
    }

    public void setDescDpRoad(String descDpRoad) {
        this.descDpRoad = descDpRoad;
    }

    public String getPriorIodIoa() {
        return priorIodIoa;
    }

    public void setPriorIodIoa(String priorIodIoa) {
        this.priorIodIoa = priorIodIoa;
    }

    public String getPartyLayLength() {
        return partyLayLength;
    }

    public void setPartyLayLength(String partyLayLength) {
        this.partyLayLength = partyLayLength;
    }

    public Double getLengthOfRoad() {
        return lengthOfRoad;
    }

    public void setLengthOfRoad(Double lengthOfRoad) {
        this.lengthOfRoad = lengthOfRoad;
    }

    public Double getProRataAmountPayable() {
        return proRataAmountPayable;
    }

    public void setProRataAmountPayable(Double proRataAmountPayable) {
        this.proRataAmountPayable = proRataAmountPayable;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Double getBalanceAmount() {
        return balanceAmount;
    }

    public void setBalanceAmount(Double balanceAmount) {
        this.balanceAmount = balanceAmount;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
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

    public String getWorkCompCert() {
        return workCompCert;
    }

    public void setWorkCompCert(String workCompCert) {
        this.workCompCert = workCompCert;
    }

    public String getRoadNote() {
        return roadNote;
    }

    public void setRoadNote(String roadNote) {
        this.roadNote = roadNote;
    }

    public String getCondnMsg() {
        return condnMsg;
    }

    public void setCondnMsg(String condnMsg) {
        this.condnMsg = condnMsg;
    }

    public String getRoadType() {
        return roadType;
    }

    public void setRoadType(String roadType) {
        this.roadType = roadType;
    }

    public String getSizeWaterMain() {
        return sizeWaterMain;
    }

    public void setSizeWaterMain(String sizeWaterMain) {
        this.sizeWaterMain = sizeWaterMain;
    }

	public String getReceiptRemark() {
		return receiptRemark;
	}

	public void setReceiptRemark(String receiptRemark) {
		this.receiptRemark = receiptRemark;
	}
    

}