package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_ADCR_DOC_REQUEST")

public class AutoDCRRequestDocEntity implements Serializable {

    private static final long serialVersionUID = -7185879432886799229L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "REQUEST_ID", nullable = false)
    private Long requestId;
    @Column(name = "APP_ID")
    private Long appId;
    @Column(name = "FK_ID")
    private Long fkId;
    @Column(name = "ADCR_UID")
    private String uid;
    @Column(name = "PFORM_REQUEST")
    private String pformRequest;
    @Column(name = "PFORM_RESPONSE")
    private String pformResponse;
    @Column(name = "PFORM_LOG")
    private String pformLog;
    @Column(name = "270A_REQUEST")
    private String request270A;
    @Column(name = "270A_RESPONSE")
    private String response270A;
    @Column(name = "270A_LOG")
    private String log270A;
    @Column(name = "CREATED_DATE")
    private Date createdDate;
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;

    public Long getRequestId() {
        return requestId;
    }

    public Long getAppId() {
        return appId;
    }

    public Long getFkId() {
        return fkId;
    }

    public String getUid() {
        return uid;
    }

    public String getPformRequest() {
        return pformRequest;
    }

    public String getPformResponse() {
        return pformResponse;
    }

    public String getPformLog() {
        return pformLog;
    }

    public String getRequest270A() {
        return request270A;
    }

    public String getResponse270A() {
        return response270A;
    }

    public String getLog270A() {
        return log270A;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public void setAppId(Long appId) {
        this.appId = appId;
    }

    public void setFkId(Long fkId) {
        this.fkId = fkId;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setPformRequest(String pformRequest) {
        this.pformRequest = pformRequest;
    }

    public void setPformResponse(String pformResponse) {
        this.pformResponse = pformResponse;
    }

    public void setPformLog(String pformLog) {
        this.pformLog = pformLog;
    }

    public void setRequest270A(String request270a) {
        request270A = request270a;
    }

    public void setResponse270A(String response270a) {
        response270A = response270a;
    }

    public void setLog270A(String log270a) {
        log270A = log270a;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_ADCR_DOC_REQUEST", "REQUEST_ID" };
    }

}
