package com.abm.mainet.water.repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtRefundDepositEntity;

@Primary @Repository
public interface RefundAndAdjustmentRepository extends JpaRepository<TbWtRefundDepositEntity, Long> {

    @Query(value = "select a.BM_TOTAL_OUTSTANDING from tb_wt_bill_mas a, tb_wt_csmr_info b \r\n" +
            "where a.CS_ID=b.CS_ID and b.cs_ccn=:ccnNo and a.BM_PAID_FLAG<>'Y' and a.ISDELETED='N' and a.BM_BILL_APPROVED='Y' and (a.BM_BILL_STAT ='DR' or a.BM_BILL_STAT is null ) and (a.BM_BILL_DISPUTE <> 'Y' OR a.BM_BILL_STAT ='DR') order by a.BM_IDNO asc", nativeQuery = true)
    List<BigDecimal> getOutStandingBillDetails(@Param(value = "ccnNo") String ccnNo);

    @Query(value = "select a.TAX_ID taxId,a.TBD_AMOUNT amnt,a.BM_ID,b.RECEIPT_ID,a.ADJ_REFUND_TBD_AMOUNT from tb_bill_det a ,(select a.BM_ID,a.RECEIPT_ID from tb_bill_mas a where a.CM_REFNO=:csId and a.BM_BILL_DISP_ID is null \r\n" + 
    		"and (a.BM_ISADJUST is null or a.BM_ISADJUST<>'Y') and (a.BM_ISREFUND is null or a.BM_ISREFUND <>'Y') and a.RECEIPT_ID is not null) b\r\n" + 
    		"where a.BM_ID=b.BM_ID and a.TAX_ID in ( select distinct TAX_ID from (select b.tax_id,replace(substr(ac_head_code,14,11),'-','') GL_code\r\n" + 
    		"from TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c where b.sac_head_id=c.sac_head_id) a where GL_code in (:glCodes)) 	union  \r\n" + 
    		"select a.TAX_ID taxId,a.TBD_AMOUNT amnt,a.BM_ID,b.RECEIPT_ID,a.ADJ_REFUND_TBD_AMOUNT from tb_bill_det a ,(select bm_id,RECEIPT_ID from tb_bill_mas a where a.apm_application_id in ( \r\n" + 
    		"select cs_ccn_idn_id from tb_wt_csmr_info where cs_id=:csId) and (a.BM_ISADJUST is null or a.BM_ISADJUST<>'Y') and (a.BM_ISREFUND is null or a.BM_ISREFUND <>'Y') and a.RECEIPT_ID is not null and a.BM_BILL_DISP_ID is null) b \r\n" + 
    		"where a.BM_ID=b.bm_id and a.TAX_ID in ( select distinct TAX_ID from (select b.tax_id,replace(substr(ac_head_code,14,11),'-','') GL_code \r\n" + 
    		"from TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c where b.sac_head_id=c.sac_head_id) a where GL_code in (:glCodes))", nativeQuery = true)
    List<Object[]> getccnDepositDetailsForRefund(@Param(value = "csId") Long csId, @Param(value = "glCodes") List<String> glCodes);

    @Query(value = " select distinct TAX_ID,SAC_HEAD_DESC from (select b.tax_id,replace(substr(ac_head_code,14,11),'-','') GL_code, c.SAC_HEAD_DESC\r\n" +
            "            from TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c where b.sac_head_id=c.sac_head_id) a where GL_code in (:glCodes) order by tax_id asc ", nativeQuery = true)
    List<Object[]> getTaxIdByGLCodes(@Param(value = "glCodes") List<String> glCodes);

    @Query(value = " select tax_id from tb_tax_mas where  tax_category1 in ( select COD_ID from tb_comparent_det where COM_ID in (\r\n" +
            "select COM_ID from tb_comparent_mas where cpm_id in (select cpm_id from tb_comparam_mas where cpm_prefix='TAC') and cod_value=:shortCodeLevel1)) \r\n" +
            "and tax_category2 in (select COD_ID from tb_comparent_det where COM_ID in ( select COM_ID from tb_comparent_mas where cpm_id in (\r\n" +
            "select cpm_id from tb_comparam_mas where cpm_prefix='TAC') and cod_value=:shortCodeLevel2)) and tax_applicable in \r\n" +
            "(select cpd_id from tb_comparam_det where cpd_value=:applicableAt and cpm_id in (select cpm_id from tb_comparam_mas where cpm_prefix='CAA'))", nativeQuery = true)
    Long getTaxIdByPrefixDetails(@Param(value = "applicableAt") String applicableAt, @Param(value = "shortCodeLevel1") String shortCodeLevel1, @Param(value = "shortCodeLevel2") String shortCodeLevel2);

