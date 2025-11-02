package com.abm.mainet.water.ui.controller;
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
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NoticeReportService;
import com.abm.mainet.water.ui.model.NoticeReportModel;

@Primary @Controller
@RequestMapping("/NoticeReport.html")
public class NoticeReportController extends AbstractFormController<NoticeReportModel> {
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
	private NoticeReportService noticeReportService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		
		return index();
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getNotice")
	public ModelAndView getNotice(final HttpServletRequest httpServletRequest) {
		
		return customResult("NoticeReport");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getNoticePermCutoff")
	public ModelAndView getNoticePermCutoff(final HttpServletRequest httpServletRequest) {
		
		return customResult("NoticePermCutoff");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getNoticeOutstanding")
	public ModelAndView getNoticeOutstanding(final HttpServletRequest httpServletRequest) {
		
		return customResult("NoticeOutstanding");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getPriorBillRegister")
	public ModelAndView getPriorBillRegisterReport(final HttpServletRequest httpServletRequest) {
		
		return customResult("PriorBillRegister");
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getElectronicMeterReading")
	public ModelAndView getElectronicMeterReading(final HttpServletRequest httpServletRequest) {
		
		return customResult("ElectronicMeterReading");
	}

	
	
	@RequestMapping(method = RequestMethod.GET, params = "getNoticeReport")
	public ModelAndView getNoticeReport(final HttpServletRequest httpServletRequest,
			@RequestParam("connectionNo") String connectionNo , @RequestParam("reportType") String reportType ) {
		String path = null;
		ModelAndView mv = null;
			path = noticeReportService.getNoticeReportDetails(connectionNo,reportType);
			this.getModel().setFilePath(path);
			mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
		return mv;

	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getNoticePermCutoffReport")
	public ModelAndView getNoticePermCutoffReport(final HttpServletRequest httpServletRequest,
			@RequestParam("connectionNo") String connectionNo ,  @RequestParam("reportType") String reportType) {
		String path = null;
		ModelAndView mv = null;
			path = noticeReportService.getNoticeReportDetails(connectionNo,reportType);
			this.getModel().setFilePath(path);
			mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
		return mv;

	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getNoticeOutstandingReport")
	public ModelAndView getNoticeOutstandingReport(final HttpServletRequest httpServletRequest,
			@RequestParam("connectionNo") String connectionNo ,  @RequestParam("reportType") String reportType) {
		String path = null;
		ModelAndView mv = null;
			path = noticeReportService.getNoticeReportDetails(connectionNo,reportType);
			this.getModel().setFilePath(path);
			mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
		return mv;

	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getPriorBillRegisterReport")
	public ModelAndView getPriorBillRegisterReport(final HttpServletRequest httpServletRequest,
			@RequestParam("connectionNo") String connectionNo ,  @RequestParam("reportType") String reportType) {
		String path = null;
		ModelAndView mv = null;
		 final long empId = UserSession.getCurrent().getEmployee().getEmpId(); 
			path = noticeReportService.getPriorBillRegisterReportDetails(connectionNo,reportType,empId);
			this.getModel().setFilePath(path);
			mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
		return mv;

	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getElectronicMeterReadingReport")
	public ModelAndView getElectronicMeterReadingReport(final HttpServletRequest httpServletRequest,
			@RequestParam("connectionNo") String connectionNo ,  @RequestParam("reportType") String reportType) {
		String path = null;
		ModelAndView mv = null;
		 final long empId = UserSession.getCurrent().getEmployee().getEmpId(); 
			path = noticeReportService.getNoticeReportDetails(connectionNo,reportType);
			this.getModel().setFilePath(path);
			mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
		return mv;

	}
	
	@RequestMapping(method = RequestMethod.POST, params = "validateConnection")
	public @ResponseBody boolean validateConnection(final HttpServletRequest httpServletRequest,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			TbWtCsmrInfoDTO csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			if (csmrDto != null) {
				return true;
			}
		}
		return false;
	}

}
