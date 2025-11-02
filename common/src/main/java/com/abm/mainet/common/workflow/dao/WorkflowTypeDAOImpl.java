package com.abm.mainet.common.workflow.dao;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.Query;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.workflow.domain.AapleSarkarSummaryEntity;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.TaskSearchRequest;

@Primary @Repository
public class WorkflowTypeDAOImpl extends AbstractDAO<WorkflowMas> implements IWorkflowTypeDAO {

	@Override
	public List<WorkflowMas> getDefinedActiveWorkFlows(Long orgId, Long deptId, Long serviceId, Long compId,Long sectionAct) {
		StringBuilder sb = new StringBuilder();
		sb.append("select wt from WorkflowMas wt where wt.status = 'Y' and wt.organisation.orgid =" + orgId
				+ " and wt.department.dpDeptid = " + deptId + " and wt.service.smServiceId = " + serviceId);
		if (compId != 0 && compId != null) {
			sb.append(" and wt.complaint.compId = " + compId);
		}
		if (sectionAct != 0 && sectionAct != null) {
			sb.append(" and wt.sectionAct = " + sectionAct);
		}
		sb.append(" order by wt.fromAmount asc ");
		Query query = this.createQuery(sb.toString());
		@SuppressWarnings("unchecked")
		List<WorkflowMas> list = query.getResultList();
		return list;
	}

    @Override
    public List<WorkflowMas> getAllWorkFlows(Long orgId, Long deptId, Long serviceId) {
        StringBuilder sb = new StringBuilder();
        sb.append("select wt from WorkflowMas wt where wt.organisation.orgid = " + orgId);

        if (deptId != 0 && deptId != null) {
            sb.append(" and wt.department.dpDeptid = " + deptId);
        }
        if (serviceId != 0 && serviceId != null) {
            sb.append(" and wt.service.smServiceId = " + serviceId);
        }
        sb.append(" order by wt.wfId desc ");
        Query query = this.createQuery(sb.toString());
        @SuppressWarnings("unchecked")
        List<WorkflowMas> list = query.getResultList();
        return list;
    }

    @Override
    public WorkflowMas getWorkFlowTypeByOrgDepartmentAndComplaintTypeForWardZone(Long orgId, Long compId,
            Long codIdOperLevel1, Long codIdOperLevel2, Long codIdOperLevel3, Long codIdOperLevel4,
            Long codIdOperLevel5) {

        StringBuilder builder = new StringBuilder();
        builder.append("SELECT wt FROM WorkflowMas wt"
                + " where wt.organisation.orgid = " + orgId
                + " and wt.complaint != NULL"
                + " and wt.complaint.compId = " + compId
                + " and wt.type = 'N'"
                + " and wt.status = 'Y' ");
        if (codIdOperLevel1 != null)
            builder.append(" and wt.codIdOperLevel1 = " + codIdOperLevel1);
        if (codIdOperLevel2 != null)
            builder.append(" and wt.codIdOperLevel2 = " + codIdOperLevel2);
        if (codIdOperLevel3 != null)
            builder.append(" and wt.codIdOperLevel3 = " + codIdOperLevel3);
        if (codIdOperLevel4 != null)
            builder.append(" and wt.codIdOperLevel4 = " + codIdOperLevel4);
        if (codIdOperLevel5 != null)
            builder.append(" and wt.codIdOperLevel5 = " + codIdOperLevel5);

        Query query = this.createQuery(builder.toString());
        @SuppressWarnings("unchecked")
        List<WorkflowMas> list = query.getResultList();
        return list.isEmpty() == true ? null : list.get(0);
    }

