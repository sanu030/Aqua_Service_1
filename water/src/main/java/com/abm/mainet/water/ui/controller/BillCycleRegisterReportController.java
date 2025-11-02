package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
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
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractController;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.BinderwiseAndWardwiseReportService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.BinderwiseAndWardwiseMeterReportModel;

@Primary @Controller
@RequestMapping("/BillRegisterReport.html")
public class BillCycleRegisterReportController extends AbstractFormController<BinderwiseAndWardwiseMeterReportModel>
{
	@Autowired
	private ILocationMasService iLocationMasService;

	@Autowired
	private BinderwiseAndWardwiseReportService binderwiseAndWardwiseReportService;

	@Autowired
	private TbMrdataService tbMrdataService;

	@Resource
	private NewWaterConnectionService waterConnectionService;

	@Autowired
	private DepartmentService departmentService;

	

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final BinderwiseAndWardwiseMeterReportModel model = getModel();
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
		
		return index();
	}

	
	@RequestMapping(params = "getBillRegisterReport",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getBillRegisterReport(final HttpServletRequest request,
			@RequestParam("locId") Long wardId, 
			@RequestParam("fromDate") Date fromDate, @RequestParam("toDate") Date toDate,
			@RequestParam("cycleDisplay") String cycleDisplay)
	{
		sessionCleanup(request);
		
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromdate = formatter.format(fromDate);
		String todate = formatter.format(toDate);
		
		List<Long> cycleIdList = binderwiseAndWardwiseReportService.fetchCycleId(cycleDisplay);
		String str = "";
		for (Long str1 : cycleIdList) {
			str += str1 + ",";
		}
		String cycleids = "";
		if (str != null && str.length() > 0 && str.charAt(str.length() - 1) == ',') {
			cycleids = str.substring(0, str.length() - 1);
		} else {
			cycleids = str;
		}
		//Code
		if(StringUtils.isEmpty(cycleids)) {
			cycleids=cycleDisplay;
		}
		
		return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Bill_Register_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&locId="+wardId.toString()+"&cycleDisplay="+cycleids ;
		
	}
	
}
