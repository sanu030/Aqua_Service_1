package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.MeterReadingModel;

/**
 * @author Varsha Jatiya
 *
 */
@Primary @Controller
@RequestMapping("/EditMeterReading.html")
public class EditMeterReadingController extends AbstractFormController<MeterReadingModel> {

    private static final Logger logger = LoggerFactory.getLogger(EditMeterReadingController.class);

    @Resource
    private IFileUploadService ifileUpload;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        ifileUpload.sessionCleanUpForFileUpload();
        final WtMeterReadingDetDTO dto = getModel().getEntityDTO();
        MeterReadingModel model = this.getModel();
        dto.setMeterType(MainetConstants.NewWaterServiceConstants.DUE_DATE_Meter);
        final UserSession session = UserSession.getCurrent();
        dto.setOrgid(session.getOrganisation().getOrgid());
        dto.setUserId(session.getEmployee().getEmpId());
        List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();
        List<FinYearDTO> financialYear = tbMrdataService.findFinYear();

        model.setWardLists(wardWiseLookup);
        model.setFinancialYrList(financialYear);
        LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
        model.setEmpLocation(loc.getLocNameEng());
        model.getEntityDTO().setWardZone1(loc.getLocId());

        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(loc.getLocId());
        model.setSupplyZoneList(wardWiseZone);
        return defaultMyResult();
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

    @RequestMapping(method = RequestMethod.POST, params = "getCcnDetails")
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

        List<LookUp> ccnList = tbMrdataService.findCcnNumberWithLatestMeterReading(model1.getEntityDTO());

        if (ccnList.equals(null) || ccnList.size() == 0) {
            getModel().addValidationError("No Water Connection Found");
        }

