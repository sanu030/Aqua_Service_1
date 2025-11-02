package com.abm.mainet.cfc.objection.service;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.bill.service.BillGenerationService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.objection.dao.IObjectionServiceDAO;
import com.abm.mainet.cfc.objection.domain.TbObjectionEntity;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.cfc.objection.repository.ObjectionMastRepository;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dao.IDepartmentDAO;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.LocationOperationWZMapping;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.dto.TbServicesMst;
import com.abm.mainet.common.master.repository.LocationMasJpaRepository;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.master.service.TbServicesMstService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IOrganisationService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;

import io.swagger.annotations.Api;

@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.cfc.objection.service.IObjectionDetailsService")
@Api(value = "/objection")
@Path("/objection")
public class ObjectionDetailsServiceImpl implements IObjectionDetailsService {

    private static final long serialVersionUID = 1L;

    private static final Logger LOGGER = LoggerFactory.getLogger(ObjectionDetailsServiceImpl.class);

    @Autowired
    IObjectionServiceDAO iObjectionServiceDAO;

    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;

    @Resource
    private DepartmentService departmentService;

    @Autowired
    private MessageSource messageSource;

    @Resource
    private ApplicationService applicationService;

    @Resource
    private IDepartmentDAO iDepartmentDAO;

    @Resource
    private LocationMasJpaRepository locationMasJpaRepository;

    @Autowired
    private ObjectionMastRepository objectionMastRepository;

    @Autowired
    private DepartmentService DepartmentService;

    @Resource
    private TbServicesMstService tbServicesMstService;

    @Autowired
    private NoticeMasterService noticeMasterService;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Resource
    private IFileUploadService fileUploadService;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private ISMSAndEmailService iSMSAndEmailService;

    @Autowired
    private IOrganisationService iOrganisationService;

    @Autowired
    private TbDepartmentService tbDepartmentService;

    @Autowired
    private CommonService commonService;
    
	@Autowired
	private ILocationMasService locationMasService;
	
	@Autowired
	private IChallanService challanService;

    /*
     * @Autowired private FinancialYearService financialYearService;
     */

    @Override
    @WebMethod(exclude = true)
    public List<ObjectionDetailsDto> getObjectionList(final Long orgId, final Long objectionDeptId, final Long serviceId,
            final String referenceNumber, String objectionNo) {

        List<Object[]> tbObjectionList = iObjectionServiceDAO.getObjectionDetails(orgId, objectionDeptId, serviceId,
                referenceNumber, objectionNo);
        List<ObjectionDetailsDto> objectDetailsList = new ArrayList<>();
        ObjectionDetailsDto dto = null;
        Integer iSerialNumber = 1;
        for (Object[] obj : tbObjectionList) {
            dto = new ObjectionDetailsDto();
            dto.setObjectionSerialNumber(iSerialNumber);
            dto.setObjectionId(Long.valueOf(obj[0].toString()));
            dto.setfName(obj[1].toString());
            if (obj[4] != null) {
                dto.setBillNo(obj[4].toString());
            }

            dto.setObjectionDate((Date) (obj[5]));
            // dto.setServiceId(tbObjectionEntityList.get(i).getServiceId());
            dto.setObjectionReferenceNumber(obj[3].toString());
            // dto.setObjectionAddReferenceNumber(tbObjectionEntityList.get(i).getObjectionAddReferenceNumber());
            dto.setObjectionNumber(obj[2].toString());
            dto.setlName(obj[6].toString());
            if (obj[7] != null) {
                dto.setSupplymentryBillNo(obj[7].toString());

            }
            // dto.setObjectionStatus(tbObjectionEntityList.get(i).getObjectionStatus());
            // dto.setObjectionDeptId(tbObjectionEntityList.get(i).getObjectionDeptId());
            // dto.setObjectionDetails(tbObjectionEntityList.get(i).getObjectionDetails());
            objectDetailsList.add(dto);
            iSerialNumber++;
        }
        return objectDetailsList;
    }

    @Override
    @POST
    @Path("/getDepartmentList")
    @Produces(MediaType.APPLICATION_JSON)
    public Set<LookUp> getDepartmentList(@RequestBody ObjectionDetailsDto objDto) {
        Set<LookUp> departments = new HashSet<>();
        List<Department> depts = DepartmentService.getDepartments(MainetConstants.STATUS.ACTIVE);

        depts.forEach(dept -> {
            LookUp detData = new LookUp();
            detData.setDescLangFirst(dept.getDpDeptdesc());
            detData.setDescLangSecond(dept.getDpNameMar());
            detData.setLookUpId(dept.getDpDeptid());
            detData.setLookUpCode(dept.getDpDeptcode());
            departments.add(detData);
        });
        return departments;

    }

