package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.ChargeDetailDTO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationAddressService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dao.WaterDisconnectionRepository;
import com.abm.mainet.water.dao.WaterReconnectionRepository;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWaterReconnection;
import com.abm.mainet.water.dto.WaterReconnectionRequestDTO;
import com.abm.mainet.water.dto.WaterReconnectionResponseDTO;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Service
public class WaterReconnectionServiceImpl implements WaterReconnectionService {

    private static final Logger LOGGER = LoggerFactory
            .getLogger(WaterReconnectionServiceImpl.class);

    @Resource
    private WaterDisconnectionRepository waterDisconnectionRepository;

    @Resource
    private WaterReconnectionRepository waterReconnectionRepository;

    @Resource
    private NewWaterRepository newWaterRepository;

    @Resource
    CommonService commonService;

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private ICFCApplicationMasterService cfcService;

    @Autowired
    private IFileUploadService fileUploadService;

    @Autowired
    private ICFCApplicationAddressService iCFCApplicationAddressService;

    @Autowired
    private BRMSWaterService brmsWaterService;

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterReconnectionService#getReconnectionDetails(com.abm.mainet.water.dto.
     * WaterReconnectionRequestDTO)
     */
    @Override
    @Transactional(readOnly = true)
    public List<WaterReconnectionResponseDTO> getDisconnectionDetailsForReConnection(
            final WaterReconnectionRequestDTO requestDTO) {

        final List<WaterReconnectionResponseDTO> reConnection = waterDisconnectionRepository
                .getDisconnectionDetails(requestDTO.getUserId(), requestDTO.getOrgId(), requestDTO.getConnectionNo());

        return reConnection;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterReconnectionService#checkIsRegisteredPlumberLicNo(com.abm.mainet.water.dto.
     * WaterReconnectionRequestDTO)
     */
    @Override
    @Transactional(readOnly = true)
    public WaterReconnectionResponseDTO checkIsRegisteredPlumberLicNo(final WaterReconnectionRequestDTO requestDTO) {

        final WaterReconnectionResponseDTO responseDTO = waterReconnectionRepository.checkIsRegisteredPlumberLicNo(requestDTO);

        return responseDTO;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterReconnectionService#saveWaterReconnectionDetails(com.abm.mainet.water.dto.
     * WaterReconnectionRequestDTO)
     */
    @Override
    @Transactional
    public WaterReconnectionResponseDTO saveWaterReconnectionDetails(final WaterReconnectionRequestDTO requestDTO) {

        final RequestDTO applicantDetailDTO = new RequestDTO();
        applicantDetailDTO.setTitleId(requestDTO.getApplicant().getApplicantTitle());
        applicantDetailDTO.setfName(requestDTO.getApplicant().getApplicantFirstName());
        applicantDetailDTO.setlName(requestDTO.getLastName());
        applicantDetailDTO.setMobileNo(requestDTO.getApplicant().getMobileNo());
        applicantDetailDTO.setEmail(requestDTO.getApplicant().getEmailId());
        applicantDetailDTO.setAreaName(requestDTO.getAreaName());
        applicantDetailDTO.setPincodeNo(Long.parseLong(requestDTO.getPincode()));
        applicantDetailDTO.setServiceId(requestDTO.getServiceId());
        applicantDetailDTO.setDeptId(requestDTO.getDeptId());
        applicantDetailDTO.setUserId(requestDTO.getUserId());
        applicantDetailDTO.setOrgId(requestDTO.getOrgId());
        applicantDetailDTO.setLangId((long) requestDTO.getApplicant().getLangId());
        applicantDetailDTO.setBplNo(requestDTO.getApplicant().getBplNo());
        if ((null != requestDTO.getApplicant().getAadharNo())
                && !MainetConstants.BLANK.equals(requestDTO.getApplicant().getAadharNo())) {
            final String aadhar = requestDTO.getApplicant().getAadharNo().replaceAll("\\s+", MainetConstants.BLANK);
            final Long aadhaarNo = Long.valueOf(aadhar);
            applicantDetailDTO.setUid(aadhaarNo);
        }

        if (null != requestDTO.getApplicant().getDwzid1()) {
            applicantDetailDTO.setWardNo(requestDTO.getApplicant().getDwzid1());
        }
        if (null != requestDTO.getApplicant().getDwzid2()) {
            applicantDetailDTO.setZoneNo(requestDTO.getApplicant().getDwzid2());
        }
        if (null != requestDTO.getApplicant().getDwzid3()) {
            applicantDetailDTO.setBlockNo(String.valueOf(requestDTO.getApplicant().getDwzid3()));
        }
        final Long applicationId = applicationService.createApplication(applicantDetailDTO);
        final TbWaterReconnection entity = new TbWaterReconnection();
        entity.setApmApplicationId(applicationId);
        entity.setCsIdn(requestDTO.getConsumerIdNo());
        entity.setRcnDate(requestDTO.getReconnectionDate());
        entity.setRcnRemark(requestDTO.getDiscRemarks());
        entity.setDiscMethod(requestDTO.getDiscMethodId());
        entity.setDiscType(requestDTO.getDiscType());
        entity.setDiscReason(requestDTO.getDiscRemarks());
        entity.setPlumId(requestDTO.getPlumberId());
        entity.setDiscAppdate(requestDTO.getDiscAppDate());
        entity.setLangId(requestDTO.getLangId());
        entity.setLgIpMac(requestDTO.getLgIpMac());
        entity.setLmodDate(new Date());
        entity.setOrgId(requestDTO.getOrgId());
        entity.setUserId(requestDTO.getUserId());
        waterReconnectionRepository.saveWaterReconnectionDetails(entity);
        applicantDetailDTO.setApplicationId(applicationId);
        final WaterReconnectionResponseDTO responseDTO = new WaterReconnectionResponseDTO();
        responseDTO.setStatus(MainetConstants.Req_Status.SUCCESS);
        boolean checklist = false;
        if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
            final boolean isUploaded = fileUploadService.doFileUpload(requestDTO.getDocumentList(), applicantDetailDTO);
            checklist = true;
            if (!isUploaded) {
                responseDTO.setUploadedDocSize(requestDTO.getDocumentList().size());
                responseDTO.setStatus(MainetConstants.Req_Status.FAIL);
                throw new FrameworkException("Problem while saving checklist");
            }
        }
        if (requestDTO.getAmount() == 0d) {
            ApplicationMetadata applicationData = new ApplicationMetadata();
            applicationData.setApplicationId(requestDTO.getApplicationId());
            applicationData.setIsCheckListApplicable(checklist);
            applicationData.setOrgId(requestDTO.getOrgId());
            requestDTO.getApplicant().setServiceId(requestDTO.getServiceId());
            requestDTO.getApplicant().setDepartmentId(requestDTO.getDeptId());
            commonService.initiateWorkflowfreeService(applicationData, requestDTO.getApplicant());
        }

        responseDTO.setApplicationId(applicationId);
        return responseDTO;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterReconnectionService#getReconnectionDetails(java.lang.Long)
     */
    @Override
    @Transactional(readOnly = true)
    public TbWaterReconnection getReconnectionDetails(final Long applicationId, final Long orgId) {
        return waterReconnectionRepository.getReconnectionDetails(applicationId, orgId);
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.WaterReconnectionService#getWaterConnectionDetailsById(java.lang.Long)
     */
    @Override
    @Transactional(readOnly = true)
    public TbKCsmrInfoMH getWaterConnectionDetailsById(final Long consumerIdNo, final Long orgId) {

        return newWaterRepository.getWaterConnectionDetailsById(consumerIdNo, orgId);
    }

    /*
     * (non-Javadoc)
     * @see
     * com.abm.mainet.water.service.WaterReconnectionService#updatedWaterReconnectionDetailsByDept(com.abm.mainet.water.domain.
     * TbWaterReconnection)
     */
    @Override
    @Transactional
    public void updatedWaterReconnectionDetailsByDept(final TbWaterReconnection reconnection) {

        reconnection.setLgIpMacUpd(Utility.getMacAddress());
        reconnection.setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
        reconnection.setUpdatedDate(new Date());
        waterReconnectionRepository.updatedWaterReconnectionDetailsByDept(reconnection);
    }

    @Override
    @Transactional
    public WardZoneBlockDTO getWordZoneBlockByApplicationId(final Long applicationId, final Long serviceId, final Long orgId) {
        final CFCApplicationAddressEntity master = iCFCApplicationAddressService.getApplicationAddressByAppId(applicationId,
                orgId);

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

    /*
     * Below method used for get Scrutiny level LOI charges
     */
    @Override
    @Transactional
    public Map<Long, Double> getLoiCharges(final Long applicationId, final Long serviceId, final Long orgId) {
        // [START] BRMS call initialize model
        final Map<Long, Double> chargeMapData = new HashMap<>();
        final WSRequestDTO dto = new WSRequestDTO();
        dto.setModelName(MainetConstants.WATER_RATE_MASTER);
        final WSResponseDTO response = RestClient.callBRMS(dto, ServiceEndpoints.BRMSMappingURL.INITIALIZE_MODEL_URL);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class, 0);
            final WaterRateMaster WaterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
            WaterRateMaster.setOrgId(orgId);
            WaterRateMaster.setServiceCode(MainetConstants.WaterServiceShortCode.WATER_RECONN);
            WaterRateMaster.setChargeApplicableAt(
                    Long.toString(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.NewWaterServiceConstants.SCRUTINY,
                            MainetConstants.NewWaterServiceConstants.CAA).getLookUpId()));
            dto.setDataModel(WaterRateMaster);
            // final WSResponseDTO res = RestClient.callBRMS(dto, ServiceEndpoints.BRMSMappingURL.WATER_INITIALIZE_OTHER_FIELDS);
            final WSResponseDTO res = brmsWaterService.getApplicableTaxes(dto);
            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                if (!res.isFree()) {
                    final List<?> rates = RestClient.castResponse(res, WaterRateMaster.class);
                    final List<WaterRateMaster> requiredCHarges = new ArrayList<>();
                    for (final Object rate : rates) {
                        final WaterRateMaster master1 = (WaterRateMaster) rate;
                        requiredCHarges.add(master1);
                    }
                    dto.setDataModel(requiredCHarges);
                    final WSResponseDTO output = RestClient.callBRMS(dto,
                            ServiceEndpoints.BRMSMappingURL.WATER_SERVICE_CHARGE_URL);
                    final List<ChargeDetailDTO> detailDTOs = output.getCharges();
                    for (final ChargeDetailDTO chargeDTO : detailDTOs) {
                        chargeMapData.put(chargeDTO.getChargeCode(), chargeDTO.getChargeAmount());
                    }
                }
            }
        }
        // [END]
        return chargeMapData;
    }

    /*
     * (non-Javadoc)
     * @see
     * com.abm.mainet.water.service.WaterReconnectionService#updateUserTaskAndReconnectionExecutionDetails(com.abm.mainet.water.
     * domain.TbWaterReconnection, com.abm.mainetservice.web.workflow.bean.TaskDefDto)
     */
    @Override
    @Transactional
    public void updateUserTaskAndReconnectionExecutionDetails(final TbWaterReconnection reconnection,
            final WorkflowProcessParameter taskDefDto) {

        waterReconnectionRepository.updatedWaterReconnectionDetailsByDept(reconnection);
        waterReconnectionRepository.updatedBillingStatusOfCSMRInfo(reconnection.getCsIdn(), reconnection.getOrgId(),
                MainetConstants.MeterCutOffRestoration.BILLING_STATUS_ACTIVE);
        waterReconnectionRepository.updatedMeterStatusOfMeterMaster(reconnection.getCsIdn(), reconnection.getOrgId(),
                MainetConstants.MeterCutOffRestoration.METER_STATUS_ACTIVE);
        // iTaskManagerService.updateUserTask(taskDefDto);

    }

    @Override
    public boolean isAlreadyAppliedForReConn(final Long csIdn) {
        boolean isAlreadyApplied = false;
        final long count = waterReconnectionRepository.isAlreadyAppliedForReConn(csIdn);
        if (count > 0) {
            isAlreadyApplied = true;
        }
        return isAlreadyApplied;
    }

}
