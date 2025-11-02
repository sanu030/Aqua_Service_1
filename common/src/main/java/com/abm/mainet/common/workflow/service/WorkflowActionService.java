package com.abm.mainet.common.workflow.service;

import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.jws.WebService;
import javax.ws.rs.Path;

import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dao.IWorkflowTypeDAO;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.TaskSearchRequest;
import com.abm.mainet.common.workflow.dto.UserTaskDTO;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionWithDocs;
import com.abm.mainet.common.workflow.repository.WorkFlowTypeRepository;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.common.workflow.service.IWorkflowActionService")
@Api("Workflow Action Service")
@Path("/workflow/action")
public class WorkflowActionService implements IWorkflowActionService {

    @Autowired
    private IEmployeeService iEmployeeService;

    @Autowired
    private WorkFlowTypeRepository workFlowTypeRepository;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Autowired
    private IWorkflowExecutionService workflowExecutionService;
    
    @Autowired
    private IWorkflowTypeDAO workflowTypeDAO;

    @Override
    public List<WorkflowTaskActionWithDocs> getWorkflowActionLogByApplicationId(final String uuid, final short lang) {
        TaskSearchRequest tr = new TaskSearchRequest();
        if (!uuid.matches(MainetConstants.NUMERIC_PATTERN)) {
        	String refNUm = uuid.replace("$", "/");
            tr.setReferenceId(refNUm);
        }
        else
            tr.setApplicationId(Long.parseLong(uuid));
        tr.setLangId(lang);
        return prepareBmpData(tr, ServiceEndpoints.WorkflowExecutionURLS.WORKFLOW_ACTION);
    }

    @Override
    public List<WorkflowTaskActionWithDocs> getActionLogByUuidAndWorkflowId(final String uuid, final Long workflowReqId,
            final short lang) {
        TaskSearchRequest tr = new TaskSearchRequest();
        if (!uuid.matches(MainetConstants.NUMERIC_PATTERN))
            tr.setReferenceId(uuid);
        else
            tr.setApplicationId(Long.parseLong(uuid));
        tr.setWorkFlowRequestId(workflowReqId);
        tr.setLangId(lang);
        return prepareBmpData(tr, ServiceEndpoints.WorkflowExecutionURLS.WORKFLOW_ACTION);
    }

    @Override
    public List<WorkflowTaskActionWithDocs> getWorkflowPendingActionByUuid(String uuid, short lang) {
        TaskSearchRequest tr = new TaskSearchRequest();
        tr.setReferenceId(uuid);
        tr.setLangId(lang);
        return prepareBmpData(tr, ServiceEndpoints.WorkflowExecutionURLS.WORKFLOW_ACTION_PENDING);
    }

    @Override
    public Map<String, String> getEmpByworkFlowId(final Long workFlowId, final Long orgId) {
        List<Object[]> empList = null;
        Map<String, String> map = new HashMap<>();
        WorkflowMas workflowMas = workFlowTypeRepository.findOne(workFlowId);
        empList = iEmployeeService.findActiveEmployeeByDeptId(workflowMas.getDepartment().getDpDeptid(), orgId);
        for (Object[] emp : empList) {
            map.put(emp[0].toString(), emp[1].toString() + MainetConstants.WHITE_SPACE + emp[3].toString());
        }
        return map;
    }

    @Override
    public Map<String, String> getEmpsByEvent(final Set<LookUp> lookList, final String serEventId, Long orgId) {
        List<Long> empIdList = new ArrayList<>();
        Map<String, String> map = new HashMap<>();
        lookList.parallelStream().filter(lookup -> lookup.getLookUpCode().equals(serEventId)).forEach(lookup -> {
            if (lookup.getOtherField() != null) {
                String[] empIds = lookup.getOtherField().split(MainetConstants.operator.COMMA);
                for (String s : empIds) {
                    empIdList.add(Long.valueOf(s));
                }
            }
        });
        if (!empIdList.isEmpty()) {
            List<Employee> empList = iEmployeeService.getEmpDetailListByEmpIdList(empIdList, orgId);
            empList.forEach(emp -> {
                map.put(emp.getEmpId().toString(), emp.getEmpname() + MainetConstants.WHITE_SPACE + emp.getEmplname());
            });
        }
        return map;
    }

