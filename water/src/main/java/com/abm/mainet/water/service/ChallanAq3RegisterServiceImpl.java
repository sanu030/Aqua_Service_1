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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;

@Primary @Service
public class ChallanAq3RegisterServiceImpl implements ChallanAq3RegisterService{
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	public String getAQ3RegisterDetails(Date frmDate, Date toDate, Long locId, String reportType, Long User_id) {
		// TODO Auto-generated method stub
		String fileName="";
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		Map oParms = new HashMap();
		if(reportType.compareTo("c")==0)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String fromDate = formatter.format(frmDate);
			String toDate1 = formatter.format(toDate);
			oParms.put("f_date", fromDate);
			oParms.put("t_date", toDate1);
			oParms.put("ward_id", locId.toString());
			oParms.put("user_id",User_id.toString());
		fileName = MainetConstants.AQ3ChargesJasperFiles.AQ3_REGISTER_CHARGES_REPORT.getColDescription();
		}
		if(reportType.compareTo("d")==0)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String fromDate = formatter.format(frmDate);
			String toDate1 = formatter.format(toDate);
			oParms.put("f_date", fromDate);
			oParms.put("t_date", toDate1);
			oParms.put("ward_id", locId.toString());
			oParms.put("user_id",User_id.toString());
		fileName = MainetConstants.AQ3DepositJasperFiles.AQ3_REGISTER_DEPOSIT_REPORT.getColDescription();	
		}
		
		
		return generateJasperReportPDF(outputStream, oParms, fileName);
		
	}

	@Override
	@Transactional
	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName) {
		// TODO Auto-generated method stub
		String filePath = "";
		String fileNames = "";
		//FileOutputStream fos = null;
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
	public String getAQ3RegisterCsvReconcilReportDetails(Date frmDate, Date toDate, Long locId, String reportType,
			Long User_id) {
		// TODO Auto-generated method stub
		
		String fileName="";
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		Map oParms = new HashMap();
		if(reportType.compareTo("c")==0)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String fromDate = formatter.format(frmDate);
			String toDate1 = formatter.format(toDate);
			oParms.put("f_date", fromDate);
			oParms.put("t_date", toDate1);
			oParms.put("ward_id", locId.toString());
			oParms.put("user_id",User_id.toString());
		fileName = MainetConstants.Aq3ChargesReconcillationReportJasperFiles.AQ3_REGISTER_RECONCIL_CHARGES_REPORT.getColDescription();
		}
		if(reportType.compareTo("d")==0)
		{
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			String fromDate = formatter.format(frmDate);
			String toDate1 = formatter.format(toDate);
			oParms.put("f_date", fromDate);
			oParms.put("t_date", toDate1);
			oParms.put("ward_id", locId.toString());
			oParms.put("user_id",User_id.toString());
		fileName = MainetConstants.Aq3ChargesReconcillationReportJasperFiles.AQ3_REGISTER_RECONCIL_DEPOSIT_REPORT.getColDescription();	
		}
		
		
		return generateJasperReportPDF(outputStream, oParms, fileName);

	}

	

}
