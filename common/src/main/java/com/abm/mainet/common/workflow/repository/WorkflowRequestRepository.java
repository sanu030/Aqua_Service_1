package com.abm.mainet.common.workflow.repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.workflow.domain.WorkflowRequest;

@Primary @Repository
public interface WorkflowRequestRepository extends JpaRepository<WorkflowRequest, Long> {

    Optional<WorkflowRequest> findByApplicationId(Long applicationid);

    @Query("select c from WorkflowRequest c where c.orgId =:orgId and (c.applicationId =:applicationId or c.referenceId =:referenceId)")
    WorkflowRequest findByApplicationIdOrReferenceId(@Param("applicationId") Long applicationId,
            @Param("referenceId") String referenceId, @Param("orgId") Long orgId);

    @Query("select"
            + " wr.applicationId,"
            + " wr.referenceId,"
            + " wr.dateOfRequest,"
            + " wr.status,"
            + " wr.lastDecision,"
            + " wm.department.dpDeptid,"
            + " wm.department.dpDeptdesc,"
            + " wm.department.dpNameMar,"
            + " wm.service.smServiceId,"
            + " wm.service.smServiceName,"
            + " wm.service.smServiceNameMar"
            + " from WorkflowRequest wr, WorkflowMas wm"
            + " where"
            + " wr.workflowTypeId = wm.wfId and wr.applicationId in (:applicationIds)")
    List<Object[]> getWorkflowRequestDetailsByApplicationId(@Param("applicationIds") Set<Long> applicationIds);

    @Query("select"
            + " wr.applicationId,"
            + " wr.referenceId,"
            + " wr.dateOfRequest,"
            + " wr.status,"
            + " wr.lastDecision,"
            + " wm.department.dpDeptid,"
            + " wm.department.dpDeptdesc,"
            + " wm.department.dpNameMar,"
            + " wm.service.smServiceId,"
            + " wm.service.smServiceName,"
            + " wm.service.smServiceNameMar"
            + " from WorkflowRequest wr, WorkflowMas wm"
            + " where"
            + " wr.workflowTypeId = wm.wfId and wr.referenceId in (:referenceIds)")
    List<Object[]> getWorkflowRequestDetailsByReferenceIds(@Param("referenceIds") Set<String> referenceIds);
}
