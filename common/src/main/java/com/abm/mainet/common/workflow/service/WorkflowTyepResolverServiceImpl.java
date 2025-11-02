package com.abm.mainet.common.workflow.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.domain.LocationOperationWZMapping;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.workflow.dao.IWorkflowTypeDAO;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.repository.WorkFlowTypeRepository;

/**
 * WorkflowTyepResolverService is the only service is which responsible for
 * identification of appropriate workflow type configured in workflow master.
 * All methods of WorkflowTyepResolverService accept several parameters to
 * identify unique workflow type. That means there should be unique workflow has
 * to be defined in workflow master to address workflow selection ambiguity at
 * runtime.
 * 
 * All methods of WorkflowTyepResolverService will return instance of
 * WorkflowMas or null in case workflow not defined for given parameters.
 * 
 * Parameters required for resolving workflow are as follows.
 * 
 * Service Workflow - Organization ID, Department ID, Service ID, Amount and
 * either ward zone levels from 1 to 5
 * 
 * Complaint Workflow - Organization ID, Department ID, Complaint Type ID and
 * either ward zone levels from 1 to 5 or Location ID
 * 
 * 
 * @author sanket.joshi
 *
 */
@Primary @Service
public class WorkflowTyepResolverServiceImpl implements IWorkflowTyepResolverService {

    @Autowired
    private WorkFlowTypeRepository iWorkflowRepository;

    @Autowired
    private IWorkflowTypeDAO workflowTypeDAO;

    @Autowired
    private ILocationMasService iLocationMasService;

    @Override
    public WorkflowMas resolveServiceWorkflowType(final Long orgId, final Long deptId, final Long serviceId,
			final Long codIdOperLevel1, final Long codIdOperLevel2, final Long codIdOperLevel3,
			final Long codIdOperLevel4, final Long codIdOperLevel5) {
        WorkflowMas workflowType = null;
		// Search for work-flow defined for all ward and zone by OGR, DEPARTMENT,
		// SERVICE
        if ((orgId != null) && (deptId != null) && (serviceId != null)) {
			workflowType = iWorkflowRepository.getWorkFlowTypeByOrgDepartmentAndServiceIdForAllWardZone(orgId, deptId,
					serviceId);
        }

		// Search for work-flow defined for specific ward and zone by OGR, DEPARTMENT,
		// SERVICE
        if (workflowType == null) {
            if ((orgId != null) && (deptId != null) && (serviceId != null) && (codIdOperLevel1 != null)
                    && (codIdOperLevel2 != null)) {
                workflowType = workflowTypeDAO.getServiceWorkFlowForWardZone(orgId, deptId, serviceId, null,
                        codIdOperLevel1, codIdOperLevel2, codIdOperLevel3, codIdOperLevel4, codIdOperLevel5);
            }
        }
        return workflowType;
    }

    @Override
    public WorkflowMas resolveServiceWorkflowType(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
			Long sourceOfFund, Long codIdOperLevel1, Long codIdOperLevel2, Long codIdOperLevel3,
			Long codIdOperLevel4, Long codIdOperLevel5) {
        WorkflowMas workflowType = null;
		// Search for work-flow defined for all ward and zone by OGR, DEPARTMENT,
		// SERVICE, AMOUNT
        if (orgId != null && deptId != null && serviceId != null && amount != null) {
			workflowType = workflowTypeDAO.getServiceWorkFlowForAllWardZone(orgId, deptId, serviceId, amount,
					sourceOfFund);
        }

		// Search for work-flow defined for specific ward and zone by OGR, DEPARTMENT,
		// SERVICE, AMOUNT,SOURCEOFFUND
        if (workflowType == null) {
            if (orgId != null && deptId != null && serviceId != null && codIdOperLevel1 != null) {
                workflowType = workflowTypeDAO.getServiceWorkFlowForWardZone(orgId, deptId, serviceId, amount,
                        codIdOperLevel1, codIdOperLevel2, codIdOperLevel3, codIdOperLevel4, codIdOperLevel5);
            }
        }
        return workflowType;
    }

    @Override
    public WorkflowMas resolveComplaintWorkflowType(final Long orgId, final Long deptId, final Long compTypeId,
			final Long codIdOperLevel1, final Long codIdOperLevel2, final Long codIdOperLevel3,
			final Long codIdOperLevel4, final Long codIdOperLevel5) {

        WorkflowMas workflowType = null;
		// Search for work-flow defined for all ward and zone by OGR, DEPARTMENT,
		// COMPLAINT TYPE
        if (orgId != null && compTypeId != null) {
			workflowType = iWorkflowRepository.getWorkFlowTypeByOrgDepartmentAndComplaintTypeForAllWardZone(orgId,
					compTypeId);
        }

		// Search for work-flow defined for specific ward and zone by OGR, DEPARTMENT,
		// COMPLAINT TYPE
        if (workflowType == null) {
			if ((orgId != null) && (compTypeId != null) && (codIdOperLevel1 != null) && (codIdOperLevel2 != null)) {
				workflowType = workflowTypeDAO.getWorkFlowTypeByOrgDepartmentAndComplaintTypeForWardZone(orgId,
						compTypeId, codIdOperLevel1, codIdOperLevel2, codIdOperLevel3, codIdOperLevel4,
						codIdOperLevel5);
            }
        }

        return workflowType;
    }

