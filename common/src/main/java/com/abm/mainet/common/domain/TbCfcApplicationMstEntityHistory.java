package com.abm.mainet.common.domain;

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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;

import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_CFC_APPLICATION_MST_HIST")
public class TbCfcApplicationMstEntityHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "H_APM_APPLICATIONID", nullable = false)
    private Long apmApplicationIdH;

    @Column(name = "APM_APPLICATION_ID", nullable = false)
    private Long apmApplicationId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "APM_APPLICATION_DATE", nullable = false)
    private Date apmApplicationDate;

    @Column(name = "CCD_APM_TYPE")
    private Long ccdApmType;

    @Column(name = "APM_ORGN_NAME")
    private String apmOrgnName;

    @Column(name = "APM_POST_IN_ORGN")
    private String apmPostInOrgn;

    @Column(name = "APM_TITLE", nullable = false)
    private Long apmTitle;

    @Column(name = "APM_LNAME")
    private String apmLname;

    @Column(name = "APM_FNAME", nullable = false)
    private String apmFname;

    @Column(name = "APM_MNAME")
    private String apmMname;

    @Column(name = "APM_SEX")
    private String apmSex;

    @Column(name = "APM_AGE")
    private Long apmAge;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "APM_DOB")
    private Date apmDob;

    @Column(name = "USER_ID", nullable = false)
    private Long userId;

    @Column(name = "LANG_ID", nullable = false)
    private Long langId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LMODDATE", nullable = false)
    private Date lmoddate;

    @Column(name = "CTZ_CITIZENID")
    private String ctzCitizenid;

    @Column(name = "REF_NO")
    private String refNo;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC", length = 100)
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD", length = 100)
    private String lgIpMacUpd;

    @Column(name = "APM_RESID")
    private String apmResid;

    @Column(name = "APM_CFC_WARD")
    private Long apmCfcWard;

    @Column(name = "APM_USER_WARD")
    private Long apmUserWard;

    @Column(name = "REJCTION_NO")
    private Long rejctionNo;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "REJECTION_DT")
    private Date rejectionDt;

    // ----------------------------------------------------------------------
    // ENTITY LINKS ( RELATIONSHIP )
    // ----------------------------------------------------------------------
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ORGID", referencedColumnName = "ORGID")
    private Organisation tbOrganisation;

    //NO Longer Use (As Discussed With Nilima Mam)
