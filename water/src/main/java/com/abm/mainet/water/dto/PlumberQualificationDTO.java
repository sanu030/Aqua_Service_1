package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Jeetendra.Pal
 * @since 22 Jun 2016
 * @comment This table is used to store acadamic qualification details of the plumber
 */

public class PlumberQualificationDTO implements Serializable {

    private static final long serialVersionUID = -6040396882305266610L;

    private long plumQualId;

    private Long plumId;

    private String plumQualification;

    private String plumCollegeAddress;

    private String plumCollegeName;

    private String plumCourseName;

    private String plumUniversityName;

    private Long plumPassMonth;

    private String plumPassYear;

    private String plumPercentGrade;

    private Long orgId;

    private Long updatedBy;

    private Long createdBy;

    private Date createdDate;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private String isDeleted;

    public long getPlumQualId() {
        return plumQualId;
    }

    public void setPlumQualId(long plumQualId) {
        this.plumQualId = plumQualId;
    }

    public Long getPlumId() {
        return plumId;
    }

    public void setPlumId(Long plumId) {
        this.plumId = plumId;
    }

    public String getPlumQualification() {
        return plumQualification;
    }

    public void setPlumQualification(String plumQualification) {
        this.plumQualification = plumQualification;
    }

    public String getPlumCollegeAddress() {
        return plumCollegeAddress;
    }

    public void setPlumCollegeAddress(String plumCollegeAddress) {
        this.plumCollegeAddress = plumCollegeAddress;
    }

    public String getPlumCollegeName() {
        return plumCollegeName;
    }

    public void setPlumCollegeName(String plumCollegeName) {
        this.plumCollegeName = plumCollegeName;
    }

    public String getPlumCourseName() {
        return plumCourseName;
    }

    public void setPlumCourseName(String plumCourseName) {
        this.plumCourseName = plumCourseName;
    }

    public String getPlumUniversityName() {
        return plumUniversityName;
    }

    public void setPlumUniversityName(String plumUniversityName) {
        this.plumUniversityName = plumUniversityName;
    }

    public Long getPlumPassMonth() {
        return plumPassMonth;
    }

    public void setPlumPassMonth(Long plumPassMonth) {
        this.plumPassMonth = plumPassMonth;
    }

    public String getPlumPassYear() {
        return plumPassYear;
    }

    public void setPlumPassYear(String plumPassYear) {
        this.plumPassYear = plumPassYear;
    }

    public String getPlumPercentGrade() {
        return plumPercentGrade;
    }

    public void setPlumPercentGrade(String plumPercentGrade) {
        this.plumPercentGrade = plumPercentGrade;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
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

}