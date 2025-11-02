package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.domain.TbWtAdcrPaymentRequestDto;

@Component
@Scope("session")
public class AutoDcrViewReceiptDetailsModel extends AbstractFormModel{
	
	private static final long serialVersionUID = 1L;
	
	private TbWtAdcrPaymentRequestDto adcrPayDto;
	
	private String flag;
	
	private List<DocumentDetailsVO> attachment = new ArrayList<>();

	public TbWtAdcrPaymentRequestDto getAdcrPayDto() {
		return adcrPayDto;
	}

	public void setAdcrPayDto(TbWtAdcrPaymentRequestDto adcrPayDto) {
		this.adcrPayDto = adcrPayDto;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public List<DocumentDetailsVO> getAttachment() {
		return attachment;
	}

	public void setAttachment(List<DocumentDetailsVO> attachment) {
		this.attachment = attachment;
	}
	
}
