package com.abm.mainet.bill.dao;

import java.util.Date;
import java.util.List;

import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;

/**
 * @author Rahul.Yadav
 *
 */
public interface ChequeDishonorDao {

    /**
     * @param feeDet
     */
    void updateFeeDet(TbSrcptModesDetEntity feeDet);

    /**
     * @param rdModesid
     * @param orgid
     * @return
     */
    TbSrcptModesDetEntity fetchReceiptFeeDetails(Long rdModesid, Long orgid);

    void updateLoiNotPaid(String rmLoiNo, Long orgid);

    /**
     * @param chequeId
     * @param orgid
     * @param chequeNo
     * @param receiptNo
     * @param toDate
     * @param fromDate
     * @param deptId
     * @return
     */
    List<TbServiceReceiptMasEntity> fetchChequePaymentDataWithAccount(List<Long> chequeId, long orgid, Long deptId, Date fromDate,
            Date toDate, String receiptNo, Long chequeNo, Long bankId);


	List<TbServiceReceiptMasEntity> fetchChequePaymentData(List<Long> chequeId, long orgid, Long deptId, Date fromDate,
			Date toDate, String receiptNo, Long chequeNo, Long locId);
	
	List<TbServiceReceiptMasEntity> fetchChequePaymentDataForEdit(List<Long> chequeId, long orgid, Long deptId, Date fromDate,
			Date toDate, String receiptNo, Long chequeNo, Long locId);
	
    void updateReceiptFeeDetails(TbSrcptModesDetEntity tbSrcptModesDetEntity);

	List<TbSrcptModesDetEntity> fetchReceiptFeeDetailsList(List<Long> modeKeyList, Long orgId);

	void updateReceiptFeeDetailsList(List<TbSrcptModesDetEntity> entityLists);

}