    @Query(value = "select a from TbWtRefundDepositEntity a where a.raId=:raId")
    TbWtRefundDepositEntity getRefundAdjustmentDetailsById(@Param("raId") Long raId);

    @Modifying
    @Query("UPDATE TbWtRefundDepositEntity t set t.isApproved=:appovalStatus,t.updatedDate=:date,t.updatedBy=:empId,t.aoRemark=:remarkAo,t.updatedAt=:updateAt,t.isRefund=:refundFlag,t.isAdjustment=:AdjustmentFlag WHERE t.raId=:raId")
    int updateApprovalStatus(@Param("raId") Long raId, @Param("empId") Long empId, @Param("appovalStatus") String appovalStatus, @Param("date") Date date, @Param("updateAt") Long updateAt,
            @Param("remarkAo") String remarkAo, @Param("refundFlag") String refundFlag, @Param("AdjustmentFlag") String AdjustmentFlag);

    @Query(value = "select * from TB_WT_REFUND_DEPOSIT a, tb_wt_csmr_info b where a.ABM_RD_CCN_ID=b.CS_ID and b.cs_ccn=:ccnNo and a.ISAPPROVED='P'", nativeQuery = true)
    TbWtRefundDepositEntity isRefundAdjustmentApprovalPendingOfCCN(@Param("ccnNo") String ccnNo);
    
    /*Fetch Query For Help Desk Refund */
    /*Manish Chaurasiya*/
    @Query(value = "select a.TAX_ID taxId,a.TBD_AMOUNT amnt,a.BM_ID,b.RECEIPT_ID,a.ADJ_REFUND_TBD_AMOUNT from tb_bill_det a ,(select a.BM_ID,a.RECEIPT_ID from tb_bill_mas a where a.CM_REFNO=:csId " +
            "   and a.RECEIPT_ID is not null) b\r\n" +
            "   where a.BM_ID=b.BM_ID and a.TAX_ID in ( select distinct TAX_ID from (select b.tax_id,replace(substr(ac_head_code,14,11),'-','') GL_code\r\n" +
            "   from TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c where b.sac_head_id=c.sac_head_id) a where GL_code in (:glCodes))", nativeQuery = true)
    List<Object[]> getccnRefund(@Param(value = "csId") Long csId, @Param(value = "glCodes") List<String> glCodes);
    
   
    /*Fetch Query For Finding Excess/Refund Amount*/
    /*Manish Chaurasiya*/
    @Query(value="select sum((COALESCE(ABM_RD_AMOUNT,0))+(COALESCE(ABM_RD_AMOUNT_EXC,0))) from tb_wt_refund_deposit_ref where abm_rd_ccn_id=:csId ",nativeQuery=true)
    Object getRefundAmount(@Param(value = "csId") Long csId);
    
	//ISSUE #116412    
	@Query(value="select sum(excess) ExcessAmnt from (\r\n" + 
	        "select sum(ABM_ADJUSTMENT_EXCESS_AMT) excess from tb_wt_refund_deposit_adjustment where ABM_ADJUSTMENT_CCN_ID=:csId\r\n" + 
	        "union\r\n" + 
	        "select sum(ABM_RD_AMOUNT_EXC) excess from tb_wt_refund_deposit_ref where ABM_RD_CCN_ID=:csId) a",nativeQuery=true)
    Object getExcessAmountDetail(@Param(value = "csId") Long csId);
    
    /*Fetch Query For Finding Excess/Adjust Amount*/
    /*Manish Chaurasiya*/
    @Query(value="select sum(ABM_ADJUSTMENT_TOTAL) from tb_wt_refund_deposit_adjustment where ABM_ADJUSTMENT_CCN_ID=:csId ",nativeQuery=true)
    Object getAdjustExcessAmount(@Param(value = "csId") Long csId);

	
    

}
