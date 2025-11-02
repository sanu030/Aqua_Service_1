package com.abm.mainet.water.ui.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtSlumRejectionLetterDTO;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.SlumNonSlumRejectionLetterModel;

@Controller
@RequestMapping("/SlumNonSlumRejectionLetter.html")
public class SlumNonSlumRejectionLetterController extends AbstractFormController<SlumNonSlumRejectionLetterModel> {

    private static final Logger LOGGER = Logger.getLogger(SlumNonSlumRejectionLetterController.class);
    @Autowired
    private WaterCommonService waterService;

    @Autowired
    ServiceMasterService serviceMaster;
    
    @Autowired
    private AutoDcrRequestService autoDcrRequestService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest,
            @RequestParam("appNo") final Long applicationId, @RequestParam("taskId") final Long taskId,
            @RequestParam(value = "serviceId") final Long serviceId,
            @RequestParam(value = "empId", required = false) final Long empId) {
        sessionCleanup(httpServletRequest);
        SlumNonSlumRejectionLetterModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(taskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        getAllRemarksFromWorkFlow(applicationId);
        List<TbWtSlumRejectionLetterDTO> dtoList = waterService.getRejectionLetterbyAppId(applicationId);
        if (dtoList.isEmpty() || dtoList == null) {
            model.setSaveMode(MainetConstants.FlagC);
        } else {
            model.setTbWtSlumRejectionLetterList(dtoList);
            model.setSaveMode(MainetConstants.FlagE);
        }
        model.setEmpId(empId);
        if (!UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname().equals("AEWW")) {
            model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            model.getWorkflowActionDto().setEmpId(empId);
        } else {
            model.getWorkflowActionDto().setEmpId(empId);
        }
        model.setServiceId(serviceId);
        model.getTbWtSlumRejectionLetterDTO().setIdnId(applicationId);
        String serviceShrtCode=serviceMaster.fetchServiceShortCode(model.getServiceId(), UserSession.getCurrent().getOrganisation().getOrgid());
        model.setServiceShrtCode(serviceShrtCode);
        if(MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE.equals(serviceShrtCode)) {
            return new ModelAndView(MainetConstants.Water.NO_DUES_REJECTION_LETTER, MainetConstants.FORM_NAME, model);
        }else {
            return new ModelAndView(MainetConstants.Water.NON_SLUM_REJECTION_LETTER, MainetConstants.FORM_NAME, model); 
        }
        
    }

    private void getAllRemarksFromWorkFlow(Long applicationId) {
        List<Object[]> remarks = waterService.getAllCommentsFromWorkFlowByApplicationNo(applicationId);
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (!data[0].toString().equals(MainetConstants.WorkFlow.Decision.PENDING)) {
                    this.getModel().getRemarkList().add(data[1].toString());
                    this.getModel().getDesgnNameList().add(data[2].toString());
                }
            }
        }
    }

    @Override
    @RequestMapping(params = "saveform", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final SlumNonSlumRejectionLetterModel model = getModel();
        try {
           
            if (!UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname().equals("AEWW")) {
                model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
                model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE);
                model.getWorkflowActionDto().setEmpId(model.getEmpId());
            } else {
                model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.REJECTED);
                model.getWorkflowActionDto().setEmpId(model.getEmpId());
            }
            if (model.saveForm()) {
                return jsonResult(JsonViewObject.successResult(getApplicationSession().getMessage("Rejection Letter Saved Successfully.")));
            }
        } catch (final Exception ex) {
            LOGGER.error("Sorry,Error Occured during Saving Rejection-Letter.");
            model.addValidationError("Sorry,Error Occured during Saved FP-Letter.");
        }
        return defaultMyResult();
    }

    @RequestMapping(params = "editRejectionLetter", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView editRejectionLetter(@RequestParam("appNo") final Long applicationId,
            final HttpServletRequest httpServletRequest) {
        try {
            bindModel(httpServletRequest);
            final SlumNonSlumRejectionLetterModel model = getModel();
            List<TbWtSlumRejectionLetterDTO> dtoList = waterService.getRejectionLetterbyAppId(applicationId);
            model.setTbWtSlumRejectionLetterList(dtoList);
        } catch (final Exception ex) {
            LOGGER.error("Sorry,Error Occured during saving Rejection-Letter.");
            throw new FrameworkException("Sorry,Error Occured during Saveing Rejection-Letter.", ex);
        }
        return new ModelAndView("SlumNonSlumRejectionLetterBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(method = RequestMethod.GET, params = "generateRejectionLetter")
    public ModelAndView generateFPLetter(final HttpServletRequest httpServletRequest,
            @RequestParam("idnId") Long idnId,@RequestParam(value = "sendSms", required = false) boolean sendSms) {
        bindModel(httpServletRequest);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Integer langId = UserSession.getCurrent().getLanguageId();
        String path = null;
        path = waterService.printLetter(idnId, MainetConstants.Water.REJECTION_LETTER, orgId, langId,
                UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname(),
                UserSession.getCurrent().getEmployee().getEmpId(),sendSms);
        this.getModel().setFilePath(path);
        if(this.getModel().getServiceShrtCode()!=null && MainetConstants.NewWaterServiceConstants.AUTODCR.equals(this.getModel().getServiceShrtCode()))
        autoDcrRequestService.updateDocsToAutoDcr(idnId, MainetConstants.Water.REJECTION_LETTER, null,path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
    }
    
    @RequestMapping(method = RequestMethod.GET, params = "generateNoDuesRejectionLetter")
    public ModelAndView generateNoDuesRejectionLetter(final HttpServletRequest httpServletRequest,
            @RequestParam("idnId") Long idnId,@RequestParam(value = "sendSms", required = false) boolean sendSms) {
        bindModel(httpServletRequest);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Integer langId = UserSession.getCurrent().getLanguageId();
        String path = null;
        path = waterService.printNoDuesReport(idnId, MainetConstants.Water.REJECTION_LETTER, orgId, langId,
                UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname(),
                UserSession.getCurrent().getEmployee().getEmpId(),sendSms);
        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
    }

}
