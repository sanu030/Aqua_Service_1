package com.abm.mainet.water.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.SystemModuleFunction;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.SysmodfunctionService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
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
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtExcessAmt;
import com.abm.mainet.water.domain.TbWtRefundDepositAdjustmentEntity;
import com.abm.mainet.water.domain.TbWtRefundDepositEntity;
import com.abm.mainet.water.domain.TbWtRefundDepositMasterEntity;
import com.abm.mainet.water.domain.TbWtRefundDepositRef;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtRefundDepositAdjustmentDetailDTO;
import com.abm.mainet.water.repository.ForfeitureAdjustmentRepository;
import com.abm.mainet.water.repository.ForfeitureTransactionRepository;
import com.abm.mainet.water.repository.RefundAndAdjustmentRepository;
import com.abm.mainet.water.repository.RefundDepositAdjustmentRepository;
import com.abm.mainet.water.repository.RefundDepositMasterRepository;
import com.abm.mainet.water.repository.RefundDepositReferanceRepository;
import com.abm.mainet.water.repository.TbWtExcessAmtJpaRepository;

@Primary @Service
public class RefundAndAdjustmentServiceImpl implements IRefundAndAdjustmentService {

    @Autowired
    private RefundAndAdjustmentRepository refundAndAdjustmentRepository;

    @Autowired
    private RefundDepositMasterRepository refundDepositMasterRepository;

    @Autowired
    private TbWtExcessAmtJpaRepository excessAmntRepository;

    @Autowired
    private RefundDepositReferanceRepository refundDepositReferanceRepository;

    @Autowired
    private RefundDepositAdjustmentRepository refundDepositAdjustmentRepository;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Autowired
    private ForfeitureAdjustmentRepository forfeitureAdjustmentRepository;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    ForfeitureTransactionRepository forfeitureTransactionRepository;

    @Resource
    private IWorkflowExecutionService workflowExecutionService;

    @Resource
    private IWorkflowTyepResolverService iWorkflowTyepResolverService;

    @Autowired
    private BillMasterService billMasterService;

    @Autowired
    private BillPaymentService billPaymentService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private SysmodfunctionService sysModfunctionService;
    
    @Autowired
	private ILocationMasService locationMasService;

    @Override
    @Transactional(readOnly = true)
    public RefundAndAdjustmentDTO getOutStandingBillDetails(final String ccnNo, final Long orgId, final Long locId) {
        RefundAndAdjustmentDTO dto = null;
        // To Get CCN Details
        TbWtCsmrInfoEntity customerInfo = waterService.fetchCCNDetailByLocIdandCCN(ccnNo, locId);
        if (customerInfo != null) {
            dto = new RefundAndAdjustmentDTO();
            dto.setCsId(customerInfo.getCsIdn());
            dto.setCaseNo(customerInfo.getCsCaseN());
            dto.setOwnerName(customerInfo.getCsName());
            dto.setCcnStatus(customerInfo.getCsCcnStatus());
            dto.setCcnNo(ccnNo);

            BigDecimal totalOutstading = new BigDecimal("0");
            // To Get CCN OutStanding Bill Details
            final List<BigDecimal> resultList = refundAndAdjustmentRepository.getOutStandingBillDetails(ccnNo);
           
            if ((null != resultList) && !resultList.isEmpty()) {
            for(BigDecimal outsandingAmt:resultList) {
            	totalOutstading=totalOutstading.add(outsandingAmt);
            }
            dto.setNoOfBills(Long.valueOf(resultList.size()));
            dto.setOutStandingAmnt(totalOutstading);	
            } else {
                dto.setNoOfBills(0L);
                dto.setOutStandingAmnt(totalOutstading);
            }
            
            /*Code Commented because latest o/s comming ---Manish Chaurasiya #38732 */ 
            /*if ((null != resultList) && !resultList.isEmpty()) {
                totalOutstading = resultList.get(resultList.size() - 1);
                dto.setNoOfBills(Long.valueOf(resultList.size()));
                dto.setOutStandingAmnt(totalOutstading);
            } else {
                dto.setNoOfBills(0L);
                dto.setOutStandingAmnt(totalOutstading);
            }*/
            
            // To Get CCN Supplementary Deposit Amount Details
            dto = getDepositForRefundAndAdjustment(dto);

            // To Get CCN Excess Amount Details
            TbWtExcessAmt excessAmnt = excessAmntRepository.findExcessAmountByCsIdnAndOrgId(dto.getCsId(), orgId);
            if (excessAmnt != null) {
                dto.setExcessAmnt(BigDecimal.valueOf((excessAmnt.getExcAmt())));
                dto.setOrgExcessAmnt(BigDecimal.valueOf((excessAmnt.getExcAmt())));
                // Used For saving RefundDepositMaster Tax Wise later on(For Excess Amount it Showing TaxId and ReceiptId is 0)
                dto.getTaxIdreceiptIdMap().put(0l, 0l);
                dto.getTaxIdAmountMap().put(0l, dto.getExcessAmnt());
            }
            dto.setSubTotal(dto.getSecDepAmnt().add(dto.getTempDepAmnt().add(dto.getAdvanceAmnt()).add(dto.getExcessAmnt())));
            if (dto.getOutStandingAmnt().doubleValue() >= dto.getSubTotal().doubleValue()) {
                dto.setAdjustmntAmnt(dto.getSubTotal());
                dto.setRefundAmnt(new BigDecimal("0"));
            } else {
                dto.setAdjustmntAmnt(dto.getOutStandingAmnt());
                dto.setRefundAmnt(dto.getSubTotal().subtract(dto.getOutStandingAmnt()));
            }
        }
        return dto;
    }

