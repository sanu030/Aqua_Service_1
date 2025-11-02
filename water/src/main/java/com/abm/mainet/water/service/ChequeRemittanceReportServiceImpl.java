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
/*
 * @WebService(endpointInterface =
 * "com.abm.mainet.water.service.ChequeRemittanceReportService")
 * 
 * @Api(value = "/ChequeRemittanceReportService")
 * 
 * @Path("/ChequeRemittanceReportService")
 */
public class ChequeRemittanceReportServiceImpl implements ChequeRemittanceReportService {
	
	String fileName;

	@Autowired
	private HelpDeskRepository helpDeskRepository;
	
	@Override
	@Transactional
	public String getChequeRemittanceDetails(Date tranDate, Long locId,String reportType) {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		if ((reportType.compareTo("s1")==0)) {
			fileName = MainetConstants.ChequeRemittanceReportShift1JasperFiles.CHEQUE_REMITTANCE_REPORT.getColDescription();
		} else if((reportType.compareTo("s2")==0)) {
			fileName = MainetConstants.ChequeRemittanceReportShift2JasperFiles.CHEQUE_REMITTANCE_REPORT.getColDescription();
		}
		else  if((reportType.compareTo("sall")==0)){
			fileName = MainetConstants.ChequeRemittanceReportJasperFiles.CHEQUE_REMITTANCE_REPORT.getColDescription();
		}
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String trandate = formatter.format(tranDate);
		Map oParms = new HashMap();
		
		oParms.put("tran_date", trandate);
		oParms.put("ward_id", locId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
		}

	@Override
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
	
	

}
