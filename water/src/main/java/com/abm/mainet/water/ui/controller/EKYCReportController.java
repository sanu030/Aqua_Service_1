package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.EKYCUpdateModel;

@Primary
@Controller
@RequestMapping("/EKYCReport.html")
public class EKYCReportController extends AbstractFormController<EKYCUpdateModel> {

    @Autowired
    private TbMrdataService tbMrdataService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private ILocationMasService iLocationMasService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
                MainetConstants.STATUS.ACTIVE);
        final List<TbLocationMas> locationList = iLocationMasService.getlocationlistByDeptIdForApplication(deptId, orgId);
        if (locationList != null && !locationList.isEmpty()) {
            locationList.forEach(loc -> {
                LookUp locDto = new LookUp();
                locDto.setLookUpId(loc.getLocId());
                locDto.setDescLangFirst(loc.getLocNameEng());
                locDto.setDescLangSecond(loc.getLocNameReg());
                locDto.setLookUpCode(loc.getLocId().toString());
                this.getModel().getLocation().add(locDto);
            });
        }

        List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
        this.getModel().setFinancialYear(financialYear);
        //this.getModel().setFinacialMap(financialyearService.getAllFinincialYear());
        return index();
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "getReport")
    public @ResponseBody String getPlumberReport(final HttpServletRequest httpServletRequest,
            @RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate, @RequestParam("locId") Long locId) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String fromdate = "";
        String todate = "";
        if (frmDate != null)
            fromdate = formatter.format(frmDate);
        if (toDate != null)
            todate = formatter.format(toDate);

        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=EKYC_Summary_Report.rptdesign&fromDate=" + fromdate + "&toDate=" + todate
                + "&empId=" + UserSession.getCurrent().getEmployee().getEmpId().toString() + "&locId=" + locId;

    }
}