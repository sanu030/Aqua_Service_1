package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.water.constant.QueryConstants;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

/**
 * Repository : TbWtBillMas.
 */
public interface TbWtBillMasJpaRepository
        extends
        PagingAndSortingRepository<TbWtBillMasEntity, Long> {

    /**
     * @param billPrintIds
     * @param orgid
     * @return
     */
    @Query(QueryConstants.WATER_MODULE_QUERY.BILL_MAS_QUERY.BILL_MAS_PRINT)
    List<Object[]> getBillPrintingData(
            @Param("billIds") List<Long> billPrintIds,
            @Param("orgId") long orgid);

    /**
     * @param csCcn
     * @param orgid
     * @return
     */
    @Query("select b from TbWtCsmrInfoEntity b where b.csCcn=:csCcn and b.orgId=:orgId")
    TbWtCsmrInfoEntity getCsIdnByConnectionNumber(@Param("csCcn") String csCcn, @Param("orgId") Long orgId);

    /**
     * @param csIdn
     * @param orgid
     * @param billFrom
     * @param billTo
     * @return
     */
    @Query("select b from TbWtBillMasEntity b where b.csIdn=:csIdn and b.orgid=:orgid and b.bmFromdt=:billFrom and b.bmTodt=:billTo and b.isDeleted='N'  order by  b.bmIdno desc ")
    List<TbWtBillMasEntity> getBillMasterbyCsidnFromDateToDAte(@Param("csIdn") Long csIdn,
            @Param("orgid") long orgid, @Param("billFrom") Date billFrom, @Param("billTo") Date billTo);

    @Query("select b.csMeteredccn,max(bm.bmIdno) from TbKCsmrInfoMH b,TbWtBillMasEntity bm where bm.csIdn=b.csIdn and bm.orgid=b.orgId "
            + " and b.csIdn=:csIdn and b.orgId=:orgId and bm.isDeleted='N' ")
    List<Object[]> fetchConnectionDataAndBillId(@Param("csIdn") Long csIdn, @Param("orgId") Long orgid);

    @Query("select bd.bdCurTaxamt from TbWtBillDetEntity bd join bd.bmIdNo bm where bm.bmIdno=bd.bmIdNo.bmIdno and bm.orgid=bd.orgid "
            + " and bm.csIdn=:csIdn and bm.orgid=:orgId and bd.taxId=:waterChargeTaxId and bm.bmIdno in (select max(b.bmIdno) from TbWtBillMasEntity b "
            + " where b.csIdn=:csIdn and b.orgid=:orgId and b.isDeleted='N' and b.bmAuthFlag ='Y' ) ")
    Double fetchPreviousWaterChargeAmount(@Param("csIdn") Long csIdn, @Param("orgId") Long orgid,
            @Param("waterChargeTaxId") Long waterChargeTaxId);

    @Query(value = "select round(sum(a.cmr_consumption)/count(1),1) as average from "
            + "(select (@rownum\\:=@rownum + 1) AS rnk, a.* from tb_wt_meter_reading a, " +
            "    (SELECT @rownum\\:=0) r where cmr_ccn_id=:csIdn order by cmr_lst_rdg_date desc) a  " +
            "    where rnk <4 group by cmr_ccn_id  ", nativeQuery = true)
    Double fetchAverage3Consumption(@Param("csIdn") Long csIdn);

    @Query(value = "select a.cs_ccn, c.CS_PHONE_NO,b.BM_BILLDT,b.BM_DUEDATE,d.CYCLE_DISPLAYAS,b.BM_YEAR,b.BM_NO,b.BM_TOTAL_BAL_AMOUNT, "
            +
            "b.BM_TOTAL_OUTSTANDING,b.BM_TOTAL_ARREARS_WITHOUT_INT,e.FA_YEARID,concat(Date_format(e.FA_FROMDATE,'%Y'),'-',Date_format(e.FA_TODATE,'%Y')),c.CS_EMAILID,b.BM_IDNO,a.BILL_PRINT "
            +
            "from tb_wt_csmr_info a, tb_wt_bill_mas b, tb_wt_csmr_add c,ABM_CYCLE_MASTER d,tb_financialyear e " +
            "where a.CS_ID=b.CS_ID " +
            "and b.BM_CYCLE_ID = d.CYCLE_ID " +
            "and b.BM_FROMDT between e.FA_FROMDATE and e.FA_TODATE and  b.BM_TODT between e.FA_FROMDATE and e.FA_TODATE " +
            "and a.cs_id=c.cs_id " +
            "and ( b.BM_BILL_APPROVAL_DATE between :date  and :endDate )" +
            "and b.BM_BILL_DISPUTE !='Y'  AND B.BM_BILL_APPROVED='Y' ", nativeQuery = true)
    List<Object[]> fetchBillDetailForSmsAndEmail(@Param("date") Date date,@Param("endDate") Date endDate);

    @Query("select b from TbWtBillMasEntity b where b.csIdn in(:csIdn) and b.cycleId=:cycle and b.bmYear=:finYear and b.bmAuthFlag!='Y' and b.isDeleted='N' ")
    List<TbWtBillMasEntity> checkForChildBillFlag(@Param("csIdn") List<Long> childCsIdn, @Param("cycle") Long cycle,
            @Param("finYear") Long finYear);

    @Query("select b from TbWtBillMasEntity b where b.mtrReadingId=:cmrId and b.bmAuthFlag!='Y' and b.isDeleted='N' ")
    TbWtBillMasEntity checkBillFlagForConnection(@Param("cmrId") Long cmrId);
    
    //Defect. #121991
    @Query("select b from TbWtBillMasEntity b where b.isDeleted='N' and b.csIdn=(select a.csIdn from TbWtCsmrInfoEntity a where a.csCcn=:csCcn) and  b.bmAuthFlag IN ('A','M','S','E','H') order by b.bmIdno desc")
    List<TbWtBillMasEntity> checkAllBillFlagForConnection(@Param("csCcn") String csCCn);

    TbWtBillMasEntity findByBmNoAndOrgid(String billNo, long orgid);

    TbWtBillMasEntity findByParentBillId(long bmIdno);

    @Query(value = "select b.CMR_LST_RDG_DATE,b.CMR_NOOFDAYS,b.CMR_WTP,b.CMR_PREV_RDG_DATE,b.CMR_LST_RDG_DAYS2,b.CMR_LST_RDG,b.CMR_CPD_MTRSTATUS,b.CMR_CPD_GAP,a.CS_CCN,a.CS_CCNSTATUS,a.BILLING_RULE ,a.CS_LINK_CS_ID "
            + " from tb_wt_meter_reading  b ,tb_wt_csmr_info a  where b.CMR_ID=:mtrId and a.CS_ID=b.CMR_CCN_ID ", nativeQuery = true)
    List<Object[]> findMeterReadingById(@Param("mtrId") Long aqCmrId);

    @Query("select b from TbWtBillMasEntity b where b.csIdn in(:csIdn) and b.cycleId=:cycle and b.bmYear=:finYear and b.bmBillType=:bmBillType and b.isDeleted='N'  ")
    List<TbWtBillMasEntity> fetchBillsForCycle(@Param("finYear") Long finYear, @Param("cycle") Long cycle,
            @Param("csIdn") List<Long> csidn, @Param("bmBillType") Long billtype10);
    
    @Query("select b from TbWtBillMasEntity b where b.csIdn=:csIdn and b.cycleId=:cycle and b.bmYear=:finYear and b.bmBillType=:bmBillType and b.isDeleted='N'  ")
    List<TbWtBillMasEntity> fetchBillsForDuplicateBillEntry(@Param("finYear") Long finYear, @Param("cycle") Long cycle,
            @Param("csIdn") Long csidn, @Param("bmBillType") Long billtype10);

    @Query("select b.oldCcnContactName,b.oldCcnId from TbWtOldCcnMasterEntity b where b.oldCcnNumber=:ccnNm")
    Object[] getCsNameByConnectionNumber(@Param("ccnNm") String ccnNm);
    
    @Query("select b from TbWtBillMasEntity b where b.mtrReadingId=:mtrReadingId and b.isDeleted <> 'Y' and b.orgid=:orgId")
    List<TbWtBillMasEntity> fetchBillfromMeterReadingId(@Param("mtrReadingId") long mtrReadingId, @Param("orgId") long orgId);

    @Transactional
    @Modifying
    @Query("update TbWtBillMasEntity set isdeleted='Y' where bm_cmr_id=:mtrReadingId")
    void updateExistingBill(@Param("mtrReadingId") long mtrReadingId);

    /*changes in query for fething latest bill order by bm_billdate and bm_no-Manish Chaurasiya*/
    @Query(value = "select a.BM_CMR_ID,a.BM_TOTAL_AMOUNT,a.bm_no,a.BM_BILLDT,a.BM_YEAR,c.CMR_CYCLE_ID,c.CMR_CPD_MTRSTATUS,a.BM_TOTAL_OUTSTANDING, a.BM_BILL_APPROVAL_DATE from tb_wt_bill_mas a, tb_wt_csmr_info b, tb_wt_meter_reading c where b.cs_ccn=:ConnectionNo and a.CS_ID=b.cs_id\n"
            +
            "and a.BM_CMR_ID=c.cmr_id and a.bm_bill_type=10 and a.ISDELETED='N' and c.ISDELETED='N' and b.ORGID=:OrgId  order by bm_billdt desc,BM_IDNO desc limit 1", nativeQuery = true)
    List<Object[]> fetchLatestBill(@Param("ConnectionNo") String ConnectionNo, @Param("OrgId") Long OrgId);

    @Modifying
    @Query(value = "update WtMtrDetEntity  set isdeleted='Y',deleteRemark=:deleteRemark where cmrId=:mtrReadingId")
    void updateMeterReadingbyMeterId(@Param("mtrReadingId") long mtrReadingId, @Param("deleteRemark") String deleteRemark);

    @Query("select a from TbWtCsmrInfoEntity a where a.csIdn=:csIdn")
    TbWtCsmrInfoEntity getCsmrInfoBy(@Param("csIdn") long csIdn);

    @Query(value = "select d.cs_id,a.CMR_ID,A.CMR_FY_ID,A.CMR_CYCLE_ID,A.CMR_CPD_MTRSTATUS, A.CMR_LST_RDG_DATE, A.CMR_LST_RDG \n" +
            "from tb_wt_meter_reading a,abm_cycle_master b,TB_FINANCIALYEAR c, tb_wt_csmr_info d\n" +
            "where A.CMR_FY_ID=c.FA_YEARID and A.CMR_CYCLE_ID=b.CYCLE_ID and a.CMR_CCN_ID=d.cs_id and d.cs_ccn=:connectionNo and d.ORGID=:OrgId and a.ISDELETED='N'\n"
            +
            "order by C.FA_FROMDATE desc, CYCLE_MON_ORDER desc limit 1", nativeQuery = true)
    List<Object[]> fetchLatestMeterReadingByCnn(@Param("connectionNo") String ConnectionNo, @Param("OrgId") long OrgId);

    @Query("select a from TbWtBillMasEntity  a where a.mtrReadingId=:cmrId")
    TbWtBillMasEntity fetchBillByCsId(@Param("cmrId") Long cmrId);

    /**
     * @param csCcn
     * @param orgid
     * @return
     */
    @Query("select b from TbWtCsmrInfoEntity b where b.csCcn=:csCcn")
    TbWtCsmrInfoEntity getCsIdnByConnectionNumber(@Param("csCcn") String csCcn);

    @Transactional
    @Modifying
    @Query("update TbWtBillMasEntity set bmbillDispute=:billDisputeFlag where bmIdno=:billNo")
    void updateBillDisputeFlag(@Param("billNo") Long billNo, @Param("billDisputeFlag") String billDisputeFlag);

    @Query(value = "select cs_id,cs_ccnstatus,(select (select count(2) from TB_WT_REJECTED_BILL where bill_id=x.BM_IDNO) rejected_count\n"
            +
            "from tb_wt_bill_mas x,abm_cycle_master y,TB_FINANCIALYEAR c where x.BM_YEAR=c.FA_YEARID \n" +
            "and x.BM_CYCLE_ID=y.CYCLE_ID and x.cs_ID=a.cs_id and x.ISDELETED='N' order by C.FA_FROMDATE desc, \n" +
            "CYCLE_MON_ORDER desc limit 1) BM_IDNO,a.cs_ccn from tb_wt_csmr_info a  where cs_id in (:childCsIdn)", nativeQuery = true)
    List<Object[]> checkForBillIsRejected(@Param("childCsIdn") List<Long> childCsIdn);

    @Query("select b.bmNo from TbWtBillMasEntity b where b.orgid=:orgId and b.bmIdno in(:bmIdnoList)")
    List<String> getListOfBillNoByBillId(@Param("orgId") Long orgId, @Param("bmIdnoList") List<Long> bmIdnoList);

    @Query("select b from TbWtBillMasEntity b where b.orgid=:orgId and b.bmIdno in(:bmIdnoList)")
    List<TbWtBillMasEntity> getListOfBillsByBillId(@Param("orgId") Long orgId, @Param("bmIdnoList") List<Long> bmIdnoList);
    
    
    
   /* select COUNT(1) from tb_receipt_det a, tb_wt_bill_mas b, tb_wt_csmr_info c where a.BM_IDNO=b.BM_IDNO and b.BM_CYCLE_ID=:cycleId and b.bm_year=:financialYearId
  and c.CS_ID=b.CS_ID and b.BM_BILL_TYPE=10 and b.ISDELETED='N' and c.CS_ID IN (:csIdList);*/
    
    @Query(value = "select   (          \n" + 
            "(SELECT count(*) FROM tb_wt_bill_mas WHERE BM_BILL_APPROVED = 'Y' AND \n" + 
            "BM_PAID_FLAG = 'Y' AND  BM_CYCLE_ID = :cycleId AND  bm_year = :financialYearId AND \n" + 
            "BM_BILL_TYPE = 10 AND  ISDELETED = 'N' AND   cs_id IN (:csIdList))\n" + 
            "+\n" + 
            "(select count(*) from tb_wt_bill_mas a where BM_TOTAL_AMOUNT > (BM_TOTAL_BAL_AMOUNT) and   \n" + 
            "BM_BILL_APPROVED = 'Y' and BM_CYCLE_ID = :cycleId AND  bm_year = :financialYearId AND \n" + 
            "BM_BILL_TYPE = 10 AND BM_PAID_FLAG='N' and cs_id in (:csIdList))) a", nativeQuery = true)
    Object checkForBillIsPaid(@Param("csIdList") List<Long> csIdList, @Param("cycleId") Long cycleId,
            @Param("financialYearId") Long financialYearId);
    
   @Transactional
   @Modifying
   @Query("UPDATE TbWtBillMasEntity SET isdeleted='Y', deletedDate=:deletedDate, deletedBy=:deletedBy WHERE bmYear=:financialYearId AND cycleId=:cycleId AND csIdn IN (:childCsIdn)")
    Integer updateLatestBillByCsId(@Param("childCsIdn") List<Long> childCsIdn, @Param("financialYearId") Long financialYearId,
            @Param("cycleId") Long cycleId, @Param("deletedDate") Date deletedDate, @Param("deletedBy") Long deletedBy);
    
   @Transactional
   @Modifying
   @Query(value="UPDATE WtMtrDetEntity SET isdeleted='Y',deleteRemark=:deleteRemark WHERE  cmrCycleId=:cycleId AND cmrFyId=:financialYearId AND cmrCcnId IN(:childCsIdn)")
    Integer updateMeterReadingbyCsId(@Param("childCsIdn") List<Long> childCsIdn, @Param("financialYearId") Long financialYearId,
            @Param("cycleId") Long cycleId, @Param("deleteRemark") String deleteRemark);

    /*
     * @Query("select b from TbWtBillMasEntity b where b.mtrReadingId=:mtrReadingId and b.isDeleted <> 'Y' and b.orgid=:orgId")
     * List<TbWtBillMasEntity> fetchBillfromMeterReadingId(@Param("mtrReadingId") long mtrReadingId, @Param("orgId") long orgId);
     */
   
    @Query(value = "select A.BM_NO,A.BM_IDNO,D.CMR_ID,A.CS_ID,A.BALANCE_ARREAR_INTEREST,A.balance_surcharge  from tb_wt_bill_mas A,abm_cycle_master B,tb_financialyear C,tb_wt_meter_reading D \n"
            +
   		"where A.BM_CYCLE_ID=B.CYCLE_ID \n" + 
   		"and A.BM_YEAR=C.FA_YEARID \n" + 
   		"and A.BM_CMR_ID=D.cmr_id\n" + 
   		"and A.CS_ID IN (:csIdList) \n" + 
   		"AND A.BM_CYCLE_ID=:cycle \n" + 
   		"AND BM_YEAR=:financialYear \n" + 
   		"AND A.ISDELETED='N'\n" + 
   		"AND A.BM_PAID_FLAG='N'\n" + 
            "ORDER BY A.BM_BILLDT DESC,A.BM_IDNO desc", nativeQuery = true)
    List<Object[]> fetchAllBillsFromCsIdAndFinancialAndCycleId(@Param("csIdList") List<Long> csIdList, @Param("cycle") Long cycle,
            @Param("financialYear") Long financialYear);
    
    /*query for fetching bill is aprrove or not-Manish Chaurasiya*/
    @Query(value ="SELECT COUNT(1) FROM TB_WT_BILL_MAS WHERE BM_CYCLE_ID=:cycleId AND BM_YEAR=:financialYearId AND  BM_BILL_TYPE=10 AND ISDELETED='N' AND BM_PAID_FLAG='N' AND BM_BILL_APPROVED!='Y'  AND CS_ID IN (:csIdList);", nativeQuery = true)
    Object checkBillApprvFlag(@Param("csIdList") List<Long> csIdList,@Param("cycleId") Long cycleId,@Param("financialYearId") Long financialYearId);
    
    /**  */
    @Query(value ="select count(1) from report_merge_duplicate_bill where status='DONE' and location_id= :locId and APROVAL_DT = :genDt ;", nativeQuery = true)
    Object checkBillGenerated(@Param("locId") Long locId,@Param("genDt") Date genDt);
    
    @Query(value="SELECT\n" + 
    		"  *\n" + 
    		"FROM\n" + 
    		"  tb_wt_bill_mas\n" + 
    		"WHERE\n" + 
    		"  cs_id =:cs_id AND\n" + 
    		"  isdeleted = 'N' AND\n" + 
    		"  bm_bill_dispute != 'Y' AND\n" + 
    		"  BM_BILL_APPROVED = 'Y' AND\n" + 
    		"  (BM_BILL_STAT != 'CR' OR\n" + 
    		"   BM_BILL_STAT IS NULL)\n" + 
    		"ORDER BY\n" + 
    		"  bm_idno DESC\n" + 
    		"LIMIT 1,1",nativeQuery = true)
   TbWtBillMasEntity getBillListByCsId(@Param("cs_id") Long cs_id);
    
   @Query(value="select * from tb_wt_bill_mas where bm_cmr_id=:cmrId",nativeQuery = true)
   TbWtBillMasEntity getBillByCmrId(@Param("cmrId") long cmrId);
   
   
   @Query(value = "SELECT\n" + 
   		"  count(1)\n" + 
   		"FROM\n" + 
   		"  tb_wt_bill_mas bill\n" + 
   		" ,tb_receipt_det det\n" + 
   		"WHERE\n" + 
   		"  bill.BM_BILL_APPROVED = 'Y' AND\n" + 
   		"  bill.BM_PAID_FLAG = 'Y' AND\n" + 
   		"  bill.BM_CYCLE_ID = :cycleId AND\n" + 
   		"  bill.bm_year = :financialYearId AND\n" + 
   		"  bill.BM_BILL_TYPE = 10 AND\n" + 
   		"  bill.ISDELETED = 'N' AND\n" + 
   		"  bill.BM_TOTAL_AMOUNT = 0.0 AND\n" + 
   		"  bill.BM_IDNO = det.BM_IDNO AND\n" + 
   		"  bill.cs_id IN (:csIdList)", nativeQuery = true)
   Object checkZeroAmountBill(@Param("csIdList") List<Long> csIdList, @Param("cycleId") Long cycleId,
           @Param("financialYearId") Long financialYearId);
    
   @Query(value = "SELECT\n" + 
   		"  A.BM_NO,\n" + 
   		"  A.BM_IDNO,\n" + 
   		"  D.CMR_ID,\n" + 
   		"  A.CS_ID,\n" + 
   		"  A.BALANCE_ARREAR_INTEREST\n" + 
   		"FROM\n" + 
   		"  tb_wt_bill_mas A,\n" + 
   		"  abm_cycle_master B,\n" + 
   		"  tb_financialyear C,\n" + 
   		"  tb_wt_meter_reading D\n" + 
   		"WHERE\n" + 
   		"  A.BM_CYCLE_ID = B.CYCLE_ID AND\n" + 
   		"  A.BM_YEAR = C.FA_YEARID AND\n" + 
   		"  A.BM_CMR_ID = D.cmr_id AND\n" + 
   		"  A.CS_ID IN (:csIdList) AND\n" + 
   		"  A.BM_CYCLE_ID = :cycle AND\n" + 
   		"  BM_YEAR = :financialYear AND\n" + 
   		"  A.ISDELETED = 'N'\n" + 
   		"ORDER BY\n" + 
   		"  A.BM_BILLDT DESC,\n" + 
   		"  A.BM_IDNO DESC", nativeQuery = true)
   List<Object[]> fetchAllBillsFromCsIdAndFinancialAndCycleIdForZeroAmount(@Param("csIdList") List<Long> csIdList, @Param("cycle") Long cycle,
           @Param("financialYear") Long financialYear);
   
   
   
   @Query("select b from TbWtBillMasEntity b where b.csIdn=:cmrCcnId and bmYear=:cmrFyId and cycleId=:bmCycleId and b.bmAuthFlag!='Y' and b.isDeleted='N' ")
   TbWtBillMasEntity checkBillFlagForConnectionIsNotApproved(@Param("cmrCcnId") Long cmrId,@Param("bmCycleId")  Long bmCycleId,@Param("cmrFyId")  Long cmrFyId  );

   //ENH 102063 BBPS implementation for Aqua   
   @Query("SELECT count(*) FROM  TbWtCsmrInfoEntity b  WHERE b.csCcn=:csCcn  and b.orgId=:orgId")
   Long getCountByCcnNo(@Param("csCcn") String csCcn, @Param("orgId") Long orgId);
   
   @Query("select b from TbWtBillMasEntity b where b.orgid=:orgId and b.bmNo in(:bmNos) and b.csIdn=:csIdn")
   List<TbWtBillMasEntity> getListOfBillsBybmNo(@Param("orgId") Long orgId, @Param("bmNos") List<String> bmNos,@Param("csIdn") Long csIdn);
   
   @Query(value = "select CYCLE_DISPLAYAS,BM_NO,BM_FROMDT,BM_TODT \n" +
           "from TB_WT_BILL_MAS a,abm_cycle_master b where b.CYCLE_ID =a.BM_CYCLE_ID and a.CS_ID=:csIdn and a.ORGID=:OrgId and a.BM_NO in(:bmNos) and a.ISDELETED='N'", nativeQuery = true)
   List<Object[]> fetchCycleByCsIdn(@Param("csIdn") Long csIdn, @Param("OrgId") long OrgId,@Param("bmNos") List<String> bmNos);
   
   @Query(value = "select d.cs_ccn,d.CS_CCNSTATUS,d.CS_DATE,(select CPD_DESC from tb_comparam_det where CPD_ID=d.SLUM_N_NSLUM),\n" + 
   		"(select CPD_DESC from tb_comparam_det where CPD_ID=d.CS_METEREDCCN),\n" + 
   		"d.NO_OF_FLATS,(select CPD_DESC from tb_comparam_det where CPD_ID=d.CS_CCNSIZE),\n" + 
   		"(select COD_DESC from tb_comparent_det where COD_ID=d.CS_CCNCATEGORY1),\n" + 
   		"(select CPD_DESC from tb_comparam_det where CPD_ID=d.GROUP_CATEGORY),\n" + 
   		"d.PM_PROP_NO,\n" + 
   		"(select CPD_DESC from tb_comparam_det where CPD_ID=e.MM_MTRMAKE),\n" + 
   		"(select CPD_DESC from tb_comparam_det where CPD_ID=e.MM_METER_SIZE_ID),\n" + 
   		"f.CS_ADDRESS_LINE1,f.CS_ADDRESS_LINE2,f.CS_ADDRESS_LINE3,f.CS_ADDRESS_LINE4 ,\n" + 
   		"(select CPD_VALUE from tb_comparam_det where CPD_ID=A.CMR_CPD_MTRSTATUS ),d.cs_id,\n" + 
   		"a.CMR_ID,A.CMR_FY_ID,A.CMR_CYCLE_ID\n" + 
   		"from tb_wt_meter_reading a,abm_cycle_master b,TB_FINANCIALYEAR c, tb_wt_csmr_info d , tb_wt_meter_mas e , tb_wt_csmr_add f\n" + 
   		"where A.CMR_FY_ID=c.FA_YEARID and A.CMR_CYCLE_ID=b.CYCLE_ID and a.CMR_CCN_ID=d.cs_id and e.METER_ID=d.CS_METER_ID AND d.cs_id=f.cs_id\n" + 
   		"and d.cs_ccn=:connectionNo and d.ORGID=1 and a.ISDELETED='N'\n" + 
   		"order by C.FA_FROMDATE desc, CYCLE_MON_ORDER desc limit 1", nativeQuery = true)
   List<Object[]> fetchLatestMeterReadingAndCsmrInfoByCnn(@Param("connectionNo") String ConnectionNo);
   
   
	@Query(value = "SELECT c.CS_CCN, b.BM_NO, b.BM_FROMDT, b.BM_DUEDATE, b.BM_TOTAL_OUTSTANDING, a.CS_EMAILID, a.CS_PHONE_NO, b.BM_BILLDT, c.CS_NAME, c.CS_MNAME, c.CS_LNAME\n"
			+ "FROM tb_wt_bill_mas AS b JOIN tb_wt_csmr_info AS c ON b.CS_ID = c.CS_ID JOIN tb_wt_csmr_add as a ON c.CS_ID = a.CS_ID\n"
			+ "WHERE b.BM_DUEDATE = :date AND b.BM_PAID_FLAG = 'N' AND b.BM_BILL_APPROVED = 'Y' \n"
			+ "AND b.ISDELETED = 'N' AND b.BM_BILL_DISPUTE != 'Y'", nativeQuery = true)
	List<Object[]> getbillSmsEmailReminderAfterDue(@Param("date") Date date);
    
}


