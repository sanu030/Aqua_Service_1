package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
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
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.AbhayYojanaCollectionReportModel;

@Primary
@Controller
@RequestMapping("/depositRefundAdjustmentReport.html")
public class DepositRefundAdjustementReportController extends AbstractFormController<AbhayYojanaCollectionReportModel> {
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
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
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		
		return index();
	}

	@RequestMapping(params = "GetDepositRefundAdjReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewGetDepositRefundAdjReport(@RequestParam("frmDate") Date frmDate,
			@RequestParam("toDate") Date toDate, @RequestParam("locId") Long locId,
			@RequestParam("reportType") String reportType,
			final HttpServletRequest request) {
		sessionCleanup(request);
		
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromdate = formatter.format(frmDate);
		String todate = formatter.format(toDate);

		/*Deposit adjustment report->flag d*/
		if (StringUtils.equals(reportType, MainetConstants.FlagD)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=DepositAdjustmentReport.rptdesign&FromDate=" + fromdate
					+ "&ToDate=" + todate+"&locID="+locId;
		}
		/*Refund adjustment report->flag R*/
		/*
		 * if (StringUtils.equals(reportType, MainetConstants.FlagR)) { return
		 * ServiceEndpoints.AQUA_BIRT_REPORT_URL +
		 * "=RefundAdjustmentReport.rptdesign&FromDate=" + fromdate + "&ToDate=" +
		 * todate + "&locID="+locId; }
		 */
		if (StringUtils.equals(reportType, MainetConstants.FlagR)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Deposit_Refund_Report.rptdesign&FromDate=" + fromdate
					+ "&ToDate=" + todate + "&locID="+locId;
		} 
		
		/*Deposit  report->flagL  */
		if (StringUtils.equals(reportType, MainetConstants.FlagL)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=DepositReport.rptdesign&FromDate=" + fromdate
					+ "&ToDate=" + todate+"&locID="+locId;
		}
		/*Refund report->flagS  */
		
		if (StringUtils.equals(reportType, MainetConstants.FlagS) && locId==MainetConstants.MINUS_ONE_LONG) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=DepositReportNew_AllWard.rptdesign&fromDate=" + fromdate
					+ "&toDate=" + todate +"&empId="+empId;
		}else if (StringUtils.equals(reportType, MainetConstants.FlagS)) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=DepositReportNew_SingleWard.rptdesign&fromDate=" + fromdate
					+ "&toDate=" + todate + "&locId="+locId+ "&empId="+empId;
		}
		
		
		
		
		else {
			return null;
		}

	}

}
