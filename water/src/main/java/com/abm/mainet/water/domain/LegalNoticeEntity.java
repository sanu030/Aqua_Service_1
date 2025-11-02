package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "TB_WT_LEGAL_NOTICE")
public class LegalNoticeEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "L_NOTICE_ID", nullable = false)
    private long legalNoticeId;

    @Column(name = "CS_CCN")
    private String cCcn;

    @Column(name = "CHEQUE_NO")
    private String chequeNo;

    @Column(name = "MICR_CODE")
    private String micrCode;

    @Column(name = "CHEQUE_DATE")
    private Date chequeDate;

    @Column(name = "DISHONOUR_CHARGE")
    private BigDecimal chequeDishonourCharge;

    @Column(name = "ADMIN_CHARGE")
    private BigDecimal administrativeCharge;

    @Column(name = "FLAG")
    private String flag;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE")
    private Date createdDate;

    @Column(name = "LG_IP_MAC")
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    @Column(name = "ORG_ID")
    private Long orgId;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;

    @Column(name = "APPROVED_BY")
    private Long approvedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "APPROVED_DATE")
    private Date approvedDate;

    @Column(name = "REMARK_1")
    private String remark1;

    @Column(name = "REMARK_2")
    private String remark2;

    @Column(name = "ISDELETED")
    private String isdeleted;

    public long getLegalNoticeId() {
        return legalNoticeId;
    }

    public String getcCcn() {
        return cCcn;
    }

    public String getChequeNo() {
        return chequeNo;
    }

    public String getMicrCode() {
        return micrCode;
    }

    public Date getChequeDate() {
        return chequeDate;
    }

    public BigDecimal getChequeDishonourCharge() {
        return chequeDishonourCharge;
    }

    public BigDecimal getAdministrativeCharge() {
        return administrativeCharge;
    }

    public String getFlag() {
        return flag;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public Long getOrgId() {
        return orgId;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public Long getApprovedBy() {
        return approvedBy;
    }

    public Date getApprovedDate() {
        return approvedDate;
    }

    public String getRemark1() {
        return remark1;
    }

    public String getRemark2() {
        return remark2;
    }

    public String getIsdeleted() {
        return isdeleted;
    }

    public void setLegalNoticeId(long legalNoticeId) {
        this.legalNoticeId = legalNoticeId;
    }

    public void setcCcn(String cCcn) {
        this.cCcn = cCcn;
    }

    public void setChequeNo(String chequeNo) {
        this.chequeNo = chequeNo;
    }

    public void setMicrCode(String micrCode) {
        this.micrCode = micrCode;
    }

    public void setChequeDate(Date chequeDate) {
        this.chequeDate = chequeDate;
    }

    public void setChequeDishonourCharge(BigDecimal chequeDishonourCharge) {
        this.chequeDishonourCharge = chequeDishonourCharge;
    }

    public void setAdministrativeCharge(BigDecimal administrativeCharge) {
        this.administrativeCharge = administrativeCharge;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void setApprovedBy(Long approvedBy) {
        this.approvedBy = approvedBy;
    }

    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
    }

    public void setRemark1(String remark1) {
        this.remark1 = remark1;
    }

    public void setRemark2(String remark2) {
        this.remark2 = remark2;
    }

    public void setIsdeleted(String isdeleted) {
        this.isdeleted = isdeleted;
    }

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_LEGAL_NOTICE", "L_NOTICE_ID" };
    }

}
