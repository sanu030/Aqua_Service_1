package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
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
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.ChallanAq3RegisterService;
import com.abm.mainet.water.service.FinYearwiseDemandService;
import com.abm.mainet.water.ui.model.ChallanAq3RegisterModel;
import com.abm.mainet.water.ui.model.FinYearwiseDemandModel;

@Primary @Controller
@RequestMapping("/ChallanAQ3Register.html")
public class ChallanAq3RegisterController extends AbstractFormController<ChallanAq3RegisterModel>{
	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private ChallanAq3RegisterService challanAq3RegisterService;
	
	@Autowired
	private DepartmentService departmentService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ChallanAq3RegisterModel model = this.getModel();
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
			Collections.sort(model.getLocation());
		}

		return index();
	}
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "getChallanAQ3register")
	public @ResponseBody String getChallanAq3Report(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate,
			@RequestParam("locId") Long locId,@RequestParam("reportType") String reportType) {

		
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		
		sessionCleanup(httpServletRequest);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(frmDate);
		  String todate = formatter.format(toDate);
		  
		  if((reportType.compareTo("c")==0))
			{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Challan_Aq3_Charges_Register.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&empId="+empId+"&locId="+locId;
			}
			else if((reportType.compareTo("d")==0))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Challan_Aq3_deposit_Register.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&empId="+empId+"&locId="+locId;
		    }
		  
		   return null;
		
	}

	
	

}
