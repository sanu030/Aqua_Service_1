package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.ProcessThreeDTO;
import com.abm.mainet.water.dto.TbWtPformDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;
import com.google.common.util.concurrent.AtomicDouble;

@Primary @Controller
@RequestMapping("/ProcessFive.html")
public class ProcessFiveController extends AbstractFormController<ProcessOneModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private DepartmentService departmentService;

    @Resource
    private IWorkflowActionService iWorkflowActionService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @Autowired
    private IEmployeeService iEmployeeService;

    @Autowired
    private TbMrdataService tbMrdataService;
    
    @Autowired
    private NewWaterConnectionService waterService;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("ProcessFiveListBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView processsFive(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();
        model.setApmApplicationId(applicationId);
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setApmApplicationId(applicationId);
        model.setProcessFourMap(new HashMap<>(0));
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId, org.getOrgid()));
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setSlumOrNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        model.setResNoRes(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setServiceId(Long.valueOf(taskId));
        getAllRemarksFromWorkFlow(applicationId);
        model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);
        String type= CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org.getOrgid()).getLookUpCode();
        if (MainetConstants.FlagN.equals(model.getSlumOrNonSlum())) {
        	Long serviceId =	serviceMasterService.getServiceByShortName(MainetConstants.NewWaterServiceConstants.WNC, org.getOrgid()).getSmServiceId(); // for AUTODCR --service will be Non-Slum Only
            model.setPformMaster(processOneService.fetchPformMaster(serviceId, model.getCsmrInfo().getCsCcnCategory1()));
        } else {
            model.setPformMaster(processOneService.fetchPformMaster(Long.valueOf(taskId), null));
        }
        model.setPformDto(processOneService.getPformEditData(applicationId.toString(),type, org.getOrgid(), model.getPformMaster()));
        if (model.getPformDto() != null && !model.getPformDto().isEmpty()) {
            model.setPformMap(model.getPformDto().stream().collect(
                    Collectors.groupingBy(TbWtPformDTO::getProcessFourId, HashMap::new,
                            Collectors.toCollection(ArrayList::new))));
        } else {
            model.setPformMap(new HashMap<>(0));
            model.setPformDto(new ArrayList<>());
            int n = model.getPformMaster().size();
            for (int i = 0; i < n; i++) {
                model.getPformDto().add(new TbWtPformDTO());
            }
            model.setNewPForm(true);
        }
        model.setProcessFourList(
                processOneService.getProcessFourData(applicationId.toString(), UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        
        setDeafultPFormData(model);
        ProcessThreeDTO threeDto = processOneService.getProcessThreeData(applicationId.toString());
        model.setEscDTO(threeDto.getEscDTO());
        model.setEscEwcDTO(threeDto.getEscEwcDTO());
        model.setProRataDTO(threeDto.getProRataDTO());
        model.setTotalEscEwcDTO(threeDto.getTotalEscEwcDTO());
        model.setProcessLevel(MainetConstants.Common_Constant.NUMBER.FIVE);
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("ProcessFiveListBase");
        }
        return new ModelAndView("ProcessFiveList", "command", getModel());
    }

    private void setDeafultPFormData(ProcessOneModel model) {
        if(model.isNewPForm()) {
            if(model.getApplicationType().equals(MainetConstants.FlagH) || model.getApplicationType().equals(MainetConstants.FlagP)) {
            int count = 0;
            model.getPformDto().forEach(tr->{
                if(!model.getProcessFourList().isEmpty()) {                     
                if ("SDMAIN".equals(tr.getCondNo()) || "SD".equals(tr.getCondNo())) {
                tr.setSecurityDepositsSubMeter1("Residential");
                if( model.getProcessFourList().get(count)!=null)
                tr.setSecurityDepositsRs1(model.getProcessFourList().get(count).getResDeposit().getResiSecurityDeposit());
                
                if( model.getProcessFourList().get(count)!=null && !model.getProcessFourList().get(count).getComDeposit().isEmpty()) {
                tr.setSecurityDepositsSubMeter2(model.getProcessFourList().get(count).getComDeposit().get(0).getCommDepositType());
                tr.setSecurityDepositsSubMeter3(model.getProcessFourList().get(count).getComDeposit().get(1).getCommDepositType());
                tr.setSecurityDepositsSubMeter4(model.getProcessFourList().get(count).getComDeposit().get(2).getCommDepositType());
                tr.setPurposeDesc1(model.getProcessFourList().get(count).getComDeposit().get(3).getCommDepositType());
                tr.setPurposeDesc2(model.getProcessFourList().get(count).getComDeposit().get(4).getCommDepositType());
                
             
                tr.setSecurityDepositsRs2(model.getProcessFourList().get(count).getComDeposit().get(0).getCommSecurityDeposit());
                tr.setSecurityDepositsRs3(model.getProcessFourList().get(count).getComDeposit().get(1).getCommSecurityDeposit());
                tr.setSecurityDepositsRs4(model.getProcessFourList().get(count).getComDeposit().get(2).getCommSecurityDeposit());
                tr.setPurposeRs1(model.getProcessFourList().get(count).getComDeposit().get(3).getCommSecurityDeposit());
                tr.setPurposeRs2(model.getProcessFourList().get(count).getComDeposit().get(4).getCommSecurityDeposit());
                }
                }
                }
            });
            }
        }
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

    @RequestMapping(method = RequestMethod.POST, params = "saveProcessFive")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        Boolean Status = true;     
        UserSession session = UserSession.getCurrent();
        if(model.validateCheckerAction()) {
        	Status=false;
        }
        if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
        if (model.validateProcessFive()) {
        	Status= false;
            processOneService.saveProcessFiveData(model.getCsmrInfo(), model.getPformMap(),
                    model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(),
                    model.getWorkflowActionDto().getDecision());
            }
        }
        if(Status) {
        	   ModelAndView mv = new ModelAndView("ProcessFive", "command", model);
               mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
               return mv;
        }
		waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),
				model.getWorkflowActionDto(), model.getServiceId());
		model.setSuccessMessage("Process is " + model.getWorkflowActionDto().getDecision());
		return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));     

    }

    @RequestMapping(method = RequestMethod.POST, params = "savePformTemp")
    public ModelAndView savePformTemp(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        List<TbWtPformDTO> pformDtoList = new ArrayList<>();
        TbWtPformDTO tempPformDto = null;
        for(TbWtPformDTO dto :model.getPformDto()) {
        	tempPformDto = new TbWtPformDTO();
        	BeanUtils.copyProperties(dto, tempPformDto);
        	pformDtoList.add(tempPformDto);
        }     
        //pformDtoList.addAll(model.getPformDto());
        model.getPformMap().put(model.getProcessFourId(), pformDtoList);
        ModelAndView mv = new ModelAndView("ProcessFiveListView", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "back")
    public ModelAndView back(final HttpServletRequest httpServletRequest,@RequestParam(value = "level", required = false) final String level) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        if(level!=null && level.equals(MainetConstants.Common_Constant.NUMBER.FIVE)) {
            return new ModelAndView("processFourListView", "command", model);
        }
        return new ModelAndView("ProcessFiveListView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "getProcessFourData")
    public ModelAndView getProcessFourData(
            final HttpServletRequest httpServletRequest, @RequestParam("id") Long id) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        model.setTaxMapForSave(UserSession.getCurrent().getOrganisation());
        model.setChargeIndex(model.fetchChargeIndex());
        if (model.getPformMap() != null && !model.getPformMap().isEmpty() && model.getPformMap().get(id)!=null) {// to get p form value once for each wing and set in pformMap
            model.setPformDto(model.getPformMap().get(id));
        } else {
            ProcessFourDTO processFour = model.getProcessFourMap().get(id);
            model.setProcessFourDTO(processFour);
            model.setDeafultValuesFromProcessFour(processFour);
        }
        ProcessFourDTO processFour = model.getProcessFourMap().get(id);
        model.setProcessFourDTO(processFour);
        model.setProcessFourId(id);
        AtomicDouble totalAmount = new AtomicDouble(0); 
        if(processFour.getComDeposit()!=null) {
        processFour.getComDeposit().forEach(tr->{
            if(!(tr.getCommDepositType()==null || tr.getCommDepositType().equals("")) && tr.getCommSecurityDeposit()!=null) {
            totalAmount.getAndAdd(tr.getCommSecurityDeposit());
            }
        });
        }
        if(processFour.getResDeposit()!=null && processFour.getResDeposit().getResiSecurityDeposit() !=null) {
        totalAmount.getAndAdd(processFour.getResDeposit().getResiSecurityDeposit()); 
        }
        if(model.getApplicationType().equals(MainetConstants.FlagL)) {//Defect. #98397
        int count=0;
        for(TbWtPformDTO dto :model.getPformDto()) {           
            if((model.getPformMaster().size()>(count+1)) && model.getPformMaster().get(count).getConditionCode().equalsIgnoreCase("SDLD")) {
                if(dto.getSecDepLabRs() == null && processFour.getDesign()!=null && processFour.getDesign().getLdSecurityDeposit()!=null) {//#Enhancement #118799
                    dto.setSecDepLabRs(processFour.getDesign().getLdSecurityDeposit());
                }else if(dto.getSecDepLabRs() == null) {
                    dto.setSecDepLabRs(totalAmount.get());
                }
            }
            count++;
        }       
        }
        ModelAndView mv = new ModelAndView("ProcessFive", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        mv.addObject("secAmnt", totalAmount);
        return mv;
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
/*        List<WorkflowTaskActionWithDocs> workflowAction = iWorkflowActionService.getWorkflowActionLogByApplicationId(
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
        model.setTotalEscEwcDTO(processOneService.getEscEwcTotalAreaDTO(idnNO));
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
        ProcessOneModel model = this.getModel();
        model.setProcessFourMap(new HashMap<>(0));
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        model.setViewMode(MainetConstants.FlagY);
        return new ModelAndView("processFourListView", "command", model);
    }
    
    @RequestMapping(method = RequestMethod.POST, params = "processFiveView")
    public ModelAndView processFiveView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        ProcessOneModel model = this.getModel();
        model.setEscOrEwc(MainetConstants.NewWaterServiceConstants.ESC);
        model.setWhetherDPRoad(MainetConstants.FlagN);
        model.getWorkflowActionDto().getTaskId();
        model.getWorkflowActionDto().getApplicationId();
        processsFive(model.getWorkflowActionDto().getApplicationId(), model.getServiceId().toString(), model.getWorkflowActionDto().getTaskId(), null, httpServletRequest);
        model.setViewMode(MainetConstants.FlagN);
        return new ModelAndView("ProcessFiveList", "command", model);
    }
    
    @RequestMapping(method = RequestMethod.POST, params = "processFourViewSlum")
    public ModelAndView processFourViewSlum(final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        model.setProcessFourDTO(model.getProcessFourList().get(0));
        model.setViewMode(MainetConstants.FlagY);
        return new ModelAndView("processFourViewSlum", "command", model);
    }

}