    private RefundAndAdjustmentDTO getDepositForRefundAndAdjustment(RefundAndAdjustmentDTO dto) {
        String advancedTaxId, secDeptTaxId, tempDeptTaxId;
        BigDecimal totalAdvanceAmnt = new BigDecimal("0");
        BigDecimal totalSecurity = new BigDecimal("0");
        BigDecimal totalTemporary = new BigDecimal("0");
        // Fetch CCN Supplementary Deposit Amount Details Only In case of CCN status is permanently Cut-Off
        advancedTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL, MainetConstants.Water.ADVANCE_EXCESS_PAYMENT, MainetConstants.Water.ADVANCE).toString();
        secDeptTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL, MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.DEPOSIT_FAILURE).toString();
        tempDeptTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL, MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.TEMPORARY_DEPOSIT).toString();
        dto.setAdvancedTaxId(Long.valueOf(advancedTaxId));
        dto.setSecDeptTaxId(Long.valueOf(secDeptTaxId));
        dto.setTempDeptTaxId(Long.valueOf(tempDeptTaxId));
        
        if (dto.getCcnStatus().endsWith(MainetConstants.Water.CCN_STATUS_CX)) {
            List<String> glCodeList = new ArrayList<>();
            String glCodes = ApplicationSession.getInstance().getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_GLCODES);
            String[] glCodeArray = glCodes.split(MainetConstants.operator.COMA);
            glCodeList = Arrays.asList(glCodeArray);            
            
            List<Object[]> billDetails = refundAndAdjustmentRepository.getccnDepositDetailsForRefund(dto.getCsId(), glCodeList);
            if (!billDetails.isEmpty()) {                
                for (Object[] det : billDetails) {
                    // det[0] : taxId , det[1]:taxAmount ,det[2]:Supplementary BillId ,det[3]:ReceiptId
                    if (det[0] != null && det[0].toString().equals(advancedTaxId)) {
                        if (det[4] != null) {
                            totalAdvanceAmnt = totalAdvanceAmnt.add(((BigDecimal) det[1]).subtract((BigDecimal) det[4]));
                        } else {
                            totalAdvanceAmnt = totalAdvanceAmnt.add((BigDecimal) det[1]);
                        }
                    }
                    if (det[0] != null && det[0].toString().equals(tempDeptTaxId)) {
                        if (det[4] != null) {
                            totalTemporary = totalTemporary.add(((BigDecimal) det[1]).subtract((BigDecimal) det[4]));
                        } else {
                            totalTemporary = totalTemporary.add((BigDecimal) det[1]);
                        }
                    }
                    if (det[0] != null && det[0].toString().equals(secDeptTaxId)) {
                        if (det[4] != null) {
                            totalSecurity = totalSecurity.add(((BigDecimal) det[1]).subtract((BigDecimal) det[4]));
                        } else {
                            totalSecurity = totalSecurity.add((BigDecimal) det[1]);
                        }
                    }
                    // Used For saving RefundDepositMaster Tax Wise later on
                    dto.getTaxIdreceiptIdMap().put(Long.valueOf(det[0].toString()), Long.valueOf(det[3].toString()));
                    if (dto.getTaxIdAmountMap().get(Long.valueOf(det[0].toString())) != null) {
                        dto.getTaxIdAmountMap().put(Long.valueOf(det[0].toString()),
                                dto.getTaxIdAmountMap().get(Long.valueOf(det[0].toString())).add((BigDecimal) det[1]));
                    } else {
                        dto.getTaxIdAmountMap().put(Long.valueOf(det[0].toString()), (BigDecimal) det[1]);
                    }
                    // Used For Updating Supplementary Bill Refund and Adjustment flag Bill id wise
                    dto.getSuppBillIdList().add(Long.valueOf(det[2].toString()));
                }
                
                dto.setAdvanceAmnt(totalAdvanceAmnt);
                dto.setTempDepAmnt(totalTemporary);
                dto.setSecDepAmnt(totalSecurity);
            }
        }
        return dto;
    }

    @Override
    @Transactional
    public RefundAndAdjustmentDTO saveRefundAdjustmentDetails(RefundAndAdjustmentDTO refundAndAdjustmentDTO) {
        TbWtRefundDepositEntity entity = new TbWtRefundDepositEntity();
        BeanUtils.copyProperties(refundAndAdjustmentDTO, entity);
        entity = refundAndAdjustmentRepository.save(entity);
        BeanUtils.copyProperties(entity, refundAndAdjustmentDTO);
        saveRefundDepositMasterDetails(refundAndAdjustmentDTO);
        initiateWorkFlowForFreeService(refundAndAdjustmentDTO);
        return refundAndAdjustmentDTO;
    }

    @Transactional
    private void saveRefundDepositMasterDetails(RefundAndAdjustmentDTO refundAndAdjustmentDTO) {
        TbWtRefundDepositMasterEntity entity = null;
        for (Long taxId : refundAndAdjustmentDTO.getTaxIdreceiptIdMap().keySet()) {
            entity = new TbWtRefundDepositMasterEntity();
            BeanUtils.copyProperties(refundAndAdjustmentDTO, entity);
            entity.setDepAccCode(taxId);
            entity.setReceiptId(refundAndAdjustmentDTO.getTaxIdreceiptIdMap().get(taxId));
            entity.setTaxAmnt(refundAndAdjustmentDTO.getTaxIdAmountMap().get(taxId));// Issue #107705
            entity.setIsApproved(MainetConstants.FlagN);
            entity = refundDepositMasterRepository.save(entity);
        }
    }

    @Transactional
    private void initiateWorkFlowForFreeService(RefundAndAdjustmentDTO requestDTO) {
        boolean checklist = false;
        ApplicantDetailDTO applicant = new ApplicantDetailDTO();
        ApplicationMetadata applicationData = new ApplicationMetadata();
        TaskAssignment requesterTaskAssignment = new TaskAssignment();
        // refNumber Pattern is : CCN Number/csId/raId
        String refNumber = requestDTO.getCcnNo() + MainetConstants.WINDOWS_SLASH + requestDTO.getCsId() + MainetConstants.WINDOWS_SLASH + requestDTO.getRaId();
        applicationData.setReferenceId(refNumber);
        applicationData.setIsCheckListApplicable(checklist);
        Long serviceId = serviceMasterService.getServiceId(MainetConstants.Water.REFUND_AND_ADJUSTMENT_SHORT_CODE, requestDTO.getOrgId());
        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        applicationData.setOrgId(requestDTO.getOrgId());
        applicant.setServiceId(serviceId);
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
        initiateWorkflowfreeService(applicationData, applicant, requesterTaskAssignment, requestDTO.getFirstRemark());

    }

    private TaskAssignment setRequesterTask(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto) {
        TaskAssignment assignment = new TaskAssignment();
        Set<String> actorIds = new HashSet<>();
        // assignment.setActorId(applicantDetailsDto.getUserId() + MainetConstants.operator.COMMA +
        // applicantDetailsDto.getMobileNo());
        assignment.setActorId(String.valueOf(applicantDetailsDto.getUserId()));
        actorIds.add(Long.toString(applicantDetailsDto.getUserId()));
        // actorIds.add(applicantDetailsDto.getMobileNo());
        assignment.setActorIds(actorIds);
        assignment.setOrgId(applicationData.getOrgId());
        assignment.setServiceId(applicantDetailsDto.getServiceId());
        assignment.setDeptId(applicantDetailsDto.getDepartmentId());
        assignment.setUrl(MainetConstants.Water.REFUND_AND_ADJUSTMENT_URL);
        List<SystemModuleFunction> sysModList = sysModfunctionService.findBySmfaction(MainetConstants.Water.REFUND_AND_ADJUSTMENT_URL, MainetConstants.Water.REFUND_AND_ADJUSTMENT_SMFNAME);
        if (!sysModList.isEmpty()) {
            assignment.setServiceEventId(sysModList.get(0).getSmfid());
        } else {
            throw new FrameworkException("Exception while fetching sysmod function For :" + MainetConstants.Water.REFUND_AND_ADJUSTMENT_SMFNAME);
        }
        return assignment;
    }

    @Transactional
    private void initiateWorkflowfreeService(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto, TaskAssignment requesterTaskAssignment, final String Comment) {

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
                if (code.equals(MainetConstants.Water.AUTO_ESCLATE_MODE)) {
                    autoescalate = true;
                }
                applicationData.setWorkflowId(mas.getWfId());
            } else {
                throw new FrameworkException("Exception while finding Workfflow For :" + MainetConstants.Water.REFUND_AND_ADJUSTMENT_SMFNAME);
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
            workflowAction.setCreatedDate(workflowAction.getDateOfAction());
            workflowdto.setWorkflowTaskAction(workflowAction);
            workflowdto.setRequesterTaskAssignment(requesterTaskAssignment);
            try {
                workflowExecutionService.initiateWorkflow(workflowdto);
            } catch (Exception e) {
                throw new FrameworkException("Exception while creating workflow for free services", e);
            }

        } else {
            throw new FrameworkException("Exception while finding Process Name For :" + MainetConstants.Water.REFUND_AND_ADJUSTMENT_SMFNAME);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public RefundAndAdjustmentDTO getRefundAndAdjustmentDetailsByReferenceNo(final String refNumber, final Long orgId, final Long locId) {
        // refNumber Pattern is : CCN Number/csId/raId
        String[] data = refNumber.split(MainetConstants.WINDOWS_SLASH);
        Long raId = Long.valueOf(data[2].toString());
        String ccnNo = data[0].toString();
        RefundAndAdjustmentDTO refundAndAdjustmentDTO = new RefundAndAdjustmentDTO();
        refundAndAdjustmentDTO = getOutStandingBillDetails(ccnNo, orgId, locId);

        TbWtRefundDepositEntity refundAndAdjustmentEntity = refundAndAdjustmentRepository.getRefundAdjustmentDetailsById(raId);
        if (refundAndAdjustmentEntity != null) {
            BeanUtils.copyProperties(refundAndAdjustmentEntity, refundAndAdjustmentDTO);
            refundAndAdjustmentDTO.setRefNumber(refNumber);
            refundAndAdjustmentDTO = getAllRemarksFromWorkFlow(refundAndAdjustmentDTO);
        }
        return refundAndAdjustmentDTO;
    }

    @Transactional(readOnly = true)
    private RefundAndAdjustmentDTO getAllRemarksFromWorkFlow(RefundAndAdjustmentDTO refundAndAdjustmentDTO) {
        List<Object[]> remarks = forfeitureAdjustmentRepository.getAllCommentsFromWorkFlowByRefNo(refundAndAdjustmentDTO.getRefNumber());
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (data[0].toString().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)) {
                    refundAndAdjustmentDTO.getRemarksAEWW().add(data[1].toString());
                } else if (data[0].toString().equals(MainetConstants.WorkFlow.Decision.REJECTED) || data[0].toString().equals(MainetConstants.WorkFlow.Decision.SEND_BACK) || data[0].toString().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                    refundAndAdjustmentDTO.getRemarksAO().add(data[1].toString());
                }
            }
        }
        return refundAndAdjustmentDTO;
    }

    @Override
    @Transactional
    public boolean saveDecision(final String desgName, final Long orgId, final Employee emp, WorkflowTaskAction workFlowActionDto, RefundAndAdjustmentDTO refundAndAdjustmentDTO) {
        ServiceMaster sm = serviceMasterService.getServiceMasterByShortCode(MainetConstants.Water.REFUND_AND_ADJUSTMENT_SHORT_CODE, orgId);
        String decision = null;
        String isBillAdjustment = MainetConstants.FlagN;
        String isBillRefund = MainetConstants.FlagN;
        boolean isExcessAmntAdded = false;
        refundAndAdjustmentDTO.getTaxIdAmountMap().clear();
        refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getAdvancedTaxId(), new BigDecimal("0"));
        refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getSecDeptTaxId(), new BigDecimal("0"));
        refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getTempDeptTaxId(), new BigDecimal("0"));       
       
        // Refund & Adjustment Only Approved & Rejected BY AOU51
        //String approvalAuthority = ApplicationSession.getInstance().getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_APPROVAL_AUTHORITY);
        if (desgName != null && /*desgName.equals(approvalAuthority) &&*/ workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED) ) {
            decision = MainetConstants.Water.APPROVAL_STATUS_APPROVED;            
            if (refundAndAdjustmentDTO.getAdjustmntAmnt().compareTo(new BigDecimal("0")) != 0) {
                updateBillAdjustment(refundAndAdjustmentDTO, orgId, emp.getEmpId(), refundAndAdjustmentDTO.getLocId(), workFlowActionDto.getComments());
                isBillAdjustment = MainetConstants.FlagY;
                isExcessAmntAdded = true;
            }
            if (refundAndAdjustmentDTO.getRefundAmnt().compareTo(new BigDecimal("0")) != 0  && !MainetConstants.FlagA.equals(refundAndAdjustmentDTO.getAdjustmentOnly())) {
                if(!isExcessAmntAdded) {
                refundAndAdjustmentDTO.setExcessAmnt(refundAndAdjustmentDTO.getExcessAmnt().add(refundAndAdjustmentDTO.getAdvanceAmnt()));
                }
                saveRefundDepositRef(refundAndAdjustmentDTO, workFlowActionDto.getEmpId(), refundAndAdjustmentDTO.getLocId(), workFlowActionDto.getComments());
                isBillRefund = MainetConstants.FlagY;
            }
            updateDepositFlag(refundAndAdjustmentDTO, isBillRefund, isBillAdjustment, orgId, emp.getEmpId());
        } else if (desgName != null && /*desgName.equals(approvalAuthority) &&*/ workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
            decision = MainetConstants.Water.APPROVAL_STATUS_REJECT;
        } else {
            decision = MainetConstants.Water.APPROVAL_STATUS_PENDING;
        }

        updateApprovalStatus(refundAndAdjustmentDTO, workFlowActionDto.getEmpId(), decision, workFlowActionDto.getComments(), isBillRefund, isBillAdjustment);
        iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
        return true;
    }

    @Transactional
    private void updateDepositFlag(RefundAndAdjustmentDTO refundAndAdjustmentDTO, final String refundFlag, final String AdjustmentFlag, final Long orgId, final Long empId) {
        BigDecimal adjustedExcessAmnt = new BigDecimal("0");
        BigDecimal advancedAdjAmount = refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getAdvancedTaxId());
        if(advancedAdjAmount.compareTo(refundAndAdjustmentDTO.getOrgExcessAmnt())>0) {
            advancedAdjAmount=advancedAdjAmount.subtract(refundAndAdjustmentDTO.getOrgExcessAmnt()); 
            adjustedExcessAmnt=refundAndAdjustmentDTO.getOrgExcessAmnt();
        }else {            
            adjustedExcessAmnt = advancedAdjAmount;
            advancedAdjAmount=new BigDecimal("0");
        }
        if (refundAndAdjustmentDTO.getCcnStatus().endsWith(MainetConstants.Water.CCN_STATUS_CX)) {
            List<Long> billList = refundAndAdjustmentDTO.getSuppBillIdList().stream().collect(Collectors.toList());
            if(billList!=null && !billList.isEmpty()) {         
                BigDecimal secDepAdjAmount = refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getSecDeptTaxId());
                BigDecimal tempDepAdjAmount = refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getTempDeptTaxId());                
                
                List<ReceivableDemandEntryDTO> billDtoList= receivableDemandEntryService.getSupplimentaryBillListByBillIds(billList, orgId);
                for(ReceivableDemandEntryDTO dto :billDtoList) {
                    for(ReceivableDemandEntryDetailsDTO detailDto:dto.getRcvblDemandList()) {
                        if(detailDto.getTaxId().equals(refundAndAdjustmentDTO.getAdvancedTaxId())) {                            
                            if (detailDto.getBalancePayDetAmount() != null) {//adjusted payment not adjusted
                                BigDecimal adjustableAmount = detailDto.getBillDetailsAmount().subtract(detailDto.getBalancePayDetAmount());
                                if (detailDto.getBillDetailsAmount().compareTo(detailDto.getBalancePayDetAmount()) > 0) {
                                    if (adjustableAmount.compareTo(advancedAdjAmount) >= 0) {
                                        detailDto.setBalancePayDetAmount(detailDto.getBalancePayDetAmount().add(advancedAdjAmount));
                                        advancedAdjAmount = new BigDecimal("0");
                                        setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                    } else {
                                        advancedAdjAmount = advancedAdjAmount.subtract(adjustableAmount);
                                        detailDto.setBalancePayDetAmount(detailDto.getBalancePayDetAmount().add(adjustableAmount));
                                        setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                    }
                                }
                            }else {
                                if (detailDto.getBillDetailsAmount().compareTo(advancedAdjAmount) >= 0) {
                                    detailDto.setBalancePayDetAmount(advancedAdjAmount);
                                    advancedAdjAmount = new BigDecimal("0");
                                    setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                }else {
                                    advancedAdjAmount = advancedAdjAmount.subtract(detailDto.getBillDetailsAmount());
                                    detailDto.setBalancePayDetAmount(detailDto.getBillDetailsAmount());
                                    setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                }
                            }
                        }
                        if(detailDto.getTaxId().equals(refundAndAdjustmentDTO.getSecDeptTaxId())) {
                            
                            if (detailDto.getBalancePayDetAmount() != null) {//adjusted payment not adjusted
                                BigDecimal adjustableAmount = detailDto.getBillDetailsAmount().subtract(detailDto.getBalancePayDetAmount());
                                if (detailDto.getBillDetailsAmount().compareTo(detailDto.getBalancePayDetAmount()) > 0) {
                                    if (adjustableAmount.compareTo(secDepAdjAmount) >= 0) {
                                        detailDto.setBalancePayDetAmount(detailDto.getBalancePayDetAmount().add(secDepAdjAmount));
                                        secDepAdjAmount = new BigDecimal("0");
                                        setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                    } else {
                                        secDepAdjAmount = secDepAdjAmount.subtract(adjustableAmount);
                                        detailDto.setBalancePayDetAmount(detailDto.getBalancePayDetAmount().add(adjustableAmount));
                                        setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                    }
                                }
                            }else {
                                if (detailDto.getBillDetailsAmount().compareTo(secDepAdjAmount) >= 0) {
                                    detailDto.setBalancePayDetAmount(secDepAdjAmount);
                                    secDepAdjAmount = new BigDecimal("0");
                                    setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                }else {
                                    secDepAdjAmount = secDepAdjAmount.subtract(detailDto.getBillDetailsAmount());
                                    detailDto.setBalancePayDetAmount(detailDto.getBillDetailsAmount());
                                    setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                }
                            }
                        
                            
                        }
                        if(detailDto.getTaxId().equals(refundAndAdjustmentDTO.getTempDeptTaxId())) {

                            
                            if (detailDto.getBalancePayDetAmount() != null) {//adjusted payment not adjusted
                                BigDecimal adjustableAmount = detailDto.getBillDetailsAmount().subtract(detailDto.getBalancePayDetAmount());
                                if (detailDto.getBillDetailsAmount().compareTo(detailDto.getBalancePayDetAmount()) > 0) {
                                    if (adjustableAmount.compareTo(tempDepAdjAmount) >= 0) {
                                        detailDto.setBalancePayDetAmount(detailDto.getBalancePayDetAmount().add(tempDepAdjAmount));
                                        tempDepAdjAmount = new BigDecimal("0");
                                        setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                    } else {
                                        tempDepAdjAmount = tempDepAdjAmount.subtract(adjustableAmount);
                                        detailDto.setBalancePayDetAmount(detailDto.getBalancePayDetAmount().add(adjustableAmount));
                                        setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                    }
                                }
                            }else {
                                if (detailDto.getBillDetailsAmount().compareTo(tempDepAdjAmount) >= 0) {
                                    detailDto.setBalancePayDetAmount(tempDepAdjAmount);
                                    tempDepAdjAmount = new BigDecimal("0");
                                    setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                }else {
                                    tempDepAdjAmount = tempDepAdjAmount.subtract(detailDto.getBillDetailsAmount());
                                    detailDto.setBalancePayDetAmount(detailDto.getBillDetailsAmount());
                                    setRefundAdjustmentFlag(refundFlag, AdjustmentFlag, detailDto,empId);
                                }
                            }
                        
                            
                        
                        }
                    }
                    dto.setUpdatedBy(empId);
                    dto.setUpdatedDate(new Date());
                }
                
            //receivableDemandEntryService.updateDepositRefundAdjustmentFlag(billList, refundFlag, AdjustmentFlag);
                receivableDemandEntryService.updateReceivableDemandEntryList(billDtoList);
            }
        }
        
        if (/*refundAndAdjustmentDTO.getRefundAmnt().compareTo(new BigDecimal("0")) != 0 && */adjustedExcessAmnt.compareTo(new BigDecimal("0")) != 0 ) {
            billPaymentService.updateAdvPaymentForRefundorReverseReceipt(orgId, adjustedExcessAmnt.doubleValue(), refundAndAdjustmentDTO.getCsId().toString(), empId, MainetConstants.REFUND_FLAG, refundAndAdjustmentDTO.getLgIpMacUpd());
        }
    }

    private void setRefundAdjustmentFlag(final String refundFlag, final String AdjustmentFlag,
            ReceivableDemandEntryDetailsDTO detailDto,Long empId) {
        detailDto.setIsAdjust(AdjustmentFlag);
        detailDto.setIsRefund(refundFlag);
        detailDto.setUpdatedBy(empId);
        detailDto.setUpdatedDate(new Date());
    }

    @Transactional
    private void saveRefundDepositRef(RefundAndAdjustmentDTO refundAndAdjustmentDTO, final Long empId, final Long locId, final String remark) {
        TbWtRefundDepositRef entity = new TbWtRefundDepositRef();
        refundAndAdjustmentDTO.setCreatedAt(locId);
        refundAndAdjustmentDTO.setCreatedBy(empId);
        refundAndAdjustmentDTO.setCreatedDate(new Date());
        refundAndAdjustmentDTO.setUpdatedAt(locId);
        refundAndAdjustmentDTO.setUpdatedBy(empId);
        refundAndAdjustmentDTO.setUpdatedDate(refundAndAdjustmentDTO.getCreatedDate());
        refundAndAdjustmentDTO.setAoRemark(remark);
        refundAndAdjustmentDTO.setIsApproved(MainetConstants.FlagY);
        BeanUtils.copyProperties(refundAndAdjustmentDTO, entity); 
        /*BigDecimal excessAmount = new BigDecimal("0");
        BigDecimal securityAmount = new BigDecimal("0");
        Long advancedTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL, MainetConstants.Water.ADVANCE_EXCESS_PAYMENT, MainetConstants.Water.ADVANCE);
        for (Long taxId : refundAndAdjustmentDTO.getTaxIdAmountMap().keySet()) {    // Issue #107705
            if(taxId.equals(advancedTaxId) || taxId.equals(0L)advAmount from excess table) {
                excessAmount = excessAmount.add((BigDecimal)refundAndAdjustmentDTO.getTaxIdAmountMap().get(taxId));
            }else {
                securityAmount = securityAmount.add(refundAndAdjustmentDTO.getTaxIdAmountMap().get(taxId));
            }            
        }
        //Defect. #127055 
        if(refundAndAdjustmentDTO.getAdjustmntAmnt()!=null && excessAmount.compareTo(refundAndAdjustmentDTO.getAdjustmntAmnt())>0) {
            excessAmount = excessAmount.subtract(refundAndAdjustmentDTO.getAdjustmntAmnt());
            refundAndAdjustmentDTO.setAdjustmntAmnt(new BigDecimal("0"));
        }else {            
            refundAndAdjustmentDTO.setAdjustmntAmnt(refundAndAdjustmentDTO.getAdjustmntAmnt().subtract(excessAmount));
            excessAmount=new BigDecimal("0");
        }
        if(refundAndAdjustmentDTO.getAdjustmntAmnt()!=null && securityAmount.compareTo(refundAndAdjustmentDTO.getAdjustmntAmnt())>0) {
            securityAmount = securityAmount.subtract(refundAndAdjustmentDTO.getAdjustmntAmnt());
            refundAndAdjustmentDTO.setAdjustmntAmnt(new BigDecimal("0"));
        }else {            
            refundAndAdjustmentDTO.setAdjustmntAmnt(refundAndAdjustmentDTO.getAdjustmntAmnt().subtract(securityAmount));
            securityAmount=new BigDecimal("0");
        }*/
        entity.setExcessAmnt(refundAndAdjustmentDTO.getExcessAmnt());
        entity.setRefundAmnt(refundAndAdjustmentDTO.getTempDepAmnt());
        entity.setSecDepAmnt(refundAndAdjustmentDTO.getSecDepAmnt());
        entity = refundDepositReferanceRepository.save(entity);
        
        //refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().put("advanceDeposite", (refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("advanceDeposite")==null?new BigDecimal("0"):refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("advanceDeposite").add(entity.getExcessAmnt())));
        //refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().put("tempDeposite", (refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("tempDeposite")==null?new BigDecimal("0"):refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("tempDeposite").add(entity.getRefundAmnt())));
        //refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().put("secDeposite",(refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("secDeposite")==null?new BigDecimal("0"):refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("secDeposite").add(entity.getSecDepAmnt())));
        refundAndAdjustmentDTO.setExcessAmnt(new BigDecimal("0"));
        refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getAdvancedTaxId(), refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getAdvancedTaxId()).add(entity.getExcessAmnt()));
        refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getSecDeptTaxId(), refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getSecDeptTaxId()).add(entity.getSecDepAmnt()));
        refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getTempDeptTaxId(), refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getTempDeptTaxId()).add(entity.getRefundAmnt()));
        
    }

    @Transactional
    private void updateApprovalStatus(RefundAndAdjustmentDTO refundAndAdjustmentDTO, final Long empId, final String appovalStatus, final String remark, final String refundFlag, final String AdjustmentFlag) {
        refundAndAdjustmentRepository.updateApprovalStatus(refundAndAdjustmentDTO.getRaId(), empId, appovalStatus, new Date(), refundAndAdjustmentDTO.getLocId(), remark, refundFlag, AdjustmentFlag);
    }

    @Transactional
    private void updateBillAdjustment(RefundAndAdjustmentDTO refundAndAdjustmentDTO, final Long orgId, final Long empId, final Long locId, final String remark) {
        List<TbBillMas> billMastList = billMasterService.getBillMasterListByUniqueIdentifier(refundAndAdjustmentDTO.getCsId(), orgId);
        Collections.sort(billMastList, (o1, o2) -> o1.getBmBilldt().compareTo(o2.getBmBilldt()));
        if (!billMastList.isEmpty()) {
            List<BillReceiptPostingDTO> billDtos = billPaymentService.updateBillMasterAmountPaid(refundAndAdjustmentDTO.getCsId().toString(), refundAndAdjustmentDTO.getAdjustmntAmnt().doubleValue(), orgId, empId, refundAndAdjustmentDTO.getLgIpMacUpd(), billMastList);
            if (!billDtos.isEmpty()) {
                saveBillRefundAdjustment(refundAndAdjustmentDTO, billDtos, empId, locId, remark);
            }
        }
    }

    @Transactional
    private void saveBillRefundAdjustment(RefundAndAdjustmentDTO refundAndAdjustmentDTO, List<BillReceiptPostingDTO> billDtos, final Long empId, final Long locId, final String remark) {
        TbWtRefundDepositAdjustmentEntity depositAdjustmntEntity = null;

        Map<Long, List<BillReceiptPostingDTO>> billMap = billDtos.stream().collect(Collectors.groupingBy(BillReceiptPostingDTO::getBillMasId));

        Long addChargeTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL, MainetConstants.Water.INTEREST_SHORT_CODE, MainetConstants.Water.MONTHLY_SHORT_CODE);
        Long meterRentTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL, MainetConstants.Water.METER_RENT_SHORT_CODE, MainetConstants.Water.METER_RENT_SHORT_CODE);
        Long waterTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL, MainetConstants.Water.DEMAND_SHORT_CODE, MainetConstants.NewWaterServiceConstants.WATER_CHARGES);
        Long sewarageTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL, MainetConstants.Water.DEMAND_SHORT_CODE, MainetConstants.Water.SEWRAGE_CHARGE_SHORT_CODE);
        Long surChargeTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL, MainetConstants.Water.SURCHARGE, MainetConstants.Water.MONTHLY);

        refundAndAdjustmentDTO.setExcessAmnt(refundAndAdjustmentDTO.getExcessAmnt().add(refundAndAdjustmentDTO.getAdvanceAmnt()));//suming advanced and excess amount
        for (Long billId : billMap.keySet()) {
            List<BillReceiptPostingDTO> billDetails = billMap.get(billId);
            TbWtRefundDepositAdjustmentDetailDTO dto = new TbWtRefundDepositAdjustmentDetailDTO();
            depositAdjustmntEntity = new TbWtRefundDepositAdjustmentEntity();
            BeanUtils.copyProperties(refundAndAdjustmentDTO, dto);
            for (BillReceiptPostingDTO billDto : billDetails) {
                if (billDto.getTaxId() != null && billDto.getTaxId().equals(addChargeTaxId)) {
                    dto.setAddChargeAmnt(BigDecimal.valueOf(billDto.getTaxAmount()));
                }
                if (billDto.getTaxId() != null && billDto.getTaxId().equals(meterRentTaxId)) {
                    dto.setMenterRentAmnt(BigDecimal.valueOf(billDto.getTaxAmount()));
                }
                if (billDto.getTaxId() != null && billDto.getTaxId().equals(waterTaxId)) {
                    dto.setWaterChargeAmnt(BigDecimal.valueOf(billDto.getTaxAmount()));
                }
                if (billDto.getTaxId() != null && billDto.getTaxId().equals(sewarageTaxId)) {
                    dto.setSewChargeAmnt(BigDecimal.valueOf(billDto.getTaxAmount()));
                }
                if (billDto.getTaxId() != null && billDto.getTaxId().equals(surChargeTaxId)) {
                    dto.setSurChargeAmnt(BigDecimal.valueOf(billDto.getTaxAmount()));
                }
                dto.setBillId(billDto.getBillMasId());
            }
            dto.setTotalAdjustmntAmnt(dto.getAddChargeAmnt().add(dto.getMenterRentAmnt().add(dto.getSewChargeAmnt().add(dto.getWaterChargeAmnt().add(dto.getSurChargeAmnt())))));
            dto.setTotalAdjustmntBalAmnt(dto.getTotalAdjustmntAmnt());
            
            
            //refundAndAdjustmentDTO - actual amount
            //dto- adjusted amount per bill
            
            //advanced deposite
            if(refundAndAdjustmentDTO.getExcessAmnt()!=null && refundAndAdjustmentDTO.getExcessAmnt().compareTo(dto.getTotalAdjustmntBalAmnt())>0) {
                refundAndAdjustmentDTO.setExcessAmnt(refundAndAdjustmentDTO.getExcessAmnt().subtract(dto.getTotalAdjustmntBalAmnt()));
                dto.setAdvanceAdjustmntAmnt(dto.getTotalAdjustmntBalAmnt());
                dto.setTotalAdjustmntBalAmnt(new BigDecimal("0"));
            }else {                
                dto.setAdvanceAdjustmntAmnt(refundAndAdjustmentDTO.getExcessAmnt());
                dto.setTotalAdjustmntBalAmnt(dto.getTotalAdjustmntBalAmnt().subtract(refundAndAdjustmentDTO.getExcessAmnt()));
                refundAndAdjustmentDTO.setExcessAmnt(new BigDecimal("0"));
            }
            
            //temp deposite
            if(refundAndAdjustmentDTO.getTempDepAmnt()!=null && refundAndAdjustmentDTO.getTempDepAmnt().compareTo(dto.getTotalAdjustmntBalAmnt())>0) {
                refundAndAdjustmentDTO.setTempDepAmnt(refundAndAdjustmentDTO.getTempDepAmnt().subtract(dto.getTotalAdjustmntBalAmnt()));
                dto.setTempDepAdjustmntAmnt(dto.getTotalAdjustmntBalAmnt());
                dto.setTotalAdjustmntBalAmnt(new BigDecimal("0"));
            }else {                
                dto.setTempDepAdjustmntAmnt(refundAndAdjustmentDTO.getTempDepAmnt());
                dto.setTotalAdjustmntBalAmnt(dto.getTotalAdjustmntBalAmnt().subtract(refundAndAdjustmentDTO.getTempDepAmnt()));
                refundAndAdjustmentDTO.setTempDepAmnt(new BigDecimal("0"));
            }
            
            //security deposite
            if(refundAndAdjustmentDTO.getSecDepAmnt()!=null && refundAndAdjustmentDTO.getSecDepAmnt().compareTo(dto.getTotalAdjustmntBalAmnt())>0) {
                refundAndAdjustmentDTO.setSecDepAmnt(refundAndAdjustmentDTO.getSecDepAmnt().subtract(dto.getTotalAdjustmntBalAmnt()));
                dto.setSecDepAdjustmntAmnt(dto.getTotalAdjustmntBalAmnt());
                dto.setTotalAdjustmntBalAmnt(new BigDecimal("0"));
            }else {                
                dto.setSecDepAdjustmntAmnt(refundAndAdjustmentDTO.getSecDepAmnt());
                dto.setTotalAdjustmntBalAmnt(dto.getTotalAdjustmntBalAmnt().subtract(refundAndAdjustmentDTO.getSecDepAmnt()));
                refundAndAdjustmentDTO.setSecDepAmnt(new BigDecimal("0"));
            }
            //refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().put("advanceDeposite", (refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("advanceDeposite")==null?new BigDecimal("0"):refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("advanceDeposite").add(dto.getAdvanceAdjustmntAmnt())));
            //refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().put("tempDeposite", (refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("tempDeposite")==null?new BigDecimal("0"):refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("tempDeposite").add(dto.getTempDepAdjustmntAmnt())));
            //refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().put("secDeposite",(refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("secDeposite")==null?new BigDecimal("0"):refundAndAdjustmentDTO.getTaxNameAdjstedAmountMap().get("secDeposite").add(dto.getSecDepAdjustmntAmnt())));
            
            refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getAdvancedTaxId(), refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getAdvancedTaxId()).add(dto.getAdvanceAdjustmntAmnt()));
            refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getSecDeptTaxId(), refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getSecDeptTaxId()).add(dto.getSecDepAdjustmntAmnt()));
            refundAndAdjustmentDTO.getTaxIdAmountMap().put(refundAndAdjustmentDTO.getTempDeptTaxId(), refundAndAdjustmentDTO.getTaxIdAmountMap().get(refundAndAdjustmentDTO.getTempDeptTaxId()).add(dto.getTempDepAdjustmntAmnt()));
            
            dto.setCreatedAt(locId);
            dto.setCreatedBy(empId);
            dto.setCreatedDate(new Date());
            dto.setUpdatedAt(locId);
            dto.setUpdatedBy(empId);
            dto.setUpdatedDate(dto.getCreatedDate());
            dto.setAoRemark(remark);
            BeanUtils.copyProperties(dto, depositAdjustmntEntity);
            refundDepositAdjustmentRepository.save(depositAdjustmntEntity);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isRefundAdjustmentApprovalPendingOfCCN(final String ccnNo) {
        boolean status = false;
        TbWtRefundDepositEntity refundAndAdjustmentEntity = refundAndAdjustmentRepository.isRefundAdjustmentApprovalPendingOfCCN(ccnNo);
        if (refundAndAdjustmentEntity != null) {
            status = true;
        }
        return status;
    }

}
