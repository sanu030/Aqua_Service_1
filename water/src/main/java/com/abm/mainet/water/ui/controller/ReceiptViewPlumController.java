package com.abm.mainet.water.ui.controller;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.challan.ui.model.ChallanAtULBCounterModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;

@Primary
@Controller
@RequestMapping("/ReceiptView.html")
public class ReceiptViewPlumController extends AbstractFormController<ChallanAtULBCounterModel> {

	@Autowired
	private IChallanService iChallanService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		getModel().setPageUrlFlag(MainetConstants.Common_Constant.NO);
		getModel().setRedirectFromIndex(true);
		return index();
	}
                                                        
	@RequestMapping(method = RequestMethod.POST, params = "searchReceipt")
	public @ResponseBody String searchReceipt(final HttpServletRequest httpServletRequest,
			@RequestParam("applicationNo") String applicationNo) {
		bindModel(httpServletRequest);
		final ChallanAtULBCounterModel model = getModel();
		getModel().searchReceiptDetails();
		return iChallanService.searchReceiptNo(applicationNo);
	}

	@RequestMapping(method = RequestMethod.GET, params = "downloadReceipt")
    public ModelAndView downloadRecipt(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ChallanAtULBCounterModel model = getModel();
        String path = null;

        Employee emp = UserSession.getCurrent().getEmployee();

        ReceiptReissueDTO dto = new ReceiptReissueDTO();
        // dto.setReceiptId(dupReceiptId);
        dto.setDeptId(emp.getTbDepartment().getDpDeptid());
        dto.setOrgId(emp.getOrganisation().getOrgid());
        dto.setLgIpMac(emp.getEmppiservername());
        dto.setCreatedAt(UserSession.getCurrent().getLoggedLocId());
        dto.setCreatedDate(new Date());
        dto.setCreatedBy(emp.getEmpId());
        //duplicateReceiptService.saveReceiptReissue(dto);

        path = iChallanService.downloadReciptJasper(getModel().getApplicationNo(), null, MainetConstants.FlagR,dto);
        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());

    }

}
