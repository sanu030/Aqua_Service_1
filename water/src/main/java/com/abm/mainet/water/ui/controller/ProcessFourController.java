package com.abm.mainet.water.ui.controller;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.datamodel.AquaProcessCalculation;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.repository.WaterRateChangeMasterRepository;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Controller
@RequestMapping("/ProcessFour.html")
public class ProcessFourController extends AbstractFormController<ProcessOneModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Resource
    private IFileUploadService fileUpload;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private BRMSCommonService brmsCommonService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Resource
    private WaterRateChangeMasterRepository waterRateChangeMasterRepository;

    @Resource
    private IWorkflowActionService iWorkflowActionService;
    
    @Autowired
    private IEmployeeService iEmployeeService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private TbMrdataService tbMrdataService;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("ProcessFourBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView processFour(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();
        model.setProcessFourList(new ArrayList<>(0));
        model.setProcessFourMap(new HashMap<>(0));
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setApmApplicationId(applicationId);
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId, org.getOrgid()));
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setSlumOrNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        model.setServiceId(Long.valueOf(taskId));
        model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        if (model.getApplicationType().equals(MainetConstants.FlagC)) {
            Double area = processOneService.fechTotalBuiltUpArea(applicationId.toString(), org.getOrgid());
            if (area != null) {
                model.setBuildUpArea(area);
                String size = suggestSizeConstruction(area);
                model.setSuggestSizeConst(size);
            }
        }
        model.setTaxList(tax);
        model.setRefreshResBuildingNo(true);
        model.setRefreshComBuildingNo(true);
        model.setBuildingcount(0l);
        model.setProcessFourList(
                processOneService.getProcessFourData(applicationId.toString(), UserSession.getCurrent().getOrganisation()));
        if (model.getProcessFourList() == null || model.getProcessFourList().isEmpty()) {
            model.setProcessFourDTO(new ProcessFourDTO());
            model.getProcessFourDTO().setFraudulentwater(MainetConstants.FlagN);
            model.getProcessFourDTO().setMisusewater(MainetConstants.FlagN);
        } else {
            AtomicLong count = new AtomicLong(0);
            model.getProcessFourList().forEach(processFourDTO -> {
                model.getProcessFourMap().put(count.get(), processFourDTO);
                count.getAndIncrement();
            });
            model.setProcessFourDTO(model.getProcessFourMap().get(model.getBuildingcount()));
        }
        model.setProcessLevel(MainetConstants.Common_Constant.NUMBER.FOUR);
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("ProcessFourBase");
        }
        return defaultResult();
    }

    /*
     * @RequestMapping(method = RequestMethod.POST, params = "showBuildingNos") public ModelAndView showBuildingNos( final
     * HttpServletRequest httpServletRequest, @RequestParam(value = "buildingNo") Long buildingNo,
     * @RequestParam(value = "type") String type) { bindModel(httpServletRequest); ProcessOneModel model = this.getModel();
     * ModelAndView mv = null; Organisation org = UserSession.getCurrent().getOrganisation(); if
     * (MainetConstants.FlagR.equals(type)) { model.setTotalResBuildingNo(
     * Long.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(buildingNo, org).getLookUpCode()));
     * model.setRefreshResBuildingNo(true); model.setRefreshComBuildingNo(false); mv = new
     * ModelAndView("ProcessFourResidentialReq", "command", model); } else if (MainetConstants.FlagC.equals(type)) {
     * model.setTotalComBuildingNo( Long.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(buildingNo,
     * org).getLookUpCode())); model.setRefreshComBuildingNo(true); model.setRefreshResBuildingNo(false); mv = new
     * ModelAndView("ProcessFourCommercialReq", "command", model); } mv.addObject(BindingResult.MODEL_KEY_PREFIX +
     * MainetConstants.FORM_NAME, getModel().getBindingResult()); return mv; }
     */

    @RequestMapping(method = RequestMethod.POST, params = "openNextPageDetail")
    public ModelAndView openNextPageDetail(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        UserSession session = UserSession.getCurrent();
        final ProcessOneModel model = getModel();
        ProcessFourDTO dto = model.getProcessFourDTO();
        if (model.validateProcessFour(MainetConstants.FlagN)) {       
        model.getProcessFourList().clear();
       // model.getProcessFourMap().put(model.getBuildingcount(), dto);
       /* model.getProcessFourMap().forEach((k, v) -> {
            model.getProcessFourList().add(v);
        });*/     
        model.getProcessFourList().add(dto);
        processOneService.saveProcessFourData(model.getCsmrInfo(), model.getProcessFourList(),
                model.getServiceId(), session.getOrganisation(), session.getEmployee().getEmpId(),
                session.getEmployee().getEmppiservername(), MainetConstants.WorkFlow.Decision.APPROVED); // Approved.. To save data in db (used already existing service)
        
        model.setProcessFourList(processOneService.getProcessFourData(model.getCsmrInfo().getApmApplicationId().toString(), UserSession.getCurrent().getOrganisation()));
        AtomicLong count = new AtomicLong(0);
        model.getProcessFourList().forEach(processFourDTO -> {
                model.getProcessFourMap().put(count.get(), processFourDTO);
                count.getAndIncrement();
            });             
         
		//creating blank pageto add new wing data
        model.setBuildingcount(model.getBuildingcount() + 1);
        ProcessFourDTO nextdto = model.getProcessFourMap().get(model.getBuildingcount());
        if (nextdto == null) {
            model.setProcessFourDTO(new ProcessFourDTO());
            model.getProcessFourDTO().setFraudulentwater(MainetConstants.FlagN);
            model.getProcessFourDTO().setMisusewater(MainetConstants.FlagN);
        } else {
            model.setProcessFourDTO(nextdto);
        }
        }
        ModelAndView mv = new ModelAndView("ProcessFour", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }
    
    @RequestMapping(method = RequestMethod.POST, params = "openPageDetail")
    public ModelAndView openPageDetail(@RequestParam(value = "wingNo") Long wingNo,final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        ProcessFourDTO nextdto = model.getProcessFourMap().get(wingNo);
        model.setProcessFourDTO(nextdto);  
        ModelAndView mv = new ModelAndView("ProcessFour", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveProcessFour")
    public ModelAndView saveProcessFour(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        UserSession session = UserSession.getCurrent();
        /*
         * ProcessFourDTO processfourDTO = model.getProcessFourDTO();
         * processfourDTO.setOrgid(session.getOrganisation().getOrgid());
         * processfourDTO.setEmpId(session.getEmployee().getEmpId());
         * processfourDTO.setMacAddress(session.getEmployee().getEmppiservername());
         */
        /* model.getCsmrInfo().setCsEsWaterReq(model.getTotalRequirement()); */
        Boolean Status = true; 
        if(model.validateCheckerAction()) {
        	Status=false;
        }
        if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
        if (model.validateProcessFour(MainetConstants.FlagY)) {
        	Status = false;
        	model.getProcessFourList().clear();
            model.getProcessFourMap().put(model.getBuildingcount(), model.getProcessFourDTO());
            model.getProcessFourMap().forEach((k, v) -> {
                model.getProcessFourList().add(v);
            });
         
            processOneService.saveProcessFourData(model.getCsmrInfo(), model.getProcessFourList(),
                    model.getServiceId(), session.getOrganisation(), session.getEmployee().getEmpId(),
                    session.getEmployee().getEmppiservername(), model.getWorkflowActionDto().getDecision());
            }else {
            	Status = true;
            }
        }
        if(Status) {
        	  ModelAndView mv = new ModelAndView("ProcessFour", "command", model);
              mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
              return mv;
        }
        	
		waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),
				model.getWorkflowActionDto(), model.getServiceId());
		model.setSuccessMessage("Process Four is " + model.getWorkflowActionDto().getDecision());
		return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
        

    }

    @RequestMapping(params = "getWaterRequirement", method = RequestMethod.POST)
    public @ResponseBody Map<String, Double> getWaterRequirement(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "type") String type,
            @RequestParam(value = "inputMap") String input, @RequestParam(value = "usage1") Long usage1,
            @RequestParam(value = "usage2") Long usage2) throws CloneNotSupportedException {
        String value = input;//input comes in key value as {NOF:1,NOH:3} and so on
        value = value.substring(1, value.length() - 1);
        String[] keyValuePairs = value.split(",");
        Map<String, Double> map = new HashMap<>();
        String totalPersons = "0";
        Double totalRequirement = 0d;
        Double totalLpd = 0d;
        Double domesticOHWT = 0d;        
        Double flushingOHWT = 0d;        
        Double domesticUGST = 0d;        
        Double flushingUGST = 0d;
        
        List<AquaProcessCalculation> calList = new ArrayList<>(0);
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
        Map<String, Double> result = new HashMap<>(0);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
            final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            processCalModel.setFactor1(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getDescLangFirst());
            processCalModel.setUsageSubtype1(CommonMasterUtility.getHierarchicalLookUp(usage1, org).getDescLangFirst());
            processCalModel.setUsageSubtype2(CommonMasterUtility.getHierarchicalLookUp(usage2, org).getDescLangFirst());
            processCalModel.setUsageSubtype3(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            processCalModel.setOrgId(org.getOrgid());
            processCalModel.setFactor2(type);
            for (String pair : keyValuePairs) {//setting key value pair in model for requirement calculation
                String[] entry = pair.split(":");
                AquaProcessCalculation newModel = (AquaProcessCalculation) processCalModel.clone();
                String[] entryCal = entry[1].trim().replace("\"", "").split("_");
                newModel.setBaseCal(Double.valueOf(entryCal[0].trim().replace("\"", "")));
                newModel.setInputLpd(Double.valueOf(entryCal[1].trim().replace("\"", "")));
                map.put(entry[0].trim().replace("\"", ""), newModel.getBaseCal());
                calList.add(newModel);
            }
            taxRequestDto.setDataModel(calList);
       
            final WSResponseDTO res = RestClient.callBRMS(taxRequestDto, ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
                Long count = 1L;
                for (Object rate : output) {
                    AquaProcessCalculation requirement = (AquaProcessCalculation) rate;
                    totalPersons += Math.round(requirement.getTotalPersons());
                    totalRequirement += requirement.getResult();
                    totalLpd += requirement.getTotalLpd();
                    domesticOHWT += requirement.getDomesticOHWT();  
                    flushingOHWT += requirement.getFlushingOHWT();     
                    domesticUGST += requirement.getDomesticUGST();
                    flushingUGST += requirement.getFlushingUGST();
                    result.put(count.toString(), requirement.getResult());
                    count++;
                }
            }
        }
        result.put("DOHWT", domesticOHWT);
        result.put("FOHWT", flushingOHWT);
        result.put("DUGST", domesticUGST);
        result.put("FUGST", flushingUGST);
        result.put(totalPersons, totalRequirement);
        if (model.getSlumOrNonSlum().equals(MainetConstants.FlagS)) {
            result.put("-100", totalLpd);// to avoid making extra BRMS calls setting LPD for slum at -ve index
        }
        return result;

    }

    @RequestMapping(params = "getStorage", method = RequestMethod.POST)
    public @ResponseBody Map<String, Double> getStorage(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "type") String type,
            @RequestParam(value = "persons") Long persons) {
        Map<String, Double> result = new HashMap<>(0);
        if ("Residential".equals(type)) {
            result.put("DST", 60d * persons);
            result.put("DOH", 93.75 * persons);
            result.put("FST", 30d * persons);
            result.put("FOH", 55d * persons);
        } else if ("Commercial".equals(type)) {
            result.put("DST", 10d * persons);
            result.put("DOH", 20d * persons);
            result.put("FST", 12.5d * persons);
            result.put("FOH", 25d * persons);
        }
        return result;

    }

    @RequestMapping(params = "calculateHf", method = RequestMethod.POST)
    public @ResponseBody Double calculateHf(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "pressure") double pressure,
            @RequestParam(value = "headLoss") double headLoss) {
        double num = ((pressure * 2.31) - headLoss) / 3.28;
        DecimalFormat df = new DecimalFormat("#.###");
        return (double) Double.valueOf(df.format(num));
    }

    @RequestMapping(params = "calculateDiameter", method = RequestMethod.POST)
    public @ResponseBody Map<String, String> calculateDiameter(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "hf") double hf,
            @RequestParam(value = "length") double length, @RequestParam(value = "waterReq") double waterReq,
            @RequestParam(value = "supplyHrs") double supplyHrs) {
        Map<String, String> result = new HashMap<>(0);
        double q = (waterReq / supplyHrs) / 3600;
        double diammeter = Math.pow(((1.22214 * Math.pow(10, 10) * Math.pow(q, 1.85) * length) / (Math.pow(100, 1.85) * hf)),
                1 / 4.87);
       
        DecimalFormat df = new DecimalFormat("#.##");
        df.setRoundingMode(RoundingMode.HALF_UP);
        result.put("Dia", df.format(diammeter));        
        Double SuggDiameter = diammeter; 
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        // List<DocumentDetailsVO> checkListList = new ArrayList<>();
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
            final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            processCalModel.setDiameter(diammeter);
            processCalModel.setFactor1(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getDescLangFirst());
            processCalModel.setOrgId(org.getOrgid());
            processCalModel.setUsageSubtype3(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            taxRequestDto.setDataModel(processCalModel);
            final WSResponseDTO res = RestClient.callBRMS(taxRequestDto, ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
                final AquaProcessCalculation outResult = (AquaProcessCalculation) output.get(0);
                result.put("SugSize", outResult.getSuggestedSize());
                if(outResult.getSuggestedSize().contains("*")) {
                	 String[] conSize = outResult.getSuggestedSize().split("[*]");
                	 SuggDiameter = Double.valueOf(conSize[0].toString());
                }
               
            }
        }else {
            result.put("SugSize", "error*error*error");
        }
        double dischargCapacity = Math.round((Math.pow(
                ((Math.pow(SuggDiameter, 4.87) * Math.pow(100, 1.85) * hf) / (1.22214 * Math.pow(10, 10) * length)), 1 / 1.85)
                * supplyHrs * 3600));
        result.put("DC", String.valueOf(dischargCapacity));       
        return result;
    }

    @RequestMapping(params = "calculateSecurityDeposit", method = RequestMethod.POST)
    public @ResponseBody Map<Double, Double> calculateSecurityDeposit(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "waterRequirement") double pressure,
            @RequestParam(value = "type") String usageType, @RequestParam(value = "dischargeCapacity") double dischargeCapacity,
            @RequestParam(value = "rule") Long rule) {
        Map<Double, Double> result = new HashMap<>(0);
        final WSRequestDTO requestDTO = new WSRequestDTO();
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        // List<DocumentDetailsVO> checkListList = new ArrayList<>();
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
            final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            processCalModel.setFactor1(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getDescLangFirst());
            processCalModel.setOrgId(org.getOrgid());
            processCalModel.setUsageSubtype3(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            processCalModel.setBillingStartDate(new Date().getTime());
            processCalModel.setBillingEndDate(new Date().getTime());
            processCalModel.setFactor2(usageType);
            processCalModel.setDischargeLitre(dischargeCapacity);
            processCalModel.setWaterRequirement(pressure);
            processCalModel
                    .setRule(CommonMasterUtility.getNonHierarchicalLookUpObject(rule, org).getDescLangFirst());
            if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
                model.getTaxList().forEach(taxes -> {
                    String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                            .getLookUpCode();
                    if (MainetConstants.NewWaterServiceConstants.DFPC.equals(taxNameCode)) {// condition only for fetching
                                                                                            // Security deposit charge Code Gl
                                                                                            // Code=340200101
                        processCalModel.setTaxCode(taxes.getTaxCode());
                    }
                });
            }
            taxRequestDto.setDataModel(processCalModel);
            final WSResponseDTO res = RestClient.callBRMS(taxRequestDto, ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
                final AquaProcessCalculation outResult = (AquaProcessCalculation) output.get(0);
                result.put(outResult.getRate(), outResult.getResult());
            }
        }
        return result;
    }

    @RequestMapping(params = "calculateLabourDeposit", method = RequestMethod.POST)
    public @ResponseBody Double calculateLabourDeposit(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "conSize") Long connectionSize) {
        double amount = 0;
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        // List<DocumentDetailsVO> checkListList = new ArrayList<>();
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
            final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            processCalModel.setFactor1(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getDescLangFirst());
            processCalModel.setUsageSubtype3(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            processCalModel.setOrgId(org.getOrgid());
            processCalModel.setUsageSubtype3(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            processCalModel
                    .setConnecionSize(CommonMasterUtility.getNonHierarchicalLookUpObject(connectionSize, org).getDescLangFirst());
            if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
                model.getTaxList().forEach(taxes -> {
                    String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                            .getLookUpCode();
                    if (MainetConstants.NewWaterServiceConstants.DFPC.equals(taxNameCode)) {
                        processCalModel.setTaxCode(taxes.getTaxCode());
                    }
                });
            }
            taxRequestDto.setDataModel(processCalModel);
            WSResponseDTO res = RestClient.callBRMS(taxRequestDto, ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
                final AquaProcessCalculation outResult = (AquaProcessCalculation) output.get(0);
                amount = outResult.getResult();
            }            
           
        }
        return amount;
    }
    
    @RequestMapping(params = "calculateCharges", method = RequestMethod.POST)
    public @ResponseBody Map<String, Double> calculateCharges(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "meterSize") Long meterSize,@RequestParam(value = "length") double length,@RequestParam(value = "ConnSize") Long ConnSize) throws CloneNotSupportedException {        
        Map<String, Double> result = new HashMap<>(0);
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);        
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
        	 List<AquaProcessCalculation> calList = new ArrayList<>(0);
            final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
            final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            processCalModel.setFactor1(CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getDescLangFirst());
            processCalModel.setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            processCalModel.setOrgId(org.getOrgid());
            processCalModel.setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            processCalModel.setConnecionSize(ConnSize.toString());
            processCalModel.setFactor2("MMC");
            processCalModel.setBaseCal(length);
            if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
                model.getTaxList().forEach(taxes -> {
                    String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                            .getLookUpCode();
                    if (MainetConstants.NewWaterServiceConstants.DFPC.equals(taxNameCode)) {
                        processCalModel.setTaxCode(taxes.getTaxCode());
                    }
                });
            }
            calList.add(processCalModel);
            
     /*       taxRequestDto.setDataModel(processCalModel);
            WSResponseDTO res = RestClient.callBRMS(taxRequestDto, ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
                final AquaProcessCalculation outResult = (AquaProcessCalculation) output.get(0);
                result.put("MMC", outResult.getResult());
            }  */  
            AquaProcessCalculation newModel = (AquaProcessCalculation) processCalModel.clone();
            newModel.setConnecionSize(CommonMasterUtility.getNonHierarchicalLookUpObject(meterSize, org).getDescLangFirst());
            newModel.setFactor2("MFC");
            calList.add(newModel);
            
            if(model.getApplicationType().equals(MainetConstants.FlagR)) {
            	AquaProcessCalculation newModel1 = (AquaProcessCalculation) processCalModel.clone();
            	newModel1.setDiameter(ConnSize);
            	//newModel1.setConnecionSize(CommonMasterUtility.getNonHierarchicalLookUpObject(meterSize, org).getDescLangFirst());//Enhancement #107898
            	newModel1.setConnecionSize(ConnSize.toString());//Enhancement #125896
            	newModel1.setFactor2("SD");
                calList.add(newModel1);
            }
            taxRequestDto.setDataModel(calList);
			final WSResponseDTO res = RestClient.callBRMS(taxRequestDto, ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
			if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
				final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
				for (Object rate : output) {
					final AquaProcessCalculation outResult = (AquaProcessCalculation) rate;
					if (outResult.getFactor2().equals("MFC")) {
						result.put("MFC", outResult.getResult());
					} else if (outResult.getFactor2().equals("MMC")) {
						result.put("MMC", outResult.getResult());
					} else if (outResult.getFactor2().equals("SD")) {
						result.put("SD", outResult.getResult());
					}
				}
			}
		}
        return result;
    }

    @RequestMapping(params = "calculateConstructionConSize", method = RequestMethod.POST)
    public @ResponseBody String calculateConstructionConSize(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "area") double area) {
        return suggestSizeConstruction(area);
    }

    private String suggestSizeConstruction(double area) {
        String size = null;
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        // List<DocumentDetailsVO> checkListList = new ArrayList<>();
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
            final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            processCalModel.setFactor1(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getDescLangFirst());
            processCalModel.setUsageSubtype3(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            processCalModel.setOrgId(org.getOrgid());
            processCalModel.setArea(area);
            taxRequestDto.setDataModel(processCalModel);
            final WSResponseDTO res = RestClient.callBRMS(taxRequestDto, ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
                final AquaProcessCalculation outResult = (AquaProcessCalculation) output.get(0);
                size = outResult.getSuggestedSize();
            }
        }
        return size;
    }

    @RequestMapping(params = "calculateMisuseFraudCharge", method = RequestMethod.POST)
    public @ResponseBody Map<Double, Double> calculateMisuseCharge(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "fromDate") String fromDates,
            @RequestParam(value = "toDate") String toDates, @RequestParam(value = "dischargeCapacity") double dischargeCapacity,@RequestParam(value = "rate") double fRate,
            @RequestParam(value = "chargeFor") String chargeFor, @RequestParam(value = "NoOfDisc") Long NoOfDisc)
            throws CloneNotSupportedException {
        final ProcessOneModel model = getModel();
        Map<Double, Double> result = new HashMap<>(0);

        if (fromDates != null && !fromDates.isEmpty() && toDates != null && !toDates.isEmpty()) {
            Organisation org = UserSession.getCurrent().getOrganisation();
            List<AquaProcessCalculation> calList = new ArrayList<>(0);
            final WSRequestDTO requestDTO = new WSRequestDTO();
            requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
            Date fromDate = UtilityService.convertStringDateToDateFormat(fromDates);
            Date toDate = UtilityService.convertStringDateToDateFormat(toDates);

            WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
                final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
                final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
                final WSRequestDTO taxRequestDto = new WSRequestDTO();
                processCalModel.setFactor1(CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getDescLangFirst());
                processCalModel.setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
                processCalModel.setOrgId(org.getOrgid());
                processCalModel.setRate(fRate);
                processCalModel.setMf(NoOfDisc);
                processCalModel.setFactor2(chargeFor);
                
                if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
                    model.getTaxList().forEach(taxes -> {
                        String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                                .getLookUpCode();
                        if (chargeFor.equals(taxNameCode)) { // 'FDC--for fraudulent and 'MUS'--for misuse charge
                            processCalModel.setTaxCode(taxes.getTaxCode());
                        }
                    });
                }
                ZoneId zoneId = ZoneId.systemDefault();

                LocalDate selfromDate = fromDate.toInstant().atZone(zoneId).toLocalDate();
                LocalDate seltoDate = toDate.toInstant().atZone(zoneId).toLocalDate();
                long totaldays = ChronoUnit.DAYS.between(selfromDate, seltoDate) + 1;
                double consumption = dischargeCapacity / totaldays;

                
                
                Date tempFromDate = null;
                Date temptoDate = null;
/* if rate change in specific period then makes 2 or more models or BRMS call */
                List<Date> rateChange = waterRateChangeMasterRepository.findFarudOrMisuseRateChange(chargeFor, org.getOrgid(),
                        fromDate, toDate);
                List<Date> dates = new ArrayList<>(0);
           /*     Date rateChngDate = UtilityService.convertStringDateToDateFormat("31/03/2015");
				LocalDate rateChangeDate = (rateChngDate).toInstant()
						.atZone(zoneId).toLocalDate();

				if (rateChangeDate.isAfter(selfromDate) && rateChangeDate.isBefore(seltoDate)) {
					dates.add(rateChngDate);
				}               
                */
                dates.add(fromDate);
                dates.add(toDate);
                Long days = null;
                if (rateChange != null && !rateChange.isEmpty()) {
                    for (Date rateDate : rateChange) {
                        dates.add(rateDate);
                    }
                }
                int count = 0;
                Collections.sort(dates);
                for (Date rateDate : dates) {
                    if (count > 0) {
                        AquaProcessCalculation newModel = (AquaProcessCalculation) processCalModel.clone();
                        LocalDate billingstart = tempFromDate.toInstant().atZone(zoneId).toLocalDate();
                        LocalDate billingEnd = rateDate.toInstant().atZone(zoneId).toLocalDate();
                        newModel.setBillingStartDate(tempFromDate.getTime());
                        newModel.setBillingEndDate(rateDate.getTime());
                        temptoDate = rateDate;
                        days = ChronoUnit.DAYS.between(billingstart, billingEnd)+1;//FromDate & toDate will be inclusive
                        newModel.setNoOfDays(days);
                        newModel.setDischargeLitre(days * consumption);
                        Calendar cal = Calendar.getInstance();
                        cal.setTime(temptoDate);
                        cal.add(Calendar.DATE, 1);
                        tempFromDate = cal.getTime();
                        calList.add(newModel);
                    } else {
                        tempFromDate = rateDate;
                    }
                    count++;
                }

                taxRequestDto.setDataModel(calList);
                final WSResponseDTO res = RestClient.callBRMS(taxRequestDto,
                        ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
                if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                    final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
                    output.forEach(rate -> {
                        AquaProcessCalculation charge = (AquaProcessCalculation) rate;
                        result.put(charge.getDischargeLitre(), (double) Math.round(charge.getResult()));
                    });
                }
            }
        }
        return result;
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachWaterConnectionData")
    public @ResponseBody TbKLinkCcnDTO searchWaterBillRecords(
            final HttpServletRequest httpServletRequest, @RequestParam("conNumber") String connectionNo) {
        bindModel(httpServletRequest);
        TbKLinkCcnDTO result = waterService.fetchConnectionDetails(connectionNo, UserSession.getCurrent().getOrganisation());
        return result;
    }
    
    @RequestMapping(method = RequestMethod.POST, params = "processOneView")
    public ModelAndView processOneView(final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        model.setProcessOneDTO(processOneService.getProcessOneData(String.valueOf(model.getApmApplicationId())));
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(model.getCsmrInfo().getLocId());
        model.setProcessTwoMasDTO(processOneService.getProcessTwoMasDto(String.valueOf(model.getApmApplicationId())));
        model.setProcessTwoDetDTO(processOneService.getProcessTwoDetDto(String.valueOf(model.getApmApplicationId())));
        model.setSupplyZoneList(wardWiseZone);
        model.setLinkDetails(waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), UserSession.getCurrent().getOrganisation()));
       
        model.setProcessOneDTO(processOneService.getProcessOneData(String.valueOf(model.getApmApplicationId())));
        if(model.getProcessOneDTO().getCreatedBy() != null) {        	
        	Employee emp = iEmployeeService.findEmployeeById(model.getProcessOneDTO().getCreatedBy());
            model.setInspectby(emp.getFullName());
            model.setInspectDesg(emp.getDesignation().getDsgshortname());        	
        }
       /* List<WorkflowTaskActionWithDocs> workflowAction = iWorkflowActionService.getWorkflowActionLogByApplicationId(
                String.valueOf(model.getApmApplicationId()),(short) UserSession.getCurrent().getLanguageId());
        if (workflowAction != null && !workflowAction.isEmpty()) {
            WorkflowTaskActionWithDocs link = workflowAction.get(workflowAction.size() - 1);
            Employee emp = iEmployeeService.findEmployeeById(link.getEmpId());
            model.setInspectby(emp.getEmpname());
            model.setInspectDate(UtilityService.convertDateToDDMMYYYY(link.getCreatedDate()));
            model.setInspectDesg(emp.getDesignation().getDsgname());
            model.setRemark(link.getComments());
        }*/
        model.setViewMode(MainetConstants.FlagY);

        return new ModelAndView("processOneView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processThreeView")
    public ModelAndView processThreeView(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        String idnNO = String.valueOf(model.getApmApplicationId());
        model.setBlockPeriodDTO(processOneService.getBlockPeriod(idnNO));
        model.setEligibilityDTO(processOneService.getEligibilityDTO(idnNO));
        model.setEscDTO(processOneService.getEscDTO(idnNO));
        model.setEscEwcDTO(processOneService.getEscEwcDTO(idnNO));
        model.setOccupancy(processOneService.getOccupancy(idnNO));
        model.setProRataDTO(processOneService.getProRataDTO(idnNO));
        model.setTotalAreaDTO(processOneService.getTotalAreaDTO(idnNO));
        if (model.getEscDTO() != null && !model.getEscDTO().isEmpty()) {
            model.setEscOrEwc("ESC");
        } else if (model.getEscEwcDTO() != null && !model.getEscEwcDTO().isEmpty()) {
            model.setEscOrEwc("EWC");
        }
        if (model.getProRataDTO() != null && !model.getProRataDTO().isEmpty()) {
            model.setWhetherDPRoad(MainetConstants.FlagY);
        } else {
            model.setWhetherDPRoad(MainetConstants.FlagN);
        }
        model.setViewMode(MainetConstants.FlagY);
        return new ModelAndView("processThreeView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processFourView")
    public ModelAndView processFourView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        ProcessOneModel model = this.getModel();
        model.setEscOrEwc(MainetConstants.NewWaterServiceConstants.ESC);
        model.setWhetherDPRoad(MainetConstants.FlagN);
        model.getWorkflowActionDto().getTaskId();
        model.getWorkflowActionDto().getApplicationId();
        processFour(model.getWorkflowActionDto().getApplicationId(), model.getServiceId().toString(), model.getWorkflowActionDto().getTaskId(), null, httpServletRequest);
        model.setViewMode(MainetConstants.FlagN);
        return new ModelAndView("ProcessFour", "command", model);
    }

 
    @RequestMapping(method = { RequestMethod.POST }, params = "getSubCategory")
    public @ResponseBody List<LookUp> gettaxSubCategoryList(@RequestParam("subCategory") long subCategory, final HttpServletRequest httpServletRequest) {
        List<LookUp> lookuplist1 = new ArrayList<>();
        CommonMasterUtility.getChildLookUpsFromParentId(subCategory).forEach(tr -> {
                    lookuplist1.add(tr);                
        });
        return lookuplist1;
    }
    
    @RequestMapping(params = "calculateMisuseFraudChargeAmount", method = RequestMethod.POST)
    public @ResponseBody double calculateMisuseChargeAsPerRate(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "fromDate") String fromDates,
            @RequestParam(value = "toDate") String toDates, @RequestParam(value = "dischargeCapacity") double dischargeCapacity,
            @RequestParam(value = "chargeFor") String chargeFor,@RequestParam(value = "rate") double rate)
            throws FrameworkException {
        double result = 0d;

        if (fromDates != null && !fromDates.isEmpty() && toDates != null && !toDates.isEmpty()) {            
            Date fromDate = UtilityService.convertStringDateToDateFormat(fromDates);
            Date toDate = UtilityService.convertStringDateToDateFormat(toDates);

                ZoneId zoneId = ZoneId.systemDefault();

                LocalDate selfromDate = fromDate.toInstant().atZone(zoneId).toLocalDate();
                LocalDate seltoDate = toDate.toInstant().atZone(zoneId).toLocalDate();
                long totaldays = ChronoUnit.DAYS.between(selfromDate, seltoDate)+ 1;
                
                result = Math.round((dischargeCapacity * rate * totaldays)/1000);
        }
        return result;
    }


}