    @Override
    public WorkflowMas getServiceWorkFlowForWardZone(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
            Long codIdOperLevel1, Long codIdOperLevel2, Long codIdOperLevel3, Long codIdOperLevel4,
            Long codIdOperLevel5) {

        StringBuilder builder = new StringBuilder();
        builder.append("SELECT wt FROM WorkflowMas wt"
                + " where wt.organisation.orgid = " + orgId
                + " and wt.department.dpDeptid = " + deptId
                + " and wt.complaint = NULL"
                + " and wt.service.smServiceId = " + serviceId
                + " and wt.type = 'N'"
                + " and wt.status = 'Y' ");
        if (amount != null)
            builder.append(" and wt.fromAmount <= " + amount + " and wt.toAmount >= " + amount);
        if (codIdOperLevel1 != null && codIdOperLevel1 > 0d)
            builder.append(" and wt.codIdOperLevel1 = " + codIdOperLevel1);
        if (codIdOperLevel2 != null && codIdOperLevel2 > 0d)
            builder.append(" and wt.codIdOperLevel2 = " + codIdOperLevel2);
        if (codIdOperLevel3 != null && codIdOperLevel3 > 0d)
            builder.append(" and wt.codIdOperLevel3 = " + codIdOperLevel3);
        if (codIdOperLevel4 != null && codIdOperLevel4 > 0d)
            builder.append(" and wt.codIdOperLevel4 = " + codIdOperLevel4);
        if (codIdOperLevel5 != null && codIdOperLevel5 > 0d)
            builder.append(" and wt.codIdOperLevel5 = " + codIdOperLevel5);

        Query query = this.createQuery(builder.toString());
        @SuppressWarnings("unchecked")
        List<WorkflowMas> list = query.getResultList();
        return list.isEmpty() == true ? null : list.get(0);
    }

    @Override
    public WorkflowMas getServiceWorkFlowForAllWardZone(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
            Long sourceOfFund) {

        StringBuilder builder = new StringBuilder();
        builder.append("SELECT wt FROM WorkflowMas wt"
                + " where wt.organisation.orgid = " + orgId
                + " and wt.department.dpDeptid = " + deptId
                + " and wt.service.smServiceId = " + serviceId
                + " and wt.complaint is NULL"
                + " and wt.type = 'A'"
                + " and wt.status = 'Y'");

        if (sourceOfFund != null && sourceOfFund != 0)
            builder.append(" and wt.wmSchCodeId1=" + sourceOfFund);

        
        
        if (amount != null)
            builder.append(" and wt.fromAmount <= " + amount + " and wt.toAmount >= " + amount);

        Query query = this.createQuery(builder.toString());
        @SuppressWarnings("unchecked")
        List<WorkflowMas> list = query.getResultList();
        return list.isEmpty() == true ? null : list.get(0);
    }

    
    
    // NEW METHOD ADDEDD FOR getwmschcodeid2
    @Override
    public WorkflowMas getServiceWorkFlowForAllWardZone(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
            Long sourceOfFund,Long getwmschcodeid2) {

        StringBuilder builder = new StringBuilder();
        builder.append("SELECT wt FROM WorkflowMas wt"
                + " where wt.organisation.orgid = " + orgId
                + " and wt.department.dpDeptid = " + deptId
                + " and wt.service.smServiceId = " + serviceId
                + " and wt.wmSchCodeId2= " + getwmschcodeid2
                + " and wt.complaint is NULL"
                + " and wt.type = 'A'"
                + " and wt.status = 'Y'");

        if (sourceOfFund != null && sourceOfFund != 0)
            builder.append(" and wt.wmSchCodeId1=" + sourceOfFund);

        if (getwmschcodeid2 != null && getwmschcodeid2 != 0)
            builder.append(" and wt.wmSchCodeId2=" + getwmschcodeid2);

        
        if (amount != null)
            builder.append(" and wt.fromAmount <= " + amount + " and wt.toAmount >= " + amount);

        Query query = this.createQuery(builder.toString());
        @SuppressWarnings("unchecked")
        List<WorkflowMas> list = query.getResultList();
        return list.isEmpty() == true ? null : list.get(0);
    }
    
