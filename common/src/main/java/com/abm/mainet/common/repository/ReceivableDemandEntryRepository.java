package com.abm.mainet.common.repository;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.domain.ReceivableDemandEntry;

@Primary @Repository
public interface ReceivableDemandEntryRepository extends JpaRepository<ReceivableDemandEntry, Long> {

    @Query("select v from ReceivableDemandEntry v where v.orgid =:orgid and v.billNo =:billNo")
    ReceivableDemandEntry getBillInfoByBillNo(@Param("orgid") Long orgId, @Param("billNo") String billNo);

    //Enhancement #109167
    @Query(value = "select * from tb_bill_mas as bill where ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and CM_REFNO IN (select CS_ID from tb_wt_csmr_info as csmr where CS_CCN=:refNo) and (SM_SERVICEID is null or SM_SERVICEID <>(select SM_SERVICE_ID from tb_services_mst where SM_SHORTDESC='SBD')) \r\n" + 
            "union select * from tb_bill_mas as bill where ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and APM_APPLICATION_ID IN (coalesce((select APM_APPLICATION_ID from tb_cfc_application_mst as ap where REF_NO=:refNo),:refNo)) and (SM_SERVICEID is null or SM_SERVICEID <>(select SM_SERVICE_ID from tb_services_mst where SM_SHORTDESC='SBD'))   \r\n" + 
            "union select * from tb_bill_mas as bill where ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and  \r\n" + 
            "bill.BM_BILLNO=:billNo and (SM_SERVICEID is null or SM_SERVICEID <>(select SM_SERVICE_ID from tb_services_mst where SM_SHORTDESC='SBD')) \r\n" + 
            "union select * from tb_bill_mas as bill where ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and \r\n" + 
            "CM_REFNO IN (select CS_ID from tb_wt_csmr_info as csmr where CS_CCN=:refNo)  and now() between DATE_SUB(CREATED_DATE,INTERVAL 1 DAY) and date_add(CREATED_DATE, INTERVAL :dueDate DAY)\r\n" + 
            "union select * from tb_bill_mas as bill where  ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and  \r\n" + 
            "APM_APPLICATION_ID IN (coalesce((select APM_APPLICATION_ID from tb_cfc_application_mst as ap where REF_NO=:refNo),:refNo))   and now() between DATE_SUB(CREATED_DATE,INTERVAL 1 DAY) and date_add(CREATED_DATE, INTERVAL :dueDate DAY)\r\n" + 
            "union select * from tb_bill_mas as bill where  ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and  \r\n" + 
            "bill.BM_BILLNO=:billNo  and now() between DATE_SUB(CREATED_DATE,INTERVAL 1 DAY) and date_add(CREATED_DATE, INTERVAL :dueDate DAY);", nativeQuery = true)
    List<ReceivableDemandEntry> getBillInfoBybillNoOrRefNo(@Param("orgid") Long orgId, @Param("billNo") String billNo,
            @Param("refNo") String refNo, @Param("dueDate") int dueDate);

    @Query(value = "select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.CREATED_DATE \r\n"
            +
            "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
            "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
            "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" +
            "where csmr.CS_CCN=:refNo and bill.ORGID=:orgid\r\n" +
            "union \r\n" +
            "select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.CREATED_DATE \r\n"
            +
            "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
            "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
            "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" +
            "where ap.REF_NO=:refNo and bill.ORGID=:orgid\r\n" +
            "union \r\n" +
            "select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.CREATED_DATE \r\n"
            +
            "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
            "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
            "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" +
            "where bill.BM_BILLNO=:billNo and bill.ORGID=:orgid", nativeQuery = true)
    List<Object[]> getListOfBillInfoBybillNoOrRefNo(@Param("orgid") Long orgId, @Param("billNo") String billNo,
            @Param("refNo") String refNo);

    @Query(value = "select bill.BM_ID,bill.CM_REFNO,csmr.CS_ID,bill.APM_APPLICATION_ID,bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,rp.RM_RCPTNO,rp.CREATED_DATE rpCreatedDate\r\n"
            +
            "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
            "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
            "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID where bill.ORGID=:orgid\r\n" +
            "and csmr.LOC_ID=:locId OR ap.REF_NO like :wardCode", nativeQuery = true)
    List<Object[]> getWardWiseSupplementryBillList(@Param("orgid") Long orgId, @Param("locId") Long locId,
            @Param("wardCode") String wardCode);

