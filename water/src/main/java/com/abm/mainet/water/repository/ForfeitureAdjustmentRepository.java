package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.ForfeitureEntity;

@Primary @Repository
public interface ForfeitureAdjustmentRepository extends JpaRepository<ForfeitureEntity, Long> {

    @Modifying
    @Query("UPDATE ForfeitureEntity t set t.isApproved=:appovalStatus , t.updatedDate=:date,t.updatedBy=:empId WHERE t.fIdn=:fIdn")
    int updateApprovalStatus(@Param("fIdn") Long fIdn, @Param("empId") Long empId, @Param("appovalStatus") String appovalStatus, @Param("date") Date date);  

    @Query(value = "select a.bm_id,a.tax_id,c.sac_head_id,e.apm_application_id,e.APM_FNAME , ref_no,replace(substr(ac_head_code,14,11),'-','') GL_code,a.TBD_AMOUNT\r\n" + 
            "from tb_bill_det a,TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c, tb_bill_mas d, (select * from tb_cfc_application_mst where ref_no=:idnNumber) e where a.TAX_ID=b.TAX_ID \r\n" + 
            "and b.sac_head_id=c.sac_head_id and a.BM_ID = d.BM_ID and d.apm_application_id=e.APM_APPLICATION_ID and a.ORGID=:orgId and d.RECEIPT_ID is not null            \r\n" + 
            "union            \r\n" + 
            "select a.bm_id,a.tax_id,c.sac_head_id,e.apm_application_id,e.APM_FNAME , ref_no,replace(substr(ac_head_code,14,11),'-','') GL_code,a.TBD_AMOUNT\r\n" + 
            "from tb_bill_det a,TB_TAX_AC_MAPPING b,tb_ac_secondaryhead_master c, tb_bill_mas d, (select * from tb_cfc_application_mst where APM_APPLICATION_ID=:idnNumber) e where a.TAX_ID=b.TAX_ID \r\n" + 
            "and b.sac_head_id=c.sac_head_id and a.BM_ID = d.BM_ID and d.apm_application_id=e.APM_APPLICATION_ID and a.ORGID=:orgId and d.RECEIPT_ID is not null", nativeQuery = true)
    List<Object[]> getIdnDetailsForfeiture(@Param("idnNumber") String idnNumber, @Param("orgId") Long orgId);

    @Query(value = "select a from ForfeitureEntity a where a.orgId=:orgId and a.fIdn=:fId")
    ForfeitureEntity getForfeitureDetailsById(@Param("fId") Long fId, @Param("orgId") Long orgId);
    
    @Query(value = "select sum(cnt) from (select COUNT(*) as cnt from tb_wt_idn_forfeiture where IDN_NO=:idnNumber and IS_APPROVED ='P' \r\n" + 
            "union\r\n" + 
            "select COUNT(*) as cnt from  tb_wt_idn_forfeiture_trans where IDN_NO =:idnNumber) a ", nativeQuery = true)
    int isForefeitureRequestPending(@Param("idnNumber") String idnNumber);
    
    @Query(value = "select t.smfid from SystemModuleFunction t where t.smfaction=:url")
    List<Long> getSMFIdByUrl(@Param("url") String url);
    
    @Query(value = "Select DECISION,COMMENTS from tb_workflow_action where REFERENCE_ID =:refNo and COMMENTS is not null order by TASK_ID asc", nativeQuery = true)
    List<Object[]> getAllCommentsFromWorkFlowByRefNo(@Param("refNo") String refNo);
    
    
}
