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

@Primary
@Entity
@Table(name = "TB_WT_MYBMC24X7_LOG")
public class TbWtMyBMC24X7Entity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "LOG_ID", nullable = false)
    private Long logId;

    @Column(name = "CS_CCN")
    private String csCcn;

    @Column(name = "REQUEST_BODY")
    private String requestBody;

    @Column(name = "STATUS_CODE")
    private String statusCode;

    @Column(name = "LOG") 
    private String log;

    @Column(name = "CREATED_DATE") 
    private Date createdDate;
    
    @Column(name = "ACTION_FLAG")
    private String actionFlag;

    public Long getLogId() {
        return logId;
    }

    public String getCsCcn() {
        return csCcn;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public String getLog() {
        return log;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setLogId(Long logId) {
        this.logId = logId;
    }

    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public void setLog(String log) {
        this.log = log;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_MYBMC24X7_LOG", "LOG_ID" };
    }

    public String getActionFlag() {
        return actionFlag;
    }

    public void setActionFlag(String actionFlag) {
        this.actionFlag = actionFlag;
    }

}
