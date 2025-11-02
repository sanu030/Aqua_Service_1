package com.abm.mainet.water.ui.model;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.ui.validator.CheckerActionValidator;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.dto.ComplianceDetailsDto;
import com.abm.mainet.water.dto.Form32DTO;
import com.abm.mainet.water.dto.PFormDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.ProcessOneDTO;
import com.abm.mainet.water.dto.ProcessThreeBlockPeriodDTO;
import com.abm.mainet.water.dto.ProcessThreeDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeEligibilityDTO;
import com.abm.mainet.water.dto.ProcessThreeOccupancyDTO;
import com.abm.mainet.water.dto.ProcessThreeProRataDTO;
import com.abm.mainet.water.dto.ProcessThreeTotalAreaDTO;
import com.abm.mainet.water.dto.ProcessTwoDetDTO;
import com.abm.mainet.water.dto.ProcessTwoMasDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtAdcrComplianceDetailDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtComplianceRejectionDto;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtPformDTO;
import com.abm.mainet.water.dto.TbWtPformMasterDto;
import com.abm.mainet.water.dto.TbWtProc3iDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.validator.NewWaterApprovalValidator;
import com.abm.mainet.water.ui.validator.ProcessFourValidator;
import com.abm.mainet.water.ui.validator.ProcessOneValidator;
import com.abm.mainet.water.ui.validator.ProcessThreeValidator;
import com.google.common.util.concurrent.AtomicDouble;

@Primary @Component
@Scope("session")
public class ProcessOneModel extends AbstractFormModel {

    private static final long serialVersionUID = 6525034431336698882L;
    
    private static Logger LOGGER = Logger.getLogger(ProcessOneModel.class);

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Autowired
    private ProcessOneService processOneService;
    
    @Autowired
	private HelpDeskService helpDeskService;

	@Autowired
	private BRMSCommonService brmsCommonService;

	@Autowired
	private TbWtBillMasService tbWtBillMasService;
    
    @Autowired
	private IChecklistVerificationService iChecklistVerificationService;
    
    @Resource
    private NewWaterConnectionService newWaterConnectionService;
    
    @Autowired
    private IReceiptEntryService iReceiptEntryService;

    private TbWtCsmrInfoDTO csmrInfo = null;

    private List<TbWtCsmrInfoDTO> csmrInfoList = null;

    private Map<Long, TbWtCsmrInfoDTO> csmrInfoMap = null;

    private List<TbKLinkCcnDTO> linkDetails = null;

    private ProcessOneDTO processOneDTO = null;

    private ProcessTwoMasDTO processTwoMasDTO = null;

    private List<ProcessTwoDetDTO> processTwoDetDTO = null;

    private TbWtProc3iDTO processThreeMaster = null;

    private ProcessThreeBlockPeriodDTO blockPeriodDTO = null;
    private ProcessThreeEligibilityDTO eligibilityDTO = null;
    private List<ProcessThreeESCEligibleAreaDTO> escDTO = null;
    private List<ProcessThreeESCEWCAreaDTO> escEwcDTO = null;
    private ProcessThreeOccupancyDTO occupancy = null;
    private ProcessThreeTotalAreaDTO totalAreaDTO = null;
    private List<ProcessThreeProRataDTO> proRataDTO = null;
    
  
    
    private TbWtCcnStatusQuotaDTO tbwtccnstatus = new TbWtCcnStatusQuotaDTO();

    private List<ProcessThreeTotalAreaDTO> totalEscEwcDTO = null;

    private List<TbWtPformMasterDto> pformMaster = null;

    private List<TbTaxMas> taxList = null;

    private String inspectby;

    private String inspectDesg;

    private String inspectDate;

    private String remark;

    private List<LookUp> supplyZoneList = null;

    private Double proRataTotalBalance;

    private String escOrEwc;

    private String whetherDPRoad;

    private ProcessFourDTO processFourDTO = null;

    private List<ProcessFourDTO> processFourList = null;

    private Map<Long, ProcessFourDTO> processFourMap = null;

    private Double buildUpArea;

    private String suggestSizeConst;

    private Long totalBuildingNo;

    private Boolean refreshResBuildingNo;

    private Boolean refreshComBuildingNo;

    private List<String> errors = null;

    private String applicationType;

    private String slumOrNonSlum;

    private List<LookUp> findBinderList = null;

    private List<String> findFolioList = null;

    private List<LookUp> meterList = null;

    private Long ccnStatus;

    private String meterNo;

    private String resNoRes;

    private double totalRequirement;
    
    private double totalRequirementStorage;

    private List<TbWtPformDTO> pformDto = null;

    private Map<Long, List<TbWtPformDTO>> pformMap = null;

    private Map<String, Long> taxIdMap = null;

    private List<TbWtAdcrComplianceMasterDTO> complianceMaster = null;

    private List<TbWtAdcrComplianceDetailDTO> complianceDetail = null;

    private Long processFourId;

    private String viewMode;

    private Long buildingcount;

    private int chargeIndex;

    private String hideFlag;

    private String processLevel;
    
    private List<String> remarkList = new ArrayList<>();
    
    private List<String> desgnNameList = new ArrayList<>();
    
    private TbMeterMas meterMas;
    
    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
    
    private List<LookUp> location = null;
    
    private String pFormView;
    
    private String taskName;
    
    private String taskUrl;
    
	private PFormDTO pFormDto = new PFormDTO();
	private List<PFormDTO> pFormDtoList = new ArrayList<>();
	private List<CFCAttachment> attachmentList = new ArrayList<>(0);
	private List<LookUp> documentsList = new ArrayList<>();
    private String path;
    private String serviceShrtName;
    private ServiceMaster serviceMaster;
    private int fileSize;
    private List<DocumentDetailsVO> complianceDocs = new ArrayList<>();
    
    private Long oldBinder;//for edit ccn master
    private Long oldFolio;
    private String initiator;
    private String compliacnceFlag;
    private String isBillingAddressSame;
    
    private TbWtCsmrInfoDTO csmrInfoHist = null;
    
    private ComplianceDetailsDto mainCompDto = new ComplianceDetailsDto(); // Flag C (create)
    private List<ComplianceDetailsDto> proposedUnmeteredConnList = null; // Flag P (proposed)
    private List<ComplianceDetailsDto> disConnUnmeteredConnList = null; // Flag U (unmetered)
    private List<ComplianceDetailsDto> disConnMeteredConnList = null; // Flag M (metered)
    private List<ComplianceDetailsDto> createdConnRegiEntryList = null; // Flag E (Entry)
    private List<ComplianceDetailsDto> cutOffConnRegiEntryList = null; // Flag D (Disconnected)
    private List<TbWtComplianceRejectionDto> compRejectionRemarkDto = null;
    
    private String complianceDecision;
    private boolean isApplicableFor270A;
    
    private String form32Applicable;
    
    private Form32DTO form32 = new Form32DTO();
    
    private List<TbMeterMas> meterMasList=null;
    
    private TbWtCsmrInfoDTO oldCsmrInfo = null;
    
    private List<CFCAttachment> documentList = new ArrayList<>();
    
    List<PlumberLicenseRequestDTO> plumberList = null;
    
    private String csCcn;
    
    private boolean isNewPForm;
    
    private boolean isOldBpmVersion;//Due to bpm version change and lot of changes in same event of new water process ; to differentiate process on basis of bpm version used this variable 
    
    private boolean isOfflineCcnGenerated;
    
    private boolean isProcessPrint;

    private boolean isFpLetterGenerated;

    private String error;
    
    private Long sdAmount;
    
    private Double rateCharge;
    
    private String dsgshortname;

