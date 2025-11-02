package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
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
@RequestMapping("/BusinessRuleWiseOutstandingReport.html")
public class BusinessRuleWiseOutstandinController extends AbstractFormController<GroupCategoryWiseOutstandingModel>
{
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private TbMrdataService tbMrdataService;
	
	private static final String GROUPCODE_LIST = "groupCodeList";
	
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
	
	 @RequestMapping(params = "getBusinessRuleWiseOutstandingReport", method = { RequestMethod.POST,RequestMethod.GET }) 
	  public @ResponseBody String viewForGetOnlinePaymentCsvReportSheet(@RequestParam("locId") Long locId,
			  @RequestParam("groupCategory") Long groupCategory,@RequestParam("groupCode") String groupCode,
			  final HttpServletRequest request) { 
		  sessionCleanup(request);
		  
	  
		  final Long empId = UserSession.getCurrent().getEmployee().getEmpId();
	  
		  return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=Business_Rule_Wise_Outstanding.rptdesign&groupCategory="+groupCategory.toString()+"&locId="+locId.toString()+"&empId="+empId.toString()+"&groupCode="+groupCode; 
	  
   }
	 
	 @RequestMapping(params = "groupCodeList", method = { RequestMethod.POST })
		public @ResponseBody List<String> getAssigngroupCodeData(final HttpServletRequest request, final Model model,
				@RequestParam("groupCategory") final Long groupCategory) {
			List<String> groupCodeList = null;
			try {
				groupCodeList =tbMrdataService.fetchgroupCodeBygroupCategory(groupCategory);
				model.addAttribute(GROUPCODE_LIST, groupCodeList);
			} catch (final Exception e) {
				e.printStackTrace();
			}
			return groupCodeList;
		}
	
}
