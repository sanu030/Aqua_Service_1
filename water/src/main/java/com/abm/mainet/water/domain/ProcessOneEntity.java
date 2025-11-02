package com.abm.mainet.water.domain;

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
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_PROC1")
public class ProcessOneEntity implements Serializable {

    private static final long serialVersionUID = -1242691170367176091L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "NSCONNPROC1", nullable = false)
    private Long nsConProc1;

    @Column(name = "CASEFILENO")
    private String caseFileNo;

    @Column(name = "IODNO")
    private String iodNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "IODDATE")
    private Date iodDate;

    @Column(name = "CCTYPE")
    private String ccType;

    @Column(name = "CCNO")
    private String ccNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "CCDATE")
    private Date ccDate;

    @Column(name = "OCTYPE")
    private String ocType;

    @Column(name = "OCNO")
    private String ocNo;

    @Temporal(TemporalType.DATE)
    @Column(name = "OCDATE")
    private Date ocDate;

    @Column(name = "DESCBUILDING")
    private String descBuilding;

    @Column(name = "IDNNO")
    private String idnNo;

    @Column(name = "CCPORTION")
    private String ccPortion;
    @Column(name = "OCPORTION")
    private String ocPortion;
    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IODFLAG")
    private String iodFlag;
    @Column(name = "FILENAME")
    private String fileName;
    @Column(name = "INSPECTION_DATE")
    private Date inspectionDate;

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
    
    @Column(name = "SITE_ADDRESS")
    private String siteAddress; // added for NO Dues
    
    @Column(name = "WARD_NAME")
    private String wardName;// added for NO Dues
    
    @Column(name = "SITE_STATUS")
    private Long siteStatus;// added for NO Dues

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_PROC1", "NSCONNPROC1" };
    }

    public Long getNsConProc1() {
        return nsConProc1;
    }

    public void setNsConProc1(Long nsConProc1) {
        this.nsConProc1 = nsConProc1;
    }

    public String getCaseFileNo() {
        return caseFileNo;
    }

    public void setCaseFileNo(String caseFileNo) {
        this.caseFileNo = caseFileNo;
    }

    public String getIodNo() {
        return iodNo;
    }

    public void setIodNo(String iodNo) {
        this.iodNo = iodNo;
    }

    public Date getIodDate() {
        return iodDate;
    }

    public void setIodDate(Date iodDate) {
        this.iodDate = iodDate;
    }

    public String getCcType() {
        return ccType;
    }

    public void setCcType(String ccType) {
        this.ccType = ccType;
    }

    public String getCcNo() {
        return ccNo;
    }

    public void setCcNo(String ccNo) {
        this.ccNo = ccNo;
    }

    public Date getCcDate() {
        return ccDate;
    }

    public void setCcDate(Date ccDate) {
        this.ccDate = ccDate;
    }

    public String getOcType() {
        return ocType;
    }

    public void setOcType(String ocType) {
        this.ocType = ocType;
    }

    public String getOcNo() {
        return ocNo;
    }

    public void setOcNo(String ocNo) {
        this.ocNo = ocNo;
    }

    public Date getOcDate() {
        return ocDate;
    }

    public void setOcDate(Date ocDate) {
        this.ocDate = ocDate;
    }

    public String getDescBuilding() {
        return descBuilding;
    }

    public void setDescBuilding(String descBuilding) {
        this.descBuilding = descBuilding;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public String getCcPortion() {
        return ccPortion;
    }

    public void setCcPortion(String ccPortion) {
        this.ccPortion = ccPortion;
    }

    public String getOcPortion() {
        return ocPortion;
    }

    public void setOcPortion(String ocPortion) {
        this.ocPortion = ocPortion;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIodFlag() {
        return iodFlag;
    }

    public void setIodFlag(String iodFlag) {
        this.iodFlag = iodFlag;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Date getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(Date inspectionDate) {
        this.inspectionDate = inspectionDate;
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

    public String getSiteAddress() {
        return siteAddress;
    }

    public String getWardName() {
        return wardName;
    }

    public void setSiteAddress(String siteAddress) {
        this.siteAddress = siteAddress;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public Long getSiteStatus() {
        return siteStatus;
    }

    public void setSiteStatus(Long siteStatus) {
        this.siteStatus = siteStatus;
    }
    
}