    @Override
    protected final String findPropertyPathPrefix(final String parentCode) {
        switch (parentCode) {

        case PrefixConstants.NewWaterServiceConstants.TRF:
            return "csmrInfo.csTrmGroup";

        case PrefixConstants.NewWaterServiceConstants.WWZ:
            return "csmrInfo.codDwzid";

        case PrefixConstants.WATERMODULEPREFIX.CCG:
            return "csmrInfo.csCcncategory";

        case "RUT":
            return "processFourDTO.requirementCalRes[0].floor[0].usage";

        case "CUT":
            return "processFourDTO.requirementCalCom[0].floor[0].usage";
        default:
            return null;
        }

    }
    
    public void calculateRateCharge(TbWtCsmrInfoDTO waterDTO) {
		LOGGER.info("===Start=== calculateRateCharge() Method: ");
		Double rate = null;
		Organisation orgnisation = new Organisation();
		Map<Long, List<WaterRateMaster>> waterRateMap = new HashMap<>();
		final WSRequestDTO requestDTO = new WSRequestDTO();
		LOGGER.info("Set Model Name: "+MainetConstants.NewWaterServiceConstants.AQUA_WATERRATEMASTER);
		requestDTO.setModelName(MainetConstants.NewWaterServiceConstants.AQUA_WATERRATEMASTER);
		LOGGER.info("===Initialize Model===: ");
		WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
		if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
			final List<Object> waterRateMasterList = this.castResponse(response, WaterRateMaster.class, 0);
			final WaterRateMaster waterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
			TbTaxMas tbTaxMas = helpDeskService
					.getTaxMasByTaxCode(MainetConstants.NewWaterServiceConstants.WATER_CHARGES);
			List<WaterRateMaster> rateMasterList = null;

			if (tbTaxMas != null) {
				rateMasterList = new ArrayList<>(0);
				WaterRateMaster waterRateMasters = populateRateMasterModel(waterDTO, tbTaxMas, orgnisation,
						waterRateMaster);
				rateMasterList.add(waterRateMasters);
				waterRateMap.put(tbTaxMas.getTaxId(), rateMasterList);
				Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);
				WaterRateMaster newWaterRateMaster = null;
				for (Map.Entry<Long, List<WaterRateMaster>> entry : waterRates.entrySet()) {
					newWaterRateMaster = entry.getValue().get(0);
				}
				if (newWaterRateMaster != null) {
					rate = getAndSetBaseRate(newWaterRateMaster, waterRateMasters.getBillingRule());
				}
				if (rate != null) {
					setRateCharge(rate);
				}
			}
		}
		LOGGER.info("===END=== calculateRateCharge() Method: ");
	}
    
    
