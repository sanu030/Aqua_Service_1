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

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;

@Primary @Service
public class PriorCollectionReportServiceImpl implements PriorCollectionReportService{
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	public String getPriorCollection(Long locId, Long secId, Date fromDate, Date toDate, Long empId) {
		// TODO Auto-generated method stub
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		String fileName=MainetConstants.priorCollectionJasperFiles.PRIOR_COLLECTON_REPORT.getColDescription();
		
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate1 = formatter.format(fromDate);
		String toDate1 = formatter.format(toDate);
		
		Map oParms = new HashMap();
		oParms.put("ward", locId.toString());
		oParms.put("section_id", secId.toString());
		oParms.put("from_date", fromDate1);
		oParms.put("to_date", toDate1);
		oParms.put("user_id", empId.toString());
		return generateJasperReportPDF(outputStream, oParms, fileName);
		
		
	}

	@Override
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
