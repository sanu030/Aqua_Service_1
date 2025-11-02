package com.abm.mainet.water.service;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.client.FileNetApplicationClient;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.BillTaxDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.water.dao.MeterCutOffRestorationRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dao.TbMrdataJpaRepository;
import com.abm.mainet.water.dao.WaterDisconnectionRepository;
import com.abm.mainet.water.datamodel.Consumption;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCcnAq9Reading;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.WtMeterReadingMasEntity;
import com.abm.mainet.water.domain.WtMtrDetEntity;
import com.abm.mainet.water.dto.MeterReadingMonthDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillDataDTO;
import com.abm.mainet.water.dto.WaterBillGenErrorDTO;
import com.abm.mainet.water.dto.WtMeterReadingDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.mapper.TbMrdataServiceMapper;
import com.abm.mainet.water.repository.AQ9Repository;
import com.abm.mainet.water.repository.BillMasterJpaRepository;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.repository.TbWtCsmrInfoRepository;

/**
 * Implementation of TbMrdataService
 */
@Primary @Service
public class TbMrdataServiceImpl implements TbMrdataService {

    private static final Logger LOGGER = Logger.getLogger(TbMrdataServiceImpl.class);

    @Resource
    private TbMrdataJpaRepository tbMrdataJpaRepository;

    @Resource
    private NewWaterRepository newWaterRepository;

    @Resource
    private TbMeterMasService tbMeterMasService;

    @Resource
    private IFileUploadService iFileUploadService;

    @Resource
    private TbMrdataServiceMapper tbMrdataServiceMapper;

    @Autowired
    private TbWtBillMasService tbWtBillMasService;

    @Resource
    private MeterCutOffRestorationRepository meterCutOffRestorationRepository;

    @Resource
    private WaterDisconnectionRepository waterDisconnectionRepository;

    @Resource
    private MessageSource messageSource;

    @Resource
    private WaterExceptionalGapService waterExceptionalGapService;

    @Autowired
    IFinancialYearService iFinancialYearService;

    @Autowired
    private WaterCommonService waterCommonService;

    @Resource
    private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;

    @Resource
    private BillMasterJpaRepository billMasterJpaRepository;
    
    @Autowired
    private AQ9Repository aQ9Repository;
    
    @Autowired
	private TbWtCsmrInfoRepository tbCsmrInfoRepository;
    
   /* @Autowired
    private TbMrdataService tbMrdataService;*/

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.TbMrdataService#findWaterRecords( com.abm.mainet.water.dto.MeterReadingDTO)
     */

    // Search method for fethching previous meter reading records
    @Override
    @Transactional(readOnly = true)
    public List<WtMeterReadingDetDTO> findWaterMeterRecords(final WtMeterReadingDetDTO entityDTO,
            final String finYearId, final String dependsOnType, final List<MeterReadingMonthDTO> monthList, Date mrDate) {
        final Organisation organisation = new Organisation();
        organisation.setOrgid(entityDTO.getOrgid());
        /*
         * final Long meteredtype = CommonMasterUtility .getValueFromPrefixLookUp( MainetConstants.NewWaterServiceConstants.METER,
         * MainetConstants.NewWaterServiceConstants.WMN, organisation) .getLookUpId();
         */
        final List<WtMeterReadingDetDTO> dto = new ArrayList<>(0);
        WtMeterReadingDetDTO data = null;

        final List<Object[]> waterList = tbMrdataJpaRepository.findMeterReadingByCcn(entityDTO);

        /*
         * final List<WtMeterReadingMasEntity> newWaterList = newWaterRepository .findNewWaterRecordsForMeterReading(entityDTO,
         * meteredtype);
         */

        if ((waterList != null) && !waterList.isEmpty()) {
            Object[] water = waterList.get(0);// since query is for single connection it will always return list of size
                                              // 1
            data = new WtMeterReadingDetDTO();
            data.setLgIpMac(Utility.getMacAddress());
            data.setCpdMetStatus(0l);
            data.setOrgid(entityDTO.getOrgid());
            if (water[0] != null) {
                data.setCmrCcnId(Long.valueOf(water[0].toString()));
            }
            if (water[1] != null) {
                data.setCsCcn(water[1].toString());
            }
            if (water[2] != null) {
                data.setCsCcnStatus(water[2].toString());
                data.getCsmrInfoDto().setCsCcnStatus(water[2].toString());
            }

            if (water[3] != null) {
                data.setEstWtReq(Double.valueOf(water[3].toString()));
            }

            if (water[4] != null) {
                data.setCmrMeterId(Long.valueOf(water[4].toString()));
            }
            
            if(water[5]!=null) {
                data.setFrquency(Long.valueOf(water[5].toString()));
                data.getCsmrInfoDto().setFqID(Long.valueOf(water[5].toString()));
            }

            if (water[10] != null) {
                data.setCmrPrevReading(Long.valueOf(water[10].toString()));
                data.setCmrPrevRdg(Long.valueOf(water[10].toString()));
            } else if (water[15] != null) {
                data.setCmrPrevRdg(Long.valueOf(water[15].toString())); // For First Time Reading
            } else {
                Object[] reading = tbMrdataJpaRepository.findInitialReading(data.getCmrMeterId());
                if (reading != null) {
                    data.setCmrPrevRdg(Long.valueOf(reading[0].toString()));
                    data.setPrevReadingDate((Date) reading[1]);
                    data.setPrevDate(Utility.dateToString((Date) reading[1]));
                }
            }

            if (water[14] != null) {
                String lookUpDesc = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(water[14].toString()), organisation)
                        .getLookUpCode();
                data.setPrevMtrStatus(lookUpDesc);
            }

            if (water[13] != null) {
                data.setPrevGap(water[13].toString());
            }

            if (water[11] != null) {
                data.setPrevReadingDate((Date) water[11]);
                data.setPrevDate(Utility.dateToString((Date) water[11]));
            } else if (water[16] != null) {
                data.setPrevReadingDate((Date) water[16]);
                data.setPrevDate(Utility.dateToString((Date) water[16]));
            }
            final Calendar cal = Calendar.getInstance();
            // Date currentDate = null;
            if (data.getPrevDate() != null) {
                Date date1 = Utility.stringToDate(data.getPrevDate());
                cal.setTime(date1);
                cal.add(Calendar.DATE, 1);
                date1 = cal.getTime();
                data.setCurrentAddedDate(date1);
            }
            if (water[7] != null) {
                data.setFolio(Long.valueOf(water[7].toString()));
            }

            if (water[17] != null) {
                data.setCmeCmsId(Long.valueOf(water[17].toString()));
            }

            if (water[0] != null) {
                data.getCsmrInfoDto().setCsIdn(Long.valueOf(water[0].toString()));
            }
            if (water[1] != null) {
                data.getCsmrInfoDto().setCsCcn(water[1].toString());
            }
            if (water[4] != null) {
                data.getCsmrInfoDto().setCsMeterId(Long.valueOf(water[4].toString()));
            }
            if (water[18] != null) {
                data.getCsmrInfoDto().setCsName(water[18].toString());
            }
            if (water[19] != null) {
                data.getCsmrInfoDto().setCsMname(water[19].toString());
            }
            if (water[20] != null) {
                data.getCsmrInfoDto().setCsLname(water[20].toString());
            }
            if (water[21] != null) {
                data.getCsmrInfoDto().setCsEmail(water[21].toString());
            }
            if (water[22] != null) {
                data.getCsmrInfoDto().setCsNoOfUsers(Long.valueOf(water[22].toString()));
            }
            if (water[23] != null) {
                data.getCsmrInfoDto().setCsNoOfTaps(Long.valueOf(water[23].toString()));
            }

            if (water[24] != null) {
                data.getCsmrInfoDto().setCsMeteredCcn(Long.valueOf(water[24].toString()));
                data.setMeterType(CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(water[24].toString()), organisation)
                        .getLookUpCode());

            }

            if (water[25] != null) {
                data.getCsmrInfoDto().setCsCcnSize(Long.valueOf(water[25].toString()));
            }
            if (water[26] != null) {
                data.getCsmrInfoDto().setCsNoOfFamlies(Long.valueOf(water[26].toString()));
            }
            if (water[27] != null) {
                data.getCsmrInfoDto().setRateCode(water[27].toString());
                data.getCsmrInfoDto().setCsRateCode(Long.valueOf(water[27].toString()));
            }
            if (water[28] != null) {
                data.getCsmrInfoDto().setBillingRule(water[28].toString());
            }
            if (water[29] != null) {
                data.getCsmrInfoDto().setCsTrmGroup1(Long.valueOf(water[29].toString()));
            }
            if (water[30] != null) {
                data.getCsmrInfoDto().setCsTrmGroup2(Long.valueOf(water[30].toString()));
            }
            if (water[31] != null) {
                data.getCsmrInfoDto().setCsTrmGroup3(Long.valueOf(water[31].toString()));
            }
            if (water[32] != null) {
                data.getCsmrInfoDto().setCsTrmGroup4(Long.valueOf(water[32].toString()));
            }
            if (water[33] != null) {
                data.getCsmrInfoDto().setCsTrmGroup5(Long.valueOf(water[33].toString()));
            }
            if (water[34] != null) {
                data.getCsmrInfoDto().setGroupCategory(Long.valueOf(water[34].toString()));
            }
            if (water[35] != null) {
                data.getCsmrInfoDto().setGroupCode(water[35].toString());
            }
            if (water[36] != null) {
                data.getCsmrInfoDto().setNoOfFlats(Long.valueOf(water[36].toString()));
            }
            if (water[37] != null) {
                data.setPrevDays(Long.valueOf(water[37].toString()));
            }

            if (water[38] != null) {
                data.setMeterOwner(Long.valueOf(water[38].toString()));
            }

