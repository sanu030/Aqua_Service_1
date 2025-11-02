package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.RTSModel;

@Primary
@Controller
@RequestMapping("/RTSReportView.html")
public class RTSReportViewController extends AbstractFormController<RTSModel> {

    

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        return index();
    }

    @RequestMapping(method ={ RequestMethod.POST,RequestMethod.GET }, params = "getReport")
    public @ResponseBody String getPlumberReport(final HttpServletRequest httpServletRequest,
                    @RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String fromdate = "";
        String todate = "";
        if (frmDate != null)
            fromdate = formatter.format(frmDate);
        if (toDate != null)
            todate = formatter.format(toDate);

        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Rts_ageing_report.rptdesign&fromDate=" + fromdate + "&toDate=" + todate
                + "&empId=" + UserSession.getCurrent().getEmployee().getEmpId().toString();

    }
}
