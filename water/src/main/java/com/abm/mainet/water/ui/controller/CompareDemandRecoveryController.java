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
import com.abm.mainet.water.service.CompareDemandRecoveryService;
import com.abm.mainet.water.ui.model.CompareDemandRecoveryModel;


@Primary @Controller
@RequestMapping("CompareDemandRecovery.html")
public class CompareDemandRecoveryController extends AbstractFormController<CompareDemandRecoveryModel> {
	
	@Autowired
	private CompareDemandRecoveryService compareDemandRecoveryService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return index();
	}
	
	@RequestMapping( params = "getRecoveryDemand",method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getGroupcatwiseDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam(value ="frmDate", required = false) Date frmDate, 
			@RequestParam(value ="toDate", required = false) Date toDate, 
			@RequestParam("report_type") String report_type,
			@RequestParam(value ="l_frmDate", required = false) Date l_frmDate,
			@RequestParam(value ="l_todate", required = false) Date l_todate) {
		
		sessionCleanup(httpServletRequest);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
		  String fromdate = "";		  
		  String todate = "";
		  String lfromDate="";
		  String ltoDate="";
		  
		  if(frmDate!=null)
		   fromdate = formatter.format(frmDate);
		  if(toDate!=null)
		   todate = formatter.format(toDate);
		  if(l_frmDate!=null)
		   lfromDate=formatter.format(l_frmDate);
		  if(l_todate!=null)
		   ltoDate=formatter.format(l_todate);
		  
		  if((report_type.compareTo("CDRR")==0))
		  {
				return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=compareDemandRecovery.rptdesign&fromDate="+fromdate+"&toDate="+todate; 
		  }
				else if((report_type.compareTo("WWSC")==0)) {
					return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Wardwise_Water_Supply_Count.rptdesign"; 
				}
				else {
					return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Comparative_Dem_Rec.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&lfromDate="+lfromDate+"&ltoDate="+ltoDate;  
				}
		  
		 
			   
		
	}
	
	
	

}
