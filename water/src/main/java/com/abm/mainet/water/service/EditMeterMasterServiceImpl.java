package com.abm.mainet.water.service;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.water.domain.TbMeterMasEditEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.repository.EditMeterMasterRepository;
import com.abm.mainet.water.repository.ForfeitureAdjustmentRepository;
import com.abm.mainet.water.repository.TbMeterMasJpaRepository;

@Service
public class EditMeterMasterServiceImpl implements IEditMeterMasterService {

    @Autowired
    private EditMeterMasterRepository editMeterMasterRepository;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private DepartmentService departmentService;

    @Autowired
    private ForfeitureAdjustmentRepository forfeitureAdjustmentRepository;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Resource
    private IWorkflowExecutionService workflowExecutionService;

    @Resource
    private IWorkflowTyepResolverService iWorkflowTyepResolverService;

    @Resource
    private ILocationMasService iLocationMasService;
    
    @Resource
    private TbMeterMasJpaRepository meterMasRepository;

    @Override
    @Transactional(readOnly = true)
    public boolean fetchPendingMeterMasDataForApproval(String csCcn, Long orgId) {
        TbMeterMasEditEntity entity = editMeterMasterRepository.getPendingApplicationForApproval(csCcn, orgId);
        if (entity != null) {
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public boolean saveEditMeterMas(TbMeterMas meterMas, WorkflowTaskAction taskAction, String initiator, Employee emp) {
        try {
            TbMeterMasEditEntity entity = new TbMeterMasEditEntity();
            BeanUtils.copyProperties(meterMas, entity);

            if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(initiator)) {

                entity.setApprovalStatus(MainetConstants.FlagP);
                entity = editMeterMasterRepository.save(entity);
                meterMas.setEditMrdId(entity.getEditMrdId());
                initiateWorkFlowForFreeService(meterMas, emp);
            } else {
                ServiceMaster sm = serviceMasterService.getServiceMasterByShortCode( MainetConstants.Water.EDIT_METER_MASTER_SHORT_CODE, meterMas.getOrgid());
                iWorkflowActionService.updateWorkFlow(taskAction, emp, meterMas.getOrgid(), sm.getSmServiceId());
            }
            if (MainetConstants.WorkFlow.Decision.APPROVED.equalsIgnoreCase(taskAction.getDecision())) {
                entity.setApprovalStatus(MainetConstants.FlagA);
                entity.setApprovalDate(new Date());
                entity.setApprovalBy(emp.getEmpId());
                
                TbMeterMasEntity meterMaster = new TbMeterMasEntity();    
                BeanUtils.copyProperties(meterMas, meterMaster);
                meterMasRepository.save(meterMaster);
                
            } else if (MainetConstants.WorkFlow.Decision.REJECTED.equalsIgnoreCase(taskAction.getDecision())) {
                entity.setApprovalStatus(MainetConstants.FlagR);
            } else {
                entity.setApprovalStatus(MainetConstants.FlagP);
            }
            if (!MainetConstants.WorkFlow.EventNames.INITIATOR.equals(initiator)) {
                editMeterMasterRepository.save(entity);
            }

            return true;
        } catch (Exception e) {
            throw new FrameworkException("Exception occured in Workflow :" + e.toString());
        }
    }

    @Transactional
    private void initiateWorkFlowForFreeService(TbMeterMas requestDTO, Employee emp) {
        boolean checklist = false;
        ApplicantDetailDTO applicant = new ApplicantDetailDTO();
        ApplicationMetadata applicationData = new ApplicationMetadata();
        TaskAssignment requesterTaskAssignment = new TaskAssignment();
        String refNumber = requestDTO.getCsCcn() + MainetConstants.WINDOWS_SLASH + requestDTO.getEditMrdId() + MainetConstants.WINDOWS_SLASH  + requestDTO.getMmMtnid();
        applicationData.setReferenceId(refNumber);
        applicationData.setIsCheckListApplicable(checklist);
        ServiceMaster serviceMaster = serviceMasterService.getServiceMasterByShortCode(
                MainetConstants.Water.EDIT_METER_MASTER_SHORT_CODE, requestDTO.getOrgid());
        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        applicationData.setOrgId(requestDTO.getOrgid());
        applicant.setServiceId(serviceMaster.getSmServiceId());
        applicant.setDepartmentId(deptId);
        applicant.setUserId(requestDTO.getCreatedBy());

        LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(requestDTO.getLocId(),
                applicant.getDepartmentId());
        if (operWZDto != null) {
            if (operWZDto.getCodIdOperLevel1() != null) {
                applicant.setDwzid1(operWZDto.getCodIdOperLevel1());
            }
            if (operWZDto.getCodIdOperLevel2() != null) {
                applicant.setDwzid2(operWZDto.getCodIdOperLevel2());
            }
            if (operWZDto.getCodIdOperLevel3() != null) {
                applicant.setDwzid3(operWZDto.getCodIdOperLevel3());
            }
            if (operWZDto.getCodIdOperLevel4() != null) {
                applicant.setDwzid4(operWZDto.getCodIdOperLevel4());
            }
            if (operWZDto.getCodIdOperLevel5() != null) {
                applicant.setDwzid5(operWZDto.getCodIdOperLevel5());
            }
        }

        requesterTaskAssignment = setRequesterTask(applicationData, applicant);
        requesterTaskAssignment.setActorRole(emp.getGmid().toString()); // Setting Actor Role Id
        requesterTaskAssignment.setServiceName(serviceMaster.getSmServiceName()); // Setting Service Name as It filter
                                                                                  // On dashBoard on service Name
        initiateWorkflowfreeService(applicationData, applicant, requesterTaskAssignment);

    }

    @Transactional
    public void initiateWorkflowfreeService(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto,
            TaskAssignment requesterTaskAssignment) {

        String processName = serviceMasterService.getProcessName(applicantDetailsDto.getServiceId(), applicationData.getOrgId());
        if (processName != null) {
            Organisation org = new Organisation();
            org.setOrgid(applicationData.getOrgId());
            ServiceMaster serviceMaster = serviceMasterService.getServiceMaster(applicantDetailsDto.getServiceId(),
                    applicationData.getOrgId());
            WorkflowTaskAction workflowAction = new WorkflowTaskAction();
            boolean autoescalate = false;
            WorkflowMas mas = iWorkflowTyepResolverService.resolveServiceWorkflowType(applicationData.getOrgId(),
                    applicantDetailsDto.getDepartmentId(), applicantDetailsDto.getServiceId(),
                    applicantDetailsDto.getDwzid1(), applicantDetailsDto.getDwzid2(), applicantDetailsDto.getDwzid3(),
                    applicantDetailsDto.getDwzid4(), applicantDetailsDto.getDwzid5());
            if (mas != null) {
                String code = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(mas.getWorkflowMode(), mas.getOrganisation()).getLookUpCode();
                // Mode is equal to AutoEsclation i.e.("AE")
                if (code.equals(MainetConstants.Water.AUTO_ESCLATE_MODE)) {
                    autoescalate = true;
                }
                applicationData.setWorkflowId(mas.getWfId());
            }
            WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();
            applicationData.setIsAutoEscalate(autoescalate);
            applicationData.setIsFreeService(true);
            if (MainetConstants.Y_FLAG.equalsIgnoreCase(serviceMaster.getSmScrutinyApplicableFlag())) {
                applicationData.setIsScrutinyApplicable(true);
            } else {
                applicationData.setIsScrutinyApplicable(false);
            }
            applicationData.setPaymentMode(MainetConstants.PAYMENT.FREE);
            workflowdto.setApplicationMetadata(applicationData);
            workflowdto.setProcessName(processName);
            workflowAction.setApplicationId(applicationData.getApplicationId());
            workflowAction.setReferenceId(applicationData.getReferenceId());
            workflowAction.setDateOfAction(new Date());
            workflowAction.setDecision(MainetConstants.WorkFlow.Decision.SUBMITTED);
            workflowAction.setOrgId(applicationData.getOrgId());
            workflowAction.setEmpId(applicantDetailsDto.getUserId());
            workflowAction.setCreatedBy(applicantDetailsDto.getUserId());
            workflowAction.setCreatedDate(new Date());
            workflowdto.setWorkflowTaskAction(workflowAction);
            workflowdto.setRequesterTaskAssignment(requesterTaskAssignment);
            try {
                workflowExecutionService.initiateWorkflow(workflowdto);
            } catch (Exception e) {
                throw new FrameworkException("Exception while creating workflow for free services", e);
            }

        }
    }

    private TaskAssignment setRequesterTask(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto) {
        TaskAssignment assignment = new TaskAssignment();
        Set<String> actorIds = new HashSet<>();
        assignment.setActorId(String.valueOf(applicantDetailsDto.getUserId()));
        actorIds.add(Long.toString(applicantDetailsDto.getUserId()));
        assignment.setActorIds(actorIds);
        assignment.setOrgId(applicationData.getOrgId());
        assignment.setServiceId(applicantDetailsDto.getServiceId());
        assignment.setDeptId(applicantDetailsDto.getDepartmentId());
        assignment.setUrl(MainetConstants.Water.EDIT_METER_MATER);
        List<Long> smfId = forfeitureAdjustmentRepository.getSMFIdByUrl(MainetConstants.Water.EDIT_METER_MATER);
        if (!smfId.isEmpty()) {
            assignment.setServiceEventId(smfId.get(0));
        } else {
            throw new FrameworkException("Exception while fetching sysmod function For Edit Meter Master ");
        }
        return assignment;
    }

    @Override
    @Transactional
    public TbMeterMas getByEditMeterId(Long meterId) {
    	Organisation org = new Organisation();
        TbMeterMasEditEntity entity = editMeterMasterRepository.findByEditMrdId(meterId);
        if (entity != null) {
            TbMeterMas dto = new TbMeterMas();
            BeanUtils.copyProperties(entity, dto);
            if (dto.getMmOwnership() != null) {
                    String mmowner = CommonMasterUtility.getNonHierarchicalLookUpObject(dto.getMmOwnership(), org).getLookUpCode();
                    dto.setMeterOwnerShip(mmowner);
            }
            return dto;
        }
        return null;
    }

}
