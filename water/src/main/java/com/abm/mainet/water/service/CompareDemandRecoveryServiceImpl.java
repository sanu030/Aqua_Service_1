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
@WebService(endpointInterface="com.abm.mainet.water.service.CompareDemandRecoveryService")
@Path("/CompareDemandRecoveryService")
@Api("/CompareDemandRecoveryService")
public class CompareDemandRecoveryServiceImpl implements CompareDemandRecoveryService{
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Override
	@Transactional
	public String getRecoveryDemandDetails(Date frmDate, Date toDate, String report_type, Date l_frmDate, Date l_todate) {
		// TODO Auto-generated method stub
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yy");
	
		Map oParms = new HashMap();
		String fileName =null;
		
		if((report_type.compareTo("CDRR")==0)) {
		 fileName = MainetConstants.DemandRecoveryJasperFiles.RECOVERY_DEMAND_REPORT.getColDescription();
		 oParms.put("from_date", formatter.format(frmDate));
		 oParms.put("to_date", formatter.format(toDate));
		}
		else if((report_type.compareTo("WWSC")==0)) {
			 fileName = MainetConstants.WardwiseWaterSupplyCountJasperFiles.WARD_WATER_SUPPLY_COUNT.getColDescription();
			}
		else {
		 fileName = MainetConstants.ComparativeDemandRecoveryJasperFiles.COMP_RECOVERY_DEMAND_REPORT.getColDescription();
		 oParms.put("l_from_date", formatter.format(l_frmDate));
		 oParms.put("l_to_date", formatter.format(l_todate));
		 oParms.put("from_date", formatter.format(frmDate));
		 oParms.put("to_date", formatter.format(toDate));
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
