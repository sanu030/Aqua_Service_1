package com.abm.mainet.water.ui.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Designation;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.BillRejectedDto;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillDataDTO;
import com.abm.mainet.water.dto.WaterBillGenErrorDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.service.WaterBillAmendmentService;
import com.abm.mainet.water.ui.validator.MeterReadingProceedValidator;

@Primary @Component
@Scope("session")
public class WaterBillApprovalModel extends AbstractFormModel {

	private static Logger LOGGER = Logger.getLogger(WaterBillApprovalModel.class);
    private static final long serialVersionUID = -3715895870083759480L;
    
    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    private List<WtMeterReadingDetDTO> readingList = null;

    private WtMeterReadingDetDTO dto = null;

    private WtMeterReadingDetDTO correctionDto = null;

    private BillRejectedDto rejectedDto = null;

    private String remark;

    private List<LookUp> designationLookup = new ArrayList<>(0);

    private String forwardTo;

    private Map<Long, WaterBillGenErrorDTO> errorListMap = new HashMap<>(0);

    private Map<Long, WaterBillDataDTO> bills = new HashMap<>();

    private List<WtMeterReadingDetDTO> entityList = null;

    private Map<Long, WtMeterReadingDetDTO> familyBill = null;

    private String changeCycle;

    private String showSubmit;
    private List<Long> ccnList = null;

    private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();

    private TbWtCsmrInfoEntity familyConnection;

    private List<TbWtCsmrInfoEntity> familyConnectionList;

    private Map<Long, WtMeterReadingDetDTO> entityListFamily = new HashMap<>(0);

    private List<WtMeterReadingDetDTO> meterList = null;

    @Autowired
    private TbMrdataService tbmeterService;

    @Autowired
    private BillMasterService billMasterService;

    @Autowired
    private WaterBillAmendmentService iWaterBillAmendmentService;
    
    @Autowired
	private HelpDeskService helpDeskService;

	@Autowired
	private BRMSCommonService brmsCommonService;

	@Autowired
	private TbWtBillMasService tbWtBillMasService;
    
    private Double rateCharge;
    
    private  Integer approvalCount;
    
    private List<Long> binderList = null;
    
    private Long binderNo = null;
    
    private List<String> wardList = null;
    
    private String wardName = null;
    

    public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public List<String> getWardList() {
		return wardList;
	}

	public void setWardList(List<String> wardList) {
		this.wardList = wardList;
	}

	public Long getBinderNo() {
		return binderNo;
	}

	public void setBinderNo(Long binderNo) {
		this.binderNo = binderNo;
	}

	public List<Long> getBinderList() {
		return binderList;
	}

	public void setBinderList(List<Long> binderList) {
		this.binderList = binderList;
	}

	public Integer getApprovalCount() {
		return approvalCount;
	}

	public void setApprovalCount(Integer approvalCount) {
		this.approvalCount = approvalCount;
	}

	public Double getRateCharge() {
		return rateCharge;
	}

	public void setRateCharge(Double rateCharge) {
		this.rateCharge = rateCharge;
	}

	public List<WtMeterReadingDetDTO> getReadingList() {
        return readingList;
    }

    public void setReadingList(List<WtMeterReadingDetDTO> readingList) {
        this.readingList = readingList;
    }

