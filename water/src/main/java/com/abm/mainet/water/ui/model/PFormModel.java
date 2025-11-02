package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.dto.PFormDTO;

@Primary @Component
@Scope("session")
public class PFormModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 2210012808864569499L;
	private PFormDTO pFormDto = new PFormDTO();
	private List<PFormDTO> pFormDtoList = new ArrayList<>();

	public String getReportName(String ccnCode) {
		String reportName = "";
		if (ccnCode != null) {
			if (ccnCode.equals(MainetConstants.Water.PERMENANT)) {
				reportName = MainetConstants.Water.PFORM_PERMANENT_CONNECTION;
			}
			if (ccnCode.equals(MainetConstants.Water.LABOR_DRINKING)) {
				reportName = MainetConstants.Water.PFORM_LABOUR_DRINKING;
			}
			if (ccnCode.equals(MainetConstants.Water.CONSTRUCTION)) {
				reportName = MainetConstants.Water.PFORM_CONSTRUCTION_CONNECTION;
			}
			if (ccnCode.equals(MainetConstants.Water.HUMANITARY)) {
				reportName = MainetConstants.Water.PFORM_HUMNITARIAN_GROUND_CONNECTION;
			}
			
			if(ccnCode.equals(MainetConstants.Water.NON_RESIDENTIAL_CODE) || ccnCode.equals(MainetConstants.Water.RESIDENTIAL)) {
				reportName = MainetConstants.Water.PFORM_RESIDENTIAL;
			}
		} else {
			// reportName = MainetConstants.Water.PFORM_HUMNITARIAN_GROUND_CONNECTION;
		}
		return reportName;

	}

	public PFormDTO getpFormDto() {
		return pFormDto;
	}

	public void setpFormDto(PFormDTO pFormDto) {
		this.pFormDto = pFormDto;
	}

	public List<PFormDTO> getpFormDtoList() {
		return pFormDtoList;
	}

	public void setpFormDtoList(List<PFormDTO> pFormDtoList) {
		this.pFormDtoList = pFormDtoList;
	}

}
