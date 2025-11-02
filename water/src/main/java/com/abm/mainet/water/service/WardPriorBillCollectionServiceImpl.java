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
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;

@Primary @Service
public class WardPriorBillCollectionServiceImpl implements WardPriorBillCollectionService {
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;
	
	String fileName;

	@Override
	public String getwardPriorBillCollectionDetails(Date frmDate, Date toDate, Long locId) {
		// TODO Auto-generated method stub
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		if(locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43 )
		{
		 fileName = MainetConstants.WardPriorBillCollectionJasperFiles.WARD_PRIOR_BILL_ZONE_COLLECTION_REPORT.getColDescription();
		}
		else
		{
		fileName = MainetConstants.WardPriorBillCollectionJasperFiles.WARD_PRIOR_BILL_COLLECTION_REPORT.getColDescription();	
		}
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

}
