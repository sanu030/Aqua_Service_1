package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.service.AbstractService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.MblMtrReadingRepository;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.MblMtrReadingEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MblMtrReadingDto;
import com.fasterxml.jackson.core.JsonProcessingException;

import io.swagger.annotations.Api;

@Service
@Repository
@WebService(endpointInterface = "com.abm.mainet.water.service.MblWtMtrReadingService")
@Api(value = "/mobileMeterReadingService")
@Path("/mobileMeterReadingService")
public class MblMtrReadingServiceImpl extends AbstractService implements MblMtrReadingService {

    private static final Logger LOGGER = Logger.getLogger(MblMtrReadingServiceImpl.class);

    @Autowired
    private IEmployeeService iEmployeeService;

    @Autowired
    private MblMtrReadingRepository mblMtrReadingRepository;

    @Autowired
    private IFinancialYearService financialYearService;

    @Autowired
    private IFileUploadService fileUploadService;

    @Resource
    private MessageSource messageSource;

    @Autowired
    private HelpDeskRepository helpDeskRepository;

    @Override
    @Transactional
    @POST
    @Path(value = "/authenticateMobileEmp/orgId/{orgId}/empId/{empId}/empPassword/{empPassword}/isFinalAttempt/{isFinalAttempt}")
    public Map<String, String> authenticateMobileEmp(@PathParam("orgId") final Long orgId,
            @PathParam("empId") final String empId, @PathParam("empPassword") String empPassword,
            @PathParam("isFinalAttempt") final String isFinalAttempt) {

        Employee validateEmployee = new Employee();
        Map<String, String> result = new HashMap<String, String>();
        empPassword = new String(Base64.getDecoder().decode(empPassword));
        empPassword = Utility.encryptPassword(empId, empPassword);

        Organisation org = new Organisation();
        org.setOrgid(orgId);
        final List<Employee> employeeIdList = iEmployeeService.getEmployeeListByLoginName(empId, org,
                MainetConstants.IsDeleted.ZERO);

        if (employeeIdList != null && employeeIdList.size() == 1) {
            validateEmployee = employeeIdList.get(0);
        } else {
            for (final Employee employee : employeeIdList) {
                if (employee.getEmplType() == null) {
                    validateEmployee = employee;
                }
            }
        }

        if (validateEmployee != null && validateEmployee.getEmpId() != null) {
            if (!isFinalAttempt.isEmpty() && isFinalAttempt.equals("Y")) {
                // Lock account if max attempted reached.
                validateEmployee.setLockUnlock("L");
                validateEmployee.setLockDate(new Date());
                // Update Employee attempt count and lock unlock status
                iEmployeeService.updateEmpDetails(validateEmployee);
                result.put("Status", "false");
                result.put("Message", "This account has been locked due maximum attempt reached during login.");
                return result;
            }
            final Long emplType = validateEmployee.getEmplType();
            final String empLoginName = validateEmployee.getEmploginname();

            if (validateEmployee.getLockUnlock() != null && validateEmployee.getLockUnlock().equals("L")) {
                result.put("Status", "false");
                result.put("Message", "This account is locked. Please contact with MCGM Team.");
                return result;
            }

            if (validateEmployee.getUserActive() != null && validateEmployee.getUserActive().equals("I")) {
                result.put("Status", "false");
                result.put("Message", "This account is inactive. Please contact with MCGM Team.");
                return result;
            }
            if ("Y".equals(validateEmployee.getAutMob())) {
                if (empLoginName != null) {
                    // Query to get user details
                    validateEmployee = iEmployeeService.getAdminEncryptAuthenticatedEmployee(empLoginName, null,
                            emplType, validateEmployee.getEmpId(), org, MainetConstants.IsDeleted.ZERO);
                    // if user password got matches with entered encrypted password
                    if (validateEmployee.getEmppassword().equals(empPassword)) {
                        result.put("Status", "true");
                        result.put("Message", "User has been successfully verified.");
                        result.put("empDesignation", validateEmployee.getDesignation().getDsgid().toString()); // Added as part of
                                                                                                               // Multiple Login
                        result.put("empId", validateEmployee.getEmpId().toString());
                        return result;
                    } else {
                        result.put("Status", "false");
                        result.put("Message", "Please provide correct Password.");
                        return result;
                    }
                }
            }
        }
        result.put("Status", "false");
        result.put("Message", "Please provide valid Employee Id. User is not allowed to login from email & mobile number.");
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    @POST
    @Path(value = "/getConnectionDetails/orgId/{orgId}/csCcn/{csCcn}/empDesignation/{empDesignation}")
    public MblMtrReadingDto getConnectionDetails(@PathParam("orgId") final Long orgId, @PathParam("csCcn") String csCcn,
            @PathParam("empDesignation") String empDesignation) throws JsonProcessingException {

        Organisation org = new Organisation();
        org.setOrgid(orgId);

        Date currentDate = new Date();
        LocalDate today = LocalDate.now();
        int currentMonth = today.getMonthValue();
        String monthString = today.getMonth().toString().substring(0, 3);
        int dayOfMonth = today.getDayOfMonth();

        List<CycleMasterEntity> cycleMasterList = new ArrayList<>();

        MblMtrReadingDto mblMtrReading = new MblMtrReadingDto();
        MblMtrReadingDto valCheck = new MblMtrReadingDto();
        MblMtrReadingEntity mobileEntity = new MblMtrReadingEntity();
        TbWtCsmrInfoEntity csmrInfo = mblMtrReadingRepository.getCsmrInfoByCcnId(csCcn, orgId);

        mblMtrReading.setOrgId(orgId);

        if (csmrInfo == null)
            mblMtrReading.setMessage("Please provide valid Connection Number");

        if (dayOfMonth == 15) {
            valCheck.setMessage("User cannot take Meter Reading on " + today);
            return valCheck;
        }
        if (csmrInfo != null) {

            if (csmrInfo.getCsIdn() != null && !csmrInfo.getCsIdn().toString().isEmpty())
                mblMtrReading.setCsId(csmrInfo.getCsIdn());

            if (csmrInfo.getCsCcn() != null && !csmrInfo.getCsCcn().isEmpty())
                mblMtrReading.setConnectionNumber(csmrInfo.getCsCcn());

            if (csmrInfo.getCsMeterId() != null)
                mblMtrReading.setCmrMeterId(csmrInfo.getCsMeterId());

            if (csmrInfo.getCsName() != null)
                mblMtrReading.setConnectionName(csmrInfo.getCsName());

            if (csmrInfo.getCsCodDwzId1() != null && !csmrInfo.getCsCodDwzId1().isEmpty())
                mblMtrReading.setWaterSupplyZone(csmrInfo.getCsCodDwzId1());

            if (csmrInfo.getCsCodDwzId2() != null)
                mblMtrReading.setBinderNumber(csmrInfo.getCsCodDwzId2());

            if (csmrInfo.getCsCodDwzId3() != null)
                mblMtrReading.setFolioNumber(csmrInfo.getCsCodDwzId3());

            if (csmrInfo.getCsCcnSize() != null) {
                String connectionSize = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsCcnSize(), org)
                        .getLookUpCode();
                mblMtrReading.setConnectionSize(connectionSize);
            }
            if (csmrInfo.getCsMeterSize() != null) {
                String actualMeterSize = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsMeterSize(), org)
                        .getLookUpCode();
                if (actualMeterSize != null && !actualMeterSize.isEmpty())
                    mblMtrReading.setMeterSize(actualMeterSize);
            }
            if (csmrInfo.getCsTrmGroup1() != null)
                mblMtrReading.setConnectionCategory(
                        CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsTrmGroup1(), org).getDescLangFirst());