    public boolean saveForm(String flag) {
        Designation designation = UserSession.getCurrent().getEmployee().getDesignation();
        int count = billMasterService.saveBillApproval(getReadingList(), flag, getDto(), getRemark(), getForwardTo(),
                designation.getDsgshortname(), designation.getDsgid(),UserSession.getCurrent().getEmployee().getEmpId());
        if (count == 0) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.approval.select.one"));
            return false;
        }
        if (MainetConstants.FlagY.equals(flag)) {
            getReadingList().stream().filter(dto -> MainetConstants.Y_FLAG.equals(dto.getSelectedFlag())).forEach(dto->newWaterConnectionService.sendDataToMyBMCAPP(dto.getCsCcn(), MainetConstants.FlagU)); 
            setSuccessMessage(ApplicationSession.getInstance().getMessage("water.approval.done"));
        } else if (MainetConstants.FlagR.equals(flag)) {
            setSuccessMessage(ApplicationSession.getInstance().getMessage("water.rejection.done"));
        } else if (MainetConstants.FlagF.equals(flag)) {
            if (MainetConstants.Bill_Approval_Action.REMARK.equals(getDto().getActionFlag())) {
                setSuccessMessage(ApplicationSession.getInstance().getMessage("water.reject.remark.done"));
            } else {
                setSuccessMessage(ApplicationSession.getInstance().getMessage("water.forwarded.done"));
            }
        }
        return true;
    }

    public WtMeterReadingDetDTO getDto() {
        return dto;
    }

    public void setDto(WtMeterReadingDetDTO dto) {
        this.dto = dto;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public List<LookUp> getDesignationLookup() {
        return designationLookup;
    }

    public void setDesignationLookup(List<LookUp> designationLookup) {
        this.designationLookup = designationLookup;
    }

    public String getForwardTo() {
        return forwardTo;
    }

    public void setForwardTo(String forwardTo) {
        this.forwardTo = forwardTo;
    }

    public WtMeterReadingDetDTO getCorrectionDto() {
        return correctionDto;
    }

    public void setCorrectionDto(WtMeterReadingDetDTO correctionDto) {
        this.correctionDto = correctionDto;
    }

    public Map<Long, WaterBillGenErrorDTO> getErrorListMap() {
        return errorListMap;
    }

    public void setErrorListMap(Map<Long, WaterBillGenErrorDTO> errorListMap) {
        this.errorListMap = errorListMap;
    }

    public Map<Long, WaterBillDataDTO> getBills() {
        return bills;
    }

    public void setBills(Map<Long, WaterBillDataDTO> bills) {
        this.bills = bills;
    }

    public List<WtMeterReadingDetDTO> getEntityList() {
        return entityList;
    }

    public void setEntityList(List<WtMeterReadingDetDTO> entityList) {
        this.entityList = entityList;
    }

    public boolean validateProceedCriteria() {
        boolean result = true;
        final WtMeterReadingDetDTO entity = getDto();
        validateBean(entity,
                MeterReadingProceedValidator.class);

        if (hasValidationErrors()) {
            result = false;
        }
        return result;
    }

    public boolean proceed() throws CloneNotSupportedException {
        final List<Long> csIdn = new ArrayList<>();
        csIdn.add(getDto().getCmrCcnId());
        Organisation organisation = UserSession.getCurrent().getOrganisation();
        if (!MainetConstants.FlagY.equals(getShowSubmit())) {
            setErrorListMap(new HashMap<>());
            this.setBills(new HashMap<>(0));
            Boolean meterStatus = tbmeterService.statusValidation(getEntityList());
            if (meterStatus) {
                addValidationError(ApplicationSession.getInstance().getMessage("water.staus.validation"));
            }
            if (getDto().getCpdMetStatus() == null || getDto().getCpdMetStatus() <= 0l) {
                addValidationError(getAppSession().getMessage("meter.select.status"));
                return false;
            }
            final String nomStatus = CommonMasterUtility.getNonHierarchicalLookUpObject(getDto().getCpdMetStatus(), organisation)
                    .getLookUpCode();
            final String cofStatus = CommonMasterUtility.getNonHierarchicalLookUpObject(getDto().getCpdMetStatus(), organisation)
                    .getLookUpCode();
            if (getDto().getCmrLstReadingDate() == null) {
                addValidationError(ApplicationSession
                        .getInstance().getMessage(
                                "water.meterReading.readDate"));
            } else if (!nomStatus.equals(MainetConstants.NOM) && !cofStatus.equals(MainetConstants.COF)) {

                Integer noOfDaysResult = tbmeterService.calculateNofDays(getEntityList(), getDto().getCmrLstReadingDate());
                getDto().setValidationForNoOfDays(Long.valueOf(noOfDaysResult));
                validateProceedCriteria();
            }

            if (getDto().getCmrLstRdg() == null) {
                addValidationError(getAppSession().getMessage("meter.atlest.one"));
            }

            if (hasValidationErrors()) {
                return false;
            }

            tbmeterService.saveWaterMeterReadingData(
                    getEntityList(), getDto().getCmrLstReadingDate(),
                    UserSession.getCurrent().getOrganisation(), null, getChangeCycle(),
                    UserSession.getCurrent().getEmployee().getEmpId(), csIdn, MainetConstants.FlagN, errorListMap, getBills(),
                    getFamilyConnection(), getEntityListFamily(), true);
            if (errorListMap != null && !errorListMap.isEmpty()) {
                for (Map.Entry<Long, WaterBillGenErrorDTO> entry : errorListMap.entrySet()) {
                    WaterBillGenErrorDTO errorDTO = entry.getValue();
                    addValidationError(errorDTO.getErrMsg());
                }
                return false;
            }
            return true;
        } else {
            tbmeterService.saveWaterMeterReadingData(
                    getEntityList(), getDto().getCmrLstReadingDate(),
                    UserSession.getCurrent().getOrganisation(), null, getChangeCycle(),
                    UserSession.getCurrent().getEmployee().getEmpId(), csIdn, MainetConstants.FlagY, errorListMap, getBills(),
                    getFamilyConnection(), getEntityListFamily(), true);
            final List<String> ccnList = getEntityList().parallelStream().filter(waterMeter -> waterMeter.getMtrRead() != null)
                    .map(WtMeterReadingDetDTO::getCsCcn).collect(Collectors.toList());
            if(ccnList!=null && !ccnList.isEmpty()) {
                ccnList.forEach(ccn->newWaterConnectionService.sendDataToMyBMCAPP(ccn, MainetConstants.FlagU));            
            }
            setSuccessMessage(getAppSession().getMessage(
                    "water.meterReading.readSucess"));
            return true;
        }
    }

    public boolean getmeterRecords() {
        WtMeterReadingDetDTO readingDto = new WtMeterReadingDetDTO();
        readingDto.setCmrCcnId(getCsmrInfo().getCsIdn());
        final List<WtMeterReadingDetDTO> dto = tbmeterService.findmeterReadingForApproval(readingDto,
                UserSession.getCurrent().getOrganisation());

        setMeterList(dto);
        if ((dto != null) && !dto.isEmpty()) {
            return true;
        } else

            return false;

    }

    public String getChangeCycle() {
        return changeCycle;
    }

    public void setChangeCycle(String changeCycle) {
        this.changeCycle = changeCycle;
    }

    public String getShowSubmit() {
        return showSubmit;
    }

    public void setShowSubmit(String showSubmit) {
        this.showSubmit = showSubmit;
    }

    public TbWtCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }

    public List<WtMeterReadingDetDTO> getMeterList() {
        return meterList;
    }

    public void setMeterList(List<WtMeterReadingDetDTO> meterList) {
        this.meterList = meterList;
    }

    public BillRejectedDto getRejectedDto() {
        return rejectedDto;
    }

    public void setRejectedDto(BillRejectedDto rejectedDto) {
        this.rejectedDto = rejectedDto;
    }

    public TbWtCsmrInfoEntity getFamilyConnection() {
        return familyConnection;
    }

    public void setFamilyConnection(TbWtCsmrInfoEntity familyConnection) {
        this.familyConnection = familyConnection;
    }

    public Map<Long, WtMeterReadingDetDTO> getEntityListFamily() {
        return entityListFamily;
    }

    public void setEntityListFamily(Map<Long, WtMeterReadingDetDTO> entityListFamily) {
        this.entityListFamily = entityListFamily;
    }

    public void setChildConnectionDataForFamily(WtMeterReadingDetDTO dto) {
        List<Long> csidn = new ArrayList<>(0);
        List<TbWtCsmrInfoEntity> entity = iWaterBillAmendmentService.getFamilyConnectionList(dto.getCmrCcnId(),
                csidn, UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
        setFamilyConnection(entity.get(0));
        Map<Long, WtMeterReadingDetDTO> readingMap = tbmeterService
                .fetchReadingDetailsForCycleYear(dto, csidn, UserSession.getCurrent().getOrganisation());
        if (readingMap != null) {
            getEntityListFamily().putAll(readingMap);
            fetchMeterReadingData(entity.get(0), getEntityListFamily());
        }
    }

    public void fetchMeterReadingData(TbWtCsmrInfoEntity p, Map<Long, WtMeterReadingDetDTO> reading) {
        if (reading != null && reading.containsKey(p.getCsIdn())) {
            reading.get(p.getCsIdn()).setFolio(p.getCsCodDwzId3());
            reading.get(p.getCsIdn()).setCsCcnStatus(p.getCsCcnStatus());
        }
        p.getParentList().forEach(child -> {
            fetchMeterReadingData(child, reading);
        });

    }

    public List<TbWtCsmrInfoEntity> getFamilyConnectionList() {
        return familyConnectionList;
    }

    public void setFamilyConnectionList(List<TbWtCsmrInfoEntity> familyConnectionList) {
        this.familyConnectionList = familyConnectionList;
    }

    public List<Long> getCcnList() {
        return ccnList;
    }

    public void setCcnList(List<Long> ccnList) {
        this.ccnList = ccnList;
    }

    public Map<Long, WtMeterReadingDetDTO> getFamilyBill() {
        return familyBill;
    }

    public void setFamilyBill(Map<Long, WtMeterReadingDetDTO> familyBill) {
        this.familyBill = familyBill;
    }
    public void calculateRateCharge(final long orgId,final String csCCn) {
		LOGGER.info("===Start=== calculateRateCharge() Method: ");
		Double rate = null;
		TbWtCsmrInfoDTO waterDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId, csCCn);
		this.getCsmrInfo().setRateCode(waterDTO.getRateCode());
		this.getCsmrInfo().setCsName(waterDTO.getCsName() +" "+waterDTO.getCsMname() +" "+ waterDTO.getCsLname());
		Organisation org = new Organisation();
		 if (waterDTO.getCsTrmGroup1() != null) {
	        	this.getCsmrInfo().setCcnCategoryDesc(
						CommonMasterUtility.getHierarchicalLookUp(waterDTO.getCsTrmGroup1(), org).getLookUpDesc());
			}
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
		//csGisRef variable used because i need to set actual meter size and meter size in csmrInfo
		if (StringUtils.isNotEmpty(waterDTO.getCsGisRef())) { 
			rateMaster.setMeterSize(Long.valueOf(waterDTO.getCsGisRef()));
		}
		if (waterDTO.getCsCcnSize() != null && waterDTO.getCsCcnSize() > 0) {
			rateMaster.setConnectionSize(Long.valueOf(CommonMasterUtility
					.getNonHierarchicalLookUpObject(waterDTO.getCsCcnSize(), orgnisation).getLookUpCode()));

		}
		if (waterDTO.getCsTrmGroup1() != null && waterDTO.getCsTrmGroup1() > 0) {
			final String usage1 = CommonMasterUtility.getHierarchicalLookUp(waterDTO.getCsTrmGroup1(), orgnisation)
					.getDescLangFirst();
			rateMaster.setUsageSubtype1(usage1);
		}
		if (waterDTO.getCsTrmGroup2() != null && waterDTO.getCsTrmGroup2() > 0) {
			final String usage2 = CommonMasterUtility.getHierarchicalLookUp(waterDTO.getCsTrmGroup2(), orgnisation)
					.getDescLangFirst();
			rateMaster.setUsageSubtype2(usage2);
		}
		if (waterDTO.getCsTrmGroup3() != null && waterDTO.getCsTrmGroup3() > 0) {
			final String usage3 = CommonMasterUtility.getHierarchicalLookUp(waterDTO.getCsTrmGroup3(), orgnisation)
					.getDescLangFirst();
			rateMaster.setUsageSubtype3(usage3);
		}
		if (waterDTO.getCsTrmGroup4() != null && waterDTO.getCsTrmGroup4() > 0) {
			final String usage4 = CommonMasterUtility.getHierarchicalLookUp(waterDTO.getCsTrmGroup4(), orgnisation)
					.getDescLangFirst();
			rateMaster.setUsageSubtype4(usage4);
		}
		if (waterDTO.getCsTrmGroup5() != null && waterDTO.getCsTrmGroup5() > 0) {
			final String usage5 = CommonMasterUtility.getHierarchicalLookUp(waterDTO.getCsTrmGroup5(), orgnisation)
					.getDescLangFirst();
			rateMaster.setUsageSubtype5(usage5);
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
		if (waterDTO.getCsRateCode() != null) {
			rateMaster.setRateCode(waterDTO.getCsRateCode().toString());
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

}
