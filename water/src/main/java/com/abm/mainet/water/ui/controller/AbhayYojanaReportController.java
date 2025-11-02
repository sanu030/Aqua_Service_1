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
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.AbhayYojanaReportModel;


@Primary @Controller
@RequestMapping("/AbhayYojanaReport.html")
public class AbhayYojanaReportController extends AbstractFormController<AbhayYojanaReportModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private HelpDeskService helpDeskService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		AbhayYojanaReportModel model = this.getModel();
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
		return index();
	}
	
	
	@RequestMapping(params = "GetAbhayYojanaReport", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForGetPriorCollectionReportSheet(@RequestParam("connectionNo") String connectionNo,@RequestParam("binder") Long binder,
			  @RequestParam("reportType") String reportType,@RequestParam("locId") Long locId,
			  final HttpServletRequest request)
	{ 
		  sessionCleanup(request);
		 
		  
		  if((reportType.compareTo("CCN")==0))
			 {
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Abhay_Yojana_CCN_Wise.rptdesign&connectionNo="+connectionNo;  
			 }
			 else if((reportType.compareTo("BIN")==0))
			 {
				 return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Abhay_Yojana_Binder_Wise.rptdesign&BinderNo="+binder.toString()+"&locId="+locId.toString() ; 
			 }	  
			 else   
	          return null;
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
