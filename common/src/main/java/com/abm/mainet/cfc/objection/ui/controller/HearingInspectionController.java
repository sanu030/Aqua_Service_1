package com.abm.mainet.cfc.objection.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.objection.dto.HearingInspectionDto;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.cfc.objection.service.HearingAndInspectionService;
import com.abm.mainet.cfc.objection.service.IObjectionDetailsService;
import com.abm.mainet.cfc.objection.ui.model.ObjectionDetailsModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.UserTaskDTO;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowTaskService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;

@Primary @Controller
@RequestMapping("/HearingInspection.html")
public class HearingInspectionController extends AbstractFormController<ObjectionDetailsModel> {

    @Autowired
    private ServiceMasterService serviceMaster;

    @Autowired
    private IFileUploadService fileUpload;

    @Autowired
    private IObjectionDetailsService iObjectionDetailsService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private ILocationMasService iLocationMasService;

    @Autowired
    private HearingAndInspectionService hearingAndInspectionService;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private IWorkflowTaskService iWorkflowTaskService;

    @Autowired
    private ISMSAndEmailService iSMSAndEmailService;

    @Autowired
    private IEmployeeService iEmployeeService;

    @Resource
    private DepartmentService departmentService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("HearingInspection.html");
        getModel().bind(httpServletRequest);
        return defaultResult();

    }

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView defaultLoad(@RequestParam("appNo") final String applicationId,
            @RequestParam("taskId") final long serviceId,
            @RequestParam("actualTaskId") final long taskId, final HttpServletRequest httpServletRequest) throws Exception {
        sessionCleanup(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        UserTaskDTO userDto = iWorkflowTaskService.findByTaskId(taskId);
        ObjectionDetailsDto objDto = iObjectionDetailsService.getObjectionDetailByObjNo(orgId, applicationId);

        // as Aqua project has only hearing not inspection flow
        /*
         * HearingInspectionDto inspDto = hearingAndInspectionService.getInspectionByObjNo(orgId, userDto.getReferenceId()); if
         * (inspDto != null) {
         */
        getModel().setOnlyInspecMode(MainetConstants.FlagY);
        objDto.setSchedulingSelection(MainetConstants.Objection.HEARING);
        objDto.setLocName(iLocationMasService.getLocationNameById(objDto.getCodIdOperLevel1(), orgId));
        /* } */

        ServiceMaster service = serviceMaster.getServiceMaster(serviceId, orgId);
        objDto.setDeptName(service.getTbDepartment().getDpDeptdesc());
        objDto.setServiceName(service.getSmServiceName());
        objDto.setApmApplicationId(objDto.getApmApplicationId());
        objDto.setTaskId(taskId);
        this.getModel()
                .setDocumentList(iChecklistVerificationService.getDocumentUploadedByRefNo(applicationId, orgId));
        this.getModel().setObjectionDetailsDto(objDto);
        // getModel().setInspectionDto(inspDto);

        this.getModel().setEmpList(getEmpListByDeptId(objDto.getObjectionDeptId(), orgId));

        return defaultResult();

    }

    @RequestMapping(params = "saveShedule", method = RequestMethod.POST)
    public ModelAndView saveHearingOrInspectionShedule(final HttpServletRequest httpServletRequest) throws Exception {
        this.getModel().bind(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Employee emp = UserSession.getCurrent().getEmployee();
        ObjectionDetailsDto objDto = this.getModel().getObjectionDetailsDto();
        HearingInspectionDto hearInsDto = this.getModel().getHearingInspectionDto();
        hearInsDto.setObjId(objDto.getObjectionId());
        WorkflowTaskAction workflowAction = new WorkflowTaskAction();
        /*
         * String deptCode = departmentService.getDeptCode(objDto.getObjectionDeptId());
         * if(iObjectionDetailsService.getBillPaymentStatus(objDto.getBillNo(),deptCode)) {
         */
        if (objDto.getSchedulingSelection().equals(MainetConstants.Objection.HEARING)) {
            Long satausId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.Objection.InspHearStatus.SCHEDULE, PrefixConstants.Objection.HRD,
                            UserSession.getCurrent().getOrganisation())
                    .getLookUpId();
            hearInsDto.setHearingStatus(satausId);
            workflowAction.setDecision(MainetConstants.WorkFlow.Decision.HEARING);
            hearingAndInspectionService.saveHearingMaster(hearInsDto, orgId, emp.getEmpId(), emp.getEmppiservername());
        } else if (objDto.getSchedulingSelection().equals(MainetConstants.Objection.INSPECTION)) {
            hearInsDto.setInspStatus(MainetConstants.Objection.InspHearStatus.SCHEDULE);
            workflowAction.setDecision(MainetConstants.WorkFlow.Decision.INSPECTION);
            hearingAndInspectionService.saveInspectionMaster(hearInsDto, orgId, emp.getEmpId(), emp.getEmppiservername());
        }
        workflowAction.setApplicationId(objDto.getApmApplicationId());
        workflowAction.setTaskId(objDto.getTaskId());
        workflowAction.setReferenceId(objDto.getObjectionNumber());
        iWorkflowActionService.updateWorkFlow(workflowAction, emp, UserSession.getCurrent().getOrganisation().getOrgid(),
                objDto.getServiceId());
        this.getModel().setSuccessMessage("Scheduling save sucessfully and Hearing/Inspection No: " + hearInsDto.getInsHearNo());
        sendSmsAndEmail(objDto, emp.getEmpId());
        /*
         * }else { this.getModel().setSuccessMessage("Kindly pay deposite amount for further action."); }
         */
        return jsonResult(JsonViewObject
                .successResult(getModel().getSuccessMessage()));
    }

    private void sendSmsAndEmail(ObjectionDetailsDto objDto, Long empId) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setEmail(objDto.geteMail());

        dto.setMobnumber(objDto.getMobileNo());
        if (objDto.getApmApplicationId() != null) {
            dto.setAppNo(objDto.getApmApplicationId().toString());
        }
        dto.setReferenceNo(objDto.getObjectionReferenceNumber());
        dto.setObjectionNo(objDto.getObjectionNumber());
        dto.setFrmDt(Utility.dateToString(objDto.getObjectionDate()));
        String paymentUrl = MainetConstants.OBJECTION_COMMON.SCHEDULING_SMS_EMAIL;
        Organisation org = new Organisation();
        org.setOrgid(objDto.getOrgId());

        if (objDto.getSchedulingSelection().equals(MainetConstants.Objection.HEARING)) {
            dto.setMsg("Hearing");
        } else if (objDto.getSchedulingSelection().equals(MainetConstants.Objection.INSPECTION)) {
            dto.setMsg("Inspection");
        }
        // Added Changes As per told by Rajesh Sir For Sms and Email
        dto.setUserId(empId);
        // need to check on department name
        iSMSAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, paymentUrl,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, org, Utility.getDefaultLanguageId(org));

    }

    private List<LookUp> getEmpListByDeptId(final Long deptId, final Long orgId) {
        List<LookUp> empListLookup = new ArrayList<>();
        List<Employee> empList = iEmployeeService.findAllEmployeeByDept(orgId, deptId);
        for (Employee emp : empList) {
            LookUp lookUp = new LookUp();
            lookUp.setLookUpId(emp.getEmpId());
            lookUp.setDescLangFirst(emp.getEmpname() + " " + emp.getEmplname());
            lookUp.setDescLangSecond(emp.getEmpname() + " " + emp.getEmplname());
            empListLookup.add(lookUp);
        }
        return empListLookup;
    }

}