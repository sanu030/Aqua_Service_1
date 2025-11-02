package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.DesignationService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.ReceiptRegisterV1ShiftService;
import com.abm.mainet.water.ui.model.ReceiptRegisterV1Shift1Model;

@Primary @Controller
@RequestMapping("/ReceiptRegisterV1Shift1.html")
public class ReceiptRegisterV1Shift1Controller extends AbstractFormController<ReceiptRegisterV1Shift1Model> {

	@Autowired
	private ILocationMasService iLocationMasService;

	@Autowired
	private IEmployeeService iEmployeeService;

	@Autowired
	private DesignationService designationService;

	@Autowired
	private ReceiptRegisterV1ShiftService receiptRegisterV1ShiftService;
	
	@Autowired
	private DepartmentService departmentService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ReceiptRegisterV1Shift1Model model = this.getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId);
		if (locationList != null && !locationList.isEmpty()) {
			model.setLocation(new ArrayList<>());
			locationList.forEach(loc -> {
				LookUp locDto = new LookUp();
				locDto.setLookUpId(loc.getLocId());
				locDto.setDescLangFirst(loc.getLocNameEng());
				locDto.setDescLangSecond(loc.getLocNameReg());
				locDto.setLookUpCode(loc.getLocId().toString());
				model.getLocation().add(locDto);
			});
		}

		Long desgId = designationService.findByShortname("CRC").getDsgid();
		List<Object[]> employeeList = iEmployeeService.getAllEmpByDesignation(desgId, orgId);
		model.setEmployeeList(employeeList);
		return index();
	}

	@RequestMapping(method = RequestMethod.GET, params = "getReceiptRegister")
	public ModelAndView getReceiptRegisterReport(final HttpServletRequest httpServletRequest,
			@RequestParam("p_date") Date p_date, @RequestParam("locId") Long locId,
			@RequestParam("shift") String shift) {

		String path = null;
		final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
		path = receiptRegisterV1ShiftService.getReceiptRegisterDetails(p_date, locId ,shift,empId);
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}

}
