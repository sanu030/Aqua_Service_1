package com.abm.mainet.water.service;


import java.util.List;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;

public interface fpLetterGenerationService {

	void saveFpLetter(List<TbWtFpLetterDTO> fpLatterList, WorkflowTaskAction workFlowActionDto,String serviceShrtCode);

	void updateFpLetterApproval(Long serviceId,Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,	List<TbWtFpLetterDTO> fpLatterList);	
	
	List<TbWtFpLetterDTO> getFpLetterbyAppId (Long applicationId);
	
	int getCount(Long applicationId);
	
	void updateFpLetterAndInitiateWorkFlow(List<TbWtFpLetterDTO> fpLatterList, WorkflowTaskAction workFlowActionDto,String serviceShrtCode);

	int getPendingCount(Long applicationId);
	
	List<Object[]> getApprovedFpletter(Long locId,String eventName);

	   
}
