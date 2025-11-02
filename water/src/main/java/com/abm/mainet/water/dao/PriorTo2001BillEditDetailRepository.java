package com.abm.mainet.water.dao;

import java.util.Date;
import java.util.List;

import com.abm.mainet.water.domain.TbWtOldBillReceiptEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptModeEntity;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.domain.TbWtPriorbill;

public interface PriorTo2001BillEditDetailRepository {
	
	   Object[] getCcnDetailByCcnNumber(String csCcn,Long locId);
	    
	    Object[] getccnDataFromCsmrInfoByCcnNumber(String csCcn,Long locId);
	    
	    List<Object[]> fetchPriorTo2001BillDetailsByCsCcn(String csCcn);
	    
	    List<Object[]> fetchUpdatedPriorTo2001BillDetailsByCsCcn(String csCcn,Long groupRef);
	    
	    void save2001OldbillUpdateDetail(TbWtPriorBillUpdate billEntity);
	    
	    void updatePriorBillUpdateDetail(TbWtPriorbill billEntity);
	    
	    void updatePriorBillEditUpdateDetail(TbWtPriorBillUpdate billEntity);
	    
	    List<Object[]> fetchPriorTo2001BillDetailsBillId(List<Long> billId);
	    
	    Object getBillAprvStatus(String csCcn,String aprvFlag);

		List<TbWtOldBillReceiptEntity> fetchChequePaymentDataForPrior(List<Long> chequeId, long orgid, Long deptId,
				Date fromDate, Date toDate, String receiptNo, Long chequeNo, Long locId);
		

	    List<TbWtPriorBillUpdate> fetchPendingPriorTo2001BillDetailsByCsCcn(String csCcn,Long groupRef);
	    
	    Object getBillEntryAprvStatus(String csCcn,String aprvFlag);
	    
	    List<TbWtOldBillReceiptEntity> fetchChequePaymentDataForPriorForEdit(List<Long> chequeId, long orgid, Long deptId,
				Date fromDate, Date toDate, String receiptNo, Long chequeNo, Long locId);

		TbWtOldBillReceiptModeEntity fetchOldReceiptModeFeeDetails(Long rdModesid, Long orgId);

		void updateOldReceiptModeDetails(TbWtOldBillReceiptModeEntity tbWtOldBillReceiptModeEntity);
}
