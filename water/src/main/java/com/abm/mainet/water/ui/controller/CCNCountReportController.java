package com.abm.mainet.water.ui.controller;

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
import com.abm.mainet.water.ui.model.CCNCountReportModel;

@Primary @Controller
@RequestMapping("/CCNCount.html")
public class CCNCountReportController extends AbstractFormController<CCNCountReportModel>{

	
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		return index();
	}
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetCCNCountReport")
	public @ResponseBody String GetCCNCountReport(final HttpServletRequest httpServletRequest,@RequestParam("reportType") String reportType) 
	{
		 sessionCleanup(httpServletRequest);
		
		 if((reportType.compareTo("FWCCN")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=BillFrequencyWiseCCNCount.rptdesign"; 
		 }
		 else if((reportType.compareTo("CWCCN")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=CategoryWiseCCNCount.rptdesign"; 
		 }
		 else if((reportType.compareTo("GCWCCN")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=GroupCategoryWiseCCNCount.rptdesign"; 
		 }
		 else if((reportType.compareTo("SWCCN")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=SectionwiseCCNCount.rptdesign"; 
		 }
		 else if((reportType.compareTo("TLCCN")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=TotalLiveCCNCount.rptdesign"; 
		 }
		 else if((reportType.compareTo("TPCCN")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=TotalPermanentCutoffCount.rptdesign"; 
		 }
		 else if((reportType.compareTo("TCCN")==0))                                                
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=TotalCCNCount.rptdesign"; 
		 }
		 else if((reportType.compareTo("ACCN")==0))                                                
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AMRCcnCounts.rptdesign"; 
		 }
		 else 
			return null;
			 
		

	}
}
