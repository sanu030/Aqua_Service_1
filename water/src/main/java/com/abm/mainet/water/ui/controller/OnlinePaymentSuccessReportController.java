package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;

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
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.controller.AbstractController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.OnlinePaymentSuccessReportModel;





@Primary @Controller
@RequestMapping("/OnlinePaymentSuccessReport.html")
public class OnlinePaymentSuccessReportController extends AbstractController <OnlinePaymentSuccessReportModel>{

	
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final OnlinePaymentSuccessReportModel model = getModel();
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		
		return index();
     }
	
	@RequestMapping( params = "getOnlinePaymentSuccessReportDetails",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getOnlinePaymentSuccessReportDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate)
	{

		sessionCleanup(httpServletRequest);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(frmDate);
		  String todate = formatter.format(toDate);
		final long userId = UserSession.getCurrent().getEmployee().getEmpId();
		
		return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Online_Payment_Success_Report.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&userId="+userId;

	}
	
	
	}