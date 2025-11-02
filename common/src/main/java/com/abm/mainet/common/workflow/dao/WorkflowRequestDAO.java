package com.abm.mainet.common.workflow.dao;

import java.util.List;
import java.util.Set;

public interface WorkflowRequestDAO {

    List<Object[]> getWorkflowRequestDetails(Set<Long> applicationIds, Set<String> referenceIds, Long empType);

}