/*    @OneToMany(mappedBy = "tbCfcApplicationMst", targetEntity = TbCfcRejectionEntity.class)
    private List<TbCfcRejectionEntity> listOfTbCfcRejection;*/

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SM_SERVICE_ID", referencedColumnName = "SM_SERVICE_ID")
    private ServiceMaster tbServicesMst;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Column(name = "apm_wd_id")
    private Long workDefinitionId;

    @Column(name = "apm_app_pending_to", length = 20)
    private String appPendingTo;

    @Column(name = "apm_last_event_id")
    private Long lastWorkFlowTaskEventId;

    @Column(name = "APM_CHKLST_VRFY_FLAG", length = 1, nullable = true)
    private String apmChklstVrfyFlag;

    @Column(name = "APM_APPL_CLOSED_FLAG", length = 1, nullable = true)
    private String apmApplClosedFlag;

    @Column(name = "APM_PAY_STAT_FLAG", length = 1, nullable = true)
    private String apmPayStatFlag;

    @Column(name = "APM_APPL_SUCCESS_FLAG", length = 1, nullable = true)
    private String apmApplSuccessFlag;

    @Column(name = "APM_REMARK", length = 100, nullable = true)
    private String apmRemark;

    @Column(name = "APM_APP_REJ_FLAG", length = 1, nullable = true)
    private String apmAppRejFlag;

    @Column(name = "APM_APP_REJ_BY", precision = 18, scale = 0, nullable = true)
    private Long appAppRejBy;

    @Column(name = "APM_APPROVE_BY", nullable = true)
    private Long apmApprovedBy;

    @Column(name = "APM_APPROVE_DATE", nullable = true)
    private Date apmApprovedDate;

    @Column(name = "APM_APP_REJ_DATE", nullable = true)
    private Date appAppRejDate;

    @Column(name = "APM_BPL_NO", length = 20, nullable = true)
    private String apmBplNo;

    @Column(name = "APM_UID", length = 15, nullable = true)
    private Long apmUID;

    @Column(name = "APM_BPL_YEAR_ISSU", length = 4)
    private Long apmBplYearIssue;

    @Column(name = "APM_BPL_ISSU_AUT", length = 50)
    private String apmBplIssueAuthority;
    
    @Column(name = "IDN_LOC_ID")
    private Long locId;

    @Column(name = "H_STATUS")
    private String hStatus;

    public TbCfcApplicationMstEntityHistory() {
        super();
    }

    public Long getApmApplicationIdH() {
        return apmApplicationIdH;
    }

    public void setApmApplicationIdH(Long apmApplicationIdH) {
        this.apmApplicationIdH = apmApplicationIdH;
    }

    public Long getApmApplicationId() {
        return apmApplicationId;
    }

    public void setApmApplicationId(Long apmApplicationId) {
        this.apmApplicationId = apmApplicationId;
    }

    public Date getApmApplicationDate() {
        return apmApplicationDate;
    }

    public void setApmApplicationDate(Date apmApplicationDate) {
        this.apmApplicationDate = apmApplicationDate;
    }

    public Long getCcdApmType() {
        return ccdApmType;
    }

    public void setCcdApmType(Long ccdApmType) {
        this.ccdApmType = ccdApmType;
    }

    public String getApmOrgnName() {
        return apmOrgnName;
    }

    public void setApmOrgnName(String apmOrgnName) {
        this.apmOrgnName = apmOrgnName;
    }

    public String getApmPostInOrgn() {
        return apmPostInOrgn;
    }

    public void setApmPostInOrgn(String apmPostInOrgn) {
        this.apmPostInOrgn = apmPostInOrgn;
    }

    public Long getApmTitle() {
        return apmTitle;
    }

    public void setApmTitle(Long apmTitle) {
        this.apmTitle = apmTitle;
    }

    public String getApmLname() {
        return apmLname;
    }

    public void setApmLname(String apmLname) {
        this.apmLname = apmLname;
    }

    public String getApmFname() {
        return apmFname;
    }

    public void setApmFname(String apmFname) {
        this.apmFname = apmFname;
    }

    public String getApmMname() {
        return apmMname;
    }

    public void setApmMname(String apmMname) {
        this.apmMname = apmMname;
    }

    public String getApmSex() {
        return apmSex;
    }

    public void setApmSex(String apmSex) {
        this.apmSex = apmSex;
    }

    public Long getApmAge() {
        return apmAge;
    }

    public void setApmAge(Long apmAge) {
        this.apmAge = apmAge;
    }

    public Date getApmDob() {
        return apmDob;
    }

    public void setApmDob(Date apmDob) {
        this.apmDob = apmDob;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(Long langId) {
        this.langId = langId;
    }

    public Date getLmoddate() {
        return lmoddate;
    }

    public void setLmoddate(Date lmoddate) {
        this.lmoddate = lmoddate;
    }

    public String getCtzCitizenid() {
        return ctzCitizenid;
    }

    public void setCtzCitizenid(String ctzCitizenid) {
        this.ctzCitizenid = ctzCitizenid;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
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

    public String getApmResid() {
        return apmResid;
    }

    public void setApmResid(String apmResid) {
        this.apmResid = apmResid;
    }

    public Long getApmCfcWard() {
        return apmCfcWard;
    }

    public void setApmCfcWard(Long apmCfcWard) {
        this.apmCfcWard = apmCfcWard;
    }

    public Long getApmUserWard() {
        return apmUserWard;
    }

    public void setApmUserWard(Long apmUserWard) {
        this.apmUserWard = apmUserWard;
    }

    public Long getRejctionNo() {
        return rejctionNo;
    }

    public void setRejctionNo(Long rejctionNo) {
        this.rejctionNo = rejctionNo;
    }

    public Date getRejectionDt() {
        return rejectionDt;
    }

    public void setRejectionDt(Date rejectionDt) {
        this.rejectionDt = rejectionDt;
    }

    public Organisation getTbOrganisation() {
        return tbOrganisation;
    }

    public void setTbOrganisation(Organisation tbOrganisation) {
        this.tbOrganisation = tbOrganisation;
    }

 /*   public List<TbCfcRejectionEntity> getListOfTbCfcRejection() {
        return listOfTbCfcRejection;
    }

    public void setListOfTbCfcRejection(List<TbCfcRejectionEntity> listOfTbCfcRejection) {
        this.listOfTbCfcRejection = listOfTbCfcRejection;
    }*/

    public ServiceMaster getTbServicesMst() {
        return tbServicesMst;
    }

    public void setTbServicesMst(ServiceMaster tbServicesMst) {
        this.tbServicesMst = tbServicesMst;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getWorkDefinitionId() {
        return workDefinitionId;
    }

    public void setWorkDefinitionId(Long workDefinitionId) {
        this.workDefinitionId = workDefinitionId;
    }

    public String getAppPendingTo() {
        return appPendingTo;
    }

    public void setAppPendingTo(String appPendingTo) {
        this.appPendingTo = appPendingTo;
    }

    public Long getLastWorkFlowTaskEventId() {
        return lastWorkFlowTaskEventId;
    }

    public void setLastWorkFlowTaskEventId(Long lastWorkFlowTaskEventId) {
        this.lastWorkFlowTaskEventId = lastWorkFlowTaskEventId;
    }

    public String getApmChklstVrfyFlag() {
        return apmChklstVrfyFlag;
    }

    public void setApmChklstVrfyFlag(String apmChklstVrfyFlag) {
        this.apmChklstVrfyFlag = apmChklstVrfyFlag;
    }

    public String getApmApplClosedFlag() {
        return apmApplClosedFlag;
    }

    public void setApmApplClosedFlag(String apmApplClosedFlag) {
        this.apmApplClosedFlag = apmApplClosedFlag;
    }

    public String getApmPayStatFlag() {
        return apmPayStatFlag;
    }

    public void setApmPayStatFlag(String apmPayStatFlag) {
        this.apmPayStatFlag = apmPayStatFlag;
    }

    public String getApmApplSuccessFlag() {
        return apmApplSuccessFlag;
    }

    public void setApmApplSuccessFlag(String apmApplSuccessFlag) {
        this.apmApplSuccessFlag = apmApplSuccessFlag;
    }

    public String getApmRemark() {
        return apmRemark;
    }

    public void setApmRemark(String apmRemark) {
        this.apmRemark = apmRemark;
    }

    public String getApmAppRejFlag() {
        return apmAppRejFlag;
    }

    public void setApmAppRejFlag(String apmAppRejFlag) {
        this.apmAppRejFlag = apmAppRejFlag;
    }

    public Long getAppAppRejBy() {
        return appAppRejBy;
    }

    public void setAppAppRejBy(Long appAppRejBy) {
        this.appAppRejBy = appAppRejBy;
    }

    public Long getApmApprovedBy() {
        return apmApprovedBy;
    }

    public void setApmApprovedBy(Long apmApprovedBy) {
        this.apmApprovedBy = apmApprovedBy;
    }

    public Date getApmApprovedDate() {
        return apmApprovedDate;
    }

    public void setApmApprovedDate(Date apmApprovedDate) {
        this.apmApprovedDate = apmApprovedDate;
    }

    public Date getAppAppRejDate() {
        return appAppRejDate;
    }

    public void setAppAppRejDate(Date appAppRejDate) {
        this.appAppRejDate = appAppRejDate;
    }

    public String getApmBplNo() {
        return apmBplNo;
    }

    public void setApmBplNo(String apmBplNo) {
        this.apmBplNo = apmBplNo;
    }

    public Long getApmUID() {
        return apmUID;
    }

    public void setApmUID(Long apmUID) {
        this.apmUID = apmUID;
    }

    public Long getApmBplYearIssue() {
        return apmBplYearIssue;
    }

    public void setApmBplYearIssue(Long apmBplYearIssue) {
        this.apmBplYearIssue = apmBplYearIssue;
    }

    public String getApmBplIssueAuthority() {
        return apmBplIssueAuthority;
    }

    public void setApmBplIssueAuthority(String apmBplIssueAuthority) {
        this.apmBplIssueAuthority = apmBplIssueAuthority;
    }

    public String gethStatus() {
        return hStatus;
    }

    public void sethStatus(String hStatus) {
        this.hStatus = hStatus;
    }    

    public Long getLocId() {
        return locId;
    }

    public void setLocId(Long locId) {
        this.locId = locId;
    }

    public String[] getPkValues() {
        return new String[] { "COM", "TB_CFC_APPLICATION_MST_HIST", "H_APM_APPLICATIONID" };
    }

}
