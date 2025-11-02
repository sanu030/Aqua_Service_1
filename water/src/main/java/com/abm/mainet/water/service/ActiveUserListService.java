package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Map;

public interface ActiveUserListService {
	
	public String getActiveUserListDetails(Long locId );
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

}
