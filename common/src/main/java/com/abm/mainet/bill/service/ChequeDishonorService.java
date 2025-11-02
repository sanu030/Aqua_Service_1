package com.abm.mainet.bill.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.acccount.domain.TbReceiptModeChequeHistory;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;

/**
 * @author Rahul.Yadav
 *
 */
public interface ChequeDishonorService {
    /**
     * @param rdModesid
     * @param orgid
     * @return
     */
    TbSrcptModesDetEntity fetchReceiptFeeDetails(Long rdModesid, Long orgid);

    /**
     * @param feeDet
     */
    void updateFeeDet(TbSrcptModesDetEntity feeDet);

    void updateLoiNotPaid(String rmLoiNo, Long orgid);

    Map<Long, String> getULBDepositBanks(long orgid, Long statusId);

    boolean revertBills(TbSrcptModesDetBean feedetailDto, Long chequeNo, Organisation org, Long empId, String macAddress,
            Long deptId,String billType);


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
    /*
     * this method is different from product as Aqua has multiple mode in receipt master so instead of
     * List<TbServiceReceiptMasBean> changed to List<TbSrcptModesDetBean>
     */
	List<TbSrcptModesDetBean> fetchChequePaymentData(List<Long> chequeId, long orgid, Long deptId, Date fromDate,
			Date toDate, String receiptNo, Long chequeNo, String billType, Long locId);

	/*
	 * this method is used to fetch dishonor and admistrative charges from BRMS
	 */
	
	TbSrcptModesDetBean getDishonorCharges(Long deptId, Organisation org, TbSrcptModesDetBean chequeModeDto);
	
	List<TbSrcptModesDetBean> fetchChequePaymentDataForEdit(List<Long> chequeId, long orgid, Long deptId, Date fromDate,
			Date toDate, String receiptNo, Long chequeNo, String billType, Long locId);
	
	void updateReceiptFeeDetails(TbSrcptModesDetEntity tbSrcptModesDetEntity);
	
	TbReceiptModeChequeHistory createChequeHistory(TbReceiptModeChequeHistory chequeHistory,TbSrcptModesDetEntity detEntity);
	
	public void sendSmsAndMail(TbSrcptModesDetBean tbSrcptModesDetBean,Organisation organisation,Long locId,Long deptId);

	TbSrcptModesDetBean getPrior2001OldReceiptModeDetailsForEdit(Long rdModesid, Long orgid);

	boolean updatePrior2001OldReceiptModeDetailsForEdit(TbSrcptModesDetBean tbSrcptModesDetBean);

	List<TbSrcptModesDetEntity> fetchReceiptFeeDetailsList(List<Long> modeKeyList, Long orgId);

	void updateReceiptFeeDetailsList(List<TbSrcptModesDetEntity> entityLists);

	List<TbReceiptModeChequeHistory> createChequeHistoryList(List<TbSrcptModesDetEntity> tbSrcptModesDetEntity);
}
