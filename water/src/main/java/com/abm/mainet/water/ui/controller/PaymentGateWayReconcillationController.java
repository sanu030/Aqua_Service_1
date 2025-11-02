package com.abm.mainet.water.ui.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.service.PaymentGateWayReconcillationService;
import com.abm.mainet.water.ui.model.PaymentGateWayReconcillationModel;

@Primary
@Controller
@RequestMapping("/PaymentGateWayReconcillation.html")
public class PaymentGateWayReconcillationController extends AbstractFormController<PaymentGateWayReconcillationModel> {
	@Autowired
	PaymentGateWayReconcillationService paymentGateWayReconcillationService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest request) {
		sessionCleanup(request);
		bindModel(request);
		PaymentGateWayReconcillationModel model = this.getModel();
		// final UserSession session = UserSession.getCurrent();
		List<LookUp> pgBankDetailList = paymentGateWayReconcillationService.getPgbankDetails();
 
		model.setBankList(pgBankDetailList);

		ModelAndView mv = null;
		mv = new ModelAndView("PaymentGateWay", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;

	}
	
}