	@Override
	public WorkflowMas getWorkFlowTypeByOrgDeptServiceIdAndSectionIdForWardZone(Long orgId, Long deptId, Long serviceId,
			Long sectionAct, Long codIdOperLevel1, Long codIdOperLevel2, Long codIdOperLevel3, Long codIdOperLevel4,
			Long codIdOperLevel5) {

		StringBuilder builder = new StringBuilder();
		builder.append("SELECT wt FROM WorkflowMas wt" + " where wt.organisation.orgid = " + orgId
				+ " and wt.department.dpDeptid = " + deptId + " and wt.complaint = NULL"
				+ " and wt.service.smServiceId = " + serviceId + " and wt.sectionAct = " + sectionAct
				+ " and wt.type = 'N'" + " and wt.status = 'Y' ");

		if (codIdOperLevel1 != null && codIdOperLevel1 > 0d)
			builder.append(" and wt.codIdOperLevel1 = " + codIdOperLevel1);
		if (codIdOperLevel2 != null && codIdOperLevel2 > 0d)
			builder.append(" and wt.codIdOperLevel2 = " + codIdOperLevel2);
		if (codIdOperLevel3 != null && codIdOperLevel3 > 0d)
			builder.append(" and wt.codIdOperLevel3 = " + codIdOperLevel3);
		if (codIdOperLevel4 != null && codIdOperLevel4 > 0d)
			builder.append(" and wt.codIdOperLevel4 = " + codIdOperLevel4);
		if (codIdOperLevel5 != null && codIdOperLevel5 > 0d)
			builder.append(" and wt.codIdOperLevel5 = " + codIdOperLevel5);

		Query query = this.createQuery(builder.toString());
		@SuppressWarnings("unchecked")
		List<WorkflowMas> list = query.getResultList();
		return list.isEmpty() == true ? null : list.get(0);
	}

	
	   @Override
	    public List<Object[]> allDeshBoardWorkFlowFetch(TaskSearchRequest taskSearchRequest) {
	        StringBuilder builder = new StringBuilder();
	        builder.append("SELECT distinct a.APM_APPLICATION_ID AS APM_APPLICATION_ID,  a.ORGID AS ORGID,  \r\n" + 
	        		"	        			        			        					 c.DP_DEPTID AS DP_DEPTID,  \r\n" + 
	        		"	        			        			        					 (SELECT DP_DEPTDESC FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_DEPTDESC,  \r\n" + 
	        		"	        			        			        					 (SELECT DP_NAME_MAR FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_NAME_MAR,  \r\n" + 
	        		"	        			        			        					 c.SM_SERVICE_ID AS SM_SERVICE_ID,  \r\n" + 
	        		"	        			        			        					 (SELECT SM_SERVICE_NAME FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME,  \r\n" + 
	        		"	        			        			        					 (SELECT SM_SERVICE_NAME_MAR FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME_MAR,  \r\n" + 
	        		"	        			        			        					 c.EVENT_ID AS EVENT_ID,  \r\n" + 
	        		"	        			        			        					 (SELECT SMFNAME FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventName,  \r\n" + 
	        		"	        			        			        					 (SELECT SMFNAME_MAR FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventNameReg,  \r\n" + 
	        		"	        			        			        					 a.TASK_ID AS TASK_ID,  a.TASK_NAME AS TASK_NAME, c.SMFACTION AS SMFACTION,  \r\n" + 
	        		"	        			        			        					 e.DATE_OF_REQUEST AS DATE_OF_REQUEST, c.WORKFLOW_REQ_ID AS WORKFLOW_REQ_ID,  \r\n" + 
	        		"	        			        			        					 c.TASK_STATUS AS TASK_STATUS,  a.DECISION AS DECISION,  \r\n" + 
	        		"	        			        			        					 a.REFERENCE_ID AS REFERENCE_ID,  e.WORFLOW_TYPE_ID AS WORFLOW_TYPE_ID  \r\n" + 
	        		"	        			        			        					 FROM tb_workflow_request e,  tb_workflow_task c,  tb_workflow_action a ,employee f,tb_wt_csmr_info g \r\n" + 
	        		"	        			        			        					 WHERE a.WFTASK_ID = c.WFTASK_ID  \r\n" + 
	        		"	        			        		                                 and f.EMPID=a.EMPID and g.APM_APPLICATION_ID=e.APM_APPLICATION_ID  \r\n" + 
	        		"	        			        			        					and f.LOCID=g.LOC_ID AND e.WORKFLOW_REQ_ID = c.WORKFLOW_REQ_ID and c.task_Status =:status and  f.LOCID in (select LOC_ID from TB_LOCATION_MAS a where\r\n" + 
	        		"(a.LOC_UNDER_LOCATION in (select b.LOC_ID from TB_LOCATION_MAS b where (b.LOC_UNDER_LOCATION=:locId or b.LOC_ID=:locId)) or a.LOC_ID in (select c.LOC_ID from TB_LOCATION_MAS c where (c.LOC_UNDER_LOCATION=:locId or c.LOC_ID=:locId))) and upper(a.loc_name_reg) not like '%Zone%' )  AND a.orgId =:orgId ;");

	        
	        final Query query = createNativeQuery(builder.toString());
	     /*   query.setParameter("empId", taskSearchRequest.getEmpId());*/
	        query.setParameter("status", taskSearchRequest.getStatus());
	        query.setParameter("orgId", taskSearchRequest.getOrgId());
	        query.setParameter("locId", taskSearchRequest.getLocId());
	        //#161047
	       // query.setParameter("referenceMode", taskSearchRequest.getReferenceMode());
	        
	        //LOGGER.error("ReferenceMode : " + taskSearchRequest.getReferenceMode());
	        
	        @SuppressWarnings("unchecked")
	        List<Object[]> objList = query.getResultList();
	        return objList;
	    }
		
