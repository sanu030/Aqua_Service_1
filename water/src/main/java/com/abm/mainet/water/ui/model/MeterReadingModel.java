package com.abm.mainet.water.ui.model;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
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
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.client.FileNetApplicationClient;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.MblMtrReadingEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MblMtrReadingDto;
import com.abm.mainet.water.dto.MeterReadingMonthDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtBillSchedule;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillDataDTO;
import com.abm.mainet.water.dto.WaterBillGenErrorDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.MblMtrReadingService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.ui.validator.MeterReadingProceedValidator;
import com.abm.mainet.water.ui.validator.MeterReadingSearchValidator;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Component
@Scope("session")
public class MeterReadingModel extends AbstractFormModel {
	private static Logger LOGGER = Logger.getLogger(MeterReadingModel.class);
    private static final long serialVersionUID = 8058627262721324366L;

    @Autowired
    private TbMrdataService tbmeterService;
    @Autowired
    private TbMrdataService tbMrdataService;
    @Autowired
    private TbWtBillMasService tbWtBillMasService;

    @Autowired
    private IFinancialYearService iFinancialYearService;

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    @Autowired
    private HelpDeskService helpDeskService;
    
    @Autowired
    private MblMtrReadingService mblMtrReadingService;

    private Map<Long, WaterBillGenErrorDTO> errorListMap = null;

    private Map<Long, WaterBillDataDTO> bills = new LinkedHashMap<>();

    private Long noOfDaysForValidation;

    private String readingStartDate;

    private String readingEndDate;

    private String empLocation;

    private String showHideFlag;

    private Date familyValidationDate;
    
    private String noOfFlatesFlag;
    

    /**
     * @return the bills
     */
    public Map<Long, WaterBillDataDTO> getBills() {
        return bills;
    }

    /**
     * @param bills the bills to set
     */
    public void setBills(Map<Long, WaterBillDataDTO> bills) {
        this.bills = bills;
    }

    /**
     * @return the errorListMap
     */
    public Map<Long, WaterBillGenErrorDTO> getErrorListMap() {
        return errorListMap;
    }

    /**
     * @param errorListMap the errorListMap to set
     */
    public void setErrorListMap(Map<Long, WaterBillGenErrorDTO> errorListMap) {
        this.errorListMap = errorListMap;
    }

    // private MeterReadingDTO entityDTO = new MeterReadingDTO();\
    private WtMeterReadingDetDTO entityDTO = new WtMeterReadingDetDTO();

    private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();

    // private List<MeterReadingDTO> entityList = null;

    private List<WtMeterReadingDetDTO> entityList = null;

    private List<WtMeterReadingDetDTO> meterList = null;

    private List<LookUp> mrCycle = new ArrayList<>(0);

    private List<LookUp> wardLists = new ArrayList<>(0);

    private List<LookUp> supplyZoneList = new ArrayList<>(0);

    private List<LookUp> findCCnByWrdsList = new ArrayList<>(0);

    private List<LookUp> findBinderList = new ArrayList<>(0);
    private List<FinYearDTO> financialYrList = new ArrayList<>(0);

    private TbMeterMas meterMas;

    private TbBillMas billMas;

    private WtMeterReadingDetDTO viewDTO = new WtMeterReadingDetDTO();

    private Date mrdDate;

    private String changeCycle;

    private Long freqPrefix;

    private Long wardType;

    private List<TbWtBillSchedule> billSchedule = null;

    private List<MeterReadingMonthDTO> monthDto = new ArrayList<>(0);

    private String dependsOnType;

    private TbWtCsmrInfoEntity familyConnection;

    private List<TbWtCsmrInfoEntity> familyConnectionList = new ArrayList<>(0);

    private Map<Long, WtMeterReadingDetDTO> entityListFamily = new HashMap<>(0);

    private Map<Long, WtMeterReadingDetDTO> familyMap = new HashMap<>(0);

    private boolean isUpdated = false;
    
    private MblMtrReadingDto mblMtrReadingDto=null;

    public boolean getIsUpdated() {
        return isUpdated;
    }

    public void setIsUpdated(boolean isUpdated) {
        this.isUpdated = isUpdated;
    }

    @Override
    protected final String findPropertyPathPrefix(final String parentCode) {
        switch (parentCode) {

        case PrefixConstants.NewWaterServiceConstants.TRF:
            return "entityDTO.tariff";

        case PrefixConstants.NewWaterServiceConstants.WWZ:
            return "entityDTO.wardZone";

        default:
            return null;

        }
    }

    public void datePicker() {
        LookUp cycle = null;
        for (LookUp cycleLookup : getMrCycle()) {
            if (getEntityDTO().getCycle().equals(cycleLookup.getLookUpId())) {
                cycle = cycleLookup;
                break;
            }
        }
        FinancialYear finYear = iFinancialYearService.getFinincialYearsById(getEntityDTO().getFinYear(),
                getEntityDTO().getOrgid());
        String startDate = null;
        String endDate = null;

        int yearFrom = Utility.getYearByDate(finYear.getFaFromDate());
        int yearTo = Utility.getYearByDate(finYear.getFaToDate());
        if (cycle.getLookUpExtraLongOne() <= 12 && cycle.getLookUpExtraLongOne() >= 4) {
            startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearFrom;

        } else if (cycle.getLookUpExtraLongOne() >= 1 && cycle.getLookUpExtraLongOne() <= 3) {
            startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearTo;
        }
        if (cycle.getLookUpExtraLongTwo() <= 12 && cycle.getLookUpExtraLongTwo() >= 4) {
            endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearFrom;

        } else if (cycle.getLookUpExtraLongTwo() >= 1 && cycle.getLookUpExtraLongTwo() <= 3) {
            endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearTo;
        }
        if (cycle.getLookUpExtraLongOne() == 3 && cycle.getLookUpExtraLongTwo() == 4) {
            startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearTo;
            endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearTo;
        }

        setReadingStartDate(startDate);
        setReadingEndDate(endDate);
    }

