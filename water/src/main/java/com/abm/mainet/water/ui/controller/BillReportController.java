package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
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
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbFinancialyearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.service.BinderwiseAndWardwiseReportService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.BillReportModel;


@Primary @Controller
@RequestMapping(value = "/BillReport.html")
public class BillReportController extends AbstractController<BillReportModel> {

	@Autowired
	private ILocationMasService iLocationMasService;

	@Autowired
	private BinderwiseAndWardwiseReportService binderwiseAndWardwiseReportService;

	@Autowired
	private TbMrdataService tbMrdataService;
	
	@Autowired
	private DepartmentService departmentService;
	
	private static final String BINDER_LIST = "binderList";

	private static final Logger LOGGER = Logger.getLogger(BinderwiseAndWardwiseMeterReportController.class);

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final BillReportModel model = getModel();
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final long userId = UserSession.getCurrent().getEmployee().getEmpId();
		model.getBinderAndWardReportDTO().setUserId(userId);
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
			Collections.sort(model.getLocation());
		}
		final List<String> cycleList = binderwiseAndWardwiseReportService.fetchDistinctCycleDisplay();
		if (cycleList != null && !cycleList.isEmpty()) {
			model.setCycleDisplayList(cycleList);
		}
		 List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		 model.setFinancialYrList(financialYear);
		ModelAndView mv = null;
		mv = new ModelAndView("BillReport", MainetConstants.FORM_NAME, getModel());
		return mv;
	}
	
	

	@RequestMapping(params = "getFreqTypeDetail", method = RequestMethod.POST)
	public @ResponseBody List<LookUp> getFreqTypeDetailsDiv(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse, @RequestParam(value = "id") Long freqency) {
		final BillReportModel model = getModel();
		model.setFreqPrefix(freqency);
		List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(model.getFreqPrefix());
		List<LookUp> mrCycleList = new ArrayList<>(0);
		if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
			cycleFrequency.forEach(cycle -> {
				LookUp lookUp = new LookUp();
				lookUp.setLookUpId(cycle.getCycleId());
				lookUp.setDescLangFirst(cycle.getCycleDisplays());
				lookUp.setDescLangSecond(cycle.getCycleDisplays());
				lookUp.setLookUpExtraLongOne(cycle.getCycleMonStart());
				lookUp.setLookUpExtraLongTwo(cycle.getCcleMonEnd());
				mrCycleList.add(lookUp);
			});
		}
		model.setMrCycle(mrCycleList);
		return mrCycleList;

	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getBillReports")
	public ModelAndView getBillReports(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long wardId, @RequestParam("reportType") String reportType,
			@RequestParam("fromDate") Date fromDate, @RequestParam("toDate") Date toDate,
			@RequestParam("billApproved") String billApproved, @RequestParam("finyear") Long finyear,
			@RequestParam("cycleDisplay") String cycleDisplay, @RequestParam("cycleType") Long cycleType,
			@RequestParam("freqType") Long freqType, @RequestParam("binderNumber") Long binderNumber,@RequestParam("binder") Long binder) {
		bindModel(httpServletRequest);
		final BillReportModel model = getModel();
		String path = null;
		if (wardId != null && wardId != 0l) {
			model.getBinderAndWardReportDTO().setLocId(wardId);
		}
		if (reportType != null) {
			model.getBinderAndWardReportDTO().setReportType(reportType);
		}
		if (fromDate != null) {
			model.getBinderAndWardReportDTO().setFromDate(fromDate);
		}
		if (toDate != null) {
			model.getBinderAndWardReportDTO().setToDate(toDate);
		}
		if (billApproved != null) {
			model.getBinderAndWardReportDTO().setBillApproved(billApproved);
		}
		if (finyear != null) {
			model.getBinderAndWardReportDTO().setFaYearid(finyear);
		}
		if (cycleDisplay != null) {
			model.getBinderAndWardReportDTO().setCycle(cycleDisplay);
		}
		if (cycleType != null) {
			model.getBinderAndWardReportDTO().setCycleId(cycleType);
		}
		if (freqType != null) {
			model.getBinderAndWardReportDTO().setFrquency(freqType);
		}
		if (binderNumber != null) {
			model.getBinderAndWardReportDTO().setBinderNumber(binderNumber);
		}
		
		

		path = binderwiseAndWardwiseReportService.getBinderWiseReport(model.getBinderAndWardReportDTO().getLocId(),
				model.getBinderAndWardReportDTO().getUserId(), model.getBinderAndWardReportDTO().getReportType(),
				model.getBinderAndWardReportDTO().getFromDate(), model.getBinderAndWardReportDTO().getToDate(),
				model.getBinderAndWardReportDTO().getBillApproved(), model.getBinderAndWardReportDTO().getFaYearid(),
				model.getBinderAndWardReportDTO().getCycle(), model.getBinderAndWardReportDTO().getCycleId(),
				model.getBinderAndWardReportDTO().getFrquency(), model.getBinderAndWardReportDTO().getBinderNumber(),
				binder);
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}
	
	@RequestMapping(params = "BinderList", method = { RequestMethod.POST })
	public @ResponseBody List<LookUp> getAssignBinderData(final HttpServletRequest request, final Model model,
			@RequestParam("locationId") final Long locId) {
		List<LookUp> binderList = null;
		try {
			binderList =tbMrdataService.fetchBinderByWard(locId);
			model.addAttribute(BINDER_LIST, binderList);
		} catch (final Exception e) {
			e.printStackTrace();
		}
		return binderList;
	}


}
