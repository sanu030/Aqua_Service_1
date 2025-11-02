package com.abm.mainet.water.service;

import org.springframework.ui.Model;

import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionResponse;

public interface CutOffRestorationWorkflowService {
	void initiateWorkFlowCutOffService(WorkflowTaskAction prepareWorkFlowTaskAction,
			Long workFlowId, String url, String workFlowFlag, String shortCode);
/*
	public void initiateWorkFlow(Long orgId, String cutOffCode, Long revId, Long cutOffId, boolean isNew,
			String sendBackflag, String connectionNumber,Model model);

	WorkflowTaskAction prepareWorkFlowTaskActionUpdate(WorkflowTaskAction workflowActionDto);

	WorkflowTaskAction prepareWorkFlowTaskActionCreate(String serialNo);*/
	

}
