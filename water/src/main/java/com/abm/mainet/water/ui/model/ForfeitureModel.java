package com.abm.mainet.water.ui.model;

import java.util.Date;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.ForfeitureAdjustmentDto;
import com.abm.mainet.water.service.IForfeitureAdjustmentService;

@Primary @Component
@Scope("session")
public class ForfeitureModel extends AbstractFormModel {

    private static final long serialVersionUID = 3009647214328255487L;

    protected final Logger logger = Logger.getLogger(ForfeitureModel.class);

    @Autowired
    private IForfeitureAdjustmentService forfeitureAdjustmentService;

    private ForfeitureAdjustmentDto forfeitureDto = new ForfeitureAdjustmentDto();

    @Override
    public boolean saveForm() {
        boolean status = false;
        try {
            UserSession session = UserSession.getCurrent();
            if(session.getEmployee().getDesignation().getDsgshortname().equals(MainetConstants.Designation_Code.AEWW)) {        
            forfeitureDto.setOrgId(session.getOrganisation().getOrgid());
            forfeitureDto.setCreatedBy(session.getEmployee().getEmpId());
            forfeitureDto.setCreatedDate(new Date());
            forfeitureDto.setIsDeleted(MainetConstants.FlagN);
            forfeitureDto.setIsApproved(MainetConstants.Water.APPROVAL_STATUS_PENDING);
            forfeitureDto.setUpdatedDate(new Date());
            forfeitureDto.setInititorRole(session.getEmployee().getGmid());//Setting initiator Role Id
            forfeitureDto.setLocId(session.getLoggedLocId());
            forfeitureAdjustmentService.saveForfeitureAdjustment(forfeitureDto);
            setSuccessMessage(ApplicationSession.getInstance().getMessage("forefeiture.validation.saved.success"));
            status = true;
            }else {
                addValidationError(getAppSession().getMessage(MainetConstants.ForfeitureAdjustment.AEWW_INTITATED_FORFEITURE_ONLY)); 
            }
        } catch (Exception e) {
            logger.error("Exception occured while Saving Forfeiture Adjusment Form :" , e);
            addValidationError(getAppSession().getMessage(MainetConstants.ForfeitureAdjustment.EXCEPTION_OCCURED));
            status = false;
        }
        return status;
    }

    public boolean callWorkflow(String desgName) {
        UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        Employee emp = session.getEmployee();
        workFlowActionDto.setOrgId(orgId);
        workFlowActionDto.setEmpId(emp.getEmpId());
        if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK)) { // Send Back To Initiator
            workFlowActionDto.setSendBackToGroup(0);
            workFlowActionDto.setSendBackToLevel(0);
        }
        return forfeitureAdjustmentService.saveDecision(desgName, orgId, emp, workFlowActionDto, getForfeitureDto());
    }

    public ForfeitureAdjustmentDto getForfeitureDto() {
        return forfeitureDto;
    }

    public void setForfeitureDto(ForfeitureAdjustmentDto forfeitureDto) {
        this.forfeitureDto = forfeitureDto;
    }

}
