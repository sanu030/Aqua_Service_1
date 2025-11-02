package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class PendingBillsModel extends AbstractFormModel {
	
private static final long serialVersionUID = 1L;
	
	private List<LookUp> location;
	private Long locationId;
	private Long faYearid;
	private Long frquency;
	private List<FinYearDTO> financialYrList = new ArrayList<>(0);
	private Long cycleId;
	private List<LookUp> mrCycle=new ArrayList<>(0);
	private Long binderId;
	private List<LookUp> binderList;
	private Long freqPrefix;
	private String reportType;
	
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public Long getFreqPrefix() {
		return freqPrefix;
	}
	public void setFreqPrefix(Long freqPrefix) {
		this.freqPrefix = freqPrefix;
	}
	public List<LookUp> getMrCycle() {
		return mrCycle;
	}
	public void setMrCycle(List<LookUp> mrCycle) {
		this.mrCycle = mrCycle;
	}
    public Long getBinderId() {
		return binderId;
	}
	public void setBinderId(Long binderId) {
		this.binderId = binderId;
	}
	public Long getFrquency() {
		return frquency;
	}
	public void setFrquency(Long frquency) {
		this.frquency = frquency;
	}
    
	public Long getCycleId() 
	 { 
		 return cycleId; 
	 } 
	public void setCycleId(Long cycleId) 
	 {
		 this.cycleId = cycleId; 
	 }
	 
	
	
	
	public List<LookUp> getBinderList() {
		return binderList;
	}
	public void setBinderList(List<LookUp> binderList) {
		this.binderList = binderList;
	}
	
	 
	 public List<LookUp> getLocation() {
		return location;
	}
	public void setLocation(List<LookUp> location) {
		this.location = location;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	public Long getFaYearid() {
		return faYearid;
	}
	public void setFaYearid(Long faYearid) {
		this.faYearid = faYearid;
	}
	public List<FinYearDTO> getFinancialYrList() {
		return financialYrList;
	}
	public void setFinancialYrList(List<FinYearDTO> financialYrList) {
		this.financialYrList = financialYrList;
	}
	
	
	

}
