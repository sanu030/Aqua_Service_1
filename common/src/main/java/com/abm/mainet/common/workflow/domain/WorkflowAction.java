package com.abm.mainet.common.workflow.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.codehaus.jackson.map.annotate.JsonDeserialize;
import org.codehaus.jackson.map.annotate.JsonSerialize;
import org.hibernate.annotations.GenericGenerator;

import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WORKFLOW_ACTION")
@JsonSerialize
@JsonDeserialize
@JsonIgnoreProperties(ignoreUnknown = true)
public class WorkflowAction implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "WORKFLOW_ACT_ID")
    private Long id;

    @Column(name = "APM_APPLICATION_ID")
    private Long applicationId;

    @Column(name = "REFERENCE_ID")
    private String referenceId;

    @Column(name = "DECISION")
    private String decision;

    @Column(name = "COMMENTS")
    private String comments;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "EMPID")
    private Long empId;

    @Column(name = "EMPL_TYPE")
    private Long empType;

    @Column(name = "TASK_ID")
    private Long taskId;

    @Column(name = "TASK_NAME")
    private String taskName;

    @Column(name = "TASK_SLA_DURATION")
    private Long taskSlaDurationInMS;

    @Column(name = "DATE_OF_ACTION")
    private Date dateOfAction = new Date();

    @Column(name = "CREATED_DATE")
    private Date createdDate = new Date();

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "UPDATED_DATE")
    private Date modifiedDate;

    @Column(name = "UPDATED_BY")
    private Long modifiedBy;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "WORKFLOW_ACT_ID", referencedColumnName = "WORKFLOW_ACT_ID")
    private List<CFCAttachment> attachments = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(final String decision) {
        this.decision = decision;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(final String comments) {
        this.comments = comments;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(final Long empId) {
        this.empId = empId;
    }

    public Long getEmpType() {
        return empType;
    }

    public void setEmpType(final Long empType) {
        this.empType = empType;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(final Long taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(final String taskName) {
        this.taskName = taskName;
    }

    public Long getTaskSlaDurationInMS() {
        return taskSlaDurationInMS;
    }

    public void setTaskSlaDurationInMS(Long taskSlaDurationInMS) {
        this.taskSlaDurationInMS = taskSlaDurationInMS;
    }

    public Date getDateOfAction() {
        return dateOfAction;
    }

    public void setDateOfAction(final Date dateOfAction) {
        this.dateOfAction = dateOfAction;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(final Date createdDate) {
        this.createdDate = createdDate;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(final Long createdBy) {
        this.createdBy = createdBy;
    }

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(final Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Long getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(final Long modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public List<CFCAttachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<CFCAttachment> attachments) {
        this.attachments = attachments;
    }

    @Override
    public String toString() {
        return "WorkflowAction [id=" + id + ", applicationId=" + applicationId + ", decision=" + decision + ", comments="
                + comments + ", orgId=" + orgId + ", empId=" + empId + ", empType=" + empType + ", taskId=" + taskId
                + ", taskName=" + taskName + ", dateOfAction=" + dateOfAction + ", createdDate=" + createdDate + ", createdBy="
                + createdBy + ", modifiedDate=" + modifiedDate + ", modifiedBy=" + modifiedBy + ", attachments=" + attachments
                + "]";
    }

    public String[] getPkValues() {
        return new String[] { "COM", "TB_WORKFLOW_ACTION", "WORKFLOW_ACT_ID" };
    }

}