package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.CcnLedgerReportService;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.CcnLedgerReportModel;

@Primary @Controller
@RequestMapping("/CcnLedgerReport.html")
public class CcnLedgerReportController extends AbstractFormController<CcnLedgerReportModel> {

	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private TbMrdataService tbMrdataService;

	@Autowired
	private CcnLedgerReportService ccnLedgerReportService;

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
	private DepartmentService departmentService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		CcnLedgerReportModel model = this.getModel();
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

	
	
	@RequestMapping(method = {RequestMethod.GET, RequestMethod.POST}, params = "getCcnLedgerReport")
	public @ResponseBody String getAllDefaultersReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId, @RequestParam("fyid") Long fyid,
			@RequestParam("connectionNo") String connectionNo) {
		sessionCleanup(httpServletRequest);
		CcnLedgerReportModel model = this.getModel();
		//String path = null;
		//ModelAndView mv = null;
		final Organisation organisation = UserSession.getCurrent().getOrganisation();
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		if (fyid == 0) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=CCN_Ledger_AllFinYear.rptdesign&locId=" + locId + "&connectionNo=" + connectionNo + "&empId=" + empId;
		} else {
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=CCN_Ledger_Report.rptdesign&locId=" + locId + "&connectionNo=" + connectionNo + "&empId=" + empId + "&fyid=" + fyid;
		}
			//path = ccnLedgerReportService.getCcnLedgerDetails(locId, fyid, connectionNo, empId);
			//this.getModel().setFilePath(path);
			//mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "validateConnection")
	public @ResponseBody boolean validateConnection(final HttpServletRequest httpServletRequest,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			TbWtCsmrInfoDTO csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			if (csmrDto != null) {
				return true;
			}
		}
		return false;
	}

}
