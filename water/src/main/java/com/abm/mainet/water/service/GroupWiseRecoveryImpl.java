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
import com.abm.mainet.water.dto.ReportDto;

@Primary @Service
public class GroupWiseRecoveryImpl implements IGroupWiseRecovery {

    @Autowired
    private HelpDeskRepository helpDeskRepository;

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public String getGroupCategoryWiseReport(ReportDto reportDto) {
        Map oParms = new HashMap();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME + MainetConstants.WINDOWS_SLASH;
        String fileName = null;
        oParms.put("From_Date", Utility.dateToString(reportDto.getFromDate(), "dd-MM-yy"));
        oParms.put("To_Date", Utility.dateToString(reportDto.getToDate(), "dd-MM-yy"));
        oParms.put("loc_id", reportDto.getLocId().toString());
        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
        oParms.put("sReportSourcePath", jrxmlFileLocation);
        if ((MainetConstants.Water.GROUP_CATEGORY_WISE_RECOVERY.compareTo(reportDto.getReportType()) == 0) && (reportDto.getLocId()==37 || reportDto.getLocId()==38 || reportDto.getLocId()==39 || reportDto.getLocId()==40 || reportDto.getLocId()==41 || reportDto.getLocId()==42 || reportDto.getLocId()==43)) {
            fileName = MainetConstants.RecoveryReportJasperFiles.GROUP_CATEGORY_ZONE_WISE_RECOVERY.getColDescription();
        } else
        if (MainetConstants.Water.GROUP_CATEGORY_WISE_RECOVERY.compareTo(reportDto.getReportType()) == 0) {
            fileName = MainetConstants.RecoveryReportJasperFiles.GROUP_CATEGORY_WISE_RECOVERY.getColDescription();
        }
        else if ((MainetConstants.Water.GROUP_CODE_WISE_RECOVERY.compareTo(reportDto.getReportType()) == 0) && (reportDto.getLocId()==37 || reportDto.getLocId()==38 || reportDto.getLocId()==39 || reportDto.getLocId()==40 || reportDto.getLocId()==41 || reportDto.getLocId()==42 || reportDto.getLocId()==43)) {
            fileName = MainetConstants.RecoveryReportJasperFiles.GROUP_CODE_ZONE_WISE_RECOVERY.getColDescription();
        }else
        	if (MainetConstants.Water.GROUP_CODE_WISE_RECOVERY.compareTo(reportDto.getReportType()) == 0)
        {
        	fileName = MainetConstants.RecoveryReportJasperFiles.GROUP_CODE_WISE_RECOVERY.getColDescription();
        }
        else if ((MainetConstants.Water.RATE_CHARGE_WISE_RECOVERY.compareTo(reportDto.getReportType()) == 0) && (reportDto.getLocId()==37 || reportDto.getLocId()==38 || reportDto.getLocId()==39 || reportDto.getLocId()==40 || reportDto.getLocId()==41 || reportDto.getLocId()==42 || reportDto.getLocId()==43)) {
            fileName = MainetConstants.RecoveryReportJasperFiles.RATE_CHARGE_ZONE_WISE_RECOVERY.getColDescription();
        } 
        else  if(MainetConstants.Water.RATE_CHARGE_WISE_RECOVERY.compareTo(reportDto.getReportType()) == 0)
        {
        		fileName = MainetConstants.RecoveryReportJasperFiles.RATE_CHARGE_WISE_RECOVERY.getColDescription();
        }
        else if (MainetConstants.Water.PREVIOUS_CURRENT_COLLECTION.compareTo(reportDto.getReportType()) == 0 && (reportDto.getLocId()==37 || reportDto.getLocId()==38 || reportDto.getLocId()==39 || reportDto.getLocId()==40 || reportDto.getLocId()==41 || reportDto.getLocId()==42 || reportDto.getLocId()==43)) {
            fileName = MainetConstants.RecoveryReportJasperFiles.PREVIOUS_CURRENT_COLLECTION_SINGLE_ZONE.getColDescription();
            oParms.put("Fy_id", reportDto.getFaYearid());
            oParms.put("From_Date", Utility.dateToString(reportDto.getFromDate(), "yyyy-MM-dd"));
            oParms.put("To_Date", Utility.dateToString(reportDto.getToDate(), "yyyy-MM-dd"));
            oParms.put("loc_id", reportDto.getLocId());
            oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
            oParms.put("sReportSourcePath", jrxmlFileLocation);
        }
        
        else if (MainetConstants.Water.PREVIOUS_CURRENT_COLLECTION.compareTo(reportDto.getReportType()) == 0 && reportDto.getLocId()==0) {
            fileName = MainetConstants.RecoveryReportJasperFiles.PREVIOUS_CURRENT_COLLECTION.getColDescription();
            oParms.put("Fy_id", reportDto.getFaYearid());
            oParms.put("From_Date", Utility.dateToString(reportDto.getFromDate(), "yyyy-MM-dd"));
            oParms.put("To_Date", Utility.dateToString(reportDto.getToDate(), "yyyy-MM-dd"));
            oParms.put("loc_id", reportDto.getLocId());
            oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
            oParms.put("sReportSourcePath", jrxmlFileLocation);
        }
        
        else if (MainetConstants.Water.PREVIOUS_CURRENT_COLLECTION.compareTo(reportDto.getReportType()) == 0 && reportDto.getLocId()!=0) {
            fileName = MainetConstants.RecoveryReportJasperFiles.PREVIOUS_CURRENT_COLLECTION_SINGLE_WARD.getColDescription();
            oParms.put("Fy_id", reportDto.getFaYearid());
            oParms.put("From_Date", Utility.dateToString(reportDto.getFromDate(), "yyyy-MM-dd"));
            oParms.put("To_Date", Utility.dateToString(reportDto.getToDate(), "yyyy-MM-dd"));
            oParms.put("loc_id", reportDto.getLocId());
            oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
            oParms.put("sReportSourcePath", jrxmlFileLocation);
        }

        
        return generateJasperReportPDF(reportDto, outputStream, oParms, fileName);
    }

