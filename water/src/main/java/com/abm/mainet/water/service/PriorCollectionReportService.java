package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

public interface PriorCollectionReportService {
	
	public String getPriorCollection(Long locId ,Long secId ,Date fromDate, Date toDate , Long empId );
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

}