    @Override
    @POST
    @Path("/getLocationList")
    @Produces(MediaType.APPLICATION_JSON)
    public Set<LookUp> getLocationByDepartmentInLookup(@RequestBody ObjectionDetailsDto objDto) {
        Set<LookUp> locations = new HashSet<>();
        List<LocationMasEntity> locationList = locationMasJpaRepository.findAllLocationWithWZMappingByDeptId(objDto.getOrgId(),
                objDto.getObjectionDeptId());
        locationList.forEach(location -> {
            LookUp detData = new LookUp();
            detData.setDescLangFirst(location.getLocNameEng());
            detData.setDescLangSecond(location.getLocNameReg());
            detData.setLookUpId(location.getLocId());
            locations.add(detData);
        });
        return locations;

    }

    @Override
    @POST
    @Path("/getservicesByDeptId")
    @Produces(MediaType.APPLICATION_JSON)
    public Set<LookUp> getservicesByDeptIdWithLookup(@RequestBody ObjectionDetailsDto objDto) {
        Set<LookUp> serviceLookup = new HashSet<>();
        List<TbServicesMst> serviceList = tbServicesMstService.findALlActiveServiceByDeptId(objDto.getObjectionDeptId(),
                objDto.getOrgId());
        serviceList.forEach(service -> {
            LookUp detData = new LookUp();
            detData.setDescLangFirst(service.getSmServiceName());
            detData.setDescLangSecond(service.getSmServiceNameMar());
            detData.setLookUpId(service.getSmServiceId());
            detData.setLookUpCode(service.getSmShortdesc());
            serviceLookup.add(detData);
        });
        return serviceLookup;
    }

    @Transactional
    public ObjectionDetailsDto saveObjectionAndCallWorkFlow(ObjectionDetailsDto objectionDetailsDto, Organisation org) {
        saveObjection(objectionDetailsDto, org);
        // saveReceivableDemandEntry(objectionDetailsDto);
        sendSmsAndEmail(objectionDetailsDto);
        return objectionDetailsDto;
    }

    @Transactional
    public void saveObjection(ObjectionDetailsDto objectionDetailsDto, Organisation org) {
        // --varsha objectionDetailsDto.setApmApplicationId(54656565454L);// for testing
        objectionDetailsDto.setApmApplicationId(0L);
        if (objectionDetailsDto.getLocId() != null) {
            setDeptWardZone(objectionDetailsDto);
        }
        saveAndUpateObjectionMaster(objectionDetailsDto, objectionDetailsDto.getUserId(), objectionDetailsDto.getIpAddress());
        RequestDTO reqDto = new RequestDTO();
        setRequestApplicantDetails(reqDto, objectionDetailsDto, objectionDetailsDto.getOrgId(), objectionDetailsDto.getUserId());
        fileUploadService.doFileUpload(objectionDetailsDto.getDocs(), reqDto);
        String objOn = CommonMasterUtility.getNonHierarchicalLookUpObject(objectionDetailsDto.getObjectionOn(),
                UserSession.getCurrent().getOrganisation()).getLookUpCode();
        saveReceivableDemandEntry(objectionDetailsDto, org);
        if (MainetConstants.Objection.ObjectionOn.BILL.equals(objOn)) {
            // initiateWorkflow(objectionDetailsDto);
        } else {
            signalWorkFlow(objectionDetailsDto);
        }

    }

    private void signalWorkFlow(ObjectionDetailsDto objectionDto) {
        WorkflowTaskAction workflowAction = new WorkflowTaskAction();
        workflowAction.setApplicationId(objectionDto.getApmApplicationId());
        workflowAction.setDecision(MainetConstants.WorkFlow.Decision.APPROVED);
        workflowAction.setReferenceId(objectionDto.getObjectionNumber());
        workflowAction.setIsPaymentGenerated(objectionDto.getIsPaymentGenerated());
        workflowAction.setPaymentMode(objectionDto.getPaymentMode());
        Employee emp = new Employee();
        emp.setEmpId(objectionDto.getUserId());
        emp.setEmpname(objectionDto.getEname());
        emp.setEmplType(objectionDto.getEmpType());
        iWorkflowActionService.signalWorkFlow(workflowAction, emp, objectionDto.getOrgId(),
                objectionDto.getServiceId(), MainetConstants.WorkFlow.Signal.HEARING);
    }

