package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtBinderMappingDto;
import com.abm.mainet.water.service.IBinderMappingService;

/**
 * @author manish.chaurasiya
 *
 */

@Component
@Scope("session")
public class BinderMappingModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = -2916281842142481985L;
	private static final Logger LOGGER = Logger.getLogger(BinderMappingModel.class);

	@Autowired
	private IBinderMappingService binderMappingService;

	@Autowired
	private IEmployeeService employeeService;

	private List<LookUp> wardLists = new ArrayList<>(0);
	private List<LookUp> supplyZoneList = new ArrayList<>(0);
	private List<LookUp> findBinderList = new ArrayList<>(0);
	private String empLocation;
	private String saveMode;
	private TbWtBinderMappingDto binderDto = new TbWtBinderMappingDto();
	private List<EmployeeBean> employeeList = new ArrayList<>(0);
	private List<TbWtBinderMappingDto> binderMappingList = new ArrayList<>(0);

	private List<EmployeeBean> msList = new ArrayList<>(0);
	private List<EmployeeBean> miList = new ArrayList<>(0);
	private String editFlag;

	@Override
	public boolean saveForm() {
		boolean status = false;
		try {
			final boolean result = validateFormData(binderDto);
			if (result || hasValidationErrors()) {
				return status;
			}
			if(editFlag.equals(MainetConstants.FlagN)) {
				UserSession session = UserSession.getCurrent();
				binderDto.setCreatedBy(session.getEmployee().getEmpId());
				binderDto.setCreatedDateTime(new Date());
				binderDto.setIsDeleted(MainetConstants.FlagN);
				binderDto.setLocId(session.getEmployee().getTbLocationMas().getLocId());
				binderMappingService.saveBinderMappingDetails(binderDto);
				setSuccessMessage(ApplicationSession.getInstance().getMessage("Binder Mapping Save Successfully"));
				status = true;	
			}else {
				binderMappingService.saveBinderMappingDetails(binderDto);
				setSuccessMessage(ApplicationSession.getInstance().getMessage("Binder Mapping Updated Successfully"));
				status = true;	
			}
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving Binder Mapping Form :", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving Binder Mapping Form"));
			status = false;
		}
		return status;
	}

	private boolean validateFormData(final TbWtBinderMappingDto binderDto) {
		boolean status = false;
		List<String> desgnShrtCodeList = new ArrayList<>();
		desgnShrtCodeList.add("MS");
		desgnShrtCodeList.add("WMI");
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		if (StringUtils.isEmpty(binderDto.getWaterSupplyZone())) {
			addValidationError(getAppSession().getMessage("Please Select Water-Supply Zone"));
			status = true;
		}
		if (StringUtils.isEmpty(binderDto.getBinderNumber())) {
			addValidationError(getAppSession().getMessage("Please Select Binder Number"));
			status = true;
		}
		if (binderDto.getMsEmpId() == null || binderDto.getMsEmpId() == 0l) {
			addValidationError(getAppSession().getMessage("Please Select MS Employee"));
			status = true;
		}
		if (binderDto.getMiEmpId() == null || binderDto.getMiEmpId() == 0l) {
			addValidationError(getAppSession().getMessage("Please Select MI Employee"));
			status = true;
		}
		if (binderDto.getMiEmpId() != null && binderDto.getMsEmpId() != null) {
			final List<EmployeeBean> empList = employeeService.getEmployeeListbyDesgnsShortCodes(locId,
					desgnShrtCodeList, Long.valueOf(UserSession.getCurrent().getOrganisation().getOrgid()));
			empList.forEach(emp -> {
				if (emp.getEmpId().equals(binderDto.getMsEmpId())) {
					binderDto.setMsDesgId(emp.getDsgid());
				} else if (emp.getEmpId().equals(binderDto.getMiEmpId())) {
					binderDto.setMiDesgId(emp.getDsgid());
				}
			});
			if (binderMappingService.isBinderAssignToMsAndMi(binderDto.getMsEmpId(), binderDto.getMiEmpId(),
					binderDto.getBinderNumber(), binderDto.getWaterSupplyZone())) {
				addValidationError(getAppSession().getMessage("Binder Already Assign To MI"));
				status = true;
			}
		}
		return status;
	}

	public List<LookUp> getWardLists() {
		return wardLists;
	}

	public void setWardLists(List<LookUp> wardLists) {
		this.wardLists = wardLists;
	}

	public List<LookUp> getSupplyZoneList() {
		return supplyZoneList;
	}

	public void setSupplyZoneList(List<LookUp> supplyZoneList) {
		this.supplyZoneList = supplyZoneList;
	}

	public String getEmpLocation() {
		return empLocation;
	}

	public void setEmpLocation(String empLocation) {
		this.empLocation = empLocation;
	}

	public List<LookUp> getFindBinderList() {
		return findBinderList;
	}

	public void setFindBinderList(List<LookUp> findBinderList) {
		this.findBinderList = findBinderList;
	}

	public String getSaveMode() {
		return saveMode;
	}

	public void setSaveMode(String saveMode) {
		this.saveMode = saveMode;
	}

	public TbWtBinderMappingDto getBinderDto() {
		return binderDto;
	}

	public void setBinderDto(TbWtBinderMappingDto binderDto) {
		this.binderDto = binderDto;
	}

	public List<EmployeeBean> getEmployeeList() {
		return employeeList;
	}

	public void setEmployeeList(List<EmployeeBean> employeeList) {
		this.employeeList = employeeList;
	}

	public List<TbWtBinderMappingDto> getBinderMappingList() {
		return binderMappingList;
	}

	public void setBinderMappingList(List<TbWtBinderMappingDto> binderMappingList) {
		this.binderMappingList = binderMappingList;
	}

	public List<EmployeeBean> getMsList() {
		return msList;
	}

	public void setMsList(List<EmployeeBean> msList) {
		this.msList = msList;
	}

	public List<EmployeeBean> getMiList() {
		return miList;
	}

	public void setMiList(List<EmployeeBean> miList) {
		this.miList = miList;
	}

	public String getEditFlag() {
		return editFlag;
	}

	public void setEditFlag(String editFlag) {
		this.editFlag = editFlag;
	}

}
