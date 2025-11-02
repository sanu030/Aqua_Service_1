package com.abm.mainet.water.ui.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.GroupCategoryWiseOutstandingModel;

@Primary @Controller
@RequestMapping("/WardWiseBinderWiseCcnDepositDetail.html")
public class WardWiseBinderWiseCcnDepositDetailController extends AbstractFormController<GroupCategoryWiseOutstandingModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	private static final String BINDER_LIST = "binderList";
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		GroupCategoryWiseOutstandingModel model = this.getModel();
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
	
	 @RequestMapping(params = "getWardWiseBinderWiseCcnDepositDetailReport", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForGetOnlinePaymentCsvReportSheet(@RequestParam("locId") Long locId,
			  /*@RequestParam("groupCategory") Long groupCategory,*/@RequestParam("binder") Long binder,/*@RequestParam("reportType") String reportType,*/
			  final HttpServletRequest request) { 
		  sessionCleanup(request);
		  
	  
		  final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
	  
		  /*if (reportType.compareTo("groupCategory") == 0 )
			 {
			  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Group_Catehgory_Wise_Outstanding.rptdesign&groupCategory="+groupCategory.toString()+"&locId="+locId.toString()+"&empId="+empId.toString(); 
			 }
			 if (reportType.compareTo("binder") == 0)
			 {*/
		       return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Ward_binder_wise_ccn_details.rptdesign&binderId="+binder.toString()+"&locId="+locId.toString()+"&empId="+empId.toString();
			/* }
			return null;	*/	  
   }
	
	 @RequestMapping(params = "BinderList", method = { RequestMethod.POST })
		public @ResponseBody List<LookUp> getAssignBinderData(final HttpServletRequest request, final Model model,
				@RequestParam("locationId") final Long locId) {
			List<LookUp> binderList = null;
			try {
				binderList =tbMrdataService.fetchBinderByWard(locId);
				model.addAttribute(BINDER_LIST, binderList);
			} catch (final Exception e) {
				e.printStackTrace();
			}
			return binderList;
		}

	
	
	
	
	 
	 
	 
	 
	
	

}