	    @Override
	    public List<Object[]> allDeshBoardWorkFlowRtsservicesFetch(TaskSearchRequest taskSearchRequest) {
	        StringBuilder builder = new StringBuilder();
	        builder.append("SELECT distinct a.APM_APPLICATION_ID AS APM_APPLICATION_ID,  a.ORGID AS ORGID,  \r\n" + 
	        		"	        			        			        			        					 c.DP_DEPTID AS DP_DEPTID,  \r\n" + 
	        		"	        			        			        			        					 (SELECT DP_DEPTDESC FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_DEPTDESC,  \r\n" + 
	        		"	        			        			        			        					 (SELECT DP_NAME_MAR FROM tb_department WHERE DP_DEPTID = c.DP_DEPTID) AS DP_NAME_MAR,  \r\n" + 
	        		"	        			        			        			        					 c.SM_SERVICE_ID AS SM_SERVICE_ID,  \r\n" + 
	        		"	        			        			        			        					 (SELECT SM_SERVICE_NAME FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME,  \r\n" + 
	        		"	        			        			        			        					 (SELECT SM_SERVICE_NAME_MAR FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME_MAR,  \r\n" + 
	        		"	        			        			        			        					 c.EVENT_ID AS EVENT_ID,  \r\n" + 
	        		"	        			        			        			        					 (SELECT SMFNAME FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventName,  \r\n" + 
	        		"	        			        			        			        					 (SELECT SMFNAME_MAR FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventNameReg,  \r\n" + 
	        		"	        			        			        			        					 a.TASK_ID AS TASK_ID,  a.TASK_NAME AS TASK_NAME, c.SMFACTION AS SMFACTION,  \r\n" + 
	        		"	        			        			        			        					 e.DATE_OF_REQUEST AS DATE_OF_REQUEST, c.WORKFLOW_REQ_ID AS WORKFLOW_REQ_ID,  \r\n" + 
	        		"	        			        			        			        					 c.TASK_STATUS AS TASK_STATUS,  a.DECISION AS DECISION,  \r\n" + 
	        		"	        			        			        			        					 a.REFERENCE_ID AS REFERENCE_ID,  e.WORFLOW_TYPE_ID AS WORFLOW_TYPE_ID  \r\n" + 
	        		"	        			        			        			        					 FROM tb_workflow_request e,  tb_workflow_task c,  tb_workflow_action a ,employee f,(\r\n" + 
	        		"select coalesce(LOC_ID,(select LOC_ID from tb_wt_csmr_info  where cs_ccn=b.cs_ccn)) loc_id , APPLICATION_ID from tb_wt_rts_application b) g \r\n" + 
	        		"	        			        			        			        					 WHERE a.WFTASK_ID = c.WFTASK_ID  \r\n" + 
	        		"	        			        			        		                                 and f.EMPID=a.EMPID and g.APPLICATION_ID=e.APM_APPLICATION_ID  \r\n" + 
	        		"	        			        			        			        					and f.LOCID=g.LOC_ID AND e.WORKFLOW_REQ_ID = c.WORKFLOW_REQ_ID and c.task_Status =:status and  f.LOCID in (select LOC_ID from TB_LOCATION_MAS a where\r\n" + 
	        		"	        		(a.LOC_UNDER_LOCATION in (select b.LOC_ID from TB_LOCATION_MAS b where (b.LOC_UNDER_LOCATION=:locId or b.LOC_ID=:locId)) or a.LOC_ID in (select c.LOC_ID from TB_LOCATION_MAS c where (c.LOC_UNDER_LOCATION=:locId or c.LOC_ID=:locId))) and upper(a.loc_name_reg) not like '%Zone%' )  AND a.orgId =:orgId ;");

	        
	        final Query query = createNativeQuery(builder.toString());
	     /*   query.setParameter("empId", taskSearchRequest.getEmpId());*/
	        query.setParameter("status", taskSearchRequest.getStatus());
	        query.setParameter("orgId", taskSearchRequest.getOrgId());
	        query.setParameter("locId", taskSearchRequest.getLocId());
	        //#161047
	       // query.setParameter("referenceMode", taskSearchRequest.getReferenceMode());
	        
	        //LOGGER.error("ReferenceMode : " + taskSearchRequest.getReferenceMode());
	        
	        @SuppressWarnings("unchecked")
	        List<Object[]> objList = query.getResultList();
	        return objList;
	    }
	    
