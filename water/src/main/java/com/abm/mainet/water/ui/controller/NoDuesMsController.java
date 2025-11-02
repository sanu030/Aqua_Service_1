package com.abm.mainet.water.ui.controller;

import java.util.List;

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
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping("/NoDuesMsRemark.html")
public class NoDuesMsController extends AbstractFormController<NoDuesFormModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private NoDuesService noDueService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private DepartmentService departmentService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("NoDuesMsBase", MainetConstants.FORM_NAME, this.getModel());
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
        model.setApmApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        NoDuesRequestDTO reqDto = noDueService.getNoDuesDetailsByApplicationId(applicationId.toString(), org.getOrgid());
        setApplicationData(applicationId, model, org, reqDto);

        model.setProcessFourDTO(new ProcessFourDTO());
        model.getProcessFourDTO().setFraudulentwater(MainetConstants.FlagN);
        model.getProcessFourDTO().setMisusewater(MainetConstants.FlagN);

        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);

        String serviceShrtName = serviceMasterService.fetchServiceShortCode(Long.valueOf(taskId), org.getOrgid());
        this.getModel().setServiceShrtName(serviceShrtName);
        model.setLinkDetails(waterService.fetchExistingLinkCcn(applicationId, org));
        model.setDocumentList(iChecklistVerificationService.getDocumentUploadedByRefNo(MainetConstants.SITE_MAP + applicationId,
                org.getOrgid()));
        getAllRemarksFromWorkFlow(applicationId);
        model.setProcessLevelVisible("NoDuesMs");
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

    private void setApplicationData(final Long applicationId, NoDuesFormModel model, Organisation org, NoDuesRequestDTO reqDto) {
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

        // model.setSlumNonSlum( CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(),
        // orgid).getLookUpCode());
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null, org.getOrgid())));
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachWaterConnectionData")
    public @ResponseBody TbKLinkCcnDTO searchWaterBillRecords(
            final HttpServletRequest httpServletRequest, @RequestParam("csCcn") String connectionNo) {
        bindModel(httpServletRequest);
        TbKLinkCcnDTO result = waterService.fetchConnectionDetails(connectionNo, UserSession.getCurrent().getOrganisation());
        return result;
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveMsRemark")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();

        if (model.validateCheckerAction()) {
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                NoDuesCutOffDTO cutDto = model.getCutOffDetailsDTO();
                cutDto.setMacAddress(macAddress);
                cutDto.setEmpId(empId);
                cutDto.setOrgId(orgId);
                noDueService.saveMsRemarksWithCharges(model.getLinkDetails(), cutDto, model.getProcessFourDTO(),
                        model.getApmApplicationId(),
                        model.getServiceId());

            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            }
            waterCommonService.updateWorkFlow(orgId,
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Ms Remark added.");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NoDuesMs", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

}
