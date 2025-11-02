package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class ReportDto implements Serializable {
    
   
    private static final long serialVersionUID = 1L;
    
    private Long locId;
    private Date fromDate;
    private Date toDate;
    private Long faYearid;
    private String reportType;
    private Long month;
    
    
    public Long getMonth() {
        return month;
    }
    public void setMonth(Long month) {
        this.month = month;
    }
    public Long getFaYearid() {
        return faYearid;
    }
    public void setFaYearid(Long faYearid) {
        this.faYearid = faYearid;
    }    
    
    public String getReportType() {
        return reportType;
    }
    public void setReportType(String reportType) {
        this.reportType = reportType;
    }
    public Long getLocId() {
        return locId;
    }
    public void setLocId(Long locId) {
        this.locId = locId;
    }
    public Date getFromDate() {
        return fromDate;
    }
    public void setFromDate(Date fromDate) {
        this.fromDate = fromDate;
    }
    public Date getToDate() {
        return toDate;
    }
    public void setToDate(Date toDate) {
        this.toDate = toDate;
    }
    
    
    

}
