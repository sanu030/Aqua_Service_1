package com.abm.mainet.common.workflow.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.workflow.dto.TaskSearchRequest;
import com.abm.mainet.common.workflow.dto.UserTaskDTO;

/**
 * 
 * @author sanket.joshi
 *
 */
@Primary @Service
public class TaskServiceImpl implements ITaskService {

    @Autowired
    private IWorkflowExecutionService workflowExecutionService;

    @Override
    public List<UserTaskDTO> getTaskCountForEmp(TaskSearchRequest requester) throws Exception {
        return workflowExecutionService.searchTaskCount(requester);
    }
    
    @Override
    public List<UserTaskDTO> getTaskList(TaskSearchRequest requester) throws Exception {
        return workflowExecutionService.searchTask(requester);
    }

    @Override
    public List<UserTaskDTO> getTaskList(String uuid) throws Exception {
        List<UserTaskDTO> taskList = new ArrayList<>();
        if (uuid != null && !uuid.isEmpty()) {
            taskList = workflowExecutionService.getTaskList(uuid);
        }
        return taskList;
    }

    @Override
    public UserTaskDTO getTask(String uuid) throws Exception {
        List<UserTaskDTO> taskList = new ArrayList<>();
        if (uuid != null && !uuid.isEmpty()) {
            taskList = workflowExecutionService.getTaskList(uuid);
        }
        UserTaskDTO task = null;
        if (!taskList.isEmpty()) {
            taskList.subList(1, taskList.size()).clear();
            task = taskList.get(0);
        }
        return task;
    }

	@Override
	public List<UserTaskDTO> getTaskListByInitiatorByOrgIdByLastDecisionByStatus(Long initiator, Long orgId,
			String lastDecision, String status) throws Exception {
		return workflowExecutionService.getTaskListByInitiatorByOrgIdByLastDecisionByStatus(initiator, orgId, lastDecision, status);
	}

}
