package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.dto.EmployeeDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.POSCRCListModel;
/**
 * @author Rohan.Tawade
 */

@Primary
@Controller
@RequestMapping("/POSCRCList.html")
public class POSCRCListController extends AbstractFormController<POSCRCListModel> {

	private static final Logger log = Logger.getLogger(POSCRCListController.class);

	public static final String CRC = "CRC";

	@Autowired
	private IEmployeeService employeeService;

	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView index(final HttpServletRequest request) {
		bindModel(request);
		final UserSession session = UserSession.getCurrent();
		POSCRCListModel model = this.getModel();
		LocationMasEntity loc = session.getEmployee().getTbLocationMas();
		List<EmployeeDTO> empDto = employeeService.getActiveCRCEmployees(loc.getLocId(), CRC, session.getOrganisation().getOrgid());
		if (empDto != null) {
			model.setEmpList(empDto);
			List<Boolean> selectedList = new ArrayList<>();
			for (int i = 0; i < empDto.size(); i++) {
				selectedList.add(Boolean.FALSE);
			}
			model.setSelectedList(selectedList);
		}
		return defaultResult();
	}
	
	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "submitUpdateData")
	 public ModelAndView submitUpdateData(final HttpServletRequest request){
		bindModel(request);
		POSCRCListModel model = this.getModel();
		List<EmployeeDTO> empList = model.getEmpList();
	    List<Boolean> selectedList = model.getSelectedList();
		for (int i = 0; i < empList.size(); i++) {
	        if (selectedList != null && selectedList.size() > i && Boolean.TRUE.equals(selectedList.get(i))) {
	        	employeeService.updateClientId(empList.get(i).getEmployeeNo(), empList.get(i).getEmppayrollnumber());
	        }
	    }
		model.setSuccessMessage("Successfully Updated");
	    return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
	 }
	
	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "validateClientId")
	public @ResponseBody int validateEmployee(final HttpServletRequest httpServletRequest,
			@RequestParam("empClientId") final String empClientId, final Model model) {
		int countEmployee = 0;
		try {
			countEmployee = employeeService.validateClientId(empClientId, UserSession.getCurrent().getOrganisation().getOrgid());
		} catch (final Exception e) {
			e.printStackTrace();
		}
		return countEmployee;
	}
}