    /**
     * @return
     */
    public boolean getWaterRecords() {
        final UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        getEntityDTO().setOrgid(orgId);
        MblMtrReadingEntity mobileEntity = new MblMtrReadingEntity();
        /*
         * LookUp cycle = null; for (LookUp cycleLookup : getMrCycle()) { if
         * (getEntityDTO().getCycle().equals(cycleLookup.getLookUpId())) { cycle = cycleLookup; break; } } FinancialYear finYear =
         * iFinancialYearService.getFinincialYearsById(getEntityDTO().getFinYear(), getEntityDTO().getOrgid()); String startDate =
         * null; String endDate = null; int yearFrom = Utility.getYearByDate(finYear.getFaFromDate()); int yearTo =
         * Utility.getYearByDate(finYear.getFaToDate()); if (cycle.getLookUpExtraLongOne() <= 12 && cycle.getLookUpExtraLongOne()
         * >= 4) { startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearFrom; } else if (cycle.getLookUpExtraLongOne() >=
         * 1 && cycle.getLookUpExtraLongOne() <= 3) { startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearTo; } if
         * (cycle.getLookUpExtraLongTwo() <= 12 && cycle.getLookUpExtraLongTwo() >= 4) { endDate = "14/" +
         * cycle.getLookUpExtraLongTwo() + "/" + yearFrom; } else if (cycle.getLookUpExtraLongTwo() >= 1 &&
         * cycle.getLookUpExtraLongTwo() <= 3) { endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearTo; } if
         * (cycle.getLookUpExtraLongOne() == 3 && cycle.getLookUpExtraLongTwo() == 4) { startDate = "16/" +
         * cycle.getLookUpExtraLongOne() + "/" + yearTo; endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearTo; }
         * setReadingStartDate(startDate); setReadingEndDate(endDate)
         */;

        if (getEntityDTO().getMeterType().equals("S")) {
            final List<WtMeterReadingDetDTO> dto = tbmeterService.findWaterMeterRecords(getEntityDTO(),
                    session.getFinYearId(), getDependsOnType(), getMonthDto(), this.getMrdDate());
 
            //Start Mobile Meter Reading E#83721
            Long cycleId = getEntityDTO().getCycle();
            Long finYearId = getEntityDTO().getFinYear();

            mobileEntity = mblMtrReadingService.getMobMeterReadingDtls(dto.get(0).getCmrCcnId(),
            		cycleId, finYearId);
            if (mobileEntity!=null && mobileEntity.getCsId() != null) {                	   
            	dto.get(0).setMtrRead(Long.valueOf(mobileEntity.getCurrentMeterReading()));
            	dto.get(0).setCpdMetStatus(mobileEntity.getCurrentMeterStatus());
            	dto.get(0).setMblMeterReadingDate(mobileEntity.getCurrentReadingDate());
            	if(mobileEntity.getLatitude()!=null && mobileEntity.getLongitude()!=null)
            	dto.get(0).setGeoCodes(String.valueOf(mobileEntity.getLatitude())+MainetConstants.operator.COMMA+String.valueOf(mobileEntity.getLongitude()));
            	dto.get(0).setRemarks(mobileEntity.getRemarks());
            	final String outputPath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER
            			+ MainetConstants.FILE_PATH_SEPARATOR + "SHOW_DOCS";
            	if (mobileEntity.getFileUploadPath()!= null)
            		dto.get(0).setFilePath(Utility.downloadedFileUrl(mobileEntity.getFileUploadPath(), outputPath,
            				FileNetApplicationClient.getInstance()));
            }//End Mobile Meter Reading E#83721
            
        	 setEntityList(dto);
            if ((dto != null) && !dto.isEmpty()) {
                // setMrdDate(null);
                if ((getEntityDTO().getMeterType() != null)
                        && getEntityDTO().getMeterType().equals(MainetConstants.MENU.S)) {
                    // setMonthDto(dto.get(0).getMonth());
                    // setMrdDate(dto.get(0).getMtrMrdate());
                }
                return true;
            } else {
                return false;
            }
        } else {
            setFamilyConnectionList(new ArrayList<>(0));
            if (getEntityDTO().getCsCcn() != null && !getEntityDTO().getCsCcn().isEmpty()) {
                TbWtCsmrInfoEntity water = newWaterConnectionService.fetchFamilyConnection(getEntityDTO().getCsCcn());// 183316l--913930l--511147l
                setFamilyConnection(water);
                getFamilyConnectionList().add(water);

                List<Long> csidn = new ArrayList<>(0);
                fetchFamilyCCnList(water, csidn);
                Map<Long, WtMeterReadingDetDTO> readingMap = tbmeterService
                        .fetchReadingDetailsForCycleYear(getEntityDTO(), csidn, UserSession.getCurrent().getOrganisation());
                if (readingMap != null) {
                    getEntityListFamily().putAll(readingMap);
                    fetchMeterReadingData(water, getEntityListFamily());
                }
                return true;
            } else {
                return false;
            }
        }

    }

    public void fetchMeterReadingData(TbWtCsmrInfoEntity p, Map<Long, WtMeterReadingDetDTO> reading) {
        if (reading != null && reading.containsKey(p.getCsIdn())) {
            reading.get(p.getCsIdn()).setFolio(p.getCsCodDwzId3());
            reading.get(p.getCsIdn()).setCsCcnStatus(p.getCsCcnStatus());
            reading.get(p.getCsIdn()).getCsmrInfoDto().setCsTrmGroup1(p.getCsTrmGroup1()); //Defect. #75564
        }
        p.getParentList().forEach(child -> {
            fetchMeterReadingData(child, reading);
        });

    }

    public void fetchFamilyCCnList(TbWtCsmrInfoEntity p, List<Long> csidn) {
        csidn.add(p.getCsIdn());
        p.getParentList().forEach(child -> {
            fetchFamilyCCnList(child, csidn);
        });

    }

    public boolean getmeterRecords() {

        getEntityDTO().setCmrCcnId(getCsmrInfo().getCsIdn());

        final List<WtMeterReadingDetDTO> dto = tbmeterService.findmeterReadingForApproval(getEntityDTO(),
                UserSession.getCurrent().getOrganisation());
        setMeterList(dto);
        if ((dto != null) && !dto.isEmpty()) {
            return true;
        } else

            return false;

    }

    /**
     * @param csId
     * @param organisation
     * @return
     * @throws CloneNotSupportedException
     */
    /*
     * public boolean getWaterRecordsForViewDetails( final Long meterMasId, final long organisation) { final List<Object> object =
     * tbmeterService.setViewPreviousMeterDetails(meterMasId, organisation, getViewDTO()); if ((object != null) &&
     * !object.isEmpty()) { if (object.get(0) != null) { setMeterMas((TbMeterMas) object.get(0)); } if (object.get(1) != null) {
     * setBillMas((TbBillMas) object.get(1)); getBillMas().setBmRemarks(MainetConstants.TASK_STATUS_COMPLETED); } else {
     * setBillMas(new TbBillMas()); getBillMas().setBmRemarks(MainetConstants.TASK_STATUS_PENDING); } } return true; }
     */

