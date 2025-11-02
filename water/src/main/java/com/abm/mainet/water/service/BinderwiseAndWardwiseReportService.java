package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface BinderwiseAndWardwiseReportService {

	public String getBinderWiseReport(Long wardId, Long userId, String reportType, Date fromDate, Date toDate,
			String billApproved, Long finyear, String cycleDisplay, Long cycleId, Long freqType, Long binderNumber,Long binder);

	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

	public List<String> fetchDistinctCycleDisplay();

	public List<Long> fetchCycleId(String cycle);

	public String getAq1Report(Long locId, Long userId, Long faYearid, Long cycleId, Long frquency, Long binderNumber);
}
