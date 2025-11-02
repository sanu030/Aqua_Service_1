package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Map;



public interface CcnLedgerReportService {
	
	public String getCcnLedgerDetails (Long locId , Long fyId , String connectionNo , Long empId );
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

}
