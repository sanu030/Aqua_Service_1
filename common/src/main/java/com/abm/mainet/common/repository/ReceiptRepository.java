package com.abm.mainet.common.repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;

@Primary @Repository
public interface ReceiptRepository extends CrudRepository<TbServiceReceiptMasEntity, Long> {

    TbServiceReceiptMasEntity findByRmRcptidAndOrgId(Long refId, long orgid);

    @Query("select sum(rmAmount) from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.apmApplicationId =:applicationNo and r.receiptTypeFlag='R'")
    BigDecimal getPaidAmountByAppNo(@Param("orgId") Long orgId, @Param("applicationNo") Long applicationNo,
            @Param("deptId") Long deptId);

    @Query("select r from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.apmApplicationId =:applicationNo and r.receiptTypeFlag='RB' ")
    List<TbServiceReceiptMasEntity> getAllActiveRebetReceiptByAppNo(@Param("orgId") Long orgId,
            @Param("applicationNo") Long applicationNo,
            @Param("deptId") Long deptId);

	@Query("select sum(rmAmount) from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.additionalRefNo =:additionalRefNo")
    BigDecimal getPaidAmountByAdditionalRefNo(@Param("orgId") Long orgId, @Param("additionalRefNo") String additionalRefNo,
            @Param("deptId") Long deptId);

    @Query("select r from TbServiceReceiptMasEntity r where r.rmRcptid = (select max(rec.rmRcptid) from TbServiceReceiptMasEntity rec where"
            +
            " rec.orgId =:orgId  and rec.additionalRefNo =:additionalRefNo) ")
    TbServiceReceiptMasEntity getLatestReceiptDetailByAddRefNo(@Param("orgId") Long orgId,
            @Param("additionalRefNo") String additionalRefNo);

    @Query("select r from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.apmApplicationId =:applicationNo and r.receiptTypeFlag='RB' and r.receiptDelFlag is null")
    List<TbServiceReceiptMasEntity> getRebateByAppNo(@Param("orgId") Long orgId, @Param("applicationNo") Long applicationNo,
            @Param("deptId") Long deptId);

    @Query("select r from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.additionalRefNo =:additionalRefNo")
    List<TbServiceReceiptMasEntity> getCollectionDetails(@Param("additionalRefNo") String additionalRefNo,
            @Param("deptId") Long deptId, @Param("orgId") long orgid);

    @Query("select r.rmAmount,r.rmDate,r.rmReceivedfrom from TbServiceReceiptMasEntity r where " +
            " r.rmRcptno=:receiptNo ")
    Object[] fetchReceiptDataByReceiptNo(@Param("receiptNo") String receiptNo);

    // Receipt No cahnge from Long To String
    @Query("select r from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.rmRcptno =:receiptNo and r.rmDate=:receiptDate and r.fieldId =:locId and (r.receiptDelFlag <> 'Y' or r.receiptDelFlag is null)")
    List<TbServiceReceiptMasEntity> getReceiptByDeptAndDate(@Param("receiptNo") String receiptNo, @Param("orgId") Long orgId,
            @Param("receiptDate") Date receiptDate,
            @Param("deptId") Long deptId,@Param("locId") Long locId);

    @Query("select  count(1) from TbServiceReceiptMasEntity a where a.additionalRefNo=:additionalRefNo and  a.orgId=:orgId and a.dpDeptId =:deptId and  (a.receiptDelFlag <> 'Y' or a.receiptDelFlag is null) and rm_date >(select r.rmDate from TbServiceReceiptMasEntity r where r.rmRcptid =:rmRcptid and  (a.receiptDelFlag <> 'Y' or a.receiptDelFlag is null))")
    int getCountAllNextGeneratedReceipt(@Param("additionalRefNo") String additionalRefNo,
            @Param("orgId") long orgId, @Param("rmRcptid") long rmRcptid, @Param("deptId") Long deptId);

    @Modifying
    @Query("update TbServiceReceiptMasEntity u set u.receiptDelFlag =:status,u.receiptDelRemark =:receiptDelRemark,u.updatedBy=:userId,u.receiptDelDate=:deleteDate,u.updatedDate=:deleteDate,u.lgIpMacUpd=:updatedIPAddress,u.isChargeBack=:isChargeBack where u.rmRcptid =:rmRcptid and u.orgId=:orgId and u.dpDeptId =:deptId")
    int updateSetForReceiptDelFlag(@Param("status") String status,
            @Param("rmRcptid") long rmRcptid, @Param("orgId") long orgId, @Param("receiptDelRemark") String receiptDelRemark,
            @Param("userId") long userId, @Param("deptId") Long deptId, @Param("updatedIPAddress") String updatedIPAddress,
            @Param("deleteDate") Date deleteDate,@Param("isChargeBack") String isChargeBack);

