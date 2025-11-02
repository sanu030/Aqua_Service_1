package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.crypto.IllegalBlockSizeException;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.net.ssl.SSLContext;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContexts;
import org.apache.http.ssl.TrustStrategy;
import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.cfc.challan.dto.ChallanRegenerateDTO;
import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.scrutiny.dto.ScrutinyLableValueDTO;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.domain.TbTaxMasEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.TbBillDet;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.mapper.TbCfcApplicationMstServiceMapper;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.repository.ReceivableDemandEntryRepository;
import com.abm.mainet.common.service.AbstractService;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.EncryptionAndDecryption;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dao.WaterDisconnectionRepository;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.AdditionalOwnerInfo;
import com.abm.mainet.water.domain.CsmrInfoHistEntity;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbKLinkCcn;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWTCsmrInfoEditEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCcnLinkInfo;
import com.abm.mainet.water.domain.TbWtCcnStatusQuotaInfo;
import com.abm.mainet.water.domain.TbWtCsmrAddEditEntity;
import com.abm.mainet.water.domain.TbWtCsmrAddEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtCsmrRoadTypes;
import com.abm.mainet.water.domain.TbWtCustomSmsEmailSendEntity;
import com.abm.mainet.water.domain.TbWtMyBMC24X7Entity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.MeterStatusDetailsDto;
import com.abm.mainet.water.dto.NewConnectionRegistrationFromMobile;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.RoadTypeDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbWtCcnLinkInfoDTO;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbprintChallanDTO;
import com.abm.mainet.water.dto.WaterBillPrintingDTO;
import com.abm.mainet.water.dto.WtOldCcnAddressDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.repository.BillMasterJpaRepository;
import com.abm.mainet.water.repository.CcnMasterEditRepository;
import com.abm.mainet.water.repository.ChangeOfUsageRepository;
import com.abm.mainet.water.repository.ForfeitureAdjustmentRepository;
import com.abm.mainet.water.repository.TbMeterMasJpaRepository;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.repository.TbWtCsmrInfoRepository;
import com.abm.mainet.water.repository.TbWtMyBMC24X7AppRepository;
import com.abm.mainet.water.repository.TbWtPlumberLicenseRepository;
import com.abm.mainet.water.utility.WaterCommonUtility;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.swagger.annotations.Api;
import sun.misc.BASE64Decoder;

/**
 * @author deepika.pimpale
 *
 */
@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.NewWaterConnectionService")
@Api(value = "/waterconnectionservice")
@Path("/waterconnectionservice")
public class NewWaterConnectionServiceImpl extends AbstractService implements NewWaterConnectionService {

    @Resource
    private NewWaterRepository waterRepository;

    @Resource
    private TbWtCsmrInfoRepository waterServiceRepository;

    @Resource
    private WaterServiceMapper waterServiceMapper;

    @Resource
    private TbCfcApplicationMstServiceMapper cfcServiceMapper;

    @Resource
    private IFileUploadService fileUploadService;

    @Resource
    private ApplicationService applicationService;

    @Resource
    private CommonService commonService;

    @Autowired
    private ICFCApplicationMasterService cfcService;

    @Autowired
    private NewWaterRepository newWaterRepository;
    
    @Autowired
        private HelpDeskRepository helpDeskRepository;
    
    @Autowired
    private ReceivableDemandEntryRepository suppBillRepository;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Resource
    private TbWtBillScheduleService tbWtBillScheduleService;

    @Resource
    private TbWtBillMasService tbWtBillMasService;

    @Resource
    private BillMasterService billMasterService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Resource
    private AuditService auditService;
    
    @Autowired
    private PlumberLicenseService plumberLicenseService;

    @Resource
    private WaterDisconnectionRepository disconnectionRepository;

    @Resource
    private ChangeOfUsageRepository changeOfUsageRepository;

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;

    // added for BRMS changes, can be moved later.

    @Resource
    private ServiceMasterService serviceMasterService;
    
    @Resource
    private DepartmentService departmentService;

    @Resource
    private TbTaxMasService taxMasService;
    
    @Autowired
    private TbWtPlumberLicenseRepository plumberRepository;

    @Resource
    private MeterDetailEntryService meterDetailsService;

    @Resource
    private BillMasterCommonService billMasterCommonService;

    @Resource
    private BillMasterJpaRepository billMasterJpaRepository;

    @Resource
    private ILocationMasService iLocationMasService;
    
    @Autowired
    private HelpDeskService helpDeskService;

    @Autowired
    private ForfeitureAdjustmentRepository forfeitureAdjustmentRepository;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Resource
    private IWorkflowExecutionService workflowExecutionService;

    @Resource
    private IWorkflowTyepResolverService iWorkflowTyepResolverService;

    @Autowired
    private PriorTo2001BillEditDetailService priorTo2001BillEditDetailService;
    
    @Autowired
    private CcnMasterEditRepository ccnMasterEditRepository;
        
        @Autowired
        private IFileUploadService fileUpload;
        
        @Autowired
        private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;
        
        @Autowired
        private IEmployeeService employeeService;
        
        @Resource
        private TbMeterMasJpaRepository meterMasRepository;
        
        @Autowired
        private TbWtMyBMC24X7AppRepository myBMC24X7AppRepository;
        
        @Autowired
    	private MeterCutOffRestorationService meterCutOffRestorationService;

    private static Logger log = Logger.getLogger(NewWaterConnectionServiceImpl.class);

