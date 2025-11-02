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
import com.abm.mainet.water.service.BillCCNCountReportService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.BillCCNCountModel;

@Primary @Controller
@RequestMapping("/CCNBillCount.html")
public class BillCCNCountController extends AbstractFormController<BillCCNCountModel>
{
	@Autowired
	private TbMrdataService tbMrdataService;
	
	@Autowired
	private BillCCNCountReportService billCCNCountReportService;
	
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService  departmentService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		BillCCNCountModel model = this.getModel();
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		
	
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

	@RequestMapping(params = "getCCNBillCount",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getBillCCNCountReport(final HttpServletRequest httpServletRequest,@RequestParam("fyId") Long fyId 
			,@RequestParam("locId") Long locId) {

		sessionCleanup(httpServletRequest);
			  
		return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Bill_306090_Report.rptdesign&fyId="+fyId+ "&locId="+locId;
			

	}


	
	
	
}
