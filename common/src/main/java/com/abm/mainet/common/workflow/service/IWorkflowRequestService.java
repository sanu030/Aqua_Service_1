package com.abm.mainet.common.workflow.service;

import com.abm.mainet.common.workflow.dto.WorkflowRequest;

public interface IWorkflowRequestService {

    /**
     * used to get Work flow Request By Application Id / Reference Id
     * @param applicationId
     * @param referenceId
     * @param orgId
     * @return
     */
    WorkflowRequest getWorkflowRequestByAppIdOrRefId(Long applicationId, String referenceId, Long orgId);

    /**
     * used to get Workflow Request data by Application Id
     * @param applicationId
     * @return
     */
    WorkflowRequest findByApplicationId(Long applicationId);

}