    @Query(value = "select bill.BM_ID,csmr.CS_CCN,COALESCE(ap.REF_NO,ap.APM_APPLICATION_ID),bill.BM_BILLNO,bill.CREATED_DATE billcreatedDate,bill.BM_AMOUNT,bill.BM_AMOUNT Total_paidAmount,'S' bill_type\r\n"
            +
            "from tb_bill_mas bill left join tb_receipt_mas rp on bill.RECEIPT_ID=rp.RM_RCPTID\r\n" +
            "left join tb_wt_csmr_info csmr on bill.CM_REFNO=csmr.CS_ID \r\n" +
            "left join tb_cfc_application_mst ap on bill.APM_APPLICATION_ID=ap.APM_APPLICATION_ID \r\n" +
            "where bill.ORGID=:orgid and bill.BM_ID=:billId  and bill.RECEIPT_ID=:receiptId ORDER BY 1 DESC;", nativeQuery = true)
    Object[] getSupplimentryBillDetailsByBillandReceiptId(@Param("orgid") Long orgId, @Param("receiptId") Long receiptId,
            @Param("billId") Long billId);

    @Query(value = "select RECEIPT_ID from tb_bill_mas a where a.BM_ID in (:billIds) and RECEIPT_ID is not null", nativeQuery = true)
    List<BigInteger> getReceiptIdsOfPaidSupplementaryBill(@Param(value = "billIds") List<Long> billIds);

    @Modifying
    @Query("UPDATE TbWtBillMasEntity t set t.bmbillDispute='Y' WHERE t.bmIdno=:billId and t.orgid=:orgid")
    void updateBillDisputeFlagOfBillMas(@Param("billId") Long billDisputeId, @Param("orgid") Long orgId);

    @Modifying
    @Query("UPDATE ReceivableDemandEntry t set t.isAdjust=:AdjustmentFlag, t.isRefund=:refundFlag WHERE t.billId in (:billIds)")
    void updateDepositRefundAdjustmentFlag(@Param(value = "billIds") List<Long> billIds, @Param("refundFlag") String refundFlag,
            @Param("AdjustmentFlag") String AdjustmentFlag);

    //Defect. #105222 - RECEIPT_DEL_FLAG<> 'Y' is not working so put (a.RECEIPT_DEL_FLAG is null or a.RECEIPT_DEL_FLAG ='N')
    @Query(value = "select RM_RCPTID,RM_RCPTNO,RM_DATE,RM_AMOUNT,BM_BILLNO from tb_receipt_mas a,tb_bill_mas b  where \r\n" +
            " a.RM_RCPTID=b.RECEIPT_ID and b.APM_APPLICATION_ID=(select APM_APPLICATION_ID from tb_cfc_application_mst where REF_NO=:refNo) and b.ORGID=:orgId and (a.RECEIPT_DEL_FLAG is null or a.RECEIPT_DEL_FLAG ='N')", nativeQuery = true)
    List<Object[]> getRecieptDetailsByIDN(@Param(value = "orgId") Long orgId, @Param(value = "refNo") String refNo);

    @Query(value = "select RM_RCPTID,RM_RCPTNO,RM_DATE,RM_AMOUNT,BM_BILLNO from tb_receipt_mas a,tb_bill_mas b  where \r\n" +
            " a.RM_RCPTID=b.RECEIPT_ID and b.CM_REFNO=(select CS_ID from tb_wt_csmr_info where CS_CCN=:refNo) and b.ORGID=:orgId and (a.RECEIPT_DEL_FLAG is null or a.RECEIPT_DEL_FLAG ='N')", nativeQuery = true)
    List<Object[]> getRecieptDetailsByCCN(@Param(value = "orgId") Long orgId, @Param(value = "refNo") String refNo);

    @Query("select b.billNo from ReceivableDemandEntry b where b.orgid=:orgId and b.billId in(:bmIdnoList)")
    List<String> getListOfBillNoByBillId(@Param("orgId") Long orgId, @Param("bmIdnoList") List<Long> bmIdnoList);

    @Query("select a.billAmount from ReceivableDemandEntry a where a.billDispId=:billDispId and a.orgid=:orgId and a.isDeleted='N'")
    BigDecimal getSuppBillAmtByDisputeId(@Param(value = "billDispId") Long billDispId, @Param(value = "orgId") Long orgId);
    
