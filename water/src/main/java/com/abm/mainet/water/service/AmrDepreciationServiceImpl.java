package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.SystemModuleFunction;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.SysmodfunctionService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.AmrDepreciationEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.AmrDepreciationDTO;
import com.abm.mainet.water.repository.AmrDepreciationRepository;
import com.abm.mainet.water.repository.ForfeitureTransactionRepository;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;

@Service
public class AmrDepreciationServiceImpl implements AmrDepreciationService {

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private NewWaterRepository waterRepository;

    @Autowired
    private HelpDeskRepository helpDeskRepository;

    @Autowired
    private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;

    @Autowired
    private AmrDepreciationRepository amrDepreciationRepository;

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
    private SysmodfunctionService sysModfunctionService;
    
    @Autowired
    private ISMSAndEmailService ismsAndEmailService;

    @Autowired
    private ILocationMasService locationMasService;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Override
    public AmrDepreciationDTO getMeterDetails(AmrDepreciationDTO amrDepreciationDto) {
        Long meterId = 0l;
        if (amrDepreciationDto.getDepreciationMode().equals("NEW")) {
            TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoBNyCcn(amrDepreciationDto.getCsCcn(),amrDepreciationDto.getLocId());
            if (csmrInfo != null) {
                meterId = csmrInfo.getCsMeterId();
                amrDepreciationDto.setLocId(csmrInfo.getLocId());
                amrDepreciationDto.setCsDate(csmrInfo.getCsDate());
                List<Object[]> lastestMeterReading = tbWtBillMasJpaRepository.fetchLatestMeterReadingByCnn(
                        amrDepreciationDto.getCsCcn(),
                        amrDepreciationDto.getOrgId()); // latest MeterSatus.

                if (lastestMeterReading != null && !lastestMeterReading.isEmpty()) {
                    Object[] data = lastestMeterReading.get(0);
                    amrDepreciationDto.setLatestmtrStatus(Long.parseLong(data[4].toString()));
                }

                TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfo.getCsMeterId(), csmrInfo.getOrgId());
                if (mtrDetails != null) {
                    amrDepreciationDto.setMtrMake(Long.valueOf(mtrDetails.getMmMtrmake()));
                    amrDepreciationDto.setMtrOwnrship(mtrDetails.getMmOwnership());
                    amrDepreciationDto.setMtrSize(mtrDetails.getMmMeterSizeId());
                    amrDepreciationDto.setMeterNo(mtrDetails.getMmMtrno());

                }
            }
        } else {
            if (amrDepreciationDto.getMtrMake() != null && amrDepreciationDto.getMtrOwnrship() != null
                    && amrDepreciationDto.getMeterNo() != null) {
                List<Object[]> ccnData = amrDepreciationRepository.getLatestCcnDetails(amrDepreciationDto.getMtrMake(),
                        amrDepreciationDto.getMeterNo(), amrDepreciationDto.getMtrOwnrship(), amrDepreciationDto.getOrgId(),amrDepreciationDto.getLocId());

                if (ccnData != null && !ccnData.isEmpty()) {
                    Object[] data = ccnData.get(0);

                    amrDepreciationDto.setMtrSize(Long.parseLong(data[3].toString()));
                    amrDepreciationDto.setLatestmtrStatus(Long.parseLong(data[1].toString()));
                    amrDepreciationDto.setCsCcn(data[2].toString());
                    meterId = Long.parseLong(data[4].toString());
                    amrDepreciationDto.setLocId(Long.valueOf(data[5].toString()));
                    amrDepreciationDto.setCsDate((Date)data[6]);
                }
            }
        }
        Object installedDateData = helpDeskRepository.getMeterInstallationDateByMeterId(meterId);
        amrDepreciationDto.setMtrInstallationDate((Date) installedDateData);

