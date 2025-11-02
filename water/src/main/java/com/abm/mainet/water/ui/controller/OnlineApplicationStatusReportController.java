package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.OnlineApplicationStatusReportModel;

@Primary @Controller
@RequestMapping("/OnlineApplicationStatus.html")
public class OnlineApplicationStatusReportController extends AbstractFormController<OnlineApplicationStatusReportModel>{
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		
		return index();
	}
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetOnlineApplicationStatusReport")
	public @ResponseBody String GetOutstandingReport(final HttpServletRequest httpServletRequest) 
	{
		 sessionCleanup(httpServletRequest);
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		
		 
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Online_Application_Status.rptdesign&empId="+empId.toString(); 
		 
		 
	}		 
	
	
	
	
	
	
	
	
	
	

}
