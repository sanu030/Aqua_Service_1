package com.abm.mainet.water.ui.controller;


import java.text.SimpleDateFormat;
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
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.service.HelpDeskService;

import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.ui.model.NeftOnlineCollectionSummaryModel;

@Primary @Controller
@RequestMapping("/NeftOnlineCollectionSummary.html")
public class NeftOnlineCollectionSummaryController extends AbstractFormController<NeftOnlineCollectionSummaryModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		
		return index();
	}
	
	@RequestMapping(params = "GetNeftOnlineCollectionSummary", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForGetNeftOnlineCollectionSummarySheet(@RequestParam("trandate") Date trandate,
			  @RequestParam("modeOfPayment") String modeOfPayment, final HttpServletRequest request)
	{ 
		  sessionCleanup(request);
		  
		  final Long currentEmpId = UserSession.getCurrent().getEmployee().getEmpId();
		 
//	      SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
//	      String transDate = formatter.format(trandate);
//		  String todate = formatter.format(toDate);
		  String transDate = Utility.dateToString(trandate, "yyyy-MM-dd");
		  
		   if((modeOfPayment.compareTo("NEFT")==0) )
		   {
	       return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Neft_Collection_Summary.rptdesign&trandate="+transDate+ "&empId=" +currentEmpId.toString(); 
		   }   
		    else if ((modeOfPayment.compareTo("ONLINE")==0)) 
		   {
		   return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Online_Collection_Summary.rptdesign&trandate="+transDate+ "&empId=" +currentEmpId.toString(); 
		   }    
		   return null;
	} 
	
//	        return ServiceEndpoints.AQUA_BIRT_REPORT_URL
//			+ "=FinancialYearWiseDemand_GraphReport.rptdesign&__format=pdf&FromDate=" + fromdt + "&ToDate="
//			+ todt + "&EmpId=" + empId.toString();

}
