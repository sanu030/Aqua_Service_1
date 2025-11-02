package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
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
import com.abm.mainet.water.service.ActiveUserListService;
import com.abm.mainet.water.ui.model.ActiveUserListModel;


@Component @Primary
@RequestMapping("/ActiveUserList.html")
public class ActiveUserListController extends AbstractFormController<ActiveUserListModel> 
{
	@Autowired
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private ActiveUserListService activeUserListService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@RequestMapping(method = {RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ActiveUserListModel model = this.getModel();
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
	
    @RequestMapping(method = RequestMethod.POST, params = "getActiveUserList")
    public @ResponseBody String getUserPerformanceReport(final HttpServletRequest httpServletRequest,
            @RequestParam("locId") Long locId) {

        String path = null;
        path = activeUserListService.getActiveUserListDetails(locId);
        this.getModel().setFilePath(path);
        if (locId.equals(Long.valueOf("-1"))) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=Active_user_list_for_all_ward.rptdesign";
        } else {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + "Active_user_list_for_single_ward" + ".rptdesign&locId=" + locId;
        }

    }	
	

}
