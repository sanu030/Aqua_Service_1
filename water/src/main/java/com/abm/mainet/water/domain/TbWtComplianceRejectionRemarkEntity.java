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
@Table(name = "TB_WT_COMP_REJECTION_REMARKS")
public class TbWtComplianceRejectionRemarkEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "COM_FORM_ID")
    private Long comFormId;

    @Column(name = "COM_FORM_REFNO")
    private String comFormRefNo;

    @Column(name = "REMARK")
    private String remark;
    
    @Column(name = "FLAG")
    private String flag;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IDNNO")
    private Long idnId;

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
        return new String[] { "WT", "TB_WT_COMP_REJECTION_REMARKS", "COM_FORM_ID" };
    }

    public Long getComFormId() {
        return comFormId;
    }

    public String getComFormRefNo() {
        return comFormRefNo;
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

    public void setComFormId(Long comFormId) {
        this.comFormId = comFormId;
    }

    public void setComFormRefNo(String comFormRefNo) {
        this.comFormRefNo = comFormRefNo;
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

    public Long getIdnId() {
        return idnId;
    }

    public void setIdnId(Long idnId) {
        this.idnId = idnId;
    }

}
