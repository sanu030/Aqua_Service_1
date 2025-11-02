package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.SlumFPLetterModel;

@Primary @Controller
@RequestMapping("/SlumFPLetters.html")
public class SlumFPLetterController extends AbstractFormController<SlumFPLetterModel> {

	private static final Logger LOGGER = Logger.getLogger(SlumFPLetterController.class);

	@Autowired
	private WaterCommonService waterService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest,@RequestParam("idnId") Long idnId) {
		sessionCleanup(httpServletRequest);
		SlumFPLetterModel model = this.getModel();
		model.getfpLetterDto().setIdnId(idnId);
		return new ModelAndView(MainetConstants.Water.SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		try {
			bindModel(httpServletRequest);
			final SlumFPLetterModel model = getModel();
			if (model.saveForm()) {
				return jsonResult(JsonViewObject
						.successResult(getApplicationSession().getMessage("FP-Letter Data Saved Successfully.")));
			}
		} catch (final Exception ex) {
			LOGGER.error("Sorry,Error Occured during Saved FP-Letter Data.");
			throw new FrameworkException("Sorry,Error Occured during Saved FP-Letter Data.", ex);
		}
		return defaultMyResult();
	}

	@RequestMapping(method = RequestMethod.GET, params = "generateFPLetter")
	public ModelAndView generateFPLetter(final HttpServletRequest httpServletRequest,
			@RequestParam("idnId") Long idnId,@RequestParam(value = "sendSms", required = false) boolean sendSms) {
		bindModel(httpServletRequest);
		Long orgId=UserSession.getCurrent().getOrganisation().getOrgid();
		Integer langId=UserSession.getCurrent().getLanguageId();
		String path = null;
		path = waterService.printLetter(idnId, MainetConstants.Water.FP_LETTER,orgId,langId,UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname(),UserSession.getCurrent().getEmployee().getEmpId(),sendSms);
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}
}
