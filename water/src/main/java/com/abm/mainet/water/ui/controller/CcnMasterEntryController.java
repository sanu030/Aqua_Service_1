package com.abm.mainet.water.ui.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.water.datamodel.AquaProcessCalculation;
import com.abm.mainet.water.datamodel.GroupCodeRateCode;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMeterMasService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Controller
@RequestMapping("/CcnMasterEntry.html")
public class CcnMasterEntryController extends AbstractFormController<ProcessOneModel> {

    @Autowired
    NewWaterConnectionService waterService;

    @Autowired
    ServiceMasterService serviceMaster;

    @Autowired
    IFileUploadService fileUpload;

    @Autowired
    private NewWaterConnectionService waterConnectionService;

    @Autowired
    private BRMSCommonService brmsCommonService;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private TbMeterMasService meterMasService;
    
    @Autowired
    private MeterCutOffRestorationService meterService; 

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private IReceiptEntryService iReceiptEntryService;
    
    @Autowired
    private TbTaxMasService tbTaxMasService;
    
    @Autowired
    private DepartmentService departmentService;


    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest,HttpServletResponse response) {
        if(httpServletRequest.getParameterMap().containsKey(MainetConstants.NewWaterServiceConstants.MY_BMC_METHOD_KEY)){         
           return getDataFromMyBmcApp(httpServletRequest, String.valueOf(httpServletRequest.getParameterMap().get(MainetConstants.NewWaterServiceConstants.MY_BMC_METHOD_KEY)[0]));
        }
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("CcnMasterEntry.html");
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(session.getLoggedLocId());
        model.setSupplyZoneList(wardWiseZone);
        final List<LookUp> locationList = waterConnectionService.getLocationOrderbyCityEasternWestern();
        model.setLocation(locationList);
        TbWtCsmrInfoDTO csmr = new TbWtCsmrInfoDTO();
        TbWtCsmrAddDTO csmrAdd = new TbWtCsmrAddDTO();
        csmr.setAddress(csmrAdd);
        csmr.setSlumNonSlum(CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.Water.NON_SLUM, PrefixConstants.NewWaterServiceConstants.WATER_SLUM_NONSLUM, session.getOrganisation()).getLookUpId());
        csmr.setLocId(session.getLoggedLocId());
        csmr.setOrgId(session.getOrganisation().getOrgid());
        this.getModel().setCsmrInfo(csmr);
        this.getModel().setSlumOrNonSlum(MainetConstants.Water.NON_SLUM);
        
        return defaultResult();
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "AddCCNMaster")
    public ModelAndView addMoreCCN(@RequestParam(value = "connType") String connType,@RequestParam(value = "ccn", required = false) String ccn,@RequestParam(value = "type", required = false) String type,final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(UserSession.getCurrent().getLoggedLocId());
        model.setSupplyZoneList(wardWiseZone);
        UserSession session = UserSession.getCurrent();
        final List<LookUp> locationList = waterConnectionService.getLocationOrderbyCityEasternWestern();
        model.setLocation(locationList);
        TbWtCsmrInfoDTO csmr = new TbWtCsmrInfoDTO();
        TbWtCsmrAddDTO csmrAdd = new TbWtCsmrAddDTO();
        csmr.setAddress(csmrAdd);
        csmr.setLocId(session.getLoggedLocId());
        csmr.setOrgId(session.getOrganisation().getOrgid());
        ServiceMaster service = null;
        
        model.setSlumOrNonSlum(connType);
        
        if(connType.equals(MainetConstants.FlagS)) {
            csmr.setSlumNonSlum(CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.Water.SLUM, PrefixConstants.NewWaterServiceConstants.WATER_SLUM_NONSLUM, session.getOrganisation()).getLookUpId());
            service = serviceMasterService.getServiceByShortName(MainetConstants.NewWaterServiceConstants.WSC, session.getOrganisation().getOrgid());
       
        }else if(connType.equals(MainetConstants.FlagN)) {
            csmr.setSlumNonSlum(CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.Water.NON_SLUM, PrefixConstants.NewWaterServiceConstants.WATER_SLUM_NONSLUM, session.getOrganisation()).getLookUpId());
            service = serviceMasterService.getServiceByShortName(MainetConstants.NewWaterServiceConstants.WNC, session.getOrganisation().getOrgid());           
        }
        
        if (service != null) {
            this.getModel().setServiceId(service.getSmServiceId());
        }        
        
        this.getModel().setCsmrInfo(csmr);  
        if(type!=null) {
            return new ModelAndView("CcnMasterEntryFormBase", MainetConstants.FORM_NAME, getModel());
        }
        return new ModelAndView("CcnMasterEntryForm", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(params = "getBinderList", method = RequestMethod.POST)
    public @ResponseBody List<LookUp> getBinderList(@RequestParam("zone") final String zone,
            final HttpServletRequest httpServletRequest) {
        List<LookUp> zoneWiseBinder = tbMrdataService.fetchZoneWiseBinder(zone);
        this.getModel().setFindBinderList(zoneWiseBinder);
        return zoneWiseBinder;
    }

    @RequestMapping(params = "getZoneWiseFolio", method = RequestMethod.POST)
    public @ResponseBody boolean getZoneWiseFolio(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
            @RequestParam(value = "binder") Long binder, @RequestParam(value = "folio") Long folio, @RequestParam(value = "zone") String zone) {
        boolean zoneWisefolio = waterService.fetchZoneBinderWiseFolio(UserSession.getCurrent().getLoggedLocId(), binder, folio); //Defect. #124772
        return zoneWisefolio;
    }

    @RequestMapping(params = "validateMeter", method = RequestMethod.POST)
    public @ResponseBody boolean validateMeter(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
            @RequestParam(value = "meterNo") String meterNo,@RequestParam(value = "meterOwnerShip") Long meterOwnership,@RequestParam(value = "meterMake") String meterMake,@RequestParam(value = "meterSize") Long meterSize, @RequestParam(value = "meterYearId", required = false) Long meterYearId) {
         boolean status = false;        
        status= meterService.getMeterDetailStatus(meterOwnership, meterMake, meterSize, meterNo, meterYearId);
        /*List<String> response = new ArrayList<String>(0);
        List<Object[]> meter = meterMasService.fetchAllMeterList(meterNo);
        if (meter != null && !meter.isEmpty()) {
            // adding the order of element in list same order is used for retrieving the element on UI
            Object[] result = meter.get(meter.size() - 1);
            response.add(CommonMasterUtility
                    .getNonHierarchicalLookUpObject(Long.valueOf(result[1].toString()),
                            UserSession.getCurrent().getOrganisation())
                    .getLookUpDesc());
            response.add(CommonMasterUtility
                    .getNonHierarchicalLookUpObject(Long.valueOf(result[2].toString()),
                            UserSession.getCurrent().getOrganisation())
                    .getLookUpDesc());
            response.add(CommonMasterUtility
                    .getNonHierarchicalLookUpObject(Long.valueOf(result[3].toString()),
                            UserSession.getCurrent().getOrganisation())
                    .getLookUpDesc());
            if (result[4] != null) {
                response.add(result[4].toString());
            } else {
                response.add("");
            }
            if (result[5] != null) {
                response.add(result[5].toString());
            } else {
                response.add("");
            }
            response.add(result[0].toString());
            response.add(result[6].toString());
            return response;
        }*/
        
        return status;
    }
    
    @RequestMapping(params = "validateMeterSizeOrConnSize", method = RequestMethod.POST)
    public @ResponseBody boolean validateMeterSizeOrConnSize(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
			@RequestParam(value = "meterSize") String meterSize, @RequestParam(value = "csCcnSize") String csCcnSize) {
		
    	boolean status = false;
		Organisation org = UserSession.getCurrent().getOrganisation();

		List<LookUp> ccnSizeLookpupList = CommonMasterUtility.lookUpListByPrefix("CSZ", org.getOrgid());
		List<Long> ccnSizeList = new ArrayList<>();
		for (LookUp lookUp : ccnSizeLookpupList) {
			ccnSizeList.add(Long.valueOf(lookUp.getLookUpCode()));
		}
		Collections.sort(ccnSizeList);

		int currentIndex = ccnSizeList.indexOf(Long.valueOf(meterSize));
		Long plustwoSizeMeterSz = 0l;
		Long plusThreeSizeMeterSz =0l;
		Long zeroIndexSizeMeterSz =0l;
		Long lastIndexCcnSz=0l;
		Long lastIndexCcnMinusTwo=0l;
		Long lastIndexCcnMinusThree=0l;
		Long minusOneSizeMeterSz =0l;
		Long plusOneSizeMeterSz =0l;
		Long fourtyMeterSz =0l;
		int lastIndex =ccnSizeList.size();
		int lastIndexMinusone= lastIndex - 1;
		int lastIndexMinusTwo= lastIndex - 2;
		int lastIndexMinusThree= lastIndex - 3;
		Long meterSize1 = Long.valueOf(meterSize);
		if(!csCcnSize.equals("32")) {
		
		if(meterSize1==15) {
			plustwoSizeMeterSz = ccnSizeList.get(currentIndex+2);
		}else if(meterSize1==25) {
			zeroIndexSizeMeterSz = ccnSizeList.get(0);
		}else if(meterSize1==40 && csCcnSize.equals("25")) {
		   return true;
		}else if(meterSize1==600 && csCcnSize.equals("500")) {
			return true;
		}else if(meterSize1==600 && csCcnSize.equals("750")) {
			return true;
		}else if(meterSize1==800 && csCcnSize.equals("750")) {
			return true;
		}else if(meterSize1==750 && csCcnSize.equals("750")) {
			return true;
		}else if(meterSize1==500 && csCcnSize.equals("500")) {
			return true;
		}else if(meterSize1==500 && csCcnSize.equals("450")) {
			return true;
		}else if(meterSize1==750) {
			lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
		}else if(meterSize1==800) {
			lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
		}else if(meterSize1==800 && csCcnSize.equals("450")) {
			return true;
		}else if(meterSize1==32 && csCcnSize.equals("25")) {
			return false;
		}
		
		if(meterSize1 !=600 && meterSize1 !=750 && meterSize1 !=800 && currentIndex !=-1) {
			if(!csCcnSize.equals("40")) {
		       plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 1);
			}else {
				plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 2);
			}
		if(currentIndex !=0) {
		minusOneSizeMeterSz = ccnSizeList.get(currentIndex - 1);
		}
		}
	    if(meterSize1==15 && csCcnSize.equals("25")) {
	    	plustwoSizeMeterSz=0l;
			return false;
		}
		
		Long meterSz = Long.valueOf(meterSize);
		Long ccnSize = Long.valueOf(csCcnSize);
	    if(meterSz !=0) {
        	
        if(meterSize1 !=500 && !csCcnSize.equals("750")) {
    	if (meterSz.equals(ccnSize) || ccnSize.equals(minusOneSizeMeterSz) || ccnSize.equals(plusOneSizeMeterSz) || ccnSize.equals(plustwoSizeMeterSz) || ccnSize.equals(plusThreeSizeMeterSz) ||ccnSize.equals(zeroIndexSizeMeterSz) ||ccnSize.equals(lastIndexCcnSz) ||ccnSize.equals(lastIndexCcnMinusTwo)||ccnSize.equals(lastIndexCcnMinusThree)) {
			return true;
		   }
        }
		}
        
		}else {
			Long meterSz = Long.valueOf(meterSize);
			
			fourtyMeterSz=ccnSizeList.get(4);
			if(meterSz.equals(fourtyMeterSz)) {
				return true;
				
			}
			
		   }

		return status;
	}

    @RequestMapping(params = "callBRMSForRateGroup", method = RequestMethod.POST)
    public @ResponseBody GroupCodeRateCode callBRMSForRateGroup(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value = "rule") Long rule, @RequestParam(value = "csTrmGroup1") Long csTrmGroup1,
            @RequestParam(value = "csCcnCategory") Long csCcnCategory, @RequestParam(value = "groupCategory") Long groupCategory,
            @RequestParam(value = "ccnStatus") String ccnStatus) {
        GroupCodeRateCode groupCodeModel = null;
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.GROUP_RATE_CODE_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, GroupCodeRateCode.class);
            groupCodeModel = (GroupCodeRateCode) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            groupCodeModel.setCcnType(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getDescLangFirst());
            groupCodeModel.setCcnTypeCategory(
                    CommonMasterUtility.getHierarchicalLookUp(csCcnCategory, org).getDescLangFirst());
    		if(MainetConstants.AquaConnectionSatus.CP.equals(ccnStatus) || MainetConstants.AquaConnectionSatus.CPX.equals(ccnStatus)) {
				groupCodeModel.setCcnStatus(MainetConstants.AquaConnectionSatus.CP);
			}   
            if (model.getSlumOrNonSlum().equals(MainetConstants.FlagN)) {
                groupCodeModel.setCcnCategory(
                        CommonMasterUtility.getHierarchicalLookUp(csTrmGroup1, org).getDescLangFirst());
            } else {
            	groupCodeModel.setCcnCategory(CommonMasterUtility.getHierarchicalLookUp(csTrmGroup1, org).getDescLangFirst());
    /*            if (trm.equals(MainetConstants.FlagR)) {
                    List<LookUp> lookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TRF, 1, org);
                    for (LookUp look : lookup) {
                        if (look.getLookUpCode().equals(MainetConstants.FlagD)) {
                            groupCodeModel.setCcnCategory(look.getDescLangFirst());
                            break;
                        }
                    }

                } else if (trm.equals(MainetConstants.NON_RESIDENTIAL)) {
                    List<LookUp> lookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TRF, 1, org);
                    for (LookUp look : lookup) {
                        if (look.getLookUpCode().equals(MainetConstants.FlagC)) {
                            groupCodeModel.setCcnCategory(look.getDescLangFirst());
                            break;
                        }
                    }
                }*/
            }
            groupCodeModel.setGroupCategory(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(groupCategory, org)
                            .getDescLangFirst());
            groupCodeModel.setRule(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(rule, org)
                            .getDescLangFirst());
            groupCodeModel.setOrgId(org.getOrgid());
            taxRequestDto.setDataModel(groupCodeModel);
            final WSResponseDTO res = RestClient.callBRMS(taxRequestDto,
                    ServiceEndpoints.BRMSMappingURL.AQUA_GROUPCODE_RATECODE_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, GroupCodeRateCode.class);
                groupCodeModel = (GroupCodeRateCode) output.get(0);
            }
        }
        return groupCodeModel;

    }

    @RequestMapping(params = "validateCCnLink", method = RequestMethod.POST)
    public @ResponseBody String validateCCnLink(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
            @RequestParam(value = "ccn") String ccn, @RequestParam(value = "ccnStatus") String ccnStatus) {
        TbWtCsmrInfoEntity water = waterService.fetchFamilyConnection(ccn);
        String ccnStatusNew = "";
        int count = 1;
        if (water != null && water.getCsCcnStatus().matches("M[A-Z].*")) {
            String status = water.getCsCcnStatus().substring(0, water.getCsCcnStatus().length() - 2);
            if (!(status.equals(MainetConstants.CCN_STATUS.MAIN) && ccnStatus.equals(MainetConstants.CCN_STATUS.MAIN))
                    && !(status.matches("M[A-Z&&[^N]].*") && ccnStatus.matches("M[A-Z].*"))) {
                for (TbWtCsmrInfoEntity entity : water.getParentList()) {
                    if (entity.getCsCcnStatus().contains(ccnStatus)) {
                        count++;
                    }
                }
                if (count <= 9) {
                    ccnStatusNew = ccnStatus + MainetConstants.ZERO + count;
                } else {
                    ccnStatusNew = ccnStatus + count;
                }
            }
        }
        return ccnStatusNew;
    }

	@RequestMapping(method = RequestMethod.POST, params = "saveApproval")
	public ModelAndView saveMsRemark(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final ProcessOneModel model = getModel();
		UserSession session = UserSession.getCurrent();

		if (model.validateCCNMaster()) {
			TbMeterMas meterMas = this.getModel().getMeterMas();
			meterMas.setLgIpMac(session.getEmployee().getEmppiservername());
			meterMas.setOrgid(session.getOrganisation().getOrgid());
			meterMas.setCreateDate(new Date());
			//meterMas.setMmInstallDate(new Date());
			meterMas.setUserId(session.getEmployee().getEmpId());
			meterMas.setCreatedBy(meterMas.getUserId());
			NewWaterConnectionReqDTO reqstDto = new NewWaterConnectionReqDTO();
			TbWtCsmrInfoDTO csmrInfo = this.getModel().getCsmrInfo();
			csmrInfo.setCreatedBy(session.getEmployee().getEmpId());
			reqstDto.setCsmrInfo(csmrInfo);
			reqstDto.setApplicantDTO(this.getModel().getApplicantDetailDto());
			csmrInfo.setCsMeterSize(meterMas.getMmMeterSizeId());
			model.calculateRateCharge(csmrInfo);
			Map<Double, Double> result = new HashMap<>(0);
			final WSRequestDTO requestDTO = new WSRequestDTO();
			Organisation org = UserSession.getCurrent().getOrganisation();
			requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
			WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);

			if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
				final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
				final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
				final WSRequestDTO taxRequestDto = new WSRequestDTO();
				processCalModel.setOrgId(org.getOrgid());
				processCalModel.setUsageSubtype3(CommonMasterUtility
						.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
				processCalModel.setBillingStartDate(new Date().getTime());
				processCalModel.setBillingEndDate(new Date().getTime());
				processCalModel.setFactor1("SD");
				String factor2 = String.valueOf(CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsTrmGroup1(), org).getDescLangFirst());
				String slumNonSlum = String.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getSlumNonSlum(), org).getDescLangFirst());
				
				if (slumNonSlum.equalsIgnoreCase("Slum")) {
					if (factor2.equalsIgnoreCase("Domestic")) {
						processCalModel.setFactor2("SD");
					} else {
						processCalModel.setFactor2(factor2);
					}
				} else {
					if (factor2.equalsIgnoreCase("Domestic")) {
						processCalModel.setFactor2(MainetConstants.Water.RESIDENCIAL_CODE);
					} else if (factor2.equalsIgnoreCase("Industrial")) {
						processCalModel.setFactor2(MainetConstants.Water.COMMERCIAL_CODE);
					} else {
						processCalModel.setFactor2(factor2);
					}
				}				
				processCalModel.setDischargeLitre(csmrInfo.getCsDisCap());
				processCalModel.setWaterRequirement(csmrInfo.getCsEsWaterReq());
				processCalModel.setConnecionSize(String.valueOf(CommonMasterUtility
						.getNonHierarchicalLookUpObject(csmrInfo.getCsCcnSize(), org).getLookUpCode()));
				processCalModel.setRule(CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.valueOf(csmrInfo.getRule()), org).getDescLangFirst());
				processCalModel.setRate(model.getRateCharge());

				if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
					model.getTaxList().forEach(taxes -> {
						String taxNameCode = CommonMasterUtility
								.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org).getLookUpCode();
						if (MainetConstants.NewWaterServiceConstants.DFPC.equals(taxNameCode)) {
							processCalModel.setTaxCode(taxes.getTaxCode());
						}
					});
				}
				taxRequestDto.setDataModel(processCalModel);
				final WSResponseDTO res = RestClient.callBRMS(taxRequestDto,
						ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
				if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
					final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
					final AquaProcessCalculation outResult = (AquaProcessCalculation) output.get(0);			
					result.put(outResult.getRate(), outResult.getResult());
					String amount = String.valueOf(Math.round(outResult.getResult()));
					if (model != null && model.getSdAmount() != null) {
						if (model.getSdAmount() == MainetConstants.CommonConstant.ZERO_LONG) {
							model.addValidationError("Security Deposit Amount cannot be zero");
							ModelAndView mv = new ModelAndView("CcnMasterEntryForm", "command", model);
							mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
							return mv;
						}
						// SecurityDeposit Validation Commented- Told by Ganesh Sir
						/*
						 * if (outResult.getResult() != model.getSdAmount()) { model.
						 * addValidationError("Entered Security Deposit Amount should not be more or less then Rs."
						 * +amount+ MainetConstants.WHITE_SPACE + "so not valid to Proceed");
						 * ModelAndView mv = new ModelAndView("CcnMasterEntryForm", "command", model);
						 * mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME,
						 * getModel().getBindingResult()); return mv; }
						 */
					}
				}
			}

			if (model.getIsBillingAddressSame() != null && !model.getIsBillingAddressSame().isEmpty()) {
				setBillingDetails(csmrInfo);
			}

			if (model.getSlumOrNonSlum().equals(MainetConstants.FlagS)) {
				reqstDto.setIsSlum(MainetConstants.FlagY);
			} else {
				reqstDto.setIsSlum(MainetConstants.FlagN);
			}

			String csCcn = processOneService.saveNewCCNMaster(reqstDto, meterMas, model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation());
			waterConnectionService.sendDataToMyBMCAPP(csCcn, MainetConstants.FlagC);
			model.setSuccessMessage("Approval Done Successfully.Connection No:" + csCcn + "  Please Note this CCN for generation of Additional Submeter CCN");
			return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
		} else {
			ModelAndView mv = new ModelAndView("CcnMasterEntryForm", "command", model);
			mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
			return mv;
		}
	}

    
    @RequestMapping(params = "fetchReceiptData", method = RequestMethod.POST)
    public @ResponseBody Object[] fetchReceiptData(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo) {
        return iReceiptEntryService.fetchReceiptDataByReceiptNo(receiptNo);
    }
    
 
	@RequestMapping(params = "validateSD", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> validateSD(HttpServletRequest httpServletRequest,
			HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo,
			@RequestParam(value = "sdAmount") Long sdAmount) {

		Organisation org = UserSession.getCurrent().getOrganisation();
		ProcessOneModel model = this.getModel();
		model.setSdAmount(sdAmount);
		List<TbTaxMas> taxList = tbTaxMasService.findAll();
		model.setTaxList(taxList);

		Set<String> taxIds = new HashSet<>();
		List<Object[]> taxWiseData = new ArrayList<>();
		Map<String, String> response = new HashMap<>();

		if (taxList != null && !taxList.isEmpty()) {
			for (TbTaxMas taxes : taxList) {
				String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
						.getLookUpCode();
				if (MainetConstants.NewWaterServiceConstants.DFPC.equals(taxNameCode)) {
					String taxId = String.valueOf(taxes.getTaxId());
					taxIds.add(taxId);
				}
			}

			if (!taxIds.isEmpty()) {
				taxWiseData = iReceiptEntryService.fetchReceiptDataByReceiptNoandTaxIds(receiptNo,
						new ArrayList<>(taxIds));
			}

			if (taxWiseData == null || taxWiseData.isEmpty()) {
				response.put("validationError", "Security Deposit against given receipt number is not present");
				return response;
			}
		}

		Double sdTotalAmount = iReceiptEntryService.findTotalSDByReceiptNo(receiptNo);
		if (sdTotalAmount == null) {
			sdTotalAmount = 0.0;
		}
		sdTotalAmount += model.getSdAmount();

		if (!taxWiseData.isEmpty() && taxWiseData.get(0).length > 0) {
			Object[] taxValue = taxWiseData.get(0);
			BigDecimal taxAmountBD = (BigDecimal) taxValue[0];
			Double taxAmount = taxAmountBD.doubleValue();

			/*
			 * if (sdTotalAmount > taxAmount) { response.put("validationError",
			 * "The total security deposit amount exceeds the receipt security deposit amount."
			 * ); return response; }
			 */
		}
		response.put("validationError", "");
		return response;
	}
    
    private void setBillingDetails(final TbWtCsmrInfoDTO tbCsmrInfoDTO) {
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine1(tbCsmrInfoDTO.getAddress().getCsAddressLine1());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine2(tbCsmrInfoDTO.getAddress().getCsAddressLine2());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine3(tbCsmrInfoDTO.getAddress().getCsAddressLine3());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine4(tbCsmrInfoDTO.getAddress().getCsAddressLine4());
        tbCsmrInfoDTO.getAddress().setCsPostalPinCode(tbCsmrInfoDTO.getAddress().getCsPinCode());
        String applicantFullName = tbCsmrInfoDTO.getCsName();
        if(tbCsmrInfoDTO.getCsMname() != null) {
        	applicantFullName +=" ";
        	applicantFullName += tbCsmrInfoDTO.getCsMname();
        }
        applicantFullName +=" ";
        applicantFullName += tbCsmrInfoDTO.getCsLname();
        tbCsmrInfoDTO.setCsOldContactPerson(applicantFullName);

    }
    
    @RequestMapping(params = "getSacNo", method = RequestMethod.POST)
    public ModelAndView getSacNo(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        bindModel(httpServletRequest);
        final String tokenNumber = UtilityService.generateRandomNumericCode(10);
        this.getModel().setRemark(tokenNumber);
        return jsonResult(JsonViewObject.successResult(tokenNumber));        
    }
    
    @RequestMapping(params = "getDataFromMyBmcApp", method = { RequestMethod.POST})
    public ModelAndView getDataFromMyBmcApp(HttpServletRequest httpServletRequest, @RequestParam(value = "TOKEN",required = false) String token) {
        if(token.equals(this.getModel().getRemark())) {
            bindModel(httpServletRequest);
            Map<String,String> data= waterConnectionService.getSacNoNAddressOfMyBMCApp(token);
            if(data.containsKey(MainetConstants.NewWaterServiceConstants.ERROR)) {
                this.getModel().addValidationError(data.get(MainetConstants.NewWaterServiceConstants.ERROR));
            }else {
                this.getModel().getCsmrInfo().setPmPropNo(data.get(MainetConstants.NewWaterServiceConstants.SAC_NO));   
                this.getModel().getCsmrInfo().setSacAddress(data.get(MainetConstants.NewWaterServiceConstants.ADDRESS));;
                this.getModel().addValidationError(data.get(MainetConstants.NewWaterServiceConstants.ERROR));       
            }
        }
        return new ModelAndView("CcnMasterEntryFormBase", MainetConstants.FORM_NAME, getModel());
    }

}
