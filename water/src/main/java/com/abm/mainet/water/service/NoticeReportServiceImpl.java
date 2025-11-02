package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.domain.NoticesMaster;
import com.abm.mainet.water.dto.NoticesDTO;
import com.abm.mainet.water.repository.TbWtNoticesRepository;

@Primary @Service
public class NoticeReportServiceImpl implements NoticeReportService 
{
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;
	
	@Autowired
	private TbWtNoticesRepository tbWtNoticesRepository;
	
	private String fileName;

	@Override
	public String getNoticeReportDetails(String connectionNo , String reportType) {
		// TODO Auto-generated method stub
		
ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
Map oParms = new HashMap();
		
      if(reportType.compareTo("n")==0)
      {
      fileName = MainetConstants.NoticeReportJasperFiles.NOTICE_REPORT.getColDescription();
     
      }
      else if(reportType.compareTo("np")==0)
      {
      fileName = MainetConstants.NoticePermCutoffReportJasperFiles.NOTICE_PERM_CUTOFF_REPORT.getColDescription();
      }
      else if(reportType.compareTo("no")==0)
      {
      fileName = MainetConstants.NoticeOutstandingReportJasperFiles.NOTICE_OUTSTANDING_REPORT.getColDescription();
      }
      else if(reportType.compareTo("emr")==0)
      {
    	  fileName = MainetConstants.ElectronicMeterReadingReportJasperFiles.ELECTRONIC_METER_READING_REPORT.getColDescription();
    	  oParms.put("ccn_number", connectionNo);
      }
    	  
         		
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("Enter_Ccn", connectionNo);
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

	@Override
	public String getPriorBillRegisterReportDetails(String connectionNo, String reportType, Long userId) {
		// TODO Auto-generated method stub
		
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		
	     
	      fileName = MainetConstants.PriorBillRegisterReportJasperFiles.PRIOR_BILL_REGISTER_REPORT.getColDescription();
			Map oParms = new HashMap();
			oParms.put("empId", userId.toString());
			oParms.put("Enter_Ccn", connectionNo);
			return generateJasperReportPDF(outputStream, oParms, fileName);
		
		
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public List<NoticesDTO> getAllNoticesData(String ccnNo,String reportType) {
		List<NoticesDTO> dtoList = new ArrayList<>(0);
		if(reportType.equalsIgnoreCase("All")) {
			List<NoticesMaster> list = tbWtNoticesRepository.getAllNoticesByCcnNo(ccnNo); 
			list.forEach(entity -> {
				NoticesDTO dto = new NoticesDTO();
				BeanUtils.copyProperties(entity, dto);

				dtoList.add(dto);
			});
		}else {
		List<NoticesMaster> list = tbWtNoticesRepository.getNoticesByCcnNoAndReportType(ccnNo, reportType);
		list.forEach(entity -> {
			NoticesDTO dto = new NoticesDTO();
			BeanUtils.copyProperties(entity, dto);

			dtoList.add(dto);
		});
		}
		
		return dtoList;
	}

	@Override
	@Transactional(readOnly = true)
	public NoticesDTO getAllNoticesEdit(String noticeNo) {
		NoticesDTO dto = new NoticesDTO();
		List<NoticesMaster> list = tbWtNoticesRepository.getNoticesByNoticeNo(noticeNo);
		if (list != null && !list.isEmpty()) {
			NoticesMaster entity = list.get(0);
			BeanUtils.copyProperties(entity, dto);
		}
		return dto;
	}
	
}
