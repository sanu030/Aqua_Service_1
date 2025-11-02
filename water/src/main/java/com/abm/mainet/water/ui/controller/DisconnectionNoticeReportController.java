package com.abm.mainet.water.ui.controller;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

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
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NoticeReportService;
import com.abm.mainet.water.service.NoticeReportServiceImpl;
import com.abm.mainet.water.ui.model.DisconnectionNoticeModel;


@Primary @Controller
@RequestMapping("/DisconnectionNoticeReport.html")
public class DisconnectionNoticeReportController extends AbstractFormController<DisconnectionNoticeModel> {

	private String fileName;
	
	@Autowired
	private NoticeReportService noticeReportService;
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		
		return index();
	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getDisconnectionNotice")
	public ModelAndView getDisconnectionNotice(final HttpServletRequest httpServletRequest,@RequestParam("connectionNo") String connectionNo) {
		String path = null;
		ModelAndView mv = null;
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		  fileName = MainetConstants.DisconnectionNoticeReportJasperFiles.DISCONNECTION_NOTICE_REPORT.getColDescription();
		Map<String,String> oParms = new HashMap();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("CS_CCN", connectionNo);
			path =  noticeReportService.generateJasperReportPDF(outputStream, oParms, fileName);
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
