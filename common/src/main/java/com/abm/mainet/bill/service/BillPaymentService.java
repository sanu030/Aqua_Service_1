package com.abm.mainet.bill.service;

import java.util.Date;
import java.util.List;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.BillDetailsDTO;
import com.abm.mainet.common.master.dto.BillOwnerDetails;
import com.abm.mainet.common.master.dto.ReceiptCorrectionDTO;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;


public interface BillPaymentService {

    /**
     * Update the bill master for successful payment via portal or service
     * @param uniqueId
     * @param amount
     * @param orgid
     * @param ipAddress
     * @return
     */
    List<BillReceiptPostingDTO> updateBillMasterAmountPaid(String uniqueId,
            Double amount, Long orgid, Long userId, String ipAddress, List<TbBillMas> billmas);

    /**
     * Saving and updating advance payment amount
     * @param orgId
     * @param amount
     * @param uniqueId
     * @param userId
     * @param advanceTaxId
     * @return
     */
    boolean saveAdvancePayment(Long orgId, Double amount, String uniqueId,
            Long userId, final Long receiptId);

    String getApplicantUserNameModuleWise(long orgId, String uniqueKey);
    
    //Updating the Excess Amount Table After Refund or Reversal Receipt
    void updateAdvPaymentForRefundorReverseReceipt(final Long orgId, final Double amount, final String csId, final Long userId,
            final String flag, final String ipAddress);
    
    //Revert the paid common water Bill and Supplementary bill for receipt Reversal
  //  VoucherPostDTO reverseBill(TbServiceReceiptMasBean feedetailDto,final Long orgId,final Long userId,final String ipAddress);

    //Revert the paid priorTo2001 Bill for receipt Reversal
    boolean receiptReversalOfPrior2001(List<ReceivableDemandEntryDTO> billList, Organisation org, Long userId, String remark,
            Long receiptId);
    
    /**
     * @info Fetching the Receipt data for receipt Reversal Of PriorTo2001 Bill
     * @param trasactionReversalDTO
     * @param orgId
     * @return
     */
    List<Object[]> getReceiptDetailsForPrior2001Bills(TrasactionReversalDTO trasactionReversalDTO,final Long orgId);

	BillDetailsDTO fetchLatestBill(String referenceNo, long orgid,long empLocId,String empDesigCode) throws FrameworkException;

	void deleteLatestBill(long billId,String deleteReason,final BillOwnerDetails dto);
	
    BillOwnerDetails getFamilyTelescopicDetails(final String csCcn, final String csCcnStatus, final Long orgId,
            BillOwnerDetails dto);
	
	boolean deleteAllFamilyBill(final BillDetailsDTO dto,final String deleteReason);
	
    List<TbSrcptModesDetBean> fetchChequePaymentDataForPrior(List<Long> chequeId, Organisation org, Long deptId, Date fromDate,
            Date toDate, String receiptNo, Long chequeNo,Long locId);
    
    List<TbSrcptModesDetBean> fetchChequePaymentDataForPriorForEdit(List<Long> chequeId, Organisation org, Long deptId, Date fromDate,
            Date toDate, String receiptNo, Long chequeNo,Long locId);
    public void sendSmsAndMail(TbSrcptModesDetBean tbSrcptModesDetBean,Organisation organisation,Long locId);

	VoucherPostDTO reverseBill(TbServiceReceiptMasBean feedetailDto, Long orgId, Long userId, String ipAddress,
			String isForChargeBack);
	
	List<TbBillMas>  getLatest12BillByBillNo(String billNo);
	List<TbBillMas> getLatest4BillByBillNo( String billNo);

	TbSrcptModesDetBean fetchOldReceiptModeDataforPriorEdit(Long rdModesid, Long orgid);

	boolean updateOldReceiptModeDataforPriorEdit(TbSrcptModesDetBean tbSrcptModesDetBean);

	ReceiptCorrectionDTO getReceiptDetailsForPrior2001Bill(String receiptNo, Organisation organisation);

	ReceiptCorrectionDTO getNewReceiptDetailsPrior2001Bill(String receiptNo, Organisation organisation);

	ReceiptCorrectionDTO getNewReceiptDetailsPriorBillForUpdate(Date recptDate,Date createdDate, String recptCorrRemark,
			ReceiptCorrectionDTO oldRecptDto, List<ReceiptCorrectionDTO> receiptDeatilList, Organisation organisation);
}
