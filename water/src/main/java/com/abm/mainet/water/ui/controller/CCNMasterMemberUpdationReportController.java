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
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.CCNMasterMemberUpdationModel;

@Primary @Controller
@RequestMapping("/CCNMasterMemberUpdation.html")
public class CCNMasterMemberUpdationReportController extends AbstractFormController<CCNMasterMemberUpdationModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@RequestMapping(method = {RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		CCNMasterMemberUpdationModel model = this.getModel();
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
		return defaultResult();
	}
	
	@RequestMapping(params = "GetCCNMasterMemberUpdationReport", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForGetWardWiseMasterDataReport(@RequestParam("locId") Long locId,@RequestParam("reportType") String reportType,final HttpServletRequest request)
	{ 
		  sessionCleanup(request);
		 
		  final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
			 
		  if((reportType.compareTo("old")==0))
			 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=CCNMasterUpdationOld.rptdesign&empId="+empId.toString()+"&locId="+locId; 
			 }
			 else if((reportType.compareTo("new")==0))
			 {
			 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=CCNMasterUpdationNew.rptdesign&empId="+empId.toString()+"&locId="+locId; 
			 }
			 	 
			 return null;
				 
	} 
	

}
