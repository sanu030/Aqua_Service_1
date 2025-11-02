package com.abm.mainet.water.ui.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.PFormDTO;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.PFormModel;

@Primary @Controller
@RequestMapping("/PForm.html")
public class PFormController extends AbstractFormController<PFormModel> {

    @Autowired
    private WaterCommonService waterCommonService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        return defaultResult();
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "getPFormDetails")
    public ModelAndView getPFormDetails(final HttpServletRequest httpServletRequest,
            @RequestParam(value = "idnNumber", required = false) final Long idnNumber) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        PFormModel model = this.getModel();
        List<PFormDTO> pFormList = null;
        if (idnNumber != null && idnNumber > 0l) {
            pFormList = waterCommonService.getPFormDetails(idnNumber, orgId);
            if (pFormList != null && !pFormList.isEmpty()) {
                model.setpFormDtoList(pFormList);
                model.getpFormDto().setIdnNumber(idnNumber);
            } else {
                model.addValidationError(ApplicationSession.getInstance().getMessage("No Record Found"));
            }
        } else {
            model.addValidationError(ApplicationSession.getInstance().getMessage("Please Enter IDN Number"));
        }
        return customResult("PFormValidn");
    }

    @RequestMapping(params = "generatePFormReport", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generatePFormReport(@RequestParam("processFourId") Long processFourId,
            @RequestParam("ccnCategoryTypeCode") String ccnCategoryTypeCode, final HttpServletRequest request) {
        bindModel(request);
        PFormModel pFormModel = getModel();
        String reportName = pFormModel.getReportName(ccnCategoryTypeCode);
        if (reportName.equals(MainetConstants.Water.PFORM_PERMANENT_CONNECTION)) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No=" + processFourId
                    + "&Idn_No=" + pFormModel.getpFormDto().getIdnNumber() + "&__format=pdf";
        } else {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No=" + processFourId + "&__format=pdf";
        }
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "getPFormDetailsFromLink")
    public ModelAndView getPFormDetailsfromLink(final HttpServletRequest httpServletRequest,
            @RequestParam(value = "idnNumber", required = false) final Long idnNumber) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        PFormModel model = this.getModel();
        List<PFormDTO> pFormList = null;
        if (idnNumber != null && idnNumber > 0l) {
            pFormList = waterCommonService.getPFormDetails(idnNumber, orgId);
            if (pFormList != null && !pFormList.isEmpty()) {
                model.setpFormDtoList(pFormList);
                model.getpFormDto().setIdnNumber(idnNumber);
            } else {
                model.addValidationError(ApplicationSession.getInstance().getMessage("No Record Found"));
            }
        } else {
            model.addValidationError(ApplicationSession.getInstance().getMessage("Please Enter IDN Number"));
        }
        return customResult("PForm");
    }
}
