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
import com.abm.mainet.water.service.FinYearwiseDemandService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.AllWardsRateChargeWiseReportModel;

@Controller @Primary
@RequestMapping("/AllWardsRateChargeReports.html")
public class AllWardsRateChargeWiseReportController extends AbstractFormController<AllWardsRateChargeWiseReportModel>{
	
	@Autowired
	private FinYearwiseDemandService FinYearwiseDemandService;
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) 
	{
		sessionCleanup(httpServletRequest);
		AllWardsRateChargeWiseReportModel model = this.getModel();
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		return index();
	}
	
	
	@RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "GetAllWardsRateChargeReports")
	public @ResponseBody String GetAllWardsRateChargeReport(final HttpServletRequest httpServletRequest,@RequestParam("reportType") String reportType,@RequestParam("frmDate") Date frmDate,@RequestParam("toDate") Date toDate) 
	{
		 sessionCleanup(httpServletRequest);
		 
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		 String fromdate = formatter.format(frmDate);
		 String todate = formatter.format(toDate);
		 final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		 
		 
		
		 if((reportType.compareTo("AWRD")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWards_Rate_Charge_wise_Demand.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AWRC")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWards_Rate_Charge_wise_Collection.rptdesign&fromDate="+fromdate+"&toDate="+todate+"&empId="+empId.toString(); 
		 }
		 else if((reportType.compareTo("AWRO")==0))
		 {
		 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=AllWards_Rate_Charge_wise_Outstanding.rptdesign&empId="+empId.toString(); 
		 }
		 
		 return null;
			 
		

	}
	
	

}
