package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;


@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class BillCCNCountModel extends AbstractFormModel 
{
	
	private static final long serialVersionUID = 1L;
	
	
	 private Long faYearid;
	 private List<FinYearDTO> financialYrList = new ArrayList<>(0);
	 private Long locationId;
	 private List<LookUp> location;

	 
	 
	public Long getLocationId() {
		return locationId;
	}


	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}


	public List<LookUp> getLocation() {
		return location;
	}


	public void setLocation(List<LookUp> location) {
		this.location = location;
	}


	public List<FinYearDTO> getFinancialYrList() {
		return financialYrList;
	}


	public void setFinancialYrList(List<FinYearDTO> financialYrList) {
		this.financialYrList = financialYrList;
	}


	public Long getFaYearid() {
		return faYearid;
	}


	public void setFaYearid(Long faYearid) {
		this.faYearid = faYearid;
	}


	
	
}