		@Override
	    public List<Object[]> getTasksCountForAllEmployee(TaskSearchRequest taskSearchRequest) {
	        StringBuilder builder = new StringBuilder();
	        builder.append("select SM_SERVICE_NAME,serviceEventName , count(1) from (SELECT (SELECT SM_SERVICE_NAME FROM tb_services_mst WHERE SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME ,(SELECT SMFNAME FROM tb_sysmodfunction WHERE SMFID = c.EVENT_ID) AS serviceEventName,e.APM_APPLICATION_ID FROM tb_workflow_request e,tb_workflow_task c,tb_workflow_action a ,employee f,tb_wt_csmr_info g WHERE a.WFTASK_ID = c.WFTASK_ID	AND e.WORKFLOW_REQ_ID = c.WORKFLOW_REQ_ID and f.EMPID=a.EMPID and g.APM_APPLICATION_ID=e.APM_APPLICATION_ID and f.LOCID=g.LOC_ID AND c.task_Status =:status AND c.SM_SERVICE_ID in (2,7) AND a.orgId =:orgId AND f.LOCID in (select LOC_ID from TB_LOCATION_MAS a where\r\n" + 
	        		"(a.LOC_UNDER_LOCATION in (select b.LOC_ID from TB_LOCATION_MAS b where (b.LOC_UNDER_LOCATION=:locId or b.LOC_ID=:locId)) or a.LOC_ID in (select c.LOC_ID from TB_LOCATION_MAS c where (c.LOC_UNDER_LOCATION=:locId or c.LOC_ID=:locId))) and upper(a.loc_name_reg) not like '%Zone%' ) GROUP BY c.SM_SERVICE_ID, c.EVENT_ID,e.APM_APPLICATION_ID ) a GROUP BY SM_SERVICE_NAME,serviceEventName;");

	        final Query query = createNativeQuery(builder.toString());
	        query.setParameter("locId", taskSearchRequest.getLocId());
	        query.setParameter("status", taskSearchRequest.getStatus());
	        query.setParameter("orgId", taskSearchRequest.getOrgId());
	        //#161047
	       // query.setParameter("referenceMode", taskSearchRequest.getReferenceMode());
	        
	        //LOGGER.error("ReferenceMode : " + taskSearchRequest.getReferenceMode());
	        
	        @SuppressWarnings("unchecked")
	        List<Object[]> objList = query.getResultList();
	        return objList;
	    }
	    
