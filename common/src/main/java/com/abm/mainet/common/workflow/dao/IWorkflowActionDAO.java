package com.abm.mainet.common.workflow.dao;

import java.util.List;

import com.abm.mainet.common.workflow.dto.WorkflowTaskActionWithDocs;

public interface IWorkflowActionDAO {

    List<WorkflowTaskActionWithDocs> findByApplicationIdWithDetails(String uuid, Long workflowReqId, short lang);

    List<WorkflowTaskActionWithDocs> findPendingActionByUuid(String uuid, short lang);

}
