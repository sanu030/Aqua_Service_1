package com.abm.mainet.water.ui.model;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.DepositRegisterReportDTO;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.MeterReadingDTO;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtOldBillReceiptDTO;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.ui.controller.HelpDeskController;

@Primary @Component
@Scope("session")
public class HelpDeskModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 4287617823962703965L;
	
	private static Logger LOGGER = Logger.getLogger(HelpDeskModel.class);

	@Autowired
	private HelpDeskService helpDeskService;

	@Autowired
	private BRMSCommonService brmsCommonService;

	@Autowired
	private TbWtBillMasService tbWtBillMasService;

	private TbWtCsmrInfoDTO csmrInfoDTO = new TbWtCsmrInfoDTO();

	private List<TbWtCsmrInfoDTO> csmrInfo;
	private TbWtCsmrInfoEntity tbWtCsmrInfoEntity;
	private List<TbWtCsmrInfoEntity> familtyConnectionList;
	private TbWtCsmrAddDTO tbWtCsmrAddDTO = new TbWtCsmrAddDTO();
	private TbWtCsmrInfoDTO familyConnectionDTO = new TbWtCsmrInfoDTO();
	private String saveMode;
	private String flag;
	private MeterDetailsEntryDTO meterDetailsEntryDTO = new MeterDetailsEntryDTO();
	private List<MeterReadingDTO> meterReadingDTO;
	private Map<Long, String> financeMap;
	private Map<Long, String> billCycle;
	private List<TbBillMas> tbBillMas;
	private List<TbBillMas> adjustment;
	private List<RefundAndAdjustmentDTO> refundDTO;
	private List<TbServiceReceiptMasBean> tbServiceReceiptMasBean;
	private Map<String, List<TbWtCsmrInfoDTO>> familyConnectionMap;
	private Map<String, Map<String, TbWtCsmrInfoDTO>> familyConnMap;
	private List<TbWtPriorbillDTO> tbWtPriorbillDTO;
	private List<TbWtOldBillReceiptDTO> tbWtOldBillReceiptDTO;
	private RefundAndAdjustmentDTO refundAndAdjustmentDTO;
	private RefundAndAdjustmentDTO adjustmentDto;
	private BigDecimal totalOutstandingAmount;
	private Date cutOffDate;
	private String cutStatus;
	private String cutReason;
	private Long cutOffReading;
	private BigDecimal totalOutstandingForPriorAmount;

	private BigDecimal excessAmount;
	private BigDecimal securityDeposit;
	private BigDecimal tempDeposit;
	private String securityDepositGlCode;
	private String tempDepositGlCode;
	private String excPaymentGlCode;
	private String securityDepositDesc;
	private String excPaymentDesc;
	private String tempDepositGlDesc;
	private Double rateCharge;
	private List<TbBillMas> tbUnpaidBillMas;
	private List<DepositRegisterReportDTO> depositRegisterReportDTO;
	private List<TbWtCsmrInfoDTO> conInfoByName = new ArrayList<>(0);
	private String consumerNameSerachFlag;
	private String connAndCsNameFlag;
	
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

	public String getSaveMode() {
		return saveMode;
	}

	public void setSaveMode(String saveMode) {
		this.saveMode = saveMode;
	}

	public TbWtCsmrInfoDTO getCsmrInfoDTO() {
		return csmrInfoDTO;
	}

	public void setCsmrInfoDTO(TbWtCsmrInfoDTO csmrInfoDTO) {
		this.csmrInfoDTO = csmrInfoDTO;
	}

	public TbWtCsmrAddDTO getTbWtCsmrAddDTO() {
		return tbWtCsmrAddDTO;
	}

	public void setTbWtCsmrAddDTO(TbWtCsmrAddDTO tbWtCsmrAddDTO) {
		this.tbWtCsmrAddDTO = tbWtCsmrAddDTO;
	}

	public MeterDetailsEntryDTO getMeterDetailsEntryDTO() {
		return meterDetailsEntryDTO;
	}

	public void setMeterDetailsEntryDTO(MeterDetailsEntryDTO meterDetailsEntryDTO) {
		this.meterDetailsEntryDTO = meterDetailsEntryDTO;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public List<MeterReadingDTO> getMeterReadingDTO() {
		return meterReadingDTO;
	}

	public void setMeterReadingDTO(List<MeterReadingDTO> meterReadingDTO) {
		this.meterReadingDTO = meterReadingDTO;
	}

	public Map<Long, String> getFinanceMap() {
		return financeMap;
	}

	public void setFinanceMap(Map<Long, String> financeMap) {
		this.financeMap = financeMap;
	}

	public Map<Long, String> getBillCycle() {
		return billCycle;
	}

	public void setBillCycle(Map<Long, String> billCycle) {
		this.billCycle = billCycle;
	}

	public List<TbBillMas> getTbBillMas() {
		return tbBillMas;
	}

	public void setTbBillMas(List<TbBillMas> tbBillMas) {
		this.tbBillMas = tbBillMas;
	}

	public List<TbServiceReceiptMasBean> getTbServiceReceiptMasBean() {
		return tbServiceReceiptMasBean;
	}

	public void setTbServiceReceiptMasBean(List<TbServiceReceiptMasBean> tbServiceReceiptMasBean) {
		this.tbServiceReceiptMasBean = tbServiceReceiptMasBean;
	}

	public List<TbWtCsmrInfoDTO> getCsmrInfo() {
		return csmrInfo;
	}

	public void setCsmrInfo(List<TbWtCsmrInfoDTO> csmrInfo) {
		this.csmrInfo = csmrInfo;
	}

	public Map<String, List<TbWtCsmrInfoDTO>> getFamilyConnectionMap() {
		return familyConnectionMap;
	}

	public void setFamilyConnectionMap(Map<String, List<TbWtCsmrInfoDTO>> familyConnectionMap) {
		this.familyConnectionMap = familyConnectionMap;
	}

	public Map<String, Map<String, TbWtCsmrInfoDTO>> getFamilyConnMap() {
		return familyConnMap;
	}

	public void setFamilyConnMap(Map<String, Map<String, TbWtCsmrInfoDTO>> familyConnMap) {
		this.familyConnMap = familyConnMap;
	}

	public TbWtCsmrInfoEntity getTbWtCsmrInfoEntity() {
		return tbWtCsmrInfoEntity;
	}

	public void setTbWtCsmrInfoEntity(TbWtCsmrInfoEntity tbWtCsmrInfoEntity) {
		this.tbWtCsmrInfoEntity = tbWtCsmrInfoEntity;
	}

	public List<TbWtCsmrInfoEntity> getFamiltyConnectionList() {
		return familtyConnectionList;
	}

	public void setFamiltyConnectionList(List<TbWtCsmrInfoEntity> familtyConnectionList) {
		this.familtyConnectionList = familtyConnectionList;
	}

	public TbWtCsmrInfoDTO getFamilyConnectionDTO() {
		return familyConnectionDTO;
	}

	public void setFamilyConnectionDTO(TbWtCsmrInfoDTO familyConnectionDTO) {
		this.familyConnectionDTO = familyConnectionDTO;
	}

	public BigDecimal getTotalOutstandingAmount() {
		return totalOutstandingAmount;
	}

	public void setTotalOutstandingAmount(BigDecimal totalOutstandingAmount) {
		this.totalOutstandingAmount = totalOutstandingAmount;
	}

	public Date getCutOffDate() {
		return cutOffDate;
	}

	public void setCutOffDate(Date cutOffDate) {
		this.cutOffDate = cutOffDate;
	}

	public String getCutStatus() {
		return cutStatus;
	}

	public void setCutStatus(String cutStatus) {
		this.cutStatus = cutStatus;
	}

	public String getCutReason() {
		return cutReason;
	}

	public void setCutReason(String cutReason) {
		this.cutReason = cutReason;
	}

	public List<TbWtPriorbillDTO> getTbWtPriorbillDTO() {
		return tbWtPriorbillDTO;
	}

	public void setTbWtPriorbillDTO(List<TbWtPriorbillDTO> tbWtPriorbillDTO) {
		this.tbWtPriorbillDTO = tbWtPriorbillDTO;
	}

	public BigDecimal getTotalOutstandingForPriorAmount() {
		return totalOutstandingForPriorAmount;
	}

	public void setTotalOutstandingForPriorAmount(BigDecimal totalOutstandingForPriorAmount) {
		this.totalOutstandingForPriorAmount = totalOutstandingForPriorAmount;
	}

	public List<TbWtOldBillReceiptDTO> getTbWtOldBillReceiptDTO() {
		return tbWtOldBillReceiptDTO;
	}

	public void setTbWtOldBillReceiptDTO(List<TbWtOldBillReceiptDTO> tbWtOldBillReceiptDTO) {
		this.tbWtOldBillReceiptDTO = tbWtOldBillReceiptDTO;
	}

	public List<TbBillMas> getAdjustment() {
		return adjustment;
	}

	public void setAdjustment(List<TbBillMas> adjustment) {
		this.adjustment = adjustment;
	}

	public BigDecimal getExcessAmount() {
		return excessAmount;
	}

	public void setExcessAmount(BigDecimal excessAmount) {
		this.excessAmount = excessAmount;
	}

	public BigDecimal getSecurityDeposit() {
		return securityDeposit;
	}

	public void setSecurityDeposit(BigDecimal securityDeposit) {
		this.securityDeposit = securityDeposit;
	}

	public BigDecimal getTempDeposit() {
		return tempDeposit;
	}

	public void setTempDeposit(BigDecimal tempDeposit) {
		this.tempDeposit = tempDeposit;
	}

	public String getSecurityDepositGlCode() {
		return securityDepositGlCode;
	}

	public void setSecurityDepositGlCode(String securityDepositGlCode) {
		this.securityDepositGlCode = securityDepositGlCode;
	}

	public String getTempDepositGlCode() {
		return tempDepositGlCode;
	}

	public void setTempDepositGlCode(String tempDepositGlCode) {
		this.tempDepositGlCode = tempDepositGlCode;
	}

	public String getSecurityDepositDesc() {
		return securityDepositDesc;
	}

	public void setSecurityDepositDesc(String securityDepositDesc) {
		this.securityDepositDesc = securityDepositDesc;
	}

	public String getTempDepositGlDesc() {
		return tempDepositGlDesc;
	}

	public void setTempDepositGlDesc(String tempDepositGlDesc) {
		this.tempDepositGlDesc = tempDepositGlDesc;
	}

	public Double getRateCharge() {
		return rateCharge;
	}

	public void setRateCharge(Double rateCharge) {
		this.rateCharge = rateCharge;
	}

	public Long getCutOffReading() {
		return cutOffReading;
	}

	public void setCutOffReading(Long cutOffReading) {
		this.cutOffReading = cutOffReading;
	}

	public String getExcPaymentGlCode() {
		return excPaymentGlCode;
	}

	public void setExcPaymentGlCode(String excPaymentGlCode) {
		this.excPaymentGlCode = excPaymentGlCode;
	}

	public String getExcPaymentDesc() {
		return excPaymentDesc;
	}

	public void setExcPaymentDesc(String excPaymentDesc) {
		this.excPaymentDesc = excPaymentDesc;
	}

	public RefundAndAdjustmentDTO getRefundAndAdjustmentDTO() {
		return refundAndAdjustmentDTO;
	}

	public void setRefundAndAdjustmentDTO(RefundAndAdjustmentDTO refundAndAdjustmentDTO) {
		this.refundAndAdjustmentDTO = refundAndAdjustmentDTO;
	}

	public List<RefundAndAdjustmentDTO> getRefundDTO() {
		return refundDTO;
	}

	public void setRefundDTO(List<RefundAndAdjustmentDTO> refundDTO) {
		this.refundDTO = refundDTO;
	}

	public RefundAndAdjustmentDTO getAdjustmentDto() {
		return adjustmentDto;
	}

	public void setAdjustmentDto(RefundAndAdjustmentDTO adjustmentDto) {
		this.adjustmentDto = adjustmentDto;
	}

	public List<TbBillMas> getTbUnpaidBillMas() {
		return tbUnpaidBillMas;
	}

	public void setTbUnpaidBillMas(List<TbBillMas> tbUnpaidBillMas) {
		this.tbUnpaidBillMas = tbUnpaidBillMas;
	}

	public List<DepositRegisterReportDTO> getDepositRegisterReportDTO() {
		return depositRegisterReportDTO;
	}

	public void setDepositRegisterReportDTO(List<DepositRegisterReportDTO> depositRegisterReportDTO) {
		this.depositRegisterReportDTO = depositRegisterReportDTO;
	}

	public List<TbWtCsmrInfoDTO> getConInfoByName() {
		return conInfoByName;
	}

	public void setConInfoByName(List<TbWtCsmrInfoDTO> conInfoByName) {
		this.conInfoByName = conInfoByName;
	}

	public String getConsumerNameSerachFlag() {
		return consumerNameSerachFlag;
	}

	public void setConsumerNameSerachFlag(String consumerNameSerachFlag) {
		this.consumerNameSerachFlag = consumerNameSerachFlag;
	}

	public String getConnAndCsNameFlag() {
		return connAndCsNameFlag;
	}

	public void setConnAndCsNameFlag(String connAndCsNameFlag) {
		this.connAndCsNameFlag = connAndCsNameFlag;
	}

}
