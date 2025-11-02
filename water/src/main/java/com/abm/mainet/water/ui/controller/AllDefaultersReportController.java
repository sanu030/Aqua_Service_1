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
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.AllDefaultersReportService;
import com.abm.mainet.water.ui.model.AllDefaultersReportModel;


@Primary @Controller
@RequestMapping("/AllDefaultersReport.html")
public class AllDefaultersReportController extends AbstractFormController<AllDefaultersReportModel>{
	
	@Resource
	private ILocationMasService iLocationMasService;
	
	@Autowired
	private AllDefaultersReportService allDefaultersReportService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		AllDefaultersReportModel model = this.getModel();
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
	
	@RequestMapping( params = "getAllDefaultersReport", method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody String getAllDefaultersReport(final HttpServletRequest httpServletRequest, @RequestParam("locId") Long locId, @RequestParam("connType") String connType, @RequestParam("trmgrp") Long trmgrp,
            @RequestParam("groupCategory") Long groupCategory,@RequestParam("reportType") String reportType,  @RequestParam("noOfDefaulter") int noOfDefaulter)
       {

		sessionCleanup(httpServletRequest);

		final long userId = UserSession.getCurrent().getEmployee().getEmpId();
		Organisation org = UserSession.getCurrent().getOrganisation();
		Long ConnType=null;
		if (connType.equals(MainetConstants.FlagS)) {
			ConnType = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.Water.SLUM, PrefixConstants.NewWaterServiceConstants.WATER_SLUM_NONSLUM, org).getLookUpId();
			
		} else if (connType.equals(MainetConstants.FlagN)) {
			ConnType = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.Water.NON_SLUM, PrefixConstants.NewWaterServiceConstants.WATER_SLUM_NONSLUM, org).getLookUpId();
			
		} else if(connType.equals(MainetConstants.FlagA)) {
        	ConnType = 0l;
        }
		
		String GroupCategory=CommonMasterUtility.getNonHierarchicalLookUpObject(groupCategory, org).getDescLangFirst();
		String CsTrmGroup=CommonMasterUtility.getHierarchicalLookUp(trmgrp, org).getDescLangFirst();
		
		if ((reportType.compareTo("OutstandingBillNo")==0))
		{
		return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=All_Defaulter_Outstanding_Bill_No.rptdesign&locId="+locId+"&noOfDefaulter="+noOfDefaulter+"&userId="+userId;
		}
		else
		{
		return ServiceEndpoints.AQUA_BIRT_REPORT_URL+"=All_Defaulter_Outstanding_Bill_Amount.rptdesign&locId="+locId+"&noOfDefaulter="+noOfDefaulter+"&groupCategory="+GroupCategory+"&Category="+CsTrmGroup+"&userId="+userId+"&ConnType="+ConnType;
		}
	}
	
	

}
