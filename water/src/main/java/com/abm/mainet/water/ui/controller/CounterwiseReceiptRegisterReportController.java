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

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.CounterwiseReceiptRegisterReportModel;





@Primary @Controller
@RequestMapping("/CounterwiseReceiptRegister.html")
public class CounterwiseReceiptRegisterReportController extends AbstractFormController<CounterwiseReceiptRegisterReportModel> 
{
	
	@Autowired
	private IEmployeeService employeeService;

	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		CounterwiseReceiptRegisterReportModel model = this.getModel();
		final Long locId= UserSession.getCurrent().getLoggedLocId();
		List<LookUp> counterList = employeeService.getCounterListByLocId(locId);
		model.setCounterList(counterList);
		return index();
	}
	
	 @RequestMapping(params = "GetCounterwiseReceiptRegisterReport", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewCollectionReportSheet(@RequestParam("p_date") Date p_date,
			  @RequestParam("report_type") String report_type, @RequestParam("shift") String shift,@RequestParam("counter") Long counter,
			  final HttpServletRequest request) { 
		  sessionCleanup(request);
		  
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String p_date1 = formatter.format(p_date);
		  final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		   
		   if ((shift.compareTo("s1") == 0) && (report_type.compareTo("sum") == 0) ) {
			   return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Summary_Receipt_Register_Shift1.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			} else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("sum") == 0)) {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Summary_Receipt_Register_Shift2.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			}else if((shift.compareTo("sall") == 0) && (report_type.compareTo("sum") == 0))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Summary_Receipt_Register.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			}
			else if ((shift.compareTo("s1") == 0) && (report_type.compareTo("supl") == 0) ) {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_IDN_Receipt_Register_Shift1.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			} else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("supl") == 0)) {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_IDN_Receipt_Register_Shift2.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			}else if((shift.compareTo("sall") == 0) && (report_type.compareTo("supl") == 0))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_IDN_Receipt_Register.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			}
			else if ((shift.compareTo("s1") == 0) && (report_type.compareTo("plum") == 0) ) {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Plumber_Register_Shift1.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			} else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("plum") == 0)) {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Plumber_Register_Shift2.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			}else if((shift.compareTo("sall") == 0) && (report_type.compareTo("plum") == 0))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Plumber_Register.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
			}
			else if ((shift.compareTo("s1") == 0) && (report_type.compareTo("water") == 0) ) {
				   return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Water_Receipt_Register_Shift1.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
				} else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("water") == 0)) {
					return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_water_Receipt_Register_Shift2.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
				}else if((shift.compareTo("sall") == 0) && (report_type.compareTo("water") == 0))
				{
					return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Counterw_Water_Receipt_Register.rptdesign&Receipt_Date="+p_date1+"&Counter="+counter+"&EmpId="+empId ; 
				}
			else
			{
				return null;
			}
			
	 
	  
		  
	  
   } 
	
	
	
	
	
	
	
 
}
