package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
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
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.CommonUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.dto.ComplianceDetailsDto;
import com.abm.mainet.water.dto.PFormDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;
import com.abm.mainet.water.dto.TbWtPformDTO;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMeterMasService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.service.fpLetterGenerationService;
import com.abm.mainet.water.ui.model.ProcessOneModel;
import com.google.common.util.concurrent.AtomicDouble;

@Primary
@Controller
@RequestMapping("/NewWaterProcessPrint.html")
public class NewWaterProcessPrintController extends AbstractFormController<ProcessOneModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private IEmployeeService iEmployeeService;

    @Autowired
    private IFileUploadService fileUpload;

    @Resource
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Resource
    private PlumberLicenseService plumberLicenseService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private fpLetterGenerationService fpLetterService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private ProcessOneService processOneService;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private BRMSCommonService brmsCommonService;

    @Autowired
    private TbMeterMasService meterMasterService;

    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Autowired
    private AutoDcrRequestService adcrService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();
        return new ModelAndView("NewWaterProcessPrint", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(method = { RequestMethod.POST }, params = "SearchConnection")
    public ModelAndView searchDuplicateReceipt(@RequestParam("idnNumber") String idnNumber,
            @RequestParam("ccnNumber") String ccnNumber, final HttpServletRequest request) {
        try {
            bindModel(request);
            ProcessOneModel model = this.getModel();
            if (idnNumber != null && idnNumber.equals("") && ccnNumber != null && ccnNumber.equals("")) {
                model.addValidationError(
                        this.getModel().getAppSession().getMessage("Please enter either CCN Number or IDN Number"));
                return new ModelAndView("NewWaterProcessPrintForm", MainetConstants.FORM_NAME, this.getModel());
            }
            model.setProcessPrint(true);
            // search logic
            Organisation org = UserSession.getCurrent().getOrganisation();
            if (idnNumber != null && !idnNumber.equals(""))
                model.setCsmrInfo(waterCommonService.fetchApplicationForApproval(Long.valueOf(idnNumber), org.getOrgid()));
            if (ccnNumber != null && !ccnNumber.equals("")) {
                TbWtCsmrInfoDTO ccnMaster = waterService.fetchCcDataByCcn(ccnNumber,
                        UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
                model.setCsmrInfo(ccnMaster);
            }
            if (model.getCsmrInfo() == null) {
                model.addValidationError(this.getModel().getAppSession().getMessage("Please enter Ccn/Idn of same ward"));
                return new ModelAndView("NewWaterProcessPrintForm", MainetConstants.FORM_NAME,
                        this.getModel());
            }
            if(model.getCsmrInfo().getCsCcn()!=null) {
            model.setCsmrInfoList(waterService.getParentConnection(model.getCsmrInfo().getCsCcn(), org.getOrgid()));
            for (TbWtCsmrInfoDTO dto : model.getCsmrInfoList()) {
                if (dto.getCsCcnStatus().matches("MN.*")) {
                    model.setCsmrInfo(dto);
                }
            }
            }
            if (model.getCsmrInfo().getApmApplicationId() == null) {
                this.getModel().addValidationError("No Online Process Data Found !!!");
                return new ModelAndView("NewWaterProcessPrintForm", MainetConstants.FORM_NAME, this.getModel());

            }
            model.setApmApplicationId(model.getCsmrInfo().getApmApplicationId());
            model.setApplicationType(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
            model.setSlumOrNonSlum(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getLookUpCode());
            model.setResNoRes(model.getApplicationType());

            List<String> taskList = waterCommonService.getWorkflowtaskListByApplicationId(model.getApmApplicationId());
            if (taskList != null && !taskList.isEmpty()) {

                if (taskList.contains("Compliance") || taskList.contains("Approval Letter Generation")) {
                    String bpmVersionId = waterCommonService.getBPMDeploymentVesionByApplicationId(model.getApmApplicationId());
                    String oldBpmVersionId = ApplicationSession.getInstance().getMessage("aqua.new.water.old.bpm.version");
                    if (!oldBpmVersionId.equals(bpmVersionId)) {
                        model.setOldBpmVersion(false);
                    } else {
                        model.setOldBpmVersion(true);
                    }
                }
            } else {
                if(model.getCsmrInfo().getCsCcn()!=null) {
                model.setOfflineCcnGenerated(true);
                this.getModel().addValidationError("This ccn is generated offline !!!");
                }else {
                    model.setViewMode(MainetConstants.FlagY);
                   // this.getModel().addValidationError("This application under process and it's present at first level of verification!!!");
                }
                return new ModelAndView("NewWaterProcessPrintForm", MainetConstants.FORM_NAME, this.getModel());

            }

            final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                    PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA,
                    org);
            List<TbTaxMas> tax = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                    departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                    chargeApplicableAt.getLookUpId(), null);
            model.setTaxList(tax);
            model.setViewMode(MainetConstants.FlagY);
            model.setErrors(taskList);// Existing list Used to store tasklist
            model.setProcessPrint(true);
        } catch (Exception e) {
            this.getModel().addValidationError("Exception occured while Searching new water application details");
        }
        return new ModelAndView("NewWaterProcessPrintForm", MainetConstants.FORM_NAME, this.getModel());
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

    @RequestMapping(method = RequestMethod.POST, params = "viewRemarks")
    public ModelAndView getRemarksDetails(final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        getAllRemarksFromWorkFlow(model.getCsmrInfo().getApmApplicationId());
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(model.getCsmrInfo().getApmApplicationId(),
                null, UserSession.getCurrent().getOrganisation().getOrgid())));

        List<TbWtFpLetterDTO> dtoList = fpLetterService.getFpLetterbyAppId(model.getCsmrInfo().getApmApplicationId());
        if (!dtoList.isEmpty()) {
            model.setFpLetterGenerated(true);
        }

        List<PFormDTO> pFormList = null;

        pFormList = waterCommonService.getPFormDetails(model.getCsmrInfo().getApmApplicationId(),
                UserSession.getCurrent().getOrganisation().getOrgid());
        if (pFormList != null && !pFormList.isEmpty()) {
            model.setpFormDtoList(pFormList);
            model.getpFormDto().setIdnNumber(model.getCsmrInfo().getApmApplicationId());
        }

        if (!model.isOldBpmVersion()) {
            model.setCsmrInfoMap(new HashMap<>(0));
            if (model.getCsmrInfoList() != null && !model.getCsmrInfoList().isEmpty()) {// for from32
                AtomicLong count = new AtomicLong(0);
                model.getCsmrInfoList().forEach(csmrInfodto -> {
                    model.getCsmrInfoMap().put(count.get(), csmrInfodto);
                    count.getAndIncrement();
                });
            }
            if (MainetConstants.FlagP.equals(model.getApplicationType())) {
                model.setApplicableFor270A(processOneService.isApplicableFor270AForm(model.getCsmrInfo().getApmApplicationId()));
            } else {
                model.setApplicableFor270A(false);
            }
        }
        return new ModelAndView("DocumentView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "waterConnectionApplication")
    public ModelAndView getApplicationDetails(final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        ApplicantDetailDTO applicantDto = waterService.getApplicantDetails(model.getApmApplicationId(),
                UserSession.getCurrent().getOrganisation().getOrgid());
        TbWtCsmrAddDTO csmrAdd = model.getCsmrInfo().getAddress();
        applicantDto.setApmPostalAddress1(csmrAdd.getCsPostalAddressLine1());
        applicantDto.setApmPostalAddress2(csmrAdd.getCsPostalAddressLine2());
        applicantDto.setApmPostalAddress3(csmrAdd.getCsPostalAddressLine3());
        applicantDto.setApmPostalAddress4(csmrAdd.getCsPostalAddressLine4());
        if (csmrAdd.getCsPostalPinCode() != null && !csmrAdd.getCsPostalPinCode().equals(""))
            applicantDto.setApaPostalPincode(Long.valueOf(csmrAdd.getCsPostalPinCode()));
        if (model.getCsmrInfo().getPlumId() != null) {
            final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(model.getCsmrInfo().getPlumId());
            model.getCsmrInfo().setPlumberNumber(plumber.getPlumberLicenceNo() + "-" + plumber.getPlumberFName());
        }
        
        List<LookUp> locationList = waterService.getLocationOrderbyCityEasternWestern();
        if(locationList!=null&& !locationList.isEmpty()) {
            locationList= locationList.stream().filter(tr->tr.getLookUpId()==model.getCsmrInfo().getLocId()).collect(Collectors.toList());
            this.getModel().setLocation(locationList);            
        }
        this.getModel().setApplicantDetailDto(applicantDto);
        return new ModelAndView("NewWaterProcessApplicationView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "pFormView")

    public ModelAndView pFormView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        model.setpFormView(MainetConstants.FlagV);
        return customResult("ProcessApprovalBase");
    }

    @RequestMapping(method = RequestMethod.POST, params = "processOneView")
    public ModelAndView processOneView(final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        TbWtCsmrInfoDTO dto =model.getCsmrInfo();
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.setProcessOneDTO(processOneService.getProcessOneData(String.valueOf(model.getApmApplicationId())));
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(model.getCsmrInfo().getLocId());
        model.setProcessTwoMasDTO(processOneService.getProcessTwoMasDto(String.valueOf(model.getApmApplicationId())));
        model.setProcessTwoDetDTO(processOneService.getProcessTwoDetDto(String.valueOf(model.getApmApplicationId())));
        model.setSupplyZoneList(wardWiseZone);
        model.setLinkDetails(
                waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), UserSession.getCurrent().getOrganisation()));
        model.setProcessOneDTO(processOneService.getProcessOneData(String.valueOf(model.getApmApplicationId())));
        if (model.getProcessOneDTO().getCreatedBy() != null) {
            Employee emp = iEmployeeService.findEmployeeById(model.getProcessOneDTO().getCreatedBy());
            model.setInspectby(emp.getFullName());
            model.setInspectDesg(emp.getDesignation().getDsgshortname());
        }
        dto.setTrmGroupDesc(CommonMasterUtility.getHierarchicalLookUp(dto.getCsTrmGroup1(), org).getLookUpDesc());
        dto.setCcnCategoryDesc(CommonMasterUtility.getHierarchicalLookUp(dto.getCsCcnCategory1(), org).getLookUpDesc());
        dto.setGroupCategoryDesc(CommonMasterUtility.getNonHierarchicalLookUpObject(dto.getGroupCategory(), org).getLookUpDesc());
        dto.setCsOldName(replaceNull(dto.getCsName()) + MainetConstants.WHITE_SPACE +replaceNull(dto.getCsMname())+ MainetConstants.WHITE_SPACE +replaceNull(dto.getCsLname()));
        TbWtCsmrAddDTO address = dto.getAddress();
        if(address!=null) {
        String fullAddress = replaceNull(address.getCsPostalAddressLine1()) + MainetConstants.WHITE_SPACE
                + replaceNull(address.getCsPostalAddressLine2()) + MainetConstants.WHITE_SPACE
                + replaceNull(address.getCsPostalAddressLine3()) + MainetConstants.WHITE_SPACE
                + replaceNull(address.getCsPostalAddressLine4());
        address.setCsCcnSite(fullAddress);
        }       
        
        return new ModelAndView("processOneView", "command", model);
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }
    @RequestMapping(method = RequestMethod.POST, params = "processThreeView")
    public ModelAndView processThreeView(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        String idnNO = String.valueOf(model.getApmApplicationId());
        model.setBlockPeriodDTO(processOneService.getBlockPeriod(idnNO));
        model.setEligibilityDTO(processOneService.getEligibilityDTO(idnNO));
        model.setEscDTO(processOneService.getEscDTO(idnNO));
        model.setEscEwcDTO(processOneService.getEscEwcDTO(idnNO));
        model.setOccupancy(processOneService.getOccupancy(idnNO));
        model.setProRataDTO(processOneService.getProRataDTO(idnNO));
        model.setTotalAreaDTO(processOneService.getTotalAreaDTO(idnNO));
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
        return new ModelAndView("processThreeView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processFourView")
    public ModelAndView processFourView(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        model.setProcessFourMap(new HashMap<>(0));
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        model.setLinkDetails(waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), UserSession.getCurrent().getOrganisation()));
        return new ModelAndView("processFourListView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "back")
    public ModelAndView back(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        return new ModelAndView("processFourListView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "getProcessFourData")
    public ModelAndView openNextPageDetail(
            final HttpServletRequest httpServletRequest, @RequestParam("id") Long id) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        model.setProcessFourDTO(model.getProcessFourMap().get(id));
        return new ModelAndView("processFourView", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processFourViewSlum")
    public ModelAndView processFourViewSlum(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        model.setProcessFourMap(new HashMap<>(0));
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        model.setLinkDetails(waterService.fetchExistingLinkCcn(model.getCsmrInfo().getCsIdn(), UserSession.getCurrent().getOrganisation()));
        /*
         * model.getProcessFourList().forEach(processMasDto -> { if (model.getResNoRes().equals(MainetConstants.FlagR)) { } });
         */
        model.setProcessFourDTO(model.getProcessFourList().get(0));
        return new ModelAndView("processFourViewSlum", "command", model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "processFiveView")
    public ModelAndView processFiveView(
            final HttpServletRequest httpServletRequest) {
        ProcessOneModel model = this.getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.setProcessFourList(processOneService.getProcessFourData(String.valueOf(model.getApmApplicationId()),
                UserSession.getCurrent().getOrganisation()));

        // model.setTaxMapForSave(UserSession.getCurrent().getOrganisation());
        if (MainetConstants.FlagN.equals(model.getSlumOrNonSlum())) {
            Long serviceId = serviceMasterService
                    .getServiceByShortName(MainetConstants.NewWaterServiceConstants.WNC, org.getOrgid()).getSmServiceId(); // for
            // AUTODCR
            // --service
            // will
            // be
            // Non-Slum
            // Only
            model.setPformMaster(processOneService.fetchPformMaster(serviceId, model.getCsmrInfo().getCsCcnCategory1()));
        } else {
            Long serviceId = serviceMasterService
                    .getServiceByShortName(MainetConstants.NewWaterServiceConstants.WSC, org.getOrgid()).getSmServiceId();
            model.setPformMaster(processOneService.fetchPformMaster(serviceId, null));
        }
        String type = CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org.getOrgid())
                .getLookUpCode();
        model.setPformDto(processOneService.getPformEditData(String.valueOf(model.getApmApplicationId()), type, org.getOrgid(),
                model.getPformMaster()));
        if (model.getPformDto() != null && !model.getPformDto().isEmpty()) {
            model.setPformMap(model.getPformDto().stream().collect(
                    Collectors.groupingBy(TbWtPformDTO::getProcessFourId, HashMap::new,
                            Collectors.toCollection(ArrayList::new))));
        } else {
            model.setPformMap(new HashMap<>(0));
            model.setPformDto(new ArrayList<>(Collections.nCopies(model.getPformMaster().size(), new TbWtPformDTO())));
        }
        return new ModelAndView("ProcessFiveListView", "command", model);
    }

    @RequestMapping(params = "ComplianceView", method = RequestMethod.POST)
    public ModelAndView getComplianceView(final HttpServletRequest request) {
        ProcessOneModel model = this.getModel();
        if(model.getCsmrInfo().getRemark()!=null && model.getCsmrInfo().getRemark().contains("/")) {
        String[] refNoArray = model.getCsmrInfo().getRemark().split("[/]");
        Organisation org = UserSession.getCurrent().getOrganisation();

        if (!model.isOldBpmVersion()) {
            setComplianceFormDetails(model.getCsmrInfo().getRemark(), refNoArray, model, org);
        }
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        setNewWaterApprovalDetails(model.getCsmrInfo().getApmApplicationId(), model.getCsmrInfo().getRemark(), refNoArray, model,
                org);
        }else {
            List<DocumentDetailsVO> complianceDocs = adcrService.getAdcrComplianceDocsByIdnId(model.getCsmrInfo().getApmApplicationId(), model.getCsmrInfo().getRemark());
            model.setComplianceDocs(complianceDocs);
        }
        return new ModelAndView("ComplianceCertificateView", "command", model);
    }

    @RequestMapping(params = "waterConnection", method = RequestMethod.POST)
    public ModelAndView waterApproval(final HttpServletRequest request) {
        ProcessOneModel model = this.getModel();
        

        Organisation org = UserSession.getCurrent().getOrganisation();
        model.setProcessFourMap(new HashMap<>(0));
        model.setTaskName("APPROVAL"); // to enable connection date as same jsp used in compliance and new water approval

        if (!model.isOldBpmVersion()) {
            String[] refNoArray = model.getCsmrInfo().getRemark().split("[/]");
            model.setOldCsmrInfo(new TbWtCsmrInfoDTO());
            model.setBuildingcount(0l);// using variable from process four to store current page csmrinfo in case of multiple ccn
                                       // generated from single pform
            model.setCsmrInfoList(new ArrayList<>(0));
            model.setCsmrInfoMap(new HashMap<>(0));
            model.setCsmrInfoList(waterService.getNewWaterApprovalDeatilsByRefId(model.getCsmrInfo().getApmApplicationId(),
                    model.getCsmrInfo().getRemark(), org.getOrgid()));
            if (model.getCsmrInfoList() == null || model.getCsmrInfoList().isEmpty()) {
                model.setOldCsmrInfo(model.getCsmrInfo());
            } else {
                AtomicLong count = new AtomicLong(0);
                model.getCsmrInfoList().forEach(csmrInfodto -> {
                    model.getCsmrInfoMap().put(count.get(), csmrInfodto);
                    count.getAndIncrement();
                });
                model.setCsmrInfo(model.getCsmrInfoMap().get(0l));
                model.setOldCsmrInfo(model.getCsmrInfo());
            }
            setCcnMasterDetails(model, org.getOrgid(), model.getCsmrInfo());
            // setComplianceFormDetails(model.getCsmrInfo().getRemark(), refNoArray, model, org);

            if (model.getCsmrInfo().getCsMeteredCcn() != null) {
                if (model.getCsmrInfo().getCsMeterId() != null) {
                    TbMeterMas meterMas = meterMasterService.findById(model.getCsmrInfo().getCsMeterId(), org.getOrgid());
                    model.setMeterMas(meterMas);
                }
            }
            model.getCsmrInfo().setCsCcnIdnId(model.getWorkflowActionDto().getApplicationId());
            model.setViewMode(MainetConstants.FlagY);
            setNewWaterApprovalDetails(model.getCsmrInfo().getApmApplicationId(), model.getCsmrInfo().getRemark(), refNoArray, model,
                    org);
        } else {
            model.setOldBpmVersion(true);
            model.setCsmrInfo(
                    waterCommonService.fetchApplicationForApproval(model.getCsmrInfo().getApmApplicationId(), org.getOrgid()));
            model.setSlumOrNonSlum(CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                    .getLookUpCode());
            if (!StringUtils.isEmpty(model.getCsmrInfo().getRule()) && !Pattern.matches("\\d+",model.getCsmrInfo().getRule())) {
                Long ruleId = CommonMasterUtility.lookUpIdByLookUpDescAndPrefix(model.getCsmrInfo().getRule(),
                        MainetConstants.NewWaterServiceConstants.WATER_CHARGES_RULE,
                        UserSession.getCurrent().getOrganisation().getOrgid());
                model.getCsmrInfo().setRule(ruleId.toString());
            }
            model.setViewMode(MainetConstants.FlagN);
        }

        model.setApplicationType(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
       
        return new ModelAndView("ConnectionView", "command", model);
    }

    private void setNewWaterApprovalDetails(final Long applicationId, final String refNo, String[] refNoArray,
            ProcessOneModel model, Organisation org) {
        model.setProcessFourList(
                processOneService.getProcessFourData(applicationId.toString(), UserSession.getCurrent().getOrganisation()));
        model.setProcessFourMap(new HashMap<>(0));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        /*
         * model.setAttachmentList(iChecklistVerificationService.getDocumentUploadedByRefNo(refNo, org.getOrgid())); if
         * (model.getAttachmentList().isEmpty()) {
         * model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null, org.getOrgid())));
         * }
         */
        // model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
        ReceivableDemandEntryDTO supplementryBill = receivableDemandEntryService.getBillInfoByBillNo(refNoArray[2].toString(),
                org.getOrgid());
        if (supplementryBill != null && !StringUtils.isEmpty(supplementryBill.getRefNumber()))
            setProcessFourData(supplementryBill.getRefNumber());
        List<DocumentDetailsVO> complianceDocs = adcrService.getAdcrComplianceDocsByIdnId(applicationId, refNo);
        model.setComplianceDocs(complianceDocs);
        List<LookUp> zoneWiseBinder = tbMrdataService.fetchZoneWiseBinder(model.getCsmrInfo().getCsCodDwzId1());
        model.setFindBinderList(zoneWiseBinder);
    }

    private void setProcessFourData(String processFourId) {
        ProcessOneModel model = this.getModel();
        AtomicDouble waterReqmt = new AtomicDouble(0);
        ProcessFourDTO dto = processOneService.fetchProcessFourByMasterId(Long.valueOf(processFourId),
                UserSession.getCurrent().getOrganisation());
        if (dto.getDesign() != null && model.getCsmrInfo().getCsDisCap() == null)
            model.getCsmrInfo().setCsDisCap(dto.getDesign().getConnDc());
        if (dto.getRequirementCalCom() != null && !dto.getRequirementCalCom().isEmpty()) {
            dto.getRequirementCalCom().forEach(req -> {
                req.getFloor().forEach(floor -> {
                    if (floor.getTotal() != null) {
                        waterReqmt.getAndAdd(floor.getTotal());
                    }
                });
            });
        }
        if (dto.getRequirementCalRes() != null && !dto.getRequirementCalRes().isEmpty()) {
            dto.getRequirementCalRes().forEach(req -> {
                req.getFloor().forEach(floor -> {
                    if (floor.getTotal() != null) {
                        waterReqmt.getAndAdd(floor.getTotal());
                    }
                });
            });
        }
        if (model.getCsmrInfo().getCsEsWaterReq() == null) {
            model.getCsmrInfo().setCsEsWaterReq(waterReqmt.get());
            model.getCsmrInfo().setCsQuotaKl(Math.round((waterReqmt.get() / 1000) * 10));
        }
    }

    private void setComplianceFormDetails(final String refNo, String[] refNoArray, ProcessOneModel model, Organisation org) {
        List<Object[]> pformData = waterCommonService.getPFormNumNDate(Long.valueOf(refNoArray[0].toString()),
                Long.valueOf(refNoArray[1].toString()), org.getOrgid());
        if (pformData != null && !pformData.isEmpty()) {
            String date = CommonUtility.dateToString((Date) pformData.get(0)[0]);
            String pformNo = (String) pformData.get(0)[1];
            model.getMainCompDto().setPformDate(date);
            model.getMainCompDto().setPformNo(pformNo);
        }

        List<ComplianceDetailsDto> compDtoList = processOneService.fetchComplianceFormDetails(refNo);

        List<ComplianceDetailsDto> proposedUnmeteredConnList = new ArrayList<>();
        List<ComplianceDetailsDto> disConnUnmeteredConnList = new ArrayList<>();
        List<ComplianceDetailsDto> disConnMeteredConnList = new ArrayList<>();
        List<ComplianceDetailsDto> createdConnRegiEntryList = new ArrayList<>();
        List<ComplianceDetailsDto> cutOffConnRegiEntryList = new ArrayList<>();

        if (!compDtoList.isEmpty()) {
            compDtoList.forEach(tr -> {
                if (MainetConstants.FlagC.equals(tr.getMeterTypeFlag())) {
                    model.setMainCompDto(tr);
                } else if (MainetConstants.FlagU.equals(tr.getMeterTypeFlag())) {
                    disConnUnmeteredConnList.add(tr);
                } else if (MainetConstants.FlagM.equals(tr.getMeterTypeFlag())) {
                    disConnMeteredConnList.add(tr);
                } else if (MainetConstants.FlagP.equals(tr.getMeterTypeFlag())) {
                    proposedUnmeteredConnList.add(tr);
                } else if (MainetConstants.FlagE.equals(tr.getMeterTypeFlag())) {
                    createdConnRegiEntryList.add(tr);
                } else if (MainetConstants.FlagD.equals(tr.getMeterTypeFlag())) {
                    cutOffConnRegiEntryList.add(tr);
                }
            });
        }
        model.setProposedUnmeteredConnList(proposedUnmeteredConnList);
        model.setDisConnUnmeteredConnList(disConnUnmeteredConnList);
        model.setDisConnMeteredConnList(disConnMeteredConnList);
        model.setCreatedConnRegiEntryList(createdConnRegiEntryList);
        model.setCutOffConnRegiEntryList(cutOffConnRegiEntryList);
    }

    private void setCcnMasterDetails(ProcessOneModel model, Long orgId, TbWtCsmrInfoDTO ccnMaster) {
        if (!StringUtils.isEmpty(ccnMaster.getRule())) {
            Long ruleId = CommonMasterUtility.lookUpIdByLookUpDescAndPrefix(ccnMaster.getRule(),
                    MainetConstants.NewWaterServiceConstants.WATER_CHARGES_RULE, orgId);
            ccnMaster.setRule(ruleId.toString());
        }
        if (ccnMaster.getCsMeteredCcn() != null) {
            ccnMaster.setMeterNonMeter(CommonMasterUtility.getCPDDescription(ccnMaster.getCsMeteredCcn(),
                    PrefixConstants.D2KFUNCTION.ENGLISH_DESC, orgId));
        }

        model.setCsmrInfo(ccnMaster);
    }

    @RequestMapping(params = "getZoneWiseFolio", method = RequestMethod.POST)
    public @ResponseBody boolean getZoneWiseFolio(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
            @RequestParam(value = "binder") Long binder, @RequestParam(value = "folio") Long folio) {
        ProcessOneModel model = this.getModel();
        boolean zoneWisefolio = waterService.fetchZoneBinderWiseFolio(
                model.getCsmrInfo().getLocId(), binder, folio);// Defect. #124772
        return zoneWisefolio;
    }

    @RequestMapping(method = RequestMethod.POST, params = "openPageDetail")
    public ModelAndView openPageDetail(@RequestParam(value = "wingNo") Long wingNo, final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        TbWtCsmrInfoDTO nextdto = model.getCsmrInfoMap().get(wingNo);
        model.setBuildingcount(wingNo);
        model.setCsmrInfo(nextdto);
        if (model.getCsmrInfo() != null && model.getCsmrInfo().getCsMeteredCcn() != null
                && model.getCsmrInfo().getCsMeterId() != null) {
            TbMeterMas meterMas = meterMasterService.findById(model.getCsmrInfo().getCsMeterId(),
                    UserSession.getCurrent().getOrganisation().getOrgid());
            model.setMeterMas(meterMas);
        }
        if (!StringUtils.isEmpty(nextdto.getRule()) && !Pattern.matches("\\d+",nextdto.getRule())) {
            Long ruleId = CommonMasterUtility.lookUpIdByLookUpDescAndPrefix(nextdto.getRule(),
                    MainetConstants.NewWaterServiceConstants.WATER_CHARGES_RULE,
                    UserSession.getCurrent().getOrganisation().getOrgid());
            nextdto.setRule(ruleId.toString());
        }
        if (nextdto.getCsMeteredCcn() != null) {
            nextdto.setMeterNonMeter(CommonMasterUtility.getCPDDescription(nextdto.getCsMeteredCcn(),
                    PrefixConstants.D2KFUNCTION.ENGLISH_DESC, UserSession.getCurrent().getOrganisation().getOrgid()));
        }
        model.getCsmrInfo().setCsCcnIdnId(model.getWorkflowActionDto().getApplicationId());

        ModelAndView mv = new ModelAndView("ConnectionView", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "generate270AForm", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generate270AForm(final HttpServletRequest request) {
        bindModel(request);
        String[] refNoArray = this.getModel().getCsmrInfo().getRemark().split("[/]");
        String reportName = MainetConstants.Water.FORM_270A;
        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&fkid=" + refNoArray[1] + "&__format=pdf";

    }

    @RequestMapping(params = "generateForm32", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generateForm32(@RequestParam("csId") Long csId, final HttpServletRequest request) {
        bindModel(request);
        String reportName = MainetConstants.Water.FORM_32;
        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&csid=" + csId + "&__format=pdf";

    }

    @RequestMapping(method = RequestMethod.GET, params = "generateFPLetter")
    public ModelAndView generateFPLetter(final HttpServletRequest httpServletRequest,
            @RequestParam("idnId") Long idnId) {
        bindModel(httpServletRequest);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Integer langId = UserSession.getCurrent().getLanguageId();
        String path = null;
        path = waterCommonService.printLetter(idnId, MainetConstants.Water.FP_LETTER, orgId, langId,
                UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname(),
                UserSession.getCurrent().getEmployee().getEmpId(), false);
        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
    }

    @RequestMapping(params = "generatePFormReport", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generatePFormReport(@RequestParam("processFourId") Long processFourId,
            @RequestParam("ccnCategoryTypeCode") String ccnCategoryTypeCode, final HttpServletRequest request) {
        bindModel(request);
        String reportName = getReportName(ccnCategoryTypeCode);
        if (reportName.equals(MainetConstants.Water.PFORM_PERMANENT_CONNECTION)) {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No=" + processFourId
                    + "&Idn_No=" + this.getModel().getApmApplicationId() + "&__format=pdf";
        } else {
            return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No=" + processFourId
                    + "&__format=pdf";
        }
    }

    public String getReportName(String ccnCode) {
        String reportName = "";
        if (ccnCode != null) {
            if (ccnCode.equals(MainetConstants.Water.PERMENANT)) {
                reportName = MainetConstants.Water.PFORM_PERMANENT_CONNECTION;
            }
            if (ccnCode.equals(MainetConstants.Water.LABOR_DRINKING)) {
                reportName = MainetConstants.Water.PFORM_LABOUR_DRINKING;
            }
            if (ccnCode.equals(MainetConstants.Water.CONSTRUCTION)) {
                reportName = MainetConstants.Water.PFORM_CONSTRUCTION_CONNECTION;
            }
            if (ccnCode.equals(MainetConstants.Water.HUMANITARY)) {
                reportName = MainetConstants.Water.PFORM_HUMNITARIAN_GROUND_CONNECTION;
            }

            if (ccnCode.equals(MainetConstants.Water.NON_RESIDENTIAL_CODE) || ccnCode.equals(MainetConstants.Water.RESIDENTIAL)) {
                reportName = MainetConstants.Water.PFORM_RESIDENTIAL;
            }
        }
        return reportName;

    }

}
