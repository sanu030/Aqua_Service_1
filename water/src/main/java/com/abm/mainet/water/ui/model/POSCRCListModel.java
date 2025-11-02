package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.dto.EmployeeDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
/**
 * @author Rohan.Tawade
 */
@Primary
@Component
@Scope("session")
public class POSCRCListModel extends AbstractFormModel {
	private static final long serialVersionUID = 8058627262721324366L;

	private List<EmployeeDTO> empList = new ArrayList<>();

	private List<Boolean> selectedList = new ArrayList<>();

	public List<EmployeeDTO> getEmpList() {
		return empList;
	}

	public void setEmpList(List<EmployeeDTO> empList) {
		this.empList = empList;
	}

	public List<Boolean> getSelectedList() {
		return selectedList;
	}

	public void setSelectedList(List<Boolean> selectedList) {
		this.selectedList = selectedList;
	}
}
