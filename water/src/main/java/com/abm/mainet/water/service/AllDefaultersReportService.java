package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Map;

public interface AllDefaultersReportService {
	 
	public String getAllDefaultersDetails (Long locId,int noOfDefaulter,String groupCategory,String csTrmGroup,String reportType);
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);


}
