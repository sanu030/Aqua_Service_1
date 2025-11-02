package com.abm.mainet.water.service;

import java.util.List;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.water.dto.ChargeBackTransactionalDTO;

public interface ChargeBackService {
	
	 List<TbServiceReceiptMasBean> getReceiptByDeptAndDate(ChargeBackTransactionalDTO chargeBackTransactionalDTO, Long orgId, Long deptId);

	
	 
	

	ReceivableDemandEntryDTO updateReceivableDemandEntry(ReceivableDemandEntryDTO receivableDemandEntryDto);

	

	void updateSupplimentaryBillReversal(List<TbServiceReceiptMasBean> receiptMasList, Organisation orgId, Long userId,
			String ipAddress);

	List<PaymentRequestDTO> onlineTransactionList(List<TbServiceReceiptMasBean> receiptMasList, Organisation org,
			Long empId, String macAddress);




	void revertReceipt(List<TbServiceReceiptMasBean> receiptMasList, Long orgid, Long empId, String ipAddress,
			Long deptId, Long userId);





	

}
