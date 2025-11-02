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
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Controller
@RequestMapping("SlumProcessFour.html")
public class WaterSlumProcessFourController extends AbstractFormController<ProcessOneModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private TbTaxMasService tbTaxMasService;
    
    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private ProcessOneService processOneService;
    
    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private DepartmentService departmentService;

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView slumProcessFour(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,@RequestParam(value = "flag", required = false) final String flag, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();

        Organisation org = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId, org.getOrgid()));
        model.setResNoRes(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setLinkDetails(
        		waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), org));
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        model.setSlumOrNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        model.setServiceId(Long.valueOf(taskId));
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
        List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);
        model.setTaxList(tax);
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null,UserSession.getCurrent().getOrganisation().getOrgid())));
        model.setProcessFourList(
                processOneService.getProcessFourData(applicationId.toString(), UserSession.getCurrent().getOrganisation()));
        if (model.getProcessFourList() != null && !model.getProcessFourList().isEmpty()) {
            model.setProcessFourDTO(model.getProcessFourList().get(0));

        } else {
            model.setProcessFourDTO(new ProcessFourDTO());
            model.getProcessFourDTO().setFraudulentwater(MainetConstants.FlagN);
            model.getProcessFourDTO().setMisusewater(MainetConstants.FlagN);
        }
        model.setProcessLevel(MainetConstants.Common_Constant.NUMBER.ONE);
        getAllRemarksFromWorkFlow(applicationId);
        if(flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("WaterSlumProcessFourBase");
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

    @RequestMapping(method = RequestMethod.POST, params = "saveSlumProcess")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();

        UserSession session = UserSession.getCurrent();
        if (model.validateProcessFour(MainetConstants.FlagY)) {
            model.getProcessFourList().add(model.getProcessFourDTO());
            if(model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            processOneService.saveMemberApproval(model.getCsmrInfo(), model.getServiceId(), session.getEmployee().getEmpId(), model.getWorkflowActionDto().getDecision());
            processOneService.saveProcessFourData(model.getCsmrInfo(), model.getProcessFourList(),
                    model.getServiceId(), session.getOrganisation(), session.getEmployee().getEmpId(),
                    session.getEmployee().getEmppiservername(), model.getWorkflowActionDto().getDecision());
            }
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage(getApplicationSession().getMessage("water.slum.pocesfour.saved"));
            return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));
        } else {

            ModelAndView mv = new ModelAndView("WaterSlumProcessFour", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }

    }

}
