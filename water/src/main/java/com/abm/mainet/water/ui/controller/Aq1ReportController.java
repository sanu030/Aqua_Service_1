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
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.service.BinderwiseAndWardwiseReportService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.BillReportModel;

 @Primary @Controller
 @RequestMapping("/Aq1Report.html")
public class Aq1ReportController extends AbstractFormController<BillReportModel> {
	 
	 @Autowired
		private ILocationMasService iLocationMasService;

		@Autowired
		private BinderwiseAndWardwiseReportService binderwiseAndWardwiseReportService;

		@Autowired
		private TbMrdataService tbMrdataService;
		
		@Autowired
		private DepartmentService departmentService;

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
			
			 List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
			 model.setFinancialYrList(financialYear);
			 return index();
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
		
		@RequestMapping(params = "getAq1Report",method = { RequestMethod.POST,RequestMethod.GET })
		public @ResponseBody String getAq1Report(final HttpServletRequest httpServletRequest,
				@RequestParam("locId") Long wardId, @RequestParam("finyear") Long finyear,
			    @RequestParam("cycleType") Long cycleType,
				@RequestParam("freqType") Long freqType, @RequestParam("binderNumber") Long binderNumber) {
			
			
			sessionCleanup(httpServletRequest);
			final String empId = UserSession.getCurrent().getEmployee().getEmpId().toString();
			
			return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Aq1_Report.rptdesign&locId="+wardId.toString()+"&finyear="+finyear+"&cycleType="+cycleType+"&freqType="+freqType+"&binderNumber="+binderNumber+"&empId="+empId;
			
			
			
		}

}
