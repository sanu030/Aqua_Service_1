package com.abm.mainet.water.ui.controller;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.service.NeftReconcillService;
import com.abm.mainet.water.service.NeftReportService;
import com.abm.mainet.water.ui.model.NeftReportModel;

@Primary @Controller
@RequestMapping("/NeftReport.html")
public class NeftReportController extends AbstractFormController<NeftReportModel> {

    @Autowired
    private NeftReportService neftReportService;

    @Autowired
    private NeftReconcillService neftReconcillService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        return index();
    }

    @RequestMapping(method = RequestMethod.GET, params = "getNeftReport")
    public ModelAndView getNeftReport(final HttpServletRequest httpServletRequest,
            @RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate) {

        String path = null;
        path = neftReportService.getneftReportDetails(frmDate, toDate);

        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
                                                                                      
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "getSBIVANServer")
    public ModelAndView getNeftReport(final HttpServletRequest httpServletRequest) {
        return new ModelAndView("manualVANServerUploadBase", MainetConstants.FORM_NAME, this.getModel());

    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "importAndUpload")
    public ModelAndView getNeftReport(final HttpServletRequest httpServletRequest,
            @RequestParam("frmDate") Date date) {
        neftReconcillService.readNeftfileAndManualImport(date);
        this.getModel().setSuccessMessage("Files are imported succussfully on selected date");
        return new ModelAndView("manualVANServerUploadForm", MainetConstants.FORM_NAME, this.getModel());

    }

}
