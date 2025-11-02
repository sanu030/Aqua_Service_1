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
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Primary;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.UserPerformanceService")
@Api(value = "/UserPerformanceService")
@Path("/UserPerformanceService")
public class UserPerformanceServiceImpl implements UserPerformanceService {
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;
	
	@Override
	@Transactional
	public String getUserPerformDetails(Date frmDate, Date toDate, Long locId) {
		// TODO Auto-generated method stub
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.UserPerformanceJasperFiles.USER_PERFORMANCE_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("ward_id", locId);
		oParms.put("SUBREPORT_DIR",jrxmlFileLocation);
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
	public String getDateWisePerformDetails(Date frmDate, Date toDate) {
		// TODO Auto-generated method stub
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.DatewisePerformanceJasperFiles.DATE_WISE_PERFORMANCE_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		return generateJasperReportPDF(outputStream, oParms, fileName);
		
	}

	@Override
	public String getGSTReport(Date frmDate, Date toDate) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.ReceiptCancelGSTReportJasperFiles.RECEIPT_CANCEL_GST_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		return generateJasperReportPDF(outputStream, oParms, fileName);
		
	}

}
