package com.abm.mainet.water.ui.controller;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.service.OldPlumberRenewalReportService;
import com.abm.mainet.water.ui.model.OldPlumberRenewalReportModel;


@Primary
@Controller
@RequestMapping("/OldPlumberRenewalReport.html")
public class OldPlumberRenewalReportController  extends AbstractFormController<OldPlumberRenewalReportModel> {

	
	@Autowired
	private OldPlumberRenewalReportService oldPlumberRenewalReportService;
	

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return index();
	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getPlumberReport")
	public ModelAndView getPlumberReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate,
			@RequestParam("plumLicNo") String plumLicNo) {

		String path = null;
		path = oldPlumberRenewalReportService.getPlumberReportDetails(frmDate, toDate, plumLicNo);

		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());

	}

}
