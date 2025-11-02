package com.abm.mainet.water.ui.controller;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.dto.ProcessTwoDetDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Controller
@RequestMapping("/ProcessOne.html")
public class ProcessOneController extends AbstractFormController<ProcessOneModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private IEmployeeService iEmployeeService;

    @Resource
    private IFileUploadService fileUpload;

    @Resource
    private IWorkflowActionService iWorkflowActionService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private ProcessOneService processOneService;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("ProcessOneBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView processOne(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        Organisation org = UserSession.getCurrent().getOrganisation();
        ProcessOneModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId, org.getOrgid()));
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setSlumOrNonSlum(CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        model.setLinkDetails(
                waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), org));
  /*      List<WorkflowTaskActionWithDocs> workflowAction = iWorkflowActionService.getWorkflowActionLogByApplicationId(applicationId.toString(), (short) UserSession.getCurrent().getLanguageId());
        workflowAction = workflowAction.parallelStream().filter(tr->!tr.getDecision().equals(MainetConstants.WorkFlow.Decision.PENDING)).collect(Collectors.toList());
        if (workflowAction != null && !workflowAction.isEmpty()) {
            WorkflowTaskActionWithDocs link = workflowAction.get(workflowAction.size() - 1);
            Employee emp = iEmployeeService.findEmployeeById(link.getEmpId());
            model.setInspectby(emp.getEmpname());
            model.setInspectDate(UtilityService.convertDateToDDMMYYYY(link.getCreatedDate()));
            model.setInspectDesg(emp.getDesignation().getDsgname());
            model.setRemark(link.getComments());
        }*/
        model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());        
        model.setProcessOneDTO(processOneService.getProcessOneData(applicationId.toString()));
        if(model.getProcessOneDTO().getCreatedBy() != null) {
        	
        	Employee emp = iEmployeeService.findEmployeeById(model.getProcessOneDTO().getCreatedBy());
            model.setInspectby(emp.getFullName());
            //model.setInspectDate(UtilityService.convertDateToDDMMYYYY(dto.getLmodDate()));
            model.setInspectDesg(emp.getDesignation().getDsgshortname());        	
        }else {
        	   model.setInspectby(UserSession.getCurrent().getEmployee().getFullName());               
               model.setInspectDesg(UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname());     
        }
        
      //Process 1 & process 2 merged together
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(model.getCsmrInfo().getLocId());
        model.setProcessTwoMasDTO(processOneService.getProcessTwoMasDto(applicationId.toString()));
        model.setProcessTwoDetDTO(processOneService.getProcessTwoDetDto(applicationId.toString()));
        model.setSupplyZoneList(wardWiseZone);
        model.setServiceId(Long.valueOf(taskId));
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        model.setProcessLevel(MainetConstants.Common_Constant.NUMBER.ONE);
        getAllRemarksFromWorkFlow(applicationId);
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("ProcessOneBase");
        }
        
        return defaultResult();
    }
    
    private void getAllRemarksFromWorkFlow(Long applicationId) {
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
    
    @RequestMapping(params = "deletedCondition", method = RequestMethod.POST)
    public @ResponseBody void deletedCondition(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
        this.getModel().bind(httpServletRequest);
        ProcessTwoDetDTO detDto = this.getModel().getProcessTwoDetDTO()
                .get(deletedRowCount);
        if (detDto != null) {
            detDto.setIsDeleted(MainetConstants.Y_FLAG);
        }
    }

}
