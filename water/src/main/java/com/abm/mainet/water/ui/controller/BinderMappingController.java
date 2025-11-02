package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtBinderMappingDto;
import com.abm.mainet.water.service.IBinderMappingService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.BinderMappingModel;
import com.abm.mainet.water.ui.model.MeterCutOFFModel;

/**
 * @author manish.chaurasiya
 *
 */

@Controller
@RequestMapping("/BinderMapping.html")
public class BinderMappingController extends AbstractFormController<BinderMappingModel> {

	private static final Logger LOGGER = Logger.getLogger(BinderMappingController.class);

	@Autowired
	private TbMrdataService tbMrdataService;

	@Autowired
	private IEmployeeService employeeService;

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	private IBinderMappingService binderMappingService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		BinderMappingModel model = this.getModel();
		List<String> desgnShrtCodeList = new ArrayList<>();
		desgnShrtCodeList.add("MS");
		desgnShrtCodeList.add("WMI");
		List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();
		model.setWardLists(wardWiseLookup);
		LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
		model.setEmpLocation(loc.getLocNameEng());
		List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(loc.getLocId());
		model.setSupplyZoneList(wardWiseZone);
		model.setEmployeeList(employeeService.getEmployeeListbyDesgnsShortCodes(loc.getLocId(), desgnShrtCodeList,
				Long.valueOf(UserSession.getCurrent().getOrganisation().getOrgid())));
		model.setBinderMappingList(binderMappingService.getAllBinderMappingListByLocId(loc.getLocId(),UserSession.getCurrent().getOrganisation().getOrgid(),model.getEmployeeList()));
		return new ModelAndView(MainetConstants.Water.BINDER_MAPPING, MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(params = "getZoneWiseBinder", method = RequestMethod.POST)
	public @ResponseBody List<LookUp> getZonwWiseWard(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse, @RequestParam(value = "id") String zoneId) {
		BinderMappingModel model = this.getModel();
		List<LookUp> zoneWiseBinder = tbMrdataService.fetchZoneWiseBinder(zoneId);
		model.setFindBinderList(zoneWiseBinder);
		return zoneWiseBinder;

	}

	@RequestMapping(params = "addBinderMapping", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView addBinderMapping(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse) {
		sessionCleanup(httpServletRequest);
		BinderMappingModel model = this.getModel();
		List<String> desgnShrtCodeList = new ArrayList<>();
		desgnShrtCodeList.add("MS");
		desgnShrtCodeList.add("WMI");
		model.setEditFlag(MainetConstants.FlagN);
		List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();
		model.setWardLists(wardWiseLookup);
		LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
		model.setEmpLocation(loc.getLocNameEng());
		List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(loc.getLocId());
		model.setSupplyZoneList(wardWiseZone);
		model.setEmployeeList(employeeService.getEmployeeListbyDesgnsShortCodes(loc.getLocId(), desgnShrtCodeList,
				Long.valueOf(UserSession.getCurrent().getOrganisation().getOrgid())));
		if(model.getEmployeeList()!=null && !model.getEmployeeList().isEmpty()) {
			model.setMiList(model.getEmployeeList().stream().filter(i -> "WMI".equals(i.getDesgSortCode())).collect(Collectors.toList()));
			model.setMsList(model.getEmployeeList().stream().filter(i -> "MS".equals(i.getDesgSortCode())).collect(Collectors.toList()));
		}
		return new ModelAndView(MainetConstants.Water.BINDER_MAPPING_FORM, MainetConstants.FORM_NAME, model);

	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		try {
			bindModel(httpServletRequest);
			final BinderMappingModel model = getModel();
			if (model.saveForm()) {
				if(model.getEditFlag().equals(MainetConstants.FlagN)) {
					return jsonResult(JsonViewObject
							.successResult(getApplicationSession().getMessage("Binder Mapping Saved Successfully!!")));	
				}else if(model.getEditFlag().equals(MainetConstants.FlagY)) {
					return jsonResult(JsonViewObject
							.successResult(getApplicationSession().getMessage("Binder Mapping Updated Successfully!!")));	
				}
				
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured During Saved Binder Mapping.", ex);
		}
		return defaultMyResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "getBinderMappingByZoneAndBinder")
	public @ResponseBody List<TbWtBinderMappingDto> getBinderMappingByZoneAndBinder(final HttpServletRequest httpServletRequest,
			@RequestParam("zoneId") String zoneId, @RequestParam("binder") String binder) {
		BinderMappingModel model = this.getModel();
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		model.setBinderMappingList(binderMappingService.getAllBinderMappingListByZoneAndBinder(binder, zoneId, locId,model.getEmployeeList()));
		return model.getBinderMappingList();

	}
	
	
	@RequestMapping(method = RequestMethod.POST, params = "getEmpListByBinderNumber")
	public @ResponseBody List<EmployeeBean>  getEmpListByBinderNumber(final HttpServletRequest httpServletRequest, @RequestParam("binder") String binder) {
		sessionCleanup(httpServletRequest);
		BinderMappingModel model = this.getModel();
		TbWtBinderMappingDto dto=new TbWtBinderMappingDto();
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		//dto=binderMappingService.isBinderAssignToMs("MS", binder, locId, orgId, dto);
		model.setMsList(binderMappingService.isBinderAssignToMs("MS", binder, locId, orgId, dto));
		return model.getMsList();
	}
	
	@RequestMapping(params = "editBinderMapping", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView editBinderMapping(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse,@RequestParam("binderId") String binderId) {
		sessionCleanup(httpServletRequest);
		BinderMappingModel model = this.getModel();
		List<String> desgnShrtCodeList = new ArrayList<>();
		desgnShrtCodeList.add("MS");
		desgnShrtCodeList.add("WMI");
		model.setBinderDto(binderMappingService.getBinderMappingDetailsByBinderId(Long.valueOf(binderId)));
		List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();
		model.setWardLists(wardWiseLookup);
		model.setEditFlag(MainetConstants.FlagY);
		LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
		model.setEmpLocation(loc.getLocNameEng());
		List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(loc.getLocId());
		model.setSupplyZoneList(wardWiseZone);
		model.setEmployeeList(employeeService.getEmployeeListbyDesgnsShortCodes(loc.getLocId(), desgnShrtCodeList,
				Long.valueOf(UserSession.getCurrent().getOrganisation().getOrgid())));
		if(model.getEmployeeList()!=null && !model.getEmployeeList().isEmpty()) {
			model.setMiList(model.getEmployeeList().stream().filter(i -> "WMI".equals(i.getDesgSortCode())).collect(Collectors.toList()));
			model.setMsList(model.getEmployeeList().stream().filter(i -> "MS".equals(i.getDesgSortCode())).collect(Collectors.toList()));
		}
		return new ModelAndView(MainetConstants.Water.BINDER_MAPPING_FORM, MainetConstants.FORM_NAME, model);

	}

}
