package com.abm.mainet.common.workflow.service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.workflow.dto.TaskSearchRequest;
import com.abm.mainet.common.workflow.dto.UserTaskDTO;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionWithDocs;

import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
@Primary
public interface IWorkflowActionService {

    /**
     * used to get Workflow Action Log By Application Id/Reference Id
     * @param uuid
     * @param lang
     * @return
     */
    @POST
    @ApiOperation(value = "Fetch workflow action by uuid", notes = "Fetch workflow action by uuid", response = WorkflowTaskActionWithDocs.class)
    @Path("/uuid/{uuid}/lang/{langId}")
    List<WorkflowTaskActionWithDocs> getWorkflowActionLogByApplicationId(
            @ApiParam(value = "Application/Reference Id", required = true) @PathParam("uuid") String uuid,
            @ApiParam(value = "Language Id", required = true) @PathParam("langId") short lang);

    /**
     * used to get Action Log By UUID And Workflow Id Or by application Id
     * @param applicationId
     * @param workflowReqId
     * @param lang
     * @return
     */
    List<WorkflowTaskActionWithDocs> getActionLogByUuidAndWorkflowId(@PathParam("uuid") String uuid,@PathParam("wfReqId") Long workflowReqId, @PathParam("langId") short lang);

    /**
     * used to get Workflow Pending Action By Uuid
     * @param uuid
     * @param lang
     * @return
     */
    List<WorkflowTaskActionWithDocs> getWorkflowPendingActionByUuid(String uuid, short lang);

    /**
     * used to update workflow action and task
     * @param workFlowActionDto
     * @param emp
     * @param orgId
     * @param serviceId
     */
    void updateWorkFlow(WorkflowTaskAction workFlowActionDto, Employee emp, Long orgId, Long serviceId);

    /**
     * used to get all Employee By workFlowId
     * @param workFlowId
     * @param orgId
     * @return
     */
    Map<String, String> getEmpByworkFlowId(Long workFlowId, Long orgId);

    /**
     * used to get Employee By Event Id
     * @param lookList
     * @param serEventId
     * @param orgId
     * @return
     */
    Map<String, String> getEmpsByEvent(Set<LookUp> lookList, String serEventId, Long orgId);

    /**
     * used to process signal work flow request, this is common method used in property and Rti module .
     * @param workFlowActionDto
     * @param emp
     * @param orgId
     * @param serviceId
     * @param signalName
     */
    void signalWorkFlow(WorkflowTaskAction workFlowActionDto, Employee emp, Long orgId, Long serviceId, String signalName);
    
    @POST
    @Path("/uuid/{uuid}")
    List<WorkflowTaskActionWithDocs> getActionHistoryByUuid(@PathParam("uuid") String uuid);


	
	List<UserTaskDTO> searchTaskCountForAllNewWaterEmp(TaskSearchRequest taskSearchRequest, String serviceName);

	List<UserTaskDTO> allDeshBoardWorkFlowFetch(TaskSearchRequest taskSearchRequest, String serviceNameShortCode);

	

	

}
