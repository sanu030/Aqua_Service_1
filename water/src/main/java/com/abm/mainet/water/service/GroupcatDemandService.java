package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@WebService
@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
public interface GroupcatDemandService   {
	
	public String getGroupcatDemandDetails(Date frmDate,Date toDate,Long fyId ,Long locId);
	
	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);


}
