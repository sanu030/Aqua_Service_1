package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.water.domain.LegalNoticeEntity;

@Repository
public interface LegalNoticeRepository extends JpaRepository<LegalNoticeEntity, Long> {

    @Query(value = "select RD_CHEQUEDDNO,RD_INS_MICR_CODE,RD_CHEQUEDDDATE,sum(RD_AMOUNT)as amnt,RD_SR_CHK_DATE, \r\n" + 
            "                        (select CPD_DESC from tb_comparam_det where CPD_ID= RD_DISHONOR_REMARK) as remark, group_concat(DISTINCT(c.cs_ccn)) as cs_ccn \r\n" + 
            "                        from tb_receipt_mode a, tb_wt_csmr_info c where a.RD_CCN_ID=c.cs_id and RD_SR_CHK_DIS ='Y' and NOTICE_FLAG is null and a.CREATED_DATE > :startDate  and c.LOC_ID in (:locId) \r\n" + 
            "                        and RD_DISHONOR_REMARK = (select CPD_ID from tb_comparam_det where CPD_VALUE='IF' and cpm_id=( \r\n" + 
            "                        select cpm_id from tb_comparam_mas where CPM_PREFIX='CHR')) \r\n" + 
            "                        GROUP BY RD_CHEQUEDDNO , CPD_FEEMODE ,RD_CHEQUEDDDATE,remark,RD_SR_CHK_DATE,RD_CHEQUEDDNO,RD_INS_MICR_CODE;", nativeQuery = true)
    List<Object[]> getLegalNoticeApprovalData(@Param(value="startDate") Date startDate , @Param(value="locId") List<Long> locId);
    
    @Query(value = "select RD_CHEQUEDDNO,RD_INS_MICR_CODE,RD_CHEQUEDDDATE,sum(RD_AMOUNT)as amnt,RD_SR_CHK_DATE, \r\n" + 
            "                        (select CPD_DESC from tb_comparam_det where CPD_ID= RD_DISHONOR_REMARK) as remark, group_concat(DISTINCT(c.cs_ccn)) as cs_ccn \r\n" + 
            "                        from tb_receipt_mode a, tb_wt_csmr_info c where a.RD_CCN_ID=c.cs_id and RD_SR_CHK_DIS ='Y' and NOTICE_FLAG='P' and a.CREATED_DATE > :startDate  and c.LOC_ID in (:locId) \r\n" + 
            "                        and RD_DISHONOR_REMARK = (select CPD_ID from tb_comparam_det where CPD_VALUE='IF' and cpm_id=( \r\n" + 
            "                        select cpm_id from tb_comparam_mas where CPM_PREFIX='CHR')) \r\n" + 
            "                        GROUP BY RD_CHEQUEDDNO , CPD_FEEMODE ,RD_CHEQUEDDDATE,remark,RD_SR_CHK_DATE,RD_CHEQUEDDNO,RD_INS_MICR_CODE", nativeQuery = true)
    List<Object[]> getLegalNoticePendingApprovalData(@Param(value="startDate") Date startDate,  @Param(value="locId") List<Long> locId);

    @Query(value = "select sum(dishonor_charge) d_charge,sum(admin_charge) a_charge,CM_REFNO from(\r\n" +
            "select a.CM_REFNO, case when b.tax_id=:dishnrTaxId then sum(b.TBD_AMOUNT) end  dishonor_charge,\r\n" +
            " case when b.tax_id=:adminTaxId then sum(b.TBD_AMOUNT) end  admin_charge\r\n" +
            " from tb_bill_mas a , tb_bill_det b where a.bm_id=b.BM_ID and a.bm_type='D' and a.receipt_id is null  \r\n" +
            " and a.CM_REFNO in (select cs_id from tb_wt_csmr_info where cs_ccn in (:ccnList))\r\n" +
            " group by b.tax_id,a.CM_REFNO) as d GROUP BY d.CM_REFNO", nativeQuery = true)
    List<Object[]> getLegalNoticeChargesFromBill(@Param(value = "ccnList") List<String> ccnList,
            @Param(value = "dishnrTaxId") Long dishnrTaxId, @Param(value = "adminTaxId") Long adminTaxId);
    
    @Query(value = "select * from TB_WT_LEGAL_NOTICE where CHEQUE_NO=:chequeNo and MICR_CODE=:micrCode and CHEQUE_DATE=:chequeDate and FLAG<>'R' limit 1", nativeQuery = true)
    LegalNoticeEntity getLegalNoticeDetails(@Param(value = "chequeNo") String chequeNo,@Param(value = "micrCode") String micrCode,@Param(value = "chequeDate") Date chequeDate);
    
    
    @Transactional
    @Modifying
    @Query(value = "update TB_RECEIPT_MODE set NOTICE_FLAG=:flag ,UPDATED_BY=:updateBy ,UPDATED_DATE=:updateDate , LG_IP_MAC_UPD=:macAdd where  RD_CHEQUEDDNO=:chqNo and RD_INS_MICR_CODE=:micrCode and RD_CHEQUEDDDATE=:chqDate", nativeQuery = true)
    void updateLegalNoticeFlag(@Param("chqNo") Long chqNo, @Param("micrCode") Long micrCode, @Param("chqDate") Date chqDate,
            @Param("flag") String flag, @Param("updateBy") Long updateBy,
            @Param("updateDate") Date updateDate, @Param("macAdd") String macAdd);
    
    @Query(value = "select a.* from tb_wt_legal_notice a , tb_wt_csmr_info b where a.CS_CCN=b.CS_CCN and b.loc_id=:locId and a.FLAG='A' and a.ISDELETED='N' ORDER BY a.APPROVED_DATE desc", nativeQuery = true)
    List<LegalNoticeEntity> getGeneratedLegatNoticeList(@Param(value="locId") Long locId);
}
