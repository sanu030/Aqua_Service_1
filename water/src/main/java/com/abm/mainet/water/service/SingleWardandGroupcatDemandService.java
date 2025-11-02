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
@Produces(MediaType.APPLICATION_JSON)
public interface SingleWardandGroupcatDemandService {
	
	public String getWardandGroupcatDetails(Date frmDate,Date toDate,Long locId );
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
}


