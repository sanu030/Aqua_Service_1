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
import com.abm.mainet.water.service.CDIwiseDemandNewlyCreatedService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.CDIwiseDemandNewlyCreatedModel;
import com.abm.mainet.water.ui.model.SingleWardWiseDemandModel;

@Primary @Controller
@RequestMapping("/CDIwiseDemandNewlyCreated.html")
public class CDIwiseDemandNewlyCreatedController extends AbstractFormController<CDIwiseDemandNewlyCreatedModel> {
	
	@Autowired
	private CDIwiseDemandNewlyCreatedService CDIwiseDemandNewlyCreatedService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		CDIwiseDemandNewlyCreatedModel model = this.getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		final List<TbLocationMas> locationList = iLocationMasService.getlocationlistByDeptIdForApplication(deptId, orgId);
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

	@RequestMapping(params = "getCDIwiseDemand",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getCDIwiseDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate, @RequestParam("report_type") String report_type, @RequestParam("locId") Long locId, @RequestParam("fyId") Long fyId) {

		sessionCleanup(httpServletRequest);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(frmDate);
		  String todate = formatter.format(toDate);
		  
		  if((report_type.compareTo("AWCD")==0))
			{
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=CDI_Wise_demand.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&fyId="+fyId+"&locId="+locId.toString() ;
			}
			else if((report_type.compareTo("AWRD")==0))
			{
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Rate_Charge_Wise_Demand.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&fyId="+fyId+"&locId="+locId.toString() ;
		    }
		  
		   return null;
}
	
}
	

	
	
	


