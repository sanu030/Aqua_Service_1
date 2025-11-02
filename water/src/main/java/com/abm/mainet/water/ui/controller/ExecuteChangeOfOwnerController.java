package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.ChangeOfOwnerShipService;
import com.abm.mainet.water.ui.model.ExecuteChangeOfOwnerModel;

/**
 * @author Vivek.Kumar
 * @since 15 June 2016
 */
@Primary @Controller
@RequestMapping("/ExecuteChangeOfOwner.html")
public class ExecuteChangeOfOwnerController extends AbstractFormController<ExecuteChangeOfOwnerModel> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExecuteChangeOfOwnerController.class);

    @Autowired
    private ChangeOfOwnerShipService changeOfOwnerShipService;

    /**
     * application for Change of ownership will be completed here
     * @param appNo
     * @param request
     * @return
     */
    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView executeChangeOfOwner(@RequestParam final long appNo, final HttpServletRequest request) {

        sessionCleanup(request);
        getModel().bind(request);
        try {
            getModel().setOwnerDTO(changeOfOwnerShipService.initializeChangeOfOwnerExecutionData(appNo,
                    UserSession.getCurrent()));
            getModel().getOwnerDTO().setApmApplicationId(appNo);
        } catch (final Exception ex) {
            LOGGER.error("Problem while rendering form:", ex);
            return defaultExceptionFormView();
        }

        return new ModelAndView("ChangeOfOwnerExecutionForm", MainetConstants.CommonConstants.COMMAND, getModel());

    }

}
