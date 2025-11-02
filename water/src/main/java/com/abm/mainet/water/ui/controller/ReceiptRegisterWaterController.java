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
import com.abm.mainet.common.master.service.DesignationService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.ReceiptRegisterV1ShiftService;
import com.abm.mainet.water.ui.model.ReceiptRegisterV1Shift1Model;

@Primary @ Controller
@RequestMapping("/ReceiptRegisterWaterReport.html")
public class ReceiptRegisterWaterController extends AbstractFormController<ReceiptRegisterV1Shift1Model> {
	
	@Autowired
	private ILocationMasService iLocationMasService;

	@Autowired
	private IEmployeeService iEmployeeService;

	@Autowired
	private DesignationService designationService;

	@Autowired
	private ReceiptRegisterV1ShiftService receiptRegisterV1ShiftService;
	
	@Autowired
	private DepartmentService departmentService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ReceiptRegisterV1Shift1Model model = this.getModel();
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

		Long desgId = designationService.findByShortname("CRC").getDsgid();
		List<Object[]> employeeList = iEmployeeService.getAllEmpByDesignation(desgId, orgId);
		model.setEmployeeList(employeeList);
		return index();
	}

	@RequestMapping(params = "getReceiptRegisterWaterReport",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getReceiptRegisterReport(final HttpServletRequest httpServletRequest,
			@RequestParam("p_date") Date p_date, @RequestParam("locId") Long locId,@RequestParam("report_type") String report_type,
			@RequestParam("shift") String shift) {

		sessionCleanup(httpServletRequest);
		
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String p_date1 = formatter.format(p_date);
		
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		
		if ((shift.compareTo("s1") == 0) && (report_type.compareTo("water") == 0) )
		 {
		  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_water_Shift1.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  
		 }
		 else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("water") == 0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_water_Shift2.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;
		 }	  
		 else if((shift.compareTo("sall") == 0) && (report_type.compareTo("water") == 0))
		 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_water_ShiftAll.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;
		 }
		 else if ((shift.compareTo("s1") == 0) && (report_type.compareTo("plum") == 0) )
		 {
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Plumber_Shift1.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

		} 
		 else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("plum") == 0))
		 {
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Plumber_Shift2.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

		}
		 else if((shift.compareTo("sall") == 0) && (report_type.compareTo("plum") == 0))
		{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Plumber_ShiftAll.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

		}
		else if ((shift.compareTo("s1") == 0) && (report_type.compareTo("supl") == 0) ) 
		{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_IDN_Shift1.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

	    } 
		 else if ((shift.compareTo("s2") == 0) &&(report_type.compareTo("supl") == 0)) 
		  {
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_IDN_Shift2.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

		  }
		 else if((shift.compareTo("sall") == 0) && (report_type.compareTo("supl") == 0)) 
		  { 
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_IDN_ShiftAll.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

		 }
		 else if ((shift.compareTo("s1") ==0) && (report_type.compareTo("app") == 0) )
		 {
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Appliction_Shift1.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

			 }
			  else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("app") == 0)) 
			  { 
				  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Appliction_Shift2.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  
 
			  } 
			 
			  else if((shift.compareTo("sall") == 0) && (report_type.compareTo("app") == 0)) 
			  { 
				  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Appliction_ShiftAll.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  
 
			  }
		
               
             else if ((shift.compareTo("s1") ==0) && (report_type.compareTo("cons") == 0) )
    		 {
    			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Consultant_Plumber_Shift1.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  

    			 }
    			  else if ((shift.compareTo("s2") == 0) && (report_type.compareTo("cons") == 0)) 
    			  { 
    				  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Consultant_Plumber_Shift2.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  
     
    			  } 
    			 
    			  else if((shift.compareTo("sall") == 0) && (report_type.compareTo("cons") == 0)) 
    			  { 
    				  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Receipt_Register_Consultant_Plumber_ShiftAll.rptdesign&locId="+locId+"&p_date="+p_date1+"&empId="+empId;  
     
    			  }

		 
          return null;
		
		
	}


}
