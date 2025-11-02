package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillDataDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.MeterReadingModel;

/**
 * @author Kemburu.Jagadeesh
 *
 */
@Primary @Controller
@RequestMapping("/MeterReading.html")
public class MeterReadingController extends AbstractFormController<MeterReadingModel> {

    // private static final Logger logger = LoggerFactory.getLogger(MeterReadingController.class);

   

    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        final WtMeterReadingDetDTO dto = getModel().getEntityDTO();
        MeterReadingModel model = this.getModel();
        dto.setMeterType(MainetConstants.NewWaterServiceConstants.DUE_DATE_Meter);
        final UserSession session = UserSession.getCurrent();
        dto.setOrgid(session.getOrganisation().getOrgid());
        dto.setUserId(session.getEmployee().getEmpId());
        List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();
        // List<LookUp> supplyZoneWiseLookup = tbMrdataService.findSupplyZone();
        // List<LookUp> binderWiseLookup = tbMrdataService.findBinder();
        List<FinYearDTO> financialYear = tbMrdataService.findFinYear();

        model.setWardLists(wardWiseLookup);
        // getModel().setSupplyZoneList(supplyZoneWiseLookup);
        // getModel().setFindBinderList(binderWiseLookup);
        model.setFinancialYrList(financialYear);
        LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
        model.setEmpLocation(loc.getLocNameEng());
        model.getEntityDTO().setWardZone1(loc.getLocId());

        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(loc.getLocId());
        model.setSupplyZoneList(wardWiseZone);
        /*
         * getModel().setEntityList(new ArrayList<>(0)); getModel().getEntityList().add(new WtMeterReadingDetDTO());
         */
        return defaultResult();
    }

    @RequestMapping(params = "getFreqTypeDetails", method = RequestMethod.POST)
    public @ResponseBody List<LookUp> getFreqTypeDetailsDiv(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value = "id") Long freqency) {
        MeterReadingModel model = this.getModel();
        model.setFreqPrefix(freqency);
        List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(model.getFreqPrefix());

        List<LookUp> mrCycleList = new ArrayList<>(0);
        if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
            cycleFrequency.forEach(cycle -> {
                LookUp lookUp = new LookUp();
                lookUp.setLookUpId(cycle.getCycleId());
                lookUp.setDescLangFirst(cycle.getCycleDisplays());
                lookUp.setDescLangSecond(cycle.getCycleDisplays());
                lookUp.setLookUpExtraLongOne(cycle.getCycleMonStart());
                lookUp.setLookUpExtraLongTwo(cycle.getCcleMonEnd());
                mrCycleList.add(lookUp);
            });
        }
        model.setMrCycle(mrCycleList);
        return mrCycleList;

    }

    @RequestMapping(params = "getSupplyZoneByWard", method = RequestMethod.POST)
    public @ResponseBody List<LookUp> getSupplyZoneByWard(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value = "id") Long locId) {
        MeterReadingModel model = this.getModel();
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(locId);
        model.setSupplyZoneList(wardWiseZone);
        return wardWiseZone;

    }

    @RequestMapping(params = "getZoneWiseBinder", method = RequestMethod.POST)
    public @ResponseBody List<LookUp> getZonwWiseWard(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value = "id") String zoneId) {
        MeterReadingModel model = this.getModel();
        List<LookUp> zoneWiseBinder = tbMrdataService.fetchZoneWiseBinder(zoneId);
        model.setFindBinderList(zoneWiseBinder);
        return zoneWiseBinder;

    }

    @RequestMapping(method = RequestMethod.POST, params = "getIndividualCcnDetails")
    public ModelAndView getWaterSupplyZone(final HttpServletRequest request) {
        bindModel(request);
        ModelAndView nv = null;
        MeterReadingModel model1 = this.getModel();
        model1.setEntityList(null);
        model1.setFamilyConnection(null);
        model1.setFamilyConnectionList(new ArrayList<>(0));
        model1.getEntityDTO().setCsCcn("");
        model1.setBills(new LinkedHashMap<>());
        if (model1.getEntityDTO().getWardZone1() == null || model1.getEntityDTO().getWardZone1().equals(0)) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.ward.select"));
        }
        if (model1.getEntityDTO().getWardZone2().isEmpty() || model1.getEntityDTO().getWardZone2().equals("0")) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.zone.select"));
        }
        if (model1.getEntityDTO().getWardZone3() == null || model1.getEntityDTO().getWardZone3() == 0) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.binder.select"));
        }
        if (model1.getEntityDTO().getCycle() == null || model1.getEntityDTO().getCycle() == 0) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.cycleId.select"));
        }
        if (model1.getEntityDTO().getFrquency() == null) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.frquency.select"));
        }
        if (model1.getEntityDTO().getFinYear() == null) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.fyear.select"));
        }

        List<LookUp> ccnList = tbMrdataService.findCsCcnNumberByFinYrId(model1.getEntityDTO());
        model1.getEntityDTO().setSelectedFlag(MainetConstants.FlagN);
        getModel().setFindCCnByWrdsList(ccnList);
        nv = new ModelAndView("CcnNumberResult", MainetConstants.FORM_NAME, model1);
        nv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return nv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "getFamilyIndividualData")
    public @ResponseBody WtMeterReadingDetDTO getFamilyIndividualData(@RequestParam("csCcn") String csCcn,
            @RequestParam("csIdn") Long csIdn, final HttpServletRequest request) {
        bindModel(request);
        MeterReadingModel model1 = this.getModel();
        WtMeterReadingDetDTO meterDTo = model1.getEntityDTO();
        WtMeterReadingDetDTO dto = new WtMeterReadingDetDTO();
        BeanUtils.copyProperties(meterDTo, dto);
        dto.setCsCcn(csCcn);
        dto.setOrgid(UserSession.getCurrent().getOrganisation().getOrgid());

        if (model1.getEntityListFamily().containsKey(csIdn)) {
        	logger.info("getFamilyIndividualData method in if condition csIdn:="+csIdn);
            dto = model1.getEntityListFamily().get(csIdn);
            if (model1.getBills() != null && !model1.getBills().isEmpty()) {// Defect #8518 for Water Charges show on UI
                WaterBillDataDTO billList = model1.getBills().get(csIdn);
                if (billList != null) {
                    List<TbBillMas> bills = billList.getBillData();
                    dto.setWaterCharges(bills.get(bills.size() - 1).getWaterCharges());
                }
            }
        } else {
        	logger.info("getFamilyIndividualData method in else block");
            List<WtMeterReadingDetDTO> result = tbMrdataService.findWaterMeterRecords(dto, null, null, null, model1.getMrdDate());
            model1.setEntityList(result);
			//validation at the time of family connection proceed
            if(model1.getEntityList()!=null && !model1.getEntityList().isEmpty()) {
            	boolean isCorrectCycle=model1.prevCycleValidation(model1.getEntityList().get(0).getCsCcn(),model1.getEntityList().get(0));
                if(!isCorrectCycle) {
               	 model1.setEntityList(null);
               	 return  new WtMeterReadingDetDTO();
               }else {
                   dto = result.get(0);
                   model1.getFamilyMap().put(dto.getCmrCcnId(), dto);
               }
            }
        }
        return dto;
    }

    @RequestMapping(method = RequestMethod.POST, params = "searchWaterRecords")
    public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest,@RequestParam("Csccn") String csCcn ) {
        bindModel(httpServletRequest);
       
         final MeterReadingModel model = getModel();
        
            model.setBills(new LinkedHashMap<>());
            // model.setMrdDate(null);
            model.setEntityListFamily(new HashMap<>());
            model.setFamilyMap(new HashMap<>());
            model.setEntityList(null);
            model.setFamilyConnection(null);
            model.setCsmrInfo(new TbWtCsmrInfoDTO());//new added
            model.setFamilyConnectionList(new ArrayList<>());//new added
            //model.setMrdDate(null); //new added
           // model.setEntityDTO(new WtMeterReadingDetDTO());
            model.fetchBasicCcnData(csCcn);///fetch basic data for validation 
            if (model.getEntityDTO().getMeterType().equals("M")) {
                // model.setMrdDate(null);
                model.setFamilyValidationDate(null);
            }
           /* if (model.getEntityDTO().getMeterType().equals("S")) {
                 model.setMrdDate(null);
               
            }*/
            model.setFamilyConnectionList(new ArrayList<>(0));
            final boolean validate = model.validateSearchCriteria();
            /*final boolean familyCcnValidation = tbMrdataService
                    .meterReadingValidationforChildAndMainCcn(model.getEntityDTO());*/
            boolean result = false;

            model.datePicker();
            if (validate) {
            	 
                if (model.getMrdDate() != null || model.getEntityDTO().getMeterType().equals("M")) {
                    result = model.getWaterRecords();
                    model.getEntityDTO().setSelectedFlag(MainetConstants.FlagY);
                    model.setNoOfFlatesFlag(MainetConstants.FlagN);
                } else {
                	
                	if(model.getEntityDTO()!=null ) {
                      	if(model.getEntityDTO().getBillingRule()!=null && !model.getEntityDTO().getBillingRule().isEmpty() )
                      	{
                      	
                      	 if((MainetConstants.TAX_TYPE.TELESCOPICRULE).equals(model.getEntityDTO().getBillingRule())|| (MainetConstants.TAX_TYPE.HUMANITARYTELESCOPIC).equals(model.getEntityDTO().getBillingRule())){
                          	if(model.getEntityDTO().getNoOfFlats()!=null) {
                          	if(model.getEntityDTO().getNoOfFlats().equals("0") || model.getEntityDTO().getNoOfFlats().isEmpty()) {
                          	  getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
                          	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
                            model.getEntityDTO().setSelectedFlag(MainetConstants.FlagY);
                          	 }else {
                          		
                          		 model.getEntityDTO().setSelectedFlag(MainetConstants.FlagY);
                          		 model.setNoOfFlatesFlag(MainetConstants.FlagN);
                          		 
                          		
                          	}
                          	}else {
                          		getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
                            	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
                              model.getEntityDTO().setSelectedFlag(MainetConstants.FlagY);
                          	}
                         }else {
                        	 model.getEntityDTO().setSelectedFlag(MainetConstants.FlagY);
                      		 model.setNoOfFlatesFlag(MainetConstants.FlagN);
                         }
                      	}
                	}
                  
                }
                
            	  
				//at the time of search button
                if(model.getEntityList()!=null && !model.getEntityList().isEmpty()) {
	                boolean isCorrectCycle=model.prevCycleValidation(model.getEntityList().get(0).getCsCcn(),model.getEntityList().get(0));
	                if(!isCorrectCycle) {
	                	 model.setEntityList(null);
	                }
                }
                // Defect #12834
                // validating Family reading date for whole family
                if (model.getEntityListFamily() != null && !model.getEntityListFamily().isEmpty()) {
                    Map.Entry<Long, WtMeterReadingDetDTO> entry = model.getEntityListFamily().entrySet().iterator().next();
                    WtMeterReadingDetDTO dto = entry.getValue();
                    model.setMrdDate(dto.getCmrLstReadingDate());
                    model.setFamilyValidationDate(dto.getCmrLstReadingDate());
                }
                if (!result && !MainetConstants.FlagY.equals(model.getEntityDTO().getSelectedFlag())) {
                    getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
                }else if(model.getEntityDTO().getCsCcnStatus() != null && model.getEntityDTO().getCsCcnStatus().equals("MSP0") && model.getEntityDTO().getBillingRule() !=null && model.getEntityDTO().getBillingRule().equals("Telescopic")){
                	getModel().addValidationError("connection number BillingRule and CsCcn can't be Telescopic & MSP0");	
                }
                
                if(model.getEntityList()!=null && !model.getEntityList().isEmpty()) {
                	if(model.getEntityList().get(0).getCsmrInfoDto()!=null)
                	{
                	
                	 if((MainetConstants.TAX_TYPE.TELESCOPICRULE).equals(model.getEntityList().get(0).getCsmrInfoDto().getBillingRule())|| (MainetConstants.TAX_TYPE.HUMANITARYTELESCOPIC).equals(model.getEntityList().get(0).getCsmrInfoDto().getBillingRule())){
                			if(model.getEntityList().get(0).getCsmrInfoDto().getNoOfFlats() !=null) {
                    	if(model.getEntityList().get(0).getCsmrInfoDto().getNoOfFlats()==0 ) {
                    	  getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
                    	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
                    	}else {
                    		 model.setNoOfFlatesFlag(MainetConstants.FlagN);
                    		
                    	}
                    	
                	 }else {
                		 getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
                   	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
                	 }
                   }
                	}
                }
                
                if(model.getFamilyConnection()!=null) {
                	
                    if((MainetConstants.TAX_TYPE.TELESCOPICRULE).equals(model.getFamilyConnection().getBillingRule()) || (MainetConstants.TAX_TYPE.HUMANITARYTELESCOPIC).equals(model.getFamilyConnection().getBillingRule())) {
                    	if(model.getFamilyConnection().getNoOfFlats() !=null) {
                    	if(model.getFamilyConnection().getNoOfFlats()==0 ) {
                    	  getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
                    	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
                    	}else {
                   		 model.setNoOfFlatesFlag(MainetConstants.FlagN);
                 		
                   	}
                    	
                    }else {
                    	 getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
                   	     model.setNoOfFlatesFlag(MainetConstants.FlagY);
                    }
                   }
                }

            }
        
        return index();
        
    }

    @RequestMapping(method = RequestMethod.POST, params = "findPreviousReading")
    public ModelAndView findPreviousReading(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
       
        final MeterReadingModel model = getModel();
        
        final boolean result = model.getWaterRecords();
        if (!result) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
        }
       if(model.getFamilyConnection()!=null) {
        	
            if((MainetConstants.TAX_TYPE.TELESCOPICRULE).equals(model.getFamilyConnection().getBillingRule()) || (MainetConstants.TAX_TYPE.HUMANITARYTELESCOPIC).equals(model.getFamilyConnection().getBillingRule())) {
            	
            	if(model.getFamilyConnection().getNoOfFlats() !=null) {
            	if(model.getFamilyConnection().getNoOfFlats()==0 ) {
            	  getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
            	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
            	}else {
           		 model.setNoOfFlatesFlag(MainetConstants.FlagN);
         		
           	}
            }else {
            	 getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
           	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
            	
            }
            	
           }
        }
       if(model.getEntityList()!=null && !model.getEntityList().isEmpty()) {
       	
    	   if(model.getEntityList().get(0).getCsmrInfoDto()!=null)
    	   {
           if((MainetConstants.TAX_TYPE.TELESCOPICRULE).equals(model.getEntityList().get(0).getCsmrInfoDto().getBillingRule())|| (MainetConstants.TAX_TYPE.HUMANITARYTELESCOPIC).equals(model.getEntityList().get(0).getCsmrInfoDto().getBillingRule())) {
           	if(model.getEntityList().get(0).getCsmrInfoDto().getNoOfFlats() !=null) {
           	if(model.getEntityList().get(0).getCsmrInfoDto().getNoOfFlats()==0 ) {
           	  getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
           	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
           	}else {
       		 model.setNoOfFlatesFlag(MainetConstants.FlagN);
     		
       	}
          }else {
        	  getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.NoOfFlatesNotFonund"));
           	  model.setNoOfFlatesFlag(MainetConstants.FlagY);
          }
           
    	   }
    	   }
       }
		//at the time of date select
        if(model.getEntityList()!=null && !model.getEntityList().isEmpty()) {
        	boolean isCorrectCycle=model.prevCycleValidation(model.getEntityList().get(0).getCsCcn(),model.getEntityList().get(0));
            if(!isCorrectCycle) {
           	 model.setEntityList(null);
           }
        }
       
        return index();
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewDetails")
    public ModelAndView viewHistoryDetails(final HttpServletRequest httpServletRequest,
            @RequestParam("id") final String csCCn) {
        bindModel(httpServletRequest);
        final MeterReadingModel model = getModel();
        /*
         * model.getWaterRecordsForViewDetails(meterMasId, UserSession.getCurrent().getOrganisation().getOrgid());
         */
        model.getCsmrInfo().setCsCcn(csCCn);
        newWaterConnectionService.getCcnDetailsByCsCcn(model.getCsmrInfo());

        model.getmeterRecords();
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        model.calculateRateCharge(orgId,csCCn);
        // tbMrdataService.findmeterReadingForApproval(model.getEntityList(),
        // UserSession.getCurrent().getOrganisation());
        return new ModelAndView("MeterReadingViewDetail", "command", model);
    }
    
    // This method added for Mobile Meter Reading E#83721
    @RequestMapping(method = RequestMethod.POST, params = "viewImage")
    public ModelAndView viewImage(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);        
        final MeterReadingModel model = this.getModel();
        String url = httpServletRequest.getHeader("Origin");
        String filePathUri = url + MainetConstants.WINDOWS_SLASH + "MainetService" + MainetConstants.WINDOWS_SLASH + model.getEntityList().get(0).getFilePath();       
        model.setFilePath(filePathUri);
        return new ModelAndView("MeterImage", "command", model);
    }

    @RequestMapping(params = "proceed", method = RequestMethod.POST)
    public ModelAndView confirmToProceed(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse)
            throws CloneNotSupportedException {
        getModel().bind(httpServletRequest);
        MeterReadingModel model = this.getModel();
        model.getEntityListFamily().put(model.getEntityList().get(0).getCmrCcnId(), model.getEntityList().get(0));
        if (model.proceed(false)) {
            return new ModelAndView("MeterReadingView", MainetConstants.FORM_NAME, model);
        } else {
            return customDefaultMyResult("MeterReading");
        }

    }

    @RequestMapping(method = RequestMethod.POST, params = "MeterReadingViewEdit")
    public ModelAndView editMeterDetails(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final MeterReadingModel model = getModel();
        if (model.getIsUpdated()) {
            return new ModelAndView("EditMeterReadingValidn", "command", model);
        } else {
            return new ModelAndView("MeterReadingEdit", "command", model);
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = "MeterReadingHome")
    public ModelAndView editMeterDetailsAfterSave(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final MeterReadingModel model = getModel();
        model.setEntityList(new ArrayList<>());
        List<LookUp> removeCcnFromList = tbMrdataService.removeCcnAfterSavingData(getModel().getFindCCnByWrdsList(),
                model.getEntityDTO().getCsCcn());
        getModel().setFindCCnByWrdsList(removeCcnFromList);
        model.getEntityDTO().setSelectedFlag(MainetConstants.FlagW);
        return new ModelAndView("MeterReadingEditAfterSave", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "proceedFamilyCalculation")
    public @ResponseBody WtMeterReadingDetDTO proceedFamilyCalculation(@RequestParam("csIdn") Long csIdn,
            @RequestParam("mtrStatus") Long mtrStatus, @RequestParam("reading") Long reading,@RequestParam("c01Flag") String c01Flag,
            @RequestParam("readingDate") Date readingDate, final HttpServletRequest request)
            throws CloneNotSupportedException {
        bindModel(request);
        final MeterReadingModel model = getModel();
        WtMeterReadingDetDTO readingDto = model.getFamilyMap().get(csIdn);
        readingDto.setMtrRead(reading);
        readingDto.setC01Flag(c01Flag);
        readingDto.setCpdMetStatus(mtrStatus);
        model.setMrdDate(readingDate);
        WtMeterReadingDetDTO dto = model.getEntityList().get(0);
        dto.setError(new ArrayList<>(0));
        model.getEntityListFamily().put(csIdn, readingDto);
        if (model.validateFamilyReading(readingDto)) {
            model.setEntityList(new ArrayList<>(0));
            readingDto.setFinYear(model.getEntityDTO().getFinYear());
            readingDto.setCycle(model.getEntityDTO().getCycle());
            readingDto.setFrquency(model.getEntityDTO().getFrquency());
            readingDto.setWardZone3(model.getEntityDTO().getWardZone3());
            readingDto.setBillId(model.getEntityDTO().getBillId());
           /* if (model.getEntityDTO().getCsCcnStatus() != null)
                readingDto.setCsCcnStatus(model.getEntityDTO().getCsCcnStatus());*/
            model.getEntityList().add(readingDto);

            if (model.proceed(false)) {
                model.getEntityListFamily().put(csIdn, model.getEntityList().get(0));

            } else {
                model.getEntityListFamily().remove(csIdn);
            }
        } else {
            model.addValidationError(getApplicationSession().getMessage("child.reading.notdone"));
            model.getEntityListFamily().remove(csIdn);
        }
        if (model.hasValidationErrors()) {
            WtMeterReadingDetDTO errorDto = model.getEntityList().get(0);
            model.getBindingResult().getAllErrors().forEach(error -> {
                errorDto.getError().add(error.getDefaultMessage());
            });
        }
        return model.getEntityList().get(0);
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveReadingAndBill")
    public @ResponseBody boolean saveReadingAndBill(@RequestParam("csIdn") Long csIdn,
            @RequestParam("isupdated") Boolean isupdated, final HttpServletRequest request) {
    	final MeterReadingModel model = getModel();
        WtMeterReadingDetDTO readingSave = getModel().getEntityListFamily().get(csIdn);
        model.setEntityList(new ArrayList<>(0));
        model.getEntityList().add(readingSave);
        model.setIsUpdated(isupdated);
        /*boolean savedata =model.saveForm();
       
        if(!savedata) {
         return false;	
        }else {
        return true;
        }*/
        
        model.saveForm();
        return true;
       
    }

    @RequestMapping(method = RequestMethod.POST, params = "clearCcnDiv")
    public ModelAndView clearCcnDiv(final HttpServletRequest request) {
        bindModel(request);
        final MeterReadingModel model = getModel();
        model.setFindCCnByWrdsList(null);
        model.setEntityListFamily(new HashMap<>());
        model.setFamilyMap(new HashMap<>());
        model.setEntityList(null);
        model.setFamilyConnection(null);
        model.setFamilyConnectionList(new ArrayList<>(0));
        model.setBills(new LinkedHashMap<>());
        return new ModelAndView("CcnNumberResult", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(params = "clearReadingDate", method = RequestMethod.POST)
    public @ResponseBody boolean clearDate(final HttpServletRequest httpServletRequest) {
        MeterReadingModel model = this.getModel();
        model.setMrdDate(null);
        return true;
    }

}