    @SuppressWarnings("rawtypes")
    
    @Transactional
    public String generateJasperReportPDF(ReportDto reportDto, ByteArrayOutputStream outputStream, Map oParms, String fileName) {
        String filePath = "";
        String fileNames = "";
        FileOutputStream fos = null;
        File someFile = null;
        String pdfNameGenarated = null;
        byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
        try {
            if (bytes.length > 1) {
                String genFilName = fileName.substring(0, fileName.length() - 6);
                genFilName = genFilName.replace(MainetConstants.WHITE_SPACE, MainetConstants.operator.UNDER_SCORE);
                fileNames = genFilName + MainetConstants.operator.UNDER_SCORE + Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;
                filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR + fileNames;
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
        filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, MainetConstants.operator.FORWARD_SLACE);
        return filePath;
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public String getWardWiseOutStandingReport(ReportDto reportDto) {
        Map oParms = new HashMap();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME + MainetConstants.WINDOWS_SLASH;
        String fileName = null;
        if (MainetConstants.Water.ALL_WARDS_CDI_WISE_MONTHLY.compareTo(reportDto.getReportType()) == 0) {
            fileName = MainetConstants.OutStandingReportJasperFiles.ALL_WARDS_CDI_WISE_MONTHLY.getColDescription();
            oParms.put("fy_id", reportDto.getFaYearid());
            oParms.put("Month", String.format("%02d",reportDto.getMonth()));
        } else if (MainetConstants.Water.ALL_WARDS_GROUP_CODE_WISE_MONTHLY_OUTSTANDING.compareTo(reportDto.getReportType()) == 0) {
            fileName = MainetConstants.OutStandingReportJasperFiles.ALL_WARDS_GROUP_CODE_WISE_MONTHLY_OUTSTANDING.getColDescription();
            oParms.put("fy_id", reportDto.getFaYearid());
        } else if (MainetConstants.Water.ALL_WARDS_SECTION_WISE_MONTHLY_OUTSTANDING.compareTo(reportDto.getReportType()) == 0) {
            fileName = MainetConstants.OutStandingReportJasperFiles.ALL_WARDS_SECTION_WISE_MONTHLY_OUTSTANDING.getColDescription();
            oParms.put("fy_id", reportDto.getFaYearid());
            oParms.put("Month", String.format("%02d",reportDto.getMonth()));
        } else if (MainetConstants.Water.WARD_WISE_OUTSTANDING.compareTo(reportDto.getReportType()) == 0) {
            fileName = MainetConstants.OutStandingReportJasperFiles.WARD_WISE_OUTSTANDING.getColDescription();
        }
        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
        oParms.put("sReportSourcePath", jrxmlFileLocation);
        return generateJasperReportPDF(reportDto, outputStream, oParms, fileName);
    }

}
