package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.Date;

public class ReceiptReissueDTO implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private Long reissueId;
    private Long receiptId;
    private Long deptId;
    private Long orgId;
    private Long createdBy;
    private Long createdAt;
    private Date createdDate;
    private String lgIpMac;
    private String flag;
    
    public Long getReissueId() {
        return reissueId;
    }
    public Long getReceiptId() {
        return receiptId;
    }
    public Long getDeptId() {
        return deptId;
    }
    public Long getOrgId() {
        return orgId;
    }
    public Long getCreatedBy() {
        return createdBy;
    }
    public Long getCreatedAt() {
        return createdAt;
    }
    public Date getCreatedDate() {
        return createdDate;
    }
    public String getLgIpMac() {
        return lgIpMac;
    }
    public void setReissueId(Long reissueId) {
        this.reissueId = reissueId;
    }
    public void setReceiptId(Long receiptId) {
        this.receiptId = receiptId;
    }
    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }
    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }
    public String getFlag() {
        return flag;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
    
    

}
