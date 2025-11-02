package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

public interface NeftReportService {
	
	public String getneftReportDetails(Date frmDate,Date toDate);
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
     public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
	
	

}
