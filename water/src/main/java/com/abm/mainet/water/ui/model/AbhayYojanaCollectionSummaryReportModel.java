package com.abm.mainet.water.ui.model;

import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class AbhayYojanaCollectionSummaryReportModel extends AbstractFormModel {
	
private static final long serialVersionUID = 1L; 
	
	private List<LookUp> location;
	private Long locationId;
	private TbWtCsmrInfoDTO csmrInfoDto = new TbWtCsmrInfoDTO();
	private Date toDate;
	private Date fromDate;
	
	public List<LookUp> getLocation() {
		return location;
	}
	public void setLocation(List<LookUp> location) {
		this.location = location;
	}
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
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	
	public TbWtCsmrInfoDTO getCsmrInfoDto() {
		return csmrInfoDto;
	}
	public void setCsmrInfoDto(TbWtCsmrInfoDTO csmrInfoDto) {
		this.csmrInfoDto = csmrInfoDto;
	}
	

}
