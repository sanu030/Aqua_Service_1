package com.abm.mainet.water.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.AutoDCREntity;

@Primary @Repository
public interface AutoDcrRepository extends JpaRepository<AutoDCREntity, Long> {
    
    @Query(value = "select a from AutoDCREntity a where a.aquaUid=:aquaUid")
    AutoDCREntity getByAquaUid(@Param("aquaUid") Long aquaUid);
    
    @Query(value = "select a from AutoDCREntity a where a.aquaUid=:aquaUid and a.uid=:uid")
    AutoDCREntity getByAquaUidandAdcrUid(@Param("aquaUid") Long aquaUid,@Param("uid") String uid);
    
    @Query(value="select b.TASK_ID,b.SM_SERVICE_ID from  tb_workflow_mas a,tb_workflow_task b where a.WF_ID=b.WF_ID and b.APM_APPLICATION_ID=:aquaUid and b.TASK_STATUS='PENDING' and b.SMFACTION=:taskUrl order by 1 desc;",nativeQuery=true)
    Object[] getTaskDetailsByAquaUid(@Param("aquaUid") Long aquaUid,@Param("taskUrl") String taskUrl);

}
