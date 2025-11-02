package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.WebServiceResponseDTO;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dao.WaterNoDuesCertificateDao;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.WaterNoDuesEntity;
import com.abm.mainet.water.dto.NoDueCerticateDTO;
import com.abm.mainet.water.dto.NoDuesCertificateReqDTO;
import com.abm.mainet.water.dto.NoDuesCertificateRespDTO;
import com.abm.mainet.water.ui.model.NoDuesCertificateModel;

@Primary @Service
public class WaterNoDuesCertificateServiceImpl implements WaterNoDuesCertificateService {

    private static final Logger LOGGER = Logger.getLogger(WaterNoDuesCertificateServiceImpl.class);

    @Resource
    private NewWaterRepository waterRepository;

    @Resource
    private WaterNoDuesCertificateDao waterDao;

    @Resource
    IFileUploadService fileUploadService;

    @Resource
    ApplicationService applicationService;

    @Resource
    IFinancialYearService financialYearService;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Autowired
    private IChallanService iChallanService;

    @Resource
    private CommonService commonService;

    @Resource
    private WaterCommonService waterCommonService;

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterNoDuesCertificateService# getApplicationData(long, long)
     */
    @Override
    @Transactional(readOnly = true)
    public NoDueCerticateDTO getNoDuesApplicationData(final long apmApplicationId, final long orgid) {

        LOGGER.info("start the  getApplicationData");
        final NoDueCerticateDTO certificateRespDTO = new NoDueCerticateDTO();
        try {
            final WaterNoDuesEntity dto = waterDao.getApplicantInformationById(apmApplicationId, orgid);
            if (dto != null) {
                final TbKCsmrInfoMH csmrInfoMH = waterCommonService.getWaterConnectionDetailsById(dto.getCsIdn(), orgid);
                final ServiceMaster serMst = serviceMasterService
                        .getServiceMasterByShortCode(MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE, orgid);
                if (serMst != null) {
                    certificateRespDTO.setServiceName(serMst.getSmServiceName());
                    certificateRespDTO.setServiceNameMar(serMst.getSmServiceNameMar());
                }

                certificateRespDTO.setNoDuesCertiDate(UtilityService.convertDateToDDMMYYYY(new Date()));
                certificateRespDTO.setApplicantDate(dto.getLmodDate());
                certificateRespDTO.setApproveDate(new Date());
                certificateRespDTO.setApplicantName(csmrInfoMH.getCsName());
                certificateRespDTO.setConnectionNo(csmrInfoMH.getCsCcn());
                certificateRespDTO.setApplicantAdd(csmrInfoMH.getCsBadd());
                certificateRespDTO.setFromDate(dto.getFromYr());
                certificateRespDTO.setToDate(dto.getToYr());
                certificateRespDTO.setApplicationId(apmApplicationId);
                certificateRespDTO.setStatus(MainetConstants.WebServiceStatus.SUCCESS);
            }
            certificateRespDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
        } catch (final Exception exception) {
            LOGGER.error("Start the getApplicationData", exception);
            certificateRespDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
        }
        return certificateRespDTO;
    }

