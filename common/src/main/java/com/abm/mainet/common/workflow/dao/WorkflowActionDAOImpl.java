package com.abm.mainet.common.workflow.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import javax.annotation.Resource;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.integration.dms.dao.ICFCAttachmentDAO;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.workflow.domain.WorkflowAction;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionWithDocs;

@Primary @Repository
public class WorkflowActionDAOImpl extends AbstractDAO<WorkflowAction> implements IWorkflowActionDAO {

    @Resource
    private ICFCAttachmentDAO cfcAttachmentDAO;

    @Override
    public List<WorkflowTaskActionWithDocs> findByApplicationIdWithDetails(String applicationId, Long workflowReqId, short lang) {

        String PROTAL_USER = ApplicationSession.getInstance().getMessage(MainetConstants.WorkFlow.Designation.CITIZEN);
        String SYSTEM_USER = ApplicationSession.getInstance().getMessage(MainetConstants.WorkFlow.Designation.SYSTEM);
        String ESCALATED_REMARK = ApplicationSession.getInstance().getMessage(MainetConstants.WorkFlow.Remarks.ESCALATED);

        final List<WorkflowTaskActionWithDocs> actions = new ArrayList<>();
        final List<WorkflowTaskActionWithDocs> actionsWithDoc = new ArrayList<>();

        if (applicationId == null || applicationId.isEmpty())
            return actionsWithDoc;

        StringBuilder builder = new StringBuilder();
        builder.append("SELECT " +
                "    A.WORKFLOW_ACT_ID," +
                "    A.APM_APPLICATION_ID," +
                "    A.DECISION," +
                "    A.COMMENTS," +
                "    A.ORGID," +
                "    A.EMPID," +
                "    A.EMPL_TYPE," +
                "    A.TASK_ID," +
                "    A.TASK_NAME," +
                "    A.DATE_OF_ACTION," +
                "    A.CREATED_DATE," +
                "    A.CREATED_BY," +
                "    A.UPDATED_DATE," +
                "    A.UPDATED_BY," +
                "    (CASE" +
                "        WHEN A.EMPL_TYPE IS NOT NULL AND A.EMPL_TYPE != '-1' THEN " +
                "         (select APM_FNAME from tb_cfc_application_mst where APM_APPLICATION_ID=A.APM_APPLICATION_ID)" +
                "        WHEN A.EMPL_TYPE = '-1' THEN '" + SYSTEM_USER + "' " +
                "        ELSE B.EMPNAME" +
                "    END) EMPNAME," +
                "    (CASE" +
                "        WHEN A.EMPL_TYPE IS NOT NULL AND A.EMPL_TYPE != '-1' THEN " +
                "        (select APM_MNAME from tb_cfc_application_mst where APM_APPLICATION_ID=A.APM_APPLICATION_ID)" +
                "        ELSE B.EMPMNAME" +
                "    END) EMPMNAME," +
                "    (CASE" +
                "        WHEN A.EMPL_TYPE IS NOT NULL AND A.EMPL_TYPE != '-1' THEN " +
                "        (select APM_LNAME from tb_cfc_application_mst where APM_APPLICATION_ID=A.APM_APPLICATION_ID)" +
                "        ELSE B.EMPLNAME" +
                "    END) EMPLNAME," +
                "    (CASE" +
                "        WHEN A.EMPL_TYPE IS NOT NULL AND A.EMPL_TYPE != '-1' THEN " +
                "        (select APA_EMAIL from tb_cfc_application_address where APM_APPLICATION_ID=A.APM_APPLICATION_ID)" +
                "        ELSE B.EMPEMAIL" +
                "    END) EMPEMAIL," +
                "    (CASE" +
                "        WHEN A.EMPL_TYPE IS NOT NULL AND A.EMPL_TYPE != '-1' THEN '" + PROTAL_USER + "'" +
                "        WHEN A.EMPL_TYPE = '-1' THEN '" + SYSTEM_USER + "' " +
                "        ELSE " +
                "        (select dsgname from designation where dsgid=b.dsgid)" +
                "    END) GR_DESC_ENG," +
                "    (CASE" +
                "        WHEN A.EMPL_TYPE IS NOT NULL AND A.EMPL_TYPE != '-1' THEN '" + PROTAL_USER + "'" +
                "        WHEN A.EMPL_TYPE = '-1' THEN '" + SYSTEM_USER + "' " +
                "        ELSE" +
                "        (select dsgname_reg from designation where dsgid=b.dsgid)" +
                "    END) GR_DESC_REG," +
                "    A.REFERENCE_ID" +
                "    FROM" +
                "    TB_WORKFLOW_ACTION A" +
                "        LEFT JOIN" +
                "    EMPLOYEE B ON A.EMPID = B.EMPID" +
                "    WHERE" +
                "    (A.APM_APPLICATION_ID = '" + applicationId + "'" +
                "    OR " +
                "    A.REFERENCE_ID = '" + applicationId + "')");

        if (workflowReqId != null && workflowReqId > 0)
            builder.append(" and A.WORKFLOW_REQ_ID = " + workflowReqId);

        Query query = this.createNativeQuery(builder.toString());
        @SuppressWarnings("unchecked")
        List<Object[]> objList = query.getResultList();

        for (final Object[] obj : objList) {
            final WorkflowTaskActionWithDocs action = new WorkflowTaskActionWithDocs();
            action.setId(Long.parseLong(obj[0].toString()));
            action.setApplicationId((obj[1] != null) ? Long.parseLong(obj[1].toString()) : null);

            action.setDecision(obj[2].toString());
            action.setComments((obj[3] != null) ? obj[3].toString() : null);
            if (action.getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.ESCALATED))
                action.setComments(ESCALATED_REMARK);
            action.setOrgId(Long.parseLong(obj[4].toString()));
            action.setEmpId(Long.parseLong(obj[5].toString()));
            action.setEmpType((obj[6] != null) ? Long.parseLong(obj[6].toString()) : null);
            action.setTaskId(Long.parseLong(obj[7].toString()));
            action.setTaskName((obj[8] != null) ? obj[8].toString() : null);
            action.setDateOfAction((Date) obj[9]);
            action.setCreatedDate((Date) obj[10]);
            action.setCreatedBy(Long.parseLong(obj[11].toString()));
            action.setModifiedDate((obj[12] != null) ? ((Date) obj[12]) : null);
            action.setModifiedBy((obj[13] != null) ? Long.parseLong(obj[13].toString()) : null);
            final String fn = (obj[14] != null) ? obj[14].toString() : MainetConstants.BLANK;
            final String mn = (obj[15] != null) ? obj[15].toString() : MainetConstants.BLANK;
            final String ln = (obj[16] != null) ? obj[16].toString() : MainetConstants.BLANK;
            final String empName = (fn + MainetConstants.WHITE_SPACE + mn + MainetConstants.WHITE_SPACE + ln).trim();
            action.setEmpName((empName.isEmpty()) ? null : empName);
            action.setEmpEmail((obj[17] != null) ? obj[17].toString() : null);

            if (lang == MainetConstants.ENGLISH) {
                action.setEmpGroupDescEng((obj[18] != null) ? obj[18].toString() : null);
            } else {
                action.setEmpGroupDescEng((obj[19] != null) ? obj[19].toString() : null);
            }

            action.setReferenceId((obj[20] != null) ? obj[20].toString() : null);
            actions.add(action);
        }
        actions.forEach(action -> {
            List<CFCAttachment> docs = cfcAttachmentDAO.fetchAttachmentByWorkflowActionId(action.getId(), action.getOrgId());
            docs.forEach(doc -> {
                action.addAttachementUrls(doc.getAttPath() + MainetConstants.FILE_PATH_SEPARATOR + doc.getAttFname());
                action.addAttachement(setAttachment(doc));

            });
            actionsWithDoc.add(action);
        });
        return actionsWithDoc;
    }

    private LookUp setAttachment(CFCAttachment temp) {

        LookUp lookUp = new LookUp(temp.getAttId(), temp.getAttPath());
        lookUp.setDescLangFirst(temp.getClmDescEngl());
        lookUp.setDescLangSecond(temp.getClmDesc());
        lookUp.setDefaultVal(temp.getAttPath());
        lookUp.setLookUpCode(temp.getAttFname());
        return lookUp;
    }

    @Override
    public List<WorkflowTaskActionWithDocs> findPendingActionByUuid(String uuid, short lang) {
        final List<WorkflowTaskActionWithDocs> pendingActions = new LinkedList<>();
        StringBuilder builder = new StringBuilder();
        builder.append("SELECT "
                + "a.applicationId, "
                + "a.referenceId, "
                + "a.currentEscalationLevel, "
                + "a.dateOfAssignment, "
                + "c.empId, "
                + "c.empname, "
                + "c.empmname, "
                + "c.emplname, "
                + "c.empemail, "
                + "c.empmobno, "
                + "c.designation.dsgname, "
                + "c.designation.dsgnameReg "
                + "from WorkflowTask a , WorkflowRequest b , Employee c"
                + " where (a.applicationId = b.applicationId or a.referenceId = b.referenceId)"
                + " and a.taskStatus = '" + MainetConstants.WorkFlow.Status.PENDING + "'"
                + " and a.actorId = c.empId");
        if (uuid.matches(MainetConstants.NUMERIC_PATTERN))
            builder.append(" and (a.applicationId = " + uuid + " or a.referenceId = '" + uuid + "')");
        else
            builder.append(" and a.referenceId = '" + uuid + "'");
        builder.append(" order by a.currentEscalationLevel");

        Query query = this.createQuery(builder.toString());

        @SuppressWarnings("unchecked")
        List<Object[]> objList = query.getResultList();
        objList.forEach(obj -> {
            WorkflowTaskActionWithDocs workflowTaskActionWithDocs = new WorkflowTaskActionWithDocs();
            workflowTaskActionWithDocs.setApplicationId((obj[0] != null) ? Long.parseLong(obj[0].toString()) : null);
            workflowTaskActionWithDocs.setReferenceId((obj[1] != null) ? obj[1].toString() : null);
            workflowTaskActionWithDocs.setCurrentEscalationLevel((obj[2] != null) ? Long.parseLong(obj[2].toString()) : null);
            workflowTaskActionWithDocs.setDateOfAction((Date) obj[3]);
            workflowTaskActionWithDocs.setEmpId((obj[4] != null) ? Long.parseLong(obj[4].toString()) : null);
            final String fn = (obj[5] != null) ? obj[5].toString() : MainetConstants.BLANK;
            final String mn = (obj[6] != null) ? obj[6].toString() : MainetConstants.BLANK;
            final String ln = (obj[7] != null) ? obj[7].toString() : MainetConstants.BLANK;
            final String empName = (fn + MainetConstants.WHITE_SPACE + mn + MainetConstants.WHITE_SPACE + ln).trim();
            workflowTaskActionWithDocs.setEmpName((empName.isEmpty()) ? null : empName);
            workflowTaskActionWithDocs.setEmpName(empName);
            workflowTaskActionWithDocs.setEmpEmail((obj[8] != null) ? obj[8].toString() : null);
            workflowTaskActionWithDocs.setEmpMobile((obj[9] != null) ? obj[9].toString() : null);

            if (lang == MainetConstants.ENGLISH) {
                workflowTaskActionWithDocs.setEmpGroupDescEng((obj[10] != null) ? obj[10].toString() : null);
            } else {
                workflowTaskActionWithDocs.setEmpGroupDescEng((obj[11] != null) ? obj[11].toString() : null);
            }
            pendingActions.add(workflowTaskActionWithDocs);

        });
        return pendingActions;
    }

}
