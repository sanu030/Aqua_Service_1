package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author Rahul.Yadav
 * @since 29 Jul 2016
 */

public class TbWtExcessAmtDTO implements Serializable {

    private static final long serialVersionUID = -3638573404613043120L;

    private long excessId;

    private Long csIdn;

    private Long rmRcptid;

    private double excAmt;

    private double adjAmt;

    private String excadjFlag;

    private String excessDis;

    private Long orgId;

    private Long userId;

    private int langId;

    private Date lmodDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private String wtV1;

    private Long wtN1;

    private Date wtD1;

    private String wtLo1;

    private Long taxId;
    
    private List<TbWtExcessAmtDetDTO> excessAmtDetDtoList = new ArrayList<>();

    public long getExcessId() {
        return excessId;
    }

    public void setExcessId(final long excessId) {
        this.excessId = excessId;
    }

    public Long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(final Long csIdn) {
        this.csIdn = csIdn;
    }

    public Long getRmRcptid() {
        return rmRcptid;
    }

    public void setRmRcptid(final Long rmRcptid) {
        this.rmRcptid = rmRcptid;
    }

    public double getExcAmt() {
        return excAmt;
    }

    public void setExcAmt(final double excAmt) {
        this.excAmt = excAmt;
    }

    public double getAdjAmt() {
        return adjAmt;
    }

    public void setAdjAmt(final double adjAmt) {
        this.adjAmt = adjAmt;
    }

    public String getExcadjFlag() {
        return excadjFlag;
    }

    public void setExcadjFlag(final String excadjFlag) {
        this.excadjFlag = excadjFlag;
    }

    public String getExcessDis() {
        return excessDis;
    }

    public void setExcessDis(final String excessDis) {
        this.excessDis = excessDis;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    public int getLangId() {
        return langId;
    }

    public void setLangId(final int langId) {
        this.langId = langId;
    }

    public Date getLmodDate() {
        return lmodDate;
    }

    public void setLmodDate(final Date lmodDate) {
        this.lmodDate = lmodDate;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(final Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(final Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public void setLgIpMac(final String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public void setLgIpMacUpd(final String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public String getWtV1() {
        return wtV1;
    }

    public void setWtV1(final String wtV1) {
        this.wtV1 = wtV1;
    }

    public Long getWtN1() {
        return wtN1;
    }

    public void setWtN1(final Long wtN1) {
        this.wtN1 = wtN1;
    }

    public Date getWtD1() {
        return wtD1;
    }

    public void setWtD1(final Date wtD1) {
        this.wtD1 = wtD1;
    }

    public String getWtLo1() {
        return wtLo1;
    }

    public void setWtLo1(final String wtLo1) {
        this.wtLo1 = wtLo1;
    }

    public Long getTaxId() {
        return taxId;
    }

    public void setTaxId(final Long taxId) {
        this.taxId = taxId;
    }

    public List<TbWtExcessAmtDetDTO> getExcessAmtDetDtoList() {
        return excessAmtDetDtoList;
    }

    public void setExcessAmtDetDtoList(List<TbWtExcessAmtDetDTO> excessAmtDetDtoList) {
        this.excessAmtDetDtoList = excessAmtDetDtoList;
    }    

}