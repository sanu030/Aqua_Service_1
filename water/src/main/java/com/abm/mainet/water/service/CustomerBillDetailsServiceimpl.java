package com.abm.mainet.water.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.jws.WebService;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.QueryParam;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.rest.dto.CustomerBillingDataDto;
import com.abm.mainet.water.ui.model.HelpDeskModel;

import io.swagger.annotations.Api;

@Primary
@Service
@WebService(endpointInterface = "com.abm.mainet.water.service.CustomerBillDetailsService")
@Api(value = "/customerbilldetailsservice")
@Path("/customerbilldetailsservice")
public class CustomerBillDetailsServiceimpl implements CustomerBillDetailsService{

	@Autowired
	private NewWaterRepository waterRepository;
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;
	
	@Autowired
	private HelpDeskService helpDeskService;

	@Autowired
	private BRMSCommonService brmsCommonService;

	@Autowired
	private TbWtBillMasService tbWtBillMasService;
	
	@Resource
	private WaterServiceMapper waterServiceMapper;
	
	private static final Logger LOGGER = Logger.getLogger(CustomerBillDetailsServiceimpl.class);
	
	@Override
	@Transactional(readOnly = true)
	@GET
	@Path("/getCustomerBillDetailsServiceByLocId")
	public List<CustomerBillingDataDto> fetchCustomerBillDetails(
			@QueryParam("fromDate") String fromDate,@QueryParam("toDate") String toDate) {
		
		Integer noOfRecords=100;
		/*if(pageIndex == 1) {
			// do nothing!
		} else {			
			pageIndex= (pageIndex-1)*noOfRecords+1;  
		}
		Integer srNO=pageIndex;*/
		Integer srNO=1;
		String pattern = "yyyy-MM-dd";
		Date fromDate1=Utility.stringToDate(fromDate,pattern);
		Date toDate1=Utility.stringToDate(toDate,pattern);
		List<CustomerBillingDataDto> custBillsDto= new ArrayList<CustomerBillingDataDto>();
		List<TbWtCsmrInfoEntity> csmrInfos = waterRepository.getccnDataFromCsmrInfoByLocId( fromDate1, toDate1);
		Organisation org = new Organisation();
		
		for(TbWtCsmrInfoEntity csmrInfo:csmrInfos) {
			org.setOrgid(csmrInfo.getOrgId());
			CustomerBillingDataDto custBillDto=new CustomerBillingDataDto();
		//String ward = helpDeskRepository.fetchLocNameByLocId(csmrInfo.getLocId());
		//TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfo.getCsMeterId(), csmrInfo.getOrgId());
		
		TbWaterCutOffEntity tbWaterCutOffEntity = helpDeskRepository.getMeterCutOffDetailsByMeterId(csmrInfo.getCsMeterId(), csmrInfo.getOrgId());
		if (tbWaterCutOffEntity != null) {
			custBillDto.setCutOffDate(Utility.dateToString(tbWaterCutOffEntity.getCutCutoffDate()));
		}
		TbWtCsmrInfoDTO csmrDTO = new TbWtCsmrInfoDTO();
		BeanUtils.copyProperties(csmrInfo, csmrDTO);
		
		//custBillDto.setRateCharge(calculateRateCharge(csmrDTO));
		TbWtCsmrInfoDTO csmrInfoDTO = fetchConsumerDetailsByConnNo(csmrInfo.getOrgId(), csmrInfo.getCsCcn());
		custBillDto.setRateCharge(calculateRateCharge(csmrInfoDTO));
		custBillDto.setSrNo(srNO++);
		custBillDto.setWard(csmrInfoDTO.getLocName());
		if (csmrInfo.getCsBillScheduleId() != null) {
			String billFrequecy = CommonMasterUtility
					.getNonHierarchicalLookUpObject(csmrInfo.getCsBillScheduleId(), org).getLookUpCode();
			custBillDto.setFrequency(billFrequecy);
		}
		if (csmrInfo.getCsTrmGroup1() != null) {
			custBillDto.setCcnCategoryDesc(
					CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsTrmGroup1(), org).getLookUpCode());
		}
		
		if (csmrInfo.getCsRateCode() != null) {
			custBillDto.setRateCode(csmrInfo.getCsRateCode().toString());
		}
		custBillDto.setCsCodDwzId1(csmrInfo.getCsCodDwzId1());
		custBillDto.setCsCodDwzId2(csmrInfo.getCsCodDwzId2());
		custBillDto.setCsCodDwzId3(csmrInfo.getCsCodDwzId3());
		custBillDto.setCsCcn(csmrInfo.getCsCcn());
		custBillDto.setCsIdn(csmrInfo.getCsIdn());
		custBillDto.setCsCcnStatus(csmrInfo.getCsCcnStatus());
		custBillDto.setCsName(csmrInfo.getCsName()+" "+csmrInfo.getCsMname()+" "+csmrInfo.getCsLname());
		custBillDto.setGroupCode(csmrInfo.getGroupCode());
		custBillDto.setCsEsWaterReq(Double.valueOf(csmrInfo.getCsEsWaterReq().doubleValue()));
		custBillDto.setNoOfFlats(csmrInfo.getNoOfFlats());
		custBillDto.setGroupCode(csmrInfo.getGroupCode());
		custBillDto.setPmPropNo(csmrInfo.getPmPropNo());
		custBillDto.setCcnMobileNo(csmrInfo.getAddress().getCsPhoneNo());
		custBillDto.setCcnEmailId(csmrInfo.getAddress().getCsEmailId());
		custBillDto.setSlumNonSlum(csmrInfo.getSlumNonSlum());
		if (csmrInfo.getGroupCategory() != null) {
			String groupCategory = CommonMasterUtility
					.getNonHierarchicalLookUpObject(csmrInfo.getGroupCategory(), org).getLookUpCode();
			custBillDto.setGroupsCategory(groupCategory);
		}
		BigDecimal outstanding = helpDeskService.getTotalOutstadingAgainstConNumber(csmrInfo.getOrgId(),
				csmrInfo.getCsIdn());
		if(outstanding != null) {
			custBillDto.setTotalOutstandingAmount(outstanding);
		}
		if (csmrInfoDTO != null) {
			if (csmrInfoDTO.getMeterNo()!= null) {
				custBillDto.setMeterNo(csmrInfoDTO.getMeterNo());
			}
			if (csmrInfoDTO.getCsGisRef() != null) {
				/*String meterSize = CommonMasterUtility
						.getNonHierarchicalLookUpObject(mtrDetails.getMmMeterSizeId(), org).getLookUpCode();*/
				custBillDto.setCsGisRef(csmrInfoDTO.getCsGisRef());
			}
			if (csmrInfoDTO.getMmOwnerShip() != null) {
				/*String ownership = CommonMasterUtility
						.getNonHierarchicalLookUpObject(mtrDetails.getMmOwnership(), org).getLookUpCode();*/
				custBillDto.setMmOwnerShip(csmrInfoDTO.getMmOwnerShip());
			}
			
		}
		
		if (csmrInfo.getAddress().getCsPostalAddressLine1() != null
				&& !csmrInfo.getAddress().getCsPostalAddressLine1().isEmpty()) {
			custBillDto.setAddressStr(csmrInfo.getAddress().getCsPostalAddressLine1());
		}
		if (csmrInfo.getAddress().getCsPostalAddressLine2() != null
				&& !csmrInfo.getAddress().getCsPostalAddressLine2().isEmpty()) {
			custBillDto.setAddressStr(custBillDto.getAddressStr()+""+csmrInfo.getAddress().getCsPostalAddressLine2());
		}
		if (csmrInfo.getAddress().getCsPostalAddressLine3() != null
				&& !csmrInfo.getAddress().getCsPostalAddressLine3().isEmpty()) {
			custBillDto.setAddressStr(custBillDto.getAddressStr()+""+csmrInfo.getAddress().getCsPostalAddressLine3());
		}
		if (csmrInfo.getAddress().getCsPostalAddressLine4() != null
				&& !csmrInfo.getAddress().getCsPostalAddressLine4().isEmpty()) {
			custBillDto.setAddressStr(custBillDto.getAddressStr()+""+csmrInfo.getAddress().getCsPostalAddressLine4());
		}
		if (csmrInfo.getAddress().getCsPostalPinCode() != null
				&& !csmrInfo.getAddress().getCsPostalPinCode().isEmpty()) {
			custBillDto.setAddressStr(custBillDto.getAddressStr()+""+csmrInfo.getAddress().getCsPostalPinCode());
		}
		if (csmrInfo.getCsMeteredCcn() != null) {
			final LookUp connectionType = CommonMasterUtility
					.getNonHierarchicalLookUpObject(csmrInfo.getCsMeteredCcn(), org);
			String status = connectionType.getLookUpCode();
			if (status != null && status.equals(MainetConstants.Water.MTR)) {
				custBillDto.setMeterStatus(MainetConstants.Water.YES);
			} else {
				custBillDto.setMeterStatus(MainetConstants.Water.NO);
			}
		}
		custBillsDto.add(custBillDto);
		}
		return custBillsDto;
	}
	
	public Double calculateRateCharge(TbWtCsmrInfoDTO waterDTO) {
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
					return rate;
				}
			}
		}
		LOGGER.info("===END=== calculateRateCharge() Method: ");
		return rate;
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
			LOGGER.error("Error Occurred during cast response object while BRMS call is success!", e);
			throw new FrameworkException("Error Occurred during cast response object while BRMS call is success", e);
		}

		return dataModelList;

	}
	public TbWtCsmrInfoDTO fetchConsumerDetailsByConnNo( Long orgid,
			String csCcn) {
		Organisation org = new Organisation();
		org.setOrgid(orgid);
		TbWtCsmrInfoDTO csmrDTO = new TbWtCsmrInfoDTO();
		TbWtOldCcnMasterEntity oldCcnMas = waterRepository.getCcnDetalBtCcnNumWithouLocId(csCcn);
		TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);

		if (csmrInfo != null) {
			csmrDTO.setOldNewConnFlag("Y");
			csmrDTO = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(csmrInfo);
			String ward = helpDeskRepository.fetchLocNameByLocId(csmrInfo.getLocId());
			TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfo.getCsMeterId(), orgid);
			csmrDTO.setLocName(ward);
			if (csmrInfo.getCsTitle() != null && !csmrInfo.getCsTitle().isEmpty()) {
				String titleCode = CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.valueOf(csmrInfo.getCsTitle()), org).getLookUpCode();
				csmrDTO.setCsTitle(titleCode);
			}
			if (csmrInfo.getCsBillScheduleId() != null) {
				String billFrequecy = CommonMasterUtility
						.getNonHierarchicalLookUpObject(csmrInfo.getCsBillScheduleId(), org).getLookUpCode();
				csmrDTO.setFrequency(billFrequecy);
			}
			if (csmrInfo.getCsTrmGroup1() != null) {
				csmrDTO.setCcnCategoryDesc(
						CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsTrmGroup1(), org).getLookUpCode());
			}
			if (csmrInfo.getCsSecId() != null) {
				String secCode = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsSecId(), org)
						.getLookUpCode();
				csmrDTO.setSectionDesc(secCode);
			}

			if (csmrInfo.getGroupCategory() != null) {
				String groupCategory = CommonMasterUtility
						.getNonHierarchicalLookUpObject(csmrInfo.getGroupCategory(), org).getLookUpCode();
				csmrDTO.setGroupsCategory(groupCategory);
			}

			if (csmrInfo.getCsRateCode() != null) {
				csmrDTO.setRateCode(csmrInfo.getCsRateCode().toString());
			}

			if (csmrInfo.getCsCcnSize() != null) {
				String connectionSize = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsCcnSize(), org)
						.getLookUpCode();
				csmrDTO.setCcnSizeDesc(connectionSize);
			}

			if (csmrInfo.getApmApplicationId() != null) {
				csmrDTO.setApmApplicationId(csmrInfo.getApmApplicationId());
			}

			if (csmrInfo.getCutStatus() != null) {
				csmrDTO.setCutStatus(csmrInfo.getCutStatus());
			}
			if (mtrDetails != null) {
				if (mtrDetails.getMmMtrno() != null) {
					csmrDTO.setMeterNo(mtrDetails.getMmMtrno());
				}
				if (mtrDetails.getMmMeterSizeId() != null) {
					String meterSize = CommonMasterUtility
							.getNonHierarchicalLookUpObject(mtrDetails.getMmMeterSizeId(), org).getLookUpCode();
					csmrDTO.setCsGisRef(meterSize);
				}
				if (mtrDetails.getMmOwnership() != null) {
					String ownership = CommonMasterUtility
							.getNonHierarchicalLookUpObject(mtrDetails.getMmOwnership(), org).getLookUpCode();
					csmrDTO.setMmOwnerShip(ownership);
				}
				if (mtrDetails.getMmMtrmake() != null && !mtrDetails.getMmMtrmake().isEmpty()) {
					csmrDTO.setMmMake(CommonMasterUtility
							.getNonHierarchicalLookUpObject(Long.valueOf(mtrDetails.getMmMtrmake()), org)
							.getLookUpCode());
				}
			}

			if (csmrInfo.getAddress().getCsPostalAddressLine1() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine1().isEmpty()) {
				csmrDTO.getAddress().setCsPostalAddressLine1(csmrInfo.getAddress().getCsPostalAddressLine1());
			}
			if (csmrInfo.getAddress().getCsPostalAddressLine2() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine2().isEmpty()) {
				csmrDTO.getAddress().setCsPostalAddressLine2(csmrInfo.getAddress().getCsPostalAddressLine2());
			}
			if (csmrInfo.getAddress().getCsPostalAddressLine3() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine3().isEmpty()) {
				csmrDTO.getAddress().setCsPostalAddressLine3(csmrInfo.getAddress().getCsPostalAddressLine3());
			}
			if (csmrInfo.getAddress().getCsPostalAddressLine4() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine4().isEmpty()) {
				csmrDTO.getAddress().setCsPostalAddressLine4(csmrInfo.getAddress().getCsPostalAddressLine4());
			}
			if (csmrInfo.getAddress().getCsPostalPinCode() != null
					&& !csmrInfo.getAddress().getCsPostalPinCode().isEmpty()) {
				csmrDTO.getAddress().setCsPostalPinCode(csmrInfo.getAddress().getCsPostalPinCode());
			}
			if (csmrInfo.getCsMeterSize() != null) {
				String actualMeterSize = CommonMasterUtility
						.getNonHierarchicalLookUpObject(csmrInfo.getCsMeterSize(), org).getLookUpCode();
				if (actualMeterSize != null && !actualMeterSize.isEmpty()) {
					csmrDTO.setCsMeterSize(Long.parseLong(actualMeterSize));
				}

			}
			if (csmrInfo.getAddress().getCsPhoneNo2() != null) {
				csmrInfo.getAddress().setCsPhoneNo2(csmrInfo.getAddress().getCsPhoneNo2());
			}
			if (csmrInfo.getAddress().getCsAltMobNo() != null) {
				csmrInfo.getAddress().setCsAltMobNo(csmrInfo.getAddress().getCsAltMobNo());
			}

			if (csmrInfo.getCsMeteredCcn() != null) {
				final LookUp connectionType = CommonMasterUtility
						.getNonHierarchicalLookUpObject(csmrInfo.getCsMeteredCcn(), org);
				String status = connectionType.getLookUpCode();
				if (status != null && status.equals(MainetConstants.Water.MTR)) {
					csmrDTO.setMeterNonMeter(MainetConstants.Water.YES);
				} else {
					csmrDTO.setMeterNonMeter(MainetConstants.Water.NO);
				}
			}
			if (csmrInfo.getCsCcnIdnId() != null) {
				Object idnRefNumber = helpDeskRepository.fetchIdnNumber(csmrInfo.getCsCcnIdnId());
				if (idnRefNumber != null) {
					csmrDTO.setCsIdnNumber(String.valueOf(idnRefNumber));
				} else {
					csmrDTO.setCsIdnNumber(String.valueOf(csmrInfo.getCsCcnIdnId()));
				}
			}

			return csmrDTO;

		} else if (oldCcnMas != null) {

			String ward = helpDeskRepository.fetchLocNameByLocId(oldCcnMas.getOldCcnLocation());
			csmrDTO.setLocName(ward);
			OldCcnAddressEntity oldCcnAddressEntity = oldCcnMas.getOldCcnAddress();
			if (oldCcnAddressEntity != null) {
				TbWtCsmrAddDTO address = new TbWtCsmrAddDTO();
				address.setCsAddressLine1(oldCcnAddressEntity.getCsOldAddLine1());
				address.setCsAddressLine2(oldCcnAddressEntity.getCsOldAddLine2());
				address.setCsAddressLine3(oldCcnAddressEntity.getCsOldAddLine3());
				address.setCsAddressLine4(oldCcnAddressEntity.getCsOldAddLine4());
				address.setCsPinCode(oldCcnAddressEntity.getCsOldPinCode());
				address.setCsPostalAddressLine1(oldCcnAddressEntity.getCsOldPostalAddLine1());
				address.setCsPostalAddressLine2(oldCcnAddressEntity.getCsOldPostalAddLine2());
				address.setCsPostalAddressLine3(oldCcnAddressEntity.getCsOldPostalAddLine3());
				address.setCsPostalAddressLine4(oldCcnAddressEntity.getCsOldPostalAddLine4());
				address.setCsPostalPinCode(oldCcnAddressEntity.getCsOldPinCodePostal());
				if (oldCcnAddressEntity.getCsOldPhoneNo2() != null) {
					address.setCsPhoneNo2(oldCcnAddressEntity.getCsOldPhoneNo2());
				}
				if (oldCcnAddressEntity.getCsOldAltMobileNo() != null) {
					address.setCsAltMobNo(oldCcnAddressEntity.getCsOldAltMobileNo());
				}

				csmrDTO.setAddress(address);
			}

			csmrDTO.setOldNewConnFlag("Y");
			csmrDTO.setCsName(oldCcnMas.getOldCcnContactName());
			csmrDTO.setCsCcn(oldCcnMas.getOldCcnNumber());
			csmrDTO.setCsCodDwzId2(oldCcnMas.getOldCcnBinder());
			csmrDTO.setCsCodDwzId3(oldCcnMas.getOldCcnFolio());
			if (oldCcnMas.getOldCcnId() != null) {
				csmrDTO.setCsIdn(oldCcnMas.getOldCcnId());
			}
			if (oldCcnMas.getOldSecId() != null) {
				String lookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(oldCcnMas.getOldSecId(), org)
						.getLookUpCode();
				csmrDTO.setSectionDesc(lookupCode);
			}
			csmrDTO.setCsCcnStatus(oldCcnMas.getOldCcnStatus());
			return csmrDTO;

		} else {
			return null;
		}

	}

}
