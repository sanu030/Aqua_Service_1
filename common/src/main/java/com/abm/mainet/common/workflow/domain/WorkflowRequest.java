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

import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.map.annotate.JsonDeserialize;
import org.codehaus.jackson.map.annotate.JsonSerialize;
import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WORKFLOW_REQUEST")
@JsonAutoDetect
@JsonSerialize
@JsonDeserialize
@JsonIgnoreProperties(ignoreUnknown = true)
public class WorkflowRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "WORKFLOW_REQ_ID")
    private Long id;

    @Column(name = "APM_APPLICATION_ID")
    private Long applicationId;

    @Column(name = "REFERENCE_ID")
    private String referenceId;

    @Column(name = "PROCESS_SESSIONID")
    private Long processSessionId;

    @Column(name = "PROCESS_NAME")
    private String processName;

    @Column(name = "WORFLOW_TYPE_ID")
    private Long workflowTypeId;

    @Column(name = "ORGID")
    private Long orgId;

    @Column(name = "EMPID")
    private Long empId;

    @Column(name = "EMPL_TYPE")
    private Long empType;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "LAST_DECISION")
    private String lastDecision;

    @Column(name = "APPLICATION_SLA_DURATION")
    private Long applicationSlaDurationInMS;

    @Column(name = "DATE_OF_REQUEST")
    private Date dateOfRequest = new Date();

    @Column(name = "LAST_DATE_OF_ACTION")
    private Date lastDateOfAction;

    @Column(name = "CREATED_DATE")
    private Date createdDate = new Date();

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "UPDATED_DATE")
    private Date modifiedDate;

    @Column(name = "UPDATED_BY")
    private Long modifiedBy;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "WORKFLOW_REQ_ID", referencedColumnName = "WORKFLOW_REQ_ID")
    private List<WorkflowAction> actions = new ArrayList<>();;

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

    public Long getProcessSessionId() {
        return processSessionId;
    }

    public void setProcessSessionId(final Long processSessionId) {
        this.processSessionId = processSessionId;
    }

    public String getProcessName() {
        return processName;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public Long getWorkflowTypeId() {
        return workflowTypeId;
    }

    public void setWorkflowTypeId(final Long workflowTypeId) {
        this.workflowTypeId = workflowTypeId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public String getLastDecision() {
        return lastDecision;
    }

    public void setLastDecision(String lastDecision) {
        this.lastDecision = lastDecision;
    }

    public Long getApplicationSlaDurationInMS() {
        return applicationSlaDurationInMS;
    }

    public void setApplicationSlaDurationInMS(Long applicationSlaDurationInMS) {
        this.applicationSlaDurationInMS = applicationSlaDurationInMS;
    }

    public Date getDateOfRequest() {
        return dateOfRequest;
    }

    public void setDateOfRequest(final Date dateOfRequest) {
        this.dateOfRequest = dateOfRequest;
    }

    public Date getLastDateOfAction() {
        return lastDateOfAction;
    }

    public void setLastDateOfAction(Date lastDateOfAction) {
        this.lastDateOfAction = lastDateOfAction;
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

    public List<WorkflowAction> getActions() {
        return actions;
    }

    public void setActions(final List<WorkflowAction> actions) {
        this.actions = actions;
    }

    public void addAction(final WorkflowAction action) {
        actions.add(action);
    }

    public String[] getPkValues() {
        return new String[] { "COM", "TB_WORKFLOW_REQUEST", "WORKFLOW_REQ_ID" };
    }

}
