
package com.abm.mainet.water.utility;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;

import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.datamodel.CommonLicense;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.service.BRMSWaterService;

/**
 * @author deepika.pimpale
 *
 */
@Primary @Component
public final class WaterCommonUtility {

    /**
     * Logger to log error if something goes wrong
     */
    private static final Logger logger = LoggerFactory.getLogger(WaterCommonUtility.class);

    private static BRMSWaterService brmsWaterService;

    private static ISMSAndEmailService ismsAndEmailService;

    @Autowired
    private BRMSWaterService autowiredComponent;

    @Autowired
    private ISMSAndEmailService ismsAndEmailServiceautowire;

    @PostConstruct
    private void init() {
        brmsWaterService = this.autowiredComponent;
        ismsAndEmailService = this.ismsAndEmailServiceautowire;
    }

    /**
     * restrict object instantiation for the class
     */
    private WaterCommonUtility() {
    };

    /**
     * @param taxSubCategory----Tax Sub Category
     * @param dependsOnFactorList----Depends On Factors
     * @param rateCharge----Actual WaterRateMaster for BRMS rule
     * @param rate----waterRateMaster Service Specific
     */
    public static void setFactorSpecificData(WaterRateMaster actualRateMaster, WaterRateMaster factorsDependRateMaster,
            Organisation org) {

        if (actualRateMaster != null && factorsDependRateMaster != null) {
            String taxSubCategory = actualRateMaster.getTaxSubCategory();
            List<LookUp> subCategryLookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TAC, 2, org);
            String subCategoryDesc = MainetConstants.BLANK;
            switch (taxSubCategory) {
            case PrefixConstants.NewWaterServiceConstants.RDC:
                if (actualRateMaster.getDependsOnFactorList() != null && !actualRateMaster.getDependsOnFactorList().isEmpty()) {
                    for (String factor : actualRateMaster.getDependsOnFactorList()) {
                        if (MainetConstants.DependsOnFactors.RDL.equals(factor))
                            actualRateMaster.setRoadLength(factorsDependRateMaster.getRoadLength());
                        if (MainetConstants.DependsOnFactors.RDT.equals(factor))
                            actualRateMaster.setRoadType(factorsDependRateMaster.getRoadType());
                    }
                }
                break;
            default:
                break;

            }
            for (LookUp lookup : subCategryLookup) {
                if (lookup.getLookUpCode().equals(taxSubCategory)) {
                    subCategoryDesc = lookup.getDescLangFirst();
                }
            }
            actualRateMaster.setBillingStartDate(new Date().getTime());
            actualRateMaster.setBillingEndDate(new Date().getTime());
            actualRateMaster.setTaxSubCategory(subCategoryDesc);
        } else {
            logger.error("Actual Rate Master and Water Rate Master can not be null");
        }
    }

    /**
     * This Method is For Setting Mandatory Fields of WaterRateMaster
     * @param actualRate
     * @param tempRate
     * @param road
     * @param master
     * @return
     */
    public static WaterRateMaster populateLOINewWaterConnectionModel(WaterRateMaster actualRateMaster, TbKCsmrInfoMH master,
            Organisation org) {

        actualRateMaster.setUsageSubtype1(getUsageType1Desc(master.getTrmGroup1(), org));
        if (master.getTrmGroup2() != null)
            actualRateMaster.setUsageSubtype2(getUsageType2Desc(master.getTrmGroup1(), master.getTrmGroup2()));
        actualRateMaster.setMeterType(getMeterTypeDesc(master.getCsMeteredccn(), org));
        actualRateMaster.setIsBPL(master.getBplFlag());
        if (master.getCsCcnsize() != null) {
            actualRateMaster.setConnectionSize(Long.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(
                    master.getCsCcnsize(), org).getLookUpCode()));
        }
        if (master.getNoOfFamilies() != null)
            actualRateMaster.setNoOfFamilies(master.getNoOfFamilies().intValue());
        actualRateMaster.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        return actualRateMaster;
    }

    /**
     * @param csMeteredccn
     * @param org
     * @return
     */
    private static String getMeterTypeDesc(Long meterTypeId, Organisation org) {
        LookUp meterLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(meterTypeId, org);
        return meterLookup.getDescLangFirst();
    }

    /**
     * @param trmGroup1
     * @return
     */
    private static String getUsageType1Desc(Long usageTypeId, Organisation org) {
        List<LookUp> categorylist = CommonMasterUtility.getLevelData(PrefixConstants.NewWaterServiceConstants.TRF,
                MainetConstants.ENGLISH, org);
        String usageType1Desc = MainetConstants.BLANK;
        for (LookUp lookup : categorylist) {
            if (lookup.getLookUpId() == usageTypeId.longValue()) {
                usageType1Desc = lookup.getDescLangFirst();
            }
        }
        return usageType1Desc;
    }

    private static String getUsageType2Desc(Long usageType1Id, Long usageType2Id) {
        String usageType2Desc = MainetConstants.BLANK;
        List<LookUp> premiselist = CommonMasterUtility.getChildLookUpsFromParentId(usageType1Id);
        for (LookUp lookup : premiselist) {
            if (lookup.getLookUpId() == usageType2Id.longValue()) {
                usageType2Desc = lookup.getDescLangFirst();
            }
        }
        return usageType2Desc;
    }

    /**
     * @param requestDTO
     * @param orgId
     * @param serviceId
     * @return
     */
    public static List<WaterRateMaster> getChargesForWaterRateMaster(WSRequestDTO requestDTO, Long orgId,
            String serviceShortCode) {
        requestDTO.setModelName(MainetConstants.NewWaterServiceConstants.AQUA_WATERRATEMASTER);
        List<WaterRateMaster> requiredCharges = new ArrayList<WaterRateMaster>();
        WSResponseDTO response = RestClient.callBRMS(requestDTO, ServiceEndpoints.BRMSMappingURL.INITIALIZE_MODEL_URL);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class);
            WaterRateMaster WaterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
            WaterRateMaster.setOrgId(orgId);
            WaterRateMaster.setServiceCode(serviceShortCode);
            WaterRateMaster.setChargeApplicableAt(
                    Long.toString(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.NewWaterServiceConstants.SCRUTINY,
                            PrefixConstants.LookUp.CHARGE_MASTER_CAA).getLookUpId()));
            requestDTO.setDataModel(WaterRateMaster);
            WSResponseDTO res = brmsWaterService.getApplicableTaxes(requestDTO);
            // WSResponseDTO res = RestClient.callBRMS(requestDTO, ServiceEndpoints.WaterBRMSMappingURI.DEPENDENT_PARAM_URI);

            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {

                List<?> rates = castResponse(res, WaterRateMaster.class);
                for (Object rate : rates) {
                    requiredCharges.add((WaterRateMaster) rate);
                }
            } else {
                logger.error("Error in Initializing other fields for taxes");
            }
        } else {
            logger.error("Error in Initializing model");
        }
        return requiredCharges;
    }

    public static List<CommonLicense> getChargesForCommonLicense(WSRequestDTO requestDTO, Long orgId,
            String serviceShortCode) {
        requestDTO.setModelName(MainetConstants.NewWaterServiceConstants.COMON_LICENSE_RATE_MASTER);
        List<CommonLicense> requiredCharges = new ArrayList<CommonLicense>();
        WSResponseDTO response = RestClient.callBRMS(requestDTO, ServiceEndpoints.BRMSMappingURL.INITIALIZE_MODEL_URL);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            List<Object> waterRateMasterList = RestClient.castResponse(response, CommonLicense.class);
            CommonLicense WaterRateMaster = (CommonLicense) waterRateMasterList.get(0);
            WaterRateMaster.setOrgId(orgId);
            Organisation org = new Organisation();
            org.setOrgid(orgId);
            WaterRateMaster.setServiceCode(serviceShortCode);
            WaterRateMaster.setChargeApplicableAt(
                    Long.toString(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.NewWaterServiceConstants.SCRUTINY,
                            PrefixConstants.LookUp.CHARGE_MASTER_CAA, org).getLookUpId()));
            requestDTO.setDataModel(WaterRateMaster);
            WSResponseDTO res = brmsWaterService.getApplicableTaxesForLicense(requestDTO);
            // WSResponseDTO res = RestClient.callBRMS(requestDTO, ServiceEndpoints.WaterBRMSMappingURI.DEPENDENT_PARAM_URI);

            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {

                List<?> rates = castResponse(res, CommonLicense.class);
                for (Object rate : rates) {
                    requiredCharges.add((CommonLicense) rate);
                }
            } else {
                logger.error("Error in Initializing other fields for taxes");
            }
        } else {
            logger.error("Error in Initializing model");
        }
        return requiredCharges;
    }

    public static List<Object> castResponse(final WSResponseDTO response, final Class<?> clazz) {

        Object dataModel = null;
        final List<Object> dataModelList = new ArrayList<>();
        try {
            if (MainetConstants.COMMON_STATUS.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
                final List<?> list = (List<?>) response.getResponseObj();
                for (final Object object : list) {
                    CommonLicense responseMap = (CommonLicense) object;
                    final String jsonString = new JSONObject(responseMap).toString();
                    dataModel = new ObjectMapper().readValue(jsonString, clazz);
                    dataModelList.add(dataModel);
                }
            }

        } catch (final IOException e) {
            logger.error("Error Occurred during cast response object while BRMS call is success!", e);
        }

        return dataModelList;

    }

    public static Double getRateByFactor(double checkingFactor, WaterRateMaster rateMaster, Organisation org) {
        LookUp taxLookup = CommonMasterUtility.getLookUpFromPrefixLookUpDesc(rateMaster.getBillingRule(),
                PrefixConstants.LookUp.FLAT_SLAB_DEPEND, 1, org);
        double baseRate = 0d;
        double tax = 0d;
        if (rateMaster != null) {
            switch (taxLookup.getLookUpCode()) {
            case MainetConstants.TAX_TYPE.FLAT:// flat
                baseRate = rateMaster.getFlatRate();
                break;

            case MainetConstants.TAX_TYPE.SLAB:// slab
                if (checkingFactor > rateMaster.getSlab1()
                        && checkingFactor <= rateMaster
                                .getSlab2()) {
                    baseRate = rateMaster.getSlabRate1();
                } else if (checkingFactor > rateMaster.getSlab2()
                        && checkingFactor <= rateMaster
                                .getSlab3()) {
                    baseRate = rateMaster.getSlabRate2();
                } else if (checkingFactor > rateMaster.getSlab3()
                        && checkingFactor <= rateMaster
                                .getSlab4()) {
                    baseRate = rateMaster.getSlabRate3();
                } else if (checkingFactor > rateMaster
                        .getSlab4()) {
                    baseRate = rateMaster.getSlabRate4();
                }
                break;

            case MainetConstants.TAX_TYPE.PERCENTAGE:// percentage
                baseRate = rateMaster.getPercentageRate();
                break;

            case MainetConstants.TAX_TYPE.TELESCOPIC:// telescopic
                if (checkingFactor > rateMaster.getSlab1()
                        && checkingFactor <= rateMaster.getSlab2()) {
                    tax = checkingFactor
                            * rateMaster.getSlabRate1();
                } else if (checkingFactor > rateMaster.getSlab2()
                        && checkingFactor <= rateMaster.getSlab3()) {
                    tax = rateMaster.getSlab1()
                            * ((rateMaster.getSlabRate1() + (checkingFactor - rateMaster
                                    .getSlab1())) * rateMaster
                                            .getSlabRate2());
                } else if (checkingFactor > rateMaster.getSlab3()
                        && checkingFactor <= rateMaster.getSlab4()) {
                    tax = (rateMaster.getSlab1() * rateMaster
                            .getSlabRate1())
                            + (rateMaster.getSlabRate2() * rateMaster
                                    .getSlab2())
                            + ((checkingFactor - rateMaster
                                    .getSlab2()) * rateMaster
                                            .getSlabRate3());
                } else if (checkingFactor > rateMaster
                        .getSlab4()) {
                    tax = (rateMaster.getSlab1() * rateMaster
                            .getSlabRate1())
                            + (rateMaster.getSlabRate2() * rateMaster
                                    .getSlab2())
                            + (rateMaster.getSlabRate3() * rateMaster
                                    .getSlab3())
                            + ((checkingFactor - rateMaster
                                    .getSlab3()) * rateMaster
                                            .getSlabRate4());
                }
                break;

            default:
                break;
            }
        }
        return baseRate;
    }

    public static Double getLicenseRateByFactor(double checkingFactor, CommonLicense rateMaster, Organisation org) {
        LookUp taxLookup = CommonMasterUtility.getLookUpFromPrefixLookUpDesc(rateMaster.getTaxType(),
                PrefixConstants.LookUp.FLAT_SLAB_DEPEND, 1, org);
        double baseRate = 0d;
        double tax = 0d;
        if (rateMaster != null) {
            switch (taxLookup.getLookUpCode()) {
            case MainetConstants.TAX_TYPE.FLAT:// flat
                baseRate = rateMaster.getFlatRate();
                break;

            case MainetConstants.TAX_TYPE.SLAB:// slab
                if (checkingFactor > rateMaster.getSlab1()
                        && checkingFactor <= rateMaster
                                .getSlab2()) {
                    baseRate = rateMaster.getSlabRate1();
                } else if (checkingFactor > rateMaster.getSlab2()
                        && checkingFactor <= rateMaster
                                .getSlab3()) {
                    baseRate = rateMaster.getSlabRate2();
                } else if (checkingFactor > rateMaster.getSlab3()
                        && checkingFactor <= rateMaster
                                .getSlab4()) {
                    baseRate = rateMaster.getSlabRate3();
                } else if (checkingFactor > rateMaster
                        .getSlab4()) {
                    baseRate = rateMaster.getSlabRate4();
                }
                break;

            case MainetConstants.TAX_TYPE.PERCENTAGE:// percentage
                baseRate = rateMaster.getPercentageRate();
                break;

            case MainetConstants.TAX_TYPE.TELESCOPIC:// telescopic
                if (checkingFactor > rateMaster.getSlab1()
                        && checkingFactor <= rateMaster.getSlab2()) {
                    tax = checkingFactor
                            * rateMaster.getSlabRate1();
                } else if (checkingFactor > rateMaster.getSlab2()
                        && checkingFactor <= rateMaster.getSlab3()) {
                    tax = rateMaster.getSlab1()
                            * ((rateMaster.getSlabRate1() + (checkingFactor - rateMaster
                                    .getSlab1())) * rateMaster
                                            .getSlabRate2());
                } else if (checkingFactor > rateMaster.getSlab3()
                        && checkingFactor <= rateMaster.getSlab4()) {
                    tax = (rateMaster.getSlab1() * rateMaster
                            .getSlabRate1())
                            + (rateMaster.getSlabRate2() * rateMaster
                                    .getSlab2())
                            + ((checkingFactor - rateMaster
                                    .getSlab2()) * rateMaster
                                            .getSlabRate3());
                } else if (checkingFactor > rateMaster
                        .getSlab4()) {
                    tax = (rateMaster.getSlab1() * rateMaster
                            .getSlabRate1())
                            + (rateMaster.getSlabRate2() * rateMaster
                                    .getSlab2())
                            + (rateMaster.getSlabRate3() * rateMaster
                                    .getSlab3())
                            + ((checkingFactor - rateMaster
                                    .getSlab3()) * rateMaster
                                            .getSlabRate4());
                }
                break;

            default:
                break;
            }
        }
        return baseRate;
    }

    /**
     * This Method is For Setting Mandatory Fields of WaterRateMaster
     * @param actualRate
     * @param tempRate
     * @param road
     * @param master
     * @return
     */
    public static WaterRateMaster populateLOIForChangeOfOwner(WaterRateMaster actualRateMaster, TbKCsmrInfoMH master,
            Organisation org) {

        actualRateMaster.setUsageSubtype1(getUsageType1Desc(master.getTrmGroup1(), org));
        actualRateMaster.setUsageSubtype2(getUsageType2Desc(master.getTrmGroup1(), master.getTrmGroup2()));
        actualRateMaster.setMeterType(getMeterTypeDesc(master.getCsMeteredccn(), org));
        actualRateMaster.setIsBPL(PrefixConstants.NewWaterServiceConstants.NO);
        actualRateMaster.setNoOfFamilies(master.getNoOfFamilies().intValue());
        actualRateMaster.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        return actualRateMaster;
    }

    public static void sendSMSandEMail(final ApplicantDetailDTO applicantDto, final Long applicationNo,
            final Double payAmount, final String serviceShortCode, final Organisation organisation) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppNo(applicationNo.toString());
        dto.setEmail(applicantDto.getEmailId());
        dto.setMobnumber(applicantDto.getMobileNo());
        dto.setAppName(getApplicantFullName(applicantDto));
        if (payAmount != null)
            dto.setAppAmount(payAmount.toString());
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setLangId(applicantDto.getLangId());
        if(applicantDto.getUserId() != 0) {
        dto.setUserId(applicantDto.getUserId());
        }        
        dto.setAppDate(Utility.dateToString(new Date()));
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER,
                MainetConstants.URLBasedOnShortCode.valueOf(serviceShortCode).getUrl(),
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.SUBMITTED, dto, organisation,
                applicantDto.getLangId());
    }

    private static String getApplicantFullName(final ApplicantDetailDTO applicantDto) {
        final StringBuilder builder = new StringBuilder();
        builder.append(applicantDto.getApplicantFirstName() == null ? ""
                : applicantDto.getApplicantFirstName());
        builder.append(MainetConstants.WHITE_SPACE);
        builder.append(applicantDto.getApplicantMiddleName() == null ? ""
                : applicantDto.getApplicantMiddleName());
        builder.append(MainetConstants.WHITE_SPACE);
        builder.append(applicantDto.getApplicantLastName() == null ? ""
                : applicantDto.getApplicantLastName());
        return builder.toString();
    }

}