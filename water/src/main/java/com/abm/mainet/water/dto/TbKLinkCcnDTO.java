package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Jeetendra.Pal
 * @since 19 Jan 2016
 * @comment This table is used to store link between the old CCN CCN.
 */

public class TbKLinkCcnDTO implements Serializable {
    private static final long serialVersionUID = 5217074219062110984L;

    private long lcId;

    private TbWtCsmrInfoDTO csIdn;

    private String lcOldccn;

    private Long lcOldccnsize;

    private Long lcOldtaps;

    private long orgIds;

    private long userIds;

    private int langId;

    private Date lmodDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private String isDeleted;

    private String secretoryName;

    private String caseNo;

    private String folioNo;

    private String ccnStatus;

    private String act;

    private String rate;

    private String osAmount;

    private String meterSize;

    private String ccnSize;

    private String billDate;

    private String fileStatus;

    private String trm1;

    public long getLcId() {
        return lcId;
    }

    public void setLcId(final long lcId) {
        this.lcId = lcId;
    }

    public String getLcOldccn() {
        return lcOldccn;
    }

    public void setLcOldccn(final String lcOldccn) {
        this.lcOldccn = lcOldccn;
    }

    public Long getLcOldccnsize() {
        return lcOldccnsize;
    }

    public void setLcOldccnsize(final Long lcOldccnsize) {
        this.lcOldccnsize = lcOldccnsize;
    }

    public Long getLcOldtaps() {
        return lcOldtaps;
    }

    public void setLcOldtaps(final Long lcOldtaps) {
        this.lcOldtaps = lcOldtaps;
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

    public long getOrgIds() {
        return orgIds;
    }

    public void setOrgIds(final long orgIds) {
        this.orgIds = orgIds;
    }

    public long getUserIds() {
        return userIds;
    }

    public void setUserIds(final long userIds) {
        this.userIds = userIds;
    }

    public TbWtCsmrInfoDTO getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(final TbWtCsmrInfoDTO csIdn) {
        this.csIdn = csIdn;
    }

    /**
     * @return the isDeleted
     */
    public String getIsDeleted() {
        return isDeleted;
    }

    /**
     * @param isDeleted the isDeleted to set
     */
    public void setIsDeleted(final String isDeleted) {
        this.isDeleted = isDeleted;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TbKLinkCcnDTO other = (TbKLinkCcnDTO) obj;
        if (lcId != other.lcId) {
            return false;
        }
        return true;
    }

    public String getSecretoryName() {
        return secretoryName;
    }

    public void setSecretoryName(String secretoryName) {
        this.secretoryName = secretoryName;
    }

    public String getCaseNo() {
        return caseNo;
    }

    public void setCaseNo(String caseNo) {
        this.caseNo = caseNo;
    }

    public String getFolioNo() {
        return folioNo;
    }

    public void setFolioNo(String folioNo) {
        this.folioNo = folioNo;
    }

    public String getCcnStatus() {
        return ccnStatus;
    }

    public void setCcnStatus(String ccnStatus) {
        this.ccnStatus = ccnStatus;
    }

    public String getAct() {
        return act;
    }

    public void setAct(String act) {
        this.act = act;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getOsAmount() {
        return osAmount;
    }

    public void setOsAmount(String osAmount) {
        this.osAmount = osAmount;
    }

    public String getMeterSize() {
        return meterSize;
    }

    public void setMeterSize(String meterSize) {
        this.meterSize = meterSize;
    }

    public String getCcnSize() {
        return ccnSize;
    }

    public void setCcnSize(String ccnSize) {
        this.ccnSize = ccnSize;
    }

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

    public String getFileStatus() {
        return fileStatus;
    }

    public void setFileStatus(String fileStatus) {
        this.fileStatus = fileStatus;
    }

    public String getTrm1() {
        return trm1;
    }

    public void setTrm1(String trm1) {
        this.trm1 = trm1;
    }

}