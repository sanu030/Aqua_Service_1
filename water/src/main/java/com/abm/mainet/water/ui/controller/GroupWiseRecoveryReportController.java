package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbFinancialyearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dto.ReportDto;
import com.abm.mainet.water.service.IGroupWiseRecovery;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.GroupWiseRecoveryModel;

@Primary @Controller
@RequestMapping(value = { "/GroupWiseRecoveryReport.html", "/OutstandingReport.html" })
public class GroupWiseRecoveryReportController extends AbstractFormController<GroupWiseRecoveryModel> {
    @Autowired
    private ILocationMasService locationService;

    @Autowired
    private IGroupWiseRecovery recoveryReportService;

    @Autowired
    private TbFinancialyearService financialyearService; 
    
    @Autowired
    private TbMrdataService tbMrdataService;
    
    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private ILocationMasService iLocationMasService;
    
    
    
  

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		//final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId);
        final List<TbLocationMas> locationList = iLocationMasService.getlocationlistByDeptIdForApplication(deptId, orgId);
        if (locationList != null && !locationList.isEmpty()) {
            locationList.forEach(loc -> {
                LookUp locDto = new LookUp();
                locDto.setLookUpId(loc.getLocId());
                locDto.setDescLangFirst(loc.getLocNameEng());
                locDto.setDescLangSecond(loc.getLocNameReg());
                locDto.setLookUpCode(loc.getLocId().toString());
                this.getModel().getLocationList().add(locDto);
            });
        }
		
		 List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		 this.getModel().setFinancialYear(financialYear);;
		 
		 
		 
		 
		 
		 
		 
		 
       // this.getModel().setFinacialMap(financialyearService.getAllFinincialYear());
        return defaultResult();
    }

    @RequestMapping(params = "getGroupWiseRecoveryReport",method = { RequestMethod.POST,RequestMethod.GET })
    public @ResponseBody String getGroupWiseRecoveryReport(@RequestParam("fromDate") Date fromDate, @RequestParam("toDate") Date toDate,
            @RequestParam("locId") Long locId, @RequestParam("reportType") String reportType, final HttpServletRequest httpServletRequest) {
        
    	sessionCleanup(httpServletRequest);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(fromDate);
		  String todate = formatter.format(toDate);
		  
		  if((reportType.compareTo("GCTW")==0)  && (locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43))
			{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Group_Category_Zone_Wise_Recovery_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString() ;
			}
		  else if((reportType.compareTo("GCTW")==0))
			{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Group_Category_Wise_Recovery_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString() ;
			}
			else if((reportType.compareTo("GCDW")==0) && (locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Group_Code_Zone_Wise_Recovery_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString() ;
		    }
			else  if((reportType.compareTo("GCDW")==0) )
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Group_Code_Wise_Recovery_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString() ;
		    }
			else if((reportType.compareTo("RCWR")==0)  && (locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Rate_Charge_Zone_Wise_Recovery_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString() ;
		    }
			else if((reportType.compareTo("RCWR")==0))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Rate_Charge_Wise_Recovery_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString() ;
		    }
			else if((reportType.compareTo("SWC")==0))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Section_Wise_Collection.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString() ;
		    }
	        
		  
		  
		return null ;
		
		
			
    	
    	
    	/*String path = null;
        ReportDto reportDto = this.getModel().getReportDto();
        reportDto.setFromDate(fromDate);
        reportDto.setToDate(toDate);
        reportDto.setLocId(locId);
        reportDto.setReportType(reportType);
        reportDto.setFaYearid(faYearId);
        path = recoveryReportService.getGroupCategoryWiseReport(reportDto);

        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());*/
    }
    
    @RequestMapping(method = RequestMethod.GET, params = "getWardWiseOutStandingReport")
    public ModelAndView getWardWiseOutStandingReport(@RequestParam("reportType") String reportType, @RequestParam("faYearId") Long faYearId,  @RequestParam("month") Long month, final HttpServletRequest httpServletRequest) {
        
        String path = null;
        ReportDto reportDto = this.getModel().getReportDto();    
        reportDto.setReportType(reportType);
        reportDto.setFaYearid(faYearId);
        reportDto.setMonth(month);
        path = recoveryReportService.getWardWiseOutStandingReport(reportDto);
        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
    }

}