    @Query("select sum(rmAmount) from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.apmApplicationId =:applicationNo and r.receiptTypeFlag='AR'")
    BigDecimal getAjustedAdvancedAmountByAppNo(@Param("orgId") Long orgId, @Param("applicationNo") Long applicationNo,
            @Param("deptId") Long deptId);

    @Query("select r from TbServiceReceiptMasEntity r where " +
            "r.rmRcptno =:rcptNo and r.orgId =:orgId and r.receiptDelFlag is null")
    TbServiceReceiptMasEntity getReceiptDetailByRcptNoAndOrgId(@Param("rcptNo") String rcptNo, @Param("orgId") Long orgId);

    @Query("select count(r) from TbServiceReceiptMasEntity r where " +
            "r.additionalRefNo =:additionalRefNo and r.orgId =:orgId")
    int getReceiptDetailByadditionalReNoAndOrgId(@Param("additionalRefNo") String additionalRefNo,
            @Param("orgId") Long orgId);

    @Query("FROM TbServiceReceiptMasEntity r WHERE r.rmLoiNo =:rmLoiNo AND r.orgId =:orgId")
    TbServiceReceiptMasEntity getReceiptNoByLoiNoAndOrgId(@Param("rmLoiNo") String rmLoiNo, @Param("orgId") Long orgId);

    @Query("select distinct rm.rmReceivedfrom from TbServiceReceiptMasEntity rm where rm.orgId =:orgId and rm.dpDeptId =:deptId ")
    List<String> getPayeeNames(@Param("orgId") Long orgId, @Param("deptId") Long deptId);

    @Query("select rm from TbServiceReceiptMasEntity rm where rm.dpDeptId =:deptId and  rm.orgId =:orgId ORDER BY rmRcptno DESC")
    List<TbServiceReceiptMasEntity> getAllReceiptsByOrgId(@Param("deptId") Long deptId, @Param("orgId") Long orgId);

    @Query(value = " select bill.BM_IDNO,csmr.CS_CCN,ap.REF_NO, bill.bm_no, bill.BM_BILLDT,(bill.BM_TOTAL_AMOUNT + bill.ARREAR_INTEREST) billAmnt,b.paid_Amount     \r\n" + 
            "from tb_wt_bill_mas bill \r\n" +
            "left join tb_wt_csmr_info csmr on bill.CS_ID=csmr.CS_ID \r\n" +
            "left join tb_cfc_application_mst ap on bill.CS_ID=ap.APM_APPLICATION_ID ,\r\n" +
            "            (select sum(det.RF_FEEAMOUNT) paid_Amount from tb_receipt_det det where det.BM_IDNO=:billId and det.RM_RCPTID =:receiptId) b\r\n" +
            "where bill.ORGID=:orgid and bill.BM_IDNO=:billId ORDER BY 1 DESC;", nativeQuery = true)
    Object[] getBillDetailsFromBillMaster(@Param("orgid") Long orgId, @Param("receiptId") Long receiptId,
            @Param("billId") Long billId);

    @Query("FROM TbServiceReceiptMasEntity r WHERE r.rmRcptno =:rcptNo and r.receiptDelFlag='Y' AND r.orgId =:orgId")
    TbServiceReceiptMasEntity getDeletedReceiptDetailByRecNo(@Param("rcptNo") String rcptNo, @Param("orgId") Long orgId);

    @Query("select count(r) FROM TbServiceReceiptMasEntity r WHERE r.oldRcptno =:oldRcptno AND r.orgId =:orgId")
    int getCountOfByOldRecNo(@Param("oldRcptno") String oldRcptno, @Param("orgId") Long orgId);

    @Modifying
    @Query("update TbServiceReceiptMasEntity r  set r.rmDate=:recptDate ,r.createdDate=:createdDate ,r.oldRcptno =:oldReceiptNo,r.recptCorrRemark =:recptCorrRemark WHERE r.rmRcptno in(:recptNoList)  AND r.orgId =:orgId")
    void updateReceptCorrectionDataByRecptNo(@Param("recptDate") Date recptDate,@Param("createdDate") Date createdDate, @Param("oldReceiptNo") String oldReceiptNo,
            @Param("recptCorrRemark") String recptCorrRemark, @Param("recptNoList") List<String> recptNoList,
            @Param("orgId") Long orgId);

    @Query(value = "select r.RM_RCPTID,r.RD_CHEQUEDDNO,r.RD_INS_MICR_CODE,r.RD_CHEQUEDDDATE,r.RD_AMOUNT,r.RD_MODESID\r\n" + 
    		"            from tb_receipt_mode r where r.RD_CHEQUEDDNO=:chqNo and r.RD_INS_MICR_CODE=:micrCode\r\n" + 
    		"            and date_format(r.RD_CHEQUEDDDATE,'%Y-%m-%d')=:chqDate and date_format(r.CREATED_DATE,'%Y-%m-%d') =:collectionDate", nativeQuery = true)
    List<Object[]> getCequeData(@Param("chqNo") Long chqNo, @Param("chqDate") String chqDate, @Param("micrCode") Long micrCode,
            @Param("collectionDate") String collectionDate);

