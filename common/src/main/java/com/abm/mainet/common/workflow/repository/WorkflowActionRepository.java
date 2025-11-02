package com.abm.mainet.common.workflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.workflow.domain.WorkflowAction;

@Primary @Repository
public interface WorkflowActionRepository extends JpaRepository<WorkflowAction, Long> {

    @Query("select a from WorkflowAction a where a.taskId =:taskId and a.applicationId =:applicationId")
    WorkflowAction findByTaskId(@Param("taskId") Long taskId, @Param("applicationId") Long applicationId);

}
