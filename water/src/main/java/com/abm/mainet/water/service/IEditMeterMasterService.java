package com.abm.mainet.water.service;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.TbMeterMas;

public interface IEditMeterMasterService {
    
    boolean fetchPendingMeterMasDataForApproval(final String csCcn, final Long orgId);
    
    boolean saveEditMeterMas(TbMeterMas meterMas , WorkflowTaskAction taskAction, String initiator,Employee emp);
    
    TbMeterMas getByEditMeterId(final Long meterId);

}