        getModel().setFindCCnByWrdsList(ccnList);
        nv = new ModelAndView("CcnNumberResultEdit", MainetConstants.FORM_NAME, model1);
        nv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());

        return nv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "getFamilyIndividualData")
    public @ResponseBody WtMeterReadingDetDTO getFamilyIndividualData(@RequestParam("csCcn") String csCcn,
            @RequestParam("csIdn") Long csIdn, final HttpServletRequest request) {
        bindModel(request);
        MeterReadingModel model1 = this.getModel();
        WtMeterReadingDetDTO dto = model1.getEntityDTO();
        dto.setCsCcn(csCcn);
        UserSession session = UserSession.getCurrent();
        dto.setOrgid(session.getOrganisation().getOrgid());

        List<WtMeterReadingDetDTO> result = tbMrdataService.findWaterMeterReadingRecords(dto, null, null, null,
                model1.getMrdDate());

        if (!result.isEmpty()) {
            model1.setEntityList(result);

            boolean billApproved = false;
            if (model1.getEntityListFamily().get(csIdn).getCsCcnStatus().matches("M[A-Z].*")
                    && PrefixConstants.billingRuleTelescopic.contains(result.get(0).getCsmrInfoDto().getBillingRule())) {
                TbWtCsmrInfoEntity water = newWaterConnectionService.fetchFamilyConnection(csCcn);
                List<Long> csidnList = new ArrayList<>(0);
                csidnList = fetchFamilyCCnList(water, csidnList);
				for (Long csId : csidnList) {
					WtMeterReadingDetDTO wtMeterReadingDto = model1.getEntityListFamily().get(csId);
					//SB and CP bill should approved so that rebate will get reflected to main or additional
					if (!csId.equals(csIdn) && !wtMeterReadingDto.getCsCcnStatus().matches("M[A-Z].*")
							&& !wtMeterReadingDto.getBillingFlag().equals("Y")) {
						billApproved = true;
					}
					// Main or additional if bill approved then edit will disabled
					//Condition Corrected to fix Defect85828
					if (!csId.equals(csIdn) && wtMeterReadingDto.getCsCcnStatus().matches("M[A-Z].*")
							&& wtMeterReadingDto.getBillingFlag().equals("Y") 
							&& PrefixConstants.billingRuleTelescopic.contains(wtMeterReadingDto.getCsmrInfoDto().getBillingRule())) {
						billApproved = true;
					}
					//If Bill is approved or completed, then edit will be disable defect73407
					//Condition Corrected to fix Defect85828
					if (csId.equals(csIdn) && wtMeterReadingDto.getBillingFlag().equals("Y")) { 
						billApproved = true;
					}
				}
			}
            if (model1.getEntityListFamily().get(csIdn).getWaterCharges() != null) {
                dto = result.get(0);
                dto.setWaterCharges(model1.getEntityListFamily().get(csIdn).getWaterCharges());
            } else {
                // dto.setWaterCharges(1d);
            }
            if (billApproved) {
                dto.setAuthMsg("Y"); // it will disabled the edit
            }

            // setting family map
            Map<Long, WtMeterReadingDetDTO> familyMap = new HashMap<>(0);
            familyMap.put(dto.getCmrCcnId(), dto);
            model1.setFamilyMap(familyMap);
        }
        return dto;
    }

    public List<Long> fetchFamilyCCnList(TbWtCsmrInfoEntity p, List<Long> csidn) {
        csidn.add(p.getCsIdn());
        p.getParentList().forEach(child -> {
            fetchFamilyCCnList(child, csidn);
        });
        return csidn;
    }

    @RequestMapping(method = RequestMethod.POST, params = "searchWaterRecords")
    public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final MeterReadingModel model = getModel();

        /*
         * boolean success = model.addCycleValidation(); if (!success) {
         * getModel().addValidationError(ApplicationSession.getInstance().getMessage( "wwater.previous.reading")); } else
         */
        /*
         * model.setEntityList(new ArrayList<>(0)); model.getEntityList().add(new WtMeterReadingDTO());
         */
        UserSession session = UserSession.getCurrent();
        model.setBills(new LinkedHashMap<>());
        model.setMrdDate(null);
        model.setEntityListFamily(new HashMap<>());
        model.setFamilyMap(new HashMap<>());
        model.setEntityList(null);
        model.setFamilyConnection(null);
        model.setFamilyConnectionList(new ArrayList<>(0));
        WtMeterReadingDetDTO wtMtrRdngDto = tbMrdataService.getMeterReadingDetailsOnEdit(model.getEntityDTO().getCsCcn(),
                session.getOrganisation().getOrgid(), session.getEmployee().getTbLocationMas().getLocId());
        if (wtMtrRdngDto != null) {
        	
            //Validation added to the approved bill cannot be edited defect73407
			if (!(wtMtrRdngDto.getBillingFlag().equals(MainetConstants.FlagY) && wtMtrRdngDto.getMeterType().equals(MainetConstants.FlagS))) {
				
            model.setEntityDTO(wtMtrRdngDto);

            model.setFreqPrefix(wtMtrRdngDto.getFrquency());
            List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(model.getFreqPrefix());

            List<LookUp> mrCycleList = new ArrayList<>(0);
            if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
                cycleFrequency.stream().filter(tr -> tr.getCycleId().equals(wtMtrRdngDto.getCycle())).forEach(cycle -> {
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

            final boolean validate = model.validateSearchCriteria();
            final boolean familyCcnValidation = tbMrdataService.meterReadingValidationforChildAndMainCcn(model.getEntityDTO());
            if (validate || familyCcnValidation) {
                final boolean result = model.getMeterReadingRecords();
                if (!result) {
                    getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
                }
            }
		} else {
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
		}
        } else {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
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
        // tbMrdataService.findmeterReadingForApproval(model.getEntityList(),
        // UserSession.getCurrent().getOrganisation());
        return new ModelAndView("MeterReadingViewDetail", "command", model);
    }

    @RequestMapping(params = "proceed", method = RequestMethod.POST)
    public ModelAndView confirmToProceed(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        MeterReadingModel model = this.getModel();
        model.getEntityListFamily().put(model.getEntityList().get(0).getCmrCcnId(), model.getEntityList().get(0));
        model.setIsUpdated(true);
        if (model.proceed(true)) {
            return new ModelAndView("MeterReadingView", MainetConstants.FORM_NAME, model);
        } else {
            return customDefaultMyResult("EditMeterReading");
        }

    }

    /*
     * @RequestMapping(method = RequestMethod.POST, params = "MeterReadingViewEdit") public ModelAndView editMeterDetails(final
     * HttpServletRequest httpServletRequest,
     * @RequestParam(value = "id", required = false) final Long meterMasId) { bindModel(httpServletRequest); final
     * MeterReadingModel model = getModel(); return new ModelAndView("MeterReadingEdit", "command", model); }
     */

    // not in use
    @RequestMapping(method = RequestMethod.POST, params = "proceedFamilyCalculation")
    public @ResponseBody WtMeterReadingDetDTO proceedFamilyCalculation(@RequestParam("csIdn") Long csIdn,
            @RequestParam("mtrStatus") Long mtrStatus, @RequestParam("reading") Long reading,
            @RequestParam("readingDate") Date readingDate,@RequestParam("c01Flag") String c01Flag,
            final HttpServletRequest request)
            throws CloneNotSupportedException {
        bindModel(request);
        final MeterReadingModel model = getModel();
        WtMeterReadingDetDTO readingDto = model.getFamilyMap().get(csIdn);
        readingDto.setMtrRead(reading);
        readingDto.setCpdMetStatus(mtrStatus);
        readingDto.setC01Flag(c01Flag);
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
            if (model.getEntityDTO().getCsCcnStatus() != null)
                readingDto.setCsCcnStatus(model.getEntityDTO().getCsCcnStatus());
            model.getEntityList().add(readingDto);

            if (model.proceed(true)) {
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
            final HttpServletRequest request) {
        final MeterReadingModel model = getModel();
        WtMeterReadingDetDTO readingSave = getModel().getEntityListFamily().get(csIdn);
        model.setEntityList(new ArrayList<>(0));
        model.getEntityList().add(readingSave);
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
        return new ModelAndView("CcnNumberResultEdit", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(method = RequestMethod.POST, params = "MeterReadingHome")
    public ModelAndView editMeterDetailsAfterSave(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final MeterReadingModel model = getModel();
        model.setEntityList(new ArrayList<>());
        return new ModelAndView("MeterReadingAfterEdit", "command", model);
    }

}
