package com.abm.mainet.water.repository;


import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtOldBillReceiptEntity;

@Repository
public interface TbWtOldBillReceiptRepository extends
        JpaRepository<TbWtOldBillReceiptEntity, Long> {


    @Modifying
    @Query("update TbWtOldBillReceiptModeEntity m set m.rdSrChkDis='Y', m.rdSrChkDate=:date,m.rdSrChkDisChg=:chDisCharge, " +
            "m.rd_dishonor_remark=:chDisRemark, m.updatedBy=:userId,m.updatedDate=:date,m.lgIpMacUpd=:ipAddress ,m.disChequeSupBillIdNo=:suppBillId where m.orgId=:orgid and m.rdModesid in(:modeKeyList)")
    void updateChequeDishonorDetails(@Param("date") Date date, @Param("chDisCharge") Double chDisCharge,
            @Param("chDisRemark") String chDisRemark, @Param("userId") Long userId, @Param("ipAddress") String ipAddress,
            @Param("orgid") Long orgid, @Param("modeKeyList") List<Long> modeKeyList,@Param("suppBillId") Long suppBillId);
    
    @Query("select r.receiptAmount,r.receiptDate,(select c.csName from  TbWtCsmrInfoEntity c where c.csIdn=r.receiptCcnId) from TbWtOldBillReceiptEntity r where r.receiptCode=:receiptNo ")
    Object[] fetchOldReceiptDataByReceiptNo(@Param("receiptNo") String receiptNo);
	
    TbWtOldBillReceiptEntity findByReceiptCodeAndIsdeleted(String rcptNo, String deletedFlag);
    
    @Query("select count(r) FROM TbWtOldBillReceiptEntity r WHERE r.oldRcptno =:oldRcptno")
    int getCountOfByOldRecNo(@Param("oldRcptno") String oldRcptno);
    
    @Query("SELECT t FROM TbWtOldBillReceiptEntity t WHERE t.receiptCode = :receiptCode")
    TbWtOldBillReceiptEntity findByReceiptCode(@Param("receiptCode") String receiptCode);

    @Modifying
    @Query("update TbWtOldBillReceiptEntity r  set r.receiptDate=:receiptDate ,r.createdDate=:createdDate ,r.oldRcptno =:oldRcptno,r.recptCorrRemark =:recptCorrRemark WHERE r.receiptCode in(:recptNoList)")
    void updateReceptCorrectionDataByRecptNo(@Param("receiptDate") Date receiptDate,@Param("createdDate") Date createdDate, @Param("oldRcptno") String oldRcptno,
            @Param("recptCorrRemark") String recptCorrRemark, @Param("recptNoList") List<String> recptNoList);
}
