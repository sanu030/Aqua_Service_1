package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.ui.model.WaterReconnectionFormModel;

/**
 * @author Arun.Chavda
 *
 */

@Primary @Controller
@RequestMapping("/WaterReconnectionForm.html")
public class WaterReconnectionFormController extends AbstractFormController<WaterReconnectionFormModel> {

    private static Logger log = Logger.getLogger(WaterReconnectionFormController.class);

    @RequestMapping(method = { RequestMethod.POST }, params = "getDisconnectionDetail")
    public ModelAndView getConnectionRecords(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);

        ModelAndView mv = null;
        mv = new ModelAndView("DisconnectionDetailScrutiny", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());

        return mv;

    }

    @Override
    @RequestMapping(params = "saveform", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final WaterReconnectionFormModel model = getModel();

        try {
            if (model.saveForm()) {
                return jsonResult(JsonViewObject.successResult(getApplicationSession().getMessage("water.save")));
            }
        } catch (final Exception ex) {
            log.error("Error Occured During Save Data", ex);
            return jsonResult(JsonViewObject.failureResult(ex));
        }
        return defaultMyResult();
    }

}