    /*
     * (non-Javadoc)
     * @see
     * com.abm.mainetservice.rest.water.service.WaterConnectionService#saveWaterApplication(com.abm.mainetservice.rest.water.bean.
     * NewWaterConnectionReqDTO)
     */
    @Override
    @POST
    @Transactional
    @Path("/savewaterconnection")
    public NewWaterConnectionResponseDTO saveWaterApplication(@RequestBody final NewWaterConnectionReqDTO requestDTO) {
        NewWaterConnectionResponseDTO response = saveNewWaterConnectionApplication(requestDTO);
        if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(response.getStatus())) { // free
            initiateWorkFlowForFreeService(requestDTO);
            Organisation org = new Organisation();
            org.setOrgid(requestDTO.getOrgId());
            if (requestDTO.getUserId() != null) {
                requestDTO.getApplicantDTO().setUserId(requestDTO.getUserId());
            }
            if(requestDTO.getTenant()!=null) {
            	response.setTenant(requestDTO.getTenant());
            }
            
            String emailIds = requestDTO.getApplicantDTO().getEmailId();
            if (requestDTO.getCsmrInfo().getPlumId() != null) {
                final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(requestDTO.getCsmrInfo().getPlumId());
                if (plumber != null) {
                    if (plumber.getEmailId() != null && plumber.getEmailId() != MainetConstants.WHITE_SPACE) {
                        emailIds = emailIds + MainetConstants.operator.COMMA + plumber.getEmailId();
                    }
                }
            }
            if (requestDTO.getCsmrInfo().getAuthEmailId() != null
                    && requestDTO.getCsmrInfo().getAuthEmailId() != MainetConstants.WHITE_SPACE) {
                emailIds = emailIds + MainetConstants.operator.COMMA + requestDTO.getCsmrInfo().getAuthEmailId();
            }
            requestDTO.getApplicantDTO().setEmailId(emailIds);
            WaterCommonUtility.sendSMSandEMail(requestDTO.getApplicantDTO(), response.getApplicationNo(),
                    requestDTO.getPayAmount(), requestDTO.getServiceShortCode(),
                    org);
            preapareAndSendSmsEmail(requestDTO, org, requestDTO.getUserId(), response.getApplicationNo());
        }
        return response;
    }

    private void preapareAndSendSmsEmail(NewWaterConnectionReqDTO requestDTO, Organisation organisation, Long empId,
            Long applicationId) {

        TbWtCsmrInfoDTO csmrInfo = requestDTO.getCsmrInfo();
        if (csmrInfo.getPlumId() != null) {
            final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(csmrInfo.getPlumId());
            if (plumber != null) {
                ApplicantDetailDTO applicantDto = new ApplicantDetailDTO();
                applicantDto.setApplicantFirstName(plumber.getPlumberFName());
                applicantDto.setEmailId(plumber.getEmailId());
                applicantDto.setMobileNo(plumber.getPlumContactNo());
                applicantDto.setUserId(empId);
                applicantDto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
                WaterCommonUtility.sendSMSandEMail(applicantDto, applicationId,
                        requestDTO.getPayAmount(), requestDTO.getServiceShortCode(), organisation);
            }
        }
        if (!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getAuthName())) {
            ApplicantDetailDTO applicantDto = new ApplicantDetailDTO();
            applicantDto.setApplicantFirstName(csmrInfo.getAuthName());
            applicantDto.setEmailId(csmrInfo.getAuthEmailId());
            applicantDto.setMobileNo(csmrInfo.getAuthName());
            applicantDto.setUserId(empId);
            applicantDto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
            WaterCommonUtility.sendSMSandEMail(applicantDto, applicationId,
                    requestDTO.getPayAmount(), requestDTO.getServiceShortCode(), organisation);
        }
    }

    @Override
    @POST
    @Path("/registerConnection")
    public TbWtCsmrInfoDTO registerConnection(@RequestBody final NewConnectionRegistrationFromMobile requestDTO) {
        TbWtCsmrInfoDTO csmrDto=new TbWtCsmrInfoDTO();
        
        if(requestDTO.getImei()!=null) {
        TbWtCsmrInfoEntity entity =   newWaterRepository.fetchFamilyConnection(requestDTO.getCCN());
        BeanUtils.copyProperties(entity, csmrDto);
        }
        
        return csmrDto;
    }
    
    
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public NewWaterConnectionResponseDTO saveNewWaterConnectionApplication(final NewWaterConnectionReqDTO requestDTO) {
        final Long orgId = requestDTO.getOrgId();
        final NewWaterConnectionResponseDTO waterDTO = new NewWaterConnectionResponseDTO();
        final TbWtCsmrInfoEntity master = waterServiceMapper.mapTbKCsmrInfoDTOToTbKCsmrInfoEntity(requestDTO.getCsmrInfo());
        final ApplicantDetailDTO applicantDetailDto = requestDTO.getApplicantDTO();
        applicantDetailDto.setOrgId(orgId);
        master.setCreatedDate(new Date());
        /*
         * if ((requestDTO.getPlumberName() != null) &&
         * !requestDTO.getPlumberName().equals(MainetConstants.CommonConstants.BLANK)) { final PlumberMaster plumber =
         * waterRepository.getVerifiedPlumberId(requestDTO.getPlumberName()); if (plumber != null) {
         * master.setPlumId(plumber.getPlumId()); } }
         */
        master.setPmPropNo(requestDTO.getPropertyNo());
        if (requestDTO.isFree()) {
            requestDTO.setPayStatus("F");
        }
        if (waterDTO.getErrorList().isEmpty()) {
            try {
                final Long applicationId = applicationService.createApplication(requestDTO);
                master.setApmApplicationId(applicationId);
                waterDTO.setApplicationNo(applicationId);
                requestDTO.setApplicationId(applicationId);
                if (master.getOwnerList() != null) {
                    for (final AdditionalOwnerInfo owner : master.getOwnerList()) {
                        owner.setCsIdn(master);
                    }
                }
                TbWtCsmrAddEntity addressEntity = new TbWtCsmrAddEntity();
                BeanUtils.copyProperties(requestDTO.getCsmrInfo().getAddress(), addressEntity);
                addressEntity.setOrgId(orgId);
                addressEntity.setCreatedBy(master.getCreatedBy());
                addressEntity.setCreatedDate(master.getCreatedDate());
                addressEntity.setCsIdn(master);
                master.setAddress(addressEntity);
                master.setIsDeleted(MainetConstants.N_FLAG);
                waterServiceRepository.save(master);
                final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
                hist.setApmApplicationId(master.getApmApplicationId());
                hist.setOrgId(orgId);
                auditService.createHistory(master, hist);
                if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                    fileUploadService.doFileUpload(requestDTO.getDocumentList(), requestDTO);
                }
                waterDTO.setStatus(PrefixConstants.NewWaterServiceConstants.SUCCESS);
            } catch (final Exception ex) {
                log.error("In saving new water Connection", ex);
                waterDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);

            }
        } else {
            waterDTO.setStatus(PrefixConstants.NewWaterServiceConstants.FAIL);
        }
        return waterDTO;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public WardZoneBlockDTO getWordZoneBlockByApplicationId(final Long applicationId, final Long serviceId, final Long orgId) {
        final TbWtCsmrInfoEntity master = waterRepository.getApplicantInformationById(applicationId, orgId);

       Long deptId= departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE);
        WardZoneBlockDTO wardZoneDTO = new WardZoneBlockDTO();

        if (master != null) {           
                LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(master.getLocId(), deptId);          
                
                 if (operWZDto != null) {
                    if (operWZDto.getCodIdOperLevel1() != null) {
                        wardZoneDTO.setAreaDivision1(operWZDto.getCodIdOperLevel1());
                    }
                    if (operWZDto.getCodIdOperLevel2() != null) {
                        wardZoneDTO.setAreaDivision2(operWZDto.getCodIdOperLevel2());
                    }
                    if (operWZDto.getCodIdOperLevel3() != null) {
                        wardZoneDTO.setAreaDivision3(operWZDto.getCodIdOperLevel3());
                    }
                    if (operWZDto.getCodIdOperLevel4() != null) {
                        wardZoneDTO.setAreaDivision4(operWZDto.getCodIdOperLevel4());
                    }
                    if (operWZDto.getCodIdOperLevel5() != null) {
                        wardZoneDTO.setAreaDivision5(operWZDto.getCodIdOperLevel5());
                    }
                }
        }
        return wardZoneDTO;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.service.NewWaterConnectionService#getPlumberByPlumberNo(java.lang.Long)
     */
    @Override
    @WebMethod(exclude = true)
    public PlumberMaster getPlumberByPlumberNo(final String plumId) {
        final PlumberMaster plumberNumber = waterRepository.getVerifiedPlumberId(plumId);
        return plumberNumber;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.service.NewWaterConnectionService#getAvgConsumptionById(java.lang.Long, long)
     */
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public Long getAvgConsumptionById(final Long instId, final long orgid) {

        final Long avgConsumtion = waterRepository.getAvgConsumtionById(instId, orgid);
        return avgConsumtion;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.service.NewWaterConnectionService#getSlopeValueByRoadLength(java.lang.Long, long)
     */
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public Double getSlopeValueByRoadLength(final Long rcLength, final Organisation org) {
        final Double slopeValue = waterRepository.getSlopeValueByLength(rcLength, org);
        return slopeValue;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.service.NewWaterConnectionService#getDiameterSlab(java.lang.Double,
     * com.abm.mainetservice.web.common.entity.Organisation)
     */
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public Double getDiameterSlab(final Double diameter, final Organisation organisation) {
        final Double ccnSize = waterRepository.getDiameteSlab(diameter, organisation);
        return ccnSize;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public Map<Long, Double> getLoiCharges(final Long applicationId, final Long serviceId, final Long orgId)
            throws CloneNotSupportedException {
        Map<Long, Double> chargeMap = new HashMap<>();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        chargeMap = newWaterConnectionLOICharges(requestDTO, applicationId, orgId, serviceId);
        return chargeMap;
    }

    /**
     * @param requestDTO
     * @param orgId
     * @param applicationId
     * @param serviceId
     * @param
     * @return
     * @throws CloneNotSupportedException
     * 
     */

    private Map<Long, Double> newWaterConnectionLOICharges(final WSRequestDTO requestDTO, final long applicationId,
            final long orgId, final long serviceId) throws CloneNotSupportedException {

        final Map<Long, Double> chargeMap = new HashMap<>();
        final List<WaterRateMaster> chargeModelList = new ArrayList<>();
        List<WaterRateMaster> requiredCharges = new ArrayList<>();
        WaterRateMaster tempRate = null;
        WaterRateMaster rateMaster = null;
        WaterRateMaster dependsOnRateMaster = null;
        final Organisation org = new Organisation();
        // [START] BRMS call initialize model
        final TbKCsmrInfoMH master = null;// newWaterRepository.getApplicantInformationById(applicationId, orgId);
        requiredCharges = WaterCommonUtility.getChargesForWaterRateMaster(requestDTO, orgId,
                MainetConstants.NewWaterServiceConstants.WNC);
        for (final WaterRateMaster actualRate : requiredCharges) {
            org.setOrgid(actualRate.getOrgId());
            if (actualRate.getTaxSubCategory().equals(PrefixConstants.NewWaterServiceConstants.RDC)) {
                if (master.getRoadList() != null) {
                    for (final TbWtCsmrRoadTypes road : master.getRoadList()) {
                        if (road.getIsDeleted().equals(MainetConstants.IsDeleted.NOT_DELETE)) {
                            rateMaster = null;
                            tempRate = (WaterRateMaster) actualRate.clone();
                            dependsOnRateMaster = (WaterRateMaster) actualRate.clone();
                            rateMaster = WaterCommonUtility.populateLOINewWaterConnectionModel(tempRate, master, org);
                            setRoadDiggingCharges(rateMaster, dependsOnRateMaster, road, master, org);
                            WaterCommonUtility.setFactorSpecificData(rateMaster, dependsOnRateMaster, org);
                            chargeModelList.add(rateMaster);

                        }
                    }
                }
            } else {
                tempRate = (WaterRateMaster) actualRate.clone();
                dependsOnRateMaster = (WaterRateMaster) actualRate.clone();
                rateMaster = WaterCommonUtility.populateLOINewWaterConnectionModel(tempRate, master, org);
                setsecurityDeposit(tempRate, master);
                WaterCommonUtility.setFactorSpecificData(rateMaster, dependsOnRateMaster, org);
                chargeModelList.add(rateMaster);
            }
        }
        requestDTO.setDataModel(chargeModelList);
        final WSResponseDTO output = RestClient.callBRMS(requestDTO, ServiceEndpoints.BRMSMappingURL.WATER_SERVICE_CHARGE_URL);
        final List<?> waterRateList = RestClient.castResponse(output, WaterRateMaster.class);
        WaterRateMaster loiCharges = null;
        Double baseRate = 0d;
        double amount;
        for (final Object rate : waterRateList) {

            loiCharges = (WaterRateMaster) rate;
            baseRate = WaterCommonUtility.getRateByFactor(loiCharges.getRoadLength(), loiCharges, org);
            amount = chargeMap.containsKey(loiCharges.getTaxId()) ? chargeMap.get(loiCharges.getTaxId()) : 0;
            amount += baseRate;
            chargeMap.put(loiCharges.getTaxId(), amount);
        }
        return chargeMap;
        // [END]
    }

    /**
     * @param actualRate
     * @param master
     */
    private void setsecurityDeposit(final WaterRateMaster actualRate,
            final TbKCsmrInfoMH master) {
        actualRate
                .setConnectionSize(
                        Long.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(master.getCsCcnsize()).getLookUpCode()));
    }

    /**
     * @param tempRate
     * @param road
     * @param master
     */
    private void setRoadDiggingCharges(final WaterRateMaster tempRate, final WaterRateMaster dependsOnFactorMaster,
            final TbWtCsmrRoadTypes road, final TbKCsmrInfoMH master, final Organisation org) {
        LookUp roadLookup = null;
        if (road != null) {
            tempRate.setRoadLength(road.getCrtRoadUnits());
            roadLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(Long.valueOf(road.getCrtRoadTypes()), org);
            dependsOnFactorMaster.setRoadType(String.valueOf(roadLookup.getDescLangFirst()));
            dependsOnFactorMaster.setRoadLength(road.getCrtRoadUnits());

        }

    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.NewWaterConnectionService#getRoadListById(long)
     */
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public List<TbWtCsmrRoadTypes> getRoadListById(final TbKCsmrInfoMH master) {
        final List<TbWtCsmrRoadTypes> list = waterRepository.getRoadListById(master);
        return list;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.NewWaterConnectionService#getReconnectionRoadDiggingListByAppId(java.lang.Long,
     * java.lang.Long)
     */
    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public List<RoadTypeDTO> getReconnectionRoadDiggingListByAppId(final Long appId, final Long orgId) {

        final List<TbWtCsmrRoadTypes> list = waterRepository.getReconnectionRoadDiggingListByAppId(appId, orgId);
        final List<RoadTypeDTO> roadTypeDTOs = waterServiceMapper.mapTbWtCsmrRoadTypesEntityToRoadTypeDTO(list);

        return roadTypeDTOs;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.NewWaterConnectionService#saveReconnectionRoadDiggingDetails(java.util.List,
     * com.abm.mainetservice.web.common.bean.ScrutinyLableValueDTO)
     */
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveReconnectionRoadDiggingDetails(final List<TbWtCsmrRoadTypes> csmrRoadTypesEntity,
            final ScrutinyLableValueDTO lableValueDTO) {

        saveScrutinyValue(lableValueDTO);
        waterRepository.saveReconnectionRoadDiggingDetails(csmrRoadTypesEntity);

    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.NewWaterConnectionService#getwaterRecordsForBill(com.abm.mainetservice.water.bean.
     * TbCsmrInfoDTO)
     */
    @Override
    @WebMethod(exclude = true)
    public List<TbCsmrInfoDTO> getwaterRecordsForBill(final TbCsmrInfoDTO entity, final String contype, final Long billfrequency,
            final String finYearId) {
        final List<TbKCsmrInfoMH> entityData = waterRepository.getwaterRecordsForBill(entity, contype);
        final List<TbCsmrInfoDTO> beans = new ArrayList<>();
        TbCsmrInfoDTO dto = null;
        if ((entityData != null) && !entityData.isEmpty()) {
            for (final TbKCsmrInfoMH tbwater : entityData) {
                dto = new TbCsmrInfoDTO();
                BeanUtils.copyProperties(tbwater, dto);
                dto.setPcFlg(MainetConstants.MENU.N);
                beans.add(dto);
            }
        }
        return beans;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.NewWaterConnectionService#getViewDetailsData(com.abm.mainetservice.water.bean.
     * NewWaterConnectionReqDTO)
     */
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public NewWaterConnectionReqDTO getViewDetailsData(
            final NewWaterConnectionReqDTO requestDTO) {
        final Long orgId = requestDTO.getOrgId();
        final Long applicationId = requestDTO.getApplicationId();
        final List<AdditionalOwnerInfoDTO> tempOwnerList = new ArrayList<>();
        final TbCsmrInfoDTO csmrInfo = null;// waterCommonService.getApplicantInformationById(applicationId, orgId);
        final List<TbKLinkCcnDTO> tempLinkList = new ArrayList<>();
        for (final AdditionalOwnerInfoDTO owner : csmrInfo.getOwnerList()) {

            if (!MainetConstants.YES.equals(owner.getIsDeleted())) {
                tempOwnerList.add(owner);
            }
        }
        for (final TbKLinkCcnDTO link : csmrInfo.getLinkDetails()) {

            if (!MainetConstants.YES.equals(link.getIsDeleted())) {
                tempLinkList.add(link);
            }
        }
        requestDTO.setOwnerList(tempOwnerList);
        requestDTO.setLinkDetails(tempLinkList);
        csmrInfo.setOwnerList(null);
        csmrInfo.setLinkDetails(null);
        // requestDTO.setCsmrInfo(csmrInfo);
        final List<CFCAttachment> documentList = iChecklistVerificationService.getDocumentUploaded(applicationId, orgId);
        final List<DocumentDetailsVO> tempDocList = new ArrayList<>();
        DocumentDetailsVO document = null;
        for (final CFCAttachment doc : documentList) {
            document = new DocumentDetailsVO();
            document.setAttachmentId(doc.getAttId());
            document.setCheckkMANDATORY(doc.getClmStatus());
            document.setDoc_DESC_ENGL(doc.getClmDescEngl());
            document.setDoc_DESC_Mar(doc.getClmDesc());
            document.setDocumentName(doc.getAttFname());
            document.setUploadedDocumentPath(doc.getAttPath());
            document.setDocumentSerialNo(doc.getClmSrNo());
            tempDocList.add(document);

        }
        requestDTO.setDocumentList(tempDocList);
        final ApplicantDetailDTO appDTO = requestDTO.getApplicantDTO();
        final CFCApplicationAddressEntity cfcAddressEntity = cfcService.getApplicantsDetails(applicationId);
        appDTO.setFlatBuildingNo(cfcAddressEntity.getApaFlatBuildingNo());
        appDTO.setRoadName(cfcAddressEntity.getApaRoadnm());
        appDTO.setBuildingName(cfcAddressEntity.getApaBldgnm());
        appDTO.setBlockName(cfcAddressEntity.getApaBlockName());
        appDTO.setAreaName(cfcAddressEntity.getApaAreanm());
        appDTO.setVillageTownSub(cfcAddressEntity.getApaCityName());
        appDTO.setPinCode(String.valueOf(cfcAddressEntity.getApaPincode()));
        appDTO.setEmailId(cfcAddressEntity.getApaEmail());
        final TbCfcApplicationMstEntity cfcEntity = cfcService.getCFCApplicationByApplicationId(applicationId, orgId);
        appDTO.setApplicantFirstName(cfcEntity.getApmFname());
        appDTO.setApplicantLastName(cfcEntity.getApmLname());
        appDTO.setApplicantMiddleName(cfcEntity.getApmMname());
        appDTO.setApplicantTitle(cfcEntity.getApmTitle());
        appDTO.setDwzid1(csmrInfo.getCodDwzid1());
        appDTO.setDwzid2(csmrInfo.getCodDwzid2());
        if (csmrInfo.getCsUid() != null) {
            appDTO.setAadharNo(String.valueOf(csmrInfo.getCsUid()));
        }
        appDTO.setBplNo(csmrInfo.getBplNo());
        final Organisation org = new Organisation();
        org.setOrgid(requestDTO.getOrgId());
        final List<LookUp> lookUps = CommonMasterUtility.getLookUps(MainetConstants.GENDER, org);
        for (final LookUp lookUp : lookUps) {
            if ((cfcEntity.getApmSex() != null) && !cfcEntity.getApmSex().isEmpty()) {
                if (lookUp.getLookUpCode().equals(cfcEntity.getApmSex())) {
                    appDTO.setGender(String.valueOf(lookUp.getLookUpId()));
                    break;
                }
            }
        }
        return requestDTO;
    }

    /*
     * (non-Javadoc)
     * @see
     * com.abm.mainetservice.water.service.NewWaterConnectionService#getBillPrintingSearchDetail(com.abm.mainetservice.water.bean.
     * TbCsmrInfoDTO, java.lang.String)
     */
    @Override
    @WebMethod(exclude = true)
    public List<WaterBillPrintingDTO> getBillPrintingSearchDetail(final TbWtCsmrInfoDTO entity,
            final String conType) {
        final List<WaterBillPrintingDTO> billMas = new ArrayList<>(0);
        final List<Object[]> result = waterRepository.getBillPrintingSearchDetail(entity, conType);
        WaterBillPrintingDTO bill = null;
        if ((result != null) && !result.isEmpty()) {
            for (final Object[] obj : result) {
                bill = new WaterBillPrintingDTO();
                bill.setBmIdno(Long.valueOf(obj[0].toString()));
                bill.setCsIdn(Long.valueOf(obj[1].toString()));
                bill.getWaterMas().setCsCcn(obj[2].toString());
                if (obj[3] != null) {
                    bill.setBmNo(obj[3].toString());
                }
                if (obj[4] != null) {
                    bill.getWaterMas().setCsMeteredccn(Long.valueOf(obj[4].toString()));
                }
                if (obj[5] != null) {
                    bill.getWaterMas().setCsName(obj[5].toString());
                }
                if (obj[6] != null) {
                    bill.getWaterMas().setCsMname(obj[6].toString());
                }
                if (obj[7] != null) {
                    bill.getWaterMas().setCsLname(obj[7].toString());
                }
                billMas.add(bill);
            }
        }
        return billMas;
    }

    @Transactional
    @WebMethod(exclude = true)
    public ChallanRegenerateDTO recalculateChallanAmount(final ChallanDetailsDTO challanDetail) {
        final ChallanRegenerateDTO regenerateDto = new ChallanRegenerateDTO();
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final List<TbBillMas> entities = null;
        TbTaxMasEntity taxMas = new TbTaxMasEntity();
        final List<LookUp> taxCategory = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TAC,
                MainetConstants.NUMBERS.ONE, UserSession.getCurrent().getOrganisation());
        Long penaltyInterest = null;
        if ((taxCategory != null) && !taxCategory.isEmpty()) {
            for (final LookUp lookupid : taxCategory) {
                if (lookupid.getLookUpCode().equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                    penaltyInterest = lookupid.getLookUpId();
                    break;
                }
            }
        }
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA,
                UserSession.getCurrent().getOrganisation());
        final List<TbTaxMasEntity> taxMasEntity = tbTaxMasService.getTaxMasterByTaxCategoryId(challanDetail.getDeptId(),
                penaltyInterest, UserSession.getCurrent().getOrganisation().getOrgid(), chargeApplicableAt.getLookUpId());
        if ((taxMasEntity != null) && !taxMasEntity.isEmpty()) {
            taxMas = taxMasEntity.get(0);
        }
        TbBillMas currentBill = null;
        for (final TbBillMas dto : entities) {
            if (dto.getBmToatlInt() > 0d) {
                boolean isTaxAvail = false;
                for (final TbBillDet det : dto.getTbWtBillDet()) {
                    if (det.getTaxId().equals(taxMas.getTaxId())) {
                        final double amount = dto.getBmToatlInt() - det.getBdCurTaxamt();
                        final double amountAdded = amount;
                        det.setBdCurTaxamt(dto.getBmToatlInt());
                        det.setBdCurBalTaxamt(amountAdded + det.getBdCurBalTaxamt());
                        isTaxAvail = true;
                    }
                }
                if (!isTaxAvail) {
                    final TbBillDet billDet = new TbBillDet();
                    billDet.setBdCurBalTaxamt(dto.getBmToatlInt());
                    billDet.setBdCurTaxamt(dto.getBmToatlInt());
                    billDet.setTaxId(taxMas.getTaxId());
                    billDet.setTaxCategory(taxMas.getTaxCategory1());
                    billDet.setTaxSubCategory(taxMas.getTaxCategory2());
                    billDet.setCollSeq(taxMas.getCollSeq());
                    billDet.setOrgid(orgId);
                    billDet.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
                    billDet.setLmoddate(new Date());
                    billDet.setLangId(MainetConstants.ENGLISH);
                    billDet.setLgIpMac(Utility.getMacAddress());
                    dto.getTbWtBillDet().add(billDet);
                }
            }
            currentBill = tbWtBillMasService.update(dto);
        }
        regenerateDto.setAmountToPay(currentBill.getBmTotalOutstanding());
        for (final TbBillDet det : currentBill.getTbWtBillDet()) {
            final String taxCode = CommonMasterUtility
                    .getHierarchicalLookUp(det.getTaxCategory(), UserSession.getCurrent().getOrganisation()).getLookUpCode();
            if (!taxCode.equals(PrefixConstants.TAX_CATEGORY.ADVANCE) && !taxCode.equals(PrefixConstants.TAX_CATEGORY.REBATE)) {
                regenerateDto.getFeeIds().put(det.getTaxId(), det.getBdCurTaxamt());
                regenerateDto.getBillDetIds().put(det.getTaxId(), det.getBdBilldetid());
            }
        }
        return regenerateDto;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public String setConnectionNoDetails(final long applicationid, final long orgId, final long serviceId, final long empId) {
        final TbKCsmrInfoMH entity = null;// waterRepository.getApplicantInformationById(applicationid, orgId);
        if ((entity.getCsCcn() == null) || MainetConstants.CommonConstants.BLANK.equals(entity.getCsCcn())) {
            final String connectionNo = generateWaterConnectionNumber(
                    applicationid, serviceId, orgId, entity.getLoccationId());

            if (entity.getCsMeteredccn() == null) {
                final Long nonMeterId = CommonMasterUtility.getValueFromPrefixLookUp(
                        PrefixConstants.NewWaterServiceConstants.NO,
                        PrefixConstants.NewWaterServiceConstants.WMN,
                        UserSession.getCurrent().getOrganisation()).getLookUpId();
                entity.setCsMeteredccn(nonMeterId);
            }
            entity.setUpdatedBy(empId);
            entity.setUpdatedDate(new Date());
            entity.setLgIpMacUpd(UserSession.getCurrent().getEmployee()
                    .getLgIpMac());
            entity.setCsCcn(connectionNo);
            final TbCfcApplicationMstEntity cfcEntity = cfcService.getCFCApplicationByApplicationId(applicationid, orgId);
            cfcEntity.setAppAppRejBy(empId);
            cfcEntity.setAppAppRejDate(new Date());
            cfcEntity.setApmAppRejFlag(MainetConstants.Common_Constant.ACTIVE_FLAG);
            cfcEntity.setUpdatedBy(empId);
            cfcEntity.setUpdatedDate(new Date());
            cfcEntity.setLgIpMacUpd(UserSession.getCurrent().getEmployee()
                    .getLgIpMac());
            // newWaterRepository.updateCsmrInfo(entity);
            applicationService.updateApplication(cfcEntity);
            final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
            hist.setApmApplicationId(entity.getApplicationNo());
            hist.setOrgId(orgId);;
            auditService.createHistory(entity, hist);
        }
        return entity.getCsCcn() + MainetConstants.operator.COMMA + entity.getPlumId();

    }

    @Override
    @WebMethod(exclude = true)
    public List<TbBillMas> fetchBillsForDistributionEntry(final WardZoneBlockDTO entity, final String billCcnType,
            final Long distriutionType,
            final String connectionNo, final long orgId) {
        final Organisation org = new Organisation();
        org.setOrgid(orgId);
        List<Object[]> bill = null;
        final String lookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(distriutionType, org).getLookUpCode();
        if (MainetConstants.BILL_DISTRIBUTION.equals(lookupCode)) {
            bill = newWaterRepository.fetchBillsForDistributionEntry(entity, billCcnType, distriutionType, connectionNo, orgId);
        } else {
            Long noticeType = null;
            if (MainetConstants.DEMAND_DISTRIBUTION.equals(lookupCode)) {
                noticeType = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DemandNotice.DEMAND_NOTICE,
                        MainetConstants.DemandNotice.DEMAND_TYPE).getLookUpId();
            } else if (MainetConstants.FINAL_DEMAND_DISTRIBUTION.equals(lookupCode)) {
                noticeType = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DemandNotice.FINAL_DEMAND_NOTICE,
                        MainetConstants.DemandNotice.DEMAND_TYPE).getLookUpId();
            }

            bill = newWaterRepository.fetchNoticesForDistributionEntry(entity, billCcnType, connectionNo, orgId, noticeType);
        }
        final List<TbBillMas> billDto = new ArrayList<>();
        if ((bill != null) && !bill.isEmpty()) {
            TbBillMas bilMas = null;
            for (final Object[] obj : bill) {
                bilMas = new TbBillMas();
                bilMas.setBmIdno(Long.valueOf(obj[0].toString()));
                bilMas.setCsIdn(Long.valueOf(obj[1].toString()));
                bilMas.setWtV1(obj[2].toString());
                if (obj[3] != null) {
                    bilMas.setBmNo(obj[3].toString());
                }
                if (obj[4] != null) {
                    bilMas.setBmMeteredccn(CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(obj[4].toString()), org).getLookUpCode());
                }
                bilMas.setBmCcnOwner((obj[5] != null ? obj[5].toString() + MainetConstants.WHITE_SPACE : MainetConstants.BLANK)
                        + (obj[6] != null ? obj[6].toString() + MainetConstants.WHITE_SPACE : MainetConstants.BLANK)
                        + (obj[7] != null ? obj[7].toString() : MainetConstants.BLANK));
                if (obj[8] != null) {
                    bilMas.setBmBilldt((Date) obj[8]);
                }
                billDto.add(bilMas);
            }
        }
        return billDto;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public String generateWaterConnectionNumber(final Long applicationId, final Long serviceId, final Long orgId,
            final Long locId) {

        LocationMasEntity locMas = iLocationMasService.findbyLocationId(locId);

        final Long seq = seqGenFunctionUtility.generateSequenceNo(MainetConstants.DeptCode.WATER,
                MainetConstants.CommonMasterUi.TB_CSMR_INFO, MainetConstants.CommonMasterUi.CS_CCN, orgId,
                MainetConstants.CommonConstants.C, null);

        final String num = seq.toString();
        final String paddingAppNo = String.format(MainetConstants.CommonMasterUi.CD, Integer.parseInt(num));
        final String conNumber = locMas.getLocArea().concat(MainetConstants.AMPERSAND).concat(paddingAppNo);
        return conNumber;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void saveWaterDataEntry(NewWaterConnectionReqDTO newWaterConnectionReqDTO, MeterDetailsEntryDTO meterDetailsEntryDTO,
            List<TbBillMas> bills) {
        Organisation org = new Organisation();
        org.setOrgid(newWaterConnectionReqDTO.getOrgId());
        /*
         * if ("Billing".equals(newWaterConnectionReqDTO.getIsBillingAddressSame())) {
         * newWaterConnectionReqDTO.getCsmrInfo().setCsBadd(newWaterConnectionReqDTO.getFlatBuildingNo());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsBbldplt(newWaterConnectionReqDTO.getBldgName());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsBcityName(newWaterConnectionReqDTO.getCityName());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsBrdcross(newWaterConnectionReqDTO.getRoadName());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsBlanear(newWaterConnectionReqDTO.getAreaName());
         * newWaterConnectionReqDTO.getCsmrInfo().setBpincode(newWaterConnectionReqDTO.getCsmrInfo().getOpincode()); }
         * newWaterConnectionReqDTO.getCsmrInfo().setCsAdd(newWaterConnectionReqDTO.getCityName());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsObldplt(newWaterConnectionReqDTO.getBldgName());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsOrdcross(newWaterConnectionReqDTO.getRoadName());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsOlanear(newWaterConnectionReqDTO.getAreaName());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsOadd(newWaterConnectionReqDTO.getFlatBuildingNo());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsTitle(newWaterConnectionReqDTO.getCsmrInfo().getCsOtitle());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsName(newWaterConnectionReqDTO.getCsmrInfo().getCsOname());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsMname(newWaterConnectionReqDTO.getCsmrInfo().getCsOlname());
         * newWaterConnectionReqDTO.getCsmrInfo().setCsLname(newWaterConnectionReqDTO.getCsmrInfo().getCsOmname());
         */
        final TbWtCsmrInfoEntity master = null;// waterServiceMapper.mapTbKCsmrInfoDTOToTbKCsmrInfoEntity(newWaterConnectionReqDTO.getCsmrInfo());

        // master.setPropertyNo(newWaterConnectionReqDTO.getPropertyNo());
        master.setCsCcn(generateWaterConnectionNumber(null, null, newWaterConnectionReqDTO.getOrgId(),
                newWaterConnectionReqDTO.getCsmrInfo().getLocId()));
        newWaterConnectionReqDTO.getCsmrInfo().setCsCcn(master.getCsCcn());
        newWaterConnectionReqDTO.setConsumerNo(master.getCsCcn());
        master.setOrgId(newWaterConnectionReqDTO.getOrgId());
        master.setLgIpMac(newWaterConnectionReqDTO.getLgIpMac());
        // master.setUserId(newWaterConnectionReqDTO.getUserId());
        // master.setLmodDate(new Date());
        // master.setPcFlg("Y");
        master.setCsIsBillingActive("A");
        /*
         * if (master.getLinkDetails() != null) { for (final TbKLinkCcn link : master.getLinkDetails()) { link.setCsIdn(master); }
         * }
         */
        waterRepository.saveCsmrInfo(master);

        String metertype = CommonMasterUtility
                .getNonHierarchicalLookUpObject(newWaterConnectionReqDTO.getCsmrInfo().getCsMeteredCcn(),
                        org)
                .getLookUpCode();
        if ("MTR".equals(metertype)) {
            meterDetailsEntryDTO.setOrgId(newWaterConnectionReqDTO.getOrgId());
            meterDetailsEntryDTO.setUserId(newWaterConnectionReqDTO.getUserId());
            meterDetailsEntryDTO.setCsIdn(master.getCsIdn());
            meterDetailsEntryDTO.setLangId((int) MainetConstants.ENGLISH);
            // meterDetailsService.saveMeterDataEntryFormData(meterDetailsEntryDTO, master);
        }

        if (bills != null && !bills.isEmpty()) {
            List<TbBillMas> waterbills = billMasterCommonService.generateBillForDataEntry(bills, org);
            final List<TbWtBillMasEntity> billGenerated = new ArrayList<>(0);
            waterbills.forEach(bill -> {
                bill.setIntFrom(bill.getBmFromdt());
                bill.setIntTo(bill.getBmTodt());
                bill.setCsIdn(master.getCsIdn());
                bill.setOrgid(newWaterConnectionReqDTO.getOrgId());
                bill.setLgIpMac(newWaterConnectionReqDTO.getLgIpMac());
                bill.setUserId(newWaterConnectionReqDTO.getUserId());
                bill.setLmoddate(new Date());
                bill.setBmPaidFlag("N");
                billGenerated.add(billMasterService.create(bill));
            });
            billMasterJpaRepository.save(billGenerated);
        }

    }

    @Override
    public TbWtCsmrInfoDTO getCcnDetailsByCsCcn(TbWtCsmrInfoDTO csmrInfo) {
        // TODO Auto-generated method stub
        final List<Object[]> connectionDetails = waterRepository.fetchCcnDetails(csmrInfo);
        Organisation org = new Organisation();

        if (connectionDetails != null && !connectionDetails.isEmpty()) {
            for (Object[] ccnDetail : connectionDetails) {
                if (ccnDetail[0] != null) {
                    csmrInfo.setCsCcn(ccnDetail[0].toString());
                }
                if (ccnDetail[1] != null) {
                    csmrInfo.setCsName(ccnDetail[1].toString());
                }
                if (ccnDetail[2] != null) {
                    csmrInfo.setLocId(Long.valueOf(ccnDetail[2].toString()));
                }
                if (ccnDetail[3] != null) {
                    csmrInfo.setCsCodDwzId2(Long.valueOf(ccnDetail[3].toString()));
                }
                if (ccnDetail[4] != null) {
                    csmrInfo.setCsCodDwzId3(Long.valueOf(ccnDetail[4].toString()));
                }
                if (ccnDetail[5] != null) {
                    csmrInfo.setCsEsWaterReq(Double.valueOf(ccnDetail[5].toString()));
                }
                if (ccnDetail[6] != null) {
                    csmrInfo.setCsDisCap(Double.valueOf(ccnDetail[6].toString()));
                }
                if (ccnDetail[7] != null) {
                    String lookUpDesc = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(ccnDetail[7].toString()), org)
                            .getDescLangFirst();
                    csmrInfo.setCsCcnSize(Long.valueOf(lookUpDesc));
                }
                if (ccnDetail[8] != null) {
                    csmrInfo.setGroupCode(ccnDetail[8].toString());
                }
                if (ccnDetail[9] != null) {
                    csmrInfo.setCsSewrageId(ccnDetail[9].toString());
                }
                if (ccnDetail[10] != null) {
                    String lookUpDesc = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(ccnDetail[10].toString()), org)
                            .getLookUpCode();
                    csmrInfo.setFrequency(lookUpDesc);
                }
                if (ccnDetail[11] != null) {
                    csmrInfo.setNoOfFlats(Long.valueOf(ccnDetail[11].toString()));
                }
                if (ccnDetail[12] != null) {
                    csmrInfo.setCsQuotaKl(Long.valueOf(ccnDetail[12].toString()));
                }
                if (ccnDetail[13] != null) {
                    csmrInfo.setLocName(ccnDetail[13].toString());
                }
                if (ccnDetail[14] != null) {
                    String lookUpDesc = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(ccnDetail[14].toString()), org)
                            .getDescLangFirst();
                    csmrInfo.setMmOwnerShip(lookUpDesc);
                }
                if (ccnDetail[15] != null) {
                    String lookUpDesc = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(ccnDetail[15].toString()), org)
                            .getDescLangFirst();
                    csmrInfo.setMmMake(lookUpDesc);
                }
                if (ccnDetail[16] != null) {
                    csmrInfo.setCsIdn(Long.valueOf(ccnDetail[16].toString()));
                }
                if(ccnDetail[17] != null){
                        csmrInfo.setCsCcnStatus(ccnDetail[17].toString());
                }
                if(ccnDetail[18] != null){
                        TbWtCsmrAddDTO address = new TbWtCsmrAddDTO();
                        address.setCsCcnSite(ccnDetail[18].toString());
                        csmrInfo.setAddress(address);
                }
            }
          }

        return csmrInfo;
    }

    @Override
    @Transactional(readOnly = true)
    public TbWtCsmrInfoEntity fetchFamilyConnection(String csCcn) {
        return waterRepository.fetchFamilyConnection(csCcn);
    }

    @Transactional
    @Override
    @WebMethod(exclude = true)
    public void initiateWorkFlowForFreeService(final NewWaterConnectionReqDTO requestDTO) {
        if (requestDTO.isFree()) { // if free service then initiate work flow for free service
            boolean checklist = false;
            Long locId = null;
            if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                checklist = true;
            }
            if(requestDTO.getServiceShortCode().equals(MainetConstants.NewWaterServiceConstants.AUTODCR)) {
                checklist = false; 
                locId = requestDTO.getApplicantDTO().getDwzid1();
            }
            ApplicationMetadata applicationData = new ApplicationMetadata();
            applicationData.setApplicationId(requestDTO.getApplicationId());
            applicationData.setIsCheckListApplicable(checklist);
            applicationData.setOrgId(requestDTO.getOrgId());
            if(locId==null) {
                locId=requestDTO.getLocId();
            }            
            LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(locId,requestDTO.getDeptId());
            if (operWZDto != null) {
                if (operWZDto.getCodIdOperLevel1() != null) {
                        requestDTO.getApplicantDTO().setDwzid1(operWZDto.getCodIdOperLevel1());
                }
                if (operWZDto.getCodIdOperLevel2() != null) {
                        requestDTO.getApplicantDTO().setDwzid2(operWZDto.getCodIdOperLevel2());
                }
                if (operWZDto.getCodIdOperLevel3() != null) {
                        requestDTO.getApplicantDTO().setDwzid3(operWZDto.getCodIdOperLevel3());
                }
                if (operWZDto.getCodIdOperLevel4() != null) {
                        requestDTO.getApplicantDTO().setDwzid4(operWZDto.getCodIdOperLevel4());
                }
                if (operWZDto.getCodIdOperLevel5() != null) {
                        requestDTO.getApplicantDTO().setDwzid5(operWZDto.getCodIdOperLevel5());
                }
            }
            requestDTO.getApplicantDTO().setServiceId(requestDTO.getServiceId());
            requestDTO.getApplicantDTO().setDepartmentId(requestDTO.getDeptId());
            requestDTO.getApplicantDTO().setUserId(requestDTO.getEmpId());            
            commonService.initiateWorkflowfreeService(applicationData, requestDTO.getApplicantDTO());
        }
    }

    @Override
    @Transactional
    public void uploadSiteMap(long orgid, Long empId, TbWtCsmrInfoDTO tbWtCsmrInfoDTO, WorkflowTaskAction workflowTaskAction,
            Long serviceId) {
        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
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
                            throw new FrameworkException("Exception has been occurred in file byte to string conversions",e);
                        }
                    }
                }
            }
            RequestDTO requestDto = new RequestDTO();
            requestDto.setApplicationId(tbWtCsmrInfoDTO.getApmApplicationId());
            requestDto.setOrgId(orgid);
            requestDto.setUserId(empId);
            requestDto.setServiceId(serviceId);
            requestDto.setReferenceId(MainetConstants.SITE_MAP + tbWtCsmrInfoDTO.getApmApplicationId());
            fileUploadService.doFileUpload(docs, requestDto);
            waterCommonService.uploadScrutinyDocs(tbWtCsmrInfoDTO.getApmApplicationId(), orgid, empId, serviceId, null);
        }
    }

    @Override
    @Transactional
    public void saveExistingConnectionDetail(List<TbKLinkCcnDTO> linkDetails, Long csIdn, long orgid, Long empId,
            String siteAddress, Long applicationId, Long serviceId) {
        if (linkDetails != null && !linkDetails.isEmpty()) {
            linkDetails.forEach(link -> {
                if (link.getLcOldccn() != null && !link.getLcOldccn().isEmpty()) {
                    if (link.getLcId() <= 0) {
                        TbKLinkCcn linkccn = new TbKLinkCcn();
                        BeanUtils.copyProperties(link, linkccn);
                        linkccn.setCsIdn(csIdn);
                        linkccn.setIsDeleted(MainetConstants.FlagN);
                        linkccn.setOrgIds(orgid);
                        linkccn.setUserIds(empId);
                        linkccn.setLmodDate(new Date());
                        waterRepository.saveExistingLinkCCN(linkccn);
                    } else {
                        TbKLinkCcn linkCcn = waterRepository.fetchLinkCcn(link.getLcId());
                        BeanUtils.copyProperties(link, linkCcn);
                        linkCcn.setUpdatedBy(empId);
                        linkCcn.setUpdatedDate(new Date());
                        waterRepository.saveExistingLinkCCN(linkCcn);
                    }
                }

            });
        }
        if (siteAddress != null && !siteAddress.isEmpty()) {
            TbWtCsmrAddEntity address = waterRepository.fetchAddressData(csIdn);
            address.setCsCcnSite(siteAddress);
        }
        waterCommonService.uploadScrutinyDocs(applicationId, orgid, empId, serviceId, null);

    }

    @Override
    @Transactional(readOnly = true)
    public List<TbKLinkCcnDTO> fetchExistingLinkCcn(Long csIdn, Organisation organisation) {
        List<TbKLinkCcnDTO> linkDetails = new ArrayList<>(0);
        List<TbKLinkCcn> linkCcn = waterRepository.fetchExistingLinkCcn(csIdn);
        if (linkCcn != null && !linkCcn.isEmpty()) {
            linkCcn.forEach(link -> {
                TbKLinkCcnDTO result = fetchConnectionDetails(link.getLcOldccn(), organisation);
                result.setUserIds(link.getUserIds());
                result.setLmodDate(link.getLmodDate());
                result.setLcId(link.getLcId());
                result.setIsDeleted(link.getIsDeleted());
                result.setOrgIds(link.getOrgIds());
                linkDetails.add(result);
            });
        }
        return linkDetails;
    }

    @Override
    @Transactional(readOnly = true)
    public TbKLinkCcnDTO fetchConnectionDetails(String connectionNo, Organisation organisation) {
        TbKLinkCcnDTO dto = new TbKLinkCcnDTO();
        dto.setCsIdn(new TbWtCsmrInfoDTO());
        String msbOrFolio = "";
        Object[] result = waterRepository.fetchConnectionDetails(connectionNo);
        if (result != null) {
            dto.setLcOldccn(connectionNo);
            if (result[0] != null) {
                dto.setMeterSize(
                        CommonMasterUtility.getNonHierarchicalLookUpObject(Long.valueOf(result[0].toString()), organisation)
                                .getLookUpDesc());
            }
            if (result[1] != null) {
                dto.setSecretoryName(result[1].toString());
            }
            if (result[11] != null) {
                msbOrFolio += result[11].toString();
            }
            if (result[2] != null) {
                msbOrFolio += "/" + result[2].toString();
                dto.setFolioNo(msbOrFolio);
            }
            if (result[3] != null) {
                dto.setCcnSize(
                        CommonMasterUtility.getNonHierarchicalLookUpObject(Long.valueOf(result[3].toString()), organisation)
                                .getLookUpDesc());
            }
            if (result[4] != null) {
                dto.setOsAmount(result[4].toString());
            }
            if (result[5] != null) {
                dto.setBillDate(UtilityService.convertDateToDDMMYYYY((Date) result[5]));
            }
            if (result[6] != null) {
                dto.setTrm1(CommonMasterUtility.getHierarchicalLookUp(Long.valueOf(result[6].toString()), organisation)
                        .getLookUpDesc());
            }
            if (result[7] != null) {
                dto.getCsIdn().setCsCaseN(result[7].toString());
                dto.setFileStatus(result[7].toString());
            }
            if (result[8] != null) {
                dto.getCsIdn().setCsCcnStatus(result[8].toString());
            }
            if (result[9] != null) {
                dto.getCsIdn().setSectionDesc(
                        CommonMasterUtility.getNonHierarchicalLookUpObject(Long.valueOf(result[9].toString()), organisation)
                                .getLookUpDesc());
            }
            if (result[10] != null) {
                dto.getCsIdn().setRateCode(result[10].toString());
                dto.getCsIdn().setCsRateCode(Long.valueOf(result[10].toString()));
            }
            if (result[12] != null) {
                dto.getCsIdn().setLocId(Long.valueOf(result[12].toString()));
            }
        } else {
            dto.setLcOldccn("");
        }
        return dto;

    }

    @Override
    @Transactional(readOnly = true)
    @POST
    @Path("/validatePlumber/{plumberNo}")
    public PlumberLicenseRequestDTO fetchPlumerByPlumberLicense(@PathParam("plumberNo") String plumberNo) {
        final PlumberMaster plumber = plumberRepository.getVerifiedPlumberId(plumberNo,new Date());
        PlumberLicenseRequestDTO dto = null;
        if (plumber != null) {
            dto = new PlumberLicenseRequestDTO();
            BeanUtils.copyProperties(plumber, dto);
            dto.setPlumberId(plumber.getPlumId());
        }
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    @POST
    @Path("/fetchApplicatonData/{applicationId}/{orgId}")
    public NewWaterConnectionReqDTO fetchApplicationDataForViewAndScrutiny(@PathParam("applicationId") long applicationId,@PathParam("orgId") long orgId) {
        NewWaterConnectionReqDTO result = new NewWaterConnectionReqDTO();
        final List<AdditionalOwnerInfoDTO> tempOwnerList = new ArrayList<>();
        TbWtCsmrInfoDTO csmrInfo = waterCommonService.getApplicantInformationById(applicationId, orgId);
        for (final AdditionalOwnerInfoDTO owner : csmrInfo.getOwnerList()) {
            if ((owner.getIsDeleted() != null) && !owner.getIsDeleted().equals(PrefixConstants.NewWaterServiceConstants.YES)
                    && (owner.getOwnerTitle() != null)) {
                
                if (owner.getOwnerFirstName() != null) {
                    owner.setOwnerFirstName(owner.getOwnerFirstName());
                }
                   if (owner.getOwnerMiddleName() != null) {
                    owner.setOwnerMiddleName(owner.getOwnerMiddleName());
                }
                if (owner.getOwnerLastName() != null) {
                    owner.setOwnerLastName(owner.getOwnerLastName());
                }
                if (owner.getOwnerTitle() != null) {
                    owner.setOwnerTitle(owner.getOwnerTitle().toString());
                }
                if (owner.getCaoEligible() != null) {
                    owner.setCaoEligible(owner.getCaoEligible());
                }
                
                if (owner.getCaoEligibleDoc() != null) {
                    owner.setCaoEligibleDoc(owner.getCaoEligibleDoc());
                }
                if (owner.getCaoAddEligible() != null) {
                    owner.setCaoAddEligible(owner.getCaoAddEligible());
                }
                if (owner.getCaoAddEligibleDoc()!= null) {
                    owner.setCaoAddEligibleDoc(owner.getCaoAddEligibleDoc());
                }
                if (owner.getOwnerFirstName() != null) {
                    owner.setOwnerFirstName(owner.getOwnerFirstName());
                }
                owner.setCsIdn(null);
                tempOwnerList.add(owner);
            }
        }
        csmrInfo.setOwnerList(tempOwnerList);
        List<CFCAttachment> documentList = iChecklistVerificationService.getDocumentUploaded(applicationId, orgId);
        List<DocumentDetailsVO> documents = new ArrayList<>(0);
        if (documentList != null && !documentList.isEmpty()) {
            documentList.forEach(docs -> {
                DocumentDetailsVO doc = new DocumentDetailsVO();
                doc.setDocumentSerialNo(docs.getClmSrNo());
                doc.setDoc_DESC_ENGL(docs.getClmDescEngl());
                doc.setDoc_DESC_Mar(docs.getClmDesc());
                doc.setDocumentName(docs.getAttFname());
                doc.setUploadedDocumentPath(docs.getAttPath());
                documents.add(doc);
            });
        }

        result.setDocumentList(documents);
       /* setPlumberData(result, orgId);*/
        if(csmrInfo.getPlumId() != 0 && csmrInfo.getPlumId()!=null) {
                PlumberDTO plumdto =plumberLicenseService.fetchPlumberByPlumberId(csmrInfo.getPlumId());
                if(plumdto!=null) {
                        result.setPlumberName(plumdto.getPlumberFName());
                        result.setMobileNO(plumdto.getPlumContactNo());
                        result.setEmailID(plumdto.getEmailId());
                        
                }
        }
        if(csmrInfo!=null && csmrInfo.getLocId()!=null) {
            LocationMasEntity locMas = iLocationMasService.findbyLocationId(csmrInfo.getLocId());
            if(locMas!=null)
            csmrInfo.setLocName(locMas.getLocNameEng());
            }
        result.setCsmrInfo(csmrInfo);
        //fetchPlumerByPlumberLicense(csmrInfo.getPlumberNumber());
        /*setPropertyData(result, orgId);*/
        CFCApplicationAddressEntity cfcAddressEntity = cfcService.getApplicantsDetails(applicationId);
        TbCfcApplicationMstEntity cfcEntity = cfcService.getCFCApplicationByApplicationId(applicationId, orgId);
        ApplicantDetailDTO applicant = new ApplicantDetailDTO();
        applicant.setApplicantFirstName(cfcEntity.getApmFname());
        applicant.setApplicantMiddleName(cfcEntity.getApmMname());
        applicant.setApplicantLastName(cfcEntity.getApmLname());
        applicant.setApplicantTitle(cfcEntity.getApmTitle());
        applicant.setMobileNo(cfcAddressEntity.getApaMobilno());
        applicant.setEmailId(cfcAddressEntity.getApaEmail());
        applicant.setFlatBuildingNo(cfcAddressEntity.getApaFlatBuildingNo());
        applicant.setBuildingName(cfcAddressEntity.getApaBldgnm());
        applicant.setAreaName(cfcAddressEntity.getApaAreanm());
        applicant.setRoadName(cfcAddressEntity.getApaRoadnm());
        applicant.setVillageTownSub(cfcAddressEntity.getApaCityName());
        applicant.setPinCode(cfcAddressEntity.getApaPincode().toString());

        if (cfcEntity.getApmUID() != null)
            applicant.setAadharNo(cfcEntity.getApmUID().toString());
        result.setApplicantDTO(applicant);
        return result;

    }

    /**
     * @param orgId
     * @param csmrInfo2
     */
    private void setPlumberData(final NewWaterConnectionReqDTO result, long orgId) {
        if (result.getCsmrInfo().getPlumberNumber() != null && !result.getCsmrInfo().getPlumberNumber().isEmpty()) {
            final PlumberMaster plumber = getPlumberByPlumberNo(String.valueOf(result.getCsmrInfo().getPlumberNumber()));
            if (plumber != null) {
                result.setIsULBRegisterd("N");
                result.setPlumberName(plumber.getPlumLicNo());
            }
        } else {
            result.setIsULBRegisterd("Y");
        }
    }

    /**
     * @param orgId
     * @param csmrInfo2
     */
    private void setPropertyData(final NewWaterConnectionReqDTO result, long orgId) {
        if (!StringUtils.isEmpty(result.getCsmrInfo().getPmPropNo())) {
            result.setPropertyNo(result.getCsmrInfo().getPmPropNo());
            Map<String, String> propData = waterCommonService.validateAndFetchProperty(result.getCsmrInfo().getPmPropNo(), orgId);
            if (propData != null && !propData.isEmpty()) {
                result.setPropertyOutStanding(
                        propData.get(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.RESPONSE_AMOUNT));
            }
            result.setExistingPropertyNo("ExistingProperty");
        } else {
            result.setExistingPropertyNo(null);
        }
        
    }

    @Override
    @Transactional(readOnly = true)
    public boolean fetchZoneBinderWiseFolio(Long locId, Long binder, Long folio) {
        Long count = waterRepository.fetchZoneBinderWiseFolio(locId, binder, folio);//Defect. #124772
        if (count > 0) {
            return true;
        } else {
            return false;
        }
    }

    @Transactional
    public WtOldCcnDetailsDTO saveOldCcnData(WtOldCcnDetailsDTO wtOldCcnDetailsDTO) {
        // TODO Auto-generated method stub
        TbWtOldCcnMasterEntity ccnMasterEntity = new TbWtOldCcnMasterEntity();
        wtOldCcnDetailsDTO.setIsDeleted(MainetConstants.FlagN);

        // Saving address details of ccn
        OldCcnAddressEntity oldCcnAddressEntity = new OldCcnAddressEntity();
        WtOldCcnAddressDTO WtOldCcnAddressDTO = wtOldCcnDetailsDTO.getCcnAddressDetails().get(0);
        WtOldCcnAddressDTO.setCreatedBy(wtOldCcnDetailsDTO.getCreatedBy());
        WtOldCcnAddressDTO.setCreatedDate(wtOldCcnDetailsDTO.getCreatedDate());
        WtOldCcnAddressDTO.setUpdatedBy(wtOldCcnDetailsDTO.getUpdatedBy());
        WtOldCcnAddressDTO.setOrgId(wtOldCcnDetailsDTO.getOrgId());
        WtOldCcnAddressDTO.setUpdatedDate(new Date());
        oldCcnAddressEntity.setOldCcnId(ccnMasterEntity);
        BeanUtils.copyProperties(WtOldCcnAddressDTO, oldCcnAddressEntity);
        BeanUtils.copyProperties(wtOldCcnDetailsDTO, ccnMasterEntity);
        ccnMasterEntity.setOldCcnAddress(oldCcnAddressEntity);
        waterRepository.saveOldCsmrInfo(ccnMasterEntity);
        return wtOldCcnDetailsDTO;
    }

    @Override
    @Transactional
    public boolean findCcnFromCcnMaster(String csCcn) {
        // TODO Auto-generated method stub
        return waterRepository.findCcnFromCcnMaster(csCcn);

    }

    @Override
    @Transactional
    public boolean findCcnFromOldCcnMaster(String csCcn) {
        // TODO Auto-generated method stub
        return waterRepository.findCcnFromOldCcnMaster(csCcn);
    }

    @Override
    public RequestDTO getConsumerDetailsByRefNo(String csCcn, Long serviceId, Long deptId, Long orgId) {
        RequestDTO custDto = new RequestDTO();
        TbWtCsmrInfoEntity wtCsmrDto = waterRepository.fetchFamilyConnection(csCcn);
        if (wtCsmrDto != null) {
            TbWtCsmrAddEntity csmrAdd = waterRepository.fetchAddressData(wtCsmrDto.getCsIdn());
            String fullName= replaceNull(wtCsmrDto.getCsName()) + MainetConstants.WHITE_SPACE
                    + replaceNull(wtCsmrDto.getCsMname()) + MainetConstants.WHITE_SPACE
                    + replaceNull(wtCsmrDto.getCsLname());
            custDto.setfName(fullName);//Defect. #98489 full name required
            custDto.setBinder(wtCsmrDto.getCsCodDwzId2());// Binder
            custDto.setFolio(wtCsmrDto.getCsCodDwzId3());// folio
            custDto.setCcnSize(wtCsmrDto.getCsCcnSize());// csCcnSize
            custDto.setCcnNumber(csCcn);
            custDto.setIdfId(wtCsmrDto.getCsIdn().toString());

            Object[] result = waterRepository.fetchMeterDetailsForSupplementryBill(csCcn);
            if (result != null) {
                BigInteger metersize = new BigInteger(result[0].toString());
                Long ownership = Long.valueOf(result[1].toString());
                custDto.setMeterSize(metersize.longValue());// MeterdCcn
                custDto.setApplicationType(ownership); // ownership
            }

            if (csmrAdd != null) {
                String fullAddress = replaceNull(csmrAdd.getCsAddressLine1()) + MainetConstants.WHITE_SPACE
                        + replaceNull(csmrAdd.getCsAddressLine2()) + MainetConstants.WHITE_SPACE
                        + replaceNull(csmrAdd.getCsAddressLine3()) + MainetConstants.WHITE_SPACE
                        + replaceNull(csmrAdd.getCsAddressLine4());
                custDto.setAreaName(fullAddress);// full address
                custDto.setHouseComplexName(replaceNull(csmrAdd.getCsAddressLine3())); // location
                custDto.setEmail(replaceNull(csmrAdd.getCsEmailId()));// email
                custDto.setMobileNo(csmrAdd.getCsPhoneNo() == null ? "" : csmrAdd.getCsPhoneNo().toString());  // mobile no
                custDto.setCityName(replaceNull(csmrAdd.getCsCity()));// City
                //custDto.setCityName(csmrAdd.getCsCity()== null?replaceNull(csmrAdd.getCsAddressLine4()):csmrAdd.getCsCity());// City (for old data City capture in csCity : for new connection addressLine4)
                if (csmrAdd.getCsPinCode() != null && Pattern.matches(("[0-9]{6}"),csmrAdd.getCsPinCode())) {//only valid 6 digit pincode allowed
                    custDto.setPincodeNo(Long.valueOf(csmrAdd.getCsPinCode())); // pinCode
                }

            }
        }
        return custDto;
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @Override
    @POST
    @Path("/getConsumerDetailsByccnId/{ccnId}/orgId/{orgId}")
    public RequestDTO getConsumerDetailsByccnId(@PathParam("ccnId")Long ccnId,@PathParam("orgId") Long orgId) {

        RequestDTO custDto = new RequestDTO();
        TbWtCsmrInfoEntity wtCsmrDto = waterRepository.fetchConnectionByCsIdn(ccnId, orgId);
        if (wtCsmrDto != null) {
            TbWtCsmrAddEntity csmrAdd = waterRepository.fetchAddressData(wtCsmrDto.getCsIdn());
            String fullName= replaceNull(wtCsmrDto.getCsName()) + MainetConstants.WHITE_SPACE
                    + replaceNull(wtCsmrDto.getCsMname()) + MainetConstants.WHITE_SPACE
                    + replaceNull(wtCsmrDto.getCsLname());
            custDto.setfName(fullName);//Defect. #98489 full name required
            if (wtCsmrDto.getLocId()!=null)
                custDto.setLocId(wtCsmrDto.getLocId());
            custDto.setBinder(wtCsmrDto.getCsCodDwzId2());// Binder
            custDto.setFolio(wtCsmrDto.getCsCodDwzId3());// folio
            custDto.setCcnSize(wtCsmrDto.getCsCcnSize());// csCcnSize
            custDto.setCcnNumber(wtCsmrDto.getCsCcn());
            custDto.setIdfId(wtCsmrDto.getCsIdn().toString());

            Object[] result = waterRepository.fetchMeterDetailsForSupplementryBill(wtCsmrDto.getCsCcn());
            if (result != null) {
                BigInteger metersize = new BigInteger(result[0].toString());
                Long ownership = Long.valueOf(result[1].toString());
                custDto.setMeterSize(metersize.longValue());// MeterdCcn
                custDto.setApplicationType(ownership); // ownership
            }

            if (csmrAdd != null) {
                String fullAddress = replaceNull(csmrAdd.getCsAddressLine1()) + MainetConstants.WHITE_SPACE
                        + replaceNull(csmrAdd.getCsAddressLine2()) + MainetConstants.WHITE_SPACE
                        + replaceNull(csmrAdd.getCsAddressLine3()) + MainetConstants.WHITE_SPACE
                        + replaceNull(csmrAdd.getCsAddressLine4());
                custDto.setAreaName(fullAddress);// full address
                custDto.setHouseComplexName(replaceNull(csmrAdd.getCsAddressLine3())); // location
                custDto.setEmail(replaceNull(csmrAdd.getCsEmailId()));// email
                custDto.setMobileNo(csmrAdd.getCsPhoneNo() == null ? "" : csmrAdd.getCsPhoneNo().toString());  // mobile no
                custDto.setCityName(replaceNull(csmrAdd.getCsCity()));// City
               // custDto.setCityName(csmrAdd.getCsCity()== null?replaceNull(csmrAdd.getCsAddressLine4()):csmrAdd.getCsCity());// City (for old data City capture in csCity : for new connection addressLine4)
                if (csmrAdd.getCsPinCode() != null && Pattern.matches(("[0-9]{6}"),csmrAdd.getCsPinCode())) {//only valid 6 digit pincode allowed
                    custDto.setPincodeNo(Long.valueOf(csmrAdd.getCsPinCode())); // pinCode
                }
            }
        }
        return custDto;
    }
    
    
    @Override
    @POST
    @Path("/getConsumerDetailsByccnNO/{ccnId}/orgId/{orgId}")
    public TbWtCsmrInfoDTO getConsumerDetailsByccnNO(@PathParam("ccnId")String ccnId,@PathParam("orgId") Long orgId) {
    	TbWtCsmrInfoDTO csmrDto= new TbWtCsmrInfoDTO();
        /*RequestDTO custDto = new RequestDTO();*/
    	TbWtCsmrInfoEntity csmrInfo = helpDeskRepository.fetchConnectionDetailsByConnNo(ccnId, orgId);
       /* TbWtCsmrInfoEntity wtCsmrDto = waterRepository.fetchConnectionByCsIdn(ccnId, orgId);*/
    	 if (csmrInfo != null) {
    		 csmrDto.setCsCcn(csmrInfo.getCsCcn()); 
    		 
    	 }
      
		return csmrDto;
    }

    @Override
    @POST
    @Path("/getLocationOrderbyCityEasternWestern")
    public List<LookUp> getLocationOrderbyCityEasternWestern() {
        List<LookUp> locationLookup = new ArrayList<>(0);
        List<Object[]> location = waterRepository.getLocationOrderbyCityEasternWestern();
        if (location != null && !location.isEmpty()) {
            location.forEach(loc -> {
                LookUp locDto = new LookUp();
                locDto.setLookUpId(Long.valueOf(loc[0].toString()));
                locDto.setDescLangFirst(loc[1].toString());
                locDto.setDescLangSecond(loc[2].toString());
                locDto.setLookUpCode(loc[0].toString());
                locationLookup.add(locDto);
            });
        }
        return locationLookup;
    }

    // Added For Fetching CCN Details for Refund and Deposit
    @Override
    public TbWtCsmrInfoEntity fetchCCNDetailByLocIdandCCN(final String csCcn, final Long locId) {
        return waterRepository.fetchCCNDetailByLocIdandCCN(csCcn, locId);
    }

    @SuppressWarnings("unchecked")
    @Override
    @POST
    @Path("/validateSACNo/sacNo/{sacNo}/locId/{locId}")
    public String validateSACNumber(@PathParam("sacNo") String sacNo, @PathParam("locId") Long locId) {
        String response = null;
        ApplicationSession session = ApplicationSession.getInstance();
        if (!StringUtils.isEmpty(sacNo) /*&& locId != null*/) { // To avoid validation restriction of ward boundary sacNo which may occurs in either of two ward
           /* LocationMasEntity location = iLocationMasService.findbyLocationId(locId);
            if (location != null && sacNo.startsWith(location.getLocArea())) {*/  
                JSONObject jo = new JSONObject();
                Map<String, String> request = new HashMap<>(3);
                request.put("ptprhPacno", sacNo);
                request.put("isThirdParty", "Y");//To skip KYC validation at mcgm side
                request.put("vendor", session.getMessage("aqua.sacNo.vendor"));
                request.put("apiKey", session.getMessage("aqua.sacNo.apiKey"));
                jo.put("fetchRequest", request);
                Map<String, Object> header = new HashMap<>(3);
                header.put("version", "1.0");
                header.put("ts", new Date());
                header.put("txn", "100");
                header.put("lang", "en");
                header.put("orgId", "1");
                header.put("oprId", "1");
                header.put("isPortal", "Y");
                Map<String, String> device = new HashMap<>(3);
                device.put("os", "windows");
                device.put("osVersion", "windows-7");
                device.put("deviceType", "B");
                device.put("publicIp", session.getMessage("aqua.sacNo.publicIp"));
                device.put("browser", "RestClient");
                device.put("appVersion", "1.0");
                header.put("deviceInfo", device);
                jo.put("requestHeader", header);

                HttpEntity<String> requestEntity = null;
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                URI serverURI = null;
                try {
                    serverURI = new URI(session.getMessage("AQUA_SAC_NO_VALIDATION_URL"));
                } catch (URISyntaxException e) {
                    log.error("No URL Found For :" + "AQUA_SAC_NO_VALIDATION_URL");
                }
                RestTemplate restTemplate;
                try {
                    restTemplate = restTemplate();                
                requestEntity = new HttpEntity<>(jo.toString(), headers);
                ResponseEntity<?> responseEntity = restTemplate.exchange(serverURI, HttpMethod.POST, requestEntity, Object.class);
                final LinkedHashMap<Long, Object> responseMap = (LinkedHashMap<Long, Object>) responseEntity.getBody();
                LinkedHashMap<Long, Object> obj = (LinkedHashMap<Long, Object>) responseMap.get("responseHeader");
                String responseStatus = obj.get("statusMsg").toString();
                if (responseStatus.equals(MainetConstants.FlagS)) {
                    response = responseStatus;
                } else {
                    response = session.getMessage("aqua.sacNo.ward.notExist");
                }
           /* } else {
                response = session.getMessage("aqua.sacNo.ward.notMatch");
            }*/} catch (Exception e) {               
                e.printStackTrace();
                log.error("error ocured while calling :" + session.getMessage("AQUA_SAC_NO_VALIDATION_URL"));
            } 
        } else {
            response = session.getMessage("aqua.sacNo.ward.empty");
        }
        return response;
    }
    
    public RestTemplate restTemplate() throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException { //Skipping TrustCertificate authentication
        TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
        SSLContext sslContext = SSLContexts.custom()
                .loadTrustMaterial(null, acceptingTrustStrategy)
                .build();
        SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);
        CloseableHttpClient httpClient = HttpClients.custom()
                .setSSLSocketFactory(csf)
                .build();
        HttpComponentsClientHttpRequestFactory requestFactory =
                new HttpComponentsClientHttpRequestFactory();
        requestFactory.setHttpClient(httpClient);
        RestTemplate restTemplate = new RestTemplate(requestFactory);
        return restTemplate;
    }

    // fetch ccn master from csmrInfo table and setting same entity to csmDto
    @Override
    @Transactional
    public TbWtCsmrInfoDTO fetchCcDataByCcn(String ccn, Long locId) {
        TbWtCsmrInfoDTO csmeInfoDto = new TbWtCsmrInfoDTO();
        
                TbWtCsmrInfoEntity entity = waterRepository.fetchCCNDetailByLocIdandCCN(ccn, locId);// waterRepository.fetchFamilyConnection(ccn);
        
        Organisation organisation = null;
        if (entity != null) {
            BeanUtils.copyProperties(entity, csmeInfoDto);
            if(entity.getCsParentId()!=null) {
            csmeInfoDto.setParentId(entity.getCsParentId().getCsIdn());
            }
            organisation = new Organisation();
            organisation.setOrgid(entity.getOrgId());
            if (entity.getCsEsWaterReq() != null) {
                csmeInfoDto.setCsEsWaterReq(entity.getCsEsWaterReq().doubleValue());
            }
            csmeInfoDto.setFqID(entity.getCsBillScheduleId());
            if (entity.getCsDisCap() != null) {
                csmeInfoDto.setCsDisCap(entity.getCsDisCap().doubleValue());
            }
            csmeInfoDto.setCsCcnCategory1(entity.getCsCcnCategory1());
            csmeInfoDto.setCsFromDt(entity.getCsFromDt());
            csmeInfoDto.setCsToDt(entity.getCsToDt());
            if (entity.getCsRateCode() != null) {
                csmeInfoDto.setRateCode(entity.getCsRateCode().toString());
            }
            csmeInfoDto.setRule(entity.getRule());
            csmeInfoDto.setCsMeterSize(entity.getCsMeterSize());
            csmeInfoDto.setConnectionDate(Utility.dateToString(entity.getCsDate()));

            /*
             * var requiremnt = $("#waterRe").val(); if(requiremnt!=undefined||requiremnt!=""||requiremnt!=0){ var c10KL =
             * Math.round((requiremnt / 1000) * 10) $("#csQuotaKl").val(c10KL); }
             */
            /*
             * if (entity.getCsEsWaterReq() != null) { Long c10KL = Math.round((csmeInfoDto.getCsEsWaterReq() / 1000) * 10);
             * csmeInfoDto.setCsQuotaKl(c10KL); }
             */
            // Fetching meter master data
            if (entity.getCsMeteredCcn() != null) {
                //String meterType = CommonMasterUtility.getNonHierarchicalLookUpObjectByPrefix(entity.getCsMeteredCcn(),organisation.getOrgid(),MainetConstants.NewWaterServiceConstants.WMN).getLookUpCode();
                                if (entity.getCsMeterId() != null) {
                                        TbMeterMasEntity metermas = waterRepository.getMeterMasterByMeterId(entity.getCsMeterId());
                                        if (metermas != null) {
                                                csmeInfoDto.setMeterNo(metermas.getMmMtrno());
                                                csmeInfoDto.setOldMtrNO(metermas.getMmMtrno());
                                                if (metermas.getMmOwnership() != null) {
                                                	csmeInfoDto.setOldOwnership(metermas.getMmOwnership().toString());
                                                        String mmowner = CommonMasterUtility
                                                                        .getNonHierarchicalLookUpObject(metermas.getMmOwnership(), organisation)
                                                                        .getLookUpCode();
                                                        csmeInfoDto.setMmOwnerShip(mmowner);
                                                }
                                                if (metermas.getMmMtrmake() != null) {
                                                	   csmeInfoDto.setOldMtrmake(metermas.getMmMtrmake());
                                                        String mtrMake = CommonMasterUtility
                                                                        .getNonHierarchicalLookUpObject(Long.valueOf(metermas.getMmMtrmake()), organisation)
                                                                        .getDescLangFirst();
                                                        csmeInfoDto.setMmMake(mtrMake);
                                                }

                                                if (metermas.getMmInitialReading() != null)
                                                        csmeInfoDto.setInitialReading(metermas.getMmInitialReading().longValue());
                                                if (metermas.getMaxMeterRead() != null)
                                                        csmeInfoDto.setActualReading(metermas.getMaxMeterRead().longValue());
                                                if (metermas.getMmMeterSizeId() != null) {
                                                	
                                                	csmeInfoDto.setOldMeterSize(metermas.getMmMeterSizeId());
                                                        String mtrSize = CommonMasterUtility
                                                                        .getNonHierarchicalLookUpObject(metermas.getMmMeterSizeId(), organisation)
                                                                        .getDescLangFirst();
                                                        csmeInfoDto.setMmMtrSize(Long.valueOf(mtrSize));
                                                }
                                                if (metermas.getManufacturingYearId() != null) {
                                                	String manufacturingYear = CommonMasterUtility
                                    						.getNonHierarchicalLookUpObject(metermas.getManufacturingYearId(), organisation).getLookUpDesc();
                                                	csmeInfoDto.setManufacturingYear(manufacturingYear);                                            
                                                }
                                        }
                                }

            }
            return csmeInfoDto;
        } else {
            return null;
        }

    }

    @Override
    @Transactional
        public boolean updateCcnMaster(TbWtCsmrInfoDTO csmrInfo, WorkflowTaskAction taskAction, String initiator,
            Employee emp) {
        try {
            TbWtCsmrInfoEntity entity = new TbWtCsmrInfoEntity();

            Organisation organisation = new Organisation();
            organisation.setOrgid(csmrInfo.getOrgId());
            BeanUtils.copyProperties(csmrInfo, entity);
            entity.setCsEsWaterReq(csmrInfo.getCsEsWaterReq().longValue());
            entity.setCsBillScheduleId(csmrInfo.getFqID());
            if (csmrInfo.getCsDisCap() != null) {
                entity.setCsDisCap(csmrInfo.getCsDisCap().longValue());
            }
            if (org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getCsLink())) {
                entity.setCsLink(null);
            }
            if (csmrInfo.getCsCcnCategory1() != null)
                entity.setCsCcnCategory1(csmrInfo.getCsCcnCategory1());
            if (csmrInfo.getCsFromDt() != null)
                entity.setCsFromDt(csmrInfo.getCsFromDt());
            if (csmrInfo.getCsToDt() != null)
                entity.setCsToDt(csmrInfo.getCsToDt());
            if (csmrInfo.getCsRateCode() != null) {
                entity.setCsRateCode(csmrInfo.getCsRateCode());
                entity.setCsRateId(csmrInfo.getCsRateCode());
            }
            if (csmrInfo.getConnectionDate() != null)
                entity.setCsDate(Utility.stringToDate(csmrInfo.getConnectionDate()));
            // entity.setRule(csmrInfo.getRule());
            if (csmrInfo.getRule() != null) {
                entity.setRule(CommonMasterUtility.getCPDDescription(Long.valueOf(csmrInfo.getRule()),
                        PrefixConstants.D2KFUNCTION.ENGLISH_DESC, organisation.getOrgid()));
            }
            if (csmrInfo.getCsMeterSize() != null) {
                entity.setCsMeterSize(csmrInfo.getCsMeterSize());
            }
            if (csmrInfo.getMeterNonMeter() != null
                    && (csmrInfo.getMeterNonMeter().equals(MainetConstants.MeterType.MT.getColDescriptions())
                            || csmrInfo.getMeterNonMeter().equals(MainetConstants.MeterType.NM.getColDescriptions()))) {
                entity.setCsMeteredCcn(CommonMasterUtility.getIdFromPrefixLookUpDesc(csmrInfo.getMeterNonMeter(),
                        MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE, organisation));
            }else {
                entity.setCsMeteredCcn(CommonMasterUtility.getLookUpFromPrefixLookUpValue(MainetConstants.NewWaterServiceConstants.NON_METER,MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE,organisation).getLookUpId());
            }

            TbWTCsmrInfoEditEntity editEntity = new TbWTCsmrInfoEditEntity();
            BeanUtils.copyProperties(entity, editEntity);
            if (csmrInfo.getEditCsIdn() != null) {
                editEntity.setEditCsIdn(csmrInfo.getEditCsIdn());
            }
            if (csmrInfo.getParentId() != null) {
                TbWtCsmrInfoEntity newEntity = new TbWtCsmrInfoEntity();
                newEntity.setCsIdn(csmrInfo.getParentId());
                entity.setCsParentId(newEntity);
                editEntity.setCsParentId(csmrInfo.getParentId());
            }
            if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(initiator)) {
                editEntity.setApprovalStatus(MainetConstants.FlagP); 
                editEntity.setCreatedBy(emp.getEmpId());
                
                
                
                if (csmrInfo.getMeterNonMeter() != null && (csmrInfo.getMeterNonMeter().equals(MainetConstants.MeterType.NM.getColDescriptions()))){
                    
               	  if(csmrInfo.getOldMtrNO() !=null) {
                	editEntity.setOldMtrNO(csmrInfo.getOldMtrNO());
                }
                if(csmrInfo.getOldMeterSize() !=null) {
                	editEntity.setOldMeterSize(csmrInfo.getOldMeterSize());
                }
                if(csmrInfo.getOldMtrmake() !=null) {
                	editEntity.setOldMtrmake(csmrInfo.getOldMtrmake());
                }
                if(csmrInfo.getOldOwnership() !=null) {
                	editEntity.setOldOwnership(Long.valueOf(csmrInfo.getOldOwnership()));
                }
                
                }
                
                editEntity = ccnMasterEditRepository.save(editEntity);
                csmrInfo.setEditCsIdn(editEntity.getEditCsIdn());
                initiateWorkFlowForFreeService(csmrInfo, emp);
               
            } else {
                ServiceMaster sm = serviceMasterService.getServiceMasterByShortCode(
                        MainetConstants.Water.EDIT_CONNECTION_MASTER_SHORT_CODE, csmrInfo.getOrgId());
                iWorkflowActionService.updateWorkFlow(taskAction, emp, csmrInfo.getOrgId(), sm.getSmServiceId());
            }

            if (MainetConstants.WorkFlow.Decision.APPROVED.equalsIgnoreCase(taskAction.getDecision())) {
            	
            	 if (csmrInfo.getMeterNonMeter() != null && (csmrInfo.getMeterNonMeter().equals(MainetConstants.MeterType.NM.getColDescriptions()))){
                     
                TbMeterMasEntity metermas = waterRepository.getMeterMasterByMeterId(entity.getCsMeterId());
            	 if(metermas !=null) {
            		 if(csmrInfo.getMeterNo() !=null) {
            			 metermas.setMmMtrno(csmrInfo.getMeterNo());
            		  }
            		 if(csmrInfo.getMmMtrSize() !=null) {
            			 metermas.setMmMeterSizeId(csmrInfo.getMmMtrSize());
            		  }
            		 if(csmrInfo.getMmMake() !=null) {
            			 metermas.setMmMtrmake(csmrInfo.getMmMake());
            		 }
            		 if(csmrInfo.getMmOwnerShip() !=null) {
            			 metermas.setMmOwnership(Long.valueOf(csmrInfo.getMmOwnerShip()));
            		 }
            		 if(csmrInfo.getManufacturingYear() != null) {
            			 metermas.setManufacturingYearId(Long.valueOf(csmrInfo.getManufacturingYear()));
            		 }
            		 metermas.setUpdatedDate(new Date());
            		 metermas.setUpdatedBy(emp.getEmpId());
            		 
            	 }
            	   
                 meterMasRepository.save(metermas);
            	 }
            	 
                 waterServiceRepository.save(entity);
                final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
                hist.setApmApplicationId(entity.getApmApplicationId());
                hist.setOrgId(entity.getOrgId());
                auditService.createHistory(entity, hist);

                editEntity.setApprovalStatus(MainetConstants.FlagA);
                editEntity.setApprovalDate(new Date());
                editEntity.setApprovalBy(emp.getEmpId());

            } else if (MainetConstants.WorkFlow.Decision.REJECTED.equalsIgnoreCase(taskAction.getDecision())) {
                editEntity.setApprovalStatus(MainetConstants.FlagR);
            } else {
                editEntity.setApprovalStatus(MainetConstants.FlagP);
            }

            if (!MainetConstants.WorkFlow.EventNames.INITIATOR.equals(initiator)) {
                //waterRepository.updateCsmrInfoEdit(editEntity);
            	 if (csmrInfo.getMeterNonMeter() != null && (csmrInfo.getMeterNonMeter().equals(MainetConstants.MeterType.NM.getColDescriptions()))){
                   
                if(csmrInfo.getOldMtrNO() !=null) {
                	editEntity.setOldMtrNO(csmrInfo.getOldMtrNO());
                }
                if(csmrInfo.getOldMeterSize() !=null) {
                	editEntity.setOldMeterSize(csmrInfo.getOldMeterSize());
                }
                if(csmrInfo.getOldMtrmake() !=null) {
                	editEntity.setOldMtrmake(csmrInfo.getOldMtrmake());
                }
                if(csmrInfo.getOldOwnership() !=null) {
                	editEntity.setOldOwnership(Long.valueOf(csmrInfo.getOldOwnership()));
                }
                editEntity.setUpdatedBy(emp.getEmpId());
                editEntity.setUpdatedDate(new Date());
                
            	 }  
                ccnMasterEditRepository.save(editEntity);
            }
            	 

            return true;
        } catch (Exception e) {
            throw new FrameworkException("Exception occured in Workflow :" + e.toString());
        }
    }

    @Transactional
    @Override
    public boolean findListOfFoliosInABinder(Long locId, Long folio) {
        // TODO Auto-generated method stub
        boolean result = false;
      Long foliioList = waterRepository.findListOfFoliosInABinder(locId,folio);
       
        if(foliioList>1) {
                 result = true;
        }
        return result;

    }

    /*
     * In Receipt table reference column may contain csId or application id. csId (represent Connection No) and application
     * id(represent application no or IDN no)
     */

    @Transactional
    @Override
    public String getReferenceNoByReceiptRefId(Long orgId, Long refId , String receiptType) {
        String refNo = null;
        if(MainetConstants.NewWaterServiceConstants.BillType.PRIOR_2001_BILL.equals(receiptType)) {
        	TbWtOldCcnMasterEntity oldCcnMas = waterRepository.getPriorCcnDetailsByCsId(refId, orgId);
        	if(oldCcnMas!=null)
        		return oldCcnMas.getOldCcnNumber();// ref no is ccn no
        }
        refNo = waterServiceRepository.getConnectionNoByCsId(refId, orgId);// ref no is connection no
        if (refNo == null) {
            final TbCfcApplicationMstEntity cfcEntity = cfcService.getCFCApplicationByApplicationId(refId, orgId);
            if (cfcEntity != null) {
                if (cfcEntity.getRefNo() != null) {
                    refNo = cfcEntity.getRefNo();// ref no is idn no
                } else {
                    refNo = cfcEntity.getApmApplicationId().toString();// ref no is application no
                }
            }
        }
        return refNo;
    }

    @Override
    @Transactional
    public TbWtCsmrInfoDTO fetchCCNConsumerDataByCcn(String ccn, Long locId) {
        // TODO Auto-generated method stub
        TbWtCsmrInfoDTO csmeInfoDto = null;
        TbWtCsmrAddDTO addressDto = new TbWtCsmrAddDTO();
        TbWtCsmrInfoEntity entity = waterRepository.fetchCCNDetailByLocIdandCCN(ccn, locId);// waterRepository.fetchFamilyConnection(ccn);
        Organisation organisation = null;
        if (entity != null) {
            csmeInfoDto = new TbWtCsmrInfoDTO();
            BeanUtils.copyProperties(entity, csmeInfoDto);
            csmeInfoDto.setAddress(addressDto);
            if (entity.getAddress() != null) {
                BeanUtils.copyProperties(entity.getAddress(), csmeInfoDto.getAddress());
            }
            if (entity.getCsParentId() != null) { // Defect. #125752
                csmeInfoDto.setParentId(entity.getCsParentId().getCsIdn());
            }
            if (entity.getCsEsWaterReq() != null) {
                csmeInfoDto.setCsEsWaterReq(entity.getCsEsWaterReq().doubleValue());
            }
            csmeInfoDto.setFqID(entity.getCsBillScheduleId());
            if (entity.getCsDisCap() != null) {
                csmeInfoDto.setCsDisCap(entity.getCsDisCap().doubleValue());
            }
            organisation = new Organisation();
            organisation.setOrgid(entity.getOrgId());
            if(entity.getCsOldContactPerson() != null) {
            	csmeInfoDto.setCsOldContactPerson(entity.getCsOldContactPerson());
           }
            
            if (csmeInfoDto.getCsSecId() != null) {
				String secCode = CommonMasterUtility.getNonHierarchicalLookUpObject(csmeInfoDto.getCsSecId(), organisation)
						.getLookUpDesc();
				csmeInfoDto.setSectionDesc(secCode);
			}
            if (csmeInfoDto.getCsCcnCategory1() != null) {
            	csmeInfoDto.setCcnCategoryDesc(
						CommonMasterUtility.getHierarchicalLookUp(csmeInfoDto.getCsCcnCategory1(), organisation).getLookUpDesc());
			}
            
            if(csmeInfoDto.getLocId() !=null) {
            TbLocationMas locMas = iLocationMasService.findById(csmeInfoDto.getLocId());
            if(locMas!=null) {
            	csmeInfoDto.setLocName(locMas.getLocNameEng());
                }
            }
        }
        return csmeInfoDto;
    }


    @Override
    public CommonChallanPayModeDTO getreceiptDataByReceiptNumAndLocId(Long locId, String rcptNum) {
        CommonChallanPayModeDTO modeDto = null;
        Organisation organisation = new Organisation();
        /*
         * Class<?> clazz = null; String serviceClassName = null; String deptCode = null; Object dynamicServiceInstance = null;
         */

        TbServiceReceiptMasEntity receiptData = waterRepository.getreceiptDataByReceiptNumAndLocId(locId, rcptNum);
        if (receiptData != null) {
            modeDto = new CommonChallanPayModeDTO();
            organisation.setOrgid(receiptData.getOrgId());

            Set<TbSrcptModesDetEntity> receiptModeDetail = receiptData.getReceiptModeDetail();
            if (receiptModeDetail != null && !receiptModeDetail.isEmpty()) {
                Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagC, "PAY", organisation)
                        .getLookUpId();
                List<TbSrcptModesDetEntity> receiptModeList = new ArrayList<TbSrcptModesDetEntity>(receiptModeDetail);

                receiptModeList = receiptModeList.stream()
                        .filter(TbSrcptModesDetEntity -> TbSrcptModesDetEntity.getCpdFeemode().equals(lookUpId))
                        .collect(Collectors.toList());
                if (receiptModeList != null && !receiptModeList.isEmpty()) {
                    TbSrcptModesDetEntity entity = receiptModeList.get(0);
                    modeDto.setAmount(entity.getRdAmount().doubleValue());
                } else {
                    modeDto.setErrorMesg("No Cash Payment Is Done For Entered Receipt Number");
                }

            }
            modeDto.setReceiptAmouont(receiptData.getRmAmount().longValue());
            modeDto.setReceiptDate(receiptData.getRmDate());
            if (receiptData.getAdditionalRefNo() != null) {
                TbWtCsmrInfoEntity csmrEntity = waterRepository
                        .fetchConnectionByCsIdn(Long.valueOf(receiptData.getAdditionalRefNo()), receiptData.getOrgId());
                if (csmrEntity != null) {
                    modeDto.setCcnNum(csmrEntity.getCsCcn());
                    modeDto.setCcnName(csmrEntity.getCsName());
                }
            }
        }

        return modeDto;
    }

        @Override
        public TbWtCsmrInfoDTO fetchConnectionByCsIdn(Long csId, Long orgid) {
                TbWtCsmrInfoDTO csmrDto = new TbWtCsmrInfoDTO();
                 TbWtCsmrInfoEntity csmrEntity = waterRepository
                 .fetchConnectionByCsIdn(csId, orgid);
                 
                 BeanUtils.copyProperties(csmrEntity, csmrDto);
                 return csmrDto;
        }
        
        @Override
    public RequestDTO getConsumerDetailsForReceipt(Long ccnId, Long orgId) {
        RequestDTO custDto = new RequestDTO();
        TbWtOldCcnMasterEntity oldCcnMas = waterRepository.getPriorCcnDetailsByCsId(ccnId, orgId);

        if (oldCcnMas != null) {
            OldCcnAddressEntity address = oldCcnMas.getOldCcnAddress();
            custDto.setBinder(oldCcnMas.getOldCcnBinder());
            custDto.setFolio(oldCcnMas.getOldCcnFolio());
            custDto.setSacNo(oldCcnMas.getOldSacNo());
            custDto.setCcnNumber(oldCcnMas.getOldCcnNumber());
            custDto.setAreaName(address.getCsOldAddLine1() + MainetConstants.operator.COMMA
                    + address.getCsOldAddLine2() + MainetConstants.operator.COMMA + address.getCsOldAddLine3()
                    + MainetConstants.operator.COMMA + address.getCsOldAddLine4());
            custDto.setMobileNo(oldCcnMas.getOldCcnContactName());
            custDto.setfName(replaceNull(oldCcnMas.getOldCcnName()));
            custDto.setLocId(oldCcnMas.getOldCcnLocation());
            return custDto;
        } else {
            TbWtCsmrInfoEntity csmrInfoData = waterRepository.getCcnDetailsByCsId(ccnId, orgId);
            if (csmrInfoData != null) {
                TbWtCsmrAddEntity address = csmrInfoData.getAddress();
                custDto.setBinder(csmrInfoData.getCsCodDwzId2());
                custDto.setFolio(csmrInfoData.getCsCodDwzId3());
                custDto.setfName(csmrInfoData.getCsName());
                custDto.setSacNo(csmrInfoData.getPmPropNo());
                custDto.setCcnNumber(csmrInfoData.getCsCcn());

                custDto.setAreaName(replaceNull(address.getCsAddressLine1()) + MainetConstants.operator.COMMA
                        + replaceNull(address.getCsAddressLine2()) + MainetConstants.operator.COMMA + replaceNull(address.getCsAddressLine3())
                        + MainetConstants.operator.COMMA + replaceNull(address.getCsAddressLine4()));
                custDto.setfName(replaceNull(csmrInfoData.getCsName()) +MainetConstants.WHITE_SPACE +  replaceNull(csmrInfoData.getCsMname()) + MainetConstants.WHITE_SPACE + replaceNull(csmrInfoData.getCsLname()));
                custDto.setLocId(csmrInfoData.getLocId());
                return custDto;
            } else {
                return null;
            }
        }
    }
    
        
        
        @SuppressWarnings("unchecked")
        @Override
        @Transactional(readOnly = true)
        @POST
        @Path("/getPrintChallanReport")
        public TbprintChallanDTO getPrintChallanReport(@RequestBody TbprintChallanDTO tbprintChallanDTO) {
                Map oParms = new HashMap();
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                                + MainetConstants.WINDOWS_SLASH;
                String fileName = null;
                if (tbprintChallanDTO.getApplicationId() != 0) {
                        fileName = MainetConstants.challanJasperFiles.CHALLAN_NEW_WATER.getColDescription();
                        oParms.put("APPLICATION_ID", tbprintChallanDTO.getApplicationId().toString());
                }
                final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.WINDOWS_SLASH;

                byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
                tbprintChallanDTO.setBytes(bytes);
                return tbprintChallanDTO;

        }

        @Override
        @Transactional(readOnly = true)
        public List<Object[]> fetchAllConnections() {
                return  waterRepository.fetchAllConnections();
        }
           
        @Override
        @Transactional
        @WebMethod(exclude = true)
        public void saveConnLinkDLinkDetails(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO) {
                TbWtCcnLinkInfo entity = new TbWtCcnLinkInfo();
                try {
                        BeanUtils.copyProperties(tbWtCcnLinkInfoDTO, entity);
                        waterRepository.saveCcnLinkDLinkDetails(entity);
                        String refId = tbWtCcnLinkInfoDTO.getCcnNumber() + MainetConstants.WINDOWS_SLASH + "CLD"
                                        + MainetConstants.WINDOWS_SLASH + entity.getCcnLinkDlinkId();
                        tbWtCcnLinkInfoDTO.setRefId(refId);
                        initiateWorkFlowForCcnLink(tbWtCcnLinkInfoDTO);
                } catch (Exception e) {
                        throw new FrameworkException("Exception During Saving Or Initiate Workflow For CCN Link-DLink.", e);
                }
        }

        
        @Override
        @WebMethod(exclude = true)
        public void initiateWorkFlowForCcnLink(final TbWtCcnLinkInfoDTO requestDTO) {
                boolean checklist = false;
                ApplicantDetailDTO applicant = new ApplicantDetailDTO();
                ApplicationMetadata applicationData = new ApplicationMetadata();
                applicationData.setReferenceId(requestDTO.getRefId());
                applicationData.setIsCheckListApplicable(checklist);
                applicationData.setOrgId(requestDTO.getOrgId());
                applicant.setServiceId(requestDTO.getServiceId());
                applicant.setDepartmentId(requestDTO.getDeptId());
                applicant.setUserId(requestDTO.getUserId());
                LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(requestDTO.getLocId(),
                                requestDTO.getDeptId());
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
                commonService.initiateWorkflowfreeService(applicationData, applicant);
        }

        @Override
        @Transactional(readOnly = true)
        public TbWtCcnLinkInfoDTO getConLinkDLinkDetailsByReferenceNo(String refNumber, Long locId) {
                TbLocationMas locMas = iLocationMasService.findById(locId);
                String[] data = refNumber.split(MainetConstants.WINDOWS_SLASH);
                Long connLinkDlinkId = Long.valueOf(data[2].toString());
                String ccnNo = data[0].toString();
                TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO = new TbWtCcnLinkInfoDTO();
                TbWtCcnLinkInfo entity = waterRepository.getCcnLinkDLinkDetailsById(connLinkDlinkId);
                if (entity != null) {
                        BeanUtils.copyProperties(entity, tbWtCcnLinkInfoDTO);
                        tbWtCcnLinkInfoDTO.setRefId(refNumber);
                        tbWtCcnLinkInfoDTO.setCcnNumber(ccnNo);
                        TbWtCsmrInfoDTO csmrDto = fetchCcDataByCcn(ccnNo, locId);
                        if (csmrDto != null) {
                                tbWtCcnLinkInfoDTO.setCsName(csmrDto.getCsName());
                                tbWtCcnLinkInfoDTO.setCutStatus(csmrDto.getCutStatus());
                                tbWtCcnLinkInfoDTO.setWard(locMas.getLocNameEng());
                                tbWtCcnLinkInfoDTO.setLocId(locId);
                        }
                }
                return tbWtCcnLinkInfoDTO;
        }

        @Override
        @Transactional
        public boolean saveDecision(Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,
                        TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO) {

                boolean flagConnLinkDlink = false;
                boolean flag = false;
                ServiceMaster sm = serviceMasterService
                                .getServiceMasterByShortCode(MainetConstants.Water.CONN_LINK_DLINK_SHORT_CODE, orgId);

                if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                        if (tbWtCcnLinkInfoDTO.getAddRemoveCode().equals(MainetConstants.FlagA)) {
                                tbWtCcnLinkInfoDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnLinkInfoDTO.setAprvDt(new Date());
                                tbWtCcnLinkInfoDTO.setAprvFlag(MainetConstants.FlagA);
                                // updateFlagCcn=waterRepository.updateCsmrInfoFromConnLinkDLink(tbWtCcnLinkInfoDTO);
                                TbWtCsmrInfoDTO ccnMaster = fetchCCNConsumerDataByCcn(tbWtCcnLinkInfoDTO.getCcnNumber(),
                                                tbWtCcnLinkInfoDTO.getLocId());
                                if (ccnMaster != null) {
                                        TbWtCsmrInfoEntity entity = new TbWtCsmrInfoEntity();
                                        TbWtCsmrAddEntity addressEntity = new TbWtCsmrAddEntity();
                                        Organisation organisation = new Organisation();
                                        organisation.setOrgid(ccnMaster.getOrgId());
                                        BeanUtils.copyProperties(ccnMaster.getAddress(), addressEntity);
                                        BeanUtils.copyProperties(ccnMaster, entity);
                                        addressEntity.setCsIdn(entity);
                                        if (ccnMaster.getCsEsWaterReq() != null) { //Defect. #125752
                                            entity.setCsEsWaterReq(ccnMaster.getCsEsWaterReq().longValue());
                                        }
                                        if (ccnMaster.getFqID() != null) {
                                            entity.setCsBillScheduleId(ccnMaster.getFqID());
                                        }
                                        if (ccnMaster.getCsDisCap() != null) {
                                            entity.setCsDisCap(ccnMaster.getCsDisCap().longValue());
                                        }
                                        entity.setAddress(addressEntity);
                                        entity.setCsLink(tbWtCcnLinkInfoDTO.getCsLink());
                                        TbWtCsmrInfoEntity parentMaster = waterRepository
                                                        .fetchCCNDetailByLocIdandCCN(tbWtCcnLinkInfoDTO.getCsLink(), tbWtCcnLinkInfoDTO.getLocId());
                                        if (parentMaster != null) {
                                                entity.setCsParentId(parentMaster);
                                        }
                                        waterServiceRepository.save(entity);
                                }
                                flagConnLinkDlink = waterRepository.updateConnLinkDLinkApprovalDetails(tbWtCcnLinkInfoDTO);

                                if (flagConnLinkDlink) {
                                        flag = true;
                                }
                        } else if (tbWtCcnLinkInfoDTO.getAddRemoveCode().equals(MainetConstants.FlagR)) {
                                tbWtCcnLinkInfoDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnLinkInfoDTO.setAprvDt(new Date());
                                tbWtCcnLinkInfoDTO.setAprvFlag(MainetConstants.FlagA);
                                //tbWtCcnLinkInfoDTO.setCsLink(null);
                                //tbWtCcnLinkInfoDTO.setCsLinkCsId(null);
                                /*waterRepository.updateCsmrLink(tbWtCcnLinkInfoDTO.getCcnNumber());*/
                                waterRepository.updateCsmrInfoFromConnLinkDLink(tbWtCcnLinkInfoDTO);
                                flagConnLinkDlink = waterRepository.updateConnLinkDLinkApprovalDetails(tbWtCcnLinkInfoDTO);

                                if (flagConnLinkDlink) {
                                        flag = true;
                                }
                        }
                } else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
                        tbWtCcnLinkInfoDTO.setAprvFlag(MainetConstants.FlagR);
                        flagConnLinkDlink = waterRepository.updateConnLinkDLinkRejectionDetails(tbWtCcnLinkInfoDTO);
                        if (flagConnLinkDlink) {
                                flag = true;
                        }
                }
                if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)
                                || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)
                                || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)
                                || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
                        iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
                        flag = true;
                }
                return flag;
        }

    @Override
    @Transactional
    public void saveEditCcnData(List<TbWtCsmrInfoDTO> csmrInfoList) {
        List<TbWtCsmrAddEntity> addressList = new ArrayList<>();
        for (TbWtCsmrInfoDTO ccnMaster : csmrInfoList) {
            TbWtCsmrInfoEntity entity = new TbWtCsmrInfoEntity();
            TbWtCsmrAddEntity addressEntity = new TbWtCsmrAddEntity();
            BeanUtils.copyProperties(ccnMaster.getAddress(), addressEntity);
            BeanUtils.copyProperties(ccnMaster, entity);
            addressEntity.setCsIdn(entity);
            if (ccnMaster.getCsEsWaterReq() != null) {//Defect. #125752
                entity.setCsEsWaterReq(ccnMaster.getCsEsWaterReq().longValue());
            }
            if (ccnMaster.getFqID() != null) {
                entity.setCsBillScheduleId(ccnMaster.getFqID());
            }
            if (ccnMaster.getCsDisCap() != null) {
                entity.setCsDisCap(ccnMaster.getCsDisCap().longValue());
            }
            if (ccnMaster.getParentId() != null && ccnMaster.getCsLink() != null) {
                TbWtCsmrInfoEntity newEntity = new TbWtCsmrInfoEntity();
                newEntity.setCsIdn(ccnMaster.getParentId());
                entity.setCsParentId(newEntity);
            }
            entity.setAddress(addressEntity);
            addressList.add(addressEntity);
            waterServiceRepository.save(entity);
        }
    }
        @Override
        @Transactional(readOnly = true)
        public List<SMSAndEmailDTO> fetchCustomDetailsForSendingSmsAndEmail() {
                List<SMSAndEmailDTO> smsEmailDtoList = new ArrayList<>();
                List<TbWtCustomSmsEmailSendEntity> list = waterRepository.fetchCustomDetailsForSendingSmsAndEmail();
                if (list != null && !list.isEmpty()) {
                        list.forEach(entity -> {
                                SMSAndEmailDTO smsEmailDto = new SMSAndEmailDTO();
                                if (entity.getApmApplicationId() != null) {
                                        try {
                                            smsEmailDto.setAppNo(EncryptionAndDecryption.encrypt(String.valueOf(entity.getApmApplicationId())));
                                        } catch (IllegalBlockSizeException e) {
                                            // TODO Auto-generated catch block
                                            e.printStackTrace();
                                        }
                                }
                                if (entity.getCsCcn() != null && !entity.getCsCcn().isEmpty()) {
                                        smsEmailDto.setConNo(entity.getCsCcn());
                                }
                                if (entity.getMobileNumber() != null && !entity.getMobileNumber().isEmpty()) {
                                        smsEmailDto.setMobnumber(entity.getMobileNumber());
                                }
                                if (entity.getEmailId() != null && !entity.getEmailId().isEmpty()) {
                                        smsEmailDto.setEmail(entity.getEmailId());
                                }
                                if (entity.getAmount() != null) {
                                        smsEmailDto.setAmount(entity.getAmount());
                                }
                                
                                /*FieldF1  And FieldF2 For Future Double Value*/
                                if (entity.getFieldF1() != null) {
                                        smsEmailDto.setObjectionNo(String.valueOf(entity.getFieldF1()));
                                }
                                if (entity.getFieldF2() != null) {
                                        smsEmailDto.setPropertyNo(String.valueOf(entity.getFieldF2()));
                                }
                                
                                /*FieldF3  And FieldF4 For Future String Value*/
                                if (entity.getFieldF3() != null && !entity.getFieldF3().isEmpty()) {
                                        smsEmailDto.setV_marked_you(entity.getFieldF3());
                                        smsEmailDto.setAppName(entity.getFieldF3());
                                }
                                if (entity.getFieldF4() != null && !entity.getFieldF4().isEmpty()) {
                                        smsEmailDto.setV_muncipality_name(entity.getFieldF4());
                                }
                                
                                /*FieldF5  And FieldF6 For Future Date Value*/
                                if (entity.getFieldF5() != null) {
                                        smsEmailDto.setV_out_acct_date(Utility.dateToString(entity.getFieldF5()));
                                }
                                if (entity.getFieldF6() != null) {
                                        smsEmailDto.setV_out_reg_date(Utility.dateToString(entity.getFieldF6()));
                                }
                                smsEmailDto.setUserId(1l);
                                smsEmailDtoList.add(smsEmailDto);
                        });
                }
                return smsEmailDtoList;
        }
        @Override
        @Transactional(readOnly = true)
        public TbCfcApplicationMstEntity fetchIdnDetails(String idnNumber, Long locId) {
                return newWaterRepository.getApplicantDetailsByIdnNumber(idnNumber, locId);
        }

        @Override
        @Transactional(readOnly = true)
        public Object fetchConnectionByIdnNumber(String idnNumber) {
                return newWaterRepository.fetchConnectionByIdnNumber(idnNumber);
        }

        @Override
        @Transactional
        public boolean updateCcnIdnNumber(String csCcn, Long idnNumber) {
                return newWaterRepository.updateCcnIdnNumberInCsmrInfo(csCcn, idnNumber);
        }
        @Override
        @Transactional
        @WebMethod(exclude = true)
        public void saveCcnStatusDetails(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
                TbWtCcnStatusQuotaInfo entity = new TbWtCcnStatusQuotaInfo();
                try {
                        BeanUtils.copyProperties(tbWtCcnStatusQuotaDTO, entity);
                        waterRepository.saveCcnStatusQuataDetails(entity);
                        String refId = tbWtCcnStatusQuotaDTO.getCsCcn() + MainetConstants.WINDOWS_SLASH + tbWtCcnStatusQuotaDTO.getServiceShortName()
                                        + MainetConstants.WINDOWS_SLASH + entity.getCcnStatusQuotaId();
                        tbWtCcnStatusQuotaDTO.setRefId(refId);
                        initiateWorkFlowForCcnStatusUpdate(tbWtCcnStatusQuotaDTO);
                } catch (Exception e) {
                        throw new FrameworkException("Exception During Saving Or Initiate Workflow For CCN Status/C10 Edit.", e);
                }

        }

        @Override
        @WebMethod(exclude = true)
        public void initiateWorkFlowForCcnStatusUpdate(TbWtCcnStatusQuotaDTO requestDTO) {
                boolean checklist = false;
                ApplicantDetailDTO applicant = new ApplicantDetailDTO();
                ApplicationMetadata applicationData = new ApplicationMetadata();
                applicationData.setReferenceId(requestDTO.getRefId());
                applicationData.setIsCheckListApplicable(checklist);
                applicationData.setOrgId(requestDTO.getOrgId());
                applicant.setServiceId(requestDTO.getServiceId());
                applicant.setDepartmentId(requestDTO.getDeptId());
                applicant.setUserId(requestDTO.getUserId());
                LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(requestDTO.getLocId(),
                                requestDTO.getDeptId());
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
                                /* Changes For Uploading Documents */

                if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                        final RequestDTO requestDTO1 = new RequestDTO();
                
                        
                        requestDTO1.setDeptId(requestDTO.getDeptId());
                        requestDTO1.setOrgId(requestDTO.getOrgId());
                        requestDTO1.setServiceId(requestDTO.getServiceId());
                        requestDTO1.setUserId(requestDTO.getUserId());
                        requestDTO1.setReferenceId(requestDTO.getRefId());
                        String dirPath = null;
                        final StringBuilder builder = new StringBuilder();
                        builder.append(requestDTO.getOrgId()).append(File.separator)
                                        .append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD))
                                        .append(File.separator).append(requestDTO.getServiceId()).append(File.separator)
                                        .append(requestDTO.getRefId());
                        requestDTO1.setLangId(Long.valueOf(requestDTO.getLangId()));
                        fileUpload.doFileUpload(requestDTO.getDocumentList(), requestDTO1);
                }
                if(requestDTO.getServiceShortName().equals(MainetConstants.Water.EDIT_CCN_STATUS_SHORT_CODE) || requestDTO.getServiceShortName().equals(MainetConstants.Water.CCN_IDN_LINK_SHORT_CODE) ||requestDTO.getServiceShortName().equals(MainetConstants.Water.EDIT_CONSUMER_DETAILS_SHORT_CODE)) {
                        commonService.initiateWorkflowfreeService(applicationData, applicant);
                }else {
                        priorTo2001BillEditDetailService.initiateCommonWorkflowfreeService(applicationData, applicant, requestDTO.getSectionId());
                }
                
                

        }

        @Override
        @Transactional(readOnly = true)
        public TbWtCcnStatusQuotaDTO getCcnStatusQuotaDetailsByReferenceNo(String refNumber, Long locId) {

                String[] data = refNumber.split(MainetConstants.WINDOWS_SLASH);
                Long connLinkDlinkId = Long.valueOf(data[2].toString());
                TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO = new TbWtCcnStatusQuotaDTO();
                TbWtCcnStatusQuotaInfo entity = waterRepository.getCcnStatusQuotaDetailsById(connLinkDlinkId);
                if (entity != null) {
                        BeanUtils.copyProperties(entity, tbWtCcnStatusQuotaDTO);
                        tbWtCcnStatusQuotaDTO.setRefId(refNumber);
                }
                return tbWtCcnStatusQuotaDTO;
        }

        @Override
        @Transactional
        public boolean saveDecisionAndCcnStatusQuotaDetails(Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,
                        TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO, String serviceShortCode) {
                boolean flagConnLinkDlink = false;
                boolean flag = false;
                ServiceMaster sm = serviceMasterService.getServiceMasterByShortCode(serviceShortCode, orgId);
                if (serviceShortCode.equals(MainetConstants.Water.EDIT_CCN_STATUS_SHORT_CODE)) {

                        if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                                tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagA);
                                flagConnLinkDlink = waterRepository.updateEditCcnQuotaDetails(tbWtCcnStatusQuotaDTO);
                                if (flagConnLinkDlink) {
                                        boolean updateMasterFlag = waterRepository.updateCcnStatusInCsmrInfo(tbWtCcnStatusQuotaDTO);
                                        if (updateMasterFlag) {
                                                flag = true;
                                        }
                                }
                        } else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
                                tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagR);
                                flagConnLinkDlink = waterRepository.updateEditCcnQuotaDetails(tbWtCcnStatusQuotaDTO);
                                if (flagConnLinkDlink) {
                                        flag = true;
                                }
                        }

                } else if (serviceShortCode.equals(MainetConstants.Water.EDIT_CCN_C10_VALUE_SHORT_CODE)) {
                        if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                                tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagA);
                                flagConnLinkDlink = waterRepository.updateEditCcnQuotaDetails(tbWtCcnStatusQuotaDTO);
                                if (flagConnLinkDlink) {
                                        boolean updateMasterFlag = waterRepository.updateCcnC10ValueInCsmrInfo(tbWtCcnStatusQuotaDTO);
                                        if (updateMasterFlag) {
                                                flag = true;
                                        }
                                }
                        } else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
                                tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagR);
                                flagConnLinkDlink = waterRepository.updateEditCcnQuotaDetails(tbWtCcnStatusQuotaDTO);
                                if (flagConnLinkDlink) {
                                        flag = true;
                                }
                        }

                }else if (serviceShortCode.equals(MainetConstants.Water.CCN_IDN_LINK_SHORT_CODE)) {
                        if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                                tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagA);
                                flagConnLinkDlink = waterRepository.updateEditCcnQuotaDetails(tbWtCcnStatusQuotaDTO);
                                if (flagConnLinkDlink) {
                                        boolean updateMasterFlag =newWaterRepository.updateCcnIdnNumberInCsmrInfo(tbWtCcnStatusQuotaDTO.getCsCcn(), tbWtCcnStatusQuotaDTO.getCsCcnIdnId());
                                        if (updateMasterFlag) {
                                                flag = true;
                                        }
                                }
                        } else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
                                tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagR);
                                flagConnLinkDlink = waterRepository.updateEditCcnQuotaDetails(tbWtCcnStatusQuotaDTO);
                                if (flagConnLinkDlink) {
                                        flag = true;
                                }
                        }

                }


                if (flag && (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)
                                || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)
                                || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)
                                || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK))) {
                        iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
                        flag = true;
                }
                return flag;
        }

        @Transactional(readOnly = true)
        @Override
        public boolean getEditCcnStatusQuotaAprv(String ccnNumber,String flag) {
                Object result = waterRepository.getEditCcnStatusQuotaAprv(ccnNumber,MainetConstants.Water.APPROVAL_STATUS_PENDING,flag);
                boolean aprvFlag = false;
                if (result != null) {
                        if (result.toString().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
                                aprvFlag = true;
                        } else {
                                aprvFlag = false;
                        }
                } 
                return aprvFlag;
        }
        @Transactional
        @Override
        public TbCfcApplicationMstEntity getApplicantDetailsByAppID(String AppId) {

                return newWaterRepository.getApplicantDetailsByAppID(AppId);
        }

        @Transactional(readOnly = true)
        @Override
        
        public boolean getCcnIdnApprovalStatus(String idnNumber, String flag) {
                Object result = waterRepository.getCcnIdnApprovalStatus(idnNumber,MainetConstants.Water.APPROVAL_STATUS_PENDING,flag);
                boolean aprvFlag = false;
                if (result != null) {
                        if (result.toString().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
                                aprvFlag = true;
                        } else {
                                aprvFlag = false;
                        }
                } 
                return aprvFlag;
        }
        
        
        @Transactional
        private void initiateWorkFlowForFreeService(TbWtCsmrInfoDTO requestDTO,Employee emp) {
                boolean checklist = false;
                ApplicantDetailDTO applicant = new ApplicantDetailDTO();
                ApplicationMetadata applicationData = new ApplicationMetadata();
                TaskAssignment requesterTaskAssignment = new TaskAssignment();
                String refNumber = requestDTO.getCsCcn() + MainetConstants.WINDOWS_SLASH + requestDTO.getEditCsIdn();
                applicationData.setReferenceId(refNumber);
                applicationData.setIsCheckListApplicable(checklist);
                ServiceMaster serviceMaster = serviceMasterService.getServiceMasterByShortCode(
                                MainetConstants.Water.EDIT_CONNECTION_MASTER_SHORT_CODE, requestDTO.getOrgId());
                Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
                applicationData.setOrgId(requestDTO.getOrgId());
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

                String processName = serviceMasterService.getProcessName(applicantDetailsDto.getServiceId(),
                                applicationData.getOrgId());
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
                assignment.setUrl(MainetConstants.Water.EDIT_CONNECTION_MATER);
                List<Long> smfId = forfeitureAdjustmentRepository.getSMFIdByUrl(MainetConstants.Water.EDIT_CONNECTION_MATER);
                if (!smfId.isEmpty()) {
                        assignment.setServiceEventId(smfId.get(0));
                } else {
                        throw new FrameworkException("Exception while fetching sysmod function For :"+ MainetConstants.ForfeitureAdjustment.EDIT_CONNECTION_MATER);
                }
                return assignment;
        }
                
         @Override
         @Transactional
         public TbWtCsmrInfoDTO fetchCcDataforPendingEditApproval(String ccn, Long locId) {
                TbWtCsmrInfoDTO csmeInfoDto = new TbWtCsmrInfoDTO();
                
                TbWTCsmrInfoEditEntity entity = waterRepository.getccnDetailsforPendingApproval(ccn, locId);
                
                Organisation organisation = null;
                if (entity != null) {
                    BeanUtils.copyProperties(entity, csmeInfoDto);
                    if(entity.getOldOwnership() != null) {
                    csmeInfoDto.setOldOwnership(entity.getOldOwnership().toString());  
                    }
                    if(csmeInfoDto.getCsMeteredCcn()!=null) {
                    	csmeInfoDto.setMeterNonMeter(CommonMasterUtility.getCPDDescription(csmeInfoDto.getCsMeteredCcn(),PrefixConstants.D2KFUNCTION.ENGLISH_DESC,csmeInfoDto.getOrgId() ));
                		}
                    
                    if (csmeInfoDto.getMeterNonMeter() != null && (csmeInfoDto.getMeterNonMeter().equals(MainetConstants.MeterType.NM.getColDescriptions()))){
                        
                     	 
                 		 
                        
                    	String meterNo=MainetConstants.NewWaterServiceConstants.DEFAULT_METER_NUMBER;
                    	csmeInfoDto.setMeterNo(meterNo);
                       
                  
                   
                    	Long mMake =CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.UCN,MainetConstants.NewWaterServiceConstants.METER_MAKE, csmeInfoDto.getOrgId());
                    	if (mMake != null) {
                    		csmeInfoDto.setMmMake(mMake.toString());
                    	}
                    
                    	Long mOwnership=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.UNMETERED,MainetConstants.NewWaterServiceConstants.METER_OWNERSHIP, csmeInfoDto.getOrgId());
                    	if (mOwnership != null) {
                    		csmeInfoDto.setMmOwnerShip(mOwnership.toString());
                    	}
                    
                    
                    	Long mSize=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.DEFAULT_METER_SIZE,MainetConstants.NewWaterServiceConstants.METER_SIZE,csmeInfoDto.getOrgId());
                    	if (mSize!= null) {
                    		csmeInfoDto.setMmMtrSize(mSize);
                         }
                    	 
                    
                    }
                    
                    organisation = new Organisation();
                    organisation.setOrgid(entity.getOrgId());
                    if (entity.getCsEsWaterReq() != null) {
                        csmeInfoDto.setCsEsWaterReq(entity.getCsEsWaterReq().doubleValue());
                    }
                    csmeInfoDto.setFqID(entity.getCsBillScheduleId());
                    if (entity.getCsDisCap() != null) {
                        csmeInfoDto.setCsDisCap(entity.getCsDisCap().doubleValue());
                    }
                    csmeInfoDto.setCsCcnCategory1(entity.getCsCcnCategory1());
                    csmeInfoDto.setCsFromDt(entity.getCsFromDt());
                    csmeInfoDto.setCsToDt(entity.getCsToDt());
                    if (entity.getCsRateCode() != null) {
                        csmeInfoDto.setRateCode(entity.getCsRateCode().toString());
                    }
                    csmeInfoDto.setRule(entity.getRule());
                    csmeInfoDto.setCsMeterSize(entity.getCsMeterSize());
                    csmeInfoDto.setConnectionDate(Utility.dateToString(entity.getCsDate()));
                    
                    if(entity.getCsParentId()!=null) {
                        csmeInfoDto.setParentId(entity.getCsParentId());
                    }

                    /*
                     * var requiremnt = $("#waterRe").val(); if(requiremnt!=undefined||requiremnt!=""||requiremnt!=0){ var c10KL =
                     * Math.round((requiremnt / 1000) * 10) $("#csQuotaKl").val(c10KL); }
                     */
                    /*
                     * if (entity.getCsEsWaterReq() != null) { Long c10KL = Math.round((csmeInfoDto.getCsEsWaterReq() / 1000) * 10);
                     * csmeInfoDto.setCsQuotaKl(c10KL); }
                     */
                    // Fetching meter master data
                    if (entity.getCsMeteredCcn() != null) {
                        //String meterType = CommonMasterUtility.getNonHierarchicalLookUpObjectByPrefix(entity.getCsMeteredCcn(),organisation.getOrgid(),MainetConstants.NewWaterServiceConstants.WMN).getLookUpCode();
                                        if (entity.getCsMeterId() != null) {
                                        	if(entity.getOldMtrNO() == null) {
                                                TbMeterMasEntity metermas = waterRepository.getMeterMasterByMeterId(entity.getCsMeterId());
                                                if (metermas != null) {
                                                        csmeInfoDto.setMeterNo(metermas.getMmMtrno());
                                                        if (metermas.getMmOwnership() != null) {
                                                                String mmowner = CommonMasterUtility
                                                                                .getNonHierarchicalLookUpObject(metermas.getMmOwnership(), organisation)
                                                                                .getLookUpCode();
                                                                csmeInfoDto.setMmOwnerShip(mmowner);
                                                        }
                                                        if (metermas.getMmMtrmake() != null) {
                                                                String mtrMake = CommonMasterUtility
                                                                                .getNonHierarchicalLookUpObject(Long.valueOf(metermas.getMmMtrmake()), organisation)
                                                                                .getDescLangFirst();
                                                                csmeInfoDto.setMmMake(mtrMake);
                                                        }

                                                        if (metermas.getMmInitialReading() != null)
                                                                csmeInfoDto.setInitialReading(metermas.getMmInitialReading().longValue());
                                                        if (metermas.getMaxMeterRead() != null)
                                                                csmeInfoDto.setActualReading(metermas.getMaxMeterRead().longValue());
                                                        if (metermas.getMmMeterSizeId() != null) {
                                                                String mtrSize = CommonMasterUtility
                                                                                .getNonHierarchicalLookUpObject(metermas.getMmMeterSizeId(), organisation)
                                                                                .getDescLangFirst();
                                                                csmeInfoDto.setMmMtrSize(Long.valueOf(mtrSize));
                                                        }
                                                        if (metermas.getManufacturingYearId() != null) {
                                                         	String manufacturingYear = CommonMasterUtility
                                             						.getNonHierarchicalLookUpObject(metermas.getManufacturingYearId(), organisation).getLookUpDesc();
                                                         	csmeInfoDto.setManufacturingYear(manufacturingYear);                                            
                                                         }
                                                }
                                        	}else{
                                        		if (entity.getCsMeterId() != null) {
                                        		 TbMeterMasEntity metermas = waterRepository.getMeterMasterByMeterId(entity.getCsMeterId());
                                        		 
                                        		 if (csmeInfoDto.getMeterNo() != null) {
                                                    csmeInfoDto.setMeterNo(csmeInfoDto.getMeterNo());
                                                 
                                                   }
                                                 if (csmeInfoDto.getMmOwnerShip()!= null) {
                                                         String mmowner = CommonMasterUtility
                                                                         .getNonHierarchicalLookUpObject(Long.valueOf(csmeInfoDto.getMmOwnerShip()), organisation)
                                                                         .getLookUpCode();
                                                         csmeInfoDto.setMmOwnerShip(mmowner);
                                                 }
                                                 if (csmeInfoDto.getMmMake() != null) {
                                                         String mtrMake = CommonMasterUtility
                                                                         .getNonHierarchicalLookUpObject(Long.valueOf(csmeInfoDto.getMmMake()), organisation)
                                                                         .getDescLangFirst();
                                                         csmeInfoDto.setMmMake(mtrMake);
                                                 }

                                                 if (metermas.getMmInitialReading() != null)
                                                         csmeInfoDto.setInitialReading(metermas.getMmInitialReading().longValue());
                                                 if (metermas.getMaxMeterRead() != null)
                                                         csmeInfoDto.setActualReading(metermas.getMaxMeterRead().longValue());
                                                 if (csmeInfoDto.getMmMtrSize() != null) {
                                                         String mtrSize = CommonMasterUtility
                                                                         .getNonHierarchicalLookUpObject(csmeInfoDto.getMmMtrSize(), organisation)
                                                                         .getDescLangFirst();
                                                         csmeInfoDto.setMmMtrSize(Long.valueOf(mtrSize));
                                                 }
                                                 if (metermas.getManufacturingYearId() != null) {
                                                 	String manufacturingYear = CommonMasterUtility
                                     						.getNonHierarchicalLookUpObject(metermas.getManufacturingYearId(), organisation).getLookUpDesc();
                                                 	csmeInfoDto.setManufacturingYear(manufacturingYear);                                            
                                                 }
                                        		}
                                        		
                                        	}
                                        		
                                        }

                    }
                    return csmeInfoDto;
                } else {
                    return null;
                }

            }
         
         


        //New Code Added For Save Data And Initiate Workflow For Consumer Edit--Manish Chaurasiya
                @Override
                @Transactional
                @WebMethod(exclude = true)
                public boolean saveConsumerEditData(TbWtCsmrInfoDTO dto,final TbWtCcnStatusQuotaDTO requestDTO) {
                        TbWtCsmrAddEditEntity entity = new TbWtCsmrAddEditEntity();
                        try {
                                BeanUtils.copyProperties(dto.getAddress(), entity);
                                entity.setCsTitle(dto.getCsTitle());//Enhancement #127269
                                entity.setCsName(dto.getCsName());
                                entity.setCsMname(dto.getCsMname());
                                entity.setCsLname(dto.getCsLname());
                                entity.setSacNumber(dto.getPmPropNo());
                                entity.setAprvFlag(requestDTO.getAprvFlag());
                                entity.setCreatedBy(requestDTO.getCreatedBy());
                                entity.setCreatedDate(requestDTO.getCreateDateTime());
                                entity.setCsIdn(dto.getCsIdn());
                                entity.setCsOldContactPerson(dto.getCsOldContactPerson());//Enhancement #144482
                                entity.setSacAddress(dto.getSacAddress());
                                waterRepository.saveConsumerEditDetails(entity);
                                TbWtCsmrInfoEntity csmr = new TbWtCsmrInfoEntity();
                                BeanUtils.copyProperties(dto, csmr);                                
                                final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
                                hist.setApmApplicationId(csmr.getApmApplicationId());
                                hist.setOrgId(csmr.getOrgId());                                
                                auditService.createHistory(csmr, hist);
                                String refId = dto.getCsCcn()+ MainetConstants.WINDOWS_SLASH + requestDTO.getServiceShortName() + MainetConstants.WINDOWS_SLASH + entity.getCsAddEditId();
                                requestDTO.setRefId(refId);
                                initiateWorkFlowForCcnStatusUpdate(requestDTO);
                        } catch (Exception e) {
                                throw new FrameworkException("Exception During Saving Or Initiate Workflow For Consumer Edit.", e);
                        }
                        return true;
                }



                //New Code Added-- Show Details and Bind Data Into Connection Master for Approval Screen --Manish Chaurasiya
            @Override
            @Transactional
                public TbWtCsmrInfoDTO getEditConsumerDetailsByReferenceNo(String refNumber, Long locId) {
                        String[] data = refNumber.split(MainetConstants.WINDOWS_SLASH);
                        Long csEditAddId = Long.valueOf(data[2].toString());
                        String ccnNumber=data[0].toString();
                        TbWtCsmrAddEditEntity tbWtCsmrAddEditEntity = waterRepository.getEditConsumerDetailsById(csEditAddId);
                         TbWtCsmrInfoDTO csmeInfoDto = null;
                        TbWtCsmrAddDTO addressDto = new TbWtCsmrAddDTO();
                        TbWtCsmrInfoEntity entity = waterRepository.fetchCCNDetailByLocIdandCCN(ccnNumber, locId);// waterRepository.fetchFamilyConnection(ccn);
                        Organisation organisation = null;
                        if (entity != null) {
                            csmeInfoDto = new TbWtCsmrInfoDTO();
                            BeanUtils.copyProperties(entity, csmeInfoDto);
                            if (entity.getCsEsWaterReq() != null) {//Defect. #103310
                                csmeInfoDto.setCsEsWaterReq(entity.getCsEsWaterReq().doubleValue());
                            }
                            csmeInfoDto.setFqID(entity.getCsBillScheduleId());
                            if (entity.getCsDisCap() != null) {
                                csmeInfoDto.setCsDisCap(entity.getCsDisCap().doubleValue());
                            }
                            csmeInfoDto.setAddress(addressDto);
                            if (tbWtCsmrAddEditEntity!= null) {
                                BeanUtils.copyProperties(tbWtCsmrAddEditEntity, csmeInfoDto.getAddress());
                                csmeInfoDto.setPmPropNo(tbWtCsmrAddEditEntity.getSacNumber());
                                csmeInfoDto.setCsName(tbWtCsmrAddEditEntity.getCsName());
                                csmeInfoDto.setCsMname(tbWtCsmrAddEditEntity.getCsMname());
                                csmeInfoDto.setCsLname(tbWtCsmrAddEditEntity.getCsLname());
                                csmeInfoDto.setCsTitle(tbWtCsmrAddEditEntity.getCsTitle());//Enhancement #127269
                                csmeInfoDto.setCsOldContactPerson(tbWtCsmrAddEditEntity.getCsOldContactPerson());//Enhancement #144482
                            }
                            organisation = new Organisation();
                            organisation.setOrgid(entity.getOrgId());
                        }
                        return csmeInfoDto;
                        }

                @Override
                @Transactional
                public boolean saveDecisionForEditConsumerDetails(Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,
                                TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO, TbWtCsmrInfoDTO csmrInfo, String serviceShortCode) {
                        boolean flagConnEdited = false;
                        boolean flag = false;
                        ServiceMaster sm = serviceMasterService.getServiceMasterByShortCode(serviceShortCode, orgId);
                        //If Service ShortCode Is Same Then Inside This Code
                        if (serviceShortCode.equals(MainetConstants.Water.EDIT_CONSUMER_DETAILS_SHORT_CODE)) {
                                //If Decision Is Approved Then Inside This Code
                                if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
                                        tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                        tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                        tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagA);
                                //Update Address Aprv Table Then Update Main Table
                                        flagConnEdited= waterRepository.updateEditConsumerDetails(tbWtCcnStatusQuotaDTO);
                                        if (flagConnEdited) {
                                        TbWtCsmrInfoEntity entity = new TbWtCsmrInfoEntity();
                                        TbWtCsmrAddEntity addressEntity = new TbWtCsmrAddEntity();
                                        Organisation organisation = new Organisation();
                                        organisation.setOrgid(csmrInfo.getOrgId());
                                        BeanUtils.copyProperties(csmrInfo.getAddress(), addressEntity);
                                        BeanUtils.copyProperties(csmrInfo, entity);
                                        //Defect. #103310
                                        if (csmrInfo.getCsEsWaterReq() != null) {
                                                 entity.setCsEsWaterReq(csmrInfo.getCsEsWaterReq().longValue());
                                                }
                                        if (csmrInfo.getFqID() != null) {
                                                entity.setCsBillScheduleId(csmrInfo.getFqID());
                                                }
                                        
                                        if (csmrInfo.getCsDisCap() != null) {
                                           entity.setCsDisCap(csmrInfo.getCsDisCap().longValue());
                                        }
                                        addressEntity.setCsIdn(entity);
                                        entity.setAddress(addressEntity);
                                        /*Changes Because--at the time of edit ccn master family connection id set null so changes done by manish */
                                        if(entity.getCsLink()!=null && !entity.getCsLink().isEmpty()) {
                                                 List<TbWtCsmrInfoEntity> csmrList = helpDeskService.getParentConnection(entity.getOrgId(),entity.getCsCcn());
                                             if(csmrList!=null && !csmrList.isEmpty()) {
                                                TbWtCsmrInfoEntity water = csmrList.get(0);
                                                 entity.setCsParentId(water);
                                             }
                                        }
                                        waterServiceRepository.save(entity);
                                    flag=true;
                                        }
                                        //If Decision Is Rejected Then Inside This Code...
                                } else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
                                        tbWtCcnStatusQuotaDTO.setAprvBy(workFlowActionDto.getEmpId());
                                        tbWtCcnStatusQuotaDTO.setAprvDt(new Date());
                                        tbWtCcnStatusQuotaDTO.setAprvFlag(MainetConstants.FlagR);
                                        //Update Aprv Coloumn In Edit Address Table
                                        flagConnEdited= waterRepository.updateEditConsumerDetails(tbWtCcnStatusQuotaDTO);
                                        if (flagConnEdited) {
                                                flag = true;
                                        }
                                }
                        }
                        //If flag is true and user taken decision then update workflow
                        if (flag && (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)
                                        || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)
                                        || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)
                                        || workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK))) {
                                iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
                                flag = true;
                        }
                        return flag;
                }

                @Transactional(readOnly = true)
                @Override
                public boolean getEditConsumerAprv(Long csIdn) {
                        Object result = waterRepository.checkEditConsumerAprvDetails(csIdn,MainetConstants.Water.APPROVAL_STATUS_PENDING);
                        boolean aprvFlag = false;
                        if (result != null) {
                                if (result.toString().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
                                        aprvFlag = true;
                                }
                        } 
                        return aprvFlag;
                }

                
    @Transactional(readOnly = true)
    @Override
    public TbWtCsmrInfoDTO getNewWaterApprovalDeatilsByAppId(Long applicationId, String refNo, Long orgId) {

        TbWtCsmrInfoDTO csmeInfoDto = new TbWtCsmrInfoDTO();
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        TbWtCsmrInfoEntity entity = null;

        entity = waterRepository.getApplicantInformationById(applicationId, orgId);
        if (entity != null) {
            csmeInfoDto = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(entity);
            //csmeInfoDto.setCsCodDwzId2(null);// for multiple wing idn no is same; to differentiate selection criteria
            //csmeInfoDto.setCsCodDwzId3(null);
            //csmeInfoDto.setCsLink(null);
            //csmeInfoDto.setRule(null);
            //csmeInfoDto.setCsMeterId(null);

            if (entity.getCsParentId() != null) {
                csmeInfoDto.setParentId(entity.getCsParentId().getCsIdn());
            }
            if (entity.getCsEsWaterReq() != null) {
                csmeInfoDto.setCsEsWaterReq(entity.getCsEsWaterReq().doubleValue());
            }
            csmeInfoDto.setFqID(entity.getCsBillScheduleId());
            if (entity.getCsDisCap() != null) {
                csmeInfoDto.setCsDisCap(entity.getCsDisCap().doubleValue());
            }
            csmeInfoDto.setCsCcnCategory1(entity.getCsCcnCategory1());
            csmeInfoDto.setCsFromDt(entity.getCsFromDt());
            csmeInfoDto.setCsToDt(entity.getCsToDt());
            if (entity.getCsRateCode() != null) {
                csmeInfoDto.setRateCode(entity.getCsRateCode().toString());
            }
            csmeInfoDto.setRule(entity.getRule());
            csmeInfoDto.setCsMeterSize(entity.getCsMeterSize());
            csmeInfoDto.setConnectionDate(Utility.dateToString(entity.getCsDate()));

            if (csmeInfoDto.getPlumId() != null) {
                final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(csmeInfoDto.getPlumId());
                csmeInfoDto.setPlumberNumber(plumber.getPlumberLicenceNo() + "-" + plumber.getPlumberFName());
            }
            csmeInfoDto.setTrmGroupDesc(
                    CommonMasterUtility.getHierarchicalLookUp(csmeInfoDto.getCsTrmGroup1(), org).getLookUpDesc());
            csmeInfoDto.setCcnCategoryDesc(
                    CommonMasterUtility.getHierarchicalLookUp(csmeInfoDto.getCsCcnCategory1(), org).getLookUpDesc());
            csmeInfoDto.setGroupCategoryDesc(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(csmeInfoDto.getGroupCategory(), org).getLookUpDesc());
            csmeInfoDto.setCsOldName(
                    replaceNull(csmeInfoDto.getCsName()) + MainetConstants.WHITE_SPACE + replaceNull(csmeInfoDto.getCsMname())
                            + MainetConstants.WHITE_SPACE + replaceNull(csmeInfoDto.getCsLname()));
            TbWtCsmrAddDTO address = csmeInfoDto.getAddress();
            if (address != null) {
                String fullAddress = replaceNull(address.getCsPostalAddressLine1()) + MainetConstants.WHITE_SPACE
                        + replaceNull(address.getCsPostalAddressLine2()) + MainetConstants.WHITE_SPACE
                        + replaceNull(address.getCsPostalAddressLine3()) + MainetConstants.WHITE_SPACE
                        + replaceNull(address.getCsPostalAddressLine4());
                address.setCsCcnSite(fullAddress);
            }

            return csmeInfoDto;
        } else {
            return null;
        }

    }

    @Transactional(readOnly = true)
    @Override
    public List<TbWtCsmrInfoDTO> getFamilyConnectionDetails(String csCcn, Long orgId) {
        List<TbWtCsmrInfoDTO> ccnList = new ArrayList<>();
        List<TbWtCsmrInfoEntity> entityList = helpDeskService.getParentConnection(orgId, csCcn);
        if (!entityList.isEmpty()) {
            TbWtCsmrInfoDTO csmr = null;
            for (TbWtCsmrInfoEntity entity : entityList) {
                csmr = new TbWtCsmrInfoDTO();
                BeanUtils.copyProperties(entity, csmr);
                ccnList.add(csmr);
            }
        }
        return ccnList;
    }

    @Override
    public boolean checkOldApplicationScrutinyFeeStatus(String receiptNo, String idnNumber) {
        // TODO Auto-generated method stub
        return false;
    }

    // ENH 102063 BBPS implementation for Aqua
    @Override
    public TbCsmrInfoDTO getConnectionDetailsById(@PathParam("csIdn") Long csIdn) {
        TbKCsmrInfoMH master = null;
        try {
            master = waterRepository.getConnectionDetailsById(csIdn);
        } catch (Exception e) {
            log.error("Exception ocours to getConnectionDetailsById() " + e);
            throw new FrameworkException("Exception occours in getConnectionDetailsById() method" + e);
        }

        return waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(master);
    }
                        
    @Transactional(readOnly = true)
    @Override
    public List<TbWtCsmrInfoDTO> getNewWaterApprovalDeatilsByRefId(Long applicationId, String refNo, Long orgId) {
        List<TbWtCsmrInfoDTO> csmrInfoList = new ArrayList<>();
        TbWtCsmrInfoDTO csmeInfo = new TbWtCsmrInfoDTO();
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        List<TbWtCsmrInfoEntity> entityList = new ArrayList<>();
        TbWtCsmrInfoEntity entity = null;

        entityList = waterRepository.getApplicantInformationByRefNo(refNo, orgId);
        if (entityList == null || entityList.isEmpty()) {
            entity = waterRepository.getApplicantInformationById(applicationId, orgId);
            csmeInfo = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(entity);
            csmeInfo.setCsCodDwzId2(null);// for multiple wing idn no is same; to differentiate selection criteria
            csmeInfo.setCsCodDwzId3(null);
            csmeInfo.setCsLink(null);
            csmeInfo.setRule(null);
            csmeInfo.setCsMeterId(null);
            csmeInfo.setCsCcn(null);
            csmrInfoList.add(csmeInfo);
        } else {
            entityList.forEach(entity1 -> {
                TbWtCsmrInfoDTO csmeInfoDto = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(entity1);
                if (entity1.getCsParentId() != null) {
                    csmeInfoDto.setParentId(entity1.getCsParentId().getCsIdn());
                }
                if (entity1.getCsEsWaterReq() != null) {
                    csmeInfoDto.setCsEsWaterReq(entity1.getCsEsWaterReq().doubleValue());
                }
                csmeInfoDto.setFqID(entity1.getCsBillScheduleId());
                if (entity1.getCsDisCap() != null) {
                    csmeInfoDto.setCsDisCap(entity1.getCsDisCap().doubleValue());
                }
                csmeInfoDto.setCsCcnCategory1(entity1.getCsCcnCategory1());
                csmeInfoDto.setCsFromDt(entity1.getCsFromDt());
                csmeInfoDto.setCsToDt(entity1.getCsToDt());
                if (entity1.getCsRateCode() != null) {
                    csmeInfoDto.setRateCode(entity1.getCsRateCode().toString());
                }
                csmeInfoDto.setRule(entity1.getRule());
                csmeInfoDto.setCsMeterSize(entity1.getCsMeterSize());
                csmeInfoDto.setConnectionDate(Utility.dateToString(entity1.getCsDate()));
                csmrInfoList.add(csmeInfoDto);
            });
        }
        csmrInfoList.forEach(dto -> {
            if (dto != null) {
                if (dto.getPlumId() != null) {
                    final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(dto.getPlumId());
                    dto.setPlumberNumber(plumber.getPlumberLicenceNo() + "-" + plumber.getPlumberFName());
                }
                dto.setTrmGroupDesc(
                        CommonMasterUtility.getHierarchicalLookUp(dto.getCsTrmGroup1(), org).getLookUpDesc());
                dto.setCcnCategoryDesc(
                        CommonMasterUtility.getHierarchicalLookUp(dto.getCsCcnCategory1(), org).getLookUpDesc());
                dto.setGroupCategoryDesc(
                        CommonMasterUtility.getNonHierarchicalLookUpObject(dto.getGroupCategory(), org).getLookUpDesc());
                dto.setCsOldName(
                        replaceNull(dto.getCsName()) + MainetConstants.WHITE_SPACE + replaceNull(dto.getCsMname())
                                + MainetConstants.WHITE_SPACE + replaceNull(dto.getCsLname()));
                TbWtCsmrAddDTO address = dto.getAddress();
                if (address != null) {
                    String fullAddress = replaceNull(address.getCsPostalAddressLine1()) + MainetConstants.WHITE_SPACE
                            + replaceNull(address.getCsPostalAddressLine2()) + MainetConstants.WHITE_SPACE
                            + replaceNull(address.getCsPostalAddressLine3()) + MainetConstants.WHITE_SPACE
                            + replaceNull(address.getCsPostalAddressLine4());
                    dto.getAddress().setCsCcnSite(fullAddress);
                }               
            }
        });
        return csmrInfoList;
    }
    
    @Transactional
    @Override
    public void updateCsmrInfo(TbWtCsmrInfoDTO csmrInfo ) {
        Organisation organisation = new Organisation();
        organisation.setOrgid(csmrInfo.getOrgId());
        
        TbWtCsmrInfoEntity entity = new TbWtCsmrInfoEntity();
        BeanUtils.copyProperties(csmrInfo, entity);

        entity.setCsBillScheduleId(csmrInfo.getFqID());// setting frequency

        if (csmrInfo.getCsEsWaterReq() != null) {
            entity.setCsEsWaterReq(Long.valueOf(Math.round(csmrInfo.getCsEsWaterReq()))); // water requirement
        }
        if (csmrInfo.getCsDisCap() != null) {
            entity.setCsDisCap(Long.valueOf(Math.round(csmrInfo.getCsDisCap()))); // discharge cap
        }
        TbWtCsmrAddEntity addressEntity = new TbWtCsmrAddEntity();
        BeanUtils.copyProperties(csmrInfo.getAddress(), addressEntity); // csmr address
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
        if (!"Construction".equals(csmrInfo.getCcnCategoryDesc())
                && !org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getRateCode())) {
            entity.setCsRateCode(Long.valueOf(csmrInfo.getRateCode()));
            entity.setCsRateId(entity.getCsRateCode());// Rate Code and Rate Id is same
            if(csmrInfo.getMeterNonMeter()!=null)
            entity.setCsMeteredCcn(CommonMasterUtility.getIdFromPrefixLookUpDesc(csmrInfo.getMeterNonMeter(),
                    MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE, organisation));
        }else {
            entity.setCsMeteredCcn(CommonMasterUtility.getLookUpFromPrefixLookUpValue(MainetConstants.NewWaterServiceConstants.NON_METER,MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE,organisation).getLookUpId());
        }
        if (!org.apache.commons.lang3.StringUtils.isEmpty(csmrInfo.getRule())) {
            entity.setRule(CommonMasterUtility.getCPDDescription(Long.valueOf(csmrInfo.getRule()),
                    PrefixConstants.D2KFUNCTION.ENGLISH_DESC, organisation.getOrgid()));
        }        
        entity.setUpdatedDate(new Date());

        waterServiceRepository.save(entity);
        final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
        hist.setApmApplicationId(entity.getApmApplicationId());
        hist.setOrgId(csmrInfo.getOrgId());
        auditService.createHistory(entity, hist);

    }
  
    
    @Override
    @POST
    @Transactional
    @Path("/getCsmrInfoAndMeterDetails/csCcn/{csCcn}/propertyNumber/{propertyNumber}")
    public List<MeterStatusDetailsDto> getMeterReadingDetails(@PathParam("csCcn") String csCcn,
            @PathParam("propertyNumber") String propertyNumber,@HeaderParam("authorization") String authString) {
        List<MeterStatusDetailsDto> ccnInfoList = new ArrayList<>();
        MeterStatusDetailsDto dto = new MeterStatusDetailsDto();
        if(!isUserAuthenticated(authString)) {
            dto.setError("Authorization Failed");
            ccnInfoList.add(dto);
            return ccnInfoList;
         
        }        
        if (csCcn == null || csCcn == "" || propertyNumber == null || propertyNumber == "") {
            dto.setError("Invalid Request Data  Ccn Number:" + csCcn + " SacNumber :" + propertyNumber);
            ccnInfoList.add(dto);
            return ccnInfoList;
        }        
        //Hibernate.initialize(entity.getRcvblDemandList());
        TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);
        /*Long orgId = 1L;// Aqua OrgId
        List<TbWtCsmrInfoEntity> list = new ArrayList<>();
        TbWtCsmrInfoEntity csmrInfoEntity = helpDeskRepository.fetchConnectionDetailsByConnNo(csCcn, orgId);
        if (csmrInfoEntity.getCsLink() != null && !csmrInfoEntity.getCsLink().isEmpty()) {
                getParentRecursiveMethod(csmrInfoEntity, list);
        } else {
                list.add(csmrInfoEntity);
        }
        SortedSet<TbWtCsmrInfoEntity> csmrInfoSet = new TreeSet<TbWtCsmrInfoEntity>(list);
        */

        //List<TbWtCsmrInfoEntity> entityList = helpDeskService.getParentConnection(orgId, csCcn);
        //getMeterStatusDetailsRecursiveMethod(ccnInfoList, csmrInfoSet);
        getMeterStatusDetails(ccnInfoList, csmrInfo,null);
        
        return ccnInfoList;

    }
    
    private boolean isUserAuthenticated(String authString){        
        String decodedAuth = "";
        String encodePass = ApplicationSession.getInstance().getMessage("aqua.myBMC.username.paswrd");
        if(authString!=null) {
        String[] authParts = authString.split("\\s+");
        String authInfo = authParts[1];
        byte[] bytes = null;
        try {
            bytes = new BASE64Decoder().decodeBuffer(authInfo);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        decodedAuth = new String(bytes); 
        if(encodePass.equals(decodedAuth)) {
            return true;
        }
        }
        return false;
    }
    
    public void getMeterStatusDetailsRecursiveMethod(List<MeterStatusDetailsDto> meterStatusList,  SortedSet<TbWtCsmrInfoEntity> csmrList) {
        if (!csmrList.isEmpty()) {
            for (TbWtCsmrInfoEntity parentCsmrInfo : csmrList) {
                if (parentCsmrInfo != null) {
                    getMeterStatusDetails(meterStatusList,parentCsmrInfo,null);
                    if (!parentCsmrInfo.getParentList().isEmpty()) {
                        for (TbWtCsmrInfoEntity csmrInfo : parentCsmrInfo.getParentList()) {
                            getMeterStatusDetails(meterStatusList,csmrInfo,null);
                            getMeterStatusDetailsRecursiveMethod(meterStatusList, csmrInfo.getParentList());
                        }
                    }
                }
            }           
        }
    }
    
    private List<TbWtCsmrInfoEntity> getAllFamilyConnectionRecursiveMethod(List<TbWtCsmrInfoEntity> entityList,  SortedSet<TbWtCsmrInfoEntity> csmrList) {        
        if (!csmrList.isEmpty()) {
            for (TbWtCsmrInfoEntity parentCsmrInfo : csmrList) {
                if (parentCsmrInfo != null) {
                    entityList.add(parentCsmrInfo);
                    if (!parentCsmrInfo.getParentList().isEmpty()) {
                        for (TbWtCsmrInfoEntity csmrInfo : parentCsmrInfo.getParentList()) {
                            entityList.add(csmrInfo);
                            getAllFamilyConnectionRecursiveMethod(entityList, csmrInfo.getParentList());
                        }
                    }
                }
            }
        }
        return entityList;
    }
    
    @Override
    @Transactional(readOnly=true)
    public List<MeterStatusDetailsDto> getMeterStatusDetails(List<MeterStatusDetailsDto> ccnInfoList,TbWtCsmrInfoEntity csmrInfo,String flag) {
        MeterStatusDetailsDto dto = new MeterStatusDetailsDto();
        List<Object[]> lastestMeterReading = tbWtBillMasJpaRepository.fetchLatestMeterReadingByCnn(csmrInfo.getCsCcn(),
                csmrInfo.getOrgId());
        /*
         * List<Object[]> Detailslist = tbWtBillMasJpaRepository.fetchLatestMeterReadingAndCsmrInfoByCnn(csCcn);
         * Object[] data = Detailslist.get(0);
         */
        Organisation org = new Organisation();
        org.setOrgid(csmrInfo.getOrgId());
        dto.setSac_no(csmrInfo.getPmPropNo());
        dto.setFlag(flag);
        LookUp connectionSize = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsCcnSize(), org);
        if (connectionSize.getLookUpCode() != null)
            dto.setConn_size(connectionSize.getLookUpCode());

        LookUp groupCategory = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getGroupCategory(), org);
        if (groupCategory.getLookUpCode() != null)
            dto.setGroup_category(groupCategory.getLookUpCode());

        LookUp Category = CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsCcnCategory1(), org);
        if (Category.getDescLangFirst() != null)
            dto.setCcn_categor(Category.getDescLangFirst());

        LookUp SlumNonSlum = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getSlumNonSlum(), org);
        if (SlumNonSlum.getDescLangFirst() != null)
            dto.setSlum_non_slum(SlumNonSlum.getDescLangFirst());

        dto.setCcn_status(csmrInfo.getCsCcnStatus());
        if (csmrInfo.getCsDate() != null)
            dto.setInstall_date(Utility.dateToString(csmrInfo.getCsDate(), MainetConstants.DATE_AND_TIME_FORMAT).substring(0, 10));
        if(csmrInfo.getNoOfFlats()!=null)
        dto.setNo_of_flats(csmrInfo.getNoOfFlats().toString());

        LookUp connectionType = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsMeteredCcn(), org);
        if (connectionType.getLookUpCode() != null)
            dto.setMeterednonmeter(connectionType.getDescLangFirst());
        dto.setCcn_no(csmrInfo.getCsCcn());

        String ccnHolderName = replaceNull(csmrInfo.getCsName()) + MainetConstants.WHITE_SPACE
                + replaceNull(csmrInfo.getCsMname()) + MainetConstants.WHITE_SPACE
                + replaceNull(csmrInfo.getCsLname());
        dto.setCcn_holder(ccnHolderName);
        
        if(csmrInfo.getCreatedDate()!=null)
        dto.setCreated_date(Utility.dateToString(csmrInfo.getCreatedDate(), MainetConstants.DATE_AND_TIME_FORMAT).substring(0, 10));
        
        String wardName= iLocationMasService.getLocationNameById(csmrInfo.getLocId(), csmrInfo.getOrgId());
        dto.setUserward(wardName);

        TbWtCsmrAddEntity address = csmrInfo.getAddress();
        if (address != null) {
            String fullAddress = replaceNull(address.getCsPostalAddressLine1()) + MainetConstants.WHITE_SPACE
                    + replaceNull(address.getCsPostalAddressLine2()) + MainetConstants.WHITE_SPACE
                    + replaceNull(address.getCsPostalAddressLine3()) + MainetConstants.WHITE_SPACE
                    + replaceNull(address.getCsPostalAddressLine4());
            dto.setCcn_address(fullAddress);
        }

		if (lastestMeterReading != null && !lastestMeterReading.isEmpty()) {
			Object[] data1 = lastestMeterReading.get(0);
			LookUp ccnCurrentStatus = CommonMasterUtility
					.getNonHierarchicalLookUpObject(Long.parseLong(data1[4].toString()), org);
			if (ccnCurrentStatus.getLookUpCode() != null)
				dto.setMetered_status(ccnCurrentStatus.getLookUpCode() + MainetConstants.HYPHEN
						+ MainetConstants.operator.LEFT_BRACKET + ccnCurrentStatus.getDescLangFirst()
						+ MainetConstants.operator.RIGHT_BRACKET);

			Date date = (Date) data1[5];
			dto.setMeter_inspection_date(Utility.dateToString(date, MainetConstants.DATE_AND_TIME_FORMAT).substring(0, 10));
			dto.setMeter_reading(data1[6].toString());
		}

        TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfo.getCsMeterId(),
                csmrInfo.getOrgId());
        if (mtrDetails != null) {

            LookUp meterMake = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(Long.valueOf(mtrDetails.getMmMtrmake()), org);
            if (meterMake.getLookUpCode() != null)
                dto.setMeter_make(meterMake.getLookUpCode());

            LookUp meterSize = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(mtrDetails.getMmMeterSizeId(), org);
            if (meterSize.getLookUpCode() != null)
                dto.setMeter_size(meterSize.getLookUpCode());
        }
        
		if (csmrInfo.getCutStatus() != null && !csmrInfo.getCutStatus().isEmpty()) {
			if (csmrInfo.getCutStatus().endsWith(MainetConstants.FlagC)) {
				TbWaterCutOffEntity cutOffDetail = meterCutOffRestorationService.getcutOffDetails(csmrInfo.getCsIdn());
				if (cutOffDetail != null) {
					LookUp reason = CommonMasterUtility.getNonHierarchicalLookUpObject(cutOffDetail.getCutReasonAqId(), org);
					
					if (reason.getLookUpCode() != null) {
						dto.setDisconnection_date_reason(Utility.dateToString(cutOffDetail.getCutCutoffDate(), MainetConstants.DATE_AND_TIME_FORMAT).substring(0, 10) 
								+ MainetConstants.operator.SEMI_COLON + reason.getLookUpCode()
								+ MainetConstants.HYPHEN + MainetConstants.operator.LEFT_BRACKET
								+ reason.getDescLangFirst() + MainetConstants.operator.RIGHT_BRACKET);
					}
				}
			}else {
				dto.setDisconnection_date_reason(MainetConstants.operator.EMPTY);
			}
		}else {
			dto.setDisconnection_date_reason(MainetConstants.operator.EMPTY);
		}
		
		Object result = helpDeskRepository.getTotalOutstadingAgainstConNumber(csmrInfo.getCsIdn(), csmrInfo.getOrgId());
		if (result != null) {
			dto.setPending_dues(new BigDecimal(new Double(result.toString()), MathContext.DECIMAL64));
		} else {
			dto.setPending_dues(BigDecimal.ZERO);
		}
        
        ccnInfoList.add(dto);
        return ccnInfoList;
    }
    
    @Transactional
    private List<TbWtCsmrInfoEntity> getParentRecursiveMethod(TbWtCsmrInfoEntity csmrInfo, List<TbWtCsmrInfoEntity> list) {
        if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
            csmrInfo = helpDeskRepository.fetchConnectionDetailsByConnNo(csmrInfo.getCsLink(), csmrInfo.getOrgId());
            if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
                getParentRecursiveMethod(csmrInfo, list);
            } else {
                list.add(csmrInfo);
            }
        }
        return list;
    }
    
    @Override
    @Transactional(readOnly=true)
    public ApplicantDetailDTO getApplicantDetails(Long applicationId, Long orgId) {

        TbCfcApplicationMstEntity cfcMaster = null;
        CFCApplicationAddressEntity cfcAddress = null;
        ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
        cfcMaster = cfcService.getCFCApplicationByApplicationId(Long.valueOf(applicationId), orgId);
        if (cfcMaster != null && cfcMaster.getApmApplicationId() != null) {
            cfcAddress = cfcService.getApplicantsDetails(cfcMaster.getApmApplicationId());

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
    @Path("/saveAndUpdateSacNo")
    public String saveAndUpdateSacNo(@RequestBody Map<String, String> requestMap,String authorization) {
        JSONObject json = new JSONObject();
        Organisation org = new Organisation();
        org.setOrgid(1L);// explicitly Define as 1 for Aqua
        try {
            if(!isUserAuthenticated(authorization)) {
                throw new FrameworkException("Authorization Failed");            
            }  
            if (!requestMap.isEmpty()) {
                String csCcn = requestMap.get("ccn");
                String sacNo = requestMap.get("sac_number");
                String actionFlag = requestMap.get("action");
                String propAddress = requestMap.get("address");
                if (csCcn == null || MainetConstants.BLANK.equals(csCcn))
                    throw new FrameworkException("CsCcn is can not be null/empty");
                if (actionFlag == null || MainetConstants.BLANK.equals(actionFlag))
                    throw new FrameworkException("action is can not be null/empty");
                else if (!("DeLink".equals(actionFlag) || "Link".equals(actionFlag)))
                    throw new FrameworkException("Invalid action : action can be either 'Link' or 'DeLink'");
                if ("Link".equals(actionFlag) && (MainetConstants.BLANK.equals(sacNo) || sacNo == null))
                    throw new FrameworkException("sac_number is can not be null/empty for Linking");
                Employee emp = employeeService.getEmployeeByLoginName(MainetConstants.Water.SACNO_UPDATE_EMP_LOGINNAME, org, "0");
                if (emp == null) {
                    throw new FrameworkException(
                            "Employee Not Found For SAC NO UPDATION : " + MainetConstants.Water.SACNO_UPDATE_EMP_LOGINNAME);
                }

                Long orgId = 1L;// Aqua OrgId
               // List<TbWtCsmrInfoEntity> entityList = helpDeskService.getParentConnection(orgId, csCcn);
                TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);
                
                /*SortedSet<TbWtCsmrInfoEntity> csmrInfoSet = new TreeSet<TbWtCsmrInfoEntity>(entityList);
                List<TbWtCsmrInfoEntity> list= new ArrayList<>();
                getAllFamilyConnectionRecursiveMethod(list, csmrInfoSet);
                if (list == null || list.isEmpty())
                    throw new FrameworkException("Invalid csCcn:" + csCcn);
                for(TbWtCsmrInfoEntity csmrInfo :list) {*/
                if ("Link".equals(actionFlag) && !StringUtils.isEmpty(csmrInfo.getPmPropNo())) {
                    String[] sacNos = csmrInfo.getPmPropNo().split(MainetConstants.operator.COMA);
                    List<String> sacNoList = new ArrayList<>(java.util.Arrays.asList(sacNos));
                    if (!sacNoList.contains(sacNo)) {
                        sacNoList.add(sacNo.trim());
                        csmrInfo.setPmPropNo(StringUtils.join(sacNoList, MainetConstants.operator.COMA));
                    }
                } else if("Link".equals(actionFlag)){
                    csmrInfo.setPmPropNo(sacNo);
                }else if("DeLink".equals(actionFlag) && !StringUtils.isEmpty(csmrInfo.getPmPropNo())){
                    String[] sacNos = csmrInfo.getPmPropNo().split(MainetConstants.operator.COMA);
                    List<String> sacNoList = new ArrayList<>(java.util.Arrays.asList(sacNos));
                    if (sacNoList.contains(sacNo) && sacNoList.size()>1) {
                        sacNoList.remove(sacNo);
                        csmrInfo.setPmPropNo(StringUtils.join(sacNoList, MainetConstants.operator.COMA));
                    }else if(sacNoList.contains(sacNo)){
                        csmrInfo.setPmPropNo(null);
                    }
                }
                //csmrInfo.setPmPropNo(sacNo);
                csmrInfo.setUpdatedBy(emp.getEmpId());
                csmrInfo.setUpdatedDate(new Date());
                /*}*/
                waterServiceRepository.save(csmrInfo);               
                
                /*for(TbWtCsmrInfoEntity csmrInfo :list) {*/
                final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
                hist.setApmApplicationId(csmrInfo.getApmApplicationId());
                hist.setOrgId(csmrInfo.getOrgId());
                hist.setLinkDelink(actionFlag);
                auditService.createHistory(csmrInfo, hist);
                /*}*/
                

                json.put("status", "1");
                if ("Link".equals(actionFlag)) {
                    json.put("message", "CCN Linked successfully.");
                } else {
                    json.put("message", "CCN De-Linked successfully.");
                }
            }
        } catch (Exception e) {
            log.error("Error occured while updating the sac No Request :", e);
            json.put("status", "0");
            json.put("message", e.getMessage().toString());
        }
        return json.toString();
    }

    @Override
    @Transactional(readOnly=true)
    public List<TbWtCsmrInfoDTO> getParentConnection(String csCcn, Long orgId) {
        List<TbWtCsmrInfoDTO> dtoList = new ArrayList<>();    
        List<TbWtCsmrInfoEntity>  entityList = helpDeskService.getParentConnection(orgId, csCcn);
        if(!entityList.isEmpty()) {
            for (TbWtCsmrInfoEntity entity : entityList) {
                TbWtCsmrInfoDTO csmeInfoDto = new TbWtCsmrInfoDTO();
                Organisation organisation = null;

                BeanUtils.copyProperties(entity, csmeInfoDto);
                
                TbWtCsmrAddDTO address  = new TbWtCsmrAddDTO();
                BeanUtils.copyProperties(entity, address);
                csmeInfoDto.setAddress(address);
                if (entity.getCsParentId() != null) {
                    csmeInfoDto.setParentId(entity.getCsParentId().getCsIdn());
                }
                organisation = new Organisation();
                organisation.setOrgid(entity.getOrgId());
                if (entity.getCsEsWaterReq() != null) {
                    csmeInfoDto.setCsEsWaterReq(entity.getCsEsWaterReq().doubleValue());
                }
                csmeInfoDto.setFqID(entity.getCsBillScheduleId());
                if (entity.getCsDisCap() != null) {
                    csmeInfoDto.setCsDisCap(entity.getCsDisCap().doubleValue());
                }
                csmeInfoDto.setCsCcnCategory1(entity.getCsCcnCategory1());
                csmeInfoDto.setCsFromDt(entity.getCsFromDt());
                csmeInfoDto.setCsToDt(entity.getCsToDt());
                if (entity.getCsRateCode() != null) {
                    csmeInfoDto.setRateCode(entity.getCsRateCode().toString());
                }
                csmeInfoDto.setRule(entity.getRule());
                csmeInfoDto.setCsMeterSize(entity.getCsMeterSize());
                csmeInfoDto.setConnectionDate(Utility.dateToString(entity.getCsDate()));

                /*
                 * var requiremnt = $("#waterRe").val(); if(requiremnt!=undefined||requiremnt!=""||requiremnt!=0){ var c10KL =
                 * Math.round((requiremnt / 1000) * 10) $("#csQuotaKl").val(c10KL); }
                 */
                /*
                 * if (entity.getCsEsWaterReq() != null) { Long c10KL = Math.round((csmeInfoDto.getCsEsWaterReq() / 1000) * 10);
                 * csmeInfoDto.setCsQuotaKl(c10KL); }
                 */
                // Fetching meter master data
                if (entity.getCsMeteredCcn() != null) {
                    // String meterType =
                    // CommonMasterUtility.getNonHierarchicalLookUpObjectByPrefix(entity.getCsMeteredCcn(),organisation.getOrgid(),MainetConstants.NewWaterServiceConstants.WMN).getLookUpCode();
                    if (entity.getCsMeterId() != null) {
                        TbMeterMasEntity metermas = waterRepository.getMeterMasterByMeterId(entity.getCsMeterId());
                        if (metermas != null) {
                            csmeInfoDto.setMeterNo(metermas.getMmMtrno());
                            if (metermas.getMmOwnership() != null) {
                                String mmowner = CommonMasterUtility
                                        .getNonHierarchicalLookUpObject(metermas.getMmOwnership(), organisation)
                                        .getDescLangFirst();
                                csmeInfoDto.setMmOwnerShip(mmowner);
                            }
                            if (metermas.getMmMtrmake() != null) {
                                String mtrMake = CommonMasterUtility
                                        .getNonHierarchicalLookUpObject(Long.valueOf(metermas.getMmMtrmake()), organisation)
                                        .getDescLangFirst();
                                csmeInfoDto.setMmMake(mtrMake);
                            }

                            if (metermas.getMmInitialReading() != null)
                                csmeInfoDto.setInitialReading(metermas.getMmInitialReading().longValue());
                            if (metermas.getMaxMeterRead() != null)
                                csmeInfoDto.setActualReading(metermas.getMaxMeterRead().longValue());
                            if (metermas.getMmMeterSizeId() != null) {
                                String mtrSize = CommonMasterUtility
                                        .getNonHierarchicalLookUpObject(metermas.getMmMeterSizeId(), organisation)
                                        .getDescLangFirst();
                                csmeInfoDto.setMmMtrSize(Long.valueOf(mtrSize));
                            }
                        }
                    }

                }
                dtoList.add(csmeInfoDto);
            }          
        }
        return dtoList;
        
    }

    
    @Override
    @POST
    @Transactional    
    @Path("/getCcnList")
    public List<TbWtCsmrInfoDTO> getCcnList() {        
        List<TbWtCsmrInfoDTO> ccnList = new ArrayList<>();
        List<TbWtCsmrInfoEntity> entityList = waterRepository.getccnList();
        if (!entityList.isEmpty()) {
            TbWtCsmrInfoDTO csmr = null;
            for (TbWtCsmrInfoEntity entity : entityList) {
                csmr = new TbWtCsmrInfoDTO();
                BeanUtils.copyProperties(entity, csmr);
                ccnList.add(csmr);
            }
        }
        return ccnList;
        
    }

    @Override
    @POST
    @Transactional(readOnly=true)
    @Path("/getCcnMeterList")
    public List<MeterStatusDetailsDto> getDailyMeterReadingDetails() {
        List<MeterStatusDetailsDto> ccnInfoList = new ArrayList<>();
        MeterStatusDetailsDto dto = null;
        Date fDate = new Date();
        fDate.setDate(fDate.getDate()-1);
        Date tDate = new Date();
        tDate.setDate(tDate.getDate()+1);
        String fromDate = Utility.dateToString(fDate, MainetConstants.DATE_AND_TIME_FORMAT);
        String toDate = Utility.dateToString(tDate, MainetConstants.DATE_AND_TIME_FORMAT);
        List<Object[]> dataList = waterRepository.getUpdatedCcnList(fromDate, toDate);

        if (dataList != null && !dataList.isEmpty()) {
            for (Object[] data : dataList) {
                dto = new MeterStatusDetailsDto();

                if (data[1] != null) {
                    dto.setCcn_no(data[1].toString());
                }
                if (data[2] != null) {
                    dto.setCcn_holder(data[2].toString());
                }
                if (data[3] != null) {
                    dto.setCcn_status(data[3].toString());
                }
                if (data[4] != null) {
                    dto.setInstall_date(Utility.dateToString((Date) data[4]));
                }
                if (data[5] != null) {
                    dto.setSlum_non_slum(data[5].toString());
                }
                if (data[6] != null) {
                    dto.setMeterednonmeter(data[6].toString());
                }
                if (data[7] != null) {
                    dto.setNo_of_flats(data[7].toString());
                }
                if (data[8] != null) {
                    dto.setConn_size(data[8].toString());
                }

                if (data[9] != null) {
                    dto.setGroup_category(data[9].toString());
                }
                if (data[10] != null) {
                    dto.setCcn_categor(data[10].toString());
                }
                if (data[11] != null) {
                    dto.setSac_no(data[11].toString());
                }

                if (data[14] != null) {
                    dto.setCcn_address(data[14].toString());
                }
                if (data[17] != null) {
                    dto.setMeter_size(data[17].toString());
                }
                if (data[18] != null) {
                    dto.setMeter_make(data[18].toString());
                }
                if (data[23] != null) {
                    dto.setMetered_status(data[23].toString());
                }

                ccnInfoList.add(dto);
            }
        }

        return ccnInfoList;

    }

    @Override
    @Transactional(readOnly=true)
    @Path("/sendDataToMyBMCApp/{csCcn}/{flag}")
    public void sendDataToMyBMCAPP(@PathParam("csCcn") String csCcn,@PathParam("flag") String flag) {
        new Thread(() -> startNotificationThreadToMyBMCApp(csCcn,flag)).start();
    }
 

    private void startNotificationThreadToMyBMCApp(String csCcn, String flag) {
        log.info("Start thread of startNotificationThreadToMyBMCApp >>>>>>>>>>>>>>");
        TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);
        List<MeterStatusDetailsDto> ccnInfoList = new ArrayList<>();
        List<MeterStatusDetailsDto> meterDetails = getMeterStatusDetails(ccnInfoList, csmrInfo, flag);
        MeterStatusDetailsDto dto = meterDetails.get(0);
        dto.setUserdept(MainetConstants.DEPT_SHORT_NAME.WATER);
        ObjectMapper mapper = new ObjectMapper();
        RestTemplate restTemplate = new RestTemplate();
        URI serverURI = null;
        String uri = MainetConstants.BLANK;
        String request = MainetConstants.BLANK;
        Date date = new Date();
        ApplicationSession session = ApplicationSession.getInstance();
        HttpEntity<String> requestEntity = null;
        ResponseEntity<?> responseEntity1 = null;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        String encoded = java.util.Base64.getEncoder()
                .encodeToString((session.getMessage("aqua.myBMC.username") + MainetConstants.operator.COLON
                        + session.getMessage("aqua.myBMC.paswrd")).getBytes(StandardCharsets.UTF_8));
        headers.set("Authorization", "Basic " + encoded);
        
        TbWtMyBMC24X7Entity myBMCEntity = new TbWtMyBMC24X7Entity();
        myBMCEntity.setCreatedDate(date);
        myBMCEntity.setCsCcn(dto.getCcn_no());
        myBMCEntity.setActionFlag(dto.getFlag());
        try {

            if (MainetConstants.FlagC.equals(dto.getFlag())) {
                uri = session.getMessage("AQUA_MYBMC_APP_NOTIFIER_CREATED");
                dto.setCreated_by(MainetConstants.REQUIRED_PG_PARAM.PEOJECT_INDICATOR);
                dto.setCreated_date(Utility.dateToString(date, MainetConstants.DATE_AND_TIME_FORMAT).substring(0, 10));
            } else {
                uri = session.getMessage("AQUA_MYBMC_APP_NOTIFIER_UPDATED");
                dto.setUpdated_by(MainetConstants.REQUIRED_PG_PARAM.PEOJECT_INDICATOR);
                dto.setUpdated_date(Utility.dateToString(date, MainetConstants.DATE_AND_TIME_FORMAT).substring(0, 10));
            }
            serverURI = new URI(uri);
            request = mapper.writeValueAsString(dto);
            JsonNode jsonNode = mapper.readTree(request);     
            ObjectNode object = (ObjectNode) jsonNode;    
            object.remove(Arrays.asList(session.getMessage("aqua.myBMC.Integration.dto.unwanted.feild").split(MainetConstants.operator.COMA)));
            request = mapper.writeValueAsString(object);
            myBMCEntity.setRequestBody(request);
            requestEntity = new HttpEntity<>(request, headers);
            responseEntity1 = restTemplate.exchange(serverURI, HttpMethod.POST, requestEntity, String.class);
            if ((responseEntity1 == null) ||
                    (!(responseEntity1.getStatusCode() == HttpStatus.OK
                            || responseEntity1.getStatusCode() == HttpStatus.NO_CONTENT
                            || responseEntity1.getStatusCode() == HttpStatus.CREATED
                            || responseEntity1.getStatusCode() == HttpStatus.ACCEPTED))) {
                log.error("Error Occurred while gettting response from myBMC App API " + responseEntity1);
                myBMCEntity.setStatusCode(responseEntity1.getStatusCode().toString());
                myBMCEntity.setLog("completed");
            } else {
                myBMCEntity.setStatusCode(responseEntity1.getStatusCode().toString());
                myBMCEntity.setLog(responseEntity1.getBody().toString());
            }
        } catch (URISyntaxException e) {
            log.error("No URL Found For : AQUA_MYBMC_APP_NOTIFIER :" + uri);
            myBMCEntity.setLog(("Error in getting URL : " +uri + " : " + e.toString()).length() <= 1000 ? e.toString() : StringUtils.substring(e.toString(), 0, 1000));           
        } catch (Exception e) {
            log.error("Exception occured while sharing data to : AQUA_MYBMC_APP_NOTIFIER :" + e);
            myBMCEntity.setLog(("Exception occured while sharing data to : " +uri + " : " + e.toString()).length() <= 1000 ? e.toString() : StringUtils.substring(e.toString(), 0, 1000));
            if(responseEntity1!=null && responseEntity1.getStatusCode()!=null)
            myBMCEntity.setStatusCode(responseEntity1.getStatusCode().toString());
        } finally {
            myBMC24X7AppRepository.save(myBMCEntity);
        }

        log.info("End thread of startNotificationThreadToMyBMCApp >>>>>>>>>>>>>>");
    }

    @SuppressWarnings("unchecked")
    @Override
    @POST
    @Path("/getSacNoNAddressOfMyBMCApp/{token}")
    public Map<String, String> getSacNoNAddressOfMyBMCApp(@PathParam("token") String token) {
        log.info("Start thread of getSacNoNAddressOfMyBMCApp >>>>>>>>>>>>>>");
        Map<String, String> returnData = new HashMap<>();
        RestTemplate restTemplate = new RestTemplate();
        URI serverURI = null;
        //String uri = MainetConstants.BLANK;
        ApplicationSession session = ApplicationSession.getInstance();
        HttpEntity<String> requestEntity = null;
        ResponseEntity<?> responseEntity1 = null;
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        try {
            Map<String, String> requestParam = new HashMap<>();
            DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
            dd.setParsePath(true);
            requestParam.put("token",token);        
            URI uri = dd.expand(session.getMessage("AQUA_MY_BMC_PORTAL_GET_SAC_NO_URL"), requestParam);
           // uri = "https://mybmcid.mcgm.gov.in/server/rest/services/UID/CPWM_Address/FeatureServer/1/query?f=json&where=TOKEN_ID='"+ token + "'&outFields=*";
            serverURI = new URI(uri.toString());
            requestEntity = new HttpEntity<>(headers);
            responseEntity1 = restTemplate.exchange(serverURI, HttpMethod.POST, requestEntity, Object.class);
            if ((responseEntity1 == null) ||
                    (!(responseEntity1.getStatusCode() == HttpStatus.OK
                            || responseEntity1.getStatusCode() == HttpStatus.NO_CONTENT
                            || responseEntity1.getStatusCode() == HttpStatus.CREATED
                            || responseEntity1.getStatusCode() == HttpStatus.ACCEPTED))) {
                log.error("Error Occurred while gettting response from myBMC App API " + responseEntity1);
                returnData.put("ERROR", "No Data Found For TOKEN_ID :" + token);
            } else {
                LinkedHashMap<String, Object> responseVo = (LinkedHashMap<String, Object>) responseEntity1.getBody();
                List<LinkedHashMap<String, Object>> abc = (List<LinkedHashMap<String, Object>>) responseVo.get(MainetConstants.NewWaterServiceConstants.FEATURES);
                LinkedHashMap<String, Object> data = ((LinkedHashMap<String, Object>) abc.get(0).get(MainetConstants.NewWaterServiceConstants.ATTRIBUTES));
                if (data.containsKey(MainetConstants.NewWaterServiceConstants.TOKEN_ID) && data.containsKey(MainetConstants.NewWaterServiceConstants.SAC_NO)) {
                    if (token.equals(data.get(MainetConstants.NewWaterServiceConstants.TOKEN_ID))) {
                        returnData.put(MainetConstants.NewWaterServiceConstants.SAC_NO, String.valueOf(data.get(MainetConstants.NewWaterServiceConstants.SAC_NO)));
                        returnData.put(MainetConstants.NewWaterServiceConstants.ADDRESS, String.valueOf(data.get(MainetConstants.NewWaterServiceConstants.ADDRESS)));
                    } else {
                        throw new FrameworkException("TOKEN_ID is mismatched!!");
                    }
                } else {
                    throw new FrameworkException("TOKEN_ID is not found!!");
                }

            }
        } catch (Exception e) {
            log.error("Error Occurred while gettting response from myBMC App API" + e);
            returnData.put(MainetConstants.NewWaterServiceConstants.ERROR, "No Data Found For TOKEN_ID :" + token);

        }
        log.info("End thread of getSacNoNAddressOfMyBMCApp >>>>>>>>>>>>>>");
        return returnData;
    }
    
    @Override
    @GET
    @Produces(MediaType.TEXT_HTML_VALUE)
    @Path(value = "/getQrCodeData/{appId}/{appName}/{ApprovingAuth}/{ApproveDate}" )
    public String getHtmlData(@PathParam("appId") String appId,@PathParam("appName") String appName,@PathParam("ApprovingAuth") String ApprovingAuth,@PathParam("ApproveDate") String ApproveDate) {
        // Define the data to be displayed in the table
        String[][] data = {
            {"1", "Application Number", appId },
            {"2", "Applicant Name", appName},
            {"3", "Approving Authority", ApprovingAuth},
            {"4","Approving Date",ApproveDate}
        };


        // Create the HTML output with CSS styling
        StringBuilder htmlBuilder = new StringBuilder();
        htmlBuilder.append("<html>");
        htmlBuilder.append("<head>");
        htmlBuilder.append("<style>");
        htmlBuilder.append("table { width: 50%; margin: 25px; border-collapse: collapse; }");
        htmlBuilder.append("table, th, td { border: 1px solid black; padding: 10px; text-align: left; }");
        htmlBuilder.append("th { background-color: #f2f2f2; }");
        htmlBuilder.append("</style>");
        htmlBuilder.append("</head>");
        htmlBuilder.append("<body>");
        htmlBuilder.append("<h2>P-Form Information</h2>");
        htmlBuilder.append("<table>");
        htmlBuilder.append("<tr><th>Sr.No.</th><th>Name</th><th>Value</th></tr>");

        for (String[] row : data) {
            htmlBuilder.append("<tr>");
            htmlBuilder.append("<td>").append(row[0]).append("</td>");
            htmlBuilder.append("<td>").append(row[1]).append("</td>");
            htmlBuilder.append("<td>").append(row[2]).append("</td>");
            htmlBuilder.append("</tr>");
        }

        htmlBuilder.append("</table>");
        htmlBuilder.append("</body>");
        htmlBuilder.append("</html>");

        // Return the HTML output
        return htmlBuilder.toString();
    }


    
}


