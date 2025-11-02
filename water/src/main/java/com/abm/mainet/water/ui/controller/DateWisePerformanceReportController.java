package com.abm.mainet.water.ui.controller;
import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.service.UserPerformanceService;
import com.abm.mainet.water.ui.model.DateWisePerformanceReportModel;


@Primary @Controller
@RequestMapping("/DateWisePerformance.html")
public class DateWisePerformanceReportController extends AbstractFormController<DateWisePerformanceReportModel> 
{ 
	@Autowired
	private UserPerformanceService userPerformanceService;
	
	@RequestMapping(method = {RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return index();
	}
	
	@RequestMapping( params = "getDateWisePerformanceDetails",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getDatewisePerformanceReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate) {

		sessionCleanup(httpServletRequest);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(frmDate);
		  String todate = formatter.format(toDate);
		
		 
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Datewise_Performance.rptdesign&fromDate="+fromdate+"&toDate="+todate;
			
	}

	
	
	
	

}
