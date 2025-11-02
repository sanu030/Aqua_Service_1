package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.AmrDepreciationEntity;

@Repository
public interface AmrDepreciationRepository extends JpaRepository<AmrDepreciationEntity, Long> {
    
    @Query(value = "select d.cs_id,( select A.CMR_CPD_MTRSTATUS from tb_wt_meter_reading a, abm_cycle_master b,TB_FINANCIALYEAR c\r\n" + 
            "             where  A.CMR_FY_ID=c.FA_YEARID and A.CMR_CYCLE_ID=b.CYCLE_ID and a.ISDELETED='N' and CMR_CCN_ID=d.cs_id order by C.FA_FROMDATE ,CYCLE_MON_ORDER desc limit 1) latest_meter_status,\r\n" + 
            "             d.cs_ccn ,e.MM_METER_SIZE_ID,e.METER_ID,d.loc_id,d.CS_DATE from tb_wt_csmr_info d, tb_wt_meter_mas e \r\n" + 
            "             where e.METER_ID=d.CS_METER_ID and d.ORGID=:orgId and  e.MM_MTRMAKE=:mtrMake and e.MM_OWNERSHIP=:mtrOwnshp and e.MM_MTRNO=:mtrNo and d.LOC_ID=:locId",nativeQuery=true)
    List<Object[]> getLatestCcnDetails(@Param("mtrMake") Long mtrMake,@Param("mtrNo") String mtrNo,@Param("mtrOwnshp") Long mtrOwnshp,@Param("orgId") Long orgId,@Param("locId") Long locId);

    AmrDepreciationEntity getByAmrDepId(Long amrDepId);
    
    @Query(value = "select count(*) from tb_workflow_request where  STATUS = 'PENDING' and REFERENCE_ID like :refNo ",nativeQuery=true)
    int getPendingWorkFlowCount(@Param("refNo") String refNo);
    
    @Query(value = "SELECT (SELECT cs_ccn FROM  tb_wt_csmr_info where CS_METER_ID = mm.METER_ID) cs_ccn, MM_INSTALL_DATE FROM  tb_wt_meter_mas mm  where METER_ID in (select METER_ID from tb_wt_meter_mas mm  where MM_MTRNO=:mtrNo) and MM_INSTALL_DATE is not null\r\n"
    		+ "union \r\n"
    		+ "select (SELECT cs_ccn FROM  tb_wt_csmr_info where cs_id = CUT_CCN_ID) cs_ccn, REST_RESTORE_DATE from tb_wt_ccn_cutoff co left join  \r\n"
    		+ "tb_wt_ccn_restoration r on co.CUT_ID = r.REST_CUT_ID  \r\n"
    		+ "where  r.REST_REASON_AQ8_ID IN (\r\n"
    		+ "SELECT d.CPD_ID FROM tb_comparam_det d WHERE d.CPM_ID = (SELECT m.CPM_ID FROM tb_comparam_mas m WHERE m.CPM_PREFIX = 'RTR')AND d.CPD_VALUE IN ('NEW', 'SRN'))\r\n"
    		+ "and  r.REST_METER_ID in ( select METER_ID from tb_wt_meter_mas mm  where MM_MTRNO=:mtrNo) order by MM_INSTALL_DATE;",nativeQuery=true)
    List<Object[]> getMeterHistory(@Param("mtrNo") String mtrNo);
}
