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
@WebService(endpointInterface = "com.abm.mainet.water.service.CDIwiseDemandNewlyCreatedService")
@Api(value = "/CDIwiseDemandNewlyCreatedService")
@Path("/CDIwiseDemandNewlyCreatedService")
public class CDIwiseDemandNewlyCreatedServiceImpl implements CDIwiseDemandNewlyCreatedService {

	String fileName;

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	@Transactional
	public String getCDIwiseDemandDetails(Date frmDate, Date toDate, String report_type,Long locId ,Long fyId) {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		if ((report_type.compareTo("AWCD")==0) && (locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43 )) 
		{
			fileName = MainetConstants.AllWardcategoryWiseDemandJasperFiles.CATEGORY_ZONE_WISE_DEMAND_REPORT.getColDescription();
		}
		else if ((report_type.compareTo("AWRD")==0) && (locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43 ))
		{
			fileName = MainetConstants.AllWardRateChargesWiseDemandJasperFiles.RATE_CHARGE_ZONE_WISE_DEMAND_REPORT.getColDescription();
		}
		else if((report_type.compareTo("AWCD")==0))
		{
			fileName = MainetConstants.AllWardcategoryWiseDemandJasperFiles.CATEGORY_WISE_DEMAND_REPORT.getColDescription();
		}
		else if((report_type.compareTo("AWRD")==0))
		{
			fileName = MainetConstants.AllWardRateChargesWiseDemandJasperFiles.RATE_CHARGE_WISE_DEMAND_REPORT.getColDescription();
	    }
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yy");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("From_Date", fromDate);
		oParms.put("To_Date", toDate1);
		oParms.put("locId", locId.toString());
		oParms.put("fy_Id", fyId.toString());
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
