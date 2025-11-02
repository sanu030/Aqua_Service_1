package com.abm.mainet.water.service;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;

import net.sf.jasperreports.engine.export.JRPdfExporter;


@Service
public class ManuallyBillPrintingServiceImpl  implements ManuallyBillPrintingService{
	
	private static final Logger LOGGER = Logger.getLogger(ManuallyBillPrintingServiceImpl.class);

	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@Resource
    private BillMasterService iBillMasterService;
	
	@Autowired
	private DepartmentService departmentService;
	
	 @Autowired
	 private HelpDeskService helpDeskService;

	 @Autowired
	 private ISMSAndEmailService smsEmailService;
	

	
	 @Autowired
	 private IReceivableDemandEntryService receivableDemandEntryService;
	
	@Override
	public boolean billPrinting(Date billApprovalDate) {
		
		LOGGER.info("Start OF Method");
		final String outputFilePath = Filepaths.getfilepath() + MainetConstants.Water.ORIG_BILL_OUTPUT_FILE_PATH;
		final String path = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME;
		Organisation org = new Organisation();
                org.setOrgid(1L);//Enhancement #137528
		String newBillFormatApplicableDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.NEW_BILL_FORMAT_START_DATE, org).getOtherField();
                //newBillFormatApplicableDate
                Date newBillFormatApplicableDate = Utility.stringToDate(newBillFormatApplicableDateStr);
                String fileName="";
                if(newBillFormatApplicableDate.compareTo(billApprovalDate)>0) {
                    fileName=MainetConstants.OriginalBillJasperFiles.ORIG_AQUA_BILL.getColDescription();
                }else {
                    fileName=MainetConstants.OriginalBillJasperFiles.NEW_AQUA_ORIG_BILL.getColDescription();
                }	
		
		
		boolean flag=false;
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy-MM-dd");
			LocalDate date =billApprovalDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate billDate = date;
			LocalDate localDate = LocalDate.now();
			String today = localDate.format(formatter);
			File outputFile = new File(outputFilePath+billDate);
			if(!outputFile.exists() && !outputFile.mkdirs()) {
				throw new FrameworkException("Could not create the original bill generation path at: " + outputFilePath+billApprovalDate);
			}
			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);
			final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, 1L);
			Map oParms = new HashMap();
			oParms.put("bill_dt", billDate.toString());
			oParms.put("sReportSourcePath", path+"/");
			oParms.put("imgPath", path+MainetConstants.Water.REPORT_IMAGES_REL_PATH);
			oParms.put("SUBREPORT_DIR", path+"/");
			StringBuffer outputFileName = new StringBuffer();
			JRPdfExporter exporter = new JRPdfExporter();
			LOGGER.info("Generating Bills for date: " + billApprovalDate + " at path " + outputFilePath+billApprovalDate);
			for(TbLocationMas locMas : locationList) {
				try {
					Long billCnt = iBillMasterService.checkBillGeneratedByDBJob(locMas.getLocId(),Date.from(billDate.atStartOfDay(ZoneId.systemDefault()).toInstant()));
					if(billCnt == 0) {
						LOGGER.info("Bill not generated for location id: " + locMas.getLocId() + "-" + locMas.getLocNameEng() + " date: " + billDate);
						continue;
					}
					oParms.put("locId", locMas.getLocId().toString());
					outputFileName.replace(0, outputFileName.length(), "");
					outputFileName.append(outputFilePath).append(billDate).append("/")
							.append(MainetConstants.Water.ORIG_BILL_OUTPUT_FILE_PREFIX)
							.append(Pattern.compile("[/\\\\]").matcher(locMas.getLocNameEng()).replaceAll("_")).append("_").append(billDate).append("_gen_")
							.append(today).append(".pdf");
					receivableDemandEntryService.generatePDF(outputFileName, oParms, fileName);
						 File file = new File(outputFileName.toString());  
				          PDDocument doc = PDDocument.load(file);
				          int noOfPages= doc.getNumberOfPages();
				          if(noOfPages>1) {
				        	  int lastBlankPage=noOfPages-1;
					          LOGGER.info("The total number of pages in the PDF document."+noOfPages);
					          doc.removePage(lastBlankPage);  
					          System.out.print(lastBlankPage); 
					          LOGGER.info("Remove the page from the document."+lastBlankPage);
					          doc.save(new File(outputFileName.toString())); 
					          flag=true;
				          }
				          doc.close();
					LOGGER.info("Bill generated for location id: " + locMas.getLocId() + "-" + locMas.getLocNameEng() + " date: " + billDate);
				} catch(Exception e) {
					LOGGER.error("Exception: Could not generate report for ward: " + locMas.getLocId().toString() + "-" +locMas.getLocNameEng(), e);
				}
			}
			//Code for eKYC whatsApp Chatbot
			Date bDate = Date.from(billDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
		            List<Object[]> billDataList = iBillMasterService.getGeneratedBillsOnDate(bDate);

		            if (billDataList != null && !billDataList.isEmpty()) {
		                SMSAndEmailDTO dto = null;
		                TbBillMas tbBillMas = null;
		                for (Object[] data : billDataList) {
		                    try {
		                        dto = new SMSAndEmailDTO();
		                        if (data[2] != null) {
		                            dto.setBillNo(data[2].toString());
		                        }
		                        if (data[79] != null) {
		                            dto.setMobnumber(data[79].toString());
		                        }
		                        if (data[48] != null) {
		                            dto.setFrmDt(data[48].toString());
		                        }
		                        if (data[47] != null) {
		                            dto.setToDt(data[47].toString());
		                        }
		                        if (data[6] != null) {
		                            DateFormat formater = new SimpleDateFormat(MainetConstants.DATE_FORMAT_UPLOAD);
		                            dto.setDate(formater.parse(data[6].toString()));
		                        }
		                        tbBillMas = new TbBillMas();
		                        tbBillMas.setBmIdno(Long.valueOf(dto.getBillNo()));
		                        tbBillMas.setBmBilldt(dto.getDate());
		                        tbBillMas.setOrgid(1L);
		                        String contextPath = helpDeskService.getDuplicateBillDetails(tbBillMas);
		                        dto.setContextPath(contextPath);
		                        dto.setType(MainetConstants.Water.WATER_BILL_TEMPLATE);
		                        smsEmailService.sendWhatsAppSMS(dto);
		                    } catch (Exception e) {
		                        LOGGER.error("Error occured while sending whatsApp water bill template...", e);
		                    }
		                }
		            }
		} catch (Exception e) {
			LOGGER.error("Error in generate Report...", e);
			throw new FrameworkException("Error in generate Report...", e);
		} finally {
			LOGGER.info("END OF Method");
		}
		
		return flag;
	}
}
		
		
		
		
		
		
	

