package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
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
public class AllDefaultersReportServiceImpl implements AllDefaultersReportService {
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	@Transactional
	public String getAllDefaultersDetails(Long locId,int noOfDefaulter,String groupCategory,String ConnCategory,String reportType) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		final String fileName;
		
		if ((reportType.compareTo("OutstandingBillNo")==0)) {
			fileName =MainetConstants.AllDefaultersReportOutstandingBillNoJasperFiles.ALL_DEFAULTER_REPORT.getColDescription();
		} else {
			fileName = MainetConstants.AllDefaultersReportOutstandingAmountJasperFiles.ALL_DEFAULTER_REPORT.getColDescription();
		}
		
		Map oParms = new HashMap();
		oParms.put("Loc_id", locId.toString());
		oParms.put("GroupCategory",groupCategory);
		oParms.put("category",ConnCategory);
		oParms.put("n",noOfDefaulter);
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
		} finally {
			System.out.println("inside finally block");
/*			if (fos != null) {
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