private double getAndSetBaseRate(WaterRateMaster rateMaster, String billingRule) {
		
		LOGGER.info("===Start=== getAndSetBaseRate() Method and Billing Rule Is: "+billingRule);
		double baseRate = 0d;
		if(billingRule==null || billingRule.equals("NULL")) {
			billingRule=MainetConstants.BLANK;
		}
		switch (billingRule) {
		case PrefixConstants.TAX_TYPE.FLAT:// flat and For Water Charges Normal or flat rate as per month or Water
											// Requirement
		case PrefixConstants.Water_Billing_Rule.Normal:
		case PrefixConstants.Water_Billing_Rule.Fixed_Bill:
		case PrefixConstants.Water_Billing_Rule.Humanitary_Concession:
		case PrefixConstants.Water_Billing_Rule.Water_Requirement:
			baseRate = rateMaster.getFlatRate();
			break;

		case PrefixConstants.TAX_TYPE.SLAB:// slab
			if ((rateMaster.getConsumption() > rateMaster.getSlab1())
					&& (rateMaster.getConsumption() <= rateMaster.getSlab2())) {
				baseRate = rateMaster.getSlabRate1();
			} else if ((rateMaster.getConsumption() > rateMaster.getSlab2())
					&& (rateMaster.getConsumption() <= rateMaster.getSlab3())) {
				baseRate = rateMaster.getSlabRate2();
			} else if ((rateMaster.getConsumption() > rateMaster.getSlab3())
					&& (rateMaster.getConsumption() <= rateMaster.getSlab4())) {
				baseRate = rateMaster.getSlabRate3();
			} else if (rateMaster.getConsumption() > rateMaster.getSlab4()) {
				baseRate = rateMaster.getSlabRate4();
			}
			break;
		case PrefixConstants.TAX_TYPE.PERCENTAGE:// percentage
			baseRate = rateMaster.getPercentageRate() / 100;
			break;
		case PrefixConstants.Water_Billing_Rule.Telescopic:
		case PrefixConstants.Water_Billing_Rule.Humanitary_Telescopic:
			// telescopic and For Water Charges humanitary telescopic/telescopic
			baseRate = rateMaster.getSlabRate1();
			break;
		default:
			break;
		}
		LOGGER.info("===END=== getAndSetBaseRate() Method and Billing Rule Is: "+billingRule +"And Base Rate Is :"+baseRate);
		return baseRate;
	}


    public List<Object> castResponse(final WSResponseDTO response, final Class<?> clazz, final int position) {

		Object dataModel = null;
		LinkedHashMap<Long, Object> responseMap = null;
		final List<Object> dataModelList = new ArrayList<>();
		try {
			if (MainetConstants.SUCCESS_MSG.equalsIgnoreCase(response.getWsStatus())) {
				final List<?> list = (List<?>) response.getResponseObj();
				final Object object = list.get(position);
				responseMap = (LinkedHashMap<Long, Object>) object;
				final String jsonString = new JSONObject(responseMap).toString();
				dataModel = new ObjectMapper().readValue(jsonString, clazz);
				dataModelList.add(dataModel);
			}

		} catch (final IOException e) {
			logger.error("Error Occurred during cast response object while BRMS call is success!", e);
			throw new FrameworkException("Error Occurred during cast response object while BRMS call is success", e);
		}

		return dataModelList;

	}
    
    private WaterRateMaster populateRateMasterModel(TbWtCsmrInfoDTO waterDTO, TbTaxMas taxMas, Organisation orgnisation,
			WaterRateMaster rateMaster) {
		LookUp taxCategory1 = null;
		LookUp taxCategory2 = null;
		LookUp applicableAt = null;
		if (taxMas.getTaxCategory1() != null) {
			taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory1(), orgnisation);
		}

		if (taxMas.getTaxCategory2() != null) {
			taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory2(), orgnisation);

		}

		if (taxMas.getTaxApplicable() != null && taxMas.getTaxApplicable() > 0) {
			rateMaster.setChargeApplicableAt(CommonMasterUtility
					.getNonHierarchicalLookUpObject(taxMas.getTaxApplicable(), orgnisation).getDescLangFirst());

		}

		setDefaultDependsOnFactorForRateCalculation(rateMaster, waterDTO, taxMas.getTaxCode(), orgnisation.getOrgid());
		if (MainetConstants.NewWaterServiceConstants.WATER_CHARGES.equals(taxCategory2.getLookUpCode())) {
			rateMaster.setBillingRule(waterDTO.getBillingRule());
		}
		rateMaster.setTaxId(taxMas.getTaxId());
		/*for water rate master rule..need to set meterSize*/
		//csMeterSize variable used because i need to set actual meter size and meter size in csmrInfo
		if (waterDTO.getCsMeterSize() != null && waterDTO.getCsMeterSize() > 0) { 
			rateMaster.setMeterSize(Long.valueOf(CommonMasterUtility
					.getNonHierarchicalLookUpObject(waterDTO.getCsMeterSize(), orgnisation).getLookUpCode()));
		}
		if (waterDTO.getCsCcnSize() != null && waterDTO.getCsCcnSize() > 0) {
			rateMaster.setConnectionSize(Long.valueOf(CommonMasterUtility
					.getNonHierarchicalLookUpObject(waterDTO.getCsCcnSize(), orgnisation).getLookUpCode()));

		}
		if(!waterDTO.getMeterNonMeter().isEmpty() && waterDTO.getMeterNonMeter() != null) {
			rateMaster.setMeterType(waterDTO.getMeterNonMeter());
		}
		if (waterDTO.getCsTrmGroup1() != null && waterDTO.getCsTrmGroup1() > 0) {
			final String usage1 = CommonMasterUtility.getHierarchicalLookUp(waterDTO.getCsTrmGroup1(), orgnisation)
					.getDescLangFirst();
			rateMaster.setUsageSubtype1(usage1);
		}
		if (waterDTO.getGroupCategory() != null && waterDTO.getGroupCategory() > 0) {
			rateMaster.setGroupCategory(CommonMasterUtility
					.getNonHierarchicalLookUpObject(waterDTO.getGroupCategory(), orgnisation).getDescLangFirst());
		}
		if (taxCategory1 != null) {
			rateMaster.setTaxCategory(taxCategory1.getDescLangFirst());
		}
		if (taxMas.getTaxCategory2() != null) {
			rateMaster.setTaxSubCategory(taxCategory2.getDescLangFirst());
		}

		if (waterDTO.getCsMeteredCcn() != null && waterDTO.getCsMeteredCcn() > 0) {
			rateMaster.setMeterType(CommonMasterUtility
					.getNonHierarchicalLookUpObject(waterDTO.getCsMeteredCcn(), orgnisation).getDescLangFirst());
		}
		if (waterDTO.getRateCode() != null) {
			rateMaster.setRateCode(waterDTO.getRateCode().toString());
		}
		if (waterDTO.getGroupCode() != null) {
			rateMaster.setGroupCode(waterDTO.getGroupCode());
		}
		if (waterDTO.getNoOfFlats() != null) {
			rateMaster.setNoOfFlats(waterDTO.getNoOfFlats());
		}
		if (waterDTO.getOrgId() != null) {
			rateMaster.setOrgId(waterDTO.getOrgId());
		}
		rateMaster.setBillingStartDate(new Date().getTime());
		rateMaster.setBillingEndDate(new Date().getTime());
		rateMaster.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
		return rateMaster;

	}
    
    private void setDefaultDependsOnFactorForRateCalculation(final WaterRateMaster rateMaster,
			final TbWtCsmrInfoDTO waterDTO, final String taxCode, final long orgId) {
		rateMaster.setFinancialYear(Utility.getCurrentFinancialYear());
		rateMaster.setOrgId(orgId);
		rateMaster.setTaxCode(taxCode);
		/* rateMaster.setIsBPL(waterDTO.getBplFlag()); */
		rateMaster.setDeptCode(MainetConstants.WATER_DEPARTMENT_CODE);
		if (waterDTO.getCsNoOfFamlies() != null && waterDTO.getCsNoOfFamlies() > 0) {
			rateMaster.setNoOfFamilies(waterDTO.getCsNoOfFamlies().intValue());
		}
	}

    @Override
    public boolean saveForm() {
        getProcessOneDTO().setApplicationType(getApplicationType());

        validateBean(getProcessOneDTO(), ProcessOneValidator.class);
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        validateProcessTwo();
        if (hasValidationErrors()) {
            return false;
        }
        UserSession session = UserSession.getCurrent();
        Date date = new Date();
        if (getProcessOneDTO().getNsConProc1() == null || getProcessOneDTO().getNsConProc1() <= 0) {
            getProcessOneDTO().setIdnNo(getCsmrInfo().getApmApplicationId().toString());
            getProcessOneDTO().setCreatedBy(session.getEmployee().getEmpId());
            getProcessOneDTO().setCreatedDate(date);
            getProcessOneDTO().setOrgId(session.getOrganisation().getOrgid());
            getProcessOneDTO().setLgIpMac(session.getEmployee().getEmppiservername());
            getProcessOneDTO().setIsDeleted(MainetConstants.FlagN);
        } else {
            getProcessOneDTO().setUpdatedBy(session.getEmployee().getEmpId());
            getProcessOneDTO().setUpdatedDate(date);
            getProcessOneDTO().setLgIpMacUpd(session.getEmployee().getEmppiservername());
        }
        if (getProcessTwoMasDTO().getHeNocId() == null || getProcessTwoMasDTO().getHeNocId() <= 0) {
            getProcessTwoMasDTO().setIdnNo(getCsmrInfo().getApmApplicationId().toString());
            getProcessTwoMasDTO().setCreatedBy(session.getEmployee().getEmpId());
            getProcessTwoMasDTO().setCreatedDate(date);
            getProcessTwoMasDTO().setOrgId(session.getOrganisation().getOrgid());
            getProcessTwoMasDTO().setIsDeleted(MainetConstants.FlagN);
            getProcessTwoMasDTO().setLgIpMac(session.getEmployee().getEmppiservername());
        } else {
            getProcessTwoMasDTO().setUpdatedBy(session.getEmployee().getEmpId());
            getProcessTwoMasDTO().setUpdatedDate(date);
            getProcessTwoMasDTO().setLgIpMacUpd(session.getEmployee().getEmppiservername());
        }
        if(getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
        processOneService.saveProcessOne(getProcessOneDTO(), getCsmrInfo(), getServiceId(), getWorkflowActionDto().getDecision());
        processOneService.saveProcessTwoData(getCsmrInfo(), getProcessTwoMasDTO(), getProcessTwoDetDTO(),getServiceId(), getWorkflowActionDto().getDecision());
        }
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),session.getEmployee(), getWorkflowActionDto(), getServiceId());

        setSuccessMessage("Process 1 & 2 Saved.");
        return true;
    }
    
    public boolean viewEditConsumerDetails(String referenceId,Long orgId) {
		
    	
		setDocumentList(iChecklistVerificationService.getDocumentUploadedByRefNo(referenceId, orgId));
		
		return true;
    }
    
    public void getServiceShortName(Long ServiceId,long orgId) {
    	String serviceShrtName=serviceMasterService.fetchServiceShortCode(ServiceId, orgId);
        setServiceShrtName(serviceShrtName);
    }
    
    public void getServiceMaster(Long ServiceId,long orgId) {
    	ServiceMaster serviceMst=serviceMasterService.getServiceMaster(ServiceId, orgId);
        setServiceMaster(serviceMst);
    }

    public TbWtCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }

    public List<TbKLinkCcnDTO> getLinkDetails() {
        return linkDetails;
    }

    public void setLinkDetails(List<TbKLinkCcnDTO> linkDetails) {
        this.linkDetails = linkDetails;
    }

    public String getInspectby() {
        return inspectby;
    }

    public void setInspectby(String inspectby) {
        this.inspectby = inspectby;
    }

    public String getInspectDesg() {
        return inspectDesg;
    }

    public void setInspectDesg(String inspectDesg) {
        this.inspectDesg = inspectDesg;
    }

    public String getInspectDate() {
        return inspectDate;
    }

    public void setInspectDate(String inspectDate) {
        this.inspectDate = inspectDate;
    }

    public ProcessOneDTO getProcessOneDTO() {
        return processOneDTO;
    }

    public void setProcessOneDTO(ProcessOneDTO processOneDTO) {
        this.processOneDTO = processOneDTO;
    }

    public WaterCommonService getWaterCommonService() {
        return waterCommonService;
    }

    public void setWaterCommonService(WaterCommonService waterCommonService) {
        this.waterCommonService = waterCommonService;
    }

    public ServiceMasterService getServiceMasterService() {
        return serviceMasterService;
    }

    public void setServiceMasterService(ServiceMasterService serviceMasterService) {
        this.serviceMasterService = serviceMasterService;
    }

    public ProcessOneService getProcessOneService() {
        return processOneService;
    }

    public void setProcessOneService(ProcessOneService processOneService) {
        this.processOneService = processOneService;
    }

    public ProcessTwoMasDTO getProcessTwoMasDTO() {
        return processTwoMasDTO;
    }

    public void setProcessTwoMasDTO(ProcessTwoMasDTO processTwoMasDTO) {
        this.processTwoMasDTO = processTwoMasDTO;
    }

    public List<ProcessTwoDetDTO> getProcessTwoDetDTO() {
        return processTwoDetDTO;
    }

    public void setProcessTwoDetDTO(List<ProcessTwoDetDTO> processTwoDetDTO) {
        this.processTwoDetDTO = processTwoDetDTO;
    }

    public List<LookUp> getSupplyZoneList() {
        return supplyZoneList;
    }

    public void setSupplyZoneList(List<LookUp> supplyZoneList) {
        this.supplyZoneList = supplyZoneList;
    }

    public boolean validateProcessTwo() {

        if (getProcessTwoMasDTO().getTempheDate() != null && !getProcessTwoMasDTO().getTempheDate().isEmpty()) {
            final DateFormat formatter = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
            try {
                getProcessTwoMasDTO().setHeNocDate(formatter.parse(getProcessTwoMasDTO().getTempheDate()));
            } catch (final ParseException e) {
                addValidationError(getAppSession().getMessage("Date must be a valid date in format dd/mm/yyyy"));
            }
        }

        if (getProcessTwoMasDTO().getSupZone() == null || getProcessTwoMasDTO().getSupZone().isEmpty()) {
            addValidationError(getAppSession().getMessage("Please select water supply zone."));
        }
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
       // validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return true;
        }
        return false;
    }

    public ProcessThreeBlockPeriodDTO getBlockPeriodDTO() {
        return blockPeriodDTO;
    }

    public void setBlockPeriodDTO(ProcessThreeBlockPeriodDTO blockPeriodDTO) {
        this.blockPeriodDTO = blockPeriodDTO;
    }

    public ProcessThreeEligibilityDTO getEligibilityDTO() {
        return eligibilityDTO;
    }

    public void setEligibilityDTO(ProcessThreeEligibilityDTO eligibilityDTO) {
        this.eligibilityDTO = eligibilityDTO;
    }

    public ProcessThreeOccupancyDTO getOccupancy() {
        return occupancy;
    }

    public void setOccupancy(ProcessThreeOccupancyDTO occupancy) {
        this.occupancy = occupancy;
    }

    public ProcessThreeTotalAreaDTO getTotalAreaDTO() {
        return totalAreaDTO;
    }

    public void setTotalAreaDTO(ProcessThreeTotalAreaDTO totalAreaDTO) {
        this.totalAreaDTO = totalAreaDTO;
    }

    public List<ProcessThreeESCEligibleAreaDTO> getEscDTO() {
        return escDTO;
    }

    public void setEscDTO(List<ProcessThreeESCEligibleAreaDTO> escDTO) {
        this.escDTO = escDTO;
    }

    public List<ProcessThreeESCEWCAreaDTO> getEscEwcDTO() {
        return escEwcDTO;
    }

    public void setEscEwcDTO(List<ProcessThreeESCEWCAreaDTO> escEwcDTO) {
        this.escEwcDTO = escEwcDTO;
    }

    public List<ProcessThreeTotalAreaDTO> getTotalEscEwcDTO() {
        return totalEscEwcDTO;
    }

    public void setTotalEscEwcDTO(List<ProcessThreeTotalAreaDTO> totalEscEwcDTO) {
        this.totalEscEwcDTO = totalEscEwcDTO;
    }

    public boolean validateProcessThree(ProcessThreeDTO processThreeDTO) {
        processThreeDTO.setApplicationType(getApplicationType());
        validateBean(processThreeDTO, ProcessThreeValidator.class);
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }
    
    public boolean validateCheckerAction() {
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public List<ProcessThreeProRataDTO> getProRataDTO() {
        return proRataDTO;
    }

    public void setProRataDTO(List<ProcessThreeProRataDTO> proRataDTO) {
        this.proRataDTO = proRataDTO;
    }

    public List<TbTaxMas> getTaxList() {
        return taxList;
    }

    public void setTaxList(List<TbTaxMas> taxList) {
        this.taxList = taxList;
    }

    public Double getProRataTotalBalance() {
        return proRataTotalBalance;
    }

    public void setProRataTotalBalance(Double proRataTotalBalance) {
        this.proRataTotalBalance = proRataTotalBalance;
    }

    public String getEscOrEwc() {
        return escOrEwc;
    }

    public void setEscOrEwc(String escOrEwc) {
        this.escOrEwc = escOrEwc;
    }

    public String getWhetherDPRoad() {
        return whetherDPRoad;
    }

    public void setWhetherDPRoad(String whetherDPRoad) {
        this.whetherDPRoad = whetherDPRoad;
    }

    public boolean validateProcessFour(String flagNext) {
        validateBean(this, ProcessFourValidator.class);
        if (!MainetConstants.FlagN.equals(flagNext)) {
            final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
            validateBean(workFlowActionDto, CheckerActionValidator.class);
        }
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public ProcessFourDTO getProcessFourDTO() {
        return processFourDTO;
    }

    public void setProcessFourDTO(ProcessFourDTO processFourDTO) {
        this.processFourDTO = processFourDTO;
    }

    public Double getBuildUpArea() {
        return buildUpArea;
    }

    public void setBuildUpArea(Double buildUpArea) {
        this.buildUpArea = buildUpArea;
    }

    public String getSuggestSizeConst() {
        return suggestSizeConst;
    }

    public void setSuggestSizeConst(String suggestSizeConst) {
        this.suggestSizeConst = suggestSizeConst;
    }

    public Boolean getRefreshResBuildingNo() {
        return refreshResBuildingNo;
    }

    public void setRefreshResBuildingNo(Boolean refreshResBuildingNo) {
        this.refreshResBuildingNo = refreshResBuildingNo;
    }

    public Boolean getRefreshComBuildingNo() {
        return refreshComBuildingNo;
    }

    public void setRefreshComBuildingNo(Boolean refreshComBuildingNo) {
        this.refreshComBuildingNo = refreshComBuildingNo;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getSlumOrNonSlum() {
        return slumOrNonSlum;
    }

    public void setSlumOrNonSlum(String slumOrNonSlum) {
        this.slumOrNonSlum = slumOrNonSlum;
    }

    public List<LookUp> getFindBinderList() {
        return findBinderList;
    }

    public void setFindBinderList(List<LookUp> findBinderList) {
        this.findBinderList = findBinderList;
    }

    public List<String> getFindFolioList() {
        return findFolioList;
    }

    public void setFindFolioList(List<String> findFolioList) {
        this.findFolioList = findFolioList;
    }

    public List<LookUp> getMeterList() {
        return meterList;
    }

    public void setMeterList(List<LookUp> meterList) {
        this.meterList = meterList;
    }

    public Long getCcnStatus() {
        return ccnStatus;
    }

    public void setCcnStatus(Long ccnStatus) {
        this.ccnStatus = ccnStatus;
    }

    public String getMeterNo() {
        return meterNo;
    }

    public void setMeterNo(String meterNo) {
        this.meterNo = meterNo;
    }

    public String getResNoRes() {
        return resNoRes;
    }

    public void setResNoRes(String resNoRes) {
        this.resNoRes = resNoRes;
    }

    public double getTotalRequirement() {
        return totalRequirement;
    }

    public void setTotalRequirement(double totalRequirement) {
        this.totalRequirement = totalRequirement;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public boolean validateNewWaterApproval(String flag) {
/*        if (getCsmrInfo().getMeterNonMeter() != null && !getCsmrInfo().getMeterNonMeter().isEmpty()) {
            LookUp meterPrefix = CommonMasterUtility.getLookUpFromPrefixLookUpDesc(getCsmrInfo().getMeterNonMeter(),
                    MainetConstants.NewWaterServiceConstants.WMN, MainetConstants.NUMBERS.ONE,
                    UserSession.getCurrent().getOrganisation());
            if (meterPrefix != null && meterPrefix.getLookUpId() > 0
                    && meterPrefix.getLookUpCode().equals(MainetConstants.NewWaterServiceConstants.METER)
                    && getMeterNo() == null || getMeterNo().isEmpty()) {
              //  addValidationError("Please enter meter number for metered connection.");
            }
        }*/
        validateBean(getCsmrInfo(), NewWaterApprovalValidator.class);
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if(MainetConstants.FlagA.equals(flag)) {
        getCsmrInfoMap().entrySet().forEach(tr-> {            
        if (tr.getValue().getCsCcn()==null && !tr.getKey().equals(Long.valueOf(getCsmrInfoMap().size()-1))){ // Except last Ccn in List
            addValidationError("Please generate CCN for all Connections listed in form ");
        }
        });
        }
        
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }
    
    public boolean validateComplianceApproval() {
        validateBean(getCsmrInfo(), NewWaterApprovalValidator.class);
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public boolean validateCCNMaster() {
        validateBean(getCsmrInfo(), NewWaterApprovalValidator.class);
/*        if (StringUtils.isNotEmpty(csmrInfo.getPmPropNo())) {
            String msg = newWaterConnectionService.validateSACNumber(csmrInfo.getPmPropNo(),
                    UserSession.getCurrent().getLoggedLocId());
            if (!MainetConstants.FlagS.equals(msg)) {
                addValidationError(msg);
            }
        }*/
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public Long getTotalBuildingNo() {
        return totalBuildingNo;
    }

    public void setTotalBuildingNo(Long totalBuildingNo) {
        this.totalBuildingNo = totalBuildingNo;
    }

    public List<TbWtPformDTO> getPformDto() {
        return pformDto;
    }

    public void setPformDto(List<TbWtPformDTO> pformDto) {
        this.pformDto = pformDto;
    }

    public List<TbWtPformMasterDto> getPformMaster() {
        return pformMaster;
    }

    public void setPformMaster(List<TbWtPformMasterDto> pformMaster) {
        this.pformMaster = pformMaster;
    }

    public boolean validateProcessFive() {
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public TbWtProc3iDTO getProcessThreeMaster() {
        return processThreeMaster;
    }

    public void setProcessThreeMaster(TbWtProc3iDTO processThreeMaster) {
        this.processThreeMaster = processThreeMaster;
    }

    public List<ProcessFourDTO> getProcessFourList() {
        return processFourList;
    }

    public void setProcessFourList(List<ProcessFourDTO> processFourList) {
        this.processFourList = processFourList;
    }

    public Map<Long, List<TbWtPformDTO>> getPformMap() {
        return pformMap;
    }

    public void setPformMap(Map<Long, List<TbWtPformDTO>> pformMap) {
        this.pformMap = pformMap;
    }

    public void setTaxMapForSave(Organisation organisation) {
        setTaxIdMap(new HashMap<>(0));
        getTaxList().forEach(tax -> {
            String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(tax.getTaxDescId(), organisation)
                    .getLookUpCode();
            getTaxIdMap().put(taxNameCode, tax.getTaxId());
        });

    }

    public Map<String, Long> getTaxIdMap() {
        return taxIdMap;
    }

    public void setTaxIdMap(Map<String, Long> taxIdMap) {
        this.taxIdMap = taxIdMap;
    }

    public Long getProcessFourId() {
        return processFourId;
    }

    public void setProcessFourId(Long processFourId) {
        this.processFourId = processFourId;
    }

    public void setEscOrEwcAmount(ProcessFourDTO processFour) {
        TbWtPformDTO pformDefaulChargeData = new TbWtPformDTO();
        AtomicDouble escAmt = new AtomicDouble(0);
        AtomicDouble ewcAmt = new AtomicDouble(0);
        AtomicDouble proAmt = new AtomicDouble(0);
        AtomicDouble misuseAmt = new AtomicDouble(0);
        AtomicDouble farudulentAmt = new AtomicDouble(0);
        if (getEscDTO() != null && !getEscDTO().isEmpty()) {
            getEscDTO().forEach(esc -> {
                if (esc.getPaymentBalance() != null)
                    escAmt.getAndAdd(esc.getPaymentBalance());
            });
        }
        if (getEscEwcDTO() != null && !getEscEwcDTO().isEmpty()) {
            //In case of esc+ewc , all amount were set against ewc glcode only, code has been corrected and now setting against esc & ewc glcode
            Double escRcptAmnt = 0d;
            Double ewcRcptAmnt = 0d;
            if (getEscEwcDTO() != null && !getEscEwcDTO().isEmpty()) {
                List<String> receiptNos = new ArrayList<>();
                for (ProcessThreeESCEWCAreaDTO dto : getEscEwcDTO()) {
                    if (dto.getReceiptNo() != null && !org.apache.commons.lang3.StringUtils.isEmpty(dto.getReceiptNo())) {
                        receiptNos.add(dto.getReceiptNo());
                    }
                }
                if (!receiptNos.isEmpty()) {
                    List<String> taxIds = new ArrayList<>();
                    String[] taxArray = MainetConstants.Water.EWC_TAXIDS.split(MainetConstants.operator.COMA);
                    taxIds = Arrays.asList(taxArray);
                    List<Object[]> data = iReceiptEntryService.fetchReceiptAmountTaxWise(receiptNos, taxIds);
                    if (data != null && !data.isEmpty()) {
                        for (Object[] receiptData : data) {
                            if (Long.valueOf(receiptData[0].toString()).equals(5L)) {
                                escRcptAmnt = Double.valueOf(receiptData[1].toString());
                            } else if (Long.valueOf(receiptData[0].toString()).equals(75L)) {
                                ewcRcptAmnt = Double.valueOf(receiptData[1].toString());
                            }
                        }
                    }
                }
                if(getTotalEscEwcDTO()!=null && !getTotalEscEwcDTO().isEmpty()) {
                getTotalEscEwcDTO().forEach(tr -> {
                    ewcAmt.getAndAdd(tr.getTotalEwcAmountPayable() != null ? tr.getTotalEwcAmountPayable() : 0);
                    escAmt.getAndAdd(tr.getTotalEscAmountPayable() != null ? tr.getTotalEscAmountPayable() : 0);
                });
                }
                if ((escAmt.get() - escRcptAmnt) > 0) {
                    escAmt.set(escAmt.get() - escRcptAmnt);
                } else {
                    escAmt.set(0);
                }

                if ((ewcAmt.get() - ewcRcptAmnt) > 0) {
                    ewcAmt.set(ewcAmt.get() - ewcRcptAmnt);
                } else {
                    ewcAmt.set(0);
                }

                /*
                 * getEscEwcDTO().forEach(ewc -> { ewcAmt.getAndAdd((ewc.getResPaymentBalance() != null ?
                 * ewc.getResPaymentBalance() : 0) + (ewc.getComPaymentBalance() != null ? ewc.getComPaymentBalance() : 0)); });
                 */
            }
        }
        if (getProRataDTO() != null && !getProRataDTO().isEmpty()) {
            getProRataDTO().forEach(pro -> {
                if (pro.getBalanceAmount() != null)
                    proAmt.getAndAdd(pro.getBalanceAmount());
            });
        }
        if (getProcessFourDTO().getMisuse() != null && !getProcessFourDTO().getMisuse().isEmpty()) {
            getProcessFourDTO().getMisuse().forEach(misUse -> {
                if (misUse.getMisuseAmount() != null)
                    misuseAmt.getAndAdd(misUse.getMisuseAmount());
            });
        }
        if (getProcessFourDTO().getFraudulent() != null && !getProcessFourDTO().getFraudulent().isEmpty()) {
            getProcessFourDTO().getFraudulent().forEach(fraudulent -> {
                if (fraudulent.getFrudAmount() != null)
                    farudulentAmt.getAndAdd(fraudulent.getFrudAmount());
            });
        }
        if (applicationType.equals(MainetConstants.FlagC)) {
            setConsructionConnectionAmount(proAmt.get(), ewcAmt.get(), escAmt.get(), pformDefaulChargeData, misuseAmt.get(),
                    farudulentAmt.get());
        } else if (applicationType.equals(MainetConstants.FlagL)) {
            setLabourDrinkingConnectionAmount(proAmt.get(), ewcAmt.get(), escAmt.get(), pformDefaulChargeData, misuseAmt.get(),
                    farudulentAmt.get());
        } else if (applicationType.equals(MainetConstants.FlagH)) {
            setHumanitarianConnectionAmount(proAmt.get(), ewcAmt.get(), escAmt.get(), pformDefaulChargeData, misuseAmt.get(),
                    farudulentAmt.get());
        } else if (applicationType.equals(MainetConstants.FlagP)) {
            setPermanentConnectionAmount(proAmt.get(), ewcAmt.get(), escAmt.get(), pformDefaulChargeData, misuseAmt.get(),
                    farudulentAmt.get());
        } else {
            setSlumConnectionAmount(proAmt.get(), ewcAmt.get(), escAmt.get(), pformDefaulChargeData, misuseAmt.get(),
                    farudulentAmt.get());
        }
        if (applicationType.equals(MainetConstants.FlagL)) {
            pformDefaulChargeData.setChargesSection10(null);
            pformDefaulChargeData.setChargesSection11(null);
            /*if( applicationType.equals(MainetConstants.FlagL) &&  processFour.getDesign()!=null && processFour.getDesign().getLdSecurityDeposit()!=null)//#Enhancement #118799
            pformDefaulChargeData.setSecDepLabRs(processFour.getDesign().getLdSecurityDeposit());*/
        } else if (applicationType.equals(MainetConstants.FlagR) || applicationType.equals(MainetConstants.NON_RESIDENTIAL)|| applicationType.equals(MainetConstants.FlagC)) {
            pformDefaulChargeData.setChargesSection11(null);
        }
        getPformDto().add(getChargeIndex(), pformDefaulChargeData);
    }

    private void setSlumConnectionAmount(double pro, double ewc, double esc, TbWtPformDTO pformDefaulChargeData, double misuse,
            double fraudulent) {
        if (getResNoRes().equals(MainetConstants.FlagR)) {
            pformDefaulChargeData.setChargesSection1(getProcessFourDTO().getResDeposit().getResiSecurityDeposit());
        } else if (getResNoRes().equals(MainetConstants.NON_RESIDENTIAL)) {
            pformDefaulChargeData.setChargesSection1(getProcessFourDTO().getComDeposit().get(0).getCommSecurityDeposit());
        }
        pformDefaulChargeData.setChargesSection4(misuse);
        pformDefaulChargeData.setChargesSection5(fraudulent);

        pformDefaulChargeData.setChargesSection6(getProcessFourDTO().getDesign().getConnMakingCharg());
        pformDefaulChargeData.setChargesSection7(getProcessFourDTO().getDesign().getMeterFixingCharg());
        pformDefaulChargeData.setChargesSection8(getProcessFourDTO().getDesign().getMeterRemovelCharg());
        pformDefaulChargeData.setChargesSection9(getProcessFourDTO().getDesign().getMeterDamageCharg());
        pformDefaulChargeData.setChargesSection3(getProcessFourDTO().getDesign().getConnDisconCharg());
        pformDefaulChargeData.setChargesSection10(getProcessFourDTO().getDesign().getPenaltyCharg());
    }

    private void setPermanentConnectionAmount(double pro, double ewc, double esc, TbWtPformDTO pformDefaulChargeData,
            double misuse, double fraudulent) {
        pformDefaulChargeData.setChargesSection1(esc);
        pformDefaulChargeData.setChargesSection2(ewc);
        pformDefaulChargeData.setChargesSection3(pro);
        pformDefaulChargeData.setChargesSection4(getProcessFourDTO().getDesign().getConnMakingCharg());
        pformDefaulChargeData.setChargesSection9(getProcessFourDTO().getDesign().getMeterFixingCharg());
        pformDefaulChargeData.setChargesSection8(getProcessFourDTO().getDesign().getConnDisconCharg());
        pformDefaulChargeData.setChargesSection10(misuse);
        pformDefaulChargeData.setChargesSection11(fraudulent);
    }

    private void setHumanitarianConnectionAmount(double pro, double ewc, double esc, TbWtPformDTO pformDefaulChargeData,
            double misuse, double fraudulent) {
        pformDefaulChargeData.setChargesSection1(esc);
        pformDefaulChargeData.setChargesSection2(ewc);
        pformDefaulChargeData.setChargesSection3(pro);
        pformDefaulChargeData.setChargesSection4(getProcessFourDTO().getDesign().getConnMakingCharg());
        pformDefaulChargeData.setChargesSection9(getProcessFourDTO().getDesign().getMeterFixingCharg());
        pformDefaulChargeData.setChargesSection8(getProcessFourDTO().getDesign().getConnDisconCharg());
        pformDefaulChargeData.setChargesSection10(misuse);
        pformDefaulChargeData.setChargesSection11(fraudulent);
    }

    private void setLabourDrinkingConnectionAmount(double pro, double ewc, double esc, TbWtPformDTO pformDefaulChargeData,
            double misuse, double fraudulent) {
        pformDefaulChargeData.setChargesSection1(esc);
        pformDefaulChargeData.setChargesSection2(pro);
        pformDefaulChargeData.setChargesSection7(misuse);
        pformDefaulChargeData.setChargesSection8(fraudulent);
        pformDefaulChargeData.setChargesSection3(getProcessFourDTO().getDesign().getConnMakingCharg());
        pformDefaulChargeData.setChargesSection5(getProcessFourDTO().getDesign().getConnDisconCharg());
    }

    private void setConsructionConnectionAmount(double pro, double ewc, double esc, TbWtPformDTO pformDefaulChargeData,
            double misuse, double fraudulent) {
        pformDefaulChargeData.setChargesSection1(ewc);
        pformDefaulChargeData.setChargesSection2(pro);
        pformDefaulChargeData.setChargesSection7(misuse);
        pformDefaulChargeData.setChargesSection8(fraudulent);
        pformDefaulChargeData.setChargesSection10(esc);
        pformDefaulChargeData.setChargesSection3(getProcessFourDTO().getDesign().getConnMakingCharg());
        pformDefaulChargeData.setChargesSection5(getProcessFourDTO().getDesign().getConnDisconCharg());
    }

	public void setDeafultValuesFromProcessFour(ProcessFourDTO processFour) {
		TbWtPformDTO pformDefaulProcessData = new TbWtPformDTO();
		if (processFour.getDesign() != null && processFour.getDesign().getSuggSizeOfConn() != null
				&& !processFour.getDesign().getSuggSizeOfConn().isEmpty()) {
			if (applicationType.equals(MainetConstants.FlagL)) {
				String size =CommonMasterUtility.getNonHierarchicalLookUpObject(Long.valueOf(processFour.getDesign().getSuggSizeOfConn())).getLookUpCode();
				pformDefaulProcessData.setToTakeMm101(size);
			} else if(applicationType.equals(MainetConstants.FlagC)){
				pformDefaulProcessData.setToTakeMm101(processFour.getDesign().getSuggSizeOfConn());
			}else {
			
				String[] conSize = processFour.getDesign().getSuggSizeOfConn().split("[*]");
				if (conSize[0] != null) {
					pformDefaulProcessData.setToTakeMm101(conSize[0]);
				}
				if (conSize[1] != null) {
					pformDefaulProcessData.setToTakeMm102(conSize[1]);
				}
				if (conSize[2] != null) {
					pformDefaulProcessData.setToTakeMm103(conSize[2]);
					pformDefaulProcessData.setToTakeMm104(conSize[2]);
				}
			}
		}
		pformDefaulProcessData.setToTakeMmFor101(CommonMasterUtility
				.getHierarchicalLookUp(getCsmrInfo().getCsTrmGroup1(), UserSession.getCurrent().getOrganisation())
				.getLookUpDesc());
		getPformDto().add(0, pformDefaulProcessData);
		setEscOrEwcAmount(processFour);
	}
	
    public List<LookUp> getDocumentsList() {
        final List<LookUp> documentDetailsList = new ArrayList<>(0);
        setPath(attachmentList.get(0).getAttPath());
        LookUp lookUp = null;
        for (final CFCAttachment temp : attachmentList) {
            lookUp = new LookUp(temp.getAttId(), temp.getAttPath());
            lookUp.setDescLangFirst(temp.getClmDescEngl());
            lookUp.setDescLangSecond(temp.getClmDesc());
            lookUp.setDefaultVal(temp.getAttPath());
            lookUp.setLookUpCode(temp.getAttFname());
            lookUp.setLookUpType(temp.getDmsDocId());
            lookUp.setLookUpParentId(temp.getAttId());            
            lookUp.setOtherField(temp.getMandatory());
            lookUp.setExtraStringField1(temp.getClmRemark());// reject message
            documentDetailsList.add(lookUp);
        }
        fileSize = 0;
        if (!documentDetailsList.isEmpty()) {
            fileSize = documentDetailsList.size();
        }
        return documentDetailsList;
    }
    
    public List<LookUp> getReversedLevelData(String baseLookupCode) { 
    	List<LookUp> levelData = getLevelData(baseLookupCode); 
    	Collections.reverse(levelData); 
    	return levelData; 
    }


	//New Code Added-- For Update Workflow And Update Masters table--Manish Chaurasiya
    public boolean callWorkflow(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO) {
		UserSession session = UserSession.getCurrent();
		Long orgId = session.getOrganisation().getOrgid();
		Employee emp = session.getEmployee();
		WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
		workFlowActionDto.setOrgId(orgId);
		workFlowActionDto.setEmpId(emp.getEmpId());
		return newWaterConnectionService.saveDecisionForEditConsumerDetails(orgId, emp, workFlowActionDto, tbWtCcnStatusQuotaDTO, getCsmrInfo(), MainetConstants.Water.EDIT_CONSUMER_DETAILS_SHORT_CODE);
	}
    
    public String getViewMode() {
        return viewMode;
    }

    public void setViewMode(String viewMode) {
        this.viewMode = viewMode;
    }

    public Long getBuildingcount() {
        return buildingcount;
    }

    public void setBuildingcount(Long buildingcount) {
        this.buildingcount = buildingcount;
    }

    public Map<Long, ProcessFourDTO> getProcessFourMap() {
        return processFourMap;
    }

    public void setProcessFourMap(Map<Long, ProcessFourDTO> processFourMap) {
        this.processFourMap = processFourMap;
    }

    public List<TbWtAdcrComplianceMasterDTO> getComplianceMaster() {
        return complianceMaster;
    }

    public void setComplianceMaster(List<TbWtAdcrComplianceMasterDTO> complianceMaster) {
        this.complianceMaster = complianceMaster;
    }

    public List<TbWtAdcrComplianceDetailDTO> getComplianceDetail() {
        return complianceDetail;
    }

    public void setComplianceDetail(List<TbWtAdcrComplianceDetailDTO> complianceDetail) {
        this.complianceDetail = complianceDetail;
    }

    public int getChargeIndex() {
        return chargeIndex;
    }

    public void setChargeIndex(int chargeIndex) {
        this.chargeIndex = chargeIndex;
    }

    public int fetchChargeIndex() {
        int index = 0;
        for (TbWtPformMasterDto dto : getPformMaster()) {
            if (dto.getConditionCode().equals(MainetConstants.PFORM_CHRG)) {
                break;
            } else {
                index++;
            }
        }
        return index;
    }

    public String getHideFlag() {
        return hideFlag;
    }

    public void setHideFlag(String hideFlag) {
        this.hideFlag = hideFlag;
    }

    public String getProcessLevel() {
        return processLevel;
    }

    public void setProcessLevel(String processLevel) {
        this.processLevel = processLevel;
    }

	public List<String> getRemarkList() {
		return remarkList;
	}

	public void setRemarkList(List<String> remarkList) {
		this.remarkList = remarkList;
	}

	public List<String> getDesgnNameList() {
		return desgnNameList;
	}

	public void setDesgnNameList(List<String> desgnNameList) {
		this.desgnNameList = desgnNameList;
	}

	public TbMeterMas getMeterMas() {
		return meterMas;
	}

	public void setMeterMas(TbMeterMas meterMas) {
		this.meterMas = meterMas;
	}

	public double getTotalRequirementStorage() {
		return totalRequirementStorage;
	}

	public void setTotalRequirementStorage(double totalRequirementStorage) {
		this.totalRequirementStorage = totalRequirementStorage;
	}

	public ApplicantDetailDTO getApplicantDetailDto() {
		return applicantDetailDto;
	}

	public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
		this.applicantDetailDto = applicantDetailDto;
	}

	public List<LookUp> getLocation() {
		return location;
	}

	public void setLocation(List<LookUp> location) {
		this.location = location;
	}

	public PFormDTO getpFormDto() {
		return pFormDto;
	}

	public void setpFormDto(PFormDTO pFormDto) {
		this.pFormDto = pFormDto;
	}

	public List<PFormDTO> getpFormDtoList() {
		return pFormDtoList;
	}

	public void setpFormDtoList(List<PFormDTO> pFormDtoList) {
		this.pFormDtoList = pFormDtoList;
	}

	public String getpFormView() {
		return pFormView;
	}

	public void setpFormView(String pFormView) {
		this.pFormView = pFormView;
	}

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	public String getTaskUrl() {
		return taskUrl;
	}

	public void setTaskUrl(String taskUrl) {
		this.taskUrl = taskUrl;
	}

	public List<CFCAttachment> getAttachmentList() {
		return attachmentList;
	}

	public void setAttachmentList(List<CFCAttachment> attachmentList) {
		this.attachmentList = attachmentList;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public int getFileSize() {
		return fileSize;
	}

	public void setFileSize(int fileSize) {
		this.fileSize = fileSize;
	}

	public void setDocumentsList(List<LookUp> documentsList) {
		this.documentsList = documentsList;
	}

	public Long getOldBinder() {
		return oldBinder;
	}

	public void setOldBinder(Long oldBinder) {
		this.oldBinder = oldBinder;
	}

	public Long getOldFolio() {
		return oldFolio;
	}

	public void setOldFolio(Long oldFolio) {
		this.oldFolio = oldFolio;
	}

	public List<DocumentDetailsVO> getComplianceDocs() {
		return complianceDocs;
	}

	public void setComplianceDocs(List<DocumentDetailsVO> complianceDocs) {
		this.complianceDocs = complianceDocs;
	}

	public String getServiceShrtName() {
		return serviceShrtName;
	}

	public void setServiceShrtName(String serviceShrtName) {
		this.serviceShrtName = serviceShrtName;
	}

	public String getInitiator() {
		return initiator;
	}

	public void setInitiator(String initiator) {
		this.initiator = initiator;
	}

	public TbWtCsmrInfoDTO getCsmrInfoHist() {
		return csmrInfoHist;
	}

	public void setCsmrInfoHist(TbWtCsmrInfoDTO csmrInfoHist) {
		this.csmrInfoHist = csmrInfoHist;
	}

    public String getCompliacnceFlag() {
        return compliacnceFlag;
    }

    public void setCompliacnceFlag(String compliacnceFlag) {
        this.compliacnceFlag = compliacnceFlag;
    }

    public String getIsBillingAddressSame() {
        return isBillingAddressSame;
    }

    public void setIsBillingAddressSame(String isBillingAddressSame) {
        this.isBillingAddressSame = isBillingAddressSame;
    }

    public ComplianceDetailsDto getMainCompDto() {
        return mainCompDto;
    }

    public void setMainCompDto(ComplianceDetailsDto mainCompDto) {
        this.mainCompDto = mainCompDto;
    }

    public List<ComplianceDetailsDto> getProposedUnmeteredConnList() {
        return proposedUnmeteredConnList;
    }

    public void setProposedUnmeteredConnList(List<ComplianceDetailsDto> proposedUnmeteredConnList) {
        this.proposedUnmeteredConnList = proposedUnmeteredConnList;
    }

    public List<ComplianceDetailsDto> getDisConnUnmeteredConnList() {
        return disConnUnmeteredConnList;
    }

    public void setDisConnUnmeteredConnList(List<ComplianceDetailsDto> disConnUnmeteredConnList) {
        this.disConnUnmeteredConnList = disConnUnmeteredConnList;
    }

    public List<ComplianceDetailsDto> getDisConnMeteredConnList() {
        return disConnMeteredConnList;
    }

    public void setDisConnMeteredConnList(List<ComplianceDetailsDto> disConnMeteredConnList) {
        this.disConnMeteredConnList = disConnMeteredConnList;
    }

    public List<ComplianceDetailsDto> getCreatedConnRegiEntryList() {
        return createdConnRegiEntryList;
    }

    public void setCreatedConnRegiEntryList(List<ComplianceDetailsDto> createdConnRegiEntryList) {
        this.createdConnRegiEntryList = createdConnRegiEntryList;
    }

    public List<ComplianceDetailsDto> getCutOffConnRegiEntryList() {
        return cutOffConnRegiEntryList;
    }

    public void setCutOffConnRegiEntryList(List<ComplianceDetailsDto> cutOffConnRegiEntryList) {
        this.cutOffConnRegiEntryList = cutOffConnRegiEntryList;
    }

    public String getComplianceDecision() {
        return complianceDecision;
    }

    public void setComplianceDecision(String complianceDecision) {
        this.complianceDecision = complianceDecision;
    }

    public boolean isApplicableFor270A() {
        return isApplicableFor270A;
    }

    public void setApplicableFor270A(boolean isApplicableFor270A) {
        this.isApplicableFor270A = isApplicableFor270A;
    }

    public Form32DTO getForm32() {
        return form32;
    }

    public void setForm32(Form32DTO form32) {
        this.form32 = form32;
    }

    public List<TbMeterMas> getMeterMasList() {
        return meterMasList;
    }

    public void setMeterMasList(List<TbMeterMas> meterMasList) {
        this.meterMasList = meterMasList;
    }

    public String getForm32Applicable() {
        return form32Applicable;
    }

    public void setForm32Applicable(String form32Applicable) {
        this.form32Applicable = form32Applicable;
    }

	 public TbWtCcnStatusQuotaDTO getTbwtccnstatus() {
        return tbwtccnstatus;
    }

    public void setTbwtccnstatus(TbWtCcnStatusQuotaDTO tbwtccnstatus) {
        this.tbwtccnstatus = tbwtccnstatus;
    }

    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }

	public List<TbWtCsmrInfoDTO> getCsmrInfoList() {
        return csmrInfoList;
    }

    public Map<Long, TbWtCsmrInfoDTO> getCsmrInfoMap() {
        return csmrInfoMap;
    }

    public void setCsmrInfoList(List<TbWtCsmrInfoDTO> csmrInfoList) {
        this.csmrInfoList = csmrInfoList;
    }

    public void setCsmrInfoMap(Map<Long, TbWtCsmrInfoDTO> csmrInfoMap) {
        this.csmrInfoMap = csmrInfoMap;
    }

    public TbWtCsmrInfoDTO getOldCsmrInfo() {
        return oldCsmrInfo;
    }

    public void setOldCsmrInfo(TbWtCsmrInfoDTO oldCsmrInfo) {
        this.oldCsmrInfo = oldCsmrInfo;
    }
   

    public String getCsCcn() {
        return csCcn;
    }

    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }

    public boolean isOldBpmVersion() {
        return isOldBpmVersion;
    }

    public void setOldBpmVersion(boolean isOldBpmVersion) {
        this.isOldBpmVersion = isOldBpmVersion;
    }

    public List<PlumberLicenseRequestDTO> getPlumberList() {
        return plumberList;
    }

    public void setPlumberList(List<PlumberLicenseRequestDTO> plumberList) {
        this.plumberList = plumberList;
    }

    public List<TbWtComplianceRejectionDto> getCompRejectionRemarkDto() {
        return compRejectionRemarkDto;
    }

    public void setCompRejectionRemarkDto(List<TbWtComplianceRejectionDto> compRejectionRemarkDto) {
        this.compRejectionRemarkDto = compRejectionRemarkDto;
    }

    public boolean isNewPForm() {
        return isNewPForm;
    }

    public void setNewPForm(boolean isNewPForm) {
        this.isNewPForm = isNewPForm;
    }

    public boolean isOfflineCcnGenerated() {
        return isOfflineCcnGenerated;
    }

    public void setOfflineCcnGenerated(boolean isOfflineCcnGenerated) {
        this.isOfflineCcnGenerated = isOfflineCcnGenerated;
    }

    public boolean isProcessPrint() {
        return isProcessPrint;
    }

    public void setProcessPrint(boolean isProcessPrint) {
        this.isProcessPrint = isProcessPrint;
    }

    public boolean isFpLetterGenerated() {
        return isFpLetterGenerated;
    }

    public void setFpLetterGenerated(boolean isFpLetterGenerated) {
        this.isFpLetterGenerated = isFpLetterGenerated;
    }

    public String getError() {
        String error = "";
        if (this.getBindingResult() != null && !this.getBindingResult().getAllErrors().isEmpty())
            error = this.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

	public Long getSdAmount() {
		return sdAmount;
	}

	public void setSdAmount(Long sdAmount) {
		this.sdAmount = sdAmount;
	}

	public Double getRateCharge() {
		return rateCharge;
	}

	public void setRateCharge(Double rateCharge) {
		this.rateCharge = rateCharge;
	}

	public String getDsgshortname() {
		return dsgshortname;
	}

	public void setDsgshortname(String dsgshortname) {
		this.dsgshortname = dsgshortname;
	}

	public ServiceMaster getServiceMaster() {
		return serviceMaster;
	}

	public void setServiceMaster(ServiceMaster serviceMaster) {
		this.serviceMaster = serviceMaster;
	}
	
    
}
