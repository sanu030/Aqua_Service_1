package com.abm.mainet.water.ui.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.service.fpLetterGenerationService;
import com.abm.mainet.water.ui.model.NonSlumFPLetterModel;

@Controller
@RequestMapping(value = { "/NonSlumFPLetter.html", "/SlumFPLetter.html", "/NonSlumFPLetter1.html", "/NonSlumFPLetter2.html" })
public class NonSlumFPLetterController extends AbstractFormController<NonSlumFPLetterModel> {
    private static final Logger LOGGER = Logger.getLogger(NonSlumFPLetterController.class);

    @Autowired
    private WaterCommonService waterService;

    @Autowired
    private fpLetterGenerationService fpLetterService;

    @Autowired
    private NoDuesService noDueService;


    @RequestMapping(params = "showDetails", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView processFour(@RequestParam("appNo") final String applicationId,
            @RequestParam("taskId") final String taskId, @RequestParam("refNo") final String refNo,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        NonSlumFPLetterModel model = this.getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        // model.getWorkflowActionDto().setApplicationId(applicationId);
        Long appId = null;
        String[] refNoArray = null;
        if (!refNo.equals("")) {
            refNoArray = refNo.split("[/]");
        } else {
            refNoArray = applicationId.split("[/]");
        }
        model.getWorkflowActionDto().setReferenceId(refNo);
        appId = Long.valueOf(refNoArray[0].toString());
        model.setApmApplicationId(appId);
        model.getFpLetterDto().setIdnId(appId);
        model.setServiceId(Long.valueOf(taskId));

        getAllRemarksFromWorkFlow(appId);
        List<TbWtFpLetterDTO> dtoList = fpLetterService.getFpLetterbyAppId(appId);
        if (dtoList.isEmpty() || dtoList == null) {
            model.setSaveMode(MainetConstants.FlagC);
        } else {
            model.setFpLetterList(dtoList);
            model.setSaveMode(MainetConstants.FlagE);            
            if (MainetConstants.Water.NO_DUES.equals(dtoList.get(0).getType())) {
                model.setApplicantDetailDto(noDueService.getApplicantDetailsByApplicationId(appId.toString(), org.getOrgid()));
                String fullAddress = replaceNull(model.getApplicantDetailDto().getApmPostalAddress1())
                        + MainetConstants.WHITE_SPACE
                        + replaceNull(model.getApplicantDetailDto().getApmPostalAddress2()) + MainetConstants.WHITE_SPACE
                        + replaceNull(model.getApplicantDetailDto().getApmPostalAddress3()) + MainetConstants.WHITE_SPACE
                        + replaceNull(model.getApplicantDetailDto().getApmPostalAddress4());
                model.setSiteAddress(fullAddress);
                model.setConnType(MainetConstants.NewWaterServiceConstants.NO_DUES);
            } else {
                TbWtCsmrInfoDTO csmrInfo = waterService.fetchApplicationForApproval(appId, org.getOrgid());
                model.setCsmrInfo(csmrInfo);
                String type = CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getSlumNonSlum(), org).getLookUpCode();
                model.setConnType(type);
            }
        }
        model.getWorkflowActionDto().setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
        model.getWorkflowActionDto().setEmpType(UserSession.getCurrent().getEmplType());
        if (MainetConstants.FlagN.equals(model.getConnType())) {
            return new ModelAndView(MainetConstants.Water.NON_SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else if (MainetConstants.FlagS.equals(model.getConnType())) {
            return new ModelAndView(MainetConstants.Water.SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else {
            return new ModelAndView(MainetConstants.Water.NO_DUES_FP_LETTER, MainetConstants.FORM_NAME, model);
        }
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam("idnId") Long idnId,
            @RequestParam(value = "type", required = false) String type) {
        sessionCleanup(httpServletRequest);
        NonSlumFPLetterModel model = this.getModel();
        model.getFpLetterDto().setIdnId(idnId);
        model.setConnType(type);
        getAllRemarksFromWorkFlow(idnId);
        List<TbWtFpLetterDTO> dtoList = fpLetterService.getFpLetterbyAppId(idnId);
        if (dtoList.isEmpty() || dtoList == null) {
            model.setSaveMode(MainetConstants.FlagC);
        } else {
            model.setFpLetterList(dtoList);
            model.setSaveMode(MainetConstants.FlagE);
        }
        model.getWorkflowActionDto().setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
        model.getWorkflowActionDto().setEmpType(UserSession.getCurrent().getEmplType());
        if (MainetConstants.FlagN.equals(type)) {
            return new ModelAndView(MainetConstants.Water.NON_SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else if (MainetConstants.FlagS.equals(type)) {
            return new ModelAndView(MainetConstants.Water.SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else {
            return new ModelAndView(MainetConstants.Water.NO_DUES_FP_LETTER, MainetConstants.FORM_NAME, model);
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
        final NonSlumFPLetterModel model = getModel();
        ModelAndView mv = null;
        try {
            if (model.saveForm()) {
                return jsonResult(
                        JsonViewObject.successResult(getApplicationSession().getMessage("FP-Letter Saved Successfully.")));
            }
        } catch (final Exception ex) {
            LOGGER.error("Sorry,Error Occured during Saved FP-Letter.");
            model.addValidationError("Sorry,Error Occured during Saved FP-Letter.");
        }
        if (MainetConstants.FlagN.equals(model.getConnType())) {
            mv = new ModelAndView(MainetConstants.Water.NON_SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else if (MainetConstants.FlagS.equals(model.getConnType())) {
            mv = new ModelAndView(MainetConstants.Water.SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else {
            mv = new ModelAndView(MainetConstants.Water.NO_DUES_FP_LETTER, MainetConstants.FORM_NAME, model);
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "editFPLetter", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView editFpLetter(@RequestParam("appNo") final Long applicationId,
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NonSlumFPLetterModel model = getModel();
        try {
            List<TbWtFpLetterDTO> dtoList = fpLetterService.getFpLetterbyAppId(applicationId);
            model.setFpLetterList(dtoList);
        } catch (final Exception ex) {
            LOGGER.error("Sorry,Error Occured during saving fp-Letter.");
            model.addValidationError("Sorry,Error Occured during Saved FP-Letter.");
        }
        if (MainetConstants.FlagN.equals(model.getConnType())) {
            return new ModelAndView(MainetConstants.Water.NON_SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else if (MainetConstants.FlagS.equals(model.getConnType())) {
            return new ModelAndView(MainetConstants.Water.SLUM_FP_LETTER, MainetConstants.FORM_NAME, model);
        } else {
            return new ModelAndView(MainetConstants.Water.NO_DUES_FP_LETTER, MainetConstants.FORM_NAME, model);
        }
    }

    @RequestMapping(method = RequestMethod.GET, params = "generateFPLetter")
    public ModelAndView generateFPLetter(final HttpServletRequest httpServletRequest,
            @RequestParam("idnId") Long idnId,@RequestParam(value = "sendSms", required = false) boolean sendSms) {
        bindModel(httpServletRequest);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Integer langId = UserSession.getCurrent().getLanguageId();
        String path = null;
        path = waterService.printLetter(idnId, MainetConstants.Water.FP_LETTER, orgId, langId,
                UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname(),
                UserSession.getCurrent().getEmployee().getEmpId(),sendSms);
        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(method = RequestMethod.GET, params = "generateNoDuesFPLetter")
    public ModelAndView generateNoDuesFPLetter(final HttpServletRequest httpServletRequest,
            @RequestParam("idnId") Long idnId, @RequestParam(value = "sendSms", required = false) boolean sendSms) {
        bindModel(httpServletRequest);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Integer langId = UserSession.getCurrent().getLanguageId();
        String path = null;
        path = waterService.printNoDuesReport(idnId, MainetConstants.Water.FP_LETTER, orgId, langId,
                UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname(),
                UserSession.getCurrent().getEmployee().getEmpId(),sendSms);
        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
    }
}
