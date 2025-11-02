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
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.CollectionHomisMonthlyModel;


@Primary @Controller
@RequestMapping("/CollectionHomisMonthly.html")
public class CollectionHomisMonthlyController extends AbstractFormController<CollectionHomisMonthlyModel> 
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
		CollectionHomisMonthlyModel model = this.getModel();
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
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetCollectionHomisMonthlyReport")
	public @ResponseBody String getCollectionHomisYearlyReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId ,@RequestParam("fyId") Long fyId,@RequestParam("years") String years,@RequestParam("month") Long month) 
	{
		 sessionCleanup(httpServletRequest);
		 String monthno;
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		 final String empId = UserSession.getCurrent().getEmployee().getEmpId().toString(); 
		 String locId1=locId.toString();
		 String fyId1=fyId.toString();
		 String financeYear=years;
		 int month1=month.intValue();
		 Date[] fromAndToDate=Utility.getFromAndToDate(financeYear,month1);
		 String fromdate=formatter.format(fromAndToDate[0]);
		 String todate=formatter.format(fromAndToDate[1]);
		 
		 if(month<10)
		 {
			  monthno="0"+month;
		 }
		 else
		 {
			 monthno=month.toString();
		 }
		 
		 
		
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=DatewiseCollectionMonthly.rptdesign&locId="+locId1+"&fyId="+fyId1+"&fromDate="+fromdate+"&toDate="+todate+"&empId="+empId+"&Month="+monthno;
		

	}
	
	
	

}
