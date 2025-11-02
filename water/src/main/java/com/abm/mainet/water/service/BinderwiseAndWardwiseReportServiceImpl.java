package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Path;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.BinderwiseAndWardwiseReportRepository;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.ibm.icu.text.SimpleDateFormat;
import com.mysql.jdbc.Util;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.BinderwiseAndWardwiseReportService")
@Api(value = "/binderwiseAndWardwiseReportServiceImpl")
@Path("/binderwiseAndWardwiseReportServiceImpl")
public class BinderwiseAndWardwiseReportServiceImpl implements BinderwiseAndWardwiseReportService {

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Autowired
	private BinderwiseAndWardwiseReportRepository binderwiseAndWardwiseReportRepository;

	@Override
	@Transactional
	public String getBinderWiseReport(Long wardId, Long userId, String reportType, Date fromDate, Date toDate,
			String billApproved, Long finyear, String cycleDisplay, Long cycleId, Long freqType, Long binderNumber,Long binder) {
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		final String mcgmlogo = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yy");
		Map oParms = new HashMap();
		if (reportType.equals(MainetConstants.Water.BMCR)) {
			fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.BINDER_WISE_REPORT.getColDescription();
			oParms.put("ward_id", wardId);
			oParms.put("user_id", userId);
		} else if (reportType.equals(MainetConstants.Water.WAMCR)) {
			fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.WARD_WISE_REPORT.getColDescription();
			oParms.put("ward_id", wardId);
			oParms.put("user_id", userId);
		} 
		
		else if (reportType.equals(MainetConstants.Water.ACMCR)) {
			fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.ALL_CCN_WISE_REPORT.getColDescription();
			oParms.put("ward_id", wardId);
			oParms.put("user_id", userId);
		}
		else if (reportType.equals(MainetConstants.Water.RJXBILL)) {
			fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.REJECTION_BILLS.getColDescription();
			oParms.put("ward_id", wardId);
			oParms.put("from_date", formatter.format(fromDate));
			oParms.put("to_date", formatter.format(toDate));
			oParms.put("fy_Id", finyear.toString());
		} else if (reportType.equals(MainetConstants.Water.EXPBILL)) {
			/*financial year removed--UAT Defect-12829- Manish Chaurasiya*/
			fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.EXCEPTION_BILLS_REPORT
					.getColDescription();
			oParms.put("ward_id", wardId);
			oParms.put("bill_approved", "Y");
			oParms.put("binder", binder);
		} else if (reportType.equals(MainetConstants.Water.BRRFYC)) {
			List<Long> cycleIdList = fetchCycleId(cycleDisplay);
			String str = "";
			for (Long str1 : cycleIdList) {
				str += str1 + ",";
			}
			String cycleids = "";
			if (str != null && str.length() > 0 && str.charAt(str.length() - 1) == ',') {
				cycleids = str.substring(0, str.length() - 1);
			} else {
				cycleids = str;
			}
			//Code
			if(StringUtils.isEmpty(cycleids)) {
				cycleids=cycleDisplay;
			}
			fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.BILL_REGISTER_REPORT_FY_CYCLE
					.getColDescription();
			SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd");
			oParms.put("w_id", wardId);
			oParms.put("cycle_id", cycleids);
			oParms.put("user_login", userId);
			oParms.put("From_date", formatter1.format(fromDate));
			oParms.put("To_date", formatter1.format(toDate));
			//oParms.put("mcgmlogo", mcgmlogo);
			
		} else if (reportType.equals(MainetConstants.Water.AQC)) {
			fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.AQ_CONSUMPTION.getColDescription();
			oParms.put("fy", finyear);
			oParms.put("cy", cycleId);
			oParms.put("ward", wardId);
			oParms.put("binder", binderNumber);
			oParms.put("bill_freq", freqType);
			oParms.put("generatedBy", userId);
			

		}
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	@Transactional
	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName) {
		String filePath = "";
		String fileNames = "";
		//FileOutputStream fos = null;
		File someFile = null;
		String pdfNameGenarated = null;
		byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
		try {
			if (bytes.length > 1) {
				String genFilName = fileName.substring(0, fileName.length() - 6);

				fileNames = genFilName + "_" + Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;

				filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
						+ fileNames;
				pdfNameGenarated = Filepaths.getfilepath() + filePath;
				someFile = new File(pdfNameGenarated);
				try(FileOutputStream fos = new FileOutputStream(someFile)){
				fos.write(bytes);
				fos.flush();
				fos.close();
				}catch(Exception e) {
					e.printStackTrace();
				}finally {
					System.out.println("inside finally block");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {System.out.println("inside finally block");/*
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		*/}
		filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
		return filePath;
	}

	@Override
	@Transactional
	public List<String> fetchDistinctCycleDisplay() {
		final List<String> cycleDisplay = new ArrayList<>();
		List<Object> list = binderwiseAndWardwiseReportRepository.fetchDistinctCycleDisplay();
		for (Object object : list) {
			cycleDisplay.add(String.valueOf(object));
		}
		return cycleDisplay;
	}

	@Override
	@Transactional
	public List<Long> fetchCycleId(String cycle) {
		List<Long> list = binderwiseAndWardwiseReportRepository.fetchCycleId(cycle);
		StringBuilder str;
		if (list != null && !list.isEmpty()) {
			return list;
		}
		return list;
	}

	@Override
	public String getAq1Report(Long locId, Long userId, Long faYearid, Long cycleId, Long frquency, Long binderNumber) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = null;
		Map oParms = new HashMap();
		fileName = MainetConstants.BinderwiseAndWardwiseReportJasperFiles.AQ1_CONSUMPTION.getColDescription();
		oParms.put("fy", faYearid);
		oParms.put("cy", cycleId);
		oParms.put("ward", locId);
		oParms.put("binder", binderNumber);
		oParms.put("bill_freq", frquency);
		oParms.put("generatedBy", userId);
		
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}
	
	

}
