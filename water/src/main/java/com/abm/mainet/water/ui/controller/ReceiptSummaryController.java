package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.DesignationService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.ReceiptRegisterV1ShiftService;
import com.abm.mainet.water.service.ReceiptSummaryService;
import com.abm.mainet.water.ui.model.ReceiptRegisterV1Shift1Model;
import com.abm.mainet.water.ui.model.ReceiptSummaryModel;

@Primary @Controller
@RequestMapping("/ReceiptSummary.html")
public class ReceiptSummaryController extends AbstractFormController<ReceiptSummaryModel> {
	
	@Autowired 
	private ILocationMasService iLocationMasService;

	@Autowired
	private IEmployeeService iEmployeeService;

	@Autowired
	private DesignationService designationService;
	
	@Autowired
	private ReceiptSummaryService receiptSummaryService;

	@Autowired
	private DepartmentService departmentService;	
	
	private static final String USER_LIST = "userList";

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ReceiptSummaryModel model = this.getModel();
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

	@RequestMapping(params = "getReceiptSummary",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getReceiptRegisterReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate,@RequestParam("toDate") Date toDate, @RequestParam("locId") Long locId,
			@RequestParam("userId") Long userId) {
		
		 sessionCleanup(httpServletRequest);
		 final String empId = UserSession.getCurrent().getEmployee().getEmpId().toString();
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(frmDate);
		  String todate = formatter.format(toDate);
			  
	return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=CRC_Wise_Receipt_Summary.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+locId.toString()+"&userId="+userId+"&empId="+empId ; 

		
	}
	
	@RequestMapping(params = "getEmployeeData", method = { RequestMethod.POST })
	public @ResponseBody List<EmployeeBean> getAssignUserData(final HttpServletRequest request, final Model model,
			@RequestParam("locationId") final Long locId) {
		List<EmployeeBean> userList = null;
		try {
			final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);
			Long desgId = designationService.findByShortname("CRC").getDsgid();
			//userList = iEmployeeService.getEmployeeData(deptId, locId, desgId, orgId);
			userList=iEmployeeService.getEmployeeDesgBy(locId, desgId, orgId);
			model.addAttribute(USER_LIST, userList);
		} catch (final Exception e) {
			e.printStackTrace();
		}
		return userList;
	}
	
	

	
	

}
