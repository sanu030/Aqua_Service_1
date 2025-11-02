package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.ui.model.NatNapReportModel;

@Primary @Controller
@RequestMapping("/NatNapReport.html")
public class NatNapReportController extends AbstractFormController<NatNapReportModel> 
{
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		return index();
	}
	
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetNatNapReport")
	public @ResponseBody String GetNatNapReport(final HttpServletRequest httpServletRequest) 
	{
		 sessionCleanup(httpServletRequest);
		
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=NAT_NAP.rptdesign"; 
		

	}

}
