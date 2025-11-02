package com.abm.mainet.water.service;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.entitlement.service.IEntitlementService;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.repository.ReceiptRepository;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.CommonUtility;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.domain.AdditionalOwnerInfo;
import com.abm.mainet.water.domain.ComplianceDetailsEntity;
import com.abm.mainet.water.domain.CsmrInfoHistEntity;
import com.abm.mainet.water.domain.Form32Entity;
import com.abm.mainet.water.domain.ProcessOneEntity;
import com.abm.mainet.water.domain.ProcessTwoDetEntity;
import com.abm.mainet.water.domain.ProcessTwoMasEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWtAdcrComplianceDetail;
import com.abm.mainet.water.domain.TbWtAdcrComplianceMaster;
import com.abm.mainet.water.domain.TbWtComplianceRejectionRemarkEntity;
import com.abm.mainet.water.domain.TbWtConnDesign;
import com.abm.mainet.water.domain.TbWtCsmrAddEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtEscewc;
import com.abm.mainet.water.domain.TbWtEscewcBlkPeriod;
import com.abm.mainet.water.domain.TbWtFloorInputDet;
import com.abm.mainet.water.domain.TbWtP3Eligibility;
import com.abm.mainet.water.domain.TbWtP3Occupancy;
import com.abm.mainet.water.domain.TbWtP4CommDeposit;
import com.abm.mainet.water.domain.TbWtP4FloorMas;
import com.abm.mainet.water.domain.TbWtP4Fraudulent;
import com.abm.mainet.water.domain.TbWtP4Misuse;
import com.abm.mainet.water.domain.TbWtP4ResiDeposit;
import com.abm.mainet.water.domain.TbWtP4WaterReqMas;
import com.abm.mainet.water.domain.TbWtPform5;
import com.abm.mainet.water.domain.TbWtPformMaster;
import com.abm.mainet.water.domain.TbWtProc2b;
import com.abm.mainet.water.domain.TbWtProc2b1;
import com.abm.mainet.water.domain.TbWtProc2c;
import com.abm.mainet.water.domain.TbWtProc3i;
import com.abm.mainet.water.domain.TbWtProc4i;
import com.abm.mainet.water.domain.TbWtProc4j;
import com.abm.mainet.water.domain.TbWtStoragesTank;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.ComplianceDetailsDto;
import com.abm.mainet.water.dto.Form32DTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.ProcessOneDTO;
import com.abm.mainet.water.dto.ProcessThreeBlockPeriodDTO;
import com.abm.mainet.water.dto.ProcessThreeDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeEligibilityDTO;
import com.abm.mainet.water.dto.ProcessThreeOccupancyDTO;
import com.abm.mainet.water.dto.ProcessThreeProRataDTO;
import com.abm.mainet.water.dto.ProcessThreeTotalAreaDTO;
import com.abm.mainet.water.dto.ProcessTwoDetDTO;
import com.abm.mainet.water.dto.ProcessTwoMasDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtAdcrComplianceDetailDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;
import com.abm.mainet.water.dto.TbWtComplianceRejectionDto;
import com.abm.mainet.water.dto.TbWtConnDesignDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtP4CommDepositDTO;
import com.abm.mainet.water.dto.TbWtP4FraudulentDTO;
import com.abm.mainet.water.dto.TbWtP4MisuseDTO;
import com.abm.mainet.water.dto.TbWtP4ResiDepositDTO;
import com.abm.mainet.water.dto.TbWtPformDTO;
import com.abm.mainet.water.dto.TbWtPformMasterDto;
import com.abm.mainet.water.dto.TbWtProc3iDTO;
import com.abm.mainet.water.dto.TbWtProc4ReqCalDTO;
import com.abm.mainet.water.dto.TbWtProc4ReqDetDTO;
import com.abm.mainet.water.dto.TbWtProc4ReqInputDTO;
import com.abm.mainet.water.dto.TbWtProc4iDTO;
import com.abm.mainet.water.dto.TbWtProc4jDTO;
import com.abm.mainet.water.dto.TbWtStoragesTankDTO;
import com.abm.mainet.water.mapper.Form32Mapper;
import com.abm.mainet.water.repository.ComplianceDetailFormRepository;
import com.abm.mainet.water.repository.ComplianceRejectionRemarkRepository;
import com.abm.mainet.water.repository.Form32Repository;
import com.abm.mainet.water.repository.PFormRepository;
import com.abm.mainet.water.repository.Process3BlockPeriodRepository;
import com.abm.mainet.water.repository.Process3BySystemRepository;
import com.abm.mainet.water.repository.Process3EligibilityRepository;
import com.abm.mainet.water.repository.Process3EscEwcReposiory;
import com.abm.mainet.water.repository.Process3EscRepository;
import com.abm.mainet.water.repository.Process3OccupancyRepository;
import com.abm.mainet.water.repository.Process3ProRataRepository;
import com.abm.mainet.water.repository.Process3TotalAreaRepository;
import com.abm.mainet.water.repository.ProcessOneRepository;
import com.abm.mainet.water.repository.ProcessTwoMasRepository;
import com.abm.mainet.water.repository.ProcesssTwoDetRepository;
import com.abm.mainet.water.repository.TbMeterMasJpaRepository;
import com.abm.mainet.water.repository.TbWtAdcrComplianceDetailRepository;
import com.abm.mainet.water.repository.TbWtAdcrComplianceMasterRepository;
import com.abm.mainet.water.repository.TbWtCsmrInfoRepository;
import com.abm.mainet.water.repository.TbWtP4CommDepositRepository;
import com.abm.mainet.water.repository.TbWtP4ConnDesignRepository;
import com.abm.mainet.water.repository.TbWtP4FloorInputRepository;
import com.abm.mainet.water.repository.TbWtP4FloorMasRepository;
import com.abm.mainet.water.repository.TbWtP4FraudulentRepository;
import com.abm.mainet.water.repository.TbWtP4MisuseRepository;
import com.abm.mainet.water.repository.TbWtP4Proc4aRepository;
import com.abm.mainet.water.repository.TbWtP4Proc4cRepository;
import com.abm.mainet.water.repository.TbWtP4Proc4iRepository;
import com.abm.mainet.water.repository.TbWtP4Proc4jRepository;
import com.abm.mainet.water.repository.TbWtP4ResiDepositRepository;
import com.abm.mainet.water.repository.TbWtP4StoragesTankRepository;
import com.abm.mainet.water.repository.TbWtP4WaterReqMasRepository;
import com.abm.mainet.water.repository.TbWtP4commTotalRepository;
import com.abm.mainet.water.repository.TbWtP4commcalcRepository;
import com.abm.mainet.water.repository.TbWtP4resicalcRepository;
import com.abm.mainet.water.repository.TbWtPformMasterRepository;
import com.google.common.util.concurrent.AtomicDouble;

@Primary @Service
public class ProcessOneServiceImpl implements ProcessOneService {

    private static Logger LOGGER = Logger.getLogger(ProcessOneServiceImpl.class);

    @Autowired
    private ProcessOneRepository processOneRepository;

    @Autowired
    private ProcessTwoMasRepository processTwoMasRepository;

    @Autowired
    private ProcesssTwoDetRepository processTwoDetRepository;

    @Autowired
    private IFileUploadService iFileUploadService;

    @Resource
    private TbWtCsmrInfoRepository tbWtCsmrInfoRepository;

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Resource
    private Process3EligibilityRepository process3EligibilityRepository;
    @Resource
    private Process3OccupancyRepository process3OccupancyRepository;
    @Resource
    private Process3EscEwcReposiory process3EscEwcReposiory;
    @Resource
    private Process3EscRepository process3EscRepository;
    @Resource
    private Process3BlockPeriodRepository process3BlockPeriodRepository;
    @Resource
    private Process3TotalAreaRepository process3TotalAreaRepository;
    @Resource
    private Process3BySystemRepository process3BySystemRepository;
    @Resource
    private Process3ProRataRepository process3ProRataRepository;

    @Resource
    private TbWtP4commcalcRepository tbWtP4commcalcRepository;

    @Resource
    private TbWtP4CommDepositRepository tbWtP4CommDepositRepository;
    @Resource
    private TbWtP4commTotalRepository tbWtP4commTotalRepository;
    @Resource
    private TbWtP4ConnDesignRepository tbWtP4ConnDesignRepository;
    @Resource
    private TbWtP4FloorInputRepository tbWtP4FloorInputRepository;
    @Resource
    private TbWtP4FloorMasRepository tbWtP4FloorMasRepository;
    @Resource
    private TbWtP4FraudulentRepository tbWtP4FraudulentRepository;
    @Resource
    private TbWtP4MisuseRepository tbWtP4MisuseRepository;
    @Resource
    private TbWtP4Proc4aRepository tbWtP4Proc4aRepository;
    @Resource
    private TbWtP4Proc4cRepository tbWtP4Proc4cRepository;
    @Resource
    private TbWtP4Proc4iRepository tbWtP4Proc4iRepository;
    @Resource
    private TbWtP4Proc4jRepository tbWtP4Proc4jRepository;
    @Resource
    private TbWtP4resicalcRepository tbWtP4resicalcRepository;
    @Resource
    private TbWtP4ResiDepositRepository tbWtP4ResiDepositRepository;
    @Resource
    private TbWtP4StoragesTankRepository tbWtP4StoragesTankRepository;
    @Resource
    private TbWtP4WaterReqMasRepository tbWtP4WaterReqMasRepository;

    @Resource
    private AuditService auditService;
    @Resource
    private TbMeterMasJpaRepository meterMasRepository;
    @Resource
    private TbWtPformMasterRepository tbWtPformMasterRepository;
    @Resource
    private PFormRepository pformRepository;

    @Resource
    private IReceivableDemandEntryService iReceivableDemandEntryService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IFinancialYearService iFinancialYearService;

    @Autowired
    private TbWtAdcrComplianceMasterRepository tbWtAdcrComplianceMasterRepository;

    @Autowired
    private TbWtAdcrComplianceDetailRepository tbWtAdcrComplianceDetailRepository;
    
    @Autowired
    private ComplianceDetailFormRepository complianceFormRepository;

    @Resource
    private ApplicationService applicationService;
    
    @Resource
    private ServiceMasterService serviceMasterService;
    
	@Autowired
	private SeqGenFunctionUtility seqGenFunctionUtility;
	
	@Resource
	private WaterServiceMapper waterServiceMapper;
    
    @Autowired
    private ISMSAndEmailService ismsAndEmailService;
    
    @Autowired
    private IEntitlementService entitlementService;
    
    @Autowired
    private PlumberLicenseService plumberLicenseService;
    
    @Autowired
    private Form32Repository form32Repository;
    
    @Autowired
    private Form32Mapper form32Mapper;
    
    @Autowired
    private ComplianceRejectionRemarkRepository complianceRejectionRemarkRepository;
    
    @Autowired
    private ReceiptRepository receiptRepository;