	    @Override
	    public List<Object[]> getTasksCountForRTSservicesAllEmployee(TaskSearchRequest taskSearchRequest) {
	        StringBuilder builder = new StringBuilder();
	        builder.append("SELECT \r\n" + 
	        		"    SM_SERVICE_NAME, serviceEventName, COUNT(1)\r\n" + 
	        		"FROM\r\n" + 
	        		"    (SELECT \r\n" + 
	        		"        (SELECT \r\n" + 
	        		"                    SM_SERVICE_NAME\r\n" + 
	        		"                FROM\r\n" + 
	        		"                    tb_services_mst\r\n" + 
	        		"                WHERE\r\n" + 
	        		"                    SM_SERVICE_ID = c.SM_SERVICE_ID) AS SM_SERVICE_NAME,\r\n" + 
	        		"            (SELECT \r\n" + 
	        		"                    SMFNAME\r\n" + 
	        		"                FROM\r\n" + 
	        		"                    tb_sysmodfunction\r\n" + 
	        		"                WHERE\r\n" + 
	        		"                    SMFID = c.EVENT_ID) AS serviceEventName,\r\n" + 
	        		"            e.APM_APPLICATION_ID\r\n" + 
	        		"    FROM\r\n" + 
	        		"        tb_workflow_request e, tb_workflow_task c, tb_workflow_action a, employee f,  (SELECT \r\n" + 
	        		"        COALESCE(LOC_ID, (SELECT \r\n" + 
	        		"                    LOC_ID\r\n" + 
	        		"                FROM\r\n" + 
	        		"                    tb_wt_csmr_info\r\n" + 
	        		"                WHERE\r\n" + 
	        		"                    cs_ccn = b.cs_ccn)) loc_id,\r\n" + 
	        		"            APPLICATION_ID\r\n" + 
	        		"    FROM\r\n" + 
	        		"        tb_wt_rts_application b) g\r\n" + 
	        		"    WHERE\r\n" + 
	        		"        a.WFTASK_ID = c.WFTASK_ID\r\n" + 
	        		"            AND e.WORKFLOW_REQ_ID = c.WORKFLOW_REQ_ID\r\n" + 
	        		"            AND f.EMPID = a.EMPID\r\n" + 
	        		"            AND f.LOCID = g.LOC_ID\r\n" + 
	        		"            AND g.APPLICATION_ID = e.APM_APPLICATION_ID\r\n" + 
	        		"            AND c.task_Status =:status\r\n" + 
	        		"            AND c.SM_SERVICE_ID IN (47 , 48, 49, 50, 51, 52, 53, 54, 56)\r\n" + 
	        		"            AND a.orgId =:orgId\r\n" + 
	        		"            AND f.LOCID IN (SELECT \r\n" + 
	        		"                LOC_ID\r\n" + 
	        		"            FROM\r\n" + 
	        		"                TB_LOCATION_MAS a\r\n" + 
	        		"            WHERE\r\n" + 
	        		"                (a.LOC_UNDER_LOCATION IN (SELECT \r\n" + 
	        		"                        b.LOC_ID\r\n" + 
	        		"                    FROM\r\n" + 
	        		"                        TB_LOCATION_MAS b\r\n" + 
	        		"                    WHERE\r\n" + 
	        		"                        (b.LOC_UNDER_LOCATION =:locId OR b.LOC_ID =:locId))\r\n" + 
	        		"                    OR a.LOC_ID IN (SELECT \r\n" + 
	        		"                        c.LOC_ID\r\n" + 
	        		"                    FROM\r\n" + 
	        		"                        TB_LOCATION_MAS c\r\n" + 
	        		"                    WHERE\r\n" + 
	        		"                        (c.LOC_UNDER_LOCATION =:locId OR c.LOC_ID =:locId)))\r\n" + 
	        		"                    AND UPPER(a.loc_name_reg) NOT LIKE '%Zone%')\r\n" + 
	        		"    GROUP BY c.SM_SERVICE_ID , c.EVENT_ID , e.APM_APPLICATION_ID) a\r\n" + 
	        		"GROUP BY SM_SERVICE_NAME , serviceEventName;");

	        final Query query = createNativeQuery(builder.toString());
	        query.setParameter("locId", taskSearchRequest.getLocId());
	        query.setParameter("status", taskSearchRequest.getStatus());
	        query.setParameter("orgId", taskSearchRequest.getOrgId());
	        //#161047
	       // query.setParameter("referenceMode", taskSearchRequest.getReferenceMode());
	        
	        //LOGGER.error("ReferenceMode : " + taskSearchRequest.getReferenceMode());
	        
	        @SuppressWarnings("unchecked")
	        List<Object[]> objList = query.getResultList();
	        return objList;
	    }
	    
