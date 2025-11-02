package com.abm.mainet.water.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.dto.FileUploadDTO;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.repository.ReceiptRepository;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.datamodel.WaterTaxCalculation;
import com.abm.mainet.water.domain.AutoDCRDocsEntity;
import com.abm.mainet.water.domain.AutoDCREntity;
import com.abm.mainet.water.domain.AutoDCRReceiptEntity;
import com.abm.mainet.water.domain.AutoDCRRequestDocEntity;
import com.abm.mainet.water.domain.TbWtAdcrComplianceDetail;
import com.abm.mainet.water.domain.TbWtAdcrComplianceMaster;
import com.abm.mainet.water.domain.TbWtAdcrEscDetEntity;
import com.abm.mainet.water.domain.TbWtAdcrEscDetHistEntity;
import com.abm.mainet.water.domain.TbWtAdcrEscEwcDetEntity;
import com.abm.mainet.water.domain.TbWtAdcrEscEwcDetHistEntity;
import com.abm.mainet.water.domain.TbWtAdcrEscEwcMasEntity;
import com.abm.mainet.water.domain.TbWtAdcrPaymentRequestDto;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.AutoDCRRequestDTO;
import com.abm.mainet.water.dto.AutoDcrEscEwcRequestDTO;
import com.abm.mainet.water.dto.AutodcrDocsRequestDTO;
import com.abm.mainet.water.dto.ComplianceDetailsVo;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.PFormDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceDetailDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.repository.AutoDCRReceiptRepository;
import com.abm.mainet.water.repository.AutoDCRRequestDocRepository;
import com.abm.mainet.water.repository.AutoDcrDocsRepository;
import com.abm.mainet.water.repository.AutoDcrEscCalDetRepository;
import com.abm.mainet.water.repository.AutoDcrEscEwcCalMasRepository;
import com.abm.mainet.water.repository.AutoDcrEscEwcDetCalRepository;
import com.abm.mainet.water.repository.AutoDcrRepository;
import com.abm.mainet.water.repository.TbWtAdcrComplianceDetailRepository;
import com.abm.mainet.water.repository.TbWtAdcrComplianceMasterRepository;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.AutoDcrRequestService")
@Api(value = "/autoDcrService")
@Path("/autoDcrService")
public class AutoDcrRequestServiceImpl implements AutoDcrRequestService {

    private static Logger log = Logger.getLogger(AutoDcrRequestServiceImpl.class);

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private ILocationMasService iLocationMasService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private NewWaterConnectionService newWaterService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private AutoDcrDocsRepository autoDcrDocsRepository;
    
    @Autowired
    private AutoDCRReceiptRepository autoDCRReceiptRepository;
    
    @Autowired
    private TbWtAdcrComplianceMasterRepository tbWtAdcrComplianceMasterRepository;

    @Autowired
    private AutoDcrRepository autoDcrRepository;
    
    @Autowired
    private AutoDCRRequestDocRepository autoDCRRequestDocRepository;

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private IEmployeeService employeeService;
    
    @Autowired
    private HelpDeskRepository helpDeskRepository;
    
    @Autowired
    private ReceiptRepository receiptRepository;
    
    @Autowired
    private BRMSCommonService brmsCommonService;
    
    @Autowired
    private TbWtBillMasService tbWtBillMasService;
    
    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private TbWtAdcrComplianceDetailRepository tbWtAdcrComplianceDetailRepository;
    
    @Autowired
    private AutoDcrEscEwcCalMasRepository autoDcrEscEwcCalMasRepository;
    
    @Autowired
    private AutoDcrEscCalDetRepository autoDcrEscCalDetRepository;
    
    @Autowired
    private AutoDcrEscEwcDetCalRepository autoDcrEscEwcDetCalRepository;
    
    @Autowired
    private AuditService auditService;
    
    @Resource
    private NewWaterRepository waterRepository;
    
    @Value("${upload.physicalPath}")
    private String filenetPath;

