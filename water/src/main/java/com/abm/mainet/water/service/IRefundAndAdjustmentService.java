package com.abm.mainet.water.service;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;

public interface IRefundAndAdjustmentService {

    /**
     * @param ccn
     * @param OrgId
     * @param locId
     * @info fetching the ccn details, outstanding bill  and it's deposit details
     */
    RefundAndAdjustmentDTO getOutStandingBillDetails(final String ccn,final Long OrgId,final Long locId);

    /**
     * @param refundAndAdjustmentDTO
     * @info It will save the Refund and adjustment Details  
     */
    RefundAndAdjustmentDTO saveRefundAdjustmentDetails(RefundAndAdjustmentDTO refundAndAdjustmentDTO);

    /**
     * @param refNumber
     * @param orgId
     * @param locId
     * @info fetching the Refund and adjustment application Details
     */
    RefundAndAdjustmentDTO getRefundAndAdjustmentDetailsByReferenceNo(final String refNumber,final Long orgId,final Long locId);

    /**
     * @param desgName
     * @param orgId
     * @param emp
     * @param workFlowActionDto
     * @param refundAndAdjustmentDTO
     * @info save the WorkFlow decision
     */
    boolean saveDecision(final String desgName,final Long orgId,final Employee emp, WorkflowTaskAction workFlowActionDto, RefundAndAdjustmentDTO refundAndAdjustmentDTO);

    /**
     * @param ccnNo
     * @info Checking whether Refund and adjustment application Details
     */
    boolean isRefundAdjustmentApprovalPendingOfCCN(final String ccnNo);

}
