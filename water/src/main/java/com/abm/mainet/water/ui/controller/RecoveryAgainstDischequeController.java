package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.water.service.WardPriorBillCollectionService;
import com.abm.mainet.water.ui.model.WardPriorBillCollectionModel;

@Primary @Controller
@RequestMapping("/RecoveryAgainstDischeque.html")
public class RecoveryAgainstDischequeController  extends AbstractFormController<WardPriorBillCollectionModel> {
	
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService  departmentService;

	@Autowired
	private WardPriorBillCollectionService wardPriorBillCollectionService;
	
	@Autowired
    private TbMrdataService tbMrdataService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		WardPriorBillCollectionModel model = this.getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		//final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId);
		final List<TbLocationMas> locationList = iLocationMasService.getlocationlistByDeptIdForApplication(deptId, orgId);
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
		
		List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
		this.getModel().setFinancialYear(financialYear);
		return index();
	}

	@RequestMapping( params = "getRecoveryAgainstDischeque", method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getWardandGroupcatDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam("reportType") String reportType,@RequestParam("locId") Long locId) {
		sessionCleanup(httpServletRequest);
		final UserSession session = UserSession.getCurrent();		
		 Long EmpId=session.getEmployee().getEmpId();
		 if("RAD".equals(reportType)) {
		     return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Collection_Against_Dishonoured_Cheque_notnull.rptdesign&locId="+locId.toString()+"&EmpId="+EmpId.toString() ;
		 }else {
		     return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Collection_Against_Dishonoured_Cheque_null.rptdesign&locId="+locId.toString()+"&EmpId="+EmpId.toString() ; 
		 }		

	}
		
}