            if (csmrInfo.getCsBillScheduleId() != null) {
                String frequency = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsBillScheduleId(), org)
                        .getLookUpCode();
                mblMtrReading.setFrequencyId(csmrInfo.getCsBillScheduleId());
                mblMtrReading.setFrequency(frequency);

                cycleMasterList = mblMtrReadingRepository.getMasCycleId(csmrInfo.getCsBillScheduleId());
                if (!cycleMasterList.isEmpty()) {

                    for (CycleMasterEntity cme : cycleMasterList) {
                        if (frequency.equals(PrefixConstants.FREQUENCY.MONTHLY)) {
                            if (cme.getCycleMonStart() != null && currentMonth == cme.getCycleMonStart() && dayOfMonth >= 16) {
                                mblMtrReading.setCmrCycleId(cme.getCycleId());
                                mblMtrReading.setCycle(cme.getCycleDisplays());
                            }
                            if (cme.getCcleMonEnd() != null && currentMonth == cme.getCcleMonEnd() && dayOfMonth <= 14) {
                                mblMtrReading.setCmrCycleId(cme.getCycleId());
                                mblMtrReading.setCycle(cme.getCycleDisplays());
                            }
                        }
                        if (frequency.equals(PrefixConstants.FREQUENCY.QUERTLY_A)
                                || frequency.equals(PrefixConstants.FREQUENCY.QUERTLY_B)
                                || frequency.equals(PrefixConstants.FREQUENCY.QUERTLY_C)) {

                            long quatermonth1 = cme.getCycleMonStart();
                            long quatermonth2 = cme.getCcleMonEnd();
                            long quatermonth3 = cme.getCcleMonEnd() + 1;

                            if (quatermonth3 > 12)
                                quatermonth3 = 12 - quatermonth1;

                            if (currentMonth == quatermonth1 || currentMonth == quatermonth2 || currentMonth == quatermonth3) {
                                mblMtrReading.setCmrCycleId(cme.getCycleId());
                                mblMtrReading.setCycle(cme.getCycleDisplays());
                            }
                        }
                    }
                }
            }

            Long financeYearId = financialYearService.getFinanceYearId(currentDate);
            if (financeYearId != null) {
                mblMtrReading.setFinancialYearId(financeYearId);
            }
            FinancialYear financialYearDto = financialYearService.getFinincialYearsById(financeYearId, orgId);
            if (financialYearDto.getFaFromDate() != null && financialYearDto.getFaToDate() != null) {

                Integer fromYear = Utility.getYearByDate(financialYearDto.getFaFromDate());
                Integer toYear = Utility.getYearByDate(financialYearDto.getFaToDate());
                StringBuilder financialYear = new StringBuilder();
                financialYear.append(fromYear);
                financialYear.append("-");
                financialYear.append(toYear);
                mblMtrReading.setFinancialYear(financialYear.toString());
            }

            final Object[] previousReadingEntity = mblMtrReadingRepository
                    .fetchMeterReadingDetailsByCsIdn(mblMtrReading.getCsId(), mblMtrReading.getOrgId());
            if (previousReadingEntity != null) {
                if (previousReadingEntity[0] != null)
                    mblMtrReading.setPreviousReading(Long.valueOf(previousReadingEntity[0].toString()));

                if (previousReadingEntity[1] != null)
                    mblMtrReading.setPreviousReadingDate(previousReadingEntity[1].toString());

                if (previousReadingEntity[2] != null) {
                    Long meterStatusId = Long.valueOf(previousReadingEntity[2].toString());
                    String meterStatus = CommonMasterUtility.getNonHierarchicalLookUpObject(meterStatusId, org).getLookUpCode();
                    mblMtrReading.setPreviousMeterStatus(meterStatus);
                }
                if (previousReadingEntity[3] != null)
                    mblMtrReading.setPreviousGapCode(previousReadingEntity[3].toString());
            }

            TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfo.getCsMeterId(), orgId);
            if (mtrDetails != null) {
                if (mtrDetails.getMmMtrno() != null)
                    mblMtrReading.setMeterNumber(mtrDetails.getMmMtrno());

                if (mtrDetails.getMmMtrmake() != null && !mtrDetails.getMmMtrmake().isEmpty())
                    mblMtrReading.setMeterMake(CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(mtrDetails.getMmMtrmake()), org).getLookUpCode());

                if (mtrDetails.getMmMeterSizeId() != null) {
                    String actualMeterSize = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(mtrDetails.getMmMeterSizeId(), org).getLookUpCode();
                    if (actualMeterSize != null && !actualMeterSize.isEmpty())
                        mblMtrReading.setMeterSize(actualMeterSize);
                }
            }

            mobileEntity = mblMtrReadingRepository.fetchMobileMeterReadingDtls(mblMtrReading.getConnectionNumber(),
                    mblMtrReading.getCmrCycleId(), mblMtrReading.getFinancialYearId(), orgId);

            // Mobile Meter Reading Field Operator
            if (mobileEntity != null && !empDesignation.equals("266")) {
                valCheck.setMessage("Meter Reading is already completed for this cycle.");
                return valCheck;
            }

            // Meter Field Inspection Check for Id 266
            if (mobileEntity == null && empDesignation.equals("266")) {
                valCheck.setMessage("Meter Reading is not taken for this cycle. Therefore, Meter Inspection Edit Not Allowed.");
                return valCheck;
            }

            // Meter Field Inspection Check for Id 266
            if (mobileEntity != null && empDesignation.equals("266")) {
                mblMtrReading.setMeterReading(mobileEntity.getCurrentMeterReading());
                String meterStatus = CommonMasterUtility.getNonHierarchicalLookUpObject(mobileEntity.getCurrentMeterStatus(), org)
                        .getLookUpCode();
                mblMtrReading.setMeterStatus(meterStatus);
                mblMtrReading.setMobileReadingDate(mobileEntity.getCurrentReadingDate());
                mblMtrReading.setRemarks(mobileEntity.getRemarks());
                mblMtrReading.setEmpDesignation(empDesignation);
                mblMtrReading.setMobileId(mobileEntity.getCmrMobileId());
            }

            if (!empDesignation.equals("266")) {
                if (mblMtrReading.getFrequency().equals(PrefixConstants.FREQUENCY.QUERTLY_A)
                        || mblMtrReading.getFrequency().equals(PrefixConstants.FREQUENCY.QUERTLY_B)
                        || mblMtrReading.getFrequency().equals(PrefixConstants.FREQUENCY.QUERTLY_C)) {

                    if ((dayOfMonth >= 16 && !monthString.equals(mblMtrReading.getCycle().substring(0, 3)))
                            || (dayOfMonth <= 14 && !monthString.equals(mblMtrReading.getCycle().substring(4, 7)))) {

                        valCheck.setMessage("Meter Reading does not allow for the Quarterly Cycle. Next Quarter Cycle is "
                                + mblMtrReading.getCycle());
                        return valCheck;
                    }
                }
            }
        }
        return mblMtrReading;
    }

    @Override
    @Transactional(readOnly = true)
    @POST
    @Path(value = "/getMeterStatusList/orgId/{orgId}")
    public List<String> getMeterStatusList(@PathParam("orgId") final Long orgId) {

        final Organisation organisation = new Organisation();
        if (orgId != null)
            organisation.setOrgid(orgId);

        final List<LookUp> mtrStatus = CommonMasterUtility.getListLookup(PrefixConstants.NewWaterServiceConstants.METER_STATUS,
                organisation);
        List<String> meterStatusList = mtrStatus.stream().map(c -> c.getLookUpCode()).collect(Collectors.toList());

        return meterStatusList;
    }

    @Override
    @Transactional(readOnly = true)
    @POST
    @Path(value = "/getMobMeterReadingDtls/csId/{csId}/cycleId/{cycleId}/finYearId/{finYearId}/")
    public MblMtrReadingEntity getMobMeterReadingDtls(@PathParam("csId") final Long csId,
            @PathParam("cycleId") final Long cycleId, @PathParam("finYearId") final Long finYearId) {

        MblMtrReadingEntity mobileEntity = new MblMtrReadingEntity();
        mobileEntity = mblMtrReadingRepository.fetchMobileMeterReadingDtls(csId, cycleId, finYearId);

        return mobileEntity;// return MeterReading, MeterStatus, latitude, longitude, ImagePath, remarks, MeterReadingDate
    }

    @Override
    @WebMethod(exclude = true)
    @Transactional
    public boolean saveMeterReadingDetail(MblMtrReadingDto mblMtrReadingDto) {

        MblMtrReadingEntity mblMtrReadingEntity = new MblMtrReadingEntity();
        final Organisation organisation = new Organisation();
        final StringBuilder builder = new StringBuilder();
        ModelMapper mapper = new ModelMapper();

        if (mblMtrReadingDto == null) {
            LOGGER.error("saveMeterReadingDetail DTO cannot be Null");
            return false;
        }

        // Meter Field Inspection Check for Id 266
        if (mblMtrReadingDto.getEmpDesignation() != null && mblMtrReadingDto.getEmpDesignation().equals("266")) {
            mblMtrReadingEntity = mblMtrReadingRepository.findMobileMeterReadingById(mblMtrReadingDto.getMobileId());
            mblMtrReadingEntity.setIsDeleted(MainetConstants.IsDeleted.DELETE);
            mblMtrReadingEntity.setUpdatedBy(Long.valueOf(mblMtrReadingDto.getEmpId().toString()));
            mblMtrReadingEntity.setUpdatedDate(new Date());
            mblMtrReadingRepository.saveMobileMeterReadingDtls(mblMtrReadingEntity);
            mblMtrReadingEntity = new MblMtrReadingEntity(); // To clean the Entity Post Update Flag
        }
        // Method to Map Dto with Entity
        mapper.map(mblMtrReadingDto, mblMtrReadingEntity);

        // Adding Distinct Mapping Manually
        mblMtrReadingEntity.setCsCcn(mblMtrReadingDto.getConnectionNumber());
        mblMtrReadingEntity.setCurrentMeterReading(mblMtrReadingDto.getMeterReading());
        mblMtrReadingEntity.setCurrentReadingDate(mblMtrReadingDto.getMobileReadingDate());

        mblMtrReadingEntity.setCreatedDate(new Date());
        mblMtrReadingEntity.setCreatedBy(Long.valueOf(mblMtrReadingDto.getEmpId()));
        mblMtrReadingEntity.setIsDeleted(MainetConstants.FlagN);

        if (mblMtrReadingEntity.getOrgId() != null)
            organisation.setOrgid(mblMtrReadingEntity.getOrgId());

        if (mblMtrReadingEntity.getCurrentMeterReading() == null) {
            LOGGER.error("Meter Reading value should not be Null");
            return false;
        }
        if (mblMtrReadingEntity.getMobileNumber() == null) {
            LOGGER.error("Mobile Number should not be Null");
            return false;
        }
        if (mblMtrReadingEntity.getCurrentReadingDate() == null || mblMtrReadingEntity.getCurrentReadingDate().equals("")) {
            LOGGER.error("Meter Reading Date should not be Null");
            return false;
        }
        if (mblMtrReadingDto.getMeterStatus() == null) {
            LOGGER.error("Meter Reading Status should not be Null");
            return false;
        } else {

            final long mtrStatus = CommonMasterUtility.getValueFromPrefixLookUp(mblMtrReadingDto.getMeterStatus(),
                    PrefixConstants.NewWaterServiceConstants.METER_STATUS, organisation).getLookUpId();
            mblMtrReadingEntity.setCurrentMeterStatus(mtrStatus);
        }
        builder.append(mblMtrReadingEntity.getOrgId()).append(MainetConstants.FILE_PATH_SEPARATOR)
                .append("Mobile_Meter_Photo").append(MainetConstants.FILE_PATH_SEPARATOR).append(Utility.getTimestamp());
        final String dirPath = builder.toString();
        mblMtrReadingEntity
                .setFileUploadPath(dirPath + MainetConstants.FILE_PATH_SEPARATOR + mblMtrReadingDto.getMeterImageName());
        final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
        documentDetailsVO.setDocumentByteCode(mblMtrReadingDto.getImageByteCode());
        final String fileNetPath = messageSource.getMessage("upload.physicalPath", new Object[] {}, StringUtils.EMPTY,
                Locale.ENGLISH);
        fileUploadService.convertAndSaveFile(documentDetailsVO, fileNetPath, dirPath, mblMtrReadingDto.getMeterImageName());
        mblMtrReadingRepository.saveMobileMeterReadingDtls(mblMtrReadingEntity);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public String getQrCodeForCcn(Date fromDate, Date toDate, Long locId) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Map oParms = new HashMap();

        String fileName = MainetConstants.MeterConnectionQrCodeJasperFiles.CCN_QRCODE_REPORT.getColDescription();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                + MainetConstants.FILE_PATH_SEPARATOR;
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String fromDate1 = formatter.format(fromDate);
        String toDate1 = formatter.format(toDate);
        oParms.put("fromDate", fromDate1);
        oParms.put("toDate", toDate1);
        oParms.put("locId", locId.toString());
        return generateJasperReportPDF(outputStream, oParms, fileName);
    }

    @Override
    @Transactional
    public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms,
            String fileName) {
        String filePath = "";
        String fileNames = "";
        File someFile = null;
        String pdfNameGenarated = null;

        byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);

        if (bytes.length > 1) {
            String genFilName = fileName.substring(0, fileName.length() - 6);
            fileNames = genFilName + "_" + Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;
            filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR + fileNames;
            pdfNameGenarated = Filepaths.getfilepath() + filePath;
            someFile = new File(pdfNameGenarated);
            try (FileOutputStream fos = new FileOutputStream(someFile)) {
                fos.write(bytes);
                fos.flush();
            } catch (Exception e) {
                LOGGER.error("Problem For Generating Jasper File" + e);
                throw new FrameworkException("Exception In Generating Jasper File", e);
            } finally {
                System.out.println("inside finally block");
            }
        }
        filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
        return filePath;
    }

    @Override
    public MblMtrReadingDto getConnectionDetails(Long orgId, String csCcn) {

        Organisation org = new Organisation();
        org.setOrgid(orgId);

        Date currentDate = new Date();
        LocalDate today = LocalDate.now();
        int currentMonth = today.getMonthValue();
        int dayOfMonth = today.getDayOfMonth();

        List<CycleMasterEntity> cycleMasterList = new ArrayList<>();
        MblMtrReadingDto mblMtrReading = new MblMtrReadingDto();
        TbWtCsmrInfoEntity csmrInfo = mblMtrReadingRepository.getCsmrInfoByCcnId(csCcn, orgId);

        mblMtrReading.setOrgId(orgId);

        if (csmrInfo != null) {

            if (csmrInfo.getCsIdn() != null && !csmrInfo.getCsIdn().toString().isEmpty())
                mblMtrReading.setCsId(csmrInfo.getCsIdn());

            if (csmrInfo.getCsCcn() != null && !csmrInfo.getCsCcn().isEmpty())
                mblMtrReading.setConnectionNumber(csmrInfo.getCsCcn());

            if (csmrInfo.getCsMeterId() != null)
                mblMtrReading.setCmrMeterId(csmrInfo.getCsMeterId());

            if (csmrInfo.getCsName() != null)
                mblMtrReading.setConnectionName(csmrInfo.getCsName());

            if (csmrInfo.getCsCodDwzId1() != null && !csmrInfo.getCsCodDwzId1().isEmpty())
                mblMtrReading.setWaterSupplyZone(csmrInfo.getCsCodDwzId1());

            if (csmrInfo.getCsCodDwzId2() != null)
                mblMtrReading.setBinderNumber(csmrInfo.getCsCodDwzId2());

            if (csmrInfo.getCsCodDwzId3() != null)
                mblMtrReading.setFolioNumber(csmrInfo.getCsCodDwzId3());

            if (csmrInfo.getCsCcnSize() != null) {
                String connectionSize = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsCcnSize(), org)
                        .getLookUpCode();
                mblMtrReading.setConnectionSize(connectionSize);
            }
            if (csmrInfo.getCsMeterSize() != null) {
                String actualMeterSize = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsMeterSize(), org)
                        .getLookUpCode();
                if (actualMeterSize != null && !actualMeterSize.isEmpty())
                    mblMtrReading.setMeterSize(actualMeterSize);
            }
            if (csmrInfo.getCsTrmGroup1() != null)
                mblMtrReading.setConnectionCategory(
                        CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsTrmGroup1(), org).getDescLangFirst());

            if (csmrInfo.getCsBillScheduleId() != null) {
                String frequency = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsBillScheduleId(), org)
                        .getLookUpCode();
                mblMtrReading.setFrequencyId(csmrInfo.getCsBillScheduleId());
                mblMtrReading.setFrequency(frequency);

                cycleMasterList = mblMtrReadingRepository.getMasCycleId(csmrInfo.getCsBillScheduleId());
                if (!cycleMasterList.isEmpty()) {

                    for (CycleMasterEntity cme : cycleMasterList) {
                        if (frequency.equals(PrefixConstants.FREQUENCY.MONTHLY)) {
                            if (cme.getCycleMonStart() != null && currentMonth == cme.getCycleMonStart() && dayOfMonth >= 16) {
                                mblMtrReading.setCmrCycleId(cme.getCycleId());
                                mblMtrReading.setCycle(cme.getCycleDisplays());
                            }
                            if (cme.getCcleMonEnd() != null && currentMonth == cme.getCcleMonEnd() && dayOfMonth <= 14) {
                                mblMtrReading.setCmrCycleId(cme.getCycleId());
                                mblMtrReading.setCycle(cme.getCycleDisplays());
                            }
                        }
                        if (frequency.equals(PrefixConstants.FREQUENCY.QUERTLY_A)
                                || frequency.equals(PrefixConstants.FREQUENCY.QUERTLY_B)
                                || frequency.equals(PrefixConstants.FREQUENCY.QUERTLY_C)) {

                            long quatermonth1 = cme.getCycleMonStart();
                            long quatermonth2 = cme.getCcleMonEnd();
                            long quatermonth3 = cme.getCcleMonEnd() + 1;

                            if (quatermonth3 > 12)
                                quatermonth3 = 12 - quatermonth1;

                            if (currentMonth == quatermonth1 || currentMonth == quatermonth2 || currentMonth == quatermonth3) {
                                mblMtrReading.setCmrCycleId(cme.getCycleId());
                                mblMtrReading.setCycle(cme.getCycleDisplays());
                            }
                        }
                    }
                }
            }

            Long financeYearId = financialYearService.getFinanceYearId(currentDate);
            if (financeYearId != null) {
                mblMtrReading.setFinancialYearId(financeYearId);
            }
            FinancialYear financialYearDto = financialYearService.getFinincialYearsById(financeYearId, orgId);
            if (financialYearDto.getFaFromDate() != null && financialYearDto.getFaToDate() != null) {

                Integer fromYear = Utility.getYearByDate(financialYearDto.getFaFromDate());
                Integer toYear = Utility.getYearByDate(financialYearDto.getFaToDate());
                StringBuilder financialYear = new StringBuilder();
                financialYear.append(fromYear);
                financialYear.append("-");
                financialYear.append(toYear);
                mblMtrReading.setFinancialYear(financialYear.toString());
            }

            final Object[] previousReadingEntity = mblMtrReadingRepository
                    .fetchMeterReadingDetailsByCsIdn(mblMtrReading.getCsId(), mblMtrReading.getOrgId());
            if (previousReadingEntity != null) {
                if (previousReadingEntity[0] != null)
                    mblMtrReading.setPreviousReading(Long.valueOf(previousReadingEntity[0].toString()));

                if (previousReadingEntity[1] != null) {
                    SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
                    SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");
                    try {
                        Date date = inputFormat.parse(previousReadingEntity[1].toString());
                        String formattedDate = outputFormat.format(date);
                        mblMtrReading.setPreviousReadingDate(formattedDate);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (previousReadingEntity[2] != null) {
                    Long meterStatusId = Long.valueOf(previousReadingEntity[2].toString());
                    String meterStatus = CommonMasterUtility.getNonHierarchicalLookUpObject(meterStatusId, org).getLookUpCode();
                    mblMtrReading.setPreviousMeterStatus(meterStatus);
                }
                if (previousReadingEntity[3] != null)
                    mblMtrReading.setPreviousGapCode(previousReadingEntity[3].toString());
            }

            TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfo.getCsMeterId(), orgId);
            if (mtrDetails != null) {
                if (mtrDetails.getMmMtrno() != null)
                    mblMtrReading.setMeterNumber(mtrDetails.getMmMtrno());

                if (mtrDetails.getMmMtrmake() != null && !mtrDetails.getMmMtrmake().isEmpty())
                    mblMtrReading.setMeterMake(CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(mtrDetails.getMmMtrmake()), org).getLookUpCode());

                if (mtrDetails.getMmMeterSizeId() != null) {
                    String actualMeterSize = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(mtrDetails.getMmMeterSizeId(), org).getLookUpCode();
                    if (actualMeterSize != null && !actualMeterSize.isEmpty())
                        mblMtrReading.setMeterSize(actualMeterSize);
                }
            }
        }
        return mblMtrReading;

    }

    @Override
    @Transactional
    public boolean saveManualMeterReadingDetail(MblMtrReadingDto mblMtrReadingDto) {

        MblMtrReadingEntity mblMtrReadingEntity = new MblMtrReadingEntity();

        final StringBuilder builder = new StringBuilder();
        ModelMapper mapper = new ModelMapper();

        // Method to Map Dto with Entity
        mapper.map(mblMtrReadingDto, mblMtrReadingEntity);

        // Adding Distinct Mapping Manually
        mblMtrReadingEntity.setCsCcn(mblMtrReadingDto.getConnectionNumber());
        mblMtrReadingEntity.setCurrentMeterReading(mblMtrReadingDto.getMeterReading());
        mblMtrReadingEntity.setCurrentReadingDate(mblMtrReadingDto.getMobileReadingDate());
        mblMtrReadingEntity.setCurrentMeterStatus(Long.valueOf(mblMtrReadingDto.getMeterStatus()));

        mblMtrReadingEntity.setCreatedDate(new Date());
        mblMtrReadingEntity.setCreatedBy(Long.valueOf(mblMtrReadingDto.getEmpId()));
        mblMtrReadingEntity.setIsDeleted(MainetConstants.FlagN);

        if (org.apache.commons.lang3.StringUtils.isNotEmpty(mblMtrReadingDto.getImageByteCode())) {
            builder.append(mblMtrReadingEntity.getOrgId()).append(MainetConstants.FILE_PATH_SEPARATOR)
                    .append("Mobile_Meter_Photo").append(MainetConstants.FILE_PATH_SEPARATOR).append(Utility.getTimestamp());
            final String dirPath = builder.toString();
            mblMtrReadingEntity
                    .setFileUploadPath(dirPath + MainetConstants.FILE_PATH_SEPARATOR + mblMtrReadingDto.getMeterImageName());
            final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
            documentDetailsVO.setDocumentByteCode(mblMtrReadingDto.getImageByteCode());
            final String fileNetPath = messageSource.getMessage("upload.physicalPath", new Object[] {}, StringUtils.EMPTY,
                    Locale.ENGLISH);
            fileUploadService.convertAndSaveFile(documentDetailsVO, fileNetPath, dirPath, mblMtrReadingDto.getMeterImageName());
        }
        mblMtrReadingRepository.saveMobileMeterReadingDtls(mblMtrReadingEntity);
        return true;

    }

    @Override
    public boolean checkMeterReadingExist(Long csId, Long cycleId, Long finYearId) {
        MblMtrReadingEntity mobileEntity = new MblMtrReadingEntity();
        mobileEntity = mblMtrReadingRepository.fetchMobileMeterReadingDtls(csId, cycleId, finYearId);
        if(mobileEntity!=null) {
            return true;
        }
        int count = mblMtrReadingRepository.checkMeterReadingExist(csId, cycleId, finYearId);
        if(count>0) {
            return true;
        }
        return false;
    }
}