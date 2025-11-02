package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.PriorTo2001BillEditDetailService;
import com.abm.mainet.water.ui.model.CollectionPriorTo2001Model;

@Primary @Controller
@RequestMapping("/CollectionPriorTo2001.html")
public class CollectionPriorTo2001Controller extends AbstractFormController<CollectionPriorTo2001Model> {

    @Autowired
    private HelpDeskService helpDeskService;
    
    @Autowired
	private PriorTo2001BillEditDetailService priorTo2001BillEditDetailService;


    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        final CollectionPriorTo2001Model model = getModel();
        model.setHideFlag(MainetConstants.FlagY);
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachWaterBillPayment")
    public ModelAndView searchWaterBillRecords(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().bind(httpServletRequest);
        final CollectionPriorTo2001Model model = getModel();
        
        if (priorTo2001BillEditDetailService.getBillAprvStatus(model.getCcnNumber())) {
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.prior2001.pending"));
		}
        
        // int count = getModel().getBindingResult().getErrorCount();
        model.setHideFlag(MainetConstants.FlagY);
        model.getBillPaymentData();
        ModelAndView mv = null;
        if (!model.hasValidationErrors()) {
            mv = new ModelAndView("serachBillData", MainetConstants.FORM_NAME, getModel());
        } else {
            mv = new ModelAndView("AddValidationDiv", MainetConstants.FORM_NAME, getModel());
        }
        // Defect #12031
        // TO show Validation Messages on screen
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "redirectToView")
    public ModelAndView getResponeAttribute(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final CollectionPriorTo2001Model model = getModel();

        ModelAndView mv = null;
        mv = new ModelAndView("ResponseAfterPayment", MainetConstants.FORM_NAME, model);
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(params = "callReceiptForPrint", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView printRegularBill(final HttpServletRequest request, @RequestParam("id") final String recptId) {
        bindModel(request);
        final CollectionPriorTo2001Model model = getModel();
        /*
         * if (model.getRcptId().size() == 0) { model.addValidationError("No Receipt Found To Print"); return
         * customResult("PosResponseAfterPayment"); }
         */
        String path = null;
        if(recptId!=null) {
    		path = helpDeskService.getDuplicateReceiptDetails(recptId.toString(), MainetConstants.FlagY,null,MainetConstants.FlagR,MainetConstants.FlagR);
    		}
        
      
        this.getModel().setFilePath(path);

        return new ModelAndView("receptViewPriorTo2001", MainetConstants.FORM_NAME, model);
    }
}
