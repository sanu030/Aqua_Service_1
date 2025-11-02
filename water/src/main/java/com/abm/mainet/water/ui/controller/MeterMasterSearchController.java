package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.water.ui.model.MeterMasterSearchModel;

@Primary @Controller
@RequestMapping("/MeterMasterSearch.html")
public class MeterMasterSearchController extends AbstractFormController<MeterMasterSearchModel> {

	private static final Logger LOGGER = Logger.getLogger(MeterMasterSearchController.class);

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		MeterMasterSearchModel model = this.getModel();
		return new ModelAndView(MainetConstants.Water.METER_MASTER_SEARCH, MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(method = RequestMethod.POST, params = "getMeterDetail")
	public ModelAndView getMeterDetail(final HttpServletRequest httpServletRequest,
			@RequestParam("meterNo") String meterNo) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		MeterMasterSearchModel model = getModel();
		if (StringUtils.isNotEmpty(meterNo)) {
			if(!model.getMeterMasterDetails(meterNo)) {
				model.addValidationError(ApplicationSession.getInstance().getMessage(MainetConstants.Water.NO_RECORD_FOUND_MTR_NO));
			}
		}else {
			model.addValidationError(ApplicationSession.getInstance().getMessage(MainetConstants.Water.METER_NUMBER_EMPTY));
		}
		  return customResult(MainetConstants.Water.METER_MASTER_SEARCH_VALIDN);
	}
}
