package com.abm.mainet.water.service;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.NoDuesAuditNoteEntity;
import com.abm.mainet.water.domain.NoDuesBillDetEntity;
import com.abm.mainet.water.domain.NoDuesChargesEntity;
import com.abm.mainet.water.domain.NoDuesConnDetailsEntity;
import com.abm.mainet.water.domain.NoDuesPlanDetailsEntity;
import com.abm.mainet.water.domain.NoDuesPriorOutstandingEntity;
import com.abm.mainet.water.domain.NoDuesRemarkEntity;
import com.abm.mainet.water.domain.ProcessOneEntity;
import com.abm.mainet.water.domain.TbKLinkCcn;
import com.abm.mainet.water.domain.TbWtEscewc;
import com.abm.mainet.water.domain.TbWtEscewcBlkPeriod;
import com.abm.mainet.water.domain.TbWtP4Fraudulent;
import com.abm.mainet.water.domain.TbWtP4Misuse;
import com.abm.mainet.water.domain.TbWtProc2b;
import com.abm.mainet.water.domain.TbWtProc2b1;
import com.abm.mainet.water.domain.TbWtProc2c;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.NoDuesAuditNoteDTO;
import com.abm.mainet.water.dto.NoDuesChargeDTO;
import com.abm.mainet.water.dto.NoDuesChargesDTO;
import com.abm.mainet.water.dto.NoDuesConnCutOffDetailsDTO;
import com.abm.mainet.water.dto.NoDuesConnectionDetails;
import com.abm.mainet.water.dto.NoDuesCutOffDTO;
import com.abm.mainet.water.dto.NoDuesHcBillingDTO;
import com.abm.mainet.water.dto.NoDuesOutStandingDTO;
import com.abm.mainet.water.dto.NoDuesPlanDetails;
import com.abm.mainet.water.dto.NoDuesRemarkDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.ProcessOneDTO;
import com.abm.mainet.water.dto.ProcessThreeBlockPeriodDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeProRataDTO;
import com.abm.mainet.water.dto.ProcessThreeTotalAreaDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbWtP4FraudulentDTO;
import com.abm.mainet.water.dto.TbWtP4MisuseDTO;
import com.abm.mainet.water.repository.NoDuesAuditNoteRepository;
import com.abm.mainet.water.repository.NoDuesBillDetRepository;
import com.abm.mainet.water.repository.NoDuesChargeRepository;
import com.abm.mainet.water.repository.NoDuesConnDetailsRepository;
import com.abm.mainet.water.repository.NoDuesPlanDetailsRepository;
import com.abm.mainet.water.repository.NoDuesPriorOutstandingRepository;
import com.abm.mainet.water.repository.NoDuesRemarkRepository;
import com.abm.mainet.water.repository.Process3BlockPeriodRepository;
import com.abm.mainet.water.repository.Process3EscEwcReposiory;
import com.abm.mainet.water.repository.Process3EscRepository;
import com.abm.mainet.water.repository.Process3ProRataRepository;
import com.abm.mainet.water.repository.Process3TotalAreaRepository;
import com.abm.mainet.water.repository.ProcessOneRepository;
import com.abm.mainet.water.repository.RefundAndAdjustmentRepository;
import com.abm.mainet.water.repository.TbWtP4FraudulentRepository;
import com.abm.mainet.water.repository.TbWtP4MisuseRepository;
import com.abm.mainet.water.utility.WaterCommonUtility;
import com.google.common.util.concurrent.AtomicDouble;

import io.swagger.annotations.Api;

@Primary
@Service
@WebService(endpointInterface = "com.abm.mainet.water.service.NoDuesService")
@Api(value = "/nodueservice")
@Path("/nodueservice")
public class NoDuesServiceImpl implements NoDuesService {

    private static Logger log = Logger.getLogger(NoDuesServiceImpl.class);

    @Resource
    private ApplicationService applicationService;

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private ProcessOneRepository processOneRepository;

    @Autowired
    private RefundAndAdjustmentRepository refundAndAdjustmentRepository;

    @Resource
    private IFileUploadService fileUploadService;

    @Resource
    private ILocationMasService iLocationMasService;

    @Autowired
    private NoDuesPlanDetailsRepository noDuesPlanRepository;

    @Autowired
    private NoDuesConnDetailsRepository noDuesConnRepository;

    @Autowired
    private NoDuesChargeRepository noDuesChargeRepository;

    @Autowired
    private NoDuesBillDetRepository noDuesBillRepository;

    @Autowired
    private NoDuesAuditNoteRepository noDuesAuditRepository;
    
    @Autowired
    private NoDuesRemarkRepository noDuesRemarkRepository;

    @Autowired
    private NoDuesPriorOutstandingRepository noDuesPriorOutstandingRepository;
    @Autowired
    private Process3EscEwcReposiory process3EscEwcReposiory;
    @Autowired
    private Process3EscRepository process3EscRepository;
    @Autowired
    private Process3BlockPeriodRepository process3BlockPeriodRepository;
    @Autowired
    private Process3TotalAreaRepository process3TotalAreaRepository;
    @Autowired
    private Process3ProRataRepository process3ProRataRepository;
    @Resource
    private NewWaterRepository waterRepository;
    @Autowired
    private IFileUploadService iFileUploadService;
    @Autowired
    private TbWtP4FraudulentRepository tbWtP4FraudulentRepository;
    @Autowired
    private TbWtP4MisuseRepository tbWtP4MisuseRepository;
    @Resource
    private CommonService commonService;
    @Autowired
    private ICFCApplicationMasterService cFCApplicationMasterService;

    @Resource
    private IReceivableDemandEntryService iReceivableDemandEntryService;

    @Autowired
    private ISMSAndEmailService ismsAndEmailService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IFinancialYearService iFinancialYearService;

