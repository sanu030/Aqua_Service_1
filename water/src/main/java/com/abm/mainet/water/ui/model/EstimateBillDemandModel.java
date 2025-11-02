package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.BinderwiseAndWardwiseReportDTO;

@Component @Primary
@Scope(WebApplicationContext.SCOPE_SESSION)
public class EstimateBillDemandModel extends AbstractFormModel {

	 private static final long serialVersionUID = 1L;
		
		private List<LookUp> location;
		private Long locationId;
		private Long faYearid;
		private List<FinYearDTO> financialYrList = new ArrayList<>(0);
		private Long freqPrefix;
		

		private BinderwiseAndWardwiseReportDTO binderAndWardReportDTO = new BinderwiseAndWardwiseReportDTO();
		

		private List<String> cycleDisplayList;
		Map<Long, String> finacialMap = new HashMap<>();

		private Long binder;		
		
		
		
		public BinderwiseAndWardwiseReportDTO getBinderAndWardReportDTO() {
			return binderAndWardReportDTO;
		}
		public void setBinderAndWardReportDTO(BinderwiseAndWardwiseReportDTO binderAndWardReportDTO) {
			this.binderAndWardReportDTO = binderAndWardReportDTO;
		}
		public Long getBinder() {
			return binder;
		}
		public void setBinder(Long binder) {
			this.binder = binder;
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
		public Long getFreqPrefix() {
			return freqPrefix;
		}
		public void setFreqPrefix(Long freqPrefix) {
			this.freqPrefix = freqPrefix;
		}
		
	
	
	
}
