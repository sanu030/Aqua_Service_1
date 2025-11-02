package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.WaterBillPaymentModel;

@Primary @Controller
@RequestMapping("/BillPayment.html")
public class BillPaymentController extends AbstractFormController<WaterBillPaymentModel> {

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachBillPaymentType")
    public String getWaterSupplyZone(final HttpServletRequest request) {
        bindModel(request);
        String nv = "";
        WaterBillPaymentModel model = getModel();
        String lookUpDesc = "";
        Organisation organisation = UserSession.getCurrent().getOrganisation();
        if (model.getCollectionType() != null && model.getCollectionType() != 0) {
            lookUpDesc = CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCollectionType(), organisation)
                    .getLookUpCode();

            if (lookUpDesc.equals("RB")) {
                nv = "redirect:WaterBillPayment.html";
            } else if (lookUpDesc.equals("SB")) {
                nv = "redirect:MiscDemandCollection.html";
            }

        } else {
            model.addValidationError("Please Select the Collection Type");
        }

        return nv;
    }

}
