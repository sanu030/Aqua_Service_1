package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;


import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.loi.dto.TbLoiDet;
import com.abm.mainet.cfc.loi.dto.TbLoiMas;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationAddressService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.StringUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.common.workflow.domain.WorkflowTask;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionResponse;
import com.abm.mainet.common.workflow.repository.WorkflowTaskRepository;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.DuplicatePlumberLicenseRepository;
import com.abm.mainet.water.dao.PlumberLicenseRepository;
import com.abm.mainet.water.datamodel.CommonLicense;
import com.abm.mainet.water.domain.AuditReceiptMaster;
import com.abm.mainet.water.domain.ConsultantMaster;
import com.abm.mainet.water.domain.ConsultantRenewalRegisterMaster;
import com.abm.mainet.water.domain.NoticesMaster;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.PlumberRenewalRegisterMaster;
import com.abm.mainet.water.domain.TbPlumRenewalScheduler;
import com.abm.mainet.water.domain.TbPlumberExperience;
import com.abm.mainet.water.domain.TbPlumberQualification;
import com.abm.mainet.water.dto.AuditReceiptDTO;
import com.abm.mainet.water.dto.HearingNoticeDTO;
import com.abm.mainet.water.dto.NoticesDTO;
import com.abm.mainet.water.dto.PlumLicenseRenewalSchDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.PlumberExperienceDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.dto.PlumberQualificationDTO;
import com.abm.mainet.water.repository.TbWtAuditReceiptRepository;
import com.abm.mainet.water.repository.TbWtConsultantMasterRepository;
import com.abm.mainet.water.repository.TbWtConsultantRenewalRepository;
import com.abm.mainet.water.repository.TbWtNoticesRepository;
import com.abm.mainet.water.repository.TbWtPlumberLicenseRepository;
import com.abm.mainet.water.repository.TbWtPlumberQualificationRepository;
import com.abm.mainet.water.repository.TbWtPlumberRenewalRepostitory;
import com.abm.mainet.water.utility.WaterCommonUtility;
import com.sun.istack.logging.Logger;

import io.swagger.annotations.Api;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.PlumberLicenseService")
@Api(value = "/plumberlicenseservice")
@Path("/plumberlicenseservice")
public class PlumberLicenseServiceImpl implements PlumberLicenseService {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private WorkflowTaskRepository WorkflowTaskRepository;

    @Autowired
    private TbWtPlumberLicenseRepository tbWtPlumberLicenseRepository;
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    @Autowired
    private ICFCApplicationMasterService icfcApplicationMasterService;

    @Autowired
    private TbWtPlumberQualificationRepository TbWtPlumberQualificationRepository;

    @Autowired
    private ICFCApplicationMasterService cfcService;
    @Autowired
    private TbLoiMasService iTbLoiMasService;

    @Autowired
    private IFileUploadService fileUploadService;
    @Resource
    private PlumberLicenseRepository plumberLicenseRepository;
    @Autowired
    private ICFCApplicationAddressService iCFCApplicationAddressService;
    @Resource
    private MessageSource messageSource;
    @Resource
    private CommonService commonService;
    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;

    @Autowired
    private TbWtPlumberRenewalRepostitory tbWtPlumberRenewalRepostitory;
    
    @Autowired
    private TbWtConsultantRenewalRepository tbWtConsultantRenewalRepository;
    @Autowired
    private ServiceMasterService iServiceMasterService;

    @Resource
    private IWorkflowExecutionService workflowExecutionService;
    @Autowired
    private ISMSAndEmailService ismsAndEmailService;

    @Autowired
    private DuplicatePlumberLicenseRepository duplicatePlumberLicenseRepository;

    @Autowired
    private DuplicatePlumberLicenseService duplicatePlumberLicenseServiceImpl;
    
    @Autowired
    IFinancialYearService iFinancialYearService;
    
    @Autowired
    private TbWtConsultantMasterRepository tbWtConsultantMasterRepository;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemadEntryService;
    
    @Autowired
    private TbWtNoticesRepository tbWtNoticesRepository;
    
    @Autowired
    private TbWtAuditReceiptRepository tbWtAuditReceiptRepository;
    
    
    private static final Logger LOGGER = Logger.getLogger(PlumberLicenseServiceImpl.class);

    @Override
    @POST
    @Path("/saveplumberlicense")
    public PlumberLicenseResponseDTO savePlumberLicenseDetails(@RequestBody final PlumberLicenseRequestDTO requestDTO) {
        Organisation org = new Organisation();
        PlumberLicenseRequestDTO plumDto = savePlumberLicenseAndAttachFile(requestDTO);
        org.setOrgid(plumDto.getOrgId());
        final PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
        responseDTO.setStatus(MainetConstants.Req_Status.SUCCESS);
        responseDTO.setApplicationId(plumDto.getApplicationId());
		if (null != requestDTO.getTenant()) {
			responseDTO.setTenant(requestDTO.getTenant());
		}
        if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(responseDTO.getStatus())) { // free
            initiateWorkFlowForFreeService(plumDto);
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        String fileName = MainetConstants.PlumberJasperFiles.PLUM_APP.getColDescription();
        // String jrxmlName =
        // MainetConstants.PlumberJasperFiles.PLUM_SUB_APP_REPORT.getColDescription();
        String menuURL = MainetConstants.URLBasedOnShortCode.PLC.getUrl();
        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED;
        final String jrxmlFileLocation = Filepaths.getfilepath() + "jasperReport" + MainetConstants.FILE_PATH_SEPARATOR;

        Map oParms = new HashMap();
        oParms.put("plumber_id", plumDto.getPlumberId().toString());
        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
        oParms.put("apm_application_id", plumDto.getApplicationId().toString());
        generateJasperReportPDF(plumDto, outputStream, oParms, fileName, menuURL, type);

        /*
         * sendSMSandEMail(plumDto, plumDto.getApplicationId(), null, MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, org);
         */
        return responseDTO;
    }

    @Override
    @Transactional
    public PlumberLicenseRequestDTO savePlumberLicenseAndAttachFile(PlumberLicenseRequestDTO requestDTO) {
        final RequestDTO applicantDetailDTO = new RequestDTO();
        applicantDetailDTO.setTitleId(requestDTO.getApplicantTitle());
        applicantDetailDTO.setfName(requestDTO.getPlumberFName());
        applicantDetailDTO.setmName(requestDTO.getPlumberMName());
        applicantDetailDTO.setlName(requestDTO.getPlumberLName());
        applicantDetailDTO.setMobileNo(requestDTO.getPlumContactNo());
        applicantDetailDTO.setEmail(requestDTO.getEmailId());
      
        applicantDetailDTO.setFlatBuildingNo(requestDTO.getFlatBuildingNo());
        applicantDetailDTO.setBlockName(requestDTO.getBlockName());
        applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
        applicantDetailDTO.setPincodeNo(requestDTO.getPinCode());
        applicantDetailDTO.setServiceId(requestDTO.getServiceId());
        applicantDetailDTO.setDeptId(requestDTO.getDeptId());
        applicantDetailDTO.setUserId(requestDTO.getUserId());
        applicantDetailDTO.setOrgId(requestDTO.getOrgId());
        applicantDetailDTO.setLangId((long) requestDTO.getLangId());
        applicantDetailDTO.setPayStatus(MainetConstants.FlagF);
        applicantDetailDTO.setBldgName(requestDTO.getBuildingName());
        
		if (null != requestDTO.getTenant()) {
			applicantDetailDTO.setTenant(requestDTO.getTenant());
		}
        // applicantDetailDTO.setBplNo(requestDTO.getApplicant().getBplNo());
        final Organisation organisation = new Organisation();
        organisation.setOrgid(requestDTO.getOrgId());
        final LookUp lookUp = CommonMasterUtility.getNonHierarchicalLookUpObject(Long.valueOf(requestDTO.getPlumSex()),
                organisation);
        applicantDetailDTO.setGender(lookUp.getLookUpCode());
        // applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
        // applicantDetailDTO.setBlockName(requestDTO.getApplicant().getBlockName());
        if ((null != requestDTO.getAadharNo()) && !MainetConstants.BLANK.equals(requestDTO.getAadharNo())) {
            final String aadhar = requestDTO.getAadharNo().replaceAll("\\s+", MainetConstants.BLANK);
            final Long aadhaarNo = Long.parseLong(aadhar);
            applicantDetailDTO.setUid(aadhaarNo);
        }
        
        final Long SeqNo = seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.MODULE,
                MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.TABLE, MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.COLUMN,
                requestDTO.getOrgId(), MainetConstants.RECEIPT_MASTER.Reset_Type, null);
        
        SimpleDateFormat formatter = new SimpleDateFormat("ddMMyyyy");
        String strDate= formatter.format(new Date());
        final String refNo = MainetConstants.HE+MainetConstants.WINDOWS_SLASH+MainetConstants.PL+MainetConstants.WINDOWS_SLASH+SeqNo+MainetConstants.WINDOWS_SLASH+strDate;
        /*
         * if (null != requestDTO.getApplicant().getDwzid1()) {
         * applicantDetailDTO.setWardNo(requestDTO.getApplicant().getDwzid1()); } if (null !=
         * requestDTO.getApplicant().getDwzid2()) { applicantDetailDTO.setZoneNo(requestDTO.getApplicant().getDwzid2()); } if
         * (null != requestDTO.getApplicant().getDwzid3()) {
         * applicantDetailDTO.setBlockNo(String.valueOf(requestDTO.getApplicant(). getDwzid3())); }
         */
        applicantDetailDTO.setReferenceId(refNo);
        requestDTO.setRefNum(refNo);
        String plumAddress = requestDTO.getAreaName() + MainetConstants.operator.COMMA+ requestDTO.getBuildingName() +MainetConstants.operator.COMMA +requestDTO.getFlatBuildingNo()
                + MainetConstants.operator.COMMA + requestDTO.getBlockName() + MainetConstants.operator.COMMA
                + requestDTO.getVillageTownSub() + MainetConstants.operator.COMMA + requestDTO.getPinCode();
        applicantDetailDTO.setAreaName(plumAddress);
        final Long applicationId = applicationService.createApplication(applicantDetailDTO);

        requestDTO.setApplicationId(applicationId);
        final PlumberMaster entity = new PlumberMaster();
        entity.setPlumSex(requestDTO.getPlumSex());
        entity.setPlumFname(requestDTO.getPlumberFName());
        entity.setPlumMname(requestDTO.getPlumberMName());
        entity.setPlumLname(requestDTO.getPlumberLName());
        entity.setPlumContactNo(requestDTO.getPlumContactNo());
        entity.setPlumAddress(plumAddress);
        entity.setPanNumber(requestDTO.getPanNum());
        entity.setCreatedDate(new Date());
        entity.setEmailId(requestDTO.getEmailId());
        entity.setAadharNo(requestDTO.getAadharNo());
        entity.setApplicantTitle(requestDTO.getApplicantTitle());
        // entity.setLangId(requestDTO.getLangId());
        entity.setLgIpMac(requestDTO.getLgIpMac());
        // entity.setLmoddate(requestDTO.getPlumAppDate());
        entity.setOrgid(requestDTO.getOrgId());
        // entity.setUserId(requestDTO.getUserId());
        entity.setApmApplicationId(applicationId);
        final StringBuilder builder = new StringBuilder();
        builder.append(requestDTO.getOrgId()).append(MainetConstants.DOUBLE_BACK_SLACE).append("Plumber_Photo")
                .append(MainetConstants.DOUBLE_BACK_SLACE).append(Utility.getTimestamp());
        final String dirPath = builder.toString();
        entity.setPlumImagePath(dirPath);
        entity.setPlumAppDate(new Date());
        entity.setPlumImage(requestDTO.getPlumberImage());
        entity.setIsdeleted(PrefixConstants.NewWaterServiceConstants.NO);
       
        final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
        documentDetailsVO.setDocumentByteCode(requestDTO.getImageByteCode());
        final String fileNetPath = messageSource.getMessage("upload.physicalPath", new Object[] {}, StringUtils.EMPTY,
                Locale.ENGLISH);
        if(requestDTO.getImageByteCode() !=null) {
        fileUploadService.convertAndSaveFile(documentDetailsVO, fileNetPath, dirPath, requestDTO.getPlumberImage());
        }
        final PlumberMaster plumberMaster = tbWtPlumberLicenseRepository.save(entity);
        Long plumberId = null;
        if (null != plumberMaster) {
            plumberId = plumberMaster.getPlumId();
            requestDTO.setPlumberId(plumberId);
        }
        TbPlumberQualification plumberQualification = null;
        final List<TbPlumberQualification> plumberQualificationsList = new ArrayList<>();
        for (final PlumberQualificationDTO qualification : requestDTO.getPlumberQualificationDTOList()) {
            plumberQualification = new TbPlumberQualification();
            plumberQualification.setPlumQualification(qualification.getPlumQualification());
            plumberQualification.setPlumCollegeName(qualification.getPlumCollegeName());
            plumberQualification.setPlumCollegeAddress(qualification.getPlumCollegeAddress());
            plumberQualification.setPlumPassYear(qualification.getPlumPassYear());
            plumberQualification.setPlumUniversityName(qualification.getPlumUniversityName());
            plumberQualification.setPlumPercentGrade(qualification.getPlumPercentGrade());
            plumberQualification.setCreatedDate(new Date());
            plumberQualification.setPlumId(entity);
            // plumberQualification.setUserId(requestDTO.getUserId());
            // plumberQualification.setLangId( (long) requestDTO.getLangId());
            plumberQualification.setOrgId(requestDTO.getOrgId());
            plumberQualification.setLgIpMac(requestDTO.getLgIpMac());
            // plumberQualification.setLmodDate(requestDTO.getPlumAppDate());
            // plumberQualification.setPlumId(plumberId);
            plumberQualification.setIsDeleted(PrefixConstants.NewWaterServiceConstants.NO);
            plumberQualificationsList.add(plumberQualification);
        }
        // plumberLicenseRepository.savePlumberLicenseAcademicDetails(plumberQualificationsList);
        TbWtPlumberQualificationRepository.save(plumberQualificationsList);
        applicantDetailDTO.setApplicationId(applicationId);

