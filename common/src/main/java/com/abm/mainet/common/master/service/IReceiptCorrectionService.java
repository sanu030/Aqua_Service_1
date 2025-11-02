package com.abm.mainet.common.master.service;

import java.util.Date;
import java.util.List;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.master.dto.ReceiptCorrectionDTO;

public interface IReceiptCorrectionService {
    ReceiptCorrectionDTO getdeletedReceiptDetail(String receiptNo, Organisation organisation);

	ReceiptCorrectionDTO getReceiptDetail(String receiptNo, Organisation organisation);

	void updateReceptCorrectionDataByRecptNo(Date recptDate,Date createdDate, String recptCorrRemark, ReceiptCorrectionDTO RecCorrDto,
			List<ReceiptCorrectionDTO> receiptDeatilList, Organisation organisation);

	ReceiptCorrectionDTO getdeletedReceiptDetailPrior(String receiptNo, Organisation organisation);

	ReceiptCorrectionDTO getNewReceiptDetailPrior(String receiptNo, Organisation organisation);

	ReceiptCorrectionDTO updateReceptCorrectionDataByPriorRecptNo(Date recptDate,Date createdDate, String recptCorrRemark,
			ReceiptCorrectionDTO RecCorrDto, List<ReceiptCorrectionDTO> receiptDetailList,
			Organisation organisation);

}
