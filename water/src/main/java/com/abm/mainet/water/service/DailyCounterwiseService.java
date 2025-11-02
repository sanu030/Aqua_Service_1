package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

public interface DailyCounterwiseService {
	
	public String getDailyCounterwiseDetails(Date tranDate,Long locId,String reportType, Long counter);
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

}
