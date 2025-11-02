package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces({ MediaType.APPLICATION_JSON})

public interface UserPerformanceService {
	
	
	public String getUserPerformDetails(Date frmDate,Date toDate,Long locId );
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
    public String getDateWisePerformDetails(Date frmDate,Date toDate);
    public String getGSTReport(Date frmDate,Date toDate);
    
}
	
	
	
	
	


