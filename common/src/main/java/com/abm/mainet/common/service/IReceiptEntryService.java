package com.abm.mainet.common.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;

public interface IReceiptEntryService {

    TbServiceReceiptMasEntity insertInReceiptMaster(CommonChallanDTO requestDTO, List<BillReceiptPostingDTO> billTaxes);

    TbServiceReceiptMasEntity findByRmRcptidAndOrgId(Long refId, long orgid);

    TbServiceReceiptMasEntity getLatestReceiptDetailByAddRefNo(Long orgId, String additionalRefNo);

    BigDecimal getPaidAmountByAdditionalRefNo(Long orgId, String additionalRefNo, Long deptId);

    BigDecimal getPaidAmountByAppNo(Long orgId, Long applicationNo, Long deptId);

    List<TbServiceReceiptMasEntity> getRebateByAppNo(Long orgId, Long applicationNo, Long deptId);

    Long saveDemandLevelRebateAndAccountPosting(CommonChallanDTO requestDTO, Organisation org,
            List<BillReceiptPostingDTO> billRebateDto);

    List<TbServiceReceiptMasEntity> getCollectionDetails(String propNo, Long deptId, long orgid);

    void inActiveAllRebetReceiptByAppNo(Long orgId, Long applicationNo, Long deptId, String deleteRemark, Long empId);

    Object[] fetchReceiptDataByReceiptNo(String receiptNo);

    public void doAccountVoucherPosting(final String narration,
            final List<VoucherPostDTO> accountPostingList, final VoucherPostDTO accountPosting, String activeFlag);

    /**
     * find All data
     * @param orgId
     * @param rmAmount
     * @param rmRcptno
     * @param rmReceivedfrom
     * @param rmDate
     * @param deptId
     * @return
     */
    List<TbServiceReceiptMasBean> findAll(Long orgId, BigDecimal rmAmount, Long rmRcptno, String rmReceivedfrom, Date rmDate,
            Long deptId);

    List<String> getPayeeNames(Long orgId, Long deptId);

    /**
     * get all Receipt By orgId And Department Id
     * @param deptId
     * @param orgId
     * @return
     */
    List<TbServiceReceiptMasBean> getAllReceiptsByOrgId(Long deptId, Long orgId);

    /**
     * To get Receipt By Receipt Id
     * @param rmRcptid
     * @param orgId
     * @return
     */
    TbServiceReceiptMasBean findReceiptById(Long rmRcptid, Long orgId);

	TbServiceReceiptMasEntity getReceiptDetailByRcptNoAndOrgId(String rcptNo, Long orgId);
    int getCountOfReceiptByRefNo(String additionalRefNo, Long orgId);

    TbServiceReceiptMasEntity getReceiptNoByLoiNoAndOrgId(String rmLoiNo, Long orgId);

    BigDecimal getAjustedAdvancedAmountByAppNo(Long orgId, Long applicationNo, Long deptId);

    VoucherPostDTO getAccountPostingDtoForBillReversal(List<BillReceiptPostingDTO> billTaxes, Organisation org);

    TbServiceReceiptMasEntity getDeletedReceiptDetailByRecNo(String rmRcptno, Long orgId);

    void updateReceptCorrectionDataByRecptNo(Date recptDate,Date createdDate, String oldReceiptNo, String recptCorrRemark,
            List<String> recptNoList, Long orgId);

    int getCountOfByOldRecNo(String oldRecptNo, Long orgId);

    CommonChallanPayModeDTO getCequeData(Long chqNo, Date chqDate, Long micrCode,
            Date collectionDate);

    void updateReceiptMode(CommonChallanPayModeDTO modeDTO);

    void updateChequeDishonorDetails(Date date, Double chDisCharge, String chDisRemark, Long userId, String ipAddress, Long orgid,
            List<Long> modeKeyList , Long suppBillId);

    TbServiceReceiptMasBean getreceiptDataByReceiptNumAndLocId(Long locId,String rcptNum);
    void saveReceiptModeCorrectionData(TbServiceReceiptMasBean rcptMas, List<CommonChallanPayModeDTO> modeDto);
    
    List<Object[]> fetchReceiptDataByReceiptNoandTaxIds(List<String> receiptNo,List<String> taxIds);
    
    List<Object[]> fetchReceiptDataByReceiptNoandTaxIds(String receiptNo,List<String> taxIds);

    List<Object[]> fetchReceiptAmountTaxWise(List<String> receiptNo, List<String> taxIds);

	void updateChargeBackDetails(Date chargeBackDate, String chargBackReason, String isChargeBackFlag, Long userId,
			String ipAddress, Long orgid, List<Long> modeKeyList);
	
	 
	List<Object[]> getreceiptDetDataByReceiptIdAndBillDetId(Long csId,Long chequNo,long billDetId);
	
	List<TbServiceReceiptMasBean> getOnlineReceiptByTransactionId( Long TransactionId);

	Double findTotalSDByReceiptNo(String receiptNo);
    
}
