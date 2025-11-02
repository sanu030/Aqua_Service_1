package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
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
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.FrequencyWiseDemandMonthlyModel;

@Primary @Controller
@RequestMapping("/FrequncywiseDemandMonthly.html")
public class FrequncywiseDemandMonthlyController extends AbstractFormController<FrequencyWiseDemandMonthlyModel>
{
	@Autowired
	private DepartmentService  departmentService;
	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private TbMrdataService tbMrdataService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		FrequencyWiseDemandMonthlyModel model = this.getModel();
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
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		
		return index();
	}
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetFrequncywiseDemandMonthly")
	public @ResponseBody String getLocWiseOutstandingReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId ,@RequestParam("fyId") Long fyId,@RequestParam("years") String years,@RequestParam("reportType") String reportType,@RequestParam("month") Long month,@RequestParam("fromDate") Date fromDate,@RequestParam("toDate") Date toDate) 
	{
		 sessionCleanup(httpServletRequest);
		 String monthno;
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		 final String empId = UserSession.getCurrent().getEmployee().getEmpId().toString(); 
		 String fromdate1 = formatter.format(fromDate);
		 String todate1 = formatter.format(toDate);
		 String locId1=locId.toString();
		 String fyId1=fyId.toString();
		 int month1=month.intValue();
		 String financeYear=years;
		 
		 
		 if(month<10)
		 {
			  monthno="0"+month;
		 }
		 else
		 {
			 monthno=month.toString();
		 }
		 
		 if(reportType.compareTo("abc")==0)
         {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=FrequncyWiseReportABCMonthly.rptdesign&locId="+locId1+"&fyId="+fyId1+"&fromDate="+fromdate1+"&toDate="+todate1+"&empId="+empId+"&Month="+monthno;
         }
		 else if(reportType.compareTo("m")==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=FrequncyWiseReportMMonthly.rptdesign&locId="+locId1+"&fyId="+fyId1+"&fromDate="+fromdate1+"&toDate="+todate1+"&empId="+empId+"&Month="+monthno;
		 }
		 else
			 return null;

	}
	
	

}
