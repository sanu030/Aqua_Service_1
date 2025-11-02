package com.abm.mainet.common.workflow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.workflow.domain.WorkflowTask;

@Primary @Repository
public interface WorkflowTaskRepository extends JpaRepository<WorkflowTask, Long> {

    @Query("select t from WorkflowTask t where t.applicationId =:applicationId or t.referenceId =:referenceId order by t.dateOfAssignment desc")
    List<WorkflowTask> findByApplicationIdOrReferenceId(@Param("applicationId") Long applicationId,
            @Param("referenceId") String referenceId);

    List<WorkflowTask> findByActorIdAndTaskStatus(String actorId, String taskStatus);

    List<WorkflowTask> findByActorIdOrActorIdEndingWithOrActorIdContainingOrActorIdStartingWith(
            String taskOwner, String pattern1, String pattern2, String pattern3);

    default List<WorkflowTask> findTaskByOwner(String taskOwner) {
        String pattern1 = MainetConstants.operator.COMMA + taskOwner;
        String pattern2 = MainetConstants.operator.COMMA + taskOwner + MainetConstants.operator.COMMA;
        String pattern3 = taskOwner + MainetConstants.operator.COMMA;
        return findByActorIdOrActorIdEndingWithOrActorIdContainingOrActorIdStartingWith(
                taskOwner, pattern1, pattern2, pattern3);
    }

    Optional<WorkflowTask> findByTaskIdAndApplicationId(Long taskId, Long applicationId);
    Optional<WorkflowTask> findByTaskIdAndReferenceId(Long taskId, String referenceId);

}
