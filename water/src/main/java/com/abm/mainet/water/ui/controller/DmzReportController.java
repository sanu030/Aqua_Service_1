package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.FinYearwiseDemandService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.DmzReportModel;
import com.abm.mainet.water.ui.model.FinYearwiseDemandModel;

@Primary @Controller
@RequestMapping("/DmzReport.html")
public class DmzReportController extends AbstractFormController<DmzReportModel>
{
	
	@Autowired
	private FinYearwiseDemandService FinYearwiseDemandService;
		
	@Autowired
	private TbMrdataService tbMrdataService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		DmzReportModel model = this.getModel();
	
		List<LookUp> zoneList=tbMrdataService.findSupplyZone();
		model.setZoneList(zoneList);
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		
		return index();
	}

	@RequestMapping(method = RequestMethod.GET, params = "getDmzReport")
	public ModelAndView getDmzReport(final HttpServletRequest httpServletRequest,
			@RequestParam("zone") String zone ,@RequestParam("fyId") Long fyId) {

		String path = null;
		path = FinYearwiseDemandService.getDMZReportDetails(zone , fyId);

		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());

	}

	
	
	
	
	
	
	
	
	
	
}
