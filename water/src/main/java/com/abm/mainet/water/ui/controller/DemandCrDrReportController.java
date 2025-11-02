package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.ChequeDishonouredModel;
import com.abm.mainet.water.ui.model.DemandCrDrModel;

@Primary @Controller
@RequestMapping("/DemandCrDr.html")
public class DemandCrDrReportController extends AbstractFormController<DemandCrDrModel>{
	
	

	
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);

		return index();
	}

	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "getDemandCrDrReport")
	public @ResponseBody String getDemandCrDrReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate)
	{
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String frmDate1 = formatter.format(frmDate);
		  String toDate1=formatter.format(toDate);
		  final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Demand_Cr_Dr_Report.rptdesign&fromDate="+frmDate1+"&toDate="+toDate1+"&empId="+empId.toString() ; 

	}

	
	
	

}
