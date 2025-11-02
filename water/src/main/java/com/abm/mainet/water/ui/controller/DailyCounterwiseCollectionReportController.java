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
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.ChequeRemittanceReportService;
import com.abm.mainet.water.service.DailyCounterwiseService;
import com.abm.mainet.water.ui.model.ChequeRemittanceReportModel;
import com.abm.mainet.water.ui.model.DailyCounterwiseCollectionReportModel;

@Primary @Controller
@RequestMapping("/DailyCounterwiseCollection.html")
public class DailyCounterwiseCollectionReportController extends AbstractFormController<DailyCounterwiseCollectionReportModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DailyCounterwiseService dailyCounterwiseService;
	
	@Autowired
	private IEmployeeService employeeService;
	
	@Autowired
	private DepartmentService departmentService;
	
	private static final String COUNTER_LIST = "counterList";
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		DailyCounterwiseCollectionReportModel model = this.getModel();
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
	
	@RequestMapping(method = { RequestMethod.POST,RequestMethod.GET }, params = "getDailyCounterwiseCollectionReport")
	public @ResponseBody String getChequeRemmitanceReport(final HttpServletRequest httpServletRequest,
			@RequestParam("trandate") Date trandate, @RequestParam("locId") Long locId,@RequestParam("reportType") String reportType,@RequestParam("counter") Long counter) {

		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String tranDate = formatter.format(trandate);
		  if ((reportType.compareTo("s1")==0)) {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Daily_Counterwise_Collection_Shift1_Report.rptdesign&locId="+locId+"&empId="+empId+"&tranDate="+tranDate+"&counter="+counter; 
			} else if((reportType.compareTo("s2")==0)) {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Daily_Counterwise_Collection_Shift2_Report.rptdesign&locId="+locId+"&empId="+empId+"&tranDate="+tranDate+"&counter="+counter; 
			}
			else  if((reportType.compareTo("sall")==0)){
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Daily_Counterwise_Collection_ShiftAll_Report.rptdesign&locId="+locId+"&empId="+empId+"&tranDate="+tranDate+"&counter="+counter; 
			}
		  
		  return null;
	}
	
	@RequestMapping(params = "counterList", method = { RequestMethod.POST })
	public @ResponseBody List<LookUp> getAssignCounterData(final HttpServletRequest request, final Model model,
			@RequestParam("locationId") final Long locId) {
		List<LookUp> counterList = null;
		try {
			counterList = employeeService.getCounterListByLocId(locId);
			model.addAttribute(COUNTER_LIST, counterList);
		} catch (final Exception e) {
			e.printStackTrace();
		}
		return counterList;
	}
	

}
