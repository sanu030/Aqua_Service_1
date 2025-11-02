package com.abm.mainet.water.ui.controller;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.HelpDeskKycModel;

@Controller
@RequestMapping("/HelpDeskKyc.html")
public class HelpDeskKycController extends AbstractFormController<HelpDeskKycModel> {

	private static final Logger LOGGER = Logger.getLogger(HelpDeskKycController.class);

	@Autowired
	private HelpDeskService helpDeskService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		HelpDeskKycModel model = this.getModel();
		model.setFlag(MainetConstants.FlagN);
		return new ModelAndView(MainetConstants.Water.HELP_DESK_KYC, MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(method = RequestMethod.POST, params = "getCcnDataByBinderNumber")
	public ModelAndView getCcnDataByBinderNumber(final HttpServletRequest httpServletRequest,
			@RequestParam("binderNumber") Long binderNumber) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		HelpDeskKycModel model = getModel();

		Long locId=UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		List<TbWtCsmrInfoDTO> csmrInfoList = helpDeskService.fetchConnectionDetailsByBinderNumber(binderNumber,locId);
		if (csmrInfoList != null && !csmrInfoList.isEmpty()) {
			model.setConnMasList(csmrInfoList);
			model.setFlag(MainetConstants.FlagY);
		} else {
			model.setFlag(MainetConstants.FlagN);
			model.addValidationError(ApplicationSession.getInstance().getMessage("No Record Found!!!"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView(MainetConstants.Water.HELP_DESK_KYC_VALIDN, MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

}
