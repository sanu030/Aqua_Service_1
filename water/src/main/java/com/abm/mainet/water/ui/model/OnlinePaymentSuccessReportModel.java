package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;




@Primary @Component
@Scope("session")
public class OnlinePaymentSuccessReportModel extends AbstractFormModel implements Serializable  {
	
	private static final long serialVersionUID = 1L;
	
	private Date toDate;
	private Date fromDate;
    private Long faYearid;
	private List<FinYearDTO> financialYrList = new ArrayList<>(0);
	
	public Date getToDate() {
		return toDate;
	}
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}
	public Date getFromDate() {
		return fromDate;
	}
	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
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
