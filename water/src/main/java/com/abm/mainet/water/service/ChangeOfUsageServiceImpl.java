package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.cfc.scrutiny.dto.ScrutinyLableValueDTO;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.MainetConstants.WaterServiceShortCode;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.service.AbstractService;
import com.abm.mainet.common.service.ApplicationService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationAddressService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.ChangeOfUsage;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtCsmrRoadTypes;
import com.abm.mainet.water.dto.ChangeOfUsageDTO;
import com.abm.mainet.water.dto.ChangeOfUsageRequestDTO;
import com.abm.mainet.water.repository.ChangeOfUsageRepository;
import com.abm.mainet.water.utility.WaterCommonUtility;

import io.swagger.annotations.Api;

/**
 * @author Lalit.Prusti
 *
 */
@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.water.service.ChangeOfUsageService")
@Api(value = "/changeusageservice")
@Path("/changeusageservice")
public class ChangeOfUsageServiceImpl extends AbstractService implements ChangeOfUsageService {

    @Resource
    private ChangeOfUsageRepository changeOfUsesRepository;

    @Resource
    private WaterServiceMapper waterServiceMapper;

    @Resource
    private ApplicationService applicationService;

    @Resource
    private IFileUploadService fileUploadService;

    @Resource
    private ICFCApplicationAddressService addressService;

    @Resource
    private ICFCApplicationMasterService applicationMasterService;

    @Resource
    private CommonService commonService;

    private static final Logger LOG = LoggerFactory.getLogger(ChangeOfUsageServiceImpl.class);

    @Override
    @WebMethod(exclude = true)
    public WardZoneBlockDTO getWordZoneBlockByApplicationId(final Long applicationid, final Long serviceId, final Long orgId) {
        final ChangeOfUsage changeOfUsage = changeOfUsesRepository.getChangeOfUsaes(orgId, applicationid);
        final TbWtCsmrInfoEntity master = changeOfUsesRepository.getConnectionDetails(orgId, changeOfUsage.getCsIdn());
        WardZoneBlockDTO wardZoneDTO = null;

        if (master != null) {
            /*
             * wardZoneDTO = new WardZoneBlockDTO(); if (master.getCodDwzid1() != null) {
             * wardZoneDTO.setAreaDivision1(master.getCodDwzid1()); } if (master.getCodDwzid2() != null) {
             * wardZoneDTO.setAreaDivision2(master.getCodDwzid2()); } if (master.getCodDwzid3() != null) {
             * wardZoneDTO.setAreaDivision3(master.getCodDwzid3()); } if (master.getCodDwzid4() != null) {
             * wardZoneDTO.setAreaDivision4(master.getCodDwzid4()); } if (master.getCodDwzid5() != null) {
             * wardZoneDTO.setAreaDivision5(master.getCodDwzid5()); }
             */}

        return wardZoneDTO;
    }

