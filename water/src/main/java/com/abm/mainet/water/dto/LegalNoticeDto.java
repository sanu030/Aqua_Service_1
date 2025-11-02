package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LegalNoticeDto implements Serializable {
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private long legalNoticeId;
    private String wardName;
    private String wardAddress;
    private String ccnAddress;
    private String ccnName;
    private String cCcn;;
    private String chequeNo;
    private String micrCode;
    private Date chequeDate;
    private Date chkDishonourDate;
    private List<String> ccnNoList = new ArrayList<>();
    private BigDecimal chequeAmnt;
    private String dishonourRemark;
    private BigDecimal chequeDishonourCharge;
    private BigDecimal administrativeCharge;
    private BigDecimal totalPaybleCharge;

    private String selectedFlag;
    private String remark1;
    private String remark2;
    private String isdeleted;
    private String flag;
    private Long createdBy;
    private Date createdDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    private Long orgId;
    private Long updatedBy;
    private Date updatedDate;
    private Long approvedBy;
    private Date approvedDate;

    public long getLegalNoticeId() {
        return legalNoticeId;
    }

    public String getWardName() {
        return wardName;
    }

    public String getWardAddress() {
        return wardAddress;
    }

    public String getCcnAddress() {
        return ccnAddress;
    }

    public String getcCcn() {
        return cCcn;
    }

    public String getChequeNo() {
        return chequeNo;
    }

    public Date getChequeDate() {
        return chequeDate;
    }

    public Date getChkDishonourDate() {
        return chkDishonourDate;
    }

    public List<String> getCcnNoList() {
        return ccnNoList;
    }

    public BigDecimal getChequeAmnt() {
        return chequeAmnt;
    }

    public String getDishonourRemark() {
        return dishonourRemark;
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

    public void setLegalNoticeId(long legalNoticeId) {
        this.legalNoticeId = legalNoticeId;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public void setWardAddress(String wardAddress) {
        this.wardAddress = wardAddress;
    }

    public void setCcnAddress(String ccnAddress) {
        this.ccnAddress = ccnAddress;
    }

    public void setcCcn(String cCcn) {
        this.cCcn = cCcn;
    }

    public void setChequeNo(String chequeNo) {
        this.chequeNo = chequeNo;
    }

    public void setChequeDate(Date chequeDate) {
        this.chequeDate = chequeDate;
    }

    public void setChkDishonourDate(Date chkDishonourDate) {
        this.chkDishonourDate = chkDishonourDate;
    }

    public void setCcnNoList(List<String> ccnNoList) {
        this.ccnNoList = ccnNoList;
    }

    public void setChequeAmnt(BigDecimal chequeAmnt) {
        this.chequeAmnt = chequeAmnt;
    }

    public void setDishonourRemark(String dishonourRemark) {
        this.dishonourRemark = dishonourRemark;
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

    public String getSelectedFlag() {
        return selectedFlag;
    }

    public void setSelectedFlag(String selectedFlag) {
        this.selectedFlag = selectedFlag;
    }

    public String getMicrCode() {
        return micrCode;
    }

    public void setMicrCode(String micrCode) {
        this.micrCode = micrCode;
    }

    public String getCcnName() {
        return ccnName;
    }

    public void setCcnName(String ccnName) {
        this.ccnName = ccnName;
    }

    public Long getApprovedBy() {
        return approvedBy;
    }

    public Date getApprovedDate() {
        return approvedDate;
    }

    public void setApprovedBy(Long approvedBy) {
        this.approvedBy = approvedBy;
    }

    public void setApprovedDate(Date approvedDate) {
        this.approvedDate = approvedDate;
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

    public void setRemark1(String remark1) {
        this.remark1 = remark1;
    }

    public void setRemark2(String remark2) {
        this.remark2 = remark2;
    }

    public void setIsdeleted(String isdeleted) {
        this.isdeleted = isdeleted;
    }

    public BigDecimal getTotalPaybleCharge() {
        return totalPaybleCharge;
    }

    public void setTotalPaybleCharge(BigDecimal totalPaybleCharge) {
        this.totalPaybleCharge = totalPaybleCharge;
    }

}
