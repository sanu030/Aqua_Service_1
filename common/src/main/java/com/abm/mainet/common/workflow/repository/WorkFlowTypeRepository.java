
package com.abm.mainet.common.workflow.repository;

import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.workflow.domain.WorkflowMas;

/**
 * @author hiren.poriya
 *
 */

@Primary @Repository
public interface WorkFlowTypeRepository extends JpaRepository<WorkflowMas, Long> {

	@Modifying
	@Query("update WorkflowDet e set e.status = ?1,e.updatedBy = ?2,e.updatedDate = CURRENT_DATE where e.wfdId in (?3)")
	@Transactional
	void deleteRecordDetails(String flag, Long empId, List<Long> id);

	@Modifying
	@Query("update WorkflowMas e set e.status = ?1,e.updatedBy = ?2,e.updatedDate = CURRENT_DATE where e.wfId in ?3")
	@Transactional
	void deleteWorkFLow(String flag, Long empId, Long id);

	@Query("select w.id,o.ONlsOrgname,o.oNlsOrgnameMar,d.dpDeptdesc,d.dpNameMar,d.dpDeptid,o.orgid,w.complaint.compId,w.complaint.complaintDesc from WorkflowMas w join w.organisation o join w.department d  where w.status = ?1 ")
	List<Object[]> findAllComplaintRecords(String activeFlag);

	@Query("select w.id,o.ONlsOrgname,o.oNlsOrgnameMar,d.dpDeptdesc,d.dpNameMar,d.dpDeptid,o.orgid,w.service.smServiceId,w.service.smServiceName from WorkflowMas w join w.organisation o join w.department d  where w.status = ?1 ")
	List<Object[]> findAllServiceRecords(String activeFlag);

	@Query("select w from WorkflowMas w where w.organisation.orgid = ?1 and"
			+ "  w.department.dpDeptid = ?2 and  w.service.smServiceId = ?3 and  w.status = ?4 ")
	List<WorkflowMas> findWorkFlowByServiceAndDept(Long orgId, Long deptId, Long serviceId, String status);

	@Query("select w from WorkflowMas w where w.organisation.orgid = ?1 and  w.department.dpDeptid = ?2 and w.status = ?3 ")
	List<WorkflowMas> findWorkFlowByDepartment(Long orgId, Long deptId, String status);

	@Query("select w from WorkflowMas w"
			+ " where w.organisation.orgid = ?1 and  w.department.dpDeptid = ?2 and  w.service.smServiceId = ?3 and  w.status = ?4 ")
	List<WorkflowMas> findRecords(Long orgId, Long deptId, Long serviceId, String status);

	@Query("SELECT wt FROM WorkflowMas wt where wt.organisation.orgid =:orgId and wt.department.dpDeptid =:deptId and wt.complaint.compId =:compId")
	List<WorkflowMas> getWorkFlowTypeByOrgDepartmentAndComplaintType(@Param("orgId") long orgId,
			@Param("deptId") long deptId, @Param("compId") long compId);

	@Query("SELECT wt FROM WorkflowMas wt where wt.organisation.orgid =:orgId and wt.complaint.compId =:compId and wt.type = 'N' AND wt.status = 'Y'")
	public WorkflowMas getWorkFlowTypeByOrgDepartmentAndComplaintTypeForWardZone(@Param("orgId") long orgId,
			@Param("compId") long compId);

	@Query("SELECT wt FROM WorkflowMas wt where wt.organisation.orgid =:orgId and wt.department.dpDeptid =:deptId and wt.complaint.compId =:compId and wt.type = 'N'")
	public WorkflowMas getWorkFlowTypeByOrgDepartmentAndComplaintTypeForWardZone(@Param("orgId") long orgId,
			@Param("deptId") long deptId, @Param("compId") long compId);

	@Query("SELECT wft FROM WorkflowMas wft WHERE wft.service.smServiceId =:smServiceId AND wft.department.dpDeptid =:dpDeptid and wft.organisation.orgid =:orgid")
	public List<WorkflowMas> getWorkFlowByServiceIdDeptIdAndOrgId(@Param("smServiceId") long serviceId,
			@Param("dpDeptid") long deptId, @Param("orgid") long orgId);

