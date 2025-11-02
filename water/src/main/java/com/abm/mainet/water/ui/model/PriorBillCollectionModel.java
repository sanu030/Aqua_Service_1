package com.abm.mainet.water.ui.model;

import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class PriorBillCollectionModel extends AbstractFormModel {
	
private static final long serialVersionUID = 1L;
	
	private List<LookUp> location;
	private Date toDate;
	private Date fromDate;
	private Long locationId;
	
	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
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

	private Long orgId;
	
	
	public List<LookUp> getLocation() {
        return location;
    }

    public void setLocation(List<LookUp> location) {
        this.location = location;
    }
	
    public Long getOrgId() { 
		 return orgId; 
		 }
	 
	 public void setOrgId(final Long orgId) 
	 {
		 this.orgId = orgId;
	 }
	

}
