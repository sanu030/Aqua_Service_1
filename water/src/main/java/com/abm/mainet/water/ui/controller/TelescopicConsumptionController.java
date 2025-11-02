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
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.TelescopicConsumptionModel;

@Primary @Controller
@RequestMapping("/TelescopicConsumption.html")
public class TelescopicConsumptionController extends AbstractFormController<TelescopicConsumptionModel>
{
	@Autowired
	private DepartmentService  departmentService;
	
	@Autowired
	private ILocationMasService iLocationMasService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		TelescopicConsumptionModel model = this.getModel();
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

	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "getTelescopicConsumptionReport")
	public @ResponseBody String getLocWiseOutstandingReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId , @RequestParam("frmDate") Date frmDate , @RequestParam("toDate") Date toDate) 
	{
		 sessionCleanup(httpServletRequest);
		
		 String locId1=locId.toString();
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		 String frmDate1  = formatter.format(frmDate);
		 String toDate1  = formatter.format(toDate);
		 final String empId = (UserSession.getCurrent().getEmployee().getEmpId()).toString();  
		 
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Telescopic_Consumption.rptdesign&locId="+locId1+"&fromDate="+frmDate1+"&toDate="+toDate1+"&userId=" + empId; 
		

	}

	
	
	

}
