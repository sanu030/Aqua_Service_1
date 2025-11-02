package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.codehaus.jackson.annotate.JsonIgnore;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_FORM_32_DET")
public class Form32DetEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -5746592582303008395L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "form32DetId", nullable = false)
    private Long form32DetId;
    
    @Column(name = "cnSizeExt")
    private String cnSizeExt;
    
    @Column(name = "cnSizeInt")
    private String cnSizeInt;
    
    @Column(name = "meterSize")
    private String meterSize;
    
    @Column(name = "meterNo")
    private String meterNo;
    
    @Column(name = "iR")
    private String iR;
    
    @Column(name = "meterMake")
    private String meterMake;
    
    @Column(name = "meterOwnerShip")
    private String meterOwnerShip;
    
    @Column(name = "meterLoc")
    private String meterLoc;

    @Column(name = "cutOffSzExt")
    private String cutOffSzExt;
    
    @Column(name = "cutOffSzInt")
    private String cutOffSzInt;
    
    
    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER , cascade = CascadeType.ALL)
    @JoinColumn(name = "form32Id")
    private Form32Entity form32;
    
    @Column(name = "ORGID")
    private Long orgId;
    
    @Column(name = "isDeleted")
    private String isDeleted;
    
    @Column(name = "LG_IP_MAC")
    private String lpIpMac;
    
    @Column(name = "LG_IP_MAC_UPD")
    private String lpIPMacUpd;
    
    @Column(name = "CREATED_BY")
    private Long createdBy;
    
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE")
    private Date createDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updateDate;

    public Long getForm32DetId() {
        return form32DetId;
    }

    public void setForm32DetId(Long form32DetId) {
        this.form32DetId = form32DetId;
    }

    public String getCnSizeExt() {
        return cnSizeExt;
    }

    public void setCnSizeExt(String cnSizeExt) {
        this.cnSizeExt = cnSizeExt;
    }

    public String getCnSizeInt() {
        return cnSizeInt;
    }

    public void setCnSizeInt(String cnSizeInt) {
        this.cnSizeInt = cnSizeInt;
    }

    public String getMeterSize() {
        return meterSize;
    }

    public void setMeterSize(String meterSize) {
        this.meterSize = meterSize;
    }

    public String getMeterNo() {
        return meterNo;
    }

    public void setMeterNo(String meterNo) {
        this.meterNo = meterNo;
    }

    public String getiR() {
        return iR;
    }

    public void setiR(String iR) {
        this.iR = iR;
    }

    public String getMeterMake() {
        return meterMake;
    }

    public void setMeterMake(String meterMake) {
        this.meterMake = meterMake;
    }

    public String getMeterOwnerShip() {
        return meterOwnerShip;
    }

    public void setMeterOwnerShip(String meterOwnerShip) {
        this.meterOwnerShip = meterOwnerShip;
    }

    public String getMeterLoc() {
        return meterLoc;
    }

    public void setMeterLoc(String meterLoc) {
        this.meterLoc = meterLoc;
    }

    public String getCutOffSzExt() {
        return cutOffSzExt;
    }

    public void setCutOffSzExt(String cutOffSzExt) {
        this.cutOffSzExt = cutOffSzExt;
    }

    public String getCutOffSzInt() {
        return cutOffSzInt;
    }

    public void setCutOffSzInt(String cutOffSzInt) {
        this.cutOffSzInt = cutOffSzInt;
    }

    public Form32Entity getForm32() {
        return form32;
    }

    public void setForm32(Form32Entity form32) {
        this.form32 = form32;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getLpIpMac() {
        return lpIpMac;
    }

    public void setLpIpMac(String lpIpMac) {
        this.lpIpMac = lpIpMac;
    }

    public String getLpIPMacUpd() {
        return lpIPMacUpd;
    }

    public void setLpIPMacUpd(String lpIPMacUpd) {
        this.lpIPMacUpd = lpIPMacUpd;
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

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
    
    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_FORM_32_DET", "form32DetId" };
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
}
