package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class DateDTO implements Serializable {

    private static final long serialVersionUID = 1804698424444758502L;

    private Date startDate;
    private Date endDate;
    private String flag;

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "DateDTO [startDate=" + startDate + ", endDate=" + endDate + "]";
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

}
