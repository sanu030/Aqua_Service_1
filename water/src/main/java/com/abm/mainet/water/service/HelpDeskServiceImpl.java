package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbTaxMasEntity;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.AuditReceiptMaster;
import com.abm.mainet.water.domain.MeterReadingEntity;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtExcessAmt;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;
import com.abm.mainet.water.dto.DepositRegisterReportDTO;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.MeterReadingDTO;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtOldBillReceiptDTO;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.mapper.TbWtMeterReadingDetailsMapper;
import com.abm.mainet.water.repository.RefundAndAdjustmentRepository;
import com.abm.mainet.water.repository.TbWtAuditReceiptRepository;
import com.abm.mainet.water.repository.TbWtExcessAmtJpaRepository;
import com.ibm.icu.text.SimpleDateFormat;

import io.swagger.annotations.Api;

@Primary
@Service
@WebService(endpointInterface = "com.abm.mainet.water.service.HelpDeskService")
@Api(value = "/helpdeskservice")
@Path("/helpdeskservice")
public class HelpDeskServiceImpl implements HelpDeskService {

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Resource
	private WaterServiceMapper waterServiceMapper;

	@Autowired
	private TbWtMeterReadingDetailsMapper tbWtMeterReadingDetailsMapper;

	@Autowired
	private NewWaterRepository waterRepository;

	@Autowired
	private RefundAndAdjustmentRepository refundAndAdjustmentRepository;

	@Autowired
	private NewWaterConnectionService waterService;

	@Autowired
	private TbWtExcessAmtJpaRepository excessAmntRepository;
	
	@Autowired
    private TbWtAuditReceiptRepository tbWtAuditReceiptRepository;

	private static final Logger LOGGER = Logger.getLogger(HelpDeskServiceImpl.class);

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getConsumerDetailsByConnNo/orgId/{orgId}/csCcn/{csCcn}")
	public TbWtCsmrInfoDTO fetchConsumerDetailsByConnNo(@PathParam("orgId") Long orgid,
			@PathParam("csCcn") String csCcn) {
		Organisation org = new Organisation();
		org.setOrgid(orgid);
		TbWtCsmrInfoDTO csmrDTO = new TbWtCsmrInfoDTO();
		TbWtOldCcnMasterEntity oldCcnMas = waterRepository.getCcnDetalBtCcnNumWithouLocId(csCcn);
		TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);

		if (csmrInfo != null) {
			csmrDTO.setOldNewConnFlag("Y");
			csmrDTO = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(csmrInfo);
			String ward = helpDeskRepository.fetchLocNameByLocId(csmrInfo.getLocId());
			String wardAddress = helpDeskRepository.fetchLocAddressByLocId(csmrInfo.getLocId());
			
			TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfo.getCsMeterId(), orgid);
			csmrDTO.setLocName(ward);
			csmrDTO.setSacAddress(wardAddress);
			