    @Query("select r.rmRcptno,r.rmDate,r.rmAmount from TbServiceReceiptMasEntity r  where r.rmRcptid=:rmRcptid")
    Object[] getReceiptData(@Param("rmRcptid") Long rmRcptid);

    @Transactional
    @Modifying
    @Query(value = "update TB_RECEIPT_MODE set RD_CHEQUEDDNO=:chqNo,RD_INS_MICR_CODE=:micrCode,RD_CHEQUEDDDATE=:chqDate where RD_MODESID in (:modeId)", nativeQuery = true)
    void updateCorrectedChequeDetails(@Param("chqNo") Long chqNo,
            @Param("micrCode") Long micrCode, @Param("chqDate") Date chqDate, @Param("modeId") List<Long> modeId);

    @Transactional
    @Modifying
    @Query("update TbSrcptModesDetEntity m set m.rdSrChkDis='Y', m.rdSrChkDate=:date,m.rdSrChkDisChg=:chDisCharge, "
            + " m.rd_dishonor_remark=:chDisRemark , m.updatedBy=:userId , updatedDate=:date, "
            + " m.lgIpMacUpd=:ipAddress , m.disChequeSupBillIdNo=:suppBillId where m.orgId=:orgid and m.rdModesid in(:modeKeyList)")
    void updateChequeDishonorDetails(@Param("date") Date date, @Param("chDisCharge") Double chDisCharge,
            @Param("chDisRemark") String chDisRemark, @Param("userId") Long userId, @Param("ipAddress") String ipAddress,
            @Param("orgid") Long orgid, @Param("modeKeyList") List<Long> modeKeyList,@Param("suppBillId") Long suppBillId);
   
    
    @Modifying
    @Query("update TbSrcptModesDetEntity m set m.rdD3=:chargeBackDate,m.rdV5=:chargBackReason, "
            + " m.rdLo3=:isChargeBackFlag , m.updatedBy=:userId , updatedDate=:chargeBackDate, "
            + " m.lgIpMacUpd=:ipAddress where m.orgId=:orgid and m.rdModesid in (:modeKeyList)")
    void updateChargeBackDetails(@Param("chargeBackDate") Date chargeBackDate, @Param("chargBackReason") String chargBackReason,
            @Param("isChargeBackFlag") String isChargeBackFlag, @Param("userId") Long userId, @Param("ipAddress") String ipAddress,
            @Param("orgid") Long orgid, @Param("modeKeyList") List<Long> modeKeyList);
    
    
    @Query("select r FROM TbServiceReceiptMasEntity r WHERE r.rmRcptno =:rcptNum and r.fieldId=:locId")
    TbServiceReceiptMasEntity getreceiptDataByLocIdandRcptNo(@Param("locId") Long locId,@Param("rcptNum") String rcptNum);
    
    @Query("select r.rmRcptid FROM TbServiceReceiptMasEntity r WHERE r.apmApplicationId =:applicationId ORDER BY rmRcptid DESC")
    List<Long> getReceiptIdsByApplicationId(@Param("applicationId") Long applicationId);
    
    @Query(value="select sum(RF_FEEAMOUNT) from tb_receipt_det where RM_RCPTID in (select RM_RCPTID from tb_receipt_mas rec where rec.RM_RCPTNO in (:receiptNo)) and TAX_ID in (:taxIds) group by ORGID",nativeQuery=true)
    List<Object[]> fetchReceiptDataByReceiptNoandTaxIds(@Param("receiptNo") List<String> receiptNo,@Param("taxIds") List<String> taxIds);
    
    @Query(value="select sum(RF_FEEAMOUNT),CREATED_DATE from tb_receipt_det where RM_RCPTID in (select RM_RCPTID from tb_receipt_mas rec where rec.RM_RCPTNO in (:receiptNo)) and TAX_ID in (:taxIds) group by CREATED_DATE",nativeQuery=true)
    List<Object[]> fetchReceiptDataByReceiptNoandTaxIds(@Param("receiptNo") String receiptNo,@Param("taxIds") List<String> taxIds);

    @Query(value="select TAX_ID,sum(RF_FEEAMOUNT) from tb_receipt_det where RM_RCPTID in (select RM_RCPTID from tb_receipt_mas rec where rec.RM_RCPTNO in (:receiptNo)) and TAX_ID in (:taxIds) group by TAX_ID",nativeQuery=true)
    List<Object[]> fetchReceiptAmountTaxWise(@Param("receiptNo") List<String> receiptNo,@Param("taxIds") List<String> taxIds);
    
    
    