    public boolean proceed(boolean isUpdated) {
        this.setBills(new HashMap<>(0));
        errorListMap = new HashMap<>(0);
        // Defect #12834
        // validating Family reading date for whole family

        Boolean meterStatus = tbMrdataService.statusValidation(getEntityList());
        if (meterStatus) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.staus.validation"));
        }
                      
		if (this.getReadingStartDate() != null && this.getReadingEndDate() != null) {
			validateDate(this.getReadingStartDate(), this.getReadingEndDate());
		}
        
        if (getMrdDate() != null) {
            Integer noOfDaysResult = tbMrdataService.calculateNofDays(getEntityList(), getMrdDate());
            getEntityDTO().setValidationForNoOfDays(Long.valueOf(noOfDaysResult));
        }
        LocalDate date = getMrdDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate lt = LocalDate.now(); 
        Boolean isAfterDate=date.isAfter(lt);
        if(date.isAfter(lt)) {
        	addValidationError(ApplicationSession.getInstance().getMessage("meterReadingDate.compareCurrDate"));
        }

        for (WtMeterReadingDetDTO entryList : getEntityList()) {
          	if(entryList.getCsmrInfoDto().getBillingRule()==null || entryList.getCsmrInfoDto().getBillingRule().isEmpty()) {
                addValidationError(ApplicationSession.getInstance().getMessage("water.billing.rule.null"));
        	}

          	//if child is sub connection then it should have normal billing rule
            String Status = entryList.getCsmrInfoDto().getCsCcnStatus().substring(0, 2);
            String billingRule = entryList.getCsmrInfoDto().getBillingRule();
            // Defect 82942 Sub Connection can have telescopic billing
            /*if((MainetConstants.CCN_STATUS.SUB).equals(Status) && !(PrefixConstants.Water_Billing_Rule.Normal).equals(billingRule)) {
                addValidationError(ApplicationSession.getInstance().getMessage("water.billing.rule.sub"));
            }*/
            
            //Validation added if main connection is permanently cut off then restrict the child entry at proceed() 10_06_20
            if (!(MainetConstants.CCN_STATUS.MAIN).equals(Status)) {

				String parentConnection = entryList.getCsmrInfoDto().getCsLink();
				if (parentConnection != null) {

					Object[] dataForCcnStatus = tbMrdataService.getCsIdnByCcn(parentConnection);
					if (dataForCcnStatus != null && dataForCcnStatus[0] != null) {

						if (dataForCcnStatus[0].toString().endsWith(MainetConstants.CX)) {
							addValidationError(getAppSession().getMessage("water.perment.cutoff.not.allowed"));
						}
					}
				}
			}

            String meterNonMeter =CommonMasterUtility.getNonHierarchicalLookUpObject(
            		entryList.getCsmrInfoDto().getCsMeteredCcn(), UserSession.getCurrent().getOrganisation()).getLookUpCode();
            
            //If connection is meter less then it should have Fixed_Bill or Water_Requirement billing rule
            if((MainetConstants.NewWaterServiceConstants.NON_METER).equals(meterNonMeter) && !(PrefixConstants.Water_Billing_Rule.Fixed_Bill).equals(billingRule) && 
            		!(PrefixConstants.Water_Billing_Rule.Water_Requirement).equals(billingRule)) {
                addValidationError(ApplicationSession.getInstance().getMessage("water.billing.rule.meterLess"));
            }
            
            //If connection is metered then it should have Normal or Telescopic or Concessional Rate
            if((MainetConstants.NewWaterServiceConstants.METER).equals(meterNonMeter) && !(PrefixConstants.Water_Billing_Rule.Normal).equals(billingRule) && 
            		!PrefixConstants.billingRuleTelescopic.contains(billingRule) && !PrefixConstants.Water_Billing_Rule.Humanitary_Concession.equals(billingRule)) {
                addValidationError(ApplicationSession.getInstance().getMessage("water.billing.rule.metered"));
            }
            
          	
          	//no of days validation will skip only in case of cut off Flag C or P validation
            if (entryList.getCutRestoreFlag()==null || entryList.getCutRestoreFlag().isEmpty() || (entryList.getCutRestoreFlag() != null && 
            		!MainetConstants.FlagP.equals(entryList.getCutRestoreFlag())
                    && !MainetConstants.FlagC.equals(entryList.getCutRestoreFlag())
                    && !entryList.getCutRestoreFlag().startsWith(MainetConstants.FlagF))) {
                validateProceedCriteria( entryList);
            }
            if (entryList.getCutRestoreFlag() != null && entryList.getCutRestoreFlag().startsWith(MainetConstants.FlagF)
                    && !isUpdated) {
                addValidationError(getAppSession().getMessage("meter.clear.previous.bill"));
            }else if(entryList.getBillingFlag() != null && !entryList.getBillingFlag().equals(MainetConstants.FlagY)//Defect. #121991
                    && !isUpdated){
                addValidationError(getAppSession().getMessage("meter.clear.previous.bill"));
            }
            if (hasValidationErrors()) {
                return false;
            }
            if (entryList.getMtrRead() == null) {
                addValidationError(getAppSession().getMessage("meter.atlest.one"));
            }
            if (entryList.getCpdMetStatus() == null || entryList.getCpdMetStatus() == 0l) {
                addValidationError(getAppSession().getMessage("meter.select.status"));
            }
        }

