package com.abm.mainet.common.master.ui.model;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.master.dto.ReceiptCorrectionDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;

import org.springframework.context.annotation.Primary;

@Primary @Component
@Scope("session")
public class ReceiptCorrectionModel extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = -4643694971207842459L;

    private ReceiptCorrectionDTO oldReceiptDeatil = null;
    
    private List<ReceiptCorrectionDTO> receiptDetailList = null;
    
    private String receiptType;

	public List<ReceiptCorrectionDTO> getReceiptDetailList() {
		return receiptDetailList;
	}

	public void setReceiptDetailList(List<ReceiptCorrectionDTO> receiptDetailList) {
		this.receiptDetailList = receiptDetailList;
	}

	public ReceiptCorrectionDTO getOldReceiptDeatil() {
        return oldReceiptDeatil;
    }

    public void setOldReceiptDeatil(ReceiptCorrectionDTO oldReceiptDeatil) {
        this.oldReceiptDeatil = oldReceiptDeatil;
    }

	public String getReceiptType() {
		return receiptType;
	}

	public void setReceiptType(String receiptType) {
		this.receiptType = receiptType;
	}
    
    
}
