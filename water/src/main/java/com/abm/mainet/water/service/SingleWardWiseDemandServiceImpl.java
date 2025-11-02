package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Path;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Primary;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.SingleWardWiseDemandService")
@Api(value = "/SingleWardWiseDemandService")
@Path("/SingleWardWiseDemandService")
public class SingleWardWiseDemandServiceImpl implements SingleWardWiseDemandService {

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	@Transactional
	public String getWardWiseDemandDetails(Date frmDate, Date toDate, Long locId) {
		
		String fileName="";
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
		if(locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43 )
		{
		fileName = MainetConstants.SingleWardWiseDemandJasperFiles.ZONE_DEMAND_REPORT.getColDescription();
		}
		else
		if(locId!=0)
		{
		 fileName = MainetConstants.SingleWardWiseDemandJasperFiles.DEMAND_REPORT.getColDescription();
		}
		else
		{
		fileName = MainetConstants.SingleWardWiseDemandJasperFiles.ALL_DEMAND_REPORT.getColDescription();
		}
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
		Map oParms = new HashMap();
		oParms.put("From_Date", fromDate);
		oParms.put("To_Date", toDate1);
		oParms.put("loc_id", locId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	@Override
	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName) {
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
