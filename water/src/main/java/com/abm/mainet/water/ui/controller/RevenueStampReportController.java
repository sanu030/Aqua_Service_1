package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.ui.model.AbhayYojanaCollectionReportModel;

@Controller
@RequestMapping("/revenueStampReport.html")
public class RevenueStampReportController extends AbstractFormController<AbhayYojanaCollectionReportModel> {

	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private IFinancialYearService iFinancialYearService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		AbhayYojanaCollectionReportModel model = this.getModel();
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

	@RequestMapping(params = "GetRevenueStamp", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewReportSheet(@RequestParam("frmDate") Date frmDate,
			@RequestParam("toDate") Date toDate, @RequestParam("locId") Long locId, final HttpServletRequest request) {
		sessionCleanup(request);

		/*
		 * SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd"); String
		 * fromdate = formatter.format(frmDate); String todate =
		 * formatter.format(toDate);
		 */

		Object[] ob = null;
		ob = iFinancialYearService.getFinacialYearByDate(frmDate);

		String error = null;
		int comparision1 = frmDate.compareTo((Date) ob[1]);
		int comparision2 = toDate.compareTo((Date) ob[2]);
		if (comparision1 == -1 || comparision2 == 1) {
			error = "f";
		}
		String fromdt = Utility.dateToString(frmDate, "yyyy-MM-dd");
		String todt = Utility.dateToString(toDate, "yyyy-MM-dd");
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		if (error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=RevenueStampReport.rptdesign&FromDate=" + fromdt
					+ "&ToDate=" + todt + "&Ward=" + locId.toString()+"&EmpId="+empId;
		}
		return error;

	}

}
