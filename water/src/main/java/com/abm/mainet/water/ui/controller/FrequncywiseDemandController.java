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
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.FrequencyWiseDemandModel;

@Controller @Primary
@RequestMapping("/FrequncywiseDemand.html")
public class FrequncywiseDemandController extends AbstractController<FrequencyWiseDemandModel> 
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
		FrequencyWiseDemandModel model = this.getModel();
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
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetFrequncywiseDemandReport")
	public @ResponseBody String getLocWiseOutstandingReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId ,@RequestParam("fyId") Long fyId,@RequestParam("years") String years,@RequestParam("reportType") String reportType,@RequestParam("fromDate") Date fromDate,@RequestParam("toDate") Date toDate) 
	{
		 sessionCleanup(httpServletRequest);
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		 final String empId = UserSession.getCurrent().getEmployee().getEmpId().toString(); 
		 String fromdate1 = formatter.format(fromDate);
		 String todate1 = formatter.format(toDate);
		 String locId1=locId.toString();
		 String fyId1=fyId.toString();
		 String financeYear=years;
		 
		 
		 
		 if(reportType.compareTo("abc")==0)
         {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=FrequncyWiseReportABC.rptdesign&locId="+locId1+"&fyId="+fyId1+"&fromDate="+fromdate1+"&toDate="+todate1+"&empId="+empId;
         }
		 else if(reportType.compareTo("m")==0)
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=FrequncyWiseReportM.rptdesign&locId="+locId1+"&fyId="+fyId1+"&fromDate="+fromdate1+"&toDate="+todate1+"&empId="+empId;
		 }
		 else
			 return null;

	}
	
	

}