    @Override
    @POST
    @Transactional
    @Path("/saveAutoDcrRequestForNewWaterConnection")
    public String saveNewWaterConnectionRequest(@RequestBody AutoDCRRequestDTO autoDCRRequestDTO) {
        log.error("New Incoming request for AUTODCR New Connection Request : " + autoDCRRequestDTO.toString());
        JSONObject json = new JSONObject();
        Organisation org = new Organisation();
        org.setOrgid(1L);// explicitly Define as 1 for Aqua
        final StringBuilder builder = new StringBuilder();
        try {
            if (validateAutoDcrData(autoDCRRequestDTO, org,builder)) {

                NewWaterConnectionReqDTO newWaterDto = new NewWaterConnectionReqDTO();
                Employee emp = employeeService.getEmployeeByLoginName(MainetConstants.Water.AUTODCR_EMP_LOGINNAME, org, "0");// 0-- Active ; 1 -- Deleted
                if (emp == null) {
                    throw new FrameworkException("Employee Not Found For AutoDCR");
                }
                Long orgId = org.getOrgid();
                newWaterDto.setIsBillingAddressSame(MainetConstants.FlagY);
                newWaterDto.setIsConsumer(MainetConstants.FlagY);
                newWaterDto.setOrgId(orgId);
                newWaterDto.setfName(autoDCRRequestDTO.getApplicantName());
                newWaterDto.setAreaName(autoDCRRequestDTO.getApplicantAddress());
                newWaterDto.setMobileNo(autoDCRRequestDTO.getMobileNo().toString());
                newWaterDto.setEmail(autoDCRRequestDTO.getEmailAddress());
                newWaterDto.setPincodeNo(autoDCRRequestDTO.getPinCode());
                newWaterDto.setRoadName(autoDCRRequestDTO.getStreetName());
                newWaterDto.setLangId(1L);
                newWaterDto.setUserId(emp.getEmpId());
                newWaterDto.setEmpId(emp.getEmpId());// TODO:

                final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE);
                newWaterDto.setDeptId(deptId);

                ApplicantDetailDTO aplDto = newWaterDto.getApplicantDTO();
                aplDto.setApplicantFirstName(autoDCRRequestDTO.getApplicantName());
                aplDto.setAreaName(autoDCRRequestDTO.getApplicantAddress());
                aplDto.setMobileNo(autoDCRRequestDTO.getMobileNo().toString());
                aplDto.setEmailId(autoDCRRequestDTO.getEmailAddress());
                aplDto.setPinCode(autoDCRRequestDTO.getPinCode().toString());
                aplDto.setRoadName(autoDCRRequestDTO.getStreetName());
                aplDto.setVillageTownSub(autoDCRRequestDTO.getPlotNo());

                final ServiceMaster service = serviceMasterService.getServiceByShortName(MainetConstants.NewWaterServiceConstants.AUTODCR, orgId);

                if (service != null) {
                    newWaterDto.setServiceId(service.getSmServiceId());
                    newWaterDto.setServiceShortCode(MainetConstants.NewWaterServiceConstants.AUTODCR);
                    aplDto.setServiceId(service.getSmServiceId());
                    if (service.getSmFeesSchedule() == 0L) { // 0-- Free Service ; 1 -- Chargeable
                        newWaterDto.setFree(true);
                    } else {
                        newWaterDto.setFree(false);
                    }
                }

                Long locId = iLocationMasService.getLocIdByLocNameForAqua(autoDCRRequestDTO.getWard());
                aplDto.setDwzid1(locId);

                TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();

                String pulmNo = autoDCRRequestDTO.getPlumberLicenceNumber();
                PlumberLicenseRequestDTO plumberReqDto = newWaterService.fetchPlumerByPlumberLicense(pulmNo);
                csmrInfo.setPlumberNumber(pulmNo);
                csmrInfo.setPlumId(plumberReqDto.getPlumberId());
                csmrInfo.setLocId(locId);

                Long usageType = 0l;// purpose of connection
                if (autoDCRRequestDTO.getUsageType().equals(MainetConstants.Water.RESIDENTIAL)) { // For Residential -- Setting LookUpCode as Domestic
                    usageType = CommonMasterUtility.getHieLookupByLookupCode(MainetConstants.FlagD, PrefixConstants.NewWaterServiceConstants.TRF, MainetConstants.NUMBERS.ONE, orgId).getLookUpId();
                } else if (autoDCRRequestDTO.getUsageType().equals(MainetConstants.Water.NON_RESIDENTIAL)) {// For Non Residential -- Setting LookUpCode as Commercial
                    usageType = CommonMasterUtility.getHieLookupByLookupCode(MainetConstants.FlagC, PrefixConstants.NewWaterServiceConstants.TRF, MainetConstants.NUMBERS.ONE, orgId).getLookUpId();
                }
                csmrInfo.setCsTrmGroup1(usageType);
                if (autoDCRRequestDTO.getTypeOfConnection() != null) {// P,L,C
                    Long csCcnCategory = CommonMasterUtility.getHieLookupByLookupCode(autoDCRRequestDTO.getTypeOfConnection().toUpperCase(), PrefixConstants.WATERMODULEPREFIX.CCG, MainetConstants.NUMBERS.ONE, orgId).getLookUpId();
                    csmrInfo.setCsCcnCategory1(csCcnCategory);
                }

                // Mandatory for Labour Drinking type of connection
                if (autoDCRRequestDTO.getConnectionSize() != null) {
                    Long connectionSize = CommonMasterUtility.getLookUpFromPrefixLookUpDesc(autoDCRRequestDTO.getConnectionSize().toString(), PrefixConstants.WATERMODULEPREFIX.CSZ, MainetConstants.NUMBERS.ONE, org).getLookUpId();
                    csmrInfo.setCsCcnSize(connectionSize); // Connection size
                }

                // Group Category
                Long grpCategory = CommonMasterUtility.getLookUpFromPrefixLookUpDesc(MainetConstants.PRIVATECONN, PrefixConstants.NewWaterServiceConstants.WATER_GROUP_CATEGORY, MainetConstants.NUMBERS.ONE, org).getLookUpId();
                csmrInfo.setGroupCategory(grpCategory);

                csmrInfo.setCsName(autoDCRRequestDTO.getApplicantName());
                csmrInfo.setLocId(locId);
                newWaterDto.setLocId(locId);
                csmrInfo.setOrgId(orgId);

                csmrInfo.setSlumNonSlum(CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.Water.NON_SLUM, PrefixConstants.NewWaterServiceConstants.WATER_SLUM_NONSLUM, org).getLookUpId());

                newWaterDto.setPropertyNo(autoDCRRequestDTO.getSacNo());
                csmrInfo.setPmPropNo(autoDCRRequestDTO.getSacNo());

                Date creationDate = new Date();
                TbWtCsmrAddDTO addrDto = new TbWtCsmrAddDTO();
                addrDto.setCsEmailId(autoDCRRequestDTO.getEmailAddress());
                addrDto.setCsPhoneNo(autoDCRRequestDTO.getMobileNo());
                addrDto.setCsAddressLine1(aplDto.getAreaName());
                addrDto.setCsAddressLine2(aplDto.getRoadName());
                addrDto.setCsPinCode(aplDto.getPinCode());
                addrDto.setCreatedBy(emp.getEmpId());// TODO:
                addrDto.setCreatedDate(creationDate);
                
                addrDto.setCsPostalAddressLine1(aplDto.getAreaName());
                addrDto.setCsPostalAddressLine2(aplDto.getRoadName());
                addrDto.setCsPostalPinCode(aplDto.getPinCode());                

                csmrInfo.setAddress(addrDto);
                csmrInfo.setCreatedBy(emp.getEmpId());
                csmrInfo.setCreatedDate(creationDate);
                newWaterDto.setCsmrInfo(csmrInfo);

                List<DocumentDetailsVO> documentList = new ArrayList<>();
                DocumentDetailsVO document = new DocumentDetailsVO();
                autoDCRRequestDTO.getDocuments().forEach(tr -> {
                    document.setDocumentByteCode(tr.getDocumentByteCode());
                    document.setDocumentName(tr.getDocumentName());
                    document.setDocumentType(tr.getDocumentType());
                    documentList.add(document);
                });
                newWaterDto.setDocumentList(documentList);
                NewWaterConnectionResponseDTO response = newWaterService.saveWaterApplication(newWaterDto);
                if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(response.getStatus())) {
                    autoDCRRequestDTO.setAquaUid(response.getApplicationNo());
                    saveAutoDcrRequest(autoDCRRequestDTO);
                    json.put("status", 1);
                    json.put("aquaUid", response.getApplicationNo());
                    json.put("invalidSacNo", builder.toString());
                } else {
                    throw new FrameworkException("Exception Occured While Saving New Water Connection Request");
                }
            }
        } catch (Exception e) {
            log.error("Error while saving the AUTODCR Request :", e);
            json.put("status", 0);
            json.put("failureReason", e.getMessage().toString());
            ///throw new FrameworkException("Exception Occured While Saving New Water Connection Request", e);
        }
        return json.toString();
    }

    @Transactional
    private void saveAutoDcrRequest(AutoDCRRequestDTO autoDCRRequestDTO) throws Exception {
        AutoDCREntity entity = new AutoDCREntity();
        BeanUtils.copyProperties(autoDCRRequestDTO, entity);
        entity = autoDcrRepository.save(entity);

        for (final DocumentDetailsVO docdetailVO : autoDCRRequestDTO.getDocuments()) {
            final StringBuilder builder = new StringBuilder();
            builder.append(MainetConstants.DEPT_SHORT_NAME.WATER).append(File.separator).append(MainetConstants.Water.AUTODCR).append(File.separator).append(autoDCRRequestDTO.getAquaUid());
            final boolean fileSavedSucessfully = fileUpload.convertAndSaveFile(docdetailVO, filenetPath, builder.toString(), docdetailVO.getDocumentName());
            if (fileSavedSucessfully) {
                AutoDCRDocsEntity docsEntity = new AutoDCRDocsEntity();
                docsEntity.setAdcrId(entity.getAdcrId());
                docsEntity.setDocumentType(docdetailVO.getDocumentType());
                String documentPath = builder.toString();
                documentPath = documentPath + MainetConstants.WINDOWS_SLASH + docdetailVO.getDocumentName();
                docsEntity.setUploadedDocumentPath(documentPath);
                autoDcrDocsRepository.save(docsEntity);
            }
        }

    }

    private boolean validateAutoDcrData(AutoDCRRequestDTO autoDCRRequestDTO, Organisation org,StringBuilder builder) throws FrameworkException {

        if (StringUtils.isEmpty(autoDCRRequestDTO.getUid())) {
            throw new FrameworkException("AutoDcr Uid is Blank");
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getMode()) || !autoDCRRequestDTO.getMode().equals("N")) {
            throw new FrameworkException("Mode is Blank / Invalid Mode :" + autoDCRRequestDTO.getMode());
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getTrenchUid())) {
            throw new FrameworkException("Trench Uid is Blank");
        }
        String validPinCodeRegex = "^[4]\\d{5}$";
        if (autoDCRRequestDTO.getPinCode() == null || autoDCRRequestDTO.getPinCode().toString().length() != 6 || !Pattern.matches(validPinCodeRegex, autoDCRRequestDTO.getPinCode().toString())) {
            throw new FrameworkException("Invalid Pincode :" + autoDCRRequestDTO.getPinCode());
        }
        String validMobileNoRegex = "[0-9]{10}";
        if (autoDCRRequestDTO.getMobileNo() == null || autoDCRRequestDTO.getMobileNo().toString().length() != 10 || !Pattern.matches(validMobileNoRegex, autoDCRRequestDTO.getMobileNo().toString())) {
            throw new FrameworkException("Invalid Mobile Number :" + autoDCRRequestDTO.getMobileNo());
        }
        String validEmailIdRegex = "\\S+@\\S+\\.\\S+";
        if (StringUtils.isEmpty(autoDCRRequestDTO.getEmailAddress()) || !Pattern.matches(validEmailIdRegex, autoDCRRequestDTO.getEmailAddress().toString())) {
            throw new FrameworkException("Email Address is Blank / Invalid Email-ID");
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getApplicantAddress())) {
            throw new FrameworkException("Applicant Address is Blank");
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getApplicantName())) {
            throw new FrameworkException("Applicant Name is Blank");
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getStreetName())) {
            throw new FrameworkException("Street Name is Blank");
        }
        // Ward Validation
        Long locId = iLocationMasService.getLocIdByLocNameForAqua(autoDCRRequestDTO.getWard());
        if (locId == null) {
            throw new FrameworkException("Invalid Ward :" + autoDCRRequestDTO.getWard());
        }
        // Plumber Licence validation
        PlumberLicenseRequestDTO plumberReqDto = newWaterService.fetchPlumerByPlumberLicense(autoDCRRequestDTO.getPlumberLicenceNumber());
        if (plumberReqDto == null) {
            throw new FrameworkException("Plumber Liecence is Expired/Invalid Plumber :" + autoDCRRequestDTO.getPlumberLicenceNumber());
        }
        // Type Of Connection : Permanent , Labor Drinking , Construction
        String typeOfConn = autoDCRRequestDTO.getTypeOfConnection().toUpperCase();
        if (!(typeOfConn.equals(MainetConstants.Water.PERMENANT) || typeOfConn.equals(MainetConstants.Water.LABOR_DRINKING) || typeOfConn.equals(MainetConstants.Water.CONSTRUCTION) || typeOfConn.equals(MainetConstants.Water.HUMANITARY)|| !StringUtils.isEmpty(typeOfConn))) {
            throw new FrameworkException("Invalid TypeOfConnection Or is Null/Empty :" + autoDCRRequestDTO.getTypeOfConnection());
        }
        // Residential , Non Residential
        if (!(autoDCRRequestDTO.getUsageType().equals(MainetConstants.Water.RESIDENTIAL) || autoDCRRequestDTO.getUsageType().equals(MainetConstants.Water.NON_RESIDENTIAL))) {
            throw new FrameworkException("Invalid Usage Type :" + autoDCRRequestDTO.getUsageType());
        }
        // Mandatory for Labour Drinking type of connection
        if (autoDCRRequestDTO.getConnectionSize() != null) {
            try {
                CommonMasterUtility.getLookUpFromPrefixLookUpDesc(autoDCRRequestDTO.getConnectionSize().toString(), PrefixConstants.WATERMODULEPREFIX.CSZ, MainetConstants.NUMBERS.ONE, org);
            } catch (Exception e) {
                throw new FrameworkException("Invalid Connection Size");
            }
        } else if (typeOfConn.equals(MainetConstants.Water.LABOR_DRINKING)) {
            throw new FrameworkException("Connection Size is Null/Empty");
        }
        if (autoDCRRequestDTO.getSacNo().length() == 0) {
            throw new FrameworkException("Invalid SAC Number");
        }else {
            String[] sacNoArrays = autoDCRRequestDTO.getSacNo().trim().split(MainetConstants.operator.COMA);
            StringBuilder validSacNo=new StringBuilder();
            String delim="";
            String delim1="";
            List<String> sacNos = Arrays.asList(sacNoArrays);
            boolean successFlag = false;
            for(String sacNo : sacNos) {
                if(!MainetConstants.FlagS.equals(newWaterService.validateSACNumber(sacNo.trim(), locId))){
                    builder.append(delim1).append(sacNo.trim());
                    delim1=MainetConstants.operator.COMA;
                }else {
                    successFlag = true;
                    validSacNo.append(delim).append(sacNo.trim());
                    delim=MainetConstants.operator.COMA;
                }
            }
            if(!successFlag) {
                throw new FrameworkException("Invalid SAC Numbers :" + autoDCRRequestDTO.getSacNo().trim() );
            }else {
                autoDCRRequestDTO.setSacNo(validSacNo.toString());
            }
        }
        if (autoDCRRequestDTO.getDocuments() == null || autoDCRRequestDTO.getDocuments().size() == 0) {
            throw new FrameworkException("No documents attached for ADCR application :" + autoDCRRequestDTO.getUid());
        }

        for (DocumentDetailsVO vo : autoDCRRequestDTO.getDocuments()) {
            if (StringUtils.isEmpty(vo.getDocumentByteCode()) || StringUtils.isEmpty(vo.getDocumentName()) || StringUtils.isEmpty(vo.getDocumentType())) {
                throw new FrameworkException("Document details such as documentName, byte code or documentType is missing");
            }
        }
        return true;
    }

    @Override
    @Transactional
    @Path("/updateAutoDcrPaymentFlag/{auqaUid}")
    public void updateAutoDcrPaymentFlag(@PathParam("auqaUid") Long aquaUid) {
        AutoDCREntity entity = autoDcrRepository.getByAquaUid(aquaUid);
        try {
            if (entity != null) { // Update those entity it has already autoDcr request are in table with aquaUid
                String url = ApplicationSession.getInstance().getMessage(MainetConstants.Water.AUTODCR_PAYFLAG_UPDATE);
                if (url.endsWith("/")) {
                    url = url + aquaUid.toString();
                } else {
                    url = url + MainetConstants.WINDOWS_SLASH + aquaUid.toString();
                }
                final ResponseEntity<?> responseObj = RestClient.callRestTemplateClient(null, url.toString());
                if (responseObj.getStatusCode().equals(HttpStatus.OK) && responseObj.getBody().equals(true)) {
                    entity.setPayFlag(MainetConstants.FlagY);
                } else {
                    entity.setPayFlag(MainetConstants.FlagN);
                }
            }
        } catch (Exception e) {
            log.error("Error Occured While Updating Payment Status in AUTODCR", e);
            entity.setPayFlag(MainetConstants.FlagN);
            // throw new FrameworkException("Error Occured while Updating Payment Status in AUTODCR",e);
        }
       
        entity.setPaymentDate(new Date());
        autoDcrRepository.save(entity);
    }

    @Override
    @POST
    @Transactional
    @Path("/updateRoadTrenchPermit/{uid}/{auqaUid}")
    public String updateRoadTrenchDetails(@RequestBody AutoDCRRequestDTO autoDCRRequestDTO, @PathParam("uid") String uid, @PathParam("auqaUid") Long auqaUid) {
        JSONObject json = new JSONObject();
        try {
            if (validateUpdateRoadTrenchDetailsRequest(autoDCRRequestDTO, uid, auqaUid)) {
                AutoDCREntity entity = autoDcrRepository.getByAquaUidandAdcrUid(auqaUid, uid);
                for (final DocumentDetailsVO docdetailVO : autoDCRRequestDTO.getDocuments()) {
                    final StringBuilder builder = new StringBuilder();
                    builder.append(MainetConstants.DEPT_SHORT_NAME.WATER).append(File.separator).append(MainetConstants.Water.AUTODCR).append(File.separator).append(autoDCRRequestDTO.getAquaUid());
                    final boolean fileSavedSucessfully = fileUpload.convertAndSaveFile(docdetailVO, filenetPath, builder.toString(), docdetailVO.getDocumentName());
                    if (fileSavedSucessfully) {
                        AutoDCRDocsEntity docsEntity = new AutoDCRDocsEntity();
                        docsEntity.setAdcrId(entity.getAdcrId());
                        docsEntity.setDocumentType(docdetailVO.getDocumentType());
                        String documentPath = builder.toString();
                        documentPath = documentPath + MainetConstants.WINDOWS_SLASH + docdetailVO.getDocumentName();
                        docsEntity.setUploadedDocumentPath(documentPath);
                        autoDcrDocsRepository.save(docsEntity);
                    }
                }
                entity.setRoadPermitFlag(autoDCRRequestDTO.getRoadPermitFlag());
                entity.setTrenchUpdateDate(new Date());
                autoDcrRepository.save(entity);

                json.put("status", 1);
                json.put("aquaUid", autoDCRRequestDTO.getAquaUid());
            }
        } catch (Exception e) {
            log.error("Error while updating the AUTODCR Request :", e);
            json.put("status", 0);
            json.put("failureReason", e.getMessage().toString());
           // throw new FrameworkException("Error while updating the AUTODCR Request :" + e.getMessage().toString());
        }
        return json.toString();
    }

    private boolean validateUpdateRoadTrenchDetailsRequest(AutoDCRRequestDTO autoDCRRequestDTO,String uid,Long auqaUid) throws FrameworkException {

        if (StringUtils.isEmpty(autoDCRRequestDTO.getUid())) {
            throw new FrameworkException("AutoDcr Uid is Blank");
        }
        if (autoDCRRequestDTO.getAquaUid() == null) {
            throw new FrameworkException("AquaUid is Blank");
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getMode()) && !autoDCRRequestDTO.getMode().equals(MainetConstants.Transaction.Mode.UPDATE)) {
            throw new FrameworkException("Mode is Blank/Invalid Mode :" + autoDCRRequestDTO.getMode());
        }
        AutoDCREntity entity = autoDcrRepository.getByAquaUidandAdcrUid(auqaUid, uid);
        if (entity == null) {
            throw new FrameworkException("AutoDcr Requested Id Not Found In Database : " + uid);
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getRoadPermitFlag()) && !(autoDCRRequestDTO.getRoadPermitFlag().equals(MainetConstants.FlagY) || autoDCRRequestDTO.getRoadPermitFlag().equals(MainetConstants.FlagN))) {
            throw new FrameworkException("RoadPermit Flag is Blank / Invalid Flag :" + autoDCRRequestDTO.getRoadPermitFlag());
        }
        return true;
    }

    @Override
    @POST
    @Transactional
    @Path("/ocReceived/{uid}/{auqaUid}/{ocUid}")
    public String updateOcStatus(@PathParam("uid") String uid, @PathParam("auqaUid") Long auqaUid, @PathParam("ocUid") String ocUid) {
        JSONObject json = new JSONObject();
        try {
            //TODO
            AutoDCREntity entity = autoDcrRepository.getByAquaUidandAdcrUid(auqaUid, uid);
            if (entity != null) {
                entity.setOcUid(ocUid);
                entity.setOcDate(new Date());
                autoDcrRepository.save(entity);

                json.put("status", 1);
                json.put("aquaUid", auqaUid);
            } else {
                throw new FrameworkException("No Record Found For AutoDcr Id:" + uid + " & AquaUid:" + auqaUid);
            }
        } catch (Exception e) {
            json.put("status", 0);
            json.put("aquaUid", auqaUid);
            json.put("failureReason", e.getMessage().toString());
            //throw new FrameworkException("Exception Occured While Updating OC Status For:" + uid + " & AquaUid:" + auqaUid);
        }
        return json.toString();
    }

    @Override
    @GET
    @Transactional
    @Path("/generatePFormCertificate/{auqaUid}")
    public Response generatePFormCetificate(@PathParam("auqaUid") Long auqaUid) {
        try {
            List<PFormDTO> pFormList = null;
            pFormList = waterCommonService.getPFormDetails(auqaUid, 1L);
            if (!pFormList.isEmpty()) {
                PFormDTO pform = pFormList.get(0);
                String uri = setPformURL(pFormList,pform.getCcnCategoryTypeCode(),pform.getIdnNumber(),pform.getProcessFourId());

                /*byte[] databytes = downloadPDF(uri.toString());
                log.error("pdf byte code --->" + databytes.toString());*/
                
                java.net.URI location = new java.net.URI(uri);
                return Response.temporaryRedirect(location).build();
            } else {
                return Response.temporaryRedirect(new java.net.URI(ServiceEndpoints.AQUA_BIRT_REPORT_URL + "="
                        + MainetConstants.Water.PFORM_PERMANENT_CONNECTION + ".rptdesign&App_No="
                        + auqaUid + "&Idn_No=" + auqaUid
                        + "&__format=pdf")).build();
            }
        } catch (Exception e) {
            throw new FrameworkException("Exception Occured While generating P-form", e);
        }

    }

    private String setPformURL(List<PFormDTO> pFormList,String reportName,Long appId,Long fkId) {
        String uri = null;
        if (reportName != null) {
            if (reportName.equals(MainetConstants.Water.PERMENANT)) {
                reportName = MainetConstants.Water.PFORM_PERMANENT_CONNECTION;
            }
            if (reportName.equals(MainetConstants.Water.LABOR_DRINKING)) {
                reportName = MainetConstants.Water.PFORM_LABOUR_DRINKING;
            }
            if (reportName.equals(MainetConstants.Water.CONSTRUCTION)) {
                reportName = MainetConstants.Water.PFORM_CONSTRUCTION_CONNECTION;
            }
            if (reportName.equals(MainetConstants.Water.HUMANITARY)) {
                reportName = MainetConstants.Water.PFORM_HUMNITARIAN_GROUND_CONNECTION;
            }

            if (reportName.equals(MainetConstants.Water.NON_RESIDENTIAL_CODE)
                    || reportName.equals(MainetConstants.Water.RESIDENTIAL)) {
                reportName = MainetConstants.Water.PFORM_RESIDENTIAL;
            }
        }
        if (reportName.equals(MainetConstants.Water.PFORM_PERMANENT_CONNECTION)) {
            uri = ServiceEndpoints.AQUA_PRIVATE_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No="
                    + fkId + "&Idn_No=" + appId
                    + "&__format=pdf";
        } else {
            uri = ServiceEndpoints.AQUA_PRIVATE_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No="
                    + fkId + "&__format=pdf";
        }
        return uri;
    }

    @Override
    @POST
    @Transactional
    @Path("/submitComplianceFormDetails")
    public String saveComplianceDetailsRequest(AutoDCRRequestDTO autoDCRRequestDTO) {
        JSONObject json = new JSONObject();
        try {
            if (validateComplianceCertificateRequest(autoDCRRequestDTO)) {
                List<TbWtAdcrComplianceDetail> detailEntity = new ArrayList<>(0);
                List<TbWtAdcrComplianceDetailDTO> complianceDetails = new ArrayList<>();
                TbWtAdcrComplianceDetailDTO complianceDto = null;
                final String fileNetPath = filenetPath;
                StringBuilder builder = new StringBuilder();
                Long orgId = 1L;//Explicitly Define 1 For Aqua
                builder.append(orgId).append(MainetConstants.FILE_PATH_SEPARATOR).append(MainetConstants.Water.AUTODCR).append(MainetConstants.FILE_PATH_SEPARATOR).append(Utility.getTimestamp());
                final String dirPath = builder.toString();
                for (ComplianceDetailsVo compliance : autoDCRRequestDTO.getCompliances()) {
                    complianceDto = new TbWtAdcrComplianceDetailDTO();
                    complianceDto.setAbmAdcrCompCode(compliance.getComplianceCode());
                    if (!StringUtils.isEmpty(compliance.getIsCompliant())) {
                        complianceDto.setAbmAdcrCompType(compliance.getIsCompliant());
                    } else {
                        for (DocumentDetailsVO document : compliance.getDocument()) {
                            complianceDto.setAbmAdcrCompDocument(dirPath + MainetConstants.FILE_PATH_SEPARATOR + document.getDocumentName());
                            fileUpload.convertAndSaveFile(document, fileNetPath, dirPath, document.getDocumentName());
                        }
                    }
                    complianceDetails.add(complianceDto);
                }

                complianceDetails.forEach(copmDto -> {
                    TbWtAdcrComplianceDetail detail = new TbWtAdcrComplianceDetail();
                    BeanUtils.copyProperties(copmDto, detail);
                    detail.setIsdeleted(MainetConstants.FlagN);
                    detail.setAbmAdcrIdnid(autoDCRRequestDTO.getAquaUid().toString());
                    detailEntity.add(detail);
                });
                tbWtAdcrComplianceDetailRepository.save(detailEntity);
                triggerWorkFlow(autoDCRRequestDTO.getAquaUid());
                json.put("status", 1);
                json.put("aquaUid", autoDCRRequestDTO.getAquaUid());
                json.put("failureReason", "null");
            }
        } catch (Exception e) {
            log.error("Exception Occured While Saving Compliance Form :" + autoDCRRequestDTO.getAquaUid());
            json.put("status", 0);
            json.put("aquaUid", autoDCRRequestDTO.getAquaUid());
            json.put("failureReason", e.getMessage().toString());
            //throw new FrameworkException("Exception Occured While Saving Compliance Form :", e);
        }
        return json.toString();
    }

    private boolean validateComplianceCertificateRequest(AutoDCRRequestDTO autoDCRRequestDTO) throws FrameworkException {

        if (StringUtils.isEmpty(autoDCRRequestDTO.getUid())) {
            throw new FrameworkException("AutoDcr Uid is Blank");
        }
        if (autoDCRRequestDTO.getAquaUid() == null) {
            throw new FrameworkException("AquaUid is Blank");
        }
        AutoDCREntity entity = autoDcrRepository.getByAquaUidandAdcrUid(autoDCRRequestDTO.getAquaUid(), autoDCRRequestDTO.getUid());
        if (entity == null) {
            throw new FrameworkException("No Record Found For AquaUid :" + autoDCRRequestDTO.getAquaUid() + " & AutoDcr Id :" + autoDCRRequestDTO.getUid());
        }
        for (ComplianceDetailsVo tr : autoDCRRequestDTO.getCompliances()) {
            // Compliance Codes
            String[] compliacnceCodes = new String[] { "CACC", "CROP", "CDRN", "CPLM", "CMTC", "CELC", "CRPF", "CASD", "CBCN", "COTH" };
            if (StringUtils.isEmpty(tr.getComplianceCode())) {
                throw new FrameworkException("Compliance Code is Blank");
            } else if (!Arrays.asList(compliacnceCodes).contains(tr.getComplianceCode().toString())) {
                throw new FrameworkException("Invalid Compliance Code" + tr.getComplianceCode());
            }
            if (!StringUtils.isEmpty(tr.getIsCompliant())) {
                if (!(tr.getIsCompliant().equals(MainetConstants.FlagY) || tr.getIsCompliant().equals(MainetConstants.FlagN))) {
                    throw new FrameworkException("Invalid isCompliant Code :" + tr.getIsCompliant());
                }
            } else if (!tr.getDocument().isEmpty()) {
                for (DocumentDetailsVO vo : tr.getDocument()) {
                    if (StringUtils.isEmpty(vo.getDocumentByteCode()) || StringUtils.isEmpty(vo.getDocumentName())) {
                        throw new FrameworkException("Document details such as documentName, byte code is missing");
                    }
                }
            } else {
                throw new FrameworkException("Invalid Request : isCompliant and Document are blank");
            }

        }
        return true;
    }

    @Transactional
    private void triggerWorkFlow(Long aquaUid) {
        WorkflowTaskAction taskAction = new WorkflowTaskAction();
        Organisation org = new Organisation();
        org.setOrgid(1L);
        Employee emp = employeeService.getEmployeeByLoginName(MainetConstants.Water.AUTODCR_EMP_LOGINNAME, org, "0");
        if (emp == null) {
            throw new FrameworkException("Employee Not Found For AutoDCR");
        }
        String task_Url = MainetConstants.Water.COMPLIANCE_CERTIFICATE; // Url of Compliance Certificate
        Object[] details = autoDcrRepository.getTaskDetailsByAquaUid(aquaUid, task_Url);
        if (details != null) {
            Object[] taskDetails = (Object[]) (Arrays.asList(details)).get(0);
            Long taskId = Long.valueOf(taskDetails[0].toString());
            Long serviceId = Long.valueOf(taskDetails[1].toString());
            taskAction.setApplicationId(aquaUid);
            taskAction.setOrgId(org.getOrgid());
            taskAction.setTaskId(taskId);
            taskAction.setDecision(MainetConstants.WorkFlow.Decision.APPROVED);
            waterCommonService.updateWorkFlow(org.getOrgid(), emp, taskAction, serviceId);
        } else {
            throw new FrameworkException("Exception Occured While Updating WorkFlow while saving Compliance Cetificate:");
        }
    }
    
    @Override
    @GET
    @Transactional
    @Path("/generatePForm/{auqaUid}/{fkId}")
    public Response generatePForm(@PathParam("auqaUid") Long auqaUid,@PathParam("fkId") Long fkId) {
        try {
            List<PFormDTO> pFormList = null;
            pFormList = waterCommonService.getPFormDetails(auqaUid, 1L);
            String uri = null;
            for(PFormDTO tr :pFormList) {
                if(tr.getProcessFourId().equals(fkId)) {
                    String reportName = tr.getCcnCategoryTypeCode();
                 
                    if (reportName != null) {
                        if (reportName.equals(MainetConstants.Water.PERMENANT)) {
                            reportName = MainetConstants.Water.PFORM_PERMANENT_CONNECTION;
                        }
                        if (reportName.equals(MainetConstants.Water.LABOR_DRINKING)) {
                            reportName = MainetConstants.Water.PFORM_LABOUR_DRINKING;
                        }
                        if (reportName.equals(MainetConstants.Water.CONSTRUCTION)) {
                            reportName = MainetConstants.Water.PFORM_CONSTRUCTION_CONNECTION;
                        }
                        if (reportName.equals(MainetConstants.Water.HUMANITARY)) {
                            reportName = MainetConstants.Water.PFORM_HUMNITARIAN_GROUND_CONNECTION;
                        }

                        if (reportName.equals(MainetConstants.Water.NON_RESIDENTIAL_CODE) || reportName.equals(MainetConstants.Water.RESIDENTIAL)) {
                            reportName = MainetConstants.Water.PFORM_RESIDENTIAL;
                        }
                    }
                    if (reportName.equals(MainetConstants.Water.PFORM_PERMANENT_CONNECTION)) {
                        uri = ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No="
                                + fkId
                                + "&Idn_No=" + pFormList.get(0).getIdnNumber() + "&__format=pdf";
                    } else {
                        uri = ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No="
                                + fkId + "&__format=pdf";
                    }
                }
            };
            java.net.URI location = new java.net.URI(uri);
            return Response.temporaryRedirect(location).build();          
        } catch (Exception e) {
            throw new FrameworkException("Exception Occured While generating P-form", e);
        }
    }

        @Override
        @Transactional(readOnly=true)
        @WebMethod(exclude=true)
        public List<DocumentDetailsVO> getByApplicationId(Long applicationId) {
        List<DocumentDetailsVO> documentList = new ArrayList<>();
        DocumentDetailsVO doc = null;
        List<AutoDCRDocsEntity> docList = autoDcrDocsRepository.getByApplicationId(applicationId);
        for(AutoDCRDocsEntity entity : docList) {
            doc = new DocumentDetailsVO();
            doc.setUploadedDocumentPath(entity.getUploadedDocumentPath());
            doc.setAttachmentId(entity.getAdcrDocId());
            doc.setDocumentType(entity.getDocumentType());
            doc.setDocumentName(entity.getDocumentType());
            documentList.add(doc);
        }        
        return documentList;
    }
        
        @Override
        @Transactional(readOnly=true)
        @POST
        @Path("/getComplianceDocuments/appId/{applicationId}/refNo/{refNo}")
        public List<DocumentDetailsVO> getAdcrComplianceDocsByIdnId(@PathParam("applicationId")Long applicationId,@PathParam("refNo") String refId) {
                
                List<DocumentDetailsVO> documentList = new ArrayList<>();
                DocumentDetailsVO doc = null;
                List<TbWtAdcrComplianceDetail> docList = tbWtAdcrComplianceDetailRepository.getAdcrComplianceDocsByIdnId(applicationId.toString(),refId);
                for(TbWtAdcrComplianceDetail entity : docList) {
                    doc = new DocumentDetailsVO();
                    doc.setUploadedDocumentPath(entity.getAbmAdcrCompDocument());
                    doc.setAttachmentId(entity.getAbmAdcrCompDetSrno());
                    doc.setDocumentType(entity.getAbmAdcrCompType());
                    doc.setDocumentName(entity.getAbmAdcrCompCode());
                    documentList.add(doc);
                }        
                return documentList;
        }

        @Override
        @WebMethod(exclude=true)
        public AutoDCRRequestDTO getDetailsByApplicationId(Long applicationId) {
                AutoDCRRequestDTO dto = new AutoDCRRequestDTO();
                AutoDCREntity entity= autoDcrRepository.getByAquaUid(applicationId);
                BeanUtils.copyProperties(entity, dto);
                return dto;
        }
        
        @SuppressWarnings({ "unchecked", "rawtypes" })
        @Override
        @GET
        @Transactional
        @Path("/getLatestReceiptByAppllicationId/{applicationId}")
        public Response getLatestReceiptByAppllicationId(@PathParam("applicationId") Long applicationId) {
                try {
                        List<Long> receiptIds = receiptRepository.getReceiptIdsByApplicationId(applicationId);
                        if(!receiptIds.isEmpty()) {
                        Long receiptId = receiptIds.get(0);
                        Map oParms = new HashMap();
                        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                                        + MainetConstants.WINDOWS_SLASH;
                        String fileName = null;
                        fileName = MainetConstants.TempReceiptJasperFiles.TEMP_RECEIPT.getColDescription();
                        oParms.put("transactionId", receiptId.toString());
                        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.WINDOWS_SLASH;
                        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
                        oParms.put("sReportSourcePath", jrxmlFileLocation);
                        oParms.put("imgPath", imgPath);
                        byte[] dataByte = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);

                        String generateFileName = MainetConstants.Water.RECEIPT + MainetConstants.operator.UNDER_SCORE
                                        + applicationId.toString() + MainetConstants.PDF_EXTENSION;
                        StreamingOutput fileStream = new StreamingOutput() {
                                @Override
                                public void write(java.io.OutputStream output) throws IOException, WebApplicationException {
                                        try {
                                                output.write(dataByte);
                                                output.flush();
                                        } catch (Exception e) {
                                                throw new FrameworkException("File Not Found !!", e);
                                        }
                                }
                        };
                        return Response.ok(fileStream, "application/pdf")
                                        .header("content-disposition", "attachment; filename =" + generateFileName).build();
                        }
                } catch (Exception e) {
                        throw new FrameworkException("Exception Occured While generating Receipt", e);
                }
                return null;
        }
        
        
        @Override
        @POST
        @Transactional
        @Path("/saveComplianceForm")
    public String saveComplianceDetailsFromPortal(final NewWaterConnectionReqDTO reqDto) {
        List<TbWtAdcrComplianceDetailDTO> complianceDTO=reqDto.getComplianceDetail();
        TbWtCsmrInfoDTO csmrInfoDto=reqDto.getCsmrInfo();
        JSONObject json = new JSONObject();
        String applicationId = MainetConstants.BLANK;
        try {
            List<TbWtAdcrComplianceDetail> detailEntity = new ArrayList<>(0);

            final String fileNetPath = filenetPath;
            StringBuilder builder = new StringBuilder();
            Long orgId = 1L;// Explicitly Define 1 For Aqua
            builder.append(orgId).append(MainetConstants.FILE_PATH_SEPARATOR).append(MainetConstants.Water.AUTODCR)
                    .append(MainetConstants.FILE_PATH_SEPARATOR).append(Utility.getTimestamp());
            final String dirPath = builder.toString();
            for (TbWtAdcrComplianceDetailDTO compliance : complianceDTO) {
                if (compliance.getAbmAdcrIdnid() != null) {
                    applicationId = compliance.getAbmAdcrIdnid().toString();
                }
                if (compliance.getDocument()!=null && !compliance.getDocument().isEmpty()) {
                    for (DocumentDetailsVO document : compliance.getDocument()) {
                        compliance.setAbmAdcrCompDocument(
                                dirPath + MainetConstants.FILE_PATH_SEPARATOR + document.getDocumentName());
                        fileUpload.convertAndSaveFile(document, fileNetPath, dirPath, document.getDocumentName());
                    }
                }
            }

            complianceDTO.forEach(copmDto -> {
                TbWtAdcrComplianceDetail detail = new TbWtAdcrComplianceDetail();
                BeanUtils.copyProperties(copmDto, detail);
                detail.setIsdeleted(MainetConstants.FlagN);
                detail.setAbmAdcrIdnid(copmDto.getAbmAdcrIdnid().toString());
                detailEntity.add(detail);
            });
            tbWtAdcrComplianceDetailRepository.save(detailEntity);
            newWaterService.updateCsmrInfo(csmrInfoDto);
            json.put("status", 1);
            json.put("aquaUid", applicationId);
            json.put("failureReason", "null");

        } catch (Exception e) {
            log.error("Exception Occured While Saving Compliance Form :" + applicationId);
            json.put("status", 0);
            json.put("aquaUid", applicationId);
            json.put("failureReason", e.getMessage().toString());
            // throw new FrameworkException("Exception Occured While Saving Compliance Form :", e);
        }
        return json.toString();
    }
        
        
        @Override
        @Transactional(readOnly = true)
        @POST
        @Path("/getComplianceMaster")
        public @ResponseBody List<TbWtAdcrComplianceMasterDTO> fetchComplianceMaster() {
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
    @POST
    @Transactional
    @Path("/getEscEwcAmount")
    public AutoDcrEscEwcRequestDTO getEscEwcCalculation(@RequestBody AutoDcrEscEwcRequestDTO autoDcrEscEwcRequestDTO) {
        log.error("New Incoming request for to get ESC EWC Calculation for AUTODCR Request : " + autoDcrEscEwcRequestDTO.toString());
        try {
            Map<Long, String> taxMap = new HashMap<>(0);
            final WSRequestDTO requestDTO = new WSRequestDTO();
            Organisation org = new Organisation();
            org.setOrgid(1L);// For Aqua Default Organization
            if (validateESCEWCAutoDcrData(autoDcrEscEwcRequestDTO)) {
                Employee emp = employeeService.getEmployeeByLoginName(MainetConstants.Water.AUTODCR_EMP_LOGINNAME, org, "0");// 0-- Active ; 1 -- Deleted
                if (emp == null) {
                    throw new FrameworkException("Employee Not Found For AutoDCR");
                }
                Date currentDate = new Date();
                
              String escGLCode = tbTaxMasService.getFicoCodeByTaxCode(MainetConstants.NewWaterServiceConstants.ESC_TAXCODE, org.getOrgid());
              String ewcGLCode = tbTaxMasService.getFicoCodeByTaxCode(MainetConstants.NewWaterServiceConstants.EWC_TAXCODE, org.getOrgid());
              autoDcrEscEwcRequestDTO.setEscGLCode(escGLCode);
              autoDcrEscEwcRequestDTO.setEwcGLCode(ewcGLCode);

                requestDTO.setModelName("WATERRATEMASTER_AQUA|WATERTAXCALCULATION_AQUA");
                WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
                if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
                    final List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class, 0);
                    final WaterRateMaster waterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
                    List<Object> waterTax = RestClient.castResponse(response, WaterTaxCalculation.class, 1);
                    WaterTaxCalculation waterTaxCalculation = (WaterTaxCalculation) waterTax.get(0);

                    final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                            PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL,
                            PrefixConstants.NewWaterServiceConstants.CAA,
                            org);
                    List<TbTaxMas> taxList = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                            departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                            chargeApplicableAt.getLookUpId(), null);

                    Map<Long, List<WaterRateMaster>> waterRateMap = new LinkedHashMap<>(0);
                    Map<Long, List<WaterTaxCalculation>> taxCalculationMap = new LinkedHashMap<>(0);
                    List<TbTaxMas> taxApplicable = new ArrayList<>(0);
                    if (taxList != null && !taxList.isEmpty()) {
                        taxList.forEach(taxes -> {
                            String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                                    .getLookUpCode();
                            if (MainetConstants.NewWaterServiceConstants.ESC.equals(autoDcrEscEwcRequestDTO.getMode())
                                    && taxNameCode.equals(autoDcrEscEwcRequestDTO.getMode())) {
                                taxApplicable.add(taxes);
                            } else if (MainetConstants.NewWaterServiceConstants.PRO.equals(autoDcrEscEwcRequestDTO.getMode())
                                    && taxNameCode.equals(autoDcrEscEwcRequestDTO.getMode())) {
                                taxApplicable.add(taxes);
                            } else if (MainetConstants.NewWaterServiceConstants.EWC.equals(autoDcrEscEwcRequestDTO.getMode())
                                    && (taxNameCode.equals(MainetConstants.NewWaterServiceConstants.ESC)
                                            || taxNameCode.equals(MainetConstants.NewWaterServiceConstants.EWC))) {
                                taxApplicable.add(taxes);
                            }
                            taxMap.put(taxes.getTaxId(), taxNameCode);
                        });
                    }
                    // For ESC Calculation
                    if (MainetConstants.NewWaterServiceConstants.ESC.equals(autoDcrEscEwcRequestDTO.getMode())) {
                        autoDcrEscEwcRequestDTO.getEscDTO().forEach(tr -> {
                            try {
                                Map<Long, List<WaterTaxCalculation>> taxCalculation = callBrmsForCharges(autoDcrEscEwcRequestDTO,
                                        taxMap, org, waterRateMaster, waterTaxCalculation, chargeApplicableAt, waterRateMap,
                                        taxCalculationMap, taxApplicable, tr.getDateOfApprv(), tr.getAdditionalArea(), null);
                                taxCalculation.forEach((taxId, taxCalculationList) -> {
                                    taxCalculationList.forEach(taxAmount -> {
                                        tr.setEscRate(taxAmount.getBaseRate());
                                        tr.setAmountPayable(Double.valueOf(
                                                Math.round(Math.round(taxAmount.getBaseRate()) * tr.getAdditionalArea())));
                                        autoDcrEscEwcRequestDTO
                                                .setEscAmount(tr.getAmountPayable() + autoDcrEscEwcRequestDTO.getEscAmount());
                                    });
                                });
                            } catch (CloneNotSupportedException e) {
                                e.printStackTrace();
                                throw new FrameworkException("Error Occured While getting charges for ESC Calculation");
                            }
                        });
                        autoDcrEscEwcRequestDTO.setTotalAmount(autoDcrEscEwcRequestDTO.getEscAmount());
                    } else {
                        autoDcrEscEwcRequestDTO.getEscEwcDTO().forEach(ewc -> {
                            try {
                                // For EWC+ESC Residential calculation
                                if (ewc.getResEligibleArea() != null && ewc.getResEligibleArea() >= 0d) {
                                    Map<Long, List<WaterTaxCalculation>> taxCalculation = callBrmsForCharges(
                                            autoDcrEscEwcRequestDTO, taxMap, org, waterRateMaster, waterTaxCalculation,
                                            chargeApplicableAt, waterRateMap, taxCalculationMap, taxApplicable,
                                            ewc.getDateOfApprv(), ewc.getResEligibleArea(),
                                            MainetConstants.Water.RESIDENCIAL_CODE);
                                    taxCalculation.forEach((taxId, taxCalculationList) -> {
                                        taxCalculationList.forEach(taxAmount -> {
                                            if (taxMap.get(taxId).equals(MainetConstants.NewWaterServiceConstants.ESC)) {
                                                ewc.setEscRate(taxAmount.getBaseRate());
                                            } else if (taxMap.get(taxId).equals(MainetConstants.NewWaterServiceConstants.EWC)) {
                                                ewc.setResEwcRate(taxAmount.getBaseRate());
                                                ewc.setResEwcAmountPayable(Double.valueOf(Math
                                                        .round(Math.round(taxAmount.getBaseRate()) * ewc.getResEligibleArea())));
                                                autoDcrEscEwcRequestDTO.setEwcAmount(
                                                        ewc.getResEwcAmountPayable() + autoDcrEscEwcRequestDTO.getEwcAmount());
                                            }
                                            if (ewc.getEscRate() != null && ewc.getResEwcAmountPayable() != null) {
                                                ewc.setResEscAmountPayable(Double
                                                        .valueOf(Math.round(ewc.getEscRate() * ewc.getResEwcAmountPayable())));
                                                autoDcrEscEwcRequestDTO.setEscAmount(
                                                        ewc.getResEscAmountPayable() + autoDcrEscEwcRequestDTO.getEscAmount());
                                            }
                                        });
                                    });
                                }
                                // For EWC+ESC commercial Calculation
                                if (ewc.getComEligibleArea() != null && ewc.getComEligibleArea() >= 0d) {
                                    Map<Long, List<WaterTaxCalculation>> taxCalculation1 = callBrmsForCharges(
                                            autoDcrEscEwcRequestDTO, taxMap, org, waterRateMaster, waterTaxCalculation,
                                            chargeApplicableAt, waterRateMap, taxCalculationMap, taxApplicable,
                                            ewc.getDateOfApprv(), ewc.getComEligibleArea(),
                                            MainetConstants.Water.COMMERCIAL_CODE);
                                    taxCalculation1.forEach((taxId, taxCalculationList) -> {
                                        taxCalculationList.forEach(taxAmount -> {
                                            if (taxMap.get(taxId).equals(MainetConstants.NewWaterServiceConstants.ESC)) {
                                                ewc.setEscRate(taxAmount.getBaseRate());
                                            } else if (taxMap.get(taxId).equals(MainetConstants.NewWaterServiceConstants.EWC)) {
                                                ewc.setComEwcRate(taxAmount.getBaseRate());
                                                ewc.setComEwcAmountPayable(Double.valueOf(Math
                                                        .round(Math.round(taxAmount.getBaseRate()) * ewc.getComEligibleArea())));
                                                autoDcrEscEwcRequestDTO.setEwcAmount(
                                                        ewc.getComEwcAmountPayable() + autoDcrEscEwcRequestDTO.getEwcAmount());
                                            }
                                            if (ewc.getEscRate() != null && ewc.getComEwcAmountPayable() != null) {
                                                ewc.setComEscAmountPayable(Double
                                                        .valueOf(Math.round(ewc.getEscRate() * ewc.getComEwcAmountPayable())));
                                                autoDcrEscEwcRequestDTO.setEscAmount(
                                                        ewc.getComEscAmountPayable() + autoDcrEscEwcRequestDTO.getEscAmount());
                                            }
                                        });
                                    });
                                }
                            } catch (CloneNotSupportedException e) {
                                e.printStackTrace();
                                throw new FrameworkException("Error Occured While getting charges for ESC+EWC Calculation");
                            }
                        });
                        autoDcrEscEwcRequestDTO
                                .setTotalAmount(autoDcrEscEwcRequestDTO.getEwcAmount() + autoDcrEscEwcRequestDTO.getEscAmount());
                    }
                    autoDcrEscEwcRequestDTO.setStatus("SUCCESS");
                }
                List<TbWtAdcrEscDetEntity> escCalDetList = null;
                List<TbWtAdcrEscEwcDetEntity> escEwcCalDetList = null;
                TbWtAdcrEscEwcMasEntity adcrMasEntity = autoDcrEscEwcCalMasRepository.getByUid(autoDcrEscEwcRequestDTO.getUid(),
                        autoDcrEscEwcRequestDTO.getMode());
                if (adcrMasEntity != null) {
                    final Long adcrId = adcrMasEntity.getAdcrId();
                    BeanUtils.copyProperties (autoDcrEscEwcRequestDTO, adcrMasEntity);
                    adcrMasEntity.setUpdatedBy(emp.getEmpId());
                    adcrMasEntity.setUpdatedDate(currentDate);
                    adcrMasEntity.setAdcrId(adcrId);
                    adcrMasEntity.setOrgId(org.getOrgid());
                    autoDcrEscEwcCalMasRepository.save(adcrMasEntity);
                    
                    
                    if (MainetConstants.NewWaterServiceConstants.EWC.equals(adcrMasEntity.getMode())) {
                        escEwcCalDetList = autoDcrEscEwcDetCalRepository.getEscEwcCalDetailsByUidNAdcrId(adcrMasEntity.getUid(),adcrMasEntity.getAdcrId());
                        int count=0;
                        List<TbWtAdcrEscEwcDetEntity> escEwcList = new ArrayList<>();
                        TbWtAdcrEscEwcDetEntity detEntity = null;
                        for(ProcessThreeESCEWCAreaDTO escEwcDto :autoDcrEscEwcRequestDTO.getEscEwcDTO()) {
                            if (escEwcCalDetList.size() > count /*&& MainetConstants.FlagU.equals(escEwcDto.getFlag())*/) {
                                Long id = escEwcCalDetList.get(count).getNsconnescewcpk();
                                detEntity = escEwcCalDetList.get(count);
                                BeanUtils.copyProperties(escEwcDto, detEntity,"uid","adcrId","createdBy","createdDate","isDeleted","nsconnescewcpk","orgId");
                                detEntity.setUpdatedBy(emp.getEmpId());
                                detEntity.setUpdatedDate(currentDate);
                                detEntity.setAdcrId(adcrId);
                                detEntity.setNsconnescewcpk(id);// primary key
                                escEwcList.add(detEntity);
                                count++;
                            }else {
                                detEntity = new TbWtAdcrEscEwcDetEntity();
                                BeanUtils.copyProperties(escEwcDto, detEntity);
                                detEntity.setCreatedBy(emp.getEmpId());
                                detEntity.setCreatedDate(currentDate);
                                detEntity.setIsDeleted(MainetConstants.FlagN);
                                detEntity.setAdcrId(adcrId);
                                detEntity.setUid(adcrMasEntity.getUid());
                                detEntity.setOrgId(org.getOrgid());
                                escEwcList.add(detEntity);
                            }
                        }
                        escEwcList = autoDcrEscEwcDetCalRepository.save(escEwcList);

                        List<Object> escEwcHistoryList = new ArrayList<>();
                        escEwcList.forEach(det -> {
                            TbWtAdcrEscEwcDetHistEntity detHistory = new TbWtAdcrEscEwcDetHistEntity();
                            BeanUtils.copyProperties(det, detHistory);
                            detHistory.setNsconnescewcpk(det.getNsconnescewcpk());
                            detHistory.sethStatus(MainetConstants.InsertMode.ADD.getStatus());
                            escEwcHistoryList.add(detHistory);
                        });
                        auditService.createHistoryForListObj(escEwcHistoryList);
                        
                    } else {
                        escCalDetList = autoDcrEscCalDetRepository.getEscCalDetailsByUidNAdcrId(adcrMasEntity.getUid(),adcrMasEntity.getAdcrId());
                        int count=0;
                        List<TbWtAdcrEscDetEntity> escList = new ArrayList<>();
                        TbWtAdcrEscDetEntity detEntity = null;
                        for(ProcessThreeESCEligibleAreaDTO escDto :autoDcrEscEwcRequestDTO.getEscDTO()) {
                            if (escCalDetList.size() > count /*&& MainetConstants.FlagU.equals(escDto.getFlag())*/) {
                                Long id = escCalDetList.get(count).getNsconnproc2b();
                                detEntity = escCalDetList.get(count);
                                BeanUtils.copyProperties(escDto, detEntity,"uid","adcrId","createdBy","createdDate","isDeleted","nsconnproc2b","orgId");
                                detEntity.setUpdatedBy(emp.getEmpId());
                                detEntity.setUpdatedDate(currentDate);
                                detEntity.setAdcrId(adcrId);
                                detEntity.setNsconnproc2b(id);// primary key
                                escList.add(detEntity);
                                count++;
                            }else {
                                detEntity = new TbWtAdcrEscDetEntity();
                                BeanUtils.copyProperties(escDto, detEntity);
                                detEntity.setCreatedBy(emp.getEmpId());
                                detEntity.setCreatedDate(currentDate);
                                detEntity.setIsDeleted(MainetConstants.FlagN);
                                detEntity.setAdcrId(adcrId);
                                detEntity.setUid(adcrMasEntity.getUid());
                                detEntity.setOrgId(org.getOrgid());
                                escList.add(detEntity);
                            }
                        }
                        escList = autoDcrEscCalDetRepository.save(escList);

                        List<Object> escEwcHistoryList = new ArrayList<>();
                        escList.forEach(det -> {
                            TbWtAdcrEscDetHistEntity detHistory = new TbWtAdcrEscDetHistEntity();
                            BeanUtils.copyProperties(det, detHistory);
                            detHistory.setNsconnproc2b(det.getNsconnproc2b());
                            detHistory.sethStatus(MainetConstants.InsertMode.ADD.getStatus());
                            escEwcHistoryList.add(detHistory);
                        });
                        auditService.createHistoryForListObj(escEwcHistoryList);    
                    }
                
                } else { // for new Request (new application Id)
                    adcrMasEntity = new TbWtAdcrEscEwcMasEntity();
                    BeanUtils.copyProperties(autoDcrEscEwcRequestDTO, adcrMasEntity);
                    adcrMasEntity.setCreatedBy(emp.getEmpId());
                    adcrMasEntity.setCreatedDate(currentDate);
                    adcrMasEntity.setIsDeleted(MainetConstants.FlagN);
                    adcrMasEntity.setOrgId(org.getOrgid());
                    adcrMasEntity = autoDcrEscEwcCalMasRepository.save(adcrMasEntity);
                    final Long adcrId = adcrMasEntity.getAdcrId();

                    if (MainetConstants.NewWaterServiceConstants.EWC.equals(autoDcrEscEwcRequestDTO.getMode())) {
                        List<TbWtAdcrEscEwcDetEntity> escEwcList = new ArrayList<>();
                        TbWtAdcrEscEwcDetEntity detEntity = null;
                        for (ProcessThreeESCEWCAreaDTO tr : autoDcrEscEwcRequestDTO.getEscEwcDTO()) {
                            detEntity = new TbWtAdcrEscEwcDetEntity();
                            BeanUtils.copyProperties(tr, detEntity);
                            detEntity.setCreatedBy(emp.getEmpId());
                            detEntity.setCreatedDate(currentDate);
                            detEntity.setIsDeleted(MainetConstants.FlagN);
                            detEntity.setAdcrId(adcrId);
                            detEntity.setUid(autoDcrEscEwcRequestDTO.getUid());
                            detEntity.setOrgId(org.getOrgid());
                            escEwcList.add(detEntity);
                        }
                        escEwcList = autoDcrEscEwcDetCalRepository.save(escEwcList);

                        List<Object> escEwcHistoryList = new ArrayList<>();
                        escEwcList.forEach(det -> {
                            TbWtAdcrEscEwcDetHistEntity detHistory = new TbWtAdcrEscEwcDetHistEntity();
                            BeanUtils.copyProperties(det, detHistory);
                            detHistory.setNsconnescewcpk(det.getNsconnescewcpk());
                            detHistory.sethStatus(MainetConstants.InsertMode.ADD.getStatus());
                            escEwcHistoryList.add(detHistory);
                        });
                        auditService.createHistoryForListObj(escEwcHistoryList);
                    } else {
                        List<TbWtAdcrEscDetEntity> escList = new ArrayList<>();
                        TbWtAdcrEscDetEntity detEntity = null;
                        for (ProcessThreeESCEligibleAreaDTO tr : autoDcrEscEwcRequestDTO.getEscDTO()) {
                            detEntity = new TbWtAdcrEscDetEntity();
                            BeanUtils.copyProperties(tr, detEntity);
                            detEntity.setCreatedBy(emp.getEmpId());
                            detEntity.setCreatedDate(currentDate);
                            detEntity.setIsDeleted(MainetConstants.FlagN);
                            detEntity.setAdcrId(adcrId);
                            detEntity.setUid(autoDcrEscEwcRequestDTO.getUid());
                            detEntity.setOrgId(org.getOrgid());
                            escList.add(detEntity);
                        }
                        escList = autoDcrEscCalDetRepository.save(escList);

                        List<Object> escEwcHistoryList = new ArrayList<>();
                        escList.forEach(det -> {
                            TbWtAdcrEscDetHistEntity detHistory = new TbWtAdcrEscDetHistEntity();
                            BeanUtils.copyProperties(det, detHistory);
                            detHistory.setNsconnproc2b(det.getNsconnproc2b());
                            detHistory.sethStatus(MainetConstants.InsertMode.ADD.getStatus());
                            escEwcHistoryList.add(detHistory);
                        });
                        auditService.createHistoryForListObj(escEwcHistoryList);

                    }
                }

            }
        } catch (Exception e) {
            log.error("Error while fetching ESC/EWC Rate For the AUTODCR Request :", e);
            autoDcrEscEwcRequestDTO.setStatus("FAILURE");
            autoDcrEscEwcRequestDTO.setFailureReason(e.getMessage().toString());
        }
        return autoDcrEscEwcRequestDTO;
    }

    private Map<Long, List<WaterTaxCalculation>> callBrmsForCharges(AutoDcrEscEwcRequestDTO autoDcrEscEwcRequestDTO,
            Map<Long, String> taxMap, Organisation org, final WaterRateMaster waterRateMaster,
            WaterTaxCalculation waterTaxCalculation, final LookUp chargeApplicableAt,
            Map<Long, List<WaterRateMaster>> waterRateMap, Map<Long, List<WaterTaxCalculation>> taxCalculationMap,
            List<TbTaxMas> taxApplicable,final Date dateOfApproval,final double totalEligibleArea,final String connType) throws CloneNotSupportedException {
        waterRateMaster.setFactor2(autoDcrEscEwcRequestDTO.getMode());
        waterTaxCalculation.setFactor2(autoDcrEscEwcRequestDTO.getMode());
        if (connType != null) {            
          waterRateMaster.setFactor1(connType);            
        }
        waterRateMaster.setOrgId(org.getOrgid());
        waterRateMaster.setServiceCode(MainetConstants.NewWaterServiceConstants.WNC);
        waterRateMaster.setChargeApplicableAt(chargeApplicableAt.getDescLangFirst());
        waterRateMaster.setBillingStartDate(dateOfApproval.getTime());
        waterRateMaster.setBillingEndDate(dateOfApproval.getTime());
        waterRateMaster.setDeptCode(MainetConstants.WATER_DEPT);
        waterTaxCalculation.setOrgId(org.getOrgid());
        waterTaxCalculation.setSlopeFactor(totalEligibleArea);

        for (TbTaxMas taxMas : taxApplicable) {
            final List<WaterRateMaster> requiredRate = new ArrayList<>();
            final List<WaterTaxCalculation> requiredCalculation = new ArrayList<>();
            WaterRateMaster rate = (WaterRateMaster) waterRateMaster.clone();
            WaterTaxCalculation taxCal = (WaterTaxCalculation) waterTaxCalculation.clone();
            taxCal.setTaxCategory(CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory1(), org).getLookUpCode());
            rate.setTaxCode(taxMas.getTaxCode());
            taxCal.setTaxCode(taxMas.getTaxCode());
            requiredRate.add(rate);
            requiredCalculation.add(taxCal);
            waterRateMap.put(taxMas.getTaxId(), requiredRate);
            taxCalculationMap.put(taxMas.getTaxId(), requiredCalculation);
        }

        Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);
        waterRates.forEach((taxId, rateList) -> {
            rateList.forEach(rates -> {
                WaterTaxCalculation cal = taxCalculationMap.get(taxId).get(0);
                cal.setBaseRate(rates.getFlatRate());
            });
        });
        return tbWtBillMasService.calculateTaxCalBRMS(taxCalculationMap);
       
    }
    
    private boolean validateESCEWCAutoDcrData(AutoDcrEscEwcRequestDTO autoDCRRequestDTO) throws FrameworkException {
        if (StringUtils.isEmpty(autoDCRRequestDTO.getUid())) {
            throw new FrameworkException("AutoDcr Uid is Blank");
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getMode())
                || !(MainetConstants.NewWaterServiceConstants.ESC.equals(autoDCRRequestDTO.getMode())
                        || MainetConstants.NewWaterServiceConstants.EWC.equals(autoDCRRequestDTO.getMode()))) {
            throw new FrameworkException("Mode is Blank/ Invalid Mode :" + autoDCRRequestDTO.getMode());
        }
        if (MainetConstants.NewWaterServiceConstants.ESC.equals(autoDCRRequestDTO.getMode())) {
            if (autoDCRRequestDTO.getEscDTO() == null || autoDCRRequestDTO.getEscDTO().isEmpty()) {
                throw new FrameworkException("ESC List can not be Empty");
            } else {
                for (ProcessThreeESCEligibleAreaDTO dto : autoDCRRequestDTO.getEscDTO()) {
                    if (dto.getDateOfApprv() == null) {
                        throw new FrameworkException("Approval Date Can not be null");
                    }
                    if (dto.getAdditionalArea() == null) {
                        throw new FrameworkException("Additional Area Can not be null");
                    }
                    if (StringUtils.isEmpty(dto.getDescOfPlan())
                            || !("IOD".equalsIgnoreCase(dto.getDescOfPlan()) || "IOA".equalsIgnoreCase(dto.getDescOfPlan())
                                    || "AA".equalsIgnoreCase(dto.getDescOfPlan()) || "BCC".equalsIgnoreCase(dto.getDescOfPlan()) || "Part OC".equalsIgnoreCase(dto.getDescOfPlan()) || "Full OC".equalsIgnoreCase(dto.getDescOfPlan()))) {
                        throw new FrameworkException("descOfPlan is blank/ Invalid descOfPlan");
                    }
                    if (StringUtils.isEmpty(dto.getFlag())
                            || !(MainetConstants.FlagU.equals(dto.getFlag()) || MainetConstants.FlagN.equals(dto.getFlag()))) {
                        throw new FrameworkException("Flag is blank /Invalid flag");
                    }
                }
            }
        }
        if (MainetConstants.NewWaterServiceConstants.EWC.equals(autoDCRRequestDTO.getMode())) {
            if (autoDCRRequestDTO.getEscEwcDTO() == null || autoDCRRequestDTO.getEscEwcDTO().isEmpty()) {
                throw new FrameworkException("ESC + EWC  List can not be Empty");
            } else {
                for (ProcessThreeESCEWCAreaDTO dto : autoDCRRequestDTO.getEscEwcDTO()) {
                    if (dto.getDateOfApprv() == null) {
                        throw new FrameworkException("Approval Date Can not be null");
                    }
                    if (dto.getResEligibleArea() == null && dto.getComEligibleArea() == null) {
                        throw new FrameworkException("ESC List can not be Empty");
                    }
                    if (StringUtils.isEmpty(dto.getDescOfPlan())
                            || !("IOD".equalsIgnoreCase(dto.getDescOfPlan()) || "IOA".equalsIgnoreCase(dto.getDescOfPlan())
                                    || "AA".equalsIgnoreCase(dto.getDescOfPlan()) || "BCC".equalsIgnoreCase(dto.getDescOfPlan()) || "Part OC".equalsIgnoreCase(dto.getDescOfPlan()) || "Full OC".equalsIgnoreCase(dto.getDescOfPlan()))) {
                        throw new FrameworkException("descOfPlan is blank/ Invalid descOfPlan");
                    }
                    if (StringUtils.isEmpty(dto.getFlag())
                            || !(MainetConstants.FlagU.equals(dto.getFlag()) || MainetConstants.FlagN.equals(dto.getFlag()))) {
                        throw new FrameworkException("Flag is blank /Invalid flag");
                    }
                }
            }
        }

        return true;
    }
    
    
    private boolean validateAdcrPaymentResponse(TbWtAdcrPaymentRequestDto autoDCRRequestDTO) throws FrameworkException {

        if (StringUtils.isEmpty(autoDCRRequestDTO.getUid())) {
            throw new FrameworkException("AutoDcr Uid is Blank");
        }
        if (StringUtils.isEmpty(autoDCRRequestDTO.getMode())
                || !(MainetConstants.NewWaterServiceConstants.ESC.equals(autoDCRRequestDTO.getMode())
                        || MainetConstants.NewWaterServiceConstants.EWC.equals(autoDCRRequestDTO.getMode()))) {
            throw new FrameworkException("Mode is Blank/ Invalid Mode :" + autoDCRRequestDTO.getMode());
        }
        TbWtAdcrEscEwcMasEntity adcrMasEntity = autoDcrEscEwcCalMasRepository.getByUid(autoDCRRequestDTO.getUid(),
                autoDCRRequestDTO.getMode());
        if (adcrMasEntity == null) {
            throw new FrameworkException("No Record Found For AutoDcr Id :" + autoDCRRequestDTO.getUid() + " and Mode :"
                    + autoDCRRequestDTO.getMode());
        }
        if (!autoDCRRequestDTO.getDocumentList().isEmpty()) {
            for (DocumentDetailsVO vo : autoDCRRequestDTO.getDocumentList()) {
                if (StringUtils.isEmpty(vo.getDocumentByteCode()) || StringUtils.isEmpty(vo.getDocumentName())) {
                    throw new FrameworkException("Document details such as documentName, byte code is missing");
                }
            }
        } else {
            throw new FrameworkException("Invalid Request : Documents are blank");
        }

        return true;
    }
    
    @Override
    @POST
    @Transactional
    @Path("/savePaymentResponse")
    public String savePaymentResponse(@RequestBody TbWtAdcrPaymentRequestDto autoDCRRequestDTO) {
        JSONObject json = new JSONObject();
        List<DocumentDetailsVO> responseDocument= new ArrayList<>();
        try {
            if (validateAdcrPaymentResponse(autoDCRRequestDTO)) {
                Organisation org = new Organisation();
                org.setOrgid(1L);// explicitly Define as 1 for Aqua
                Employee emp = employeeService.getEmployeeByLoginName(MainetConstants.Water.AUTODCR_EMP_LOGINNAME, org, "0");// 0-- Active ; 1 -- Deleted
                if (emp == null) {
                    throw new FrameworkException("Employee Not Found For AutoDCR");
                }
                StringBuilder builder = new StringBuilder();
                builder.append(org.getOrgid()).append(MainetConstants.FILE_PATH_SEPARATOR).append(MainetConstants.Water.AUTODCR).append(MainetConstants.FILE_PATH_SEPARATOR).append(Utility.getTimestamp());
                final String dirPath = builder.toString();
                
                final FileUploadDTO uploadDTO = new FileUploadDTO();                
                final ServiceMaster service = serviceMasterService.getServiceByShortName(MainetConstants.NewWaterServiceConstants.AUTODCR, org.getOrgid());

                if (service != null) {
                    uploadDTO.setServiceId(service.getSmServiceId());
                    uploadDTO.setDeptId(service.getTbDepartment().getDpDeptid());
                }
                uploadDTO.setDirPath(dirPath);
                uploadDTO.setFileNetPath(filenetPath);
                uploadDTO.setLangId(Long.valueOf(String.valueOf(MainetConstants.DEFAULT_LANGUAGE_ID)));
                uploadDTO.setOrgId(org.getOrgid());
                uploadDTO.setUserId(emp.getEmpId());
                uploadDTO.setReferenceId(autoDCRRequestDTO.getUid());

                for (DocumentDetailsVO document : autoDCRRequestDTO.getDocumentList()) {
                    document.setAttFromPath(dirPath + MainetConstants.FILE_PATH_SEPARATOR + document.getDocumentName());
                   
                }
                
                fileUpload.saveFileToPath(autoDCRRequestDTO.getDocumentList(), uploadDTO);
                
                AutoDCRReceiptEntity receiptEntity = new  AutoDCRReceiptEntity();
                BeanUtils.copyProperties(autoDCRRequestDTO, receiptEntity);
                receiptEntity.setCreatedDate(new Date());
                receiptEntity.setCreatedBy(emp.getEmpId());                    
                autoDCRReceiptRepository.save(receiptEntity);
                
                json.put("status", "SUCCESS");
                json.put("autoDcr_Uid", autoDCRRequestDTO.getUid());
                json.put("failureReason", "null");
                json.put("documentList", responseDocument);
            }
        } catch (Exception e) {
            log.error("Exception Occured While Saving Autodcr payment response from third party vendor :" + autoDCRRequestDTO.getUid());
            json.put("status","FAILURE");
            json.put("autoDcr_Uid", autoDCRRequestDTO.getUid());
            json.put("failureReason", e.getMessage().toString());
            json.put("documentList", responseDocument);
            //throw new FrameworkException("Exception Occured While Saving Compliance Form :", e);
        }
        return json.toString();
    }


    public byte[] downloadPDF(String pdfUrl) throws IOException {
        URL url = new URL(pdfUrl);
        URLConnection connection = url.openConnection();

        try (InputStream inputStream = connection.getInputStream();
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {        
            PDDocument doc = new PDDocument();           
            doc.save(outputStream);
            return outputStream.toByteArray();
        }
    }
    
    @Override
    @Transactional
    @POST
    @Path("/updateDocsToAutoDcr/appId/{auqaUid}/docType/{docType}/fkId/{fkId}/path/{path}")
    public void updateDocsToAutoDcr(@PathParam("auqaUid") Long aquaUid, @PathParam("docType") String docType,
            @PathParam("fkId") Long fkId,@PathParam("path") String path) {
        new Thread(() -> pushDocsToAutoDCR(aquaUid, docType, fkId,path)).start(); 
    }

    private void pushDocsToAutoDCR(Long aquaUid, String docType, Long fkId, String path) {
        // get autodcr application
        log.error("start pushDocsToAutoDCR Method");
        Organisation org = new Organisation();
        org.setOrgid(1L);
        AutoDCREntity entity = autoDcrRepository.getByAquaUid(aquaUid);
        if (entity != null) { // Update those entity it has already autoDcr request are in table with aquaUid
            final String url = ApplicationSession.getInstance()
                    .getMessage("AQUA_AUTODCR_PFORM_POSTING");

            final Base64 base64 = new Base64();
            AutodcrDocsRequestDTO requestDto = new AutodcrDocsRequestDTO();

            AutoDCRRequestDocEntity requestEnitity = autoDCRRequestDocRepository.findByAppIdAndUid(entity.getAquaUid(),
                    entity.getUid());           
            try {
                if (requestEnitity != null) {
                    requestEnitity.setUpdatedDate(new Date());
                } else {
                    requestEnitity = new AutoDCRRequestDocEntity();
                    requestEnitity.setCreatedDate(new Date());
                }

                requestDto.setUid(entity.getUid());
                requestDto.setApiKey(ApplicationSession.getInstance().getMessage("aqua.autodcr.auth.key"));
                requestDto.setAquaNumber(entity.getAquaUid().toString());
                TbWtCsmrInfoEntity csmrInfo = waterRepository.getCcnDetailsByAppId(entity.getAquaUid(), org.getOrgid());
				if (csmrInfo != null) {
					requestDto.setCsCcn(csmrInfo.getCsCcn());
				}
                requestEnitity.setAppId(aquaUid);
                requestEnitity.setFkId(fkId);
                requestEnitity.setUid(entity.getUid());
                
                ObjectMapper mapper = new ObjectMapper();           
                
                if (MainetConstants.Water.PFORM.equals(docType)) {
                    List<PFormDTO> pFormList = waterCommonService.getPFormDetails(aquaUid, 1L);// to get pform condition and fkId
                    if (!pFormList.isEmpty()) {
                        PFormDTO pform = pFormList.get(0);
                        String fileName=aquaUid+MainetConstants.operator.UNDER_SCORE +MainetConstants.Water.PFORM + MainetConstants.PDF_EXTENSION;
                        final File file = new File(ApplicationSession.getInstance().getMessage("tempfilepath")+MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER+
                                MainetConstants.FILE_PATH_SEPARATOR + fileName);
                        final FileOutputStream fileOutputStream = new FileOutputStream(file);
                       List<Long> fkIds = pFormList.stream().map(PFormDTO::getProcessFourId).distinct().collect(Collectors.toList());
                        if (!fkIds.isEmpty()) {
                            try {
                                PDFMergerUtility ut = new PDFMergerUtility();
                                for (Long id : fkIds) {
                                    String pformURL = setPformURL(pFormList, pform.getCcnCategoryTypeCode(), aquaUid, id);// set PFORM report
                                    ut.addSource(new ByteArrayInputStream(downloadPDF(pformURL)));
                                }
                                ut.setDestinationStream(fileOutputStream);
                                ut.mergeDocuments(MemoryUsageSetting.setupTempFileOnly());
                            } catch (Exception e) {
                                log.error("error occured ------->" + e);
                            } finally {
                                fileOutputStream.close();
                            }
                        }
                        //String PformURL = setPformURL(pFormList,pform.getCcnCategoryTypeCode(),aquaUid,pform.getProcessFourId());// set pform report
                        String byteCodeString = base64.encodeToString(downloadPDF(ApplicationSession.getInstance().getMessage("aqua.private.url")+MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER+
                                MainetConstants.operator.FORWARD_SLACE + fileName));// download in byteString

                        requestDto.setBinaryData(byteCodeString);
                        requestDto.setAppStatus("1");//for In-progress
                        requestDto.setRemarks("P form is approved");
                        requestDto.setCertificateType("1");//for P form
                        requestEnitity.setPformRequest(mapper.writeValueAsString(requestDto));
                    }
                } else if (MainetConstants.Water.FORM_270A.equals(docType)) {
                    String form270AURL = ServiceEndpoints.AQUA_PRIVATE_BIRT_REPORT_URL + "=" + MainetConstants.Water.FORM_270A
                            + ".rptdesign&fkid=" + fkId + "&__format=pdf";
                    String byteCodeString = base64.encodeToString(downloadPDF(form270AURL));// download in byteString
                    requestDto.setBinaryData(byteCodeString);
                    requestDto.setAppStatus("3");//for Approved
                    requestDto.setRemarks("270 A is generated");
                    requestDto.setCertificateType("2"); //for 270A
                    requestEnitity.setRequest270A(mapper.writeValueAsString(requestDto));
                }else if(MainetConstants.Water.REJECTION_LETTER.equals(docType)) {
                    String byteCodeString = base64.encodeToString(downloadPDF(ApplicationSession.getInstance().getMessage("aqua.private.url")+path));
                    requestDto.setBinaryData(byteCodeString);
                    requestDto.setAppStatus("2");//for Rejection
                    requestDto.setRemarks("Application Rejected and Rejection Letter is generated");
                    requestDto.setCertificateType("3"); //for Rejection
                    requestEnitity.setRequest270A(mapper.writeValueAsString(requestDto));
                    
                }

                final ResponseEntity<?> responseObj = RestClient.callRestTemplateClient(requestDto, url.toString());
                if ((responseObj == null) ||
                        (!(responseObj.getStatusCode() == HttpStatus.OK
                                || responseObj.getStatusCode() == HttpStatus.NO_CONTENT
                                || responseObj.getStatusCode() == HttpStatus.CREATED
                                || responseObj.getStatusCode() == HttpStatus.ACCEPTED))) {
                    if (MainetConstants.Water.PFORM.equals(docType)) {
                        requestEnitity.setPformLog("ERROR");
                        requestEnitity.setPformResponse(responseObj.getBody().toString());
                    } else {
                        requestEnitity.setLog270A("ERROR");
                        requestEnitity.setResponse270A(responseObj.getBody().toString());
                    }

                } else {
                    if (MainetConstants.Water.PFORM.equals(docType)) {
                        requestEnitity.setPformLog("SUCCESS");
                        requestEnitity.setPformResponse(responseObj.getBody().toString());
                    } else {
                        requestEnitity.setLog270A("SUCCESS");
                        requestEnitity.setResponse270A(responseObj.getBody().toString());
                    }

                }
            } catch (Exception e) {
                log.error("Error Occured While Updating document Status in AUTODCR", e);
                if (MainetConstants.Water.PFORM.equals(docType)) {
                    requestEnitity.setPformLog("ERROR");
                    requestEnitity.setPformResponse(
                            (e.toString()).length() <= 1000 ? e.toString() : StringUtils.substring(e.toString(), 0, 1000));
                } else {
                    requestEnitity.setLog270A("ERROR");
                    requestEnitity.setResponse270A(
                            (e.toString()).length() <= 1000 ? e.toString() : StringUtils.substring(e.toString(), 0, 1000));
                }
            } finally {
                autoDCRRequestDocRepository.save(requestEnitity);
            }
        }else {
            log.error("no autodcr request found");
        }
        log.error("end of pushDocsToAutoDCR method");
    }
    
    
    @Override
    @GET
    @Transactional
    @Path("/generate270ACertificate/{auqaUid}")
    public Response generate270ACertificate(@PathParam("fkId") Long fkId) {
        try {
            String reportName = MainetConstants.Water.FORM_270A;
            String uri = ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&fkid=" + fkId + "&__format=pdf";
            java.net.URI location = new java.net.URI(uri);
            return Response.temporaryRedirect(location).build();

        } catch (Exception e) {
            throw new FrameworkException("Exception Occured While generating 270 A", e);
        }

    }
    
    @Override
    @Transactional
    public TbWtAdcrPaymentRequestDto getAutoDcrReceiptDetails(String rcptNo) {
    	AutoDCRReceiptEntity receiptEntity = autoDCRReceiptRepository.findByReceiptNo(rcptNo);
		if (receiptEntity != null) {
			TbWtAdcrPaymentRequestDto autoDCRRequestDTO = new TbWtAdcrPaymentRequestDto();
			BeanUtils.copyProperties(receiptEntity, autoDCRRequestDTO);
			return autoDCRRequestDTO;
		} else {
			log.error("No AutoDCR payment receipt found for receipt number: " + rcptNo);
		}
		return null;
    }
    
    @Override
    @Transactional
    public TbWtAdcrPaymentRequestDto getAdcrReceiptDataByChallan(String challanNo) {
    	AutoDCRReceiptEntity receiptEntity = autoDCRReceiptRepository.findByChallanNumber(challanNo);
		if (receiptEntity != null) {
			TbWtAdcrPaymentRequestDto autoDCRRequestDTO = new TbWtAdcrPaymentRequestDto();
			BeanUtils.copyProperties(receiptEntity, autoDCRRequestDTO);
			return autoDCRRequestDTO;
		} else {
			log.error("No AutoDCR payment receipt found for Challan: " + challanNo);
		}
		return null;
    }
 
}
