package com.abm.mainet.water.ui.controller;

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
import com.abm.mainet.water.service.CCNWisePriorBillService;
import com.abm.mainet.water.ui.model.CCNWisePriorBillModel;
import com.abm.mainet.water.ui.model.FinYearwiseDemandModel;

@Primary @Controller("/CCNWisePriorBill.html")
public class CCNWisePriorBillController extends AbstractFormController<CCNWisePriorBillModel>{
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;
	
	
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		CCNWisePriorBillModel model = this.getModel();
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
	
	@RequestMapping(params = "getCCNWisePriorBill",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getCCNWisePriorBillReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId ,@RequestParam("secId") Long secId , @RequestParam("report_type") String report_type ) {

		sessionCleanup(httpServletRequest); 
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		
		if(report_type.compareTo("ccn")==0)
		{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=ccn_bill_wise_prior_report.rptdesign&secId="+secId+"&locId="+locId+"&empId="+empId;

		}
		else if(report_type.compareTo("bill")==0)
		{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=ccn_abd_bill_prior_report.rptdesign&secId="+secId+"&locId="+locId+"&empId="+empId;
	
		}
		
		return null;
	}
	

}