        if (getMrdDate() == null) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.meterReading.readDate"));
        }

        if (isUpdated) {
            TbWtCsmrInfoEntity water = null;
            if (getEntityDTO().getMeterType().equals("S")) {
                water = newWaterConnectionService.fetchFamilyConnection(getEntityDTO().getCsCcn());
            } else {
                water = getFamilyConnection();
            }
            List<Long> childCsIdn = new ArrayList<>(0);
            fetchFamilyCCnIdTelescopicAndMain(childCsIdn, water);
            if (childCsIdn != null && !childCsIdn.isEmpty()) {
                List<Object[]> result = tbWtBillMasService.checkForBillIsRejected(childCsIdn);
                if (result != null && !result.isEmpty()) {
                    result.forEach(data -> {
                        Long count = Long.valueOf(data[2].toString());
                        if (count > 0l) {
                            addValidationError(ApplicationSession.getInstance().getMessage("water.meterReading.cantedit.rejected")
                                    + data[3].toString());
                        }
                    });
                }
            }
        }

        if (getEntityDTO().getMeterType().equals("M")) {
            String childRdgDate = "";
            String validationDate = "";
            if (this.getFamilyValidationDate() != null) {
                childRdgDate = Utility.dateToString(this.getFamilyValidationDate());
                validationDate = Utility.dateToString(this.getMrdDate());

                if (!childRdgDate.equals(validationDate)) {
                    addValidationError("Whole family reading should be generated  on same day" +
                            UtilityService.convertDateToDDMMYYYY(this.getFamilyValidationDate()));
                    return false;
                }
            }
            // If child connection reading is trying to generate before its physical connection date validation has to shown As
            // handled below
            if (getEntityListFamily() != null && !getEntityListFamily().isEmpty()) {
                Map.Entry<Long, WtMeterReadingDetDTO> entry = getEntityListFamily().entrySet().iterator().next();
                WtMeterReadingDetDTO dto = entry.getValue();
                if (dto.getPrevReadingDate() != null && this.getMrdDate().before(new Date(dto.getPrevReadingDate().getTime()))) {
                    addValidationError(getAppSession().getMessage("water.feature.date.validation"));

                }

            }
        }
        if (this.getFamilyValidationDate() == null) {
            this.setFamilyValidationDate(this.getMrdDate());
        }

        /*
         * if (!MainetConstants.MENU.Y.equals(getChangeCycle())) { addValidationError(getAppSession().getMessage("meter.cycle"));
         * }
         */
        if (hasValidationErrors()) {
            return false;
        }

        final List<Long> csIdn = getEntityList().parallelStream().filter(waterMeter -> waterMeter.getMtrRead() != null)
                .map(WtMeterReadingDetDTO::getCmrCcnId).collect(Collectors.toList());
        /*
         * if ((csIdn == null) || csIdn.isEmpty()) { addValidationError(getAppSession().getMessage("meter.atlest.one")); return
         * false; }
         */
        if (getEntityDTO().getMeterType().equals("M")) {

            WtMeterReadingDetDTO readingDto = getEntityList().get(0);
            List<Long> childCsIdn = new ArrayList<>(0);
            String status = readingDto.getCsmrInfoDto().getCsCcnStatus().substring(0, 2);
            Long consumption = getFamilyChildConsumption(readingDto, childCsIdn);
            // check reading approve in case of main and Additional CCN
            if (childCsIdn != null && !childCsIdn.isEmpty() && status.matches("M[A-Z].*")) {
                Map<Long, String> result = tbWtBillMasService.checkForChildBillFlag(childCsIdn, readingDto);
                if (result != null && !result.isEmpty()) {
                    addValidationError(getAppSession().getMessage("meter.child.inflag.notAllowed"));
                    return false;
                }
            }

            TbWtCsmrInfoEntity water = getFamilyConnection();
            String mainStatus = water.getCsCcnStatus();
            if (status.matches("MN.*") && mainStatus.endsWith(MainetConstants.CX)) {
                boolean chkStaus = checkMeterStatusCX(water);
                if (chkStaus) {
                    addValidationError(getAppSession().getMessage("water.perment.cutoff.not.allowed"));
                }
            } else if (mainStatus.endsWith(MainetConstants.CX)) {
                if (!readingDto.getCsCcnStatus().endsWith(MainetConstants.CX)) {
                    addValidationError(getAppSession().getMessage("Meter Reading is not Allowed"));
                }
            }

            /*
             * Long reading = readingDto.getMtrRead() - consumption; if (reading < 0l) { readingDto.setMtrRead(0l); } else {
             * readingDto.setMtrRead(reading); }
             */
        }
        
        if(MainetConstants.TAX_TYPE.CONCESSIONAL_RATE.equals(getEntityList().get(0).getCsmrInfoDto().getBillingRule())) {
            if(getEntityList().get(0).getCsmrInfoDto().getCsFromDt() ==null || getEntityList().get(0).getCsmrInfoDto().getCsToDt() == null){
                addValidationError(getAppSession().getMessage("water.subsidyDateEmpty"));
            }else {
                if(this.getMrdDate().compareTo(getEntityList().get(0).getCsmrInfoDto().getCsToDt())>0) {
                    addValidationError(getAppSession().getMessage("Concessional period of given connection is expired. Please update billing rule"));
                }
            }
            if (hasValidationErrors()) {
                return false;
            }
        }
        



        tbmeterService.saveWaterMeterReadingData(getEntityList(), getMrdDate(),
                UserSession.getCurrent().getOrganisation(), getMonthDto(), getChangeCycle(),
                UserSession.getCurrent().getEmployee().getEmpId(), csIdn, MainetConstants.FlagN, errorListMap,
                getBills(), getFamilyConnection(), getEntityListFamily(), isUpdated);

        if (errorListMap != null && !errorListMap.isEmpty()) {
            for (Map.Entry<Long, WaterBillGenErrorDTO> entry : errorListMap.entrySet()) {
                WaterBillGenErrorDTO errorDTO = entry.getValue();
                addValidationError(errorDTO.getErrMsg());
            }
            return false;
        }
        setSuccessMessage(getAppSession().getMessage("water.meterReading.readSucess"));
        return true;

        /*
         * for (WtMeterReadingDetDTO mrDetList : getEntityList()) { if (mrDetList.getCmrNoOfDays().equals(null) &&
         * mrDetList.getCmrConsumption().equals(null) && mrDetList.getCpdGap().equals(null)) {
         * addValidationError(getAppSession().getMessage("water.rule.notfound")); } }
         */
        /*
         * if (errorListMap != null && !errorListMap.isEmpty()) { for (Entry<Long, WaterBillGenErrorDTO> errSet :
         * errorListMap.entrySet()) { addValidationError( "Error occured while calculation: CCN ID: " + errSet.getKey() +
         * ", Error: " + errSet.getValue()); } return false; } return true;
         */
    }
    
	private void validateDate(String startDate, String endDate) {
		SimpleDateFormat sdf = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
		try {
			Date start = sdf.parse(startDate);	
			Date end = sdf.parse(endDate);
			if (getMrdDate().before(start) || getMrdDate().after(end)) {
				addValidationError(getAppSession().getMessage("Meter reading date is not within the selected financial year"));
			}
		} catch (ParseException e) {
			logger.error("Error occurred while parsing the date please check the date format", e);
		}

	}

    public boolean checkMeterStatusCX(TbWtCsmrInfoEntity entity) {
        if (!entity.getCsCcnStatus().endsWith(MainetConstants.CX)) {
            return true;
        }
        entity.getParentList().forEach(child -> {
            checkMeterStatusCX(child);
        });
        return false;

    }

    private void fetchFamilyCCnIdTelescopicAndMain(List<Long> childCsIdn, TbWtCsmrInfoEntity p) {
        String status = p.getCsCcnStatus().substring(0, 2);
        if (status.matches("M[A-Z].*")) {
            childCsIdn.add(p.getCsIdn());
        }
        p.getParentList().forEach(child -> {
            fetchFamilyCCnIdTelescopicAndMain(childCsIdn, child);
        });
    }

    private Long getFamilyChildConsumption(WtMeterReadingDetDTO readingDto, List<Long> childCsIdn) {
        AtomicBoolean found = new AtomicBoolean(false);
        AtomicLong reading = new AtomicLong(0l);
        final String conStatus = readingDto.getCsCcnStatus().substring(0, 2);
        reading = getFamilyChildConsumption(getFamilyConnection(), reading, readingDto, found, childCsIdn, conStatus);
        return reading.get();
    }

    private AtomicLong getFamilyChildConsumption(TbWtCsmrInfoEntity p, AtomicLong reading,
            WtMeterReadingDetDTO readingDto, AtomicBoolean found, List<Long> childCsIdn, final String conStatus) {

        /*
         * if ((csIdn == null) || csIdn.isEmpty()) { addValidationError(getAppSession().getMessage("meter.atlest.one")); return
         * false; }
         */
        if (getEntityDTO().getMeterType().equals("M")) {

            String Status = p.getCsCcnStatus().substring(0, 2);

            /*
             * if (found.get() && p.getCsParentId() != null && p.getCsParentId().getCsIdn().equals(readingDto.getCmrCcnId()) &&
             * (Status.equals(MainetConstants.CCN_STATUS.SUB) || Status.equals(MainetConstants.CCN_STATUS.CP))) {
             * WtMeterReadingDetDTO childReading = getEntityListFamily().get(p.getCsIdn()); if (childReading != null &&
             * !MainetConstants.COF.equals(childReading.getCofFlag())) { reading.getAndAdd(childReading.getMtrRead().longValue());
             * } }
             */
            if (found.get()
                    && (Status.equals(MainetConstants.CCN_STATUS.SUB) || Status.equals(MainetConstants.CCN_STATUS.CP))
                    && (!conStatus.equals(MainetConstants.CCN_STATUS.SUB)
                            || !conStatus.equals(MainetConstants.CCN_STATUS.CP))) {
                childCsIdn.add(p.getCsIdn());
            }
            if (readingDto.getCmrCcnId().equals(p.getCsIdn())) {
                found.set(true);
            }
            p.getParentList().forEach(child -> {
                getFamilyChildConsumption(child, reading, readingDto, found, childCsIdn, conStatus);
            });
        }
        return reading;
    }

    @Override
    public boolean saveForm() {
    	/* boolean waterChargeFlag = true;*/
        if (getMrdDate() == null) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.meterReading.readDate"));
        }
        /*
         * if (!MainetConstants.MENU.Y.equals(getChangeCycle())) { addValidationError(getAppSession().getMessage("meter.cycle"));
         * }
         */
     
