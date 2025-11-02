package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.BinderwiseAndWardwiseReportDTO;

@Primary @Component
@Scope("session")
public class BillReportModel extends AbstractFormModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1541736174975519628L;

	private BinderwiseAndWardwiseReportDTO binderAndWardReportDTO = new BinderwiseAndWardwiseReportDTO();
	private List<LookUp> location;

	private List<String> cycleDisplayList;
	private List<FinYearDTO> financialYrList = new ArrayList<>(0);

	Map<Long, String> finacialMap = new HashMap<>();

	private Long freqPrefix;
	
	

	private Long binder;
	
	public Long getBinder() {
		return binder;
	}

	public void setBinder(Long binder) {
		this.binder = binder;
	}

	private List<LookUp> binderList;

	private List<LookUp> mrCycle = new ArrayList<>(0);

	public List<LookUp> getBinderList() {
		return binderList;
	}

	public void setBinderList(List<LookUp> binderList) {
		this.binderList = binderList;
	}

	public BinderwiseAndWardwiseReportDTO getBinderAndWardReportDTO() {
		return binderAndWardReportDTO;
	}

	public void setBinderAndWardReportDTO(BinderwiseAndWardwiseReportDTO binderAndWardReportDTO) {
		this.binderAndWardReportDTO = binderAndWardReportDTO;
	}

	public List<LookUp> getLocation() {
		return location;
	}

	public void setLocation(List<LookUp> location) {
		this.location = location;
	}

	public List<String> getCycleDisplayList() {
		return cycleDisplayList;
	}

	public void setCycleDisplayList(List<String> cycleDisplayList) {
		this.cycleDisplayList = cycleDisplayList;
	}

	public Map<Long, String> getFinacialMap() {
		return finacialMap;
	}

	public void setFinacialMap(Map<Long, String> finacialMap) {
		this.finacialMap = finacialMap;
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

	public List<FinYearDTO> getFinancialYrList() {
		return financialYrList;
	}

	public void setFinancialYrList(List<FinYearDTO> financialYrList) {
		this.financialYrList = financialYrList;
	}
	
	
}