    private void initiateWorkflow(ObjectionDetailsDto objectionDto) {
        ApplicationMetadata applicationData = new ApplicationMetadata();
        final ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
        // applicationData.setApplicationId(provisionalAssesmentMstDto.getApmApplicationId());
        applicationData.setReferenceId(objectionDto.getObjectionNumber());
        applicationData.setIsCheckListApplicable(false);
        applicationData.setOrgId(objectionDto.getOrgId());
        applicantDetailDto.setServiceId(objectionDto.getServiceId());
        applicantDetailDto.setDepartmentId(objectionDto.getObjectionDeptId());
        applicantDetailDto.setUserId(objectionDto.getUserId());
        applicantDetailDto.setOrgId(objectionDto.getOrgId());       
        if(objectionDto.getLocId()!=null) {
        	LocOperationWZMappingDto operWZDto = locationMasService.findOperLocationAndDeptId(objectionDto.getLocId(), objectionDto.getObjectionDeptId());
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
        }

        commonService.initiateWorkflowfreeService(applicationData, applicantDetailDto);
    }

    @Override
    @Transactional
    public ObjectionDetailsDto initiateWorkflowForBillDispute(Long objId, Long orgId, Long userId) {
        ObjectionDetailsDto objectionDto = getObjectionDetailByObjId(orgId, objId);
        objectionDto.setUserId(userId);
        initiateWorkflow(objectionDto);
        return objectionDto;
    }

    private void setDeptWardZone(ObjectionDetailsDto objectionDto) {
        LocationOperationWZMapping locOperationWZ = locationMasJpaRepository.findbyLocationAndDepartment(objectionDto.getLocId(),
                objectionDto.getObjectionDeptId());
        if (locOperationWZ != null) {
            if (locOperationWZ.getCodIdOperLevel1() != null) {
                objectionDto.setCodIdOperLevel1(locOperationWZ.getCodIdOperLevel1());
            }
            if (locOperationWZ.getCodIdOperLevel2() != null) {
                objectionDto.setCodIdOperLevel1(locOperationWZ.getCodIdOperLevel1());
            }
            if (locOperationWZ.getCodIdOperLevel3() != null) {
                objectionDto.setCodIdOperLevel1(locOperationWZ.getCodIdOperLevel1());
            }
            if (locOperationWZ.getCodIdOperLevel4() != null) {
                objectionDto.setCodIdOperLevel1(locOperationWZ.getCodIdOperLevel1());
            }
            if (locOperationWZ.getCodIdOperLevel5() != null) {
                objectionDto.setCodIdOperLevel1(locOperationWZ.getCodIdOperLevel1());
            }
        }
    }

    private void setRequestApplicantDetails(final RequestDTO reqDto, ObjectionDetailsDto objDto, Long orgId, Long empId) {
        reqDto.setApplicationId(objDto.getApmApplicationId());
        reqDto.setfName(reqDto.getfName());
        reqDto.setDeptId(objDto.getObjectionDeptId());
        reqDto.setOrgId(orgId);
        reqDto.setServiceId(objDto.getServiceId());
        reqDto.setLangId(Long.valueOf(objDto.getLangId()));
        reqDto.setUserId(empId);
        reqDto.setReferenceId(objDto.getObjectionNumber());
    }

    @Transactional
    @Override
    public void saveAndUpateObjectionMaster(ObjectionDetailsDto objectionDetailsDto, Long empId, String ipAddress) {
        String objectionNumber = generateObjectionNumber(objectionDetailsDto);
        objectionDetailsDto.setObjectionNumber(objectionNumber);
        TbObjectionEntity objEnt = new TbObjectionEntity();
        BeanUtils.copyProperties(objectionDetailsDto, objEnt);
        if (objEnt.getObjectionId() == null) {
            objEnt.setCreatedBy(empId);
            objEnt.setLgIpMac(ipAddress);
            objEnt.setCreatedDate(new Date());
            objEnt.setObjectionDate(new Date());

        } else {
            objEnt.setUpdatedBy(empId);
            objEnt.setLgIpMacUpd(ipAddress);
            objEnt.setUpdatedDate(new Date());
        }
        objectionMastRepository.save(objEnt);
        objectionDetailsDto.setObjectionId(objEnt.getObjectionId());
    }

