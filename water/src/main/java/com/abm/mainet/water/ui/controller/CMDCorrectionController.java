package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.ui.model.CMDCorrectionModel;

@Primary @Controller
@RequestMapping("/CMDCorrection.html")
public class CMDCorrectionController extends AbstractFormController<CMDCorrectionModel> {

    @Autowired
    IReceiptEntryService iReceiptEntryService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "searchChequeData")
    public ModelAndView searchChequeRecords(final HttpServletRequest httpServletRequest) {
        // sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        final CMDCorrectionModel model = getModel();

        ModelAndView mv = null;
        CommonChallanPayModeDTO modeDto = iReceiptEntryService.getCequeData(model.getOldChequeNo(), model.getOldChequeDate(),
                model.getOldMicrCode(),
                model.getCollectionDate());
        if (modeDto == null) {
            model.addValidationError("No Record Found");
            return defaultResult();
        }
        model.setModeDto(modeDto);
        mv = new ModelAndView("getChequeDetails", MainetConstants.FORM_NAME, getModel());

        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

}
