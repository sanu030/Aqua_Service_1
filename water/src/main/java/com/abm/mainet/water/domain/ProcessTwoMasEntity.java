package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_HENOC")
public class ProcessTwoMasEntity implements Serializable {

    private static final long serialVersionUID = -8584719182858610444L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "HENOCID", nullable = false)
    private Long heNocId;

    @Column(name = "HENOCNO")
    private String heNocNo;

    @Column(name = "HENOCDATE")
    private Date heNocDate;

    @Column(name = "REVALIDATIONNOC")
    private String revalidationNoc;

    @Column(name = "EXTRADETAILS")
    private String extraDetails;
    @Column(name = "SUPZONE")
    private String supZone;
    @Column(name = "MANUALLYCALCULATED")
    private String manuallyCalculated;
    @Column(name = "PROCESS_FLAG")
    private String processFlag;
    @Column(name = "FILENAME")
    private String fileName;
    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IDNNO")
    private String idnNo;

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
        return new String[] { "WT", "TB_WT_HENOC", "HENOCID" };
    }

    public Long getHeNocId() {
        return heNocId;
    }

    public void setHeNocId(Long heNocId) {
        this.heNocId = heNocId;
    }

    public String getHeNocNo() {
        return heNocNo;
    }

    public void setHeNocNo(String heNocNo) {
        this.heNocNo = heNocNo;
    }

    public Date getHeNocDate() {
        return heNocDate;
    }

    public void setHeNocDate(Date heNocDate) {
        this.heNocDate = heNocDate;
    }

    public String getRevalidationNoc() {
        return revalidationNoc;
    }

    public void setRevalidationNoc(String revalidationNoc) {
        this.revalidationNoc = revalidationNoc;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getExtraDetails() {
        return extraDetails;
    }

    public void setExtraDetails(String extraDetails) {
        this.extraDetails = extraDetails;
    }

    public String getSupZone() {
        return supZone;
    }

    public void setSupZone(String supZone) {
        this.supZone = supZone;
    }

    public String getManuallyCalculated() {
        return manuallyCalculated;
    }

    public void setManuallyCalculated(String manuallyCalculated) {
        this.manuallyCalculated = manuallyCalculated;
    }

    public String getProcessFlag() {
        return processFlag;
    }

    public void setProcessFlag(String processFlag) {
        this.processFlag = processFlag;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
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

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

}
