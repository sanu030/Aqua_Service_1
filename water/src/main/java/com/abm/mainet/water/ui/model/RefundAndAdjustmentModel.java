package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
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
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.service.IRefundAndAdjustmentService;

@Primary @Component
@Scope("session")
public class RefundAndAdjustmentModel extends AbstractFormModel implements Serializable {

    private static final long serialVersionUID = 1431375511839070510L;

    private static final Logger LOGGER = Logger.getLogger(RefundAndAdjustmentModel.class);

    @Autowired
    private IRefundAndAdjustmentService refundAndAdjustmentService;

    private RefundAndAdjustmentDTO refundAndAdjustmentDTO = new RefundAndAdjustmentDTO();

    @Override
    public boolean saveForm() {
        boolean status = false;
        try {
            final boolean result = validateFormData(refundAndAdjustmentDTO);
            if (result || hasValidationErrors()) {
                return status;
            }
            UserSession session = UserSession.getCurrent();
            Employee emp = session.getEmployee();
            if (emp.getDesignation().getDsgshortname().equals(getAppSession().getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_INITIATOR_AUTHORITY))) {
                refundAndAdjustmentDTO.setOrgId(session.getOrganisation().getOrgid());
                refundAndAdjustmentDTO.setCreatedBy(emp.getEmpId());
                refundAndAdjustmentDTO.setIsDeleted(MainetConstants.FlagN);
                refundAndAdjustmentDTO.setIsRefund(MainetConstants.FlagN);
                refundAndAdjustmentDTO.setIsAdjustment(MainetConstants.FlagN);
                refundAndAdjustmentDTO.setIsApproved(MainetConstants.Water.APPROVAL_STATUS_PENDING);
                refundAndAdjustmentDTO.setCreatedDate(new Date());
                refundAndAdjustmentDTO.setCreatedAt(emp.getTbLocationMas().getLocId());
                refundAndAdjustmentDTO.setUpdatedAt(emp.getTbLocationMas().getLocId());
                refundAndAdjustmentDTO.setUpdatedBy(emp.getEmpId());
                refundAndAdjustmentDTO.setUpdatedDate(refundAndAdjustmentDTO.getCreatedDate());
                refundAndAdjustmentDTO.setAbmRdDocNo(refundAndAdjustmentDTO.getRegPageNo());
                refundAndAdjustmentDTO.setLocId(UserSession.getCurrent().getLoggedLocId());
                refundAndAdjustmentService.saveRefundAdjustmentDetails(refundAndAdjustmentDTO);
                setSuccessMessage(ApplicationSession.getInstance().getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_SUCCESS));
                status = true;
            } else {
                addValidationError(getAppSession().getMessage(MainetConstants.Water.AEWW_INTITATED_REFUND_AND_ADJUSTMENT_ONLY));
            }
        } catch (Exception e) {
            LOGGER.error("Exception occured while Saving Refund And Adjustment Form :", e);
            addValidationError(getAppSession().getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_EXCEPTION));
            status = false;
        }
        return status;

    }

    private boolean validateFormData(final RefundAndAdjustmentDTO refundAndAdjustmentDTO) {
        boolean status = false;

        if (refundAndAdjustmentDTO.getSubTotal() == null || (refundAndAdjustmentDTO.getSubTotal().compareTo(BigDecimal.ZERO) == 0)) {
            addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.subTotalCanNotZero"));
            status = true;
        }
        if (StringUtils.isEmpty(refundAndAdjustmentDTO.getFirstRemark())) {
            addValidationError(getAppSession().getMessage("forefeiture.validation.first.remark"));
            status = true;
        }
        if (StringUtils.isEmpty(refundAndAdjustmentDTO.getReasonOfRefund())) {
            addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.reasonOfRefund"));
            status = true;
        }
        if (StringUtils.isEmpty(refundAndAdjustmentDTO.getRegPageNo())) {
            addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.pageRegisterNumber"));
            status = true;
        }
        /* Bank Details Validation Check When Refund Is Not 0 */
        if ((refundAndAdjustmentDTO.getRefundAmnt().compareTo(BigDecimal.ZERO) != 0) && refundAndAdjustmentDTO.getRefundAmnt() != null 
        		&& refundAndAdjustmentDTO.getMoveToMcgmFlag() ==null && !MainetConstants.FlagA.equals(refundAndAdjustmentDTO.getAdjustmentOnly())) {

            if (StringUtils.isEmpty(refundAndAdjustmentDTO.getBankName())) {
                addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.bankName"));
                status = true;
            }
            if (StringUtils.isEmpty(refundAndAdjustmentDTO.getBranchName())) {
                addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.branchName"));
                status = true;
            }
            if (refundAndAdjustmentDTO.getMicrCode() == null || refundAndAdjustmentDTO.getMicrCode() == 0l) {
                addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.micrcode"));
                status = true;
            }
            if (StringUtils.isEmpty(refundAndAdjustmentDTO.getIfscCode())) {
                addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.ifsc"));
                status = true;
            }
            if (refundAndAdjustmentDTO.getBankType() == null || refundAndAdjustmentDTO.getBankType() == 0l) {
                addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.bankType"));
                status = true;
            }
            if (refundAndAdjustmentDTO.getAccountNo() == null || refundAndAdjustmentDTO.getAccountNo() == 0l) {
                addValidationError(getAppSession().getMessage("water.refundAdjustment.validation.accountNumber"));
                status = true;
            }
        }
        return status;
    }

    public boolean callWorkflow(String desgName) {
        UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        Employee emp = session.getEmployee();
        WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        workFlowActionDto.setOrgId(orgId);
        workFlowActionDto.setEmpId(emp.getEmpId());
        return refundAndAdjustmentService.saveDecision(desgName, orgId, emp, workFlowActionDto, getRefundAndAdjustmentDTO());

    }

    public RefundAndAdjustmentDTO getRefundAndAdjustmentDTO() {
        return refundAndAdjustmentDTO;
    }

    public void setRefundAndAdjustmentDTO(RefundAndAdjustmentDTO refundAndAdjustmentDTO) {
        this.refundAndAdjustmentDTO = refundAndAdjustmentDTO;
    }

}
