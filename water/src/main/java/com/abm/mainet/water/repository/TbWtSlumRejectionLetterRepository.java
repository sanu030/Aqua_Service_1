package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.TbWtSlumRejectionLetter;

@Primary @Repository
public interface TbWtSlumRejectionLetterRepository extends JpaRepository<TbWtSlumRejectionLetter, Long> {
    
    @Query("select r from TbWtSlumRejectionLetter r where r.idnId=:applicationId")
    List<TbWtSlumRejectionLetter> getRejectionLetterByAppId(@Param("applicationId") Long applicationId);
    
    @Query(value="select b.APM_APPLICATION_ID , b.REFERENCE_ID from tb_cfc_application_mst a, tb_workflow_request b where a.APM_APPLICATION_ID=b.APM_APPLICATION_ID and  b.LAST_DECISION='REJECTED' and b.STATUS='CLOSED' \r\n" + 
            "and a.APM_APPLICATION_ID in (select DISTINCT(IDN_ID) from tb_wt_slum_rejection_letter) and a.IDN_LOC_ID in \r\n" + 
            "(select distinct p.LOC_ID from TB_LOCATION_MAS p  where (p.LOC_UNDER_LOCATION in(select q.LOC_ID from TB_LOCATION_MAS q where (q.LOC_UNDER_LOCATION=:locId or q.LOC_ID=:locId)) or p.LOC_ID in\r\n" + 
            "(select r.LOC_ID from TB_LOCATION_MAS r where (r.LOC_UNDER_LOCATION=:locId or r.LOC_ID=:locId))) and upper(p.loc_name_reg) not like '%Zone%')",nativeQuery=true)
    List<Object[]> getRejectedNewWaterApplications(@Param(value="locId") Long locId);

}