    @Override
    @POST
    @Transactional
    @Path("/savenodueapplication")
    public NewWaterConnectionResponseDTO saveNoDuesApplicationFormRequest(@RequestBody final NoDuesRequestDTO requestDTO) {
        NewWaterConnectionResponseDTO response = saveNoDuesApplicationForm(requestDTO);
        if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(response.getStatus())) { // free
            initiateWorkFlowForFreeService(requestDTO);
            Organisation org = new Organisation();
            org.setOrgid(requestDTO.getOrgId());
            preapareAndSendSmsEmail(requestDTO, org, requestDTO.getUserId(), response.getApplicationNo());
        }
        return response;
    }

    @Transactional
    private void preapareAndSendSmsEmail(NoDuesRequestDTO requestDTO, Organisation organisation, Long empId, Long applicationId) {

        requestDTO.getApplicantDetailDto().setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        WaterCommonUtility.sendSMSandEMail(requestDTO.getApplicantDetailDto(), applicationId,
                requestDTO.getPayAmount(), requestDTO.getServiceShortCode(), organisation);
    }

    @Transactional
    @WebMethod(exclude = true)
    private NewWaterConnectionResponseDTO saveNoDuesApplicationForm(final NoDuesRequestDTO requestDTO) {
        final NewWaterConnectionResponseDTO waterDTO = new NewWaterConnectionResponseDTO();
        if (requestDTO.isFree()) {
            requestDTO.setPayStatus("F");
        }
        if (waterDTO.getErrorList().isEmpty()) {
            try {
                final Long applicationId = applicationService.createApplication(requestDTO);

                List<NoDuesPlanDetailsEntity> planDetailsEntityList = new ArrayList<>();
                List<NoDuesConnDetailsEntity> connDetailsEntityList = new ArrayList<>();

                requestDTO.getPlanDetails().forEach(tr -> {
                    tr.setApplicationId(applicationId.toString());
                    NoDuesPlanDetailsEntity entity = new NoDuesPlanDetailsEntity();
                    BeanUtils.copyProperties(tr, entity);
                    planDetailsEntityList.add(entity);
                });
                requestDTO.getConnDetails().forEach(tr -> {
                    tr.setApplicationId(applicationId.toString());
                    NoDuesConnDetailsEntity entity = new NoDuesConnDetailsEntity();
                    BeanUtils.copyProperties(tr, entity);
                    connDetailsEntityList.add(entity);
                });
                waterDTO.setApplicationNo(applicationId);
                requestDTO.setApplicationId(applicationId);

                noDuesPlanRepository.save(planDetailsEntityList);
                noDuesConnRepository.save(connDetailsEntityList);

                if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                    fileUploadService.doFileUpload(requestDTO.getDocumentList(), requestDTO);
                }
                waterDTO.setStatus(PrefixConstants.NewWaterServiceConstants.SUCCESS);
            } catch (final Exception ex) {
                log.error("In saving No Dues Certificate Application", ex);
                waterDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);

            }
        } else {
            waterDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);
        }
        return waterDTO;
    }

    @Transactional
    @WebMethod(exclude = true)
    public void initiateWorkFlowForFreeService(final NoDuesRequestDTO requestDTO) {
        if (requestDTO.isFree()) { // if free service then initiate work flow for free service
            boolean checklist = false;
            Long locId = null;
            if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                checklist = true;
            }
            ApplicationMetadata applicationData = new ApplicationMetadata();
            applicationData.setApplicationId(requestDTO.getApplicationId());
            applicationData.setIsCheckListApplicable(checklist);
            applicationData.setOrgId(requestDTO.getOrgId());
            if (locId == null) {
                locId = requestDTO.getLocId();
            }
            LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(locId, requestDTO.getDeptId());
            if (operWZDto != null) {
                if (operWZDto.getCodIdOperLevel1() != null) {
                    requestDTO.getApplicantDetailDto().setDwzid1(operWZDto.getCodIdOperLevel1());
                }
                if (operWZDto.getCodIdOperLevel2() != null) {
                    requestDTO.getApplicantDetailDto().setDwzid2(operWZDto.getCodIdOperLevel2());
                }
                if (operWZDto.getCodIdOperLevel3() != null) {
                    requestDTO.getApplicantDetailDto().setDwzid3(operWZDto.getCodIdOperLevel3());
                }
                if (operWZDto.getCodIdOperLevel4() != null) {
                    requestDTO.getApplicantDetailDto().setDwzid4(operWZDto.getCodIdOperLevel4());
                }
                if (operWZDto.getCodIdOperLevel5() != null) {
                    requestDTO.getApplicantDetailDto().setDwzid5(operWZDto.getCodIdOperLevel5());
                }
            }
            requestDTO.getApplicantDetailDto().setServiceId(requestDTO.getServiceId());
            requestDTO.getApplicantDetailDto().setDepartmentId(requestDTO.getDeptId());
            requestDTO.getApplicantDetailDto().setUserId(requestDTO.getEmpId());
            commonService.initiateWorkflowfreeService(applicationData, requestDTO.getApplicantDetailDto());
        }
    }

    @Override
    @POST
    @Transactional(readOnly = true)
    @Path("/fetchApplicatonData/{applicationId}/{orgId}")
    public NoDuesRequestDTO getNoDuesDetailsByApplicationId(@PathParam("applicationId") String applicationId,
            @PathParam("orgId") Long orgId) {
        List<NoDuesConnDetailsEntity> connDetailsEntityList = noDuesConnRepository.getConnDetailsByAppId(applicationId, orgId);
        List<NoDuesPlanDetailsEntity> planDetailsEntityList = noDuesPlanRepository.getPlanDetailsByAppId(applicationId, orgId);

        List<NoDuesPlanDetails> planDetails = new ArrayList<>();
        List<NoDuesConnectionDetails> connDetails = new ArrayList<>();

        connDetailsEntityList.forEach(tr -> {
            NoDuesConnectionDetails dto = new NoDuesConnectionDetails();
            BeanUtils.copyProperties(tr, dto);
            connDetails.add(dto);
        });

        planDetailsEntityList.forEach(tr -> {
            NoDuesPlanDetails dto = new NoDuesPlanDetails();
            BeanUtils.copyProperties(tr, dto);
            planDetails.add(dto);
        });

        NoDuesRequestDTO reqDto = new NoDuesRequestDTO();
        reqDto.setPlanDetails(planDetails);
        reqDto.setConnDetails(connDetails);
        reqDto.setApplicationId(Long.valueOf(applicationId));

        TbCfcApplicationMstEntity cfcMaster = null;
        CFCApplicationAddressEntity cfcAddress = null;

        cfcMaster = cFCApplicationMasterService.getCFCApplicationByApplicationId(Long.valueOf(applicationId), orgId);
        if (cfcMaster != null && cfcMaster.getApmApplicationId() != null) {
            cfcAddress = cFCApplicationMasterService.getApplicantsDetails(cfcMaster.getApmApplicationId());

            ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();

            applicantDetailDto.setApplicantFirstName(cfcMaster.getApmFname());
            applicantDetailDto.setApplicantLastName(cfcMaster.getApmLname());
            applicantDetailDto.setApplicantMiddleName(cfcMaster.getApmMname());
            applicantDetailDto.setApplicantTitle(cfcMaster.getApmTitle());
            if (cfcMaster.getLocId() != null) {
                reqDto.setLocId(cfcMaster.getLocId());
                applicantDetailDto.setDwzid1(cfcMaster.getLocId());
            }
            applicantDetailDto.setSacNo(cfcMaster.getPropertyNo());
            applicantDetailDto.setMobileNo(cfcAddress.getApaMobilno());
            applicantDetailDto.setEmailId(cfcAddress.getApaEmail());
            applicantDetailDto.setVillageTownSub(cfcAddress.getApaCityName());// address2
            applicantDetailDto.setAreaName(cfcAddress.getApaAreanm());// address1
            applicantDetailDto.setRoadName(cfcAddress.getApaRoadnm());// address3
            applicantDetailDto.setBuildingName(cfcAddress.getApaBldgnm());// address4
            if (cfcAddress.getApaPincode() != null)
                applicantDetailDto.setPinCode(cfcAddress.getApaPincode().toString());// pinCode

            applicantDetailDto.setApmPostalAddress1(cfcAddress.getApmPostalAddress1());
            applicantDetailDto.setApmPostalAddress2(cfcAddress.getApmPostalAddress2());
            applicantDetailDto.setApmPostalAddress3(cfcAddress.getApmPostalAddress3());
            applicantDetailDto.setApmPostalAddress4(cfcAddress.getApmPostalAddress4());
            if (cfcAddress.getApaPostalPincode() != null)
                applicantDetailDto.setApaPostalPincode(cfcAddress.getApaPostalPincode());
            applicantDetailDto.setApaSiteAddress(cfcAddress.getApaSiteAddress());

            reqDto.setApplicationDate(cfcMaster.getApmApplicationDate());
            reqDto.setApplicantDetailDto(applicantDetailDto);
        }

        return reqDto;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void uploadSiteMap(ProcessOneDTO processOneDTO, Long orgid, Long empId, Long applicationId, Long serviceId) {

        ProcessOneEntity processOne = new ProcessOneEntity();
        BeanUtils.copyProperties(processOneDTO, processOne);
        processOneRepository.save(processOne);

        if ((FileUploadUtility.getCurrent().getFileMap() != null) && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            List<DocumentDetailsVO> docs = new ArrayList<>(0);
            DocumentDetailsVO doc = null;
            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                if (entry.getKey().equals(1l)) {// in upload site map checker action tag has file upload as Key '0' hence other
                                                // file upload should start with key '1'
                    final List<File> list = new ArrayList<>(entry.getValue());
                    for (final File file : list) {
                        try {
                            doc = new DocumentDetailsVO();
                            final Base64 base64 = new Base64();
                            final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                            doc.setDocumentByteCode(bytestring);
                            doc.setDocumentName(file.getName());
                            doc.setDoc_DESC_ENGL("SITE MAP");
                            doc.setDoc_DESC_Mar("SITE MAP");
                            docs.add(doc);
                        } catch (final IOException e) {
                            log.error("Exception has been occurred in file byte to string conversions", e);
                            throw new FrameworkException("Exception has been occurred in file byte to string conversions", e);
                        }
                    }
                }
            }
            RequestDTO requestDto = new RequestDTO();
            requestDto.setApplicationId(applicationId);
            requestDto.setOrgId(orgid);
            requestDto.setUserId(empId);
            requestDto.setServiceId(serviceId);
            requestDto.setReferenceId(MainetConstants.SITE_MAP + applicationId);
            fileUploadService.doFileUpload(docs, requestDto);
        }
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveNoDuesCharges(NoDuesChargesDTO processThreeDTO, Long smServiceId, String escOrEwc, String proRataFlag,
            String decision) {
        if (decision.equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
            Date createDate = new Date();
            List<TbWtEscewc> escEwcList = new ArrayList<>(0);
            List<TbWtProc2b> escList = new ArrayList<>(0);
            List<TbWtProc2c> proRataList = new ArrayList<>(0);
            List<TbWtP4Fraudulent> fraud = new ArrayList<>(0);
            List<TbWtP4Misuse> misUse = new ArrayList<>(0);
            List<NoDuesChargesEntity> cutoffDeatils = new ArrayList<>(0);
            TbWtEscewcBlkPeriod blockPeriod = new TbWtEscewcBlkPeriod();
            TbWtProc2b1 totalArea = new TbWtProc2b1();

            Long applicationId = processThreeDTO.getApplicationId();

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
                        esc.setOrgId(processThreeDTO.getOrgId());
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
                for (ProcessThreeESCEWCAreaDTO escEwcDto : processThreeDTO.getEscEwcDTO()) {
                    TbWtEscewc escEwc = new TbWtEscewc();
                    BeanUtils.copyProperties(processThreeDTO.getTotalEscEwcDTO().get(count), escEwc);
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
                        escEwc.setOrgId(processThreeDTO.getOrgId());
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
                        proRata.setOrgId(processThreeDTO.getOrgId());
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
                blockPeriod.setOrgId(processThreeDTO.getOrgId());
                blockPeriod.setIdnNo(applicationId.toString());
                blockPeriod.setIsDeleted(MainetConstants.N_FLAG);
            } else {
                blockPeriod.setUpdatedBy(processThreeDTO.getEmpId());
                blockPeriod.setUpdatedDate(createDate);
                blockPeriod.setLgIpMacUpd(processThreeDTO.getMacAddress());
            }

            BeanUtils.copyProperties(processThreeDTO.getTotalAreaDTO(), totalArea);
            if (totalArea.getNsconnproc2b1() == null) {
                totalArea.setCreatedBy(processThreeDTO.getEmpId());
                totalArea.setCreatedDate(createDate);
                totalArea.setLgIpMac(processThreeDTO.getMacAddress());
                totalArea.setOrgId(processThreeDTO.getOrgId());
                totalArea.setIdnNo(applicationId.toString());
                totalArea.setIsDeleted(MainetConstants.N_FLAG);
            } else {
                totalArea.setUpdatedBy(processThreeDTO.getEmpId());
                totalArea.setUpdatedDate(createDate);
                totalArea.setLgIpMacUpd(processThreeDTO.getMacAddress());
            }
            if (processThreeDTO.getProcessFour().getFraudulent() != null
                    && !processThreeDTO.getProcessFour().getFraudulent().isEmpty()) {
                processThreeDTO.getProcessFour().getFraudulent().forEach(f -> {
                    TbWtP4Fraudulent fd = new TbWtP4Fraudulent();
                    BeanUtils.copyProperties(f, fd);

                    if (processThreeDTO.getProcessFour().getFraudulentwater().equals(MainetConstants.FlagY)) {
                        fd.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        fd.setIsDeleted(MainetConstants.Y_FLAG);
                    }
                    if (fd.getFraudulentId() == null) {
                        fd.setCreatedBy(processThreeDTO.getEmpId());
                        fd.setCreatedDate(createDate);
                        fd.setLgIpMac(processThreeDTO.getMacAddress());
                        fd.setOrgId(processThreeDTO.getOrgId());
                        fd.setIdnNo(applicationId.toString());

                    } else {
                        fd.setUpdatedBy(processThreeDTO.getEmpId());
                        fd.setUpdatedDate(createDate);
                        fd.setLgIpMacUpd(processThreeDTO.getMacAddress());
                    }
                    fraud.add(fd);
                });
                tbWtP4FraudulentRepository.save(fraud);
            }
            if (processThreeDTO.getProcessFour().getMisuse() != null && !processThreeDTO.getProcessFour().getMisuse().isEmpty()) {
                processThreeDTO.getProcessFour().getMisuse().forEach(m -> {
                    TbWtP4Misuse mu = new TbWtP4Misuse();
                    BeanUtils.copyProperties(m, mu);
                    if (processThreeDTO.getProcessFour().getMisusewater().equals(MainetConstants.FlagY)) {
                        mu.setIsDeleted(MainetConstants.N_FLAG);
                    } else {
                        mu.setIsDeleted(MainetConstants.Y_FLAG);
                    }
                    if (mu.getMisuseId() == null) {
                        mu.setCreatedBy(processThreeDTO.getEmpId());
                        mu.setCreatedDate(createDate);
                        mu.setLgIpMac(processThreeDTO.getMacAddress());
                        mu.setOrgId(processThreeDTO.getOrgId());
                        mu.setIdnNo(applicationId.toString());

                    } else {
                        mu.setUpdatedBy(processThreeDTO.getEmpId());
                        mu.setUpdatedDate(createDate);
                        mu.setLgIpMacUpd(processThreeDTO.getMacAddress());
                    }
                    misUse.add(mu);
                });
                tbWtP4MisuseRepository.save(misUse);
            }

            if (processThreeDTO.getCutoffDto().getMeterCutOffDetails() != null
                    && !processThreeDTO.getCutoffDto().getMeterCutOffDetails().isEmpty()) {
                processThreeDTO.getCutoffDto().getMeterCutOffDetails().forEach(m -> {
                    NoDuesChargesEntity mu = new NoDuesChargesEntity(); // need to change
                    BeanUtils.copyProperties(m, mu);

                    mu.setIsDeleted(MainetConstants.N_FLAG);
                    mu.setFlag("METER");

                    if (mu.getCnCutOffId() == null) {
                        mu.setCreatedBy(processThreeDTO.getEmpId());
                        mu.setCreatedDate(createDate);
                        mu.setLgIpMac(processThreeDTO.getMacAddress());
                        mu.setOrgId(processThreeDTO.getOrgId());
                        mu.setApplicationId(applicationId.toString());

                    } else {
                        mu.setUpdatedBy(processThreeDTO.getEmpId());
                        mu.setUpdatedDate(createDate);
                        mu.setLgIpMacUpd(processThreeDTO.getMacAddress());
                    }
                    cutoffDeatils.add(mu);
                });

            }

            if (processThreeDTO.getCutoffDto().getUnMeterCutOffDetails() != null
                    && !processThreeDTO.getCutoffDto().getUnMeterCutOffDetails().isEmpty()) {
                processThreeDTO.getCutoffDto().getUnMeterCutOffDetails().forEach(m -> {
                    NoDuesChargesEntity mu = new NoDuesChargesEntity(); // need to change
                    BeanUtils.copyProperties(m, mu);

                    mu.setIsDeleted(MainetConstants.N_FLAG);
                    mu.setFlag("UNMETER");

                    if (mu.getCnCutOffId() == null) {
                        mu.setCreatedBy(processThreeDTO.getEmpId());
                        mu.setCreatedDate(createDate);
                        mu.setLgIpMac(processThreeDTO.getMacAddress());
                        mu.setOrgId(processThreeDTO.getOrgId());
                        mu.setApplicationId(applicationId.toString());

                    } else {
                        mu.setUpdatedBy(processThreeDTO.getEmpId());
                        mu.setUpdatedDate(createDate);
                        mu.setLgIpMacUpd(processThreeDTO.getMacAddress());
                    }
                    cutoffDeatils.add(mu);
                });

            }            

            process3BlockPeriodRepository.save(blockPeriod);
            process3TotalAreaRepository.save(totalArea);
            process3EscEwcReposiory.save(escEwcList);
            process3EscRepository.save(escList);
            process3ProRataRepository.save(proRataList);
            noDuesChargeRepository.save(cutoffDeatils);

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
                                log.error("Exception has been occurred in file byte to string conversions", e);
                                throw new FrameworkException("Exception has been occurred in file byte to string conversions", e);
                            }
                        }
                    }
                }
                RequestDTO requestDto = new RequestDTO();
                requestDto.setApplicationId(processThreeDTO.getApplicationId());
                requestDto.setOrgId(processThreeDTO.getOrgId());
                requestDto.setUserId(processThreeDTO.getEmpId());
                requestDto.setServiceId(smServiceId);
                requestDto.setReferenceId(MainetConstants.PRORATA_PROCESS3 + processThreeDTO.getApplicationId());
                iFileUploadService.doFileUpload(docs, requestDto);
            }
            waterCommonService.uploadScrutinyDocs(processThreeDTO.getApplicationId(), processThreeDTO.getOrgId(),
                    processThreeDTO.getEmpId(), smServiceId, null);
        }

    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveNoDuesStolenCharges(List<TbKLinkCcnDTO> linkDetails, NoDuesCutOffDTO chargesDto, Long apmApplicationId,
            Long serviceId) {
        List<NoDuesChargesEntity> cutoffDeatils = new ArrayList<>(0);
        if (chargesDto.getMeterStolenDetails() != null
                && !chargesDto.getMeterStolenDetails().isEmpty()) {
            chargesDto.getMeterStolenDetails().forEach(m -> {
                NoDuesChargesEntity mu = new NoDuesChargesEntity();
                BeanUtils.copyProperties(m, mu);
                mu.setIsDeleted(MainetConstants.N_FLAG);
                mu.setFlag("DAMAGE");
                if (mu.getCnCutOffId() == null) {
                    mu.setCreatedBy(chargesDto.getEmpId());
                    mu.setCreatedDate(new Date());
                    mu.setLgIpMac(chargesDto.getMacAddress());
                    mu.setOrgId(chargesDto.getOrgId());
                    mu.setApplicationId(apmApplicationId.toString());
                } else {
                    mu.setUpdatedBy(chargesDto.getEmpId());
                    mu.setUpdatedDate(new Date());
                    mu.setLgIpMacUpd(chargesDto.getMacAddress());
                }
                cutoffDeatils.add(mu);
            });
        }
        noDuesChargeRepository.save(cutoffDeatils);

        if (linkDetails != null && !linkDetails.isEmpty()) {
            linkDetails.forEach(link -> {
                if (link.getLcOldccn() != null && !link.getLcOldccn().isEmpty()) {
                    if (link.getLcId() <= 0) {
                        TbKLinkCcn linkccn = new TbKLinkCcn();
                        BeanUtils.copyProperties(link, linkccn);
                        linkccn.setCsIdn(apmApplicationId);
                        linkccn.setIsDeleted(MainetConstants.FlagN);
                        linkccn.setOrgIds(chargesDto.getOrgId());
                        linkccn.setUserIds(chargesDto.getEmpId());
                        linkccn.setLmodDate(new Date());
                        waterRepository.saveExistingLinkCCN(linkccn);
                    } else {
                        TbKLinkCcn linkCcn = waterRepository.fetchLinkCcn(link.getLcId());
                        BeanUtils.copyProperties(link, linkCcn);
                        linkCcn.setUpdatedBy(chargesDto.getEmpId());
                        linkCcn.setUpdatedDate(new Date());
                        waterRepository.saveExistingLinkCCN(linkCcn);
                    }
                }

            });
        }
        waterCommonService.uploadScrutinyDocs(apmApplicationId, chargesDto.getOrgId(), chargesDto.getEmpId(), serviceId, null);
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public NoDuesCutOffDTO fetchStolenCharges(Long applicationId) {
        NoDuesCutOffDTO cutOffDto = new NoDuesCutOffDTO();
        List<NoDuesConnCutOffDetailsDTO> cutoffDeatilsDtoList = new ArrayList<>(0); // dto
        List<NoDuesChargesEntity> chargeDetails = noDuesChargeRepository.getByApplicationId(applicationId.toString());
        if (chargeDetails != null && !chargeDetails.isEmpty()) {
            chargeDetails.forEach(tr -> {
                if (tr.getFlag().equals("DAMAGE")) {
                    NoDuesConnCutOffDetailsDTO dto = new NoDuesConnCutOffDetailsDTO();
                    BeanUtils.copyProperties(tr, dto);
                    cutoffDeatilsDtoList.add(dto);
                }
            });
        }
        cutOffDto.setMeterStolenDetails(cutoffDeatilsDtoList);
        return cutOffDto;
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public NoDuesCutOffDTO fetchAllMeterCharges(Long applicationId) {
        NoDuesCutOffDTO cutOffDto = new NoDuesCutOffDTO();
        List<NoDuesConnCutOffDetailsDTO> meterStolenDtoList = new ArrayList<>(0);
        List<NoDuesConnCutOffDetailsDTO> metercutoffDtoList = new ArrayList<>(0);
        List<NoDuesConnCutOffDetailsDTO> unMetercutoffDtoList = new ArrayList<>(0);
        NoDuesConnCutOffDetailsDTO otherCharge = new NoDuesConnCutOffDetailsDTO();
        List<NoDuesChargesEntity> chargeDetails = noDuesChargeRepository.getByApplicationId(applicationId.toString());
        if (chargeDetails != null && !chargeDetails.isEmpty()) {
            chargeDetails.forEach(tr -> {
                if (tr.getFlag().equals("DAMAGE")) {
                    NoDuesConnCutOffDetailsDTO dto = new NoDuesConnCutOffDetailsDTO();
                    BeanUtils.copyProperties(tr, dto);
                    meterStolenDtoList.add(dto);
                } else if (tr.getFlag().equals("METER")) {
                    NoDuesConnCutOffDetailsDTO dto = new NoDuesConnCutOffDetailsDTO();
                    BeanUtils.copyProperties(tr, dto);
                    metercutoffDtoList.add(dto);
                } else if (tr.getFlag().equals("UNMETER")) {
                    NoDuesConnCutOffDetailsDTO dto = new NoDuesConnCutOffDetailsDTO();
                    BeanUtils.copyProperties(tr, dto);
                    unMetercutoffDtoList.add(dto);
                } else if (tr.getFlag().equals("OTHER")) {
                    BeanUtils.copyProperties(tr, otherCharge);
                }
            });
        }
        cutOffDto.setOtherCharges(otherCharge);
        cutOffDto.setMeterStolenDetails(meterStolenDtoList);
        cutOffDto.setMeterCutOffDetails(metercutoffDtoList);
        cutOffDto.setUnMeterCutOffDetails(unMetercutoffDtoList);
        return cutOffDto;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveNoDuesHcBilling(NoDuesHcBillingDTO dto, Long apmApplicationId) {

        List<NoDuesPriorOutstandingEntity> outStandingDetails = new ArrayList<>(0);

        List<NoDuesAuditNoteEntity> auditNoteListEntity = new ArrayList<>(0);

        if (dto.getOutStandingDtoList() != null && !dto.getOutStandingDtoList().isEmpty()) {
            final String billCheck = dto.getOutStandingDtoList().get(0).getBillCheck();
            dto.getOutStandingDtoList().forEach(m -> {
                NoDuesPriorOutstandingEntity mu = new NoDuesPriorOutstandingEntity();
                BeanUtils.copyProperties(m, mu);
                mu.setIsDeleted(MainetConstants.N_FLAG);
                mu.setDescription("PRIOR");
                mu.setBillCheck(billCheck);
                if (mu.getAuditId() == null) {
                    mu.setCreatedBy(dto.getEmpId());
                    mu.setCreatedDate(new Date());
                    mu.setLgIpMac(dto.getMacAddress());
                    mu.setOrgId(dto.getOrgId());
                    mu.setApplicationId(apmApplicationId.toString());
                } else {
                    mu.setUpdatedBy(dto.getEmpId());
                    mu.setUpdatedDate(new Date());
                    mu.setLgIpMacUpd(dto.getMacAddress());
                }
                outStandingDetails.add(mu);
            });

        }

        if (dto.getAfter2001OutStandingDtoList() != null && !dto.getAfter2001OutStandingDtoList().isEmpty()) {
            final String billCheck = dto.getOutStandingDtoList().get(0).getBillCheck();
            dto.getAfter2001OutStandingDtoList().forEach(m -> {
                NoDuesPriorOutstandingEntity mu = new NoDuesPriorOutstandingEntity();
                BeanUtils.copyProperties(m, mu);
                mu.setIsDeleted(MainetConstants.N_FLAG);
                mu.setDescription("AFTER2001");
                mu.setBillCheck(billCheck);
                if (mu.getAuditId() == null) {
                    mu.setCreatedBy(dto.getEmpId());
                    mu.setCreatedDate(new Date());
                    mu.setLgIpMac(dto.getMacAddress());
                    mu.setOrgId(dto.getOrgId());
                    mu.setApplicationId(apmApplicationId.toString());
                } else {
                    mu.setUpdatedBy(dto.getEmpId());
                    mu.setUpdatedDate(new Date());
                    mu.setLgIpMacUpd(dto.getMacAddress());
                }
                outStandingDetails.add(mu);
            });

        }
        if (dto.getAuditDTOList() != null && !dto.getAuditDTOList().isEmpty()) {
            dto.getAuditDTOList().forEach(m -> {
                if (m.getTaxId() != null && !m.getTaxId().equals(0L) && m.getCharges() != null && m.getCharges() > 0) {
                    NoDuesAuditNoteEntity mu = new NoDuesAuditNoteEntity();
                    BeanUtils.copyProperties(m, mu);
                    mu.setIsDeleted(MainetConstants.N_FLAG);
                    if (mu.getAuditId() == null) {
                        mu.setCreatedBy(dto.getEmpId());
                        mu.setCreatedDate(new Date());
                        mu.setLgIpMac(dto.getMacAddress());
                        mu.setOrgId(dto.getOrgId());
                        mu.setApplicationId(apmApplicationId.toString());
                    } else {
                        mu.setUpdatedBy(dto.getEmpId());
                        mu.setUpdatedDate(new Date());
                        mu.setLgIpMacUpd(dto.getMacAddress());
                    }
                    auditNoteListEntity.add(mu);
                }
            });

        }
        noDuesPriorOutstandingRepository.save(outStandingDetails);
        noDuesAuditRepository.save(auditNoteListEntity);

    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public NoDuesHcBillingDTO fetchPriorOutstanding(Long applicationId) {
        NoDuesHcBillingDTO hcBillingDTO = new NoDuesHcBillingDTO();
        List<NoDuesOutStandingDTO> outstandingDtoList = new ArrayList<>(0);
        List<NoDuesOutStandingDTO> after2001OutstandingDtoList = new ArrayList<>(0);
        List<NoDuesPriorOutstandingEntity> outstandingEntityList = noDuesPriorOutstandingRepository
                .getByApplicationId(applicationId.toString());
        if (outstandingEntityList != null && !outstandingEntityList.isEmpty()) {
            outstandingEntityList.forEach(tr -> {
                NoDuesOutStandingDTO dto = new NoDuesOutStandingDTO();
                BeanUtils.copyProperties(tr, dto);
                if ("PRIOR".equals(tr.getDescription())) {
                    outstandingDtoList.add(dto);
                } else {
                    after2001OutstandingDtoList.add(dto);
                }

            });
        }
        hcBillingDTO.setOutStandingDtoList(outstandingDtoList);
        hcBillingDTO.setAfter2001OutStandingDtoList(after2001OutstandingDtoList);

        List<NoDuesAuditNoteDTO> auditDetailsDtoList = new ArrayList<>(0);
        List<NoDuesAuditNoteEntity> auditDetailsEntityList = noDuesAuditRepository
                .getByApplicationId(applicationId.toString());
        if (auditDetailsEntityList != null && !auditDetailsEntityList.isEmpty()) {
            auditDetailsEntityList.forEach(tr -> {
                NoDuesAuditNoteDTO dto = new NoDuesAuditNoteDTO();
                BeanUtils.copyProperties(tr, dto);
                auditDetailsDtoList.add(dto);

            });
        }
        hcBillingDTO.setAuditDTOList(auditDetailsDtoList);

        return hcBillingDTO;
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public NoDuesChargesDTO fetchProcessThreetData(String applicationId) {
        NoDuesChargesDTO nodueChargeDto = new NoDuesChargesDTO();
        ProcessFourDTO processfourDTO = new ProcessFourDTO();
        List<TbWtP4FraudulentDTO> fraudulent = new ArrayList<>(0);
        List<TbWtP4MisuseDTO> misuse = new ArrayList<>(0);

        List<TbWtP4Fraudulent> fraud = tbWtP4FraudulentRepository.findByIdnNo(applicationId);
        List<TbWtP4Misuse> misUse = tbWtP4MisuseRepository.findByIdnNo(applicationId);

        if (fraud != null && !fraud.isEmpty()) {
            fraud.forEach(fraudulentEntity -> {
                if (fraudulentEntity.getIsDeleted() != null && !fraudulentEntity.getIsDeleted().equals(MainetConstants.FlagY)) {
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
                if (misUseEntity.getIsDeleted() != null && !misUseEntity.getIsDeleted().equals(MainetConstants.FlagY)) {
                    TbWtP4MisuseDTO misuseDto = new TbWtP4MisuseDTO();
                    BeanUtils.copyProperties(misUseEntity, misuseDto);
                    misuse.add(misuseDto);
                }
            });
            processfourDTO.setMisusewater(MainetConstants.FlagY);
        } else {
            processfourDTO.setMisusewater(MainetConstants.FlagN);
        }

        processfourDTO.setMisuse(misuse);
        processfourDTO.setFraudulent(fraudulent);
        nodueChargeDto.setProcessFour(processfourDTO);

        List<ProcessThreeESCEligibleAreaDTO> escDTO = new ArrayList<>(0);
        List<ProcessThreeESCEWCAreaDTO> escEwcDTO = new ArrayList<>(0);
        List<ProcessThreeProRataDTO> proRataDTO = new ArrayList<>(0);

        List<TbWtEscewc> escEwcList = process3EscEwcReposiory.findByIdnNo(applicationId);
        List<TbWtProc2b> escList = process3EscRepository.findByIdnNo(applicationId);
        List<TbWtProc2c> proRataList = process3ProRataRepository.findByIdnNo(applicationId);

        if (escEwcList != null && !escEwcList.isEmpty()) {
            escEwcList.forEach(ewc -> {
                ProcessThreeESCEWCAreaDTO ewcDto = new ProcessThreeESCEWCAreaDTO();
                BeanUtils.copyProperties(ewc, ewcDto);
                escEwcDTO.add(ewcDto);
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
        nodueChargeDto.setEscEwcDTO(escEwcDTO);
        nodueChargeDto.setEscDTO(escDTO);
        nodueChargeDto.setProRataDTO(proRataDTO);

        List<ProcessThreeTotalAreaDTO> areaList = new ArrayList<>(0);
        List<TbWtEscewc> escEwctotalAreaList = process3EscEwcReposiory.findByIdnNo(applicationId);
        if (escEwctotalAreaList != null && !escEwctotalAreaList.isEmpty()) {
            for (TbWtEscewc entity : escEwctotalAreaList) {
                ProcessThreeTotalAreaDTO dto = new ProcessThreeTotalAreaDTO();
                BeanUtils.copyProperties(entity, dto);
                areaList.add(dto);
            }
        }
        nodueChargeDto.setTotalEscEwcDTO(areaList);

        ProcessThreeBlockPeriodDTO blockdto = new ProcessThreeBlockPeriodDTO();
        TbWtEscewcBlkPeriod blockPeriod = process3BlockPeriodRepository.findByIdnNo(applicationId);
        if (blockPeriod != null)
            BeanUtils.copyProperties(blockPeriod, blockdto);

        nodueChargeDto.setBlockPeriodDTO(blockdto);

        ProcessThreeTotalAreaDTO toalAreaDto = new ProcessThreeTotalAreaDTO();
        TbWtProc2b1 totalArea = process3TotalAreaRepository.findByIdnNo(applicationId);
        if (totalArea != null)
            BeanUtils.copyProperties(totalArea, toalAreaDto);

        nodueChargeDto.setTotalAreaDTO(toalAreaDto);

        return nodueChargeDto;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveBillGeneration(List<NoDuesChargeDTO> chargeList) {
        List<NoDuesBillDetEntity> entityList = new ArrayList<>(); // Need to change
        chargeList.forEach(tr -> {
            NoDuesBillDetEntity entity = new NoDuesBillDetEntity(); // need to change
            BeanUtils.copyProperties(tr, entity);
            entityList.add(entity);
        });
        noDuesBillRepository.save(entityList);
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public List<NoDuesChargeDTO> fetchBillTemplateData(Long applicationId) {
        List<NoDuesChargeDTO> chargeList = new ArrayList<>(0);
        List<NoDuesBillDetEntity> entityList = noDuesBillRepository.getByApplicationId(applicationId.toString());
        if (entityList != null && !entityList.isEmpty()) {
            entityList.forEach(tr -> {
                NoDuesChargeDTO dto = new NoDuesChargeDTO();
                BeanUtils.copyProperties(tr, dto);
                chargeList.add(dto);
            });
        }
        return chargeList;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public ReceivableDemandEntryDTO generateSupplimentaryBill(NoDuesRequestDTO noDuesDto, List<NoDuesChargeDTO> chargeList,
            Organisation organisation,
            Long empId, Long serviceId, String macAddress) {

        final Date date = new Date();
        final Long orgId = organisation.getOrgid();
        ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
        List<ReceivableDemandEntryDetailsDTO> rcvblDemandList = new ArrayList<>();
        AtomicDouble totalAmount = new AtomicDouble(0);

        chargeList.forEach(dto -> {
            if (!StringUtils.isEmpty(dto.getChargeAmt()) && !dto.getTaxId().equals(0L)) {
                ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
                rcvblDemand.setTaxId(dto.getTaxId());
                rcvblDemand.setBillDetailsAmount(BigDecimal.valueOf(dto.getChargeAmt()));
                totalAmount.getAndAdd(dto.getChargeAmt());
                setDetaildemandValue(rcvblDemand, empId, macAddress, orgId, date);
                rcvblDemandList.add(rcvblDemand);
            }
        });
        receivableDemandEntryDto.setBillDate(date);
        receivableDemandEntryDto.setBilligDate(date);
        receivableDemandEntryDto.setCreatedBy(empId);
        receivableDemandEntryDto.setCreatedDate(date);
        receivableDemandEntryDto.setLgIpMac(macAddress);
        receivableDemandEntryDto.setOrgid(orgId);
        receivableDemandEntryDto.setFaYearId(iFinancialYearService.getFinanceYearId(new Date()));
        receivableDemandEntryDto.setServiceId(serviceId);
        receivableDemandEntryDto.setDeptId(departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER));
        receivableDemandEntryDto.setApplicationId(noDuesDto.getApplicationId());
        receivableDemandEntryDto.setBillAmount(BigDecimal.valueOf(totalAmount.get()));
        receivableDemandEntryDto.setNewCust(false);
        receivableDemandEntryDto.setRcvblDemandList(rcvblDemandList);
        if (totalAmount.get() <= 0) {
            throw new FrameworkException("Supplementary bill can not be generate of zero amount");
        }

        ReceivableDemandEntryDTO supplementryBillDto = iReceivableDemandEntryService
                .saveReceivableDemandEntry(receivableDemandEntryDto);

        sendSmsEmail(noDuesDto, empId, organisation, supplementryBillDto);

        waterCommonService.uploadScrutinyDocs(noDuesDto.getApplicationId(), organisation.getOrgid(), empId, serviceId, null);
        return supplementryBillDto;
    }

    private void setDetaildemandValue(ReceivableDemandEntryDetailsDTO rcvblDemand, Long empId, String macAddress, long orgid,
            Date date) {
        rcvblDemand.setCreatedBy(empId);
        rcvblDemand.setCreatedDate(date);
        rcvblDemand.setLgIpMac(macAddress);
        rcvblDemand.setIsDeleted(MainetConstants.FlagN);
        rcvblDemand.setOrgid(orgid);
    }

    private void sendSmsEmail(NoDuesRequestDTO noDuesDto, Long empId, Organisation organisation,
            ReceivableDemandEntryDTO supplementryBillDto) {
        SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(noDuesDto.getApplicationId().toString());
        dto.setEmail(noDuesDto.getApplicantDetailDto().getEmailId());
        dto.setMobnumber(noDuesDto.getApplicantDetailDto().getMobileNo().toString());
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setAppName(noDuesDto.getApplicantDetailDto().getApplicantFirstName() + " "
                + noDuesDto.getApplicantDetailDto().getApplicantLastName());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setOrgId(organisation.getOrgid());
        dto.setLoiAmt(supplementryBillDto.getBillAmount().toString());
        dto.setUserId(empId);
        dto.setReferenceNo(supplementryBillDto.getRefNumber());
        String menuURL = "NoDuesBillGenerationIssue.html";
        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL;
        if(noDuesDto.getApplicationDate()!=null)
        dto.setAppDate(Utility.dateToString(noDuesDto.getApplicationDate()));

        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto, organisation,
                dto.getLangId());
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public ProcessFourDTO fetchMisuseAndFraudlentData(String applicationId) {
        ProcessFourDTO processfourDTO = new ProcessFourDTO();
        List<TbWtP4FraudulentDTO> fraudulent = new ArrayList<>(0);
        List<TbWtP4MisuseDTO> misuse = new ArrayList<>(0);

        List<TbWtP4Fraudulent> fraud = tbWtP4FraudulentRepository.findByIdnNo(applicationId);
        List<TbWtP4Misuse> misUse = tbWtP4MisuseRepository.findByIdnNo(applicationId);

        if (fraud != null && !fraud.isEmpty()) {
            fraud.forEach(fraudulentEntity -> {
                if (fraudulentEntity.getIsDeleted() != null && !fraudulentEntity.getIsDeleted().equals(MainetConstants.FlagY)) {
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
                if (misUseEntity.getIsDeleted() != null && !misUseEntity.getIsDeleted().equals(MainetConstants.FlagY)) {
                    TbWtP4MisuseDTO misuseDto = new TbWtP4MisuseDTO();
                    BeanUtils.copyProperties(misUseEntity, misuseDto);
                    misuse.add(misuseDto);
                }
            });
            processfourDTO.setMisusewater(MainetConstants.FlagY);
        } else {
            processfourDTO.setMisusewater(MainetConstants.FlagN);
        }

        processfourDTO.setMisuse(misuse);
        processfourDTO.setFraudulent(fraudulent);
        return processfourDTO;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveMsRemarksWithCharges(List<TbKLinkCcnDTO> linkDetails, NoDuesCutOffDTO chargesDto,
            ProcessFourDTO processFourDTO,
            Long apmApplicationId, Long serviceId) {
        List<NoDuesChargesEntity> cutoffDeatils = new ArrayList<>(0);
        if (chargesDto.getMeterStolenDetails() != null
                && !chargesDto.getMeterStolenDetails().isEmpty()) {
            chargesDto.getMeterStolenDetails().forEach(m -> {
                NoDuesChargesEntity mu = new NoDuesChargesEntity();
                BeanUtils.copyProperties(m, mu);
                mu.setIsDeleted(MainetConstants.N_FLAG);
                mu.setFlag("DAMAGE");
                if (mu.getCnCutOffId() == null) {
                    mu.setCreatedBy(chargesDto.getEmpId());
                    mu.setCreatedDate(new Date());
                    mu.setLgIpMac(chargesDto.getMacAddress());
                    mu.setOrgId(chargesDto.getOrgId());
                    mu.setApplicationId(apmApplicationId.toString());
                } else {
                    mu.setUpdatedBy(chargesDto.getEmpId());
                    mu.setUpdatedDate(new Date());
                    mu.setLgIpMacUpd(chargesDto.getMacAddress());
                }
                cutoffDeatils.add(mu);
            });
        }
        noDuesChargeRepository.save(cutoffDeatils);

        if (linkDetails != null && !linkDetails.isEmpty()) {
            linkDetails.forEach(link -> {
                if (link.getLcOldccn() != null && !link.getLcOldccn().isEmpty()) {
                    if (link.getLcId() <= 0) {
                        TbKLinkCcn linkccn = new TbKLinkCcn();
                        BeanUtils.copyProperties(link, linkccn);
                        linkccn.setCsIdn(apmApplicationId);
                        linkccn.setIsDeleted(MainetConstants.FlagN);
                        linkccn.setOrgIds(chargesDto.getOrgId());
                        linkccn.setUserIds(chargesDto.getEmpId());
                        linkccn.setLmodDate(new Date());
                        waterRepository.saveExistingLinkCCN(linkccn);
                    } else {
                        TbKLinkCcn linkCcn = waterRepository.fetchLinkCcn(link.getLcId());
                        BeanUtils.copyProperties(link, linkCcn);
                        linkCcn.setUpdatedBy(chargesDto.getEmpId());
                        linkCcn.setUpdatedDate(new Date());
                        waterRepository.saveExistingLinkCCN(linkCcn);
                    }
                }

            });
        }

        List<TbWtP4Fraudulent> fraud = new ArrayList<>(0);
        List<TbWtP4Misuse> misUse = new ArrayList<>(0);

        if (processFourDTO.getFraudulent() != null
                && !processFourDTO.getFraudulent().isEmpty()) {
            processFourDTO.getFraudulent().forEach(f -> {
                TbWtP4Fraudulent fd = new TbWtP4Fraudulent();
                BeanUtils.copyProperties(f, fd);

                if (processFourDTO.getFraudulentwater().equals(MainetConstants.FlagY)) {
                    fd.setIsDeleted(MainetConstants.N_FLAG);
                } else {
                    fd.setIsDeleted(MainetConstants.Y_FLAG);
                }
                if (fd.getFraudulentId() == null) {
                    fd.setCreatedBy(chargesDto.getEmpId());
                    fd.setCreatedDate(new Date());
                    fd.setLgIpMac(chargesDto.getMacAddress());
                    fd.setOrgId(chargesDto.getOrgId());
                    fd.setIdnNo(apmApplicationId.toString());

                } else {
                    fd.setUpdatedBy(chargesDto.getEmpId());
                    fd.setUpdatedDate(new Date());
                    fd.setLgIpMacUpd(chargesDto.getMacAddress());
                }
                fraud.add(fd);
            });
            tbWtP4FraudulentRepository.save(fraud);
        }
        if (processFourDTO.getMisuse() != null && !processFourDTO.getMisuse().isEmpty()) {
            processFourDTO.getMisuse().forEach(m -> {
                TbWtP4Misuse mu = new TbWtP4Misuse();
                BeanUtils.copyProperties(m, mu);
                if (processFourDTO.getMisusewater().equals(MainetConstants.FlagY)) {
                    mu.setIsDeleted(MainetConstants.N_FLAG);
                } else {
                    mu.setIsDeleted(MainetConstants.Y_FLAG);
                }
                if (mu.getMisuseId() == null) {
                    mu.setCreatedBy(chargesDto.getEmpId());
                    mu.setCreatedDate(new Date());
                    mu.setLgIpMac(chargesDto.getMacAddress());
                    mu.setOrgId(chargesDto.getOrgId());
                    mu.setIdnNo(apmApplicationId.toString());

                } else {
                    mu.setUpdatedBy(chargesDto.getEmpId());
                    mu.setUpdatedDate(new Date());
                    mu.setLgIpMacUpd(chargesDto.getMacAddress());
                }
                misUse.add(mu);
            });
            tbWtP4MisuseRepository.save(misUse);
        }

        waterCommonService.uploadScrutinyDocs(apmApplicationId, chargesDto.getOrgId(), chargesDto.getEmpId(), serviceId, null);
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public NoDuesOutStandingDTO fetchPrior2000OutStanding(String csCcn, Long orgId) {
        NoDuesOutStandingDTO priorDto = new NoDuesOutStandingDTO();
        priorDto.setCcnNo(csCcn);

        Object[] details = noDuesPriorOutstandingRepository.getPriorOutStandingByCcnNo(csCcn, orgId);

        if (details.length > 0) {            
            Object[] data = (Object[]) details[0];
            if (data[6] != null)
                priorDto.setAdditionalCharge(Double.valueOf(data[6].toString()));
            if (data[5] != null)
                priorDto.setMeterCharge(Double.valueOf(data[5].toString()));
            if (data[3] != null)
                priorDto.setWaterCharge(Double.valueOf(data[3].toString()));
            if (data[4] != null)
                priorDto.setSewerageCharge(Double.valueOf(data[4].toString()));
            if (data[1] != null)
                priorDto.setOutStanding(Double.valueOf(data[1].toString()));
        }
        return priorDto;
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public NoDuesOutStandingDTO fetchAfter2000OutStanding(String csCcn) {
        NoDuesOutStandingDTO  dto = new NoDuesOutStandingDTO();
        dto.setCcnNo(csCcn);
        BigDecimal totalOutstading = new BigDecimal("0");        
        final List<BigDecimal> resultList = refundAndAdjustmentRepository.getOutStandingBillDetails(csCcn);
        if ((null != resultList) && !resultList.isEmpty()) {           
            for (BigDecimal outsandingAmt : resultList) {
                totalOutstading = totalOutstading.add(outsandingAmt);
            }
            dto.setOutStanding(Double.valueOf(totalOutstading.toString()));
        }
        return dto;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveApprovalRemark(NoDuesRemarkDTO remarkDTO, ApplicantDetailDTO applicantDetailDTO, Long empId, String emailIds, Organisation organisation, String flag) {
        NoDuesRemarkEntity entity = new NoDuesRemarkEntity();
        BeanUtils.copyProperties(remarkDTO, entity);
        noDuesRemarkRepository.save(entity);
        
        
        if(flag.equals(MainetConstants.FlagA)) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(remarkDTO.getApplicationId());
        dto.setEmail(applicantDetailDTO.getEmailId());
        dto.setMobnumber(applicantDetailDTO.getMobileNo());
        final String fullName = replaceNull(applicantDetailDTO.getApplicantFirstName()) + MainetConstants.WHITE_SPACE + replaceNull(applicantDetailDTO.getApplicantMiddleName()) + MainetConstants.WHITE_SPACE + replaceNull(applicantDetailDTO.getApplicantLastName());
        dto.setAppName(fullName.trim()); dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setUserId(empId);
        dto.setEmail(dto.getEmail()+ MainetConstants.operator.COMMA +emailIds);
        dto.setAppDate(remarkDTO.getAppDate());
       
        ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "NoDuesCertificateIssue.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        }
        
    }
    
    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }
    
    @Override
    @Transactional(readOnly=true)
    @WebMethod(exclude = true)
    public NoDuesRemarkDTO getNoDuesApprovalRemarkByApplicationId(String applicationId) {
        NoDuesRemarkDTO dto = new NoDuesRemarkDTO();
        NoDuesRemarkEntity entity = noDuesRemarkRepository.getByApplicationId(applicationId);
        if(entity!=null)
        BeanUtils.copyProperties(entity, dto);
        return dto;
        
    }
    
    @Override
    @POST
    @Path("/getApplicantDetailsByApplicationId/{applicationId}/orgId/{orgId}")
    @Transactional(readOnly = true)
    public ApplicantDetailDTO getApplicantDetailsByApplicationId(@PathParam("applicationId") String applicationId,
            @PathParam("orgId") Long orgId) {        
        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
        TbCfcApplicationMstEntity cfcMaster  = cFCApplicationMasterService.getCFCApplicationByApplicationId(Long.valueOf(applicationId), orgId);
        if (cfcMaster != null && cfcMaster.getApmApplicationId() != null) {
            CFCApplicationAddressEntity cfcAddress = cFCApplicationMasterService.getApplicantsDetails(cfcMaster.getApmApplicationId());
            applicantDetailDto.setApplicantFirstName(cfcMaster.getApmFname());
            applicantDetailDto.setApplicantLastName(cfcMaster.getApmLname());
            applicantDetailDto.setApplicantMiddleName(cfcMaster.getApmMname());
            applicantDetailDto.setApplicantTitle(cfcMaster.getApmTitle());
            if (cfcMaster.getLocId() != null) {                
                applicantDetailDto.setDwzid1(cfcMaster.getLocId());
            }
            applicantDetailDto.setSacNo(cfcMaster.getPropertyNo());
            applicantDetailDto.setMobileNo(cfcAddress.getApaMobilno());
            applicantDetailDto.setEmailId(cfcAddress.getApaEmail());
            applicantDetailDto.setVillageTownSub(cfcAddress.getApaCityName());// address2
            applicantDetailDto.setAreaName(cfcAddress.getApaAreanm());// address1
            applicantDetailDto.setRoadName(cfcAddress.getApaRoadnm());// address3
            applicantDetailDto.setBuildingName(cfcAddress.getApaBldgnm());// address4
            if (cfcAddress.getApaPincode() != null)
                applicantDetailDto.setPinCode(cfcAddress.getApaPincode().toString());// pinCode

            applicantDetailDto.setApmPostalAddress1(cfcAddress.getApmPostalAddress1());
            applicantDetailDto.setApmPostalAddress2(cfcAddress.getApmPostalAddress2());
            applicantDetailDto.setApmPostalAddress3(cfcAddress.getApmPostalAddress3());
            applicantDetailDto.setApmPostalAddress4(cfcAddress.getApmPostalAddress4());
            if (cfcAddress.getApaPostalPincode() != null)
                applicantDetailDto.setApaPostalPincode(cfcAddress.getApaPostalPincode());
            applicantDetailDto.setApaSiteAddress(cfcAddress.getApaSiteAddress());
        }

        return applicantDetailDto;
    }

    @Override
    @POST
    @Transactional
    @Path("/uploadReceipts")
    public String uploadReceipts(@RequestBody NoDuesRequestDTO requestDTO) {      
        JSONObject json = new JSONObject();
        fileUploadService.doFileUpload(requestDTO.getDocumentList(), requestDTO);
        json.put("status", "success");        
        return json.toString();
    }

    @Override
    public void NoDuesHcbVerificationRejectionNotification(NoDuesRequestDTO reqDto, Organisation organisation, Long empId,
            String remark) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(reqDto.getApplicationId().toString());
        dto.setEmail(reqDto.getApplicantDetailDto().getEmailId());
        dto.setMobnumber(reqDto.getApplicantDetailDto().getMobileNo());
        final String fullName = replaceNull(reqDto.getApplicantDetailDto().getApplicantFirstName()) + MainetConstants.WHITE_SPACE + replaceNull(reqDto.getApplicantDetailDto().getApplicantMiddleName()) + MainetConstants.WHITE_SPACE + replaceNull(reqDto.getApplicantDetailDto().getApplicantLastName());
        dto.setAppName(fullName.trim());   
        //dto.setConNo(csmrInfo.getCsCcn());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setUserId(empId);
        dto.setRegReason(remark);     
        ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "NoDuesCertificateIssue.html", PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED, dto, organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
                
    }    

}
