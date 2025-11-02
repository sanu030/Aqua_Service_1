package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtComplianceRejectionDto implements Serializable{
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private Long comFormId;
    private String comFormRefNo;
   
    private Long idnId;
    private Long orgId;
    private Long locId;    
    
    private String remark;
    private String flag;
    
    private String isDeleted;
    private String lgIpMac;
    private String lgIpMacUpd;
    private Long createdBy;
    private Long updatedBy;
    private Date createdDate;
    private Date updatedDate;
    public Long getComFormId() {
        return comFormId;
    }
    public String getComFormRefNo() {
        return comFormRefNo;
    }
    public Long getIdnId() {
        return idnId;
    }
    public Long getOrgId() {
        return orgId;
    }
    public Long getLocId() {
        return locId;
    }
    public String getRemark() {
        return remark;
    }
    public String getFlag() {
        return flag;
    }
    public String getIsDeleted() {
        return isDeleted;
    }
    public String getLgIpMac() {
        return lgIpMac;
    }
    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }
    public Long getCreatedBy() {
        return createdBy;
    }
    public Long getUpdatedBy() {
        return updatedBy;
    }
    public Date getCreatedDate() {
        return createdDate;
    }
    public Date getUpdatedDate() {
        return updatedDate;
    }
    public void setComFormId(Long comFormId) {
        this.comFormId = comFormId;
    }
    public void setComFormRefNo(String comFormRefNo) {
        this.comFormRefNo = comFormRefNo;
    }
    public void setIdnId(Long idnId) {
        this.idnId = idnId;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
    public void setLocId(Long locId) {
        this.locId = locId;
    }
    public void setRemark(String remark) {
        this.remark = remark;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }
    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }
    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }
    
    
}