        if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {

            fileUploadService.doFileUpload(requestDTO.getDocumentList(), applicantDetailDTO);
        }
        return requestDTO;
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public PlumberMaster getPlumberDetailsByAppId(final long applicationId, final Long orgId) {
        return plumberLicenseRepository.getPlumberDetailsByAppId(applicationId, orgId);
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public List<PlumberQualificationDTO> getPlumberQualificationDetails(PlumberMaster plumberMaster, final Long orgId) {

        final List<TbPlumberQualification> list = plumberLicenseRepository.getPlumberQualificationDetails(plumberMaster,
                orgId);
        final List<PlumberQualificationDTO> qualificationDTOs = new ArrayList<>();
        PlumberQualificationDTO qualificationDTO = null;
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        if ((null != list) && !list.isEmpty()) {
            for (final TbPlumberQualification qualificationEntity : list) {
                qualificationDTO = new PlumberQualificationDTO();
              if (qualificationEntity.getPlumQualification() != null) {
                   String lookUpDesc = CommonMasterUtility.getNonHierarchicalLookUpObject(
                           Long.valueOf(qualificationEntity.getPlumQualification()), org).getDescLangFirst();
                    qualificationDTO.setPlumQualification(lookUpDesc);
                } else if (qualificationEntity.getPlumCourseName() != null) {
                   qualificationDTO.setPlumQualification(qualificationEntity.getPlumCourseName());
               }
              /*  if (qualificationEntity.getPlumQualification() != null) {
                	qualificationDTO.setPlumQualification(qualificationEntity.getPlumQualification());
                }*/

                qualificationDTO.setPlumUniversityName(qualificationEntity.getPlumUniversityName());
                qualificationDTO.setPlumCollegeName(qualificationEntity.getPlumCollegeName());
                qualificationDTO.setPlumCollegeAddress(qualificationEntity.getPlumCollegeAddress());
                qualificationDTO.setPlumPassYear(qualificationEntity.getPlumPassYear());
                qualificationDTO.setPlumQualId(qualificationEntity.getPlumQualId());

                /*
                 * qualificationDTO.getPlumberQualificationDTOList().get(0)
                 * .setPlumQualification(qualificationEntity.getPlumQualification());
                 * qualificationDTO.setPlumCollegeName(qualificationEntity.getPlumCollegeName()) ;
                 * qualificationDTO.setPlumCollegeAddress(qualificationEntity. getPlumCollegeAddress());
                 * qualificationDTO.setPlumPassYear(qualificationEntity.getPlumPassYear());
                 * qualificationDTO.setPlumUniversityName(qualificationEntity. getPlumUniversityName());
                 * qualificationDTO.setPlumPercentGrade(qualificationEntity.getPlumPercentGrade( ));
                 * qualificationDTO.setPlumQualId(qualificationEntity.getPlumQualId());
                 */
                qualificationDTOs.add(qualificationDTO);
            }
        }
        return qualificationDTOs;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public List<PlumberExperienceDTO> getPlumberExperienceDetails(final Long plumberId, final Long orgId) {
        final List<TbPlumberExperience> list = plumberLicenseRepository.getPlumberExperienceDetails(plumberId, orgId);
        final List<PlumberExperienceDTO> experienceDTOs = new ArrayList<>();
        PlumberExperienceDTO experienceDTO = null;
        if ((null != list) && !list.isEmpty()) {
            String string = null;
            String frmDate = null;
            String toDate = null;
            for (final TbPlumberExperience experienceEntity : list) {
                experienceDTO = new PlumberExperienceDTO();
                experienceDTO.setPlumCompanyName(experienceEntity.getPlumCompanyName());
                experienceDTO.setPlumCompanyAddress(experienceEntity.getPlumCompanyAddress());
                experienceDTO.setPlumExpYear(experienceEntity.getPlumExpYear());
                experienceDTO.setPlumExpMonth(experienceEntity.getPlumExpMonth());
                if (experienceEntity.getPlumExpYear() != null && experienceEntity.getPlumExpMonth() != null) {
                    string = experienceEntity.getPlumExpYear() + MainetConstants.operator.DOT
                            + experienceEntity.getPlumExpMonth();
                    experienceDTO.setExperience(Double.parseDouble(string));
                }
                if (experienceEntity.getPlumFromDate() != null) {
                    frmDate = Utility.dateToString(experienceEntity.getPlumFromDate());
                    experienceDTO.setExpFromDate(frmDate);
                }
                if (experienceEntity.getPlumToDate() != null) {
                    toDate = Utility.dateToString(experienceEntity.getPlumToDate());
                    experienceDTO.setExpToDate(toDate);
                }
                experienceDTO.setFirmType(experienceEntity.getPlumCPDFirmType());
                experienceDTO.setPlumExpId(experienceEntity.getPlumExpId());
                experienceDTOs.add(experienceDTO);
            }
        }
        return experienceDTOs;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public WardZoneBlockDTO getWordZoneBlockByApplicationId(final Long applicationId, final Long serviceId,
            final Long orgId) {
        final CFCApplicationAddressEntity master = iCFCApplicationAddressService
                .getApplicationAddressByAppId(applicationId, orgId);
        WardZoneBlockDTO wardZoneDTO = null;
        if (master != null) {
            wardZoneDTO = new WardZoneBlockDTO();
            if (master.getApaWardNo() != null) {
                wardZoneDTO.setAreaDivision1(master.getApaWardNo());
            }
            if (master.getApaZoneNo() != null) {
                wardZoneDTO.setAreaDivision2(master.getApaZoneNo());
            }
            if ((null != master.getApaBlockno()) && !master.getApaBlockno().isEmpty()) {
                final Long blockNo = Long.parseLong(master.getApaBlockno());
                wardZoneDTO.setAreaDivision3(blockNo);
            }
        }
        return wardZoneDTO;
    }

    /**
     * This method used for get Scrutiny level LOI charges
     */
    @Override
    @Transactional
    @WebMethod(exclude = true)
    @SuppressWarnings("deprecation")
    public Map<Long, Double> getLoiCharges(final Long applicationId, final Long serviceId, final Long orgId,
            String serviceName, Date LicTodate) {

        List<CommonLicense> requiredCharges = new ArrayList<>();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        final List<CommonLicense> chargeModelList = new ArrayList<>();
        final Organisation org = new Organisation();
        org.setOrgid(orgId);
        requiredCharges = WaterCommonUtility.getChargesForCommonLicense(requestDTO, orgId, serviceName);
        final List<LookUp> subCategryLookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TAC, 2,
                org);
        String subCategoryDesc = MainetConstants.BLANK;
        for (final CommonLicense actualRate : requiredCharges) {

            for (final LookUp lookup : subCategryLookup) {
                if (lookup.getLookUpCode().equals(actualRate.getTaxSubCategory())) {
                    subCategoryDesc = lookup.getDescLangFirst();
                }
            }

            actualRate.setTaxSubCategory(subCategoryDesc);
            // actualRate.setIsBPL(PrefixConstants.NewWaterServiceConstants.NO);
            actualRate.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
            actualRate.setBillingStartDate(new Date().getTime());
            actualRate.setBillingEndDate(new Date().getTime());
            actualRate.setOrgId(orgId);
            actualRate.setServiceCode(serviceName);
            chargeModelList.add(actualRate);

        }
        LOGGER.info("==============chargeModelList============="+chargeModelList.toString());
        requestDTO.setDataModel(chargeModelList);
        final WSResponseDTO output = RestClient.callBRMS(requestDTO,
                ServiceEndpoints.BRMSMappingURL.WATER_LICENSE_CHARGE_URL);
        final List<?> waterRateList = RestClient.castResponse(output, CommonLicense.class);
        CommonLicense loiCharges = null;
        Double baseRate = 0d;
        double amount;
        final Map<Long, Double> chargeMap = new HashMap<>();
        for (final Object rate : waterRateList) {

            loiCharges = (CommonLicense) rate;
            baseRate = WaterCommonUtility.getLicenseRateByFactor(0.0, loiCharges, org);
            amount = chargeMap.containsKey(loiCharges.getTaxId()) ? chargeMap.get(loiCharges.getTaxId()) : 0;
            amount += baseRate;
            chargeMap.put(loiCharges.getTaxId(), amount);

        }
        return chargeMap;

    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void updatedPlumberLicenseDetailsOnScrutiny(final PlumberMaster plumberMaster,
            final List<TbPlumberQualification> tbPlumberQualifications,
            final List<TbPlumberExperience> tbPlumberExperiences) {
        plumberLicenseRepository.savePlumberInterviewDetails(plumberMaster);
        plumberLicenseRepository.savePlumberLicenseAcademicDetails(tbPlumberQualifications);
        plumberLicenseRepository.savePlumberLicenseExperienceDetails(tbPlumberExperiences);
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void updatedQualAndExpIsDeletedFlag(final String[] qualRowId, final String[] expRowId) {
        if ((qualRowId != null) && (qualRowId.length > 1)) {
            for (final String string : qualRowId) {
                final long qualId = Long.valueOf(string);
                plumberLicenseRepository.updatedQualificationIsDeletedFlag(qualId);
            }
        }
        if ((expRowId != null) && (expRowId.length > 1)) {
            for (final String string : expRowId) {
                final long expId = Long.valueOf(string);
                plumberLicenseRepository.updatedExpIsDeletedFlag(expId);
            }
        }
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public PlumLicenseRenewalSchDTO updatedUserTaskAndPlumberLicenseExecutionDetails(final PlumberMaster master,
            final WorkflowProcessParameter taskDefDto) {
        final PlumLicenseRenewalSchDTO renewalSchDTO = new PlumLicenseRenewalSchDTO();
        final Long licNo = seqGenFunctionUtility.generateSequenceNo(
                MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.MODULE,
                MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.TABLE,
                MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.COLUMN, master.getOrgid(),
                MainetConstants.RECEIPT_MASTER.Reset_Type, null);
        final Date sysDate = UtilityService.getSQLDate(new Date());
        final String string = sysDate.toString();
        final String[] strings = string.split(MainetConstants.operator.MINUS);
        final String yearPart = strings[0];
        final String paddingLicNo = String.format("%04d", Integer.parseInt(licNo.toString()));
        final String orgId = master.getOrgid().toString();
        final String licNumber = orgId.concat(yearPart).concat(paddingLicNo);
        renewalSchDTO.setLicenseNo(String.valueOf(licNumber));
        Long dependOnId = null;
        final List<TbPlumRenewalScheduler> renewalSchedulers = plumberLicenseRepository
                .getPlumRenewalSchedulerDetails(master.getServiceId(), master.getOrgid());
        for (final TbPlumRenewalScheduler tbPlumRenewalScheduler : renewalSchedulers) {
            if (tbPlumRenewalScheduler.getTodate() == null) {
                dependOnId = tbPlumRenewalScheduler.getDependon();
                break;
            }
        }

        final Date date = new Date();
        final Calendar cal = Calendar.getInstance();
        final String toDateDependOn = CommonMasterUtility.getNonHierarchicalLookUpObject(dependOnId).getLookUpCode();
        if (MainetConstants.PlumberLicense.TODATE_CALENDER_YEAR_WISE.equals(toDateDependOn)) {
            cal.setTime(date);
            final int year = cal.get(Calendar.YEAR);
            cal.set(Calendar.YEAR, year);
            cal.set(Calendar.MONTH, 11);
            cal.set(Calendar.DAY_OF_MONTH, 31);
            final Date endDate = cal.getTime();
            renewalSchDTO.setLicenseToDate(Utility.dateToString(endDate));
            renewalSchDTO.setLicenseFromDate(Utility.dateToString(date));
        } else if (MainetConstants.PlumberLicense.TODATE_FINANCIAL_YEAR_WISE.equals(toDateDependOn)) {
            cal.setTime(date);
            final int year = cal.get(Calendar.YEAR);
            cal.set(Calendar.YEAR, year);
            cal.set(Calendar.MONTH, 2);
            cal.set(Calendar.DAY_OF_MONTH, 31);
            final Date endDate = cal.getTime();
            renewalSchDTO.setLicenseToDate(Utility.dateToString(endDate));
            renewalSchDTO.setLicenseFromDate(Utility.dateToString(date));
        } else if (MainetConstants.PlumberLicense.TODATE_ON_LICENSE_DATE_WISE.equals(toDateDependOn)) {
            final Date today = cal.getTime();
            cal.add(Calendar.YEAR, 1); // to get previous year add -1
            cal.add(Calendar.DAY_OF_MONTH, -1);
            final Date nextYear = cal.getTime();
            renewalSchDTO.setLicenseToDate(Utility.dateToString(nextYear));
            renewalSchDTO.setLicenseFromDate(Utility.dateToString(today));
        }
        master.setPlumLicNo(String.valueOf(licNo));
        master.setPlumLicFromDate(Utility.stringToDate(renewalSchDTO.getLicenseFromDate()));
        master.setPlumLicToDate(Utility.stringToDate(renewalSchDTO.getLicenseToDate()));
        plumberLicenseRepository.updatedPlumberLicenseExecutionDetailsByDept(master);
        // iTaskManagerService.updateUserTask(taskDefDto);
        return renewalSchDTO;
    }

    @Override
    @Transactional(readOnly = true)
    public PlumberDTO fetchPlumberByPlumberId(Long plumId) {
        PlumberMaster plumberMaster = plumberLicenseRepository.fetchPlumberByPlumberId(plumId);
        PlumberDTO dto = new PlumberDTO();
        dto.setPlumberLicenceNo("PL NO " + plumberMaster.getPlumLicNo());
        dto.setPlumberFName((plumberMaster.getPlumFname() != null ? plumberMaster.getPlumFname() + " " : "")
                + (plumberMaster.getPlumMname() != null ? plumberMaster.getPlumMname() + " " : "")
                + (plumberMaster.getPlumLname() != null ? plumberMaster.getPlumLname() : ""));
        if(!org.apache.commons.lang3.StringUtils.isEmpty(plumberMaster.getPlumContactNo())){
            dto.setPlumContactNo(plumberMaster.getPlumContactNo());
        }
        if(!org.apache.commons.lang3.StringUtils.isEmpty(plumberMaster.getEmailId())){
            dto.setEmailId(plumberMaster.getEmailId());
        }
        return dto;
    }

    /*
     * if(requestDTO.getAmount()==0d) { ApplicantDetailDTO applicant = new ApplicantDetailDTO(); ApplicationMetadata
     * applicationData = new ApplicationMetadata(); applicationData.setApplicationId(applicationId);
     * applicationData.setIsCheckListApplicable(checklist); applicationData.setOrgId(requestDTO.getOrgId());
     * applicant.setServiceId(requestDTO.getServiceId()); applicant.setDepartmentId(requestDTO.getDeptId());
     * commonService.initiateWorkflowfreeService(applicationData, applicant); }
     */
    @Override
    @Transactional
    public void initiateWorkFlowForFreeService(PlumberLicenseRequestDTO requestDTO) {
        if (requestDTO.getAmount() == 0d) {
            boolean checklist = false;
            if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                checklist = true;
            }
            ApplicantDetailDTO applicant = new ApplicantDetailDTO();
            ApplicationMetadata applicationData = new ApplicationMetadata();
            applicationData.setApplicationId(requestDTO.getApplicationId());
            applicationData.setIsCheckListApplicable(checklist);
            applicationData.setOrgId(requestDTO.getOrgId());
            applicationData.setReferenceId(requestDTO.getRefNum());
            applicant.setServiceId(requestDTO.getServiceId());
            applicant.setDepartmentId(requestDTO.getDeptId());
            applicant.setUserId(requestDTO.getUserId());
            commonService.initiateWorkflowfreeService(applicationData, applicant);
        }
    }

    /*
     * @Override public PlumberMaster getPlumberDetailsByAppId(long applicationId, Long orgId) { // TODO Auto-generated method
     * stub return null; }
     */
    @Override
    @Transactional
    public boolean executeWfAction(WorkflowTaskAction wfAction, String eventName, Long serviceId) {
        // TODO Auto-generated method stub
        boolean retVal = false;
        WorkflowTaskActionResponse response = null;
        if (eventName.equals(MainetConstants.PLUM_AUTH_LEVEL)
                || eventName.equals(MainetConstants.PLUM_AUTH_RENEW_LEVEL)) {
            if (wfAction.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                plumberLicenseRepository.updateAuthStatus("A", wfAction.getEmpId(), new Date(),
                        wfAction.getApplicationId(), wfAction.getOrgId());
            }
        } else if (wfAction.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
            plumberLicenseRepository.updateAuthStatus("R", wfAction.getEmpId(), new Date(), wfAction.getApplicationId(),
                    wfAction.getOrgId());
        }
        try {
            response = executeWorkflowAction(wfAction, serviceId);
            retVal = true;
        } catch (Exception ex) {
            LOGGER.info("Exception occurred during workflow action execution ", ex);
            retVal = false;
        }

        return retVal;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    private WorkflowTaskActionResponse executeWorkflowAction(final WorkflowTaskAction wfAction, Long serviceId) {
        WorkflowTaskActionResponse response = null;

        /*
         * ServiceMaster serviceMast = iServiceMasterService.getServiceMasterByShortCode(
         * MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, wfAction.getOrgId());
         */
        String processName = iServiceMasterService.getProcessName(serviceId, wfAction.getOrgId());
        if (processName != null) {

            WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();

            workflowdto.setProcessName(processName);
            workflowdto.setWorkflowTaskAction(wfAction);
            try {
                response = workflowExecutionService.updateWorkflow(workflowdto);
            } catch (final Exception e) {
                throw new FrameworkException("Exception in work order generation for jbpm workflow : " + e.getMessage(),
                        e);
            }
        }
        return response;

        /*
         * // Prepare file upload RequestDTO requestDTO = new RequestDTO(); // requestDTO.setReferenceId(refId);
         * requestDTO.setOrgId(organisation.getOrgid()); requestDTO.setDepartmentName(MainetConstants.AssetManagement.ASSETCODE);
         * requestDTO.setServiceId(serviceMast.getSmServiceId()); requestDTO.setUserId(userSession.getEmployee().getEmpId());
         * requestDTO.setApplicationId(wfAction.getApplicationId());
         * requestDTO.setDeptId(serviceMast.getTbDepartment().getDpDeptid()); // process and upload List<DocumentDetailsVO>
         * attachments = prepareWfAttachments(); attachments = fileUpload.prepareFileUpload(attachments);
         * fileUpload.doFileUpload(attachments, requestDTO); List<Long> attIds =
         * checkListService.fetchAllAttachIdByReferenceId(refId, rtrDto.getOrgId()); // execute workflow task action
         * WorkflowTaskAction workflowActionDtoTmp = prepareWorkFlowTaskActionUpdate(refId, wfAction.getTaskId(), attIds,
         * auditDto, rtrDto.getOrgId()); // workflowActionDtoTmp.setDecision(wfAction.getDecision()); response =
         * assetWorkFlowService.initiateWorkFlowAssetService(workflowActionDtoTmp, wfAction.getTaskId(),
         * MainetConstants.AssetManagement.ASSET_RETIRE_URL, MainetConstants.FlagU,
         * MainetConstants.AssetManagement.TRF_RETIRE_SERV_SHORTCODE); return response;
         */
    }
    // @Override
    // public List<PlumberQualificationDTO>
    // getPlumberQualificationDetails(PlumberMaster plumberMaster, Long orgId) {
    // // TODO Auto-generated method stub
    // return null;
    // }

    @Override
    @Transactional
    public Optional<WorkflowTask> findByTaskIdAndApplicationId(Long taskId, Long applicationId) {
        // TODO Auto-generated method stub
        return WorkflowTaskRepository.findByTaskIdAndApplicationId(taskId, applicationId);

    }

    @Transactional
    @Override
    public List<Object[]> getReceiptDetails(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        List<Object[]> reciptMas = plumberLicenseRepository.getReceiptDetails(plumDto);
        if (reciptMas != null) {
            Object[] receiptDet = reciptMas.get(0);
            if (receiptDet[0] != null) {
                plumDto.setAmount(Double.valueOf(receiptDet[0].toString()));
            }
            if (receiptDet[1] != null) {
                plumDto.setPlumberFullName(receiptDet[1].toString());
            }
            if (receiptDet[2] != null) {
                plumDto.setApplicationId(Long.valueOf(receiptDet[2].toString()));
            }
            if (receiptDet[3] != null) {
                plumDto.setServiceId(Long.valueOf(receiptDet[3].toString()));
            }
            if (receiptDet[4] != null) {
                plumDto.setReceiptNo(receiptDet[4].toString());
            }
            if (receiptDet[5] != null) {
                plumDto.setPlumRenewFromDate(Utility.stringToDate(receiptDet[5].toString()));
            }
        
        }
        return reciptMas;
    }

    @Transactional
    @Override
    public boolean updateLicNumber(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.updateLicNumber(plumDto);

    }

    @Transactional
    @Override
    public String getplumLicenseNo(Long applicationId) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.getplumLicenseNo(applicationId);
    }

    @Override
    @Transactional
    public void sendSMSandEMail(PlumberLicenseRequestDTO applicantDto, Long applicationNo, Double payAmount,
            String serviceShortCode, Organisation organisation) {
        // TODO Auto-generated method stub
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(applicationNo.toString());
        dto.setEmail(applicantDto.getEmailId());
        dto.setMobnumber(applicantDto.getPlumContactNo());
        dto.setLangId(Integer.parseInt(applicantDto.getLangId().toString()));
        dto.setAppName(applicantDto.getPlumberFName() + "" + applicantDto.getPlumberMName() + ""
                + applicantDto.getPlumberLName());
        dto.setReferenceNo(applicantDto.getRefNum());
        dto.setDate(new Date());
        dto.setUserId(applicantDto.getUserId());
        if (payAmount != null)
            dto.setAppAmount(payAmount.toString());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER,
                MainetConstants.URLBasedOnShortCode.valueOf(serviceShortCode).getUrl(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, organisation,
                Integer.parseInt(applicantDto.getLangId().toString()));
    }

    @Override
    @Transactional
    public Object[] getPlumberApplicationDetail(String licNo, PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        Object[] reciptMas = plumberLicenseRepository.getLicenseDetail(licNo);
        if (reciptMas != null) {
            if (reciptMas[0] != null) {
                plumDto.setPlumberId(Long.valueOf(reciptMas[0].toString()));
            }
            if (reciptMas[1] != null) {
                plumDto.setApplicationId(Long.valueOf(reciptMas[1].toString()));
            }
            if (reciptMas[2] != null) {
                plumDto.setPlumLicFromDate((Date) reciptMas[2]);
            }
            if (reciptMas[3] != null) {
                plumDto.setPlumLicToDate((Date) reciptMas[3]);
            }
            if (plumDto.getPlumberId() != null) {
                Object[] renewMas = plumberLicenseRepository.getRenewDetail(plumDto.getPlumberId());
                if (renewMas != null) {
                    if (renewMas[0] != null) {
                        plumDto.setPlumLicFromDate((Date) renewMas[0]);
                    }
                    if (renewMas[1] != null) {
                        plumDto.setPlumLicToDate((Date) renewMas[1]);
                    }
                }
            }
        }
        return reciptMas;
    }

    @SuppressWarnings("unchecked")
    @Override
    @POST
    @Path("/saveplumberlicenseRenewalData")
    public PlumberLicenseResponseDTO savePlumberRenewalData(PlumberLicenseRequestDTO requestDTO) {
        Organisation organisation = new Organisation();

        PlumberLicenseRequestDTO savePlumRenewData = savePlumberLicenseRenewDataAndAttachFile(requestDTO);
        organisation.setOrgid(requestDTO.getOrgId());
        final PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
        responseDTO.setStatus(MainetConstants.Req_Status.SUCCESS);
        responseDTO.setApplicationId(savePlumRenewData.getApplicationId());
        responseDTO.setRefNum(savePlumRenewData.getRefNum());
        
        if(null != requestDTO.getTenant()) {
        	responseDTO.setTenant(requestDTO.getTenant());
        }

        if(!requestDTO.isDefaulter()) {
             savePlumRenewalLoiData(savePlumRenewData.getApplicationId(), requestDTO.getServiceId(), requestDTO.getOrgId(), 1L, MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL, requestDTO.getPlumLicToDate(), new Date());
        }
        
        if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(responseDTO.getStatus())) {
            initiateWorkFlowForFreeService(savePlumRenewData);
        }

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        String fileName = MainetConstants.PlumberJasperFiles.PLUM_RENEW_APP.getColDescription();
        // String jrxmlName =
        // MainetConstants.PlumberJasperFiles.PLUM_SUB_APP_REPORT.getColDescription();
        String menuURL = MainetConstants.URLBasedOnShortCode.PLR.getUrl();
        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED;
        final String jrxmlFileLocation = Filepaths.getfilepath() + "jasperReport" + MainetConstants.FILE_PATH_SEPARATOR;

        Map oParms = new HashMap();
        oParms.put("plumber_id", savePlumRenewData.getPlumberId().toString());
        oParms.put("apm_application_id", savePlumRenewData.getApplicationId().toString());
        generateJasperReportPDF(savePlumRenewData, outputStream, oParms, fileName, menuURL, type);

        return responseDTO;
    }

    @Override
    @Transactional
    public PlumberLicenseRequestDTO savePlumberLicenseRenewDataAndAttachFile(PlumberLicenseRequestDTO requestDTO) {
        // TODO Auto-generated method stub
        final RequestDTO applicantDetailDTO = new RequestDTO();
        final Organisation org = new Organisation();

        applicantDetailDTO.setTitleId(requestDTO.getApplicantTitle());
        applicantDetailDTO.setfName(requestDTO.getPlumberFName());
        applicantDetailDTO.setmName(requestDTO.getPlumberMName());
        applicantDetailDTO.setlName(requestDTO.getPlumberLName());
        applicantDetailDTO.setMobileNo(requestDTO.getPlumContactNo());
        applicantDetailDTO.setEmail(requestDTO.getEmailId());
        applicantDetailDTO.setAreaName(requestDTO.getPlumAddress());
        applicantDetailDTO.setFlatBuildingNo(requestDTO.getFlatBuildingNo());
        applicantDetailDTO.setBlockName(requestDTO.getBlockName());
        applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
        applicantDetailDTO.setPincodeNo(requestDTO.getPinCode());
        applicantDetailDTO.setServiceId(requestDTO.getServiceId());
        applicantDetailDTO.setDeptId(requestDTO.getDeptId());
        applicantDetailDTO.setUserId(requestDTO.getUserId());
        applicantDetailDTO.setOrgId(requestDTO.getOrgId());
        applicantDetailDTO.setLangId((long) requestDTO.getLangId());
        applicantDetailDTO.setPayStatus(MainetConstants.FlagF);
        // applicantDetailDTO.setBplNo(requestDTO.getApplicant().getBplNo());
		if (null != requestDTO.getTenant()) {
			applicantDetailDTO.setTenant(requestDTO.getTenant());
		}
        org.setOrgid(requestDTO.getOrgId());
        /*
         * final LookUp lookUp = CommonMasterUtility .getNonHierarchicalLookUpObject(Long.valueOf(requestDTO.getPlumSex()),
         * organisation);
         */
        applicantDetailDTO.setGender(requestDTO.getPlumGender());
        // applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
        // applicantDetailDTO.setBlockName(requestDTO.getApplicant().getBlockName());
        if ((null != requestDTO.getAadharNo()) && !MainetConstants.BLANK.equals(requestDTO.getAadharNo())) {
            final String aadhar = requestDTO.getAadharNo().replaceAll("\\s+", MainetConstants.BLANK);
            final Long aadhaarNo = Long.parseLong(aadhar);
            applicantDetailDTO.setUid(aadhaarNo);
        }
        /*
         * if (null != requestDTO.getApplicant().getDwzid1()) {
         * applicantDetailDTO.setWardNo(requestDTO.getApplicant().getDwzid1()); } if (null !=
         * requestDTO.getApplicant().getDwzid2()) { applicantDetailDTO.setZoneNo(requestDTO.getApplicant().getDwzid2()); } if
         * (null != requestDTO.getApplicant().getDwzid3()) {
         * applicantDetailDTO.setBlockNo(String.valueOf(requestDTO.getApplicant(). getDwzid3())); }
         */

        final Long SeqNo = seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.MODULE,
                MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.TABLE, MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.COLUMN,
                requestDTO.getOrgId(), MainetConstants.RECEIPT_MASTER.Reset_Type, null);
        
        SimpleDateFormat formatter = new SimpleDateFormat("ddMMyyyy");
        String strDate= formatter.format(new Date());
        final String refNo = MainetConstants.HE+MainetConstants.WINDOWS_SLASH+MainetConstants.PL+MainetConstants.WINDOWS_SLASH+SeqNo+MainetConstants.WINDOWS_SLASH+strDate;
        applicantDetailDTO.setReferenceId(refNo);
        final Long applicationId = applicationService.createApplication(applicantDetailDTO);
        requestDTO.setApplicationId(applicationId);
        requestDTO.setRefNum(refNo);
        final PlumberRenewalRegisterMaster entity = new PlumberRenewalRegisterMaster();
        entity.setPlum_id(requestDTO.getPlumberId());
        entity.setApm_application_id(applicationId);
        entity.setRn_date(new Date());
        entity.setOrgid(requestDTO.getOrgId());
        entity.setLangId(requestDTO.getLangId());
        entity.setUserId(requestDTO.getUserId());
        entity.setLmoddate(new Date());
        entity.setUpdatedBy(requestDTO.getUserId());
        entity.setUpdatedDate(new Date());
        tbWtPlumberRenewalRepostitory.save(entity);
        applicantDetailDTO.setApplicationId(applicationId);

        if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
            fileUploadService.doFileUpload(requestDTO.getDocumentList(), applicantDetailDTO);
        }
        return requestDTO;
    }

    @SuppressWarnings("unchecked")
    @Override
    @POST
    @Path("/saveConsultantLicenseRenewalData")
    public PlumberLicenseResponseDTO saveConsultantRenewalData(PlumberLicenseRequestDTO requestDTO) {
        Organisation organisation = new Organisation();

        PlumberLicenseRequestDTO savePlumRenewData = saveConsultantLicenseRenewDataAndAttachFile(requestDTO);
        organisation.setOrgid(requestDTO.getOrgId());
        final PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
        responseDTO.setStatus(MainetConstants.Req_Status.SUCCESS);
        responseDTO.setApplicationId(savePlumRenewData.getApplicationId());
        responseDTO.setRefNum(savePlumRenewData.getRefNum());

       
            // savePlumRenewalLoiData(savePlumRenewData.getApplicationId(), requestDTO.getServiceId(), requestDTO.getOrgId(), 1L, MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL, requestDTO.getPlumLicToDate(), new Date());
             saveConsultantRenewalLoiData(savePlumRenewData.getApplicationId(), requestDTO.getServiceId(), requestDTO.getOrgId(), 1L, MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL, requestDTO.getPlumLicToDate(), new Date());
        
        if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(responseDTO.getStatus())) {
            initiateWorkFlowForFreeService(savePlumRenewData);
        }

       /* ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        String fileName = MainetConstants.PlumberJasperFiles.CONS_RENEW_APP.getColDescription();
        // String jrxmlName =
        // MainetConstants.PlumberJasperFiles.PLUM_SUB_APP_REPORT.getColDescription();
        String menuURL = MainetConstants.URLBasedOnShortCode.PLR.getUrl();
        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED;
        final String jrxmlFileLocation = Filepaths.getfilepath() + "jasperReport" + MainetConstants.FILE_PATH_SEPARATOR;

        Map oParms = new HashMap();
        oParms.put("plumber_id", savePlumRenewData.getPlumberId().toString());
        oParms.put("apm_application_id", savePlumRenewData.getApplicationId().toString());
        generateJasperReportPDF(savePlumRenewData, outputStream, oParms, fileName, menuURL, type);*/

        return responseDTO;
    }

