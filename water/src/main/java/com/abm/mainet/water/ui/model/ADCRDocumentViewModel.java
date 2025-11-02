package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.dto.AutoDCRRequestDTO;

@Component
@Scope("session")
public class ADCRDocumentViewModel extends AbstractFormModel implements Serializable {
   
	private static final long serialVersionUID = 4645168692255410077L;
	
	private List<DocumentDetailsVO> checkListForPreview1 = new ArrayList<>();
	private List<DocumentDetailsVO> checkListForPreview2 = new ArrayList<>();
	
	private AutoDCRRequestDTO adcrDto = new AutoDCRRequestDTO();
	
	public List<DocumentDetailsVO> getCheckListForPreview1() {
		return checkListForPreview1;
	}
	public void setCheckListForPreview1(List<DocumentDetailsVO> checkListForPreview1) {
		this.checkListForPreview1 = checkListForPreview1;
	}
	public List<DocumentDetailsVO> getCheckListForPreview2() {
		return checkListForPreview2;
	}
	public void setCheckListForPreview2(List<DocumentDetailsVO> checkListForPreview2) {
		this.checkListForPreview2 = checkListForPreview2;
	}
	public AutoDCRRequestDTO getAdcrDto() {
		return adcrDto;
	}
	public void setAdcrDto(AutoDCRRequestDTO adcrDto) {
		this.adcrDto = adcrDto;
	}
	
	
	
	
	
	
	
	
}