    private String generateObjectionNumber(ObjectionDetailsDto objectionDetailsDto) {
        final Long seq = seqGenFunctionUtility.generateSequenceNo(MainetConstants.CommonConstants.COM,
                MainetConstants.OBJECTION_COMMON.OBJECTION_TB_OBJECTION_ENTITY, MainetConstants.OBJECTION_COMMON.OBJECTION_NUMBER,
                objectionDetailsDto.getOrgId(), MainetConstants.FlagF, null);
        Organisation org = iOrganisationService.getOrganisationById(objectionDetailsDto.getOrgId());
        String deptCode = tbDepartmentService.findDepartmentShortCodeByDeptId(objectionDetailsDto.getObjectionDeptId(),
                objectionDetailsDto.getOrgId());
        String currentYear = null;
        try {
            currentYear = Utility.getFinancialYearFromDate(new Date());
        } catch (Exception e) {
        }
        final String year[] = currentYear.split("-");
        final String finYear = year[0].substring(2) + year[1].substring(2);
        final String num = seq.toString();
        final String paddingAppNo = String.format(MainetConstants.CommonMasterUi.CD, Integer.parseInt(num));
        return org.getOrgShortNm().concat(deptCode).concat(finYear).concat(paddingAppNo);
    }

    private void sendSmsAndEmail(ObjectionDetailsDto objectionDetailsDto) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setEmail(objectionDetailsDto.geteMail());
        dto.setAppName(String.join(" ",
                Arrays.asList(objectionDetailsDto.getfName(), objectionDetailsDto.getmName(), objectionDetailsDto.getlName())));
        dto.setMobnumber(objectionDetailsDto.getMobileNo());
        // --varsha dto.setAppNo(objectionDetailsDto.getApmApplicationId().toString());
        dto.setAppNo(objectionDetailsDto.getObjectionReferenceNumber());
        dto.setReferenceNo(objectionDetailsDto.getObjectionReferenceNumber());
        dto.setObjectionNo(objectionDetailsDto.getObjectionNumber());
        dto.setFrmDt(Utility.dateToString(new Date()));
        dto.setUserId(objectionDetailsDto.getUserId());
        dto.setBillNo(objectionDetailsDto.getBillNo());
        dto.setAmount(objectionDetailsDto.getBillAmount());
       
        dto.setDate(objectionDetailsDto.getBmBillDueDate());
        dto.setLangId(1);
        
