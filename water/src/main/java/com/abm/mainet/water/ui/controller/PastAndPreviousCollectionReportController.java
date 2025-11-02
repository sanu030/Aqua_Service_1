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
import com.abm.mainet.water.service.PastAndPreviousDemandService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.PastAndPreviousCollectionReportModel;



@Primary @Controller
@RequestMapping("/PastAndPreviousCollection.html")
public class PastAndPreviousCollectionReportController extends AbstractFormController<PastAndPreviousCollectionReportModel> {

	@Autowired
	private TbMrdataService tbMrdataService;
	
	@Autowired
	PastAndPreviousDemandService pastAndPreviousDemandService;
	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;


	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		PastAndPreviousCollectionReportModel model= this.getModel();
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

		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		 
	    return index();
	}

	@RequestMapping( params = "getPastAndPreviousCollection",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getPastAndPrevDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate, @RequestParam("fyId") Long fyId,@RequestParam("locId") Long locId) {

		
sessionCleanup(httpServletRequest);
		
SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
String fromDate = formatter.format(frmDate);
String toDate1 = formatter.format(toDate);

if(locId==0)
{
return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Past_Prev_Collection_Report.rptdesign&fromDate="+fromDate+"&toDate="+toDate1+"&fy_Id="+fyId;
}
else
{
	return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Past_Prev_Collection_Single_Report.rptdesign&fromDate="+fromDate+"&toDate="+toDate1+"&fy_Id="+fyId+"&locId="+locId;
}
	
	
	}

	
	
}
