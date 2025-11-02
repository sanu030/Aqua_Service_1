package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Primary @Controller
@RequestMapping("/PosResponseAfterPayment.html")
public class PosResponseAfterPaymentController {

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public String index(final HttpServletRequest request, @RequestParam("response") String posResponse,
            @RequestParam("P1") String posRequest, final RedirectAttributes redirectAttributes) {

        redirectAttributes.addFlashAttribute("posResponse",
                posResponse);
        redirectAttributes.addFlashAttribute("posRequest",
                posRequest);
        String ulr = (String) request.getSession().getAttribute("URL");
        /*
         * Object[] castResponse = posResponse.split(MainetConstants.operator.COMMA); if (castResponse[3] != null) { Long
         * responseCode = Long.valueOf(castResponse[3].toString()); if (responseCode == 0l) {
         * model.castPosResponseAfterPayment(posResponse, posRequest); model.saveForm(); } else {
         * model.setTranFailure(MainetConstants.WebServiceStatus.FAIL); } }
         */

        return "redirect:" + ulr + "?posResponseResult";
    }

}