	    @SuppressWarnings("unchecked")
		@Override
		public List<AapleSarkarSummaryEntity> getAapleSarkarSummary() {
			List<AapleSarkarSummaryEntity> aapleSarkarSummaryEntity = null;
			
			StringBuilder queryBuilder = new StringBuilder();
			
			//All Month
			//queryBuilder.append("select @row_number\\:=@row_number+1 AS num, s.* from (SELECT 'BMCC' as Department,SUBSTR(AAPLE_SARKAR_ID,64,4) Service,'6' as Division,'518' as District,'0' as Taluka, IFNULL(COUNT(CASE WHEN WR.LAST_DECISION='APPROVED' AND WR.STATUS='CLOSED' THEN  WR.APM_APPLICATION_ID END),0) Approved,'0' as Rejected,IFNULL(COUNT(CASE WHEN WR.STATUS='CLOSED' AND  (SELECT SUM(WFD_SLA) FROM TB_WORKFLOW_DET WHERE WF_ID=WR.WORFLOW_TYPE_ID)>=datediff(LAST_DATE_OF_ACTION,DATE_OF_REQUEST) THEN WR.APM_APPLICATION_ID END),0) OnTimeDelivery,'0' as PendingatUser, IFNULL(COUNT(CASE WHEN  WR.STATUS='PENDING' THEN WR.APM_APPLICATION_ID END),0) PendingatDepartment, IFNULL(COUNT(CASE WHEN WR.STATUS='CLOSED' AND (SELECT SUM(WFD_SLA) FROM TB_WORKFLOW_DET WHERE WF_ID=WR.WORFLOW_TYPE_ID)<datediff(LAST_DATE_OF_ACTION,DATE_OF_REQUEST) THEN WR.APM_APPLICATION_ID END),0) NotOnTimeDelivery,'PG' as PaymentMode,'D' as ApplicationSource FROM tb_cfc_application_mst CFC INNER JOIN tb_workflow_request WR ON WR.APM_APPLICATION_ID=CFC.APM_APPLICATION_ID WHERE AAPLE_SARKAR_ID IS NOT NULL GROUP BY Service) s,(SELECT @row_number\\:=0) AS rn");
			
			//Current Month
			queryBuilder.append("select @row_number\\:=@row_number+1 AS num, s.* from (SELECT 'BMCC' as Department,SUBSTR(AAPLE_SARKAR_ID,64,4) Service,'6' as Division,'518' as District,'0' as Taluka, IFNULL(COUNT(CASE WHEN WR.LAST_DECISION='APPROVED' AND WR.STATUS='CLOSED' THEN WR.APM_APPLICATION_ID END),0) Approved,'0' as Rejected,IFNULL(COUNT(CASE WHEN WR.STATUS='CLOSED' AND (SELECT SUM(WFD_SLA) FROM TB_WORKFLOW_DET WHERE WF_ID=WR.WORFLOW_TYPE_ID)>=datediff(LAST_DATE_OF_ACTION,DATE_OF_REQUEST) THEN WR.APM_APPLICATION_ID END),0) OnTimeDelivery,'0' as PendingatUser, IFNULL(COUNT(CASE WHEN WR.STATUS='PENDING' THEN WR.APM_APPLICATION_ID END),0) PendingatDepartment, IFNULL(COUNT(CASE WHEN WR.STATUS='CLOSED' AND (SELECT SUM(WFD_SLA) FROM TB_WORKFLOW_DET WHERE WF_ID=WR.WORFLOW_TYPE_ID)<datediff(LAST_DATE_OF_ACTION,DATE_OF_REQUEST) THEN WR.APM_APPLICATION_ID END),0) NotOnTimeDelivery,'PG' as PaymentMode,'D' as ApplicationSource FROM tb_cfc_application_mst CFC INNER JOIN tb_workflow_request WR ON WR.APM_APPLICATION_ID=CFC.APM_APPLICATION_ID WHERE AAPLE_SARKAR_ID IS NOT NULL AND date(WR.DATE_OF_REQUEST) BETWEEN str_to_date( CONCAT(YEAR(CURDATE()),'-',(CASE WHEN MONTH(CURDATE()) BETWEEN 1 AND 9 THEN CONCAT('0', MONTH(CURDATE())) ELSE MONTH(CURDATE()) END),'-01'),'%Y-%m-%d') and LAST_DAY(CURDATE()) GROUP BY Service) s,(SELECT @row_number\\:=0) AS rn");
					
			aapleSarkarSummaryEntity = (List<AapleSarkarSummaryEntity>) entityManager
					.createNativeQuery(queryBuilder.toString(), AapleSarkarSummaryEntity.class).getResultList();
			
			return aapleSarkarSummaryEntity;
		}
}
