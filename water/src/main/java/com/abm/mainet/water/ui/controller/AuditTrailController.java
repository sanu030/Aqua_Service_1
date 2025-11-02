package com.abm.mainet.water.ui.controller;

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
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.AuditTrailModel;

@Controller
@Primary
@RequestMapping("/AuditTrail.html")
public class AuditTrailController extends AbstractFormController<AuditTrailModel> {

    @Autowired
    private HelpDeskService helpDeskService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {

        return index();
    }

    @RequestMapping(params = "getAuditTrail", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String viewDemandCSVReportSheet(@RequestParam("connectionNo") String connectionNo,
            @RequestParam("reportType") String reportType,
            final HttpServletRequest request) {
        
        String empId = UserSession.getCurrent().getEmployee().getEmpId().toString();

        if (MainetConstants.Water.EDIT_CONSUMER_DETAILS_REPORT.equals(reportType)) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Audit_Trail_consumer_details.rptdesign&ccn_no=" + connectionNo + "&empId="+empId;
        } else if (MainetConstants.Water.EDIT_CONNECTION_DETAILS_REPORT.equals(reportType)) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Audit_Trail.rptdesign&ccn_number=" + connectionNo;
        } else if (MainetConstants.Water.EDIT_CCN_STATUS_REPORT_REPORT.equals(reportType)) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Audit_Trail_ccn_status_report.rptdesign&ccn_no=" + connectionNo+ "&empId="+empId;
        } else if (MainetConstants.Water.ADD_AND_REMOVE_CCN_LINK_REPORT.equals(reportType)) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Audit_trail_ccn_link_report_status.rptdesign&ccn_no=" + connectionNo+ "&empId="+empId;
        } else if (MainetConstants.Water.EDIT_C10_VALUE_REPORT.equals(reportType)) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Audit_Trail_c10_status_report.rptdesign&ccn_no=" + connectionNo+ "&empId="+empId;
        } else {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Audit_Trail.rptdesign&ccn_number=" + connectionNo;
        }       

    }

    @RequestMapping(method = RequestMethod.POST, params = "validateConnection")
    public @ResponseBody boolean validateConnection(final HttpServletRequest httpServletRequest,
            @RequestParam("ccn") String ccn) {
        bindModel(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        if (ccn != null && !ccn.isEmpty()) {
            TbWtCsmrInfoDTO csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
            if (csmrDto != null) {
                return true;
            }
        }
        return false;
    }

}
