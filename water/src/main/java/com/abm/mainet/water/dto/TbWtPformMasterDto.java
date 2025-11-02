package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtPformMasterDto implements Serializable {

    private static final long serialVersionUID = 9092085359944815707L;

    private Long pformMasterId;

    private String conditionCode;

    private Long connectionType;

    private Long dispSerialNo;

    private Long serviceId;

    private String isDeleted;

    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    public Long getPformMasterId() {
        return pformMasterId;
    }

    public void setPformMasterId(Long pformMasterId) {
        this.pformMasterId = pformMasterId;
    }

    public String getConditionCode() {
        return conditionCode;
    }

    public void setConditionCode(String conditionCode) {
        this.conditionCode = conditionCode;
    }

    public Long getConnectionType() {
        return connectionType;
    }

    public void setConnectionType(Long connectionType) {
        this.connectionType = connectionType;
    }

    public Long getDispSerialNo() {
        return dispSerialNo;
    }

    public void setDispSerialNo(Long dispSerialNo) {
        this.dispSerialNo = dispSerialNo;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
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

}
