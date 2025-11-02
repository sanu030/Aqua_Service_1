package com.abm.mainet.common.workflow.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.workflow.domain.ServicesEventEntity;
import com.abm.mainet.common.workflow.domain.WorkflowDet;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.TaskAssignmentRequest;
import com.abm.mainet.common.workflow.repository.WorkFlowTypeRepository;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * To identify task owner at runtime BPM process can make REST calls, back to service layer. Service layer is place where we
 * configure workflow and it's related task with its owner details as master data. TaskAssignmentService provide API's to retrieve
 * task owner details from workflow master. All API provided by this service are in use by BPM process depending on the business
 * logic and runtime data.
 * 
 * Task owner identification is depends on various business rules. This service enables the dynamic task assignment feature where
 * task owner configuration and identification logic decoupled from BPM processes.
 * 
 * This interface is CXF enabled service, which is exposed as REST and SOPA API's
 * 
 * 
 * @author sanket.joshi
 * @see ITaskAssignmentService
 *
 */
@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.common.workflow.service.ITaskAssignmentService")
@Api("Task Assignment Service")
@Path("/workflow/taskAssignment")
public class TaskAssignmentServiceImpl implements ITaskAssignmentService {

    private static final Logger log = LoggerFactory.getLogger(TaskAssignmentServiceImpl.class);

    @Autowired
    private IEmployeeService employeeService;

    @Autowired
    private WorkFlowTypeRepository workFlowTypeRepository;

    @Autowired
    private IWorkflowTyepResolverService workflowTyepResolverService;

    private Organisation org;