    //Defect. #84920
    @Query("select a.billNo from ReceivableDemandEntry a where a.refNumber=:refNumber and a.orgid=:orgId and a.refFlag=:refFlag and a.receiptId is null and a.isDeleted='N'")
    List<String> getPendingSuppBillNoByRefNumAndRefFlag(@Param(value = "refNumber") String refNumber, @Param(value = "orgId") Long orgId,@Param(value="refFlag") String refFlag);
    
    
    @Query(value = "select RM_RCPTID,RM_RCPTNO,RM_DATE,RM_AMOUNT,CHALLAN_NO from tb_receipt_mas a,tb_challan_master b  where a.APM_APPLICATION_ID=b.APM_APPLICATION_ID and b.CHALLAN_RCVD_FLAG='Y' and  b.APM_APPLICATION_ID=:refNo and a.ADDITIONAL_REF_NO is NULL and b.ORGID=:orgId and (a.RECEIPT_DEL_FLAG is null or a.RECEIPT_DEL_FLAG ='N') \r\n" + 
    		"union select RM_RCPTID,RM_RCPTNO,RM_DATE,RM_AMOUNT,BM_BILLNO from tb_receipt_mas a,tb_bill_mas b  where a.RM_RCPTID=b.RECEIPT_ID and b.APM_APPLICATION_ID=:refNo and b.ORGID=:orgId and (a.RECEIPT_DEL_FLAG is null or a.RECEIPT_DEL_FLAG ='N') "
    		+ " union select RM_RCPTID,RM_RCPTNO,RM_DATE,RM_AMOUNT,'' from tb_receipt_mas a,tb_onl_tran_mas_service b  where  b.REFERENCE_ID=:refNo and RECV_STATUS='SUCCESS' and a.APM_APPLICATION_ID=b.REFERENCE_ID and (a.RECEIPT_DEL_FLAG is null or a.RECEIPT_DEL_FLAG ='N') " , nativeQuery = true)
    List<Object[]> getRecieptDetailsByApplicationIdNWC(@Param(value = "orgId") Long orgId, @Param(value = "refNo") String refNo);
    
    @Query(value = "select count(*) from tb_bill_mas where RECEIPT_ID=(select RM_RCPTID from tb_receipt_mas where RM_RCPTNO=:receiptNo) \r\n" + 
    		"and APM_APPLICATION_ID=(select APM_APPLICATION_ID from tb_cfc_application_mst where REF_NO=:oldIdnNo and (IDN_ISAPPROVED <> 'Y' OR IDN_ISAPPROVED is null))", nativeQuery = true)
    int checkOldApplicationScrutinyFeeStatusCount(@Param(value = "receiptNo") String receiptNo , @Param(value = "oldIdnNo") String oldIdnNo); 

    @Query("select b from ReceivableDemandEntry b where b.orgid=:orgId and b.applicationId=:appId and b.receiptId is null and b.billDispId is null")
    List<ReceivableDemandEntry> getListOfBillNoByAppId(@Param("orgId") Long orgId, @Param("appId") Long appId);
    
    @Query(value="select a.id,b.SM_SERVICE_ID from  task a,tb_workflow_task b where a.id=b.TASK_ID and b.REFERENCE_ID=:refId and b.TASK_STATUS='PENDING' and a.formName=:taskUrl order by 1 desc;",nativeQuery=true)
    Object[] getTaskDetailsByRefId(@Param("refId") String refId,@Param("taskUrl") String taskUrl);

    @Query(value="select a.id from task a,tb_workflow_task b where a.id=b.TASK_ID and b.APM_APPLICATION_ID=:applicationId and b.TASK_STATUS='PENDING' and a.formName=:taskUrl order by 1 desc limit 1;",nativeQuery=true)
    Long getTaskDetailsByRefId(@Param("applicationId")Long applicationId, @Param("taskUrl") String taskUrl);
    
    @Query("select v from ReceivableDemandEntry v where v.orgid =:orgid and v.applicationId =:applicationId and v.refNumber=:refNumber order by v.billId asc")
    List<ReceivableDemandEntry> getBillListByAppIdNRefNo(@Param("applicationId") Long applicationId, @Param("refNumber") String refNumber,@Param("orgid") Long orgId);
    
    @Query(value="select a.BM_BILLNO from TB_BILL_MAS a where a.APM_APPLICATION_ID=:appId and a.ORGID=:orgId and a.RECEIPT_ID is null and a.ISDELETED='N' order by a.BM_ID desc limit 1;",nativeQuery=true)
    String getLatestSupplementaryBillNoByAppId(@Param("appId") Long appId,@Param("orgId") Long orgId);
    
    
    @Query(value = "select * from tb_bill_mas as bill where ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and CM_REFNO IN (:refNo) \r\n" + 
            "union select * from tb_bill_mas as bill where ORGID=:orgid and RECEIPT_ID is null and ISDELETED='N' and APM_APPLICATION_ID IN (:refNo)", nativeQuery = true)
    List<ReceivableDemandEntry> getSuppBillsByRefId(@Param("orgid") Long orgId,@Param("refNo") String refId);
    
    
    @Query("select v from ReceivableDemandEntry v where v.orgid =:orgid and v.billId in (:billIds)")
    List<ReceivableDemandEntry> getSupplimentaryBillListByBillIds(@Param("billIds") List<Long> billIds,@Param("orgid") Long orgId);

}
