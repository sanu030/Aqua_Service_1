package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.datamodel.WaterTaxCalculation;
import com.abm.mainet.water.dto.ProcessThreeDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Controller
@RequestMapping("/ProcessThree.html")
public class ProcessThreeController extends AbstractFormController<ProcessOneModel> {
    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private BRMSCommonService brmsCommonService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private IReceiptEntryService iReceiptEntryService;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private TbWtBillMasService tbWtBillMasService;
    
    @Resource
    private IWorkflowActionService iWorkflowActionService;
    
    @Autowired
    private IEmployeeService iEmployeeService;
    
    @Autowired
    private NewWaterConnectionService waterService;
    
    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private TbMrdataService tbMrdataService;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("ProcessThreeBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView processThree(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();
        model.setEscOrEwc(MainetConstants.NewWaterServiceConstants.ESC);
        model.setWhetherDPRoad(MainetConstants.FlagN);
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setApmApplicationId(applicationId);
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId,
                        UserSession.getCurrent().getOrganisation().getOrgid()));
        model.setServiceId(Long.valueOf(taskId));
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);
        model.setProcessThreeMaster(processOneService.getAbmProc3iMaster(applicationId.toString()));
        model.setBlockPeriodDTO(processOneService.getBlockPeriod(applicationId.toString()));
        model.setEligibilityDTO(processOneService.getEligibilityDTO(applicationId.toString()));
        model.setEscDTO(processOneService.getEscDTO(applicationId.toString()));
        model.setEscEwcDTO(processOneService.getEscEwcDTO(applicationId.toString()));
        model.setTotalEscEwcDTO(processOneService.getEscEwcTotalAreaDTO(applicationId.toString()));
        model.setOccupancy(processOneService.getOccupancy(applicationId.toString()));
        model.setProRataDTO(processOneService.getProRataDTO(applicationId.toString()));
        model.setTotalAreaDTO(processOneService.getTotalAreaDTO(applicationId.toString()));
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setProcessOneDTO(processOneService.getProcessOneData(applicationId.toString()));
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
        if(model.getProcessOneDTO().getCcDate()!=null) {
        model.getEligibilityDTO().setEndorsmentDate(model.getProcessOneDTO().getCcDate());
        }
        if (model.getEscDTO() != null && !model.getEscDTO().isEmpty()) {
            model.setEscOrEwc(MainetConstants.NewWaterServiceConstants.ESC);
        } else if (model.getEscEwcDTO() != null && !model.getEscEwcDTO().isEmpty()) {
            model.setEscOrEwc(MainetConstants.NewWaterServiceConstants.EWC);
        }
        if (model.getProRataDTO() != null && !model.getProRataDTO().isEmpty()) {
            model.setWhetherDPRoad(MainetConstants.FlagY);
        } else {
            model.setWhetherDPRoad(MainetConstants.FlagN);
        }
        model.setProcessLevel(MainetConstants.Common_Constant.NUMBER.THREE);
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("ProcessThreeBase");
        }
        
        return defaultResult();
    }

    @RequestMapping(params = "getBaseRate", method = RequestMethod.POST)
    public @ResponseBody Map<String, Double> getBaseRate(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "approvalDate") Date approvalDate,
            final @RequestParam(value = "EscOrEwc") String escOrEwc, @RequestParam(value = "totalArea") double totalArea,@RequestParam(value = "id", required = false) String connType)
            throws CloneNotSupportedException {

        Map<String, Double> charges = new HashMap<>(0);
        Map<Long, String> taxMap = new HashMap<>(0);
        ProcessOneModel model = this.getModel();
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
                    if(taxMap.get(taxId).equals("PRO")){
                        charges.put(taxMap.get(taxId)+MainetConstants.operator.COMA+String.valueOf(taxAmount.getBaseRate()), Double.valueOf(Math.round(taxAmount.getTax()*0.25)));//base Rate Display
                    }else {
                        charges.put(taxMap.get(taxId)+MainetConstants.operator.COMA+String.valueOf(taxAmount.getBaseRate()), Double.valueOf(Math.round(taxAmount.getTax())));//base Rate Display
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

    @RequestMapping(method = RequestMethod.POST, params = "saveProcessThree")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        ProcessThreeDTO processThreeDTO = new ProcessThreeDTO();
        processThreeDTO.setProcessThreeMaster(model.getProcessThreeMaster());
        processThreeDTO.setBlockPeriodDTO(model.getBlockPeriodDTO());
        processThreeDTO.setEligibilityDTO(model.getEligibilityDTO());
        processThreeDTO.setEscDTO(model.getEscDTO());
        processThreeDTO.setEscEwcDTO(model.getEscEwcDTO());
        processThreeDTO.setOccupancy(model.getOccupancy());
        processThreeDTO.setProRataDTO(model.getProRataDTO());
        processThreeDTO.setTotalAreaDTO(model.getTotalAreaDTO());
        processThreeDTO.setTotalEscEwcDTO(model.getTotalEscEwcDTO());
        processThreeDTO.setEscOrEwc(model.getEscOrEwc());
        processThreeDTO.setProYesOrNo(model.getWhetherDPRoad());
        UserSession session = UserSession.getCurrent();        
        
        Boolean Status = true;   
        if(model.validateCheckerAction()) {           
        if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {        	
            if (model.validateProcessThree(processThreeDTO)) { 
            	Status= false;
                processThreeDTO.setOrgid(session.getOrganisation().getOrgid());
                processThreeDTO.setEmpId(session.getEmployee().getEmpId());
                processThreeDTO.setMacAddress(session.getEmployee().getEmppiservername());
                processOneService.saveProcessThreeData(model.getCsmrInfo(), processThreeDTO, model.getServiceId(), model.getEscOrEwc(), model.getWhetherDPRoad(), model.getWorkflowActionDto().getDecision());
            }
        }else {
            Status = false;
        }
        }else {
        	Status = true;
        }
        if(Status) {
                ModelAndView mv = new ModelAndView("ProcessThree", "command", model);
                mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
                return mv;
        }
		waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
		model.setSuccessMessage("Process Three is" + model.getWorkflowActionDto().getDecision());
		return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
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
        ProcessOneModel model = this.getModel();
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
                String.valueOf(model.getApmApplicationId()),
                (short) UserSession.getCurrent().getLanguageId());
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
    public ModelAndView processThreeView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        ProcessOneModel model = this.getModel();        
        model.setEscOrEwc(MainetConstants.NewWaterServiceConstants.ESC);
        model.setWhetherDPRoad(MainetConstants.FlagN);
        model.getWorkflowActionDto().getTaskId();
        model.getWorkflowActionDto().getApplicationId();
        processThree(model.getWorkflowActionDto().getApplicationId(), model.getServiceId().toString(), model.getWorkflowActionDto().getTaskId(), null, httpServletRequest);
        model.setViewMode(MainetConstants.FlagN);
        return new ModelAndView("ProcessThree", "command", model);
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

}
