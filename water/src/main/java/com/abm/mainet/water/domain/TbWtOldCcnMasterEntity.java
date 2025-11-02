package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_OLD_CCN_MASTER")
public class TbWtOldCcnMasterEntity implements Serializable {

    private static final long serialVersionUID = 1999754563198001520L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "OLD_CCN_ID", nullable = false)
    private Long oldCcnId;

    @Column(name = "OLD_CCN_NUMBER")
    private String oldCcnNumber;

    @Column(name = "OLD_CCN_LOCATION")
    private Long oldCcnLocation;

    @Column(name = "OLD_CCN_BINDER")
    private Long oldCcnBinder;

    @Column(name = "OLD_CCN_FOLIO")
    private Long oldCcnFolio;

    @Column(name = "OLD_CCN_STATUS")
    private String oldCcnStatus;

    @Column(name = "OLD_CCN_PH1")
    private Long oldCcnphoneNum1;

    @Column(name = "OLD_CCN_PH2")
    private Long oldCcnphoneNum2;

    @Column(name = "OLD_CCN_MOB")
    private Long oldCcnMobile;

    @Column(name = "OLD_CCN_FAX")
    private Long oldCcnFax;

    @Column(name = "OLD_CCN_EMAIL")
    private String oldCcnEmail;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "ORGID")
    private Long orgId;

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

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "OLD_CCN_CUT_DATE")
    private Date oldCcnCutdate;

    @Column(name = "OLD_CCN_NAME")
    private String oldCcnName;

    @Column(name = "OLD_ADDR_ID")
    private Long oldAddrId;

    @Column(name = "OLD_POST_ADDR_ID")
    private Long oldPostAddrId;

    @Column(name = "OLD_CCN_CONTACT_NAME")
    private String oldCcnContactName;

    @Column(name = "OLD_SEC_ID")
    private Long oldSecId;

    @Column(name = "OLD_SAC_NO")
    private String oldSacNo;

    @OneToOne(fetch = FetchType.LAZY, mappedBy = "oldCcnId", cascade = CascadeType.ALL)
    private OldCcnAddressEntity oldCcnAddress;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_OLD_CCN_MASTER", "OLD_CCN_ID" };
    }

    public Long getOldCcnId() {
        return oldCcnId;
    }

    public void setOldCcnId(Long oldCcnId) {
        this.oldCcnId = oldCcnId;
    }

    public String getOldCcnNumber() {
        return oldCcnNumber;
    }

    public void setOldCcnNumber(String oldCcnNumber) {
        this.oldCcnNumber = oldCcnNumber;
    }

    public Long getOldCcnLocation() {
        return oldCcnLocation;
    }

    public void setOldCcnLocation(Long oldCcnLocation) {
        this.oldCcnLocation = oldCcnLocation;
    }

    public Long getOldCcnBinder() {
        return oldCcnBinder;
    }

    public void setOldCcnBinder(Long oldCcnBinder) {
        this.oldCcnBinder = oldCcnBinder;
    }

    public Long getOldCcnFolio() {
        return oldCcnFolio;
    }

    public void setOldCcnFolio(Long oldCcnFolio) {
        this.oldCcnFolio = oldCcnFolio;
    }

    public String getOldCcnStatus() {
        return oldCcnStatus;
    }

    public void setOldCcnStatus(String oldCcnStatus) {
        this.oldCcnStatus = oldCcnStatus;
    }

    public Long getOldCcnphoneNum1() {
        return oldCcnphoneNum1;
    }

    public void setOldCcnphoneNum1(Long oldCcnphoneNum1) {
        this.oldCcnphoneNum1 = oldCcnphoneNum1;
    }

    public Long getOldCcnphoneNum2() {
        return oldCcnphoneNum2;
    }

    public void setOldCcnphoneNum2(Long oldCcnphoneNum2) {
        this.oldCcnphoneNum2 = oldCcnphoneNum2;
    }

    public Long getOldCcnMobile() {
        return oldCcnMobile;
    }

    public void setOldCcnMobile(Long oldCcnMobile) {
        this.oldCcnMobile = oldCcnMobile;
    }

    public Long getOldCcnFax() {
        return oldCcnFax;
    }

    public void setOldCcnFax(Long oldCcnFax) {
        this.oldCcnFax = oldCcnFax;
    }

    public String getOldCcnEmail() {
        return oldCcnEmail;
    }

    public void setOldCcnEmail(String oldCcnEmail) {
        this.oldCcnEmail = oldCcnEmail;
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

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public Date getOldCcnCutdate() {
        return oldCcnCutdate;
    }

    public void setOldCcnCutdate(Date oldCcnCutdate) {
        this.oldCcnCutdate = oldCcnCutdate;
    }

    public String getOldCcnName() {
        return oldCcnName;
    }

    public void setOldCcnName(String oldCcnName) {
        this.oldCcnName = oldCcnName;
    }

    public Long getOldAddrId() {
        return oldAddrId;
    }

    public void setOldAddrId(Long oldAddrId) {
        this.oldAddrId = oldAddrId;
    }

    public Long getOldPostAddrId() {
        return oldPostAddrId;
    }

    public void setOldPostAddrId(Long oldPostAddrId) {
        this.oldPostAddrId = oldPostAddrId;
    }

    public String getOldCcnContactName() {
        return oldCcnContactName;
    }

    public void setOldCcnContactName(String oldCcnContactName) {
        this.oldCcnContactName = oldCcnContactName;
    }

    public Long getOldSecId() {
        return oldSecId;
    }

    public void setOldSecId(Long oldSecId) {
        this.oldSecId = oldSecId;
    }

    public String getOldSacNo() {
        return oldSacNo;
    }

    public void setOldSacNo(String oldSacNo) {
        this.oldSacNo = oldSacNo;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public OldCcnAddressEntity getOldCcnAddress() {
        return oldCcnAddress;
    }

    public void setOldCcnAddress(OldCcnAddressEntity oldCcnAddress) {
        this.oldCcnAddress = oldCcnAddress;
    }

}