            if (water[39] != null) {
                data.setSlumOrNonSlum(CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(water[39].toString()), organisation)
                        .getLookUpCode());
            }
            if (water[29] != null) {
                data.setTariffGroup(Long.valueOf(water[29].toString()));
            }
            if (water[40] != null) {
                data.getCsmrInfoDto().setSewerageChrAlwd(Long.valueOf(water[40].toString()));
            }
            if (water[41] != null) {
                data.setActionFlag(water[41].toString());
                LOGGER.info("findWaterMeterRecords method  data.getActionFlag="+data.getActionFlag());
            }
            if (water[42] != null && water[42] != "") {
                data.getCsmrInfoDto().setCsQuotaKl(Long.valueOf(water[42].toString()));
            }
            /*
             * if (water[40] != null) { data.setBillFlag(water[40].toString()); }
             */

            // Check if any of the bills of this connection are pending approval, if pending set cut-restore flag to F
            Long mtrId = null;
            if (water[9] != null) {
                mtrId = Long.valueOf(water[9].toString());
            }
            data.setDummyCmrId(mtrId);
            LOGGER.info("findWaterMeterRecords method  mtrId="+mtrId);
            // Query for fetching bill in the flagging
            //TbWtBillMasEntity flagCount = tbWtBillMasJpaRepository.checkBillFlagForConnection(
             //       mtrId);
            //Query changed as per shamik defect #98655
            Long cmrCcnId=null;
            if(water[8] != null) {
            cmrCcnId=Long.valueOf(water[8].toString()).longValue();
            }
            Long bmCycleId=null;
            if(water[12] !=null) {
            	bmCycleId=Long.valueOf(water[12].toString()).longValue();
            }
            Long cmrFyId  = null;
            if(water[43] != null) {
            	cmrFyId=Long.valueOf(water[43].toString()).longValue();
            }
            if(water[44] != null) {
                data.getCsmrInfoDto().setCsFromDt((Date)water[44]);
            }
            if(water[45] != null) {
                data.getCsmrInfoDto().setCsToDt((Date)water[45]);
            }
            TbWtBillMasEntity flagCount = tbWtBillMasJpaRepository.checkBillFlagForConnectionIsNotApproved(
            		cmrCcnId,bmCycleId,cmrFyId);
            if (flagCount != null&& !flagCount.getBmAuthFlag().equals(MainetConstants.FlagY)) {
                data.setCutRestoreFlag(MainetConstants.FlagF + MainetConstants.operator.LEFT_BRACKET
                        + MainetConstants.DesignationAuthCode.fromValue(flagCount.getBmAuthFlag())
                        + MainetConstants.operator.RIGHT_BRACKET);
                LOGGER.info("findWaterMeterRecords method  CutRestoreFlag="+data.getCutRestoreFlag());
            } 
            // Defect. #121991
            List<TbWtBillMasEntity> pendingBill = tbWtBillMasJpaRepository.checkAllBillFlagForConnection(entityDTO.getCsCcn());
            if (pendingBill != null && !pendingBill.isEmpty()) {
                data.setBillingFlag(pendingBill.get(0).getBmAuthFlag());
            } else {
                data.setBillingFlag(MainetConstants.FlagY);
            }
            if (data.getCutRestoreFlag() == null) {
                String Status = data.getCsCcnStatus();

                if (Status != null && Status.endsWith(MainetConstants.CX)) {
                    data.setCutRestoreFlag(MainetConstants.FlagP);
                }
            }

            Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOK, "MST", organisation)
                    .getLookUpId();
            Long nomLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.NOM, "MST", organisation)
                    .getLookUpId();
            Long cofLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.COF, "MST", organisation)
                    .getLookUpId();
            data.setMokId(lookUpId);
            Long meterId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MLS, "MST", organisation)
                    .getLookUpId();
            if (MainetConstants.NewWaterServiceConstants.NON_METER.equals(data.getMeterType())) {
                data.setCpdMetStatus(meterId);
            }

            if (data.getCmrCcnId() != null) {
                // Finding cut status in current cycle
                findCutStatusForCurrentCycle(data, data.getCmrCcnId(), data.getPrevReadingDate(), mrDate);

                if (!MainetConstants.NewWaterServiceConstants.NON_METER.equals(data.getMeterType())) {
                    if (data.getCutRestoreFlag() != null
                            && data.getCutRestoreFlag().equals(MainetConstants.FlagC)
                            && !MainetConstants.FlagY.equals(data.getCutStatusAfterNom())) {
                        data.setCpdMetStatus(nomLookupId);
                    }
                } else if (MainetConstants.NewWaterServiceConstants.NON_METER.equals(data.getMeterType())) {
                    if (data.getCutRestoreFlag() != null
                            && data.getCutRestoreFlag().equals(MainetConstants.FlagC)
                            && !MainetConstants.FlagY.equals(data.getCutStatusAfterNom())) {
                        data.setCpdMetStatus(meterId);
                    }
                }
            }

            // Defect #10802
            // For meter removal Piece billing should be done with NOM status
            String aq8Reason = "";
            if (data.getAq8ReasonId() != null) {
                // other field to be used for AQ8 reason code instead of cpdValue
                aq8Reason = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(data.getAq8ReasonId(), organisation)
                        .getOtherField();
                data.setAq8ReasonCode(aq8Reason);
            }

            // For Meter Removal or meter Lost cases NOM meter status by default has to shown
            if (data.getAq8ReasonForMVP() != null && (MainetConstants.MVP.equals(data.getAq8ReasonForMVP())
                    || MainetConstants.MRT.equals(data.getAq8ReasonForMVP())
                    || MainetConstants.MRC.equals(data.getAq8ReasonForMVP())
                    || MainetConstants.MST.equals(data.getAq8ReasonForMVP())
                    || MainetConstants.MNF.equals(data.getAq8ReasonForMVP())
                    || MainetConstants.MRO.equals(data.getAq8ReasonForMVP()))) {
                data.setCpdMetStatus(nomLookupId);
            } else if (data.getCutRestoreFlag() != null && data.getCutRestoreFlag().equals(MainetConstants.FlagP)) {
                data.setCpdMetStatus(cofLookupId);
            } /*
               * else if (data.getPrevMtrStatus() != null && data.getPrevMtrStatus().equals(MainetConstants.NOM)) {
               * data.setCpdMetStatus(cofLookupId); } else if (data.getCutRestoreFlag() != null &&
               * data.getCutRestoreFlag().equals(MainetConstants.FlagD) && data.getPrevMtrStatus() != null &&
               * (data.getPrevMtrStatus().equals(MainetConstants.COF))) { data.setCpdMetStatus(cofLookupId); }
               */
            else if (MainetConstants.FlagY.equals(data.getCutStatusAfterNom())) {
                data.setCpdMetStatus(cofLookupId);
            } else if (MainetConstants.FlagY.equals(data.getCutStatusAfterNom())
                    && MainetConstants.NewWaterServiceConstants.NON_METER.equals(data.getMeterType())) {
                data.setCpdMetStatus(cofLookupId);
            }

            if (cofLookupId.equals(data.getCpdMetStatus())) {
                data.setMtrRead(0l);
                data.setCofFlag(MainetConstants.COF);
            } else if (meterId.equals(data.getCpdMetStatus())) {
                data.setMtrRead(0l);
            }
            
            //If last reading was ammended then previous data should come form amendmend table(aq9 table) instead of meter reading table
            if(data.getDummyCmrId()!=null) {
	            //TbWtCcnAq9Reading aq9Reading=  aQ9Repository.findByAqCmrId(data.getDummyCmrId());
            	TbWtCcnAq9Reading aq9Reading=null;
            	//defect #98655
            	List<TbWtCcnAq9Reading> aq9ReadingList=  aQ9Repository.findByAqCmrIdOrderBycreatedDate(data.getDummyCmrId());
            	if(aq9ReadingList.size()>0) {
            	 aq9Reading = aq9ReadingList.get(0);
            	}
	            if(aq9Reading!=null) {
	            data.setPrevGap(aq9Reading.getAqGapId());
		            String lookUpDesc = CommonMasterUtility
		                    .getNonHierarchicalLookUpObject(aq9Reading.getAqMstatId(), organisation)
		                    .getLookUpCode();
		            data.setPrevMtrStatus(lookUpDesc);
		            data.setCmrPrevRdg(aq9Reading.getAqLastReading());
	            }
            }
            data.getCsmrInfoDto().setMeterReadingDto(data);
            dto.add(data);

        }

        return dto;
    }

    /**
     * @param mmMtnid
     * @param orgid
     * @param long1
     * @return
     */
    public boolean isMeterCutRestoration(final Long csIdn, final Long mmMtnid, final Long orgid, final String flag) {
        final Object[] data = meterCutOffRestorationRepository.getCutOffReadingAndDate(csIdn, mmMtnid, orgid, flag);
        if (data != null) {
            return true;
        }
        return false;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbMrdataService# getWaterRecordsForViewDetails(java.lang.Long,
     * com.abm.mainet.common.domain.Organisation)
     */
    @Override
    @Transactional(readOnly = true)
    public TbMeterMas getWaterRecordsForViewDetails(final Long meterMasId, final long organisation) {
        final TbMeterMas meterMas = tbMeterMasService.findById(meterMasId, organisation);
        return meterMas;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.TbMrdataService#saveMeterReadingData (java.util.List)
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
    public Map<Long, WaterBillDataDTO> saveWaterMeterReadingData(final List<WtMeterReadingDetDTO> entityList,
            final Date mrdDate, final Organisation organisation, final List<MeterReadingMonthDTO> monthDto,
            final String changeCycle, final Long empId, final List<Long> csIdn, String isSave,
            Map<Long, WaterBillGenErrorDTO> errorListMap, Map<Long, WaterBillDataDTO> billCalculated,
            TbWtCsmrInfoEntity tbWtCsmrInfoEntity, Map<Long, WtMeterReadingDetDTO> readingMap, boolean isUpdated) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicBoolean mokCalCheck = new AtomicBoolean(false);

        if ((entityList != null) && !entityList.isEmpty()) {
        	
        	 if (isSave.equals(MainetConstants.FlagY) && !isUpdated) {
             	tbWtBillMasService.checkIfBillIsAlreadyGenertedForSameYearAndCycle(billCalculated, errorListMap);
             	if(!errorListMap.isEmpty()) {
             		return  billCalculated;
             	}
        	 }
        	 
        	//Billing Method Prefix -- WFB
        	
            final List<LookUp> lookUpVal = CommonMasterUtility.getListLookup(PrefixConstants.WATERMODULEPREFIX.WFB,
                    organisation);
            LookUp lookUpBillingSchedule = null;
            for (final LookUp lookUp : lookUpVal) {
                if (PrefixConstants.IsLookUp.STATUS.YES.equals(lookUp.getDefaultVal())) {
                    lookUpBillingSchedule = lookUp;
                    break;
                }
            }
            final LookUp lookUpBilling = lookUpBillingSchedule;
            final String metered = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.NewWaterServiceConstants.METER,
                            MainetConstants.NewWaterServiceConstants.WMN, organisation)
                    .getDescLangFirst();
            final Map<Long, List<WtMtrDetEntity>> tbMrdataEntityData = meterReadingDataByCsidnAndOrgId(csIdn,
                    organisation.getOrgid(), entityList.get(0).getCmrId());

            final WtMtrDetEntity wtMtrDetEntity = new WtMtrDetEntity();
            List<TbWtCsmrInfoDTO> csmrDtoList = new ArrayList<>();

            entityList.stream().filter(data -> data.getMtrRead() != null).forEach(mtrReading -> {
                // isSave = 'N' , only calculate and do not save
                if (isSave.equals(MainetConstants.FlagN)) {
                    mtrReading.setOrgid(organisation.getOrgid());
                    mtrReading.setUserId(empId);
                    // data.setLangId(MainetConstants.ENGLISH);
                    mtrReading.setLmoddate(new Date());
                    // data.setCmrCcnId();
                    mtrReading.setLgIpMac(Utility.getMacAddress());
                    WtMtrDetEntity firstRecord = null;

                    Date readingUpto = null;
                    final List<WtMtrDetEntity> tbMrdataEntityById = tbMrdataEntityData.get(mtrReading.getCmrCcnId());
                    // Setting Previous 12 Reading Records
                    if ((tbMrdataEntityById != null) && !tbMrdataEntityById.isEmpty()) {
                        firstRecord = tbMrdataEntityById.get(0);
                        setPrevious12Records(mtrReading, firstRecord);
                    }

                    mtrReading.setLgIpMac(Utility.getMacAddress());
                    mtrReading.setLmoddate(new Date());
                    mtrReading.setUserId(empId);
                    mtrReading.setOrgid(organisation.getOrgid());
                    mtrReading.setCmrLstReadingDate(mrdDate);
                    // Method for finding cur or restore staus in the current cycle
                    // getAq8CutRestoreReasonCode(mtrReading, mrdDate);
                    Long mokId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOK, "MST", organisation)
                            .getLookUpId();
                    Long motId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOT, "MST", organisation)
                            .getLookUpId();
                    if ((mtrReading.getCpdMetStatus().equals(mokId) || mtrReading.getCpdMetStatus().equals(motId))
                            && !MainetConstants.FlagR.equals(mtrReading.getRestoreFlag())) {
                    	// calculate average consumption and MOK Consumption of last 12 meterReding
                        caluculateAjaForMokAndMot(mtrReading, organisation, errorListMap);
                        mokCalCheck.set(true);
                    }
                    if (errorListMap == null || errorListMap.isEmpty()) {
                    	// get No of Days , Consumption and GapCode 
                        final List<Object> values = getNoOfDaysAndConsumption(mtrReading, organisation, monthDto,
                                lookUpBilling, changeCycle, metered, readingUpto, null,errorListMap);
                        if ((values != null) && !values.isEmpty()) {
                        	LOGGER.info("----------------------------For the connection " + mtrReading.getCsCcn()+" meter sataus is "+values.get(0)+" and no of days is"
                        			+ " "+values.get(1)+" and Consumption is "+values.get(2)+"-----------------------");
                            if (values.get(0) != null) {
                                mtrReading.setCpdGap(values.get(0).toString());
                            }
                            if (values.get(1) != null) {
                                mtrReading.setCmrNoOfDays(Long.valueOf(values.get(1).toString()));

                            }
                          //Enhancement #149163 validation message System should not allow to generate the bill on zero number of days.
                            if (mtrReading.getCmrNoOfDays() != null && mtrReading.getCmrNoOfDays() == 0) {
                            WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
                            wtErrDto.setErrMsg(mtrReading.getCsCcn()+" this connection number is have zero no of days" );
                            errorListMap.put(mtrReading.getCmrCcnId(), wtErrDto);
                            }
                            //Enhancement #108840 validation message in meter reading for minus number of Days
                            if (mtrReading.getCmrNoOfDays() != null && mtrReading.getCmrNoOfDays() < 0) {
                            WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
                            wtErrDto.setErrMsg("Not Allow for the connection " + mtrReading.getCsCcn()+" no of days is "+values.get(1)+" minus number of days" );
                            errorListMap.put(mtrReading.getCmrCcnId(), wtErrDto);
                            }
                          //Defect. #110881 ccn=RCT4761000
                            String mtrStatusCode = CommonMasterUtility
                                    .getNonHierarchicalLookUpObject(mtrReading.getCpdMetStatus(), organisation).getLookUpCode();
                            if(MainetConstants.FlagC.equals(mtrReading.getCutRestoreFlag()) && MainetConstants.NOM.equals(mtrStatusCode) && mtrReading.getCpdGap().equals(MainetConstants.C10)) {
                            	Object[] PrevRedDet= getLastMeterReadingCycleId(mtrReading.getCmrCcnId());
                            	WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
                            	if(mtrReading.getValidationForNoOfDays()!=null && mtrReading.getValidationForNoOfDays()>105) {
                            		wtErrDto.setErrMsg((ApplicationSession.getInstance().getMessage("water.NoOfDaysValidForQuaterly.print")));
                            		errorListMap.put(mtrReading.getCmrCcnId(), wtErrDto);
                                  }
                                if (PrevRedDet != null) {
                                	if(PrevRedDet[0]!=null) {
                                        boolean prevCycleReading = findPreviousCycleReading(mtrReading.getFrquency(),
                                        		Long.valueOf(PrevRedDet[0].toString()), mtrReading.getCycle());
                                        if (!prevCycleReading) {
                                        	wtErrDto.setErrMsg(ApplicationSession.getInstance().getMessage("wwater.previous.reading"));
                                        	errorListMap.put(mtrReading.getCmrCcnId(), wtErrDto);
                                            
                                        }
                                        if(PrevRedDet[1]!=null) {
                                        	boolean isbillOfLastCycle= tbWtBillMasService.isBillGeneretedForPreviousCycle(Long.valueOf(PrevRedDet[0].toString()), Long.valueOf(PrevRedDet[1].toString()),
                                        			mtrReading.getCmrCcnId());
                                        	if(!isbillOfLastCycle) {
                                        		wtErrDto.setErrMsg(ApplicationSession.getInstance().getMessage("wwater.previous.reading.bill"));
                                        		errorListMap.put(mtrReading.getCmrCcnId(), wtErrDto);
                                        		
                                        	}
                                        }
                                	}
                                }
                            }
                            mtrReading.setNegativeCsmpFlag(MainetConstants.FlagN);
                            if (values.get(2) != null) {
                                if (Double.valueOf(values.get(2).toString()) < 0d) {
                                    mtrReading.setCmrConsumption(0d);
                                    if (mtrReading.getCpdMetStatus().equals(mokId)) {
                                        mtrReading.setNegativeCsmpFlag(MainetConstants.FlagY);
                                    }
                                } else {
                                    mtrReading.setCmrConsumption(Double.valueOf(values.get(2).toString()));
                                }
                            }
                            if(!(mokCalCheck.get())) {
                         // Enhancement #88759 calculation of consumption for non MOK meter status of last 12 meterReding
                            	String ccnStatusCode = CommonMasterUtility
                                        .getNonHierarchicalLookUpObject(mtrReading.getCpdMetStatus(), organisation).getLookUpCode();
                            	String ownerDesc = CommonMasterUtility.getNonHierarchicalLookUpObject(mtrReading.getMeterOwner(), organisation)
                                        .getLookUpCode();
                            	//Enhancement #135828 bellow if condition is commented
                            	/*if (!(ccnStatusCode.equals(MainetConstants.EXM)) && !(ccnStatusCode.equals(MainetConstants.MMR))
                                        && !(ccnStatusCode.equals(MainetConstants.TPR)) && !(ccnStatusCode.equals(MainetConstants.RVS)))
                                {  */        
                            		//defect #98881 COF and C10 not allow to enter
                            		if((!(ccnStatusCode.equals(MainetConstants.COF)) || !(mtrReading.getCpdGap().equals("C10"))) 
                            				&& mtrReading.getCsmrInfoDto().getCsMeteredCcn().toString().equals("3651")){
                            			//defect #99528 allow bellow 5 condition only
                            			if((ccnStatusCode.equals("NAP") || ccnStatusCode.equals("NAT")  || ccnStatusCode.equals(MainetConstants.PER) 
                            					|| ccnStatusCode.equals(MainetConstants.NOM) || ccnStatusCode.equals("RNR") || ccnStatusCode.equals(MainetConstants.EXM)
                            			|| ccnStatusCode.equals(MainetConstants.MMR) || ccnStatusCode.equals(MainetConstants.TPR) ||ccnStatusCode.equals(MainetConstants.RVS))
                            					&& mtrReading.getCpdGap().equals("C10") )
                           calculateCunsumptionForNonMokAndNonMOTMtrStatus(mtrReading, organisation, errorListMap);
                            		}
                            	//}
                            }
                        } else {
                            WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
                            wtErrDto.setErrMsg("Rule Not Found For Consumption/No of Days Calculation");
                            errorListMap.put(mtrReading.getCmrCcnId(), wtErrDto);
                        }

                        // Method for calculating 25% charges if applicable
                        get25PercentConsumptionCalculation(mtrReading, organisation);
                        
                        // Method for calculating 100% charges if applicable
                        get100PercentConsumptionCalculation(mtrReading, organisation);

                        // Long finYearId = iFinancialYearService.getFinanceYearId(mrdDate);
                        Long cycleId = mtrReading.getCycle();
                        mtrReading.setIsDeleted("N");
                        mtrReading.setCmrFyId(mtrReading.getFinYear());
                        mtrReading.setCmrCycleId(cycleId);
                        mtrReading.setCmrRdgApproved("Y");
                        mtrReading.setPrevReadingDate(mtrReading.getPrevReadingDate());
                        mtrReading.getCsmrInfoDto().setMeterReadingDto(mtrReading);
                        csmrDtoList.add(mtrReading.getCsmrInfoDto());
                    }
                } else if (isSave.equals(MainetConstants.FlagY)) {
                    BeanUtils.copyProperties(mtrReading, wtMtrDetEntity);
                    csmrDtoList.add(mtrReading.getCsmrInfoDto());
                    wtMtrDetEntity.setCmrLstRdg(Double.valueOf(mtrReading.getMtrRead()));
                    if(mtrReading.getCmrPrevRdg()!=null && mtrReading.getCmrPrevRdg()!=0d) {
                    	wtMtrDetEntity.setCmrPrevRdg(Double.valueOf(mtrReading.getCmrPrevRdg()));
                    }else {
                    	wtMtrDetEntity.setCmrPrevRdg(0d);
                    }
                    mtrReading.setSelectedFlag(MainetConstants.FlagS);
                    wtMtrDetEntity.setC01Flag(MainetConstants.N_FLAG);
                    if (isUpdated) {

                        // update meter reading
                        entityList.stream().filter(data -> data.getMtrRead() != null).forEach(readingdto -> {
                            readingdto.setUpdatedBy(empId);
                            readingdto.setUpdatedDate(new Date());
                            WtMtrDetEntity reading = tbMrdataJpaRepository.fetchMeterReadingData(readingdto.getCmrId(),
                                    organisation.getOrgid());
                            reading.setCpdGap(readingdto.getCpdGap());
                            reading.setCmrConsumption(readingdto.getCmrConsumption());
                            reading.setCmrNoOfDays(readingdto.getCmrNoOfDays());
                            reading.setCpdMetStatus(readingdto.getCpdMetStatus());
                            reading.setCmrLstRdg(readingdto.getCmrLstRdg());
                            reading.setCmrLstReadingDate(readingdto.getCmrLstReadingDate());
                            reading.setCmrLstRdg(Double.valueOf(readingdto.getMtrRead()));
                            reading.setExtraConsumption(readingdto.getExtraConsumption());
                            if (MainetConstants.Y_FLAG.equals(readingdto.getC01Flag())) {
                                reading.setC01Flag(MainetConstants.Y_FLAG);
                            } else {
                                reading.setC01Flag(MainetConstants.N_FLAG);
                            }
                            updateMeterReading(reading, organisation);// if not in use then delete repo method
                        });

                    } else {
                        WtMtrDetEntity wtMtrDetEntitySaved = tbMrdataJpaRepository.saveWtTbMrDataEntity(wtMtrDetEntity);
                        readingMap.get(wtMtrDetEntity.getCmrCcnId()).setCmrId(wtMtrDetEntitySaved.getCmrId());
                    }
                }
                /*
                 * if (flag.equals(MainetConstants.FlagY)) { BeanUtils.copyProperties(mtrReading, wtMtrDetEntity);
                 * wtMtrDetEntity.setCmrLstRdg(Double.valueOf(mtrReading.getMtrRead()));
                 * mtrReading.setSelectedFlag(MainetConstants.FlagS); WtMtrDetEntity wtMtrDetEntitySaved =
                 * tbMrdataJpaRepository.saveWtTbMrDataEntity(wtMtrDetEntity);
                 * readingMap.get(wtMtrDetEntity.getCmrCcnId()).setCmrId(wtMtrDetEntitySaved. getCmrId()); }
                 */
                atomicBoolean.set(true);
            });

            if (!isSave.equals(MainetConstants.FlagY) && (errorListMap == null || errorListMap.isEmpty())) {
                Map<Long, WaterBillDataDTO> newBill = null;
                TbWtCsmrInfoDTO csmrinfo = csmrDtoList.get(0);
                String Status = csmrinfo.getCsCcnStatus().substring(0, 2);
                String cofStatus = null;
                if (csmrinfo.getMeterReadingDto().getCpdMetStatus() != null) {
                    cofStatus = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(csmrinfo.getMeterReadingDto().getCpdMetStatus(), organisation)
                            .getLookUpCode();
                    csmrinfo.getMeterReadingDto().setCofFlag(cofStatus);
                }
                //Enhancement #175946 -- reverting as department want this functionality on hold
          /*      if ((Status.matches("MN")
                        && PrefixConstants.billingRuleTelescopic.contains(csmrDtoList.get(0).getBillingRule()))) {
                    Long noOfDays = csmrDtoList.get(0).getMeterReadingDto().getCmrNoOfDays();
                        for(Entry<Long, WtMeterReadingDetDTO> dto :  readingMap.entrySet()) {
                            Long nod=dto.getValue().getCmrNoOfDays();
                            String ccnStatus=dto.getValue().getCsCcnStatus().substring(0,2);
                            if(noOfDays!=null && !noOfDays.equals(nod) && !(ccnStatus.equals(MainetConstants.CCN_STATUS.SUB) || ccnStatus.equals(MainetConstants.CCN_STATUS.CP))) {
                                WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
                                wtErrDto.setErrMsg("No of Days Of family Connections Bills are different");
                                errorListMap.put(csmrDtoList.get(0).getMeterReadingDto().getCmrCcnId(), wtErrDto);
                                break;
                            }
                        }                   
                }*/
           
                LOGGER.info("----------------------------while checking condition  bills for billCalculated  variables are Status=: "+Status + " BillingRule=: "+csmrDtoList.get(0).getBillingRule() +
                		"cofFlag=:"+csmrinfo.getMeterReadingDto().getCofFlag() +" isUpdated=:"+isUpdated);
                /* this condition is for non-additional with non-telescopic connection */
                if ((!Status.matches("M[A-Z&&[^N]].*")
                        || !PrefixConstants.billingRuleTelescopic.contains(csmrDtoList.get(0).getBillingRule()))
                        && !MainetConstants.COF.equals(csmrinfo.getMeterReadingDto().getCofFlag())) {
                	LOGGER.info("----------------------------checking condition  bills for billCalculated with status, BillingRule and cofFlag: ");
                    // Defect #12213
                    readingMap.put(csmrinfo.getCsIdn(), csmrinfo.getMeterReadingDto());
                    newBill = tbWtBillMasService.billCalculationAndGeneration(organisation, errorListMap, csmrDtoList,
                            "Bill gneration", empId, 1, "ip Address", tbWtCsmrInfoEntity, readingMap, isUpdated);
                    billCalculated.putAll(newBill);
                    waterChargesByCsidn(entityList, newBill);
                } /* this condition is for cut off connection interest calculation only */
                else if (MainetConstants.COF.equals(csmrinfo.getMeterReadingDto().getCofFlag())) {
                	LOGGER.info("----------------------------checking condition  bills for billCalculated with cofFlag: ");
                    newBill = tbWtBillMasService.updateInterestForCOFBill(csmrinfo, organisation, "Bill gneration",
                            empId);
                    billCalculated.putAll(newBill);
                    waterChargesByCsidn(entityList, newBill);
                } /* this condition is for additional with telescopic connection in edit mode calculation */
                else if ((Status.matches("M[A-Z&&[^N]].*")
                        && PrefixConstants.billingRuleTelescopic.contains(csmrDtoList.get(0).getBillingRule()))
                        && !MainetConstants.COF.equals(csmrinfo.getMeterReadingDto().getCofFlag()) && isUpdated) {
                	LOGGER.info("----------------------------checking condition  bills for billCalculated with status, BillingRule, cofFlag and  isUpdated: ");
                    readingMap.put(csmrinfo.getCsIdn(), csmrinfo.getMeterReadingDto());
                    newBill = tbWtBillMasService.billCalculationAndGeneration(organisation, errorListMap, csmrDtoList,
                            "Bill gneration", empId, 1, "ip Address", tbWtCsmrInfoEntity, readingMap, isUpdated);
                    billCalculated.putAll(newBill);
                    waterChargesByCsidn(entityList, newBill);
                }
            } else {
            	LOGGER.info("----------------------------while saving  bills for connection: "+entityList.get(0).getCsCcn() + " issave flag "+isSave);

            	if (isSave.equals(MainetConstants.FlagY)) {

            		// Added for Consumption not found issue while meter reading
            		boolean nullCheckForBillDto = true;
            		String connectionStatus = csmrDtoList.get(0).getCsCcnStatus().substring(0, 2);
            		
            		// Bill Data can null for the conditions given below
            		if (connectionStatus.matches("M[A-Z&&[^N]].*") && PrefixConstants.billingRuleTelescopic.contains(csmrDtoList.get(0).getBillingRule()))
            			nullCheckForBillDto = false;
            		
            		setMeterReadingMasterIdAndFlag(billCalculated, readingMap);
            		Long locId = entityList.get(0).getLocId();

            		// Added for entry issue with billMas table in Meter Reading
            		if (nullCheckForBillDto && billCalculated.isEmpty()) {
            			throw new FrameworkException("Error in saveWaterMeterReadingData() method.DTO can not be null. Please proceed again..");
            		}
            		billCalculated = tbWtBillMasService.saveandUpdateBills(billCalculated, isUpdated, locId);
            		tbWtBillMasService.insertIntoErrorTable(organisation, errorListMap, empId);
            	}
            }
            
        }
        return billCalculated;

    }

    private void setMeterReadingMasterIdAndFlag(Map<Long, WaterBillDataDTO> billCalculated,
            Map<Long, WtMeterReadingDetDTO> readingMap) {
        List<String> desgList = new ArrayList<>(0);
        billCalculated.forEach((csidn, billupdated) -> {
            if (billupdated.getBillData() != null && !billupdated.getBillData().isEmpty()) {
                TbBillMas latestBill = billupdated.getBillData().get(billupdated.getBillData().size() - 1);
                if (latestBill.getBmAuthFlag() != null && !latestBill.getBmAuthFlag().equals(MainetConstants.FlagY))
                    desgList.add(MainetConstants.DesignationAuthCode.fromValue(latestBill.getBmAuthFlag()));
                latestBill.setMtrReadingId(readingMap.get(csidn).getCmrId());
            }
        });
        setHigherDesgForBillFlag(billCalculated, desgList);
    }

    private void setHigherDesgForBillFlag(Map<Long, WaterBillDataDTO> billCalculated, List<String> desgList) {
        String desg = getHigherDesgForBill(desgList);
        billCalculated.forEach((csidn, billupdated) -> {
            if (billupdated.getBillData() != null && !billupdated.getBillData().isEmpty()) {
                TbBillMas latestBill = billupdated.getBillData().get(billupdated.getBillData().size() - 1);
                latestBill.setBmAuthFlag(desg);
                if(!MainetConstants.FlagY.equals(desg)) {
                latestBill.setBmBillApproveBy(null);//Enhancement #153304
                latestBill.setBmBillApproveDate(null);
                }
            }
        });
    }

    // this method returns the flag bill with higher designation flag and if no flag
    // then bill is approve
    private String getHigherDesgForBill(List<String> desgList) {
        String desg = MainetConstants.FlagY;
        if (desgList.contains(MainetConstants.Designation_Code.DYHE)) {
            desg = MainetConstants.DesignationAuthCode.DYHE.getValue();
        } else if (desgList.contains(MainetConstants.Designation_Code.EEWW)) {
            desg = MainetConstants.DesignationAuthCode.EEWW.getValue();
        } else if (desgList.contains(MainetConstants.Designation_Code.AEWW)) {
            desg = MainetConstants.DesignationAuthCode.AEWW.getValue();
        } else if (desgList.contains(MainetConstants.Designation_Code.MeterSupredendent)) {
            desg = MainetConstants.DesignationAuthCode.AO.getValue();
        } else if (desgList.contains(MainetConstants.Designation_Code.MeterSupervisor)) {
            desg = MainetConstants.DesignationAuthCode.MS.getValue();
        }
        return desg;
    }

    /*
     * void getAq8CutRestoreReasonCode(WtMeterReadingDetDTO mtrReading, Date mrdDate) { // Fetching Cut table Data Object[]
     * getctCode = tbMrdataJpaRepository.getAq8ReasonCodeByCsId(mtrReading.getCmrCcnId()); if (getctCode != null) { if
     * (getctCode[2] != null) { mtrReading.setMeterCutOffDate((Date) getctCode[2]); if
     * ((mtrReading.getMeterCutOffDate().after(mtrReading.getPrevReadingDate()) ||
     * mtrReading.getMeterCutOffDate().equals(mtrReading.getPrevReadingDate())) &&
     * mtrReading.getMeterCutOffDate().before(mrdDate)) { if (getctCode[0] != null) {
     * mtrReading.setCutId(Long.valueOf(getctCode[0].toString())); } if (getctCode[1] != null) {
     * mtrReading.setAq8ReasonId(Long.valueOf(getctCode[1].toString())); } if (getctCode[3] != null) {
     * mtrReading.setCutReading(Long.valueOf(getctCode[3].toString())); } if (mtrReading.getCutReading() == null ||
     * mtrReading.getCutReading() == 0l) { mtrReading.setCutReadingNotAvailable(MainetConstants.FlagY); } } } if
     * (mtrReading.getCutId() != null) { // Fetching restore data against cutid Object[] aq8Id =
     * tbMrdataJpaRepository.getAq8ReasonCodeForRestorationByCutId(mtrReading.getCutId()); if (aq8Id != null) { if (aq8Id[1] !=
     * null) { mtrReading.setMeterRestorationDate((Date) aq8Id[1]); if
     * ((mtrReading.getMeterRestorationDate().after(mtrReading.getPrevReadingDate()) ||
     * mtrReading.getMeterRestorationDate().equals(mtrReading.getPrevReadingDate())) &&
     * mtrReading.getMeterRestorationDate().before(mrdDate)) { if (aq8Id[0] != null) {
     * mtrReading.setAq8ReasonId(Long.valueOf(aq8Id[0].toString())); } if (aq8Id[2] != null) {
     * mtrReading.setRestoreReading(Long.valueOf(aq8Id[2].toString())); } if (mtrReading.getRestoreReading() == null ||
     * mtrReading.getRestoreReading() == 0l) { mtrReading.setCutReadingNotAvailable(MainetConstants.FlagY); }
     * mtrReading.setRestoreFlag(MainetConstants.FlagR);// flag to check coneection restorsation done in the // current cycle } }
     * } } } }
     */

    // Method for calculating 25% charges if applicabe
    private void get25PercentConsumptionCalculation(WtMeterReadingDetDTO mtrReading, Organisation organisation) {
        String ccnStatusCode = CommonMasterUtility
                .getNonHierarchicalLookUpObject(mtrReading.getCpdMetStatus(), organisation).getLookUpCode();
        String ownerDesc = CommonMasterUtility.getNonHierarchicalLookUpObject(mtrReading.getMeterOwner(), organisation)
                .getLookUpCode();
        Long exmLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.EXM, "MST", organisation)
                .getLookUpId();
        Long mmrLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MMR, "MST", organisation)
                .getLookUpId();
        Long tprLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.TPR, "MST", organisation)
                .getLookUpId();
        Long rvsLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.RVS, "MST", organisation)
                .getLookUpId();
        Long monthFeqLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagM, "FEQ", organisation)
                .getLookUpId();

        if ((ccnStatusCode.equals(MainetConstants.EXM) || ccnStatusCode.equals(MainetConstants.MMR)
                || ccnStatusCode.equals(MainetConstants.TPR) || ccnStatusCode.equals(MainetConstants.RVS))
                && ownerDesc.equals(MainetConstants.PRIVATE)) {
            if (MainetConstants.Slum.equals(mtrReading.getSlumOrNonSlum())) {
                if (mtrReading.getFrquency().equals(monthFeqLookupId)) {
                    List<BigInteger> statusOf12Cycles = tbMrdataJpaRepository.get12MonCyclesForSlum(mtrReading);
                    if (statusOf12Cycles != null && !statusOf12Cycles.isEmpty()) {
                        for (BigInteger eachStatus : statusOf12Cycles) {
                            Long status = eachStatus.longValue();
                            calculate25PercentConsumption(mtrReading, status, exmLookupId, mmrLookupId, tprLookupId,
                                    rvsLookupId);
                            if (mtrReading.getCalculatedConsumption() != null
                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
                                break;
                            }
                        }
                    }
                } else {
                    List<BigInteger> statusOf4Cycles = tbMrdataJpaRepository.get4QuaCyclesForSlum(mtrReading);

                    if (statusOf4Cycles != null && !statusOf4Cycles.isEmpty()) {
                        for (BigInteger each4QStatus : statusOf4Cycles) {
                            Long eachStat = each4QStatus.longValue();

                            calculate25PercentConsumption(mtrReading, eachStat, exmLookupId, mmrLookupId, tprLookupId,
                                    rvsLookupId);
                            if (mtrReading.getCalculatedConsumption() != null
                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
                                break;
                            }

                        }
                    }
                }
            } else {
                if (mtrReading.getFrquency().equals(monthFeqLookupId)) {
                    List<BigInteger> statusOf6Cycles = tbMrdataJpaRepository.get6MonCyclesForNonSlum(mtrReading);
                    if (statusOf6Cycles != null && !statusOf6Cycles.isEmpty()) {
                        for (BigInteger each6MStatus : statusOf6Cycles) {
                            Long stat = each6MStatus.longValue();

                            calculate25PercentConsumption(mtrReading, stat, exmLookupId, mmrLookupId, tprLookupId,
                                    rvsLookupId);
                            if (mtrReading.getCalculatedConsumption() != null
                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
                                break;
                            }

                        }
                    }
                } else {
                    List<BigInteger> statusOf2Cycles = tbMrdataJpaRepository.get2QuaCyclesForNonSlum(mtrReading);
                    if (statusOf2Cycles != null && !statusOf2Cycles.isEmpty()) {
                        for (BigInteger each2QStatus : statusOf2Cycles) {
                            Long equStatus = each2QStatus.longValue();
                            calculate25PercentConsumption(mtrReading, equStatus, exmLookupId, mmrLookupId, tprLookupId,
                                    rvsLookupId);
                            if (mtrReading.getCalculatedConsumption() != null
                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
                                break;
                            }

                        }
                    }
                }
            }
        }

        if (mtrReading.getCalculatedConsumption() != null && !mtrReading.getCalculatedConsumption().equals(0d)) {
            mtrReading.setExtraConsumption(Double.valueOf(Math.round(mtrReading.getCalculatedConsumption())));
            mtrReading.setCmrConsumption(Double.valueOf(Math.round(mtrReading.getBillConsumptionIn25Per())));
       } else {
            mtrReading.setExtraConsumption(Double.valueOf(MainetConstants.ZERO));
        }

    }

    private void setPrevious12Records(WtMeterReadingDetDTO mtrReading, WtMtrDetEntity firstRecord) {
        // Setting 12 Consumption Records

        if (firstRecord.getCmrConsumption() != null) {
            mtrReading.setCmrConsumption2(firstRecord.getCmrConsumption());
        }
        if (firstRecord.getCmrConsumption2() != null) {
            mtrReading.setCmrConsumption3(firstRecord.getCmrConsumption2());
        }
        if (firstRecord.getCmrConsumption3() != null) {
            mtrReading.setCmrConsumption4(firstRecord.getCmrConsumption3());
        }
        if (firstRecord.getCmrConsumption4() != null) {
            mtrReading.setCmrConsumption5(firstRecord.getCmrConsumption4());
        }
        if (firstRecord.getCmrConsumption5() != null) {
            mtrReading.setCmrConsumption6(firstRecord.getCmrConsumption5());
        }
        if (firstRecord.getCmrConsumption6() != null) {
            mtrReading.setCmrConsumption7(firstRecord.getCmrConsumption6());
        }
        if (firstRecord.getCmrConsumption7() != null) {
            mtrReading.setCmrConsumption8(firstRecord.getCmrConsumption7());
        }
        if (firstRecord.getCmrConsumption8() != null) {
            mtrReading.setCmrConsumption9(firstRecord.getCmrConsumption8());
        }
        if (firstRecord.getCmrConsumption9() != null) {
            mtrReading.setCmrConsumption10(firstRecord.getCmrConsumption9());
        }
        if (firstRecord.getCmrConsumption10() != null) {
            mtrReading.setCmrConsumption11(firstRecord.getCmrConsumption10());
        }
        if (firstRecord.getCmrConsumption11() != null) {
            mtrReading.setCmrConsumption12(firstRecord.getCmrConsumption11());
        }

        // setting 12 no.of days records
        if (firstRecord.getCmrNoOfDays() != null) {
            mtrReading.setCmrLstRdgDays2(firstRecord.getCmrNoOfDays());
        }

        if (firstRecord.getCmrLstRdgDays2() != null) {
            mtrReading.setCmrLstRdgDays3(firstRecord.getCmrLstRdgDays2());
        }
        if (firstRecord.getCmrLstRdgDays3() != null) {
            mtrReading.setCmrLstRdgDays4(firstRecord.getCmrLstRdgDays3());
        }
        if (firstRecord.getCmrLstRdgDays4() != null) {
            mtrReading.setCmrLstRdgDays5(firstRecord.getCmrLstRdgDays4());
        }
        if (firstRecord.getCmrLstRdgDays5() != null) {
            mtrReading.setCmrLstRdgDays6(firstRecord.getCmrLstRdgDays5());
        }
        if (firstRecord.getCmrLstRdgDays6() != null) {
            mtrReading.setCmrLstRdgDays7(firstRecord.getCmrLstRdgDays6());
        }
        if (firstRecord.getCmrLstRdgDays7() != null) {
            mtrReading.setCmrLstRdgDays8(firstRecord.getCmrLstRdgDays7());
        }
        if (firstRecord.getCmrLstRdgDays8() != null) {
            mtrReading.setCmrLstRdgDays9(firstRecord.getCmrLstRdgDays8());
        }
        if (firstRecord.getCmrLstRdgDays9() != null) {
            mtrReading.setCmrLstRdgDays10(firstRecord.getCmrLstRdgDays9());
        }
        if (firstRecord.getCmrLstRdgDays10() != null) {
            mtrReading.setCmrLstRdgDays11(firstRecord.getCmrLstRdgDays10());
        }
        if (firstRecord.getCmrLstRdgDays11() != null) {
            mtrReading.setCmrLstRdgDays12(firstRecord.getCmrLstRdgDays11());
        }

        // setting 12 Readings
        if (firstRecord.getCmrLstReadingDate() != null) {
            mtrReading.setCmrLstRdgDate2(firstRecord.getCmrLstReadingDate());
        }
        if (firstRecord.getCmrLstRdgDate2() != null) {
            mtrReading.setCmrLstRdgDate3(firstRecord.getCmrLstRdgDate2());
        }
        if (firstRecord.getCmrLstRdgDate3() != null) {
            mtrReading.setCmrLstRdgDate4(firstRecord.getCmrLstRdgDate3());
        }
        if (firstRecord.getCmrLstRdgDate4() != null) {
            mtrReading.setCmrLstRdgDate5(firstRecord.getCmrLstRdgDate4());
        }
        if (firstRecord.getCmrLstRdgDate5() != null) {
            mtrReading.setCmrLstRdgDate6(firstRecord.getCmrLstRdgDate5());
        }
        if (firstRecord.getCmrLstRdgDate6() != null) {
            mtrReading.setCmrLstRdgDate7(firstRecord.getCmrLstRdgDate6());
        }
        if (firstRecord.getCmrLstRdgDate7() != null) {
            mtrReading.setCmrLstRdgDate8(firstRecord.getCmrLstRdgDate7());
        }
        if (firstRecord.getCmrLstRdgDate8() != null) {
            mtrReading.setCmrLstRdgDate9(firstRecord.getCmrLstRdgDate8());
        }
        if (firstRecord.getCmrLstRdgDate9() != null) {
            mtrReading.setCmrLstRdgDate10(firstRecord.getCmrLstRdgDate9());
        }
        if (firstRecord.getCmrLstRdgDate10() != null) {
            mtrReading.setCmrLstRdgDate11(firstRecord.getCmrLstRdgDate10());
        }
        if (firstRecord.getCmrLstRdgDate11() != null) {
            mtrReading.setCmrLstRdgDate12(firstRecord.getCmrLstRdgDate11());
        }

        // Setting 12 Cycles

        if (firstRecord.getCmrCycleId() != null) {
            mtrReading.setCmrCycleId2(firstRecord.getCmrCycleId());
        }
        if (firstRecord.getCmrCycleId2() != null) {
            mtrReading.setCmrCycleId3(firstRecord.getCmrCycleId2());
        }
        if (firstRecord.getCmrCycleId3() != null) {
            mtrReading.setCmrCycleId4(firstRecord.getCmrCycleId3());
        }
        if (firstRecord.getCmrCycleId4() != null) {
            mtrReading.setCmrCycleId5(firstRecord.getCmrCycleId4());
        }
        if (firstRecord.getCmrCycleId5() != null) {
            mtrReading.setCmrCycleId6(firstRecord.getCmrCycleId5());
        }
        if (firstRecord.getCmrCycleId6() != null) {
            mtrReading.setCmrCycleId7(firstRecord.getCmrCycleId6());
        }
        if (firstRecord.getCmrCycleId7() != null) {
            mtrReading.setCmrCycleId8(firstRecord.getCmrCycleId7());
        }
        if (firstRecord.getCmrCycleId8() != null) {
            mtrReading.setCmrCycleId9(firstRecord.getCmrCycleId8());
        }
        if (firstRecord.getCmrCycleId9() != null) {
            mtrReading.setCmrCycleId10(firstRecord.getCmrCycleId9());
        }
        if (firstRecord.getCmrCycleId10() != null) {
            mtrReading.setCmrCycleId11(firstRecord.getCmrCycleId10());
        }
        if (firstRecord.getCmrCycleId11() != null) {
            mtrReading.setCmrCycleId12(firstRecord.getCmrCycleId11());
        }
    }

    // 25% consumption calculation Logic
    private void calculate25PercentConsumption(WtMeterReadingDetDTO mtrReading, Long status, Long exmLookupId,
            Long mmrLookupId, Long tprLookupId, Long rvsLookupId) {
        Double calculatedConsumption;
        if (status.equals(exmLookupId) || status.equals(mmrLookupId) || status.equals(tprLookupId)
                || status.equals(rvsLookupId)) {
            if (mtrReading.getCmrConsumption() != null) {
                Double actualConsumption = mtrReading.getCmrConsumption() / mtrReading.getCmrNoOfDays();
                Double estimatedConsumption = mtrReading.getEstWtReq() / 1000;
              
                if (estimatedConsumption >= actualConsumption) {
                    calculatedConsumption = (estimatedConsumption * 0.25) * mtrReading.getCmrNoOfDays();
                    mtrReading.setBillConsumptionIn25Per(estimatedConsumption*mtrReading.getCmrNoOfDays());
                    mtrReading.setCalculatedConsumption(calculatedConsumption);
                } else {
                    calculatedConsumption = (actualConsumption * 0.25) * mtrReading.getCmrNoOfDays();
                    mtrReading.setBillConsumptionIn25Per(actualConsumption*mtrReading.getCmrNoOfDays());
                    mtrReading.setCalculatedConsumption(calculatedConsumption);
                }
            }
        } else {
            mtrReading.setBillConsumptionIn25Per(Double.valueOf(MainetConstants.ZERO_LONG));
            mtrReading.setCalculatedConsumption(Double.valueOf(MainetConstants.ZERO_LONG));
        }

    }

    @Transactional
    private void caluculateAjaForMokAndMot(WtMeterReadingDetDTO mtrReading, Organisation organisation,
            Map<Long, WaterBillGenErrorDTO> errorListMap) {
        Double avgConsupmtion = 0d;
        int maxLimit=0;
       Date currentReadingDate = mtrReading.getCmrLstReadingDate();
       DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
       DateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
         String currentDateStr = df.format(currentReadingDate);
         LocalDate currentDate = LocalDate.parse(currentDateStr,dtf);
         LocalDate previaceYearDate = currentDate.minusDays(365);
         long daysBetweenTwoDate = ChronoUnit.DAYS.between( previaceYearDate,currentDate);
         
        WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
       String freq= CommonMasterUtility.lookUpByLookUpIdAndPrefix(mtrReading.getFrquency(),PrefixConstants.WATERMODULEPREFIX.FREQUENCY ,
    		   organisation.getOrgid()).getLookUpCode();    
       if((PrefixConstants.FREQUENCY.MONTHLY).equals(freq)) {
             String prevReadingDateStr = df.format(mtrReading.getPrevReadingDate());
             LocalDate prevReadingDate = LocalDate.parse(prevReadingDateStr,dtf);
             long daysBetweenTwoDateQt = ChronoUnit.DAYS.between( prevReadingDate,currentDate);             
             List<WtMtrDetEntity> entityList = tbMrdataJpaRepository
                     .fetch12CycleMeterReadingRecords(mtrReading.getCmrCcnId(), mtrReading.getCmrId(),11);
             long sumOfDay=0;
             if(entityList != null && !entityList.isEmpty()) {
            for(WtMtrDetEntity wtMtrDetEntity:entityList) {
                    sumOfDay+=wtMtrDetEntity.getCmrNoOfDays();
            }
             }
            sumOfDay += daysBetweenTwoDateQt;
            if(sumOfDay >365) {
                    maxLimit=PrefixConstants.FREQUENCY.MONTHLY_CYCLE;
            }else {
             maxLimit=PrefixConstants.FREQUENCY.MONTHLY_CYCLE+1;
            }
       }else {
    	 //Enhancement #83969 to calculate cycle
    	   String prevReadingDateStr = df.format(mtrReading.getPrevReadingDate());
    	   LocalDate prevReadingDate = LocalDate.parse(prevReadingDateStr,dtf);
    	   long daysBetweenTwoDateQt = ChronoUnit.DAYS.between( prevReadingDate,currentDate);
    	   long preMonth = prevReadingDate.getMonth().getValue();
    	   List<WtMtrDetEntity> entityList = tbMrdataJpaRepository
                   .fetch12CycleMeterReadingRecords(mtrReading.getCmrCcnId(), mtrReading.getCmrId(),3);
    	   long sumOfDay=0;
    	   if(entityList != null && !entityList.isEmpty()) {
    	  for(WtMtrDetEntity wtMtrDetEntity:entityList) {
    		  sumOfDay+=wtMtrDetEntity.getCmrNoOfDays();
    	  }
    	   }
    	  sumOfDay += daysBetweenTwoDateQt;
    	  if(sumOfDay >365) {
    		  maxLimit=PrefixConstants.FREQUENCY.QUERTLY_CYCLE;
    	  }else {
     	   maxLimit=PrefixConstants.FREQUENCY.QUERTLY_CYCLE+1;
    	  }
    	  // maxLimit=PrefixConstants.FREQUENCY.QUERTLY_CYCLE;
       }      
        List<WtMtrDetEntity> entityList = tbMrdataJpaRepository
                .fetch12CycleMeterReadingRecords(mtrReading.getCmrCcnId(), mtrReading.getCmrId(),maxLimit);

        Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOK, "MST", organisation)
                .getLookUpId();
        
        //MOT has been included for defect 40717 
        Long meterStatusMot  = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOT, "MST", organisation)
                .getLookUpId();
        
        if (entityList != null && !entityList.isEmpty()) {
            List<WtMtrDetEntity> cpdMtrStatusId = entityList.stream()
                    .filter(entity -> entity.getCpdMetStatus().equals(lookUpId) || entity.getCpdMetStatus().equals(meterStatusMot))  //MOT added in filter defect40717
                    .collect(Collectors.toList()); 

            if (cpdMtrStatusId.size() > 0) {
                for (WtMtrDetEntity entity : entityList) {

                      if (entity.getCpdMetStatus().equals(lookUpId) || entity.getCpdMetStatus().equals(meterStatusMot)) { //MOT added in filter defect40717
                    	  
                    	  //if (!entity.getCpdGap().equals(MainetConstants.AJA)) {     // Excluding AJA Gapcode for MOK & MOT              		  
                    	  
                        mtrReading.setMokConsumption(entity.getCmrLstRdg());
                        //setting no of days form last MOK (in case of MOK-AJA)
                        Long lastMokNoOfDays=(mtrReading.getCmrLstReadingDate().getTime()-entity.getCmrLstReadingDate().getTime())/(1000*60*60*24);
                        if(lastMokNoOfDays>0) {
                            mtrReading.setLastMokNoOfDays(lastMokNoOfDays);
                        }
                        break;
                    } else {
                        avgConsupmtion = avgConsupmtion + entity.getCmrConsumption();
                        mtrReading.setAvgConsumption(avgConsupmtion);
                    }
                }
            } else if (mtrReading.getAq8ReasonId() == null) {
                wtErrDto.setErrMsg("Please Update The AQ8 Reason");
                errorListMap.put(mtrReading.getCmrCcnId(), wtErrDto);
            }
        }

    }

    private void waterChargesByCsidn(List<WtMeterReadingDetDTO> entityList,
            Map<Long, WaterBillDataDTO> billCalculated) {
        for (WtMeterReadingDetDTO csIdns : entityList) {
            if (csIdns.getCmrCcnId() != null) {
                WaterBillDataDTO dto = billCalculated.get(csIdns.getCmrCcnId());
                if (dto != null) {
                    List<TbBillMas> billData = dto.getBillData();

                    csIdns.setWaterCharges(billData.get(billData.size() - 1).getWaterCharges());
                }
            }
        }

    }

    private Map<Long, List<WtMtrDetEntity>> meterReadingDataByCsidnAndOrgId(final List<Long> csIdn, final long orgid,
            Long cmrId) {
        if (cmrId == null) {
            cmrId = 0l;
        }
        final List<WtMtrDetEntity> meterReading = tbMrdataJpaRepository.wtMeterReadingDataByCsidnAndOrgId(csIdn, orgid, cmrId);
        final Map<Long, List<WtMtrDetEntity>> mrData = new HashMap<>(0);
        List<WtMtrDetEntity> data = null;
        if ((meterReading != null) && !meterReading.isEmpty()) {
            for (final WtMtrDetEntity reading : meterReading) {
                data = mrData.get(reading.getCmrCcnId());
                if (data == null) {
                    data = new ArrayList<>(0);
                }
                data.add(reading);
                mrData.put(reading.getCmrCcnId(), data);
            }
        }
        return mrData;
    }

    /**
     * @param changeCycle
     * @param monthDto
     * @param metered
     * @param lookUpBilling
     * @param meterReadUpto
     * @param gapDays
     * @param periodType
     * @param consumption
     * @param monthIds
     * @return
     */
    @SuppressWarnings("unchecked")
    public List<Object> getNoOfDaysAndConsumption(final WtMeterReadingDetDTO data, final Organisation organisation,
            final List<MeterReadingMonthDTO> monthDto, final LookUp lookUpBilling, final String changeCycle,
            final String metered, final Date meterReadUpto, Long gapDays,Map<Long, WaterBillGenErrorDTO> errorListMap) {
        final List<Object> resultValue = new ArrayList<>(0);
        final WSRequestDTO request = new WSRequestDTO();
        request.setModelName("CONSUMPTION_AQUA");
        final WSResponseDTO response = RestClient.callBRMS(request,
                ServiceEndpoints.BRMSMappingURL.INITIALIZE_MODEL_URL);
        if ((response != null) && MainetConstants.Req_Status.SUCCESS.equals(response.getWsStatus())) {
            populateModelConsumptionAndNoOfDays(data, organisation, request, lookUpBilling, response, monthDto,
                    changeCycle, metered, meterReadUpto, gapDays, errorListMap);
            final WSResponseDTO result = RestClient.callBRMS(request,
                    ServiceEndpoints.BRMSMappingURL.AQUA_CONSUMPTION_NODAYS_URL);
            if ((result != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(result.getWsStatus())) {

                List<Object> consm = RestClient.castResponse(result, Consumption.class);
                Consumption rateMasterInit = (Consumption) consm.get(0);

                resultValue.add(rateMasterInit.getGapCode());
                resultValue.add(rateMasterInit.getNoOfDays());
                resultValue.add(Math.round(rateMasterInit.getConsumption()));
                data.setCmrWtp(rateMasterInit.getTypeOfPeriod());

            }
        }
        return resultValue;
    }

    /**
     * @param data
     * @param organisation
     * @param request
     * @param changeCycle
     * @param monthDto
     * @param metered
     * @param lookUpBilling
     * @param meterReadUpto
     * @param exceptionalGapData
     * @param daysDTO
     * @param consumptionDTO
     */
    private void populateModelConsumptionAndNoOfDays(final WtMeterReadingDetDTO data, final Organisation organisation,
            final WSRequestDTO request, final LookUp lookUpBilling, final WSResponseDTO response,
            final List<MeterReadingMonthDTO> monthDto, final String changeCycle, final String metered,
            final Date meterReadUpto, final Long gapDays,Map<Long, WaterBillGenErrorDTO> errorListMap) {
        // final List<Object> noofdays = RestClient.castResponse(response,
        // NoOfDays.class, 0);
    	Object[] c10Consumption=null;
        final List<Object> waterRateMasterList = RestClient.castResponse(response, Consumption.class, 0);
        // final NoOfDays daysDTO = (NoOfDays) noofdays.get(0);
        final Consumption consumptionDTO = (Consumption) waterRateMasterList.get(0);

        if (data.getCsmrInfoDto().getCsQuotaKl() != null) {
            consumptionDTO.setC01QuotaKL(data.getCsmrInfoDto().getCsQuotaKl().doubleValue());
        }
        
        String maxReading = MainetConstants.BLANK;
        
        String mtrStatusCode = CommonMasterUtility.getNonHierarchicalLookUpObject(data.getCpdMetStatus(), organisation).getLookUpCode();
        if(MainetConstants.NOM.equals(data.getPrevMtrStatus() ) && MainetConstants.C10.equals(data.getPrevGap()) && 
                MainetConstants.MOT.equals(mtrStatusCode)) {
            Object[] maxReadingData = tbMrdataJpaRepository.findMaxMeterReading(data.getCmrMeterId(),data.getCmrCcnId());
            if(maxReadingData!=null) {
                if(maxReadingData[1]!=null) {
                    if(0L ==  Long.valueOf(maxReadingData[1].toString())) {
                        WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
                        wtErrDto.setErrMsg("For MOT Base Meter Max Reading Should not be Zero");                    
                        errorListMap.put(data.getCsmrInfoDto().getCsIdn(), wtErrDto);
                        }else {
                    consumptionDTO.setMaxMeterReading(Long.valueOf(maxReadingData[1].toString()));
                        }                    
                }else if(maxReadingData[0]!=null)  {
                    setMaxMeterReading(consumptionDTO, maxReading, maxReadingData[0].toString());
                }
            }
        }       
        
        consumptionDTO.setOrgId(organisation.getOrgid());
        Long monthFeqLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagM, "FEQ", organisation)
                .getLookUpId();
        // Finding latest MOK consumption to calculate C10 consumption
        if(data.getCycle().equals(monthFeqLookupId)) {
           c10Consumption = tbMrdataJpaRepository.findC10MokGapConsumption(data);
        }else {
        	  c10Consumption = tbMrdataJpaRepository.findC10MokGapConsumptionForQuarter(data);
        }
        
        if (c10Consumption != null) {
            double consum = 0d;
            Long days = 0l;
            if (c10Consumption[0] != null) {
                consum = Double.valueOf(c10Consumption[0].toString());
            }
            if (c10Consumption[1] != null) {
                days = Long.valueOf(c10Consumption[1].toString());
            }
            if (days > 0l && consum > 0d) {
                double perDayC10Consumption = consum / days;
                consumptionDTO.setC10GapComsumption(perDayC10Consumption);
            }

        } else {
            // fetching last 3 cycles consumption to calculate C10 consumption
            List<Object[]> c10consumptionfor3cycles = tbMrdataJpaRepository.last3CyclesConsumption(data);
            ArrayList<Double> consumpList = new ArrayList<>();

            if ((c10consumptionfor3cycles != null) && !c10consumptionfor3cycles.isEmpty()) {
                for (final Object[] consump : c10consumptionfor3cycles) {
                    Double threeCycleConsump = Double.valueOf(consump[0].toString());
                    Long threeCycleNoOfdays = Long.valueOf(consump[1].toString());
                    if ((threeCycleConsump > 0d) && (threeCycleNoOfdays > 0l)) {
                        Double avgConsumption = (double) (threeCycleConsump / threeCycleNoOfdays);
                        consumpList.add(avgConsumption);
                    }
                }
                if (consumpList != null && !consumpList.isEmpty()) {
                    consumptionDTO.setC10GapComsumption(Collections.max(consumpList));
                }
            }
        }

        if (data.getPrevMtrStatus() != null && !data.getPrevMtrStatus().isEmpty()) {
            consumptionDTO.setPreviousMeterStatus(data.getPrevMtrStatus());
        } else {
            consumptionDTO.setPreviousMeterStatus(MainetConstants.CommonConstants.NA);
        }
        if (data.getPrevGap() != null && !data.getPrevGap().isEmpty()) {
            consumptionDTO.setPreviousGapCode(data.getPrevGap());
        } else {
            consumptionDTO.setPreviousGapCode(MainetConstants.CommonConstants.NA);
        }

        if (data.getCmrLstReadingDate() != null) {
            consumptionDTO.setCurrentMeterReadingDate(data.getCmrLstReadingDate().getTime());
        }
        if (data.getPrevReadingDate() != null) {
            consumptionDTO.setLastMeterReadingDate(data.getPrevReadingDate().getTime());
        }
        if (data.getEstWtReq() != null) {
            consumptionDTO.setWaterRequirement(data.getEstWtReq().longValue());
        }
        if (data.getCpdMetStatus() != null) {
            String lookUpDesc = CommonMasterUtility.getNonHierarchicalLookUpObject(data.getCpdMetStatus(), organisation)
                    .getLookUpCode();
            consumptionDTO.setCurrentMeterStatus(lookUpDesc);
        }

        /*
         * if (data.getAq8ReasonId() != null && (data.getCutReading() == null || data.getCutReading() == 0l) &&
         * (data.getRestoreReading() == null || data.getRestoreReading() == 0l)) {
         * consumptionDTO.setFactor3(MainetConstants.cutReadingAvailable); }
         */
        // Defect #10325
        // When cut reading is not available for current cycle even after the connection status is cut setting factor3 to
        // cutreading not available
        if (data.getAq8ReasonCode() != null) {
            /*
             * String cutRestoreCode = CommonMasterUtility.getNonHierarchicalLookUpObject(data.getAq8ReasonId(), organisation)
             * .getOtherField();
             */
            consumptionDTO.setCutRestoreCode(data.getAq8ReasonCode());

            if (MainetConstants.FlagY.equals(data.getCutReadingNotAvailable())
                    && (MainetConstants.DCL.equals(data.getAq8ReasonCode())
                            || MainetConstants.SRN.equals(data.getAq8ReasonCode()))) {
                consumptionDTO.setFactor3(MainetConstants.CUT_READING_NOT_AVAILABLE);
            }
        } else {
            consumptionDTO.setCutRestoreCode(MainetConstants.CommonConstants.NA);
        }
        if (data.getMeterCutOffDate() != null) {
            consumptionDTO.setDisconnectionDate(data.getMeterCutOffDate().getTime());
        }
        if (data.getMeterRestorationDate() != null) {
            consumptionDTO.setRestorationDate(data.getMeterRestorationDate().getTime());
        }
        if (data.getCutReading() != null) {
            consumptionDTO.setDisconnectionReading(data.getCutReading());
        }
        if (data.getRestoreReading() != null) {
            consumptionDTO.setRestorationReading(data.getRestoreReading());
        }
        if (data.getMokConsumption() != null && data.getMokConsumption() != 0d) {
            consumptionDTO.setLastMOKMeterReading(data.getMokConsumption().longValue());
         // defect #83745  calculate MaxMeterReading this condition is added
            if (consumptionDTO.getMaxMeterReading()==0 &&  data.getCmrPrevRdg() != null && data.getCmrPrevRdg()==0d  && consumptionDTO.getLastMOKMeterReading() !=0d) {
                setMaxMeterReading(consumptionDTO, maxReading, Long.valueOf(consumptionDTO.getLastMOKMeterReading()).toString());
            }
        }
        if (consumptionDTO.getMaxMeterReading() ==0 && data.getCmrPrevRdg() != null && data.getCmrPrevRdg() != 0d) {
            setMaxMeterReading(consumptionDTO, maxReading, data.getCmrPrevRdg().toString());
        }
        if (data.getAvgConsumption() != null && data.getAvgConsumption() != 0d) {
            consumptionDTO.setAverageConsumption(data.getAvgConsumption());
        }
        // consumptionDTO.setConsumption(23);
        // consumptionDTO.setInstallationReading(data.getInstallMeterRead()); //dbt

        request.setDataModel(consumptionDTO);

        if (data.getMeterType() != null) {
            LookUp lookup = CommonMasterUtility.getValueFromPrefixLookUp(data.getMeterType(),
                    MainetConstants.NewWaterServiceConstants.WMN, organisation);
            consumptionDTO.setTypeOfConnection(lookup.getDescLangFirst());
            if (MainetConstants.NewWaterServiceConstants.NON_METER.equals(lookup.getLookUpCode())) {
                consumptionDTO.setFactor1(data.getCsmrInfoDto().getBillingRule());
            }
        }
        if (lookUpBilling != null) {
            consumptionDTO.setBillingMethod(lookUpBilling.getDescLangFirst());
        }

        if (data.getDummyCmrId() == null || data.getDummyCmrId() == 0l) {
            consumptionDTO.setTypeOfPeriod(MainetConstants.TypeOfPeriod.FB.getColDescription());
        }

        if ((data.getCutRestoreFlag() != null && data.getCutRestoreFlag().equals(MainetConstants.FlagC))
                || MainetConstants.FlagP.equals(data.getCutRestoreFlag())) {
            consumptionDTO.setTypeOfPeriod(MainetConstants.TypeOfPeriod.CT.getColDescription());
        }
        if (data.getRestoreFlag() != null && data.getRestoreFlag().equals(MainetConstants.FlagR)) {
            consumptionDTO.setTypeOfPeriod(MainetConstants.TypeOfPeriod.RT.getColDescription());
        }
        LOGGER.error("cut restoreflag =" +data.getCutRestoreFlag() +" Restore Flag="+data.getRestoreFlag() +" PrevMtrStatus="+data.getPrevMtrStatus()+
        		" CmrPrevReading="+data.getCmrPrevReading());// need to remove after defect solving 
        if (data.getCmrPrevReading() != null
                && !MainetConstants.FlagC.equals(data.getCutRestoreFlag())
                && !MainetConstants.COF.equals(data.getPrevMtrStatus())
                && !MainetConstants.NOM.equals(data.getPrevMtrStatus())
                && !MainetConstants.FlagP.equals(data.getCutRestoreFlag())
                && !MainetConstants.FlagR.equals(data.getRestoreFlag())
                /*Enhancement #147224 this conditin added*/  && data.getPrevMtrStatus() != null && !(data.getPrevMtrStatus().equals(""))) {
            consumptionDTO.setTypeOfPeriod(MainetConstants.TypeOfPeriod.RB.getColDescription());
            LOGGER.error("inside Regular Billing condition");
            if (MainetConstants.FlagY.equals(data.getC01Flag())) {
                consumptionDTO.setFactor2(MainetConstants.C01);
            }
        }
        
        // Added Only For COVID -19 LockDown ; this will be remove after lockdown is over (Start)
        if (data.getCmrPrevReading() != null
                && !MainetConstants.FlagC.equals(data.getCutRestoreFlag())
                && MainetConstants.PER.equals(consumptionDTO.getCurrentMeterStatus())
                && MainetConstants.NOM.equals(data.getPrevMtrStatus())
                && !MainetConstants.FlagP.equals(data.getCutRestoreFlag())
                && !MainetConstants.FlagR.equals(data.getRestoreFlag())) {
            consumptionDTO.setTypeOfPeriod(MainetConstants.TypeOfPeriod.RB.getColDescription());
            LOGGER.error("inside Regular Billing condition");
            if (MainetConstants.FlagY.equals(data.getC01Flag())) {
                consumptionDTO.setFactor2(MainetConstants.C01);
            }
        }
        // Added Only For COVID -19 LockDown ; this will be remove after lockdown is over (END)
        
        if (consumptionDTO.getTypeOfConnection().equals(MainetConstants.MeterType.NM.getColDescriptions())
                && !MainetConstants.FlagC.equals(data.getCutRestoreFlag())
                && !MainetConstants.FlagR.equals(data.getRestoreFlag()) && consumptionDTO.getTypeOfPeriod() == null) {
            consumptionDTO.setTypeOfPeriod(MainetConstants.TypeOfPeriod.RB.getColDescription());
        }
        if (data.getMtrRead() != null) {
            consumptionDTO.setCurrentMeterReading(data.getMtrRead().longValue());
        }
        if (data.getCmrPrevRdg() != null) {
            consumptionDTO.setLastMeterReading(data.getCmrPrevRdg().longValue());
        }

    }

    private void setMaxMeterReading(final Consumption consumptionDTO, String maxReading, String LastReading) {
        for (int i = 0; i < LastReading.length(); i++) {
            maxReading = maxReading + MainetConstants.Common_Constant.NUMBER.NINE;
        }
        consumptionDTO.setMaxMeterReading(Long.valueOf(maxReading));
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.TbMrdataService#getWaterDetailsForMrData (java.lang.Long, long)
     */
    /*
     * @Override
     * @Transactional(readOnly = true) public MeterReadingDTO getMeterDataByCsidn(final Long csIdn, final long orgid) { final
     * List<TbMrdataEntity> waterList = tbMrdataJpaRepository .getMrDataByCsidnAndOrgId(csIdn, orgid); if ((waterList != null) &&
     * !waterList.isEmpty()) { final TbMrdataEntity mrMasData = waterList.get(0); return
     * tbMrdataServiceMapper.mapTbMrdataEntityToTbMrdata(mrMasData); } return null; }
     */
    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.TbMrdataService#getMeterReadingData (java.util.List, long)
     */
    /*
     * @Override
     * @Transactional(readOnly = true) public Map<Long, BillTaxDTO> getMeterReadingData(final List<Long> csIdn, final long orgid)
     * { final List<WtMeterReadingMasEntity> waterList = tbMrdataJpaRepository .getWtMrDataByCsidnAndOrgId(csIdn, orgid); final
     * Map<Long, BillTaxDTO> dto = new HashMap<>(); BillTaxDTO taxdata = null; if ((waterList != null) && !waterList.isEmpty()) {
     * for (final WtMeterReadingMasEntity mrdata : waterList) { taxdata = new BillTaxDTO(); taxdata.setNdays(mrdata.getNdays());
     * taxdata.setCsmp(mrdata.getCsmp()); taxdata.setMrdCpdIdWtp(mrdata.getMrdCpdIdWtp());
     * taxdata.setCpdGap(mrdata.getTbComparamDet().getCpdValue()); taxdata.setMrdFrom(mrdata.getMrdFrom());
     * taxdata.setMrdTo(mrdata.getMrdTo()); dto.put(mrdata.getTbCsmrInfo().getCsIdn(), taxdata); } } return dto; }
     */

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.TbMrdataService# findMeterReadingByCsidnAndOrgid(java.util.List, long)
     */
    @Override
    @Transactional(readOnly = true)
    public Map<Long, WtMeterReadingDTO> findMeterReadingByCsidnAndOrgid(final List<Long> conIds,
            final Organisation organisation, final FileNetApplicationClient fileNetApplicationClient) {
        final Map<Long, WtMeterReadingDTO> beans = new HashMap<>(0);
        WtMeterReadingDTO data = null;
        final List<WtMeterReadingMasEntity> meterList = tbMrdataJpaRepository.getWtMrDataByCsidnAndOrgId(conIds,
                organisation.getOrgid());
        for (final WtMeterReadingMasEntity entity : meterList) {
            data = new WtMeterReadingDTO();
            data = tbMrdataServiceMapper.mapTbMrdataEntityToTbMrdata(entity);
            /*
             * data.setMeterStatusCode(CommonMasterUtility .getNonHierarchicalLookUpObject( entity.getTbComparamDet2().getCpdId(),
             * organisation) .getLookUpDesc()); data.setMeterGapCode(CommonMasterUtility .getNonHierarchicalLookUpObject(
             * entity.getTbComparamDet().getCpdId(), organisation) .getLookUpDesc());
             */
            final String outputPath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER
                    + MainetConstants.FILE_PATH_SEPARATOR + "SHOW_DOCS";
            /*
             * data.setFileDownLoadPath(Utility.downloadedFileUrl( data.getMrdImagePath() + MainetConstants.FILE_PATH_SEPARATOR +
             * data.getMrdImageName(), outputPath, fileNetApplicationClient));
             */
            beans.put(entity.getCsIdn(), data);
        }
        return beans;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.water.service.TbMrdataService#setViewPreviousMeterDetails(java .lang.Long, long,
     * com.abm.mainet.water.dto.MeterReadingDTO, com.abm.mainet.common.integration.dto.TbWtBillMas)
     */
    @Override
    @Transactional(readOnly = true)
    public List<Object> setViewPreviousMeterDetails(final Long meterMasId, final long orgId,
            final WtMeterReadingDTO meterReadingDTO) {
        final List<Object> object = new ArrayList<>(0);
        final Organisation organisation = new Organisation();
        organisation.setOrgid(orgId);
        TbBillMas tbWtBillMas = null;
        final TbMeterMas meterData = getWaterRecordsForViewDetails(meterMasId, organisation.getOrgid());
        /*
         * final MeterReadingDTO Mrdata = getMeterDataByCsidn( meterData.getCsIdn(), organisation.getOrgid()); if (Mrdata != null)
         * { tbWtBillMas = tbWtBillMasService .getBillMaster(meterData.getCsIdn(), organisation.getOrgid(), Mrdata.getMrdFrom(),
         * Mrdata.getMrdTo()); }
         */

        TbWtCsmrInfoEntity csmrInfo = waterCommonService.getTbWaterConnectionDetailsById(meterData.getCsIdn(),
                organisation.getOrgid());

        if (csmrInfo != null) {
            String address = MainetConstants.CommonConstants.BLANK;
            String name = MainetConstants.CommonConstants.BLANK;
            /*
             * if (csmrInfo.getPcDate() != null) { meterReadingDTO .setPcDate(csmrInfo.getPcDate()); }
             */
            if (csmrInfo.getCsCcn() != null) {
                meterReadingDTO.setCsCcn(csmrInfo.getCsCcn());
            }
            /*
             * if (csmrInfo.getCsCcnstatus() != null) { meterReadingDTO
             * .setConStatus(CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo. getCsCcnstatus(), organisation)
             * .getDescLangFirst()); }
             */

            /*
             * if (csmrInfo.getCsAdd() != null) { address += csmrInfo.getCsAdd() + MainetConstants.WHITE_SPACE; } if
             * (csmrInfo.getCsFlatno() != null) { address += csmrInfo.getCsFlatno() + MainetConstants.WHITE_SPACE; } if
             * (csmrInfo.getCsBldplt() != null) { address += csmrInfo.getCsBldplt() + MainetConstants.WHITE_SPACE; } if
             * (csmrInfo.getCsLanear() != null) { address += csmrInfo.getCsLanear() + MainetConstants.WHITE_SPACE; } if
             * (csmrInfo.getCsRdcross() != null) { address += csmrInfo.getCsRdcross() + MainetConstants.WHITE_SPACE; } //
             * meterReadingDTO.setAddress(address); if (csmrInfo.getCsName() != null) { name += csmrInfo.getCsName() +
             * MainetConstants.WHITE_SPACE; } if (csmrInfo.getCsMname() != null) { name += csmrInfo.getCsMname() +
             * MainetConstants.WHITE_SPACE; } if (csmrInfo.getCsLname() != null) { name += csmrInfo.getCsLname() +
             * MainetConstants.WHITE_SPACE; }
             */
            meterReadingDTO.setName(name);
        }
        /*
         * if (Mrdata != null) { meterReadingDTO.setMrdMrdate( Mrdata.getMrdMrdate()); meterReadingDTO.setMrdMtrread(
         * Mrdata.getMrdMtrread()); meterReadingDTO.setMeterStatusCode(
         * CommonMasterUtility.getNonHierarchicalLookUpObject(Mrdata.getCpdMtrstatus(), organisation).getLookUpCode());
         * meterReadingDTO.setMeterGapCode( CommonMasterUtility.getNonHierarchicalLookUpObject(Mrdata.getCpdGap(),
         * organisation).getLookUpCode()); meterReadingDTO.setNdays(Mrdata.getNdays()); meterReadingDTO.setCsmp(Mrdata.getCsmp());
         * meterReadingDTO.setMrdImagePath( Mrdata.getMrdImagePath()); meterReadingDTO.setMrdImageName( Mrdata.getMrdImageName());
         * meterReadingDTO.setStatus( CommonMasterUtility.getNonHierarchicalLookUpObject(Mrdata.getMrdCpdIdWtp(),
         * organisation).getLookUpCode()); }
         */
        meterData.setMeterOwnerShip(CommonMasterUtility
                .getNonHierarchicalLookUpObject(meterData.getMmOwnership(), organisation).getLookUpDesc());
        object.add(meterData);
        object.add(tbWtBillMas);
        return object;
    }

    @Override
    public Map<Long, BillTaxDTO> getMeterReadingData(List<Long> csIdn, long orgid) {
        return null;
    }

    @Override
    public List<CycleMasterEntity> findMrFrequancy(final Long frequency) {

        return tbMrdataJpaRepository.findFrequencyAndCycle(frequency);
    }

    @Override
    public List<LookUp> findWardZoneWiseLookup() {
        List<Object[]> wardWiseLookup = tbMrdataJpaRepository.findwardZoneLookup();
        List<LookUp> wardList = new ArrayList<>(0);
        if (wardWiseLookup != null && !wardWiseLookup.isEmpty()) {
            wardWiseLookup.forEach(ward -> {
                LookUp lookUp = new LookUp();
                lookUp.setLookUpId(Long.valueOf(ward[0].toString()));
                lookUp.setLookUpCode(ward[1].toString());
                wardList.add(lookUp);
            });
        }
        return wardList;
    }

    @Override
    public List<LookUp> findSupplyZone() {
        
        List<String> supplyZoneLookup = tbMrdataJpaRepository.findWaterSupplyZone();
        List<LookUp> supplyZoneList = new ArrayList<>(0);
        if (supplyZoneLookup != null && !supplyZoneLookup.isEmpty()) {
            supplyZoneLookup.forEach(zone -> {
                LookUp lookUp = new LookUp();
                lookUp.setLookUpCode(zone);
                lookUp.setLookUpDesc(zone);
                supplyZoneList.add(lookUp);
            });
        }
        return supplyZoneList;
    }

    @Override
    public List<LookUp> findBinder() {
        
        List<Object[]> binderLookup = tbMrdataJpaRepository.findBinder();
        List<LookUp> binderList = new ArrayList<>(0);
        if (binderLookup != null && !binderLookup.isEmpty()) {
            binderLookup.forEach(binder -> {
                LookUp lookUp = new LookUp();
                lookUp.setLookUpId(Long.valueOf(binder[0].toString()));
                lookUp.setLookUpCode(binder[1].toString());
                binderList.add(lookUp);
            });
        }
        return binderList;
    }

    @Override
    public List<FinYearDTO> findFinYear() {
        
        List<FinancialYear> finList = new ArrayList<>();
        List<FinYearDTO> list = null;
        finList = iFinancialYearService.getAllFinincialYear();
        if (finList != null) {
            list = new ArrayList<>();
            FinYearDTO yrDto = null;
            for (final FinancialYear fin : finList) {
                String frmYr = fin.getFaFromDate().toString().substring(0, 4);
                yrDto = new FinYearDTO();
                if (Long.valueOf(frmYr) >= 2006) {
                    yrDto.setId(fin.getFaYear());
                    yrDto.setText(fin.getFaFromDate().toString().substring(0, 4) + "-"
                            + fin.getFaToDate().toString().substring(0, 4));
                    list.add(yrDto);
                }
            }
        }
        return list;
    }

    @Override
    @Transactional
    public List<LookUp> findCsCcnNumberByFinYrId(WtMeterReadingDetDTO wtMrDTO) {
        
        List<Object[]> findCcn = null;

        if (wtMrDTO.getMeterType().equals("M")) {
            // findCcn = tbMrdataJpaRepository.findCsCcnNumFamily(wtMrDTO);

            findCcn = tbMrdataJpaRepository.findCsCcnNumFamilyConnection(wtMrDTO);
            // List<String> findCcnMeterReading = tbMrdataJpaRepository.findCsCcnNumFamilyConnectionMterReadg(wtMrDTO);

            /*
             * findCcn = findCcnAll.stream().filter(e -> (!findCcnMeterReading.contains(e[0].toString())))
             * .collect(Collectors.toList());
             */

        } else {
            // findCcn = tbMrdataJpaRepository.findCsCcnNum(wtMrDTO);

            findCcn = tbMrdataJpaRepository.findCsCcnNumIndividualConnection(wtMrDTO);
            // List<String> findCcnMeterReading = tbMrdataJpaRepository.findCsCcnNumIndividualConnectionMterReadg(wtMrDTO);

            /*
             * findCcn = findCcnAll.stream().filter(e -> (!findCcnMeterReading.contains(e[0].toString())))
             * .collect(Collectors.toList());
             */
        }

        List<LookUp> resultCcnList = new ArrayList<>(0);
        if (findCcn != null && !findCcn.isEmpty()) {

            findCcn.forEach(cCns -> {
                String bmApprFlag = "";
                LookUp lookUp = new LookUp();
                if (cCns[5] == null) {
                    bmApprFlag = tbMrdataJpaRepository.findBmApprFlagByCsId(Long.valueOf(cCns[0].toString()));
                } else {
                    bmApprFlag = cCns[5].toString();
                }

                if (bmApprFlag != null && !bmApprFlag.equals(MainetConstants.FlagY) && !bmApprFlag.isEmpty() && cCns[3] != null
                        && cCns[3].toString().equals(MainetConstants.FlagC)) {
                    lookUp.setLookUpCode(cCns[1].toString());
                    lookUp.setDescLangFirst(
                            cCns[2].toString() + MainetConstants.WINDOWS_SLASH + " " + cCns[1].toString() + " " + "#" + "*");
                } else if (bmApprFlag != null && !bmApprFlag.equals(MainetConstants.FlagY) && !bmApprFlag.isEmpty()
                        && cCns[4] != null
                        && !cCns[4].toString().endsWith(MainetConstants.CX)) {
                    lookUp.setLookUpCode(cCns[1].toString());
                    lookUp.setDescLangFirst(
                            cCns[2].toString() + MainetConstants.WINDOWS_SLASH + " " + cCns[1].toString() + " " + "#");
                } else if (cCns[3] != null && cCns[3].toString().equals(MainetConstants.FlagC) && cCns[4] != null
                        && !cCns[4].toString().endsWith(MainetConstants.CX)) {
                    lookUp.setLookUpCode(cCns[1].toString());
                    lookUp.setDescLangFirst(
                            cCns[2].toString() + MainetConstants.WINDOWS_SLASH + " " + cCns[1].toString() + " " + "*");
                } else if (cCns[4] != null && cCns[4].toString().endsWith(MainetConstants.CX)) {
                    lookUp.setLookUpCode(cCns[1].toString());
                    lookUp.setDescLangFirst(
                            cCns[2].toString() + MainetConstants.WINDOWS_SLASH + " " + cCns[1].toString() + " " + "$");
                } else {
                    lookUp.setLookUpCode(cCns[1].toString());
                    lookUp.setDescLangFirst(cCns[2].toString() + MainetConstants.WINDOWS_SLASH + " " + cCns[1].toString());
                }
                resultCcnList.add(lookUp);

            });
        }
        return resultCcnList;

    }

    @Override
    public Integer calculateNofDays(List<WtMeterReadingDetDTO> list, Date date) {
        
        WtMeterReadingDetDTO daysValidatyion = new WtMeterReadingDetDTO();
        Integer days = 0;
        for (WtMeterReadingDetDTO daysList : list) {
            if (daysList.getPrevDate() != null) {
                Date date1 = Utility.stringToDate(daysList.getPrevDate());
                Date date2 = date;
                if (date1 != null && date2 != null) {
                    long diff = date2.getTime() - date1.getTime();
                    days = (int) TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                    daysValidatyion.setValidationForNoOfDays(Long.valueOf(days));
                }
            }
        }

        return days;
    }

    /*
     * @Override
     * @Transactional(readOnly = true) public Object[] fetchDataForConnection(Long bmYear, Long cycleId, Long csIdn) { Object[]
     * data = tbMrdataJpaRepository.fetchDataForApproval(bmYear, cycleId, csIdn); return data; } public Boolean
     * meterReadingValidationforChildAndMainCcn(WtMeterReadingDetDTO readingDto) { final Integer noOfChildCcns =
     * tbMrdataJpaRepository.findFamilyCcnsChildCount(readingDto); final Integer countOfReadingCcns =
     * tbMrdataJpaRepository.findChildReadingCount(readingDto); if (noOfChildCcns == countOfReadingCcns) { return true; } else
     * return false; }if(previous12CycleDetails[1]!=null) {
     * data.setCmrPrevRdg(Double.valueOf(previous12CycleDetails[1].toString())); }if(previous12CycleDetails[2]!=null) {
     * data.setCmrLstReadingDate((Date) previous12CycleDetails[2]); }if(previous12CycleDetails[3]!=null) {
     * data.setCmrLstRdg(Double.valueOf(previous12CycleDetails[3].toString())); }if(previous12CycleDetails[4]!=null) { String
     * lookUpDesc = CommonMasterUtility .getNonHierarchicalLookUpObject(Long.valueOf(previous12CycleDetails[4].toString()),
     * organisation) .getLookUpCode(); data.setPrevMtrStatus(lookUpDesc); }if(previous12CycleDetails[5]!=null) {
     * data.setCpdGap(previous12CycleDetails[5].toString()); }if(previous12CycleDetails[6]!=null) {
     * data.setCmrNoOfDays(Long.valueOf(previous12CycleDetails[6].toString())); }if(previous12CycleDetails[7]!=null) {
     * data.setCmrConsumption(Double.valueOf(previous12CycleDetails[7].toString())); }if(previous12CycleDetails[8]!=null) {
     * data.setWaterCharges(Double.valueOf(previous12CycleDetails[8].toString()));
     * }if(previous12CycleDetails[6]!=null&&previous12CycleDetails[7]!=null) { Double c01Consumption =
     * Double.valueOf(previous12CycleDetails[7].toString()) / Long.valueOf(previous12CycleDetails[6].toString());
     * data.setCmrPerDayConsumption(Double.valueOf(Math.round(c01Consumption))); }meterDetailList.add(data); }
     */

    @Override
    @Transactional
    public void saveCorrectedReading(List<WtMeterReadingDetDTO> entityList, Organisation organisation, Long empId,
            Map<Long, WaterBillDataDTO> bills) {
        entityList.forEach(readingdto -> {
            readingdto.setUpdatedBy(empId);
            readingdto.setUpdatedDate(new Date());
            WtMtrDetEntity reading = tbMrdataJpaRepository.fetchMeterReadingData(readingdto.getCmrId(),
                    organisation.getOrgid());
            reading.setCpdGap(readingdto.getCpdGap());
            reading.setCmrConsumption(readingdto.getCmrConsumption());
            reading.setCmrNoOfDays(readingdto.getCmrNoOfDays());

            reading.setCpdMetStatus(readingdto.getCpdMetStatus());
            reading.setCmrLstRdg(readingdto.getCmrLstRdg());
            reading.setCmrLstReadingDate(readingdto.getCmrLstReadingDate());

            TbWtBillMasEntity bill = tbWtBillMasJpaRepository.findOne(readingdto.getBillId());
            readingdto.setUpdatedBy(empId);
            readingdto.setUpdatedDate(new Date());
            bill.setIsDeleted(MainetConstants.FlagY);
            bill.setUpdatedBy(empId);
            bill.setUpdatedDate(new Date());
            tbWtBillMasJpaRepository.save(bill);
        });
        bills = tbWtBillMasService.saveandUpdateBills(bills, false,null);
    }

    @Override
    @Transactional
    public List<WtMeterReadingDetDTO> findmeterReadingForApproval(WtMeterReadingDetDTO meterReadingDTO,
            final Organisation organisation) {
        
        List<Object[]> meterData = tbMrdataJpaRepository.getPreviousReading12CycleDetails(meterReadingDTO);
        WtMeterReadingDetDTO data = null;
        final List<WtMeterReadingDetDTO> meterDetailList = new ArrayList<>(0);
        if (meterData != null && !meterData.isEmpty()) {
            for (Object[] previous12CycleDetails : meterData) {
                data = new WtMeterReadingDetDTO();
                if (previous12CycleDetails[0] != null) {
                    // data.setPrevReadingDate((Date)previous12CycleDetails[0]);

                    data.setPrevDate(Utility.dateToString((Date) previous12CycleDetails[0]));
                }
                if (previous12CycleDetails[1] != null) {
                    data.setCmrPrevRdg(Long.valueOf(previous12CycleDetails[1].toString()));
                }
                if (previous12CycleDetails[2] != null) {
                    // data.setCmrLstReadingDate((Date) previous12CycleDetails[2]);
                    data.setCmrLstDate(Utility.dateToString((Date) previous12CycleDetails[2]));
                }
                if (previous12CycleDetails[3] != null) {
                    data.setCmrLstRdg(Double.valueOf(previous12CycleDetails[3].toString()));
                }
                if (previous12CycleDetails[4] != null) {
                    String lookUpDesc = CommonMasterUtility.getNonHierarchicalLookUpObject(
                            Long.valueOf(previous12CycleDetails[4].toString()), organisation).getLookUpCode();
                    data.setPrevMtrStatus(lookUpDesc);
                }
                if (previous12CycleDetails[5] != null) {
                    data.setCpdGap(previous12CycleDetails[5].toString());
                }
                if (previous12CycleDetails[6] != null) {
                    data.setCmrNoOfDays(Long.valueOf(previous12CycleDetails[6].toString()));
                }
                if (previous12CycleDetails[7] != null) {
                    data.setCmrConsumption(Double.valueOf(previous12CycleDetails[7].toString()));
                }
                if (previous12CycleDetails[8] != null) {
                    data.setWaterCharges(Double.valueOf(previous12CycleDetails[8].toString()));
                }
                if (previous12CycleDetails[6] != null && previous12CycleDetails[7] != null) {
                    Double c01Consumption = Double.valueOf(previous12CycleDetails[7].toString())
                            / Long.valueOf(previous12CycleDetails[6].toString());
                    data.setCmrPerDayConsumption(Double.valueOf(c01Consumption));
                }
                meterDetailList.add(data);
            }

        }

        return meterDetailList;
    }

    public Boolean statusValidation(List<WtMeterReadingDetDTO> entityList) {
        final Organisation organisation = new Organisation();
        for (WtMeterReadingDetDTO statusList : entityList) {
            if (statusList.getCutRestoreFlag() != null && !statusList.getCutRestoreFlag().equals(MainetConstants.FlagC)
                    && !statusList.getCutRestoreFlag().equals(MainetConstants.FlagP)) {
                Long statusNomId = CommonMasterUtility
                        .getValueFromPrefixLookUp(MainetConstants.NOM, "MST", organisation).getLookUpId();
                Long statusCofId = CommonMasterUtility
                        .getValueFromPrefixLookUp(MainetConstants.COF, "MST", organisation).getLookUpId();
                if ((statusList.getCpdMetStatus().equals(statusNomId)
                        || statusList.getCpdMetStatus().equals(statusCofId))
                        && (!statusList.getPrevMtrStatus().equals(MainetConstants.NOM)
                                && !statusList.getPrevMtrStatus().equals(MainetConstants.COF))) {
                    return true;
                }

            }
        }
        return false;

    }

    @Override
    @Transactional(readOnly = true)
    public Map<Long, WtMeterReadingDetDTO> fetchReadingDetailsForCycleYear(WtMeterReadingDetDTO entityDTO,
            List<Long> csidn, Organisation organisation) {
        Map<Long, WtMeterReadingDetDTO> data = new HashMap<>();
        List<WtMtrDetEntity> readingDetEntity = tbMrdataJpaRepository.fetchMeterReadingDataForCycle(entityDTO, csidn);
        List<TbWtBillMasEntity> bills = tbWtBillMasJpaRepository.fetchBillsForCycle(entityDTO.getFinYear(),
                entityDTO.getCycle(), csidn, MainetConstants.BillType10);
        if (readingDetEntity != null && !readingDetEntity.isEmpty()) {
            readingDetEntity.forEach(det -> {
                WtMeterReadingDetDTO dto = new WtMeterReadingDetDTO();
                BeanUtils.copyProperties(det, dto);
                dto.setMtrRead(det.getCmrLstRdg().longValue());
                dto.setPrevDays(det.getCmrLstRdgDays2());
                if (det.getPrevReadingDate() != null)
                    dto.setPrevDate(UtilityService.convertDateToDDMMYYYY(det.getPrevReadingDate()));
                dto.setCycle(det.getCmrCycleId());
                dto.setFinYear(det.getCmrFyId());
                dto.setMeterStatus(
                        CommonMasterUtility.getNonHierarchicalLookUpObject(dto.getCpdMetStatus(), organisation).getLookUpCode());
                dto.setSelectedFlag(MainetConstants.FlagS);
                
                TbMeterMas meterMas= tbMeterMasService.findById(det.getCmrMeterId(), det.getOrgid());
                dto.setMeterOwner(meterMas.getMmOwnership());

                List<Object[]> previousData = billMasterJpaRepository.fetchPreviousStatusAndGap(dto.getCmrCcnId());
                if (previousData != null && !previousData.isEmpty()) {
                    Object[] prev = previousData.get(0);
                    if (prev[0] != null) {
                        String lookUpDesc = CommonMasterUtility
                                .getNonHierarchicalLookUpObject(Long.valueOf(prev[0].toString()),
                                        organisation)
                                .getLookUpCode();
                        dto.setPrevMtrStatus(lookUpDesc);
                    }
                    if (prev[1] != null) {
                        dto.setPrevGap(prev[1].toString());
                    }
                    if (prev[2] != null) {
                        dto.setPrevDays(Long.valueOf(prev[2].toString()));
                    }
                    if (prev[3] != null) {
                        TbMeterMas mtrMas = tbMeterMasService.findById((Long.valueOf(prev[3].toString())),
                                organisation.getOrgid());
                        String ownerDesc = CommonMasterUtility
                                .getNonHierarchicalLookUpObject(Long.valueOf(mtrMas.getMmOwnership()), organisation)
                                .getLookUpCode();
                        String mtrSz = CommonMasterUtility.getNonHierarchicalLookUpObject(mtrMas.getMmMeterSizeId(), organisation)
                                .getLookUpCode();
                        dto.setOldMeterSize(mtrSz);
                        dto.setOldMeterOwnerDesc(ownerDesc);

                        String mrDate = UtilityService.convertDateToDDMMYYYY(det.getCmrLstReadingDate());
                        Object[] cutData = tbMrdataJpaRepository.getCutDateandCutIdByCcnId(dto.getCmrCcnId(),
                                det.getCmrLstReadingDate());

                        if (cutData != null && cutData.length > 0) {
                            if (cutData[1] != null) {
                                Object[] restoreData = tbMrdataJpaRepository
                                        .getRestoreDataByCutId(Long.valueOf(cutData[1].toString()), det.getCmrLstReadingDate());
                                if (restoreData != null && restoreData.length > 0) {
                                    if (restoreData[1] != null) {
                                        dto.setMeterRestorationDate((Date) restoreData[1]);
                                    }
                                }
                            }
                        }
                    }
                }
                //If last reading was ammended then previous data should come form amendmend table(aq9 table) instead of meter reading table
                if(dto.getDummyCmrId()!=null) {
    	            TbWtCcnAq9Reading aq9Reading=aQ9Repository.findByAqCmrId(dto.getDummyCmrId());
    	            if(aq9Reading!=null) {
    	            	dto.setPrevGap(aq9Reading.getAqGapId());
    		            String lookUpDesc = CommonMasterUtility
    		                    .getNonHierarchicalLookUpObject(aq9Reading.getAqMstatId(), organisation)
    		                    .getLookUpCode();
    		            dto.setPrevMtrStatus(lookUpDesc);
    		            dto.setCmrPrevRdg(aq9Reading.getAqLastReading());
    	            }
                }
                if(entityDTO.getFrquency()!=null)
                dto.setFrquency(entityDTO.getFrquency());
                data.put(det.getCmrCcnId(), dto);
            });
        }
        if (bills != null && !bills.isEmpty()) {
            bills.forEach(bill -> {
                WtMeterReadingDetDTO dto = data.get(bill.getCsIdn());
                if (dto != null) {
                    bill.getBillDetEntity().forEach(det -> {
                        if (det.getTaxId().equals(3l)) {
                            dto.setWaterCharges(det.getBdCurTaxamt());
                        }
                    });

                    if (!MainetConstants.FlagY.equals(bill.getBmAuthFlag())) {
                        dto.setCutRestoreFlag(MainetConstants.FlagF);
                    }
                    dto.setBilledConsumption(bill.getBmConsumptionBilled());
                    dto.setBillingFlag(bill.getBmAuthFlag());
                }
            });
        }
        return data;
    }

    @Override
    public List<LookUp> fetchWardWiseSupplyZone(Long locId) {
        
        List<String> zoneList = tbMrdataJpaRepository.fetchWardWiseZone(locId);
        List<LookUp> resultZoneList = new ArrayList<>(0);
        if (zoneList != null && !zoneList.isEmpty()) {
            zoneList.forEach(zone -> {
                if (zone != null) {
                    LookUp lookUp = new LookUp();
                    lookUp.setLookUpCode(zone);
                    lookUp.setDescLangFirst(zone);
                    lookUp.setDescLangSecond(zone);
                    resultZoneList.add(lookUp);
                }
            });
        }
        Collections.sort(resultZoneList);
        return resultZoneList;
    }

    @Override
    public List<LookUp> fetchZoneWiseBinder(String zoneId) {
        

        List<Long> binderList = tbMrdataJpaRepository.fetchZoneWiseWard(zoneId);
        List<LookUp> resultWardList = new ArrayList<>(0);
        if (binderList != null && !binderList.isEmpty()) {
            binderList.forEach(bindr -> {
                if (bindr != null) {
                    LookUp lookUp = new LookUp();
                    lookUp.setLookUpId(bindr);
                    resultWardList.add(lookUp);
                }

            });
        }
        return resultWardList;
    }

    @Override
    @Transactional(readOnly = true)
    public String findWardNameWise(Long locId) {

        return tbMrdataJpaRepository.findwardName(locId);
    }

    /*
     * @Override public Boolean findMokStatus() {  List<BigInteger> statusOf12Cycles =
     * tbMrdataJpaRepository .get12MonCyclesForSlum(mtrReading); return null; }
     */
    @Override
    public Boolean findMokStatus(List<WtMeterReadingDetDTO> entityList) {
        
        for (WtMeterReadingDetDTO mtrReading : entityList) {
            List<BigInteger> statusOf12Cycles = tbMrdataJpaRepository.get12MonCyclesForSlum(mtrReading);
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public WtMeterReadingDetDTO fetchReadingDetailsForCycleYear(WtMeterReadingDetDTO entityDTO, Long csIdn) {
        WtMeterReadingDetDTO dto = null;
        WtMtrDetEntity entity = tbMrdataJpaRepository.fetchReadingDetailsForCycleYear(entityDTO, csIdn);
        if (entity != null) {
            dto = new WtMeterReadingDetDTO();
            BeanUtils.copyProperties(entity, dto);
        }
        return dto;
    }

    @Override
    @Transactional
    public String getCycleByCycleId(Long cycle) {
        return tbMrdataJpaRepository.getCycleByCycleId(cycle);
    }

    @Override
    @Transactional
    public Object[] getCsIdnByCcn(String ccnNum) {
        
        return tbMrdataJpaRepository.getCsIdnByCcn(ccnNum);
    }

    @Override
    @Transactional
    public Object[] getLastMeterReadingCycleId(Long csIdn) {
        
        return tbMrdataJpaRepository.getLastMeterReadingCycleId(csIdn);
    }

    @Override
    @Transactional
    public boolean findPreviousCycleReading(Long feq, Long cycleId, Long currentCycleId) {
        

        List<Long> cycleIdList = tbMrdataJpaRepository.findCyclesByfeqId(feq);
        if (cycleIdList != null && !cycleIdList.isEmpty()) {
            for (int i = 0; i < cycleIdList.size(); i++) {
                if (cycleId != cycleIdList.get(0)) {
                    Collections.rotate(cycleIdList, -1);
                }

            }

        }

        if (cycleIdList != null && !cycleIdList.isEmpty() && currentCycleId.equals(cycleIdList.get(1))) {
            return true;
        } else {
            return false;
        }

    }

    @Override
    @Transactional
    public void findCutStatusForCurrentCycle(WtMeterReadingDetDTO data, Long ccnId, Date prvRdgDate, Date mrDate) {
        Organisation organisation = new Organisation();
        organisation.setOrgid(data.getOrgid());
        DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        String date = df.format(mrDate);
        mrDate = Utility.stringToDate(date);
        Long aq8Id = 0l;
        // fetching cut details if exists in current cycle
        Object[] cutData = tbMrdataJpaRepository.getCutDateandCutIdByCcnId(ccnId, mrDate);

        if (cutData != null && cutData.length > 0) {
            if (cutData[0] != null) {
                data.setMeterCutOffDate((Date) cutData[0]);
            }
            if (cutData[1] != null) {
                data.setCutId(Long.valueOf(cutData[1].toString()));
            }
            if (cutData[2] != null) {
                aq8Id = Long.valueOf(cutData[2].toString());
                String aq8ReasonForMVP = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(aq8Id, organisation)
                        .getLookUpCode();
                data.setAq8ReasonForMVP(aq8ReasonForMVP);
            }
            if (cutData[3] != null) {
                data.setCutReading(Long.valueOf(cutData[3].toString()));
            }

            if (data.getCutId() != null) {
                Object[] restoreData = tbMrdataJpaRepository.getRestoreDataByCutId(data.getCutId(), mrDate);
                if (restoreData != null && restoreData.length > 0) {
                    data.setAq8ReasonForMVP(null);
                    if (restoreData[1] != null) {
                        data.setMeterRestorationDate((Date) restoreData[1]);
                    }

                    if (data.getRestoreReading() == null || data.getRestoreReading() == 0l) {
                        data.setCutReadingNotAvailable(MainetConstants.FlagY);
                    }
                    if (prvRdgDate != null && (data.getMeterRestorationDate().after(prvRdgDate)
                    		/* || data.getMeterRestorationDate().equals(prvRdgDate)*/)
                            && (data.getMeterRestorationDate().before(mrDate) || org.apache.commons.lang3.time.DateUtils.isSameDay(data.getMeterRestorationDate(), mrDate))) {
                        data.setRestoreFlag(MainetConstants.FlagR);
                        if (restoreData[0] != null) {
                            aq8Id = Long.valueOf(restoreData[0].toString());
                            data.setAq8ReasonId(aq8Id);
                        }
                        if (restoreData[2] != null) {
                            data.setRestoreReading(Long.valueOf(restoreData[2].toString()));
                        }
                        
                        if (cutData[4] != null) {
                           TbMeterMas meterMas= tbMeterMasService.findById(Long.valueOf(cutData[4].toString()), data.getOrgid());
                           String meterSize = CommonMasterUtility.getNonHierarchicalLookUpObject(meterMas.getMmMeterSizeId(), organisation).getLookUpCode();
                           data.setOldMeterSize(meterSize);
                           
                           String ownershp = CommonMasterUtility.getNonHierarchicalLookUpObject(meterMas.getMmOwnership(), organisation).getLookUpCode();
                           data.setOldMeterOwnerDesc(ownershp);
                        }
                    } 
                }
            }
            //If connection is not restored then will check for cut status in current cycle
            if (!MainetConstants.FlagR.equals(data.getRestoreFlag())) {
                if (prvRdgDate != null && (data.getMeterCutOffDate().after(prvRdgDate)
                        /*|| data.getMeterCutOffDate().equals(prvRdgDate)*/) //D-36009 when cut off date and prv reding date is same status should be COF instead of NOM
                        && (data.getMeterCutOffDate().before(mrDate) || //data.getMeterCutOffDate().equals(mrDate))) { defect #88184 compare same date
                        		org.apache.commons.lang3.time.DateUtils.isSameDay(data.getMeterCutOffDate(), mrDate))) {
                    data.setCutRestoreFlag(MainetConstants.FlagC);
                    data.setAq8ReasonId(aq8Id);
                } else if (data.getMeterRestorationDate() == null && data.getMeterCutOffDate().before(mrDate)) {
                    if (data.getCutRestoreFlag() == null) {
                        data.setCutRestoreFlag(MainetConstants.FlagC);
                    }
                    data.setCutStatusAfterNom(MainetConstants.FlagY);

                }else {
                	//If there is no cut and restoration in current cycle by default setting cut and restore date as null
                	   data.setMeterCutOffDate(null);
                	   if (!MainetConstants.FlagR.equals(data.getRestoreFlag())) {
                		   data.setMeterRestorationDate(null); 
                	   }
                }

            } 
        }
    }

    // feching list of all connections which have meter reading for selected period
    // and their bill is not approved
    @Override
    public List<LookUp> findCcnNumberWithLatestMeterReading(WtMeterReadingDetDTO wtMrDTO) {
        List<Object[]> findCcn = null;
        if (wtMrDTO.getMeterType().equals("M")) {
            findCcn = tbMrdataJpaRepository.findCcnNumFamilyConnectionWithMeterReading(wtMrDTO);
        } else {

            findCcn = tbMrdataJpaRepository.findCcnNumIndividualConnectionWithMeterReading(wtMrDTO);
        }
        List<LookUp> resultCcnList = new ArrayList<>(0);
        if (findCcn != null && !findCcn.isEmpty()) {

            findCcn.forEach(cCns -> {
                LookUp lookUp = new LookUp();
                lookUp.setLookUpCode(cCns[0].toString());
                lookUp.setDescLangFirst(cCns[1].toString() + MainetConstants.WINDOWS_SLASH + " " + cCns[0].toString());
                resultCcnList.add(lookUp);

            });
        }
        return resultCcnList;

    }

    @Override
    @Transactional(readOnly = true)
    public List<WtMeterReadingDetDTO> findWaterMeterReadingRecords(final WtMeterReadingDetDTO entityDTO,
            final String finYearId, final String dependsOnType, final List<MeterReadingMonthDTO> monthList, Date mrDate) {
        final Organisation organisation = new Organisation();
        organisation.setOrgid(entityDTO.getOrgid());

        final List<WtMeterReadingDetDTO> dto = new ArrayList<>(0);
        WtMeterReadingDetDTO data = null;

        final List<Object[]> waterList = tbMrdataJpaRepository.findWaterMeterReadingByCcn(entityDTO);

        if ((waterList != null) && !waterList.isEmpty()) {
            Object[] water = waterList.get(0);

            data = new WtMeterReadingDetDTO();
            data.setLgIpMac(Utility.getMacAddress());
            // data.setCpdMetStatus(0l);
            data.setOrgid(entityDTO.getOrgid());
            if (water[0] != null) {
                data.setCmrCcnId(Long.valueOf(water[0].toString()));
            }
            if (water[1] != null) {
                data.setCsCcn(water[1].toString());
            }
            if (water[2] != null) {
                data.setCsCcnStatus(water[2].toString());
                data.getCsmrInfoDto().setCsCcnStatus(water[2].toString());
            }

            if (water[3] != null) {
                data.setEstWtReq(Double.valueOf(water[3].toString()));
            }
            if (water[4] != null) {
                data.setCmrMeterId(Long.valueOf(water[4].toString()));
            }
            if (water[9] != null) {
                data.setCmrId(Long.valueOf(water[9].toString()));
            }

            if (water[10] != null) {
                data.setCmrLstRdg(Double.valueOf(water[10].toString()));
                data.setMtrRead(Long.valueOf(water[10].toString()));

                data.setCmrPrevRdg(Long.valueOf(water[10].toString()));
            } else if (water[15] != null) {

                data.setCmrPrevRdg(Long.valueOf(water[15].toString())); // For First Time Reading
            } else {
                Object[] reading = tbMrdataJpaRepository.findInitialReading(data.getCmrMeterId());
                if (reading != null) {
                    data.setCmrPrevRdg(Long.valueOf(reading[0].toString()));
                    data.setPrevReadingDate((Date) reading[1]);
                    data.setPrevDate(Utility.dateToString((Date) reading[1]));
                }
            }

            if (water[14] != null) {
                data.setCpdMetStatus(Long.valueOf(water[14].toString()));
                data.setCpdMetStatus1(Long.valueOf(water[14].toString()));
                data.setMeterStatus(CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(water[14].toString()),
                                UserSession.getCurrent().getOrganisation())
                        .getLookUpCode());
            }

            if (water[13] != null) {
            	/*Enhancement #147224 this conditin added*/
            	LOGGER.error("water[52] value "+water[52]);
            	if (water[52] != null && !(water[52].toString().equals("First Billing"))) {
            		LOGGER.error("inside the First Billing condition");
                data.setPrevGap(water[13].toString());
            	}
                data.setCpdGap(water[13].toString());
            }

            if (water[11] != null) {
                data.setCmrLstReadingDate((Date) water[11]);
                data.setCmrLstDate(UtilityService.convertDateToDDMMYYYY((Date) water[11]));
            } else if (water[16] != null) {
                data.setCmrLstReadingDate((Date) water[16]);
            }
            final Calendar cal = Calendar.getInstance();
            if (data.getPrevDate() != null) {
                Date date1 = Utility.stringToDate(data.getPrevDate());
                cal.setTime(date1);
                cal.add(Calendar.DATE, 1);
                date1 = cal.getTime();
                data.setCurrentAddedDate(date1);
            }
            if (water[7] != null) {
                data.setFolio(Long.valueOf(water[7].toString()));
            }
            if (water[17] != null) {
                data.setCmeCmsId(Long.valueOf(water[17].toString()));
            }

            if (water[0] != null) {
                data.getCsmrInfoDto().setCsIdn(Long.valueOf(water[0].toString()));
            }
            if (water[1] != null) {
                data.getCsmrInfoDto().setCsCcn(water[1].toString());
            }
            if (water[4] != null) {
                data.getCsmrInfoDto().setCsMeterId(Long.valueOf(water[4].toString()));
            }
            if (water[18] != null) {
                data.getCsmrInfoDto().setCsName(water[18].toString());
            }
            if (water[19] != null) {
                data.getCsmrInfoDto().setCsMname(water[19].toString());
            }
            if (water[20] != null) {
                data.getCsmrInfoDto().setCsLname(water[20].toString());
            }
            if (water[21] != null) {
                data.getCsmrInfoDto().setCsEmail(water[21].toString());
            }
            if (water[22] != null) {
                data.getCsmrInfoDto().setCsNoOfUsers(Long.valueOf(water[22].toString()));
            }
            if (water[23] != null) {
                data.getCsmrInfoDto().setCsNoOfTaps(Long.valueOf(water[23].toString()));
            }

            if (water[24] != null) {
                data.getCsmrInfoDto().setCsMeteredCcn(Long.valueOf(water[24].toString()));
                data.setMeterType(CommonMasterUtility
                        .getNonHierarchicalLookUpObject(Long.valueOf(water[24].toString()), organisation)
                        .getLookUpCode());
            }

            if (water[25] != null) {
                data.getCsmrInfoDto().setCsCcnSize(Long.valueOf(water[25].toString()));
            }
            if (water[26] != null) {
                data.getCsmrInfoDto().setCsNoOfFamlies(Long.valueOf(water[26].toString()));
            }
            if (water[27] != null) {
                data.getCsmrInfoDto().setRateCode(water[27].toString());
                data.getCsmrInfoDto().setCsRateCode(Long.valueOf(water[27].toString()));
            }
            if (water[28] != null) {
                data.getCsmrInfoDto().setBillingRule(water[28].toString());
            }
            if (water[29] != null) {
                data.getCsmrInfoDto().setCsTrmGroup1(Long.valueOf(water[29].toString()));
            }
            if (water[30] != null) {
                data.getCsmrInfoDto().setCsTrmGroup2(Long.valueOf(water[30].toString()));
            }
            if (water[31] != null) {
                data.getCsmrInfoDto().setCsTrmGroup3(Long.valueOf(water[31].toString()));
            }
            if (water[32] != null) {
                data.getCsmrInfoDto().setCsTrmGroup4(Long.valueOf(water[32].toString()));
            }
            if (water[33] != null) {
                data.getCsmrInfoDto().setCsTrmGroup5(Long.valueOf(water[33].toString()));
            }
            if (water[34] != null) {
                data.getCsmrInfoDto().setGroupCategory(Long.valueOf(water[34].toString()));
            }
            if (water[35] != null) {
                data.getCsmrInfoDto().setGroupCode(water[35].toString());
            }
            if (water[36] != null) {
                data.getCsmrInfoDto().setNoOfFlats(Long.valueOf(water[36].toString()));
            }
            if (water[37] != null) {
                data.setCmrNoOfDays(Long.valueOf(water[37].toString()));
            }

            if (water[38] != null) {
                data.setMeterOwner(Long.valueOf(water[38].toString()));
            }

            if (water[39] != null) {
                data.setSlumOrNonSlum((water[39].toString()));
            }
            if (water[29] != null) {
                data.setTariffGroup(Long.valueOf(water[29].toString()));
            }
            if (water[40] != null) {
                data.getCsmrInfoDto().setSewerageChrAlwd(Long.valueOf(water[40].toString()));
            }
            if (water[41] != null) {
                data.setActionFlag(water[41].toString());
            }
            if (water[42] != null) {
                data.setFinYear(Long.valueOf(water[42].toString()));
            }
            if (water[43] != null) {
                data.setPrevDate(Utility.dateToString((Date) water[43]));
                data.setPrevReadingDate((Date) water[43]);
            }
            if (water[44] != null) {
                data.setCmrPrevReading(Long.valueOf(water[44].toString()));
                data.setCmrPrevRdg(Long.valueOf(water[44].toString()));
            }
            if (water[45] != null) {
                data.setCmrConsumption(Double.valueOf(water[45].toString()));
            }
            if (water[46] != null) {
                data.setExtraConsumption(Double.valueOf(water[46].toString()));
            }
            if (water[47] != null) {
                data.setBillId(Long.valueOf(water[47].toString()));
            }
            if (water[48] != null) {
                data.setPrevDays(Long.valueOf(water[48].toString()));
            }
            if (water[49] != null) {
                data.getCsmrInfoDto().setCsQuotaKl(Long.valueOf(water[49].toString()));
            }
            if (water[50] != null) {
                data.setC01Flag(water[50].toString());
                data.setC01Flag1(water[50].toString());
            }
            if (water[51] != null) { // Bill Approval Status
                if (data.getCsCcnStatus().matches("M[A-Z].*") || data.getCsCcnStatus().matches("SB.*")) {
                    if (water[51].toString().equals("Y")) {
                        data.setSelectedFlag("S"); // Setting 'S' Flag to disabled edit meter reading
                    }
                } else { //CP can Not edit in meter edit screen , it can edit while taking meter reading of main
                    data.setSelectedFlag("S");// Setting 'S' Flag to disabled edit meter reading
                }
            }
            if(water[53] != null) {
            	data.getCsmrInfoDto().setCsFromDt((Date)water[53]);
            }
            if(water[54] != null) {
            	data.getCsmrInfoDto().setCsToDt((Date)water[54]);
            }

            // Check if any of the bills of this connection are pending approval, if pending set cut-restore flag to F

            TbWtBillMasEntity flagCount = tbWtBillMasJpaRepository.checkBillFlagForConnection(
                    data.getCmrId());
            if (flagCount != null) {

                data.setCutRestoreFlag(MainetConstants.FlagF + MainetConstants.operator.LEFT_BRACKET
                        + MainetConstants.DesignationAuthCode.fromValue(flagCount.getBmAuthFlag())
                        + MainetConstants.operator.RIGHT_BRACKET);
            }
            // Defect. #121991
            List<TbWtBillMasEntity> pendingBill = tbWtBillMasJpaRepository.checkAllBillFlagForConnection(entityDTO.getCsCcn());
            if (pendingBill != null && !pendingBill.isEmpty()) {
                data.setBillingFlag(pendingBill.get(0).getBmAuthFlag());
            } else {
                data.setBillingFlag(MainetConstants.FlagY);
            }

            if (data.getActionFlag() != null && data.getActionFlag().equals(MainetConstants.FlagC)
                    && !MainetConstants.FlagP.equals(data.getCutRestoreFlag())) {
                data.setCutRestoreFlag(MainetConstants.FlagC);
            }
            Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOK, "MST", organisation)
                    .getLookUpId();

            data.setMokId(lookUpId);
            Long meterId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MLS, "MST", organisation)
                    .getLookUpId();
            Long nomLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.NOM, "MST", organisation)
                    .getLookUpId();
            if (data.getCmrCcnId() != null) {
                // Finding cut status in current cycle
                findCutStatusForCurrentCycle(data, data.getCmrCcnId(), data.getPrevReadingDate(), data.getCmrLstReadingDate());

                if (!MainetConstants.NewWaterServiceConstants.NON_METER.equals(data.getMeterType())) {
                    if (data.getCutRestoreFlag() != null
                            && data.getCutRestoreFlag().equals(MainetConstants.FlagC)
                            && !MainetConstants.FlagY.equals(data.getCutStatusAfterNom())) {
                        data.setCpdMetStatus(nomLookupId);
                    }
                } else if (MainetConstants.NewWaterServiceConstants.NON_METER.equals(data.getMeterType())) {
                    if (data.getCutRestoreFlag() != null
                            && data.getCutRestoreFlag().equals(MainetConstants.FlagC)
                            && !MainetConstants.FlagY.equals(data.getCutStatusAfterNom())) {
                        data.setCpdMetStatus(meterId);
                    }
                }
            }
            String aq8Reason = "";
            if (data.getAq8ReasonId() != null) {
                // other field to be used for AQ8 reason code instead of cpdValue
                aq8Reason = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(data.getAq8ReasonId(), organisation)
                        .getOtherField();
                data.setAq8ReasonCode(aq8Reason);
            }
            List<Object[]> previousData = billMasterJpaRepository.fetchPreviousStatusAndGap(data.getCmrCcnId());
            if (previousData != null && !previousData.isEmpty()) {

                if (previousData.get(0)[0] != null) {
                    String lookUpDesc = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(Long.valueOf(previousData.get(0)[0].toString()),
                                    UserSession.getCurrent().getOrganisation())
                            .getLookUpCode();
                    data.setPrevMtrStatus(lookUpDesc);
                }
                if (previousData.get(0)[1] != null) {
                    data.setPrevGap(previousData.get(0)[1].toString());
                }
            }
            data.getCsmrInfoDto().setMeterReadingDto(data);
            dto.add(data);

        }

        return dto;
    }

    // updates meter reading against meter reading id
    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
    private void updateMeterReading(WtMtrDetEntity wtMtrDetEntity, Organisation organisation) {
        tbMrdataJpaRepository.updateMeterReading(wtMtrDetEntity, organisation);
    }

    public Boolean meterReadingValidationforChildAndMainCcn(WtMeterReadingDetDTO readingDto) {
        final Integer noOfChildCcns = tbMrdataJpaRepository.findFamilyCcnsChildCount(readingDto);
        final Integer countOfReadingCcns = tbMrdataJpaRepository.findChildReadingCount(readingDto);
        if (noOfChildCcns == countOfReadingCcns) {
            return true;
        } else
            return false;

    }

    @Override
    @Transactional(readOnly = true)
    public Object[] fetchDataForConnection(Long bmYear, Long cycleId, Long csIdn) {
        Object[] data = tbMrdataJpaRepository.fetchDataForApproval(bmYear, cycleId, csIdn);
        return data;
    }

    @Override
    public List<LookUp> removeCcnAfterSavingData(List<LookUp> ccnList, String csCcn) {
        List<LookUp> ccnListAfterRemoveCcn = new ArrayList<>();
        for (LookUp eachLookUp : ccnList) {
            if (eachLookUp.getLookUpCode().equals(csCcn)) {
                continue;
            } else {
                ccnListAfterRemoveCcn.add(eachLookUp);
            }
        }
        return ccnListAfterRemoveCcn;
    }

    @Override
    public WtMeterReadingDetDTO getMeterReadingDetailsOnEdit(String csCcn, Long orgId, Long locId) {

        final List<Object[]> waterList = tbMrdataJpaRepository.getMeterReadingDetailsOnEdit(csCcn, locId);
        WtMeterReadingDetDTO data = null;
        if ((waterList != null) && !waterList.isEmpty()) {
            Object[] water = waterList.get(0);
            data = new WtMeterReadingDetDTO();
            data.setOrgid(orgId);
            if (water[0] != null) {
                data.setCmrCcnId(Long.valueOf(water[0].toString()));
            }
            if (water[1] != null) {
                data.setCsCcn(water[1].toString());
            }
            if (water[2] != null) {
                data.setCsCcnStatus(water[2].toString());
                data.getCsmrInfoDto().setCsCcnStatus(water[2].toString());
            }
            if (water[3] != null) {
                data.setFrquency(Long.valueOf(water[3].toString()));
                ;
            }
            if (water[4] != null) {
                data.setWardZone2(water[4].toString());
            }
            if (water[5] != null) {
                data.setWardZone3(Long.valueOf(water[5].toString()));
            }
            if (water[6] != null) {
                data.setWardZone1(Long.valueOf(water[6].toString()));
            }
            if (water[7] != null) {
                data.setFinYear(Long.valueOf(water[7].toString()));
            }
            if (water[8] != null) {
                data.setCycle(Long.valueOf(water[8].toString()));
            }
            if (water[9] != null) {
                data.setMeterType("M");// Family
            } else {
                final Integer noOfChildCcns = tbMrdataJpaRepository.findFamilyCcnsChildCount(data);
                if (noOfChildCcns == 0) {
                    data.setMeterType("S");// Family
                } else {
                    data.setMeterType("M");// Family
                }
            }
            if (water[10] != null) {  //Setting bill approval Flag Defect73407
                data.setBillingFlag(water[10].toString());
            }
        }
        return data;
    }

    @Override
    @Transactional(readOnly = true)
    public List<LookUp> fetchBinderByWard(Long locId) {
        
        List<Object[]> binderList = tbMrdataJpaRepository.fetchBinderByWard(locId);
        List<LookUp> resultBinderList = new ArrayList<>(0);
        if (binderList != null && !binderList.isEmpty()) {
            binderList.forEach(binder -> {
                if (binder != null) {
                    LookUp lookUp = new LookUp();
                    lookUp.setLookUpId(Long.valueOf(binder[0].toString()));
                    lookUp.setLookUpCode(binder[1].toString());

                    resultBinderList.add(lookUp);
                }
            });
        }
        // Collections.sort(resultBinderList);
        return resultBinderList;
    }
                        
	@Override
	public List<String> fetchChildConnectionsByParent(String csCcn) {  // This method is added for Approval Page Validation 12_06_20
		List<String> csCcnList = new ArrayList<>();
		final List<TbWtCsmrInfoEntity> entityList = tbMrdataJpaRepository.fetchChildConnectionsByParent(csCcn);
		if (entityList != null && !entityList.isEmpty()) {
			entityList.parallelStream().filter(
					s -> s.getCsCcnStatus() != null && !s.getCsCcnStatus().equals(MainetConstants.CCN_STATUS.SUB))
					.forEach(child -> {csCcnList.add(child.getCsCcn());
					});
		}
		return csCcnList;
	}

	@Override
	@Transactional
	public String findBmApprFlagByCsId(Long ccnId) { // This method is added for Approval Page Validation 10_06_20
		return tbMrdataJpaRepository.findBmApprFlagByCsId(ccnId);
	}
	
	//method to calculate 100% ExtraCunsumption
	//Enhancement #89256
	 private void get100PercentConsumptionCalculation(WtMeterReadingDetDTO mtrReading, Organisation organisation) {
	        String ccnStatusCode = CommonMasterUtility
	                .getNonHierarchicalLookUpObject(mtrReading.getCpdMetStatus(), organisation).getLookUpCode();
	        String ownerDesc = CommonMasterUtility.getNonHierarchicalLookUpObject(mtrReading.getMeterOwner(), organisation)
	                .getLookUpCode();
	        Long exmLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.EXM, "MST", organisation)
	                .getLookUpId();
	        Long mmrLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MMR, "MST", organisation)
	                .getLookUpId();
	        Long tprLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.TPR, "MST", organisation)
	                .getLookUpId();
	        Long rvsLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.RVS, "MST", organisation)
	                .getLookUpId();
	        Long NATLookupId = CommonMasterUtility.getValueFromPrefixLookUp("NAT", "MST", organisation)
	                .getLookUpId();
	        Long NAPLookupId = CommonMasterUtility.getValueFromPrefixLookUp("NAP", "MST", organisation)
	                .getLookUpId();
	        Long monthFeqLookupId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagM, "FEQ", organisation)
	                .getLookUpId();
	        String dateToApply100PerConsumStr=CommonMasterUtility.getDefaultValueByOrg("CAD", organisation).getLookUpCode();
             //String dateToApply100PerConsumStr="2020-10-01";
             Date dateToApply100PerConsum = null;
             String DateStringFormatter=null;
             final Format formatter = new SimpleDateFormat(MainetConstants.DATE_FORMATS);
             try {
				 dateToApply100PerConsum = new SimpleDateFormat(MainetConstants.DATE_FORMATS).parse(dateToApply100PerConsumStr);
			} catch (ParseException e) {
				
				e.printStackTrace();
				throw new FrameworkException(e, "100 percent consumption is not defined or defined with improper format");	
			}
	        if ((ccnStatusCode.equals(MainetConstants.EXM) || ccnStatusCode.equals(MainetConstants.MMR)
	                || ccnStatusCode.equals(MainetConstants.TPR) || ccnStatusCode.equals(MainetConstants.RVS) || ccnStatusCode.equals("NAT") || ccnStatusCode.equals("NAP"))
	                && ownerDesc.equals(MainetConstants.PRIVATE)) {
	        	//Slum 25% & 100% consumption
	            if (MainetConstants.Slum.equals(mtrReading.getSlumOrNonSlum())) {
	            	//Monthly Frequency Slum Commercial 6 month & Domestic 12 month
	                if (mtrReading.getFrquency().equals(monthFeqLookupId)) {
	                	//dateToApply100PerConsum=DateUtils.addMonths(dateToApply100PerConsum, 12);
	                	DateStringFormatter=formatter.format(dateToApply100PerConsum);
	                	
	                	//3.1d ENH Slum Commercial 6month calculation 6 cycle
	                	String connectionPurpose = String.valueOf(CommonMasterUtility.getHierarchicalLookUp(mtrReading.getCsmrInfoDto().getCsTrmGroup1(), organisation).getDescLangFirst());	                	
	                	if (MainetConstants.Water.COMMERCIAL_CODE.equalsIgnoreCase(connectionPurpose)) {
	                		List<BigInteger> statusOf6Cycles = tbMrdataJpaRepository.get6MonCyclesForSlumCommercialForDateToApply(mtrReading , DateStringFormatter);
		                    if (statusOf6Cycles != null && !statusOf6Cycles.isEmpty() && statusOf6Cycles.size() == 6) {
		                        for (BigInteger each6MStatus : statusOf6Cycles) {
		                            Long stat = each6MStatus.longValue();
		                            if(ccnStatusCode.equals("NAT") || ccnStatusCode.equals("NAP")) {
		                            	calculate25PercentConsumptionForNATAndNAP(mtrReading, stat, exmLookupId, mmrLookupId, tprLookupId,
			                                    rvsLookupId,NATLookupId,NAPLookupId);
		                            }else {
		                            calculate100And25PercentConsumption(mtrReading, stat, exmLookupId, mmrLookupId, tprLookupId,
		                                    rvsLookupId,NATLookupId,NAPLookupId);
		                            }
		                            if (mtrReading.getCalculatedConsumption() != null
		                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
		                                break;
		                            }

		                        }
		                    }
	                	} else {
	                		//Slum Domestic 12 month
	                		List<BigInteger> statusOf12Cycles = tbMrdataJpaRepository.get12MonCyclesForSlumForDateToApply(mtrReading,DateStringFormatter);
		                    if (statusOf12Cycles != null && !statusOf12Cycles.isEmpty() && statusOf12Cycles.size() == 12) {
		                        for (BigInteger eachStatus : statusOf12Cycles) {
		                            Long status = eachStatus.longValue();
		                            if(ccnStatusCode.equals("NAT") || ccnStatusCode.equals("NAP")) {
		                            	calculate25PercentConsumptionForNATAndNAP(mtrReading, status, exmLookupId, mmrLookupId, tprLookupId,
			                                    rvsLookupId,NATLookupId,NAPLookupId);
		                            }else {
		                            calculate100And25PercentConsumption(mtrReading, status, exmLookupId, mmrLookupId, tprLookupId,
		                                    rvsLookupId,NATLookupId,NAPLookupId);
		                            }
		                            if (mtrReading.getCalculatedConsumption() != null
		                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
		                                break;
		                            }
		                        }
		                    }
	                	}
	                } else {
	                	//Quarterly Frequency Slum Commercial 2 month cycle & Domestic 4 month
	                	//dateToApply100PerConsum=DateUtils.addMonths(dateToApply100PerConsum, 12);
	                	DateStringFormatter=formatter.format(dateToApply100PerConsum);
	                	
	                	//3.1d ENH Slum Commercial 6month calculation 2 cycle
	                	String connectionPurpose = String.valueOf(CommonMasterUtility.getHierarchicalLookUp(mtrReading.getCsmrInfoDto().getCsTrmGroup1(), organisation).getDescLangFirst());                	
	                	if (MainetConstants.Water.COMMERCIAL_CODE.equalsIgnoreCase(connectionPurpose)) {
	                		List<BigInteger> statusOf2Cycles = tbMrdataJpaRepository.get2QuaCyclesForSlumCommercialForDateToApply(mtrReading , DateStringFormatter);
		                    if (statusOf2Cycles != null && !statusOf2Cycles.isEmpty() && statusOf2Cycles.size() == 2) {
		                        for (BigInteger each2QStatus : statusOf2Cycles) {
		                            Long equStatus = each2QStatus.longValue();
		                            if(ccnStatusCode.equals("NAT") || ccnStatusCode.equals("NAP")) {
		                            	calculate25PercentConsumptionForNATAndNAP(mtrReading, equStatus, exmLookupId, mmrLookupId, tprLookupId,
			                                    rvsLookupId,NATLookupId,NAPLookupId);
		                            }else {
		                            calculate100And25PercentConsumption(mtrReading, equStatus, exmLookupId, mmrLookupId, tprLookupId,
		                                    rvsLookupId,NATLookupId,NAPLookupId);
		                            }
		                            if (mtrReading.getCalculatedConsumption() != null
		                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
		                                break;
		                            }

		                        }
		                    }	                		
						} else {
							//Slum Domestic 4 cycle
							List<BigInteger> statusOf4Cycles = tbMrdataJpaRepository.get4QuaCyclesForSlumForDateToApply(mtrReading, DateStringFormatter);
							if (statusOf4Cycles != null && !statusOf4Cycles.isEmpty() && statusOf4Cycles.size() == 4) {
								for (BigInteger each4QStatus : statusOf4Cycles) {
									Long eachStat = each4QStatus.longValue();
									if (ccnStatusCode.equals("NAT") || ccnStatusCode.equals("NAP")) {
										calculate25PercentConsumptionForNATAndNAP(mtrReading, eachStat, exmLookupId,
												mmrLookupId, tprLookupId, rvsLookupId, NATLookupId, NAPLookupId);
									} else {
										calculate100And25PercentConsumption(mtrReading, eachStat, exmLookupId,
												mmrLookupId, tprLookupId, rvsLookupId, NATLookupId, NAPLookupId);
									}
									if (mtrReading.getCalculatedConsumption() != null
											&& mtrReading.getCalculatedConsumption().equals(0d)) {
										break;
									}

								}
							}
						}
	                }
	            } else {
	            	//NonSlum 25% & 100% consumption monthly frequency
	                if (mtrReading.getFrquency().equals(monthFeqLookupId)) {
	                	//dateToApply100PerConsum=DateUtils.addMonths(dateToApply100PerConsum, 6);
	                	 DateStringFormatter=formatter.format(dateToApply100PerConsum);
	                    List<BigInteger> statusOf6Cycles = tbMrdataJpaRepository.get6MonCyclesForNonSlumForDateToApply(mtrReading , DateStringFormatter);
	                    if (statusOf6Cycles != null && !statusOf6Cycles.isEmpty() && statusOf6Cycles.size() == 6) {
	                        for (BigInteger each6MStatus : statusOf6Cycles) {
	                            Long stat = each6MStatus.longValue();
	                            if(ccnStatusCode.equals("NAT") || ccnStatusCode.equals("NAP")) {
	                            	calculate25PercentConsumptionForNATAndNAP(mtrReading, stat, exmLookupId, mmrLookupId, tprLookupId,
		                                    rvsLookupId,NATLookupId,NAPLookupId);
	                            }else {
	                            calculate100And25PercentConsumption(mtrReading, stat, exmLookupId, mmrLookupId, tprLookupId,
	                                    rvsLookupId,NATLookupId,NAPLookupId);
	                            }
	                            if (mtrReading.getCalculatedConsumption() != null
	                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
	                                break;
	                            }

	                        }
	                    }
	                } else {
	                	//dateToApply100PerConsum=DateUtils.addMonths(dateToApply100PerConsum, 6);
	                	DateStringFormatter=formatter.format(dateToApply100PerConsum);
	                    List<BigInteger> statusOf2Cycles = tbMrdataJpaRepository.get2QuaCyclesForNonSlumForDateToApply(mtrReading , DateStringFormatter);
	                    if (statusOf2Cycles != null && !statusOf2Cycles.isEmpty() && statusOf2Cycles.size() == 2) {
	                        for (BigInteger each2QStatus : statusOf2Cycles) {
	                            Long equStatus = each2QStatus.longValue();
	                            if(ccnStatusCode.equals("NAT") || ccnStatusCode.equals("NAP")) {
	                            	calculate25PercentConsumptionForNATAndNAP(mtrReading, equStatus, exmLookupId, mmrLookupId, tprLookupId,
		                                    rvsLookupId,NATLookupId,NAPLookupId);
	                            }else {
	                            calculate100And25PercentConsumption(mtrReading, equStatus, exmLookupId, mmrLookupId, tprLookupId,
	                                    rvsLookupId,NATLookupId,NAPLookupId);
	                            }
	                            if (mtrReading.getCalculatedConsumption() != null
	                                    && mtrReading.getCalculatedConsumption().equals(0d)) {
	                                break;
	                            }

	                        }
	                    }
	                }
	            }
	        }

	        if (mtrReading.getCalculatedConsumption() != null && !mtrReading.getCalculatedConsumption().equals(0d)) {
	            mtrReading.setExtraConsumption(Double.valueOf(Math.round(mtrReading.getCalculatedConsumption())));
	            mtrReading.setCmrConsumption(Double.valueOf(Math.round(mtrReading.getBillConsumptionIn25Per())));
	       } else {
	            mtrReading.setExtraConsumption(Double.valueOf(MainetConstants.ZERO));
	        }

	    }
	 
	// 100% consumption calculation Logic
	    private void calculate100And25PercentConsumption(WtMeterReadingDetDTO mtrReading, Long status, Long exmLookupId,
	            Long mmrLookupId, Long tprLookupId, Long rvsLookupId,Long natLookupId,Long napLookupId) {
	        Double calculatedConsumption;
	        if (status.equals(exmLookupId) || status.equals(mmrLookupId) || status.equals(tprLookupId)
	                || status.equals(rvsLookupId)) {
	            if (mtrReading.getCmrConsumption() != null) {
	                Double actualConsumption = mtrReading.getCmrConsumption() / mtrReading.getCmrNoOfDays();
	                Double estimatedConsumption = mtrReading.getEstWtReq() / 1000;
	              
	                if (estimatedConsumption >= actualConsumption) {
	                    calculatedConsumption = (estimatedConsumption * 1) * mtrReading.getCmrNoOfDays();
	                    mtrReading.setBillConsumptionIn25Per(estimatedConsumption*mtrReading.getCmrNoOfDays());
	                    mtrReading.setCalculatedConsumption(calculatedConsumption);
	                } else {
	                    calculatedConsumption = (actualConsumption * 1) * mtrReading.getCmrNoOfDays();
	                    mtrReading.setBillConsumptionIn25Per(actualConsumption*mtrReading.getCmrNoOfDays());
	                    mtrReading.setCalculatedConsumption(calculatedConsumption);
	                }
	            }
	        } /*else if(status.equals(natLookupId) || status.equals(napLookupId)) {
	        	if (mtrReading.getCmrConsumption() != null) {
	                Double actualConsumption = mtrReading.getCmrConsumption() / mtrReading.getCmrNoOfDays();
	                Double estimatedConsumption = mtrReading.getEstWtReq() / 1000;
	              
	                if (estimatedConsumption >= actualConsumption) {
	                    calculatedConsumption = (estimatedConsumption * 0.25) * mtrReading.getCmrNoOfDays();
	                    mtrReading.setBillConsumptionIn25Per(estimatedConsumption*mtrReading.getCmrNoOfDays());
	                    mtrReading.setCalculatedConsumption(calculatedConsumption);
	                } else {
	                    calculatedConsumption = (actualConsumption * 0.25) * mtrReading.getCmrNoOfDays();
	                    mtrReading.setBillConsumptionIn25Per(actualConsumption*mtrReading.getCmrNoOfDays());
	                    mtrReading.setCalculatedConsumption(calculatedConsumption);
	                }
	            }
	        }*/else {
	            mtrReading.setBillConsumptionIn25Per(Double.valueOf(MainetConstants.ZERO_LONG));
	            mtrReading.setCalculatedConsumption(Double.valueOf(MainetConstants.ZERO_LONG));
	        }

	    }
        public void calculateCunsumptionForNonMokAndNonMOTMtrStatus(WtMeterReadingDetDTO mtrReading, Organisation organisation,
                Map<Long, WaterBillGenErrorDTO> errorListMap) {
        	 Double avgConsupmtion = 0d;
             int maxLimit=0;
             int nextMokcheckCount=0;
            Date currentReadingDate = mtrReading.getCmrLstReadingDate();
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
            DateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
              String currentDateStr = df.format(currentReadingDate);
              LocalDate currentDate = LocalDate.parse(currentDateStr,dtf);
              LocalDate previaceYearDate = currentDate.minusDays(365);
              long daysBetweenTwoDate = ChronoUnit.DAYS.between( previaceYearDate,currentDate);              
             WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
            String freq= CommonMasterUtility.lookUpByLookUpIdAndPrefix(mtrReading.getFrquency(),PrefixConstants.WATERMODULEPREFIX.FREQUENCY ,
         		   organisation.getOrgid()).getLookUpCode();    
            if((PrefixConstants.FREQUENCY.MONTHLY).equals(freq)) {
         	  if(daysBetweenTwoDate > 365) {
     	        		maxLimit=PrefixConstants.FREQUENCY.MONTHLY_CYCLE;
     	        		nextMokcheckCount=5;
     	        }else {
     	        	maxLimit=PrefixConstants.FREQUENCY.MONTHLY_CYCLE+1;
     	        	nextMokcheckCount=4;
     	        }
            }else {
         	   String prevReadingDateStr = df.format(mtrReading.getPrevReadingDate());
         	   LocalDate prevReadingDate = LocalDate.parse(prevReadingDateStr,dtf);
         	   long daysBetweenTwoDateQt = ChronoUnit.DAYS.between( prevReadingDate,currentDate);
         	   long preMonth = prevReadingDate.getMonth().getValue();
         	   List<WtMtrDetEntity> entityList = tbMrdataJpaRepository
                        .fetch12CycleMeterReadingRecords(mtrReading.getCmrCcnId(), mtrReading.getCmrId(),3);
         	   long sumOfDay=0;
         	   if(entityList != null && !entityList.isEmpty()) {
         	  for(WtMtrDetEntity wtMtrDetEntity:entityList) {
         		  sumOfDay+=wtMtrDetEntity.getCmrNoOfDays();
         	  }
         	   }
         	  sumOfDay += daysBetweenTwoDateQt;
         	  if(sumOfDay >365) {
         		  maxLimit=PrefixConstants.FREQUENCY.QUERTLY_CYCLE;
         		 nextMokcheckCount=5;
         	  }else {
          	   maxLimit=PrefixConstants.FREQUENCY.QUERTLY_CYCLE+1;
          	 nextMokcheckCount=4;
         	  }
            }      
             List<WtMtrDetEntity> entityList = tbMrdataJpaRepository
                     .fetch12CycleMeterReadingRecords(mtrReading.getCmrCcnId(), mtrReading.getCmrId(),maxLimit);

             Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOK, "MST", organisation)
                     .getLookUpId();
             
             Long meterStatusMot  = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOT, "MST", organisation)
                     .getLookUpId();
             if (entityList != null && !entityList.isEmpty()) {
            	 //Defect. #150209 sart
            	 List<WtMtrDetEntity> MtrStatusMokMot=new ArrayList<>();
                 /*List<WtMtrDetEntity> MtrStatusMokMot = entityList.stream()
                         .filter(entity -> entity.getCpdMetStatus().equals(lookUpId) || entity.getCpdMetStatus().equals(meterStatusMot))  //MOT added in filter defect40717
                         .collect(Collectors.toList()); */
                 //this condition added to fetch next cycle MOK
                 /*if(MtrStatusMokMot != null && MtrStatusMokMot.size() == 1) {*/
                	 List<WtMtrDetEntity> entityList2 = tbMrdataJpaRepository
                             .fetch12CycleMeterReadingRecords(mtrReading.getCmrCcnId(), mtrReading.getCmrId(),maxLimit+nextMokcheckCount);
                	 /*if(entityList2 != null && !entityList2.isEmpty()) {
                	  MtrStatusMokMot = entityList2.stream()
                             .filter(entity -> entity.getCpdMetStatus().equals(lookUpId) || entity.getCpdMetStatus().equals(meterStatusMot))  //MOT added in filter defect40717
                             .collect(Collectors.toList()); 
                	 
                 }*/
                	
                	 int count=0;
                	 Boolean isNOG=false;
                	 for(int j=count;j<entityList2.size()-1;j++) {
                     //for(WtMtrDetEntity ent:entityList2) {
                    	 count++;
                    	 if(entityList2.get(j).getCpdMetStatus().equals(lookUpId) || entityList2.get(j).getCpdMetStatus().equals(meterStatusMot)) {
                    		if(entityList2.get(j).getCpdMetStatus().equals(lookUpId) && entityList2.get(j).getCpdGap().equals("NOG") && MtrStatusMokMot.size() <=0) {
                    			isNOG=true;
                    		}
                    		 if(entityList2.get(j).getCpdGap().equals(MainetConstants.AJA) && MtrStatusMokMot.size() <=0) {
                    			 MtrStatusMokMot.add(entityList2.get(j));
                    			 for(int i=count;i<=entityList2.size()-1;i++) {
                    				 count=i;
                    				 j=i;
                    				 if((entityList2.get(i).getCpdMetStatus().equals(lookUpId) || entityList2.get(i).getCpdMetStatus().equals(meterStatusMot)) && MtrStatusMokMot.size()==1) {
                    					 MtrStatusMokMot.add(entityList2.get(i));
                    				 }
                    			 }
                    		 }
                    	 }
                    	
                     }
                  
                /* }*/
                     //Defect. #150209 end
             double factor = 0d;
         	double factorTemp = 0d;
         	AtomicBoolean checkMokAja = new AtomicBoolean(true);
         	TbWtCsmrInfoEntity tbWtCsmrInfoEntity=tbCsmrInfoRepository.findByCsCcn(mtrReading.getCsCcn());
         	if(!isNOG && entityList.size() >1 && !(entityList.get(0).getCpdMetStatus().equals(lookUpId) && entityList.get(0).getCpdGap().equals("NOG"))) {
				 for (WtMtrDetEntity entity : entityList){
					 Double mtrReadingDef=0d;
					 if(!(checkMokAja.get())) {
						 break;
					 }
					 if (entity.getCpdMetStatus().equals(lookUpId) || entity.getCpdMetStatus().equals(meterStatusMot)) {
						 for(WtMtrDetEntity entity2 : MtrStatusMokMot) {
							 Double mtrReadingDefcheck = entity.getCmrLstRdg()-entity2.getCmrLstRdg();
							 
						 if(entity.getCpdGap().equals(MainetConstants.AJA)) {
							 if( !(org.apache.commons.lang3.time.DateUtils.isSameDay(entity.getCmrLstReadingDate(),entity2.getCmrLstReadingDate()))){
								 String maxReading = "";
								 //defect #98881 below if and else block is added 
							 if(entity.getCpdMetStatus().equals(meterStatusMot)) {
								 mtrReadingDef = entity.getCmrLstRdg()-entity2.getCmrLstRdg();
								 if(mtrReadingDef <=0 && entity.getCmrPrevRdg() > 0) {
									 Long testRdng = Long.valueOf(entity.getCmrPrevRdg().longValue());
							            String num = testRdng.toString();
							            int d = num.length();
							            
							            for (int i = 0; i < d; i++) {
							                maxReading = maxReading + MainetConstants.Common_Constant.NUMBER.NINE;
							            }
							            //Enhancement #126365 entity2.getCmrPrevRdg() >0 condition removed and entity2.getCmrLstRdg() > 0 condition added
								 }else if(mtrReadingDef <=0 && entity2.getCmrLstRdg() > 0){
									 Long testRdng = Long.valueOf(entity2.getCmrLstRdg().longValue());
							            String num = testRdng.toString();
							            int d = num.length();
							            
							            for (int i = 0; i < d; i++) {
							                maxReading = maxReading + MainetConstants.Common_Constant.NUMBER.NINE;
							            }
								 }
								 if(!maxReading.equals("")) {
								 mtrReadingDef=(Double.valueOf(maxReading) + entity.getCmrLstRdg())-entity2.getCmrLstRdg();
								 }
							 }else {
								 mtrReadingDef = entity.getCmrLstRdg()-entity2.getCmrLstRdg();								 
							 }	 
							 Long diffBetDate  = ChronoUnit.DAYS.between(entity2.getCmrLstReadingDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
									 ,entity.getCmrLstReadingDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
								 factor=mtrReadingDef/diffBetDate;
								 Double calculatedCunsumption=factor*mtrReading.getCmrNoOfDays();
								 mtrReading.setCmrConsumption((double)Math.round(calculatedCunsumption));
								 mtrReading.setCalculatedConsumption(0d);
								 checkMokAja.set(false);
			                        break;					 
						 }
							//Defect. #150209 bellow line commented
							 /*checkMokAja.set(false);*/		                       
						 }
						 else 
						 {
							/* mtrReading.setMokConsumption(entity.getCmrLstRdg());
						 
						 Long lastMokNoOfDays=(mtrReading.getCmrLstReadingDate().getTime()-entity.getCmrLstReadingDate().getTime())/(1000*60*60*24);
	                        if(lastMokNoOfDays>0) {
	                            mtrReading.setLastMokNoOfDays(lastMokNoOfDays);
	                        }*/
							 mtrReading.setCalculatedConsumption(0d);
	                        /*checkMokAja.set(false);*/
	                        break;
						 } 
					 
					 }
					 }
				 }
         	} 
				if(checkMokAja.get()) {
					Double highConsumption=0d;
					for (WtMtrDetEntity entity : entityList){		
						Double consumption=0d;
						if (entity.getCpdMetStatus().equals(lookUpId) || entity.getCpdMetStatus().equals(meterStatusMot)) {
							consumption= entity.getCmrConsumption();
							factorTemp=consumption/entity.getCmrNoOfDays();
							 break;
						}else {
						consumption= entity.getCmrConsumption();
							
						 factor=consumption/entity.getCmrNoOfDays();
						 if(factor > factorTemp) {
							 factorTemp=factor;	
						 }
						}
				  }
					mtrReading.setCmrConsumption((double)Math.round(factorTemp*mtrReading.getCmrNoOfDays()));
					mtrReading.setCalculatedConsumption(0d);
					//Double calculatedCunsumption= tbWtCsmrInfoEntity.getCsEsWaterReq().doubleValue()/1000;
					//LOGGER.error("calculatedCunsumption value in calculateCunsumptionForNonMokAndNonMOTMtrStatus is "+calculatedCunsumption);
					/*if( calculatedCunsumption > factorTemp ) {
						mtrReading.setCmrConsumption((double)Math.round(factorTemp*mtrReading.getCmrNoOfDays()));
						mtrReading.setCalculatedConsumption(0d);
					}else {
						mtrReading.setCmrConsumption((double)Math.round(calculatedCunsumption*mtrReading.getCmrNoOfDays()));
						mtrReading.setCalculatedConsumption(0d);
					}*/
				}
             }
        }

		@Override
		public List<FinYearDTO> findCurrentFinYear() {
			
			return null;
		}

		@Override
		public List<String> fetchgroupCodeBygroupCategory(Long groupCategory) {
			
			return tbMrdataJpaRepository.fetchgroupCodeBygroupCategory(groupCategory);
		}
		
		// 25% consumption calculation Logic For NAT And NAP
	    private void calculate25PercentConsumptionForNATAndNAP(WtMeterReadingDetDTO mtrReading, Long status, Long exmLookupId,
	            Long mmrLookupId, Long tprLookupId, Long rvsLookupId,Long natLookupId,Long napLookupId) {
	        Double calculatedConsumption;
	        if(status.equals(natLookupId) || status.equals(napLookupId)) {
	        	if (mtrReading.getCmrConsumption() != null) {
	                Double actualConsumption = mtrReading.getCmrConsumption() / mtrReading.getCmrNoOfDays();
	                Double estimatedConsumption = mtrReading.getEstWtReq() / 1000;
	              
	                if (estimatedConsumption >= actualConsumption) {
	                    calculatedConsumption = (estimatedConsumption * 0.25) * mtrReading.getCmrNoOfDays();
	                    mtrReading.setBillConsumptionIn25Per(estimatedConsumption*mtrReading.getCmrNoOfDays());
	                    mtrReading.setCalculatedConsumption(calculatedConsumption);
	                } else {
	                    calculatedConsumption = (actualConsumption * 0.25) * mtrReading.getCmrNoOfDays();
	                    mtrReading.setBillConsumptionIn25Per(actualConsumption*mtrReading.getCmrNoOfDays());
	                    mtrReading.setCalculatedConsumption(calculatedConsumption);
	                }
	            }
	        }else {
	            mtrReading.setBillConsumptionIn25Per(Double.valueOf(MainetConstants.ZERO_LONG));
	            mtrReading.setCalculatedConsumption(Double.valueOf(MainetConstants.ZERO_LONG));
	        }

	    }

        @Override
        @Transactional(readOnly=true)
        public List<Object[]> getMeterCutRestoreDetails(String csCcn) {
           return meterCutOffRestorationRepository.getMeterCutRestoreDetails(csCcn);
        }
}