    @Override
    @Transactional
    public PlumberLicenseRequestDTO saveConsultantLicenseRenewDataAndAttachFile(PlumberLicenseRequestDTO requestDTO) {
        // TODO Auto-generated method stub
        final RequestDTO applicantDetailDTO = new RequestDTO();
        final Organisation org = new Organisation();

        applicantDetailDTO.setTitleId(requestDTO.getApplicantTitle());
        applicantDetailDTO.setfName(requestDTO.getPlumberFName());
        applicantDetailDTO.setmName(requestDTO.getPlumberMName());
        applicantDetailDTO.setlName(requestDTO.getPlumberLName());
        applicantDetailDTO.setMobileNo(requestDTO.getPlumContactNo());
        applicantDetailDTO.setEmail(requestDTO.getEmailId());
        applicantDetailDTO.setAreaName(requestDTO.getPlumAddress());
        applicantDetailDTO.setFlatBuildingNo(requestDTO.getFlatBuildingNo());
        applicantDetailDTO.setBlockName(requestDTO.getBlockName());
        applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
        applicantDetailDTO.setPincodeNo(requestDTO.getPinCode());
        applicantDetailDTO.setServiceId(requestDTO.getServiceId());
        applicantDetailDTO.setDeptId(requestDTO.getDeptId());
        applicantDetailDTO.setUserId(requestDTO.getUserId());
        applicantDetailDTO.setOrgId(requestDTO.getOrgId());
        applicantDetailDTO.setLangId((long) requestDTO.getLangId());
        applicantDetailDTO.setPayStatus(MainetConstants.FlagF);
        // applicantDetailDTO.setBplNo(requestDTO.getApplicant().getBplNo());

        org.setOrgid(requestDTO.getOrgId());
        /*
         * final LookUp lookUp = CommonMasterUtility .getNonHierarchicalLookUpObject(Long.valueOf(requestDTO.getPlumSex()),
         * organisation);
         */
        applicantDetailDTO.setGender(requestDTO.getPlumGender());
        // applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
        // applicantDetailDTO.setBlockName(requestDTO.getApplicant().getBlockName());
        if ((null != requestDTO.getAadharNo()) && !MainetConstants.BLANK.equals(requestDTO.getAadharNo())) {
            final String aadhar = requestDTO.getAadharNo().replaceAll("\\s+", MainetConstants.BLANK);
            final Long aadhaarNo = Long.parseLong(aadhar);
            applicantDetailDTO.setUid(aadhaarNo);
        }
        /*
         * if (null != requestDTO.getApplicant().getDwzid1()) {
         * applicantDetailDTO.setWardNo(requestDTO.getApplicant().getDwzid1()); } if (null !=
         * requestDTO.getApplicant().getDwzid2()) { applicantDetailDTO.setZoneNo(requestDTO.getApplicant().getDwzid2()); } if
         * (null != requestDTO.getApplicant().getDwzid3()) {
         * applicantDetailDTO.setBlockNo(String.valueOf(requestDTO.getApplicant(). getDwzid3())); }
         */

        final Long SeqNo = seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.MODULE,
                MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.TABLE, MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.COLUMN,
                requestDTO.getOrgId(), MainetConstants.RECEIPT_MASTER.Reset_Type, null);
        
        SimpleDateFormat formatter = new SimpleDateFormat("ddMMyyyy");
        String strDate= formatter.format(new Date());
        final String refNo = MainetConstants.HE+MainetConstants.WINDOWS_SLASH+MainetConstants.CONS+MainetConstants.WINDOWS_SLASH+SeqNo+MainetConstants.WINDOWS_SLASH+strDate;
        applicantDetailDTO.setReferenceId(refNo);
        final Long applicationId = applicationService.createApplication(applicantDetailDTO);
        requestDTO.setApplicationId(applicationId);
        requestDTO.setRefNum(refNo);
        final ConsultantRenewalRegisterMaster entity = new ConsultantRenewalRegisterMaster();
        
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(requestDTO.getPlumLicToDate());
        
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(requestDTO.getOrgId(), finYear.getFaYear());
        
        List<ConsultantRenewalRegisterMaster> consultantlist = new ArrayList<>();
        
        if(!finYrList.isEmpty()&&finYrList.size()>=1) {
        	int finYrsize = finYrList.size();
        	
        	 
        	   
        	   String financialYear = null;
               for (final FinancialYear finYearTemp : finYrList) {
            	   ConsultantRenewalRegisterMaster entity1 = new ConsultantRenewalRegisterMaster();
            	   entity1.setPlum_id(requestDTO.getPlumberId());
            	   entity1.setApm_application_id(applicationId);
            	   entity1.setCons_rn_date(new Date());
            	   entity1.setOrgid(requestDTO.getOrgId());
            	   entity1.setLangId(requestDTO.getLangId());
            	   entity1.setUserId(requestDTO.getUserId());
            	   entity1.setLmoddate(new Date());
            	   entity1.setUpdatedBy(requestDTO.getUserId());
            	   entity1.setUpdatedDate(new Date());
            	   entity1.setCons_rn_fromdate(finYearTemp.getFaFromDate());
            	   entity1.setCons_rn_todate(finYearTemp.getFaToDate());
                      
            	   
            	    if(finYearTemp.getFaYear()==18) {
                     	
                 	  entity1.setCons_rn_fees(MainetConstants.CHARGE_SIXTEEN_SEVENTEEN);
                       
                     }else if(finYearTemp.getFaYear()==19) {
                     	
                 	  entity1.setCons_rn_fees(MainetConstants.CHARGE_SEVENTEEN_EIGHTEEN);
                       
                     }else if(finYearTemp.getFaYear()==20) {
                     	
                 	  entity1.setCons_rn_fees(MainetConstants.CHARGE_EIGHTEEN_NINTEEN);
                       
                     }else if(finYearTemp.getFaYear()==21){
                   	
                    	  entity1.setCons_rn_fees(MainetConstants.CHARGE_NINTEEN_TWENTY);
                      
                      }else if(finYearTemp.getFaYear()==22) {
                      	
                    	  entity1.setCons_rn_fees(MainetConstants.CHARGE_TWENTY_TWENTYONE);
                          
                      }else if(finYearTemp.getFaYear()==23) {
                      	
                    	  entity1.setCons_rn_fees(MainetConstants.CHARGE_TWENTYONE_TWENTYTWO);
                         
                      }else if(finYearTemp.getFaYear()==24) {
                    	  entity1.setCons_rn_fees(MainetConstants.CHARGE_TWENTYTWO_TWENTYTHREE);
                      	
                      }else if(finYearTemp.getFaYear()==25) {
                    	  entity1.setCons_rn_fees(MainetConstants.CHARGE_TWENTYTHREE_TWENTYFOUR);
                      	
                      }else if(finYearTemp.getFaYear()==26) {
                    	  entity1.setCons_rn_fees(MainetConstants.CHARGE_TWENTYFOUR_TWENTYFIVE);
                      	
                      }else if(finYearTemp.getFaYear()==27) {
                    	  entity1.setCons_rn_fees(MainetConstants.CHARGE_TWENTYFIVE_TWENTYSIX);
                      	
                      }
                      
                      consultantlist.add(entity1);
                 
                      //financialYear = Utility.getFinancialYearFromDate(finYearTemp.getFaFromDate());
                    //  finYearData.put(finYearTemp.getFaYear(), financialYear);
                  
               }
        	
        	 tbWtConsultantRenewalRepository.save(consultantlist);
             applicantDetailDTO.setApplicationId(applicationId);
        }else {
        
        	 entity.setPlum_id(requestDTO.getPlumberId());
             entity.setApm_application_id(applicationId);
             entity.setCons_rn_date(new Date());
             entity.setOrgid(requestDTO.getOrgId());
             entity.setLangId(requestDTO.getLangId());
             entity.setUserId(requestDTO.getUserId());
             entity.setLmoddate(new Date());
             entity.setUpdatedBy(requestDTO.getUserId());
             entity.setUpdatedDate(new Date());
             tbWtConsultantRenewalRepository.save(entity);
             applicantDetailDTO.setApplicationId(applicationId);
           }

