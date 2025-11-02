package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

public interface PlumberActiveReportService {

 

 public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);

 

 public String getPlumberReportDetails();

}
