package com.abm.mainet.water.ui.model;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;

@Component @Primary
@Scope(WebApplicationContext.SCOPE_SESSION)
public class GroupCategoryWiseOutstandingModel extends AbstractFormModel{
	
private static final long serialVersionUID = 1L;
	
	private List<LookUp> location;
	private Long binderId;
	private String reportType;
	public Long getBinderId() {
		return binderId;
	}
	
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public void setBinderId(Long binderId) {
		this.binderId = binderId;
	}
	public List<LookUp> getBinderList() {
		return binderList;
	}
	public void setBinderList(List<LookUp> binderList) {
		this.binderList = binderList;
	}
	private List<LookUp> binderList;
	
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
	public TbWtCsmrInfoDTO getCsmrInfoDto() {
		return csmrInfoDto;
	}
	public String getGroupCode() {
		return groupCode;
	}
	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}
	public void setCsmrInfoDto(TbWtCsmrInfoDTO csmrInfoDto) {
		this.csmrInfoDto = csmrInfoDto;
	}
	private Long locationId;
	private TbWtCsmrInfoDTO csmrInfoDto = new TbWtCsmrInfoDTO();
	
	private String groupCode; 
	
	public List<String> getGroupCodeList() {
		return groupCodeList;
	}
	public void setGroupCodeList(List<String> groupCodeList) {
		this.groupCodeList = groupCodeList;
	}
	private List<String> groupCodeList;

}
