package com.abm.mainet.common.workflow.dto;

import java.io.Serializable;

public class TaskRequesterDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private Long empId;
    private Long empltype;
    private Long orgId;
    private long langId;
    private String status;
    private String eventId;
    private String eventName;

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public Long getEmpltype() {
        return empltype;
    }

    public void setEmpltype(Long empltype) {
        this.empltype = empltype;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public long getLangId() {
        return langId;
    }

    public void setLangId(long langId) {
        this.langId = langId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    @Override
    public String toString() {
        return "TaskRequesterDTO [empId=" + empId + ", orgId=" + orgId + ", langId=" + langId + "]";
    }

}
