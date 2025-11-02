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
import com.abm.mainet.water.ui.model.GroupCodeWiseDemandModel;

@Controller @Primary
@RequestMapping("/GroupCodeWiseDemand.html")
public class GroupCodeWiseDemandController extends AbstractFormController<GroupCodeWiseDemandModel> {
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		GroupCodeWiseDemandModel model = this.getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		// final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId);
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
      return index();
      
	}
	
	
	 @RequestMapping(params = "getGroupCodeWiseDemandReport", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForReceiptRegisterReportSheet(@RequestParam("fromDate") Date fromDate,@RequestParam("toDate") Date toDate,
			  @RequestParam("locId") Long locId,final HttpServletRequest request) { 
		  sessionCleanup(request);
		  
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromdate1 = formatter.format(fromDate);
		String todate1 = formatter.format(toDate);
		final String empId = (UserSession.getCurrent().getEmployee().getEmpId()).toString();
		
		if(locId==37 || locId==38 || locId==39 || locId==40 || locId==41 || locId==42 || locId==43 )
		{	
		 String locId1=locId.toString();
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=GroupCodeZoneWiseDemandReport.rptdesign&fromdate="+fromdate1+"&toDate="+todate1+"&locId="+locId1+"&userId="+empId ; 
	    } 
	
		else
		{
			String locId1=locId.toString();
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=GroupCodeWiseDemandReport.rptdesign&fromdate="+fromdate1+"&toDate="+todate1+"&locId="+locId1+"&userId="+empId ;
		}
	
	 }
	
	

}
