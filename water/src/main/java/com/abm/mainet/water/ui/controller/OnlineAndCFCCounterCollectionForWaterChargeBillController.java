package com.abm.mainet.water.ui.controller;


import java.text.SimpleDateFormat;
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

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.OnlineAndCFCCounterCollectionForWaterChargeBillModel;



@Primary
@Controller
@RequestMapping("/OnlineAndCFCCounterCollectionForWaterChargeBill.html")
public class OnlineAndCFCCounterCollectionForWaterChargeBillController  extends AbstractFormController<OnlineAndCFCCounterCollectionForWaterChargeBillModel> {

	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		
		
		OnlineAndCFCCounterCollectionForWaterChargeBillModel model = this.getModel();
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		model.setFinancialYrList(financialYear);
		
		
		return index();
	}
	
	
	
	@RequestMapping(params = "getOnlineAndCFCCounterCollectionForWaterChargeBill", method ={RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getOnlineAndCFCCounterCollectionForWaterChargeBill(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate,
			@RequestParam("toDate") Date toDate,
			@RequestParam("fyId") Long fyId) {

		sessionCleanup(httpServletRequest);
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String fromDate = formatter.format(frmDate);
		String toDate1 = formatter.format(toDate);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=New_online_and_cfc_collection_report.rptdesign&fromDate="
				+ fromDate + "&toDate=" + toDate1 + "&fyId=" + fyId + "&empId=" + empId;

	}	
}
