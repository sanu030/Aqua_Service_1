package com.abm.mainet.cfc.objection.ui.controller;

import java.util.Arrays;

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
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.UserTaskDTO;
import com.abm.mainet.common.workflow.service.IWorkflowTaskService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;

@Primary @Controller
@RequestMapping("/HearingDetailEntry.html")
public class HearingDetailEntryController extends AbstractFormController<ObjectionDetailsModel> {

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
    private ISMSAndEmailService iSMSAndEmailService;

    @Autowired
    private IWorkflowTaskService iWorkflowTaskService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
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
        ObjectionDetailsDto objDto = iObjectionDetailsService.getObjectionDetailByObjNo(orgId, userDto.getReferenceId());

        HearingInspectionDto hearInsDto = hearingAndInspectionService.getHearingDetailByObjId(orgId, objDto.getObjectionId());
        ServiceMaster service = serviceMaster.getServiceMaster(serviceId, orgId);
        objDto.setDeptName(service.getTbDepartment().getDpDeptdesc());
        objDto.setServiceName(service.getSmServiceName());
        objDto.setApmApplicationId(objDto.getApmApplicationId());
        objDto.setTaskId(taskId);
        getModel().setDocumentList(iChecklistVerificationService.getDocumentUploadedByRefNo(userDto.getReferenceId(), orgId));
        getModel().setObjectionDetailsDto(objDto);
        getModel().setHearingInspectionDto(hearInsDto);
        objDto.setLocName(iLocationMasService.getLocationNameById(objDto.getCodIdOperLevel1(), orgId));
        return defaultResult();

    }

    @RequestMapping(params = "saveHearing", method = RequestMethod.POST)
    public ModelAndView saveHearing(final HttpServletRequest httpServletRequest) throws Exception {
        this.getModel().bind(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Employee emp = UserSession.getCurrent().getEmployee();
        ObjectionDetailsDto objDto = this.getModel().getObjectionDetailsDto();
        HearingInspectionDto hearInsDto = this.getModel().getHearingInspectionDto();
        hearingAndInspectionService.saveHearingMaster(hearInsDto, orgId, emp.getEmpId(), emp.getEmppiservername());
        String hearingStatus = CommonMasterUtility.getNonHierarchicalLookUpObject(hearInsDto.getHearingStatus(),
                UserSession.getCurrent().getOrganisation()).getLookUpCode();
        if (MainetConstants.Objection.InspHearStatus.COMPLETE.equals(hearingStatus)) {
            hearingAndInspectionService.callWorkflow(emp, objDto, MainetConstants.WorkFlow.Decision.APPROVED);
        } else if (MainetConstants.Objection.InspHearStatus.SCHEDULE.equals(hearingStatus)) {
            hearingAndInspectionService.callWorkflow(emp, objDto, "RESCHEDULE_HEARING");
        }
        sendSmsAndEmail(objDto);
        this.getModel().setSuccessMessage("Hearing Detail Entry save sucessfully");
        return jsonResult(JsonViewObject
                .successResult(getModel().getSuccessMessage()));
    }

    private void sendSmsAndEmail(ObjectionDetailsDto objectionDetailsDto) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setEmail(objectionDetailsDto.geteMail());
        dto.setAppName(String.join(" ",
                Arrays.asList(objectionDetailsDto.getfName(), objectionDetailsDto.getmName(), objectionDetailsDto.getlName())));
        dto.setMobnumber(objectionDetailsDto.getMobileNo());
        if (objectionDetailsDto.getApmApplicationId() != null) {
        	dto.setAppNo(objectionDetailsDto.getApmApplicationId().toString());
        }
        dto.setReferenceNo(objectionDetailsDto.getObjectionReferenceNumber());
        dto.setObjectionNo(objectionDetailsDto.getObjectionNumber());
        dto.setFrmDt(Utility.dateToString(objectionDetailsDto.getObjectionDate()));
        String paymentUrl = MainetConstants.OBJECTION_COMMON.HEARING_SMS_EMAIL;
        Organisation org = new Organisation();
        org.setOrgid(objectionDetailsDto.getOrgId());

        iSMSAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, paymentUrl,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, org, Utility.getDefaultLanguageId(org));

    }

}
