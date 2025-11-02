package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.service.FinYearwiseDemandService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.PendingBillsModel;

import org.springframework.context.annotation.Primary;

@Primary @Controller
@RequestMapping("/PendingBills.html")
public class PendingBillsController extends AbstractFormController<PendingBillsModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private TbMrdataService tbMrdataService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private FinYearwiseDemandService finYearwiseDemandService;
	
	private static final String BINDER_LIST = "binderList";
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		PendingBillsModel model = this.getModel();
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

	
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "getPendingBillsReport")
	public @ResponseBody String getPendingBillsReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") Long locId, @RequestParam("fyid") Long fyid , @RequestParam("binder") Long binder , @RequestParam("cycleId") Long cycleId,@RequestParam("reportType") String reportType,@RequestParam("freqType") Long freqType) {
		
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		if (reportType.compareTo("ALL") == 0 && binder!=0 )
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Pending_Bill_Single_Binder.rptdesign&user_id="+empId.toString()+"&cycle_id="+cycleId+"&fy_id="+fyid+"&ward_id="+locId+"&binder_id="+binder+"&fq_id="+freqType;
		 }
		else if (reportType.compareTo("ALL") == 0 && binder==0 )
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Pending_Bill_All_Binder.rptdesign&user_id="+empId.toString()+"&cycle_id="+cycleId+"&fy_id="+fyid+"&ward_id="+locId+"&fq_id="+freqType;
		 }
		return null;

	}
	
	@RequestMapping(params = "getFreqTypeDetail", method = RequestMethod.POST)
	public @ResponseBody List<LookUp> getFreqTypeDetailsDiv(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse, @RequestParam(value = "id") Long freqency) {
		final PendingBillsModel model = this.getModel();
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