	@Query("SELECT wt FROM WorkflowMas wt " + "where wt.organisation.orgid =:orgId " + "AND wt.complaint != NULL "
			+ "AND wt.complaint.isActive = 1 " + "AND wt.department.status = 'A' " + "AND wt.status =:status")
	public List<WorkflowMas> getActiveComplaintWorkFlowTypeByOrgId(@Param("orgId") long orgId,
			@Param("status") String status);

	@Query("SELECT wt FROM WorkflowMas wt where wt.organisation.orgid =:orgId AND wt.complaint.compId =:compId AND wt.status = 'Y'")
	public List<WorkflowMas> getComplaintWorkFlowTypeByOrgIdAndComplaintId(@Param("orgId") long orgId,
			@Param("compId") long compId);

	@Query("SELECT COUNT (d.servicesEventEntity.serviceEventId) FROM WorkflowMas m , WorkflowDet d, ServicesEventEntity s WHERE m.status IS 'Y' "
			+ " AND d.status IS 'Y' AND d.wfId.wfId= m.wfId AND  d.servicesEventEntity.serviceEventId=s.serviceEventId  AND  "
			+ " m.organisation.orgid =:orgId AND m.department.dpDeptid =:deptId AND m.service.smServiceId =:serviceId AND "
			+ "  s.systemModuleFunction.smfid in(:eventIds) ")
	int isEventMapped(@Param("eventIds") List<Long> deletedList, @Param("orgId") long orgId,
			@Param("deptId") Long deptId, @Param("serviceId") Long serviceId);

	@Query("SELECT w FROM WorkflowMas w where w.wfId in (:wfIds)")
	public List<WorkflowMas> findAllByIds(@Param("wfIds") Set<Long> wfIds);

	/**
	 * Service all type workflow resolver query.
	 * 
	 * @param orgId
	 * @param deptId
	 * @param serviceId
	 * @return
	 */
	@Query("SELECT wt FROM WorkflowMas wt where" + " wt.organisation.orgid =:orgId"
			+ " and wt.department.dpDeptid =:deptId" + " and wt.service.smServiceId =:serviceId"
			+ " and wt.complaint is NULL" + " and wt.type = 'A'" + " and wt.status = 'Y'")
	public WorkflowMas getWorkFlowTypeByOrgDepartmentAndServiceIdForAllWardZone(@Param("orgId") long orgId,
			@Param("deptId") long deptId, @Param("serviceId") long serviceId);

	/**
	 * Complaint all type workflow resolver query.
	 * 
	 * @param orgId
	 * @param compId
	 * @return
	 */
	@Query("SELECT wt FROM WorkflowMas wt where" + " wt.organisation.orgid =:orgId"
			+ " and wt.complaint.compId =:compId" + " and wt.type = 'A'" + " and wt.status = 'Y'")
	public WorkflowMas getWorkFlowTypeByOrgDepartmentAndComplaintTypeForAllWardZone(@Param("orgId") long orgId,
			@Param("compId") long compId);

	/**
	 * get find Department Id by TaskName
	 * 
	 * @param taskName
	 * @param orgId
	 * @param workFlowId
	 * @return deptId
	 */
	@Query("Select wfd.eventDepartment.dpDeptid from WorkflowDet wfd,ServicesEventEntity se,SystemModuleFunction smf "
			+ "where wfd.servicesEventEntity.serviceEventId = se.serviceEventId and "
			+ "se.systemModuleFunction.smfid =smf.smfid and smf.smfname =:taskName "
			+ "and wfd.currentOrganisation.orgid =:orgId and wfd.wfId.wfId =:workFlowId ")
	public Long findDepartmentByTaskName(@Param("taskName") String taskName, @Param("orgId") Long orgId,
			@Param("workFlowId") Long workFlowId);

	/**
	 * To get All Work flow Defined DepartmentIds By OrgId
	 * 
	 * @param orgId
	 * @return List<Long>
	 */
	@Query("SELECT DISTINCT wfd.eventDepartment FROM WorkflowDet wfd, WorkflowMas wt,ServiceMaster service where wt.service.smServiceId = service.smServiceId and wt.wfId = wfd.wfId.wfId and service.smShortdesc=:serviceShortCode and wt.organisation.orgid =:orgId")
	List<Department> getAllWorkflowDefinedDepartmentByOrgId(@Param("orgId") Long orgId,
			@Param("serviceShortCode") String serviceShortCode);

