
package com.abm.mainet.water.repository;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtBIllDetHist;
import com.abm.mainet.water.domain.TbWtBIllMasHist;
import com.abm.mainet.water.domain.TbWtBillDetEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtPriorbill;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Repository
public interface BillMasterJpaRepository extends
        PagingAndSortingRepository<TbWtBillMasEntity, Long> {

    /**
     * @param csIdn
     * @return
     */
  //Enhancement #86952 - to get DR bill whose bmbillDispute="Y" for collection changes are done 
    @Query("select b from TbWtBillMasEntity b where b.csIdn=:csIdn and b.orgid=:orgid and (b.bmPaidFlag='N' or b.bmTotalBalAmount > '0' ) "
    		+ "and b.isDeleted='N' and b.bmAuthFlag='Y' and  (b.bmbillDispute !='Y' or b.aq9Flag ='DR') and (b.aq9Flag ='DR' or b.aq9Flag is null) order by b.bmIdno asc")
    List<TbWtBillMasEntity> getBillMasterListByCsidn(
            @Param("csIdn") Long csIdn, @Param("orgid") Long orgId);

    // Defect #12097
    // Fetching Unpaid Bills
  //Enhancement #86952 - to get DR bill whose bmbillDispute="Y" for collection changes are done 
    @Query("select b from TbWtBillMasEntity b where b.csIdn=:csIdn and b.orgid=:orgid and (b.bmPaidFlag='N' or b.bmTotalBalAmount > '0' ) "
    		+ "and b.isDeleted='N' and b.bmAuthFlag='Y' and (b.bmbillDispute !='Y' or b.aq9Flag ='DR')  and (b.aq9Flag ='DR' or b.aq9Flag is null) order by b.bmIdno asc")
    List<TbWtBillMasEntity> getOutStandingBillListByCsidn(
            @Param("csIdn") Long csIdn, @Param("orgid") Long orgId);

    /**
     * @param bmIdNo
     * @param orgid
     * @return
     */
    @Query("select b from TbWtBillMasEntity b where b.bmIdno=:bmIdNo and b.orgid=:orgid ")
    TbWtBillMasEntity getBillPaymentDataByBmno(
            @Param("bmIdNo") Long bmIdNo, @Param("orgid") Long orgid);

    /**
     * @param bmIdNo
     * @param orgid
     * @return
     */
    @Query("select b from TbWtBIllMasHist b where b.bmIdno=:bmIdno and b.orgid=:orgid order by  b.hBmidno desc ")
    List<TbWtBIllMasHist> fetchBillHistoryData(@Param("bmIdno") Long bmIdNo, @Param("orgid") Long orgid);

    /**
     * @param receiptId
     * @param orgid
     * @return
     */
    @Query("select b from TbWtBillDetEntity b where  b.orgid=:orgid and b.bdBilldetid in( "
            + "select d.billdetId from  TbSrcptFeesDetEntity d where  d.rmRcptid.rmRcptid=:rmRcptid and d.orgId=:orgid )")
    TbWtBillDetEntity fetchAdditinalRefNumberByBmIdNo(@Param("rmRcptid") Long receiptId, @Param("orgid") Long orgid);

    /**
     * @param bmIdno
     * @param bdBilldetid
     * @param orgid
     * @return
     */
    @Query("select d from TbWtBIllDetHist d where d.bmIdno=:bmIdno and d.orgid=:orgid and "
            + " d.bdBilldetid=:bdBilldetid order by  d.hBilldetid desc ")
    List<TbWtBIllDetHist> fetchBillDetailByBmidAndBillDetId(@Param("bmIdno") long bmIdno,
            @Param("bdBilldetid") long bdBilldetid, @Param("orgid") Long orgid);

    @Modifying
    @Transactional
    @Query("UPDATE TbWtBillMasEntity e set e.flagJvPost=:flagJvPost where e.bmIdno in (:bmNo) ")
    void updateAccountPostingFlag(@Param("bmNo") List<Long> bmIdNo, @Param("flagJvPost") String string);

    /**
     * @param csIdn
     * @param orgid
     * @return
     */
    // Defect #10470 By rahul yadav on 31/05/2019
    //Defect #34362 By Apurva on 06/02/2020
    @Query("select b from TbWtBillMasEntity b where b.csIdn in (:csIdn) and b.orgid=:orgid and "
    		+ "(b.bmPaidFlag='N' or b.bmTotalBalAmount > '0' or b.balanceAdditionalChargeAmount >'0' or b.balanceAdditionalSurchargeAmount > '0') "
    		+ "and b.isDeleted='N' and b.bmAuthFlag='Y' and  b.bmbillDispute !='Y' and (b.aq9Flag ='DR' or b.aq9Flag is null) "
    		+ "order by b.bmIdno asc")
    List<TbWtBillMasEntity> getBillMasterListByCsidnListForBilling(@Param("csIdn") List<Long> csIdn, @Param("orgid") long orgid);

    /**
     * @param csIdnBill
     * @param orgid
     * @return
     */
    @Query("select b from TbWtBillMasEntity b where b.bmIdno in ( "
            + " select max(a.bmIdno) from TbWtBillMasEntity a group by a.csIdn) and b.bmIdno in (:bmIdno) and b.orgid=:orgid and b.flagJvPost is null")
    List<TbWtBillMasEntity> fetchListOfBillsByPrimaryKey(@Param("bmIdno") List<Long> bmIdNo, @Param("orgid") long orgid);

    @Query("select c from TbKCsmrInfoMH c where c.csCcn=:csCcn and c.orgId=:orgId")
    TbKCsmrInfoMH fetchCsIdnByConnectionNumber(@Param("csCcn") String connectionNumber, @Param("orgId") Long orgId);

    @Modifying
    @Query("UPDATE TbWtBillMasEntity e set e.bmDuedate=:bmDuedate ,e.distDate=:distDate where e.bmIdno=:bmIdno and e.orgid=:orgid ")
    void updateBillDueDate(@Param("bmDuedate") Date duedate, @Param("distDate") Date disDate, @Param("orgid") long orgid,
            @Param("bmIdno") long bmIdno);

    @Query("select b from TbWtBillMasEntity b where b.bmIdno in ( "
            + " select max(a.bmIdno) from TbWtBillMasEntity a where  a.csIdn in (:csIdn) and a.orgid=:orgid group by a.csIdn) and b.isDeleted='N' and b.bmAuthFlag='Y'")
    List<TbWtBillMasEntity> checkBillsForNonMeter(@Param("csIdn") List<Long> csIdn, @Param("orgid") long orgid);
         //defect #81583 query changed
    @Query(value = "SELECT\r\n" + 
    		"  a.CS_CCN,\r\n" + 
    		"  a.CS_CCNSTATUS,\r\n" + 
    		"  a.CS_COD_DWZID3,\r\n" + 
    		"  a.CS_LINK,\r\n" + 
    		"  c.CMR_LST_RDG,\r\n" + 
    		"  c.CMR_LST_RDG_DATE,\r\n" + 
    		"  c.CMR_CPD_GAP,\r\n" + 
    		"  c.CMR_CPD_MTRSTATUS,\r\n" + 
    		"  c.CMR_PREV_RDG_DATE,\r\n" + 
    		"  c.CMR_PREV_RDG,\r\n" + 
    		"  c.CMR_CONSUMPTION,\r\n" + 
    		"  a.CS_COD_DWZID2,\r\n" + 
    		"  a.CS_ID,\r\n" + 
    		"  a.CS_ESWATERREQ,\r\n" + 
    		"  a.CS_METER_ID,\r\n" + 
    		"  a.FQ_ID,\r\n" + 
    		"  a.CS_NAME,\r\n" + 
    		"  a.CS_MNAME,\r\n" + 
    		"  a.CS_LNAME,\r\n" + 
    		"  a.CS_EMAIL,\r\n" + 
    		"  a.CS_NOOFUSERS,\r\n" + 
    		"  a.CS_NOOFTAPS,\r\n" + 
    		"  a.CS_METEREDCCN,\r\n" + 
    		"  a.CS_CCNSIZE,\r\n" + 
    		"  a.CS_NO_OF_FAMILIES,\r\n" + 
    		"  a.CS_RATE_CODE,\r\n" + 
    		"  a.BILLING_RULE,\r\n" + 
    		"  a.CS_TRM_GROUP1,\r\n" + 
    		"  a.CS_TRM_GROUP2,\r\n" + 
    		"  a.CS_TRM_GROUP3,\r\n" + 
    		"  a.CS_TRM_GROUP4,\r\n" + 
    		"  a.CS_TRM_GROUP5,\r\n" + 
    		"  a.GROUP_CATEGORY,\r\n" + 
    		"  a.GROUP_CODE,\r\n" + 
    		"  a.no_of_flats,\r\n" + 
    		"  c.CMR_LST_RDG_DAYS2,\r\n" + 
    		"  a.SLUM_N_NSLUM,\r\n" + 
    		"  a.BM_IDNO,\r\n" + 
    		"  a.BM_CYCLE_ID,\r\n" + 
    		"  a.BM_YEAR,\r\n" + 
    		"  a.BILL_CONSUMPTION_BILLED,\r\n" + 
    		"  a.BM_BILLDT,\r\n" + 
    		"  a.LOC_ID,\r\n" + 
    		"  c.cmr_id,\r\n" + 
    		" (SELECT Count(1) cnt\r\n" + 
    		"        FROM   tb_wt_rejected_bill\r\n" + 
    		"        WHERE  bill_id = a.bm_idno) cnt\r\n" + 
    		"FROM  (select b.bm_idno,b.bm_cycle_id,b.bm_year,b.bill_consumption_billed,b.bm_billdt,a.cs_ccn,a.cs_ccnstatus,\r\n" + 
    		"a.cs_cod_dwzid3,a.cs_link,a.cs_cod_dwzid2,a.cs_id,a.cs_eswaterreq,a.cs_meter_id,a.fq_id,a.cs_name,a.cs_mname,a.cs_lname,a.cs_email,a.cs_noofusers,\r\n" + 
    		"a.cs_nooftaps,a.cs_meteredccn,a.cs_ccnsize,a.cs_no_of_families,a.cs_rate_code,a.billing_rule,a.cs_trm_group1,\r\n" + 
    		"a.cs_trm_group2,a.cs_trm_group3,a.cs_trm_group4,a.cs_trm_group5,a.group_category,a.group_code,a.no_of_flats,a.slum_n_nslum,a.loc_id\r\n" + 
    		"        from tb_wt_bill_mas b, tb_wt_csmr_info a where  a.loc_id IN (:locId) AND a.CS_COD_DWZID2  = :binderNo AND\r\n" + 
    		"       a.isdeleted = 'N' AND b.isdeleted = 'N'\r\n" + 
    		"         and a.cs_id=b.cs_id and b.bm_bill_type = 10 and b.bm_bill_approved = :designationCode\r\n" + 
    		"        ) a,\r\n" + 
    		"    		 tb_wt_meter_reading c \r\n" + 
    		"    		WHERE \r\n" + 
    		"    		 a.CS_ID = c.CMR_CCN_ID AND \r\n" + 
    		"    		 a.BM_YEAR = c.CMR_FY_ID AND \r\n" + 
    		"    		 a.BM_CYCLE_ID = c.CMR_CYCLE_ID AND \r\n" + 
    		"    		 c.ISDELETED = 'N' ", nativeQuery = true)
    List<Object[]> fetchBillApprovalData(@Param("designationCode") String designationCode, @Param("locId") List<BigInteger> locId,@Param("binderNo") Long binderNo);
    
    //Added as part of performance Fix on Approval Dashboard for Defect82030
    @Query(value = "SELECT\r\n" + 
    		"  a.CS_CCN,\r\n" + 
    		"  a.CS_CCNSTATUS,\r\n" + 
    		"  a.CS_COD_DWZID3,\r\n" + 
    		"  a.CS_LINK,\r\n" + 
    		"  c.CMR_LST_RDG,\r\n" + 
    		"  c.CMR_LST_RDG_DATE,\r\n" + 
    		"  c.CMR_CPD_GAP,\r\n" + 
    		"  c.CMR_CPD_MTRSTATUS,\r\n" + 
    		"  c.CMR_PREV_RDG_DATE,\r\n" + 
    		"  c.CMR_PREV_RDG,\r\n" + 
    		"  c.CMR_CONSUMPTION,\r\n" + 
    		"  a.CS_COD_DWZID2,\r\n" + 
    		"  a.CS_ID,\r\n" + 
    		"  a.CS_ESWATERREQ,\r\n" + 
    		"  a.CS_METER_ID,\r\n" + 
    		"  a.FQ_ID,\r\n" + 
    		"  a.CS_NAME,\r\n" + 
    		"  a.CS_MNAME,\r\n" + 
    		"  a.CS_LNAME,\r\n" + 
    		"  a.CS_EMAIL,\r\n" + 
    		"  a.CS_NOOFUSERS,\r\n" + 
    		"  a.CS_NOOFTAPS,\r\n" + 
    		"  a.CS_METEREDCCN,\r\n" + 
    		"  a.CS_CCNSIZE,\r\n" + 
    		"  a.CS_NO_OF_FAMILIES,\r\n" + 
    		"  a.CS_RATE_CODE,\r\n" + 
    		"  a.BILLING_RULE,\r\n" + 
    		"  a.CS_TRM_GROUP1,\r\n" + 
    		"  a.CS_TRM_GROUP2,\r\n" + 
    		"  a.CS_TRM_GROUP3,\r\n" + 
    		"  a.CS_TRM_GROUP4,\r\n" + 
    		"  a.CS_TRM_GROUP5,\r\n" + 
    		"  a.GROUP_CATEGORY,\r\n" + 
    		"  a.GROUP_CODE,\r\n" + 
    		"  a.no_of_flats,\r\n" + 
    		"  c.CMR_LST_RDG_DAYS2,\r\n" + 
    		"  a.SLUM_N_NSLUM,\r\n" + 
    		"  a.BM_IDNO,\r\n" + 
    		"  a.BM_CYCLE_ID,\r\n" + 
    		"  a.BM_YEAR,\r\n" + 
    		"  a.BILL_CONSUMPTION_BILLED,\r\n" + 
    		"  a.BM_BILLDT,\r\n" + 
    		"  a.LOC_ID,\r\n" + 
    		"  c.cmr_id,\r\n" + 
    		" (SELECT Count(1) cnt\r\n" + 
    		"        FROM   tb_wt_rejected_bill\r\n" + 
    		"        WHERE  bill_id = a.bm_idno) cnt,\r\n" + 
    		"c.EXTRA_CONSUMPTION\r\n" +
    		"FROM  (select b.bm_idno,b.bm_cycle_id,b.bm_year,b.bill_consumption_billed,b.bm_billdt,a.cs_ccn,a.cs_ccnstatus,\r\n" + 
    		"a.cs_cod_dwzid3,a.cs_link,a.cs_cod_dwzid2,a.cs_id,a.cs_eswaterreq,a.cs_meter_id,a.fq_id,a.cs_name,a.cs_mname,a.cs_lname,a.cs_email,a.cs_noofusers,\r\n" + 
    		"a.cs_nooftaps,a.cs_meteredccn,a.cs_ccnsize,a.cs_no_of_families,a.cs_rate_code,a.billing_rule,a.cs_trm_group1,\r\n" + 
    		"a.cs_trm_group2,a.cs_trm_group3,a.cs_trm_group4,a.cs_trm_group5,a.group_category,a.group_code,a.no_of_flats,a.slum_n_nslum,a.loc_id" + 
    		"        from tb_wt_bill_mas b, tb_wt_csmr_info a where  a.loc_id = :locId AND a.CS_COD_DWZID2  = :binderNo AND\r\n" + 
    		"       a.isdeleted = :isDeleted AND b.isdeleted = :isDeleted \r\n" + 
    		"         and a.cs_id=b.cs_id and b.bm_bill_type = :bmBillType and b.bm_bill_approved = :designationCode\r\n" + 
    		"        ) a,\r\n" + 
    		"    		 tb_wt_meter_reading c \r\n" + 
    		"    		WHERE \r\n" + 
    		"    		 a.CS_ID = c.CMR_CCN_ID AND \r\n" + 
    		"    		 a.BM_YEAR = c.CMR_FY_ID AND \r\n" + 
    		"    		 a.BM_CYCLE_ID = c.CMR_CYCLE_ID AND \r\n" + 
    		"    		 c.ISDELETED = :isDeleted ", nativeQuery = true)
    List<Object[]> fetchBillAprvalDataForDash(@Param("designationCode") String designationCode, @Param("locId") Long locId,
    		@Param("isDeleted") char isDeleted, @Param("bmBillType") Long bmBillType,@Param("binderNo") Long binderNo);

    @Query("select b from TbWtBillMasEntity b where b.bmYear=:bmYear and b.csIdn=:csIdn and b.cycleId=:cycleId and b.isDeleted='N'")
    List<TbWtBillMasEntity> fetchBillApprovalData(@Param("cycleId") Long cycle, @Param("bmYear") Long finYear,
            @Param("csIdn") Long cmrCcnId);

    @Query(value = "select "
            + "c.BD_CUR_TAXAMT, " +
            "a.CMR_NOOFDAYS, " +
            "a.extra_consumption, " +
            "a.CMR_METER_ID, " +
            "d.MM_OWNERSHIP, " +
            "a.CMR_ID, " +
            "a.C01FLAG " +
            " from tb_wt_meter_reading a, tb_wt_bill_mas b, tb_wt_bill_det c,tb_wt_meter_mas d,tb_tax_mas e   where \r\n" +
            "a.CMR_CCN_ID=b.CS_ID\r\n" +
            "and a.CMR_FY_ID=b.BM_YEAR\r\n" +
            "and a.CMR_CYCLE_ID=b.BM_CYCLE_ID\r\n" +
            "and b.BM_IDNO=c.BM_IDNO\r\n" +
            "and a.CMR_CCN_ID=:CMR_CCN_ID\r\n" +
            "and a.CMR_METER_ID=d.METER_ID\r\n" +
            "and b.BM_YEAR =:BM_YEAR " +
            "and b.BM_CYCLE_ID =:CYCLE_ID " +
            "and  c.TAX_ID = e.TAX_ID " +
            "and b.ISDELETED='N' " +
            "and c.TAX_ID  in " +
            "(select tax_id from tb_tax_mas where TAX_CATEGORY2=\r\n" +
            "(select a.cod_id from \r\n" +
            "(select cod_id,parent_id from tb_comparent_det where com_id=(select com_id from tb_comparent_mas where cpm_id in (select cpm_id from tb_comparam_mas where cpm_prefix='TAC')\r\n"
            +
            "and com_value='TSC') and cod_value='WC') a,tb_comparent_det b where a.parent_id=b.cod_id and b.cod_value='N')) and  e.TAX_applicable in (\r\n"
            +
            "select cpd_id from tb_comparam_det where cpm_id=(select cpm_id from tb_comparam_mas \r\n" +
            "where  cpm_prefix='CAA') and cpd_value='BILL');", nativeQuery = true)
    List<Object[]> fetchWaterReadingDetails(@Param("BM_YEAR") Long finYear, @Param("CYCLE_ID") Long cmrCycleId,
            @Param("CMR_CCN_ID") Long cmrCcnId);

    @Query(value = " SELECT c.CMR_CPD_MTRSTATUS,c.CMR_CPD_GAP,c.CMR_NOOFDAYS,c.CMR_METER_ID  FROM tb_wt_meter_reading c where c.CMR_CCN_ID =:cmrCcnId and c.ISDELETED='N' order by c.cmr_lst_rdg_date desc LIMIT 1,1 ;", nativeQuery = true)
    List<Object[]> fetchPreviousStatusAndGap(@Param("cmrCcnId") Long cmrCcnId);

    @Query("select b from TbWtBillMasEntity b where b.bmIdno=:bmIdno and b.isDeleted='N' ")
    TbWtBillMasEntity getBillByBillIdActive(
            @Param("bmIdno") Long bmIdno);
    //defect #83054 new condition added bmAuthFlag!='P' to void AmendedBill
    //defect #89002 new condition added bmAuthFlag !='N' to avoid Amended Bill 05-11-2020
    @Query("select b from TbWtBillMasEntity b where b.csIdn=:csIdn and b.orgid=:orgid and "
    		+ "(b.bmPaidFlag='N' or b.bmTotalBalAmount > '0' or b.balanceAdditionalChargeAmount > '0' or b.balanceAdditionalSurchargeAmount >'0') and b.isDeleted='N'  and "
    		+ " b.bmbillDispute !='Y' and bmAuthFlag !='P' and bmAuthFlag !='N' and (b.aq9Flag ='DR' or b.aq9Flag is null) order by b.bmIdno asc")
    List<TbWtBillMasEntity> getBillMasterListForApproveUpdate(@Param("csIdn") Long cmrCcnId, @Param("orgid") long orgid);

    @Query(value = " select a.CS_CCN," +
            "              a.CS_CCNSTATUS," +
            "                        a.CS_COD_DWZID3," +
            "                        a.CS_LINK," +
            "                       c.CMR_LST_RDG," +
            "                        c.CMR_LST_RDG_DATE," +
            "                        c.CMR_CPD_GAP," +
            "                        c.CMR_CPD_MTRSTATUS, " +
            "                        c.CMR_PREV_RDG_DATE, " +
            "                        c.CMR_PREV_RDG," +
            "                        c.CMR_CONSUMPTION, " +
            "                        a.CS_COD_DWZID2, " +
            "                        a.CS_ID," +
            "                        a.CS_ESWATERREQ," +
            "                        a.CS_METER_ID,  " +
            "                        a.FQ_ID," +
            "                        a.CS_NAME," +
            "                        a.CS_MNAME," +
            "                        a.CS_LNAME," +
            "                       a.CS_EMAIL," +
            "                       a.CS_NOOFUSERS," +
            "                        a.CS_NOOFTAPS," +
            "                        a.CS_METEREDCCN," +
            "                        a.CS_CCNSIZE," +
            "                        a.CS_NO_OF_FAMILIES," +
            "                        a.CS_RATE_CODE," +
            "                        a.BILLING_RULE," +
            "                        a.CS_TRM_GROUP1," +
            "                        a.CS_TRM_GROUP2," +
            "                        a.CS_TRM_GROUP3," +
            "                        a.CS_TRM_GROUP4," +
            "                       a.CS_TRM_GROUP5," +
            "                       a.GROUP_CATEGORY," +
            "                       a.GROUP_CODE," +
            "                       a.no_of_flats, " +
            "                       c.CMR_LST_RDG_DAYS2," +
            "                       a.SLUM_N_NSLUM, " +
            " b.BM_IDNO,b.BM_CYCLE_ID,b.BM_YEAR,b.BM_BILL_CONSUMPTION," +
            "b.BM_BILLDT,a.LOC_ID,c.cmr_id,x.R_BILL_ID,x.BILL_FORWARD_TO,x.AEWWREMARK from " +
            "TB_WT_BILL_MAS b,TB_WT_CSMR_INFO a,tb_wt_meter_reading c,TB_WT_REJECTED_BILL x " +
            "where  b.CS_ID=a.CS_ID and b.CS_ID=c.CMR_CCN_ID and b.BM_YEAR=c.CMR_FY_ID " +
            "and b.BM_CYCLE_ID=c.CMR_CYCLE_ID and b.BM_IDNO = x.bill_id and b.ISDELETED='N' and x.ISDELETED='N' and b.BM_BILL_APPROVED<>'Y' and a.loc_id in (:locId) ", nativeQuery = true)
    List<Object[]> fetchBillRejectedApprovalData(@Param("locId") List<BigInteger> locId);

    @Query("select b from TbWtBillMasEntity b where b.bmNo=:BM_NO and b.aq9Flag is null  and b.bmAuthFlag='Y' and b.bmbillDispute!='Y' and b.isDeleted='N' ")
    TbWtBillMasEntity findByBmNo(@Param("BM_NO") String billNo);

    @Query("select b from TbWtBillMasEntity b where b.bmNo=:BM_NO and b.aq9Flag is null  and b.bmAuthFlag='Y' and b.bmbillDispute='Y' ")
    TbWtBillMasEntity findByBmNoForBillDisute(@Param("BM_NO") String billNo);

    @Query("select b from TbWtBillMasEntity b where b.bmIdno=:BM_NO and b.aq9Flag is null  and b.bmAuthFlag='Y' and b.bmbillDispute!='Y' ")
    TbWtBillMasEntity getBillByBmIdno(@Param("BM_NO") Long bmIdNo);

    @Query(value = "select a.BM_CMR_ID,a.BM_IDNO,b.CMR_CPD_MTRSTATUS,b.CMR_CPD_GAP,a.BM_BILL_CONSUMPTION,c.tax_1,c.tax_2,c.tax_3,c.tax_4 "
            + ",a.cs_id,b.CMR_LST_RDG_DATE,b.CMR_NOOFDAYS,b.CMR_WTP,b.CMR_PREV_RDG_DATE,b.CMR_LST_RDG_DAYS2 ,a.BM_YEAR,a.BM_CYCLE_ID, "
            + "b.CMR_LST_RDG,a.bm_no,a.bm_id_aq9,i.CS_CCN,i.CS_CCNSTATUS,a.BILL_CONSUMPTION_BILLED,b.EXTRA_CONSUMPTION,i.CS_DATE,c.tax_5,a.BM_BILLDT, i.BILLING_RULE,i.CS_LINK_CS_ID from tb_wt_bill_mas a,tb_wt_meter_reading b,TB_WT_CSMR_INFO i, "
            +
            "(select BM_IDNO,sum(tax_1) tax_1,sum(tax_2) tax_2,sum(tax_3) tax_3,sum(tax_4) tax_4,sum(tax_5) tax_5 from (\r\n" +
            "select X.BM_IDNO,tax_id,case when tax_id=1 then sum(bd_cur_taxamt) end  tax_1,\r\n" +
            "case when tax_id=2 then sum(bd_cur_taxamt) end  tax_2, case when tax_id=3 then sum(bd_cur_taxamt) end  tax_3, case when tax_id=4 then sum(bd_cur_taxamt) end  tax_4,case when tax_id=(select tax_id from tb_tax_mas where tax_desc='Surcharge') then sum(bd_cur_taxamt) end tax_5\r\n"
            +
            "from tb_wt_bill_det X, (select BM_IDNO from tb_wt_bill_mas  where BM_YEAR=:BM_YEAR AND BM_CYCLE_ID=:BM_CYCLE_ID AND \r\n"
            +
            "CS_ID =:CS_ID and ISDELETED='N') Y WHERE X.BM_IDNO=Y.BM_IDNO group by X.BM_IDNO,tax_id) x group by  BM_IDNO) c\r\n"
            +
            "where a.BM_year=b.CMR_FY_ID and a.BM_CYCLE_ID=CMR_CYCLE_ID and a.cs_id=b.CMR_CCN_ID and a.isdeleted='N' and b.isdeleted='N' and a.BM_IDNO=c.BM_IDNO and a.CS_ID=i.CS_ID ", nativeQuery = true)
    List<Object[]> FindBillCycleFinYearAndCsidn(@Param("BM_CYCLE_ID") Long cycle, @Param("BM_YEAR") Long finYear,
            @Param("CS_ID") Long csidn);

    @Query("select b from TbWtBillMasEntity b where b.bmYear=:bmYear and b.cycleId=:cycleId and b.csIdn in (:csIdn) and  b.isDeleted='N' and b.aq9Flag is null")
    List<TbWtBillMasEntity> fetchBillforCycle(@Param("cycleId") Long cycle, @Param("bmYear") Long finYear,
            @Param("csIdn") List<Long> ccnList);

    @Query("select b from TbWtPriorbill b where b.ccnNumber=:ccnNm and b.isbillpaid='N' and b.isdeleted='N' order by b.priorbillId asc")
    List<TbWtPriorbill> getOldBillsByCcnNumber(
            @Param("ccnNm") String ccnNm);

    @Modifying
    @Query("update TbWtPriorbill bm set bm.isbillpaid=:flag,bm.paidamount=:paidamount,bm.paidAddCharge=:addCharge,bm.paidMrentCharge=:meterRent,bm.paidWaterCharge=:waterCharge,bm.paidSewCharge=:sewrage where bm.priorbillId=:billIds")
    void updateOldBillMas(@Param("flag") String flag, @Param("billIds") Long billId, @Param("paidamount") BigDecimal paidamount,
            @Param("addCharge") BigDecimal addCharge, @Param("meterRent") BigDecimal meterRent,
            @Param("waterCharge") BigDecimal waterCharge, @Param("sewrage") BigDecimal sewrage);

    @Query("select cs.csIdn, cs.csName,cs.fifo from  TbWtCsmrInfoEntity cs where cs.csCcn=:ccnNm")
    Object[] getCsmrInfoByCcnNum(@Param("ccnNm") String ccnNm);

    /*
     * @Query("select pg.pgId,pg.pgName,pg.pgUrl from PGBankDetail pg where pg.pgName=:bankName") Object[]
     * getPgBankList(@Param("bankName") String bankName);
     */
    /*
     * @Query("select pm.parValue,pm.parName from PGBankParameter pm where pm.pgId=:pgId") List<Object[]>
     * getpgBankParamList(@Param("pgId") Long pgId);
     */

    @Query("select b from TbWtBillMasEntity b where b.csIdn=:csIdn and b.orgid=:orgid and b.bmPaidFlag='N' and b.isDeleted='N' and b.bmAuthFlag='Y' and (b.aq9Flag !='CR' or b.aq9Flag is null) order by b.bmIdno desc")
    List<TbWtBillMasEntity> getLatestBillByCsidn(@Param("csIdn") Long csIdn, @Param("orgid") long orgid, Pageable pageable);

    @Query("select b from TbWtBillMasEntity b where b.csIdn=:csIdn and b.orgid=:orgid and b.isDeleted='N' and b.bmAuthFlag='Y' and (b.aq9Flag !='CR' or b.aq9Flag is null) order by b.bmIdno asc")
    List<TbWtBillMasEntity> getBillMasterListByCsidnForReversalBill(@Param("csIdn") Long csIdn, @Param("orgid") Long orgId);

    @Query(value = "SELECT * FROM TB_WT_BILL_MAS WHERE BM_NO=:billNo AND CS_ID= (SELECT CS_ID FROM TB_WT_CSMR_INFO WHERE CS_CCN=:connectionNo) AND ORGID=:orgId\r\n"
            +
            "AND BM_BILL_APPROVED='Y' AND BM_BILL_DISPUTE!='Y' AND BM_BILL_STAT IS NULL AND BM_PAID_FLAG = 'N'", nativeQuery = true)
    List<Object[]> fetchBillByBillNoAndConnectionNo(@Param("connectionNo") String connectionNo, @Param("billNo") String billNo,
            @Param("orgId") Long orgId);

    @Query(value = "select receipt_id from tb_bill_mas where bm_bill_disp_id= (select bm_idno from tb_wt_bill_mas where BM_NO=:billNo) limit 1;", nativeQuery = true)
    Object getDepositBillPaymentStatus(@Param("billNo") String billNo);
    
    @Query(value = "select p.LOC_ID from TB_LOCATION_MAS p where (p.LOC_UNDER_LOCATION in(select q.LOC_ID from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) or p.LOC_ID in\r\n" + 
    		"(select r.LOC_ID from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId))) and upper(p.loc_name_reg) not like '%Zone%'", nativeQuery = true)
    List<Object> getLocationMasList(@Param("locId") Long locId);
    

    @Query("select b from TbWtPriorbill b where b.orgid=:orgId and b.priorbillId in (:priorbillIdList)")
    List<TbWtPriorbill> getPriorbillByBillIds(
            @Param("priorbillIdList") List<Long> priorbillIdList, @Param("orgId") Long orgId);
    
    @Query("select b from TbWtBillMasEntity b where b.bmNo=:BM_NO and b.aq9Flag is not null  and b.bmAuthFlag='Y' and b.bmbillDispute!='Y' ")
    TbWtBillMasEntity findByBmNoAndaq9FlagNotNull(@Param("BM_NO") String billNo);
    
    @Query(value = "SELECT\r\n" + 
    		"  Count(*)\r\n" + 
    		"FROM  (select b.bm_idno,b.bm_cycle_id,b.bm_year,b.bill_consumption_billed,b.bm_billdt,a.cs_ccn,a.cs_ccnstatus,\r\n" + 
    		"a.cs_cod_dwzid3,a.cs_link,a.cs_cod_dwzid2,a.cs_id,a.cs_eswaterreq,a.cs_meter_id,a.fq_id,a.cs_name,a.cs_mname,a.cs_lname,a.cs_email,a.cs_noofusers,\r\n" + 
    		"a.cs_nooftaps,a.cs_meteredccn,a.cs_ccnsize,a.cs_no_of_families,a.cs_rate_code,a.billing_rule,a.cs_trm_group1,\r\n" + 
    		"a.cs_trm_group2,a.cs_trm_group3,a.cs_trm_group4,a.cs_trm_group5,a.group_category,a.group_code,a.no_of_flats,a.slum_n_nslum,a.loc_id\r\n" + 
    		"        from tb_wt_bill_mas b, tb_wt_csmr_info a where  a.loc_id =:locId AND\r\n" + 
    		"       a.isdeleted = :isDeleted AND b.isdeleted = :isDeleted \r\n" + 
    		"         and a.cs_id=b.cs_id and b.bm_bill_type = :bmBillType and b.bm_bill_approved = :designationCode\r\n" + 
    		"        ) a,\r\n" + 
    		"    		 tb_wt_meter_reading c \r\n" + 
    		"    		WHERE \r\n" + 
    		"    		 a.CS_ID = c.CMR_CCN_ID AND \r\n" + 
    		"    		 a.BM_YEAR = c.CMR_FY_ID AND \r\n" + 
    		"    		 a.BM_CYCLE_ID = c.CMR_CYCLE_ID AND \r\n" + 
    		"    		 c.ISDELETED = :isDeleted", nativeQuery = true)
    Integer fetchBillAprvalCountForDash(@Param("designationCode") String designationCode, @Param("locId") Long locId,
    		@Param("isDeleted") char isDeleted, @Param("bmBillType") Long bmBillType);
    
    @Query(value = "SELECT\r\n" + 
    		"  Count(*)\r\n" + 
    		"FROM  (select b.bm_idno,b.bm_cycle_id,b.bm_year,b.bill_consumption_billed,b.bm_billdt,a.cs_ccn,a.cs_ccnstatus,\r\n" + 
    		"a.cs_cod_dwzid3,a.cs_link,a.cs_cod_dwzid2,a.cs_id,a.cs_eswaterreq,a.cs_meter_id,a.fq_id,a.cs_name,a.cs_mname,a.cs_lname,a.cs_email,a.cs_noofusers,\r\n" + 
    		"a.cs_nooftaps,a.cs_meteredccn,a.cs_ccnsize,a.cs_no_of_families,a.cs_rate_code,a.billing_rule,a.cs_trm_group1,\r\n" + 
    		"a.cs_trm_group2,a.cs_trm_group3,a.cs_trm_group4,a.cs_trm_group5,a.group_category,a.group_code,a.no_of_flats,a.slum_n_nslum,a.loc_id\r\n" + 
    		"        from tb_wt_bill_mas b, tb_wt_csmr_info a where  a.loc_id IN (:locId) AND\r\n" + 
    		"       a.isdeleted = :isDeleted AND b.isdeleted = :isDeleted \r\n" + 
    		"         and a.cs_id=b.cs_id and b.bm_bill_type = :bmBillType and b.bm_bill_approved = :designationCode\r\n" + 
    		"        ) a,\r\n" + 
    		"    		 tb_wt_meter_reading c \r\n" + 
    		"    		WHERE \r\n" + 
    		"    		 a.CS_ID = c.CMR_CCN_ID AND \r\n" + 
    		"    		 a.BM_YEAR = c.CMR_FY_ID AND \r\n" + 
    		"    		 a.BM_CYCLE_ID = c.CMR_CYCLE_ID AND \r\n" + 
    		"    		 c.ISDELETED = :isDeleted", nativeQuery = true)
    Integer fetchBillAprvalCountForAEWWAndDYHE(@Param("designationCode") String designationCode, @Param("locId") List<BigInteger> locId,
    		@Param("isDeleted") char isDeleted, @Param("bmBillType") Long bmBillType);

    @Query(value = "select DISTINCT p.LOC_NAME_ENG from TB_LOCATION_MAS p where  p.LOC_ID IN (:locId) order by LOC_NAME_ENG asc", nativeQuery = true)
    List<String> getLocationMasWardNameList(@Param("locId") List<BigInteger> locId);
    
    @Query(value = "select DISTINCT p.LOC_ID from TB_LOCATION_MAS p where  p.LOC_NAME_ENG  = :wardName ", nativeQuery = true)
    Long getLocationMasLocIdList(@Param("wardName") String wardName);
    
    @Query("select cs from TbWtCsmrInfoEntity cs where cs.csIdn = :csIdn")
    TbWtCsmrInfoEntity fetchCsmrInfoByCsId(@Param("csIdn") Long csIdn);
    
    @Query(value = "select * from TB_WT_BILL_MAS where ISDELETED='N' and BM_BILL_APPROVED  in ('Y','P') and BM_BILL_TYPE = 10  and bm_bill_dispute not in ('Y','R') \r\n" + 
            "                and bm_bill_stat is null and cs_id in  (select cs_id from TB_WT_BILL_MAS where BM_NO = :billNo) and bm_todt <(\r\n" + 
            "                select bm_todt from TB_WT_BILL_MAS where BM_NO = :billNo) and BM_CMR_ID in (select CMR_ID from tb_wt_meter_reading a  where a.CMR_CCN_ID=(select cs_id from TB_WT_BILL_MAS where BM_NO = :billNo) and a.CMR_CPD_MTRSTATUS not in ((select CPD_ID from tb_comparam_det where CPD_VALUE='COF' and CPM_ID=(\r\n" + 
            "            select CPM_ID from tb_comparam_mas where CPM_PREFIX='MST')))) order by bm_todt desc limit 12", nativeQuery = true)
    List<TbWtBillMasEntity> getLatest12BillByBillNo(@Param("billNo") String billNo);
    
    @Query(value = "select * from TB_WT_BILL_MAS where ISDELETED='N' and BM_BILL_APPROVED  in ('Y','P') and BM_BILL_TYPE = 10  and bm_bill_dispute not in ('Y','R') \r\n" + 
            "                and bm_bill_stat is null and cs_id in  (select cs_id from TB_WT_BILL_MAS where BM_NO = :billNo) and bm_todt <(\r\n" + 
            "                select bm_todt from TB_WT_BILL_MAS where BM_NO = :billNo) and BM_CMR_ID in (select CMR_ID from tb_wt_meter_reading a  where a.CMR_CCN_ID=(select cs_id from TB_WT_BILL_MAS where BM_NO = :billNo) and a.CMR_CPD_MTRSTATUS not in ((select CPD_ID from tb_comparam_det where CPD_VALUE='COF' and CPM_ID=(\r\n" + 
            "            select CPM_ID from tb_comparam_mas where CPM_PREFIX='MST')))) order by bm_todt desc limit 4", nativeQuery = true)
    List<TbWtBillMasEntity> getLatest4BillByBillNo(@Param("billNo") String billNo);
    
    @Query(value = "select * from TB_WT_BILL_MAS where  ISDELETED='N' and BM_NO = :billNo", nativeQuery = true )
    TbWtBillMasEntity findByBmNoActive(@Param("billNo") String billNo);
    
    @Query(value = "select * from report_merge_duplicate_bill a where a.aproval_dt=:billDate and a.BILL_PRINT='Y' and status='DONE'", nativeQuery = true )
    List<Object[]> getGeneratedBillsOnDate(@Param("billDate") Date billDate);
}

