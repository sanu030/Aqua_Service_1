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
public class RenewalPlumberCollectionReportServiceImpl implements RenewalPlumberCollectionReportService{

	
	@Autowired
	private HelpDeskRepository helpDeskRepository;
	
	@Override
	public String getPlumberReportDetails(Date frmDate, Date toDate,String plumLicNo) {
		// TODO Auto-generated method stub
		
	
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = MainetConstants.NewPlumberCollectionReportJasperFiles.RENEWAL_PLUMBER_COLLECTION_REPORT.getColDescription();
		if(frmDate!=null && toDate !=null) {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		
		Map oParms = new HashMap();
		oParms.put("From_Date", fromDate);
		oParms.put("To_Date", toDate1);
		return generateJasperReportPDF(outputStream, oParms, fileName);
		}else{
		Map oParms = new HashMap();
		oParms.put("Plum_lic_no", plumLicNo);
		return generateJasperReportPDF(outputStream, oParms, fileName);
		}
		
		
	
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
				fos = new FileOutputStream(someFile);
				fos.write(bytes);
				fos.flush();
				fos.close();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
		return filePath;
	}

}
