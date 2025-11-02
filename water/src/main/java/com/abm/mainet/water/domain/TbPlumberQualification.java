package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

/**
 * @author Jeetendra.Pal
 * @since 22 Jun 2016
 * @comment This table is used to store acadamic qualification details of the plumber
 */
@Primary @Entity
@Table(name = "TB_WT_PLUM_QUALIFICATION")
public class TbPlumberQualification implements Serializable {

    private static final long serialVersionUID = -119259381838041562L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "PLUM_QUAL_ID", precision = 12, scale = 0, nullable = false)
    private long plumQualId;

    @Column(name = "PLUM_QUALIFICATION", length = 150, nullable = true)
    private String plumQualification;

    @Column(name = "PLUM_COLLEGE_ADDRESS", length = 200, nullable = true)
    private String plumCollegeAddress;

    @Column(name = "PLUM_COLLEGE_NAME", length = 200, nullable = true)
    private String plumCollegeName;

    @Column(name = "PLUM_COURSE_NAME", length = 100, nullable = true)
    private String plumCourseName;

    @Column(name = "PLUM_UNIVERSITY_NAME", length = 100, nullable = true)
    private String plumUniversityName;

    @Column(name = "PLUM_PASS_MONTH", precision = 2, scale = 0, nullable = true)
    private Long plumPassMonth;

    @Column(name = "PLUM_PASSING_YEAR", precision = 4, scale = 0, nullable = true)
    private String plumPassYear;

    @Column(name = "PLUM_PERCENT_GRADE", length = 15, nullable = true)
    private String plumPercentGrade;

    @Column(name = "ORGID", nullable = false, updatable = false)
    private Long orgId;

    @Column(name = "UPDATED_BY", nullable = false, updatable = true)
    private Long updatedBy;

    @Column(name = "CREATED_BY", nullable = false, updatable = true)
    private Long createdBy;

    @Column(name = "CREATED_DATE", nullable = true)
    private Date createdDate;

    @Column(name = "UPDATED_DATE", nullable = true)
    private Date updatedDate;

    @Column(name = "LG_IP_MAC", length = 100, nullable = true)
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD", length = 100, nullable = true)
    private String lgIpMacUpd;

    @Column(name = "IS_DELETED", length = 1, nullable = true)
    private String isDeleted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PLUM_ID")
    private PlumberMaster plumId;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_PLUM_QUALIFICATION", "PLUM_QUAL_ID" };
    }

    /**
     * @return the plumQualId
     */
    public long getPlumQualId() {
        return plumQualId;
    }

    /**
     * @param plumQualId the plumQualId to set
     */
    public void setPlumQualId(final long plumQualId) {
        this.plumQualId = plumQualId;
    }

    public PlumberMaster getPlumId() {
        return plumId;
    }

    public void setPlumId(PlumberMaster plumId) {
        this.plumId = plumId;
    }

    /**
     * @return the plumQualification
     */
    public String getPlumQualification() {
        return plumQualification;
    }

    /**
     * @param plumQualification the plumQualification to set
     */
    public void setPlumQualification(final String plumQualification) {
        this.plumQualification = plumQualification;
    }

    /**
     * @return the plumPassMonth
     */
    public Long getPlumPassMonth() {
        return plumPassMonth;
    }

    /**
     * @param plumPassMonth the plumPassMonth to set
     */
    public void setPlumPassMonth(final Long plumPassMonth) {
        this.plumPassMonth = plumPassMonth;
    }

    public String getPlumPassYear() {
        return plumPassYear;
    }

    public void setPlumPassYear(String plumPassYear) {
        this.plumPassYear = plumPassYear;
    }

    /**
     * @return the plumPercentGrade
     */
    public String getPlumPercentGrade() {
        return plumPercentGrade;
    }

    /**
     * @param plumPercentGrade the plumPercentGrade to set
     */
    public void setPlumPercentGrade(final String plumPercentGrade) {
        this.plumPercentGrade = plumPercentGrade;
    }

    /**
     * @return the plumInstituteName
     */

    /**
     * @return the orgId
     */
    public Long getOrgId() {
        return orgId;
    }

    /**
     * @param orgId the orgId to set
     */
    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    /**
     * @param updatedBy the updatedBy to set
     */
    public void setUpdatedBy(final Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    /**
     * @return the updatedDate
     */
    public Date getUpdatedDate() {
        return updatedDate;
    }

    /**
     * @param updatedDate the updatedDate to set
     */
    public void setUpdatedDate(final Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    /**
     * @return the lgIpMac
     */
    public String getLgIpMac() {
        return lgIpMac;
    }

    /**
     * @param lgIpMac the lgIpMac to set
     */
    public void setLgIpMac(final String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    /**
     * @return the lgIpMacUpd
     */
    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    /**
     * @param lgIpMacUpd the lgIpMacUpd to set
     */
    public void setLgIpMacUpd(final String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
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

    /**
     * @return the updatedBy
     */
    public Long getUpdatedBy() {
        return updatedBy;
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

}