package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.OutstandingReportModel;

@Controller @Primary
@RequestMapping("/Outstanding.html")
public class OutstandingReportController extends AbstractFormController<OutstandingReportModel>{
	
	@Autowired
	private DepartmentService  departmentService;
	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		OutstandingReportModel model = this.getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId);
		if (locationList != null && !locationList.isEmpty()) {
			model.setLocation(new ArrayList<>());
			locationList.forEach(loc -> {
				LookUp locDto = new LookUp();
				locDto.setLookUpId(loc.getLocId());
				locDto.setDescLangFirst(loc.getLocNameEng());
				locDto.setDescLangSecond(loc.getLocNameReg());
				locDto.setLookUpCode(loc.getLocId().toString());
				model.getLocation().add(locDto);
			});
		}
		
		return index();
	}
	
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetOutstandingReport")
	public @ResponseBody String GetOutstandingReport(final HttpServletRequest httpServletRequest,
			@RequestParam(value ="frmDate", required = false) Date frmDate, 
			@RequestParam(value ="toDate", required = false) Date toDate,
			@RequestParam("reportType") String reportType,
			@RequestParam("locId") Long locId) 
	{
		 sessionCleanup(httpServletRequest);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = "";		  
		  String todate = "";
		 
		  if(frmDate!=null)
		  fromdate = formatter.format(frmDate);
		  if(toDate!=null)
		  todate = formatter.format(toDate);
		 
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		 
		 if((reportType.compareTo("AWCO")==0) && locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardsCategoryWiseOutstanding.rptdesign&empId="+empId.toString(); 
		 }
	     else if((reportType.compareTo("AWCO")==0))
		 {
	    	 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardsCategoryWiseOutstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }
		 
		 
		 else if((reportType.compareTo("AWFD")==0) && locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AWFD")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }	 
		 
		 
		 else if((reportType.compareTo("AWFO")==0) && locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding_FO.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AWFO")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding_SingleWard_FO.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }
		 
		 
		 else if((reportType.compareTo("AWRO")==0) && locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=RateChargeWiseOutstanding.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AWRO")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=RateChargeWiseOutstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }	 
		 
		 
		 else if((reportType.compareTo("AGCO")==0)&& locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=GroupCategoryWiseOutstanding.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AGCO")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=GroupCategoryWiseOutstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }	 
		 
		 
		 else if((reportType.compareTo("ARCOD")==0)&& locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=RateCodeWiseOutstanding.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("ARCOD")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=RateCodeWiseOutstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }	
		 
		 
		 else if((reportType.compareTo("AWO")==0)&& locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=All_Wards_Outstanding.rptdesign&empId="+empId.toString();
		 }	
		 else if((reportType.compareTo("AWO")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=All_Wards_Outstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId;
		 }	
		 
		 
		 else if((reportType.compareTo("AWGCO")==0)&& locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWards_Group_Code_wise_Outstanding.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AWGCO")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWards_Group_Code_wise_Outstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }	 
		 
		 
		 else if((reportType.compareTo("AWSCO")==0)&& locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWards_Section_wise_Outstanding.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AWSCO")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWards_Section_wise_Outstanding_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }
		 
		 
		 else if((reportType.compareTo("GCCWO")==0)&& locId==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Group_Category_and_CDI_Wise_Outstanding_Report.rptdesign&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("GCCWO")==0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Group_Category_and_CDI_Wise_Outstanding_Report_SingleWard.rptdesign&empId="+empId.toString()+"&locId="+locId; 
		 }
		 
		 
		 else if((reportType.compareTo("AWO24")==0)&& locId==0)
         {
             return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding_FO_2024.rptdesign&empId="+empId.toString(); 
         }
         else if((reportType.compareTo("AWO24")==0))
         {
             return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding_SingleWard_F_2024.rptdesign&empId="+empId.toString()+"&locId="+locId; 
         }
		 
		 
         else if((reportType.compareTo("AWO25")==0)&& locId==0)
         {
              return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding_FO_2025.rptdesign&empId="+empId.toString(); 
         }
         else if((reportType.compareTo("AWO25")==0))
         {
              return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWardOutstanding_SingleWard_F_2025.rptdesign&empId="+empId.toString()+"&locId="+locId; 
         }
		  
		 return null;

	}

}
