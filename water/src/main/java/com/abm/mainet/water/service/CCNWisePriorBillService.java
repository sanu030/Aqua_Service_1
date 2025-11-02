package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

public interface CCNWisePriorBillService {
	
	public String getCCNWisePriorBillDetails(Long locId ,Long secId ,Long empId ,String report_type );
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
	
}
