package com.abm.mainet.water.ui.controller;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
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
import com.abm.mainet.common.dao.ICFCApplicationMasterDAO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;
import com.abm.mainet.water.dto.NoDuesChargeDTO;
import com.abm.mainet.water.dto.NoDuesChargesDTO;
import com.abm.mainet.water.dto.NoDuesCutOffDTO;
import com.abm.mainet.water.dto.NoDuesHcBillingDTO;
import com.abm.mainet.water.dto.NoDuesRemarkDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping("/NoDuesCertificateIssue.html")
public class NoDuesCertificateIssueController extends AbstractFormController<NoDuesFormModel> {
	
	private static Logger log = Logger.getLogger(NoDuesCertificateIssueController.class);

    @Autowired
    private WaterCommonService waterCommonService;

    @Autowired
    private NoDuesService noDueService;

    @Autowired
    private IFileUploadService fileUpload;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @Autowired
    private ICFCApplicationMasterDAO iCFCApplicationMasterDAO;

    @Autowired
    private IWorkflowRequestService workflowRequestService;
    
    @Autowired
    private CommonService commonService;
    
    @Autowired
    private ServiceMasterService serviceMaster;
    
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return new ModelAndView("NoDuesCertificateIssueBase", MainetConstants.FORM_NAME, this.getModel());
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

        NoDuesRemarkDTO remarkDto = noDueService.getNoDuesApprovalRemarkByApplicationId(applicationId.toString());
        model.setRemarkDTO(remarkDto);

        getAllRemarksFromWorkFlow(applicationId);
        model.setVerificationRemark(MainetConstants.FlagY);
        if (flag != null && flag.equals(MainetConstants.FlagB)) {
            return customResult("NoDuesHcbVerificationBase");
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

    @RequestMapping(method = RequestMethod.POST, params = "fetchChargeList")
    public ModelAndView fetchChargeList(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        NoDuesFormModel model = this.getModel();
        List<NoDuesChargeDTO> chargeList = noDueService.fetchBillTemplateData(model.getApmApplicationId());
        model.setChargeList(chargeList);
        model.setViewMode(MainetConstants.FlagN);
        return new ModelAndView("NoDuesBillGeneration", "command", model);
    }

    @RequestMapping(params = "viewNoDuesCertificate", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generate270AForm(final HttpServletRequest request) {
        bindModel(request);
        Long applicationId = this.getModel().getApmApplicationId();
        String reportName = "NO_DUES_CERTIFICATE";
        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&appId=" + applicationId + "&__format=pdf";

    }

    @RequestMapping(method = RequestMethod.POST, params = "generateNoDuesCertificate")
    public ModelAndView generateNoDuesCertificate(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster.getServiceByShortName(MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE, orgId);
        model.setServiceId(service.getSmServiceId());
        model.setServiceMaster(service);
        model.getNoDuesDto().setOrgId(orgId);
        if (model.validateCheckerAction()) {
            if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                String emailIds = ApplicationSession.getInstance()
                        .getMessage("no.dues.water.bpt.email." + session.getEmployee().getTbLocationMas().getLocNameEng());

                NoDuesRemarkDTO dto = model.getRemarkDTO();
                if (dto.getRemarkId() == null) {
                    dto.setLgIpMac(macAddress);
                    dto.setCreatedBy(empId);
                    dto.setOrgId(orgId);
                    dto.setCreatedDate(new Date());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setApplicationId(String.valueOf(model.getApmApplicationId()));
                } else {
                    dto.setLgIpMacUpd(macAddress);
                    dto.setUpdatedBy(empId);
                    dto.setUpdatedDate(new Date());
                }
                if(model.getNoDuesDto().getApplicationDate()!=null)
                dto.setAppDate(Utility.dateToString(model.getNoDuesDto().getApplicationDate()));
                dto.setApprovedBy(empId);
                dto.setApprovedDate(new Date());
                dto.setAewwRemark(model.getWorkflowActionDto().getComments());
                noDueService.saveApprovalRemark(model.getRemarkDTO(), model.getApplicantDetailDto(), empId, emailIds,
                        session.getOrganisation(), MainetConstants.FlagA);

            } else if (model.getWorkflowActionDto().getDecision()
                    .equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            }
            waterCommonService.updateWorkFlow(orgId, session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            
            TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(
    				model.getApmApplicationId(), model.getNoDuesDto().getOrgId());

    		if (null != applicationMaster.getAapleSarkarId()) {
    			try {
    				WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(
    						model.getApmApplicationId(), null,
    						UserSession.getCurrent().getOrganisation().getOrgid());
    				if (workflowRequest.getStatus().equalsIgnoreCase("CLOSED")) {
    					log.info("Status Closed need to update status for" + model.getApmApplicationId());
    					if(model.getWorkflowActionDto().getComments() == null) {
    						model.getWorkflowActionDto().setComments(MainetConstants.WorkFlow.Decision.REJECTED);
    					}
    					commonService.updateAapleSarakarAfterApproval(String.valueOf(model.getApmApplicationId()),
    							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(model.getServiceMaster().getSmServiceDuration()), model.getWorkflowActionDto().getComments());
    				}

    			} catch (Exception e) {
    				e.printStackTrace();
    			}
    		}
    		
            model.setSuccessMessage("No Dues Certificate saved and send Successfully");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NoDuesCertificateIssue", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }
    
    @RequestMapping(params = "sendSmsEmail", method = RequestMethod.POST)
    public ModelAndView sendSMSEmailToCitizen(final HttpServletRequest request) {
        bindModel(request);
        NoDuesFormModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.SEND_BACK);// Explicitly SEND BACK to one step back
        model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);        
        model.getWorkflowActionDto().setForwardToEmployee(session.getEmployee().getEmpId().toString());
        model.getWorkflowActionDto().setEmpId(session.getEmployee().getEmpId());
        model.getWorkflowActionDto().setComments(model.getWorkflowActionDto().getComments());
        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
        noDueService.NoDuesHcbVerificationRejectionNotification(model.getNoDuesDto(), UserSession.getCurrent().getOrganisation(),
                session.getEmployee().getEmpId(), model.getWorkflowActionDto().getComments());
        }
      //due to in bpm side Application already goes in reserved state and only that actual owner only perform any activity on this application ; so explicitly find actualOwner and set it
        Long actualOwner = waterCommonService.getActualOwnerByTaskId(model.getWorkflowActionDto().getTaskId());
        if(actualOwner !=null){
            session.getEmployee().setEmpId(actualOwner);
        }
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),
                model.getWorkflowActionDto(), model.getServiceId());
        model.setSuccessMessage("Your Action Saved SuccessFuly");
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));

    }


}
