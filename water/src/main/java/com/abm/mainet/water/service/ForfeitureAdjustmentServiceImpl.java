package com.abm.mainet.water.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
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
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.ForfeitureEntity;
import com.abm.mainet.water.domain.ForfeitureTransEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.ForfeitureAdjustmentDto;
import com.abm.mainet.water.repository.ForfeitureAdjustmentRepository;
import com.abm.mainet.water.repository.ForfeitureTransactionRepository;
import com.ibm.wsdl.util.StringUtils;

@Primary @Service
public class ForfeitureAdjustmentServiceImpl implements IForfeitureAdjustmentService {

    @Autowired
    private ForfeitureAdjustmentRepository forfeitureAdjustmentRepository;

    @Resource
    private ServiceMasterService serviceMasterService;
    
    @Autowired
    private ICFCApplicationMasterService applicationMasterService;

    @Autowired
    private NewWaterRepository newWaterRepository;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private TbTaxMasService taxMasService;   

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    ForfeitureTransactionRepository forfeitureTransactionRepository;

    @Resource
    private IWorkflowExecutionService workflowExecutionService;

    @Resource
    private IWorkflowTyepResolverService iWorkflowTyepResolverService;
    
    @Autowired
   	private ILocationMasService locationMasService;

    @Override
    @Transactional(readOnly=true)
    public ForfeitureAdjustmentDto getSupplemnetaryBillDetailsByIdn(String idnNumber, Long orgId) {
        ForfeitureAdjustmentDto forfeiture = new ForfeitureAdjustmentDto();
        List<Object[]> detailList = forfeitureAdjustmentRepository.getIdnDetailsForfeiture(idnNumber, orgId);
        BigDecimal tax1Amount = new BigDecimal("0");
        BigDecimal tax2Amount = new BigDecimal("0");
        BigDecimal tax3Amount = new BigDecimal("0");
        List<String> newDataList = new ArrayList<>();
        String forfittedGLCode = ApplicationSession.getInstance().getMessage(MainetConstants.ForfeitureAdjustment.GL_CODE_FORFEITURE);
        String[] glCodes=forfittedGLCode.split(",");       
        for (Object[] billData : detailList) {
            if (billData[6] != null && billData[6].toString().equals(glCodes[0])) {                
                forfeiture.setTax1Desc(taxMasService.findTaxDescByTaxIdAndOrgId(Long.valueOf(billData[1].toString()), orgId));
                tax1Amount = tax1Amount.add(new BigDecimal(billData[7].toString()));
                newDataList.add(billData[0].toString());
               
            } else if (billData[6] != null && billData[6].toString().equals(glCodes[1])) {                
                forfeiture.setTax2Desc(taxMasService.findTaxDescByTaxIdAndOrgId(Long.valueOf(billData[1].toString()), orgId));
                tax2Amount = tax2Amount.add(new BigDecimal(billData[7].toString()));
                newDataList.add(billData[0].toString());
            }else if (billData[6] != null && billData[6].toString().equals(glCodes[2])) {                
                forfeiture.setTax3Desc(taxMasService.findTaxDescByTaxIdAndOrgId(Long.valueOf(billData[1].toString()), orgId));
                tax3Amount = tax3Amount.add(new BigDecimal(billData[7].toString()));
                newDataList.add(billData[0].toString());
            }
            forfeiture.setOwnerName(billData[4].toString());
            forfeiture.setApplicationId(Long.valueOf(billData[3].toString()));
        }
        String  uniqueBillIds= newDataList.stream().distinct().collect(Collectors.joining(","));
        forfeiture.setBmId(uniqueBillIds);        
        forfeiture.setTax1Amount(tax1Amount);
        forfeiture.setTax2Amount(tax2Amount);
        forfeiture.setTax3Amount(tax3Amount);
        return forfeiture;
    }

    @Override
    @Transactional
    public void initiateWorkFlowForFreeService(ForfeitureAdjustmentDto requestDTO) {
        boolean checklist = false;
        ApplicantDetailDTO applicant = new ApplicantDetailDTO();
        ApplicationMetadata applicationData = new ApplicationMetadata();
        TaskAssignment requesterTaskAssignment = new TaskAssignment();
        String refNumber = requestDTO.getIdnNo() + MainetConstants.WINDOWS_SLASH + requestDTO.getApplicationId() + MainetConstants.WINDOWS_SLASH + requestDTO.getfIdn();
        applicationData.setReferenceId(refNumber);
        applicationData.setIsCheckListApplicable(checklist);
        ServiceMaster serviceMaster = serviceMasterService.getServiceMasterByShortCode(MainetConstants.Water.FORFEITURE_SERVICE_SHORT_CODE, requestDTO.getOrgId());        
        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        applicationData.setOrgId(requestDTO.getOrgId());
        applicant.setServiceId(serviceMaster.getSmServiceId());
        applicant.setDepartmentId(deptId);
        applicant.setUserId(requestDTO.getCreatedBy());
        
        LocOperationWZMappingDto operWZDto = locationMasService.findOperLocationAndDeptId(requestDTO.getLocId(),applicant.getDepartmentId());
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
        requesterTaskAssignment.setActorRole(requestDTO.getInititorRole().toString()); // Setting Actor Role Id 
        requesterTaskAssignment.setServiceName(serviceMaster.getSmServiceName()); // Setting Service Name as It filter On dashBoard on service Name
        initiateWorkflowfreeService(applicationData, applicant, requesterTaskAssignment, requestDTO.getFirstRemark());

    }

