package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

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
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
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
import com.abm.mainet.common.workflow.dto.LoiDetail;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.dto.PFormDTO;
import com.abm.mainet.water.dto.TbWtPformDTO;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Controller
@RequestMapping(value = {"/ProcessApproval.html","/pFormIssueAuth.html"})
public class ProcessApprovalController extends AbstractFormController<ProcessOneModel> {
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
    private IEmployeeService iEmployeeService;
    
    @Autowired
    private NewWaterConnectionService waterService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private TbMrdataService tbMrdataService;
    
    @Autowired
    private IEmployeeService employeeService;
    
    @Autowired
    private AutoDcrRequestService autoDcrRequestService;

    @RequestMapping(params = "showDetails", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView processsApproval(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,@RequestParam("taskName") final String taskName, @RequestParam(value = "workflowId", required = false) final Long workflowId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();
        model.setProcessFourList(new ArrayList<>(0));
        model.setProcessFourMap(new HashMap<>(0));
        model.setViewMode(MainetConstants.FlagY);
        model.setTaskName(taskName);
        model.setApmApplicationId(applicationId);
        if (request.getRequestURI().contains(MainetConstants.Water.P_FORM_ISSUED_AUTH_URL)) {
        	model.setTaskUrl(MainetConstants.Water.P_FORM_ISSUED_AUTH_URL);	
        }else if (request.getRequestURI().contains(MainetConstants.Water.WATER_PROCESS_APPROVAL_URL)) {
        	model.setTaskUrl(MainetConstants.Water.WATER_PROCESS_APPROVAL_URL);
        }
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        if(workflowId!=null)
            model.getWorkflowActionDto().setId(workflowId);
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId, org.getOrgid()));
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setSlumOrNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        model.setLinkDetails(
        		waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), UserSession.getCurrent().getOrganisation()));
        model.setResNoRes(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        model.setServiceId(Long.valueOf(taskId));
        getAllRemarksFromWorkFlow(applicationId);
        model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);
        List<PFormDTO> pFormList = null;
        
        pFormList = waterCommonService.getPFormDetails(applicationId, org.getOrgid());
        if (pFormList != null && !pFormList.isEmpty()) {
            model.setpFormDtoList(pFormList);
            model.getpFormDto().setIdnNumber(applicationId);
        }
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("ProcessApprovalBase");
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

    @RequestMapping(method = RequestMethod.POST, params = "issuedApprovedPForm")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        if (model.validateProcessFive()) {
        	try {
            UserSession session = UserSession.getCurrent();
            if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            processOneService.updateProcessFiveData(model.getCsmrInfo(), model.getPformMap(),
                        model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(),"ISSUED");	
            List<ReceivableDemandEntryDTO> supplementryBill = processOneService.saveProcessApproval(model.getCsmrInfo(),
                    model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(), model.getPformMap(),
                    model.getTaxList(), session.getEmployee().getEmppiservername(), model.getWorkflowActionDto().getDecision());
            List<LoiDetail> loiDetails = new ArrayList<>(0);
            supplementryBill.forEach(bill -> {
                LoiDetail loi = new LoiDetail();
                loi.setIsApprovalLetterGenerationApplicable(true);
                loi.setIsComplianceApplicable(true);
                loi.setLoiPaymentApplicable(true);
                /*if (MainetConstants.FlagP.equals(model.getApplicationType()) || MainetConstants.FlagH.equals(model.getApplicationType())) {*/
                loi.setIsForm32Applicable(true);
            /* } else {
                loi.setIsForm32Applicable(false);
             } */
                //loi.setLoiNumber(bill.getBillNo());
                loi.setLoiNumber(bill.getApplicationId()+MainetConstants.operator.FORWARD_SLACE+bill.getRefNumber()+MainetConstants.operator.FORWARD_SLACE+bill.getBillNo());
                loiDetails.add(loi);
            });
            model.getWorkflowActionDto().setLoiDetails(loiDetails);
            autoDcrRequestService.updateDocsToAutoDcr(model.getCsmrInfo().getApmApplicationId(), MainetConstants.Water.PFORM, null,null);
            }else if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            	 this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            }
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage(model.getWorkflowActionDto().getDecision() +" Done Successfully.");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        	}catch(Exception e) {
        		 logger.error("Exception while saving p form issue authority :", e);
        		 model.addValidationError(e. toString());
        		 ModelAndView mv = new ModelAndView("ProcessApproval", "command", model);
                 mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
                 return mv;
        	}
        } else {
            ModelAndView mv = new ModelAndView("ProcessApproval", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }
    
    
    @RequestMapping(method = RequestMethod.POST, params = "updatePForm")
    public ModelAndView updatePForm(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        model.getPformMap().put(model.getProcessFourId(), model.getPformDto());
        UserSession session = UserSession.getCurrent();           
        processOneService.updateProcessFiveData(model.getCsmrInfo(), model.getPformMap(),
            		model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(),"ISSUED");
       model.setSuccessMessage("P-Form Updated Successfully");            
/*        if(!model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
        	if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
              	 this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
              }
            	waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            	 model.setSuccessMessage(model.getWorkflowActionDto().getDecision() +" Done Successfully.");
         }*/
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));        
    }
    
    @RequestMapping(method = RequestMethod.POST, params = "pFormView")
    public ModelAndView pFormView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        model.setpFormView(MainetConstants.FlagV);
        return customResult("ProcessApprovalBase");
    }
    
    
    @RequestMapping(method = RequestMethod.POST, params = "saveProcessApproval")
    public ModelAndView savePFForm(final HttpServletRequest httpServletRequest) {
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
            processOneService.updateProcessFiveData(model.getCsmrInfo(), model.getPformMap(),
                    model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(),"APPROVAL");
            }
        }else if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
       	 this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
       }
        if(Status) {
        	   ModelAndView mv = new ModelAndView("ProcessFive", "command", model);
               mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
               return mv;
        }
		waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),model.getWorkflowActionDto(), model.getServiceId());
		model.setSuccessMessage("Process is " + model.getWorkflowActionDto().getDecision());
		return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));     

    }

    @RequestMapping(method = RequestMethod.POST, params = "processOneView")
    public ModelAndView processOneView(
            final HttpServletRequest httpServletRequest) {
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
        /*List<WorkflowTaskActionWithDocs> workflowAction = iWorkflowActionService.getWorkflowActionLogByApplicationId(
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
        return new ModelAndView("processOneView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processTwoView")
    public ModelAndView processTwoView(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(model.getCsmrInfo().getLocId());
        model.setProcessTwoMasDTO(processOneService.getProcessTwoMasDto(String.valueOf(model.getApmApplicationId())));
        model.setProcessTwoDetDTO(processOneService.getProcessTwoDetDto(String.valueOf(model.getApmApplicationId())));
        model.setSupplyZoneList(wardWiseZone);
        return new ModelAndView("processTwoView", "command", model);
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
        return new ModelAndView("processThreeView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processFourView")
    public ModelAndView processFourView(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        model.setProcessFourMap(new HashMap<>(0));
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        return new ModelAndView("processFourListView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "back")
    public ModelAndView back(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        return new ModelAndView("processFourListView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "getProcessFourData")
    public ModelAndView openNextPageDetail(
            final HttpServletRequest httpServletRequest, @RequestParam("id") Long id) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        model.setProcessFourDTO(model.getProcessFourMap().get(id));
        return new ModelAndView("processFourView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processFourViewSlum")
    public ModelAndView processFourViewSlum(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));        
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        /*
         * model.getProcessFourList().forEach(processMasDto -> { if (model.getResNoRes().equals(MainetConstants.FlagR)) { } });
         */
        model.setProcessFourDTO(model.getProcessFourList().get(0));
        return new ModelAndView("processFourViewSlum", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processFiveView")
    public ModelAndView processFiveView(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));
        // model.setTaxMapForSave(UserSession.getCurrent().getOrganisation());
        if (MainetConstants.FlagN.equals(model.getSlumOrNonSlum())) {
        	Long serviceId =	serviceMasterService.getServiceByShortName(MainetConstants.NewWaterServiceConstants.WNC, org.getOrgid()).getSmServiceId(); // for AUTODCR --service will be Non-Slum Only
            model.setPformMaster(processOneService.fetchPformMaster(serviceId, model.getCsmrInfo().getCsCcnCategory1()));
        } else {
            model.setPformMaster(processOneService.fetchPformMaster(model.getServiceId(), null));
        }
        String type= CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org.getOrgid()).getLookUpCode();
        model.setPformDto(processOneService.getPformEditData(String.valueOf(model.getApmApplicationId()),type, org.getOrgid(),
                model.getPformMaster()));
        if (model.getPformDto() != null && !model.getPformDto().isEmpty()) {
            model.setPformMap(model.getPformDto().stream().collect(
                    Collectors.groupingBy(TbWtPformDTO::getProcessFourId, HashMap::new,
                            Collectors.toCollection(ArrayList::new))));
        } else {
            model.setPformMap(new HashMap<>(0));
            model.setPformDto(new ArrayList<>(Collections.nCopies(model.getPformMaster().size(), new TbWtPformDTO())));
        }
        return new ModelAndView("ProcessFiveListView", "command", model);
    }
    
    @RequestMapping(params = "getEmpRoles", method = RequestMethod.POST)
    public @ResponseBody List<Object[]> getempRole(final HttpServletRequest httpServletRequest){ 
            List<Object[]> empRoleList =processOneService.findAllRolesByOrg(UserSession.getCurrent().getOrganisation().getOrgid());            
            if(!empRoleList.isEmpty()) {
               return empRoleList;
            }       
        return null;        
    }
    
    
    @RequestMapping(params = "loadEmpRoles", method = RequestMethod.POST)
    public @ResponseBody List<Employee> getempRole(@RequestParam("roleId") final Long roleId,final HttpServletRequest httpServletRequest){ 
    	List<Employee> employeeList= employeeService.getByGmId(roleId);        
        //List<Employee> employeeList= processOneService.getEmployeeListBygmIdandLocId(roleId, UserSession.getCurrent().getLoggedLocId());
        List<Employee> empList = new ArrayList<>();
            if(!employeeList.isEmpty()) {
                for(Employee emp :employeeList) {
                    if(emp.getIsDeleted().equals(MainetConstants.ZERO)) {
                        empList.add(emp);
                    }
                }              
            }       
        return empList;        
    }



}
