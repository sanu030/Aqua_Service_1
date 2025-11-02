package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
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
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.ui.model.BarGraphReportModel;
import com.abm.mainet.water.ui.model.ReceiptRegisterV1Shift1Model;

@Primary
@Controller
@RequestMapping("/barGraphReport.html")

public class BarGraphReportController extends AbstractFormController<BarGraphReportModel> {

	@Autowired
	private IFinancialYearService iFinancialYearService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private ILocationMasService iLocationMasService;


	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		BarGraphReportModel model = this.getModel();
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

	@RequestMapping(params = "GetBarGraphReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewReport(@RequestParam("reports") String reports,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate,@RequestParam("locId") Long locId,
			final HttpServletRequest request) {
		sessionCleanup(request);

		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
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
		if (StringUtils.equals(reports, MainetConstants.FlagA) && error == null) {

			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=FinancialYearWiseDemand_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate="
					+ todt + "&EmpId=" + empId.toString();

		} else if (StringUtils.equals(reports, MainetConstants.FlagB) && error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=SectionWiseDemand_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate=" + todt
					+ "&EmpId=" + empId.toString();
		} else if (StringUtils.equals(reports, MainetConstants.FlagC) && error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=WardWiseDemand_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate=" + todt
					+ "&EmpId=" + empId.toString();
		} else if (StringUtils.equals(reports, MainetConstants.FlagD) && error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=WardWisePastPreviousDemand_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate="
					+ todt + "&EmpId=" + empId.toString();
		} else if (StringUtils.equals(reports, MainetConstants.FlagE) && error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=WardWiseCollection_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate=" + todt
					+ "&EmpId=" + empId.toString();
		} else if (StringUtils.equals(reports, MainetConstants.FlagF) && error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=CategoryWiseDemand_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate=" + todt
					+ "&EmpId=" + empId.toString();
		} else if (StringUtils.equals(reports, MainetConstants.FlagI) && error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=RateCodeWiseDemand_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate=" + todt
					+ "&EmpId=" + empId.toString();
		} else if (StringUtils.equals(reports, MainetConstants.FlagL) && error == null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=Prior2001Collection_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate=" + todt
					+ "&EmpId=" + empId.toString();
		}

		else if (StringUtils.equals(reports, MainetConstants.FlagH)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Prior2001Outstanding_GraphReport.rptdesign&__format=pdf"
					+ "&EmpId=" + empId.toString();
		} else if (StringUtils.equals(reports, MainetConstants.FlagM)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=FinancialYearWiseCollection_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate="
					+ todt + "&EmpId=" + empId.toString()+"&locId="+locId;
		} else if (StringUtils.equals(reports, MainetConstants.FlagN)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=FinancialYearWiseOutstanding_GraphReport.rptdesign&__format=pdf" + "&EmpId=" + empId.toString()+"&locId="+locId;
		}
		else if (StringUtils.equals(reports, MainetConstants.FlagO)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=PastPreviousGroupCategoryWiseCollection_GraphReport.rptdesign&__format=pdf&FromDate="+ fromdt + "&ToDate="
					+ todt + "&EmpId=" + empId.toString()+"&locId="+locId;
		}
		else if (StringUtils.equals(reports, MainetConstants.FlagP)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=PastPreviousGroupCategoryWiseDemand_GraphReport.rptdesign&__format=pdf&FromDate="+ fromdt + "&ToDate="
					+ todt + "&EmpId=" + empId.toString()+"&locId="+locId;
		}
		
		else if (StringUtils.equals(reports, MainetConstants.FlagQ)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL
					+ "=RateCodeWiseCollection_GraphReport.rptdesign&__format=pdf&FromDate="+ fromdt + "&ToDate="
					+ todt + "&EmpId=" + empId.toString()+"&locId="+locId;
		}
		
		

		return error;

	}
}
