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
@Table(name = "TB_WT_ADCR_ESCEWC_MAS")
public class TbWtAdcrEscEwcMasEntity implements Serializable{
   
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ADCR_ID")
    private Long adcrId;
    
    @Column(name = "MODE") 
    private String mode;
    
    @Column(name = "TOTAL_AMOUNT")
    private double totalAmount;
    
    @Column(name = "ESC_AMOUNT")
    private double escAmount;
    
    @Column(name = "EWC_AMOUNT")
    private double ewcAmount;
    
    @Column(name = "UID")
    private String uid;
    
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

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_ADCR_ESCEWC_MAS", "ADCR_ID" };
    }

    public Long getAdcrId() {
        return adcrId;
    }

    public String getMode() {
        return mode;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getEscAmount() {
        return escAmount;
    }

    public double getEwcAmount() {
        return ewcAmount;
    }

    public String getUid() {
        return uid;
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

    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setEscAmount(double escAmount) {
        this.escAmount = escAmount;
    }

    public void setEwcAmount(double ewcAmount) {
        this.ewcAmount = ewcAmount;
    }

    public void setUid(String uid) {
        this.uid = uid;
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
    
    
}
