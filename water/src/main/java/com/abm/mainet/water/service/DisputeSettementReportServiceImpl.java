package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;

@Primary @Service
public class DisputeSettementReportServiceImpl implements DisputeSettementReportService{
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	@Transactional
	public String getDisputeSettlementDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.DisputeSettlementJasperFiles.DISPUTE_SETTLEMENT_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("f_date", fromDate);
		oParms.put("t_date", toDate1);
		oParms.put("ward", locId);
		oParms.put("user_id",empId);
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
	public String getDisputeRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.DisputeRegisterReportJasperFiles.DISPUTE_REGISTER_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("f_date", fromDate);
		oParms.put("t_date", toDate1);
		oParms.put("ward", locId);
		oParms.put("user_id",empId);
		oParms.put("SUBREPORT_DIR",jrxmlFileLocation);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	public String getCrNoteRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.CrNoteReportJasperFiles.CR_NOTE_REGISTER_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("w_id", locId);
		oParms.put("user_login",empId);
		oParms.put("SUBREPORT_DIR",jrxmlFileLocation);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	public String getDrNoteRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.CrNoteReportJasperFiles.DR_NOTE_REGISTER_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("w_id", locId);
		oParms.put("user_login",empId);
		oParms.put("SUBREPORT_DIR",jrxmlFileLocation);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	public String getUserLoginLogoutDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.LoginLogoutReportJasperFiles.LOGIN_LOGOUT_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("WARD", locId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	public String getMinimumChargesReportDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.MinimumChargesReportJasperFiles.MINIMUM_CHARGES_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("ward_id", locId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	public String getCreditRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.CrNoteReportJasperFiles.CREDIT_REGISTER_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("w_id", locId);
		oParms.put("user_login",empId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
		
	}

	@Override
	public String getDebitRegisterReportDetails(Date frmDate, Date toDate, Long locId, Long empId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.CrNoteReportJasperFiles.DEBIT_REGISTER_REPORT.getColDescription();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("from_date", fromDate);
		oParms.put("to_date", toDate1);
		oParms.put("w_id", locId);
		oParms.put("user_login",empId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}
	
	
	

}
