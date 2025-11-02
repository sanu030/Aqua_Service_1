package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

public interface ChallanAq3RegisterService {
	
	public String getAQ3RegisterDetails(Date frmDate,Date toDate,Long locId , String reportType ,Long User_id  );
	// TODO Auto-generated method stub
	

	// TODO Auto-generated method stub
public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);


public String getAQ3RegisterCsvReconcilReportDetails(Date frmDate, Date toDate, Long locId, String reportType,
		Long empId);

}
