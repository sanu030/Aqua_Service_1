package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.TbWtPform5;

public interface PFormRepository extends
        PagingAndSortingRepository<TbWtPform5, Long> {

    List<TbWtPform5> findByIdnNo(String appNO);

    void deleteByProcessFourId(Long abmProc4iId);
    
    @Query(value="select any_value(A.CALCU_TYPE_FKID) as CALCU_TYPE_FKID,B.cs_ccncategory1 from tb_wt_pform5 A,tb_wt_csmr_info B \r\n" + 
    		"where A.IDNNO=B.apm_application_id and A.idnno=:idnNumber and A.orgid=:orgId group by CALCU_TYPE_FKID,cs_ccncategory1",nativeQuery=true)
    List<Object[]> getPForm5Details(@Param(value = "idnNumber") Long idnNumber,@Param(value = "orgId") Long orgId);
    
    @Query(value="select DECISION,COMMENTS,DSGNAME from (Select DECISION,COMMENTS,EMPID,TASK_ID from tb_workflow_action where APM_APPLICATION_ID =:appNo and COMMENTS is not null ) a ,\r\n" + 
    		"(select d.DSGNAME,c.EMPID from employee c,designation d where c.DSGID=d.DSGID ) b where a.EMPID=b.EMPID order by a.TASK_ID asc",nativeQuery=true)
    List<Object[]> getAllCommentsFromWorkFlowByApplicationNo(@Param("appNo") Long appNo);
    
    @Query(value="select COD_DESC,COD_VALUE,COM_ID from TB_COMPARENT_DET where COD_ID=:codId",nativeQuery=true)
    List<Object[]> getLookUpParameter(@Param("codId") Long codId);
    
    @Query(value="select DISTINCT(a.issuedDate),b.caseFileNo from TbWtPform5 a,ProcessOneEntity b where a.idnNo=b.idnNo and a.idnNo=:applicationId and a.orgId=:orgId and a.processFourId=:ProcessFourId")
    List<Object[]> getPFormNumNDate(@Param("applicationId")String applicationId,@Param("ProcessFourId") Long ProcessFourId,@Param("orgId") Long orgId);
    
    
    @Query(value="select DECISION,COMMENTS,DSGNAME from (Select DECISION,COMMENTS,EMPID,TASK_ID from tb_workflow_action where APM_APPLICATION_ID =:appNo and (REFERENCE_ID=:RefId or REFERENCE_ID is null) and COMMENTS is not null ) a ,\r\n" + 
            "(select d.DSGNAME,c.EMPID from employee c,designation d where c.DSGID=d.DSGID ) b where a.EMPID=b.EMPID order by a.TASK_ID asc",nativeQuery=true)
    List<Object[]> getAllCommentsFromWorkFlowByApplicationNoandRefId(@Param("appNo") Long appNo,@Param("RefId") String referenceNo);
    
    @Query(value = "select DECISION,COMMENTS,DSGNAME from (Select DECISION,COMMENTS,EMPID,TASK_ID from tb_workflow_action where REFERENCE_ID like :refNo  and COMMENTS is not null ) a ,\r\n" +
            "(select d.DSGNAME,c.EMPID from employee c,designation d where c.DSGID=d.DSGID ) b where a.EMPID=b.EMPID order by a.TASK_ID asc", nativeQuery = true)
    List<Object[]> getAllCommentsFromWorkFlowByRefNo(@Param("refNo") String refNo);
    
    @Query(value = "select actualOwner from audittaskimpl where taskId=:taskId",nativeQuery=true)
    String getActualOwnerIdByTaskId(@Param("taskId") Long taskId);   

    @Query(value = "select SUBSTRING_INDEX(deploymentId, ':', -1) version  from audittaskimpl where taskId=:taskId ",nativeQuery=true)
    String getBPMDeploymentVesionBytaskId(@Param("taskId") Long taskId);
    
    @Query(value = "select SUBSTRING_INDEX(deploymentId, ':', -1) version from audittaskimpl where taskId in (select max(taskId) from taskvariableimpl where value=:appId) limit 1;",nativeQuery=true)
    String getBPMDeploymentVesionByApplicationId(@Param("appId") Long appId);
    
    @Query(value = "select DISTINCT(TASK_NAME) from tb_workflow_task where APM_APPLICATION_ID=:appId and TASK_ID<>-1 and TASK_STATUS='COMPLETED'",nativeQuery=true)
    List<String> getWorkflowtaskListByApplicationId(@Param("appId") Long appId);

    TbWtPform5 findByPformId(Long pformId);

}
