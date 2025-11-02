package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.ui.model.MeterStatusNomModel;


import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;




@Primary @Controller
@RequestMapping("/MeterStatusNOM.html")
public class MeterStatusNomController extends AbstractFormController<MeterStatusNomModel> 
{
	
	
	@Autowired
	private DepartmentService  departmentService;
	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	
	
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		MeterStatusNomModel model = this.getModel();
		
		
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
	
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetMeterStatusNOMReport")
	public @ResponseBody String getMeterStatusNOMReport(final HttpServletRequest httpServletRequest
			                                                 ,@RequestParam("locId") Long locId) 
	{
		 sessionCleanup(httpServletRequest);
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		 
		
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Meter_Status_NOM.rptdesign&locId="+locId+ "&empId=" + empId; 
		

	}
	

}