    @Override
    public NoDuesCertificateReqDTO getConnectionDetailForNoDuesCer(final UserSession usersession, final String consumerNo,
            final NoDuesCertificateReqDTO noDuesCertificateReqDTO, final NoDuesCertificateModel noDuesCertificateModel) {

        LOGGER.info("start getConnectionDetail () in service Class");
        try {

            final NoDuesCertificateReqDTO requestDTO = new NoDuesCertificateReqDTO();
            requestDTO.setApplicantDTO(noDuesCertificateModel.getApplicantDetailDto());
            requestDTO.setConsumerNo(consumerNo);
            requestDTO.setOrgId(noDuesCertificateModel.getOrgId());
            requestDTO.setServiceId(noDuesCertificateModel.getServiceId());
            requestDTO.setUserId(usersession.getEmployee().getEmpId());
            requestDTO.setEmpId(usersession.getEmployee().getEmpId());
            final NoDuesCertificateRespDTO resDTO = populateNoDuesCertificateResp(requestDTO);
            if (resDTO != null) {
                noDuesCertificateReqDTO.setConsumerName(resDTO.getConsumerName());
                if (resDTO.getConsumerAddress() != null) {
                    noDuesCertificateReqDTO.setConsumerAddress(resDTO.getConsumerAddress());
                } else {
                    noDuesCertificateReqDTO.setConsumerAddress(resDTO.getCsAdd());
                }
                for (final Map.Entry<String, Double> map : resDTO.getDuesList().entrySet()) {
                    noDuesCertificateReqDTO.setWaterDues(map.getKey());
                    noDuesCertificateReqDTO.setDuesAmount(map.getValue());
                }
                noDuesCertificateReqDTO.setDues(resDTO.isDues());
                noDuesCertificateModel.setResponseDTO(resDTO);
                noDuesCertificateReqDTO.setApplicantDTO(noDuesCertificateModel.getApplicantDetailDto());
                noDuesCertificateReqDTO.setConsumerNo(consumerNo);
                noDuesCertificateReqDTO.setOrgId(noDuesCertificateModel.getOrgId());
                noDuesCertificateReqDTO.setServiceId(noDuesCertificateModel.getServiceId());
                noDuesCertificateReqDTO.setUserId(usersession.getEmployee().getEmpId());
                noDuesCertificateReqDTO.setEmpId(usersession.getEmployee().getEmpId());
            }

        } catch (final Exception exception) {
            LOGGER.info("Exception occur in getConnectionDetail()", exception);
            throw new FrameworkException("Exception occur in getConnectionDetail",exception);
        }
        return noDuesCertificateReqDTO;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.rest.water.service.WaterNoDuesCertificateService #getWaterConnectionDetail
     * (com.abm.mainetservice.rest.water.bean.NoDuesCertificateReqDTO)
     */

    @Override
    @Transactional(readOnly = true)
    public NoDuesCertificateRespDTO populateNoDuesCertificateResp(final NoDuesCertificateReqDTO requestDTO) {

        LOGGER.info("Start the getWaterConnectionDetail");
        NoDuesCertificateRespDTO certificateRespDTO = null;
        final Map<String, Double> map = new HashMap<>();
        try {
            final Organisation organisation = new Organisation();
            organisation.setOrgid(requestDTO.getOrgId());
            final TbKCsmrInfoMH csmrInfoMH = waterCommonService.fetchConnectionDetailsByConnNo(requestDTO.getConsumerNo(),
                    requestDTO.getOrgId());

            if (csmrInfoMH != null) {
                certificateRespDTO = new NoDuesCertificateRespDTO();
                certificateRespDTO.setConsumerNo(csmrInfoMH.getCsCcn());
                certificateRespDTO.setConsumerAddress(
                        (csmrInfoMH.getCsAdd() != null ? csmrInfoMH.getCsAdd() : MainetConstants.BLANK)
                                + MainetConstants.WHITE_SPACE +
                                (csmrInfoMH.getCsLanear() != null ? csmrInfoMH.getCsLanear() : MainetConstants.BLANK)
                                + MainetConstants.WHITE_SPACE +
                                (csmrInfoMH.getCsRdcross() != null ? csmrInfoMH.getCsRdcross() : MainetConstants.WHITE_SPACE)
                                + MainetConstants.WHITE_SPACE +
                                (csmrInfoMH.getCsBldplt() != null ? csmrInfoMH.getCsBldplt() : MainetConstants.BLANK));
                certificateRespDTO.setConsumerName(csmrInfoMH.getCsName());
                certificateRespDTO.setCsTitle(csmrInfoMH.getCsTitle());
                certificateRespDTO.setCsMname(csmrInfoMH.getCsMname());
                certificateRespDTO.setCsLname(csmrInfoMH.getCsLname());
                certificateRespDTO.setCsName(csmrInfoMH.getCsName());
                certificateRespDTO.setConnectionId(csmrInfoMH.getCsIdn());
                certificateRespDTO.setCsAdd(csmrInfoMH.getCsAdd());
                certificateRespDTO.setCsBldplt(csmrInfoMH.getCsBldplt());
                certificateRespDTO.setCsLanear(csmrInfoMH.getCsLanear());
                certificateRespDTO.setCsRdcross(csmrInfoMH.getCsRdcross());
                certificateRespDTO.setCsContactno(csmrInfoMH.getCsContactno());
                certificateRespDTO.setCsNoofusers(csmrInfoMH.getCsNoofusers());
                certificateRespDTO.setCsMeteredccn(csmrInfoMH.getCsMeteredccn());
                certificateRespDTO.setCsCcnstatus(
                        CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfoMH.getCsCcnstatus(), organisation)
                                .getDescLangFirst());
                final Organisation org = new Organisation();
                org.setOrgid(requestDTO.getOrgId());
                if (csmrInfoMH.getTrmGroup1() != null) {
                    certificateRespDTO.setUsageSubtype1(
                            CommonMasterUtility.getHierarchicalLookUp(csmrInfoMH.getTrmGroup1(), org).getDescLangFirst());
                }
                if (csmrInfoMH.getTrmGroup2() != null) {
                    certificateRespDTO.setUsageSubtype2(
                            CommonMasterUtility.getHierarchicalLookUp(csmrInfoMH.getTrmGroup2(), org).getDescLangFirst());
                }
                if (csmrInfoMH.getTrmGroup3() != null) {
                    certificateRespDTO.setUsageSubtype3(
                            CommonMasterUtility.getHierarchicalLookUp(csmrInfoMH.getTrmGroup3(), org).getDescLangFirst());
                }
                if (csmrInfoMH.getTrmGroup4() != null) {
                    certificateRespDTO.setUsageSubtype4(
                            CommonMasterUtility.getHierarchicalLookUp(csmrInfoMH.getTrmGroup4(), org).getDescLangFirst());
                }
                if (csmrInfoMH.getTrmGroup5() != null) {
                    certificateRespDTO.setUsageSubtype5(
                            CommonMasterUtility.getHierarchicalLookUp(csmrInfoMH.getTrmGroup5(), org).getDescLangFirst());
                }
                if (csmrInfoMH.getApplicantType() != null) {
                    certificateRespDTO.setApplicantType(CommonMasterUtility
                            .getNonHierarchicalLookUpObject(csmrInfoMH.getApplicantType(), org).getDescLangFirst());
                }
                final TbWtBillMasEntity billMaster = waterDao.getWaterDues(csmrInfoMH.getCsIdn(), requestDTO.getOrgId());
                if (billMaster != null) {
                    if (billMaster.getBmTotalBalAmount() > 0d) {
                        certificateRespDTO.setDues(true);

                    } else {
                        certificateRespDTO.setDues(false);
                    }
                    map.put(MainetConstants.NoDuesCertificate.WATERDUES, billMaster.getBmTotalBalAmount());
                } else {
                    map.put(MainetConstants.NoDuesCertificate.WATERDUES, 0d);
                }
                certificateRespDTO.setDuesList(map);

            }

        } catch (final Exception exception) {
            LOGGER.error("Start the getWaterConnectionDetail", exception);
        }
        return certificateRespDTO;
    }

