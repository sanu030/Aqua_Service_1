package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.ui.model.DemandCsvModel;

@Primary
@Controller
@RequestMapping("/DemandCSV.html")
public class DemandCsvController extends AbstractFormController<DemandCsvModel> {
	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private ILocationMasService iLocationMasService;

	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {

		return index();

	}

	@RequestMapping(method = RequestMethod.POST, params = "getDemandAdjustment")
	public ModelAndView getDemandAdjustment(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("DemandAdjustment");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getDemandCrDr")
	public ModelAndView getDemandCrDr(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("DemandCrDr");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getCollection")
	public ModelAndView getCollection(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);

		return customResult("Collection");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getDemandCsv")
	public ModelAndView getDemandCsv(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("DemandCsv");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getForfeitureCsv")
	public ModelAndView getForfeitureCsv(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);

		/*
		 * DemandCsvModel model = this.getModel(); final Long orgId =
		 * UserSession.getCurrent().getOrganisation().getOrgid(); final Long deptId =
		 * departmentService.getDepartmentIdByDeptCode(MainetConstants.
		 * WATER_DEPARTMENT_CODE, MainetConstants.STATUS.ACTIVE); final
		 * List<TbLocationMas> locationList =
		 * iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId); if
		 * (locationList != null && !locationList.isEmpty()) { model.setLocation(new
		 * ArrayList<>()); locationList.forEach(loc -> { LookUp locDto = new LookUp();
		 * locDto.setLookUpId(loc.getLocId());
		 * locDto.setDescLangFirst(loc.getLocNameEng());
		 * locDto.setDescLangSecond(loc.getLocNameReg());
		 * locDto.setLookUpCode(loc.getLocId().toString());
		 * model.getLocation().add(locDto); }); }
		 */

		return customResult("ForfeitureAdjustment");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getDisCheque")
	public ModelAndView getDisCheque(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("DisChequeCsv");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getRefund")
	public ModelAndView getRefund(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("RefundCsv");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getPriorCollection")
	public ModelAndView getPriorCollection(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("PriorCollection");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getNeft")
	public ModelAndView getNeft(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("NEFT");
	}

	@RequestMapping(method = RequestMethod.POST, params = "getOnlinePayment")
	public ModelAndView getOnlinePayment(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("OnlinePayment");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getPriorBillCollection")
	public ModelAndView getPriorBillCollection(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("PriorBillCollection");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getPriorDishonouredCheque")
	public ModelAndView getPriorDishonouredCheque(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("PriorDishonouredCheque");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getBackChargeCSV")
	public ModelAndView getBackChargeCSV(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("BackChargeCSV");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getExcessAdjustmentCSV")
	public ModelAndView getExcessAdjustmentCSV(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("ExcessAdjustmentCSV");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getDRCSV")
	public ModelAndView getDRCSV(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("DRCSV");
	}	
	
	@RequestMapping(method = RequestMethod.POST, params = "getCRCSV")
	public ModelAndView getCRCSV(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("CRCSV");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "get_Dispute_Amount_Adjustment_CSV")
	public ModelAndView get_Dispute_Amount_Adjustment_CSV(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult("DisputeAmountAdjustmentCSV");
	}
	
	
	@RequestMapping(method = RequestMethod.POST, params = "getbbpsCollection")
	public ModelAndView getbbpsCollection(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);

		return customResult("BBPSCollection");
	}
	
	
	

	@RequestMapping(params = "GetDemandReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDemandCSVReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Demand.rptdesign&__document=uaquademd" + billdate2
				+ "001&billDate=" + billdate1;

	}

	@RequestMapping(params = "GetDemandAdjustmentReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDemandAdjustmentCSVReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);
        
		String locId1 = locId.toString();
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Demand_Adjustment.rptdesign&__document=uaquaadj" + locArea
				+ billdate2 + "001&billDate=" + billdate1;

	}

	@RequestMapping(params = "GetDemandCrDrReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDemandCrDrReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, @RequestParam("billdateTo") Date billdateTo,
			final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);
		String billdate2 = formatter.format(billdateTo);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate3 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=CR_CSV.rptdesign&__document=uaquacrdr" + billdate3
				+ "001&fromDate=" + billdate1 + "&toDate=" + billdate2;

	}

	@RequestMapping(params = "GetCollectionReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewCollectionReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);
		String locArea = "";
		final Long locId = UserSession.getCurrent().getLoggedLocId();
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Collection_CSV.rptdesign&__document=uaquacoll" + locArea
				+ billdate2 + "001&billDate=" + billdate1 + "&locId=" + locId1;

	}

	@RequestMapping(params = "GetForfeitureReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForfeitureReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		final Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);
		String locId11 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=ForfeitureAdjustmentCSV.rptdesign&__document=uaquaforf"
				+ locArea + billdate2 + "001&billDate=" + billdate1 + "&LOCID=" + locId11;

	}

	@RequestMapping(params = "GetDisChequeReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForDisChequeReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Dis_cheque.rptdesign&__document=uaquadcq" + locArea + billdate2
				+ "001&billDate=" + billdate1 + "&locId=" + locId1;

	}

	@RequestMapping(params = "GetRefundCsvReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForGetRefundCsvReportReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();
			
		String locId1 = locId.toString();
		
		
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Refund_Csv.rptdesign&__document=uaquaref" + locArea + billdate2
				+ "001&billDate=" + billdate1+ "&locId=" + locId1;

	}

	@RequestMapping(params = "GetPriorCollectionCsvReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForGetPriorCollectionReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Prior_Collection_Csv.rptdesign&__document=uaquacollprior"
				+ locArea + billdate2 + "001&billDate=" + billdate1 + "&locId=" + locId1;

	}

	@RequestMapping(params = "GetNeftCsvReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForGetNeftCsvReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=NEFT_CSV.rptdesign&__document=uaquacollNEFT" + billdate2
				+ "001&billDate=" + billdate1;

	}

	@RequestMapping(params = "GetOnlinePaymentCsvReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForGetOnlinePaymentCsvReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);

		String locArea = "";
		final Long locId = UserSession.getCurrent().getLoggedLocId();
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Online_Payment_CSV.rptdesign&__document=uaquacollBM"
				+ billdate2 + "001&billDate=" + billdate1;

	}
	
	@RequestMapping(params = "GetPriorBillCollectionCsvReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForGetPriorBillCollectionCsvReportSheet(@RequestParam("billdate") Date billdate,
			 final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Prior_Bill_Collection_Csv.rptdesign&__document=uaquacollprior"
				+ locArea + billdate2 + "001&billDate=" + billdate1 + "&locId=" + locId1;

	}
	
	@RequestMapping(params = "GetPriorDishonoredChequeCsvReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForGetPriorDishonouredChequeCsvReportSheet(@RequestParam("billdate") Date billdate,
			 final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Prior_Dishonoured_Cheque_Csv.rptdesign&__document=uaquadcqprior"
				+ locArea + billdate2 + "001&billDate=" + billdate1 + "&locId=" + locId1;

	}
	
	@RequestMapping(params = "GetBackChargeCSV", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForGetBackChargeCSVReportSheet(@RequestParam("billdate") Date billdate,
			 final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);
		
		/*String billdate1 = Utility.dateToString(billdate, "yyyy-MM-dd");*/

		Long locId = UserSession.getCurrent().getLoggedLocId();
		String locArea = "";
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		String locId1 = locId.toString();

	    Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);


		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=BackChargeCSV.rptdesign&__document=uaquacollBM"
				+ billdate2 + "001&billDate=" + billdate1+ "&locId=" + locId1;

		
		
		//return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=BackChargeCSV.rptdesign&__document=uaquadcqBM20201018001&billDate=" + billdate1 + "&locId=" + locId1;
		//return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=BackChargeCSV.rptdesign&__document=uaquadcqBM20201018001.CSV&locId=" + locId1 + "&billDate=" + billdate1 + "&locId=" + locId1;

	}
	
	@RequestMapping(params = "getExcessAdjustmentCSVReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewForgetExcessAdjustmentCSVSheet(@RequestParam("billdate") Date billdate,
			 final HttpServletRequest request) {
		sessionCleanup(request);

		String locArea = "";
		final Long locId = UserSession.getCurrent().getLoggedLocId();
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();
		
		String locId1 = locId.toString();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Excess_Adjustment_Report.rptdesign&__document=uaquarefHO"
				 + billdate2 + "001&billDate=" + billdate1 + "&locId=" + locId1;

		
		// return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Excess_Adjustment_Report.rptdesign&__document=uaquaexcl20210331001&billDate=" + billdate1 + "&locId=" + locId1;

	}

	/*@RequestMapping(params = "GetCR_CSVReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewCR_CSVReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);
		String locArea = "";
		final Long locId = UserSession.getCurrent().getLoggedLocId();
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=CR_CSV.rptdesign&__document=uaquacoll" + locArea
				+ billdate2 + "001&billDate=" + billdate1;

	}*/
	
	/*@RequestMapping(params = "GetDR_CSVReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDR_CSVReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);
		String locArea = "";
		final Long locId = UserSession.getCurrent().getLoggedLocId();
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=DR_CSV.rptdesign&__document=uaquacoll" + locArea
				+ billdate2 + "001&billDate=" + billdate1;
	}*/
	
	@RequestMapping(params = "GetDR_CSVReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDR_CSVReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, @RequestParam("billdateTo") Date billdateTo,
			final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);
		String billdate2 = formatter.format(billdateTo);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate3 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=DR_CSV.rptdesign&__document=uaquacrdr" + billdate3
				+ "020&fromDate=" + billdate1 + "&toDate=" + billdate2;

	}
	
	@RequestMapping(params = "GetDisputeAmountAdjustmentCSV", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDisputeAmountAdjustmentCSVSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, @RequestParam("billdateTo") Date billdateTo,
			final HttpServletRequest request) {
		sessionCleanup(request);

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);
		String billdate2 = formatter.format(billdateTo);

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate3 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Dispute_Amount_Adjustment_CSV.rptdesign&__document=uaquadispue" + billdate3
				+ "001&fromDate=" + billdate1 + "&toDate=" + billdate2;

	}
	
	
	
	
	
	
	@RequestMapping(params = "GetbbpsCollectionReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewbbpsCollectionReportSheet(@RequestParam("billdate") Date billdate,
			@RequestParam("reportType") String reportType, final HttpServletRequest request) {
		sessionCleanup(request);
		String locArea = "";
		final Long locId = UserSession.getCurrent().getLoggedLocId();
		TbLocationMas entity = iLocationMasService.findById(locId);
		if (entity.getLocArea() != null)

			locArea = entity.getLocArea();

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String billdate1 = formatter.format(billdate);

		String locId1 = locId.toString();

		Calendar cal = Calendar.getInstance();
		cal.setTime(billdate);
		cal.add(Calendar.DAY_OF_YEAR, 1); // <--
		Date tomorrow = cal.getTime();
		formatter = new SimpleDateFormat("yyyyMMdd");
		String billdate2 = formatter.format(tomorrow);

		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Bbps_Online_Collection_CSV.rptdesign&__document=uaquacoll" + locArea
				+ billdate2 + "001&billDate=" + billdate1 + "&locId=" + locId1;

	}
	
	
}