			if (csmrInfo.getCutStatus() != null) {
				if (csmrInfo.getCutStatus().equals("C")&& !csmrInfo.getCutStatus().isEmpty()) {
					MeterCutOffRestorationDTO meterCutOffRestorationDTO = getMeterCutOffDetailsByMeterId(orgid,csmrInfo.getCsMeterId());
					if (meterCutOffRestorationDTO != null) {
						if (meterCutOffRestorationDTO.getCrStatus() != null && meterCutOffRestorationDTO.getCrStatus().equals("C")) {
							csmrDTO.setCutOffDate(Utility.stringToDate(meterCutOffRestorationDTO.getCutOffDate()));
							csmrDTO.setCutReason(meterCutOffRestorationDTO.getCutOffReasonDesc());
							csmrDTO.setCutOffReading(meterCutOffRestorationDTO.getMeterCutOffReading());
							
						
						}
					}
				}
			}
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
						CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsTrmGroup1(), org).getLookUpDesc());
			}
			if (csmrInfo.getCsSecId() != null) {
				String secCode = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getCsSecId(), org)
						.getLookUpDesc();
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
							.getLookUpDesc());
				}
				if (mtrDetails.getManufacturingYearId() != null) {
					String manufacturingYear = CommonMasterUtility
							.getNonHierarchicalLookUpObject(mtrDetails.getManufacturingYearId(), org).getLookUpDesc();
					csmrDTO.setManufacturingYear(manufacturingYear);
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

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getMeterDetails/orgId/{orgId}/meterId/{meterId}")
	public MeterDetailsEntryDTO getMeterDetails(Long orgId, TbWtCsmrInfoDTO csmrInfoDto) {
		final Organisation org = new Organisation();
		org.setOrgid(orgId);
		Long newMeterId = null;
		Long replaceNewMeterId = null;
		Long meterReplacedByConsumerID = null;
		TbMeterMasEntity mtrDetails = helpDeskRepository.getMeterDetails(csmrInfoDto.getCsMeterId(), orgId);
		MeterDetailsEntryDTO meterDetailsEntryDTO = new MeterDetailsEntryDTO();

		try {
			newMeterId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.Water.RESTORE_NEW_METER,
					MainetConstants.Water.RESTORE_PREFIX, org).getLookUpId();
			replaceNewMeterId = CommonMasterUtility
					.getValueFromPrefixLookUp(MainetConstants.Water.RESTORE_REPLACE_NEW_METER,
							MainetConstants.Water.RESTORE_PREFIX, org)
					.getLookUpId();
			//Enhancement #148342
			meterReplacedByConsumerID = CommonMasterUtility
			.getValueFromPrefixLookUp(MainetConstants.Water.METER_FIXED_BY_CONSUMER,
					MainetConstants.Water.RESTORE_PREFIX, org)
			.getLookUpId();
		} catch (Exception e) {
			LOGGER.error("Configuration Issue With Prefix" + MainetConstants.Water.RESTORE_PREFIX + " "
					+ MainetConstants.Water.RESTORE_NEW_METER);
			throw new FrameworkException("Configuration Issue With Prefix", e);
		}

		if (newMeterId != null && replaceNewMeterId != null && meterReplacedByConsumerID != null) {
			Object[] meterInstallationDetails = helpDeskRepository.getMeterInstallationDetails(csmrInfoDto.getCsIdn(),
					newMeterId, replaceNewMeterId,meterReplacedByConsumerID);
			if (meterInstallationDetails != null) {
				if (meterInstallationDetails[0] != null) {
					meterDetailsEntryDTO.setMeterInstallationDate((Date) meterInstallationDetails[0]);
				}
				if (meterInstallationDetails[1] != null) {
					meterDetailsEntryDTO.setInitialMeterReading(Long.valueOf(meterInstallationDetails[1].toString()));
				}
			} else {
				if (csmrInfoDto.getCsDate() != null) {
					meterDetailsEntryDTO.setMeterInstallationDate(csmrInfoDto.getCsDate());
				}
				if (mtrDetails.getMmInitialReading() != null) {
					meterDetailsEntryDTO.setInitialMeterReading((mtrDetails.getMmInitialReading().longValue()));
				}
			}
		}

		if (mtrDetails != null) {
			if (mtrDetails.getMmMeterSizeId() != null) {
				String meterSize = CommonMasterUtility
						.getNonHierarchicalLookUpObject(mtrDetails.getMmMeterSizeId(), org).getLookUpCode();
				meterDetailsEntryDTO.setMeterSize(meterSize);
			}
			if (mtrDetails.getMmMtrno() != null) {
				meterDetailsEntryDTO.setMeterNumber(mtrDetails.getMmMtrno());
			}
			if (mtrDetails.getMmMtrmake() != null && !mtrDetails.getMmMtrmake().isEmpty()) {
				meterDetailsEntryDTO.setMeterMake(CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.valueOf(mtrDetails.getMmMtrmake()), org).getLookUpDesc());
			}
			if (mtrDetails.getMmOwnership() != null) {
				String ownership = CommonMasterUtility.getNonHierarchicalLookUpObject(mtrDetails.getMmOwnership(), org)
						.getLookUpCode();
				meterDetailsEntryDTO.setOwner(ownership);
			}
			if (mtrDetails.getMaxMeterRead() != null) {
				meterDetailsEntryDTO.setMeterMaxReading(mtrDetails.getMaxMeterRead().longValue());
			}
			if (mtrDetails.getManufacturingYearId() != null) {
				String manufacturingYear = CommonMasterUtility
						.getNonHierarchicalLookUpObject(mtrDetails.getManufacturingYearId(), org).getLookUpDesc();
				meterDetailsEntryDTO.setManufacturingYear(manufacturingYear);
			}

			return meterDetailsEntryDTO;
		}
		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getMeterReadingDetails/orgId/{orgId}/csIdn/{csIdn}")
	public List<MeterReadingDTO> getMeterReadingDetails(Long orgid, Long csIdn) {
		Organisation org = new Organisation();
		final List<Object[]> list = helpDeskRepository.fetchMeterReadingDetailsByCsIdn(csIdn, orgid);
		final List<MeterReadingDTO> meterReadingDTO = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			list.forEach(meterReadingEntity -> {
				final MeterReadingDTO mtrDto = tbWtMeterReadingDetailsMapper
						.mapWtMtrDetEntityToMeterReadingDTO(meterReadingEntity);
				Integer fromYear = Utility.getYearByDate(mtrDto.getFinancialYearFromDate());
				Integer toYear = Utility.getYearByDate(mtrDto.getFinancialYearToDate());
				StringBuilder finYear = new StringBuilder();
				finYear.append(fromYear);
				finYear.append("-");
				finYear.append(toYear);
				mtrDto.setFinancialyear(finYear.toString());
				if (mtrDto.getCpdMtrstatus() != null) {
					String meterStatus = CommonMasterUtility
							.getNonHierarchicalLookUpObject(mtrDto.getCpdMtrstatus(), org).getLookUpCode();
					mtrDto.setMeterStatusCode(meterStatus);
				}
				meterReadingDTO.add(mtrDto);
			});
		}
		return meterReadingDTO;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getBillDetails/orgId/{orgId}/csIdn/{csIdn}")
	public List<TbBillMas> getBillDetails(Long orgid, Long csIdn) {
		final List<Object[]> list = helpDeskRepository.fetchBillDetailsByCsIdn(csIdn, orgid);
		final List<TbBillMas> tbBillMasList = new ArrayList<>();

		TbBillMas tbBillMas = null;
		if ((null != list) && !list.isEmpty()) {
			for (Object[] billDetailEntity : list) {
				tbBillMas = mapTbBillMasEntityToTbBillMas(billDetailEntity);
				tbBillMasList.add(tbBillMas);
			}
		}
		return tbBillMasList;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getReceiptDetails/orgId/{orgId}/csIdn/{csIdn}")
	public List<TbServiceReceiptMasBean> getReceiptDetails(Long orgid, Long csIdn) {

		final List<Object[]> list = helpDeskRepository.fetchReceiptDetailsApplicationNumber(csIdn, orgid);
		final List<TbServiceReceiptMasBean> tbReceiptMasList = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			list.forEach(receiptDetailEntity -> {
				final TbServiceReceiptMasBean tbServiceReceiptMasBean = mapTbReceiptMasToTbReceiptMasBean(
						receiptDetailEntity);
				tbReceiptMasList.add(tbServiceReceiptMasBean);
			});
		}
		return tbReceiptMasList;
	}

	@Override
	@Transactional(readOnly = true)
	public List<TbServiceReceiptMasBean> getAuditReceiptDetails(Date p_date, Long locId,String shift) {
		final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FORMATS);
		
		final List<Object[]> list = helpDeskRepository.fetchReceiptDetailsForAudit(simpleDateFormat.format(p_date), locId,shift);
		final List<TbServiceReceiptMasBean> tbReceiptMasList = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			list.forEach(receiptDetailEntity -> {
				final TbServiceReceiptMasBean tbServiceReceiptMasBean = mapTbReceiptMasToTbReceiptMasBeanAudit(
						receiptDetailEntity);
				tbReceiptMasList.add(tbServiceReceiptMasBean);
			});
		}
		return tbReceiptMasList;
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public Long fetchMeterIdByConnNo(String csCcn, Long orgid) {
		return helpDeskRepository.fetchMeterIdByConnNo(csCcn, orgid);
	}

	@Override
	@Transactional(readOnly = true)
	public Long fetchCsIdByConnNo(String csCcn, Long orgid) {
		return helpDeskRepository.fetchCsIdByConnNo(csCcn, orgid);
	}

	@Override
	public TbBillMas mapTbBillMasEntityToTbBillMas(final Object[] billDetailEntity) {
		if (billDetailEntity == null) {
			return null;
		}
		Date fromDate = null;
		Date toDate = null;
		final TbBillMas tbBillMas = new TbBillMas();
		if (billDetailEntity[0] != null) {
			tbBillMas.setBmNo(billDetailEntity[0].toString());
		}
		if (billDetailEntity[1] != null) {
			tbBillMas.setBmBilldt((Date) billDetailEntity[1]);
		}
		if (billDetailEntity[2] != null) {
			tbBillMas.setBmTotalAmount(Double.valueOf(billDetailEntity[2].toString()));
		}
		if (billDetailEntity[3] != null) {
			tbBillMas.setBmTotalBalAmount(Double.valueOf(billDetailEntity[3].toString()));
		}

		if (billDetailEntity[4] != null) {
			tbBillMas.setBmDuedate((Date) billDetailEntity[4]);
		}
		if (billDetailEntity[5] != null) {
			tbBillMas.setBmbillDispute(billDetailEntity[5].toString());
		}
		if (billDetailEntity[6] != null) {
			tbBillMas.setAq9Flag(billDetailEntity[6].toString());
		}
		if (billDetailEntity[7] != null) {
			tbBillMas.setArrearInterest(Double.valueOf(billDetailEntity[7].toString()));
		}
		if (billDetailEntity[8] != null) {
			tbBillMas.setBmTotalOutstanding((Double.valueOf(billDetailEntity[8].toString())));
		}
		if (billDetailEntity[9] != null) {
			tbBillMas.setBillAdjAmt((Double.valueOf(billDetailEntity[9].toString())));
		}
		if (billDetailEntity[10] != null) {
			tbBillMas.setBillRdAdjustment((Double.valueOf(billDetailEntity[10].toString())));
		}
		if (billDetailEntity[11] != null) {
			tbBillMas.setBillingCycle(billDetailEntity[11].toString());
		}
		if (billDetailEntity[12] != null) {
			fromDate = (Date) billDetailEntity[12];
		}
		if (billDetailEntity[13] != null) {
			toDate = (Date) billDetailEntity[13];
		}
		Integer fromYear = Utility.getYearByDate(fromDate);
		Integer toYear = Utility.getYearByDate(toDate);
		StringBuilder finYear = new StringBuilder();
		finYear.append(fromYear);
		finYear.append("-");
		finYear.append(toYear);

		tbBillMas.setFinancialyear(finYear.toString());

		if (billDetailEntity[14] != null) {
			tbBillMas.setBmbillPrint(billDetailEntity[14].toString());
		}

		if (billDetailEntity[15] != null) {
			tbBillMas.setBmIdno(Long.valueOf(billDetailEntity[15].toString()));
		}
		if (billDetailEntity[16] != null) {
			tbBillMas.setPaidAmount((Double.valueOf(billDetailEntity[16].toString())));
		}
		if (billDetailEntity[17] != null) {
			tbBillMas.setBalanceAdditionalChargeAmount((Double.valueOf(billDetailEntity[17].toString())));
		}
		if (billDetailEntity[18] != null) {
			tbBillMas.setBillAbhayYojna(billDetailEntity[18].toString());
		}
		if (billDetailEntity[19] != null) {
			tbBillMas.setSurcharge((Double.valueOf(billDetailEntity[19].toString())));
		}
		if (billDetailEntity[20] != null) {
                    tbBillMas.setSecDepAdjFlag(billDetailEntity[20].toString());
                }
		if (billDetailEntity[21] != null) {
            tbBillMas.setWtLo1(billDetailEntity[21].toString());
        }
		return tbBillMas;
	}

	@Override
	public TbServiceReceiptMasBean mapTbReceiptMasToTbReceiptMasBean(Object[] receiptDetailEntity) {
		if (receiptDetailEntity == null) {
			return null;
		}
		final TbServiceReceiptMasBean tbServiceReceiptMasBean = new TbServiceReceiptMasBean();
		if (receiptDetailEntity[0] != null) {
			tbServiceReceiptMasBean.setReceiptNumber(receiptDetailEntity[0].toString());
		}
		if (receiptDetailEntity[1] != null) {
			tbServiceReceiptMasBean.setRmDate((Date) receiptDetailEntity[1]);
		}
		if (receiptDetailEntity[2] != null) {
			tbServiceReceiptMasBean
					.setRmAmount((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[2].toString())).toString()));
		}
		if (receiptDetailEntity[3] != null) {
			tbServiceReceiptMasBean.setBillNumber(receiptDetailEntity[3].toString());
		}
		if (receiptDetailEntity[4] != null) {
			tbServiceReceiptMasBean.setBillDate((Date) receiptDetailEntity[4]);
		}
		if (receiptDetailEntity[5] != null) {
			tbServiceReceiptMasBean.setBillAmount(Double.valueOf(receiptDetailEntity[5].toString()));
		}
		if (receiptDetailEntity[6] != null) {
			tbServiceReceiptMasBean.setRmRcptid(Long.valueOf(receiptDetailEntity[6].toString()));
		}

		// rebate
		if (receiptDetailEntity[7] != null) {
			tbServiceReceiptMasBean
					.setRmN3((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[7].toString())).longValue()));
		}
		if (receiptDetailEntity[8] != null) {
			tbServiceReceiptMasBean.setReceiptTypeFlag(receiptDetailEntity[8].toString());
		}
		return tbServiceReceiptMasBean;
	}
	
	@Override
	public TbServiceReceiptMasBean mapTbReceiptMasToTbReceiptMasBeanAudit(Object[] receiptDetailEntity) {
		if (receiptDetailEntity == null) {
			return null;
		}
		final TbServiceReceiptMasBean tbServiceReceiptMasBean = new TbServiceReceiptMasBean();
		
		if (receiptDetailEntity[0] != null) {
			tbServiceReceiptMasBean.setRmV1(receiptDetailEntity[0].toString()); 
		}
		if (receiptDetailEntity[1] != null) {
			tbServiceReceiptMasBean.setRmV1(receiptDetailEntity[1].toString());
		}
		if (receiptDetailEntity[2] != null) {
			tbServiceReceiptMasBean.setDeptName(receiptDetailEntity[2].toString());
		}
		if (receiptDetailEntity[3] != null) {
			tbServiceReceiptMasBean.setRmV1(receiptDetailEntity[3].toString() );
		}
		
		
		
		if (receiptDetailEntity[5] != null) {
			tbServiceReceiptMasBean.setRmRcptid(Long.valueOf(receiptDetailEntity[5].toString()));
		}
		if (receiptDetailEntity[6] != null) {
			tbServiceReceiptMasBean.setReceiptNumber(receiptDetailEntity[6].toString());
		}
		if (receiptDetailEntity[7] != null) {
			tbServiceReceiptMasBean.setRmDate((Date) receiptDetailEntity[7]);
		}
		if (receiptDetailEntity[8] != null) {
			tbServiceReceiptMasBean
					.setRmAmount((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[8].toString())).toString()));
		}
		
		if (receiptDetailEntity[9] != null) {
			tbServiceReceiptMasBean.setSmServiceId(Long.valueOf(receiptDetailEntity[9].toString()));
					
		}
		if (receiptDetailEntity[11] != null) {
			tbServiceReceiptMasBean.setFieldId(Long.valueOf(receiptDetailEntity[11].toString()));
					
		}
		if(tbServiceReceiptMasBean.getRmRcptid() != null) {
			
			List<AuditReceiptMaster> list = tbWtAuditReceiptRepository.getAuditReceiptByReceiptId(tbServiceReceiptMasBean.getRmRcptid());	
			if (list != null && !list.isEmpty()) {
				for(AuditReceiptMaster auditlist:list) {
					
					if(auditlist.getRevAudit() !=null) {
						tbServiceReceiptMasBean.setRmLo1(auditlist.getRevAudit());
					}
					if(auditlist.getMcaAudit() !=null) {
						tbServiceReceiptMasBean.setRmLo2(auditlist.getMcaAudit());
					}
					if(auditlist.getCagAudit() !=null) {
						tbServiceReceiptMasBean.setRmLo3(auditlist.getCagAudit());
					}
					
				}
				}
		}
		
		
		
		return tbServiceReceiptMasBean;
	}

	public Map<String, TbWtCsmrInfoDTO> getChildConnection(TbWtCsmrInfoEntity tbWtCsmrInfoEntity) {

		Map<String, TbWtCsmrInfoDTO> childConnection = new HashMap<>();
		Set<TbWtCsmrInfoEntity> childList;
		TbWtCsmrInfoDTO csmrDTO = new TbWtCsmrInfoDTO();
		if (tbWtCsmrInfoEntity.getCsParentId() == null) {
			childList = tbWtCsmrInfoEntity.getParentList();
			if (childList != null && !childList.isEmpty()) {
				for (TbWtCsmrInfoEntity child : childList) {
					if (child.getCsParentId() != null) {
						csmrDTO.setCsCcn(child.getCsCcn());
						csmrDTO.setCsIdn(child.getCsIdn());
						childConnection.put(csmrDTO.getCsCcn(), csmrDTO);
						getChildConnection(child);
					}
				}
			} else {
				csmrDTO.setCsCcn(tbWtCsmrInfoEntity.getCsCcn());
				csmrDTO.setCsIdn(tbWtCsmrInfoEntity.getCsIdn());
				childConnection.put(csmrDTO.getCsCcn(), csmrDTO);
			}
		}
		return childConnection;
	}

	@Override
	@Transactional(readOnly = true)
	public List<TbWtCsmrInfoEntity> getParentConnection(Long orgid, String csCcn) {
		List<TbWtCsmrInfoEntity> list = new ArrayList<>();
		TbWtCsmrInfoEntity csmrInfo = helpDeskRepository.fetchConnectionDetailsByConnNo(csCcn, orgid);
		if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
			getParentRecursiveMethod(csmrInfo, list);
		} else {
			list.add(csmrInfo);
		}
		/* TbWtCsmrInfoEntity tbWtCsmrInfo = list.get(0); */
		return list;
	}

	public List<TbWtCsmrInfoEntity> getParentRecursiveMethod(TbWtCsmrInfoEntity csmrInfo,
			List<TbWtCsmrInfoEntity> list) {

		if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
			csmrInfo = helpDeskRepository.fetchConnectionDetailsByConnNo(csmrInfo.getCsLink(), csmrInfo.getOrgId());
			if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {

				getParentRecursiveMethod(csmrInfo, list);
			} else {
				list.add(csmrInfo);
			}
		}
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	public BigDecimal getTotalOutstadingAgainstConNumber(Long orgid, Long csIdn) {
		BigDecimal outStnAmount = null;
		Object result = helpDeskRepository.getTotalOutstadingAgainstConNumber(csIdn, orgid);
		if (result != null) {
			outStnAmount = new BigDecimal(new Double(result.toString()), MathContext.DECIMAL64);
		}
		return outStnAmount;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getMeterCutOffDetailsByMeterId/orgid/{orgid}/meterId/{meterId}")
	public MeterCutOffRestorationDTO getMeterCutOffDetailsByMeterId(Long orgid, Long meterId) {
		Organisation org = new Organisation();
		MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
		TbWaterCutOffEntity tbWaterCutOffEntity = helpDeskRepository.getMeterCutOffDetailsByMeterId(meterId, orgid);
		if (tbWaterCutOffEntity != null) {
			meterCutOffRestorationDTO.setCutOffDate(Utility.dateToString(tbWaterCutOffEntity.getCutCutoffDate()));

			if (tbWaterCutOffEntity.getCutReasonAqId() != null) {
				String cutOffReason = CommonMasterUtility
						.getNonHierarchicalLookUpObject(tbWaterCutOffEntity.getCutReasonAqId(), org).getLookUpDesc();
				meterCutOffRestorationDTO.setCutOffReasonDesc(cutOffReason);
			}
			if (tbWaterCutOffEntity.getCutStatus() != null) {
				meterCutOffRestorationDTO.setCrStatus(tbWaterCutOffEntity.getCutStatus());
			}
			if (tbWaterCutOffEntity.getCutCutOffRdg() != null) {
				meterCutOffRestorationDTO.setMeterCutOffReading(tbWaterCutOffEntity.getCutCutOffRdg());
			}
		}
		return meterCutOffRestorationDTO;
	}

	@Override
	@Transactional
	public String getDuplicateBillDetails(TbBillMas tbBillMas) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        String fileName = "";

        if (helpDeskRepository.fetchDuplicateBillDetails(tbBillMas.getBmIdno()) != null) {
            fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_ABM_DUP_BILL.getColDescription();
        } else if (helpDeskRepository.fetchDuplicateBillNewDetails(tbBillMas.getBmIdno()) != null) {
            fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_ABM_DUP_BILL_NEW.getColDescription();

        } else {
            Object result3 = helpDeskRepository.fetchBillidDetails(tbBillMas.getBmIdno());            
            if (result3 != null) {
                Organisation org = new Organisation();
                org.setOrgid(tbBillMas.getOrgid());

                String newBillFormatApplicableDateStr = CommonMasterUtility
                        .getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.NEW_BILL_FORMAT_START_DATE,
                                org)
                        .getOtherField();
                Date newBillFormatApplicableDate = Utility.stringToDate(newBillFormatApplicableDateStr);
                if (newBillFormatApplicableDate.compareTo(tbBillMas.getBmBilldt()) > 0) {
                    fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT.getColDescription();
                } else {
                    fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_NEW_FORMAT.getColDescription();
                }
            } else {
                fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL.getColDescription();
            }
        }

        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                + MainetConstants.FILE_PATH_SEPARATOR;
        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;

        Map oParms = new HashMap();
        oParms.put("bill_number", tbBillMas.getBmIdno());
        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
        oParms.put("sReportSourcePath", jrxmlFileLocation);
        oParms.put("imgPath", imgPath);

        return generateJasperReportPDF(tbBillMas, outputStream, oParms, fileName);
    }

	@Override
	@Transactional
	public String generateJasperReportPDF(TbBillMas tbBillMas, ByteArrayOutputStream outputStream, Map oParms,
			String fileName) {
		String filePath = "";
		String fileNames = "";
		File someFile = null;
		String pdfNameGenarated = null;
		byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);

		if (bytes.length > 1) {
			String genFilName = fileName.substring(0, fileName.length() - 6);
			fileNames = genFilName + "_" + tbBillMas.getBmIdno() + "_" + Utility.getTimestamp()
					+ MainetConstants.PDF_EXTENSION;
			filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
					+ fileNames;
			pdfNameGenarated = Filepaths.getfilepath() + filePath;
			someFile = new File(pdfNameGenarated);
			try (FileOutputStream fos = new FileOutputStream(someFile)) {
				fos.write(bytes);
				fos.flush();
			} catch (Exception e) {
				LOGGER.error("Problem For Generating Jasper File" + e);
				throw new FrameworkException("Exception In Generating Jasper File", e);
			}finally {
				System.out.println("inside finally block");
			}
		}
		filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
		return filePath;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getPriorBillDetails/orgId/{orgId}/csCcn/{csCcn}")
	public List<TbWtPriorbillDTO> getPriorBillDetails(Long orgid, String csCcn) {
		final List<Object[]> list = helpDeskRepository.fetchPriorBillDetailsBycsCcn(csCcn, orgid);
		final List<TbWtPriorbillDTO> tbWtPriorbillDTOList = new ArrayList<>();
		TbWtPriorbillDTO tbWtPriorbillDTO = null;
		if ((null != list) && !list.isEmpty()) {
			for (Object[] priorBillDetailEntity : list) {
				tbWtPriorbillDTO = mapTbWtPriorbillToTbWtPriorbillDTO(priorBillDetailEntity);
				tbWtPriorbillDTOList.add(tbWtPriorbillDTO);
			}
		}
		return tbWtPriorbillDTOList;
	}

	@Override
	public TbWtPriorbillDTO mapTbWtPriorbillToTbWtPriorbillDTO(Object[] priorBillDetailEntity) {
		if (priorBillDetailEntity == null) {
			return null;
		}
		final TbWtPriorbillDTO tbWtPriorbillDTO = new TbWtPriorbillDTO();
		if (priorBillDetailEntity[0] != null) {
			tbWtPriorbillDTO.setPeriod(priorBillDetailEntity[0].toString());
		}
		if (priorBillDetailEntity[1] != null) {
			tbWtPriorbillDTO.setWaterCharges(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[1].toString())));
		}
		if (priorBillDetailEntity[2] != null) {
			tbWtPriorbillDTO
					.setSewerageCharges(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[2].toString())));
		}
		if (priorBillDetailEntity[3] != null) {
			tbWtPriorbillDTO.setTotalAmount(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[3].toString())));
		}
		if (priorBillDetailEntity[4] != null) {
			tbWtPriorbillDTO.setPaidamount(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[4].toString())));
		}
		if (priorBillDetailEntity[5] != null) {
			tbWtPriorbillDTO.setMeterRent(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[5].toString())));

		}
		if (priorBillDetailEntity[6] != null) {
			tbWtPriorbillDTO.setPriorbillId(Long.valueOf(priorBillDetailEntity[6].toString()));
		}
		if (priorBillDetailEntity[7] != null) {
			tbWtPriorbillDTO
					.setAdditionalCharge(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[7].toString())));
		}

		return tbWtPriorbillDTO;
	}

	@Override
	@Transactional(readOnly = true)
	public BigDecimal getTotalOutstadingAgainstPriorConNumber(Long orgid, String csccn) {
		BigDecimal outStnAmount = null;
		Object result = helpDeskRepository.getTotalOutstadingAgainstPriorConNumber(csccn, orgid);
		if (result != null) {
			outStnAmount = new BigDecimal(new Double(result.toString()), MathContext.DECIMAL64);
		}
		return outStnAmount;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getPriorBillDetails/orgId/{orgId}/connNumber/{connNumber}")
	public List<TbWtOldBillReceiptDTO> getPriorReceiptDetails(Long orgid, Long csIdn) {

		TbWtOldBillReceiptDTO tbWtOldBillReceiptDTO = null;
		List<TbWtOldBillReceiptDTO> tbWtOldBillReceiptList = null;

		final List<Object[]> list = helpDeskRepository.fetchPriorReceiptDetailsBycsCcn(csIdn);
		tbWtOldBillReceiptList = new ArrayList<>();

		if ((null != list) && !list.isEmpty()) {
			for (Object[] priorBillReceiptDetailEntity : list) {
				tbWtOldBillReceiptDTO = mapTbWtOldBillReceiptEntityToTbWtOldBillReceiptDTO(
						priorBillReceiptDetailEntity);
				tbWtOldBillReceiptList.add(tbWtOldBillReceiptDTO);
			}
		}

		return tbWtOldBillReceiptList;
	}

	@Override
	public TbWtOldBillReceiptDTO mapTbWtOldBillReceiptEntityToTbWtOldBillReceiptDTO(Object[] priorReceiptEntity) {
		if (priorReceiptEntity == null) {
			return null;
		}
		final TbWtOldBillReceiptDTO tbWtOldBillReceiptDTO = new TbWtOldBillReceiptDTO();
		if (priorReceiptEntity[0] != null) {
			tbWtOldBillReceiptDTO.setReceiptCode(priorReceiptEntity[0].toString());
		}
		if (priorReceiptEntity[1] != null) {
			tbWtOldBillReceiptDTO.setReceiptDate((Date) priorReceiptEntity[1]);
		}
		if (priorReceiptEntity[2] != null) {
			tbWtOldBillReceiptDTO.setReceiptAmount(Double.valueOf(priorReceiptEntity[2].toString()));
		}
		if (priorReceiptEntity[3] != null) {
			tbWtOldBillReceiptDTO.setBillNumber(priorReceiptEntity[3].toString());
		}
		if (priorReceiptEntity[4] != null) {
			tbWtOldBillReceiptDTO.setTotalBillAmount(Double.valueOf(priorReceiptEntity[4].toString()));
		}
		if (priorReceiptEntity[5] != null) {
			tbWtOldBillReceiptDTO.setReceiptId(Long.valueOf(priorReceiptEntity[5].toString()));
		}
		return tbWtOldBillReceiptDTO;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getAdjustementDetails/orgId/{orgId}/csIdn/{csIdn}")
	public List<TbBillMas> getAdjustementDetails(Long orgid, Long csIdn) {
		final List<Object[]> list = helpDeskRepository.fetchAdjustmentDetails(csIdn, orgid);
		final List<TbBillMas> tbBillMasList = new ArrayList<>();
		TbBillMas adjustment = null;
		if ((null != list) && !list.isEmpty()) {
			for (Object[] adjustmentEntity : list) {
				adjustment = mapObjectToAdjustemnt(adjustmentEntity);
				tbBillMasList.add(adjustment);
			}
		}
		return tbBillMasList;
	}

	@Override
	public TbBillMas mapObjectToAdjustemnt(Object[] billAdjustment) {
		final TbBillMas adjustmentDetails = new TbBillMas();
		if (billAdjustment == null) {
			return null;
		}
		if (billAdjustment[0] != null) {
			adjustmentDetails.setBmNo(billAdjustment[0].toString());
		}
		if (billAdjustment[1] != null) {
			adjustmentDetails.setBmBilldt((Date) billAdjustment[1]);
		}
		if (billAdjustment[2] != null) {
			adjustmentDetails.setFinancialyear(billAdjustment[2].toString());
		}
		if (billAdjustment[3] != null) {
			adjustmentDetails.setBillingCycle(billAdjustment[3].toString());
		}
		if (billAdjustment[4] != null) {
			adjustmentDetails.setBmTotalAmount(Double.valueOf(billAdjustment[4].toString()));
		}
		if (billAdjustment[5] != null) {
			adjustmentDetails.setBmToatlInt(Double.valueOf(billAdjustment[5].toString()));
		}
		if (billAdjustment[6] != null) {
			adjustmentDetails.setBmTotalBalAmount(Double.valueOf(billAdjustment[6].toString()));
		}
		if (billAdjustment[7] != null) {
			adjustmentDetails.setPaidAmount(Double.valueOf(billAdjustment[7].toString()));
		}
		if (billAdjustment[8] != null) {
			adjustmentDetails.setBillAdjAmt(Double.valueOf(billAdjustment[8].toString()));
		}
		return adjustmentDetails;
	}

	@Override
	@Transactional(readOnly = true)
	public BigDecimal fetchAdjustmentExcessPayementDetails(Long csIdn) {
		BigDecimal excessAmount = null;
		Object result = helpDeskRepository.fetchAdjustmentExcessPayementDetails(csIdn);
		if (result != null) {
			excessAmount = new BigDecimal(new Double(result.toString()), MathContext.DECIMAL64);
		}
		return excessAmount;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getDuplicateReceiptDetails/receiptId/{receiptId}/flag/{flag}")
	public String getDuplicateReceiptDetails(@PathParam("receiptId") String receiptId, @PathParam("flag") String flag,String duplicate , String reprint, String decision) {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = "";
		if (flag != null && flag.equals(MainetConstants.FlagY)) {
			fileName = MainetConstants.DuplicateReceiptJasperFiles.PRIOT_TO_BILL_RECEIPT.getColDescription();
		} else {
			fileName = MainetConstants.DuplicateReceiptJasperFiles.DUP_AQUA_RECEIPT.getColDescription();
		}
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
		Map oParms = new HashMap();
		// RM_RCPTNO
		String[] recptArr = receiptId.split(",");
		List<String> rcptIds = Arrays.asList(recptArr);
		oParms.put("transactionId", rcptIds);
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("sReportSourcePath", jrxmlFileLocation);
		oParms.put("mcgm_logo", imgPath);
		if(duplicate!=null && MainetConstants.FlagD.equals(duplicate))
		    oParms.put("duplicate", MainetConstants.FlagD);
		if(reprint!=null && MainetConstants.FlagR.equals(reprint))
		    oParms.put("reprint", MainetConstants.FlagR);
		if(decision!=null && MainetConstants.FlagD.equals(decision)) {
		    oParms.put("FLAG", MainetConstants.FlagD);
		}else if(decision!=null && MainetConstants.FlagR.equals(decision)) {
		    oParms.put("FLAG", MainetConstants.FlagR);
		}
		fileName = generateDuplicateJasperReportPDF(receiptId, outputStream, oParms, fileName);
		return fileName;
	}
	
	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getDuplicateReceiptDetails/receiptId/{receiptId}/flag/{flag}")
	public String getDuplicateReceiptAuditDetails(@PathParam("receiptId") String receiptId, @PathParam("flag") String flag,String duplicate , String reprint, String decision) {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = "";
		if (flag != null && flag.equals(MainetConstants.FlagY)) {
			fileName = MainetConstants.DuplicateReceiptJasperFiles.PRIOT_TO_BILL_RECEIPT.getColDescription();
		} else {
			fileName = MainetConstants.DuplicateReceiptJasperFilesForAuditReciept.AUDIT_DUP_AQUA_RECEIPT.getColDescription();
		}
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
		Map oParms = new HashMap();
		// RM_RCPTNO
		String[] recptArr = receiptId.split(",");
		List<String> rcptIds = Arrays.asList(recptArr);
		oParms.put("transactionId", rcptIds);
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("sReportSourcePath", jrxmlFileLocation);
		oParms.put("mcgm_logo", imgPath);
		if(duplicate!=null && MainetConstants.FlagD.equals(duplicate))
		    oParms.put("duplicate", MainetConstants.FlagD);
		if(reprint!=null && MainetConstants.FlagR.equals(reprint))
		    oParms.put("reprint", MainetConstants.FlagR);
		if(decision!=null && MainetConstants.FlagD.equals(decision)) {
		    oParms.put("FLAG", MainetConstants.FlagD);
		}else if(decision!=null && MainetConstants.FlagR.equals(decision)) {
		    oParms.put("FLAG", MainetConstants.FlagR);
		}
		fileName = generateDuplicateJasperReportPDF(receiptId, outputStream, oParms, fileName);
		return fileName;
	}


	@Override
	@Transactional
	public String generateDuplicateJasperReportPDF(String receiptId, ByteArrayOutputStream outputStream, Map oParms,
			String fileName) {
		String filePath = "";
		String fileNames = "";
		FileOutputStream fos = null;
		File someFile = null;
		String pdfNameGenarated = null;
		byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
		try {
			if (bytes.length > 1) {
				String genFilName = fileName.substring(0, fileName.length() - 6);
				fileNames = genFilName + "_" + receiptId + "_" + Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;
				filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
						+ fileNames;
				pdfNameGenarated = Filepaths.getfilepath() + filePath;
				someFile = new File(pdfNameGenarated);
				fos = new FileOutputStream(someFile);
				fos.write(bytes);
				fos.flush();
				fos.close();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
		return filePath;
	}

	@Override
	@Transactional(readOnly = true)
	public TbTaxMas getTaxMasByTaxCode(String taxCode) {
		final TbTaxMas tbTaxMas = new TbTaxMas();
		TbTaxMasEntity tbTaxMasEntity = helpDeskRepository.getTaxMasterByTaxCode(taxCode);
		if (tbTaxMasEntity != null) {
			if (tbTaxMasEntity.getTaxCategory1() != null) {
				tbTaxMas.setTaxCategory1(tbTaxMasEntity.getTaxCategory1());
			}
			if (tbTaxMasEntity.getTaxCategory2() != null) {
				tbTaxMas.setTaxCategory2(tbTaxMasEntity.getTaxCategory2());
			}
			if (tbTaxMasEntity.getTaxCode() != null) {
				tbTaxMas.setTaxCode(tbTaxMasEntity.getTaxCode());
			}
			if (tbTaxMasEntity.getTaxId() != null) {
				tbTaxMas.setTaxId(tbTaxMasEntity.getTaxId());
			}
			if (tbTaxMasEntity.getTaxApplicable() != null) {
				tbTaxMas.setTaxApplicable(tbTaxMasEntity.getTaxApplicable());
			}
		}
		return tbTaxMas;
	}

	@Override
	@Transactional(readOnly = true)
	public Object[] fetchSecurityAndTempDeposit(Long csIdn, String prefixName, String shortCodeLevel1,
			String shortCodeLevel2) {

		return helpDeskRepository.fetchSecurityAndTempDeposit(prefixName, shortCodeLevel1, shortCodeLevel2, csIdn);

	}

	@Override
	@Transactional(readOnly = true)
	public Object[] fetchExcessPayement(Long csIdn, String prefixName, String shortCodeLevel1, String shortCodeLevel2) {
		return helpDeskRepository.fetchExcessPayement(csIdn, prefixName, shortCodeLevel1, shortCodeLevel2);
	}

	@Override
	@Transactional(readOnly = true)
	public RefundAndAdjustmentDTO fetchRefundTaxDetails(RefundAndAdjustmentDTO refundAdjustmentDto, String flag) {
		BigDecimal excessAmount = new BigDecimal("0");
		Object excessAmt = null;
		refundAdjustmentDto = getDepositForRefundAndAdjustment(refundAdjustmentDto);
		/*if (flag.equals(MainetConstants.Water.REFUND)) {

			excessAmt = refundAndAdjustmentRepository.getRefundAmount(refundAdjustmentDto.getCsId());
			if (excessAmt != null) {
				excessAmount = new BigDecimal(new Double(excessAmt.toString()), MathContext.DECIMAL64);
			}
			refundAdjustmentDto.setExcessAmnt(excessAmount);
			//refundAdjustmentDto.setExcessAmnt(refundAdjustmentDto.getAdvanceAmnt());
		} else if (flag.equals(MainetConstants.Water.ADJUSTMENT)) {
			excessAmt = refundAndAdjustmentRepository.getAdjustExcessAmount(refundAdjustmentDto.getCsId());
			if (excessAmt != null) {
				excessAmount = new BigDecimal(new Double(excessAmt.toString()), MathContext.DECIMAL64);
			}
			refundAdjustmentDto.setExcessAmnt(excessAmount);
			//refundAdjustmentDto.setExcessAmnt(refundAdjustmentDto.getAdvanceAmnt());
		}*/ 
		//ISSUE #116412
		//Already adjusted excess amount from refund and adjustment table 
		excessAmt = refundAndAdjustmentRepository.getExcessAmountDetail(refundAdjustmentDto.getCsId());
		if (excessAmt != null) {
			excessAmount = new BigDecimal(new Double(excessAmt.toString()), MathContext.DECIMAL64);
		}
		//Present excess amount at excess table
		 TbWtExcessAmt excessAmnt1 = excessAmntRepository.findExcessAmountByCsIdnAndOrgId(refundAdjustmentDto.getCsId(), refundAdjustmentDto.getOrgId());
         if (excessAmnt1 != null) {
        	 BigDecimal amount = new BigDecimal(String.valueOf(excessAmnt1.getExcAmt()));
        	 excessAmount = excessAmount.add(amount);    	  
        }
		refundAdjustmentDto.setExcessAmnt(excessAmount);
		return refundAdjustmentDto;

	}

	private RefundAndAdjustmentDTO getDepositForRefundAndAdjustment(RefundAndAdjustmentDTO dto) {
		String advancedTaxId, secDeptTaxId, tempDeptTaxId;
		BigDecimal totalAdvanceAmnt = new BigDecimal("0");
		BigDecimal totalSecurity = new BigDecimal("0");
		BigDecimal totalTemporary = new BigDecimal("0");
	        BigDecimal totalBalAdvanceAmnt = new BigDecimal("0");
	        BigDecimal totalBalSecurity = new BigDecimal("0");
	        BigDecimal totalBalTemporary = new BigDecimal("0");
		// Fetch CCN Supplementary Deposit Amount Details Only In case of CCN status is
		// permanently Cut-Off
		/*if (dto.getCcnStatus().endsWith(MainetConstants.Water.CCN_STATUS_CX)) {*/
			List<String> glCodeList = new ArrayList<>();
			String glCodes = ApplicationSession.getInstance()
					.getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_GLCODES);
			String[] glCodeArray = glCodes.split(MainetConstants.operator.COMA);
			glCodeList = Arrays.asList(glCodeArray);
			List<Object[]> billDetails = refundAndAdjustmentRepository.getccnDepositDetailsForRefund(dto.getCsId(), glCodeList);
			if (!billDetails.isEmpty()) {

				advancedTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL,
						MainetConstants.Water.ADVANCE_EXCESS_PAYMENT, MainetConstants.Water.ADVANCE).toString();
				secDeptTaxId = refundAndAdjustmentRepository
						.getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
								MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.DEPOSIT_FAILURE)
						.toString();
				tempDeptTaxId = refundAndAdjustmentRepository
						.getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
								MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.TEMPORARY_DEPOSIT)
						.toString();

				for (Object[] det : billDetails) {
		                    // det[0] : taxId , det[1]:taxAmount ,det[2]:Supplementary BillId
		                    // ,det[3]:ReceiptId , det[4] :refunded amount
		                    if (det[0] != null && det[0].toString().equals(advancedTaxId)) {
		                        if (det[4] != null) {
		                            totalBalAdvanceAmnt = totalBalAdvanceAmnt.add(((BigDecimal) det[1]).subtract((BigDecimal) det[4]));
		                        } else {
		                            totalBalAdvanceAmnt = totalBalAdvanceAmnt.add((BigDecimal) det[1]);
		                        }
		                        totalAdvanceAmnt = totalAdvanceAmnt.add((BigDecimal) det[1]);
		                    }
		                    if (det[0] != null && det[0].toString().equals(tempDeptTaxId)) {
		                        if (det[4] != null) {
		                            totalBalTemporary = totalBalTemporary.add(((BigDecimal) det[1]).subtract((BigDecimal) det[4]));
		                        } else {
		                            totalBalTemporary = totalBalTemporary.add((BigDecimal) det[1]);
		                        }
		                        totalTemporary = totalTemporary.add((BigDecimal) det[1]);
		                    }
		                    if (det[0] != null && det[0].toString().equals(secDeptTaxId)) {
		                        if (det[4] != null) {
		                            totalBalSecurity = totalBalSecurity.add(((BigDecimal) det[1]).subtract((BigDecimal) det[4]));
		                        } else {
		                            totalBalSecurity = totalBalSecurity.add((BigDecimal) det[1]);
		                        }
		                        totalSecurity = totalSecurity.add((BigDecimal) det[1]);
		                    }
		                }
		                dto.setAdvanceAmnt(totalAdvanceAmnt);
		                dto.setTempDepAmnt(totalTemporary);
		                dto.setSecDepAmnt(totalSecurity);
		                dto.setBalExcessAmnt(totalBalAdvanceAmnt);
		                dto.setBalSecDepAmnt(totalBalSecurity);
		                dto.setBalTempDepAmnt(totalBalTemporary);
		            }
		/*}*/
		return dto;

	}

	@Override
	@Transactional(readOnly = true)
	public List<RefundAndAdjustmentDTO> fetchRefundDetails(Long csId) {

		final List<Object[]> list = helpDeskRepository.fetchRefundDetails(csId);
		final List<RefundAndAdjustmentDTO> refundAndAdjustmentDTO = new ArrayList<>();
		RefundAndAdjustmentDTO dto = null;
		if ((null != list) && !list.isEmpty()) {
			for (Object[] refundEntity : list) {
				dto = mapObjectToRefundAndAdjustmentDTO(refundEntity);
				refundAndAdjustmentDTO.add(dto);
			}
		}
		return refundAndAdjustmentDTO;
	}

	@Override
	public RefundAndAdjustmentDTO mapObjectToRefundAndAdjustmentDTO(Object[] refundAndAdjustmentDTO) {
		final RefundAndAdjustmentDTO refundDto = new RefundAndAdjustmentDTO();
		BigDecimal refundSecDepAmnt = new BigDecimal("0");
		BigDecimal refundExcessAmnt = new BigDecimal("0");
		BigDecimal refundTempDepAmnt = new BigDecimal("0");
		if (refundAndAdjustmentDTO == null) {
			return null;
		}
		if (refundAndAdjustmentDTO[0] != null) {
			refundDto.setRdSbId(Long.parseLong(refundAndAdjustmentDTO[0].toString()));
		}
		if (refundAndAdjustmentDTO[1] != null) {
			refundDto.setAccountNo(Long.parseLong(refundAndAdjustmentDTO[1].toString()));
		}
		if (refundAndAdjustmentDTO[2] != null) {
		    refundSecDepAmnt= BigDecimal.valueOf(Double.valueOf(refundAndAdjustmentDTO[2].toString()));
		}
		if (refundAndAdjustmentDTO[3] != null) {
			refundDto.setReasonOfRefund(refundAndAdjustmentDTO[3].toString());
		}
		if (refundAndAdjustmentDTO[4] != null) {
			refundDto.setMicrCode(Long.parseLong(refundAndAdjustmentDTO[4].toString()));
		}
		if (refundAndAdjustmentDTO[5] != null) {
			refundDto.setBankName(refundAndAdjustmentDTO[5].toString());
		}
		if (refundAndAdjustmentDTO[6] != null) {
			refundDto.setFirstRemark(refundAndAdjustmentDTO[6].toString());
		}
		if (refundAndAdjustmentDTO[7] != null) {
			refundDto.setSanctionNo(refundAndAdjustmentDTO[7].toString());
		}
		if (refundAndAdjustmentDTO[8] != null) {
			refundDto.setSanctionDate((Date) refundAndAdjustmentDTO[8]);
		}
		if (refundAndAdjustmentDTO[9] != null) {
			refundDto.setSanctionAuthority(refundAndAdjustmentDTO[9].toString());
		}
		if (refundAndAdjustmentDTO[10] != null) {
			refundDto.setBranchName(refundAndAdjustmentDTO[10].toString());
		}
		if (refundAndAdjustmentDTO[11] != null) {
			refundDto.setSecondRemark(refundAndAdjustmentDTO[11].toString());
		}
		if (refundAndAdjustmentDTO[12] != null) {
		    refundTempDepAmnt=BigDecimal.valueOf(Double.valueOf(refundAndAdjustmentDTO[12].toString()));
		}
		if(refundAndAdjustmentDTO[13] != null)
		{
		    refundExcessAmnt= BigDecimal.valueOf(Double.valueOf(refundAndAdjustmentDTO[13].toString()));		
			
		}
		refundDto.setRefundExcessAmnt(refundExcessAmnt);
		refundDto.setRefundSecDepAmnt(refundSecDepAmnt);
		refundDto.setRefundTempDepAmnt(refundTempDepAmnt);
		
		return refundDto;

	}

	@Override
	@Transactional(readOnly = true)
	public List<TbBillMas> getUnPaidBillDetails(Long csIdn, String billDate) {
		final List<Object[]> list = helpDeskRepository.fetchUnpaidBill(csIdn, billDate);
		final List<TbBillMas> tbBillMasList = new ArrayList<>();

		if ((null != list) && !list.isEmpty()) {
			for (Object[] billDetailEntity : list) {

				final TbBillMas tbBillMas = new TbBillMas();
				if (billDetailEntity[0] != null) {
					tbBillMas.setBmNo(billDetailEntity[0].toString());
				}
				if (billDetailEntity[1] != null) {
					tbBillMas.setBmBilldt((Date) billDetailEntity[1]);
				}
				if (billDetailEntity[2] != null) {
					tbBillMas.setBmTotalAmount(Double.valueOf(billDetailEntity[2].toString()));
				}

				if (billDetailEntity[3] != null) {
					tbBillMas.setBmFromdt((Date) billDetailEntity[3]);
				}
				if (billDetailEntity[4] != null) {
					tbBillMas.setBmTodt((Date) billDetailEntity[4]);
				}
				if (billDetailEntity[5] != null) {
					tbBillMas.setBmTotalBalAmount(Double.valueOf(billDetailEntity[5].toString()));
				}
				if (billDetailEntity[6] != null) {
					tbBillMas.setBillAdjAmt((Double.valueOf(billDetailEntity[6].toString())));
				}
				if (billDetailEntity[7] != null) {
					tbBillMas.setArrearInterest((Double.valueOf(billDetailEntity[7].toString())));
				}
				if (billDetailEntity[8] != null) {
					tbBillMas.setBalanceArrearInterest((Double.valueOf(billDetailEntity[8].toString())));
				}
				if (billDetailEntity[9] != null) {
					tbBillMas.setBmTotalArrearsWithoutInt((Double.valueOf(billDetailEntity[9].toString())));
				}
				if (billDetailEntity[10] != null) {
					tbBillMas.setBmTotalArrears((Double.valueOf(billDetailEntity[10].toString())));
				}
				if (billDetailEntity[11] != null) {
					// tbBillMas.setBmTotalCumIntArrears((Double.valueOf(billDetailEntity[11].toString())));
					tbBillMas.setBalanceAdditionalChargeAmount((Double.valueOf(billDetailEntity[11].toString())));
				}
				if (billDetailEntity[12] != null) {
					tbBillMas.setIntTo((Date) billDetailEntity[12]);
				}
				if (billDetailEntity[13] != null) {
					// tbBillMas.setIntFrom((Date) billDetailEntity[13]);
					tbBillMas.setBmToatlInt((Double.valueOf(billDetailEntity[13].toString())));
				}
				if (billDetailEntity[14] != null) {
					tbBillMas.setTaxtotal((Double.valueOf(billDetailEntity[14].toString())));// for meter Rent
				}
				// two column show in help desk additional charges
				if (billDetailEntity[15] != null) {
					tbBillMas.setBmDuedate((Date) billDetailEntity[15]);
				}
				if (billDetailEntity[16] != null) {
					tbBillMas.setTotalOutstandingCal((Double.valueOf(billDetailEntity[16].toString())));
				}

				tbBillMasList.add(tbBillMas);
			}
		}
		return tbBillMasList;
	}

	@Override
	@Transactional(readOnly = true)
	public List<DepositRegisterReportDTO> getDepositRegisterDetails(String csCcn) {
	    final List<DepositRegisterReportDTO> depositRegisterDetails = new ArrayList<>();
	    //added five queries to replace 5 union in single query due to performance issue said by shamik and virendra. 
		final List<Object[]> list = helpDeskRepository.fetchDepositRegisterDetailsQuery1(csCcn);		
		setDepositRegDetails(list, depositRegisterDetails);
		/*final List<Object[]> list1 = helpDeskRepository.fetchDepositRegisterDetailsQuery2(csCcn);            
                setDepositRegDetails(list1, depositRegisterDetails);*/
                final List<Object[]> list2 = helpDeskRepository.fetchDepositRegisterDetailsQuery3(csCcn);              
                setDepositRegDetails(list2, depositRegisterDetails);
                final List<Object[]> list3 = helpDeskRepository.fetchDepositRegisterDetailsQuery4(csCcn);              
                setDepositRegDetails(list3, depositRegisterDetails);
                final List<Object[]> list4 = helpDeskRepository.fetchDepositRegisterDetailsQuery5(csCcn);              
                setDepositRegDetails(list4, depositRegisterDetails);
                //final List<Object[]> list5 = helpDeskRepository.fetchDepositRegisterDetailsQuery6(csCcn);              
                //setDepositRegDetails(list5, depositRegisterDetails);
		return depositRegisterDetails;
	}

    private void setDepositRegDetails(final List<Object[]> list, final List<DepositRegisterReportDTO> depositRegisterDetails) {
        if ((null != list) && !list.isEmpty()) {
			for (Object[] depositRegister : list) {
				final DepositRegisterReportDTO dto = new DepositRegisterReportDTO();
				if (depositRegister[0] != null && !depositRegister[0].toString().isEmpty()) {
					dto.setCcnNo(depositRegister[0].toString());
				}
				if (depositRegister[1] != null && !depositRegister[1].toString().isEmpty()) {
					dto.setReceiptNumber(depositRegister[1].toString());
				}
				if (depositRegister[2] != null && !depositRegister[2].toString().isEmpty()) {
					dto.setReceiptDate(
							Utility.stringToDate(depositRegister[2].toString(), MainetConstants.DATE_FORMATS));
				}
				if (depositRegister[3] != null) {
					dto.setReceiptAmnt((BigDecimal) depositRegister[3]);
				}
				if (depositRegister[4] != null) {
					dto.setSecDepAmnt((BigDecimal) depositRegister[4]);
					if (depositRegister[14] != null && dto.getSecDepAmnt().compareTo(new BigDecimal("0"))==1) {
	                                    dto.setBalDepositeAmnt(dto.getSecDepAmnt().subtract((BigDecimal) depositRegister[14]));
	                            }
				}
				if (depositRegister[5] != null) {
					dto.setTempDepAmnt((BigDecimal) depositRegister[5]);
					if (depositRegister[14] != null && dto.getTempDepAmnt().compareTo(new BigDecimal("0"))==1) {
					    dto.setBalDepositeAmnt(dto.getTempDepAmnt().subtract((BigDecimal) depositRegister[14]));
	                            }
				}
				if (depositRegister[6] != null) {
					dto.setExcessAmnt((BigDecimal) depositRegister[6]);
					/*if (depositRegister[14] != null && dto.getExcessAmnt().compareTo(new BigDecimal("0"))==1) {
					    dto.setBalDepositeAmnt(dto.getExcessAmnt().subtract((BigDecimal) depositRegister[14]));
	                            }*/
				}
				if (depositRegister[7] != null) {
					dto.setOtherAmnt((BigDecimal) depositRegister[7]);
				}
				if (depositRegister[8] != null) {
					dto.setExcessThroughAdjAmnt((BigDecimal) depositRegister[8]);
				}
				if (depositRegister[9] != null && !depositRegister[9].toString().isEmpty()) {
					dto.setIsChargeBackFlag(depositRegister[9].toString());
				}
				
				if (depositRegister[10] != null && !depositRegister[10].toString().isEmpty()) {
					dto.setGlCode(depositRegister[10].toString());
				}
				if (depositRegister[11] != null && !depositRegister[11].toString().isEmpty()) {
					dto.setAccDesc(depositRegister[11].toString());
				}
				if (depositRegister[12] != null && !depositRegister[12].toString().isEmpty()) {
					dto.setRefundFlag(depositRegister[12].toString());
				}
				if (depositRegister[13] != null && !depositRegister[13].toString().isEmpty()) {
					dto.setAdjustmentFlag(depositRegister[13].toString());
				}
				
				depositRegisterDetails.add(dto);
			}
		}
    }
	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/fetchConsumerDetailsByConsumerName/orgId/{orgId}/csCcn/{csCcn}")
	public List<TbWtCsmrInfoDTO> fetchConsumerDetailsByConsumerName(@PathParam("orgId") Long orgId,
			@PathParam("csCcn") String csCcn) {
		// TODO Auto-generated method stub
		
		List<TbWtCsmrInfoDTO> csmrDtoList = new ArrayList<>();
		List<TbWtCsmrInfoEntity>  entityList=helpDeskRepository.fetchConsumerDetailsByName(orgId, csCcn);
		entityList.forEach(csmrInfo->{
			TbWtCsmrInfoDTO dto = new TbWtCsmrInfoDTO();
			dto = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(csmrInfo);
			StringBuilder address = new StringBuilder();
			StringBuilder name = new StringBuilder();
			if (csmrInfo.getAddress().getCsAddressLine1() != null
					&& !csmrInfo.getAddress().getCsAddressLine1().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine1()).append(MainetConstants.WHITE_SPACE);
			}
			if (csmrInfo.getAddress().getCsAddressLine2() != null
					&& !csmrInfo.getAddress().getCsAddressLine2().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine2()).append(MainetConstants.WHITE_SPACE);
			}
			if (csmrInfo.getAddress().getCsAddressLine3() != null
					&& !csmrInfo.getAddress().getCsAddressLine3().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine3()).append(MainetConstants.WHITE_SPACE);
			}

			if (csmrInfo.getAddress().getCsAddressLine4() != null
					&& !csmrInfo.getAddress().getCsAddressLine4().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine4()).append(MainetConstants.WHITE_SPACE);
			}
			if (csmrInfo.getAddress().getCsPinCode() != null && !csmrInfo.getAddress().getCsPinCode().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsPinCode());
			}
			dto.getAddress().setCsPostalAddressLine1(address.toString());
			if (csmrInfo.getCsName() != null && !csmrInfo.getCsName().isEmpty()) {
				name.append(csmrInfo.getCsName()).append(MainetConstants.BLANK);
			}
			if (csmrInfo.getCsMname() != null && !csmrInfo.getCsMname().isEmpty()) {
				name.append(csmrInfo.getCsMname()).append(MainetConstants.BLANK);
			}
			if (csmrInfo.getCsLname() != null && !csmrInfo.getCsLname().isEmpty()) {
				name.append(csmrInfo.getCsLname()).append(MainetConstants.BLANK);
			}
			dto.setCsName(name.toString());
			if(csmrInfo.getCsLink()!=null && !csmrInfo.getCsLink().isEmpty()) {
				dto.setCsLink(csmrInfo.getCsLink());
			}
			if(csmrInfo.getCsLink() == null || csmrInfo.getCsLink().isEmpty()) {
				dto.setCsLink(MainetConstants.BLANK);
			}
			csmrDtoList.add(dto);
		});
		
		return csmrDtoList;
	}
	
	@Transactional(readOnly = true)
	@POST
	@Path("/fetchConnectionDetailsByBinderNumber/orgId/{orgId}/csCcn/{csCcn}")
	public List<TbWtCsmrInfoDTO> fetchConnectionDetailsByBinderNumber(Long binderNumber,Long locId) {
		List<TbWtCsmrInfoDTO> csmrDtoList = new ArrayList<>();
		List<TbWtCsmrInfoEntity> entityList = helpDeskRepository.fetchConnectionDetailsByBinderNumber(binderNumber,locId);
		entityList.forEach(entity -> {
			TbWtCsmrInfoDTO csmeInfoDto = new TbWtCsmrInfoDTO();
		/*	BeanUtils.copyProperties(entity, csmeInfoDto);*/
			csmeInfoDto = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(entity);
			csmrDtoList.add(csmeInfoDto);
		});

		return csmrDtoList;
	}

	@Transactional(readOnly = true)
	@POST
	@Path("/fetchIdnNumberByIdnId/idnId/{idnId}")
	public String fetchIdnNumberByIdnId(Long idnId) {
			return (String) helpDeskRepository.fetchIdnNumber(idnId);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<TbWtCsmrInfoDTO> fetchConsumerDetailsByConsumerNameAndAddress(Long orgId, String consumerName,String consumerAddress) {
		// TODO Auto-generated method stub
		
		List<TbWtCsmrInfoDTO> csmrDtoList = new ArrayList<>();
		//List<TbWtCsmrInfoEntity>  entityList=helpDeskRepository.fetchConsumerDetailsByName(orgId, consumerName);
		List<TbWtCsmrInfoEntity>  entityList=helpDeskRepository.fetchConsumerDetailsByNameORaddress(orgId, consumerName,consumerAddress);
		entityList.forEach(csmrInfo->{
			TbWtCsmrInfoDTO dto = new TbWtCsmrInfoDTO();
			dto = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(csmrInfo);
			StringBuilder address = new StringBuilder();
			StringBuilder name = new StringBuilder();
			if (csmrInfo.getAddress().getCsAddressLine1() != null
					&& !csmrInfo.getAddress().getCsAddressLine1().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine1()).append(MainetConstants.WHITE_SPACE);
			}
			if (csmrInfo.getAddress().getCsAddressLine2() != null
					&& !csmrInfo.getAddress().getCsAddressLine2().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine2()).append(MainetConstants.WHITE_SPACE);
			}
			if (csmrInfo.getAddress().getCsAddressLine3() != null
					&& !csmrInfo.getAddress().getCsAddressLine3().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine3()).append(MainetConstants.WHITE_SPACE);
			}

			if (csmrInfo.getAddress().getCsAddressLine4() != null
					&& !csmrInfo.getAddress().getCsAddressLine4().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsAddressLine4()).append(MainetConstants.WHITE_SPACE);
			}
			if (csmrInfo.getAddress().getCsPinCode() != null && !csmrInfo.getAddress().getCsPinCode().isEmpty()) {
				address.append(csmrInfo.getAddress().getCsPinCode());
			}
			dto.getAddress().setCsPostalAddressLine1(address.toString());
			if (csmrInfo.getCsName() != null && !csmrInfo.getCsName().isEmpty()) {
				name.append(csmrInfo.getCsName()).append(MainetConstants.BLANK);
			}
			if (csmrInfo.getCsMname() != null && !csmrInfo.getCsMname().isEmpty()) {
				name.append(csmrInfo.getCsMname()).append(MainetConstants.BLANK);
			}
			if (csmrInfo.getCsLname() != null && !csmrInfo.getCsLname().isEmpty()) {
				name.append(csmrInfo.getCsLname()).append(MainetConstants.BLANK);
			}
			dto.setCsName(name.toString());
			if(csmrInfo.getCsLink()!=null && !csmrInfo.getCsLink().isEmpty()) {
				dto.setCsLink(csmrInfo.getCsLink());
			}
			if(csmrInfo.getCsLink() == null || csmrInfo.getCsLink().isEmpty()) {
				dto.setCsLink(MainetConstants.BLANK);
			}
			csmrDtoList.add(dto);
		});
		
		return csmrDtoList;
	}
	
	@Override
	public MeterReadingEntity getMeterReadingEntity(Integer MeterSize) {
	MeterReadingEntity meterReadingEntity =helpDeskRepository.getMeterReadingEntity(MeterSize);
	return meterReadingEntity;
	}
	
	@Override
	public ObjectionDetailsDto fetchConsumerDetailsByConnNoForObjectionEntry( Long orgid , String csCcn) {
		Organisation org = new Organisation();
		org.setOrgid(orgid);
		ObjectionDetailsDto objectionDetailsDto=new ObjectionDetailsDto();
		TbWtCsmrInfoDTO csmrDTO = new TbWtCsmrInfoDTO();
		TbWtOldCcnMasterEntity oldCcnMas = waterRepository.getCcnDetalBtCcnNumWithouLocId(csCcn);
		TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);
		objectionDetailsDto.setObjectionReferenceNumber(csCcn);
		if(csmrInfo !=null) {
			if (csmrInfo.getCsTitle() != null && !csmrInfo.getCsTitle().isEmpty()) {
				String titleCode = CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.valueOf(csmrInfo.getCsTitle()), org).getLookUpCode();
				objectionDetailsDto.setTitle(Long.valueOf(csmrInfo.getCsTitle()));
			}
			if (csmrInfo.getCsEmail() != null && !csmrInfo.getCsEmail().isEmpty()) {
				objectionDetailsDto.seteMail(csmrInfo.getCsEmail());
			}
			if (csmrInfo.getCsEmail() == null && csmrInfo.getAddress().getCsEmailId() != null) {
				objectionDetailsDto.seteMail(csmrInfo.getAddress().getCsEmailId());
			}
			if (csmrInfo.getCsName() != null && !csmrInfo.getCsName().isEmpty()) {
				objectionDetailsDto.setfName(csmrInfo.getCsName());
			}
			if (csmrInfo.getCsMname() != null && !csmrInfo.getCsMname().isEmpty()) {
				objectionDetailsDto.setmName(csmrInfo.getCsMname());
			}
			if (csmrInfo.getCsLname() != null && !csmrInfo.getCsLname().isEmpty()) {
				objectionDetailsDto.setlName(csmrInfo.getCsLname());
			}
			String address=null;
			if (csmrInfo.getAddress().getCsPostalAddressLine1() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine1().isEmpty()) {
				address = csmrInfo.getAddress().getCsPostalAddressLine1();
			}
			if (csmrInfo.getAddress().getCsPostalAddressLine2() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine2().isEmpty()) {
				address += csmrInfo.getAddress().getCsPostalAddressLine2();
			}
			if (csmrInfo.getAddress().getCsPostalAddressLine3() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine3().isEmpty()) {
				address += csmrInfo.getAddress().getCsPostalAddressLine3();
			}
			if (csmrInfo.getAddress().getCsPostalAddressLine4() != null
					&& !csmrInfo.getAddress().getCsPostalAddressLine4().isEmpty()) {
				address += csmrInfo.getAddress().getCsPostalAddressLine4();
			}
			if (csmrInfo.getAddress().getCsPostalPinCode() != null
					&& !csmrInfo.getAddress().getCsPostalPinCode().isEmpty()) {
				address += csmrInfo.getAddress().getCsPostalPinCode();
			}
			if(address != null) {
				objectionDetailsDto.setAddress(address);
			}
			if (csmrInfo.getAddress().getCsPhoneNo() != null) {
				objectionDetailsDto.setMobileNo(csmrInfo.getAddress().getCsPhoneNo().toString());
			}
			if (csmrInfo.getAddress().getCsPhoneNo() == null && csmrInfo.getAddress().getCsAltMobNo() != null) {
				objectionDetailsDto.setMobileNo(csmrInfo.getAddress().getCsAltMobNo().toString());
			}
			if ( csmrInfo.getCsIdn()!= null) {
				objectionDetailsDto.setCsId(csmrInfo.getCsIdn());
			}
		}
		return objectionDetailsDto;
	}
	
	@Override
	public ObjectionDetailsDto fetchCsmrInfoByConnNoForObjectionEntry(Long orgid ,String csCcn,Long locId) {
		
		Organisation org = new Organisation();
		org.setOrgid(orgid);
		ObjectionDetailsDto objectionDetailsDto=new ObjectionDetailsDto();
		TbWtCsmrInfoDTO csmrDTO = new TbWtCsmrInfoDTO();
		TbWtCsmrInfoEntity csmrInfo = waterRepository.getccnDataFromCsmrInfoBNyCcn(csCcn,locId);
		objectionDetailsDto.setObjectionReferenceNumber(csCcn);
		if(csmrInfo !=null) {
			if (csmrInfo.getCsTitle() != null && !csmrInfo.getCsTitle().isEmpty()) {
				String titleCode = CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.valueOf(csmrInfo.getCsTitle()), org).getLookUpCode();
				objectionDetailsDto.setTitle(Long.valueOf(csmrInfo.getCsTitle()));
			}
			if (csmrInfo.getCsEmail() != null && !csmrInfo.getCsEmail().isEmpty()) {
				objectionDetailsDto.seteMail(csmrInfo.getCsEmail());
			}
			if (csmrInfo.getCsEmail() == null && csmrInfo.getAddress().getCsEmailId() != null) {
				objectionDetailsDto.seteMail(csmrInfo.getAddress().getCsEmailId());
			}
			if (csmrInfo.getCsName() != null && !csmrInfo.getCsName().isEmpty()) {
				objectionDetailsDto.setfName(csmrInfo.getCsName());
			}
			if (csmrInfo.getCsMname() != null && !csmrInfo.getCsMname().isEmpty()) {
				objectionDetailsDto.setmName(csmrInfo.getCsMname());
			}
			if (csmrInfo.getCsLname() != null && !csmrInfo.getCsLname().isEmpty()) {
				objectionDetailsDto.setlName(csmrInfo.getCsLname());
			}
			String address=null;
			if (csmrInfo.getAddress().getCsAddressLine1() != null
					&& !csmrInfo.getAddress().getCsAddressLine1().isEmpty()) {
				address = csmrInfo.getAddress().getCsAddressLine1();
			}
			if (csmrInfo.getAddress().getCsAddressLine2()!= null
					&& !csmrInfo.getAddress().getCsAddressLine2().isEmpty()) {
				address += csmrInfo.getAddress().getCsAddressLine2();
			}
			if (csmrInfo.getAddress().getCsAddressLine3() != null
					&& !csmrInfo.getAddress().getCsAddressLine3().isEmpty()) {
				address += csmrInfo.getAddress().getCsAddressLine3();
			}
			if (csmrInfo.getAddress().getCsAddressLine4() != null
					&& !csmrInfo.getAddress().getCsAddressLine4().isEmpty()) {
				address += csmrInfo.getAddress().getCsAddressLine4();
			}
			if (csmrInfo.getAddress().getCsPinCode() != null
					&& !csmrInfo.getAddress().getCsPinCode().isEmpty()) {
				address += csmrInfo.getAddress().getCsPinCode();
			}
			if(address != null) {
				objectionDetailsDto.setAddress(address);
			}
			if (csmrInfo.getAddress().getCsPhoneNo() != null) {
				objectionDetailsDto.setMobileNo(csmrInfo.getAddress().getCsPhoneNo().toString());
			}
			if (csmrInfo.getAddress().getCsPhoneNo() == null && csmrInfo.getAddress().getCsAltMobNo() != null) {
				objectionDetailsDto.setMobileNo(csmrInfo.getAddress().getCsPhoneNo().toString());
			}
			if ( csmrInfo.getCsIdn()!= null) {
				objectionDetailsDto.setCsId(csmrInfo.getCsIdn());
			}
		}
		return objectionDetailsDto;
	}
	
	
	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getDuplicateOnlineReceiptDetails/TrancactionId/{TrancactionId}/flag/{flag}")
	public String getDuplicateOnlineReceiptDetails(@PathParam("TrancactionId") String TrancactionId, @PathParam("flag") String flag,String duplicate,String reprint,String decision) {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = "";
		
			fileName = MainetConstants.DuplicateOnlineReceiptJasperFiles.AQUA_ONLINE_DUPLICATE_RECEIPT.getColDescription();

		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
		Map oParms = new HashMap();
		// RM_RCPTNO
		String[] recptArr = TrancactionId.split(",");
		List<String> rcptIds = Arrays.asList(recptArr);
		oParms.put("transactionId", rcptIds);
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("sReportSourcePath", jrxmlFileLocation);
		oParms.put("mcgm_logo", imgPath);
		if(duplicate!=null && MainetConstants.FlagD.equals(duplicate))
                    oParms.put("duplicate", MainetConstants.FlagD);
                if(reprint!=null && MainetConstants.FlagR.equals(reprint))
                    oParms.put("reprint", MainetConstants.FlagR);
                if(decision!=null && MainetConstants.FlagD.equals(decision)) {
                    oParms.put("FLAG", MainetConstants.FlagD);
                }else if(decision!=null && MainetConstants.FlagR.equals(decision)) {
                    oParms.put("FLAG", MainetConstants.FlagR);
                }
		fileName = generateDuplicateJasperReportPDF(TrancactionId, outputStream, oParms, fileName);
		return fileName;
	}
	
	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getDuplicateOnlineReceiptDetails/TrancactionId/{TrancactionId}/flag/{flag}")
	public String getDuplicateOnlineAuditReceiptDetails(@PathParam("TrancactionId") String TrancactionId, @PathParam("flag") String flag,String duplicate,String reprint,String decision) {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = "";
		
			fileName = MainetConstants.DuplicateReceiptJasperFilesForAuditReciept.AQUA_ONLINE_DUPLICATE_AUDIT_RECEIPT.getColDescription();

		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
		Map oParms = new HashMap();
		// RM_RCPTNO
		String[] recptArr = TrancactionId.split(",");
		List<String> rcptIds = Arrays.asList(recptArr);
		oParms.put("transactionId", rcptIds);
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("sReportSourcePath", jrxmlFileLocation);
		oParms.put("mcgm_logo", imgPath);
		if(duplicate!=null && MainetConstants.FlagD.equals(duplicate))
                    oParms.put("duplicate", MainetConstants.FlagD);
                if(reprint!=null && MainetConstants.FlagR.equals(reprint))
                    oParms.put("reprint", MainetConstants.FlagR);
                if(decision!=null && MainetConstants.FlagD.equals(decision)) {
                    oParms.put("FLAG", MainetConstants.FlagD);
                }else if(decision!=null && MainetConstants.FlagR.equals(decision)) {
                    oParms.put("FLAG", MainetConstants.FlagR);
                }
		fileName = generateDuplicateJasperReportPDF(TrancactionId, outputStream, oParms, fileName);
		return fileName;
	}

    @Override
    public List<RefundAndAdjustmentDTO> getRefundAdjusmentDeposit(String csCcn) {
        List<Object[]> list = helpDeskRepository.getDepositRegisterForRefundAdjustment(csCcn);
        List<RefundAndAdjustmentDTO> dtoList = new ArrayList<>();
        RefundAndAdjustmentDTO dto = null;
        RefundAndAdjustmentDTO dto1 = null;
        BigDecimal zeroAmnt = new BigDecimal("0");
        if (null != list && !list.isEmpty()) {
            for (Object[] data : list) {
                dto= setData(dto, zeroAmnt, data[2], data[3], data[4], "Adjusted");
                dto1=setData(dto1, zeroAmnt, data[5], data[6], data[7], "Refunded");

                if (data[0] != null) {
                    String[] taxIdArray = data[0].toString().split(",");
                    String[] taxAmountArray = null;
                    if (data[1] != null)
                        taxAmountArray = data[1].toString().split(",");
                    if (taxAmountArray != null && taxAmountArray.length == taxIdArray.length) {
                        String advancedTaxId = refundAndAdjustmentRepository.getTaxIdByPrefixDetails(MainetConstants.Water.BILL,
                                MainetConstants.Water.ADVANCE_EXCESS_PAYMENT, MainetConstants.Water.ADVANCE).toString();
                        String secDeptTaxId = refundAndAdjustmentRepository
                                .getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
                                        MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.DEPOSIT_FAILURE)
                                .toString();
                        String tempDeptTaxId = refundAndAdjustmentRepository
                                .getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
                                        MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.TEMPORARY_DEPOSIT)
                                .toString();
                        int count = 0;
                        for (String s : taxIdArray) {
                            BigDecimal taxAmnt = new BigDecimal(taxAmountArray[count]);
                            
                            if (secDeptTaxId.equals(s)) {
                                if (dto != null) {
                                    taxAmnt = setSecDepTax(dto, taxAmnt);
                                }
                                if (dto1 != null) {
                                    taxAmnt = setSecDepTax(dto1, taxAmnt);
                                }
                            }
                            if (tempDeptTaxId.equals(s)) {
                                if (dto != null) {
                                    taxAmnt = setTempDepTax(dto, taxAmnt);
                                }
                                if (dto1 != null) {
                                    taxAmnt = setTempDepTax(dto1, taxAmnt);
                                }
                            }
                            if (advancedTaxId.equals(s) || "0".equals(s)) {
                                if (dto != null) {
                                    taxAmnt = setExcessTax(dto, taxAmnt);
                                }
                                if (dto1 != null) {
                                    taxAmnt = setExcessTax(dto1, taxAmnt);
                                }
                            }

                            count++;
                        }
                    } else {
                        setDefaultValues(dto, zeroAmnt);
                        setDefaultValues(dto1, zeroAmnt);
                    }
                }

                if (dto != null)
                    dtoList.add(dto);
                if (dto1 != null)
                    dtoList.add(dto1);

            }
        }
        return dtoList;
    }

    private BigDecimal setSecDepTax(RefundAndAdjustmentDTO dto, BigDecimal taxAmnt) {
        dto.setSecDepAmnt(taxAmnt);
        if(dto.getRefundSecDepAmnt()!=null)
        taxAmnt = taxAmnt.subtract(dto.getRefundSecDepAmnt());
        dto.setBalSecDepAmnt(taxAmnt);
        return taxAmnt;
    }

    private BigDecimal setTempDepTax(RefundAndAdjustmentDTO dto, BigDecimal taxAmnt) {
        dto.setTempDepAmnt(taxAmnt);
        if(dto.getRefundTempDepAmnt()!=null)
        taxAmnt = taxAmnt.subtract(dto.getRefundTempDepAmnt());
        dto.setBalTempDepAmnt(taxAmnt);
        return taxAmnt;
    }

    private BigDecimal setExcessTax(RefundAndAdjustmentDTO dto, BigDecimal taxAmnt) {
        dto.setExcessAmnt(taxAmnt);
        if(dto.getRefundExcessAmnt()!=null)
        taxAmnt = taxAmnt.subtract(dto.getRefundExcessAmnt());
        dto.setBalExcessAmnt(taxAmnt);
        return taxAmnt;
    }

    private RefundAndAdjustmentDTO setData(RefundAndAdjustmentDTO dto, BigDecimal zeroAmnt, Object exess, Object secDep, Object tempDep,
            String flag) {
        
        if (!(exess == null && secDep == null && tempDep == null)) {
            dto = new RefundAndAdjustmentDTO();
            setDefaultValues(dto, zeroAmnt);
            if (exess != null && !exess.toString().isEmpty()) {
                dto.setRefundExcessAmnt(new BigDecimal(exess.toString()));
            } else {
                dto.setRefundExcessAmnt(zeroAmnt);
            }
            if (secDep != null && !secDep.toString().isEmpty()) {
                dto.setRefundSecDepAmnt(new BigDecimal(secDep.toString()));
            } else {
                dto.setRefundSecDepAmnt(zeroAmnt);
            }
            if (tempDep != null && !tempDep.toString().isEmpty()) {
                dto.setRefundTempDepAmnt(new BigDecimal(tempDep.toString()));
            } else {
                dto.setRefundTempDepAmnt(zeroAmnt);
            }
            dto.setIsRefund(flag);
        }
        return dto;
    }

    private void setDefaultValues(RefundAndAdjustmentDTO dto, BigDecimal zeroAmnt) {
        if (dto != null) {
            dto.setSecDepAmnt(zeroAmnt);
            dto.setTempDepAmnt(zeroAmnt);
            dto.setExcessAmnt(zeroAmnt);
            dto.setBalExcessAmnt(zeroAmnt);
            dto.setBalTempDepAmnt(zeroAmnt);
            dto.setBalSecDepAmnt(zeroAmnt);
        }
    }
    @Override
    public List<Object[]> getContNoAndEmail(Long locId) {
    	
    	List<Object[]> list=null;
    	
    	 list= helpDeskRepository.fetchEmailMobileNoByLocId(locId);
    	 return list;
    	
    }

}