    @Override
    @Transactional
    public WardZoneBlockDTO getWordZoneBlockByApplicationId(final Long applicationId, final Long serviceId, final Long orgId) {
        final WaterNoDuesEntity master = waterDao.getApplicantInformationById(applicationId, orgId);

        final WardZoneBlockDTO wardZoneDTO = new WardZoneBlockDTO();

        if (master != null) {

            if (master.getWtN1() != null) {
                wardZoneDTO.setAreaDivision1(master.getWtN1());
            }
            if (master.getWtN2() != null) {
                wardZoneDTO.setAreaDivision2(master.getWtN2());
            }
            if (master.getWtN3() != null) {
                wardZoneDTO.setAreaDivision3(master.getWtN3());
            }
            if (master.getWtN4() != null) {
                wardZoneDTO.setAreaDivision4(master.getWtN4());
            }
            if (master.getWtN5() != null) {
                wardZoneDTO.setAreaDivision5(master.getWtN5());
            }
        } else {
            wardZoneDTO.setAvailable(false);
        }

        return wardZoneDTO;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterNoDuesCertificateService#saveForm (com.abm.mainet.water.dto.NoDuesCertificateReqDTO)
     */
    @Override
    @Transactional
    public NoDuesCertificateRespDTO saveForm(final NoDuesCertificateReqDTO requestDTO) {
        LOGGER.info("start the  saveForm");
        NoDuesCertificateRespDTO response = null;
        try {
            WaterNoDuesEntity entity = new WaterNoDuesEntity();
            response = new NoDuesCertificateRespDTO();

            final ApplicantDetailDTO applicantDetailDto = requestDTO.getApplicantDTO();
            applicantDetailDto.setOrgId(requestDTO.getOrgId());
            requestDTO.setTitleId(applicantDetailDto.getApplicantTitle());
            requestDTO.setfName(applicantDetailDto.getApplicantFirstName());
            requestDTO.setmName(applicantDetailDto.getApplicantMiddleName());
            requestDTO.setlName(applicantDetailDto.getApplicantLastName());
            final Double proDues = 0D;
            final Double waterDues = requestDTO.getDuesAmount();
            final TbKCsmrInfoMH csmrInfoMH = waterDao.getWaterConnByConsNo(requestDTO);

            if (csmrInfoMH != null) {
                final Long applicationId = applicationService.createApplication(requestDTO);

                if ((applicationId != null) && (applicationId != 0)) {
                    entity.setCsIdn(csmrInfoMH.getCsIdn());
                    entity.setCaCopies(requestDTO.getNoOfCopies());
                    entity.setCaNoticeno(null);
                    entity.setCaPropdues(proDues);
                    entity.setCaWaterDue(waterDues);
                    final List<Long> finList = Arrays.asList(requestDTO.getFinYear());
                    if (finList.size() > 1) {
                        final FinancialYear dto2 = financialYearService.getFinincialYearsById(finList.get(0),
                                requestDTO.getOrgId());
                        final FinancialYear dto1 = financialYearService.getFinincialYearsById(
                                finList.get(finList.size() - 1), requestDTO.getOrgId());
                        entity.setFromYr(dto1.getFaFromDate().toString().substring(0, 4));
                        entity.setToYr(dto2.getFaToDate().toString().substring(0, 4));
                    } else {
                        final FinancialYear dto1 = financialYearService.getFinincialYearsById(finList.get(0),
                                requestDTO.getOrgId());
                        entity.setFromYr(dto1.getFaFromDate().toString().substring(0, 4));
                        entity.setToYr(dto1.getFaToDate().toString().substring(0, 4));
                    }
                    entity.setLangId(requestDTO.getLangId().intValue());
                    entity.setLmodDate(new Date());
                    entity.setLgIpMac(requestDTO.getLgIpMac());
                    entity.setOrgId(requestDTO.getOrgId());
                    entity.setPrFlag(MainetConstants.MENU.N);
                    entity.setRmAmount(requestDTO.getCharges());
                    entity.setWtN1(requestDTO.getApplicantDTO().getDwzid1());
                    entity.setWtN2(requestDTO.getApplicantDTO().getDwzid2());
                    entity.setWtV1(String.valueOf(applicationId));
                    final Employee employee = new Employee();
                    employee.setEmpId(requestDTO.getUserId());
                    entity.setUserId(employee);
                    entity = waterDao.saveFormData(entity);
                    response.setApplicationNo(applicationId);
                    response.setApplicationDate(new Date());
                    boolean checklist = false;
                    if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
                        fileUploadService.doFileUpload(requestDTO.getDocumentList(), requestDTO);
                        checklist = true;
                    }

                    if (requestDTO.isFree()) { // free service
                        ApplicationMetadata applicationData = new ApplicationMetadata();
                        applicationData.setApplicationId(requestDTO.getApplicationId());
                        applicationData.setIsCheckListApplicable(checklist);
                        applicationData.setOrgId(requestDTO.getOrgId());
                        applicantDetailDto.setServiceId(requestDTO.getServiceId());
                        applicantDetailDto.setDepartmentId(requestDTO.getDeptId());
                        commonService.initiateWorkflowfreeService(applicationData, applicantDetailDto);
                    }

                    response.setStatus(MainetConstants.WebServiceStatus.SUCCESS);
                } else {
                    response.getErrorList().add("ApplicationId are not generated");
                    response.setErrorMsg("ApplicationId are not generated");
                    response.setStatus(MainetConstants.WebServiceStatus.FAIL);
                }
            }

        } catch (final Exception exception) {
            LOGGER.error("Start the saveForm", exception);
            response.getErrorList().add(exception.toString());
            response.setStatus(MainetConstants.WebServiceStatus.FAIL);
            response.setApplicationNo(0l);
        }
        return response;
    }