    @Override
    public void updateWorkFlow(WorkflowTaskAction workFlowActionDto, Employee emp, Long orgId, Long serviceId) {

        String processName = serviceMasterService.getProcessName(serviceId,
                orgId);
        if (processName != null) {
            WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();
            workflowdto.setProcessName(processName);
            try {
                workFlowActionDto.setDateOfAction(new Date());
                workFlowActionDto.setOrgId(orgId);
                workFlowActionDto.setEmpType(emp.getEmplType());
                workFlowActionDto.setEmpName(emp.getEmpname());
                workFlowActionDto.setEmpId(emp.getEmpId());
                workFlowActionDto.setCreatedBy(emp.getEmpId());
                workFlowActionDto.setCreatedDate(new Date());
                if (workFlowActionDto.getIsFinalApproval() == null)
                    workFlowActionDto.setIsFinalApproval(false);
                if (workFlowActionDto.getIsObjectionAppealApplicable() == null)
                    workFlowActionDto.setIsObjectionAppealApplicable(false);
                workflowdto.setWorkflowTaskAction(workFlowActionDto);
                workflowExecutionService.updateWorkflow(workflowdto);
            } catch (Exception e) {
                throw new FrameworkException("Exception while calling jbpm workflow :" + e);
            }
        }
    }

    @Override
    public void signalWorkFlow(WorkflowTaskAction workFlowActionDto, Employee emp, Long orgId, Long serviceId,
            String signalName) {
        String processName = serviceMasterService.getProcessName(serviceId,
                orgId);
        if (processName != null) {
            WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();
            workflowdto.setProcessName(processName);
            try {
                workFlowActionDto.setDateOfAction(new Date());
                workFlowActionDto.setOrgId(orgId);
                workFlowActionDto.setEmpType(emp.getEmplType());
                workFlowActionDto.setEmpName(emp.getEmpname());
                workFlowActionDto.setEmpId(emp.getEmpId());
                workFlowActionDto.setCreatedBy(emp.getEmpId());
                workFlowActionDto.setCreatedDate(new Date());
                if (workFlowActionDto.getIsFinalApproval() == null)
                    workFlowActionDto.setIsFinalApproval(false);
                if (workFlowActionDto.getIsObjectionAppealApplicable() == null)
                    workFlowActionDto.setIsObjectionAppealApplicable(false);
                workflowdto.setWorkflowTaskAction(workFlowActionDto);
                workflowdto.setSignalName(signalName);
                workflowExecutionService.signalWorkFlow(workflowdto);
            } catch (Exception e) {
                throw new FrameworkException("Exception while calling jbpm workflow :" + e);
            }
        }
    }

    private List<WorkflowTaskActionWithDocs> prepareBmpData(TaskSearchRequest tr, String url) {

        List<WorkflowTaskActionWithDocs> workflowTask = new ArrayList<>();
        ResponseEntity<?> responseEntity = null;
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        try {
            responseEntity = RestClient.callRestTemplateClient(tr, url);
            HttpStatus statusCode = responseEntity.getStatusCode();
            if (statusCode == HttpStatus.OK) {
                workflowTask = (List<WorkflowTaskActionWithDocs>) castRequestToDataModels(responseEntity,
                        WorkflowTaskActionWithDocs.class);
            }
        } catch (Exception ex) {
            throw new FrameworkException(
                    "Exception occured while calling method workflow request :" + tr, ex);
        }
        return workflowTask;
    }

