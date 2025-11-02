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
import com.abm.mainet.water.service.PlumberActiveReportService;
import com.abm.mainet.water.ui.model.PlumberActiveReportModel;
import com.abm.mainet.water.ui.model.PlumberReportModel;

@Primary
@Controller
@RequestMapping("/PlumberActiveReport.html")
public class PlumberActiveReportController extends AbstractFormController<PlumberActiveReportModel> {
	
	@Autowired
	private PlumberActiveReportService plumberActiveReportService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return index();
	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getPlumberReport")
	public ModelAndView getPlumberReport(final HttpServletRequest httpServletRequest
			 
			) {

		String path = null;
		path = plumberActiveReportService.getPlumberReportDetails();

		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());

	}

}
