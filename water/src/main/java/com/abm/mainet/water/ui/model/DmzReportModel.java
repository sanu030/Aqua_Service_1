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
public class DmzReportModel extends AbstractFormModel  {
	
	 public List<LookUp> getZoneList() {
		return zoneList;
	}
	public void setZoneList(List<LookUp> zoneList) {
		this.zoneList = zoneList;
	}
	public Long getZone() {
		return zone;
	}
	public void setZone(Long zone) {
		this.zone = zone;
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
	private static final long serialVersionUID = 1L;
		
		private List<LookUp> zoneList;
		private Long zone;
		private Long faYearid;
		private List<FinYearDTO> financialYrList = new ArrayList<>(0);

}
