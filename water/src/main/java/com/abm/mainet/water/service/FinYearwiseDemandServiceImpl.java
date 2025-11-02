package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Path;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface="com.abm.mainet.water.service.FinYearwiseDemandService")
@Api(value = "/FinYearwiseDemandService")
@Path("/FinYearwiseDemandService")
public class FinYearwiseDemandServiceImpl implements FinYearwiseDemandService {

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	@Transactional
	public String getFinYearWiseDemandDetails(Date frmDate, Date toDate, Long locId,Long fyId) {
		// TODO Auto-generated method stub
		String fileName="";
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		if(locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43 )
		{
			fileName = MainetConstants.FinYearwiseDemandJasperFiles.ALL_ZONE_FIN_DEMAND_REPORT.getColDescription();
		}
		else
		if(locId!=0)
		{
			 fileName = MainetConstants.FinYearwiseDemandJasperFiles.FIN_DEMAND_REPORT.getColDescription();
		}
		else if(locId==0)
		{
		     fileName = MainetConstants.FinYearwiseDemandJasperFiles.ALL_FIN_DEMAND_REPORT.getColDescription();
		}
		
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("From_Date", fromDate);
		oParms.put("To_Date", toDate1);
		oParms.put("ward_id", locId.toString());
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	@Transactional
	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName) {
		// TODO Auto-generated method stub
		String filePath = "";
		String fileNames = "";
		FileOutputStream fos = null;
		File someFile = null;
		String pdfNameGenarated = null;
		byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
		try {
			if (bytes.length > 1) {
				String genFilName = fileName.substring(0, fileName.length() - 6);
				fileNames = genFilName.replace(" ", "_") + "_" + Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;
				filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
						+ fileNames;
				pdfNameGenarated = Filepaths.getfilepath() + filePath;
				someFile = new File(pdfNameGenarated);
				Utility.writeOutputStream(someFile, bytes);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {System.out.println("inside finally block");
			/*if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}*/
		}
		filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
		return filePath;
		
	}
	
	@Override
	@Transactional
	public String getPendingBillsDetails(Long locId, Long fyId, Long empId , Long binderId , Long cycleId ,Long freqType,String reportType  ) {
		// TODO Auto-generated method stub
		 ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	  String fileName=null;
	  Map oParms=null;
			
        if (reportType.compareTo("ALL") == 0 && binderId!=0 ) {
		    fileName = MainetConstants.PendingBillsReportJasperFiles.PENDING_BILLS_REPORT.getColDescription();
		 
			final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
					+ MainetConstants.FILE_PATH_SEPARATOR;
			oParms = new HashMap();
			oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
			oParms.put("fy_id", fyId);
			oParms.put("ward_id", locId);
			oParms.put("user_id", empId);
			oParms.put("binder_id",binderId);
		    oParms.put("cycle_id", cycleId);
		    oParms.put("fq_id", freqType);
        }
        else if (reportType.compareTo("ALL") == 0 && binderId==0 )
        {
        	  fileName = MainetConstants.PendingBillsReportAllBinderJasperFiles.PENDING_BILLS_REPORT_ALL_BINDER.getColDescription();
     		 
  			final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
  					+ MainetConstants.FILE_PATH_SEPARATOR;
  		    oParms = new HashMap();
  			oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
  			oParms.put("fy_id", fyId);
  			oParms.put("ward_id", locId);
  			oParms.put("user_id", empId);
  		    oParms.put("cycle_id", cycleId);
  		    oParms.put("fq_id", freqType);
        }

			return generateJasperReportPDF(outputStream, oParms, fileName);
			 
	}

	@Override
	public String getTechnicalPerformanceReport(Date frmDate, Date toDate, Long locId) {
		// TODO Auto-generated method stub
        String fileName="";
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		 fileName = MainetConstants.TechnicalPerormanceJasperFiles.TECHNICAL_PERFORMANCE_REPORT.getColDescription();
		
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("fromDate", fromDate);
		oParms.put("toDate", toDate1);
		oParms.put("locId", locId);
		return generateJasperReportPDF(outputStream, oParms, fileName);

	}

	@Override
	public String getmetrCutoffRestorationetails(Long locId, Long empId, Long binder, Date frmDate, Date toDate,String reportType) 
	{   
		
		String fileName="";
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		if(reportType.compareTo("MC") == 0)
		{
		fileName=MainetConstants.MetrCutoffRestorationJasperFiles.METER_CUTOFF_REPORT.getColDescription();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("ward_id", locId);
		oParms.put("binder_no",binder);
		}
		else if(reportType.compareTo("MR") == 0)
			{
			fileName=MainetConstants.MetrCutoffRestorationJasperFiles.METER_RESTORATION_REPORT.getColDescription();
			oParms.put("from_date", fromDate);
			oParms.put("to_date", toDate1);
			oParms.put("ward_id", locId);
			oParms.put("binder_no",binder);
			
			}
		else if(reportType.compareTo("MCR") == 0)
		{
		fileName=MainetConstants.MetrCutoffRestorationJasperFiles.METER_CUTOFF_RESTORATION_REPORT.getColDescription();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("ward_id", locId);
		oParms.put("binder_no",binder);
		}
		
		
		
		return generateJasperReportPDF(outputStream, oParms, fileName);
		
	}

	@Override
	public String getDMZReportDetails(String zone, Long fyId) {
		// TODO Auto-generated method stub
		
         String fileName="";
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		 fileName = MainetConstants.DMZReportJasperFiles.DMZ_REPORT.getColDescription();
		
		 
		
		Map oParms = new HashMap();
		oParms.put("fin_year", fyId);
		oParms.put("zone", zone);
		return generateJasperReportPDF(outputStream, oParms, fileName);
		
	}

	@Override
	public String getBillDemandDeatils(Long locId, Long fyId) {
		// TODO Auto-generated method stub
        String fileName="";
        
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		 fileName = MainetConstants.BillDemandReportJasperFiles.BILL_DEMAND_REPORT.getColDescription();
		
		 
		
		Map oParms = new HashMap();
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("FY_ID", fyId);
		oParms.put("Ward_Id", locId);
		oParms.put("sReportSourcePath", jrxmlFileLocation);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}
	
	@Override
	public String getDCOReportDetails(Long locId, Long empId, Long binder) {
		// TODO Auto-generated method stub
        String fileName="";
        
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		 fileName = MainetConstants.DCOReportJasperFiles.DCO_REPORT.getColDescription();
		
		 
		
		Map oParms = new HashMap();
		oParms.put("binder_id", binder);
		oParms.put("ward_id", locId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}


}
