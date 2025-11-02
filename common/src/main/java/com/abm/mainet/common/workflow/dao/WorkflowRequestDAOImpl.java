package com.abm.mainet.common.workflow.dao;

import java.util.List;
import java.util.Set;

import javax.persistence.Query;

import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.dao.AbstractDAO;

@Primary @Repository
public class WorkflowRequestDAOImpl extends AbstractDAO<Long> implements WorkflowRequestDAO {

    @Override
    public List<Object[]> getWorkflowRequestDetails(Set<Long> applicationIds, Set<String> referenceIds, Long empType) {

        StringBuilder builder = new StringBuilder();

        builder.append("select"
                + " wr.applicationId,"
                + " wr.referenceId,"
                + " wr.dateOfRequest,"
                + " wr.status,"
                + " wr.lastDecision,"
                + " wm.department.dpDeptid,"
                + " wm.department.dpDeptdesc,"
                + " wm.department.dpNameMar,"
                + " wm.service.smServiceId,"
                + " wm.service.smServiceName,"
                + " wm.service.smServiceNameMar,"
                + " wm.service.smShortdesc"
                + " from WorkflowRequest wr, WorkflowMas wm"
                + " where"
                + " wr.workflowTypeId = wm.wfId and wr.processSessionId > -1 and wr.status != 'EXPIRED'");
        StringBuilder appRef = new StringBuilder();
        if (applicationIds != null && !applicationIds.isEmpty()) {
            appRef.append(" wr.applicationId in (:applicationIds)");
        }
        if (referenceIds != null && !referenceIds.isEmpty()) {
            if (appRef.length() > 0) {
                appRef.insert(0, " and (").append(" or wr.referenceId in (:referenceIds))");
            } else {
                appRef.append(" and wr.referenceId in (:referenceIds)");
            }
        } else {
            if (appRef.length() > 0)
                appRef.insert(0, " and ");
        }
        if (appRef.length() > 0) {
            builder.append(appRef.toString());
        }
        if (empType != null)
            builder.append(" and wr.empType = :empType");

        Query query = this.createQuery(builder.toString());

        if (applicationIds != null && !applicationIds.isEmpty())
            query.setParameter("applicationIds", applicationIds);
        if (referenceIds != null && !referenceIds.isEmpty())
            query.setParameter("referenceIds", referenceIds);
        if (empType != null)
            query.setParameter("empType", empType);

        @SuppressWarnings("unchecked")
        List<Object[]> objList = query.getResultList();

        return objList;

    }

}