    @Override
    @Transactional
    public void saveProcessOne(ProcessOneDTO processOneDTO, TbWtCsmrInfoDTO tbWtCsmrInfoDTO, Long serviceId, String decision) {

        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            ProcessOneEntity processOne = new ProcessOneEntity();
            BeanUtils.copyProperties(processOneDTO, processOne);
            processOneRepository.save(processOne);
            if (processOneDTO.getCaseFileNo() != null && !processOneDTO.getCaseFileNo().isEmpty()) {
                TbWtCsmrInfoEntity entity = tbWtCsmrInfoRepository.findOne(tbWtCsmrInfoDTO.getCsIdn());
                final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
                /*
                 * hist.setApmApplicationId(entity.getApmApplicationId()); hist.setOrgid(entity.getOrgId());
                 */
                auditService.createHistory(entity, hist);
                entity.setCsCaseN(processOneDTO.getCaseFileNo());
            }
        }
        waterCommonService.uploadScrutinyDocs(tbWtCsmrInfoDTO.getApmApplicationId(), processOneDTO.getOrgId(),
                processOneDTO.getCreatedBy(), serviceId, null);
    }

    @Override
    @Transactional
    public void saveProcessTwoData(TbWtCsmrInfoDTO csmrInfo, ProcessTwoMasDTO processTwoMasDTO,
            List<ProcessTwoDetDTO> processTwoDetDTO, Long serviceId, String decision) {
        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            ProcessTwoMasEntity processMas = new ProcessTwoMasEntity();
            BeanUtils.copyProperties(processTwoMasDTO, processMas);
            processTwoMasRepository.save(processMas);
            if (processTwoDetDTO != null && !processTwoDetDTO.isEmpty()) {
                List<ProcessTwoDetEntity> detList = new ArrayList<>(0);
                processTwoDetDTO.forEach(processTwodet -> {
                    if (processTwodet.getConditionBrief() != null && !processTwodet.getConditionBrief().isEmpty()) {
                        ProcessTwoDetEntity processTwoDet = new ProcessTwoDetEntity();
                        BeanUtils.copyProperties(processTwodet, processTwoDet);
                        if (processTwoDet.getNsProcess2DetId() == null || processTwoDet.getNsProcess2DetId() <= 0) {
                            processTwoDet.setIdnNo(processMas.getIdnNo());
                            processTwoDet.setCreatedBy(processMas.getCreatedBy());
                            processTwoDet.setCreatedDate(processMas.getCreatedDate());
                            processTwoDet.setLgIpMac(processMas.getLgIpMac());
                            processTwoDet.setOrgId(processMas.getOrgId());
                            processTwoDet.setIsDeleted(MainetConstants.FlagN);
                        } else {
                            processTwoDet.setUpdatedBy(processMas.getUpdatedBy());
                            processTwoDet.setUpdatedDate(processMas.getUpdatedDate());
                            processTwoDet.setLgIpMacUpd(processMas.getLgIpMacUpd());
                        }
                        detList.add(processTwoDet);
                    }
                });
                processTwoDetRepository.save(detList);
            }
            if (processTwoMasDTO.getSupZone() != null && !processTwoMasDTO.getSupZone().isEmpty()) {
                TbWtCsmrInfoEntity entity = tbWtCsmrInfoRepository.findOne(csmrInfo.getCsIdn());
                final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
                /*
                 * hist.setApmApplicationId(entity.getApmApplicationId()); hist.setOrgid(csmrInfo.getOrgId());
                 */
                auditService.createHistory(entity, hist);
                entity.setCsCodDwzId1(processTwoMasDTO.getSupZone());
            }
        }
        //process one and two are clubbed together ...so upload documents one time only
       // waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), processTwoMasDTO.getOrgId(), processTwoMasDTO.getCreatedBy(), serviceId, null);
    }

    @Override
    @Transactional
    public void saveProcessThreeData(TbWtCsmrInfoDTO csmrInfo, ProcessThreeDTO processThreeDTO, Long smServiceId,
            String escOrEwc, String proRataFlag, String decision) {
        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            Date createDate = new Date();
            List<TbWtEscewc> escEwcList = new ArrayList<>(0);
            List<TbWtProc2b> escList = new ArrayList<>(0);
            List<TbWtProc2c> proRataList = new ArrayList<>(0);

            TbWtEscewcBlkPeriod blockPeriod = new TbWtEscewcBlkPeriod();
            TbWtP3Eligibility eligibility = new TbWtP3Eligibility();
            TbWtP3Occupancy occupancy = new TbWtP3Occupancy();

            TbWtProc2b1 totalArea = new TbWtProc2b1();

            Long applicationId = csmrInfo.getApmApplicationId();

            if (processThreeDTO.getEscDTO() != null && !processThreeDTO.getEscDTO().isEmpty()) {
                processThreeDTO.getEscDTO().forEach(escDto -> {
                    TbWtProc2b esc = new TbWtProc2b();
                    BeanUtils.copyProperties(escDto, esc);
                    if (escOrEwc.equals("ESC") && !MainetConstants.FlagY.equals(esc.getIsDeleted())) {
                        esc.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        esc.setIsDeleted(MainetConstants.FlagY);
                    }
                    if (esc.getNsconnproc2b() == null || esc.getNsconnproc2b() <= 0) {
                        esc.setCreatedBy(processThreeDTO.getEmpId());
                        esc.setCreatedDate(createDate);
                        esc.setLgIpMac(processThreeDTO.getMacAddress());
                        esc.setOrgId(processThreeDTO.getOrgid());
                        esc.setIdnNo(applicationId.toString());

                    } else {
                        esc.setUpdatedBy(processThreeDTO.getEmpId());
                        esc.setUpdatedDate(createDate);
                        esc.setLgIpMacUpd(processThreeDTO.getMacAddress());
                    }
                    escList.add(esc);
                });
            }
            if (processThreeDTO.getEscEwcDTO() != null && !processThreeDTO.getEscEwcDTO().isEmpty()) {
            	 int count = 0;
                 for(ProcessThreeESCEWCAreaDTO escEwcDto: processThreeDTO.getEscEwcDTO()) {
                    TbWtEscewc escEwc = new TbWtEscewc();
                    BeanUtils.copyProperties(processThreeDTO.getTotalEscEwcDTO().get(count),escEwc);   
                    BeanUtils.copyProperties(escEwcDto, escEwc);
                    if (escOrEwc.equals("EWC") && !MainetConstants.FlagY.equals(escEwc.getIsDeleted())) {
                        escEwc.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        escEwc.setIsDeleted(MainetConstants.FlagY);
                    }
                    if (escEwc.getNsconnescewcpk() == null || escEwc.getNsconnescewcpk() <= 0) {
                        escEwc.setCreatedBy(processThreeDTO.getEmpId());
                        escEwc.setCreatedDate(createDate);
                        escEwc.setLgIpMac(processThreeDTO.getMacAddress());
                        escEwc.setOrgId(processThreeDTO.getOrgid());
                        escEwc.setIdnNo(applicationId.toString());
                    } else {
                        escEwc.setUpdatedBy(processThreeDTO.getEmpId());
                        escEwc.setUpdatedDate(createDate);
                        escEwc.setLgIpMacUpd(processThreeDTO.getMacAddress());
                    }
                    escEwcList.add(escEwc);
                    count++;
                }
                 
            }
            if (processThreeDTO.getProRataDTO() != null && !processThreeDTO.getProRataDTO().isEmpty()) {
                processThreeDTO.getProRataDTO().forEach(proRataDto -> {
                    TbWtProc2c proRata = new TbWtProc2c();
                    BeanUtils.copyProperties(proRataDto, proRata);
                    if (proRataFlag.equals(MainetConstants.FlagY) && !MainetConstants.FlagY.equals(proRata.getIsDeleted())) {
                        proRata.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        proRata.setIsDeleted(MainetConstants.Y_FLAG);
                    }
                    if (proRata.getNsconnproc2c() == null || proRata.getNsconnproc2c() <= 0) {
                        proRata.setCreatedBy(processThreeDTO.getEmpId());
                        proRata.setCreatedDate(createDate);
                        proRata.setLgIpMac(processThreeDTO.getMacAddress());
                        proRata.setOrgId(processThreeDTO.getOrgid());
                        proRata.setIdnNo(applicationId.toString());
                    } else {
                        proRata.setUpdatedBy(processThreeDTO.getEmpId());
                        proRata.setUpdatedDate(createDate);
                        proRata.setLgIpMacUpd(processThreeDTO.getMacAddress());
                    }
                    proRataList.add(proRata);
                });
            }

            BeanUtils.copyProperties(processThreeDTO.getBlockPeriodDTO(), blockPeriod);
            if (blockPeriod.getNsconnescewcBlkPeriodpk() == null) {
                blockPeriod.setCreatedBy(processThreeDTO.getEmpId());
                blockPeriod.setCreatedDate(createDate);
                blockPeriod.setLgIpMac(processThreeDTO.getMacAddress());
                blockPeriod.setOrgId(processThreeDTO.getOrgid());
                blockPeriod.setIdnNo(applicationId.toString());
                blockPeriod.setIsDeleted(MainetConstants.N_FLAG);
            } else {
                blockPeriod.setUpdatedBy(processThreeDTO.getEmpId());
                blockPeriod.setUpdatedDate(createDate);
                blockPeriod.setLgIpMacUpd(processThreeDTO.getMacAddress());
            }
            BeanUtils.copyProperties(processThreeDTO.getEligibilityDTO(), eligibility);
            if (eligibility.getEligibilityId() == null) {
                eligibility.setCreatedBy(processThreeDTO.getEmpId());
                eligibility.setCreatedDate(createDate);
                eligibility.setLgIpMac(processThreeDTO.getMacAddress());
                eligibility.setOrgId(processThreeDTO.getOrgid());
                eligibility.setIdnNo(applicationId.toString());
                eligibility.setIsDeleted(MainetConstants.N_FLAG);
            } else {
                eligibility.setUpdatedBy(processThreeDTO.getEmpId());
                eligibility.setUpdatedDate(createDate);
                eligibility.setLgIpMacUpd(processThreeDTO.getMacAddress());
            }
            BeanUtils.copyProperties(processThreeDTO.getOccupancy(), occupancy);
            if (occupancy.getOccupancyId() == null) {
                occupancy.setCreatedBy(processThreeDTO.getEmpId());
                occupancy.setCreatedDate(createDate);
                occupancy.setLgIpMac(processThreeDTO.getMacAddress());
                occupancy.setOrgId(processThreeDTO.getOrgid());
                occupancy.setIdnNo(applicationId.toString());
                occupancy.setIsDeleted(MainetConstants.N_FLAG);
            } else {
                occupancy.setUpdatedBy(processThreeDTO.getEmpId());
                occupancy.setUpdatedDate(createDate);
                occupancy.setLgIpMacUpd(processThreeDTO.getMacAddress());
            }
            BeanUtils.copyProperties(processThreeDTO.getTotalAreaDTO(), totalArea);
            if (totalArea.getNsconnproc2b1() == null) {
                totalArea.setCreatedBy(processThreeDTO.getEmpId());
                totalArea.setCreatedDate(createDate);
                totalArea.setLgIpMac(processThreeDTO.getMacAddress());
                totalArea.setOrgId(processThreeDTO.getOrgid());
                totalArea.setIdnNo(applicationId.toString());
                totalArea.setIsDeleted(MainetConstants.N_FLAG);
            } else {
                totalArea.setUpdatedBy(processThreeDTO.getEmpId());
                totalArea.setUpdatedDate(createDate);
                totalArea.setLgIpMacUpd(processThreeDTO.getMacAddress());
            }

            if (processThreeDTO.getProcessThreeMaster() == null
                    || processThreeDTO.getProcessThreeMaster().getAbmProc3iId() <= 0) {
                TbWtProc3i bySystem = new TbWtProc3i();
                bySystem.setCreatedBy(processThreeDTO.getEmpId());
                bySystem.setCreatedDate(createDate);
                bySystem.setOrgId(processThreeDTO.getOrgid());
                bySystem.setAbmIdnno(csmrInfo.getApmApplicationId().toString());
                bySystem.setAbmIsbysystem(MainetConstants.FlagY);

                process3BySystemRepository.save(bySystem);
            }
            process3EligibilityRepository.save(eligibility);
            process3BlockPeriodRepository.save(blockPeriod);
            process3OccupancyRepository.save(occupancy);
            process3TotalAreaRepository.save(totalArea);
            process3EscEwcReposiory.save(escEwcList);
            process3EscRepository.save(escList);
            process3ProRataRepository.save(proRataList);

            if ((FileUploadUtility.getCurrent().getFileMap() != null)
                    && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
                List<DocumentDetailsVO> docs = new ArrayList<>(0);
                DocumentDetailsVO doc = null;
                for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                    if (entry.getKey() > 0l) {
                        final List<File> list = new ArrayList<>(entry.getValue());
                        for (final File file : list) {
                            try {
                                doc = new DocumentDetailsVO();
                                final Base64 base64 = new Base64();
                                final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                                doc.setDocumentByteCode(bytestring);
                                doc.setDocumentName(file.getName());
                                docs.add(doc);
                            } catch (final IOException e) {
                                LOGGER.error("Exception has been occurred in file byte to string conversions", e);
                               throw new FrameworkException("Exception has been occurred in file byte to string conversions",e);
                            }
                        }
                    }
                }
                RequestDTO requestDto = new RequestDTO();
                requestDto.setApplicationId(csmrInfo.getApmApplicationId());
                requestDto.setOrgId(processThreeDTO.getOrgid());
                requestDto.setUserId(processThreeDTO.getEmpId());
                requestDto.setServiceId(smServiceId);
                requestDto.setReferenceId(MainetConstants.PRORATA_PROCESS3 + csmrInfo.getApmApplicationId());
                iFileUploadService.doFileUpload(docs, requestDto);
            }
            waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), processThreeDTO.getOrgid(),
                    processThreeDTO.getEmpId(), smServiceId, null);
        }

    }

    @Override
    @Transactional
    public void saveProcessFourData(TbWtCsmrInfoDTO csmrInfo, List<ProcessFourDTO> proceeFourList, Long smServiceId,
            Organisation organisation,
            Long empId, String macAddress, String decision) {
        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {//data will be saved only if applicaion is approved
            Date createDate = new Date();
            final String type= CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsCcnCategory1(), organisation.getOrgid()).getLookUpCode();
//multiple building in non slum having list for process four
            proceeFourList.forEach(processfourDTO -> {

                final TbWtProc4i processFourMas = new TbWtProc4i();
                if (processfourDTO.getProcess4Master() == null || processfourDTO.getProcess4Master().getAbmProc4iId() == null) {
                    processFourMas.setAbmIsbysystem(MainetConstants.FlagY);
                    processFourMas.setCreatedBy(empId);
                    processFourMas.setCreatedDate(createDate);
                    processFourMas.setLgIpMac(macAddress);
                    processFourMas.setOrgId(organisation.getOrgid());
                    processFourMas.setIdnNo(csmrInfo.getApmApplicationId().toString());
                    processFourMas.setIsDeleted(MainetConstants.N_FLAG);
                } else {
                    BeanUtils.copyProperties(processfourDTO.getProcess4Master(), processFourMas);
                }
                tbWtP4Proc4iRepository.save(processFourMas);

                List<TbWtP4WaterReqMas> reqMas = new ArrayList<>(0);
                TbWtConnDesign design = new TbWtConnDesign();
                List<TbWtP4CommDeposit> comdeposit = new ArrayList<>(0);
                List<TbWtP4Fraudulent> fraud = new ArrayList<>(0);
                List<TbWtP4Misuse> misUse = new ArrayList<>(0);
                TbWtP4ResiDeposit resDeposit = new TbWtP4ResiDeposit();
                TbWtProc4j pFormPrintRadio = new TbWtProc4j();
                TbWtStoragesTank storage = new TbWtStoragesTank();

                if((type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP))) {
                if (processfourDTO.getPformPrintSel() != null) {
                    BeanUtils.copyProperties(processfourDTO.getPformPrintSel(), pFormPrintRadio);
                    if (pFormPrintRadio.getAbmProc4jId() == null) {
                        pFormPrintRadio.setCreatedBy(empId);
                        pFormPrintRadio.setCreatedDate(createDate);
                        pFormPrintRadio.setLgIpMac(macAddress);
                        pFormPrintRadio.setOrgId(organisation.getOrgid());
                        pFormPrintRadio.setAbmConnType(processFourMas.getAbmProc4iId());
                        pFormPrintRadio.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        pFormPrintRadio.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        pFormPrintRadio.setUpdatedBy(empId);
                        pFormPrintRadio.setUpdatedDate(createDate);
                        pFormPrintRadio.setLgIpMacUpd(macAddress);
                    }
                    tbWtP4Proc4jRepository.save(pFormPrintRadio);
                }
                }
                if (processfourDTO.getDesign() != null) {
                    BeanUtils.copyProperties(processfourDTO.getDesign(), design);
                    if (design.getConnDesignId() == null) {
                        design.setCreatedBy(empId);
                        design.setCreatedDate(createDate);
                        design.setLgIpMac(macAddress);
                        design.setOrgId(organisation.getOrgid());
                        design.setCalcuTypeFkid(processFourMas.getAbmProc4iId());
                        design.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        design.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        design.setUpdatedBy(empId);
                        design.setUpdatedDate(createDate);
                        design.setLgIpMacUpd(macAddress);
                    }
                    tbWtP4ConnDesignRepository.save(design);
                }
                if (processfourDTO.getResDeposit() != null) {
                    BeanUtils.copyProperties(processfourDTO.getResDeposit(), resDeposit);
                    if (resDeposit.getResidepositid() == null) {
                        resDeposit.setCreatedBy(empId);
                        resDeposit.setCreatedDate(createDate);
                        resDeposit.setLgIpMac(macAddress);
                        resDeposit.setOrgId(organisation.getOrgid());
                        resDeposit.setCalculationtypefkid(processFourMas.getAbmProc4iId());
                        resDeposit.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        resDeposit.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        resDeposit.setUpdatedBy(empId);
                        resDeposit.setUpdatedDate(createDate);
                        resDeposit.setLgIpMacUpd(macAddress);
                    }
                    tbWtP4ResiDepositRepository.save(resDeposit);
                }
                if (processfourDTO.getComDeposit() != null && !processfourDTO.getComDeposit().isEmpty()) {
                    processfourDTO.getComDeposit().forEach(dep -> {
                        TbWtP4CommDeposit deposit = new TbWtP4CommDeposit();
                        BeanUtils.copyProperties(dep, deposit);
                        if (deposit.getCommDepositId() == null) {
                            deposit.setCreatedBy(empId);
                            deposit.setCreatedDate(createDate);
                            if(deposit.getCommSecurityDeposit()!=null) {
                            Long securityDepositTurn=Math.round(deposit.getCommSecurityDeposit());
                            deposit.setCommSecurityDeposit(Double.valueOf(securityDepositTurn.toString()));
                            }
                            deposit.setLgIpMac(macAddress);
                            deposit.setOrgId(organisation.getOrgid());
                            deposit.setCalculationtypefkid(processFourMas.getAbmProc4iId());
                            deposit.setIdnNo(csmrInfo.getApmApplicationId().toString());
                            deposit.setIsDeleted(MainetConstants.N_FLAG);
                        } else {
                            deposit.setUpdatedBy(empId);
                            deposit.setUpdatedDate(createDate);
                            deposit.setLgIpMacUpd(macAddress);
                        }
                        comdeposit.add(deposit);
                    });
                    tbWtP4CommDepositRepository.save(comdeposit);
                }
                if (processfourDTO.getFraudulent() != null && !processfourDTO.getFraudulent().isEmpty()) {
                    processfourDTO.getFraudulent().forEach(f -> {
                        TbWtP4Fraudulent fd = new TbWtP4Fraudulent();
                        BeanUtils.copyProperties(f, fd);

                        if (processfourDTO.getFraudulentwater().equals(MainetConstants.FlagY)) {
                            fd.setIsDeleted(MainetConstants.N_FLAG);
                        } else {
                            fd.setIsDeleted(MainetConstants.Y_FLAG);
                        }
                        if (fd.getFraudulentId() == null) {
                            fd.setCreatedBy(empId);
                            fd.setCreatedDate(createDate);
                            fd.setLgIpMac(macAddress);
                            fd.setOrgId(organisation.getOrgid());
                            fd.setIdnNo(csmrInfo.getApmApplicationId().toString());
                            fd.setCalculationtypefkid(processFourMas.getAbmProc4iId());

                        } else {
                            fd.setUpdatedBy(empId);
                            fd.setUpdatedDate(createDate);
                            fd.setLgIpMacUpd(macAddress);
                        }
                        fraud.add(fd);
                    });
                    tbWtP4FraudulentRepository.save(fraud);
                }
                if (processfourDTO.getMisuse() != null && !processfourDTO.getMisuse().isEmpty()) {
                    processfourDTO.getMisuse().forEach(m -> {
                        TbWtP4Misuse mu = new TbWtP4Misuse();
                        BeanUtils.copyProperties(m, mu);
                        if (processfourDTO.getMisusewater().equals(MainetConstants.FlagY)) {
                            mu.setIsDeleted(MainetConstants.N_FLAG);
                        } else {
                            mu.setIsDeleted(MainetConstants.Y_FLAG);
                        }
                        if (mu.getMisuseId() == null) {
                            mu.setCreatedBy(empId);
                            mu.setCreatedDate(createDate);
                            mu.setLgIpMac(macAddress);
                            mu.setOrgId(organisation.getOrgid());
                            mu.setIdnNo(csmrInfo.getApmApplicationId().toString());
                            mu.setCalculationtypefkid(processFourMas.getAbmProc4iId());
                        } else {
                            mu.setUpdatedBy(empId);
                            mu.setUpdatedDate(createDate);
                            mu.setLgIpMacUpd(macAddress);
                        }
                        misUse.add(mu);
                    });
                    tbWtP4MisuseRepository.save(misUse);
                }
                if((type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP))) {
                if (processfourDTO.getStorage() != null) {
                    BeanUtils.copyProperties(processfourDTO.getStorage(), storage);
                    if (storage.getStoragesTankId() == null) {
                        storage.setCreatedBy(empId);
                        storage.setCreatedDate(createDate);
                        storage.setLgIpMac(macAddress);
                        storage.setOrgId(organisation.getOrgid());
                        storage.setCalcuTypeFkid(processFourMas.getAbmProc4iId());
                        storage.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        storage.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        storage.setUpdatedBy(empId);
                        storage.setUpdatedDate(createDate);
                        storage.setLgIpMacUpd(macAddress);
                    }
                    tbWtP4StoragesTankRepository.save(storage);
                }
                }
                if (processfourDTO.getRequirementCalCom() != null && !processfourDTO.getRequirementCalCom().isEmpty()) {
                    processfourDTO.getRequirementCalCom().forEach(m -> {
                        TbWtP4WaterReqMas rw = new TbWtP4WaterReqMas();
                        BeanUtils.copyProperties(m, rw);
                        if (processfourDTO.getBuildingNo() != null)
                            rw.setBuildingNo(processfourDTO.getBuildingNo().toString());
                        rw.setWingName(processfourDTO.getBuildingName());
                        rw.setCreatedBy(empId);
                        rw.setCreatedDate(createDate);
                        rw.setLgIpMac(macAddress);
                        rw.setOrgId(organisation.getOrgid());
                        rw.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        rw.setIsDeleted(MainetConstants.N_FLAG);
                        rw.setRequirementCalType(MainetConstants.FlagC);
                        rw.setCalcuTypeFkid(processFourMas.getAbmProc4iId());
                        setfloorDetails(csmrInfo, createDate, m, rw);
                        rw.setUpdatedBy(empId);
                        rw.setUpdatedDate(createDate);
                        rw.setLgIpMacUpd(macAddress);
                        reqMas.add(rw);
                    });
                }
                if (processfourDTO.getRequirementCalRes() != null && !processfourDTO.getRequirementCalRes().isEmpty()) {
                    processfourDTO.getRequirementCalRes().forEach(m -> {
                        TbWtP4WaterReqMas rw = new TbWtP4WaterReqMas();
                        BeanUtils.copyProperties(m, rw);
                        if (processfourDTO.getBuildingNo() != null)
                            rw.setBuildingNo(processfourDTO.getBuildingNo().toString());
                        rw.setWingName(processfourDTO.getBuildingName());
                        rw.setRequirementCalType(MainetConstants.FlagR);
                        rw.setCreatedBy(empId);
                        rw.setCreatedDate(createDate);
                        rw.setLgIpMac(macAddress);
                        rw.setOrgId(organisation.getOrgid());
                        rw.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        rw.setCalcuTypeFkid(processFourMas.getAbmProc4iId());
                        rw.setIsDeleted(MainetConstants.N_FLAG);
                        setfloorDetails(csmrInfo, createDate, m, rw);
                        rw.setUpdatedBy(empId);
                        rw.setUpdatedDate(createDate);
                        rw.setLgIpMacUpd(macAddress);
                        reqMas.add(rw);
                    });
                }
                if (processfourDTO.getRequirementCalResStorage() != null && !processfourDTO.getRequirementCalResStorage().isEmpty()) {
                    processfourDTO.getRequirementCalResStorage().forEach(m -> {
                        TbWtP4WaterReqMas rw = new TbWtP4WaterReqMas();
                        BeanUtils.copyProperties(m, rw);
                        if (processfourDTO.getBuildingNo() != null)
                            rw.setBuildingNo(processfourDTO.getBuildingNo().toString());
                        rw.setWingName(processfourDTO.getBuildingName());
                        rw.setCreatedBy(empId);
                        rw.setCreatedDate(createDate);
                        rw.setLgIpMac(macAddress);
                        rw.setOrgId(organisation.getOrgid());
                        rw.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        rw.setIsDeleted(MainetConstants.N_FLAG);
                        rw.setRequirementCalType(MainetConstants.FlagRS);
                        rw.setCalcuTypeFkid(processFourMas.getAbmProc4iId());
                        setfloorDetails(csmrInfo, createDate, m, rw);
                        rw.setUpdatedBy(empId);
                        rw.setUpdatedDate(createDate);
                        rw.setLgIpMacUpd(macAddress);
                        reqMas.add(rw);
                    });
                }
                if (processfourDTO.getRequirementCalComStorage() != null && !processfourDTO.getRequirementCalComStorage().isEmpty()) {
                    processfourDTO.getRequirementCalComStorage().forEach(m -> {
                        TbWtP4WaterReqMas rw = new TbWtP4WaterReqMas();
                        BeanUtils.copyProperties(m, rw);
                        if (processfourDTO.getBuildingNo() != null)
                            rw.setBuildingNo(processfourDTO.getBuildingNo().toString());
                        rw.setWingName(processfourDTO.getBuildingName());
                        rw.setRequirementCalType(MainetConstants.FlagCS);
                        rw.setCreatedBy(empId);
                        rw.setCreatedDate(createDate);
                        rw.setLgIpMac(macAddress);
                        rw.setOrgId(organisation.getOrgid());
                        rw.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        rw.setCalcuTypeFkid(processFourMas.getAbmProc4iId());
                        rw.setIsDeleted(MainetConstants.N_FLAG);
                        setfloorDetails(csmrInfo, createDate, m, rw);
                        rw.setUpdatedBy(empId);
                        rw.setUpdatedDate(createDate);
                        rw.setLgIpMacUpd(macAddress);
                        reqMas.add(rw);
                    });  
            }
                if (reqMas != null && !reqMas.isEmpty())
                    tbWtP4WaterReqMasRepository.save(reqMas);

                pformRepository.deleteByProcessFourId(processFourMas.getAbmProc4iId());//not clear

            });
        }
        waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), organisation.getOrgid(),
                empId, smServiceId, null);
    }

    private void setfloorDetails(TbWtCsmrInfoDTO csmrInfo, Date createDate,
            TbWtProc4ReqCalDTO m, TbWtP4WaterReqMas rw) {
        List<TbWtP4FloorMas> floorMas = new ArrayList<>(0);
        List<TbWtFloorInputDet> inputDet = new ArrayList<>(0);
        if (m.getFloor() != null && !m.getFloor().isEmpty()) {
            m.getFloor().forEach(f -> {
                TbWtP4FloorMas fm = new TbWtP4FloorMas();
                BeanUtils.copyProperties(f, fm);
                fm.setCreatedBy(rw.getCreatedBy()); 
                fm.setCreatedDate(createDate);
                fm.setLgIpMac(rw.getLgIpMac());
                fm.setOrgId(rw.getOrgId());
                fm.setIdnNo(csmrInfo.getApmApplicationId().toString());
                fm.setIsDeleted(MainetConstants.N_FLAG);
                fm.setReqId(rw);
                if (f.getInputNo() != null && !f.getInputNo().isEmpty()) {
                    f.getInputNo().forEach(i -> {
                        TbWtFloorInputDet ip = new TbWtFloorInputDet();
                        BeanUtils.copyProperties(i, ip);
                        ip.setCreatedBy(rw.getCreatedBy());
                        ip.setCreatedDate(createDate);
                        ip.setLgIpMac(rw.getLgIpMac());
                        ip.setOrgId(rw.getOrgId());
                        ip.setIdnNo(csmrInfo.getApmApplicationId().toString());
                        ip.setIsDeleted(MainetConstants.N_FLAG);
                        ip.setFloorId(fm);
                        inputDet.add(ip);
                    });
                    fm.setInputNoDet(inputDet);
                }
                floorMas.add(fm);
            });

            rw.setFloorMas(floorMas);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Double fechTotalBuiltUpArea(String idnNo, long orgid) {
        Double area = 0d;
        area = process3EscEwcReposiory.fechTotalBuiltUpArea(idnNo, orgid);
        if (area == null || area <= 0d) {
            area = process3EscRepository.fechTotalBuiltUpArea(idnNo, orgid);
        }
        return area;
    }

    @Override
    @Transactional
    public TbWtCsmrInfoDTO saveApprovalProcess(TbWtCsmrInfoDTO csmrInfo,TbMeterMas meterMas, Long serviceId, Long empId, Organisation organisation , String refNo) {
        TbWtCsmrInfoEntity water = null;
        water = setParentConnectionIdAndUpdate(csmrInfo, water);
        updateOldCsmrInfoGroupAndRateCode(csmrInfo,meterMas, serviceId, organisation, water ,empId,refNo);
        waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), csmrInfo.getOrgId(),
                empId, serviceId, null);
        
        return csmrInfo;
    }

    private TbWtCsmrInfoEntity setParentConnectionIdAndUpdate(TbWtCsmrInfoDTO csmrInfo, TbWtCsmrInfoEntity water) {
        if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
            water = waterService.fetchFamilyConnection(csmrInfo.getCsLink());
            if (water != null && water.getCsCcnStatus() != null) {
                String no = water.getCsCcnStatus().length() > 2
                        ? water.getCsCcnStatus().substring(water.getCsCcnStatus().length() - 2)
                        : water.getCsCcnStatus();
                int seq = Integer.parseInt(no);
                seq++;
                String status = water.getCsCcnStatus().substring(0, water.getCsCcnStatus().length() - 2);
                if (seq <= 9) {
                    water.setCsCcnStatus(status + MainetConstants.ZERO + seq);
                } else {
                    water.setCsCcnStatus(status + seq);
                }
            }
        }
        return water;
    }

    private void updateCsmrInfoGroupAndRateCode(TbWtCsmrInfoDTO csmrInfo,TbMeterMas meterMas, Long serviceId, Organisation organisation,
            TbWtCsmrInfoEntity water , Long empId,String refNo,String ApprovalFlag) {

        TbWtCsmrInfoEntity entity = new TbWtCsmrInfoEntity();
        BeanUtils.copyProperties(csmrInfo, entity);
        if(entity.getCsCcn()==null) {
        setCommonData(csmrInfo, organisation, water, entity);
        
        /* this block is used for generating multiple CCN for each P-form */
        if (entity.getRemark() != null && /*!refNo.equals(entity.getRemark())*/ entity.getApmApplicationId() == null) { 
            entity.setCsIdn(null);
            entity.getAddress().setCsAddId(null);
            entity.getAddress().setCsIdn(entity);
            if (entity.getOwnerList() != null &&
                    !entity.getOwnerList().isEmpty()) {
                entity.getOwnerList().forEach(owner -> {
                    owner.setCao_id(null);
                    owner.setCsIdn(entity);
                });
            }
            RequestDTO applnMaster = setapplicationMasterData(csmrInfo);
            applnMaster.setServiceId(serviceId);
            applnMaster.setUserId(csmrInfo.getCreatedBy());
            final Long applicationId = applicationService.createApplication(applnMaster);
            entity.setApmApplicationId(applicationId);
            csmrInfo.setApmApplicationId(applicationId);
            meterMas.setMmMtnid(null);
            entity.setCsCcn(null);
            csmrInfo.setCsCcn(null);
            entity.setApprovalDate(null);
            csmrInfo.setApprovalDate(null);
            csmrInfo.setCsDate(null);
            entity.setCsDate(null);
            
        }
        csmrInfo.setRemark(refNo);
        entity.setRemark(refNo);
        
        String type = CommonMasterUtility.getHierarchicalLookUp(entity.getCsCcnCategory1(), organisation).getLookUpCode();
        setMeterDetails(csmrInfo, meterMas, organisation, entity, type);             
        
        if (MainetConstants.FlagA.equals(ApprovalFlag)) {
            if(entity.getCsCcn()==null) {
            String ccnNumber = waterService.generateWaterConnectionNumber(entity.getApmApplicationId(), serviceId,
                    organisation.getOrgid(), entity.getLocId());
            entity.setCsCcn(ccnNumber);
            csmrInfo.setCsCcn(ccnNumber);
            }
            entity.setApprovalDate(new Date());
            csmrInfo.setApprovalDate(entity.getApprovalDate());
        }
        
        if(!StringUtils.isEmpty(entity.getReceiptNo())) {
            TbServiceReceiptMasEntity receipt= receiptRepository.getReceiptDetailByRcptNoAndOrgId(entity.getReceiptNo(), organisation.getOrgid());
            if(receipt !=null && receipt.getApmApplicationId()!=0) {
                entity.setCsCcnIdnId(receipt.getApmApplicationId());
            }                
        }else {
            entity.setCsCcnIdnId(entity.getApmApplicationId());
        }
        tbWtCsmrInfoRepository.save(entity);
       
        final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
        hist.setApmApplicationId(entity.getApmApplicationId());
        hist.setOrgId(csmrInfo.getOrgId());
        auditService.createHistory(entity, hist);
        if (MainetConstants.FlagA.equals(ApprovalFlag)) {
            preapareAndSendSmsEmail(csmrInfo, organisation, empId, type , refNo);
        }
       }
    }

    private void setCommonData(TbWtCsmrInfoDTO csmrInfo, Organisation organisation, TbWtCsmrInfoEntity water,
            TbWtCsmrInfoEntity entity) {
        entity.setCsBillScheduleId(csmrInfo.getFqID());// setting frequency

        if (csmrInfo.getCsEsWaterReq() != null) {
            entity.setCsEsWaterReq(Long.valueOf(Math.round(csmrInfo.getCsEsWaterReq()))); // water requirement
        }

        if (csmrInfo.getCsDisCap() != null) {
            entity.setCsDisCap(Long.valueOf(Math.round(csmrInfo.getCsDisCap()))); // discharge cap
        }
        TbWtCsmrAddEntity addressEntity = new TbWtCsmrAddEntity();
        BeanUtils.copyProperties(csmrInfo.getAddress(), addressEntity); //csmr address
        addressEntity.setCsIdn(entity);
        entity.setAddress(addressEntity);

        if (csmrInfo.getOwnerList() != null && !csmrInfo.getOwnerList().isEmpty()) { // slum owner list
            List<AdditionalOwnerInfo> ownerList = new ArrayList<>(0);
            for (final AdditionalOwnerInfoDTO ownerDTO : csmrInfo.getOwnerList()) {
                AdditionalOwnerInfo ownerEntity = new AdditionalOwnerInfo();
                BeanUtils.copyProperties(ownerDTO, ownerEntity);
                ownerList.add(ownerEntity);
            }
            entity.setOwnerList(ownerList);
        }
        if(!csmrInfo.getCcnCategoryDesc().equals("Construction") && !org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getRateCode())) {
        entity.setCsRateCode(Long.valueOf(csmrInfo.getRateCode()));
        entity.setCsRateId(entity.getCsRateCode());//Rate Code and Rate Id is same
        entity.setCsMeteredCcn(CommonMasterUtility.getIdFromPrefixLookUpDesc(csmrInfo.getMeterNonMeter(),
                MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE, organisation));
        }
        if(!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getRule())) {
                entity.setRule(CommonMasterUtility.getCPDDescription(Long.valueOf(csmrInfo.getRule()),
                                        PrefixConstants.D2KFUNCTION.ENGLISH_DESC, organisation.getOrgid()));
                }
        if (water != null) {
            entity.setCsParentId(water);
            entity.setCsLink(water.getCsCcn());
        }else {
            if(org.apache.commons.lang3.StringUtils.isNotEmpty(csmrInfo.getCsLink())) {
                TbWtCsmrInfoEntity parentEntity = tbWtCsmrInfoRepository.getCsmrInfoByCsCcn(csmrInfo.getCsLink());
                if(parentEntity!=null) {
                    entity.setCsParentId(parentEntity);
                    entity.setCsLink(parentEntity.getCsCcn());
                }
            }else {
                entity.setCsLink(null);
            }
                }
    }

	private void setMeterDetails(TbWtCsmrInfoDTO csmrInfo, TbMeterMas meterMas, Organisation organisation,TbWtCsmrInfoEntity entity, String type) {
		TbMeterMasEntity meterMaster = new TbMeterMasEntity();    
		BeanUtils.copyProperties(meterMas, meterMaster);
		if(type.equals("C") || type.equals("L") || csmrInfo.getCsCcnStatus().startsWith("CP")) { //As Per Aqua Super Logic ; MeterLess connection having default meter details        	
        	Long mMake =CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.UCN,MainetConstants.NewWaterServiceConstants.METER_MAKE, organisation.getOrgid());
        	Long mOwnership=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.UNMETERED,MainetConstants.NewWaterServiceConstants.METER_OWNERSHIP, organisation.getOrgid());
        	Long mSize=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.DEFAULT_METER_SIZE,MainetConstants.NewWaterServiceConstants.METER_SIZE, organisation.getOrgid());
        	String meterNo=MainetConstants.NewWaterServiceConstants.DEFAULT_METER_NUMBER;
        	meterMaster.setMmMtrmake(mMake.toString());
        	meterMaster.setMmOwnership(mOwnership);
        	meterMaster.setMmMeterSizeId(mSize);
        	meterMaster.setMmMtrno(meterNo);
        } 
    
                if(meterMaster.getMmMtnid() == null) {
                Long meterId = seqGenFunctionUtility.generateJavaSequenceNo("WT", "TB_WT_METER_MAS", "METER_ID", null, null);
                meterMaster.setMmMtnid(meterId);
                }
                meterMaster = meterMasRepository.save(meterMaster);
                entity.setCsMeterId(meterMaster.getMmMtnid());
                entity.setCsMeterSize(meterMas.getMmMeterSizeId());
        
        }

    private RequestDTO setapplicationMasterData(TbWtCsmrInfoDTO csmrInfo) {
        RequestDTO reqDTO = new RequestDTO();
        reqDTO.setmName(csmrInfo.getCsMname());
        reqDTO.setfName(csmrInfo.getCsName());
        reqDTO.setlName(csmrInfo.getCsLname());
        reqDTO.setEmail(csmrInfo.getCsEmail());
        // reqDTO.setMobileNo(csmrInfo.getc);
        if(csmrInfo.getCsTitle()!=null) 
        reqDTO.setTitleId(Long.valueOf(csmrInfo.getCsTitle()));        
        reqDTO.setAreaName(csmrInfo.getAddress().getCsAddressLine1());
        reqDTO.setCityName(csmrInfo.getAddress().getCsAddressLine2());
        reqDTO.setRoadName(csmrInfo.getAddress().getCsAddressLine3());
        reqDTO.setBldgName(csmrInfo.getAddress().getCsAddressLine4());
        if(csmrInfo.getAddress().getCsPinCode()!=null)
        reqDTO.setPincodeNo(Long.valueOf(csmrInfo.getAddress().getCsPinCode()));
        reqDTO.setUid(csmrInfo.getCsUid());
        reqDTO.setUserId(csmrInfo.getCreatedBy());
        reqDTO.setLangId(Long.valueOf(MainetConstants.ENGLISH));
        reqDTO.setOrgId(csmrInfo.getOrgId());
        reqDTO.setPayStatus(MainetConstants.FlagY);
        return reqDTO;

    }

    @Override
    @Transactional
    public void saveMemberApproval(TbWtCsmrInfoDTO csmrInfo, Long serviceId, Long empId, String decision) {
        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            TbWtCsmrInfoEntity entity = tbWtCsmrInfoRepository.findOne(csmrInfo.getCsIdn());
            entity.setCsCodDwzId1(csmrInfo.getCsCodDwzId1());
            entity.getOwnerList().forEach(entityOwner -> {
                csmrInfo.getOwnerList().forEach(dtoOwner -> {
                    if (dtoOwner.getCao_id().equals(entityOwner.getCao_id())) {
                        entityOwner.setRemark(dtoOwner.getRemark());
                        entityOwner.setMemStatus(dtoOwner.getMemStatus());
                        entityOwner.setDocStatus(dtoOwner.getDocStatus());
                        if(dtoOwner.getWtReqEligbl()!=null) {
                        	entityOwner.setWtReqEligbl(dtoOwner.getWtReqEligbl());
                        }
                    }
                });
            });
        }
        waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), csmrInfo.getOrgId(),
                empId, serviceId, null);
    }

    @Override
    @Transactional
    public void saveProcessFiveData(TbWtCsmrInfoDTO csmrInfo, Map<Long, List<TbWtPformDTO>> pformMap, Long serviceId, Long empId,
            Organisation organisation, String decision ) {
        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            Date date = new Date();
            List<TbWtPform5> pformEntity = new ArrayList<>(0);
            pformMap.forEach((k, pform) -> {
                pform.stream().filter(p -> p.getCondNo() != null && !p.getCondNo().isEmpty()).forEach(dto -> {
                    TbWtPform5 pformEnt = new TbWtPform5();
                    String type= CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsCcnCategory1(), organisation.getOrgid()).getLookUpCode();
                    setAmountSection(dto,type);
                    BeanUtils.copyProperties(dto, pformEnt);
                    pformEnt.setProcessFourId(k);
                    if (pformEnt.getPformId() != null && pformEnt.getPformId() > 0l) {
                        pformEnt.setUpdatedBy(empId);
                        pformEnt.setUpdatedDate(date);
                    } else {
                        pformEnt.setOrgId(organisation.getOrgid());
                        pformEnt.setCreatedBy(empId);
                        pformEnt.setCreatedDate(date);
                        pformEnt.setIsDeleted(MainetConstants.FlagN);
                    }
                    pformEnt.setIdnNo(csmrInfo.getApmApplicationId().toString());
                    pformEntity.add(pformEnt);
                });
                pform.stream()
                        .filter(p -> (p.getCondNo() == null || p.getCondNo().isEmpty()) && p.getPformId() != null
                                && p.getPformId() > 0l)
                        .forEach(dto -> {
                            TbWtPform5 pformEnt = pformRepository.findByPformId(dto.getPformId());                            
                            pformEnt.setUpdatedBy(empId);
                            pformEnt.setUpdatedDate(date);
                            pformEnt.setIsDeleted(MainetConstants.FlagY);
                            pformEntity.add(pformEnt);
                        });
            });
        pformRepository.save(pformEntity);
        }
       waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), organisation.getOrgid(), empId, serviceId, null);
    }
    
    @Override
    @Transactional
    public void updateProcessFiveData(TbWtCsmrInfoDTO csmrInfo, Map<Long, List<TbWtPformDTO>> pformMap,final Long serviceId,final Long empId,
            Organisation organisation,final String flag) {        
            Date date = new Date();
            List<TbWtPform5> pformEntity = new ArrayList<>(0);
            pformMap.forEach((k, pform) -> {
                pform.stream().filter(p -> p.getCondNo() != null && !p.getCondNo().isEmpty()).forEach(dto -> {
                    TbWtPform5 pformEnt = new TbWtPform5();
                    String type= CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsCcnCategory1(), organisation.getOrgid()).getLookUpCode();
                    setAmountSection(dto,type);
                    BeanUtils.copyProperties(dto, pformEnt);
                    pformEnt.setProcessFourId(k);
                    if (pformEnt.getPformId() != null && pformEnt.getPformId() > 0l) {
                        pformEnt.setUpdatedBy(empId);
                        pformEnt.setUpdatedDate(date);
                    } else {
                        pformEnt.setOrgId(organisation.getOrgid());
                        pformEnt.setCreatedBy(empId);
                        pformEnt.setCreatedDate(date);
                        pformEnt.setIsDeleted(MainetConstants.FlagN);
                    }
                    if(flag.equals("APPROVAL")) {
                    	pformEnt.setApprovalDate(new Date());
                    	pformEnt.setApprovalBy(empId);
                    }else if(flag.equals("ISSUED")) {
                    	pformEnt.setIssuedDate(new Date());
                    }
                    pformEnt.setIdnNo(csmrInfo.getApmApplicationId().toString());
                    pformEntity.add(pformEnt);
                });
                pform.stream()
                        .filter(p -> (p.getCondNo() == null || p.getCondNo().isEmpty()) && p.getPformId() != null
                                && p.getPformId() > 0l)
                        .forEach(dto -> {
                            TbWtPform5 pformEnt = new TbWtPform5();
                            BeanUtils.copyProperties(dto, pformEnt);
                            pformEnt.setCondNo("NA");
                            pformEnt.setUpdatedBy(empId);
                            pformEnt.setUpdatedDate(date);
                            pformEnt.setIsDeleted(MainetConstants.FlagY);
                            if(flag.equals("APPROVAL")) {
                            	pformEnt.setApprovalDate(new Date());
                            	pformEnt.setApprovalBy(empId);
                            }else if(flag.equals("ISSUED")) {
                            	pformEnt.setIssuedDate(new Date());
                            }
                            pformEntity.add(pformEnt);
                        });
            });
        if (!pformEntity.isEmpty()) {
            pformRepository.save(pformEntity);
        }
    }

    private void setAmountSection(TbWtPformDTO dto,String type) {
        if (StringUtils.isEmpty(dto.getChargeFlag1())) {
            dto.setChargesSection1(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag2())) {
            dto.setChargesSection2(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag3())) {
            dto.setChargesSection3(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag4())) {
            dto.setChargesSection4(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag5())) {
            dto.setChargesSection5(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag6())) {
            dto.setChargesSection6(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag7())) {
            dto.setChargesSection7(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag8())) {
            dto.setChargesSection8(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag9())) {
            dto.setChargesSection9(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag10())) {
            dto.setChargesSection10(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag11())) {
        	if(type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP)) {
            dto.setChargesSection11(null);
        	}else {
        		  dto.setChargesSectionEnterable1(null);
                  dto.setChargesSectionLbl1(null);
        	}
        }
        if (StringUtils.isEmpty(dto.getChargeFlag12())) {
        	if(type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP)) {
            dto.setChargesSection12(null);
        	}else {
        		 dto.setChargesSectionEnterable2(null);
                 dto.setChargesSectionLbl2(null);
        	}
        }
        if (StringUtils.isEmpty(dto.getChargeFlag13())) {
        	if(type.equals(MainetConstants.FlagR) || type.equals(MainetConstants.NON_RESIDENTIAL)) {
        		 dto.setChargesSectionEnterable2(null);
                 dto.setChargesSectionLbl2(null);
        	}else {
            dto.setChargesSection13(null);
        	}
        }        
        //in case of Humanitary and Permanent it will set null 
        if (StringUtils.isEmpty(dto.getChargeFlag14()) && (type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP))) {
            dto.setChargesSectionEnterable1(null);
            dto.setChargesSectionLbl1(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag15()) && (type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP))) {
            dto.setChargesSectionEnterable2(null);
            dto.setChargesSectionLbl2(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag16()) && (type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP))) {
            dto.setChargesSectionEnterable3(null);
            dto.setChargesSectionLbl3(null);
        }
        if (StringUtils.isEmpty(dto.getChargeFlag17()) && (type.equals(MainetConstants.FlagH) || type.equals(MainetConstants.FlagP))) {
            dto.setChargesSectionEnterable4(null);
            dto.setChargesSectionLbl4(null);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProcessFourDTO> getProcessFourData(String applicationId, Organisation organisation) {

        List<ProcessFourDTO> processFourList = new ArrayList<>(0);

        List<TbWtProc4i> process4Mas = tbWtP4Proc4iRepository.findByIdnNo(applicationId);
        process4Mas.forEach(processFourMas -> {
            ProcessFourDTO processfourDTO = fetchProcessFourDetData(processFourMas, organisation);

            processFourList.add(processfourDTO);
        });

        return processFourList;
    }

    private ProcessFourDTO fetchProcessFourDetData(TbWtProc4i processFourMas, Organisation organisation) {
        ProcessFourDTO processfourDTO = new ProcessFourDTO();
        TbWtProc4iDTO process4MasterDto = null;
        TbWtConnDesignDTO design = null;
        List<TbWtP4CommDepositDTO> comDeposit = new ArrayList<>(0);
        TbWtP4ResiDepositDTO resDeposit = null;
        List<TbWtP4FraudulentDTO> fraudulent = new ArrayList<>(0);
        List<TbWtP4MisuseDTO> misuse = new ArrayList<>(0);
        TbWtStoragesTankDTO storage = null;
        TbWtProc4jDTO printSelect = null;
        List<TbWtProc4ReqCalDTO> requirementCalRes = new ArrayList<>(0);
        List<TbWtProc4ReqCalDTO> requirementCalCom = new ArrayList<>(0);
        List<TbWtProc4ReqCalDTO> requirementCalResStorage = new ArrayList<>(0);
        List<TbWtProc4ReqCalDTO> requirementCalComStorage = new ArrayList<>(0);

        List<TbWtP4CommDeposit> comdeposit = tbWtP4CommDepositRepository
                .findByCalculationtypefkid(processFourMas.getAbmProc4iId());
        //TbWtConnDesign designEntity = tbWtP4ConnDesignRepository.findByCalcuTypeFkid(processFourMas.getAbmProc4iId());
        TbWtConnDesign designEntity = tbWtP4ConnDesignRepository.findByCalcuTypeFkid(processFourMas.getAbmProc4iId());
        List<TbWtP4Fraudulent> fraud = tbWtP4FraudulentRepository.findByCalculationtypefkid(processFourMas.getAbmProc4iId());
        List<TbWtP4Misuse> misUse = tbWtP4MisuseRepository.findByCalculationtypefkid(processFourMas.getAbmProc4iId());
        TbWtP4ResiDeposit resDepositEntity = tbWtP4ResiDepositRepository
                .findByCalculationtypefkid(processFourMas.getAbmProc4iId());
        TbWtStoragesTank storageEntity = tbWtP4StoragesTankRepository.findByCalcuTypeFkid(processFourMas.getAbmProc4iId());
        TbWtProc4j pFormPrintRadio = tbWtP4Proc4jRepository.findByAbmConnType(processFourMas.getAbmProc4iId());
        List<TbWtP4WaterReqMas> reqMas = tbWtP4WaterReqMasRepository.findByCalcuTypeFkid(processFourMas.getAbmProc4iId());

        if (comdeposit != null && !comdeposit.isEmpty()) {
            comdeposit.forEach(comDeposite -> {
            	if(comDeposite.getIsDeleted() !=null && !comDeposite.getIsDeleted().equals(MainetConstants.FlagY)) {
                TbWtP4CommDepositDTO comDepositDto = new TbWtP4CommDepositDTO();
                BeanUtils.copyProperties(comDeposite, comDepositDto);
                comDeposit.add(comDepositDto);
            	}
            });
        }
        if (fraud != null && !fraud.isEmpty()) {
            fraud.forEach(fraudulentEntity -> {
            	if(fraudulentEntity.getIsDeleted() !=null && !fraudulentEntity.getIsDeleted().equals(MainetConstants.FlagY)) {
                TbWtP4FraudulentDTO fraudulentDto = new TbWtP4FraudulentDTO();
                BeanUtils.copyProperties(fraudulentEntity, fraudulentDto);
                fraudulent.add(fraudulentDto);
            	}
            });
            processfourDTO.setFraudulentwater(MainetConstants.FlagY);
        } else {
            processfourDTO.setFraudulentwater(MainetConstants.FlagN);
        }
        if (misUse != null && !misUse.isEmpty()) {
            misUse.forEach(misUseEntity -> {
            	if(misUseEntity.getIsDeleted() !=null && !misUseEntity.getIsDeleted().equals(MainetConstants.FlagY)) {
                TbWtP4MisuseDTO misuseDto = new TbWtP4MisuseDTO();
                BeanUtils.copyProperties(misUseEntity, misuseDto);
                misuse.add(misuseDto);
            	}
            });
            processfourDTO.setMisusewater(MainetConstants.FlagY);
        } else {
            processfourDTO.setMisusewater(MainetConstants.FlagN);
        }
        if (reqMas != null && !reqMas.isEmpty()) {
            reqMas.forEach(req -> {
            	if(req.getIsDeleted() !=null && !req.getIsDeleted().equals(MainetConstants.FlagY)) {
                if (MainetConstants.FlagC.equals(req.getRequirementCalType())) {
                    TbWtProc4ReqCalDTO com = new TbWtProc4ReqCalDTO();
                    BeanUtils.copyProperties(req, com);
                    requirementCalCom.add(com);
                    processfourDTO.setBuildingName(req.getWingName());
                    if (req.getBuildingNo() != null) {
                        processfourDTO.setBuildingNo(Long.valueOf(req.getBuildingNo()));
                        processfourDTO.setBuildingNoDesc(CommonMasterUtility
                                .getNonHierarchicalLookUpObject(Long.valueOf(req.getBuildingNo()), organisation).getLookUpDesc());
                    }

                    setFloorDetails(req, com);
                } else if (MainetConstants.FlagR.equals(req.getRequirementCalType())) {
                    TbWtProc4ReqCalDTO res = new TbWtProc4ReqCalDTO();
                    BeanUtils.copyProperties(req, res);
                    requirementCalRes.add(res);
                    processfourDTO.setBuildingName(req.getWingName());
                    if (req.getBuildingNo() != null) {
                        processfourDTO.setBuildingNo(Long.valueOf(req.getBuildingNo()));
                        processfourDTO.setBuildingNoDesc(CommonMasterUtility
                                .getNonHierarchicalLookUpObject(Long.valueOf(req.getBuildingNo()), organisation).getLookUpDesc());
                    }
                    setFloorDetails(req, res);
                }else if (MainetConstants.FlagCS.equals(req.getRequirementCalType())) {
                    TbWtProc4ReqCalDTO com = new TbWtProc4ReqCalDTO();
                    BeanUtils.copyProperties(req, com);
                    requirementCalComStorage.add(com);
                    processfourDTO.setBuildingName(req.getWingName());
                    if (req.getBuildingNo() != null) {
                        processfourDTO.setBuildingNo(Long.valueOf(req.getBuildingNo()));
                        processfourDTO.setBuildingNoDesc(CommonMasterUtility
                                .getNonHierarchicalLookUpObject(Long.valueOf(req.getBuildingNo()), organisation).getLookUpDesc());
                    }

                    setFloorDetails(req, com);
                } 
                else if (MainetConstants.FlagRS.equals(req.getRequirementCalType())) {
                    TbWtProc4ReqCalDTO res = new TbWtProc4ReqCalDTO();
                    BeanUtils.copyProperties(req, res);
                    requirementCalResStorage.add(res);
                    processfourDTO.setBuildingName(req.getWingName());
                    if (req.getBuildingNo() != null) {
                        processfourDTO.setBuildingNo(Long.valueOf(req.getBuildingNo()));
                        processfourDTO.setBuildingNoDesc(CommonMasterUtility
                                .getNonHierarchicalLookUpObject(Long.valueOf(req.getBuildingNo()), organisation).getLookUpDesc());
                    }
                    setFloorDetails(req, res);
                }
            	}
            });
        }

        if (designEntity != null) {
        	design = new TbWtConnDesignDTO();
        	BeanUtils.copyProperties(designEntity, design);
        }
        if (resDepositEntity != null) {
        	resDeposit= new TbWtP4ResiDepositDTO();
            BeanUtils.copyProperties(resDepositEntity, resDeposit);
        }
        if (storageEntity != null) {
        	storage = new TbWtStoragesTankDTO();
        	 BeanUtils.copyProperties(storageEntity, storage);
        }           
        if (pFormPrintRadio != null) {
        	printSelect= new TbWtProc4jDTO();
            BeanUtils.copyProperties(pFormPrintRadio, printSelect);
        }
        if (processFourMas != null) {
        	process4MasterDto= new TbWtProc4iDTO();
            BeanUtils.copyProperties(processFourMas, process4MasterDto);
        }

        processfourDTO.setComDeposit(comDeposit);
        processfourDTO.setResDeposit(resDeposit);
        processfourDTO.setMisuse(misuse);
        processfourDTO.setFraudulent(fraudulent);
        processfourDTO.setDesign(design);
        processfourDTO.setStorage(storage);
        processfourDTO.setPformPrintSel(printSelect);
        processfourDTO.setRequirementCalRes(requirementCalRes);
        processfourDTO.setRequirementCalCom(requirementCalCom);
        processfourDTO.setRequirementCalResStorage(requirementCalResStorage);
        processfourDTO.setRequirementCalComStorage(requirementCalComStorage);
        processfourDTO.setProcess4Master(process4MasterDto);
        return processfourDTO;
    }

    private void setFloorDetails(TbWtP4WaterReqMas req, TbWtProc4ReqCalDTO res) {
        List<TbWtProc4ReqDetDTO> floor = new ArrayList<>(0);
        req.getFloorMas().forEach(floorMas -> {
            TbWtProc4ReqDetDTO floors = new TbWtProc4ReqDetDTO();
            BeanUtils.copyProperties(floorMas, floors);
            List<TbWtProc4ReqInputDTO> inputNo = new ArrayList<>(0);
            floorMas.getInputNoDet().forEach(input -> {
                TbWtProc4ReqInputDTO inputDto = new TbWtProc4ReqInputDTO();
                BeanUtils.copyProperties(input, inputDto);
                inputNo.add(inputDto);
            });
            floors.setInputNo(inputNo);
            floor.add(floors);
        });
        res.setFloor(floor);
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessThreeDTO getProcessThreeData(String applicationId) {
        ProcessThreeDTO dto = new ProcessThreeDTO();
        List<ProcessThreeESCEligibleAreaDTO> escDTO = new ArrayList<>(0);
        List<ProcessThreeESCEWCAreaDTO> escEwcDTO = new ArrayList<>(0);
        List<ProcessThreeProRataDTO> proRataDTO = new ArrayList<>(0);
        List<ProcessThreeTotalAreaDTO> totalEscEwcDTO = new ArrayList<>(0);
        List<TbWtEscewc> escEwcList = process3EscEwcReposiory.findByIdnNo(applicationId);
        List<TbWtProc2b> escList = process3EscRepository.findByIdnNo(applicationId);
        List<TbWtProc2c> proRataList = process3ProRataRepository.findByIdnNo(applicationId);
        if (escEwcList != null && !escEwcList.isEmpty()) {
            escEwcList.forEach(ewc -> {
                ProcessThreeESCEWCAreaDTO ewcDto = new ProcessThreeESCEWCAreaDTO();
                BeanUtils.copyProperties(ewc, ewcDto);
                escEwcDTO.add(ewcDto);
                
                ProcessThreeTotalAreaDTO totalDto = new ProcessThreeTotalAreaDTO();
                BeanUtils.copyProperties(ewc, totalDto);
                totalEscEwcDTO.add(totalDto);
            });
        } else if (escList != null && !escList.isEmpty()) {
            escList.forEach(esc -> {
                ProcessThreeESCEligibleAreaDTO escDto = new ProcessThreeESCEligibleAreaDTO();
                BeanUtils.copyProperties(esc, escDto);
                escDTO.add(escDto);
            });
        }
        if (proRataList != null && !proRataList.isEmpty()) {
            proRataList.forEach(prorata -> {
                ProcessThreeProRataDTO proDto = new ProcessThreeProRataDTO();
                BeanUtils.copyProperties(prorata, proDto);
                proRataDTO.add(proDto);
            });
        }
        dto.setEscEwcDTO(escEwcDTO);
        dto.setEscDTO(escDTO);
        dto.setProRataDTO(proRataDTO);
        dto.setTotalEscEwcDTO(totalEscEwcDTO);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessOneDTO getProcessOneData(String applicationId) {
        ProcessOneDTO dto = new ProcessOneDTO();
        ProcessOneEntity entity = processOneRepository.findByIdnNo(applicationId);
        if (entity != null)
            BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessTwoMasDTO getProcessTwoMasDto(String applicationId) {
        ProcessTwoMasDTO dto = new ProcessTwoMasDTO();
        Optional<ProcessTwoMasEntity> processMas = processTwoMasRepository.findByIdnNo(applicationId);
        if (processMas.isPresent())
            BeanUtils.copyProperties(processMas.get(), dto);
        dto.setTempheDate(Utility.dateToString(dto.getHeNocDate()));
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProcessTwoDetDTO> getProcessTwoDetDto(String applicationId) {
        List<ProcessTwoDetDTO> listDto = new ArrayList<>(0);
        List<ProcessTwoDetEntity> processTwoDet = processTwoDetRepository.findByIdnNo(applicationId);
        if (processTwoDet != null && !processTwoDet.isEmpty()) {
            processTwoDet.forEach(entity -> {
                ProcessTwoDetDTO dto = new ProcessTwoDetDTO();
                BeanUtils.copyProperties(entity, dto);
                listDto.add(dto);
            });
        }
        return listDto;
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessThreeBlockPeriodDTO getBlockPeriod(String applicationId) {
        ProcessThreeBlockPeriodDTO dto = new ProcessThreeBlockPeriodDTO();
        TbWtEscewcBlkPeriod blockPeriod = process3BlockPeriodRepository.findByIdnNo(applicationId);
        if (blockPeriod != null)
            BeanUtils.copyProperties(blockPeriod, dto);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessThreeEligibilityDTO getEligibilityDTO(String applicationId) {
        ProcessThreeEligibilityDTO dto = new ProcessThreeEligibilityDTO();
        TbWtP3Eligibility eligibility = process3EligibilityRepository.findByIdnNo(applicationId);
        if (eligibility != null)
            BeanUtils.copyProperties(eligibility, dto);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProcessThreeESCEligibleAreaDTO> getEscDTO(String applicationId) {
        List<ProcessThreeESCEligibleAreaDTO> esclist = new ArrayList<>(0);
        List<TbWtProc2b> escList = process3EscRepository.findByIdnNo(applicationId);
        if (escList != null && !escList.isEmpty()) {
            escList.forEach(esc -> {
                ProcessThreeESCEligibleAreaDTO dto = new ProcessThreeESCEligibleAreaDTO();
                BeanUtils.copyProperties(esc, dto);
                esclist.add(dto);
            });
        }
        return esclist;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProcessThreeESCEWCAreaDTO> getEscEwcDTO(String applicationId) {
        List<ProcessThreeESCEWCAreaDTO> ewcList = new ArrayList<>(0);
        List<TbWtEscewc> escEwcList = process3EscEwcReposiory.findByIdnNo(applicationId);
        if (escEwcList != null && !escEwcList.isEmpty()) {
            escEwcList.forEach(ewc -> {
                ProcessThreeESCEWCAreaDTO dto = new ProcessThreeESCEWCAreaDTO();
                BeanUtils.copyProperties(ewc, dto);
                ewcList.add(dto);
            });
        }
        return ewcList;
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessThreeOccupancyDTO getOccupancy(String applicationId) {
        ProcessThreeOccupancyDTO dto = new ProcessThreeOccupancyDTO();
        TbWtP3Occupancy occupancy = process3OccupancyRepository.findByIdnNo(applicationId);
        if (occupancy != null)
            BeanUtils.copyProperties(occupancy, dto);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProcessThreeProRataDTO> getProRataDTO(String applicationId) {
        List<ProcessThreeProRataDTO> proList = new ArrayList<>();
        List<TbWtProc2c> proRataList = process3ProRataRepository.findByIdnNo(applicationId);
        if (proRataList != null && !proRataList.isEmpty()) {
            proRataList.forEach(pro -> {
                ProcessThreeProRataDTO dto = new ProcessThreeProRataDTO();
                BeanUtils.copyProperties(pro, dto);
                proList.add(dto);
            });
        }
        return proList;
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessThreeTotalAreaDTO getTotalAreaDTO(String applicationId) {
        ProcessThreeTotalAreaDTO dto = new ProcessThreeTotalAreaDTO();
        TbWtProc2b1 totalArea = process3TotalAreaRepository.findByIdnNo(applicationId);
        if (totalArea != null)
            BeanUtils.copyProperties(totalArea, dto);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TbWtPformMasterDto> fetchPformMaster(Long serviceId, Long csCcnCategory1) {
        List<TbWtPformMasterDto> pformList = new ArrayList<>(0);
        List<TbWtPformMaster> pformMaster = null;
        if (csCcnCategory1 != null) {
            pformMaster = tbWtPformMasterRepository.fetchPformMaster(serviceId, csCcnCategory1);
        } else {
            pformMaster = tbWtPformMasterRepository.fetchPformMaster(serviceId);
        }
        pformMaster.forEach(pform -> {
            TbWtPformMasterDto dto = new TbWtPformMasterDto();
            BeanUtils.copyProperties(pform, dto);
            pformList.add(dto);
        });
        return pformList;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TbWtPformDTO> getPformEditData(String appNO,String connType, long orgid, List<TbWtPformMasterDto> master) {
        List<TbWtPformDTO> dtoList = new ArrayList<>(0);
        List<TbWtPform5> pformEntity = pformRepository.findByIdnNo(appNO);

        if (pformEntity != null && !pformEntity.isEmpty()) {

            Map<Long, List<TbWtPform5>> pformMaster = pformEntity.stream().collect(
                    Collectors.groupingBy(TbWtPform5::getProcessFourId, HashMap::new,
                            Collectors.toCollection(ArrayList::new)));

            pformMaster.forEach((k, value) -> {

                master.forEach(pform -> {
                    AtomicBoolean found = new AtomicBoolean(false);
                    value.forEach(entity -> {
                        if (pform.getConditionCode().equals(entity.getCondNo())) {
                            TbWtPformDTO dto = new TbWtPformDTO();
                            BeanUtils.copyProperties(entity, dto);
                            setAmountSectionEdit(connType,dto);
                            dtoList.add(dto);
                            found.set(true);
                        }
                    });
                    if (!found.get()) {
                        TbWtPformDTO dto = new TbWtPformDTO();
                        dto.setProcessFourId(k);
                        dtoList.add(dto);
                    }
                });

            });
        }
        return dtoList;
    }

    private void setAmountSectionEdit(String connType,TbWtPformDTO dto) {
        if (!StringUtils.isEmpty(dto.getChargesSection1())) {
            dto.setChargeFlag1(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection2())) {
            dto.setChargeFlag2(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection3())) {
            dto.setChargeFlag3(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection4())) {
            dto.setChargeFlag4(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection5())) {
            dto.setChargeFlag5(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection6())) {
            dto.setChargeFlag6(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection7())) {
            dto.setChargeFlag7(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection8())) {
            dto.setChargeFlag8(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection9())) {
            dto.setChargeFlag9(MainetConstants.FlagY);
        }
        if (!StringUtils.isEmpty(dto.getChargesSection10())) {
            dto.setChargeFlag10(MainetConstants.FlagY);
		}

		if (connType.equals(MainetConstants.FlagH) || connType.equals(MainetConstants.FlagP)) {
			if (!StringUtils.isEmpty(dto.getChargesSection11())) {
				dto.setChargeFlag11(MainetConstants.FlagY);
			}
			if (!StringUtils.isEmpty(dto.getChargesSection12())) {
				dto.setChargeFlag12(MainetConstants.FlagY);
			}
		}

		if (!StringUtils.isEmpty(dto.getChargesSectionEnterable1())) {
			if (connType.equals(MainetConstants.FlagH) || connType.equals(MainetConstants.FlagP)) {
				dto.setChargeFlag14(MainetConstants.FlagY);
			} else {
				dto.setChargeFlag11(MainetConstants.FlagY);
			}

		}
		if (!StringUtils.isEmpty(dto.getChargesSectionEnterable2())) {
			if (connType.equals(MainetConstants.FlagH) || connType.equals(MainetConstants.FlagP)) {
				dto.setChargeFlag15(MainetConstants.FlagY);
			} else {
				dto.setChargeFlag12(MainetConstants.FlagY);
			}
		}
		if (!StringUtils.isEmpty(dto.getChargesSectionEnterable3())) {
			if (connType.equals(MainetConstants.FlagH) || connType.equals(MainetConstants.FlagP)) {
				dto.setChargeFlag16(MainetConstants.FlagY);
			} else if (connType.equals(MainetConstants.FlagR) || connType.equals(MainetConstants.NON_RESIDENTIAL)) {
				dto.setChargeFlag13(MainetConstants.FlagY);
			}
		}
		if (!StringUtils.isEmpty(dto.getChargesSectionEnterable4())) {
			dto.setChargeFlag17(MainetConstants.FlagY);
		}
    }

    @Override
    @Transactional
    public List<ReceivableDemandEntryDTO> saveProcessApproval(TbWtCsmrInfoDTO csmrInfo, Long serviceId, Long empId,
            Organisation organisation,
            Map<Long, List<TbWtPformDTO>> pformmap, List<TbTaxMas> taxList, String macAddress, String decision) {

        List<ReceivableDemandEntryDTO> demand = new ArrayList<>(0);

        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            Date date = new Date();
            Long securityDeposit = null;
            Long proRata = null;
            for (TbTaxMas tax : taxList) {
                String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(tax.getTaxDescId(), organisation)
                        .getLookUpCode();
                if ("DFPC".equals(taxNameCode)) {//Defect #120099 - as DFPC is tax description id assign against security deposit (Deposit against failure of payment by cash)
                    securityDeposit = tax.getTaxId();
                } else if ("PRO".equals(taxNameCode)) {
                    proRata = tax.getTaxId();
                }
            }
            final Long securityDepositTaxId = securityDeposit;

            final Long proRataTaxId = proRata;
            
            final String connType= CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsCcnCategory1(), organisation.getOrgid()).getLookUpCode();

            pformmap.forEach((k, pformData) -> {
                ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
                List<ReceivableDemandEntryDetailsDTO> rcvblDemandList = new ArrayList<>();
                AtomicDouble totalAmount = new AtomicDouble(0);
                pformData.forEach(dto -> {
                    if (!StringUtils.isEmpty(dto.getChargeFlag1()) && !dto.getChargesSectionChrg1().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg1());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection1()));
                        totalAmount.getAndAdd(dto.getChargesSection1());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag2()) && !dto.getChargesSectionChrg2().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg2());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection2()));
                        totalAmount.getAndAdd(dto.getChargesSection2());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);                        
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag3()) && !dto.getChargesSectionChrg3().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg3());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection3()));
                        totalAmount.getAndAdd(dto.getChargesSection3());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag4()) && !dto.getChargesSectionChrg4().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg4());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection4()));
                        totalAmount.getAndAdd(dto.getChargesSection4());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag5()) && !dto.getChargesSectionChrg5().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg5());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection5()));
                        totalAmount.getAndAdd(dto.getChargesSection5());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag6()) && !dto.getChargesSectionChrg6().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg6());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection6()));
                        totalAmount.getAndAdd(dto.getChargesSection6());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag7()) && !dto.getChargesSectionChrg7().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg7());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection7()));
                        totalAmount.getAndAdd(dto.getChargesSection7());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag8()) && !dto.getChargesSectionChrg8().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg8());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection8()));
                        totalAmount.getAndAdd(dto.getChargesSection8());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag9()) && !dto.getChargesSectionChrg9().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg9());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection9()));
                        totalAmount.getAndAdd(dto.getChargesSection9());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    if (!StringUtils.isEmpty(dto.getChargeFlag10()) && !dto.getChargesSectionChrg10().equals(0L)) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(dto.getChargesSectionChrg10());
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection10()));
                        totalAmount.getAndAdd(dto.getChargesSection10());
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        rcvblDemandList.add(rcvblDemand);
                    }
                    
					if (!StringUtils.isEmpty(dto.getChargeFlag11())) {
						ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
						if (connType.equals(MainetConstants.FlagP) || connType.equals(MainetConstants.FlagH)) {
							rcvblDemand.setTaxId(dto.getChargesSectionChrg11());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection11()));
							totalAmount.getAndAdd(dto.getChargesSection11());
						} else {
							rcvblDemand.setTaxId(dto.getChargesSectionLbl1());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSectionEnterable1()));
							totalAmount.getAndAdd(dto.getChargesSectionEnterable1());
						}
						setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
						if(!rcvblDemand.getTaxId().equals(0L))
						rcvblDemandList.add(rcvblDemand);
					}
					if (!StringUtils.isEmpty(dto.getChargeFlag12())) {
						ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
						if (connType.equals(MainetConstants.FlagP) || connType.equals(MainetConstants.FlagH)) {
							rcvblDemand.setTaxId(dto.getChargesSectionChrg12());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection12()));
							totalAmount.getAndAdd(dto.getChargesSection12());
						} else {
							rcvblDemand.setTaxId(dto.getChargesSectionLbl2());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSectionEnterable2()));
							totalAmount.getAndAdd(dto.getChargesSectionEnterable2());
						}
						setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
						if(!rcvblDemand.getTaxId().equals(0L))
						rcvblDemandList.add(rcvblDemand);
					}
					if (!StringUtils.isEmpty(dto.getChargeFlag13())) {
						ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
						if (connType.equals(MainetConstants.FlagP) || connType.equals(MainetConstants.FlagH)) {
							rcvblDemand.setTaxId(dto.getChargesSectionChrg13());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSection13()));
							totalAmount.getAndAdd(dto.getChargesSection13());
						} else {
							rcvblDemand.setTaxId(dto.getChargesSectionLbl3());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSectionEnterable3()));
							totalAmount.getAndAdd(dto.getChargesSectionEnterable3());
						}

						setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
						if(!rcvblDemand.getTaxId().equals(0L))
						rcvblDemandList.add(rcvblDemand);
					}   
					if (connType.equals(MainetConstants.FlagP) || connType.equals(MainetConstants.FlagH)) {
						if (!StringUtils.isEmpty(dto.getChargeFlag14())) {
							ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
							rcvblDemand.setTaxId(dto.getChargesSectionLbl1());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSectionEnterable1()));
							totalAmount.getAndAdd(dto.getChargesSectionEnterable1());
							setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
							if(!rcvblDemand.getTaxId().equals(0L))
							rcvblDemandList.add(rcvblDemand);
						}
						if (!StringUtils.isEmpty(dto.getChargeFlag15())) {
							ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
							rcvblDemand.setTaxId(dto.getChargesSectionLbl2());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSectionEnterable2()));
							totalAmount.getAndAdd(dto.getChargesSectionEnterable2());
							setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
							if(!rcvblDemand.getTaxId().equals(0L))
							rcvblDemandList.add(rcvblDemand);
						}
						if (!StringUtils.isEmpty(dto.getChargeFlag16())) {
							ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
							rcvblDemand.setTaxId(dto.getChargesSectionLbl3());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSectionEnterable3()));
							totalAmount.getAndAdd(dto.getChargesSectionEnterable3());
							setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
							if(!rcvblDemand.getTaxId().equals(0L))
							rcvblDemandList.add(rcvblDemand);
						}
						if (!StringUtils.isEmpty(dto.getChargeFlag17())) {
							ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
							rcvblDemand.setTaxId(dto.getChargesSectionLbl4());
							rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargesSectionEnterable4()));
							totalAmount.getAndAdd(dto.getChargesSectionEnterable4());
							setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
							if(!rcvblDemand.getTaxId().equals(0L))
							rcvblDemandList.add(rcvblDemand);
						}
					}
                    if (dto.getSecDepLabRs() != null && dto.getSecDepLabRs() > 0d) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(securityDepositTaxId);
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getSecDepLabRs()));
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        totalAmount.getAndAdd(dto.getSecDepLabRs());
                        if(!rcvblDemand.getTaxId().equals(0L))
                        rcvblDemandList.add(rcvblDemand);
                    }
                    Double securityDepositAmount = 0d;
                    if (dto.getSecurityDepositsRs1() != null && dto.getSecurityDepositsRs1() > 0d) {
                        securityDepositAmount += dto.getSecurityDepositsRs1();
                    }
                    if (dto.getSecurityDepositsRs2() != null && dto.getSecurityDepositsRs2() > 0d) {
                        securityDepositAmount += dto.getSecurityDepositsRs2();
                    }
                    if (dto.getSecurityDepositsRs3() != null && dto.getSecurityDepositsRs3() > 0d) {
                        securityDepositAmount += dto.getSecurityDepositsRs3();
                    }
                    if (dto.getSecurityDepositsRs4() != null && dto.getSecurityDepositsRs4() > 0d) {
                        securityDepositAmount += dto.getSecurityDepositsRs4();
                    }
                    if (securityDepositAmount != null && securityDepositAmount > 0d) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(securityDepositTaxId);
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(securityDepositAmount));
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        totalAmount.getAndAdd(securityDepositAmount);
                        if(!rcvblDemand.getTaxId().equals(0L))
                        rcvblDemandList.add(rcvblDemand);
                    }
                    Double proRataAmount = 0d;
                    if (dto.getPurposeRs1() != null && dto.getPurposeRs1() > 0d) {
                        proRataAmount += dto.getPurposeRs1();
                    }
                    if (dto.getPurposeRs2() != null && dto.getPurposeRs2() > 0d) {
                        proRataAmount += dto.getPurposeRs2();
                    }
                    if (dto.getPurposeRs3() != null && dto.getPurposeRs3() > 0d) {
                        proRataAmount += dto.getPurposeRs3();
                    }
                    if (proRataAmount != null && proRataAmount > 0d) {
                        ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                        rcvblDemand.setTaxId(proRataTaxId);
                        rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(proRataAmount));
                        setDetaildemandValue(rcvblDemand, empId, macAddress, organisation.getOrgid(), date);
                        totalAmount.getAndAdd(proRataAmount);
                        if(!rcvblDemand.getTaxId().equals(0L))
                        rcvblDemandList.add(rcvblDemand);
                    }

                });
                receivableDemandEntryDto.setBillDate(date);
                receivableDemandEntryDto.setIsDeleted(MainetConstants.FlagN);
                receivableDemandEntryDto.setBilligDate(date);
                receivableDemandEntryDto.setCreatedBy(empId);
                receivableDemandEntryDto.setCreatedDate(date);
                receivableDemandEntryDto.setLgIpMac(macAddress);
                receivableDemandEntryDto.setOrgid(organisation.getOrgid());
                receivableDemandEntryDto.setFaYearId(iFinancialYearService.getFinanceYearId(new Date()));
                receivableDemandEntryDto.setServiceId(serviceId);
                receivableDemandEntryDto
                        .setDeptId(departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER));
                receivableDemandEntryDto.setApplicationId(csmrInfo.getApmApplicationId());
                receivableDemandEntryDto.setRefNumber(k.toString());
                receivableDemandEntryDto.setBillAmount(BigDecimal.valueOf(totalAmount.get()));
                receivableDemandEntryDto.setNewCust(false);
                receivableDemandEntryDto.setRcvblDemandList(rcvblDemandList);
                if(totalAmount.get()<=0) {
                	throw new FrameworkException("Supplementary bill can not be generate of zero amount");
                }
                
                List <ReceivableDemandEntryDTO> billList = iReceivableDemandEntryService.getBillListByAppIdNRefNo(csmrInfo.getApmApplicationId(), k.toString(), organisation.getOrgid());
                ReceivableDemandEntryDTO supplementryBillDto = null;
                if (!billList.isEmpty()) {
                    supplementryBillDto = new ReceivableDemandEntryDTO();
                    Long billId = billList.get(0).getBillId();
                    String billNo = billList.get(0).getBillNo();
                    List<ReceivableDemandEntryDetailsDTO> detailList = billList.get(0).getRcvblDemandList();
                    BeanUtils.copyProperties(receivableDemandEntryDto, supplementryBillDto);
                    if (receivableDemandEntryDto.getRcvblDemandList().size() >= detailList.size()) {// new
                                                                                                                                  // tax
                                                                                                                                  // added
                                                                                                                                  // or
                                                                                                                                  // equal
                        int count = 0;
                        for (ReceivableDemandEntryDetailsDTO det : receivableDemandEntryDto.getRcvblDemandList()) {
                            if (detailList.size() > count) {
                                Long billDetId = detailList.get(count).getBillDetId();
                                BeanUtils.copyProperties(det, supplementryBillDto.getRcvblDemandList().get(count));
                                supplementryBillDto.getRcvblDemandList().get(count).setBillDetId(billDetId);
                            } else {
                                supplementryBillDto.getRcvblDemandList().add(det);
                            }
                            count++;
                        }

                    } else {// tax is deleted
                        int count = 0;
                        for (ReceivableDemandEntryDetailsDTO det : receivableDemandEntryDto.getRcvblDemandList()) {
                            if (detailList.size() > count) {
                                Long billDetId = detailList.get(count).getBillDetId();
                                BeanUtils.copyProperties(det, supplementryBillDto.getRcvblDemandList().get(count));
                                supplementryBillDto.getRcvblDemandList().get(count).setBillDetId(billDetId);
                            } else {
                                supplementryBillDto.getRcvblDemandList().get(count).setIsDeleted(MainetConstants.FlagY);
                            }
                            count++;

                        }
                    }

                    supplementryBillDto.setBillId(billId);
                    supplementryBillDto.setBillNo(billNo);
                    supplementryBillDto.setIsDeleted(MainetConstants.FlagN);
                    supplementryBillDto = iReceivableDemandEntryService.updateReceivableDemandEntry(supplementryBillDto);
                }else {
                     supplementryBillDto = iReceivableDemandEntryService.saveReceivableDemandEntry(receivableDemandEntryDto);
                }
                 
                demand.add(supplementryBillDto);
                sendSmsEmail(csmrInfo, empId, organisation, demand, supplementryBillDto);
            });
            /*
             * TbWtCsmrInfoEntity entity = tbWtCsmrInfoRepository.findOne(csmrInfo.getCsIdn()); if (csmrInfo.getCsEsWaterReq() !=
             * null) entity.setCsEsWaterReq(Math.round(csmrInfo.getCsEsWaterReq())); if (csmrInfo.getCsDisCap() != null)
             * entity.setCsDisCap(Math.round(csmrInfo.getCsDisCap()));
             */
        }
        waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), organisation.getOrgid(),empId, serviceId, null);
        if(demand.isEmpty()) {
            throw new FrameworkException("Supplementary Bill is not generated !!");
        }
        return demand;
    }
    
    private void sendSmsEmail(TbWtCsmrInfoDTO csmrInfo, Long empId, Organisation organisation,
            List<ReceivableDemandEntryDTO> demand, ReceivableDemandEntryDTO supplementryBillDto) {
        SMSAndEmailDTO dto = new SMSAndEmailDTO();        
        dto.setAppNo(csmrInfo.getApmApplicationId().toString());
        dto.setEmail(csmrInfo.getAddress().getCsEmailId());
        dto.setMobnumber(csmrInfo.getAddress().getCsPhoneNo().toString());
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setAppName(csmrInfo.getCsName() + " " + csmrInfo.getCsLname());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setOrgId(organisation.getOrgid());        
        dto.setUserId(empId);
        if(demand != null && !demand.isEmpty()) {
                dto.setReferenceNo(supplementryBillDto.getRefNumber());
        }        
        String menuURL = MainetConstants.Water.P_FORM_URL;
        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL;
        if (csmrInfo.getPlumId() != null) {
            final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(csmrInfo.getPlumId());
            if (plumber != null) {
                if (!org.apache.commons.lang3.StringUtils.isEmpty(plumber.getEmailId())) {
                    dto.setEmail(dto.getEmail() + MainetConstants.operator.COMMA + plumber.getEmailId());
                }
            }
        }
        if(!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getAuthEmailId())) {
            dto.setEmail(dto.getEmail()+ MainetConstants.operator.COMMA +csmrInfo.getAuthEmailId());
        }
        
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL,type, dto, organisation, dto.getLangId());
        //preapareAndSendSmsEmailForPlumber(csmrInfo, organisation, empId, supplementryBillDto.getRefNumber(),menuURL,type);
    }
	
    private void preapareAndSendSmsEmailForPlumber(TbWtCsmrInfoDTO csmrInfo, Organisation organisation, Long empId, String referenceNo,String menuURL, String type) {


        SMSAndEmailDTO dto = null;
        if (csmrInfo.getPlumId() != null) {
            final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(csmrInfo.getPlumId());
            if (plumber != null) {
                dto = new SMSAndEmailDTO();
                dto.setAppName(plumber.getPlumberFName());
                dto.setEmail(plumber.getEmailId());
                dto.setMobnumber(plumber.getPlumContactNo());
                dto.setAppNo(csmrInfo.getApmApplicationId().toString());
                dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
                dto.setReferenceNo(referenceNo);
                dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
                dto.setUserId(empId);
                ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto, organisation,
                        MainetConstants.DEFAULT_LANGUAGE_ID);
            }

        }
        if (!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getAuthName())) {
            dto = new SMSAndEmailDTO();
            dto.setAppName(csmrInfo.getAuthName());
            dto.setEmail(csmrInfo.getAuthEmailId());
            dto.setMobnumber(csmrInfo.getAuthMobileNo());
            dto.setAppNo(csmrInfo.getApmApplicationId().toString());
            dto.setReferenceNo(referenceNo);
            dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
            dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
            dto.setUserId(empId);
            ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto, organisation,
                    MainetConstants.DEFAULT_LANGUAGE_ID);
        }

    }

    private void setDetaildemandValue(ReceivableDemandEntryDetailsDTO rcvblDemand, Long empId, String macAddress, long orgid,
            Date date) {
        rcvblDemand.setCreatedBy(empId);
        rcvblDemand.setCreatedDate(date);
        rcvblDemand.setLgIpMac(macAddress);
        rcvblDemand.setIsDeleted(MainetConstants.FlagN);
        rcvblDemand.setOrgid(orgid);
    }

    @Override
    @Transactional(readOnly = true)
    public TbWtProc3iDTO getAbmProc3iMaster(String applicationId) {
        TbWtProc3iDTO dto = new TbWtProc3iDTO();
        TbWtProc3i process3Mster = process3BySystemRepository.findByAbmIdnno(applicationId);
        if (process3Mster != null)
            BeanUtils.copyProperties(process3Mster, dto);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TbWtAdcrComplianceMasterDTO> fetchComplianceMaster() {
        List<TbWtAdcrComplianceMasterDTO> dtos = new ArrayList<>(0);
        Iterable<TbWtAdcrComplianceMaster> compMas = tbWtAdcrComplianceMasterRepository.findAll();
        compMas.forEach(compl -> {
            TbWtAdcrComplianceMasterDTO dto = new TbWtAdcrComplianceMasterDTO();
            BeanUtils.copyProperties(compl, dto);
            dtos.add(dto);
        });
        return dtos;
    }

    @Override
    @Transactional
    public void saveComplianceCertificate(List<TbWtAdcrComplianceDetailDTO> complianceDetail,List<ComplianceDetailsDto> complianceList, long orgid,
            String IdnNO) {
        saveOldComplianceCertificate(complianceDetail, orgid, IdnNO);
        List<ComplianceDetailsEntity> compEntity = new ArrayList<>(0);  
        complianceList.forEach(copmDto -> {
            ComplianceDetailsEntity detail = new ComplianceDetailsEntity();
            BeanUtils.copyProperties(copmDto, detail);
            compEntity.add(detail);
        });
        complianceFormRepository.save(compEntity);
    }
    
    @Override
    @Transactional
    public void saveOldComplianceCertificate(List<TbWtAdcrComplianceDetailDTO> complianceDetail, long orgid, String IdnNO) {
        List<TbWtAdcrComplianceDetail> detailEntity = new ArrayList<>(0);     

        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            final String fileNetPath = ApplicationContextProvider.getApplicationContext().getBean(MessageSource.class).getMessage(
                    "upload.physicalPath", new Object[] {}, org.apache.commons.lang.StringUtils.EMPTY,
                    Locale.ENGLISH);
            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility
                    .getCurrent().getFileMap().entrySet()) {
                final List<File> list = new ArrayList<>(
                        entry.getValue());
                for (final File file : list) {
                    final Base64 base64 = new Base64();
                    String bytestring = null;
                    try {
                        bytestring = base64
                                .encodeToString(FileUtils
                                        .readFileToByteArray(file));
                    } catch (final IOException e) {
                        LOGGER.error("error while encoding", e);
                        throw new FrameworkException("error while encoding",e);
                    }
                    String fileName = file.getName();
                    if ((fileName != null) && fileName.contains(MainetConstants.operator.FORWARD_SLACE)) {
                        fileName = fileName.replace(MainetConstants.operator.FORWARD_SLACE,
                                MainetConstants.operator.UNDER_SCORE);
                    }
                    final StringBuilder builder = new StringBuilder();
                    builder.append(orgid)
                            .append(MainetConstants.FILE_PATH_SEPARATOR)
                            .append("AUTO_DCR")
                            .append(MainetConstants.FILE_PATH_SEPARATOR)
                            .append(Utility.getTimestamp());

                    final String dirPath = builder.toString();
                    // data.setMrdImageName(fileName);
                    // data.setMrdImagePath(dirPath);
                    final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
                    documentDetailsVO
                            .setDocumentByteCode(bytestring);
                    iFileUploadService.convertAndSaveFile(
                            documentDetailsVO, fileNetPath,
                            dirPath, fileName);
                    complianceDetail.get(entry.getKey().intValue())
                            .setAbmAdcrCompDocument(dirPath + MainetConstants.FILE_PATH_SEPARATOR + fileName);
                }
            }
        }

        if(complianceDetail !=null && !complianceDetail.isEmpty()) {
            complianceDetail.forEach(copmDto -> {
            TbWtAdcrComplianceDetail detail = new TbWtAdcrComplianceDetail();
            BeanUtils.copyProperties(copmDto, detail);
            detail.setIsdeleted(MainetConstants.FlagN);
            detail.setAbmAdcrIdnid(IdnNO);
            detailEntity.add(detail);
        });
            tbWtAdcrComplianceDetailRepository.save(detailEntity);
        }        
    }

    @Override
    @Transactional(readOnly = true)
    public ProcessFourDTO fetchProcessFourByMasterId(Long processFourMasId, Organisation organisation) {
        TbWtProc4i process4Mas = tbWtP4Proc4iRepository.findOne(processFourMasId);
        ProcessFourDTO processfourDTO = fetchProcessFourDetData(process4Mas, organisation);
        return processfourDTO;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Object[]> findAllRolesByOrg(Long orgId) {        
        return entitlementService.findAllRolesByOrg(orgId);
    }

	@Override
	public List<ProcessThreeTotalAreaDTO> getEscEwcTotalAreaDTO(String applicationId) {
		List<ProcessThreeTotalAreaDTO> areaList = new ArrayList<>(0);
        List<TbWtEscewc> escEwcList = process3EscEwcReposiory.findByIdnNo(applicationId);
        if (escEwcList != null && !escEwcList.isEmpty()) {
            for(TbWtEscewc entity:escEwcList) {
                ProcessThreeTotalAreaDTO dto = new ProcessThreeTotalAreaDTO();
                BeanUtils.copyProperties(entity, dto);
                areaList.add(dto);
            }
        }
        return areaList;
	}
	
	@Transactional
    private TbWtCsmrInfoEntity setParentId(TbWtCsmrInfoDTO csmrInfo, TbWtCsmrInfoEntity water) {
        if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
            water = waterService.fetchFamilyConnection(csmrInfo.getCsLink());
            }
        return water;
    }

    @Override
    @Transactional
	public String saveNewCCNMaster(final NewWaterConnectionReqDTO requestDTO, TbMeterMas meterMas, Long serviceId,
            Long empId, Organisation organisation) {
        TbWtCsmrInfoEntity water = null;
        TbWtCsmrInfoDTO csmrInfo = requestDTO.getCsmrInfo();
        water = setParentId(csmrInfo, water);

        final Long orgId = csmrInfo.getOrgId();
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        
        TbWtCsmrInfoEntity master = waterServiceMapper.mapTbKCsmrInfoDTOToTbKCsmrInfoEntity(csmrInfo);
        master.setCsBillScheduleId(csmrInfo.getFqID());// setting frequency

        if (csmrInfo.getCsEsWaterReq() != null) {
            master.setCsEsWaterReq(Long.valueOf(Math.round(csmrInfo.getCsEsWaterReq())));
        }

        if (csmrInfo.getCsDisCap() != null) {
            master.setCsDisCap(Long.valueOf(Math.round(csmrInfo.getCsDisCap())));
        }

        final ApplicantDetailDTO applicantDetailDto = requestDTO.getApplicantDTO();
        applicantDetailDto.setOrgId(orgId);
        master.setCreatedDate(new Date());
        if (water != null) {
            master.setCsLink(water.getCsCcn());
            master.setCsParentId(water);
        } else {
            master.setCsLink(null);
        }
        try {
            RequestDTO applnMaster = setapplicationMasterData(csmrInfo);
            applnMaster.setIsSlum(requestDTO.getIsSlum());
            applnMaster.setServiceId(serviceId);
            final Long applicationId = applicationService.createApplication(applnMaster);
            master.setApmApplicationId(applicationId);
            requestDTO.setApplicationId(applicationId);
            master.setCsCcnIdnId(applicationId);

            String type = CommonMasterUtility.getHierarchicalLookUp(master.getCsCcnCategory1(), org).getLookUpCode();

            if (!type.equals("C") && csmrInfo.getRateCode() != null) {
                master.setCsRateCode(Long.valueOf(csmrInfo.getRateCode()));
                master.setCsRateId(master.getCsRateCode());
            }
            if (!type.equals("C") && csmrInfo.getMeterNonMeter() != null
                    && csmrInfo.getMeterNonMeter() != "") {
                master.setCsMeteredCcn(CommonMasterUtility.getIdFromPrefixLookUpDesc(csmrInfo.getMeterNonMeter(),
                        MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE, organisation));
            }else {
                master.setCsMeteredCcn(CommonMasterUtility.getLookUpFromPrefixLookUpValue(MainetConstants.NewWaterServiceConstants.NON_METER,MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE,organisation).getLookUpId());
            }
            if (!type.equals("C") && csmrInfo.getRule() != null && csmrInfo.getRule() != "") {
                master.setRule(CommonMasterUtility.getCPDDescription(Long.valueOf(csmrInfo.getRule()),
                        PrefixConstants.D2KFUNCTION.ENGLISH_DESC, organisation.getOrgid()));
            }
            setMeterDetails(csmrInfo, meterMas, organisation, master, type);

            String ccnNumber = waterService.generateWaterConnectionNumber(applicationId, serviceId,
                    organisation.getOrgid(), csmrInfo.getLocId());
            master.setCsCcn(ccnNumber);
            csmrInfo.setCsCcn(ccnNumber);
            TbWtCsmrAddEntity addressEntity = new TbWtCsmrAddEntity();
            BeanUtils.copyProperties(csmrInfo.getAddress(), addressEntity);
            addressEntity.setOrgId(orgId);
            addressEntity.setCreatedBy(master.getCreatedBy());
            addressEntity.setCreatedDate(master.getCreatedDate());
            addressEntity.setCsIdn(master);

            master.setAddress(addressEntity);
            master.setIsDeleted(MainetConstants.N_FLAG);
            
            if(!StringUtils.isEmpty(master.getReceiptNo())) {//Enhancement #141937
                TbServiceReceiptMasEntity receipt= receiptRepository.getReceiptDetailByRcptNoAndOrgId(master.getReceiptNo(), orgId);
                if(receipt !=null && receipt.getApmApplicationId()!=0) {
                    master.setCsCcnIdnId(receipt.getApmApplicationId());
                }                
            }
            master = tbWtCsmrInfoRepository.save(master);
            final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
            hist.setApmApplicationId(master.getApmApplicationId());
            hist.setOrgId(orgId);
            auditService.createHistory(master, hist);
            csmrInfo.setCsCcn(master.getCsCcn());
            csmrInfo.setApmApplicationId(master.getApmApplicationId());
            preapareAndSendSmsEmail(csmrInfo, organisation, empId, type , null);
            return master.getCsCcn();
        } catch (final Exception ex) {
            LOGGER.error("Exception Occured While Creating CCN Master :", ex);
            return null;

        }
    }
    
    private void preapareAndSendSmsEmail(TbWtCsmrInfoDTO csmrInfo, Organisation organisation,Long empId, String type ,String refNo) {
        //String desgnList = ApplicationSession.getInstance().getMessage(MainetConstants.Water.NEW_WATER_AFTER_APPROVAL_EMP_INFO_LIST);
        //List<String> desgnShrtCodeList = Arrays.asList(desgnList.split("\\s*,\\s*"));        
        //List<Employee> employeeList= employeeService.getEmployeeListbyDesgnsShortCodes(csmrInfo.getLocId(), desgnShrtCodeList, csmrInfo.getOrgId());
        //for(Employee emp : employeeList) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(csmrInfo.getApmApplicationId().toString());
        dto.setEmail(csmrInfo.getAddress().getCsEmailId());
        dto.setMobnumber(csmrInfo.getAddress().getCsPhoneNo().toString());
        final String fullName = replaceNull(csmrInfo.getCsName()) + MainetConstants.WHITE_SPACE + replaceNull(csmrInfo.getCsMname()) + MainetConstants.WHITE_SPACE + replaceNull(csmrInfo.getCsLname());
        dto.setAppName(fullName.trim());   
        dto.setConNo(csmrInfo.getCsCcn());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setUserId(empId);
        if (csmrInfo.getPlumId() != null) {
            final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(csmrInfo.getPlumId());
            if (plumber != null) {
                if (!org.apache.commons.lang3.StringUtils.isEmpty(plumber.getEmailId())) {
                    dto.setEmail(dto.getEmail() + MainetConstants.operator.COMMA + plumber.getEmailId());
                }
            }
        }
        if(!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getAuthEmailId())) {
            dto.setEmail(dto.getEmail()+ MainetConstants.operator.COMMA +csmrInfo.getAuthEmailId());
        }
        if(!org.apache.commons.lang3.StringUtils.isEmpty(refNo) && refNo.contains(MainetConstants.operator.FORWARD_SLACE)) {
            String[] refNoArray = refNo.split("[/]");
            List<Object[]> pformData = waterCommonService.getPFormNumNDate(Long.valueOf(refNoArray[0].toString()),
                    Long.valueOf(refNoArray[1].toString()), organisation.getOrgid());
            if (pformData != null && !pformData.isEmpty()) {
                String date = CommonUtility.dateToString((Date) pformData.get(0)[0]);
                String pformNo = (String) pformData.get(0)[1];
               dto.setAppDate(date);
               dto.setLoiNo(pformNo);
            }
        }
        if(type.equals("R") || type.equals("NR")) {
        	ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "NewWaterConnectionSlumForm.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        }else {
        	ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "NewWaterConnectionForm.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        }
        
        //}
    }
    
    

   

   

    private String replaceNull(String name) {
        if (name == null) {

            name = MainetConstants.BLANK;
        }
        return name;
    }
    
    
    public List<Employee> getEmployeeListBygmIdandLocId(Long gmid, Long locId){
		return tbWtPformMasterRepository.getEmployeeListBygmIdandLocId(gmid, locId);
    	
    }
    
    @Override
    public List<ComplianceDetailsDto> fetchComplianceFormDetails(String refNo) {
        List<ComplianceDetailsDto> dtoList = new ArrayList<>();
        
        List<ComplianceDetailsEntity> compEntity = complianceFormRepository.getComplianceDetailsByApplicationId(refNo);        
        if(!compEntity.isEmpty()) {
            compEntity.forEach(tr->{
                ComplianceDetailsDto dto = new ComplianceDetailsDto();
                BeanUtils.copyProperties(tr, dto);
                dtoList.add(dto);
            });
            
        }
        return dtoList;
    }

    @Override
    public void sendSmsEmailForForm32and270(TbWtCsmrInfoDTO csmrInfo, Organisation organisation, Long empId, boolean isApplicableFor270A,String locName,String link) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(csmrInfo.getApmApplicationId().toString());
        dto.setEmail(csmrInfo.getAddress().getCsEmailId());
        dto.setMobnumber(csmrInfo.getAddress().getCsPhoneNo().toString());
        final String fullName = replaceNull(csmrInfo.getCsName()) + MainetConstants.WHITE_SPACE + replaceNull(csmrInfo.getCsMname()) + MainetConstants.WHITE_SPACE + replaceNull(csmrInfo.getCsLname());
        dto.setAppName(fullName.trim());   
        dto.setConNo(csmrInfo.getCsCcn());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setUserId(empId);
        if(!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getRemark())) {
        String refNoArray[]= csmrInfo.getRemark().split("[/]");
        if(refNoArray.length >= 2)
        dto.setReferenceNo(refNoArray[1]);// setting process Four Id
        }
        dto.setP1(link);
        String emailIds = ApplicationSession.getInstance().getMessage("form32.water.ass.officer.email." + locName);
        dto.setEmail(emailIds+MainetConstants.operator.COMMA+csmrInfo.getAddress().getCsEmailId());
        ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "Form32Generation.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
       
        if (isApplicableFor270A) {
            dto.setEmail(csmrInfo.getAddress().getCsEmailId());
            if (csmrInfo.getPlumId() != null) {
                final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(csmrInfo.getPlumId());
                if (plumber != null) {
                    if (!org.apache.commons.lang3.StringUtils.isEmpty(plumber.getEmailId())) {
                        dto.setEmail(dto.getEmail() + MainetConstants.operator.COMMA + plumber.getEmailId());
                    }
                }
            }
            if (!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getAuthEmailId())) {
                dto.setEmail(dto.getEmail() + MainetConstants.operator.COMMA + csmrInfo.getAuthEmailId());
            }
            if (!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getArchtEmailId())) {
                dto.setEmail(dto.getEmail() + MainetConstants.operator.COMMA + csmrInfo.getArchtEmailId());
            }
            
            emailIds = ApplicationSession.getInstance().getMessage("water.ass.officer.email." + locName);
            dto.setEmail(dto.getEmail() + MainetConstants.operator.COMMA + emailIds);

            dto.setEmail(dto.getEmail() + MainetConstants.operator.COMMA + emailIds);
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "Form32Generation.html",
                    PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } 
        
    }

    @Override
    public boolean isApplicableFor270AForm(Long applicationId) {
        ProcessOneEntity entity= processOneRepository.findByIdnNo(applicationId.toString());
        if(entity!=null){
            return true;
        }
        return false;
    }

    @Override
    @Transactional
    public void saveForm32(final Form32DTO form32) {
        Form32Entity entity = form32Mapper.mapDTOToEntity(form32);
        form32Repository.save(entity);
    }

    @Override
    public Form32DTO getForm32Details(String refNo, Long csId) {
        Form32DTO form32DTO = new Form32DTO();
        Form32Entity entity = form32Repository.findByRefNoNCsId(refNo,csId);
        form32DTO = form32Mapper.mapEntityToDTO(entity);
        return form32DTO;
    }
    
    @Override
    public String complianceDocumentRejectionNotification(TbWtCsmrInfoDTO csmrInfo, Organisation organisation,Long empId, String remark) {
        
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(csmrInfo.getApmApplicationId().toString());
        dto.setEmail(csmrInfo.getAddress().getCsEmailId());
        dto.setMobnumber(csmrInfo.getAddress().getCsPhoneNo().toString());
        final String fullName = replaceNull(csmrInfo.getCsName()) + MainetConstants.WHITE_SPACE + replaceNull(csmrInfo.getCsMname()) + MainetConstants.WHITE_SPACE + replaceNull(csmrInfo.getCsLname());
        dto.setAppName(fullName.trim());   
        dto.setConNo(csmrInfo.getCsCcn());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setUserId(empId);
        dto.setRegReason(remark);
        
        final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(csmrInfo.getPlumId());
        if(plumber !=null) {
            if(!org.apache.commons.lang3.StringUtils.isEmpty(plumber.getEmailId())) {
            dto.setEmail(dto.getEmail()+ MainetConstants.operator.COMMA +plumber.getEmailId());
            }
        }
        if(!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getAuthEmailId())) {
            dto.setEmail(dto.getEmail()+ MainetConstants.operator.COMMA +csmrInfo.getAuthEmailId());
        }
     
        ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ComplianceCertificate.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        return ismsAndEmailService.getEmailAndSMSTemplate(MainetConstants.WATER_DEPARTMENT_CODE, "ComplianceCertificate.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
    }

    @Override
    public Object[] fetchConSizenMeterSize(String csCcn) {
        return tbWtCsmrInfoRepository.fetchConSizenMeterSize(csCcn);
    }
    
    @Override
    @Transactional
    public TbWtCsmrInfoDTO saveComplianceApprovalProcess(TbWtCsmrInfoDTO csmrInfo,TbMeterMas meterMas, Long serviceId, Long empId, Organisation organisation,String refNo,String ApprovalFlag) {
        //TbWtCsmrInfoEntity water = null;
        //water = setParentConnectionIdAndUpdate(csmrInfo, water);
        updateCsmrInfoGroupAndRateCode(csmrInfo,meterMas, serviceId, organisation, null ,empId,refNo,ApprovalFlag);
        waterCommonService.uploadScrutinyDocs(csmrInfo.getApmApplicationId(), csmrInfo.getOrgId(),empId, serviceId, null);        
        return csmrInfo;
    }

    private void updateOldCsmrInfoGroupAndRateCode(TbWtCsmrInfoDTO csmrInfo,TbMeterMas meterMas, Long serviceId, Organisation organisation,
            TbWtCsmrInfoEntity water, Long empId, String refNo) {
        TbWtCsmrInfoEntity entity = new TbWtCsmrInfoEntity();
        BeanUtils.copyProperties(csmrInfo, entity);
        setCommonData(csmrInfo, organisation, water, entity);
        /* this block is used for generating multiple CCN for each P-form */
        if (entity.getCsCcn() != null && !entity.getCsCcn().isEmpty()) {
            entity.setCsIdn(null);
            entity.getAddress().setCsAddId(null);
            entity.getAddress().setCsIdn(entity);
            if (entity.getOwnerList() != null &&
                    !entity.getOwnerList().isEmpty()) {
                entity.getOwnerList().forEach(owner -> {
                    owner.setCao_id(null);
                    owner.setCsIdn(entity);
                });
            }
            RequestDTO applnMaster = setapplicationMasterData(csmrInfo);
            applnMaster.setServiceId(serviceId);
            applnMaster.setUserId(csmrInfo.getCreatedBy());
            final Long applicationId = applicationService.createApplication(applnMaster);
            entity.setApmApplicationId(applicationId);
            csmrInfo.setApmApplicationId(applicationId);
        }
        csmrInfo.setRemark(refNo);
        entity.setRemark(refNo);

        String type = CommonMasterUtility.getHierarchicalLookUp(entity.getCsCcnCategory1(), organisation).getLookUpCode();
        setMeterDetails(csmrInfo, meterMas, organisation, entity, type);

        if(entity.getCsCcn()==null) {
        String ccnNumber = waterService.generateWaterConnectionNumber(entity.getApmApplicationId(), serviceId,
                organisation.getOrgid(), entity.getLocId());
        entity.setCsCcn(ccnNumber);
        csmrInfo.setCsCcn(ccnNumber);
        }
        entity.setApprovalDate(new Date());
        csmrInfo.setApprovalDate(entity.getApprovalDate());

        if(!StringUtils.isEmpty(entity.getReceiptNo())) {
            TbServiceReceiptMasEntity receipt= receiptRepository.getReceiptDetailByRcptNoAndOrgId(entity.getReceiptNo(), organisation.getOrgid());
            if(receipt !=null && receipt.getApmApplicationId()!=0) {
                entity.setCsCcnIdnId(receipt.getApmApplicationId());
            }                
        }else {
            entity.setCsCcnIdnId(entity.getApmApplicationId());
        }
        tbWtCsmrInfoRepository.save(entity);

        final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
        hist.setApmApplicationId(entity.getApmApplicationId());
        hist.setOrgId(csmrInfo.getOrgId());
        auditService.createHistory(entity, hist);
        preapareAndSendSmsEmail(csmrInfo, organisation, empId, type , refNo);
        
    }

    @Override
    @Transactional
    public void saveCompRejectionRemarks(List<TbWtComplianceRejectionDto> remarkList) {
        if (!remarkList.isEmpty()) {
            List<TbWtComplianceRejectionRemarkEntity> entityList = new ArrayList<>();
            remarkList.forEach(tr -> {
                TbWtComplianceRejectionRemarkEntity entity = new TbWtComplianceRejectionRemarkEntity();
                BeanUtils.copyProperties(tr, entity);
                entityList.add(entity);
            });
            complianceRejectionRemarkRepository.save(entityList);
        }
    }

    @Override
    @Transactional(readOnly=true)
    public List<TbWtComplianceRejectionDto> getCompRejectionRemarks(Long idnId, String refNo) {
        List<TbWtComplianceRejectionRemarkEntity> entityList = complianceRejectionRemarkRepository.findByRefNoNIdnId(refNo, idnId);
        List<TbWtComplianceRejectionDto> dtoList = new ArrayList<>();
        if (!entityList.isEmpty()) {           
        entityList.forEach(tr->{
            TbWtComplianceRejectionDto dto = new TbWtComplianceRejectionDto();
            BeanUtils.copyProperties(tr, dto);
            dtoList.add(dto);
        });
        }
        return dtoList;
    }


}
