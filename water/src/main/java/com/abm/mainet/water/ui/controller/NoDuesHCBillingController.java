package com.abm.mainet.water.ui.controller;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.NoDuesCutOffDTO;
import com.abm.mainet.water.dto.NoDuesHcBillingDTO;
import com.abm.mainet.water.dto.NoDuesOutStandingDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping("/NoDuesHCBilling.html")
public class NoDuesHCBillingController extends AbstractFormController<NoDuesFormModel> {

    @Autowired
    private WaterCommonService waterCommonService;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Autowired
    private IFileUploadService fileUpload;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private NoDuesService noDueService;
    
    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private NewWaterConnectionService waterService;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("NoDuesHCBillingBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView msRemark(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        NoDuesFormModel model = this.getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setApmApplicationId(applicationId);
        setApplicantData(applicationId, model, org);
        
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        tax = tax.stream()
        .sorted(Comparator.comparing(TbTaxMas::getTaxDesc)).collect(Collectors.toList());
        model.setTaxList(tax);
        
        NoDuesCutOffDTO meterCharges = noDueService.fetchAllMeterCharges(applicationId);
        model.setCutOffDetailsDTO(meterCharges);
        
        NoDuesHcBillingDTO priorCharges = noDueService.fetchPriorOutstanding(applicationId);
        model.setHcBillingDTO(priorCharges);
        
        model.setProcessFourDTO(noDueService.fetchMisuseAndFraudlentData(applicationId.toString()));

        String serviceShrtName = serviceMasterService.fetchServiceShortCode(Long.valueOf(taskId), org.getOrgid());
        this.getModel().setServiceShrtName(serviceShrtName);
        model.setProcessLevelVisible("NoDuesHCBilling");
        getAllRemarksFromWorkFlow(applicationId);
        
        model.setLinkDetails(waterService.fetchExistingLinkCcn(model.getApmApplicationId(), UserSession.getCurrent().getOrganisation()));
        // model.setLinkDetails(waterService.fetchExistingLinkCcn(applicationId, org));
        // model.setDocumentList(iChecklistVerificationService.getDocumentUploadedByRefNo(MainetConstants.SITE_MAP +
        // applicationId, org.getOrgid()));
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

    private void setApplicantData(final Long applicationId, NoDuesFormModel model, Organisation org) {
        NoDuesRequestDTO reqDto = noDueService.getNoDuesDetailsByApplicationId(applicationId.toString(), org.getOrgid());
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
        model.setApplicantDetailDto(reqDto.getApplicantDetailDto());

        String fullAddress = replaceNull(model.getApplicantDetailDto().getApmPostalAddress1()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress2()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress3()) + MainetConstants.WHITE_SPACE
                + replaceNull(model.getApplicantDetailDto().getApmPostalAddress4());

        model.setSiteAddress(fullAddress);

        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null, org.getOrgid())));
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveHCBilling")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        if (model.validateCheckerAction()) {
            UserSession session = UserSession.getCurrent();
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                NoDuesHcBillingDTO dto = model.getHcBillingDTO();
                dto.setMacAddress(session.getEmployee().getEmppiservername());
                dto.setEmpId(session.getEmployee().getEmpId());
                dto.setOrgId(session.getOrganisation().getOrgid());
                noDueService.saveNoDuesHcBilling(dto, model.getApmApplicationId());
                waterCommonService.uploadScrutinyDocs(model.getApmApplicationId(), session.getOrganisation().getOrgid(),
                        session.getEmployee().getEmpId(), model.getServiceId(), null);
            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            }
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Application Process Saved Successfully");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NoDuesHCBilling", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }
    
    
    @RequestMapping(method = RequestMethod.POST, params = "serachPriorConnectionOutStanding")
    public @ResponseBody NoDuesOutStandingDTO searchPriorWaterBillRecords(final HttpServletRequest httpServletRequest, @RequestParam("csCcn") String connectionNo) {
        bindModel(httpServletRequest);              
        NoDuesOutStandingDTO result = noDueService.fetchPrior2000OutStanding(connectionNo, UserSession.getCurrent().getOrganisation().getOrgid());
        return result;
    
    }
    
    @RequestMapping(method = RequestMethod.POST, params = "serachCcnOutStanding")
    public @ResponseBody NoDuesOutStandingDTO searchWaterBillRecords(final HttpServletRequest httpServletRequest, @RequestParam("csCcn") String connectionNo) {
        bindModel(httpServletRequest);              
        NoDuesOutStandingDTO result = noDueService.fetchAfter2000OutStanding(connectionNo);
        return result;
    
    }

}
