package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;

import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.FinYearwiseDemandService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.DCOReportModel;

@Primary
@Controller
@RequestMapping("/dcoMonitoringReport.html")
public class DcoMonitoringReportController extends AbstractFormController<DCOReportModel> {

	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private TbMrdataService tbMrdataService;

	private static final String BINDER_LIST = "binderList";

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		DCOReportModel model = this.getModel();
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

	@RequestMapping(params = "BinderList", method = { RequestMethod.POST })
	public @ResponseBody List<LookUp> getAssignBinderData(final HttpServletRequest request, final Model model,
			@RequestParam("locationId") final Long locId) {
		List<LookUp> binderList = null;
		try {
			binderList = tbMrdataService.fetchBinderByWard(locId);
			model.addAttribute(BINDER_LIST, binderList);
		} catch (final Exception e) {
			e.printStackTrace();
		}
		return binderList;
	}

	@RequestMapping(params = "getDcoMonitoringReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDcoSheet(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId, @RequestParam("binder") Long binder) {
		sessionCleanup(httpServletRequest);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=DCO_Monitoring_Category_Day_Wise.rptdesign&Locid=" + locId
				+ "&binderNo=" + binder;

	}

	/*
	 * ModelAndView mv = null; String path = null; final Long empId =
	 * UserSession.getCurrent().getEmployee().getEmpId(); path =
	 * finYearwiseDemandService.getDCOReportDetails(locId, empId, binder);
	 * this.getModel().setFilePath(path); mv = new ModelAndView("viewHelp",
	 * MainetConstants.FORM_NAME, this.getModel()); return mv;
	 * 
	 * }
	 * 
	 * @RequestMapping(params = "BinderList", method = { RequestMethod.POST })
	 * public @ResponseBody List<LookUp> getAssignBinderData(final
	 * HttpServletRequest request, final Model model,
	 * 
	 * @RequestParam("locationId") final Long locId) { List<LookUp> binderList =
	 * null; try { binderList = tbMrdataService.fetchBinderByWard(locId);
	 * model.addAttribute(BINDER_LIST, binderList); } catch (final Exception e) {
	 * e.printStackTrace(); } return binderList; }
	 */
}