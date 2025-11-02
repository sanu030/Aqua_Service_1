package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import org.codehaus.jackson.annotate.JsonIgnore;


public class Form32DetDTO implements Serializable{

    
    /**
     * 
     */
    private static final long serialVersionUID = 3964781504108988388L;
    
    private Long form32DetId;
    private String cnSizeExt;
    private String cnSizeInt;
    private String meterSize;
    private String meterNo;
    private String iR;
    private String meterMake;
    private String meterOwnerShip;
    private String meterLoc;
    private String cutOffSzExt;
    private String cutOffSzInt;
    @JsonIgnore
    private Form32DTO form32;
    
    private Long orgId;
    private String isDeleted;
    private String lpIpMac;
    private String lpIPMacUpd;
    private Long createdBy;
    private Long updatedBy;
    private Date createDate;
    private Date updateDate;
    
    public Form32DetDTO() {
        super();
    }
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
    public Form32DTO getForm32() {
        return form32;
    }
    public void setForm32(Form32DTO form32) {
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
    public Long getOrgId() {
        return orgId;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
}
