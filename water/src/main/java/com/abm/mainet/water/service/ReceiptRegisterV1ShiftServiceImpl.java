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
@WebService(endpointInterface = "com.abm.mainet.water.service.ReceiptRegisterV1ShiftService")
@Api(value = "/ReceiptRegisterV1ShiftService")
@Path("/ReceiptRegisterV1ShiftService")
public class ReceiptRegisterV1ShiftServiceImpl implements ReceiptRegisterV1ShiftService {

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	private String fileName;

	
	@Override
	@Transactional
	public String getReceiptRegisterDetails(Date p_date, Long locId,String shift,Long userId) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		Map oParms = new HashMap();
		/*if ((shift.compareTo("s1") == 0) && (report_type.compareTo("water") == 0) ) {
			fileName = MainetConstants.ReceiptRegisterV1Shift1JasperFiles.RECEIPT_REGISTER.getColDescription();
		} else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("water") == 0)) {
			fileName = MainetConstants.ReceiptRegisterV1Shift2JasperFiles.RECEIPT_REGISTER.getColDescription();
		}else if((shift.compareTo("sall") == 0) && (report_type.compareTo("water") == 0))
		{
			fileName = MainetConstants.ReceiptRegisterV1ShiftAllJasperFiles.RECEIPT_REGISTER.getColDescription();
		}
		if ((shift.compareTo("s1") == 0) && (report_type.compareTo("plum") == 0) ) {
			fileName = MainetConstants.ReceiptRegisterV1Shift1PlumberJasperFiles.PLUMBER_REGISTER.getColDescription();
			oParms.put("p_ward", locId.toString());
		} else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("plum") == 0)) {
			fileName = MainetConstants.ReceiptRegisterV1Shift2PlumberJasperFiles.PLUMBER_REGISTER.getColDescription();
			oParms.put("p_ward", locId.toString());
		}else if((shift.compareTo("sall") == 0) && (report_type.compareTo("plum") == 0))
		{
			fileName = MainetConstants.ReceiptRegisterV1ShiftAllPlumberJasperFiles.PLUMBER_REGISTER.getColDescription();
			oParms.put("p_ward", locId.toString());
		}
		
		  if ((shift.compareTo("s1") == 0) && (report_type.compareTo("supl") == 0) ) {
			  fileName = MainetConstants.ReceiptRegisterV1Shift1SuplJasperFiles.SUPPLEMENTARY_REGISTER.getColDescription(); } 
		  else if ((shift.compareTo("s2") == 0) &&(report_type.compareTo("supl") == 0)) 
		  { fileName =MainetConstants.ReceiptRegisterV1Shift2SuplJasperFiles.SUPPLEMENTARY_REGISTER.getColDescription(); }
		  else if((shift.compareTo("sall") == 0) && (report_type.compareTo("supl") == 0)) 
		  { fileName =MainetConstants.ReceiptRegisterV1ShiftAllSuplJasperFiles.SUPPLEMENTARY_REGISTER.getColDescription(); } 
		 */ 
		  if (shift.compareTo("s1") ==0 ) {
		 fileName =MainetConstants.ReceiptRegisterV1Shift1SummaryJasperFiles.SUMMARY_REGISTER.getColDescription();
		 oParms.put("p_ward", locId.toString());
		 }
		  else if (shift.compareTo("s2") == 0) 
 
		  { fileName =MainetConstants.ReceiptRegisterV1Shift2SummaryJasperFiles.SUMMARY_REGISTER.getColDescription();
		  oParms.put("p_ward", locId.toString());
		  }
		  else if(shift.compareTo("sall") == 0) 
		  { fileName =MainetConstants.ReceiptRegisterV1ShiftAllSummaryJasperFiles.SUMMARY_REGISTER.getColDescription(); 
		  oParms.put("p_ward", locId.toString());
		  }
		  /*
		  else
			  if ((shift.compareTo("s1") ==0) && (report_type.compareTo("app") == 0) ) {
			 fileName =MainetConstants.ReceiptRegisterV1Shift1ApplicationJasperFiles.APPLICATION_REGISTER.getColDescription();
			 oParms.put("p_ward", locId.toString());}
			  else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("app") == 0)) 
			  { fileName =MainetConstants.ReceiptRegisterV1Shift2ApplicationJasperFiles.APPLICATION_REGISTER.getColDescription();
			  oParms.put("p_ward", locId.toString());}
			  else if((shift.compareTo("sall") == 0) && (report_type.compareTo("app") == 0)) 
			  { fileName =MainetConstants.ReceiptRegisterV1ShiftAllApplicationJasperFiles.APPLICATION_REGISTER.getColDescription(); 
			  oParms.put("p_ward", locId.toString());
			  }
			  */
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String p_date1 = formatter.format(p_date);
		oParms.put("p_ward", locId.toString());
		oParms.put("p_date", p_date1);
		oParms.put("sReportSourcePath", jrxmlFileLocation);
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("user_id",userId.toString());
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

}