    @Override
    public List<WebServiceResponseDTO> validation(final NoDuesCertificateReqDTO collectionModuleReportReqVO,
            final String report) {

        WebServiceResponseDTO wsResponseDTO = null;
        final List<WebServiceResponseDTO> wsResponseList = new ArrayList<>();

        if ((collectionModuleReportReqVO.getOrgId() == null)
                || (collectionModuleReportReqVO.getOrgId() == MainetConstants.CommonConstant.ZERO_LONG)) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.ORGID_NOT_FOUND);
            wsResponseList.add(wsResponseDTO);
        }

        if ((collectionModuleReportReqVO.getUserId() == null)
                || (collectionModuleReportReqVO.getUserId() == MainetConstants.CommonConstant.ZERO_LONG)) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.UserName_Not_Found);
            wsResponseList.add(wsResponseDTO);
        }
        if (collectionModuleReportReqVO.getConsumerNo() == null) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.WaterConn_NO_Not_Found);
            wsResponseList.add(wsResponseDTO);
        }

        return wsResponseList;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterNoDuesCertificateService# validationFromData
     * (com.abm.mainet.water.dto.NoDuesCertificateReqDTO, java.lang.String)
     */
    @Override
    public List<WebServiceResponseDTO> validationFromData(final NoDuesCertificateReqDTO requestDTO, final String formData) {
        WebServiceResponseDTO wsResponseDTO = null;
        final List<WebServiceResponseDTO> wsResponseList = new ArrayList<>();

        if ((requestDTO.getOrgId() == null) || (requestDTO.getOrgId() == MainetConstants.CommonConstant.ZERO_LONG)) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.ORGID_NOT_FOUND);
            wsResponseList.add(wsResponseDTO);
        }
        if ((requestDTO.getLangId() == null) || (requestDTO.getLangId() == MainetConstants.CommonConstant.ZERO_LONG)) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.LANG_ID_NOT_FOUND);
            wsResponseList.add(wsResponseDTO);
        }
        if ((requestDTO.getUserId() == null) || (requestDTO.getUserId() == MainetConstants.CommonConstant.ZERO_LONG)) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.UserName_Not_Found);
            wsResponseList.add(wsResponseDTO);
        }
        if ((requestDTO.getServiceId() == null) || (requestDTO.getServiceId() == MainetConstants.CommonConstant.ZERO_LONG)) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.SERVICE_ID_NOT_FOUND);
            wsResponseList.add(wsResponseDTO);
        }
        if ((requestDTO.getConsumerNo() == null) || requestDTO.getConsumerNo().isEmpty()) {
            wsResponseDTO = new WebServiceResponseDTO();
            wsResponseDTO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            wsResponseDTO.setErrorCode(MainetConstants.InputError.ERROR_CODE);
            wsResponseDTO.setErrorMsg(MainetConstants.InputError.WaterConn_NO_Not_Found);
            wsResponseList.add(wsResponseDTO);
        }
        return wsResponseList;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterNoDuesCertificateService#saveExeFormData(com.abm.mainet.water.dto.NoDueCerticateDTO)
     */
    @Override
    @Transactional
    public Boolean saveExeFormData(final NoDueCerticateDTO nodueCertiDTO) {

        LOGGER.info("start the  saveExeFormData");
        Boolean flag = false;
        try {
            final WaterNoDuesEntity entity = waterDao.getApplicantInformationById(nodueCertiDTO.getApplicationId(),
                    nodueCertiDTO.getOrgId());
            entity.setWtD1(nodueCertiDTO.getApproveDate());
            entity.setWtD2(UtilityService.convertStringToDDMMMYYYYDate(nodueCertiDTO.getNoDuesCertiDate()));
            entity.setWtV2(nodueCertiDTO.getApproveBy());
            flag = waterDao.update(entity);
        }

        catch (final Exception exception) {
            LOGGER.error("Start the saveExeFormData", exception);
        }
        return flag;
    }

    @Override
    public boolean populateNoDuesPaymentDetails(final CommonChallanDTO offline,
            final NoDuesCertificateModel noDuesCertificateModel,
            final UserSession userSession) {
        LOGGER.info("start setPaymentDetail () in service Class");
        boolean setFalg = false;
        try {

            if (((offline.getOnlineOfflineCheck() != null)
                    && offline.getOnlineOfflineCheck().equals(PrefixConstants.NewWaterServiceConstants.NO))
                    || (noDuesCertificateModel.getCharges() > 0d)) {
                offline.setApplNo(noDuesCertificateModel.getResponseDTO().getApplicationNo());
                offline.setAmountToPay(noDuesCertificateModel.getCharges().toString());
                offline.setUserId(userSession.getEmployee().getEmpId());
                offline.setOrgId(userSession.getOrganisation().getOrgid());
                offline.setLangId(userSession.getLanguageId());
                offline.setLgIpMac(userSession.getEmployee().getEmppiservername());
                offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
                offline.setFaYearId(userSession.getFinYearId());
                offline.setFinYearStartDate(userSession.getFinStartDate());
                offline.setFinYearEndDate(userSession.getFinEndDate());
                offline.setServiceId(noDuesCertificateModel.getServiceId());
                offline.setApplicantName(noDuesCertificateModel.getApplicantDetailDto().getApplicantFirstName());
                offline.setMobileNumber(noDuesCertificateModel.getApplicantDetailDto().getMobileNo());
                offline.setEmailId(noDuesCertificateModel.getApplicantDetailDto().getEmailId());
                offline.setEmpType(userSession.getEmployee().getEmplType());
                for (final Map.Entry<Long, Double> entry : noDuesCertificateModel.getChargesMap().entrySet()) {
                    offline.getFeeIds().put(entry.getKey(), entry.getValue());
                }
                final ServiceMaster serviceMaster = serviceMasterService.getServiceByShortName(
                        MainetConstants.WaterServiceShortCode.WATER_NO_DUES, userSession.getOrganisation().getOrgid());
                if (serviceMaster != null) {
                    final Long deptId = serviceMaster.getTbDepartment().getDpDeptid();
                    offline.setDeptId(deptId);
                    offline.setOfflinePaymentText(CommonMasterUtility.getNonHierarchicalLookUpObject(offline.getOflPaymentMode(),
                            UserSession.getCurrent().getOrganisation()).getLookUpCode());
                    if ((offline.getOnlineOfflineCheck() != null)
                            && offline.getOnlineOfflineCheck().equals(PrefixConstants.NewWaterServiceConstants.NO)) {

                        final ChallanMaster challanMaster = iChallanService.InvokeGenerateChallan(offline);
                        if (challanMaster != null) {
                            offline.setChallanNo(challanMaster.getChallanNo());
                            offline.setChallanValidDate(challanMaster.getChallanValiDate());
                            noDuesCertificateModel.setOfflineDTO(offline);
                        }
                    }
                    setFalg = true;
                }
            }
        } catch (final Exception exception) {
            throw new FrameworkException("Exception occur in setPaymentDetail()", exception);

        }
        return setFalg;
    }

    @Override
    public void setCommonField(final Organisation organisation, final NoDuesCertificateModel noDuesCertificateModel) {

        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        noDuesCertificateModel.getReqDTO().setOrgId(orgId);
        noDuesCertificateModel.setOrgId(orgId);
        final ServiceMaster serviceMaster = serviceMasterService.getServiceByShortName(
                MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE, UserSession.getCurrent().getOrganisation().getOrgid());
        if (serviceMaster != null) {
            final Long deptId = serviceMaster.getTbDepartment().getDpDeptid();
            noDuesCertificateModel.setServiceId(serviceMaster.getSmServiceId());
            noDuesCertificateModel.setServiceId(serviceMaster.getSmServiceId());
            noDuesCertificateModel.setDeptId(deptId);
            noDuesCertificateModel.getReqDTO().setDeptId(deptId);
            final Long langId = (long) UserSession.getCurrent().getLanguageId();
            noDuesCertificateModel.setLangId(langId);
        } else {
            throw new FrameworkException("Service Matser Not fetch based on the service Short Name");
        }

    }

}