    @SuppressWarnings("unchecked")
    private List<WorkflowTaskActionWithDocs> castRequestToDataModels(ResponseEntity<?> responseEntity, Class<?> clazz) {
        LinkedHashMap<Long, Object> requestMap = null;
        List<WorkflowTaskActionWithDocs> dataModelList = new ArrayList<>();
        WorkflowTaskActionWithDocs dto = null;
        try {
            List<?> list = (List<?>) responseEntity.getBody();
            for (Object object : list) {
                requestMap = (LinkedHashMap<Long, Object>) object;
                String jsonString = new JSONObject(requestMap).toString();
                dto = (WorkflowTaskActionWithDocs) new ObjectMapper().readValue(jsonString,
                        clazz);
                dataModelList.add(dto);
            }
        } catch (IOException e) {
            throw new FrameworkException(
                    "Exception occured while calling method workflow request :" + responseEntity, e);
        }
        return dataModelList;
    }

    @Override
    public List<WorkflowTaskActionWithDocs> getActionHistoryByUuid(String uuid) {
        final List<WorkflowTaskActionWithDocs> actions = new ArrayList<>();

        if (uuid == null || uuid.isEmpty())
            return actions;

        String referenceId = null;
        Long applicationId = null;
        if (!uuid.matches(MainetConstants.NUMERIC_PATTERN))
            referenceId = uuid;
        else
            applicationId = Long.parseLong(uuid);

        List<Object[]> taskDetails = new ArrayList<>();

        taskDetails = workFlowTypeRepository.findByApplicationIdOrReferenceIdWithDetails(applicationId, referenceId);

        for (Object[] obj : taskDetails) {
            final WorkflowTaskActionWithDocs action = new WorkflowTaskActionWithDocs();
            if (obj[1] != null)
                action.setId(Long.parseLong(obj[1].toString()));
            action.setApplicationId((obj[0] != null) ? Long.parseLong(obj[0].toString()) : null);
            if (obj[18] != null)
                action.setDecision((String) obj[18]);

            if (obj[20] != null)
                action.setComments((String) obj[20]);
            if (action.getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Status.ESCALATED))
                action.setComments(MainetConstants.WorkFlow.EntityFields.ESCALATED_REMARK);
            if (obj[2] != null)
                action.setOrgId((obj[2] != null) ? Long.parseLong(obj[2].toString()) : null);
            if (obj[19] != null)
                action.setEmpId((obj[19] != null) ? Long.parseLong(obj[19].toString()) : null);

            if (obj[22] != null)
                action.setEmpType((obj[22] != null) ? Long.parseLong(obj[22].toString()) : null);
            if (obj[12] != null)
                action.setTaskId((obj[12] != null) ? Long.parseLong(obj[12].toString()) : null);
            if (obj[13] != null)
                action.setTaskName((String) obj[13]);
            if (obj[23] != null)
                action.setDateOfAction((java.sql.Timestamp) obj[23]);
            if (obj[24] != null)
                action.setCreatedDate((java.sql.Timestamp) obj[24]);
            if (obj[25] != null)
                action.setCreatedBy((obj[25] != null) ? Long.parseLong(obj[25].toString()) : null);
            if (obj[26] != null)
                action.setModifiedDate((java.sql.Timestamp) obj[26]);
            action.setModifiedBy((obj[27] != null) ? Long.parseLong(obj[27].toString()) : null);
            if (obj[28] != null)
                action.setEmpName((obj[28] != null) ? (String) obj[28] : "");
            if (obj[29] != null)
                action.setEmpEmail((obj[29] != null) ? (String) obj[29] : "");
            if (obj[30] != null)
                action.setEmpGroupDescEng((obj[30] != null) ? (String) obj[30] : "");
            if (obj[7] != null)
                action.setForwardComplaintType((obj[7] != null) ? (String) obj[7] : "");            
            if (obj[21] != null)
                action.setReferenceId((String) obj[21]);
            if(obj[32]!=null)// emp login name used as emp name
                action.setEmpName((obj[32] != null) ? (String) obj[32] : "");
            actions.add(action);
        }