        String paymentUrl = MainetConstants.OBJECTION_COMMON.OBJECTION_SMS_EMAIL;
        Organisation org = new Organisation();
        org.setOrgid(objectionDetailsDto.getOrgId());
        iSMSAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, paymentUrl,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED, dto, org, Utility.getDefaultLanguageId(org));

    }

    @Override
    @POST
    @Path("/saveObjection")
    @Produces(MediaType.APPLICATION_JSON)
    public ObjectionDetailsDto saveObjectionWithValidation(@RequestBody ObjectionDetailsDto objDto) {
        Map<String, Long> result = getApplicationNumberByRefNo(objDto);
        objDto.setApmApplicationId(result.get(MainetConstants.Objection.APPLICTION_NO));
        List<String> error = validateObjection(objDto);
        if (error.isEmpty()) {
            Organisation org = new Organisation();
            org.setOrgid(objDto.getOrgId());
            saveObjectionAndCallWorkFlow(objDto, org);
        }
        return objDto;

    }

    private List<String> validateObjection(ObjectionDetailsDto objDto) {
        List<String> error = new ArrayList<>();
        if (objDto.getApmApplicationId() != null) {
            final ApplicationSession session = ApplicationSession.getInstance();
            Organisation org = new Organisation();
            org.setOrgid(objDto.getOrgId());
            String objOn = CommonMasterUtility.getNonHierarchicalLookUpObject(objDto.getObjectionOn(),
                    org).getLookUpCode();
            if (MainetConstants.Objection.ObjectionOn.NOTICE.equals(objOn)) {
                if (objDto.getNoticeNo() != null && !objDto.getNoticeNo().isEmpty()) {
                    boolean validNoticeNo = true;
                    int notCount = noticeMasterService.getCountOfNotByRefNoAndNotNo(objDto.getOrgId(),
                            objDto.getObjectionReferenceNumber(),
                            objDto.getNoticeNo());
                    if (notCount <= 0) {
                        error.add(session.getMessage("obj.validation.noticeNo.valid"));
                        validNoticeNo = false;
                    }
                    if (validNoticeNo) {
                        int count = noticeMasterService.getCountOfNotBeforeDueDateByRefNoAndNotNo(objDto.getOrgId(),
                                objDto.getObjectionReferenceNumber(),
                                objDto.getNoticeNo());
                        if (count <= 0) {
                            error.add(session.getMessage("obj.validation.noticeNo"));
                        }
                    }
                }
            } else if (MainetConstants.Objection.ObjectionOn.FIRST_APPEAL.equals(objOn)) {
                if (objDto.getServiceId() != null) {
                    boolean isRTSService = serviceMasterService.isServiceRTS(objDto.getServiceId(), objDto.getOrgId());
                    if (!isRTSService) {
                        error.add(session.getMessage("obj.validation.rts"));
                    }
                }

            }
        }
        return error;
    }

    @Override
    @WebMethod(exclude = true)
    public List<Department> getActiveDepartment() {
        return iDepartmentDAO.getAllDepartment(MainetConstants.STATUS.ACTIVE);
    }

    @Override
    @WebMethod(exclude = true)
    public ObjectionDetailsDto getObjectionDetailByAppId(Long orgid, Long serviceId, Long applicationId) {
        TbObjectionEntity objEnt = objectionMastRepository.getObjectionDetailByAppId(orgid, applicationId, serviceId);
        ObjectionDetailsDto objDto = new ObjectionDetailsDto();
        BeanUtils.copyProperties(objEnt, objDto);
        return objDto;
    }

    @Override
    @WebMethod(exclude = true)
    public ObjectionDetailsDto getObjectionDetailByObjNo(Long orgid, String objNo) {
        TbObjectionEntity objEnt = objectionMastRepository.getObjectionDetailByObjNo(orgid, objNo);
        ObjectionDetailsDto objDto = null;
        if (objEnt != null) {
            objDto = new ObjectionDetailsDto();
            BeanUtils.copyProperties(objEnt, objDto);
        }
        return objDto;
    }

    @Override
    @WebMethod(exclude = true)
    public ObjectionDetailsDto getObjectionDetailByObjId(Long orgid, Long ObjId) {
        ObjectionDetailsDto objDto = null;
        TbObjectionEntity objEnt = objectionMastRepository.getObjectionDetailByObjId(orgid, ObjId);
        if (objEnt != null) {
            objDto = new ObjectionDetailsDto();
            BeanUtils.copyProperties(objEnt, objDto);
        }
        return objDto;
    }

    @Override
    @WebMethod(exclude = true)
    public ObjectionDetailsDto getObjectionDetailByBillNo(Long orgid, String billNo) {
        ObjectionDetailsDto objDto = null;
        TbObjectionEntity objEnt = objectionMastRepository.getObjectionDetailByBillNo(orgid, billNo);
        if (objEnt != null) {
            objDto = new ObjectionDetailsDto();
            BeanUtils.copyProperties(objEnt, objDto);
        }
        return objDto;
    }

    @SuppressWarnings("unchecked")
    @Override
    @WebMethod(exclude = true)
    public Map<String, Long> getApplicationNumberByRefNo(ObjectionDetailsDto objDto) {
        Map<String, Long> result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;
        try {
            deptCode = departmentService.getDeptCode(objDto.getObjectionDeptId());
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage("objection.lbl") + deptCode, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName,
                        ApplicationContextProvider.getApplicationContext()
                                .getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider
                        .getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 4, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        "getApplicationNumberByRefNo", new Class[] { String.class, Long.class, Long.class, Long.class });
                result = (Map<String, Long>) ReflectionUtils.invokeMethod(method,
                        dynamicServiceInstance, new Object[] { objDto.getObjectionReferenceNumber(), objDto.getServiceId(),
                                objDto.getOrgId(), objDto.getUserId() });
            }
        } catch (Exception e) {
            throw new FrameworkException(
                    "Exception in Objection for finding reference Number  :" + objDto.getObjectionReferenceNumber(), e);
        }
        return result;
    }

    @Override
    @WebMethod(exclude = true)
    public boolean isValidBillNoForObjection(ObjectionDetailsDto objDto) {
        boolean result = false;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;
        try {
            deptCode = departmentService.getDeptCode(objDto.getObjectionDeptId());
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage("objection.lbl") + deptCode, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName,
                        ApplicationContextProvider.getApplicationContext()
                                .getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider
                        .getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 4, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        "isValidBillNoForObjection",
                        new Class[] { String.class, String.class, Date.class, Long.class, Long.class });
                result = (boolean) ReflectionUtils.invokeMethod(method,
                        dynamicServiceInstance,
                        new Object[] { objDto.getObjectionReferenceNumber(), objDto.getBillNo().toString(),
                                objDto.getBillDueDate(),
                                objDto.getServiceId(),
                                objDto.getOrgId() });
            }
        } catch (Exception e) {
            throw new FrameworkException(
                    "Exception in Objection for finding reference Number  :" + objDto.getObjectionReferenceNumber(), e);
        }
        return result;
    }

    /*
     * @Transactional public List<ObjectionDetailsDto> searchObjectionDetails(long orgId, Long objectionDeptId, Long serviceId) {
     * List<ObjectionDetailsDto> objDetailList = new ArrayList<>(); List<TbObjectionEntity> objectionEntity =
     * iObjectionServiceDAO.getObjectionDetails(orgId, objectionDeptId, serviceId); if (objectionEntity != null &&
     * !objectionEntity.isEmpty()) { objectionEntity.forEach(objDetail -> { ObjectionDetailsDto objDet = new
     * ObjectionDetailsDto(); BeanUtils.copyProperties(objDetail, objDet); objDet.setObjectionDate(objDetail.getObjectionDate());
     * objDetailList.add(objDet); }); } return objDetailList; }
     */

    @Override
    @WebMethod(exclude = true)
    public CommonChallanDTO getCharges(ObjectionDetailsDto objDto) {
        CommonChallanDTO result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;
        try {
            deptCode = departmentService.getDeptCode(objDto.getObjectionDeptId());
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage("objection.lbl") + deptCode, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName,
                        ApplicationContextProvider.getApplicationContext()
                                .getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider
                        .getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 4, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        "getCharges", new Class[] { Long.class, Long.class, String.class, ObjectionDetailsDto.class });
                result = (CommonChallanDTO) ReflectionUtils.invokeMethod(method,
                        dynamicServiceInstance, new Object[] { objDto.getServiceId(),
                                objDto.getOrgId(), objDto.getBillNo(), objDto });
            }
        } catch (Exception e) {
            throw new FrameworkException(
                    "Exception in Objection for fetching charges for 50% bill amount :" + objDto.getObjectionReferenceNumber(), e);
        }
        return result;
    }

    @Override
    @WebMethod(exclude = true)
    @Transactional(readOnly = true)
    public List<ObjectionDetailsDto> getAllInactiveObjectionList() {
        List<ObjectionDetailsDto> objDetailList = new ArrayList<>();
        List<TbObjectionEntity> objectionEntity = objectionMastRepository.getAllInactiveObjectionList();

        if (objectionEntity != null && !objectionEntity.isEmpty()) {
            objectionEntity.forEach(objDetail -> {
                ObjectionDetailsDto objDet = new ObjectionDetailsDto();
                BeanUtils.copyProperties(objDetail, objDet);
                objDet.setObjectionDate(objDetail.getObjectionDate());
                objDetailList.add(objDet);
            });

        }
        return objDetailList;
    }

    /**
     * @param objectionDetailsDto generating a supplementary bill for deposit amount against bill
     */
    @SuppressWarnings("unchecked")
    private void saveReceivableDemandEntry(ObjectionDetailsDto objectionDetailsDto, Organisation org) {
        Long empId = objectionDetailsDto.getUserId();
        Long orgId = objectionDetailsDto.getOrgId();
        Date date = new Date();
        try {
            ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
            receivableDemandEntryDto.setOrgid(orgId);
            receivableDemandEntryDto.setDeptId(objectionDetailsDto.getObjectionDeptId());
            receivableDemandEntryDto.setServiceId(objectionDetailsDto.getServiceId());
            receivableDemandEntryDto.setCreatedBy(empId);
            receivableDemandEntryDto.setCreatedDate(date);
            receivableDemandEntryDto.setLgIpMac(objectionDetailsDto.getIpAddress());
            receivableDemandEntryDto.setBilligDate(date);
            receivableDemandEntryDto.setNewCust(false);
            receivableDemandEntryDto.setDeptId(objectionDetailsDto.getObjectionDeptId());
            receivableDemandEntryDto.setBilligDate(date);
            receivableDemandEntryDto.setRefNumber(objectionDetailsDto.getCsId().toString());
            receivableDemandEntryDto.setBillDate(date);
            receivableDemandEntryDto.setBillDispId(objectionDetailsDto.getObjectionId());
            receivableDemandEntryDto.setBillPostingDate(date);
            receivableDemandEntryDto.setPaidBillAmount(new BigDecimal(0));
            List<ReceivableDemandEntryDetailsDTO> demandEntryDTOs = new ArrayList<>();
            demandEntryDTOs.add(new ReceivableDemandEntryDetailsDTO());
            receivableDemandEntryDto.setRcvblDemandList(demandEntryDTOs);
            receivableDemandEntryDto.getRcvblDemandList().forEach(tr -> {
                Long applicableAtId = CommonMasterUtility
                        .getValueFromPrefixLookUp(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
                                PrefixConstants.LookUp.CHARGE_MASTER_CAA, org)
                        .getLookUpId();
                Long taxCat1 = CommonMasterUtility
                        .getHieLookupByLookupCode(MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, "TAC", 1, orgId)
                        .getLookUpId();
                /*Long taxCat2 = CommonMasterUtility
                        .getHieLookupByLookupCode(MainetConstants.Water.DISPUTE_50_PERCENT_DEPOSIT, "TAC", 2, orgId)
                        .getLookUpId();*/
                Long taxCat2 = CommonMasterUtility
                        .getHieLookupByLookupCode("DSPBL", "TAC", 2, orgId)
                        .getLookUpId();

                Long taxId = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxId(
                        applicableAtId, orgId,
                        receivableDemandEntryDto.getDeptId(), taxCat1, taxCat2);

                tr.setTaxId(taxId);
                tr.setPaidBillDetAmount(new BigDecimal("0"));
                tr.setOrgid(orgId);
                tr.setCreatedBy(empId);
                tr.setCreatedDate(date);
                tr.setIsDeleted(MainetConstants.FlagN);
                objectionDetailsDto.setTaxId(taxId);
                objectionDetailsDto.setTaxCat1(taxCat1);
                objectionDetailsDto.setTaxCat2(taxCat2);
                getCharges(objectionDetailsDto);
                String billAmt = getCharges(objectionDetailsDto).getAmountToPay();// get 50% of bill amount
                if (billAmt != null) {
                    BigDecimal billAmount = new BigDecimal(billAmt);
                    receivableDemandEntryDto.setBillAmount(billAmount);
                    
                    Double billAmount1=new Double(billAmt);
                    objectionDetailsDto.setBillAmount(billAmount1);
                    
                    // receivableDemandEntryDto.setBillDispId(objectionDetailsDto.getBillIdNo());
                    tr.setBillDetailsAmount(billAmount);
                } else {
                    throw new FrameworkException("Exception while calling 50% charges.billAmount is null");
                }
            });

            final ResponseEntity<?> responseValidate = RestClient.callRestTemplateClient(receivableDemandEntryDto,
                    ServiceEndpoints.AQUA_GENERATE_SUPPLIMENTARY_BILL);
            if ((responseValidate != null) && (responseValidate.getStatusCode() == HttpStatus.OK)) {
                LOGGER.info("Receivable saved successfully");
                LinkedHashMap<String, String> data = (LinkedHashMap<String, String>) responseValidate.getBody();
                objectionDetailsDto.setBillDisputeFlag(MainetConstants.R);
                objectionDetailsDto.setSupplymentryBillNo(data.get("billNo"));
                updateBillDisputeFlag(objectionDetailsDto);
            } else {
                LOGGER.error("Receivable save Failed due to :"
                        + (responseValidate != null ? responseValidate.getBody() : MainetConstants.BLANK));
                throw new FrameworkException("Exception occured while Saving Supplimentry Bill for Objection:");

            }
        } catch (Exception e) {
            LOGGER.error("Exception occured while Saving Supplimentry Bill :", e);
            throw new FrameworkException("Exception occured while Saving Supplimentry Bill for Objection:" + e);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public TbBillMas fetchBillByBillNo(ObjectionDetailsDto objectionDetailsDto) {
        final ApplicationSession appSession = ApplicationSession.getInstance();
        BillGenerationService dynamicServiceInstance = null;
        String serviceClassName = null;
        serviceClassName = messageSource.getMessage(
                appSession.getMessage("bill.lbl.Bills") + objectionDetailsDto.getDeptCode(), new Object[] {},
                StringUtils.EMPTY, Locale.ENGLISH);
        dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                BillGenerationService.class);
        TbBillMas bill = dynamicServiceInstance.getBillByBillNo(objectionDetailsDto.getBillNo());// handle if bill is not found
        if (bill != null && objectionDetailsDto.getCsId().equals(bill.getCsIdn())) {
        String frequency = challanService.getCpdDesc(bill.getCsIdn());
        List<TbBillMas> billList=null;
        
        if(frequency.equals("M")) {
         billList = dynamicServiceInstance.getLatest12BillByBillNo(objectionDetailsDto.getBillNo());
        }else {
        	billList = dynamicServiceInstance.getLatest4BillByBillNo(objectionDetailsDto.getBillNo());
        } 
        
        if (bill != null) {
        	Double billAmount=0d;
        	for( TbBillMas tbBillMas:billList) {
        		billAmount += tbBillMas.getBmTotalAmount();
        	}
         
            //objectionDetailsDto.setBillAmount(bill.getBmTotalAmount() + bill.getArrearInterest());
        	objectionDetailsDto.setBillAmount(billAmount);
        	objectionDetailsDto.setBillCount(Long.valueOf(billList.size()).longValue());
            objectionDetailsDto.setCsId(bill.getCsIdn());
            objectionDetailsDto.setBillIdNo(bill.getBmIdno());
        }
        }
        return bill;

    }

    /**
     * @param objectionDetailsDto updating bill dispute flag R(Dispute Raised) / Y(Bill dispute deposite Paid) in against bill
     */
    private void updateBillDisputeFlag(ObjectionDetailsDto objectionDetailsDto) {
        final ApplicationSession appSession = ApplicationSession.getInstance();
        BillGenerationService dynamicServiceInstance = null;
        String serviceClassName = null;
        serviceClassName = messageSource.getMessage(
                appSession.getMessage("bill.lbl.Bills") + objectionDetailsDto.getDeptCode(), new Object[] {},
                StringUtils.EMPTY, Locale.ENGLISH);
        dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                BillGenerationService.class);
        dynamicServiceInstance.updateBillDisputeFlag(objectionDetailsDto);
    }

    @Override
    public boolean getBillPaymentStatus(String billNo, String deptCode) {
        final ApplicationSession appSession = ApplicationSession.getInstance();
        BillGenerationService dynamicServiceInstance = null;
        String serviceClassName = null;
        serviceClassName = messageSource.getMessage(
                appSession.getMessage("bill.lbl.Bills") + deptCode, new Object[] {},
                StringUtils.EMPTY, Locale.ENGLISH);
        dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                BillGenerationService.class);
        return dynamicServiceInstance.getDepositBillPaymentStatus(billNo);
    }
    
    @SuppressWarnings("unchecked")
    @Override
    @WebMethod(exclude = true)
    public ObjectionDetailsDto fetchConsumerDetailsByConnNo(Long orgId,String CcnNo) {
    	ObjectionDetailsDto result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;
        try {
            //deptCode = departmentService.getDeptCode(objDto.getObjectionDeptId());
            serviceClassName = "com.abm.mainet.water.service.HelpDeskServiceImpl";
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName,
                        ApplicationContextProvider.getApplicationContext()
                                .getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider
                        .getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 2, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        "fetchConsumerDetailsByConnNoForObjectionEntry", new Class[] {  Long.class,String.class });
                result = (ObjectionDetailsDto) ReflectionUtils.invokeMethod(method,
                        dynamicServiceInstance, new Object[] { orgId, CcnNo });
                /*final Method method = ReflectionUtils.findMethod(clazz,
                        "fetchCsmrInfoByConnNoForObjectionEntry", new Class[] {  Long.class,String.class,Long.class });
                result = (ObjectionDetailsDto) ReflectionUtils.invokeMethod(method,
                        dynamicServiceInstance, new Object[] { orgId, CcnNo ,locId });*/
            }
        } catch (Exception e) {
            throw new FrameworkException(
                    "Exception in Objection for finding reference Number  :" + result.getObjectionReferenceNumber(), e);
        }
        return result;
    }
    
    @SuppressWarnings("unchecked")
    @Override
    @WebMethod(exclude = true)
    public ObjectionDetailsDto getccnDataFromCsmrInfoBNyCcn(Long orgid ,String csCcn,Long locId) {
    	ObjectionDetailsDto result = null;
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;
        try {
            serviceClassName = "com.abm.mainet.water.service.HelpDeskServiceImpl";
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName,
                        ApplicationContextProvider.getApplicationContext()
                                .getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider
                        .getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 2, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        "fetchCsmrInfoByConnNoForObjectionEntry", new Class[] { Long.class, String.class,Long.class });
                result = (ObjectionDetailsDto) ReflectionUtils.invokeMethod(method,
                        dynamicServiceInstance, new Object[] { orgid,csCcn, locId });
            }
        } catch (Exception e) {
            throw new FrameworkException(
                    "Exception in Objection for finding reference Number  :" + result.getObjectionReferenceNumber(), e);
        }
        return result;
    }

}
