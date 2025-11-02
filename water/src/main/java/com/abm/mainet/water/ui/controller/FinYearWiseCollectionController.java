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
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.FinYearWiseCollectionModel;

@Primary @Controller
@RequestMapping("/FinYearWiseCollection.html")
class FinYearWiseCollectionController extends AbstractFormController<FinYearWiseCollectionModel> 
{
	@Autowired
	private TbMrdataService tbMrdataService;	
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		FinYearWiseCollectionModel model = this.getModel();
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		return index();
	}
	
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetFinYearWiseCollectionReport")
	public @ResponseBody String GetFinYearWiseCollectionReport(final HttpServletRequest httpServletRequest,@RequestParam("reportType") String reportType,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate) 
	{
		 sessionCleanup(httpServletRequest);
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		 
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		  String fromdate = formatter.format(frmDate);
		  String todate = formatter.format(toDate);
		 	 
		 
		
		 if((reportType.compareTo("FYC")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=FinancialYearWiseCollection.rptdesign&empId="+empId.toString()+"&frmDate="+fromdate+"&toDate="+todate; 
		 }
		 else if((reportType.compareTo("CDIC")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=CDIWiseCollection.rptdesign&empId="+empId.toString()+"&frmDate="+fromdate+"&toDate="+todate; 
		 }
		 	 
		 return null;
			 
		

	}


}
