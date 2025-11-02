package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.ui.model.BulletinBoardModel;

import com.abm.mainet.water.ui.model.PaymentGateWayReconcillationModel;

@Primary
@Controller
@RequestMapping("/PaymentGateWayReconcillationCsv.html")
public class PaymentGateWayReconcillationCsvController
		extends AbstractFormController<PaymentGateWayReconcillationModel> {

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		this.bindModel(httpServletRequest);

		ModelAndView mv = null;
		mv = new ModelAndView("PaymentGateWayReconcillationCsv", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	@RequestMapping(params = "savePaymentGateWayCsvData", method = RequestMethod.POST)
	public ModelAndView saveFormEdit(final HttpServletRequest httpServletRequest) {
		try {
			bindModel(httpServletRequest);
			final PaymentGateWayReconcillationModel model = getModel();
			if (model.savePaymentGateWayCsvData()) {
				return jsonResult(JsonViewObject.successResult(getApplicationSession()
						.getMessage(" Payment GateWay Reconcillation Data  Saved Successfully!!")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured During Saved Payment GateWay Reconcillation Data.", ex);
		}
		return defaultMyResult();
	}

}