    @Query("select wfm from WorkflowMas wfm where wfm.status = 'Y' and wfm.workflowMode =:workflowMode")
    List<WorkflowMas> resolveAutoEscalationWorkFlow(@Param("workflowMode") Long workflowMode);
    
    @Query("SELECT wt FROM WorkflowMas wt where" + " wt.organisation.orgid =:orgId"
			+ " and wt.department.dpDeptid =:deptId" + " and wt.service.smServiceId =:serviceId"
			+ " and wt.sectionAct =:sectionAct" + " and wt.complaint is NULL" + " and wt.type = 'A'"
			+ " and wt.status = 'Y'")
	public WorkflowMas getWorkFlowTypeByOrgDeptServiceIdAndSectionIdForAllWardZone(@Param("orgId") long orgId,
			@Param("deptId") long deptId, @Param("serviceId") long serviceId, @Param("sectionAct") long sectionAct);

	@Query(value = " SELECT a.APM_APPLICATION_ID AS APM_APPLICATION_ID,\r\n"
			+ "                        a.WORKFLOW_ACT_ID AS WORKFLOW_ACT_ID, \r\n"
			+ "                        a.ORGID AS ORGID, \r\n"
			+ "                        c.DP_DEPTID AS DP_DEPTID, \r\n"
			+ "                        (SELECT  DP_DEPTDESC FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_DEPTDESC, \r\n"
			+ "                        (SELECT  DP_NAME_MAR FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_NAME_MAR, \r\n"
			+ "                        c.SM_SERVICE_ID AS SM_SERVICE_ID, \r\n"
			+ "                        (SELECT SM_SERVICE_NAME FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME, \r\n"
			+ "                        (SELECT SM_SERVICE_NAME_MAR FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME_MAR, \r\n"
			+ "                        c.EVENT_ID AS EVENT_ID, \r\n"
			+ "                        (SELECT SMFNAME FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventName, \r\n"
			+ "                        (SELECT SMFNAME_MAR FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventNameReg, \r\n"
			+ "                        a.TASK_ID AS TASK_ID, \r\n"
			+ "                       a.TASK_NAME AS TASK_NAME, \r\n"
			+ "                        c.SMFACTION AS SMFACTION, \r\n"
			+ "                        e.DATE_OF_REQUEST AS DATE_OF_REQUEST, \r\n"
			+ "                        c.WORKFLOW_REQ_ID AS WORKFLOW_REQ_ID, \r\n"
			+ "                        c.TASK_STATUS AS TASK_STATUS, \r\n"
			+ "                        a.DECISION AS DECISION, \r\n" + "                        a.EMPID AS EMPID, \r\n"
			+ "                        a.COMMENTS AS COMMENTS, \r\n"
			+ "                        a.REFERENCE_ID AS REFERENCE_ID,\r\n"
			+ "                        e.EMPL_TYPE AS EMPL_TYPE,                    \r\n"
			+ "                                   c.WFTASK_COMPDATE AS WFTASK_COMPDATE,\r\n"
			+ "                                a.CREATED_DATE AS CREATED_DATE,\r\n"
			+ "                                a.CREATED_BY AS CREATED_BY,\r\n"
			+ "                                a.UPDATED_DATE AS UPDATED_DATE,\r\n"
			+ "                            a.UPDATED_BY AS UPDATED_BY ,\r\n"
			+ "                        concat(COALESCE(m.EMPNAME,'') , concat(\" \" ,concat(COALESCE(m.EMPMNAME,'') ,concat(\" \" ,COALESCE(m.EMPLNAME,'') ))))  as empName ,\r\n"
			+ "                    m.EMPEMAIL,\r\n"
			+ "                    (select DSGNAME from designation where dsgid=m.DSGID) as dsgname,\r\n"
			+ "                    m.GM_ID,m.EMPLOGINNAME\r\n" + "                    FROM tb_workflow_request e, \r\n"
			+ "                         tb_workflow_task c, \r\n"
			+ "                         tb_workflow_action a ,\r\n" + "                     employee m\r\n"
			+ "                    WHERE a.WFTASK_ID = c.WFTASK_ID and m.empid=a.empid\r\n"
			+ "                            AND e.WORKFLOW_REQ_ID = c.WORKFLOW_REQ_ID AND  (a.REFERENCE_ID = :referenceId) \r\n"
			+ "                            union\r\n"
			+ "                            SELECT a.APM_APPLICATION_ID AS APM_APPLICATION_ID,\r\n"
			+ "                        a.WORKFLOW_ACT_ID AS WORKFLOW_ACT_ID, \r\n"
			+ "                        a.ORGID AS ORGID, \r\n"
			+ "                        c.DP_DEPTID AS DP_DEPTID, \r\n"
			+ "                        (SELECT  DP_DEPTDESC FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_DEPTDESC, \r\n"
			+ "                        (SELECT  DP_NAME_MAR FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_NAME_MAR, \r\n"
			+ "                        c.SM_SERVICE_ID AS SM_SERVICE_ID, \r\n"
			+ "                        (SELECT SM_SERVICE_NAME FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME, \r\n"
			+ "                        (SELECT SM_SERVICE_NAME_MAR FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME_MAR, \r\n"
			+ "                        c.EVENT_ID AS EVENT_ID, \r\n"
			+ "                        (SELECT SMFNAME FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventName, \r\n"
			+ "                        (SELECT SMFNAME_MAR FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventNameReg, \r\n"
			+ "                        a.TASK_ID AS TASK_ID, \r\n"
			+ "                       a.TASK_NAME AS TASK_NAME, \r\n"
			+ "                        c.SMFACTION AS SMFACTION, \r\n"
			+ "                        e.DATE_OF_REQUEST AS DATE_OF_REQUEST, \r\n"
			+ "                        c.WORKFLOW_REQ_ID AS WORKFLOW_REQ_ID, \r\n"
			+ "                        c.TASK_STATUS AS TASK_STATUS, \r\n"
			+ "                        a.DECISION AS DECISION, \r\n" + "                        a.EMPID AS EMPID, \r\n"
			+ "                        a.COMMENTS AS COMMENTS, \r\n"
			+ "                        a.REFERENCE_ID AS REFERENCE_ID,\r\n"
			+ "                        e.EMPL_TYPE AS EMPL_TYPE,                    \r\n"
			+ "                                   c.WFTASK_COMPDATE AS WFTASK_COMPDATE,\r\n"
			+ "                                a.CREATED_DATE AS CREATED_DATE,\r\n"
			+ "                                a.CREATED_BY AS CREATED_BY,\r\n"
			+ "                                a.UPDATED_DATE AS UPDATED_DATE,\r\n"
			+ "                            a.UPDATED_BY AS UPDATED_BY ,\r\n"
			+ "                        concat(COALESCE(m.EMPNAME,'') , concat(\" \" ,concat(COALESCE(m.EMPMNAME,'') ,concat(\" \" ,COALESCE(m.EMPLNAME,'') ))))  as empName ,\r\n"
			+ "                    m.EMPEMAIL,\r\n"
			+ "                    (select DSGNAME from designation where dsgid=m.DSGID) as dsgname,\r\n"
			+ "                    m.GM_ID,m.EMPLOGINNAME\r\n" + "                    FROM tb_workflow_request e, \r\n"
			+ "                         tb_workflow_task c, \r\n"
			+ "                         tb_workflow_action a ,\r\n" + "                     employee m\r\n"
			+ "                    WHERE a.WFTASK_ID = c.WFTASK_ID and m.empid=a.empid\r\n"
			+ "                            AND e.WORKFLOW_REQ_ID = c.WORKFLOW_REQ_ID AND  (c.APM_APPLICATION_ID= :applicationId)\r\n"
			+ "                            order by TASK_ID" ,nativeQuery = true)
    List<Object[]> findByApplicationIdOrReferenceIdWithDetails(@Param("applicationId")Long applicationId,@Param("referenceId") String referenceId);
}
