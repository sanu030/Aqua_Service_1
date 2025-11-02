package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class AllDefaultersReportModel extends AbstractFormModel{
	
	private static final long serialVersionUID = 1L;
	
	private List<LookUp> location;
	private Long locationId;
	private int noOfDefaulter;
	private String reportType;
	private TbWtCsmrInfoDTO csmrInfoDto = new TbWtCsmrInfoDTO();
	
	
	public TbWtCsmrInfoDTO getCsmrInfoDto() {
		return csmrInfoDto;
	}
	public void setCsmrInfoDto(TbWtCsmrInfoDTO csmrInfoDto) {
		this.csmrInfoDto = csmrInfoDto;
	}
	public int getNoOfDefaulter() {
		return noOfDefaulter;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public void setNoOfDefaulter(int noOfDefaulter) {
		this.noOfDefaulter = noOfDefaulter;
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

	
	

}
