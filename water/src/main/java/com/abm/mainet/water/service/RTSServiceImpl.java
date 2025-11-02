package com.abm.mainet.water.service;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.client.FileNetApplicationClient;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.ChangeOwnershipEntity;
import com.abm.mainet.water.domain.ComplaintWaterPressureEntity;
import com.abm.mainet.water.domain.ConnectionRestorationEntity;
import com.abm.mainet.water.domain.CsmrInfoHistEntity;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.EKYCUpdateEntity;
import com.abm.mainet.water.domain.RTSApplicationsEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrAddEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.ChangeOwnershipDTO;
import com.abm.mainet.water.dto.ComplaintWaterPressureDTO;
import com.abm.mainet.water.dto.ConnectionRestorationDTO;
import com.abm.mainet.water.dto.EKYCUpdateDTO;
import com.abm.mainet.water.dto.RTSCommonDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.repository.ChangeOwnershipRepository;
import com.abm.mainet.water.repository.ComplaintWaterPressureRpository;
import com.abm.mainet.water.repository.ConnectionRestorationRepository;
import com.abm.mainet.water.repository.EKYCRepository;
import com.abm.mainet.water.repository.RTSApplicationRepository;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.repository.TbWtCsmrInfoRepository;
import com.abm.mainet.water.utility.WaterCommonUtility;

import io.swagger.annotations.Api;

@Service
@WebService(endpointInterface = "com.abm.mainet.water.service.RTSService")
@Api(value = "/rtsservice")
@Path("/rtsservice")
public class RTSServiceImpl implements RTSService {

    private static Logger log = Logger.getLogger(RTSServiceImpl.class);

    @Resource
    private ILocationMasService iLocationMasService;

    @Autowired
    private ServiceMasterService serviceMaster;

    @Resource
    private IFileUploadService fileUploadService;

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private RTSApplicationRepository rtsRepository;
    
    @Autowired
    private EKYCRepository eKycRepository;

    @Autowired
    private ComplaintWaterPressureRpository complaintRepository;

    @Autowired
    private ChangeOwnershipRepository changeOwnershipRepository;
    
    @Autowired
    private ConnectionRestorationRepository connectionRestorationRepository;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Resource
    private IReceivableDemandEntryService iReceivableDemandEntryService;

    @Resource
    private CommonService commonService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IFinancialYearService iFinancialYearService;

    @Autowired
    private ISMSAndEmailService ismsAndEmailService;

    @Autowired
    private ICFCApplicationMasterService cFCApplicationMasterService;

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    @Autowired
    private HelpDeskService helpDeskService;

    @Autowired
    private BillMasterService billMasterService;

    @Resource
    private ApplicationService applicationService;

    @Autowired
    private NewWaterRepository waterRepository;
    
    @Autowired
    private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;
    
    @Resource
    private MessageSource messageSource;
    
    @Autowired
    private TbWtCsmrInfoRepository csmrRepository;
    
    @Resource
    private AuditService auditService;    
   

    @Override
    @POST
    @Transactional
    @Path("/savePrepareWaterBillApplication")
    public RTSRequestDTO savePrepareWaterBillApplication(@RequestBody final RTSRequestDTO requestDTO) {
        RTSRequestDTO response = savePrepareWaterBillApplicationForm(requestDTO);
        uploadAndSaveDocument(requestDTO, "WATER_BILL_COPY");
        initiateWorkFlowForFreeService(requestDTO);
        preapareAndSendSmsEmail(requestDTO, requestDTO.getRtsDto().getCreatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED);
        return response;
    }

    @Transactional
    private void preapareAndSendSmsEmail(RTSRequestDTO requestDTO, Organisation organisation, Long empId, Long applicationId) {

        requestDTO.getApplicantDetailDto().setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        WaterCommonUtility.sendSMSandEMail(requestDTO.getApplicantDetailDto(), applicationId,
                null, requestDTO.getServiceShortCode(), organisation);
    }

