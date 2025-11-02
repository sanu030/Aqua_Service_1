package com.abm.mainet.water.service;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.AmrDepreciationDTO;

public interface AmrDepreciationService {
    
    AmrDepreciationDTO getMeterDetails(AmrDepreciationDTO amrDepreciationDto);

    AmrDepreciationDTO saveAmrDepreciationDetails(AmrDepreciationDTO amrDepreciationDto);

    AmrDepreciationDTO getAmrDepreceiationDetailsByReferenceNo(String referenceNumber, Long orgId, Long locId);

    AmrDepreciationDTO saveDecision(Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto, AmrDepreciationDTO amrDepreciationDto, String taskUrl);

    void sendSmsEmail(Long orgId, Long empId, AmrDepreciationDTO amrDepreciationDto);

    String printSupplementryBill(String billNo);
    
    boolean isPendingWorkflowPresent(String meterNo,String csCcn);

	AmrDepreciationDTO getMeterHistoryDetails(AmrDepreciationDTO amrDepreciationDto);

}