        if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
            fileUploadService.doFileUpload(requestDTO.getDocumentList(), applicantDetailDTO);
        }
        return requestDTO;
    }
    
    
    
    @Override
    @Transactional
    public Long getPlumMasId(Long applicationId) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.getLicenseDetail(applicationId);
    }
    
    
    @Override
    @Transactional
    public Long getConsultantRenewalPlumId(Long applicationId) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.getConsultantRenewalLicenseDetail(applicationId);
    }
    
    @Override
    @Transactional
    public String getConsultantlicfromPlumId(Long plumId) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.getConsultantLicenseDetail(plumId);
    }
    
    @Override
    @Transactional
    public Long getConsultantPlumMasId(Long applicationId) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.getPlumIdConsultantMst(applicationId);
    }

    @Override
    @Transactional
    public Long getApplicationNumByPlumId(Long plumId) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.getApplicationNumByPlumId(plumId);
    }

    @Transactional
    @WebMethod(exclude = true)
    @SuppressWarnings("deprecation")
    public Map<Long, List<Object>> getRenewalLoiCharges(final Long applicationId, final Long serviceId,
            final Long orgId, String serviceName, Date LicTodate,Date appDate) {

        List<CommonLicense> requiredCharges = new ArrayList<>();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        final List<CommonLicense> chargeModelList = new ArrayList<>();
        final Organisation org = new Organisation();
        org.setOrgid(orgId);
        requiredCharges = WaterCommonUtility.getChargesForCommonLicense(requestDTO, orgId, serviceName);
       /* final List<LookUp> subCategryLookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TAC, 2,
                org);*/
        String subCategoryDesc = MainetConstants.BLANK;
        
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(LicTodate);
      
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
        final Date date = new Date();
        final Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        final Date applicationDate=cal.getTime();
        final int year = cal.get(Calendar.YEAR);

        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, 02);
        cal.set(Calendar.DAY_OF_MONTH, 01);
        final Date startDate = cal.getTime();

        final Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date);
        cal1.set(Calendar.YEAR, year);
        cal1.set(Calendar.MONTH, 03);
        cal1.set(Calendar.DAY_OF_MONTH, 30);
        final Date endDate = cal1.getTime();
        
        for (final CommonLicense actualRate : requiredCharges) {
        	
        	 String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(actualRate.getTaxDescId(), org)
                     .getLookUpCode();
	        if(!finYrList.isEmpty()&&finYrList.size()>3) {
	        	actualRate.setDiffYr(finYrList.size());
	            actualRate.setTaxSubCategory(subCategoryDesc);
	            actualRate.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
	            actualRate.setBillingStartDate(new Date().getTime());
	            actualRate.setBillingEndDate(new Date().getTime());
	            actualRate.setOrgId(orgId);
	            actualRate.setServiceCode(serviceName);
	            chargeModelList.add(actualRate);
	        }else if((finYrList.isEmpty()||(!finYrList.isEmpty()&&finYrList.size()<=1))&&((applicationDate.after(startDate)&&applicationDate.before(endDate))||(applicationDate.equals(startDate)||applicationDate.equals(endDate)))) {
	        	 if (taxNameCode.equals("RC")|| taxNameCode.equals("MF")) {
	                    /*
	                     * for (final LookUp lookup : subCategryLookup) { if
	                     * (lookup.getLookUpCode().equals(actualRate.getTaxSubCategory())) { subCategoryDesc =
	                     * lookup.getDescLangFirst(); } }
	                     */
	        		   
	                    actualRate.setTaxSubCategory(subCategoryDesc);
	                    actualRate.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
	                    actualRate.setBillingStartDate(new Date().getTime());
	                    actualRate.setBillingEndDate(new Date().getTime());
	                    actualRate.setOrgId(orgId);
	                    actualRate.setServiceCode(serviceName);
	                    chargeModelList.add(actualRate);
	                }
	        }else {
	        	if (taxNameCode.equals("RC") || taxNameCode.equals("MF")) {
                    /*
                     * for (final LookUp lookup : subCategryLookup) { if
                     * (lookup.getLookUpCode().equals(actualRate.getTaxSubCategory())) { subCategoryDesc =
                     * lookup.getDescLangFirst(); } }
                     */
                    actualRate.setDiffYr(finYrList.size());
                    actualRate.setTaxSubCategory(subCategoryDesc);
                    actualRate.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
                    actualRate.setBillingStartDate(new Date().getTime());
                    actualRate.setBillingEndDate(new Date().getTime());
                    actualRate.setOrgId(orgId);
                    actualRate.setServiceCode(serviceName);
                    chargeModelList.add(actualRate);
                }
	        }
        }
        
        
     
        requestDTO.setDataModel(chargeModelList);
        final WSResponseDTO output = RestClient.callBRMS(requestDTO,
                ServiceEndpoints.BRMSMappingURL.WATER_LICENSE_CHARGE_URL);
        final List<?> waterRateList = RestClient.castResponse(output, CommonLicense.class);
        CommonLicense loiCharges = null;

        final Map<Long, List<Object>> chargeMap = new HashMap<>();
        List<Object> chargesList = null;
        for (final Object rate : waterRateList) {
            chargesList = new ArrayList<>();
            loiCharges = (CommonLicense) rate;
            chargesList.add(loiCharges.getDiffYr());
            chargesList.add(loiCharges.getFlatRate());
            chargesList.add(loiCharges.getTaxDescId());
            chargeMap.put(loiCharges.getTaxId(), chargesList);

        }
        return chargeMap;

    }
    
    
    @Transactional
    @WebMethod(exclude = true)
    @SuppressWarnings("deprecation")
    public Map<Long, List<Object>> getConsultantRenewalLoiCharges(final Long applicationId, final Long serviceId,
            final Long orgId, String serviceName, Date LicTodate,Date appDate) {

        List<CommonLicense> requiredCharges = new ArrayList<>();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        final List<CommonLicense> chargeModelList = new ArrayList<>();
        final Organisation org = new Organisation();
        org.setOrgid(orgId);
        requiredCharges = WaterCommonUtility.getChargesForCommonLicense(requestDTO, orgId, serviceName);
       
        String subCategoryDesc = MainetConstants.BLANK;
        
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(LicTodate);
      
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
        final Date date = new Date();
        final Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        final int year = cal.get(Calendar.YEAR);

        cal.set(Calendar.YEAR, year);
        cal.set(Calendar.MONTH, 02);
        cal.set(Calendar.DAY_OF_MONTH, 01);
        final Date startDate = cal.getTime();

        final Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date);
        cal1.set(Calendar.YEAR, year);
        cal1.set(Calendar.MONTH, 03);
        cal1.set(Calendar.DAY_OF_MONTH, 30);
        final Date endDate = cal1.getTime();
        
        
        
        for (final CommonLicense actualRate : requiredCharges) {
        	
        	 String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(actualRate.getTaxDescId(), org)
                     .getLookUpCode();
	        if(!finYrList.isEmpty()) {
	        	actualRate.setDiffYr(finYrList.size());
	            actualRate.setTaxSubCategory(subCategoryDesc);
	            actualRate.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
	            actualRate.setBillingStartDate(new Date().getTime());
	            actualRate.setBillingEndDate(new Date().getTime());
	            actualRate.setOrgId(orgId);
	            actualRate.setServiceCode(serviceName);
	            chargeModelList.add(actualRate);
	       
	      
	        }
        }
        
        
     
        requestDTO.setDataModel(chargeModelList);
        final WSResponseDTO output = RestClient.callBRMS(requestDTO,
                ServiceEndpoints.BRMSMappingURL.WATER_LICENSE_CHARGE_URL);
        final List<?> waterRateList = RestClient.castResponse(output, CommonLicense.class);
        CommonLicense loiCharges = null;

        final Map<Long, List<Object>> chargeMap = new HashMap<>();
        List<Object> chargesList = null;
        for (final Object rate : waterRateList) {
            chargesList = new ArrayList<>();
            loiCharges = (CommonLicense) rate;
            chargesList.add(loiCharges.getDiffYr());
            chargesList.add(loiCharges.getFlatRate());
            chargesList.add(loiCharges.getTaxDescId());
            chargeMap.put(loiCharges.getTaxId(), chargesList);

        }
       return chargeMap;

    }

    @Override
    public TbLoiMas savePlumRenewalLoiData(Long applicationId, Long serviceId, Long orgId, Long userUId,
            String serviceName, Date LicTodate,Date appDate) {
        // TODO Auto-generated method stub

        boolean status;
        final List<TbLoiDet> loiDetails = new ArrayList<>(0);
        final TbLoiMas entity = new TbLoiMas();
        boolean loiPayFlag = false;
        Double total = 0d;
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        Map<Long, List<Object>> loiCharges = getRenewalLoiCharges(applicationId, serviceId, orgId, serviceName,
                LicTodate, appDate);
        TbLoiDet loiDet = null;
        if (loiCharges != null) {
            final Long payType =  CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagC, PrefixConstants.LookUpPrefix.LPT, org).getLookUpId();
              Long feeId = null;
            List<Object> value = null;
            Double ammount = 0d;
            final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(LicTodate);
            
            final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
            
            long fyidcount= finYrList.stream().filter(fyid -> fyid.getFaYear() <=25 ).count();
            
            long fyidcountgrt= finYrList.stream().filter(fyid -> fyid.getFaYear() > 25 ).count();

            for (final Entry<Long, List<Object>> entry : loiCharges.entrySet()) {
                // if
                // (!serviceName.equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL))
                // {
                feeId = entry.getKey();
                value = entry.getValue();
                loiDet = new TbLoiDet();
                Double lateFee = 0d;
                Double RenewalNewFee = 0d;
                Double serviceFee = 0d;
                Double penalityFee = 0d;

                if (value != null && value != null) {
                    loiPayFlag = true;
                    // loiDet.setLoiAmount(value.get(1).toString());
                }

                loiDet.setLoiChrgid(feeId);
                loiDet.setLgIpMac(Utility.getMacAddress());
                loiDet.setOrgid(orgId);
                loiDet.setUserId(userUId);
                loiDet.setLmoddate(new Date());
                loiDet.setLoiCharge(MainetConstants.Common_Constant.YES);
                loiDet.setLoiPaytype(payType);
                String taxNameCode = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(value.get(2).toString()), org).getLookUpCode();
                BigDecimal amount = BigDecimal.valueOf(Double.valueOf(value.get(1).toString()));
                int diffYear = Integer.parseInt(value.get(0).toString());
                if (taxNameCode.equals("MF")) {
                	/*if(diffYear==0) {
                		 loiPayFlag = true;
                         serviceFee = amount.doubleValue()- MainetConstants.PLUMBER_RENEWAL_CHARGE;
                         loiDet.setLoiAmount(BigDecimal.valueOf(serviceFee));
                	}else {
                		
                	}*/
                    loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    loiDet.setLoiAmount(BigDecimal.valueOf(serviceFee));
                	

                }
                if (taxNameCode.equals("RC")) {
                    loiPayFlag = true;
                   
                    if(diffYear==0) {
                    	 lateFee = amount.doubleValue();
                   
                    }else {
                    	
                    	if(fyidcountgrt !=0) {
                    		RenewalNewFee = fyidcountgrt * (amount.doubleValue());
                    		
                    	}
                    	if(fyidcount !=0) {
                    		lateFee = fyidcount * (amount.doubleValue()- MainetConstants.PLUMBER_RENEWAL_CHARGE2);
                    	}
                    	
                    }
                    loiDet.setLoiAmount(BigDecimal.valueOf(lateFee+RenewalNewFee));

                }
                if (taxNameCode.equals("PDR")) {
                    penalityFee = (diffYear - 1) * amount.doubleValue();
                    loiDet.setLoiAmount(BigDecimal.valueOf(penalityFee));
                }
                loiDetails.add(loiDet);
                total = total + serviceFee + lateFee + penalityFee + RenewalNewFee;
            }
        }

        entity.setLgIpMac(Utility.getMacAddress());
        entity.setLoiServiceId(serviceId);
        entity.setOrgid(orgId);
        entity.setUserId(userUId);
        entity.setLoiDate(new Date());
        entity.setLmoddate(new Date());
        entity.setLoiPaid(MainetConstants.Common_Constant.NO);
        entity.setLoiStatus(MainetConstants.FlagA);
        final Calendar calendar = Calendar.getInstance();
        entity.setLoiYear(calendar.get(Calendar.YEAR));
        entity.setLoiRefId(applicationId);
        entity.setLoiAmount(BigDecimal.valueOf(total));
         iTbLoiMasService.saveLoiDetails(entity, loiDetails, null);
        // setLoiId(entity.getLoiNo());
        return entity;

    }

    
    @Override
    public TbLoiMas saveConsultantRenewalLoiData(Long applicationId, Long serviceId, Long orgId, Long userUId,
            String serviceName, Date LicTodate,Date appDate) {
        // TODO Auto-generated method stub

        boolean status;
        final List<TbLoiDet> loiDetails = new ArrayList<>(0);
        final TbLoiMas entity = new TbLoiMas();
        boolean loiPayFlag = false;
        Double total = 0d;
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        Map<Long, List<Object>> loiCharges = getConsultantRenewalLoiCharges(applicationId, serviceId, orgId, serviceName,
                LicTodate, appDate);
        TbLoiDet loiDet = null;
        if (loiCharges != null) {
            final Long payType =  CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagC, PrefixConstants.LookUpPrefix.LPT, org).getLookUpId();
              Long feeId = null;
            List<Object> value = null;
            Double ammount = 0d;

            for (final Entry<Long, List<Object>> entry : loiCharges.entrySet()) {
                // if
                // (!serviceName.equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL))
                // {
                feeId = entry.getKey();
                value = entry.getValue();
                loiDet = new TbLoiDet();
                Double lateFee = 0d;
                Double serviceFee = 0d;
                Double penalityFee = 0d;

                if (value != null && value != null) {
                    loiPayFlag = true;
                    // loiDet.setLoiAmount(value.get(1).toString());
                }

                loiDet.setLoiChrgid(feeId);
                loiDet.setLgIpMac(Utility.getMacAddress());
                loiDet.setOrgid(orgId);
                loiDet.setUserId(userUId);
                loiDet.setLmoddate(new Date());
                loiDet.setLoiCharge(MainetConstants.Common_Constant.YES);
                loiDet.setLoiPaytype(payType);
                String taxNameCode = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(value.get(2).toString()), org).getLookUpCode();
                BigDecimal amount = BigDecimal.valueOf(Double.valueOf(value.get(1).toString()));
                int diffYear = Integer.parseInt(value.get(0).toString());
                
                if(diffYear==1) {
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total =serviceFee;
                    loiDet.setLoiAmount(BigDecimal.valueOf(serviceFee));
                }else if(diffYear==2){
                	
                loiPayFlag = true;
                serviceFee = amount.doubleValue();
                total = serviceFee+MainetConstants.CON_CHARGE_SECOND;
                loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==3) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_THIRD;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==4) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_FOURTH;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==5) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_FIVE;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==6) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_SIX;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==7) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_SEVEN;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==8) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_EIGht;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==9) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_NINE;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }else if(diffYear==10) {
                	
                	loiPayFlag = true;
                    serviceFee = amount.doubleValue();
                    total = serviceFee+MainetConstants.CON_CHARGE_TEN;
                    loiDet.setLoiAmount(BigDecimal.valueOf(total));
                }
              
                

               
                /*if (taxNameCode.equals("RC")) {
                    loiPayFlag = true;
                    int difYear=1;
                    if(diffYear==0) {
                    	 lateFee = difYear * amount.doubleValue();
                    }else {
                    	  lateFee = diffYear * amount.doubleValue();
                    }
                    loiDet.setLoiAmount(BigDecimal.valueOf(lateFee));

                }*/
              /*  if (taxNameCode.equals("PDR")) {
                    penalityFee = (diffYear - 1) * amount.doubleValue();
                    loiDet.setLoiAmount(BigDecimal.valueOf(penalityFee));
                }*/
                loiDetails.add(loiDet);
               // total = total + serviceFee + lateFee + penalityFee;
            }
        }

        entity.setLgIpMac(Utility.getMacAddress());
        entity.setLoiServiceId(serviceId);
        entity.setOrgid(orgId);
        entity.setUserId(userUId);
        entity.setLoiDate(new Date());
        entity.setLmoddate(new Date());
        entity.setLoiPaid(MainetConstants.Common_Constant.NO);
        entity.setLoiStatus(MainetConstants.FlagA);
        final Calendar calendar = Calendar.getInstance();
        entity.setLoiYear(calendar.get(Calendar.YEAR));
        entity.setLoiRefId(applicationId);
        entity.setLoiAmount(BigDecimal.valueOf(total));
         iTbLoiMasService.saveLoiDetails(entity, loiDetails, null);
        // setLoiId(entity.getLoiNo());
        return entity;

    }

    @Override
    @Transactional
    public TbLoiMas loiCalculation(Long applicationId, Long serviceId, Long orgId, Long userUId, String serviceName,
            Date LicTodate) {
        boolean status;
        final List<TbLoiDet> loiDetails = new ArrayList<>(0);
        final TbLoiMas entity = new TbLoiMas();
        boolean loiPayFlag = false;
        Double ammount = 0d;
        TbLoiDet loiDet = null;

        Map<Long, Double> loiCharges = getLoiCharges(applicationId, serviceId, orgId, serviceName, LicTodate);
        if (loiCharges != null) {
            final Long payType = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.FlagC, PrefixConstants.LookUpPrefix.LPT).getLookUpId();
            Long feeId = null;
            Double value = 0d;
            for (final Entry<Long, Double> entry : loiCharges.entrySet()) {
                feeId = entry.getKey();
                value = entry.getValue();
                loiDet = new TbLoiDet();
                if (value != null && value > 0) {
                    loiPayFlag = true;
                    loiDet.setLoiAmount(BigDecimal.valueOf(value));
                }

                loiDet.setLoiChrgid(feeId);
                loiDet.setLgIpMac(Utility.getMacAddress());
                loiDet.setOrgid(orgId);
                loiDet.setUserId(userUId);
                loiDet.setLmoddate(new Date());
                loiDet.setLoiCharge(MainetConstants.Common_Constant.YES);
                loiDet.setLoiPaytype(payType);
                loiDetails.add(loiDet);
                ammount = ammount + entry.getValue();

            }
        }

        entity.setLgIpMac(Utility.getMacAddress());
        entity.setLoiServiceId(serviceId);
        entity.setOrgid(orgId);
        entity.setUserId(userUId);
        entity.setLoiDate(new Date());
        entity.setLmoddate(new Date());
        entity.setLoiPaid(MainetConstants.Common_Constant.NO);
        entity.setLoiStatus(MainetConstants.FlagA);
        final Calendar calendar = Calendar.getInstance();
        entity.setLoiYear(calendar.get(Calendar.YEAR));
        entity.setLoiRefId(applicationId);
        entity.setLoiAmount(BigDecimal.valueOf(ammount));
        status = iTbLoiMasService.saveLoiDetails(entity, loiDetails, null);

        return entity;

    }

    @Override
    public PlumberLicenseRequestDTO populateApplicationData(Long applicationId, Long orgId, int langId,
            String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate) {
        // TODO Auto-generated method stub
        PlumberMaster plumberMaster = null;
        PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
        Organisation organisation = new Organisation();
        organisation.setOrgid(orgId);
      // List<CFCAttachment> documentList = null;
        TbCfcApplicationMstEntity cfcEntity = icfcApplicationMasterService
                .getCFCApplicationByApplicationId(applicationId, orgId);
        if (null != cfcEntity) {

            applicantDetailDto.setGender(cfcEntity.getApmSex());
        }
        Long plumId = getPlumMasId(applicationId);

        Long AppId1 = getApplicationNumByPlumId(plumId);
        applicantDetailDto.setLangId(langId);
        if (serviceName != null && serviceName.equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)) {
            plumberMaster = new PlumberMaster();
            final List<PlumberMaster> list = duplicatePlumberLicenseRepository.getPlumberDetailsByPlumId(plumId, orgId);
            plumberMaster = list.get(0);
            /*
             * List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster, orgId);
             * plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);
             */
            // plumberMaster = getPlumberDetailsByAppId(AppId1, orgId);
        } else {
            plumberMaster = new PlumberMaster();
            plumberMaster = getPlumberDetailsByAppId(applicationId, orgId);
        }
      /*  if (plumberMaster != null) {

            documentList = new ArrayList<>();
            final String outputPath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER
                    + MainetConstants.FILE_PATH_SEPARATOR + "SHOW_DOCS";
            
             * setFileDownLoadPath(Utility.downloadedFileUrl( plumberMaster.getPlumImagePath() +
             * MainetConstants.FILE_PATH_SEPARATOR + plumberMaster.getPlumImage(), outputPath, null));
             
            documentList = iChecklistVerificationService.getDocumentUploaded(applicationId, orgId);
        }*/

        ApplicantDetailDTO dto = applicantDetailDto;
        if (dto == null) {
            dto = new ApplicantDetailDTO();
        }
        applicantDetailDto = initializeApplicantAddressDetail(initializeApplicationDetail(dto, cfcEntity),
                cfcService.getApplicantsDetails(applicationId));

        List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster, orgId);
        plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);

        if (applicantDetailDto.getApplicantTitle() != null) {
            String lookUpDesc = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(applicantDetailDto.getApplicantTitle(), organisation)
                    .getLookUpCode();
            plumDto.setPlumCpdTitle(lookUpDesc);
        }
        plumDto.setPlumberFullName(
                plumberMaster.getPlumFname() + "" + plumberMaster.getPlumMname() + plumberMaster.getPlumLname());
        plumDto.setPlumberId(plumberMaster.getPlumId());
        plumDto.setApplicationId(applicationId);
        plumDto.setPlumberFName(plumberMaster.getPlumFname());

        plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
        plumDto.setPlumLicFromDate(licFromDate);
        plumDto.setPlumLicToDate(licToDate);
        plumDto.setPlumberMName(plumberMaster.getPlumMname());
        plumDto.setPlumberLName(plumberMaster.getPlumLname());
        plumDto.setPlumGender(applicantDetailDto.getGender());
        plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
        plumDto.setEmailId(plumberMaster.getEmailId());
        plumDto.setAadharNo(plumberMaster.getAadharNo());
        plumDto.setBuildingName(applicantDetailDto.getBuildingName());
        plumDto.setFlatBuildingNo(applicantDetailDto.getFloorNo());
        plumDto.setRoadName(applicantDetailDto.getRoadName());
        plumDto.setBlockName(applicantDetailDto.getBlockName());
        plumDto.setAreaName(applicantDetailDto.getAreaName());
        plumDto.setVillageTownSub(applicantDetailDto.getVillageTownSub());
        plumDto.setPanNum(plumberMaster.getPanNumber());
        // plumDto.setPinCode(applicantDetailDto.getPinCode());
        plumDto.setAmount(amount);
        plumDto.setPlumAppDate(new Date());
        
        /*Start--Defect-#33809---Permanent Address Not Showing---Manish Chaurasiya*/
        plumDto.setPlumAddress(plumberMaster.getPlumAddress());
        /*End--Defect-#33809*/
     
        
        //  final ServiceMaster service = cfcEntity.getTbServicesMst();
        /*
         * if (MainetConstants.MENU.Y.equals(service.getSmScrutinyApplicableFlag())) { setScrutinyApplicable(true); }
         */
        if(serviceName.equalsIgnoreCase(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)) {
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(licToDate);
        
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
        if(!finYrList.isEmpty()&&finYrList.size()>3) {
        plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
        }
        }else {
        plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
        }
        return plumDto;
    }

    
    @Override
    public PlumberLicenseRequestDTO populateConsultantRenewalApplicationData(Long applicationId, Long orgId, int langId,
            String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate) {
        // TODO Auto-generated method stub
        PlumberMaster plumberMaster = null;
        PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
        Organisation organisation = new Organisation();
        organisation.setOrgid(orgId);
      // List<CFCAttachment> documentList = null;
        TbCfcApplicationMstEntity cfcEntity = icfcApplicationMasterService
                .getCFCApplicationByApplicationId(applicationId, orgId);
        if (null != cfcEntity) {

            applicantDetailDto.setGender(cfcEntity.getApmSex());
        }
        Long plumId = getConsultantRenewalPlumId(applicationId);
        
        String consultantNo  = getConsultantlicfromPlumId(plumId);

       
        applicantDetailDto.setLangId(langId);
        if (serviceName != null && serviceName.equals(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL)) {
            plumberMaster = new PlumberMaster();
            final List<PlumberMaster> list = duplicatePlumberLicenseRepository.getPlumberDetailsByPlumId(plumId, orgId);
            plumberMaster = list.get(0);
           
        } else {
            plumberMaster = new PlumberMaster();
            plumberMaster = getPlumberDetailsByAppId(applicationId, orgId);
        }
    
        ApplicantDetailDTO dto = applicantDetailDto;
        if (dto == null) {
            dto = new ApplicantDetailDTO();
        }
        applicantDetailDto = initializeApplicantAddressDetail(initializeApplicationDetail(dto, cfcEntity),
                cfcService.getApplicantsDetails(applicationId));

        List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster, orgId);
        plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);

        if (applicantDetailDto.getApplicantTitle() != null) {
            String lookUpDesc = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(applicantDetailDto.getApplicantTitle(), organisation)
                    .getLookUpCode();
            plumDto.setPlumCpdTitle(lookUpDesc);
        }
        plumDto.setPlumberFullName(
                plumberMaster.getPlumFname() + "" + plumberMaster.getPlumMname() + plumberMaster.getPlumLname());
        plumDto.setPlumberId(plumberMaster.getPlumId());
        plumDto.setApplicationId(applicationId);
        plumDto.setPlumberFName(plumberMaster.getPlumFname());

        plumDto.setPlumberLicenceNo(consultantNo);
        plumDto.setPlumLicFromDate(licFromDate);
        plumDto.setPlumLicToDate(licToDate);
        plumDto.setPlumberMName(plumberMaster.getPlumMname());
        plumDto.setPlumberLName(plumberMaster.getPlumLname());
        plumDto.setPlumGender(applicantDetailDto.getGender());
        plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
        plumDto.setEmailId(plumberMaster.getEmailId());
        plumDto.setAadharNo(plumberMaster.getAadharNo());
        plumDto.setBuildingName(applicantDetailDto.getBuildingName());
        plumDto.setFlatBuildingNo(applicantDetailDto.getFloorNo());
        plumDto.setRoadName(applicantDetailDto.getRoadName());
        plumDto.setBlockName(applicantDetailDto.getBlockName());
        plumDto.setAreaName(applicantDetailDto.getAreaName());
        plumDto.setVillageTownSub(applicantDetailDto.getVillageTownSub());
        plumDto.setPanNum(plumberMaster.getPanNumber());
        // plumDto.setPinCode(applicantDetailDto.getPinCode());
        plumDto.setAmount(amount);
        plumDto.setPlumAppDate(new Date());
        
        /*Start--Defect-#33809---Permanent Address Not Showing---Manish Chaurasiya*/
        plumDto.setPlumAddress(plumberMaster.getPlumAddress());
        /*End--Defect-#33809*/
     
        
        //  final ServiceMaster service = cfcEntity.getTbServicesMst();
        /*
         * if (MainetConstants.MENU.Y.equals(service.getSmScrutinyApplicableFlag())) { setScrutinyApplicable(true); }
         */
        if(serviceName.equalsIgnoreCase(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL)) {
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(licToDate);
        
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
        if(!finYrList.isEmpty()&&finYrList.size()>3) {
        plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
        }
        }else {
        plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
        }
        return plumDto;
    }
	
	 @Override
    public PlumberLicenseRequestDTO populateNewConsultantRenewalApplicationData(Long applicationId, Long orgId, int langId,
            String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate) {
        // TODO Auto-generated method stub
        PlumberMaster plumberMaster = null;
        PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
        Organisation organisation = new Organisation();
        organisation.setOrgid(orgId);
      // List<CFCAttachment> documentList = null;
        TbCfcApplicationMstEntity cfcEntity = icfcApplicationMasterService
                .getCFCApplicationByApplicationId(applicationId, orgId);
        if (null != cfcEntity) {

            applicantDetailDto.setGender(cfcEntity.getApmSex());
        }
     
        Long plumId = getConsultantPlumMasId(applicationId);
        
     /*   String consultantNo  = getConsultantlicfromPlumId(plumId);*/

       
        applicantDetailDto.setLangId(langId);
        
        if (serviceName != null && serviceName.equals(MainetConstants.WaterServiceShortCode.New_Consultant_LICENSE)) {
            plumberMaster = new PlumberMaster();
            final List<PlumberMaster> list = duplicatePlumberLicenseRepository.getPlumberDetailsByPlumId(plumId, orgId);
            plumberMaster = list.get(0);
           
        } else {
            plumberMaster = new PlumberMaster();
            plumberMaster = getPlumberDetailsByAppId(applicationId, orgId);
        }
        
      
        ApplicantDetailDTO dto = applicantDetailDto;
        if (dto == null) {
            dto = new ApplicantDetailDTO();
        }
        applicantDetailDto = initializeApplicantAddressDetail(initializeApplicationDetail(dto, cfcEntity),
                cfcService.getApplicantsDetails(applicationId));

       /* List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster, orgId);
        plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);*/

        if (applicantDetailDto.getApplicantTitle() != null) {
            String lookUpDesc = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(applicantDetailDto.getApplicantTitle(), organisation)
                    .getLookUpCode();
            plumDto.setPlumCpdTitle(lookUpDesc);
        }
        plumDto.setPlumberFullName(
                plumberMaster.getPlumFname() + "" + plumberMaster.getPlumMname() + plumberMaster.getPlumLname());
        plumDto.setPlumberId(plumberMaster.getPlumId());
        plumDto.setApplicationId(applicationId);
        plumDto.setPlumberFName(plumberMaster.getPlumFname());

   /*     plumDto.setPlumberLicenceNo(consultantNo);*/
        plumDto.setPlumLicFromDate(plumberMaster.getPlumLicFromDate());
        plumDto.setPlumLicToDate(plumberMaster.getPlumLicToDate());
        plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
        plumDto.setPlumberMName(plumberMaster.getPlumMname());
        plumDto.setPlumberLName(plumberMaster.getPlumLname());
        plumDto.setPlumGender(applicantDetailDto.getGender());
        plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
        plumDto.setEmailId(plumberMaster.getEmailId());
        plumDto.setAadharNo(plumberMaster.getAadharNo());
        plumDto.setBuildingName(applicantDetailDto.getBuildingName());
        plumDto.setFlatBuildingNo(applicantDetailDto.getFloorNo());
        plumDto.setRoadName(applicantDetailDto.getRoadName());
        plumDto.setBlockName(applicantDetailDto.getBlockName());
        if(applicantDetailDto.getAreaName() !=null) {
        plumDto.setAreaName(applicantDetailDto.getAreaName());
        }
        plumDto.setVillageTownSub(applicantDetailDto.getVillageTownSub());
        plumDto.setPanNum(plumberMaster.getPanNumber());
        // plumDto.setPinCode(applicantDetailDto.getPinCode());
        plumDto.setAmount(amount);
        plumDto.setPlumAppDate(new Date());
        
        /*Start--Defect-#33809---Permanent Address Not Showing---Manish Chaurasiya*/
        plumDto.setPlumAddress(plumberMaster.getPlumAddress());
        /*End--Defect-#33809*/
     
        
        //  final ServiceMaster service = cfcEntity.getTbServicesMst();
        /*
         * if (MainetConstants.MENU.Y.equals(service.getSmScrutinyApplicableFlag())) { setScrutinyApplicable(true); }
         */
        
        
        if(serviceName.equalsIgnoreCase(MainetConstants.WaterServiceShortCode.New_Consultant_LICENSE)) {
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(plumberMaster.getPlumLicToDate());
        
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
        if(!finYrList.isEmpty()&&finYrList.size()>5) {
      
              plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
        	
        }
        }else {
        plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
        }
        return plumDto;
    }
	
	
	
    private ApplicantDetailDTO initializeApplicantAddressDetail(final ApplicantDetailDTO dto,
            final CFCApplicationAddressEntity addressEntity) {
        dto.setMobileNo(addressEntity.getApaMobilno());
        dto.setEmailId(addressEntity.getApaEmail());
        dto.setFloorNo(addressEntity.getApaFloor());
        dto.setBuildingName(addressEntity.getApaBldgnm());
        dto.setRoadName(addressEntity.getApaRoadnm());
        dto.setAreaName(addressEntity.getApaAreanm());
        dto.setVillageTownSub(addressEntity.getApaCityName());
        dto.setBlockName(addressEntity.getApaBlockName());
        if (addressEntity.getApaPincode() != null) {
            dto.setPinCode(Long.toString(addressEntity.getApaPincode()));
        }
        // dto.setDwzid1(addressEntity.getApaZoneNo());
        // dto.setDwzid2(addressEntity.getApaWardNo());
        return dto;
    }

    private ApplicantDetailDTO initializeApplicationDetail(final ApplicantDetailDTO dto,
            final TbCfcApplicationMstEntity entity) {
        dto.setApplicantTitle(entity.getApmTitle());
        dto.setApplicantFirstName(entity.getApmFname());
        dto.setApplicantMiddleName(entity.getApmMname());
        dto.setApplicantLastName(entity.getApmLname());
        if (entity.getApmBplNo() != null) {
            dto.setBplNo(entity.getApmBplNo());
            dto.setIsBPL(MainetConstants.PlumberLicense.YES);
        } else {
            dto.setIsBPL(MainetConstants.PlumberLicense.NO);
        }
        if (entity.getApmUID() != null) {
            dto.setAadharNo(entity.getApmUID().toString());
        }
        return dto;
    }

    @Override
    @Transactional
    public boolean updateValiDates(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.updateValiDates(plumDto);

    }

    @Override
    @Transactional
    public boolean updateConsultantValiDates(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.updateConsultantValiDates(plumDto);

    }
	 
	@Override
    @Transactional
    public boolean updateNewConsultantValiDates(PlumberLicenseRequestDTO plumDto) {
        // TODO Auto-generated method stub
        return plumberLicenseRepository.updateNewConsultantValiDates(plumDto);

    }
	
    @Transactional
    @Override
    public PlumberLicenseRequestDTO getValidDates(Long applicationId) {
        // TODO Auto-generated method stub
        PlumberLicenseRequestDTO plumberDto = new PlumberLicenseRequestDTO();
        Object[] reciptMas = plumberLicenseRepository.plumberRenewValidDates(applicationId);
        if (reciptMas != null) {

            if (reciptMas[0] != null) {
                plumberDto.setPlumLicFromDate((Date) reciptMas[0]);
            }
            if (reciptMas[1] != null) {
                plumberDto.setPlumLicToDate((Date) reciptMas[1]);
            }
            if (reciptMas[2] != null) {
                plumberDto.setPlumberId(Long.valueOf(reciptMas[2].toString()));
            }
            if(reciptMas[1] == null && plumberDto.getPlumberId() != null) {
            Object[] renewal =plumberLicenseRepository.plumberRenewalDates(plumberDto.getPlumberId());
            if(renewal != null) {
            	
            	if (renewal[0] != null && plumberDto.getPlumLicFromDate() == null) {
                    plumberDto.setPlumLicFromDate((Date) renewal[0]);
                }
                if (renewal[1] != null && plumberDto.getPlumLicToDate() == null) {
                    plumberDto.setPlumLicToDate((Date) renewal[1]);
                }
                if (renewal[2] != null) {
                    plumberDto.setPlumberId(Long.valueOf(renewal[2].toString()));
                }
            }
            	
            }
            
            if (plumberDto.getPlumberId() != null && reciptMas[2] != null) {
                Object[] renewMas = plumberLicenseRepository.getmasterDates(plumberDto.getPlumberId());
                if (renewMas != null) {
                    if (renewMas[0] != null && plumberDto.getPlumLicFromDate() == null) {
                        plumberDto.setPlumLicFromDate((Date) renewMas[0]);
                    }
                    if (renewMas[1] != null && plumberDto.getPlumLicToDate() == null) {
                        plumberDto.setPlumLicToDate((Date) renewMas[1]);
                    }
                }
            }
        }
        return plumberDto;
    }
    
    @Transactional
    @Override
    public PlumberLicenseRequestDTO getConsultantRenewalValidDates(Long applicationId) {
        // TODO Auto-generated method stub
        PlumberLicenseRequestDTO plumberDto = new PlumberLicenseRequestDTO();
        Object[] reciptMas = plumberLicenseRepository.consultantRenewValidDates(applicationId);
        if (reciptMas != null) {

            if (reciptMas[0] != null) {
                plumberDto.setPlumLicFromDate((Date) reciptMas[0]);
            }
            if (reciptMas[1] != null) {
                plumberDto.setPlumLicToDate((Date) reciptMas[1]);
            }
            if (reciptMas[2] != null) {
                plumberDto.setPlumberId(Long.valueOf(reciptMas[2].toString()));
            }
            if (plumberDto.getPlumberId() != null) {
                Object[] renewMas = plumberLicenseRepository.getconsultantMasterDates(plumberDto.getPlumberId());
                if (renewMas != null) {
                    if (renewMas[0] != null && plumberDto.getPlumLicFromDate() == null) {
                        plumberDto.setPlumLicFromDate((Date) renewMas[0]);
                    }
                    if (renewMas[1] != null && plumberDto.getPlumLicToDate() == null) {
                        plumberDto.setPlumLicToDate((Date) renewMas[1]);
                    }
                }
            }
        }
        return plumberDto;
    }

    
    
	@Override
	public void updateConsultantRenewalReceiptid(Long applicationId, Long receiptId) {
		// TODO Auto-generated method stub
		PlumberLicenseRequestDTO plumberDto = new PlumberLicenseRequestDTO();
		plumberDto.setApplicationId(applicationId);
		plumberDto.setReceiptId(receiptId);
		plumberLicenseRepository.updateConsultantRenewalReceiptId(plumberDto);

	}

    
    @Transactional
    @Override
    public HearingNoticeDTO getHearingNoticeData(String objectionNo) {
        // TODO Auto-generated method stub
    	HearingNoticeDTO hearingDto = new HearingNoticeDTO();
        Object[] reciptMas = plumberLicenseRepository.objectionNoticeDatafetch(objectionNo);
        if (reciptMas != null) {

            if (reciptMas[0] != null) {
            	hearingDto.setObjRefId(reciptMas[0].toString());
            }
            if (reciptMas[1] != null) {
            	hearingDto.setBmBilldt((Date) reciptMas[1]);
            }
            if (reciptMas[2] != null) {
            	hearingDto.setHearingDate12((Date) reciptMas[2]);
            }
            if (reciptMas[3] != null) {
            	hearingDto.setBmCycleId(reciptMas[3].toString());
            }
            if (reciptMas[4] != null) {
            	hearingDto.setApmAddress(reciptMas[4].toString());
            }
            
            if (reciptMas[5] != null) {
            	hearingDto.setCsmrName(reciptMas[5].toString());
            }
            if (reciptMas[6] != null) {
            	hearingDto.setBinderNumber(Long.valueOf(reciptMas[6].toString()));
            }
            
            if (reciptMas[7] != null) {
            	hearingDto.setFolioNumber(Long.valueOf(reciptMas[7].toString()));
            }
            if (reciptMas[8] != null) {
            	hearingDto.setWardName(reciptMas[8].toString());
            }
            
        }
        return hearingDto;
    }
    @Override
    @Transactional(readOnly = true)
    @POST
    @Path("/getPlumberDetailsByLicenseNumber/orgId/{orgId}/licenseNumber/{licenseNumber}")
    public PlumberLicenseRequestDTO getPlumberDetailsByLicenseNumber(@PathParam("orgId") Long orgId,
            @PathParam("licenseNumber") String licenseNumber) {
        PlumberLicenseRequestDTO plumDto = null;
        Organisation organisation = new Organisation();
        organisation.setOrgid(orgId);
        Object[] plumberMas = plumberLicenseRepository.getLicenseDetail(licenseNumber);
        if (plumberMas != null) {
        	plumDto = new PlumberLicenseRequestDTO();
            if (plumberMas[0] != null) {
                plumDto.setPlumberId(Long.valueOf(plumberMas[0].toString()));
            }
            if (plumberMas[1] != null) {
                plumDto.setApplicationId(Long.valueOf(plumberMas[1].toString()));
            }
            if (plumberMas[2] != null) {
                plumDto.setPlumLicFromDate((Date) plumberMas[2]);
            }
            if (plumberMas[3] != null) {

                plumDto.setPlumLicToDate((Date) plumberMas[3]);
            }
            if (plumDto.getPlumberId() != null) {
                Object[] renewMas = plumberLicenseRepository.getRenewDetail(plumDto.getPlumberId());
                if (renewMas != null) {
                    if (renewMas[0] != null) {
                        plumDto.setPlumLicFromDate((Date) renewMas[0]);
                        plumDto.setIsRenewalDateFlag("Y");
                    }
                    if (renewMas[1] != null) {
                        plumDto.setPlumLicToDate((Date) renewMas[1]);
                    }
                    
                    if (renewMas[2] != null) {
                        plumDto.setPlumRnId(Long.valueOf(renewMas[2].toString()));;
                    }
                    if (renewMas[3] != null) {
                        plumDto.setApplicationId(Long.valueOf(renewMas[3].toString()));
                    }
                }
            }
       
        
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(plumDto.getPlumLicToDate());
        
        final FinancialYear currentFinancialYear=  iFinancialYearService.getFinYrByDate(new Date());
        
        if(finYear.getFaToDate().equals(currentFinancialYear.getFaToDate())) {
            Date today = new Date(); // Fri Jun 17 14:54:28 PDT 2016
        	Calendar cal = Calendar.getInstance();
        	cal.setTime(today); // don't forget this if date is arbitrary e.g. 01-01-2014
        	int month = cal.get(Calendar.MONTH); // march and April
        	if(month==2 ||month==3) {
        		plumDto.setRenewalFlag(MainetConstants.FlagY);
        	}else {
        		plumDto.setRenewalFlag(MainetConstants.FlagN);
        	}
        }
        
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
        
        if(finYrList.size()>3) {
        	plumDto.setDefaulter(true);
        }
        if(finYrList.size()!=0) {
        	plumDto.setRenewalFlag(MainetConstants.FlagD);
        }
        final List<PlumberMaster> list = duplicatePlumberLicenseRepository
                .getPlumberDetailsByPlumId(plumDto.getPlumberId(), orgId);

        if ((null != list) && !list.isEmpty()) {
            PlumberMaster plumberMaster = list.get(0);
            if (plumberMaster.getApplicantTitle() != null) {
                String titleCode = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(plumberMaster.getApplicantTitle(), organisation)
                        .getLookUpCode();
                plumDto.setPlumCpdTitle(titleCode);
            }
            if (plumberMaster.getPlumSex() != null) {
                String genderCode = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(plumberMaster.getPlumSex(), organisation).getLookUpCode();
                plumDto.setPlumGender(genderCode);
            }
            plumDto.setPlumberFName(plumberMaster.getPlumFname());
            plumDto.setApplicantTitle(plumberMaster.getApplicantTitle());
            plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
            plumDto.setPlumberMName(plumberMaster.getPlumMname());
            plumDto.setPlumberLName(plumberMaster.getPlumLname());
            plumDto.setPlumberId(plumberMaster.getPlumId());
            plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
            plumDto.setEmailId(plumberMaster.getEmailId());
            plumDto.setPanNum(plumberMaster.getPanNumber());
            // plumDto.setPlumSex(plumberMaster.getPlumSex());

            plumDto.setAadharNo(plumberMaster.getAadharNo());
            //plumDto.setApplicationId(plumberMaster.getApmApplicationId());
            plumDto.setPlumAddress(plumberMaster.getPlumAddress());
            plumDto.setPlumAppDate(new Date());
            plumDto.setOrgId(orgId);
            List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster,
                    orgId);
            plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);

            // Changes Done By Manish Chaurasiya
            boolean dupStatus = false;
            if (plumDto.getPlumberId() != null && orgId != null) {
              dupStatus = duplicatePlumberLicenseServiceImpl.getchecklistStatusInApplicationMaster(plumDto.getPlumberId(), orgId);
                
            //dupStatus = duplicatePlumberLicenseServiceImpl.getDuplicatePlumberLicenceApprovalStatusByApplicationIdAndServiceId(plumDto.getPlumberId(), orgId);
                plumDto.setDupStatus(dupStatus);

            }
        }
       
        }
        return plumDto;
    }
    @Override
    @Transactional(readOnly = true)
    @POST
    @Path("/getConsultantPlumberDetailsByLicenseNumber/orgId/{orgId}/licenseNumber/{licenseNumber}")
    public PlumberLicenseRequestDTO getConsultantPlumberDetailsByConsultantLicenseNumber(@PathParam("orgId") Long orgId,
            @PathParam("licenseNumber") String licenseNumber) {
        PlumberLicenseRequestDTO plumDto = null;
        Organisation organisation = new Organisation();
        organisation.setOrgid(orgId);
        Object[] consultantMas = plumberLicenseRepository.getConsultantLicenseDetail(licenseNumber);
		
          if (consultantMas == null) {
        Object[] plumberMas = plumberLicenseRepository.getLicenseDetail(licenseNumber);
        if (plumberMas != null) {
        	plumDto = new PlumberLicenseRequestDTO();
            if (plumberMas[0] != null) {
                plumDto.setPlumberId(Long.valueOf(plumberMas[0].toString()));
            }
            Object[] consultantMasByplumId =plumberLicenseRepository.getConsultantLicenseDetailByPlumId(plumDto.getPlumberId());
            if(consultantMasByplumId !=null) {
            
            if (consultantMasByplumId[1] != null) {
                plumDto.setApplicationId(Long.valueOf(consultantMasByplumId[1].toString()));
            }
            if (consultantMasByplumId[2] != null) {
                plumDto.setPlumLicFromDate((Date) consultantMasByplumId[2]);
            }
            if (consultantMasByplumId[3] != null) {

                plumDto.setPlumLicToDate((Date) consultantMasByplumId[3]);
            }
            if (consultantMasByplumId[4] != null) {

                plumDto.setPlumberLicenceNo( consultantMasByplumId[4].toString());
            }
            }
            Object[] consultantRenewalByplumId =plumberLicenseRepository.getConsultantRenewalLicenseDetailByPlumId(plumDto.getPlumberId());
            
            if(consultantRenewalByplumId !=null) {
            if (consultantRenewalByplumId[0] != null) {
                plumDto.setApplicationId(Long.valueOf(consultantRenewalByplumId[0].toString()));
            }
            if (consultantRenewalByplumId[1] != null) {
                plumDto.setPlumLicFromDate((Date) consultantRenewalByplumId[1]);
            }
            if (consultantRenewalByplumId[2] != null) {

                plumDto.setPlumLicToDate((Date) consultantRenewalByplumId[2]);
            }
            if (consultantRenewalByplumId[3] != null) {

                plumDto.setReceiptId(Long.valueOf(consultantRenewalByplumId[3].toString()));   
            }
            }
            final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(plumDto.getPlumLicToDate());
            
            /*final FinancialYear currentFinancialYear=  iFinancialYearService.getFinYrByDate(new Date());*/
            
            final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
            
            if(!finYrList.isEmpty()&&finYrList.size()==1) {
            	
            	if(finYear.getFaToDate().equals(finYrList.get(0).getFaToDate())){
            		
            		plumDto.setRenewalFlag(MainetConstants.FlagN);
            	}
            	
            	
            }
            if(finYrList.isEmpty()) {
            	plumDto.setRenewalFlag(MainetConstants.FlagN);
            }
            
           /* if(finYear.getFaToDate().equals(currentFinancialYear.getFaToDate())) {
            	plumDto.setRenewalFlag(MainetConstants.FlagN);
            	Date today = new Date(); // Fri Jun 17 14:54:28 PDT 2016
            	Calendar cal = Calendar.getInstance();
            	cal.setTime(today); // don't forget this if date is arbitrary e.g. 01-01-2014
            	int month = cal.get(Calendar.MONTH); // march and April
            	if(month==2 ||month==3) {
            		plumDto.setRenewalFlag(MainetConstants.FlagY);
            	}else {
            		plumDto.setRenewalFlag(MainetConstants.FlagN);
            	}
            }*/
            
           // final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
           
            final List<PlumberMaster> list = duplicatePlumberLicenseRepository
                    .getPlumberDetailsByPlumId(plumDto.getPlumberId(), orgId);

            if ((null != list) && !list.isEmpty()) {
                PlumberMaster plumberMaster = list.get(0);
                if (plumberMaster.getApplicantTitle() != null) {
                    String titleCode = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(plumberMaster.getApplicantTitle(), organisation)
                            .getLookUpCode();
                    plumDto.setPlumCpdTitle(titleCode);
                }
                if (plumberMaster.getPlumSex() != null) {
                    String genderCode = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(plumberMaster.getPlumSex(), organisation).getLookUpCode();
                    plumDto.setPlumGender(genderCode);
                }
                plumDto.setPlumberFName(plumberMaster.getPlumFname());
                plumDto.setApplicantTitle(plumberMaster.getApplicantTitle());
                //plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
                plumDto.setPlumberMName(plumberMaster.getPlumMname());
                plumDto.setPlumberLName(plumberMaster.getPlumLname());
                plumDto.setPlumberId(plumberMaster.getPlumId());
                plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
                plumDto.setEmailId(plumberMaster.getEmailId());
                plumDto.setPanNum(plumberMaster.getPanNumber());
                // plumDto.setPlumSex(plumberMaster.getPlumSex());

                plumDto.setAadharNo(plumberMaster.getAadharNo());
                plumDto.setApplicationId(plumberMaster.getApmApplicationId());
                plumDto.setPlumAddress(plumberMaster.getPlumAddress());
                plumDto.setPlumAppDate(new Date());
                plumDto.setOrgId(orgId);
                List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster,
                        orgId);
                plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);

               
              
            }
        }
        }
       
        if (consultantMas != null) {
        	plumDto = new PlumberLicenseRequestDTO();
            if (consultantMas[0] != null) {
                plumDto.setPlumberId(Long.valueOf(consultantMas[0].toString()));
            }
            if (consultantMas[1] != null) {
                plumDto.setApplicationId(Long.valueOf(consultantMas[1].toString()));
            }
            if (consultantMas[2] != null) {
                plumDto.setPlumLicFromDate((Date) consultantMas[2]);
            }
            if (consultantMas[3] != null) {

                plumDto.setPlumLicToDate((Date) consultantMas[3]);
            }
            if (consultantMas[4] != null) {

                plumDto.setPlumberLicenceNo( consultantMas[4].toString());
            }
            
            Object[] consultantRenewalByplumId =plumberLicenseRepository.getConsultantRenewalLicenseDetailByPlumId(plumDto.getPlumberId());
            
            if(consultantRenewalByplumId !=null) {
            
            if (consultantRenewalByplumId[0] != null) {
                plumDto.setApplicationId(Long.valueOf(consultantRenewalByplumId[0].toString()));
            }
            if (consultantRenewalByplumId[1] != null) {
                plumDto.setPlumLicFromDate((Date) consultantRenewalByplumId[1]);
            }
            if (consultantRenewalByplumId[2] != null) {

                plumDto.setPlumLicToDate((Date) consultantRenewalByplumId[2]);
            }
            if (consultantRenewalByplumId[3] != null) {

                plumDto.setReceiptId(Long.valueOf(consultantRenewalByplumId[3].toString()));   
            }
            }
           /* if (plumDto.getPlumberId() != null) {
                Object[] renewMas = plumberLicenseRepository.getRenewDetail(plumDto.getPlumberId());
                if (renewMas != null) {
                    if (renewMas[0] != null) {
                        plumDto.setPlumLicFromDate((Date) renewMas[0]);
                        plumDto.setIsRenewalDateFlag("Y");
                    }
                    if (renewMas[1] != null) {
                        plumDto.setPlumLicToDate((Date) renewMas[1]);
                    }
                    
                    if (renewMas[2] != null) {
                        plumDto.setPlumRnId(Long.valueOf(renewMas[2].toString()));;
                    }
                }
            }*/
       
        
        final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(plumDto.getPlumLicToDate());
        
       /* final FinancialYear currentFinancialYear=  iFinancialYearService.getFinYrByDate(new Date());
        
        if(finYear.getFaToDate().equals(currentFinancialYear.getFaToDate())) {
        	plumDto.setRenewalFlag(MainetConstants.FlagN);
        	Date today = new Date(); // Fri Jun 17 14:54:28 PDT 2016
        	Calendar cal = Calendar.getInstance();
        	cal.setTime(today); // don't forget this if date is arbitrary e.g. 01-01-2014
        	int month = cal.get(Calendar.MONTH); // march and April
        	if(month==2 ||month==3) {
        		plumDto.setRenewalFlag(MainetConstants.FlagY);
        	}else {
        		plumDto.setRenewalFlag(MainetConstants.FlagN);
        	}
        }*/
        final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
        
        if(!finYrList.isEmpty()&&finYrList.size()==1) {
        	
        	if(finYear.getFaToDate().equals(finYrList.get(0).getFaToDate())){
        		
        		plumDto.setRenewalFlag(MainetConstants.FlagN);
        	}
        	
        	
        }
        if(finYrList.isEmpty()) {
        	plumDto.setRenewalFlag(MainetConstants.FlagN);
        }
        
       // final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
       
        final List<PlumberMaster> list = duplicatePlumberLicenseRepository
                .getPlumberDetailsByPlumId(plumDto.getPlumberId(), orgId);

        if ((null != list) && !list.isEmpty()) {
            PlumberMaster plumberMaster = list.get(0);
            if (plumberMaster.getApplicantTitle() != null) {
                String titleCode = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(plumberMaster.getApplicantTitle(), organisation)
                        .getLookUpCode();
                plumDto.setPlumCpdTitle(titleCode);
            }
            if (plumberMaster.getPlumSex() != null) {
                String genderCode = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(plumberMaster.getPlumSex(), organisation).getLookUpCode();
                plumDto.setPlumGender(genderCode);
            }
            plumDto.setPlumberFName(plumberMaster.getPlumFname());
            plumDto.setApplicantTitle(plumberMaster.getApplicantTitle());
            //plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
            plumDto.setPlumberMName(plumberMaster.getPlumMname());
            plumDto.setPlumberLName(plumberMaster.getPlumLname());
            plumDto.setPlumberId(plumberMaster.getPlumId());
            plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
            plumDto.setEmailId(plumberMaster.getEmailId());
            plumDto.setPanNum(plumberMaster.getPanNumber());
            // plumDto.setPlumSex(plumberMaster.getPlumSex());

            plumDto.setAadharNo(plumberMaster.getAadharNo());
            plumDto.setApplicationId(plumberMaster.getApmApplicationId());
            plumDto.setPlumAddress(plumberMaster.getPlumAddress());
            plumDto.setPlumAppDate(new Date());
            plumDto.setOrgId(orgId);
            List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster,
                    orgId);
            plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);

           
          
        }
       
        }
        return plumDto;
    }
    
    
    
    @Override
    @Transactional
    public byte[] generateJasperReportPDF(PlumberLicenseRequestDTO plumDto, ByteArrayOutputStream outputStream,
            Map oParms, String fileName, final String menuURL, final String type) {
        // TODO Auto-generated method stub
        Organisation organisation = new Organisation();
        organisation.setOrgid(plumDto.getOrgId());
        //FileOutputStream fos = null;
        File someFile = null;
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        byte[] bytes = plumberLicenseRepository.generateJasperReportPDF(plumDto, outputStream, oParms, fileName);
        try {
            if (bytes.length > 1) {
                String genFilName = fileName.substring(0, fileName.length() - 6);
                final String pdfNameGenarated = Filepaths.getfilepath() + MainetConstants.PDFFOLDERNAME
                        + MainetConstants.FILE_PATH_SEPARATOR + genFilName + "_" + +plumDto.getApplicationId() + "_"
                        + Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;
                someFile = new File(pdfNameGenarated);

                Utility.writeOutputStream(someFile, bytes);

                 String serviceShortCode =  iServiceMasterService.fetchServiceShortCode(plumDto.getServiceId(), plumDto.getOrgId());
                // MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
                dto.setAppNo(plumDto.getApplicationId().toString());
                dto.setEmail(plumDto.getEmailId());
                dto.setMobnumber(plumDto.getPlumContactNo());
                dto.setLangId(Integer.parseInt(plumDto.getLangId().toString()));
                dto.setUserId(1L);
                dto.setReferenceNo(plumDto.getRefNum());
                dto.setDate(new Date());
                dto.setAppName(
                        plumDto.getPlumberFName() + "" + plumDto.getPlumberMName() + "" + plumDto.getPlumberLName());
             
                if(!serviceShortCode.equals(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL)) {
                      dto.getFilesForAttach().add(someFile);
                  }
                dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
                ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto,
                        organisation, Integer.parseInt(plumDto.getLangId().toString()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {System.out.println("inside finally block");
            /*if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }*/
        }
        return bytes;
    }

    @Override
    @Transactional(readOnly = true)
    @POST
    @Path("/getPlumberList")
    public List<PlumberLicenseRequestDTO> getAllVerifiedPlumber() {
        List<PlumberMaster> plumber = tbWtPlumberLicenseRepository.getAllVerifiedPlumber(new Date());
       
        List<PlumberLicenseRequestDTO> dtoList = new ArrayList<>(0);
        if (plumber != null && !plumber.isEmpty()) {
            plumber.forEach(mas -> {
                PlumberLicenseRequestDTO dto = new PlumberLicenseRequestDTO();
                dto.setPlumberFullName("PL NO " + mas.getPlumLicNo() + " - "
                        + (mas.getPlumFname() != null ? mas.getPlumFname() + " " : "")
                        + (mas.getPlumMname() != null ? mas.getPlumMname() + " " : "")
                        + (mas.getPlumLname() != null ? mas.getPlumLname() : ""));
                dto.setPlumberId(mas.getPlumId());
                dto.setPlumContactNo(mas.getPlumContactNo());
                dto.setEmailId(mas.getEmailId());
                dtoList.add(dto);
            });
        }
        return dtoList;

    }
    
	@Override
	public Optional<WorkflowTask> findByTaskIdAndReferenceId(Long taskId, String refId) {
		// TODO Auto-generated method stub
		  return WorkflowTaskRepository.findByTaskIdAndReferenceId(taskId, refId);
	}
	
	@Override
    @Transactional(readOnly = true)
	public List<Object[]> getPlumberLicenceDetailsForScheduler() {
	String financialYear= Utility.getCurrentFinancialYear();
	LOGGER.info("Financial Year Is:" + financialYear);
	Date[] fromAndToDate=Utility.getFromAndToDate(financialYear);
	LOGGER.info("ToDate Is:" + fromAndToDate[1]);
    return plumberLicenseRepository.getPlumberLicenceDetailsForScheduler(fromAndToDate[1]);
	}

	
	    @Override
	    @Transactional(readOnly = true)
	    @POST
	    @Path("/getPlumberDetailsByRefNumber/refNo/{refNo}/orgId/{orgId}")
	    public PlumberLicenseRequestDTO getPlumberDetailsByRefNumber(@PathParam("refNo") String refNo,
	            @PathParam("orgId") Long orgId) {
	    	
	    	PlumberMaster plumberMaster = null;
	        PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
	        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
	        Organisation organisation = new Organisation();
	        organisation.setOrgid(orgId);
	      // List<CFCAttachment> documentList = null;
	        TbCfcApplicationMstEntity cfcEntity = icfcApplicationMasterService
	                .getCFCApplicationByRefNoOrAppNo(refNo, null, orgId);
	        if (null != cfcEntity) {

	            applicantDetailDto.setGender(cfcEntity.getApmSex());
	        }
	        Long plumId = getPlumMasId(cfcEntity.getApmApplicationId());

	        Long AppId1 = getApplicationNumByPlumId(plumId);
	        applicantDetailDto.setLangId(Integer.parseInt(cfcEntity.getLangId().toString()));
	        
	        ServiceMaster serviceMst=   iServiceMasterService.getServiceMaster(cfcEntity.getTbServicesMst().getSmServiceId(), orgId);
	        if (serviceMst.getSmServiceName() != null && serviceMst.getSmServiceName().equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)) {
	            plumberMaster = new PlumberMaster();
	            final List<PlumberMaster> list = duplicatePlumberLicenseRepository.getPlumberDetailsByPlumId(plumId, orgId);
	            plumberMaster = list.get(0);
	            /*
	             * List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster, orgId);
	             * plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);
	             */
	            // plumberMaster = getPlumberDetailsByAppId(AppId1, orgId);
	        } else {
	            plumberMaster = new PlumberMaster();
	            plumberMaster = getPlumberDetailsByAppId(cfcEntity.getApmApplicationId(), orgId);
	        }
	      /*  if (plumberMaster != null) {

	            documentList = new ArrayList<>();
	            final String outputPath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER
	                    + MainetConstants.FILE_PATH_SEPARATOR + "SHOW_DOCS";
	            
	             * setFileDownLoadPath(Utility.downloadedFileUrl( plumberMaster.getPlumImagePath() +
	             * MainetConstants.FILE_PATH_SEPARATOR + plumberMaster.getPlumImage(), outputPath, null));
	             
	            documentList = iChecklistVerificationService.getDocumentUploaded(applicationId, orgId);
	        }*/

	        ApplicantDetailDTO dto = applicantDetailDto;
	        if (dto == null) {
	            dto = new ApplicantDetailDTO();
	        }
	        applicantDetailDto = initializeApplicantAddressDetail(initializeApplicationDetail(dto, cfcEntity),
	                cfcService.getApplicantsDetails(cfcEntity.getApmApplicationId()));

	        List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster, orgId);
	        plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);

	        if (applicantDetailDto.getApplicantTitle() != null) {
	            String lookUpDesc = CommonMasterUtility
	                    .getNonHierarchicalLookUpObject(applicantDetailDto.getApplicantTitle(), organisation)
	                    .getLookUpCode();
	            plumDto.setPlumCpdTitle(lookUpDesc);
	        }
	        plumDto.setPlumberFullName(
	                plumberMaster.getPlumFname() + "" + plumberMaster.getPlumMname() + plumberMaster.getPlumLname());
	        plumDto.setPlumberId(plumberMaster.getPlumId());
	        plumDto.setApplicationId(cfcEntity.getApmApplicationId());
	        plumDto.setPlumberFName(plumberMaster.getPlumFname());

	        plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
	       // plumDto.setPlumLicFromDate(null);
	        //plumDto.setPlumLicToDate(licToDate);
	        plumDto.setPlumberMName(plumberMaster.getPlumMname());
	        plumDto.setPlumberLName(plumberMaster.getPlumLname());
	        plumDto.setPlumGender(applicantDetailDto.getGender());
	        plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
	        plumDto.setEmailId(plumberMaster.getEmailId());
	        plumDto.setAadharNo(plumberMaster.getAadharNo());
	        plumDto.setBuildingName(applicantDetailDto.getBuildingName());
	        plumDto.setFlatBuildingNo(applicantDetailDto.getFloorNo());
	        plumDto.setRoadName(applicantDetailDto.getRoadName());
	        plumDto.setBlockName(applicantDetailDto.getBlockName());
	        plumDto.setAreaName(applicantDetailDto.getAreaName());
	        plumDto.setVillageTownSub(applicantDetailDto.getVillageTownSub());
	        plumDto.setPanNum(plumberMaster.getPanNumber());
	        // plumDto.setPinCode(applicantDetailDto.getPinCode());
	     //   plumDto.setAmount(amount);
	        plumDto.setPlumAppDate(new Date());
	      //  final ServiceMaster service = cfcEntity.getTbServicesMst();
	        /*
	         * if (MainetConstants.MENU.Y.equals(service.getSmScrutinyApplicableFlag())) { setScrutinyApplicable(true); }
	         */
	       // plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
			
	        return plumDto;
	    }
	    
	    @Override
	    public List<CFCAttachment> preparePreviewOfFileUpload(List<CFCAttachment> downloadDocs, List<DocumentDetailsVO> docs) {
	        if ((FileUploadUtility.getCurrent().getFileMap() != null)
	                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
	            long count = 1;
	            if(downloadDocs==null) {
	            	downloadDocs=new ArrayList<>();
	            }
	            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
	                final List<File> list = new ArrayList<>(entry.getValue());
	                for (final File file : list) {
	                    try {
	                        CFCAttachment c = new CFCAttachment();
	                        String path = StringUtility.staticStringBeforeChar(
	                                MainetConstants.FILE_PATH_SEPARATOR, file.getPath());
	                        c.setAttPath(path);
	                        c.setAttFname(file.getName());
	                        c.setClmSrNo(count);
	                    
	                        docs.stream().filter(doc -> doc.getDocumentSerialNo().equals(entry.getKey())).forEach(doc -> {
	                            c.setClmDescEngl(doc.getDoc_DESC_ENGL());
	                            c.setClmId(doc.getDocumentId());
	                            c.setClmDesc(doc.getDoc_DESC_Mar());
	                            c.setClmDescEngl(doc.getDoc_DESC_ENGL());

	                        });
	                        count++;
	                        downloadDocs.add(c);
	                    } catch (final Exception e) {
	                        LOGGER.info("Exception has been occurred in file byte to string conversions", e);
	                    }
	                }
	            }
	        }

	        return downloadDocs;
	    }
	
	    @Override
	    @Transactional
	    @POST
	    @Path("/getUnderTakingForm") 
	    public PlumberLicenseRequestDTO getUnderTakingForm(PlumberLicenseRequestDTO requestDTO) {
	    	 String fileName="";
	    	  Map oParms = new HashMap();
	    	 ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	    	 String serviceCode=iServiceMasterService.fetchServiceShortCode(requestDTO.getServiceId(), requestDTO.getOrgId());
	        if(serviceCode!=null&&serviceCode.equals(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE)) {
	        	 oParms.put("plum_id", requestDTO.getPlumberId().toString());
	        	 fileName = MainetConstants.PlumberJasperFiles.DUP_PLUM_UNDERTAKING.getColDescription();	
	        }else {
	    	 
	    	   fileName = MainetConstants.PlumberJasperFiles.PLUM_UNDERTAKING.getColDescription();
	    	   oParms.put("plumber_id", requestDTO.getPlumberId().toString());
	        }
	        
	        
	         byte[] bytes=  generateUnderTakingForm(requestDTO,outputStream, oParms, fileName);
	         requestDTO.setBytes(bytes);
	    	 return requestDTO;
	    	
	    }
	
	  private  byte[]  generateUnderTakingForm(PlumberLicenseRequestDTO requestDTO,ByteArrayOutputStream outputStream, Map oParms, String fileName) {
		  return  plumberLicenseRepository.generateJasperReportPDF(requestDTO, outputStream, oParms, fileName);
		   
	  }
	  
	  
	
	       
	    @Transactional
	    @Override
	    public boolean updatePlumberDetail(PlumberLicenseRequestDTO plumDto) {
	        // TODO Auto-generated method stub
	    	
		final PlumberMaster entity = new PlumberMaster();
		entity.setPlumSex(plumDto.getPlumSex());
		entity.setPlumFname(plumDto.getPlumberFName());
		entity.setPlumMname(plumDto.getPlumberMName());
		entity.setPlumLname(plumDto.getPlumberLName());
		entity.setPlumContactNo(plumDto.getPlumContactNo());
		// entity.setPlumAddress(plumDto.plumberplumAddress);
		entity.setPanNumber(plumDto.getPanNum());
		entity.setCreatedDate(new Date());
		entity.setEmailId(plumDto.getEmailId());
		entity.setAadharNo(plumDto.getAadharNo());
		entity.setPlumId(plumDto.getPlumberId());

		TbPlumberQualification plumberQualification = null;
		final List<TbPlumberQualification> plumberQualificationsList = new ArrayList<>();
		for (final PlumberQualificationDTO qualification : plumDto.getPlumberQualificationDTOList()) {
			plumberQualification = new TbPlumberQualification();
			plumberQualification.setPlumQualification(qualification.getPlumQualification());
			plumberQualification.setPlumCollegeName(qualification.getPlumCollegeName());
			plumberQualification.setPlumCollegeAddress(qualification.getPlumCollegeAddress());
			plumberQualification.setPlumPassYear(qualification.getPlumPassYear());
			plumberQualification.setPlumUniversityName(qualification.getPlumUniversityName());
			plumberQualification.setPlumPercentGrade(qualification.getPlumPercentGrade());
			plumberQualification.setUpdatedDate(new Date());
			plumberQualification.setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
			if (qualification.getPlumQualId() != 0) {
				plumberQualification.setPlumQualId(qualification.getPlumQualId());
			}
			// plumberQualification.setCreatedDate(new Date());
			
			// plumberQualification.setUserId(requestDTO.getUserId());
			// plumberQualification.setLangId( (long) requestDTO.getLangId());
			plumberQualification.setOrgId(plumDto.getOrgId());
			plumberQualification.setLgIpMac(plumDto.getLgIpMac());
			// plumberQualification.setLmodDate(requestDTO.getPlumAppDate());
			
			plumberQualification.setIsDeleted(PrefixConstants.NewWaterServiceConstants.NO);
			
			
			if (qualification.getPlumQualId() != 0) {
				qualification.setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
				qualification.setUpdatedDate(new Date());
				plumberLicenseRepository.updatePlumberEducationalDetail(qualification);
			} else {
				plumberQualification.setPlumId(entity);
				plumberQualification.setCreatedDate(new Date());
				plumberQualification.setCreatedBy(UserSession.getCurrent().getEmployee().getEmpId());
				plumberQualificationsList.add(plumberQualification);
			}
		}
		if(plumberQualificationsList !=null) {
		TbWtPlumberQualificationRepository.save(plumberQualificationsList);
		}
		return plumberLicenseRepository.updatePlumberDetail(plumDto);

	}
	    
	    @Transactional
        @Override
        public boolean updatePlumberRenewalDetail(PlumberLicenseRequestDTO plumDto) {
            // TODO Auto-generated method stub
            return plumberLicenseRepository.updatePlumberRenewalDetail(plumDto);

        }
	  
	    @Override
	    @POST
	    @Path("/saveconsultantlicense")
	    public PlumberLicenseResponseDTO saveConsultantLicenseDetails(@RequestBody final PlumberLicenseRequestDTO requestDTO) {
	        Organisation org = new Organisation();
	        PlumberLicenseRequestDTO plumDto = saveConsultantLicenseAndAttachFile(requestDTO);
	        org.setOrgid(plumDto.getOrgId());
	        final PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
	        responseDTO.setStatus(MainetConstants.Req_Status.SUCCESS);
	        responseDTO.setApplicationId(plumDto.getApplicationId());

	        if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(responseDTO.getStatus())) { // free
	            initiateWorkFlowForFreeService(plumDto);
	        }
	        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	        String fileName = MainetConstants.PlumberJasperFiles.CONS_NEW_APP.getColDescription();
	        // String jrxmlName =
	        // MainetConstants.PlumberJasperFiles.PLUM_SUB_APP_REPORT.getColDescription();
	        String menuURL = MainetConstants.URLBasedOnShortCode.PLC.getUrl();
	        String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED;
	        final String jrxmlFileLocation = Filepaths.getfilepath() + "jasperReport" + MainetConstants.FILE_PATH_SEPARATOR;

	        Map oParms = new HashMap();
	        oParms.put("plumber_id", plumDto.getPlumberId().toString());
	        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
	        oParms.put("apm_application_id", plumDto.getApplicationId().toString());
	        generateJasperReportPDF(plumDto, outputStream, oParms, fileName, menuURL, type);

	        /*
	         * sendSMSandEMail(plumDto, plumDto.getApplicationId(), null, MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, org);
	         */
	        return responseDTO;
	    }
		
		
		
		
		
		
		
		
		
		
	 @Override
	    @Transactional
	    public PlumberLicenseRequestDTO saveConsultantLicenseAndAttachFile(PlumberLicenseRequestDTO requestDTO) {
	        final RequestDTO applicantDetailDTO = new RequestDTO();
	        if(requestDTO.getApplicantTitle() !=null) {
	        applicantDetailDTO.setTitleId(requestDTO.getApplicantTitle());
	        }
	        if(requestDTO.getPlumberFName()!=null) {
	        applicantDetailDTO.setfName(requestDTO.getPlumberFName());
	        }
	        if(requestDTO.getPlumberMName() !=null) {
	        applicantDetailDTO.setmName(requestDTO.getPlumberMName());
	        }
	        if(requestDTO.getPlumberLName()!=null) {
	        applicantDetailDTO.setlName(requestDTO.getPlumberLName());
	        }
	        if(requestDTO.getPlumContactNo() !=null) {
	        applicantDetailDTO.setMobileNo(requestDTO.getPlumContactNo());
	        }
	        if(requestDTO.getEmailId() !=null) {
	        applicantDetailDTO.setEmail(requestDTO.getEmailId());
	        }
	        
	        if(requestDTO.getFlatBuildingNo() !=null) {
	        applicantDetailDTO.setFlatBuildingNo(requestDTO.getFlatBuildingNo());
	        }
	        
	        if(requestDTO.getBlockName() != null) {
	         applicantDetailDTO.setBlockName(requestDTO.getBlockName());
	        }
	        if(requestDTO.getVillageTownSub() !=null) {
	        applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
	        }
	        if(requestDTO.getPinCode() !=null) {
	         applicantDetailDTO.setPincodeNo(requestDTO.getPinCode());
	        }
	        if(requestDTO.getServiceId() !=null) {
	        applicantDetailDTO.setServiceId(requestDTO.getServiceId());
	        }
	        if(requestDTO.getDeptId() !=null) {
	        applicantDetailDTO.setDeptId(requestDTO.getDeptId());
	        }
	        if(requestDTO.getUserId() !=null) {
	        applicantDetailDTO.setUserId(requestDTO.getUserId());
	        }
	        if(requestDTO.getOrgId() !=null) {
	        applicantDetailDTO.setOrgId(requestDTO.getOrgId());
	        }
	        if(requestDTO.getLangId() !=null) {
	        	applicantDetailDTO.setLangId((long) requestDTO.getLangId());
	        }
	        
	        applicantDetailDTO.setPayStatus(MainetConstants.FlagF);
	        if(requestDTO.getBuildingName() !=null) {
	        applicantDetailDTO.setBldgName(requestDTO.getBuildingName());
	        }
	        // applicantDetailDTO.setBplNo(requestDTO.getApplicant().getBplNo());
	       
	        final Organisation organisation = new Organisation();
	        organisation.setOrgid(requestDTO.getOrgId());
	        if(requestDTO.getPlumSex() != null) {
	        final LookUp lookUp = CommonMasterUtility.getNonHierarchicalLookUpObject(Long.valueOf(requestDTO.getPlumSex()),
	                organisation);
	        
	        applicantDetailDTO.setGender(lookUp.getLookUpCode());
	        }
	        // applicantDetailDTO.setCityName(requestDTO.getVillageTownSub());
	        // applicantDetailDTO.setBlockName(requestDTO.getApplicant().getBlockName());
	        if ((null != requestDTO.getAadharNo()) && !MainetConstants.BLANK.equals(requestDTO.getAadharNo())) {
	            final String aadhar = requestDTO.getAadharNo().replaceAll("\\s+", MainetConstants.BLANK);
	            final Long aadhaarNo = Long.parseLong(aadhar);
	            applicantDetailDTO.setUid(aadhaarNo);
	        }
	        
	        final Long SeqNo = seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.MODULE,
	                MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.TABLE, MainetConstants.PlumberLicense.TB_CFC_APPLICATION_MST_TABLE.COLUMN,
	                requestDTO.getOrgId(), MainetConstants.RECEIPT_MASTER.Reset_Type, null);
	        
	        SimpleDateFormat formatter = new SimpleDateFormat("ddMMyyyy");
	        String strDate= formatter.format(new Date());
	        final String refNo = MainetConstants.HE+MainetConstants.WINDOWS_SLASH+MainetConstants.CONS+MainetConstants.WINDOWS_SLASH+SeqNo+MainetConstants.WINDOWS_SLASH+strDate;
	        /*
	         * if (null != requestDTO.getApplicant().getDwzid1()) {
	         * applicantDetailDTO.setWardNo(requestDTO.getApplicant().getDwzid1()); } if (null !=
	         * requestDTO.getApplicant().getDwzid2()) { applicantDetailDTO.setZoneNo(requestDTO.getApplicant().getDwzid2()); } if
	         * (null != requestDTO.getApplicant().getDwzid3()) {
	         * applicantDetailDTO.setBlockNo(String.valueOf(requestDTO.getApplicant(). getDwzid3())); }
	         */
	        applicantDetailDTO.setReferenceId(refNo);
	        requestDTO.setRefNum(refNo);
	        String plumAddress = requestDTO.getAreaName() + MainetConstants.operator.COMMA+ requestDTO.getBuildingName() +MainetConstants.operator.COMMA +requestDTO.getFlatBuildingNo()
	                + MainetConstants.operator.COMMA + requestDTO.getBlockName() + MainetConstants.operator.COMMA
	                + requestDTO.getVillageTownSub() + MainetConstants.operator.COMMA + requestDTO.getPinCode();
	        applicantDetailDTO.setAreaName(plumAddress);
	        final Long applicationId = applicationService.createApplication(applicantDetailDTO);

	        requestDTO.setApplicationId(applicationId);
	        
	        final ConsultantMaster entity= new ConsultantMaster();
	        
	        entity.setPlumId(requestDTO.getPlumberId());
	        entity.setLgIpMac(requestDTO.getLgIpMac());
	        entity.setOrgid(requestDTO.getOrgId());
	        entity.setApmApplicationId(applicationId);
	        entity.setCreatedDate(new Date());
	        entity.setIsdeleted(PrefixConstants.NewWaterServiceConstants.NO);
	      //  final PlumberMaster entity = new PlumberMaster();
	        /*entity.setPlumSex(requestDTO.getPlumSex());
	        entity.setPlumFname(requestDTO.getPlumberFName());
	        entity.setPlumMname(requestDTO.getPlumberMName());
	        entity.setPlumLname(requestDTO.getPlumberLName());
	        entity.setPlumContactNo(requestDTO.getPlumContactNo());
	        entity.setPlumAddress(plumAddress);
	        entity.setPanNumber(requestDTO.getPanNum());
	        entity.setCreatedDate(new Date());
	        entity.setEmailId(requestDTO.getEmailId());
	        entity.setAadharNo(requestDTO.getAadharNo());
	        entity.setApplicantTitle(requestDTO.getApplicantTitle());*/
	        // entity.setLangId(requestDTO.getLangId());
	        
	        // entity.setLmoddate(requestDTO.getPlumAppDate());
	        
	        // entity.setUserId(requestDTO.getUserId());
	        
	        final StringBuilder builder = new StringBuilder();
	        builder.append(requestDTO.getOrgId()).append(MainetConstants.DOUBLE_BACK_SLACE).append("Consultant_Photo")
	                .append(MainetConstants.DOUBLE_BACK_SLACE).append(Utility.getTimestamp());
	        final String dirPath = builder.toString();
	        entity.setConsImagePath(dirPath);
	      /*  entity.setPlumImagePath(dirPath);
	        entity.setPlumAppDate(new Date());
	        entity.setPlumImage(requestDTO.getPlumberImage());*/
	        
	       
	        final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
	        documentDetailsVO.setDocumentByteCode(requestDTO.getImageByteCode());
	        final String fileNetPath = messageSource.getMessage("upload.physicalPath", new Object[] {}, StringUtils.EMPTY,
	                Locale.ENGLISH);
	        if(requestDTO.getImageByteCode() !=null) {
	        fileUploadService.convertAndSaveFile(documentDetailsVO, fileNetPath, dirPath, requestDTO.getPlumberImage());
	        }
	        final ConsultantMaster consultantMaster = tbWtConsultantMasterRepository.save(entity);
	        Long plumberId = null;
	       /* if (null != consultantMaster) {
	            plumberId = plumberMaster.getPlumId();
	            requestDTO.setPlumberId(plumberId);
	        }*/
	       /* TbPlumberQualification plumberQualification = null;
	        final List<TbPlumberQualification> plumberQualificationsList = new ArrayList<>();
	        for (final PlumberQualificationDTO qualification : requestDTO.getPlumberQualificationDTOList()) {
	            plumberQualification = new TbPlumberQualification();
	            plumberQualification.setPlumQualification(qualification.getPlumQualification());
	            plumberQualification.setPlumCollegeName(qualification.getPlumCollegeName());
	            plumberQualification.setPlumCollegeAddress(qualification.getPlumCollegeAddress());
	            plumberQualification.setPlumPassYear(qualification.getPlumPassYear());
	            plumberQualification.setPlumUniversityName(qualification.getPlumUniversityName());
	            plumberQualification.setPlumPercentGrade(qualification.getPlumPercentGrade());
	            plumberQualification.setCreatedDate(new Date());
	            plumberQualification.setPlumId(entity);
	            // plumberQualification.setUserId(requestDTO.getUserId());
	            // plumberQualification.setLangId( (long) requestDTO.getLangId());
	            plumberQualification.setOrgId(requestDTO.getOrgId());
	            plumberQualification.setLgIpMac(requestDTO.getLgIpMac());
	            // plumberQualification.setLmodDate(requestDTO.getPlumAppDate());
	            // plumberQualification.setPlumId(plumberId);
	            plumberQualification.setIsDeleted(PrefixConstants.NewWaterServiceConstants.NO);
	            plumberQualificationsList.add(plumberQualification);
	        }*/
	        // plumberLicenseRepository.savePlumberLicenseAcademicDetails(plumberQualificationsList);
	     /*   TbWtPlumberQualificationRepository.save(plumberQualificationsList);*/
	        applicantDetailDTO.setApplicationId(applicationId);

	        if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {

	            fileUploadService.doFileUpload(requestDTO.getDocumentList(), applicantDetailDTO);
	        }
	        return requestDTO;
	    }
	    
		
		
		
		
		
		 @Override
	    @Transactional
	    public boolean executeWfActionConsultant(WorkflowTaskAction wfAction, String eventName, Long serviceId) {
	        // TODO Auto-generated method stub
	        boolean retVal = false;
	        WorkflowTaskActionResponse response = null;
	        if (eventName.equals(MainetConstants.CONS_AUTH_LEVEL)
	                || eventName.equals(MainetConstants.CONS_AUTH_RENEW_LEVEL)) {
	            if (wfAction.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
	                plumberLicenseRepository.updateAuthStatus("A", wfAction.getEmpId(), new Date(),
	                        wfAction.getApplicationId(), wfAction.getOrgId());
	            }
	        } else if (wfAction.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
	            plumberLicenseRepository.updateAuthStatus("R", wfAction.getEmpId(), new Date(), wfAction.getApplicationId(),
	                    wfAction.getOrgId());
	        }
	        try {
	            response = executeWorkflowAction(wfAction, serviceId);
	            retVal = true;
	        } catch (Exception ex) {
	            LOGGER.info("Exception occurred during workflow action execution ", ex);
	            retVal = false;
	        }

	        return retVal;
	    }
		
		
		
		 @Override
	    public PlumberLicenseRequestDTO consultantPopulateApplicationData(Long applicationId, Long orgId, int langId,
	            String serviceName, Long serviceId, double amount, Date licFromDate, Date licToDate) {
	        // TODO Auto-generated method stub
	        PlumberMaster plumberMaster = null;
	        PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
	        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
	        Organisation organisation = new Organisation();
	        
	        organisation.setOrgid(orgId);
	  
	        TbCfcApplicationMstEntity cfcEntity = icfcApplicationMasterService
	                .getCFCApplicationByApplicationId(applicationId, orgId);
	        if ( cfcEntity.getApmSex() != null) {

	            applicantDetailDto.setGender(cfcEntity.getApmSex());
	        }
	        Long plumId = getConsultantPlumMasId(applicationId);
	        
	        plumberMaster = new PlumberMaster();
	        final List<PlumberMaster> list = duplicatePlumberLicenseRepository.getPlumberDetailsByPlumId(plumId, orgId);
	        plumberMaster = list.get(0);
	       //Long plumId = getPlumMasId(applicationId);

	       
	        	
	        	// PlumberMaster plumberMaster = plumberLicenseRepository.fetchPlumberByPlumberId(plumId);
	       //     plumberMaster = new PlumberMaster();
	         //   plumberMaster = getPlumberDetailsByAppId(applicationId, orgId);
	       

	        ApplicantDetailDTO dto = applicantDetailDto;
	        if (dto == null) {
	            dto = new ApplicantDetailDTO();
	        }
	        applicantDetailDto = initializeApplicantAddressDetail(initializeApplicationDetail(dto, cfcEntity),
	                cfcService.getApplicantsDetails(applicationId));

	        List<PlumberQualificationDTO> plumberQualificationDTOs = getPlumberQualificationDetails(plumberMaster, orgId);
	        plumDto.setPlumberQualificationDTOList(plumberQualificationDTOs);

	        if (applicantDetailDto.getApplicantTitle() != null) {
	            String lookUpDesc = CommonMasterUtility
	                    .getNonHierarchicalLookUpObject(applicantDetailDto.getApplicantTitle(), organisation)
	                    .getLookUpCode();
	            plumDto.setPlumCpdTitle(lookUpDesc);
	        }
	        plumDto.setPlumberFullName(
	                plumberMaster.getPlumFname() + "" + plumberMaster.getPlumMname() + plumberMaster.getPlumLname());
	        plumDto.setPlumberId(plumberMaster.getPlumId());
	        plumDto.setApplicationId(applicationId);
	        plumDto.setPlumberFName(plumberMaster.getPlumFname());

	        plumDto.setPlumberLicenceNo(plumberMaster.getPlumLicNo());
	        plumDto.setPlumLicFromDate(licFromDate);
	        plumDto.setPlumLicToDate(licToDate);
	        plumDto.setPlumberMName(plumberMaster.getPlumMname());
	        plumDto.setPlumberLName(plumberMaster.getPlumLname());
	        plumDto.setPlumGender(applicantDetailDto.getGender());
	        plumDto.setPlumContactNo(plumberMaster.getPlumContactNo());
	        plumDto.setEmailId(plumberMaster.getEmailId());
	        plumDto.setAadharNo(plumberMaster.getAadharNo());
	        plumDto.setBuildingName(applicantDetailDto.getBuildingName());
	        plumDto.setFlatBuildingNo(applicantDetailDto.getFloorNo());
	        plumDto.setRoadName(applicantDetailDto.getRoadName());
	        plumDto.setBlockName(applicantDetailDto.getBlockName());
	        plumDto.setAreaName(applicantDetailDto.getAreaName());
	        plumDto.setVillageTownSub(applicantDetailDto.getVillageTownSub());
	        plumDto.setPanNum(plumberMaster.getPanNumber());
	       
	        plumDto.setAmount(amount);
	        plumDto.setPlumAppDate(new Date());
	        
	        plumDto.setPlumAddress(plumberMaster.getPlumAddress());
	      
	        plumDto.setUploadedDocumentList(iChecklistVerificationService.getUploadedDocumentByDocumentStatus(applicationId, MainetConstants.Y_FLAG,orgId));
	        
	        return plumDto;
	    }
		 
		 @SuppressWarnings({ "unchecked", "rawtypes" })
		    @Override
		    public String printHearingNotice(HearingNoticeDTO hearingNoticeData) {
		        List<HearingNoticeDTO> dtoList =new ArrayList<>();
		    
		        dtoList.add(hearingNoticeData);
		        String fileName = null;
		        String type = null;
		        
		            fileName=MainetConstants.DuplicateReceiptFiles.HEARING_NOTICE_REPORT.getColDescription();
		            type=MainetConstants.ReceivableDemandEntry.IDN;
		        
		        Map oParms = new HashMap();
		        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME+ MainetConstants.WINDOWS_SLASH;
		        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.WINDOWS_SLASH;
		        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		        oParms.put("sReportSourcePath", jrxmlFileLocation);
		        oParms.put("imgPath", imgPath);                 
		        return receivableDemadEntryService.generateJasperReportPDF(type, outputStream, oParms, fileName, dtoList);
		    }
		 
		    @Override
		    @Transactional
		    public NoticesDTO saveNotices(NoticesDTO noticesDTO) {
		    	
		      final Long SeqNo = seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.TB_WT_NOTICES.MODULE,
		                MainetConstants.PlumberLicense.TB_WT_NOTICES.TABLE, MainetConstants.PlumberLicense.TB_WT_NOTICES.COLUMN,
		                1l, MainetConstants.RECEIPT_MASTER.Reset_Type, null);
		        
		        SimpleDateFormat formatter = new SimpleDateFormat("ddMMyyyy");
		        String strDate= formatter.format(new Date());
		      
		        final String noticesNO = MainetConstants.Designation_Code.AEWW+MainetConstants.WINDOWS_SLASH+noticesDTO.getLocNameEng()+MainetConstants.WINDOWS_SLASH+noticesDTO.getFlag()+MainetConstants.WINDOWS_SLASH+SeqNo+MainetConstants.WINDOWS_SLASH+strDate;
		       
		        noticesDTO.setNoticeNo(noticesNO);
		        final NoticesMaster entity= new NoticesMaster();
		        
		        BeanUtils.copyProperties(noticesDTO, entity);
				
		        entity.setCreatedDate(new Date());
		       /* entity.setPlumId(requestDTO.getPlumberId());
		        entity.setLgIpMac(requestDTO.getLgIpMac());
		        entity.setOrgid(requestDTO.getOrgId());
		        entity.setApmApplicationId(applicationId);
		        entity.setCreatedDate(new Date());
		        entity.setIsdeleted(PrefixConstants.NewWaterServiceConstants.NO);*/
		        final NoticesMaster noticesMaster = tbWtNoticesRepository.save(entity);
		      
		      
		     
		        return noticesDTO;
		    }
		    
		    @Override
		    @Transactional
		    public  void updateNoticesReminder(NoticesDTO noticesDTO) {
		    	noticesDTO.setUpdatedDate(new Date());
		    	tbWtNoticesRepository.updateNoticeReminder(noticesDTO.getReminderLetter1(),noticesDTO.getUpdatedBy(),noticesDTO.getUpdatedDate(),noticesDTO.getNoticeNo());
		    }
		    
		    
		    @Override
		    @Transactional
		    public boolean saveAuditReceipt(AuditReceiptDTO auditReceiptDTO) {
		    	
		  
		        final AuditReceiptMaster entity= new AuditReceiptMaster();
		        
		        BeanUtils.copyProperties(auditReceiptDTO, entity);
		        
		    /*    if(auditReceiptDTO.getRevAuditorChangeTime() == null && ( auditReceiptDTO.getRevAuditorID() != null && !auditReceiptDTO.getRevAuditorID().isEmpty())) {
		        	
		        	entity.setRevAuditorChangeTime(new Date());
		        }
                if(auditReceiptDTO.getMcaAuditorChangeTime() == null && (auditReceiptDTO.getMcaAuditorID() != null && !auditReceiptDTO.getMcaAuditorID().isEmpty())) {
		        	
		        	entity.setMcaAuditorChangeTime(new Date());
		        }
                
               if(auditReceiptDTO.getCagAuditorChangeTime() == null && ( auditReceiptDTO.getCagAuditorID() != null && !auditReceiptDTO.getCagAuditorID().isEmpty())) {
		        	
		        	entity.setCagAuditorChangeTime(new Date());
		        }*/
		        
		        if(auditReceiptDTO.getSaveDecisionFlag().equalsIgnoreCase("X")) {
		        	entity.setRevAuditorChangeTime(new Date());
		        }
		        
		        if(auditReceiptDTO.getSaveDecisionFlag().equalsIgnoreCase("Y")) {
		        	entity.setMcaAuditorChangeTime(new Date());
		        }
		        if(auditReceiptDTO.getSaveDecisionFlag().equalsIgnoreCase("Z")) {
		        	entity.setCagAuditorChangeTime(new Date());
		        }
				
		        entity.setCreatedDate(new Date());
		        
		        final AuditReceiptMaster auditReceiptMaster = tbWtAuditReceiptRepository.save(entity);
		        return true;
		    }
		    
		    @Override
		    @Transactional(readOnly = true)
			public void getAllAuditReceiptData(AuditReceiptDTO auditReceiptDTO) {
		    	//AuditReceiptDTO dto = new AuditReceiptDTO();
		    	auditReceiptDTO.setAuditRevFlag("N");
		    	auditReceiptDTO.setAuditMcaFlag("N");
		    	auditReceiptDTO.setAuditCagFlag("N");
		    	auditReceiptDTO.setAuditRecieptSubmitFlag("N");
				List<AuditReceiptMaster> list = tbWtAuditReceiptRepository.getAuditReceiptByReceiptId(auditReceiptDTO.getRmRcptid());
				if (list != null && !list.isEmpty()) {
					for(AuditReceiptMaster auditlist:list) {
						if(auditlist.getRevAuditorID() !=null && !auditlist.getRevAuditorID().isEmpty()) {
							auditReceiptDTO.setRevAudit(auditlist.getRevAudit());
							auditReceiptDTO.setRevAuditorID(auditlist.getRevAuditorID());
							auditReceiptDTO.setRevAuditorComments(auditlist.getRevAuditorComments());
							SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
					        String revAuditDate= formatter.format(auditlist.getRevAuditorChangeTime());
					        auditReceiptDTO.setRevAuditorDisplayDate(revAuditDate);
							auditReceiptDTO.setRevAuditorChangeTime(auditlist.getRevAuditorChangeTime());
							auditReceiptDTO.setAuditRevFlag("R");
						}
						if(auditlist.getMcaAuditorID() !=null && !auditlist.getMcaAuditorID().isEmpty()) {
							auditReceiptDTO.setMcaAudit(auditlist.getMcaAudit());
							auditReceiptDTO.setMcaAuditorID(auditlist.getMcaAuditorID());
							auditReceiptDTO.setMcaAuditorComments(auditlist.getMcaAuditorComments());
							SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
					        String mcaAuditDate= formatter.format(auditlist.getMcaAuditorChangeTime());
					        auditReceiptDTO.setMcaAuditorDisplayDate(mcaAuditDate);
							auditReceiptDTO.setMcaAuditorChangeTime(auditlist.getMcaAuditorChangeTime());
							auditReceiptDTO.setAuditMcaFlag("M");
						}
						if(auditlist.getCagAuditorID() !=null && !auditlist.getCagAuditorID().isEmpty()) {
							auditReceiptDTO.setCagAudit(auditlist.getCagAudit());
							auditReceiptDTO.setCagAuditorID(auditlist.getCagAuditorID());
							auditReceiptDTO.setCagAuditorComments(auditlist.getCagAuditorComments());
							SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
					        String cagAuditDate= formatter.format(auditlist.getCagAuditorChangeTime());
					        auditReceiptDTO.setCagAuditorDisplayDate(cagAuditDate);
							auditReceiptDTO.setCagAuditorChangeTime(auditlist.getCagAuditorChangeTime());
							auditReceiptDTO.setAuditCagFlag("C");
						}
						
						if((auditlist.getRevAuditorID() !=null && !auditlist.getRevAuditorID().isEmpty()) && (auditlist.getMcaAuditorID() !=null && !auditlist.getMcaAuditorID().isEmpty()) && (auditlist.getCagAuditorID() !=null && !auditlist.getCagAuditorID().isEmpty())) {
							auditReceiptDTO.setAuditRecieptSubmitFlag("Y");
							
						}
						
					}
					
					
				}
				//return dto;
			}
		 
		 
		 
}
	    
	   

