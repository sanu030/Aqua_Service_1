package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.LoiDetail;
import com.abm.mainet.water.dto.NoDuesChargeDTO;
import com.abm.mainet.water.dto.NoDuesChargesDTO;
import com.abm.mainet.water.dto.NoDuesCutOffDTO;
import com.abm.mainet.water.dto.NoDuesHcBillingDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping(value = { "/NoDuesBillGeneration.html", "/NoDuesBillGenerationIssue.html", "/NoDuesBillGenerationApproval.html" })
public class NoDuesBillGenerationController extends AbstractFormController<NoDuesFormModel> {

    @Autowired
    private WaterCommonService waterCommonService;

    @Autowired
    private NoDuesService noDueService;

    @Autowired
    private IFileUploadService fileUpload;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("NoDuesBillGenerationBase", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "showDetails", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView uploadSiteMap(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId, @RequestParam("taskName") final String taskName,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        fileUpload.sessionCleanUpForFileUpload();
        bindModel(request);
        Organisation org = new Organisation();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        org.setOrgid(orgId);

        NoDuesFormModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setTaskName(taskName);

        model.setApmApplicationId(applicationId);
        model.getNoDuesDto().setApplicationId(applicationId);

        NoDuesRequestDTO reqDto = noDueService.getNoDuesDetailsByApplicationId(applicationId.toString(), orgId);
        setApplicantData(applicationId, model, reqDto);

        NoDuesChargesDTO chargeDto = noDueService.fetchProcessThreetData(applicationId.toString());
        setPocessThreeFourData(model, chargeDto);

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

        fetchChargeList(request);

        if (model.getChargeList() == null || model.getChargeList().isEmpty()) {
            model.setAllChargesAmount();
        }

        model.setAllOutstanding();

        if (request.getRequestURI().contains("NoDuesBillGeneration.html")) {
            model.setTaskUrl("NoDuesBillGeneration.html");
            if(MainetConstants.Designation_Code.JEWW.equals(UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname())) {
            model.setViewMode(MainetConstants.FlagN);
            }else {
            model.setViewMode(MainetConstants.FlagY);
            }
        } else if (request.getRequestURI().contains("NoDuesBillGenerationIssue.html")) {
            model.setTaskUrl("NoDuesBillGenerationIssue.html");
            model.setViewMode(MainetConstants.FlagY);
        } else if (request.getRequestURI().contains("NoDuesBillGenerationApproval.html")) {
            model.setTaskUrl("NoDuesBillGenerationApproval.html");
            model.setViewMode(MainetConstants.FlagY);
        }
        model.setProcessLevelVisible("NoDuesBillGeneration");
        getAllRemarksFromWorkFlow(applicationId);
        if (flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("NoDuesBillGenerationBase");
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

    private void setPocessThreeFourData(NoDuesFormModel model, NoDuesChargesDTO chargeDto) {
        model.setBlockPeriodDTO(chargeDto.getBlockPeriodDTO());
        model.setEscDTO(chargeDto.getEscDTO());
        model.setEscEwcDTO(chargeDto.getEscEwcDTO());
        model.setTotalEscEwcDTO(chargeDto.getTotalEscEwcDTO());
        model.setProRataDTO(chargeDto.getProRataDTO());
        model.setTotalAreaDTO(chargeDto.getTotalAreaDTO());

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

        model.setProcessFourDTO(chargeDto.getProcessFour());
    }

    private void setApplicantData(final Long applicationId, NoDuesFormModel model, NoDuesRequestDTO reqDto) {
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
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,
                UserSession.getCurrent().getOrganisation().getOrgid())));
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @RequestMapping(method = RequestMethod.POST, params = "chargesView")
    public ModelAndView processFourView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        model.setViewMode(MainetConstants.FlagY);
        return new ModelAndView("NoDuesChargesCalculator", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "msRemarkView")
    public ModelAndView msRemarkView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        model.setLinkDetails(waterService.fetchExistingLinkCcn(model.getApmApplicationId(), UserSession.getCurrent().getOrganisation()));
        model.setDocumentList(iChecklistVerificationService.getDocumentUploadedByRefNo(MainetConstants.SITE_MAP + model.getApmApplicationId(),
                        UserSession.getCurrent().getOrganisation().getOrgid()));
        model.setViewMode(MainetConstants.FlagY);
        return new ModelAndView("NoDuesMs", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "hcBillingView")
    public ModelAndView hcBillingView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        model.setLinkDetails(waterService.fetchExistingLinkCcn(model.getApmApplicationId(), UserSession.getCurrent().getOrganisation()));
        model.setViewMode(MainetConstants.FlagY);
        return new ModelAndView("NoDuesHCBilling", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "noDuesBillGenerationView")
    public ModelAndView noDuesBillGenerationView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        model.setViewMode(MainetConstants.FlagN);
        return new ModelAndView("NoDuesBillGeneration", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "noDuesUploadSiteMap")
    public ModelAndView noDuesUploadSiteMap(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        model.setProcessOneDTO(processOneService.getProcessOneData(String.valueOf(model.getApmApplicationId())));
        model.setDocumentList(
                iChecklistVerificationService.getDocumentUploadedByRefNo(MainetConstants.SITE_MAP + model.getApmApplicationId(),
                        UserSession.getCurrent().getOrganisation().getOrgid()));
        model.setViewMode(MainetConstants.FlagY);
        return new ModelAndView("NoDuesUploadSiteMap", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveBillGeneration")
    public ModelAndView saveBillGeneration(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();

        if (model.validateCheckerAction()) {
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                List<NoDuesChargeDTO> chargeList = model.getChargeList();
                setChargeListParameter(model, empId, macAddress, orgId, chargeList, MainetConstants.FlagC);
                noDueService.saveBillGeneration(chargeList);
                waterCommonService.uploadScrutinyDocs(model.getNoDuesDto().getApplicationId(), orgId, empId, model.getServiceId(),
                        null);

            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            }
            waterCommonService.updateWorkFlow(orgId,
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Application Proceed Successfully");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NoDuesBillGeneration", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveBillGenerationApproval")
    public ModelAndView saveBillGenerationApproval(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();

        if (model.validateCheckerAction()) {
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                List<NoDuesChargeDTO> chargeList = model.getChargeList();
                setChargeListParameter(model, empId, macAddress, orgId, chargeList, MainetConstants.FlagA);
                noDueService.saveBillGeneration(chargeList);
                waterCommonService.uploadScrutinyDocs(model.getNoDuesDto().getApplicationId(), orgId, empId, model.getServiceId(),
                        null);
            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            }
            waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Application Proceed Successfully");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NoDuesBillGeneration", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = "fetchChargeList")
    public ModelAndView fetchChargeList(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        List<NoDuesChargeDTO> chargeList = noDueService.fetchBillTemplateData(model.getApmApplicationId());
        model.setChargeList(chargeList);
        model.setViewMode(MainetConstants.FlagN);
        return new ModelAndView("NoDuesBillGeneration", "command", model);
    }

    @SuppressWarnings({ "unused", "unused" })
    @RequestMapping(method = RequestMethod.POST, params = "saveBillGenerationIssue")
    public ModelAndView saveBillGenerationIssue(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        if (model.validateCheckerAction()) {
            UserSession session = UserSession.getCurrent();
            final Long empId = session.getEmployee().getEmpId();
            final String macAddress = session.getEmployee().getEmppiservername();
            final Long orgId = session.getOrganisation().getOrgid();

            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                List<NoDuesChargeDTO> chargeList = model.getChargeList();
                setChargeListParameter(model, empId, macAddress, orgId, chargeList, MainetConstants.FlagI);
                noDueService.saveBillGeneration(chargeList);
                ReceivableDemandEntryDTO bill = noDueService.generateSupplimentaryBill(model.getNoDuesDto(), chargeList,
                        session.getOrganisation(), empId, model.getServiceId(), macAddress);

                List<LoiDetail> loiDetails = new ArrayList<>(0);

                LoiDetail loi = new LoiDetail();
                loi.setIsApprovalLetterGenerationApplicable(true);
                loi.setIsComplianceApplicable(true);
                loi.setLoiPaymentApplicable(true);
                loi.setIsForm32Applicable(false);
                loi.setLoiNumber(bill.getApplicationId() + MainetConstants.operator.FORWARD_SLACE + bill.getBillId()
                        + MainetConstants.operator.FORWARD_SLACE + bill.getBillNo());
                loiDetails.add(loi);

                model.getWorkflowActionDto().setLoiDetails(loiDetails);

            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            }
            waterCommonService.updateWorkFlow(orgId,
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Application Proceed Successfully");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else

        {
            ModelAndView mv = new ModelAndView("NoDuesBillGeneration", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

    private void setChargeListParameter(final NoDuesFormModel model, final Long empId, final String macAddress, final Long orgId,
            List<NoDuesChargeDTO> chargeList, String flag) {
        final Date date = new Date();
        chargeList.forEach(tr -> {
            if (tr.getChargeId() == null) {
                tr.setLgIpMac(macAddress);
                tr.setCreatedBy(empId);
                tr.setOrgId(orgId);
                tr.setCreatedDate(date);
                tr.setIsDeleted(MainetConstants.FlagN);
                tr.setApplicationId(String.valueOf(model.getApmApplicationId()));
            } else {
                tr.setLgIpMacUpd(macAddress);
                tr.setUpdatedBy(empId);
                tr.setUpdatedDate(date);
            }
            if (flag.equals(MainetConstants.FlagI)) {
                tr.setIssuedDate(date);
            }
            if (flag.equals(MainetConstants.FlagA)) {
                tr.setApprovedBy(empId);
                tr.setApprovedDate(date);
            }
        });
    }
    
    @RequestMapping(params = "viewNoDuesDemandNote", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generate270AForm(final HttpServletRequest request) {
        bindModel(request);
        Long applicationId = this.getModel().getApmApplicationId();
        String reportName = "DemandNote";
        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&appId=" + applicationId + "&__format=pdf";

    }

}