    @Override
    public WorkflowMas resolveComplaintWorkflowType(final Long orgId, final Long deptId, final Long compTypeId,
            final Long locId) {

		final LocationOperationWZMapping cocationOperationWZMapping = iLocationMasService
				.findbyLocationAndDepartment(locId, deptId);
        WorkflowMas workflowType = null;

        if (cocationOperationWZMapping != null) {
            workflowType = resolveComplaintWorkflowType(orgId, deptId, compTypeId,
                    cocationOperationWZMapping.getCodIdOperLevel1(), cocationOperationWZMapping.getCodIdOperLevel2(),
                    cocationOperationWZMapping.getCodIdOperLevel3(), cocationOperationWZMapping.getCodIdOperLevel4(),
                    cocationOperationWZMapping.getCodIdOperLevel5());
        }
        if (workflowType == null) {
            workflowType = resolveComplaintWorkflowType(orgId, deptId, compTypeId, null, null, null, null, null);
        }
        return workflowType;
    }

    @Override
    public WorkflowMas resolveComplaintWorkflowTypeDefination(Long orgId, Long compTypeId) {
        WorkflowMas workflowType = null;
        if (orgId != null && compTypeId != null) {
            // Search for work-flow defined for all ward and zone by OGR, COMPLAINT TYPE
			workflowType = iWorkflowRepository.getWorkFlowTypeByOrgDepartmentAndComplaintTypeForAllWardZone(orgId,
					compTypeId);
        }

        if (workflowType == null) {
            // Search for work-flow defined for ward and zone by OGR, COMPLAINT TYPE
			workflowType = workflowTypeDAO.getWorkFlowTypeByOrgDepartmentAndComplaintTypeForWardZone(orgId, compTypeId,
					null, null, null, null, null);
        }
        return workflowType;
    }

	@Override
	@Transactional(readOnly = true)
	public List<WorkflowMas> resolveAutoEscalationWorkFlow(Long workflowMode) {
		return iWorkflowRepository.resolveAutoEscalationWorkFlow(workflowMode);
	}
	
	
	
	// ADDINNG NEW METHOD FOR getwmschcodeid2
	@Override
	public WorkflowMas resolveServiceWorkflowType(Long orgId, Long deptId, Long serviceId, BigDecimal amount,
			Long sourceOfFund, Long getwmschcodeid2, Long codIdOperLevel1, Long codIdOperLevel2, Long codIdOperLevel3,
			Long codIdOperLevel4, Long codIdOperLevel5) {
		WorkflowMas workflowType = null;
		// Search for work-flow defined for all ward and zone by OGR, DEPARTMENT,
		// SERVICE, AMOUNT,SOURCEOFFUND,SCHENAME
		if (orgId != null && deptId != null && serviceId != null && amount != null) {
			workflowType = workflowTypeDAO.getServiceWorkFlowForAllWardZone(orgId, deptId, serviceId, amount,
					sourceOfFund, getwmschcodeid2);
		}

		// Search for work-flow defined for specific ward and zone by OGR, DEPARTMENT,
		// SERVICE, AMOUNT,SOURCEOFFUND
		if (workflowType == null) {
			if (orgId != null && deptId != null && serviceId != null && codIdOperLevel1 != null) {
				workflowType = workflowTypeDAO.getServiceWorkFlowForWardZone(orgId, deptId, serviceId, amount,
						codIdOperLevel1, codIdOperLevel2, codIdOperLevel3, codIdOperLevel4, codIdOperLevel5);
			}
		}
		return workflowType;
	}
    @Override
    @Transactional(readOnly = true)
    public WorkflowMas resolveServiceWorkflowTypeBySection(Long orgId, Long deptId, Long serviceId, Long sectionAct,
            Long codIdOperLevel1, Long codIdOperLevel2, Long codIdOperLevel3, Long codIdOperLevel4, Long codIdOperLevel5) {
        WorkflowMas workflowType = null;
        // Searching for workflow defined for all ward and zone by ORGID, DEPARTMENTID, SERVICEID and SECTIONID
        if (orgId != null && deptId != null && serviceId != null && sectionAct != null) {
            workflowType = iWorkflowRepository.getWorkFlowTypeByOrgDeptServiceIdAndSectionIdForAllWardZone(orgId, deptId,
                    serviceId,
                    sectionAct);
        }

        // Search for work-flow defined for specific ward and zone by ORGID, DEPARTMENT,SERVICEID and SECTIONID
        if (workflowType == null) {
            if ((orgId != null) && (deptId != null) && (serviceId != null) && (sectionAct != null) && (codIdOperLevel1 != null)
                    && (codIdOperLevel2 != null)) {
                workflowType = workflowTypeDAO.getWorkFlowTypeByOrgDeptServiceIdAndSectionIdForWardZone(orgId, deptId, serviceId,
                		sectionAct,
                        codIdOperLevel1, codIdOperLevel2, codIdOperLevel3, codIdOperLevel4, codIdOperLevel5);
            }
        }
        return workflowType;
    }
}