    @Override
    @Transactional
    public ForfeitureAdjustmentDto saveForfeitureAdjustment(ForfeitureAdjustmentDto forfeitureDto) {
        ForfeitureEntity forfeiture = new ForfeitureEntity();
        BeanUtils.copyProperties(forfeitureDto, forfeiture);
        forfeiture = forfeitureAdjustmentRepository.save(forfeiture);
        BeanUtils.copyProperties(forfeiture, forfeitureDto);
        initiateWorkFlowForFreeService(forfeitureDto);
        return forfeitureDto;
    }
    
    @Override
    @Transactional
    public void updateAuthStatus(String authStatus, Long applicationId) {        
        applicationMasterService.updateCFCApplicationStatus(authStatus, applicationId);
    }

    @Override
    @Transactional
    public void updateApprovalStatus(Long fIdn, Long empId, String appovalStatus, Date date) {
        forfeitureAdjustmentRepository.updateApprovalStatus(fIdn, empId, appovalStatus, date);
    }

    @Override
    @Transactional
    public boolean saveDecision(String desgName, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto, ForfeitureAdjustmentDto forfeitureDto) {
        ServiceMaster sm = serviceMasterService.getServiceMasterByShortCode(MainetConstants.Water.FORFEITURE_SERVICE_SHORT_CODE, orgId);
        String decision = null;
        
        if (desgName != null && /*desgName.equals(MainetConstants.Water.AOU51) && */ workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            updateAuthStatus(MainetConstants.Water.APPROVAL_STATUS_APPROVED,forfeitureDto.getApplicationId());
            decision = MainetConstants.Water.APPROVAL_STATUS_APPROVED;
        } else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
            updateAuthStatus(MainetConstants.Water.APPROVAL_STATUS_REJECT, forfeitureDto.getApplicationId());
            decision = MainetConstants.Water.APPROVAL_STATUS_REJECT;
        } else {
            decision = MainetConstants.Water.APPROVAL_STATUS_PENDING;
        }
        updateApprovalStatus(forfeitureDto.getfIdn(), workFlowActionDto.getEmpId(), decision, new Date());
        iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
        setForfeitureTransactonDetails(forfeitureDto, emp, workFlowActionDto.getDecision() ,workFlowActionDto);
        return true;
    }

    private void setForfeitureTransactonDetails(ForfeitureAdjustmentDto forfeitureDto, Employee emp, String decision,WorkflowTaskAction workFlowActionDto) {
        if (MainetConstants.WorkFlow.Decision.APPROVED.equals(decision)) {
            forfeitureDto.setCreatedBy(emp.getEmpId());
            forfeitureDto.setCreatedDate(new Date());
            forfeitureDto.setIsDeleted(MainetConstants.FlagN);
            forfeitureDto.setIsApproved(MainetConstants.FlagA);
            forfeitureDto.setIsClosed(MainetConstants.FlagN);
            forfeitureDto.setUpdatedDate(new Date());
            forfeitureDto.setAoRemark(workFlowActionDto.getComments());
            saveForfeitureApprovalTransaction(forfeitureDto);
        }
    }

    @Override
    @Transactional(readOnly=true)
    public boolean isIdnMappedWithCCN(Long ApplicationId, Long orgId) {
        TbWtCsmrInfoEntity ccnDetails = newWaterRepository.getCcnDetailsByCsCcnIdnId(ApplicationId, orgId);
        if (ccnDetails != null) {
            return true;
        } else {
            TbWtCsmrInfoEntity ccnDetails1 = newWaterRepository.getCcnDetailsByAppId(ApplicationId, orgId);
            if (ccnDetails1 != null) {
                return true;
            }
        }
      
        return false;
    }

    @Override
    @Transactional(readOnly=true)
    public ForfeitureAdjustmentDto getForfeitureDetailsByReferenceNo(String referenceNumber, Long orgId) {
        String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
        Long forfeitureId = Long.valueOf(data[2].toString());
        Long applicationId = Long.valueOf(data[1].toString());

        ForfeitureAdjustmentDto forfeitureDto = new ForfeitureAdjustmentDto();
        ForfeitureEntity forfeiture = forfeitureAdjustmentRepository.getForfeitureDetailsById(forfeitureId, orgId);
        if (forfeiture != null) {
            BeanUtils.copyProperties(forfeiture, forfeitureDto);
            forfeitureDto.setRefNumber(referenceNumber);
            forfeitureDto.setApplicationId(applicationId);
            forfeitureDto = getAllRemarksFromWorkFlow(forfeitureDto);
        }
        return forfeitureDto;
    }

    @Override
    @Transactional
    public ForfeitureAdjustmentDto saveForfeitureApprovalTransaction(ForfeitureAdjustmentDto forfeituredto) {
        ForfeitureTransEntity forfeitureTrans = new ForfeitureTransEntity();
        BeanUtils.copyProperties(forfeituredto, forfeitureTrans);
        forfeitureTrans = forfeitureTransactionRepository.save(forfeitureTrans);
        BeanUtils.copyProperties(forfeitureTrans, forfeituredto);
        return forfeituredto;
    }

    @Transactional
    public void initiateWorkflowfreeService(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto, TaskAssignment requesterTaskAssignment, String Comment) {

        String processName = serviceMasterService.getProcessName(applicantDetailsDto.getServiceId(), applicationData.getOrgId());
        if (processName != null) {
            Organisation org = new Organisation();
            org.setOrgid(applicationData.getOrgId());
            ServiceMaster serviceMaster = serviceMasterService.getServiceMaster(applicantDetailsDto.getServiceId(), applicationData.getOrgId());
            WorkflowTaskAction workflowAction = new WorkflowTaskAction();
            boolean autoescalate = false;
            WorkflowMas mas = iWorkflowTyepResolverService.resolveServiceWorkflowType(applicationData.getOrgId(),
                    applicantDetailsDto.getDepartmentId(), applicantDetailsDto.getServiceId(),
                    applicantDetailsDto.getDwzid1(), applicantDetailsDto.getDwzid2(), applicantDetailsDto.getDwzid3(),
                    applicantDetailsDto.getDwzid4(), applicantDetailsDto.getDwzid5());
            if (mas != null) {
                String code = CommonMasterUtility.getNonHierarchicalLookUpObject(mas.getWorkflowMode(), mas.getOrganisation()).getLookUpCode();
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
            workflowAction.setComments(Comment);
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
        // assignment.setActorId(applicantDetailsDto.getUserId() + MainetConstants.operator.COMMA + applicantDetailsDto.getMobileNo());
        assignment.setActorId(String.valueOf(applicantDetailsDto.getUserId()));
        actorIds.add(Long.toString(applicantDetailsDto.getUserId()));
        // actorIds.add(applicantDetailsDto.getMobileNo());
        assignment.setActorIds(actorIds);
        assignment.setOrgId(applicationData.getOrgId());
        assignment.setServiceId(applicantDetailsDto.getServiceId());
        assignment.setDeptId(applicantDetailsDto.getDepartmentId());
        assignment.setUrl(MainetConstants.Water.FOREFEITURE_ADJUSTMENT);
        List<Long> smfId = forfeitureAdjustmentRepository.getSMFIdByUrl(MainetConstants.Water.FOREFEITURE_ADJUSTMENT);
        if (!smfId.isEmpty()) {
            assignment.setServiceEventId(smfId.get(0));
        } else {
            throw new FrameworkException("Exception while fetching sysmod function For :" + MainetConstants.ForfeitureAdjustment.FORFEITURE_ADJUSTMENT);
        }
        return assignment;
    }

    @Override
    @Transactional(readOnly=true)
    public boolean isForefeitureRequestPending(String idnNumber) {
        int i = forfeitureAdjustmentRepository.isForefeitureRequestPending(idnNumber);
        if (i != 0) {
            return true;
        }
        return false;
    }


    @Override
    @Transactional(readOnly=true)
    public ForfeitureAdjustmentDto getAllRemarksFromWorkFlow(ForfeitureAdjustmentDto forfeitureDto) {
        List<Object[]> remarks = forfeitureAdjustmentRepository.getAllCommentsFromWorkFlowByRefNo(forfeitureDto.getRefNumber());
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (data[0].toString().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)) {
                    forfeitureDto.getRemarksAEWW().add(data[1].toString());
                } else if (data[0].toString().equals(MainetConstants.WorkFlow.Decision.REJECTED) || data[0].toString().equals(MainetConstants.WorkFlow.Decision.SEND_BACK) || data[0].toString().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                    forfeitureDto.getRemarksAO().add(data[1].toString());
                }
            }
        }
        return forfeitureDto;
    }

    @Override
    @Transactional(readOnly=true)
    public boolean isApplicationOfSameWard(Long ApplicationId, Long orgId, Long locId) {
        TbWtCsmrInfoEntity ccnDetails = newWaterRepository.getApplicantInformationById(ApplicationId, orgId);
        if (ccnDetails != null) {
            if(locId.equals(ccnDetails.getLocId()))
            return true;
        }else {//logic to check tb_cfc_Application_mst
            return true;  
        }
        return false;
    }

}
