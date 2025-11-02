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

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.CollectionCsvDisputeCrDrModel;


@Primary @Controller
@RequestMapping("/CollectionCsvDisputeCrDr.html")
public class CollectionCsvDisputeCrDrController extends AbstractFormController<CollectionCsvDisputeCrDrModel>
{
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		CollectionCsvDisputeCrDrModel model = this.getModel();
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		
		return index();
	}
	
	 @RequestMapping(params = "GetCollectionCsvDisputeCrDr", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForCollectionCsvDisputeCrDr(@RequestParam("frmDate") Date frmDate,@RequestParam("toDate") Date toDate,
			  final HttpServletRequest request) { 
		  sessionCleanup(request);
		  
		  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);
	  
	 
	  
		  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Collection_CSV_Debit _Credit_Disputed_Bills.rptdesign&fromDate="+fromDate+"&toDate="+toDate1 ; 
	  
   } 
	
	
	
	

}