    @POST
    @Path("/initial")
    @Override
    @ApiOperation(value = "Initial TaskAssignment By WorkflowType", notes = "Initial TaskAssignment By WorkflowType", response = TaskAssignment.class)
    public TaskAssignment getInitialByWorkflowType(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {
        final WorkflowMas workflowType = workFlowTypeRepository.findOne(taskAssignmentRequest.getWorkflowTypeId());
        return getInitialTaskAassignment(workflowType);
    }

    @POST
    @Path("/nextEscalation")
    @Override
    @ApiOperation(value = "Next escalation TaskAssignment By WorkflowType", notes = "Next escalation TaskAssignment By WorkflowType", response = TaskAssignment.class)
    public TaskAssignment getNextEscalationByWorkflowTypeAndCurrentEscalationIndex(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {
        final WorkflowMas workflowType = workFlowTypeRepository.findOne(taskAssignmentRequest.getWorkflowTypeId());
        int currentEscalationIndex = taskAssignmentRequest.getCurrentEscalationIndex();
        currentEscalationIndex = (currentEscalationIndex <= 0) ? 0 : currentEscalationIndex - 1;
        return getNextEscalationTaskAassignment(workflowType, currentEscalationIndex,
                taskAssignmentRequest.getServiceEventName());
    }

    @POST
    @Path("/servicesEvent/name")
    @Override
    @ApiOperation(value = "ServicesEvent TaskAssignment by WorkflowTypeId and ServiceEventName", notes = "ServicesEvent TaskAssignment by WorkflowTypeId and ServiceEventName", response = TaskAssignment.class)
    public TaskAssignment getServicesEventByWorkflowTypeAndServiceEventName(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {
        final WorkflowMas workflowType = workFlowTypeRepository.findOne(taskAssignmentRequest.getWorkflowTypeId());
        return getServicesEventTaskAassignment(workflowType, taskAssignmentRequest);
    }

    @POST
    @Path("/eventLevels")
    @Override
    @ApiOperation(value = "ServicesEvent levels with TaskAssignment by WorkflowTypeId and ServiceEventName", notes = "ServicesEvent levels with TaskAssignment by WorkflowTypeId and ServiceEventName", response = TaskAssignment.class)
    public LinkedHashMap<String, TaskAssignment> getEventLevelsByWorkflowTypeAndEventName(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {

        String eventRegex = taskAssignmentRequest.getServiceEventName();
        final WorkflowMas workflowType = workFlowTypeRepository.findOne(taskAssignmentRequest.getWorkflowTypeId());
        List<WorkflowDet> workflowDetList = workflowType.getWorkflowDetList();
        LinkedHashMap<String, TaskAssignment> eventLevels = new LinkedHashMap<String, TaskAssignment>();
        org = workflowType.getOrganisation();
        log.info("Retrieving Event Level from work-flow master id |" + workflowType.getWfId() + "using regx "
                + eventRegex);
        workflowDetList.forEach(wd -> {
            if (Pattern.compile(Pattern.quote(wd.getServicesEventEntity().getSystemModuleFunction().getSmfdescription()),
                    Pattern.CASE_INSENSITIVE).matcher(eventRegex).find()) {
                TaskAssignment taskAassignment = getTaskAassignment(workflowDetList, wd);
                eventLevels.put(MainetConstants.LEVEL + MainetConstants.operator.UNDER_SCORE + (eventLevels.size() + 1),
                        taskAassignment);
            }
        });
        return (eventLevels.isEmpty()) ? null : eventLevels;
    }

    @POST
    @Path("/eventLevelGroups")
    @Override
    @ApiOperation(value = "ServicesEvent level groups with TaskAssignment by WorkflowTypeId and ServiceEventName", notes = "ServicesEvent level groups with TaskAssignment by WorkflowTypeId and ServiceEventName", response = TaskAssignment.class)
    public LinkedHashMap<String, LinkedHashMap<String, TaskAssignment>> getEventLevelGroupsByWorkflowTypeAndEventName(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {
        String eventRegex = taskAssignmentRequest.getServiceEventName();
        final WorkflowMas workflowType = workFlowTypeRepository.findOne(taskAssignmentRequest.getWorkflowTypeId());
        List<WorkflowDet> workflowDetList = workflowType.getWorkflowDetList();
        LinkedHashMap<String, LinkedHashMap<String, TaskAssignment>> eventLevelGroups = new LinkedHashMap<>();
        org = workflowType.getOrganisation();

        // Grouping by department name
        Map<String, List<WorkflowDet>> workflowDetGrp = workflowDetList.stream()
                .collect(orderedroupingBy(
                        wd -> wd.getEventDepartment().getDpDeptdesc()));

        workflowDetGrp.forEach((department, wds) -> {
            LinkedHashMap<String, TaskAssignment> eventLevels = new LinkedHashMap<String, TaskAssignment>();
            log.info("Retrieving Event Level from work-flow master id |" + workflowType.getWfId() + "using regx "
                    + eventRegex);
            wds.forEach(wd -> {
                if (Pattern.compile(Pattern.quote(wd.getServicesEventEntity().getSystemModuleFunction().getSmfdescription()),
                        Pattern.CASE_INSENSITIVE).matcher(eventRegex).find()) {

                    TaskAssignment taskAassignment = getTaskAassignment(workflowDetList, wd);
                    eventLevels.put(MainetConstants.LEVEL + MainetConstants.operator.UNDER_SCORE + (eventLevels.size() + 1),
                            taskAassignment);
                }
            });
            if (!eventLevels.isEmpty())
                eventLevelGroups.put(MainetConstants.GROUP + MainetConstants.operator.UNDER_SCORE + (eventLevelGroups.size() + 1),
                        eventLevels);
        });
        return (eventLevelGroups.isEmpty()) ? null : eventLevelGroups;
    }

    @POST
    @Path("/department/service")
    @Override
    @ApiOperation(value = "Initial TaskAssignment By OrgId, departmentId, serviceId and WordZoneLevels", notes = "Initial TaskAssignment By OrgId, departmentId, serviceId and WordZoneLevels", response = TaskAssignment.class)
    public TaskAssignment resolveServiceWorkflowTypeAndGetInitialTaskAassignment(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {
        final WorkflowMas workflowType = workflowTyepResolverService.resolveServiceWorkflowType(
                taskAssignmentRequest.getOrgId(),
                taskAssignmentRequest.getDeptId(),
                taskAssignmentRequest.getServiceId(),
                taskAssignmentRequest.getCodIdOperLevel1(),
                taskAssignmentRequest.getCodIdOperLevel2(),
                taskAssignmentRequest.getCodIdOperLevel3(),
                taskAssignmentRequest.getCodIdOperLevel4(),
                taskAssignmentRequest.getCodIdOperLevel5());
        return getInitialTaskAassignment(workflowType);
    }

    @POST
    @Path("/department/complaint")
    @Override
    @ApiOperation(value = "Initial TaskAssignment By OrgId, departmentId, complaintId, and WordZoneLevels", notes = "Initial TaskAssignment By OrgId, departmentId, complaintId and WordZoneLevels", response = TaskAssignment.class)
    public TaskAssignment resolveComplaintWorkflowTypeAndGetInitialTaskAassignment(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {
        final WorkflowMas workflowType = workflowTyepResolverService.resolveComplaintWorkflowType(
                taskAssignmentRequest.getOrgId(),
                taskAssignmentRequest.getDeptId(),
                taskAssignmentRequest.getCompTypeId(),
                taskAssignmentRequest.getCodIdOperLevel1(),
                taskAssignmentRequest.getCodIdOperLevel2(),
                taskAssignmentRequest.getCodIdOperLevel3(),
                taskAssignmentRequest.getCodIdOperLevel4(),
                taskAssignmentRequest.getCodIdOperLevel5());
        return getInitialTaskAassignment(workflowType);
    }

    // Added by Vidyesh Vanmali on 19-06-2019
    @POST
    @Path("/initiator")
    @Override
    @ApiOperation(value = "Initial TaskAssignment By empId and OrgId", notes = "Initial TaskAssignment By empId and OrgId", response = TaskAssignment.class)
    public TaskAssignment sendBackToInitiatorByRoleTaskAssignment(
            @ApiParam(value = "Task assignment request", required = true) TaskAssignmentRequest taskAssignmentRequest) {
        TaskAssignment taskAssignment = new TaskAssignment();
        List<Employee> employeeList = new ArrayList<Employee>();
        String actorId = taskAssignmentRequest.getInitiatorActorId().trim();
        String[] actorIds = actorId.split(MainetConstants.operator.COMMA);
        Set<String> requestorActorIds = new HashSet<String>();
        String mobNo = null;
        for (String actor : actorIds) {
            if (actor.length() < 10) {
                actorId = actor;
                requestorActorIds.add(actorId);
            }
            if (actor.length() == 10) {
                mobNo = actor;
                requestorActorIds.add(mobNo);
            }
        }
        if (taskAssignmentRequest.getInitiatorActorRole() == null) {
            employeeList = employeeService.getEmployeeListByEmpIdAndOrgId(Long.parseLong(actorId),
                    taskAssignmentRequest.getOrgId());
        } else {
            employeeList = employeeService.getEmployeeListByGmIdAndOrgId(
                    Long.parseLong(taskAssignmentRequest.getInitiatorActorRole()),
                    taskAssignmentRequest.getOrgId());
        }

        if (!employeeList.isEmpty()) {
            Set<String> empIds = employeeList.stream().map(e -> e.getEmpId().toString()).collect(Collectors.toSet());
            if (mobNo != null) {
                empIds.add(mobNo);
            }
            Set<String> roles = employeeList.stream().map(e -> e.getGmid().toString()).collect(Collectors.toSet());
            String newActorId = String.join(MainetConstants.operator.COMMA, empIds).trim();
            String actorRole = String.join(MainetConstants.operator.COMMA, roles).trim();
            taskAssignment.setActorId(newActorId);
            taskAssignment.setActorRole(actorRole);
            taskAssignment.setActorIds(empIds);
            taskAssignment.setActorRoles(roles);
        } else {
            taskAssignment.setActorId(String.join(MainetConstants.operator.COMMA, requestorActorIds).trim());
            taskAssignment.setActorIds(requestorActorIds);
        }

        taskAssignment.setOrgId(taskAssignmentRequest.getOrgId());
        taskAssignment.setApproverCount(1);
        // Event Details
        taskAssignment.setUrl("");
        taskAssignment.setServiceEventId(0L);
        taskAssignment.setServiceEventName(null);
        taskAssignment.setServiceEventNameReg(null);
        // Service details
        taskAssignment.setServiceId(null);
        taskAssignment.setServiceName(null);
        taskAssignment.setServiceNameReg(null);
        // Department details
        taskAssignment.setDeptId(null);
        taskAssignment.setDeptName(null);
        taskAssignment.setDeptNameReg(null);
        // SLA Details
        taskAssignment.setSla("");
        taskAssignment.setSlaUnit("");
        taskAssignment.setTaskSlaDurationInMS(0l);
        taskAssignment.setApplicationSlaDurationInMS(0l);
        // Escalation details
        taskAssignment.setEscalationIndex(0);

        return taskAssignment;
    }

    /**
     * This method retrieve first task from given WorkflowMas task list and prepares TaskAssignment
     * 
     * @param workflowType
     * @return
     */
    private TaskAssignment getInitialTaskAassignment(final WorkflowMas workflowType) {
        if (workflowType == null)
            return null;
        org = workflowType.getOrganisation();
        List<WorkflowDet> workflowMappings = workflowType.getWorkflowDetList();
        WorkflowDet wfm = workflowMappings.get(0);
        TaskAssignment taskAassignment = getTaskAassignment(workflowMappings, wfm);
        return taskAassignment;
    }

    /**
     * This method retrieve next escalation task from given WorkflowMas task list and prepares TaskAssignment. If
     * currentEscalationIndex is last level of task list then it will return same task(last task) again.
     * 
     * @param workflowType
     * @param currentEscalationIndex
     * @param serviceEventName
     * @return
     */
    private TaskAssignment getNextEscalationTaskAassignment(final WorkflowMas workflowType, final int currentEscalationIndex,
            final String serviceEventName) {
        org = workflowType.getOrganisation();
        TaskAssignment taskAassignment = null;
        WorkflowDet current = null;
        WorkflowDet next = null;
        List<WorkflowDet> workflowMappings = workflowType.getWorkflowDetList();
        if (serviceEventName != null)
            workflowMappings = workflowMappings.stream().filter(p -> p.getServicesEventEntity().getSystemModuleFunction()
                    .getSmfdescription().equalsIgnoreCase(serviceEventName)).collect(Collectors.toList());

        if ((workflowMappings.size() - 1) >= currentEscalationIndex) {
            current = workflowMappings.get(currentEscalationIndex);
        } else {
            next = workflowMappings.get((workflowMappings.size() - 1));
        }
        if (current != null) {
            if ((workflowMappings.size() - 1) >= (currentEscalationIndex + 1)) {
                next = workflowMappings.get((currentEscalationIndex + 1));
            } else {
                next = current;
            }
        }
        if (next != null) {
            taskAassignment = getTaskAassignment(workflowMappings, next);
        }
        return taskAassignment;
    }

    /**
     * This methods will filter task of by event name from given WorkflowDet task list and returns TaskAssignment.
     * 
     * @param workflowType
     * @param taskAssignmentRequest
     * @return
     */
    private TaskAssignment getServicesEventTaskAassignment(final WorkflowMas workflowType,
            final TaskAssignmentRequest taskAssignmentRequest) {
        org = workflowType.getOrganisation();
        TaskAssignment taskAassignment = null;

        if (taskAssignmentRequest.getCurrentEscalationIndex() != null) {
            taskAassignment = getCurrentIndexTaskAsignment(workflowType, taskAssignmentRequest);
        } else {
            final List<WorkflowDet> workflowMappings = workflowType.getWorkflowDetList();
            final ListIterator<WorkflowDet> itr = workflowMappings.listIterator();
            while (itr.hasNext()) {
                final WorkflowDet wfm = itr.next();
                final ServicesEventEntity see = wfm.getServicesEventEntity();
                if (see.getSystemModuleFunction().getSmfdescription()
                        .equalsIgnoreCase(taskAssignmentRequest.getServiceEventName())) {
                    taskAassignment = getTaskAassignment(workflowMappings, wfm);
                    break;
                }
            }
        }
        log.info("Request to get Employee List to assign :" + taskAassignment.toString());
        return taskAassignment;
    }

    private TaskAssignment getCurrentIndexTaskAsignment(WorkflowMas workflowType,
            TaskAssignmentRequest taskAssignmentRequest) {
        TaskAssignment taskAssignment = null;
        String eventRegex = taskAssignmentRequest.getServiceEventName();
        List<WorkflowDet> workflowDetList = workflowType.getWorkflowDetList();
        LinkedHashMap<String, LinkedHashMap<String, WorkflowDet>> eventLevelGroups = new LinkedHashMap<>();
        WorkflowDet obj = null;
        int escalationIndex = 0;

        if (taskAssignmentRequest.getCurrentEscalationGroupIndex() == null) {
            workflowDetList = workflowDetList.stream().filter(p -> p.getServicesEventEntity().getSystemModuleFunction()
                    .getSmfdescription().equalsIgnoreCase(taskAssignmentRequest.getServiceEventName()))
                    .collect(Collectors.toList());
            int currentLevelIndex = taskAssignmentRequest.getCurrentEscalationIndex() - 1;
            taskAssignmentRequest.setCurrentEscalationGroupIndex(1);// if there is no group level checker(by default 1).
            if (workflowDetList.size() >= taskAssignmentRequest.getCurrentEscalationIndex()) {
                taskAssignment = getTaskAassignment(workflowDetList,
                        workflowDetList.get(currentLevelIndex));
                escalationIndex = taskAssignmentRequest.getCurrentEscalationIndex();
            } else {
                taskAssignment = getTaskAassignment(workflowDetList,
                        workflowDetList.get(workflowDetList.size() - 1));
                escalationIndex = workflowDetList.size();
            }
            taskAssignment.setEscalationIndex(escalationIndex);
        } else {
            Map<String, List<WorkflowDet>> workflowDetGrp = workflowDetList.stream()
                    .collect(orderedroupingBy(
                            wd -> wd.getEventDepartment().getDpDeptdesc()));

            workflowDetGrp.forEach((department, wds) -> {
                LinkedHashMap<String, WorkflowDet> eventLevels = new LinkedHashMap<String, WorkflowDet>();
                eventLevelGroups.put(MainetConstants.LEVEL + (eventLevelGroups.size() + 1), eventLevels);
                wds.forEach(wd -> {
                    if (Pattern.compile(Pattern.quote(wd.getServicesEventEntity().getSystemModuleFunction().getSmfdescription()),
                            Pattern.CASE_INSENSITIVE).matcher(eventRegex).find())
                        eventLevels.put(
                                MainetConstants.LEVEL + (eventLevels.size() + 1),
                                wd);
                });
                eventLevelGroups.put(MainetConstants.LEVEL + (eventLevelGroups.size()), eventLevels);
            });

            if (!eventLevelGroups.isEmpty()
                    && eventLevelGroups
                            .containsKey(MainetConstants.LEVEL + taskAssignmentRequest.getCurrentEscalationGroupIndex())
                    && eventLevelGroups.get(MainetConstants.LEVEL + taskAssignmentRequest.getCurrentEscalationGroupIndex())
                            .size() >= taskAssignmentRequest.getCurrentEscalationIndex()) {

                obj = eventLevelGroups
                        .get(MainetConstants.LEVEL + (taskAssignmentRequest.getCurrentEscalationGroupIndex()))
                        .get(MainetConstants.LEVEL + taskAssignmentRequest.getCurrentEscalationIndex());
                taskAssignment = getTaskAassignment(workflowDetList, obj);
                taskAssignment.setEscalationGroupIndex(taskAssignmentRequest.getCurrentEscalationGroupIndex());
                escalationIndex = taskAssignmentRequest.getCurrentEscalationIndex();
            } else if (taskAssignmentRequest.getCurrentEscalationGroupIndex() < eventLevelGroups.size()) {
                obj = eventLevelGroups
                        .get(MainetConstants.LEVEL + (taskAssignmentRequest.getCurrentEscalationGroupIndex() + 1))
                        .get(MainetConstants.LEVEL + 1);
                taskAssignment = getTaskAassignment(workflowDetList, obj);
                escalationIndex = 1;
                taskAssignment.setEscalationGroupIndex(taskAssignmentRequest.getCurrentEscalationGroupIndex() + 1);

            } else if (!eventLevelGroups.isEmpty()) {
                int size = eventLevelGroups.get(MainetConstants.LEVEL + (eventLevelGroups.size())).size();
                obj = eventLevelGroups
                        .get(MainetConstants.LEVEL + (eventLevelGroups.size()))
                        .get(MainetConstants.LEVEL + size);
                taskAssignment = getTaskAassignment(workflowDetList, obj);
                escalationIndex = size;
                taskAssignment.setEscalationGroupIndex(eventLevelGroups.size());
            }

            if (taskAssignment != null)
                taskAssignment.setEscalationIndex(escalationIndex);
        }

        return taskAssignment;
    }

    /**
     * 
     * This method prepares TaskAssignment instance using WorkflowDet.
     * 
     * @param workflowMappings
     * @param wfm
     * @return
     */
    private TaskAssignment getTaskAassignment(List<WorkflowDet> workflowMappings, WorkflowDet wfm) {

        if ((wfm.getRoleOrEmpIds() != null && !wfm.getRoleOrEmpIds().isEmpty())) {
            final TaskAssignment assignee = new TaskAssignment();

            if (wfm.getRoleType().equals(MainetConstants.Common_Constant.ROLE)) {
                assignee.setActorRole(wfm.getRoleOrEmpIds());
                // Retrieve employee by GMID
                String[] roles = wfm.getRoleOrEmpIds().split(MainetConstants.operator.COMMA);
                List<Employee> employees = employeeService
                        .getByGmId(Arrays.stream(roles).map(Long::parseLong).collect(Collectors.toList()));
                Set<String> empIds = employees.stream().map(e -> e.getEmpId().toString()).collect(Collectors.toSet());
                assignee.setActorIds(empIds);
                assignee.setActorId(empIds.stream().collect(Collectors.joining(MainetConstants.operator.COMMA)));

            } else {
                assignee.setActorId(wfm.getRoleOrEmpIds());
                String[] emps = wfm.getRoleOrEmpIds().split(MainetConstants.operator.COMMA);
                assignee.setActorIds(Arrays.stream(emps).collect(Collectors.toSet()));
            }

            assignee.setOrgId(wfm.getEventOrganisation().getOrgid());
            assignee.setApproverCount(wfm.getApprCount());
            // Event Details
            assignee.setUrl(wfm.getServicesEventEntity().getSystemModuleFunction().getSmfaction());
            assignee.setServiceEventId(wfm.getServicesEventEntity().getSystemModuleFunction().getSmfid());
            assignee.setServiceEventName(wfm.getServicesEventEntity().getSystemModuleFunction().getSmfname());
            assignee.setServiceEventNameReg(wfm.getServicesEventEntity().getSystemModuleFunction().getSmfname_mar());
            // Service details
            assignee.setServiceId(wfm.getWfId().getService().getSmServiceId());
            assignee.setServiceName(wfm.getWfId().getService().getSmServiceName());
            assignee.setServiceNameReg(wfm.getWfId().getService().getSmServiceNameMar());
            // Department details
            assignee.setDeptId(wfm.getEventDepartment().getDpDeptid());
            assignee.setDeptName(wfm.getEventDepartment().getDpDeptdesc());
            assignee.setDeptNameReg(wfm.getEventDepartment().getDpNameMar());
            // SLA Details
            assignee.setSla(wfm.getSla());
            assignee.setSlaUnit(getSlaUnitDesc(wfm.getUnit().toString()));
            assignee.setTaskSlaDurationInMS(wfm.getSlaCalPrimitiveLongValue());
            assignee.setApplicationSlaDurationInMS(
                    workflowMappings.parallelStream().mapToLong(WorkflowDet::getSlaCalPrimitiveLongValue).sum());
            // Escalation details
            int index = workflowMappings.indexOf(wfm);
            int escalationIndex = (index < 0) ? index : index + 1;
            assignee.setEscalationIndex(escalationIndex);
            log.info("Request to get Employee List to assign :" + assignee.getActorId().toString());
            return assignee;
        } else {
            return null;
        }
    }

    /**
     * This method retrieve SLA duration code for given slaUnit from prefixes
     * 
     * @param slaUnit
     * @return
     */
    private String getSlaUnitDesc(String slaUnit) {
        String slaUnitDesc = MainetConstants.BLANK;
        if (slaUnit != null && slaUnit.isEmpty())
            return slaUnitDesc;
        List<LookUp> lookUps = CommonMasterUtility.getLookUps(MainetConstants.ServiceCareCommon.UTS, org);
        for (LookUp lookUp : lookUps) {
            String lid = Long.toString(lookUp.getLookUpId());
            if (lid.equals(slaUnit)) {
                slaUnitDesc = lookUp.getLookUpCode();
                break;
            }
        }
        return slaUnitDesc.toLowerCase();
    }

    /**
     * This is ordered grouping collector.
     * 
     * @param function
     * @return
     */
    private static <T, K extends Comparable<K>> Collector<T, ?, LinkedHashMap<K, List<T>>> orderedroupingBy(
            Function<T, K> function) {
        return Collectors.groupingBy(function,
                LinkedHashMap::new, Collectors.toList());
    }

}
