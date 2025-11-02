package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Map;

public interface PriorBillOutstandingAsOndateService 
{
	
public String getPriorBillOutstandingAsOndateDetails();
	
public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

}
