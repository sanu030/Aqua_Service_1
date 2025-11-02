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
public class DailyCounterwiseCollectionReportModel extends AbstractFormModel
{
	 private static final long serialVersionUID = 1L;
		
		private List<LookUp> location;
		private Date tranDate;
		private Long locationId;
		private Long counter;
		private String reportType;
		
		public String getReportType() {
			return reportType;
		}
		public void setReportType(String reportType) {
			this.reportType = reportType;
		}
		public List<LookUp> getLocation() {
			return location;
		}
		public void setLocation(List<LookUp> location) {
			this.location = location;
		}
		public Date getTranDate() {
			return tranDate;
		}
		public void setTranDate(Date tranDate) {
			this.tranDate = tranDate;
		}
		public Long getLocationId() {
			return locationId;
		}
		
		public Long getCounter() {
			return counter;
		}
		public void setCounter(Long counter) {
			this.counter = counter;
		}
		public void setLocationId(Long locationId) {
			this.locationId = locationId;
		}
	

}