    @Override
    @Transactional
    @WebMethod(exclude = true)
    public Map<Long, Double> getLoiCharges(final Long applicationId, final Long serviceId, final Long orgId) {
        Map<Long, Double> chargeMap = new HashMap<>();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        try {
            chargeMap = changeOfUsageLOICharges(requestDTO, applicationId, orgId, serviceId);
        } catch (final CloneNotSupportedException e) {
            LOG.error("Error in cloning ", e);
            throw new FrameworkException("Error in cloning",e);
        }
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
    private Map<Long, Double> changeOfUsageLOICharges(final WSRequestDTO requestDTO,
            final long applicationId, final long orgId, final long serviceId)
            throws CloneNotSupportedException {

        final Map<Long, Double> chargeMap = new HashMap<>();
        final List<WaterRateMaster> chargeModelList = new ArrayList<>();
        List<WaterRateMaster> requiredCharges = new ArrayList<>();
        WaterRateMaster tempRate = null;
        WaterRateMaster rateMaster = null;
        WaterRateMaster dependsOnRateMaster = null;
        final Organisation org = new Organisation();
        // [START] BRMS call initialize model
        final TbKCsmrInfoMH master = getConnDetailsByChangeOfUsageConnId(applicationId, orgId);
        requiredCharges = WaterCommonUtility.getChargesForWaterRateMaster(requestDTO, orgId,
                WaterServiceShortCode.CHANGE_OF_USAGE);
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

    private void setsecurityDeposit(final WaterRateMaster actualRate, final TbKCsmrInfoMH master) {
        actualRate.setConnectionSize(Long.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(
                master.getCsCcnsize()).getLookUpCode()));
    }

    @Override
    @WebMethod(exclude = true)
    public ChangeOfUsageDTO saveChangeOfUses(final ChangeOfUsageDTO changeOfUsesDTO) {
        final ChangeOfUsage uses = changeOfUsesRepository.save(waterServiceMapper
                .mapChangeOfUsageDtoToChangeOfUsage(changeOfUsesDTO));
        return waterServiceMapper.mapChangeOfUsageToChangeOfUsageDto(uses);
    }

    @Override
    @Transactional
    @POST
    @Path("/savechangeusage")
    public ChangeOfUsageDTO saveOrUpdateChangeOfUses(@RequestBody final ChangeOfUsageRequestDTO requestDTO) {
        final RequestDTO commonRequest = new RequestDTO();

        final ApplicantDetailDTO applicantDetailsDto = requestDTO.getApplicant();
        commonRequest.setEmail(applicantDetailsDto.getEmailId());
        commonRequest.setTitleId(applicantDetailsDto.getApplicantTitle());
        commonRequest.setfName(applicantDetailsDto.getApplicantFirstName());
        commonRequest.setmName(applicantDetailsDto.getApplicantMiddleName());
        commonRequest.setlName(applicantDetailsDto.getApplicantLastName());
        commonRequest.setMobileNo(applicantDetailsDto.getMobileNo());
        if ((null != applicantDetailsDto.getAadharNo()) && (applicantDetailsDto.getAadharNo().length() > 0)) {
            commonRequest.setUid(Long.valueOf(applicantDetailsDto.getAadharNo().replaceAll("[^0-9]", MainetConstants.BLANK)));
        }
        commonRequest.setGender(applicantDetailsDto.getGender());
        commonRequest.setBplNo(applicantDetailsDto.getBplNo());
        commonRequest.setFlatBuildingNo(applicantDetailsDto.getFlatBuildingNo());
        commonRequest.setCityName(applicantDetailsDto.getVillageTownSub());
        commonRequest.setPincodeNo(Long.valueOf(applicantDetailsDto.getPinCode()));

        commonRequest.setBlockNo(applicantDetailsDto.getBlockName());
        commonRequest.setFloor(applicantDetailsDto.getFloorNo());
        commonRequest.setWing(applicantDetailsDto.getWing());
        commonRequest.setBldgName(applicantDetailsDto.getBuildingName());
        commonRequest.setHouseComplexName(applicantDetailsDto.getHousingComplexName());
        commonRequest.setRoadName(applicantDetailsDto.getRoadName());
        commonRequest.setAreaName(applicantDetailsDto.getAreaName());
        commonRequest.setLangId(Long.valueOf(applicantDetailsDto.getLangId()));
        commonRequest.setServiceId(requestDTO.getServiceId());
        commonRequest.setUserId(requestDTO.getUserId());
        commonRequest.setOrgId(requestDTO.getOrgId());
        commonRequest.setDeptId(requestDTO.getDeptId());

        final Long applicationId = applicationService.createApplication(commonRequest);
        if (null == applicationId) {
            throw new RuntimeException("Application Not Generated");
        }

        commonRequest.setApplicationId(applicationId);

        if ((applicationId != null) && (applicationId != 0)) {
            requestDTO.getChangeOfUsage().setApmApplicationId(applicationId);
        }

        boolean checklist = false;
        if ((requestDTO.getDocumentList() != null) && !requestDTO.getDocumentList().isEmpty()) {
            checklist = true;
            fileUploadService.doFileUpload(requestDTO.getDocumentList(), commonRequest);
        }
        if (requestDTO.isFree()) {
            ApplicationMetadata applicationData = new ApplicationMetadata();
            applicationData.setApplicationId(requestDTO.getApplicationId());
            applicationData.setIsCheckListApplicable(checklist);
            applicationData.setOrgId(requestDTO.getOrgId());
            applicantDetailsDto.setServiceId(requestDTO.getServiceId());
            applicantDetailsDto.setDepartmentId(requestDTO.getDeptId());
            commonService.initiateWorkflowfreeService(applicationData, applicantDetailsDto);
        }
        requestDTO.getChangeOfUsage().setApmApplicationId(applicationId);
        requestDTO.getChangeOfUsage().setApmApplicationDate(new Date());
        return saveChangeOfUses(requestDTO.getChangeOfUsage());

    }

    @Override
    @WebMethod(exclude = true)
    public ChangeOfUsageDTO getChangeOfUses(final long orgId, final long applicationId) {
        final ChangeOfUsage uses = changeOfUsesRepository.getChangeOfUsaes(orgId, applicationId);
        return waterServiceMapper.mapChangeOfUsageToChangeOfUsageDto(uses);
    }

    @Override
    @WebMethod(exclude = true)
    public boolean approveChangeOfUses(final ChangeOfUsageDTO changeOfUsesDTO) {
        changeOfUsesRepository.updateChangeOfUsaes(changeOfUsesDTO.getOrgId(), changeOfUsesDTO.getCsIdn(),
                changeOfUsesDTO.getNewTrmGroup1(), changeOfUsesDTO.getNewTrmGroup2(), changeOfUsesDTO.getNewTrmGroup3(),
                changeOfUsesDTO.getNewTrmGroup4(), changeOfUsesDTO.getNewTrmGroup5());
        return true;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.ChangeOfUsageService#getApplicantData (long, long)
     */
    @Override
    @WebMethod(exclude = true)
    public ChangeOfUsageRequestDTO getApplicantData(final long applicationId, final long orgId) {

        final ChangeOfUsageRequestDTO responseDto = new ChangeOfUsageRequestDTO();
        final ChangeOfUsage changeOfUsage = changeOfUsesRepository.getChangeOfUsaes(orgId, applicationId);
        final TbWtCsmrInfoEntity conectionInfo = changeOfUsesRepository.getConnectionDetails(orgId, changeOfUsage.getCsIdn());
        responseDto.setConnectionNo(conectionInfo.getCsCcn());
        responseDto.setConnectionSize(conectionInfo.getCsCcnSize().doubleValue());
        final ApplicantDetailDTO applicantDetailsDTO = new ApplicantDetailDTO();
        final TbCfcApplicationMstEntity applicantMasterDetails = applicationMasterService.getCFCApplicationByApplicationId(
                applicationId, orgId);
        applicantDetailsDTO.setApplicantTitle(applicantMasterDetails.getApmTitle());
        applicantDetailsDTO.setApplicantFirstName(applicantMasterDetails.getApmFname());
        applicantDetailsDTO.setApplicantMiddleName(applicantMasterDetails.getApmMname());
        applicantDetailsDTO.setApplicantLastName(applicantMasterDetails.getApmLname());
        if (null != applicantMasterDetails.getApmUID()) {
            applicantDetailsDTO.setAadharNo(applicantMasterDetails.getApmUID().toString());
        }
        if ((null != applicantMasterDetails.getApmSex()) && !applicantMasterDetails.getApmSex().isEmpty()) {
            applicantDetailsDTO.setGender(
                    CommonMasterUtility.getValueFromPrefixLookUp(applicantMasterDetails.getApmSex(), MainetConstants.GENDER)
                            .getLookUpId() + MainetConstants.BLANK);
        }
        if ((null != applicantMasterDetails.getApmBplNo()) && !applicantMasterDetails.getApmBplNo().isEmpty()) {
            applicantDetailsDTO.setBplNo(applicantMasterDetails.getApmBplNo());
            applicantDetailsDTO.setIsBPL(MainetConstants.Common_Constant.YES);

        }

        final CFCApplicationAddressEntity applicantDetails = addressService
                .getApplicationAddressByAppId(applicationId, orgId);
        applicantDetailsDTO.setBlockName(applicantDetails.getApaBlockno());
        applicantDetailsDTO.setFloorNo(applicantDetails.getApaFloor());
        applicantDetailsDTO.setWing(applicantDetails.getApaWing());
        applicantDetailsDTO.setBuildingName(applicantDetails.getApaBldgnm());
        applicantDetailsDTO.setHousingComplexName(applicantDetails.getApaHsgCmplxnm());
        applicantDetailsDTO.setRoadName(applicantDetails.getApaRoadnm());
        applicantDetailsDTO.setAreaName(applicantDetails.getApaAreanm());
        applicantDetailsDTO.setEmailId(applicantDetails.getApaEmail());
        applicantDetailsDTO.setMobileNo(applicantDetails.getApaMobilno());
        applicantDetailsDTO.setFlatBuildingNo(applicantDetails.getApaFlatBuildingNo());
        applicantDetailsDTO.setVillageTownSub(applicantDetails.getApaCityName());
        applicantDetailsDTO.setPinCode(applicantDetails.getApaPincode().toString());

        responseDto.setApplicant(applicantDetailsDTO);
        responseDto.setChangeOfUsage(waterServiceMapper.mapChangeOfUsageToChangeOfUsageDto(changeOfUsage));
        return responseDto;
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public TbKCsmrInfoMH getConnDetailsByChangeOfUsageConnId(final Long applicationId, final Long orgId) {
        final ChangeOfUsage changeOfUsage = changeOfUsesRepository.getChangeOfUsaes(orgId, applicationId);
        final TbKCsmrInfoMH master = null;// changeOfUsesRepository.getConnectionDetails(orgId, changeOfUsage.getCsIdn());
        return master;

    }

    @Transactional
    @Override
    @WebMethod(exclude = true)
    public boolean updateChangeOfUsageDetails(final ChangeOfUsageRequestDTO requestDTO,
            final ScrutinyLableValueDTO scrutinyLableValueDTO) {

        final ChangeOfUsage entity = waterServiceMapper
                .mapChangeOfUsageDtoToChangeOfUsage(requestDTO.getChangeOfUsage());
        saveScrutinyValue(scrutinyLableValueDTO);
        approveChangeOfUses(requestDTO.getChangeOfUsage());
        changeOfUsesRepository.save(entity);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public ChangeOfUsageDTO findChangeOfUsage(Long csIdn, Date mtrdFrom, Date mtrdTo, long orgid) {
        ChangeOfUsageDTO dto = null;
        final ChangeOfUsage uses = changeOfUsesRepository.findChangeOfUsage(csIdn, mtrdFrom, mtrdTo, orgid);
        if (uses != null) {
            dto = new ChangeOfUsageDTO();
            BeanUtils.copyProperties(uses, dto);
        }
        return dto;
    }

}
