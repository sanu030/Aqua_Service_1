package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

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
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.ChargeBackReportModel;
import com.abm.mainet.water.ui.model.DemandCsvModel;

@Primary
@Controller
@RequestMapping("/ChargeBackReport.html")
public class ChargeBackReportController extends AbstractFormController<ChargeBackReportModel> {
	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private ILocationMasService iLocationMasService;

	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {

		return index();

	}
	
	@RequestMapping(params = "getChargeBackReport", method = { RequestMethod.POST,
			RequestMethod.GET })
	public @ResponseBody String getGroupCategoryPastAndPrevDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate ) {

		sessionCleanup(httpServletRequest);
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		String locArea = "";
		final Long locId = UserSession.getCurrent().getLoggedLocId();
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

		locArea = entity.getLocArea();
		String locId1 = locId.toString();
		
		
		

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=ChargeBackReport.rptdesign&fromDate="
				+ fromDate + "&toDate=" + toDate1 + "&empId=" + empId; /*+ "&locId="+locId1;*/

	}
	
	
	
}