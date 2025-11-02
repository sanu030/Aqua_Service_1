package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface FinYearwiseDemandService {
	
	
	
		public String getFinYearWiseDemandDetails(Date frmDate,Date toDate,Long locId ,Long fyId );
			// TODO Auto-generated method stub
			
		
			// TODO Auto-generated method stub
		public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
		
		public String getPendingBillsDetails (Long locId , Long fyId , Long empId  ,Long binderId  , Long cycleId, Long freqType,String reportType );
		
		public String getTechnicalPerformanceReport(Date frmDate,Date toDate,Long locId );


		public String getmetrCutoffRestorationetails(Long locId, Long empId, Long binder, Date frmDate, Date toDate,String reportType);


		public String getDMZReportDetails(String zone, Long fyId);


		public String getBillDemandDeatils(Long locId, Long fyId);


		public String getDCOReportDetails(Long locId, Long empId, Long binder);
		
	}



