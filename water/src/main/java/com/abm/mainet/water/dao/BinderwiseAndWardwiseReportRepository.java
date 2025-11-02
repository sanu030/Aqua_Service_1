package com.abm.mainet.water.dao;

import java.util.List;

public interface BinderwiseAndWardwiseReportRepository {

	public List<Object> fetchDistinctCycleDisplay();

	public List<Long> fetchCycleId(String cycle);

}