    @Query("select r from TbServiceReceiptMasEntity r where " +
            "r.dpDeptId =:deptId and r.orgId =:orgId  and r.txnId =:transactionNo and r.rmDate=:transactionDate and r.fieldId =:locId and (r.receiptDelFlag <> 'Y' or r.receiptDelFlag is null)")
    List<TbServiceReceiptMasEntity> getReceiptByTxnidDeptAndDate(@Param("transactionNo") Long transactionNo, @Param("orgId") Long orgId,
            @Param("transactionDate") Date transactionDate,
            @Param("deptId") Long deptId,@Param("locId") Long locId);
    
      @Query(value="select distinct d.* from TB_RECEIPT_DET d,TB_RECEIPT_MAS m,TB_RECEIPT_MODE rm where   d.RM_RCPTID=rm.RM_RCPTID  and d.RM_RCPTID=m.RM_RCPTID  and ADDITIONAL_REF_NO=:ccnId and rm.RD_CHEQUEDDNO=:chequNO and BILLDET_ID =:billDetId ",nativeQuery=true)
      List<Object[]> getreceiptDetDataByReceiptIdAndBillDetId(@Param("ccnId") Long ccnId,@Param("chequNO") Long chequNO,@Param("billDetId") long billDetId);
      
      @Query(value = " SELECT * FROM ( SELECT DISTINCT a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,c.BM_NO,c.BM_BILLDT,c.BM_TOTAL_AMOUNT + c.ARREAR_INTEREST,a.rm_rcptid,a.REBATE,d.RD_SR_CHK_DIS,a.TXN_ID,a.SM_SERVICE_ID  \r\n" + 
      		"				FROM tb_receipt_mas a,tb_receipt_det b,tb_wt_bill_mas c,tb_receipt_mode d \r\n" + 
      		"				WHERE a.rm_rcptid = b.RM_RCPTID AND b.BM_IDNO = c.BM_IDNO AND a.RM_RCPTID = d.RM_RCPTID AND \r\n" + 
      		"				a.TXN_ID = :TransactionId  AND coalesce(a.RECEIPT_DEL_FLAG,'N')='N' \r\n" + 
      		/*"				union \r\n" + 
      		"				select a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,null,null,null,null,null,null,a.TXN_ID,a.SM_SERVICE_ID  from tb_receipt_mas a \r\n" + 
      		"				where a.TXN_ID = :TransactionId  AND coalesce(a.RECEIPT_DEL_FLAG,'N')='N' and RM_DATE<'2006-12-31' \r\n" + */
      		"				union \r\n" + 
      		"				SELECT DISTINCT a.RM_RCPTNO,a.RM_DATE,a.RM_AMOUNT,null BM_NO,null BM_BILLDT,0,a.rm_rcptid,a.REBATE,d.RD_SR_CHK_DIS,a.TXN_ID,a.SM_SERVICE_ID \r\n" + 
      		"				FROM tb_receipt_mas a, tb_receipt_det b, tb_receipt_mode d \r\n" + 
      		"				WHERE a.rm_rcptid = b.RM_RCPTID AND b.BM_IDNO is null AND b.SUPP_BILL_ID is null AND a.RM_RCPTID = d.RM_RCPTID AND \r\n" + 
      		"				a.TXN_ID = :TransactionId  AND coalesce(a.RECEIPT_DEL_FLAG,'N')='N')z \r\n" + 
      		"				ORDER BY z.RM_DATE DESC,z.rm_rcptno DESC;", nativeQuery = true)
      List<Object[]> getOnlineReceiptByTransactionId(@Param("TransactionId") Long TransactionId);
      
      @Query("select r from TbServiceReceiptMasEntity r where r.txnId =:txnId and (r.receiptDelFlag <> 'Y' or r.receiptDelFlag is null)")
      List<TbServiceReceiptMasEntity> getReceiptByTxnId(@Param("txnId") Long txnId);

    
      @Query("SELECT SUM(c.securityDeposit) FROM TbWtCsmrInfoEntity c WHERE c.receiptNo = :receiptNo AND c.isDeleted = 'N'")
      Double findTotalSDByReceiptNo(@Param("receiptNo") String receiptNo);
      
      @Query(value = "select (coalesce(ESC_AMOUNT, 0) + coalesce(EWC_AMOUNT, 0)) as TOTAL_AMOUNT, RECEIPT_DATE from tb_wt_adcr_receipt where RECEIPT_NO = :receiptNo", nativeQuery = true)
      List<Object[]> fetchAutoDcrReceiptDataByReceiptNo(@Param("receiptNo") String receiptNo);
      
    }


