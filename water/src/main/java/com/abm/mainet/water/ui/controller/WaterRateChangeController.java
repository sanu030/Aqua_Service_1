package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.WaterRateChangeMasterService;
import com.abm.mainet.water.ui.model.WaterRateChangeModel;

@Primary @Controller
@RequestMapping("/WaterRateChangeMaster.html")
public class WaterRateChangeController extends AbstractFormController<WaterRateChangeModel> {

    @Autowired
    private WaterRateChangeMasterService waterRateChangeMasterService;

    @RequestMapping(method = RequestMethod.POST)
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        getModel().setCommonHelpDocs("WaterRateChangeMaster.html");
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "searchRecords")
    public ModelAndView searchRecords(final HttpServletRequest httpServletRequest, @RequestParam("finYearId") Long finyearId) {
        bindModel(httpServletRequest);
        getModel().setRateList(
                waterRateChangeMasterService.searchRecords(finyearId, UserSession.getCurrent().getOrganisation().getOrgid()));
        return defaultMyResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewRecord")
    public ModelAndView viewRecord(final HttpServletRequest httpServletRequest, @RequestParam("rateId") Long rateId) {
        bindModel(httpServletRequest);
        getModel().setRateDto(
                waterRateChangeMasterService.viewRecord(rateId, UserSession.getCurrent().getOrganisation().getOrgid()));
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "addRecord")
    public ModelAndView addRecord(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return defaultResult();
    }

}
