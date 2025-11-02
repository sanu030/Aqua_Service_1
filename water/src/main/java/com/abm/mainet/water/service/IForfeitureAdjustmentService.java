package com.abm.mainet.water.service;

import java.util.Date;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.ForfeitureAdjustmentDto;


public interface IForfeitureAdjustmentService {

    ForfeitureAdjustmentDto getSupplemnetaryBillDetailsByIdn(String idnNumber, Long orgId);

    ForfeitureAdjustmentDto getForfeitureDetailsByReferenceNo(String refNumber, Long orgId);

    ForfeitureAdjustmentDto saveForfeitureApprovalTransaction(ForfeitureAdjustmentDto forfeituredto);

    ForfeitureAdjustmentDto saveForfeitureAdjustment(ForfeitureAdjustmentDto forfeitureDto);
    
    ForfeitureAdjustmentDto getAllRemarksFromWorkFlow(ForfeitureAdjustmentDto forfeitureDto);

    boolean isIdnMappedWithCCN(Long ApplicationId, Long orgId);

    boolean isForefeitureRequestPending(String idnNumber);

    boolean saveDecision(String desgName, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto, ForfeitureAdjustmentDto plumDto);

    void updateAuthStatus(String authStatus, Long applicationId);

    void updateApprovalStatus(Long fIdn, Long empId, String appovalStatus, Date date);

    void initiateWorkFlowForFreeService(ForfeitureAdjustmentDto requestDTO);
    
    boolean isApplicationOfSameWard(Long ApplicationId, Long orgId, Long locId);

}
