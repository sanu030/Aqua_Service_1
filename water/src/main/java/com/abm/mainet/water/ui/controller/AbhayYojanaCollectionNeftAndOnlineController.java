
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
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.AbhayYojanaCollectionNeftAndOnlineModel;
import com.abm.mainet.water.ui.model.AbhayYojanaCollectionReportModel;


@Primary @Controller
@RequestMapping("/AbhayYojanaCollectionNeftAndOnline.html")
public class AbhayYojanaCollectionNeftAndOnlineController extends AbstractFormController<AbhayYojanaCollectionNeftAndOnlineModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		
		return index();
	}
	
	
	@RequestMapping(params = "GetAbhayYojanaCollectionNeftAndOnline", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForGetAbhayYojanaCollectionSheet(@RequestParam("frmDate") Date frmDate,@RequestParam("toDate") Date toDate,
			  @RequestParam("modeOfPayment") String modeOfPayment, final HttpServletRequest request)
	{ 
		  sessionCleanup(request);
		 
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(frmDate);
		  String todate = formatter.format(toDate);
	
		  
		   if((modeOfPayment.compareTo("NEFT")==0) )
		   {
	       return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AbhayYojanaCollectionNeft.rptdesign&fromDate="+fromdate+"&toDate="+todate; 
		   }   
		    else if ((modeOfPayment.compareTo("ONLINE")==0)) 
		   {
		   return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AbhayYojanaCollectionOnline.rptdesign&fromDate="+fromdate+"&toDate="+todate; 
		   }    
		   return null;
	} 
	
	
	

	
	

}