    @Transactional
    @WebMethod(exclude = true)
    private RTSRequestDTO savePrepareWaterBillApplicationForm(final RTSRequestDTO requestDTO) {

        try {
            final Long applicationId = applicationService.createApplication(requestDTO);
            requestDTO.setApplicationId(applicationId);
            RTSApplicationsEntity entity = new RTSApplicationsEntity();
            BeanUtils.copyProperties(requestDTO.getRtsDto(), entity);
            entity.setApplicationId(applicationId);
            requestDTO.getRtsDto().setApplicationId(applicationId);
            entity = rtsRepository.save(entity);
            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.SUCCESS);
        } catch (final Exception ex) {
            log.error("In saving No Dues Certificate Application", ex);
            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);

        }

        return requestDTO;
    }

    @Transactional
    @WebMethod(exclude = true)
    public void initiateWorkFlowForFreeService(final RTSRequestDTO requestDTO) {

        Long locId = null;
      
        String checklistFlag = null;
        ServiceMaster serviceMaster1 = serviceMaster.getServiceMaster(requestDTO.getRtsDto().getServiceId(), requestDTO.getRtsDto().getOrgId());
        Organisation org = new Organisation();
        org.setOrgid(requestDTO.getRtsDto().getOrgId());
                        
        final List<LookUp> lookUps = CommonMasterUtility.getLookUps("APL",
                        org);
        for (final LookUp lookUp : lookUps) {
            if (serviceMaster1.getSmChklstVerify() != null
                    && lookUp.getLookUpId() == serviceMaster1.getSmChklstVerify()) {
                checklistFlag = lookUp.getLookUpCode();
                break;
            }
        }
        ApplicationMetadata applicationData = new ApplicationMetadata();
        applicationData.setApplicationId(requestDTO.getApplicationId());
        
        if (MainetConstants.Common_Constant.ACTIVE_FLAG.equalsIgnoreCase(checklistFlag)) {
            applicationData.setIsCheckListApplicable(true);
        } else {
            applicationData.setIsCheckListApplicable(false);
        }
    
        applicationData.setOrgId(requestDTO.getOrgId());
        if(requestDTO.getRtsDto().getLocationId() !=null) {
                  locId = requestDTO.getRtsDto().getLocationId();
        }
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

    @Override
    @POST
    @Transactional(readOnly = true)
    @Path("/getCcnDetails")
    public RTSRequestDTO getCcnDetailsByCsCcn(RTSRequestDTO requestDto) {

        TbWtCsmrInfoDTO csmrInfoDto = new TbWtCsmrInfoDTO();
        TbWtCsmrAddDTO address = new TbWtCsmrAddDTO();
        TbWtCsmrInfoEntity entity =null;
         entity = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(requestDto.getRtsDto().getCsCcn());
         if(entity==null && requestDto.getRtsDto().getCsCcnIdnId()!=null) {
        	 entity = waterRepository.getApplicantInformationById(Long.valueOf(requestDto.getRtsDto().getCsCcnIdnId()), requestDto.getOrgId());
         }
         
        if(entity!=null) {
        TbWtCsmrAddEntity csmrAdd = waterRepository.fetchAddressData(entity.getCsIdn());
        BeanUtils.copyProperties(entity, csmrInfoDto);
        BeanUtils.copyProperties(csmrAdd, address);
        csmrInfoDto.setAddress(address);
        csmrInfoDto.setFqID(entity.getCsBillScheduleId());
        if (entity.getCsDisCap() != null) {
            csmrInfoDto.setCsDisCap(entity.getCsDisCap().doubleValue());
        }
        csmrInfoDto.setCsCcnCategory1(entity.getCsCcnCategory1());
        csmrInfoDto.setCsFromDt(entity.getCsFromDt());
        csmrInfoDto.setCsToDt(entity.getCsToDt());
        if (entity.getCsRateCode() != null) {
            csmrInfoDto.setRateCode(entity.getCsRateCode().toString());
        }
        csmrInfoDto.setRule(entity.getRule());
        csmrInfoDto.setCsMeterSize(entity.getCsMeterSize());
        csmrInfoDto.setConnectionDate(Utility.dateToString(entity.getCsDate()));
        requestDto.setCsmrInfo(csmrInfoDto);
        if(entity.getPmPropNo()!=null)
        requestDto.getRtsDto().setSacNo(entity.getPmPropNo());

        if (csmrInfoDto.getLocId() != null) {
            String locMas = iLocationMasService.getLocationNameById(csmrInfoDto.getLocId(), csmrInfoDto.getOrgId());
            if (locMas != null) {
                requestDto.getRtsDto().setWardName(locMas);
            }
            requestDto.setLocId(csmrInfoDto.getLocId());
        }
        Organisation org = new Organisation();
        org.setOrgid(csmrInfoDto.getOrgId());

        requestDto.getRtsDto().setSlumOrNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfoDto.getSlumNonSlum(), org).getLookUpCode());

        TbBillMas billMas = billMasterService.getLatestBillByCsidn(csmrInfoDto.getCsIdn(), csmrInfoDto.getOrgId());
        if (billMas != null) {
            // requestDto.getRtsDto().setCycle(billMas.getCycleId());
            // requestDto.getRtsDto().setFyId(billMas.getBmYear());
            requestDto.getRtsDto().setFromDate(billMas.getBmFromdt());
            requestDto.getRtsDto().setToDate(billMas.getBmTodt());

            List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
            if (financialYear != null && !financialYear.isEmpty()) {
                financialYear.forEach(fy -> {
                    if (fy.getId().equals(billMas.getBmYear())) {
                        requestDto.getRtsDto().setFyear(fy.getText());
                    }
                });
            }

            List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(csmrInfoDto.getFqID());
            if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
                cycleFrequency.forEach(cycle -> {
                    if (cycle.getCycleId().equals(billMas.getCycleId())) {
                        requestDto.getRtsDto().setCycle(cycle.getCycleDisplays());
                    }
                });
            }
            List<Object[]> lastestMeterReading = tbWtBillMasJpaRepository.fetchLatestMeterReadingByCnn(
                    requestDto.getRtsDto().getCsCcn(),
                    csmrInfoDto.getOrgId());
            if (lastestMeterReading != null && !lastestMeterReading.isEmpty()) {
                Object[] data1 = lastestMeterReading.get(0);
                LookUp ccnCurrentStatus = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.parseLong(data1[4].toString()), org);
                if (ccnCurrentStatus.getLookUpCode() != null)
                    requestDto.setStatus(ccnCurrentStatus.getLookUpCode());
            }

            if (csmrInfoDto.getCsCcnSize() != null) {
                String ccnSize = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(csmrInfoDto.getCsCcnSize(), org)
                        .getDescLangFirst();
                requestDto.getCsmrInfo().setCcnSizeDesc(ccnSize);
            }
            if(csmrInfoDto.getCsCcnCategory1()!=null) {
            LookUp Category = CommonMasterUtility.getHierarchicalLookUp(csmrInfoDto.getCsCcnCategory1(), org);
            if (Category.getDescLangFirst() != null)
                requestDto.getCsmrInfo().setCcnCategoryDesc(Category.getDescLangFirst());
            }
            TbMeterMasEntity metermas = waterRepository.getMeterMasterByMeterId(entity.getCsMeterId());
            if (metermas != null) {

                if (metermas.getMmMeterSizeId() != null) {
                    String mtrSize = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(metermas.getMmMeterSizeId(), org)
                            .getDescLangFirst();
                    requestDto.getCsmrInfo().setMmMtrSize(Long.valueOf(mtrSize));
                }
            }
        }
      }
        return requestDto;
    }

    @Override
    @Transactional(readOnly = true)
    public RTSRequestDTO getRTSapplicationData(Long applicationId, Long orgId) {
        RTSApplicationsEntity entity = rtsRepository.getByApplicationId(applicationId, orgId);
        RTSRequestDTO reqDto = new RTSRequestDTO();
        RTSCommonDTO rtsDto = new RTSCommonDTO();
        BeanUtils.copyProperties(entity, rtsDto);
        reqDto.setRtsDto(rtsDto);
        reqDto.setOrgId(orgId);
        return getCcnDetailsByCsCcn(reqDto);
    }

    
    @Override
    @Transactional(readOnly = true)
    public RTSRequestDTO getRTSunauthorisedApplicationData(Long applicationId, Long orgId) {
        RTSApplicationsEntity entity = rtsRepository.getByApplicationId(applicationId, orgId);
        RTSRequestDTO reqDto = new RTSRequestDTO();
        RTSCommonDTO rtsDto = new RTSCommonDTO();
        BeanUtils.copyProperties(entity, rtsDto);
        reqDto.setRtsDto(rtsDto);
        return reqDto;
    }
    
    @Override
    @Transactional
    public void updatePrepareWaterBillApplication(RTSRequestDTO requestDto, String type) {
        UploadDocument(requestDto, "BILL_COPY");
        RTSApplicationsEntity entity = new RTSApplicationsEntity();
        BeanUtils.copyProperties(requestDto.getRtsDto(), entity);
        rtsRepository.save(entity);
        if (MainetConstants.FlagA.equals(type)) {
            preapareAndSendSmsEmail(requestDto, requestDto.getRtsDto().getUpdatedBy(),
                    PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL);
        }

    }

    @Override
    @Transactional
    public void updateDisconectWaterConnectionApplication(RTSRequestDTO requestDto, String type) {
        UploadDocument(requestDto, "SITE_INSPECTION_REPORT");
        RTSApplicationsEntity entity = new RTSApplicationsEntity();
        BeanUtils.copyProperties(requestDto.getRtsDto(), entity);
        rtsRepository.save(entity);

        ComplaintWaterPressureEntity cmEntity = new ComplaintWaterPressureEntity();
        BeanUtils.copyProperties(requestDto.getComplaintWPDTO(), cmEntity);
        cmEntity.setApplicationId(entity.getApplicationId());
        cmEntity = complaintRepository.save(cmEntity);

        if (MainetConstants.FlagA.equals(type)) {
            preapareAndSendSmsEmail(requestDto, requestDto.getRtsDto().getUpdatedBy(),
                    PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL);
        }

    }

    @Override
    @Transactional
    public void UploadDocument(RTSRequestDTO requestDto, String docName) {
        Long orgId = requestDto.getRtsDto().getOrgId();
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
                        throw new FrameworkException("error while encoding", e);
                    }
                    String fileName = file.getName();
                    if ((fileName != null) && fileName.contains(MainetConstants.operator.FORWARD_SLACE)) {
                        fileName = fileName.replace(MainetConstants.operator.FORWARD_SLACE,
                                MainetConstants.operator.UNDER_SCORE);
                    }
                    final StringBuilder builder = new StringBuilder();
                    builder.append(orgId)
                            .append(MainetConstants.FILE_PATH_SEPARATOR)
                            .append("RTS")
                            .append(MainetConstants.FILE_PATH_SEPARATOR)
                            .append(Utility.getTimestamp());

                    final String dirPath = builder.toString();
                    // data.setMrdImageName(fileName);
                    // data.setMrdImagePath(dirPath);
                    final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
                    documentDetailsVO
                            .setDocumentByteCode(bytestring);
                    /*
                     * if(requestDto.getServiceShortCode().equalsIgnoreCase(MainetConstants.RTS.DISCONNECT_WATER_CONNECTION)) {
                     * documentDetailsVO.setDoc_DESC_ENGL("SITE_INSPECTION_REPORT");
                     * documentDetailsVO.setDoc_DESC_Mar("SITE_INSPECTION_REPORT"); }else {
                     */
                    documentDetailsVO.setDoc_DESC_ENGL(docName);
                    documentDetailsVO.setDoc_DESC_Mar(docName);
                    // }
                    fileUploadService.convertAndSaveFile(
                            documentDetailsVO, fileNetPath,
                            dirPath, fileName);

                    requestDto.getRtsDto().setDocumentPath(dirPath + MainetConstants.FILE_PATH_SEPARATOR + fileName);
                }
            }
        }

        
        if ((FileUploadUtility.getCurrent().getFileMap() != null) && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            List<DocumentDetailsVO> docs = new ArrayList<>(0);
            DocumentDetailsVO doc = null;
            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                if (entry.getKey()>=(1l)) {
                    // in upload site map checker action tag has file upload as Key '0' hence other // file upload should start
                    // with key '1'
                    final List<File> list = new ArrayList<>(entry.getValue());
                    for (final File file : list) {
                        try {
                            doc = new DocumentDetailsVO();
                            final Base64 base64 = new Base64();
                            final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                            doc.setDocumentByteCode(bytestring);
                            doc.setDocumentName(file.getName());
                            doc.setDoc_DESC_ENGL(docName);
                            doc.setDoc_DESC_Mar(docName);
                            docs.add(doc);
                        } catch (final IOException e) {
                            log.error("Exception has been occurred in file byte to string conversions", e);
                            throw new FrameworkException("Exception has been occurred in file byte to string conversions", e);
                        }
                    }
                }
            }
            requestDto.setApplicationId(requestDto.getRtsDto().getApplicationId());
            requestDto.setOrgId(requestDto.getRtsDto().getOrgId());
            requestDto.setUserId(requestDto.getRtsDto().getUpdatedBy());
            requestDto.setReferenceId(docName + requestDto.getRtsDto().getApplicationId());
            fileUploadService.doFileUpload(docs, requestDto);
           /* waterCommonService.uploadScrutinyDocs(requestDto.getRtsDto().getApplicationId(), requestDto.getRtsDto().getOrgId(),
                    requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getServiceId(), null);*/
        }
         
    }

    @Override
    @POST
    @Transactional
    @Path("/saveComaplaintWaterPressureApplication")
    public RTSRequestDTO saveComaplaintWaterPressureApplication(RTSRequestDTO requestDTO) {
        RTSRequestDTO response = saveComaplaintWaterPressureApplicationForm(requestDTO);
        uploadAndSaveDocument(requestDTO, "WATER_BILL_COPY");
        initiateWorkFlowForFreeService(requestDTO);
        preapareAndSendSmsEmail(requestDTO, requestDTO.getRtsDto().getCreatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED);
        return response;
    }

    @Transactional
    @WebMethod(exclude = true)
    private RTSRequestDTO saveComaplaintWaterPressureApplicationForm(final RTSRequestDTO requestDTO) {

        try {
            final Long applicationId = applicationService.createApplication(requestDTO);
            requestDTO.setApplicationId(applicationId);
            RTSApplicationsEntity entity = new RTSApplicationsEntity();
            BeanUtils.copyProperties(requestDTO.getRtsDto(), entity);
            entity.setApplicationId(applicationId);
            requestDTO.getRtsDto().setApplicationId(applicationId);
            entity = rtsRepository.save(entity);

            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.SUCCESS);
        } catch (final Exception ex) {
            log.error("In saving RTS Application", ex);
            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);

        }

        return requestDTO;
    }

    @Override
    @Transactional(readOnly = true)
    public RTSRequestDTO getComplaintWaterPressureAppData(Long applicationId, Long orgId) {
        RTSApplicationsEntity entity = rtsRepository.getByApplicationId(applicationId, orgId);
        RTSRequestDTO reqDto = new RTSRequestDTO();
        RTSCommonDTO rtsDto = new RTSCommonDTO();
        BeanUtils.copyProperties(entity, rtsDto);
        reqDto.setRtsDto(rtsDto);

        ComplaintWaterPressureEntity cmEntity = complaintRepository.getByApplicationId(applicationId, orgId);
        if (cmEntity != null) {
            ComplaintWaterPressureDTO complaintWPDTO = new ComplaintWaterPressureDTO();
            BeanUtils.copyProperties(cmEntity, complaintWPDTO);
            reqDto.setComplaintWPDTO(complaintWPDTO);
        }
        return getCcnDetailsByCsCcn(reqDto);
    }

    @Override
    @Transactional
    public void updateComplaintWaterPressureAppData(RTSRequestDTO requestDto, String type) {

        UploadDocument(requestDto, "SITE_INSPECTION_REPORT");
        RTSApplicationsEntity entity = new RTSApplicationsEntity();
        BeanUtils.copyProperties(requestDto.getRtsDto(), entity);
        rtsRepository.save(entity);

        ComplaintWaterPressureEntity cmEntity = new ComplaintWaterPressureEntity();
        BeanUtils.copyProperties(requestDto.getComplaintWPDTO(), cmEntity);
        cmEntity.setApplicationId(entity.getApplicationId());
        cmEntity = complaintRepository.save(cmEntity);

        if (MainetConstants.FlagA.equals(type)) {
            preapareAndSendSmsEmail(requestDto, requestDto.getRtsDto().getUpdatedBy(),
                    PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL);
        }

    }

    private void preapareAndSendSmsEmail(RTSRequestDTO requestDto, Long empId, String type) {
        Organisation organisation = new Organisation();
        organisation.setOrgid(requestDto.getRtsDto().getOrgId());

        final String serviceShrtName = serviceMaster
                .fetchServiceShortCode(requestDto.getRtsDto().getServiceId(), requestDto.getRtsDto().getOrgId());

        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(requestDto.getRtsDto().getApplicationId().toString());
        dto.setEmail(requestDto.getRtsDto().getEmailId());
        dto.setMobnumber(requestDto.getRtsDto().getMobileNo().toString());
        final String fullName = replaceNull(requestDto.getRtsDto().getApplicantFirstName()) + MainetConstants.WHITE_SPACE
                + replaceNull(requestDto.getRtsDto().getApplicantMiddleName()) + MainetConstants.WHITE_SPACE
                + replaceNull(requestDto.getRtsDto().getApplicantLastName());
        dto.setAppName(fullName.trim());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        dto.setUserId(empId);
        dto.setAppDate(Utility.dateToString(requestDto.getRtsDto().getCreatedDate()));
        dto.setRegReason(requestDto.getRtsDto().getFinalRemark());
        if (requestDto.getDirPath() != null && requestDto.getRtsDto().getDocumentPath() != null) {
            final String outputPath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER
                    + MainetConstants.FILE_PATH_SEPARATOR + "SHOW_DOCS";
            String filePath = Utility.downloadedFileUrl(requestDto.getRtsDto().getDocumentPath(), outputPath,
                    FileNetApplicationClient.getInstance());
            dto.setP1(requestDto.getDirPath() + MainetConstants.FILE_PATH_SEPARATOR + filePath);
        }

        if (MainetConstants.RTS.PREPARE_WATER_BILL_SERVICE.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "PrepareWaterBillService.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.COMPLAINT_ABOUT_WATER_QUALITY.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ComplaintWaterQuality.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.COMPLAINT_ABOUT_WATER_PRESSURE.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ComplaintWaterPressure.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.CHANGE_OWNERSHIP_SERVICE.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ChangeOwnershipService.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.COMPLAINT_OF_NONWORKING_METER.equals(serviceShrtName)) {
            dto.setMsg(requestDto.getRtsDto().getUwcComment());
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ComplaintOfNonWorkingMeterService.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.CHANGE_IN_SIZE_OF_CONNECTION_SERVICE.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ChangeInSizeOfConnectionService.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.CONNECTION_RESTORATION_SERVICE.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ConnectionRestorationService.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.DISCONNECT_WATER_CONNECTION.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "DisconnectTemporaryPermanentWaterConnection.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.UNAUTHORISED_WATER_CONNECTION.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "UnauthorisedWaterConnection.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        } else if (MainetConstants.RTS.CHANGE_IN_USE.equals(serviceShrtName)) {
            ismsAndEmailService.sendEmailSMS(MainetConstants.WATER_DEPARTMENT_CODE, "ChangeInUse.html", type, dto,
                    organisation, MainetConstants.DEFAULT_LANGUAGE_ID);
        }
    }

    private String replaceNull(String name) {
        if (name == null) {

            name = MainetConstants.BLANK;
        }
        return name;
    }

    @Override
    @POST
    @Path("/saveChangeOwnershipApplication")
    @Transactional
    public RTSRequestDTO saveChangeOwnershipApplication(RTSRequestDTO requestDTO) {
        RTSRequestDTO response = savePrepareWaterBillApplicationForm(requestDTO);
        uploadAndSaveDocument(requestDTO, "WATER_BILL_COPY");
        initiateWorkFlowForFreeService(requestDTO);
        preapareAndSendSmsEmail(requestDTO, requestDTO.getRtsDto().getCreatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED);
        return response;
    }

    @Transactional
    @Override
    public void uploadAndSaveDocument(RTSRequestDTO requestDto, String docName) {
        if ((requestDto.getDocumentList() != null) && !requestDto.getDocumentList().isEmpty()) {
            requestDto.setApplicationId(requestDto.getRtsDto().getApplicationId());
            requestDto.setOrgId(requestDto.getRtsDto().getOrgId());
            requestDto.setUserId(requestDto.getRtsDto().getCreatedBy());
            requestDto.setReferenceId(docName + MainetConstants.operator.UNDER_SCORE + requestDto.getRtsDto().getApplicationId());
            fileUploadService.doFileUpload(requestDto.getDocumentList(), requestDto);
        } else {
			if (((!MainetConstants.RTS.PREPARE_WATER_BILL_SERVICE.equals(requestDto.getServiceShortCode())
					&& !MainetConstants.RTS.UNAUTHORISED_WATER_CONNECTION.equals(requestDto.getServiceShortCode())
					&& !MainetConstants.RTS.COMPLAINT_ABOUT_WATER_PRESSURE.equals(requestDto.getServiceShortCode())
					&& !MainetConstants.RTS.CHANGE_OWNERSHIP_SERVICE.equals(requestDto.getServiceShortCode())
					&& !MainetConstants.RTS.COMPLAINT_OF_NONWORKING_METER.equals(requestDto.getServiceShortCode())
					&& !MainetConstants.RTS.COMPLAINT_ABOUT_WATER_QUALITY.equals(requestDto.getServiceShortCode())
					&& !MainetConstants.RTS.DISCONNECT_WATER_CONNECTION.equals(requestDto.getServiceShortCode())
					&& !MainetConstants.RTS.CONNECTION_RESTORATION_SERVICE.equals(requestDto.getServiceShortCode()))
					&& FileUploadUtility.getCurrent().getFileMap() != null)
					&& !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
					List<DocumentDetailsVO> docs = new ArrayList<>(0);
					DocumentDetailsVO doc = null;
					for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap()
							.entrySet()) {
						if (entry.getKey().equals(1l)) {
							// in upload site map checker action tag has file upload as Key '0' hence other
							// // file upload should
							// start
							// with key '1'
							final List<File> list = new ArrayList<>(entry.getValue());
							for (final File file : list) {
								try {
									doc = new DocumentDetailsVO();
									final Base64 base64 = new Base64();
									final String bytestring = base64
											.encodeToString(FileUtils.readFileToByteArray(file));
									doc.setDocumentByteCode(bytestring);
									doc.setDocumentName(file.getName());
									doc.setDoc_DESC_ENGL(docName);
									doc.setDoc_DESC_Mar(docName);
									docs.add(doc);
								} catch (final IOException e) {
									log.error("Exception has been occurred in file byte to string conversions", e);
									throw new FrameworkException(
											"Exception has been occurred in file byte to string conversions", e);
								}
							}
						}
					}
					requestDto.setApplicationId(requestDto.getRtsDto().getApplicationId());
					requestDto.setOrgId(requestDto.getRtsDto().getOrgId());
					requestDto.setUserId(requestDto.getRtsDto().getCreatedBy());
					requestDto.setReferenceId(
							docName + MainetConstants.operator.UNDER_SCORE + requestDto.getRtsDto().getApplicationId());
					fileUploadService.doFileUpload(docs, requestDto);
					// waterCommonService.uploadScrutinyDocs(requestDto.getRtsDto().getApplicationId(),
					// requestDto.getRtsDto().getOrgId(),
					// requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getServiceId(),
					// null);
				}			
        }

    }

    @Override
    @Transactional
    public void updateChangeOwnershipApplication(RTSRequestDTO requestDto, String type) {
        if (null != type)
            UploadDocument(requestDto, "HCB_APPROVED_DOCUMENT");
        RTSApplicationsEntity entity = new RTSApplicationsEntity();
        BeanUtils.copyProperties(requestDto.getRtsDto(), entity);
        rtsRepository.save(entity);

        ChangeOwnershipEntity cmEntity = new ChangeOwnershipEntity();
        BeanUtils.copyProperties(requestDto.getChngOwnshpDTO(), cmEntity);
        cmEntity.setApplicationId(entity.getApplicationId());
        cmEntity = changeOwnershipRepository.save(cmEntity);

        if (MainetConstants.FlagA.equals(type)) {
            preapareAndSendSmsEmail(requestDto, requestDto.getRtsDto().getUpdatedBy(),
                    PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL);
        }

    }

    @Override
    @Transactional(readOnly = true)
    public RTSRequestDTO getChangeOwnershipApplicationData(Long applicationId, Long orgId) {
        RTSApplicationsEntity entity = rtsRepository.getByApplicationId(applicationId, orgId);
        RTSRequestDTO reqDto = new RTSRequestDTO();
        RTSCommonDTO rtsDto = new RTSCommonDTO();
        BeanUtils.copyProperties(entity, rtsDto);
        reqDto.setRtsDto(rtsDto);

        ChangeOwnershipEntity cmEntity = changeOwnershipRepository.getByApplicationId(applicationId, orgId);
        if (cmEntity != null) {
            ChangeOwnershipDTO chngownerDTO = new ChangeOwnershipDTO();
            BeanUtils.copyProperties(cmEntity, chngownerDTO);
            reqDto.setChngOwnshpDTO(chngownerDTO);
        }
        return getCcnDetailsByCsCcn(reqDto);
    }

    @Override
    @Transactional
    public void updateConnectionRestorationApplication(RTSRequestDTO requestDto, String type) {

        RTSApplicationsEntity entity = new RTSApplicationsEntity();
        BeanUtils.copyProperties(requestDto.getRtsDto(), entity);
        rtsRepository.save(entity);

        ConnectionRestorationEntity cmEntity = new ConnectionRestorationEntity();
        BeanUtils.copyProperties(requestDto.getConnRestorationDTO(), cmEntity);
        cmEntity.setApplicationId(entity.getApplicationId());
        cmEntity = connectionRestorationRepository.save(cmEntity);
        if(MainetConstants.FlagA.equals(type))
        preapareAndSendSmsEmail(requestDto, requestDto.getRtsDto().getUpdatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.COMPLETE_MSG);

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
    @Transactional
    public RTSRequestDTO saveConnectionRestorationApplication(RTSRequestDTO requestDTO) {
        RTSRequestDTO response = savePrepareWaterBillApplicationForm(requestDTO);
        initiateWorkFlowForFreeService(requestDTO);
        preapareAndSendSmsEmail(requestDTO, requestDTO.getRtsDto().getCreatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED);
        return response;
    }

    @Override
    @Transactional(readOnly=true)
    public RTSRequestDTO getConnectionRestorationApplicationData(Long applicationId, Long orgId) {

        RTSApplicationsEntity entity = rtsRepository.getByApplicationId(applicationId, orgId);
        RTSRequestDTO reqDto = new RTSRequestDTO();
        RTSCommonDTO rtsDto = new RTSCommonDTO();
        BeanUtils.copyProperties(entity, rtsDto);
        reqDto.setRtsDto(rtsDto);

        ConnectionRestorationEntity cmEntity = connectionRestorationRepository.getByApplicationId(applicationId, orgId);
        if (cmEntity != null) {
            ConnectionRestorationDTO restDTO = new ConnectionRestorationDTO();
            BeanUtils.copyProperties(cmEntity, restDTO);
            reqDto.setConnRestorationDTO(restDTO);
        }
        return getCcnDetailsByCsCcn(reqDto);
    
    }

    @Override
    @Transactional
    public ReceivableDemandEntryDTO saveGenerateSuppBill(RTSRequestDTO requestDto, String type) {
        
        ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
        List<ReceivableDemandEntryDetailsDTO> rcvblDemandList = new ArrayList<>();
        BigDecimal totalAmount = new BigDecimal("0");
        Date date = new Date();
        if(requestDto.getConnRestorationDTO()!=null && requestDto.getConnRestorationDTO().getConnRestId() != null) {
        ConnectionRestorationDTO dto = requestDto.getConnRestorationDTO();
        if (dto.getTax1Amnt() != null && dto.getTax1Id() != null && !dto.getTax1Id().equals(0L)) {
            ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
            rcvblDemand.setTaxId(dto.getTax1Id());
            rcvblDemand.setBillDetailsAmount(dto.getTax1Amnt());
            totalAmount= totalAmount.add(dto.getTax1Amnt());
            setDetaildemandValue(rcvblDemand, requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getLgIpMacUpd(),
                    requestDto.getRtsDto().getOrgId(), date);
            rcvblDemandList.add(rcvblDemand);
        }

        if (dto.getTax2Amnt() != null && dto.getTax2Id() != null && !dto.getTax2Id().equals(0L)) {
            ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
            rcvblDemand.setTaxId(dto.getTax2Id());
            rcvblDemand.setBillDetailsAmount(dto.getTax2Amnt());
            totalAmount = totalAmount.add(dto.getTax2Amnt());
            setDetaildemandValue(rcvblDemand, requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getLgIpMacUpd(),
                    requestDto.getRtsDto().getOrgId(), date);
            rcvblDemandList.add(rcvblDemand);
        }
        if (dto.getTax3Amnt() != null && dto.getTax3Id() != null && !dto.getTax3Id().equals(0L)) {
            ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
            rcvblDemand.setTaxId(dto.getTax3Id());
            rcvblDemand.setBillDetailsAmount(dto.getTax3Amnt());
            totalAmount=totalAmount.add(dto.getTax3Amnt());
            setDetaildemandValue(rcvblDemand, requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getLgIpMacUpd(),
                    requestDto.getRtsDto().getOrgId(), date);
            rcvblDemandList.add(rcvblDemand);
        }
        if (dto.getTax4Amnt() != null && dto.getTax4Id() != null && !dto.getTax4Id().equals(0L)) {
            ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
            rcvblDemand.setTaxId(dto.getTax4Id());
            rcvblDemand.setBillDetailsAmount(dto.getTax4Amnt());
            totalAmount=totalAmount.add(dto.getTax4Amnt());
            setDetaildemandValue(rcvblDemand, requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getLgIpMacUpd(),
                    requestDto.getRtsDto().getOrgId(), date);
            rcvblDemandList.add(rcvblDemand);
        }
        if (dto.getTax5Amnt() != null && dto.getTax5Id() != null && !dto.getTax5Id().equals(0L)) {
            ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
            rcvblDemand.setTaxId(dto.getTax5Id());
            rcvblDemand.setBillDetailsAmount(dto.getTax5Amnt());
            totalAmount=totalAmount.add(dto.getTax5Amnt());
            setDetaildemandValue(rcvblDemand, requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getLgIpMacUpd(),
                    requestDto.getRtsDto().getOrgId(), date);
            rcvblDemandList.add(rcvblDemand);
        }
        if (dto.getTax6Amnt() != null && dto.getTax6Id() != null && !dto.getTax6Id().equals(0L)) {
            ReceivableDemandEntryDetailsDTO rcvblDemand = new ReceivableDemandEntryDetailsDTO();
            rcvblDemand.setTaxId(dto.getTax6Id());
            rcvblDemand.setBillDetailsAmount(dto.getTax6Amnt());
            totalAmount=totalAmount.add(dto.getTax6Amnt());
            setDetaildemandValue(rcvblDemand, requestDto.getRtsDto().getUpdatedBy(), requestDto.getRtsDto().getLgIpMacUpd(),
                    requestDto.getRtsDto().getOrgId(), date);
            rcvblDemandList.add(rcvblDemand);
        }

        receivableDemandEntryDto.setBillDate(date);
        receivableDemandEntryDto.setIsDeleted(MainetConstants.FlagN);
        receivableDemandEntryDto.setBilligDate(date);
        receivableDemandEntryDto.setCreatedBy(requestDto.getRtsDto().getUpdatedBy());
        receivableDemandEntryDto.setCreatedDate(date);
        receivableDemandEntryDto.setLgIpMac(requestDto.getRtsDto().getLgIpMacUpd());
        receivableDemandEntryDto.setOrgid(requestDto.getRtsDto().getOrgId());
        receivableDemandEntryDto.setFaYearId(iFinancialYearService.getFinanceYearId(new Date()));
        receivableDemandEntryDto.setServiceId(requestDto.getRtsDto().getServiceId());
        receivableDemandEntryDto
                .setDeptId(departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER));
        receivableDemandEntryDto.setApplicationId(requestDto.getRtsDto().getApplicationId());
        receivableDemandEntryDto.setBillAmount(totalAmount);
        receivableDemandEntryDto.setNewCust(false);
        receivableDemandEntryDto.setRcvblDemandList(rcvblDemandList);

        receivableDemandEntryDto = iReceivableDemandEntryService.saveReceivableDemandEntry(receivableDemandEntryDto);
        }
        preapareAndSendSmsEmail(requestDto, requestDto.getRtsDto().getUpdatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL);
        return receivableDemandEntryDto;
    
    }

    
    @Override
    @POST
    @Transactional
    @Path("/saveChangeInUseApplication")
    public RTSRequestDTO saveChangeInUseApplication(RTSRequestDTO requestDTO) {
        RTSRequestDTO response = saveChangeInUseApplicationForm(requestDTO);

        initiateWorkFlowForFreeService(requestDTO);
        preapareAndSendSmsEmail(requestDTO, requestDTO.getRtsDto().getCreatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED);
        return response;
    }
    
    @Transactional
    @WebMethod(exclude = true)
    private RTSRequestDTO saveChangeInUseApplicationForm(final RTSRequestDTO requestDTO) {

        try {
            final Long applicationId = applicationService.createApplication(requestDTO);
            requestDTO.setApplicationId(applicationId);
            RTSApplicationsEntity entity = new RTSApplicationsEntity();
            BeanUtils.copyProperties(requestDTO.getRtsDto(), entity);
            entity.setApplicationId(applicationId);
            requestDTO.getRtsDto().setApplicationId(applicationId);
            
            final StringBuilder builder = new StringBuilder();
            builder.append(requestDTO.getOrgId()).append(MainetConstants.DOUBLE_BACK_SLACE).append("ChangeInUse_Photo")
                    .append(MainetConstants.DOUBLE_BACK_SLACE).append(Utility.getTimestamp());
            final String dirPath = builder.toString();
            entity.setDocumentPath(dirPath);  
            
            final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
            documentDetailsVO.setDocumentByteCode(requestDTO.getRtsDto().getImageByteCode());
            final String fileNetPath = messageSource.getMessage("upload.physicalPath", new Object[] {}, StringUtils.EMPTY,
                    Locale.ENGLISH);
            fileUploadService.convertAndSaveFile(documentDetailsVO, fileNetPath, dirPath, requestDTO.getRtsDto().getChangeInUseImage());
            
            
            entity = rtsRepository.save(entity);
            if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                requestDTO.setApplicationId(requestDTO.getRtsDto().getApplicationId());
                requestDTO.setOrgId(requestDTO.getRtsDto().getOrgId());
                requestDTO.setUserId(requestDTO.getRtsDto().getCreatedBy());
                requestDTO.setReferenceId( MainetConstants.operator.UNDER_SCORE + requestDTO.getRtsDto().getApplicationId());
                fileUploadService.doFileUpload(requestDTO.getDocumentList(), requestDTO);
            } 
           /* if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {

                fileUploadService.doFileUpload(requestDTO.getDocumentList(), applicantDetailDTO);
            }*/

            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.SUCCESS);
        } catch (final Exception ex) {
            log.error("In saving RTS Application", ex);
            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);

        }

        return requestDTO;
    }

    @Override
    @Transactional
    public RTSRequestDTO saveCompaintOfNonWorkingMeterApps(RTSRequestDTO requestDTO,String type) {        
        RTSApplicationsEntity entity = new RTSApplicationsEntity();
        BeanUtils.copyProperties(requestDTO.getRtsDto(), entity);
        rtsRepository.save(entity);
        
        if("HCB".equals(type) || (requestDTO.getConnRestorationDTO() != null && requestDTO.getConnRestorationDTO().getConnRestId()!=null)) {
        ConnectionRestorationEntity cmEntity = new ConnectionRestorationEntity();
        BeanUtils.copyProperties(requestDTO.getConnRestorationDTO(), cmEntity);
        cmEntity.setApplicationId(entity.getApplicationId());
        cmEntity = connectionRestorationRepository.save(cmEntity);
        }
        if(MainetConstants.FlagY.equals(type)) {
            ReceivableDemandEntryDTO bill=saveGenerateSuppBill(requestDTO, type);
            if(bill!=null)
            requestDTO.setChallanNo(bill.getBillNo());
        }
        return requestDTO;
     

    }

    @Override
    @POST
    @Path("/getCcnDetailByCcn")
    @Transactional(readOnly = true)
    public EKYCUpdateDTO getCcnDetailsByCsCcn1(EKYCUpdateDTO eKYCDto) {
        TbWtCsmrInfoEntity entity = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(eKYCDto.getCsCcn());
        TbWtCsmrAddEntity csmrAdd = waterRepository.fetchAddressData(entity.getCsIdn());
        eKYCDto.setCsTitle(entity.getCsTitle());
        eKYCDto.setCsName(entity.getCsName());
        eKYCDto.setCsMname(entity.getCsMname());
        eKYCDto.setCsLname(entity.getCsLname());
        eKYCDto.setCsAddressLine1(csmrAdd.getCsAddressLine1());
        eKYCDto.setCsAddressLine2(csmrAdd.getCsAddressLine2());
        eKYCDto.setCsAddressLine3(csmrAdd.getCsAddressLine3());
        eKYCDto.setCsAddressLine4(csmrAdd.getCsAddressLine4());
        if (csmrAdd.getCsPhoneNo() != null)
            eKYCDto.setCsPhoneNo(csmrAdd.getCsPhoneNo());
        eKYCDto.setCsEmailId(csmrAdd.getCsEmailId());
        if (entity.getLocId() != null) {
            eKYCDto.setLocId(entity.getLocId());
        }
        return eKYCDto;

    }
    
    @Transactional
    private void saveDocument(EKYCUpdateDTO requestDto, String docName) {
        if ((requestDto.getDocumentList() != null) && !requestDto.getDocumentList().isEmpty()) {
            requestDto.setApplicationId(requestDto.getApplicationId());
            requestDto.setOrgId(requestDto.getOrgId());
            requestDto.setUserId(requestDto.getCreatedBy());
            requestDto.setReferenceId(docName + MainetConstants.operator.UNDER_SCORE + requestDto.getApplicationId());
            fileUploadService.doFileUpload(requestDto.getDocumentList(), requestDto);
        } else {
            if ((FileUploadUtility.getCurrent().getFileMap() != null) && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
                List<DocumentDetailsVO> docs = new ArrayList<>(0);
                DocumentDetailsVO doc = null;
                for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                    if (entry.getKey().equals(1l)) {
                        // in upload site map checker action tag has file upload as Key '0' hence other // file upload should
                        // start
                        // with key '1'
                        final List<File> list = new ArrayList<>(entry.getValue());
                        for (final File file : list) {
                            try {
                                doc = new DocumentDetailsVO();
                                final Base64 base64 = new Base64();
                                final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                                doc.setDocumentByteCode(bytestring);
                                doc.setDocumentName(file.getName());
                                doc.setDoc_DESC_ENGL(docName);
                                doc.setDoc_DESC_Mar(docName);
                                docs.add(doc);
                            } catch (final IOException e) {
                                log.error("Exception has been occurred in file byte to string conversions", e);
                                throw new FrameworkException("Exception has been occurred in file byte to string conversions", e);
                            }
                        }
                    }
                }
                requestDto.setApplicationId(requestDto.getApplicationId());
                requestDto.setOrgId(requestDto.getOrgId());
                requestDto.setUserId(requestDto.getCreatedBy());
                requestDto.setReferenceId(
                        docName + MainetConstants.operator.UNDER_SCORE + requestDto.getApplicationId());
                fileUploadService.doFileUpload(docs, requestDto);
            }
        }

    }

    @Override
    @POST
    @Path("/saveEKycRequest")
    @Transactional
    public EKYCUpdateDTO saveKYCDetails(EKYCUpdateDTO eKYCDto) {

        EKYCUpdateDTO response = saveEKYCRequest(eKYCDto);
        saveDocument(eKYCDto, null);
        Long locId = null;

        String checklistFlag = null;
        ServiceMaster serviceMaster1 = serviceMaster.getServiceMaster(eKYCDto.getServiceId(), eKYCDto.getOrgId());
        Organisation org = new Organisation();
        org.setOrgid(eKYCDto.getOrgId());

        final List<LookUp> lookUps = CommonMasterUtility.getLookUps("APL",
                org);
        for (final LookUp lookUp : lookUps) {
            if (serviceMaster1.getSmChklstVerify() != null
                    && lookUp.getLookUpId() == serviceMaster1.getSmChklstVerify()) {
                checklistFlag = lookUp.getLookUpCode();
                break;
            }
        }
        ApplicationMetadata applicationData = new ApplicationMetadata();
        applicationData.setApplicationId(eKYCDto.getApplicationId());

        applicationData.setIsCheckListApplicable(false);

        applicationData.setOrgId(eKYCDto.getOrgId());

        if (locId == null) {
            locId = eKYCDto.getLocId();
        }
        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
        LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(locId, eKYCDto.getDeptId());
        if (operWZDto != null) {
            if (operWZDto.getCodIdOperLevel1() != null) {
                applicantDetailDto.setDwzid1(operWZDto.getCodIdOperLevel1());
            }
            if (operWZDto.getCodIdOperLevel2() != null) {
                applicantDetailDto.setDwzid2(operWZDto.getCodIdOperLevel2());
            }
            if (operWZDto.getCodIdOperLevel3() != null) {
                applicantDetailDto.setDwzid3(operWZDto.getCodIdOperLevel3());
            }
            if (operWZDto.getCodIdOperLevel4() != null) {
                applicantDetailDto.setDwzid4(operWZDto.getCodIdOperLevel4());
            }
            if (operWZDto.getCodIdOperLevel5() != null) {
                applicantDetailDto.setDwzid5(operWZDto.getCodIdOperLevel5());
            }
        }
        applicantDetailDto.setServiceId(eKYCDto.getServiceId());
        applicantDetailDto.setDepartmentId(eKYCDto.getDeptId());
        applicantDetailDto.setUserId(eKYCDto.getEmpId());
        commonService.initiateWorkflowfreeService(applicationData, applicantDetailDto);

        preapareAndSendSmsEmail(eKYCDto, eKYCDto.getCreatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED);
        return response;
    }

    @Transactional
    private void preapareAndSendSmsEmail(EKYCUpdateDTO requestDTO, Long empId , String alertType) {

        Organisation org = new Organisation();
        org.setOrgid(requestDTO.getOrgId());
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(requestDTO.getApplicationId().toString());
        dto.setEmail(requestDTO.getCsEmailId());
        dto.setMobnumber(requestDTO.getMobileNo());
        dto.setConnectionNo(requestDTO.getCsCcn());

        final StringBuilder builder = new StringBuilder();
        builder.append(requestDTO.getCsName() == null ? ""
                : requestDTO.getCsName());
        builder.append(MainetConstants.WHITE_SPACE);
        builder.append(requestDTO.getCsMname() == null ? ""
                : requestDTO.getCsMname());
        builder.append(MainetConstants.WHITE_SPACE);
        builder.append(requestDTO.getCsLname() == null ? ""
                : requestDTO.getCsLname());

        dto.setAppName(builder.toString());

        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        if (requestDTO.getUpdatedBy() != null) {
            dto.setUserId(requestDTO.getUpdatedBy());
        }else {
            dto.setUserId(requestDTO.getCreatedBy());
        }
        dto.setAppDate(Utility.dateToString(new Date()));
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER,
                MainetConstants.URLBasedOnShortCode.valueOf("KYC").getUrl(),
                alertType, dto, org,
                MainetConstants.DEFAULT_LANGUAGE_ID);
    }

    @Transactional
    @WebMethod(exclude = true)
    private EKYCUpdateDTO saveEKYCRequest(final EKYCUpdateDTO requestDTO) {

        try {
            final Long applicationId = applicationService.createApplication(requestDTO);
            requestDTO.setApplicationId(applicationId);
            EKYCUpdateEntity entity = new EKYCUpdateEntity();
            BeanUtils.copyProperties(requestDTO, entity);
            entity.setApplicationId(applicationId);
            requestDTO.setApplicationId(applicationId);
            if(MainetConstants.FlagN.equals(entity.getBillPrint())) {
                entity.setBillPrint(null);//bill print value set either Y or null (logic)
            }
            entity = eKycRepository.save(entity);
            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.SUCCESS);
        } catch (final Exception ex) {
            log.error("In saving No Dues Certificate Application", ex);
            requestDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);

        }
        return requestDTO;
    }

    @Override
    @Transactional
    public EKYCUpdateDTO updateKYC(EKYCUpdateDTO eKYCDto) {

        EKYCUpdateEntity entity = new EKYCUpdateEntity();
        BeanUtils.copyProperties(eKYCDto, entity);
        eKycRepository.save(entity);

        TbWtCsmrInfoEntity csmrEntity = csmrRepository.getCsmrInfoByCsCcn(eKYCDto.getCsCcn());

        TbWtCsmrAddEntity addressEntity = csmrEntity.getAddress();
        BeanUtils.copyProperties(entity, addressEntity);
        BeanUtils.copyProperties(entity, csmrEntity);
        csmrEntity.setAddress(addressEntity);
        BeanUtils.copyProperties(entity, csmrEntity);
        csmrRepository.save(csmrEntity);

        final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
        hist.setApmApplicationId(csmrEntity.getApmApplicationId());
        hist.setOrgId(csmrEntity.getOrgId());
        auditService.createHistory(entity, hist);

        preapareAndSendSmsEmail(eKYCDto, eKYCDto.getUpdatedBy(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL);
        return eKYCDto;

    }

    @Override
    @Transactional(readOnly=true)
    public EKYCUpdateDTO getCcnDetailsByAppId(Long applicationId, Long orgId) {
        EKYCUpdateEntity entity=eKycRepository.getByApplicationId(applicationId, orgId);
        if(entity!=null) {
        EKYCUpdateDTO dto = new EKYCUpdateDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
        }
        return null;
    }
    
    @Override
    @Transactional(readOnly=true)
    public void triggerRejectionNotification(EKYCUpdateDTO eKYCDto) {
    preapareAndSendSmsEmail(eKYCDto, eKYCDto.getUpdatedBy(),
            PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED);
    }
}