/*		if ((getEntityList() != null)) {
			String status = null;
			for (WtMeterReadingDetDTO wtMeterDto : getEntityList()) {
				if (wtMeterDto.getCofFlag() != null) {
					if (!(MainetConstants.AquaMeterSatus.CUT_OFF.equalsIgnoreCase(wtMeterDto.getCofFlag()))) {
						if (wtMeterDto.getCsCcnStatus() != null) {
							status = wtMeterDto.getCsCcnStatus().substring(0, 2);
						}
						if (wtMeterDto.getWaterCharges() == null || wtMeterDto.getWaterCharges() == 0.0d) {
							if (status != null) {
								if (PrefixConstants.billingRuleTelescopic.contains(wtMeterDto.getCsmrInfoDto().getBillingRule()) && status.matches("M[A-Z].*")) {
									if (status.matches("MN.*")) {
										waterChargeFlag = false;
									} else {
										waterChargeFlag = true;
									}
								} else {
									waterChargeFlag = false;
								}
							}
						}
						if (status != null) {
							if (PrefixConstants.billingRuleTelescopic.contains(wtMeterDto.getCsmrInfoDto().getBillingRule()) && status.matches("MN.*")) {
								if (getBills() != null && !getBills().isEmpty()) {
									getBills().forEach((csidn, billdata) -> {
										if (billdata.getBillData() != null && !billdata.getBillData().isEmpty()) {
											billdata.getBillData().forEach(billdatacheck -> {
												if (billdatacheck.getWaterCharges() == 0.0d) {
													WaterBillGenErrorDTO wtErrDto = new WaterBillGenErrorDTO();
													wtErrDto.setErrMsg(ApplicationSession.getInstance()
															.getMessage("Meter.Reading.Watercharges.Validation"));
													errorListMap.put(billdatacheck.getCsIdn(), wtErrDto);
												}
											});
										}
									});
								}
							}
						}
					}
				}
			}
			if (!errorListMap.isEmpty()) {
				waterChargeFlag = false;
			}
			if (!waterChargeFlag) {
				addValidationError(
						ApplicationSession.getInstance().getMessage("Meter.Reading.Watercharges.Validation"));
			}
		}*/

        final List<Long> csIdn = getEntityList().parallelStream().filter(waterMeter -> waterMeter.getMtrRead() != null)
                .map(WtMeterReadingDetDTO::getCmrCcnId).collect(Collectors.toList());
        if ((csIdn == null) || csIdn.isEmpty()) {
            addValidationError(getAppSession().getMessage("meter.atlest.one"));
            return false;
        }
        
       
      
        if (hasValidationErrors()) {
            return false;
        }
        
        tbmeterService.saveWaterMeterReadingData(getEntityList(), getMrdDate(),
                UserSession.getCurrent().getOrganisation(), getMonthDto(), getChangeCycle(),
                UserSession.getCurrent().getEmployee().getEmpId(), csIdn, MainetConstants.FlagY, errorListMap,
                getBills(), getFamilyConnection(), getEntityListFamily(), getIsUpdated());
        final List<String> ccnList = getEntityList().parallelStream().filter(waterMeter -> waterMeter.getMtrRead() != null)
                .map(WtMeterReadingDetDTO::getCsCcn).collect(Collectors.toList());
        if(ccnList!=null && !ccnList.isEmpty()) {
            ccnList.forEach(ccn->newWaterConnectionService.sendDataToMyBMCAPP(ccn, MainetConstants.FlagU));            
        }
        
        setSuccessMessage(getAppSession().getMessage("water.meterReading.readSucess"));
        return true;
    }

    /**
     * @return
     */
    public boolean validateSearchCriteria() {
        boolean result = true;
        final WtMeterReadingDetDTO entity = getEntityDTO();
        validateBean(entity, MeterReadingSearchValidator.class);
        /*
         * if ((getEntityDTO().getMeterType() != null) && !getEntityDTO().getMeterType().equals(MainetConstants.MENU.S)) { if
         * (MainetConstants.ONE.equals(getDependsOnType()) && !MainetConstants.MENU.Y.equals(getChangeCycle())) {
         * addValidationError(getAppSession().getMessage("meter.cycle")); } }
         */
        if (hasValidationErrors()) {
            result = false;
        }
        return result;
    }

    //Validation for Previous meter reading entry and billing entry exist or not 
    public void fetchBasicCcnData(String csCcn) {
        Object[] csList = tbMrdataService.getCsIdnByCcn(getEntityDTO().getCsCcn());
        if (csList != null) {
            if (csList[0] != null) {
                this.getEntityDTO().setCmeCmsId(Long.valueOf(csList[0].toString()));
            }
            if (csList[1] != null) {
                this.getEntityDTO().setCsCcnStatus(csList[1].toString());
            }
            if (csList[2] != null) {
                this.getEntityDTO().setCutRestoreFlag(csList[2].toString());
            }
            if (csList[3] != null) {
                this.getEntityDTO().setBillingRule(csList[3].toString());
            }
            if (csList[4] != null) {
                this.getEntityDTO().setNoOfFlats(csList[4].toString());  
            }
        }
    }
    public boolean prevCycleValidation(String csCcn,WtMeterReadingDetDTO dto) {
    	logger.info("prevCycleValidation method in");
    	  String csStatus = "";
          String cutStatus = "";
        if (this.getEntityDTO().getCsCcnStatus() != null) {
            csStatus = this.getEntityDTO().getCsCcnStatus().substring(2, 4);
        }
        logger.info("prevCycleValidation methos cutRestoreFlag Parent "+this.getEntityDTO().getCutRestoreFlag());
        if (this.getEntityDTO().getCutRestoreFlag() != null) {
            cutStatus = dto.getCutRestoreFlag(); 
            logger.info("prevCycleValidation methos in else block variable cutStatus="+cutStatus);
        }
        logger.info("prevCycleValidation method ActionFlag=" +dto.getActionFlag());
        if(MainetConstants.FlagC.equals(dto.getActionFlag())) {
    		cutStatus = dto.getActionFlag(); 
    	}

        //D-37397 -After restoration of connection Previous cycle validation should not come 
        if(dto.getPrevMtrStatus()!=null && dto.getPrevGap()!=null && 
        		((dto.getPrevMtrStatus().equals(MainetConstants.NOM) && dto.getPrevGap().equals(MainetConstants.COR)) ||
        		(dto.getPrevMtrStatus().equals(MainetConstants.MLS) && dto.getPrevGap().equals(MainetConstants.COR))||
        		(dto.getPrevMtrStatus().equals(MainetConstants.COF) && dto.getPrevGap().equals(MainetConstants.C10))) && 
        		(dto.getMeterRestorationDate()!=null && dto.getMeterRestorationDate().before(getMrdDate()))){
        	return true;
        }      
        logger.info("prevCycleValidation methos with variable csCcn="+csCcn +" ,csStatus="+csStatus+" ,cutStatus="+cutStatus);
        if (!csStatus.equals("CX") && !MainetConstants.FlagC.equals(cutStatus) && !csCcn.contains("#")) {
            Object[] PrevRedDet= tbMrdataService.getLastMeterReadingCycleId(dto.getCmrCcnId());
            if (PrevRedDet != null) {
            	if(PrevRedDet[0]!=null) {
                    boolean prevCycleReading = tbMrdataService.findPreviousCycleReading(getEntityDTO().getFrquency(),
                    		Long.valueOf(PrevRedDet[0].toString()), getEntityDTO().getCycle());
                    if (!prevCycleReading) {
                        addValidationError(ApplicationSession.getInstance().getMessage("wwater.previous.reading"));
                        return false;
                    }
                    if(PrevRedDet[1]!=null) {
                    	boolean isbillOfLastCycle= tbWtBillMasService.isBillGeneretedForPreviousCycle(Long.valueOf(PrevRedDet[0].toString()), Long.valueOf(PrevRedDet[1].toString()),
                    			dto.getCmrCcnId());
                    	if(!isbillOfLastCycle) {
                    		addValidationError(ApplicationSession.getInstance().getMessage("wwater.previous.reading.bill"));
                    		return false;
                    	}
                    }
            	}
            }
        }
		return true;
    
    }
    
    
    
    
    
    public boolean validateProceedCriteria(WtMeterReadingDetDTO dto) {
    	 //D-37397 -After restoration of connection, no of days validation should not come
        if(dto.getPrevMtrStatus()!=null && dto.getPrevGap()!=null && 
        		((dto.getPrevMtrStatus().equals(MainetConstants.NOM) && dto.getPrevGap().equals(MainetConstants.COR)) ||
        		(dto.getPrevMtrStatus().equals(MainetConstants.MLS) && dto.getPrevGap().equals(MainetConstants.COR))||
        		(dto.getPrevMtrStatus().equals(MainetConstants.COF) && dto.getPrevGap().equals(MainetConstants.C10))) && 
        		(dto.getMeterRestorationDate()!=null && dto.getMeterRestorationDate().before(getMrdDate()))){
        	return true;
        } 
        boolean result = true;
        final WtMeterReadingDetDTO entity = getEntityDTO();
        validateBean(entity, MeterReadingProceedValidator.class);

        if (hasValidationErrors()) {
            result = false;
        }
        return result;
    }

    /**
     * @param index2
     * @param monthIds
     */
    /*
     * public void assignBillCycle( final List<String> monthIds) { if (monthIds != null) { for (final String id : monthIds) {
     * getMonthDto() .get(Integer.valueOf(id.trim())) .setValueCheck(MainetConstants.MENU.Y); } } else { if ((getMonthDto() !=
     * null) && !getMonthDto().isEmpty()) { for (final MeterReadingMonthDTO dto : getMonthDto()) { dto.setValueCheck(null); } } }
     * }
     */

    public TbMeterMas getMeterMas() {
        return meterMas;
    }

    public void setMeterMas(final TbMeterMas meterMas) {
        this.meterMas = meterMas;
    }

    public TbBillMas getBillMas() {
        return billMas;
    }

    public void setBillMas(final TbBillMas billMas) {
        this.billMas = billMas;
    }

    public WtMeterReadingDetDTO getViewDTO() {
        return viewDTO;
    }

    public void setViewDTO(WtMeterReadingDetDTO viewDTO) {
        this.viewDTO = viewDTO;
    }

    public Date getMrdDate() {
        return mrdDate;
    }

    public void setMrdDate(final Date mrdDate) {
        this.mrdDate = mrdDate;
    }

    public String getChangeCycle() {
        return changeCycle;
    }

    public void setChangeCycle(final String changeCycle) {
        this.changeCycle = changeCycle;
    }

    public List<MeterReadingMonthDTO> getMonthDto() {
        return monthDto;
    }

    public void setMonthDto(final List<MeterReadingMonthDTO> monthDto) {
        this.monthDto = monthDto;
    }

    public List<TbWtBillSchedule> getBillSchedule() {
        return billSchedule;
    }

    public void setBillSchedule(final List<TbWtBillSchedule> billSchedule) {
        this.billSchedule = billSchedule;
    }

    public String getDependsOnType() {
        return dependsOnType;
    }

    public void setDependsOnType(final String dependsOnType) {
        this.dependsOnType = dependsOnType;
    }

    public TbMrdataService getTbmeterService() {
        return tbmeterService;
    }

    public void setTbmeterService(TbMrdataService tbmeterService) {
        this.tbmeterService = tbmeterService;
    }

    public Long getFreqPrefix() {
        return freqPrefix;
    }

    public void setFreqPrefix(Long freqPrefix) {
        this.freqPrefix = freqPrefix;
    }

    public List<LookUp> getMrCycle() {
        return mrCycle;
    }

    public void setMrCycle(List<LookUp> mrCycle) {
        this.mrCycle = mrCycle;
    }

    public WtMeterReadingDetDTO getEntityDTO() {
        return entityDTO;
    }

    public void setEntityDTO(WtMeterReadingDetDTO entityDTO) {
        this.entityDTO = entityDTO;
    }

    public List<WtMeterReadingDetDTO> getEntityList() {
        return entityList;
    }

    public void setEntityList(List<WtMeterReadingDetDTO> entityList) {
        this.entityList = entityList;
    }

    public TbWtBillMasService getTbWtBillMasService() {
        return tbWtBillMasService;
    }

    public void setTbWtBillMasService(TbWtBillMasService tbWtBillMasService) {
        this.tbWtBillMasService = tbWtBillMasService;
    }

    public List<LookUp> getWardLists() {
        return wardLists;
    }

    public void setWardLists(List<LookUp> wardLists) {
        this.wardLists = wardLists;
    }

    public Long getWardType() {
        return wardType;
    }

    public void setWardType(Long wardType) {
        this.wardType = wardType;
    }

    public List<LookUp> getSupplyZoneList() {
        return supplyZoneList;
    }

    public void setSupplyZoneList(List<LookUp> supplyZoneList) {
        this.supplyZoneList = supplyZoneList;
    }

    public List<LookUp> getFindBinderList() {
        return findBinderList;
    }

    public void setFindBinderList(List<LookUp> findBinderList) {
        this.findBinderList = findBinderList;
    }

    public List<FinYearDTO> getFinancialYrList() {
        return financialYrList;
    }

    public void setFinancialYrList(List<FinYearDTO> financialYrList) {
        this.financialYrList = financialYrList;
    }

    public List<LookUp> getFindCCnByWrdsList() {
        return findCCnByWrdsList;
    }

    public void setFindCCnByWrdsList(List<LookUp> findCCnByWrdsList) {
        this.findCCnByWrdsList = findCCnByWrdsList;
    }

    public Long getNoOfDaysForValidation() {
        return noOfDaysForValidation;
    }

    public void setNoOfDaysForValidation(Long noOfDaysForValidation) {
        this.noOfDaysForValidation = noOfDaysForValidation;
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

    public TbWtCsmrInfoEntity getFamilyConnection() {
        return familyConnection;
    }

    public void setFamilyConnection(TbWtCsmrInfoEntity familyConnection) {
        this.familyConnection = familyConnection;
    }

    public List<TbWtCsmrInfoEntity> getFamilyConnectionList() {
        return familyConnectionList;
    }

    public void setFamilyConnectionList(List<TbWtCsmrInfoEntity> familyConnectionList) {
        this.familyConnectionList = familyConnectionList;
    }

    public Map<Long, WtMeterReadingDetDTO> getFamilyMap() {
        return familyMap;
    }

    public void setFamilyMap(Map<Long, WtMeterReadingDetDTO> familyMap) {
        this.familyMap = familyMap;
    }

    public Map<Long, WtMeterReadingDetDTO> getEntityListFamily() {
        return entityListFamily;
    }

    public void setEntityListFamily(Map<Long, WtMeterReadingDetDTO> entityListFamily) {
        this.entityListFamily = entityListFamily;
    }

    public String getShowHideFlag() {
        return showHideFlag;
    }

    public void setShowHideFlag(String showHideFlag) {
        this.showHideFlag = showHideFlag;
    }

    public Date getFamilyValidationDate() {
        return familyValidationDate;
    }

    public void setFamilyValidationDate(Date familyValidationDate) {
        this.familyValidationDate = familyValidationDate;
    }

    
    
    public String getNoOfFlatesFlag() {
		return noOfFlatesFlag;
	}

	public void setNoOfFlatesFlag(String noOfFlatesFlag) {
		this.noOfFlatesFlag = noOfFlatesFlag;
	}

	public boolean validateFamilyReading(WtMeterReadingDetDTO readingDto) {
        boolean status = false;
        boolean found = false;
        return validateTreeFormReading(getFamilyConnection(), status, readingDto, found);
    }

    public boolean validateTreeFormReading(TbWtCsmrInfoEntity csmrInfo, boolean status, WtMeterReadingDetDTO readingDto,
            boolean found) {
        WtMeterReadingDetDTO childReading = null;
        if (readingDto.getCmrCcnId().equals(csmrInfo.getCsIdn()) && !found) {
            found = true;
        }
        if (found) {
            String lastTwo = "";
            String Status = csmrInfo.getCsCcnStatus();
            if (Status != null && Status.length() >= 2) {
                lastTwo = Status.substring(Status.length() - 2);
            }
            if (readingDto.getCmrCcnId().equals(csmrInfo.getCsIdn())) {
                childReading = getEntityListFamily().get(csmrInfo.getCsIdn());
            } else {
                childReading = tbmeterService.fetchReadingDetailsForCycleYear(getEntityDTO(), csmrInfo.getCsIdn());
            }

            if (childReading == null && !lastTwo.equals(MainetConstants.CX)) {
                status = false;
            } else {
                status = true;
            }
        }
        for (TbWtCsmrInfoEntity csmrInfoEntity : csmrInfo.getParentList()) {
            if (!status && found) {
                break;
            }
            if (csmrInfoEntity.getCsDate() != null && this.getMrdDate().before(csmrInfoEntity.getCsDate())) {
                continue;
            }
            status = validateTreeFormReading(csmrInfoEntity, status, readingDto, found);
        }
        return status;
    }

    public String getReadingStartDate() {
        return readingStartDate;
    }

    public void setReadingStartDate(String readingStartDate) {
        this.readingStartDate = readingStartDate;
    }

    public String getReadingEndDate() {
        return readingEndDate;
    }

    public void setReadingEndDate(String readingEndDate) {
        this.readingEndDate = readingEndDate;
    }

    public String getEmpLocation() {
        return empLocation;
    }

    public void setEmpLocation(String empLocation) {
        this.empLocation = empLocation;
    }

    // fetching meter reading records for editing
    public boolean getMeterReadingRecords() {

        final UserSession session = UserSession.getCurrent();

        LookUp cycle = null;
        for (LookUp cycleLookup : getMrCycle()) {
            if (getEntityDTO().getCycle().equals(cycleLookup.getLookUpId())) {
                cycle = cycleLookup;
                break;
            }
        }
        FinancialYear finYear = iFinancialYearService.getFinincialYearsById(getEntityDTO().getFinYear(),
                getEntityDTO().getOrgid());
        String startDate = null;
        String endDate = null;

        int yearFrom = Utility.getYearByDate(finYear.getFaFromDate());
        int yearTo = Utility.getYearByDate(finYear.getFaToDate());
        if (cycle.getLookUpExtraLongOne() <= 12 && cycle.getLookUpExtraLongOne() >= 4) {
            startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearFrom;

        } else if (cycle.getLookUpExtraLongOne() >= 1 && cycle.getLookUpExtraLongOne() <= 3) {
            startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearTo;
        }
        if (cycle.getLookUpExtraLongTwo() <= 12 && cycle.getLookUpExtraLongTwo() >= 4) {
            endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearFrom;

        } else if (cycle.getLookUpExtraLongTwo() >= 1 && cycle.getLookUpExtraLongTwo() <= 3) {
            endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearTo;
        }
        if (cycle.getLookUpExtraLongOne() == 3 && cycle.getLookUpExtraLongTwo() == 4) {
            startDate = "16/" + cycle.getLookUpExtraLongOne() + "/" + yearTo;
            endDate = "14/" + cycle.getLookUpExtraLongTwo() + "/" + yearTo;
        }

        setReadingStartDate(startDate);
        setReadingEndDate(endDate);

        if (getEntityDTO().getMeterType().equals("S")) {
            final List<WtMeterReadingDetDTO> dto = tbmeterService.findWaterMeterReadingRecords(getEntityDTO(),
                    session.getFinYearId(), getDependsOnType(), getMonthDto(), getMrdDate());
            setEntityList(dto);
            if ((dto != null) && !dto.isEmpty()) {
                setMrdDate(dto.get(0).getCmrLstReadingDate());
                return true;
            } else {
                return false;
            }
        } else {
            setFamilyConnectionList(new ArrayList<>(0));
            if (getEntityDTO().getCsCcn() != null && !getEntityDTO().getCsCcn().isEmpty()) {
                /*
                 * TbWtCsmrInfoEntity water = newWaterConnectionService.fetchFamilyConnection(getEntityDTO().getCsCcn());//
                 * 183316l--913930l--511147l setFamilyConnection(water); getFamilyConnectionList().add(water); List<Long> csidn =
                 * new ArrayList<>(0); fetchFamilyCCnList(water, csidn);
                 */

                List<TbWtCsmrInfoEntity> csmrList = helpDeskService.getParentConnection(session.getOrganisation().getOrgid(),
                        getEntityDTO().getCsCcn());
                TbWtCsmrInfoEntity water = csmrList.get(0);
                setFamilyConnection(water);
                getFamilyConnectionList().add(water);
                List<Long> csidn = new ArrayList<>(0);
                fetchFamilyCCnList(water, csidn);

                Map<Long, WtMeterReadingDetDTO> readingMap = tbmeterService.fetchReadingDetailsForCycleYear(getEntityDTO(), csidn,
                        UserSession.getCurrent().getOrganisation());

                if (readingMap != null) {
                    getEntityListFamily().putAll(readingMap);
                    fetchMeterReadingData(water, getEntityListFamily());
                }
                return true;
            } else {
                return false;
            }
        }

    }
    
    @Autowired
	private BRMSCommonService brmsCommonService;
    
    private Double rateCharge;
    
    public Double getRateCharge() {
		return rateCharge;
	}

	public void setRateCharge(Double rateCharge) {
		this.rateCharge = rateCharge;
	}
    
	public void calculateRateCharge(final long orgId,final String csCCn) {
		LOGGER.info("===Start=== calculateRateCharge() Method: ");
		Double rate = null;
		TbWtCsmrInfoDTO waterDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId, csCCn);
		this.getCsmrInfo().setRateCode(waterDTO.getRateCode());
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

public MblMtrReadingDto getMblMtrReadingDto() {
    return mblMtrReadingDto;
}

public void setMblMtrReadingDto(MblMtrReadingDto mblMtrReadingDto) {
    this.mblMtrReadingDto = mblMtrReadingDto;
}


}