        return amrDepreciationDto;
    }
    
    @Override
	public AmrDepreciationDTO getMeterHistoryDetails(AmrDepreciationDTO amrDepreciationDto) {
		List<Object[]> meterHistory = amrDepreciationRepository.getMeterHistory(amrDepreciationDto.getMeterNo());
		if (meterHistory != null) {
			Object[] previousHistory = meterHistory.get(0);
			Date previousMeterDate = (Date) previousHistory[1];
			amrDepreciationDto.setPreviousMeterDate(previousMeterDate);
			amrDepreciationDto.setMeterHistory(meterHistory);
		}
		return amrDepreciationDto;
	}

    @Override
    public AmrDepreciationDTO saveAmrDepreciationDetails(AmrDepreciationDTO amrDepreciationDto) {
        AmrDepreciationEntity entity = new AmrDepreciationEntity();
        BeanUtils.copyProperties(amrDepreciationDto, entity);
        entity = amrDepreciationRepository.save(entity);
        amrDepreciationDto.setAmrDepId(entity.getAmrDepId());
        initiateWorkFlowForFreeService(amrDepreciationDto);
        return amrDepreciationDto;

    }

    @Transactional
    private void initiateWorkFlowForFreeService(AmrDepreciationDTO requestDTO) {
        boolean checklist = false;
        ApplicantDetailDTO applicant = new ApplicantDetailDTO();
        ApplicationMetadata applicationData = new ApplicationMetadata();
        TaskAssignment requesterTaskAssignment = new TaskAssignment();
        // refNumber Pattern is : CCN Number/csId/raId
        String refNumber = requestDTO.getCsCcn() + MainetConstants.WINDOWS_SLASH + requestDTO.getMeterNo()
                + MainetConstants.WINDOWS_SLASH + requestDTO.getAmrDepId();
        requestDTO.setRefNo(refNumber);
        applicationData.setReferenceId(refNumber);
        applicationData.setIsCheckListApplicable(checklist);
        Long serviceId = serviceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.AMR_DEPRECIATION,
                requestDTO.getOrgId());
        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        applicationData.setOrgId(requestDTO.getOrgId());
        applicant.setServiceId(serviceId);
        applicant.setDepartmentId(deptId);
        applicant.setUserId(requestDTO.getCreatedBy());

        LocOperationWZMappingDto operWZDto = locationMasService.findOperLocationAndDeptId(requestDTO.getLocId(),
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
        initiateWorkflowfreeService(applicationData, applicant, requesterTaskAssignment, requestDTO.getRemark());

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
        assignment.setUrl(MainetConstants.Water.AMR_DEPRECIATION_URL);
        List<SystemModuleFunction> sysModList = sysModfunctionService.findBySmfaction(MainetConstants.Water.AMR_DEPRECIATION_URL,
                MainetConstants.Water.AMR_DEPRECIATION_SMFNAME);
        if (!sysModList.isEmpty()) {
            assignment.setServiceEventId(sysModList.get(0).getSmfid());
        } else {
            throw new FrameworkException(
                    "Exception while fetching sysmod function For :" + MainetConstants.Water.AMR_DEPRECIATION_SMFNAME);
        }
        return assignment;
    }

    @Transactional
    private void initiateWorkflowfreeService(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto,
            TaskAssignment requesterTaskAssignment, final String Comment) {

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
                String code = CommonMasterUtility.getNonHierarchicalLookUpObject(mas.getWorkflowMode(), mas.getOrganisation())
                        .getLookUpCode();
                if (code.equals(MainetConstants.Water.AUTO_ESCLATE_MODE)) {
                    autoescalate = true;
                }
                applicationData.setWorkflowId(mas.getWfId());
            } else {
                throw new FrameworkException(
                        "Exception while finding Workfflow For :" + MainetConstants.Water.AMR_DEPRECIATION_SMFNAME);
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
            throw new FrameworkException(
                    "Exception while finding Process Name For :" + MainetConstants.Water.AMR_DEPRECIATION_SMFNAME);
        }
    }

    @Override
    @Transactional(readOnly=true)
    public AmrDepreciationDTO getAmrDepreceiationDetailsByReferenceNo(String refNumber, Long orgId, Long locId) {
        // refNumber Pattern is : CCN Number/meterId/amrId
        String[] data = refNumber.split(MainetConstants.WINDOWS_SLASH);
        Long amrId = Long.valueOf(data[2].toString());
        AmrDepreciationDTO amrDepreciationDTO = new AmrDepreciationDTO();
        AmrDepreciationEntity amrDepreciationEntity = amrDepreciationRepository.getByAmrDepId(amrId);
        if (amrDepreciationEntity != null) {
            BeanUtils.copyProperties(amrDepreciationEntity, amrDepreciationDTO);
        }
        return amrDepreciationDTO;
    }

    @Override
    @Transactional
    public AmrDepreciationDTO saveDecision(Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto, AmrDepreciationDTO amrDepreciationDto,String taskUrl) {
        ServiceMaster sm = serviceMasterService
                .getServiceMasterByShortCode(MainetConstants.WaterServiceShortCode.AMR_DEPRECIATION, orgId);

        if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED) && "AEWW".equals(emp.getDesignation().getDsgshortname()) /*&& "amrDepreciation1.html".equals(taskUrl)*/) {
            AmrDepreciationEntity amrDepreciationEntity = new AmrDepreciationEntity();
            BeanUtils.copyProperties(amrDepreciationDto, amrDepreciationEntity);
            amrDepreciationRepository.save(amrDepreciationEntity);
            
            Organisation org = new Organisation();
            org.setOrgid(orgId);
            Date todayDate = new Date();
            TbWtCsmrInfoEntity csmrEntity = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(amrDepreciationDto.getCsCcn());
            ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
            receivableDemandEntryDto.setOrgid(orgId);
            receivableDemandEntryDto.setDeptId(sm.getTbDepartment().getDpDeptid());
            receivableDemandEntryDto.setCreatedBy(emp.getEmpId());
            receivableDemandEntryDto.setCreatedDate(todayDate);
            receivableDemandEntryDto.setLgIpMac(emp.getEmppiservername());
            receivableDemandEntryDto.setBilligDate(todayDate);
            receivableDemandEntryDto.setNewCust(false);
            receivableDemandEntryDto.setServiceId(sm.getSmServiceId());
            receivableDemandEntryDto.setRefNumber(csmrEntity.getCsIdn().toString());
            receivableDemandEntryDto.setBillDate(todayDate);
            receivableDemandEntryDto.setBillPostingDate(todayDate);
            receivableDemandEntryDto.setRefFlag(MainetConstants.FlagM);// supplementry bill for Dishonor (D flag)

            ReceivableDemandEntryDetailsDTO recDetDto = new ReceivableDemandEntryDetailsDTO();
            Long applicableAtId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
                            PrefixConstants.LookUp.CHARGE_MASTER_CAA, org)
                    .getLookUpId();
            Long checkDisTaxCat1 = CommonMasterUtility
                    .getHieLookupByLookupCode(MainetConstants.AMR_DEPRECIATION.SUPPLEMENTARY_REVENUE,
                            PrefixConstants.LookUpPrefix.TAC, 1,
                            orgId)
                    .getLookUpId();
            Long checkDisTaxCat2 = 0l;
            if (MainetConstants.AMR_DEPRECIATION.STOLEN.equals(amrDepreciationDto.getDepreciationReason())) {
                checkDisTaxCat2 = CommonMasterUtility.getHieLookupByLookupCode(MainetConstants.AMR_DEPRECIATION.STOLEN_CHARGES,
                                PrefixConstants.LookUpPrefix.TAC, 2, orgId)
                        .getLookUpId();
            } else {
                checkDisTaxCat2 = CommonMasterUtility.getHieLookupByLookupCode(MainetConstants.AMR_DEPRECIATION.DAMAGE_CHARGES,
                                PrefixConstants.LookUpPrefix.TAC, 2, orgId)
                        .getLookUpId();
            }
            Long checkDisTaxId = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxId(
                    applicableAtId, orgId,receivableDemandEntryDto.getDeptId(), checkDisTaxCat1, checkDisTaxCat2);
            recDetDto.setTaxId(checkDisTaxId);
            recDetDto.setPaidBillDetAmount(new BigDecimal("0"));
            recDetDto.setOrgid(orgId);
            recDetDto.setCreatedBy(emp.getEmpId());
            recDetDto.setCreatedDate(todayDate);
            recDetDto.setIsDeleted(MainetConstants.FlagN);
            recDetDto.setBillDetailsAmount(BigDecimal.valueOf(amrDepreciationDto.getDepreciationCost()));
            receivableDemandEntryDto.getRcvblDemandList().add(recDetDto);            
            receivableDemandEntryDto.setBillAmount(BigDecimal.valueOf(amrDepreciationDto.getDepreciationCost()));
            final ReceivableDemandEntryDTO bill = receivableDemandEntryService.saveReceivableDemandEntry(receivableDemandEntryDto);
            
            //if supplementary bill payment required to be part of workflow
        /*    List<LoiDetail> loiDetails = new ArrayList<>(0);
            LoiDetail loi = new LoiDetail();            
            loi.setLoiPaymentApplicable(true);
            loi.setLoiNumber(workFlowActionDto.getReferenceId());
            loiDetails.add(loi);
            workFlowActionDto.setLoiDetails(loiDetails);*/
            if (csmrEntity.getAddress() != null) {
                if (csmrEntity.getAddress().getCsPhoneNo() != null)
                    amrDepreciationDto.setCsMobNo(csmrEntity.getAddress().getCsPhoneNo().toString());
                amrDepreciationDto.setCsEmailId(csmrEntity.getAddress().getCsEmailId());
            }
            amrDepreciationDto.setCsName(csmrEntity.getCsName() + MainetConstants.WHITE_SPACE + csmrEntity.getCsLname());
            if(bill!=null) {
            amrDepreciationDto.setBillNo(bill.getBillNo());
            amrDepreciationDto.setBillId(String.valueOf(bill.getBillId()));
            }
           
          /* new Thread(() -> sendSmsEmail(csmrEntity, emp.getEmpId(), org, bill)).start();*/
        }else if(("MI".equals(emp.getDesignation().getDsgshortname()) || "MS".equals(emp.getDesignation().getDsgshortname())) 
                && (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED) || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SUBMITTED))) {
            AmrDepreciationEntity amrDepreciationEntity = new AmrDepreciationEntity();
            BeanUtils.copyProperties(amrDepreciationDto, amrDepreciationEntity);
            amrDepreciationRepository.save(amrDepreciationEntity);
        }

        iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId()); 
        return amrDepreciationDto;
    }
    
    
    @SuppressWarnings("unchecked")
    @Override
    public String printSupplementryBill(String billNo) {
        Map oParms = new HashMap();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                + MainetConstants.WINDOWS_SLASH;
        String fileName = null;
        fileName = MainetConstants.SupplementaryBillPrintFiles.SUPPLEMENTARY_BILL_PRINT.getColDescription();
        oParms.put("BILLNO", billNo);
        return receivableDemandEntryService.generateJasperReportPDF("Bill", outputStream, oParms, fileName, null);
    }

    @Override
    @Transactional(readOnly=true)
    public void sendSmsEmail(Long orgId, Long empId, AmrDepreciationDTO amrDepreciationDto) {
        SMSAndEmailDTO dto = new SMSAndEmailDTO();
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        dto.setEmail(amrDepreciationDto.getCsEmailId());
        dto.setMobnumber(amrDepreciationDto.getCsMobNo());
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setAppName(amrDepreciationDto.getCsName());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setOrgId(orgId);
        dto.setUserId(empId);
        dto.setBillNo(amrDepreciationDto.getBillNo());
        dto.setChallanAmt(String.valueOf(amrDepreciationDto.getDepreciationCost()));
        String menuURL = "amrDepreciation.html";
        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL;
        File file = null;
        String completeFilePath = MainetConstants.BLANK;
        completeFilePath = printSupplementryBill(amrDepreciationDto.getBillNo());       
        file = new File(Filepaths.getfilepath() + completeFilePath);
        dto.setContextPath(completeFilePath);
        if (file != null) {
            dto.getFilesForAttach().add(file);
        }
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto, org,
                dto.getLangId());
    }

    @Override
    @Transactional(readOnly=true)
    public boolean isPendingWorkflowPresent(String meterNo, String csCcn) {        
        String refNo = csCcn+MainetConstants.operator.FORWARD_SLACE+meterNo+MainetConstants.operator.PERCENTILE;
        int count = amrDepreciationRepository.getPendingWorkFlowCount(refNo);
        if(count>0)
            return true;
        return false;
    }

}
