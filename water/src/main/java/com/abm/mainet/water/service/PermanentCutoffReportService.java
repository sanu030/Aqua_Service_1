package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Map;

public interface PermanentCutoffReportService {
	
	public String getPermanentCutoffReportDetails(Long locId , Long empId );
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);


}
