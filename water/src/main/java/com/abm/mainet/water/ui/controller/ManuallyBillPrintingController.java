package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.water.ui.model.ManuallyBillPrintingModel;


@Controller
@RequestMapping("/ManuallyBillPrinting.html")
public class ManuallyBillPrintingController  extends AbstractFormController<ManuallyBillPrintingModel>{
	
	  @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	    public ModelAndView index(final HttpServletRequest httpServletRequest) {
	        sessionCleanup(httpServletRequest);
	        ManuallyBillPrintingModel model = this.getModel();
	        return new ModelAndView(MainetConstants.Water.MANUALLY_BILL_PRINTING, MainetConstants.FORM_NAME, model);
	    }
	
		
		@RequestMapping(params = "saveform", method = RequestMethod.POST)
		public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
			 JsonViewObject respObj = null;
			try {
				bindModel(httpServletRequest);
				final ManuallyBillPrintingModel model = getModel();
				if (model.saveForm()) {
					  respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage("water.manualBillPrintSucessMsg"));
				}else {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance().getMessage("water.noManualBillPrint"));
				}
			} catch (final Exception ex) {
				throw new FrameworkException("Sorry,Error Occured While Printing Manually Bills", ex);
			}
			 return jsonResult(respObj);
		}
		
	  

}
