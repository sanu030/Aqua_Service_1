package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtSlumFpLetter;

@Primary @Repository
public interface TbWtSlumFPLatterRepository extends JpaRepository<TbWtSlumFpLetter, Long> {
	
    @Query("select r from TbWtSlumFpLetter r where r.idnId=:applicationId")
    List<TbWtSlumFpLetter> getfpLetterByAppId(@Param("applicationId") Long applicationId);
    
    @Query(value="select count(*) from tb_workflow_request a where (a.LAST_DECISION='APPROVED' OR a.LAST_DECISION='REJECTED') and (a.APM_APPLICATION_ID=:applicationId OR a.REFERENCE_ID like :refNo)",nativeQuery=true)
    int getCount(@Param("applicationId") Long applicationId,@Param("refNo") String refNo);
    
    @Query(value="select count(*) from tb_workflow_request a where (a.STATUS <> 'CLOSED') and (a.APM_APPLICATION_ID=:applicationId OR a.REFERENCE_ID like :refNo)",nativeQuery=true)
    int getPendingCount(@Param("applicationId") Long applicationId,@Param("refNo") String refNo);
    
    @Query(value="select DISTINCT(a.IDN_ID),b.REFERENCE_ID,a.TYPE from tb_wt_slum_fp_letter a , tb_workflow_task b, tb_cfc_application_mst c\r\n" + 
            "where a.IDN_ID =substring_index(b.REFERENCE_ID,'/',1) and b.SMFACTION=:eventName and c.APM_APPLICATION_ID=a.IDN_ID and\r\n" + 
            "b.SM_SERVICE_ID=(select SM_SERVICE_ID from tb_services_mst where SM_SHORTDESC='FPA') and b.TASK_STATUS='COMPLETED' and b.REFERENCE_ID is not null\r\n" + 
            "and c.IDN_LOC_ID in (select distinct p.LOC_ID from TB_LOCATION_MAS p  where (p.LOC_UNDER_LOCATION in(select q.LOC_ID from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) or p.LOC_ID in\r\n" + 
            " (select r.LOC_ID from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId))) and upper(p.loc_name_reg) not like '%Zone%')",nativeQuery=true)
    List<Object[]> getApprovedFpLetterDetails(@Param(value="locId") Long locId,@Param(value="eventName") String eventName);

}