        return actions;
    }
    
    @Override
    public List<UserTaskDTO> allDeshBoardWorkFlowFetch(TaskSearchRequest taskSearchRequest,String serviceNameShortCode) {
    	
    	List<Object[]> complaintTask =new ArrayList<>();
    	
    	 if(serviceNameShortCode.equalsIgnoreCase("NWC")){
    	
         complaintTask = workflowTypeDAO.allDeshBoardWorkFlowFetch(taskSearchRequest);
    	 }else {
         complaintTask = workflowTypeDAO.allDeshBoardWorkFlowRtsservicesFetch(taskSearchRequest);
    	 }
        List<UserTaskDTO> complaintTaskList = new ArrayList<>();
        // getting pending task list using query instead of VW_Workflowtask_detail

        complaintTaskList = complaintTask.parallelStream().map(objArray -> {
            UserTaskDTO dto = new UserTaskDTO();
            // BeanUtils.copyProperties(entity, dto);
            if (objArray[0] != null)
                dto.setApplicationId(((BigInteger) objArray[0]).longValue());
            dto.setOrgId(((BigInteger) objArray[1]).longValue());
            if (objArray[2] != null)
                dto.setDeptId(((BigInteger) objArray[2]).longValue());
            dto.setDeptName((String) objArray[3]);
            if (objArray[5] != null)
                dto.setServiceId(((BigInteger) objArray[5]).longValue());
            dto.setServiceName((String) objArray[6]);
            if (objArray[8] != null)
                dto.setServiceEventId(((BigInteger) objArray[8]).longValue());
            dto.setServiceEventName((String) objArray[9]);
            if (objArray[11] != null)
                dto.setTaskId(((BigInteger) objArray[11]).longValue());
            dto.setTaskName((String) objArray[12]);
            dto.setServiceEventUrl((String) objArray[13]);
            dto.setRequestDate(Utility.dateToString((Date) objArray[14], MainetConstants.DATE_HOUR_FORMAT));
            if (objArray[15] != null)
                dto.setWorkflowReqId(((BigInteger) objArray[15]).longValue());
            dto.setTaskStatus((String) objArray[16]);
            dto.setLastDecision((String) objArray[17]);
            if (objArray[18] != null)
                dto.setReferenceId((String) objArray[18]);
            if (objArray[19] != null)
                dto.setWorkflowId(((BigInteger) objArray[19]).longValue());
            /*if (objArray[21] != null)
                dto.setTaskSlaDurationInMS(((BigInteger) objArray[21]).longValue());*/
            if (taskSearchRequest.getLangId() == MainetConstants.REGIONAL_LANGUAGE_ID) {
                dto.setDeptName((String) objArray[4]);
                dto.setServiceName((String) objArray[7]);
                dto.setServiceEventName((String) objArray[10]);
            }
         
            return dto;
        }).collect(Collectors.toList());

        return complaintTaskList;
    }
    
 
	
	@Override
	@Transactional(readOnly = true)
	public List<UserTaskDTO> searchTaskCountForAllNewWaterEmp(TaskSearchRequest taskSearchRequest,String serviceName) {
	
		List<Object[]> taskList =new ArrayList<>();
	   if(serviceName.equalsIgnoreCase("RTS")){
		   taskList = workflowTypeDAO.getTasksCountForRTSservicesAllEmployee(taskSearchRequest);
		 }else {
		   taskList = workflowTypeDAO.getTasksCountForAllEmployee(taskSearchRequest);
	   }
		
		
		List<UserTaskDTO> tasks = taskList.parallelStream().map(objArray -> {
			UserTaskDTO dto = new UserTaskDTO();
			if (objArray[0] != null)
				dto.setServiceName(objArray[0].toString());
			if (objArray[1] != null)
				dto.setServiceEventName(objArray[1].toString());
			if (objArray[2] != null)
				dto.setApplicationId(new Long(objArray[2].toString()));
			return dto;
		}).collect(Collectors.toList());
		
		return tasks;
	}
	
	

}
