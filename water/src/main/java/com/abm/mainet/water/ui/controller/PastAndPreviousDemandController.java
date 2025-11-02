package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.PastAndPreviousDemandService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.FinYearwiseDemandModel;
import com.abm.mainet.water.ui.model.PastAndPreviousDemandModel;

@Primary @Controller
@RequestMapping("/PastAndPreviousDemand.html")
public class PastAndPreviousDemandController extends AbstractFormController<PastAndPreviousDemandModel>{
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	@Autowired
	PastAndPreviousDemandService pastAndPreviousDemandService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		PastAndPreviousDemandModel model= this.getModel();
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		 
	    return index();
	}

	@RequestMapping( params = "getPastPreviousYearwiseDemand",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getPastAndPrevDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate, @RequestParam("fyId") Long fyId) {

		
sessionCleanup(httpServletRequest);
		
SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
String fromDate = formatter.format(frmDate);
String toDate1 = formatter.format(toDate);


return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Past_Prev_Demand_Report.rptdesign&fromDate="+fromDate+"&toDate="+toDate1+"&fy_Id="+fyId;

	}

	
	
	

}
