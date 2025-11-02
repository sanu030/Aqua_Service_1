package com.abm.mainet.common.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_REISSUE_RECEIPT")
public class ReceiptReissueEntity implements Serializable{

    /**
     * 
     */
    private static final long serialVersionUID = 6263332774405163368L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "REISSUE_ID", nullable = false)
    private Long reissueId;

    @Column(name = "RM_RCPTID")
    private Long receiptId;

    @Column(name = "DP_DEPTID")
    private Long deptId;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "CREATED_AT")
    private Long createdAt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE")
    private Date createdDate;

    @Column(name = "LG_IP_MAC")
    private String lgIpMac;
    
    @Column(name = "FLAG")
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

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_REISSUE_RECEIPT", "REISSUE_ID" };
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}
