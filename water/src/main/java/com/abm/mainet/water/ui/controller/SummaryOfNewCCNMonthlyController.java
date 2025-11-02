package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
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
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.service.SummaryNewCCN;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.SummaryOfNewCCNMonthlyModel;

@Controller @Primary
@RequestMapping("/SummaryOfNewCCNMonthly.html")
public class SummaryOfNewCCNMonthlyController extends AbstractFormController<SummaryOfNewCCNMonthlyModel>
{

	@Autowired
	private SummaryNewCCN SummaryOfNewCCNService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private TbMrdataService tbMrdataService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		SummaryOfNewCCNMonthlyModel model = this.getModel();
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

	@RequestMapping(method = RequestMethod.GET, params = "getSummaryOfNewCCNMonthly")
	public ModelAndView getWardandGroupcatDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId,@RequestParam("fyId") Long fyId,@RequestParam("years") String years,@RequestParam("month") Long month) {

		String path = null;
		
		 String financeYear=years;
		 
		 int month1=month.intValue();
		 Date[] fromAndToDate=Utility.getFromAndToDate(financeYear,month1);
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
	     String fromDate = formatter.format(fromAndToDate[0]);
		 String toDate = formatter.format(fromAndToDate[1]);
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		path = SummaryOfNewCCNService.getSummaryOfNewCCNDetails(fromDate, toDate, locId,empId);

		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());

	}

	

}
