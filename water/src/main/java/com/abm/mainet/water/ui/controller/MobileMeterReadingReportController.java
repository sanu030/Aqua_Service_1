package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.ChequeDishonouredModel;

@Primary @Controller
@RequestMapping("/MobileMeterReadingReport.html")
public class MobileMeterReadingReportController extends AbstractFormController<ChequeDishonouredModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;

	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private TbMrdataService tbMrdataService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ChequeDishonouredModel model = this.getModel();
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

	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "getMobileMeterReadingReport")
	public @ResponseBody String getDishonouredChequeReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate,@RequestParam("locId") Long locId )
	{
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String frmDate1 = formatter.format(frmDate);
		  String toDate1=formatter.format(toDate);
		  final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		  
		  
			 if(locId==0)
			 {
				 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=All_Ward_Mobile_Meter_Reading_Report.rptdesign&fromDate="+frmDate1+"&toDate="+toDate1+"&EmpId="+empId.toString(); 

			 }
		     else 
			 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Single_Ward_Mobile_Meter_Reading_Report.rptdesign&fromDate="+frmDate1+"&toDate="+toDate1+"&EmpId="+empId.toString()+"&locId="+locId; 
			 }
		  
		  
		    
		  
		 /* return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Mobile_Meter_Reading_Report.rptdesign&fromDate="+frmDate1+"&toDate="+toDate1+"&EmpId="+empId.toString() ; */

	}
	
	

}
