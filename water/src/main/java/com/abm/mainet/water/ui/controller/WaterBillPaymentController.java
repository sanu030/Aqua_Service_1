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
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.WaterBillPaymentModel;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Controller
@RequestMapping("/WaterBillPayment.html")
public class WaterBillPaymentController extends AbstractFormController<WaterBillPaymentModel> {

    @Autowired
    private HelpDeskService helpDeskService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachWaterBillPayment")
    public ModelAndView searchWaterBillRecords(final HttpServletRequest httpServletRequest) {
        // sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        final WaterBillPaymentModel model = getModel();
        model.getBillPaymentData();

        ModelAndView mv = null;
        /*
         * mv = mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
         */

        if (model.hasValidationErrors()) {
            mv = new ModelAndView("WaterCommonBillPayment", MainetConstants.FORM_NAME, getModel());
        } else {
            mv = new ModelAndView("serachBillPayment", MainetConstants.FORM_NAME, getModel());
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    /*
     * @RequestMapping(method = RequestMethod.GET, params = "payAfterTransaction") public ModelAndView
     * searchPayParameters(@ModelAttribute("payRequestDTO") final PaymentRequestDTO paymentRequestDTO, final HttpServletRequest
     * httpServletRequest) { bindModel(httpServletRequest); final WaterBillPaymentModel model = getModel();
     * model.setTxnId(paymentRequestDTO.getTxnid()); model.getPgBankList(); ModelAndView mv = null; mv = new
     * ModelAndView("redirectTranAftrPay", MainetConstants.FORM_NAME, getModel());
     * mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel()); return mv; }
     */

    /*
     * @RequestMapping(method = RequestMethod.GET, params = "posResponseResult") public ModelAndView
     * getResponeAttribute(@ModelAttribute("posResponse") String posResponse,
     * @ModelAttribute("posRequest") String posRequest, final HttpServletRequest httpServletRequest) {
     * bindModel(httpServletRequest); final WaterBillPaymentModel model = getModel(); Object[] castResponse =
     * posResponse.split(MainetConstants.operator.COMMA); if (castResponse[3] != null) { Long responseCode =
     * Long.valueOf(castResponse[3].toString()); if (responseCode == 0l) { model.castPosResponseAfterPayment(posResponse,
     * posRequest); model.saveForm(); } else { model.setTranFailure(MainetConstants.WebServiceStatus.FAIL); } } ModelAndView mv =
     * null; mv = new ModelAndView("PosResponseAfterPayment", MainetConstants.FORM_NAME, getModel());
     * mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel()); return mv; }
     */

    @RequestMapping(method = RequestMethod.POST, params = "waterBillPayment")
    public ModelAndView searchBillRecords(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        ModelAndView mv = null;
        mv = new ModelAndView("serachWaterBillPayment", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(params = "PrintReciptForPaidBills", method = RequestMethod.POST)
    public ModelAndView viewAfterTransactionSuccess(final HttpServletRequest request) {
        bindModel(request);
        final WaterBillPaymentModel model = getModel();
        // String path = helpDeskService.getDuplicateReceiptDetails(model.getRcptId());
        // this.getModel().setFilePath(path);
        return new ModelAndView("PosResponseAfterPayment", MainetConstants.FORM_NAME, model);
    }

    // Receipt Printing
    @RequestMapping(params = "callReceiptForPrint", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView printRegularBill(final HttpServletRequest request, @RequestParam("id") final String recptId) {
        bindModel(request);
        final WaterBillPaymentModel model = getModel();
        /*
         * if (model.getRcptId().size() == 0) { model.addValidationError("No Receipt Found To Print"); return
         * customResult("PosResponseAfterPayment"); }
         */
        String path = helpDeskService.getDuplicateReceiptDetails(recptId, null,null,null,null);
        this.getModel().setFilePath(path);

        return new ModelAndView("ReceiptView", MainetConstants.FORM_NAME, model);
    }

    /*
     * @RequestMapping(method = RequestMethod.GET, params = "tranAfterResponse") public String getresponsePerameters(final
     * HttpServletRequest httpServletRequest,
     * @RequestParam("response") String posResponse, @RequestParam("P1") String posRequest) { bindModel(httpServletRequest); final
     * WaterBillPaymentModel model = getModel(); model.castPosResponseAfterPayment(posResponse, posRequest); model.saveForm();
     * model.saveForm(); ModelAndView mv = null; mv = new ModelAndView("serachBillPayment", MainetConstants.FORM_NAME,
     * getModel()); mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel()); return mv; return
     * "redirect:AdminHome.html?"; }
     */
}
