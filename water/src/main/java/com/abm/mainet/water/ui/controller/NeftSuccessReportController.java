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
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.LocWiseOutstandingModel;
import com.abm.mainet.water.ui.model.NeftSuccessReportModel;

@Primary @Controller
@RequestMapping("/NeftSuccessReport.html")
public class NeftSuccessReportController extends AbstractFormController<NeftSuccessReportModel> 

{
	
	@Autowired
	private DepartmentService  departmentService;
	
	
	

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return index();
	}

	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "getNeftReport")
	public @ResponseBody String getLocWiseOutstandingReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date fromDate,@RequestParam("toDate") Date toDate) 
	{
		 sessionCleanup(httpServletRequest);
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		 String fromdate = formatter.format(fromDate);
		 String todate = formatter.format(toDate);
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Neft_Collection_Success.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&empId="+empId; 
		

	}

	
	

}
