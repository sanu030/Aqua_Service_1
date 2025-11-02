package com.abm.mainet.water.ui.controller;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.datamodel.AquaProcessCalculation;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.datamodel.WaterTaxCalculation;
import com.abm.mainet.water.dto.NoDuesChargesDTO;
import com.abm.mainet.water.dto.NoDuesCutOffDTO;
import com.abm.mainet.water.dto.NoDuesHcBillingDTO;
import com.abm.mainet.water.dto.NoDuesPlanDetails;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.repository.WaterRateChangeMasterRepository;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping("/NoDuesChargesCalculator.html")
public class NoDuesChargesCalculatorController extends AbstractFormController<NoDuesFormModel> {

    @Autowired
    private WaterCommonService waterCommonService;

    @Autowired
    private NoDuesService noDueService;

    @Autowired

    private ServiceMasterService serviceMasterService;

    @Autowired
    private IFileUploadService fileUpload;

    @Autowired
    private WaterRateChangeMasterRepository waterRateChangeMasterRepository;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private BRMSCommonService brmsCommonService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private IReceiptEntryService iReceiptEntryService;

    @Autowired
    private TbWtBillMasService tbWtBillMasService;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("NoDuesChargesCalculatorBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView uploadSiteMap(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        Organisation org = new Organisation();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        org.setOrgid(orgId);
        fileUpload.sessionCleanUpForFileUpload();
        NoDuesFormModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setApmApplicationId(applicationId);

        model.setEscDTO(processOneService.getEscDTO(applicationId.toString()));
        model.setEscEwcDTO(processOneService.getEscEwcDTO(applicationId.toString()));
        
        setApplicantData(applicationId, orgId, model);

        model.setBlockPeriodDTO(processOneService.getBlockPeriod(applicationId.toString()));

       
        model.setTotalEscEwcDTO(processOneService.getEscEwcTotalAreaDTO(applicationId.toString()));
        model.setProRataDTO(processOneService.getProRataDTO(applicationId.toString()));

        if (model.getProRataDTO() != null && !model.getProRataDTO().isEmpty()) {
            model.setWhetherDPRoad(MainetConstants.FlagY);
        } else {
            model.setWhetherDPRoad(MainetConstants.FlagN);
        }

        model.setTotalAreaDTO(processOneService.getTotalAreaDTO(applicationId.toString()));

        
        model.setProcessFourDTO(noDueService.fetchMisuseAndFraudlentData(applicationId.toString()));
        
   /*     model.setCutOffDetailsDTO(new NoDuesCutOffDTO());
        model.getCutOffDetailsDTO().setMeterCutOffDetails(new ArrayList<>(0));
        model.getCutOffDetailsDTO().setUnMeterCutOffDetails(new ArrayList<>(0));
        model.getCutOffDetailsDTO().setOtherCharges(new NoDuesConnCutOffDetailsDTO());*/
        model.getNoDuesDto().setApplicationId(applicationId);
        
        NoDuesCutOffDTO meterCharges = noDueService.fetchAllMeterCharges(applicationId);
        model.setCutOffDetailsDTO(meterCharges);

        NoDuesHcBillingDTO priorCharges = noDueService.fetchPriorOutstanding(applicationId);
        model.setHcBillingDTO(priorCharges);

        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);
        getAllRemarksFromWorkFlow(applicationId);
        getAllRemarksFromWorkFlowForFpLetter(applicationId);  
        model.setTaskUrl("NoDuesChargesCalculator.html");
        if(MainetConstants.Designation_Code.JEWW.equals(UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname())) {
            model.setViewMode(MainetConstants.FlagN);
        }else {
            model.setViewMode(MainetConstants.FlagY);
        }  
        model.setProcessLevelVisible("NoDuesChargesCalculator");
        if (flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("NoDuesChargesCalculatorBase");
        }
        return defaultResult();
    }
    
    public void getAllRemarksFromWorkFlow(Long applicationId) {
        List<Object[]> remarks = waterCommonService.getAllCommentsFromWorkFlowByApplicationNo(applicationId);
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (!data[0].toString().equals(MainetConstants.WorkFlow.Decision.PENDING)) {
                    this.getModel().getRemarkList().add(data[1].toString());
                    this.getModel().getDesgnNameList().add(data[2].toString());
                }
            }
        }
    }
    
    public void getAllRemarksFromWorkFlowForFpLetter(Long applicationId) {
        List<Object[]> remarks = waterCommonService.getAllCommentsFromWorkFlowByRefNo(applicationId.toString());
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (!data[0].toString().equals(MainetConstants.WorkFlow.Decision.PENDING)) {
                    this.getModel().getRemarkList2().add(data[1].toString());
                    this.getModel().getDesgnNameList2().add(data[2].toString());
                }
            }
        }
    }

    private void setApplicantData(final Long applicationId, Long orgId, NoDuesFormModel model) {
        NoDuesRequestDTO reqDto = noDueService.getNoDuesDetailsByApplicationId(applicationId.toString(), orgId);
        model.setNoDuesDto(reqDto);

        reqDto.getPlanDetails().forEach(tr -> {
            if (tr.getFlag().equals("MAIN")) {
                model.setMainDto(tr);
            } else if (tr.getFlag().equals("EWCR")) {
                model.getResPlanDetails().add(tr);
                model.setEscOrEwc("EWC");
            } else if (tr.getFlag().equals("EWCNR")) {
                model.getNonResPlanDetails().add(tr);
                model.setEscOrEwc("EWC");
            } else if (tr.getFlag().equals("ESC")) {
                model.getEscPlanDetails().add(tr);
                model.setEscOrEwc("ESC");
            }
        });

        reqDto.getConnDetails().forEach(tr -> {
            if (tr.getFlag().equals("METERED")) {
                model.getMeteredConnDetails().add(tr);
            } else if (tr.getFlag().equals("UNMETERED")) {
                model.getUnMeteredConnDetails().add(tr);

            }
        });
        
        if("EWC".equals(model.getEscOrEwc()) && model.getEscEwcDTO().isEmpty()){
            int count=0;
            List<ProcessThreeESCEWCAreaDTO> escEwcDTOList = new ArrayList<>();
            ProcessThreeESCEWCAreaDTO escEwcDTO = null;
            if(!model.getResPlanDetails().isEmpty() && !model.getNonResPlanDetails().isEmpty()) {
                for(NoDuesPlanDetails resDto :model.getResPlanDetails()) {
                    if(model.getNonResPlanDetails().size()>count) {                        
                        escEwcDTO = new ProcessThreeESCEWCAreaDTO();
                        escEwcDTO.setDescOfPlan(resDto.getDescOfPlan());
                        escEwcDTO.setDateOfApprv(resDto.getPlanDate());
                        escEwcDTO.setResBuaArea(resDto.getTotalBuaArea());
                        escEwcDTO.setResBasementArea(resDto.getTotalBasementArea());
                        escEwcDTO.setResCoveredArea(resDto.getTotalCoverArea());
                        
                        escEwcDTO.setComBuaArea(model.getNonResPlanDetails().get(count).getTotalBuaArea());
                        escEwcDTO.setComBasementArea(model.getNonResPlanDetails().get(count).getTotalBasementArea());
                        escEwcDTO.setComCoveredArea(model.getNonResPlanDetails().get(count).getTotalCoverArea());
                        escEwcDTOList.add(escEwcDTO);
                        count++;
                    }
                }
                model.setEscEwcDTO(escEwcDTOList);
            }            
        }else if("ESC".equals(model.getEscOrEwc()) && model.getEscDTO().isEmpty()){
            List<ProcessThreeESCEligibleAreaDTO> escDTOList = new ArrayList<>();
            ProcessThreeESCEligibleAreaDTO escDTO = null;
            if(!model.getEscPlanDetails().isEmpty()) {
                for(NoDuesPlanDetails resDto :model.getEscPlanDetails()) {                       
                        escDTO = new ProcessThreeESCEligibleAreaDTO();
                        escDTO.setDescOfPlan(resDto.getDescOfPlan());
                        escDTO.setDateOfApprv(resDto.getPlanDate());
                        escDTO.setBuaArea(resDto.getTotalBuaArea());
                        escDTO.setBasementArea(resDto.getTotalBasementArea());
                        escDTO.setCoveredArea(resDto.getTotalCoverArea());
                        escDTOList.add(escDTO);                    
                }
                model.setEscDTO(escDTOList);
            }            
        }
        
        model.setApplicantDetailDto(reqDto.getApplicantDetailDto());

        String fullAddress = replaceNull(model.getApplicantDetailDto().getApmPostalAddress1()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress2()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress3()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress4());

        model.setSiteAddress(fullAddress);
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
                UserSession.getCurrent().getOrganisation().getOrgid())));
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @RequestMapping(params = "getBaseRate", method = RequestMethod.POST)
    public @ResponseBody Map<String, Double> getBaseRate(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "approvalDate") Date approvalDate,
            final @RequestParam(value = "EscOrEwc") String escOrEwc, @RequestParam(value = "totalArea") double totalArea,
            @RequestParam(value = "id", required = false) String connType)
            throws CloneNotSupportedException {

        Map<String, Double> charges = new HashMap<>(0);
        Map<Long, String> taxMap = new HashMap<>(0);
        NoDuesFormModel model = this.getModel();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        Organisation org = UserSession.getCurrent().getOrganisation();
        requestDTO.setModelName("WATERRATEMASTER_AQUA|WATERTAXCALCULATION_AQUA");
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class, 0);
            final WaterRateMaster waterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
            List<Object> waterTax = RestClient.castResponse(response, WaterTaxCalculation.class, 1);
            WaterTaxCalculation waterTaxCalculation = (WaterTaxCalculation) waterTax.get(0);

            Map<Long, List<WaterRateMaster>> waterRateMap = new LinkedHashMap<>(0);
            Map<Long, List<WaterTaxCalculation>> taxCalculationMap = new LinkedHashMap<>(0);
            List<TbTaxMas> taxApplicable = new ArrayList<>(0);
            if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
                model.getTaxList().forEach(taxes -> {
                    String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                            .getLookUpCode();
                    if (MainetConstants.NewWaterServiceConstants.ESC.equals(escOrEwc) && taxNameCode.equals(escOrEwc)) {
                        taxApplicable.add(taxes);
                    } else if (MainetConstants.NewWaterServiceConstants.PRO.equals(escOrEwc) && taxNameCode.equals(escOrEwc)) {
                        taxApplicable.add(taxes);
                    } else if (MainetConstants.NewWaterServiceConstants.EWC.equals(escOrEwc)
                            && (taxNameCode.equals(MainetConstants.NewWaterServiceConstants.ESC)
                                    || taxNameCode.equals(MainetConstants.NewWaterServiceConstants.EWC))) {
                        taxApplicable.add(taxes);
                    }
                    taxMap.put(taxes.getTaxId(), taxNameCode);
                });
            }
            final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                    PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA,
                    org);
            waterRateMaster.setFactor2(escOrEwc);
            waterTaxCalculation.setFactor2(escOrEwc);
            if (connType != null) {
                if (connType.equals(MainetConstants.Water.RES)) {
                    waterRateMaster.setFactor1(MainetConstants.Water.RESIDENCIAL_CODE);
                } else {
                    waterRateMaster.setFactor1(MainetConstants.Water.COMMERCIAL_CODE);
                }
            }
            waterRateMaster.setOrgId(org.getOrgid());
            waterRateMaster.setServiceCode(MainetConstants.NewWaterServiceConstants.WNC);
            waterRateMaster.setChargeApplicableAt(chargeApplicableAt.getDescLangFirst());
            if (MainetConstants.NewWaterServiceConstants.PRO.equals(escOrEwc)) {
                waterRateMaster.setBillingStartDate(new Date().getTime());
                waterRateMaster.setBillingEndDate(new Date().getTime());
            } else {
                waterRateMaster.setBillingStartDate(approvalDate.getTime());
                waterRateMaster.setBillingEndDate(approvalDate.getTime());
            }
            waterRateMaster.setDeptCode(MainetConstants.WATER_DEPT);
            waterTaxCalculation.setOrgId(org.getOrgid());
            waterTaxCalculation.setSlopeFactor(totalArea);

            for (TbTaxMas taxMas : taxApplicable) {
                final List<WaterRateMaster> requiredRate = new ArrayList<>();
                final List<WaterTaxCalculation> requiredCalculation = new ArrayList<>();
                WaterRateMaster rate = (WaterRateMaster) waterRateMaster.clone();
                WaterTaxCalculation taxCal = (WaterTaxCalculation) waterTaxCalculation.clone();
                taxCal.setTaxCategory(CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory1(), org)
                        .getLookUpCode());
                rate.setTaxCode(taxMas.getTaxCode());
                taxCal.setTaxCode(taxMas.getTaxCode());
                requiredRate.add(rate);
                requiredCalculation.add(taxCal);
                waterRateMap.put(taxMas.getTaxId(), requiredRate);
                taxCalculationMap.put(taxMas.getTaxId(), requiredCalculation);
            }

            Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);
            waterRates.forEach((taxId, rateList) -> {
                rateList.forEach(rates -> {
                    WaterTaxCalculation cal = taxCalculationMap.get(taxId).get(0);
                    cal.setBaseRate(rates.getFlatRate());
                });
            });
            Map<Long, List<WaterTaxCalculation>> taxCalculation = tbWtBillMasService.calculateTaxCalBRMS(taxCalculationMap);
            taxCalculation.forEach((taxId, taxCalculationList) -> {
                taxCalculationList.forEach(taxAmount -> {
                    if (taxMap.get(taxId).equals("PRO")) {
                        charges.put(taxMap.get(taxId) + MainetConstants.operator.COMA + String.valueOf(taxAmount.getBaseRate()),
                                Double.valueOf(Math.round(taxAmount.getTax() * 0.25)));// base Rate Display
                    } else {
                        charges.put(taxMap.get(taxId) + MainetConstants.operator.COMA + String.valueOf(taxAmount.getBaseRate()),
                                Double.valueOf(Math.round(taxAmount.getTax())));// base Rate Display
                    }

                });
            });
        }
        return charges;
    }

    @RequestMapping(params = "fetchReceiptData", method = RequestMethod.POST)
    public @ResponseBody Object[] fetchReceiptData(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo) {
        return iReceiptEntryService.fetchReceiptDataByReceiptNo(receiptNo);
    }

    @RequestMapping(params = "fetchReceiptDataTaxWise", method = RequestMethod.POST)
    public @ResponseBody List<Object[]> fetchReceiptDataTaxWise(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo,
            @RequestParam(value = "type") String type) {
        List<String> taxIds = new ArrayList<>();
        String taxId = "";
        if (type.equals("esc")) {
            taxId = MainetConstants.Water.ESC_TAXIDS;
        } else if (type.equals("ewc")) {
            taxId = MainetConstants.Water.EWC_TAXIDS;
        } else {
            taxId = MainetConstants.Water.PRO_TAXIDS;
        }
        String[] taxArray = taxId.split(MainetConstants.operator.COMA);
        taxIds = Arrays.asList(taxArray);
        return iReceiptEntryService.fetchReceiptDataByReceiptNoandTaxIds(receiptNo, taxIds);
    }

    @RequestMapping(params = "deletedESC", method = RequestMethod.POST)
    public @ResponseBody void deletedESC(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
        this.getModel().bind(httpServletRequest);
        ProcessThreeESCEligibleAreaDTO detDto = this.getModel().getEscDTO()
                .get(deletedRowCount);
        if (detDto != null) {
            detDto.setIsDeleted(MainetConstants.Y_FLAG);
        }
    }

    @RequestMapping(params = "deletedEWC", method = RequestMethod.POST)
    public @ResponseBody void deletedEWC(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
        this.getModel().bind(httpServletRequest);
        ProcessThreeESCEWCAreaDTO detDto = this.getModel().getEscEwcDTO()
                .get(deletedRowCount);
        if (detDto != null) {
            detDto.setIsDeleted(MainetConstants.Y_FLAG);
        }
    }

    @RequestMapping(params = "getRateForCcnDiameter", method = RequestMethod.POST)
    public @ResponseBody Map<Double, Double> getRateForCcnDiameter(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "noOfMonths") Long noOfMonths,
            @RequestParam(value = "diameter") Long conDiameter)
            throws CloneNotSupportedException {
        Map<Double, Double> charges = new HashMap<>(0);
        NoDuesFormModel model = this.getModel();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        Organisation org = UserSession.getCurrent().getOrganisation();
        requestDTO.setModelName("WATERRATEMASTER_AQUA|WATERTAXCALCULATION_AQUA");
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class, 0);
            final WaterRateMaster waterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
            List<Object> waterTax = RestClient.castResponse(response, WaterTaxCalculation.class, 1);
            WaterTaxCalculation waterTaxCalculation = (WaterTaxCalculation) waterTax.get(0);

            Map<Long, List<WaterRateMaster>> waterRateMap = new LinkedHashMap<>(0);
            Map<Long, List<WaterTaxCalculation>> taxCalculationMap = new LinkedHashMap<>(0);
            List<TbTaxMas> taxApplicable = new ArrayList<>(0);
            if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
                model.getTaxList().forEach(taxes -> {
                    String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                            .getLookUpCode();
                    if (taxNameCode.equals("LDC")) {
                        taxApplicable.add(taxes);
                    }
                });
            }
            final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                    PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA,
                    org);
            waterRateMaster.setOrgId(org.getOrgid());
            waterRateMaster.setServiceCode(MainetConstants.NewWaterServiceConstants.WNC);
            waterRateMaster.setChargeApplicableAt(chargeApplicableAt.getDescLangFirst());
            waterRateMaster.setBillingStartDate(new Date().getTime());
            waterRateMaster.setBillingEndDate(new Date().getTime());
            waterRateMaster.setDeptCode(MainetConstants.WATER_DEPT);
            waterTaxCalculation.setOrgId(org.getOrgid());
            waterRateMaster
                    .setConnectionSize(
                            Long.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(conDiameter, org).getLookUpCode()));
            waterTaxCalculation.setNoOfDays(noOfMonths);

            for (TbTaxMas taxMas : taxApplicable) {
                final List<WaterRateMaster> requiredRate = new ArrayList<>();
                final List<WaterTaxCalculation> requiredCalculation = new ArrayList<>();
                WaterRateMaster rate = (WaterRateMaster) waterRateMaster.clone();
                WaterTaxCalculation taxCal = (WaterTaxCalculation) waterTaxCalculation.clone();
                taxCal.setTaxCategory(CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory1(), org)
                        .getLookUpCode());
                rate.setTaxCode(taxMas.getTaxCode());
                taxCal.setTaxCode(taxMas.getTaxCode());
                requiredRate.add(rate);
                requiredCalculation.add(taxCal);
                waterRateMap.put(taxMas.getTaxId(), requiredRate);
                taxCalculationMap.put(taxMas.getTaxId(), requiredCalculation);
            }

            Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);
            waterRates.forEach((taxId, rateList) -> {
                rateList.forEach(rates -> {
                    WaterTaxCalculation cal = taxCalculationMap.get(taxId).get(0);
                    cal.setBaseRate(rates.getFlatRate());
                });
            });
            Map<Long, List<WaterTaxCalculation>> taxCalculation = tbWtBillMasService.calculateTaxCalBRMS(taxCalculationMap);
            taxCalculation.forEach((taxId, taxCalculationList) -> {
                taxCalculationList.forEach(taxAmount -> {
                    charges.put(taxAmount.getBaseRate(), Double.valueOf(Math.round(taxAmount.getTax())));
                });
            });
        }
        return charges;
    }

    @RequestMapping(params = "getReceiptsDetailsTaxWise", method = RequestMethod.POST)
    public @ResponseBody List<Object[]> getReceiptsDetailsTaxWise(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo,
            @RequestParam(value = "type") String type) {
        List<String> taxIds = new ArrayList<>();
        List<String> ReceiptNos = new ArrayList<>();
        String taxId = "";
        if (type.equals("AESC")) {
            taxId = MainetConstants.Water.ADDITIONAL_ESC;
        } else if (type.equals("AEWC")) {
            taxId = MainetConstants.Water.ADDITIONAL_EWC;
        }
        String[] taxArray = taxId.split(MainetConstants.operator.COMA);
        taxIds = Arrays.asList(taxArray);
        String[] ReceiptNoArray = receiptNo.split(MainetConstants.operator.COMA);
        ReceiptNos = Arrays.asList(ReceiptNoArray);
        return iReceiptEntryService.fetchReceiptDataByReceiptNoandTaxIds(ReceiptNos, taxIds);
    }

    @RequestMapping(params = "calculateMisuseFraudCharge", method = RequestMethod.POST)
    public @ResponseBody Map<Double, Double> calculateMisuseCharge(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "fromDate") String fromDates,
            @RequestParam(value = "toDate") String toDates, @RequestParam(value = "dischargeCapacity") double dischargeCapacity,
            @RequestParam(value = "rate") double fRate,
            @RequestParam(value = "chargeFor") String chargeFor, @RequestParam(value = "NoOfDisc") Long NoOfDisc)
            throws CloneNotSupportedException {
        final NoDuesFormModel model = getModel();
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

                processCalModel.setFactor1("Non Slum");
                // processCalModel.setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(),
                // org).getDescLangFirst());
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
                /*
                 * Date rateChngDate = UtilityService.convertStringDateToDateFormat("31/03/2015"); LocalDate rateChangeDate =
                 * (rateChngDate).toInstant() .atZone(zoneId).toLocalDate(); if (rateChangeDate.isAfter(selfromDate) &&
                 * rateChangeDate.isBefore(seltoDate)) { dates.add(rateChngDate); }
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
                        days = ChronoUnit.DAYS.between(billingstart, billingEnd) + 1;// FromDate & toDate will be inclusive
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

    @RequestMapping(params = "calculateMisuseFraudChargeAmount", method = RequestMethod.POST)
    public @ResponseBody double calculateMisuseChargeAsPerRate(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "fromDate") String fromDates,
            @RequestParam(value = "toDate") String toDates, @RequestParam(value = "dischargeCapacity") double dischargeCapacity,
            @RequestParam(value = "chargeFor") String chargeFor, @RequestParam(value = "rate") double rate)
            throws FrameworkException {
        double result = 0d;

        if (fromDates != null && !fromDates.isEmpty() && toDates != null && !toDates.isEmpty()) {
            Date fromDate = UtilityService.convertStringDateToDateFormat(fromDates);
            Date toDate = UtilityService.convertStringDateToDateFormat(toDates);

            ZoneId zoneId = ZoneId.systemDefault();

            LocalDate selfromDate = fromDate.toInstant().atZone(zoneId).toLocalDate();
            LocalDate seltoDate = toDate.toInstant().atZone(zoneId).toLocalDate();
            long totaldays = ChronoUnit.DAYS.between(selfromDate, seltoDate) + 1;

            result = Math.round((dischargeCapacity * rate * totaldays) / 1000);
        }
        return result;
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveCharges")
    public ModelAndView saveCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        if (model.validateCheckerAction()) {
            UserSession session = UserSession.getCurrent();
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                NoDuesChargesDTO chargeDto = new NoDuesChargesDTO();
                chargeDto.setApplicationId(model.getApmApplicationId());
                chargeDto.setOrgId(session.getOrganisation().getOrgid());
                chargeDto.setMacAddress(session.getEmployee().getEmppiservername());
                chargeDto.setEmpId(session.getEmployee().getEmpId());
                chargeDto.setBlockPeriodDTO(model.getBlockPeriodDTO());
                chargeDto.setEscDTO(model.getEscDTO());
                chargeDto.setEscEwcDTO(model.getEscEwcDTO());
                chargeDto.setProRataDTO(model.getProRataDTO());
                chargeDto.setTotalAreaDTO(model.getTotalAreaDTO());
                chargeDto.setTotalEscEwcDTO(model.getTotalEscEwcDTO());
                chargeDto.setProcessFour(model.getProcessFourDTO());
                chargeDto.setCutoffDto(model.getCutOffDetailsDTO());
                noDueService.saveNoDuesCharges(chargeDto, model.getServiceId(), model.getEscOrEwc(), model.getWhetherDPRoad(),
                        model.getWorkflowActionDto().getDecision());

            }
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),
                    model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Changes Are Saved Successfully !. Please verify and approved at 'No Dues Demand Note Generation' Node");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NoDuesChargesCalculator", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

}
