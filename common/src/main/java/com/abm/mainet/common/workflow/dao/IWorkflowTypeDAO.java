package com.abm.mainet.common.workflow.dao;

import java.math.BigDecimal;
import java.util.List;

import com.abm.mainet.common.workflow.domain.AapleSarkarSummaryEntity;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.TaskSearchRequest;

public interface IWorkflowTypeDAO {

    /**
     * @param orgId
     * @param serviceId
     * @param compId
     * @return
     */
	public List<WorkflowMas> getDefinedActiveWorkFlows(Long orgId, Long deptId, Long serviceId, Long compId,Long sectionAct);

    public List<WorkflowMas> getAllWorkFlows(Long orgId, Long deptId, Long serviceId);

    public WorkflowMas getWorkFlowTypeByOrgDepartmentAndComplaintTypeForWardZone(Long orgId, Long compId,
            Long codIdOperLevel1,
            Long codIdOperLevel2,
            Long codIdOperLevel3,
            Long codIdOperLevel4,
            Long codIdOperLevel5);

    public WorkflowMas getServiceWorkFlowForAllWardZone(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
            Long sourceOfFund);
    
    public WorkflowMas getServiceWorkFlowForAllWardZone(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
            Long sourceOfFund,Long getwmschcodeid2);
    

    public WorkflowMas getServiceWorkFlowForWardZone(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
            Long codIdOperLevel1,
            Long codIdOperLevel2,
            Long codIdOperLevel3,
            Long codIdOperLevel4,
            Long codIdOperLevel5);
    
    public WorkflowMas getWorkFlowTypeByOrgDeptServiceIdAndSectionIdForWardZone(Long orgId, Long deptId, Long serviceId,
            Long sectionAct,
            Long codIdOperLevel1,
            Long codIdOperLevel2,
            Long codIdOperLevel3,
            Long codIdOperLevel4,
            Long codIdOperLevel5);

	List<Object[]> allDeshBoardWorkFlowFetch(TaskSearchRequest taskSearchRequest);
	
	List<Object[]> getTasksCountForAllEmployee(TaskSearchRequest taskSearchRequest);

	List<Object[]> getTasksCountForRTSservicesAllEmployee(TaskSearchRequest taskSearchRequest);

	List<Object[]> allDeshBoardWorkFlowRtsservicesFetch(TaskSearchRequest taskSearchRequest);

	public List<AapleSarkarSummaryEntity> getAapleSarkarSummary();

}
