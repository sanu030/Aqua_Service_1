package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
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
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;
import com.abm.mainet.water.dto.Form270ADTO;
import com.abm.mainet.water.dto.Form32DTO;
import com.abm.mainet.water.dto.Form32DetDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMeterMasService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;
import com.google.common.util.concurrent.AtomicDouble;

@Primary
@Controller
@RequestMapping("/Form32Generation.html")
public class Form32GenerationController extends AbstractFormController<ProcessOneModel> {

    protected static final Logger LOGGER = Logger.getLogger(ComplianceCertificateController.class);

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Resource
    private IReceiptEntryService iReceiptEntryService;

    @Autowired
    private TbMeterMasService meterMasterService;
    
    @Autowired
    private AutoDcrRequestService autoDcrRequestService;

    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @Autowired
    private ICFCApplicationMasterDAO iCFCApplicationMasterDAO;

    @Autowired
    private IWorkflowRequestService workflowRequestService;
    
    @Autowired
    private CommonService commonService;

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView executeComplianceCertificate(@RequestParam("appNo") final Long applicationId,
            @RequestParam("refNo") final String refNo,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        String[] refNoArray = refNo.split("[/]");
        ProcessOneModel model = this.getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.setApmApplicationId(applicationId);
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setReferenceId(refNo);
        model.getWorkflowActionDto().setApplicationId(Long.valueOf(refNoArray[0].toString()));
        model.setServiceId(Long.valueOf(taskId));
        //model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null, org.getOrgid())));
        //model.setComplianceMaster(processOneService.fetchComplianceMaster());
        
        model.setCsmrInfo(waterService.getNewWaterApprovalDeatilsByAppId(applicationId, refNo, org.getOrgid()));
        model.setApplicationType(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());
        
        model.setBuildingcount(0l);// using variable from process four to store current page csmrinfo in case of multiple ccn
        // generated from single pform
        model.setCsmrInfoList(new ArrayList<>(0));
        model.setCsmrInfoMap(new HashMap<>(0));
        model.setCsmrInfoList(waterService.getNewWaterApprovalDeatilsByRefId(applicationId, refNo, org.getOrgid()));
        if (model.getCsmrInfoList() != null && !model.getCsmrInfoList().isEmpty()) {
            AtomicLong count = new AtomicLong(0);
            model.getCsmrInfoList().forEach(csmrInfodto -> {
                model.getCsmrInfoMap().put(count.get(), csmrInfodto);
                count.getAndIncrement();
            });
        }

        setCcnMasterDetails(model, org.getOrgid(), model.getCsmrInfo());
        setNewWaterApprovalDetails(applicationId, refNo, taskId, refNoArray, model, org);

   
        model.setViewMode(MainetConstants.FlagY);
        if (MainetConstants.FlagP.equals(model.getApplicationType())) {
            model.setApplicableFor270A(processOneService.isApplicableFor270AForm(applicationId));
        } else {
            model.setApplicableFor270A(false);
        }
       /* Form32DTO form32 = getForm32Details(refNo);
        if (form32 == null) {
            setForm32Details(applicationId, refNo, refNoArray, model, org);
        } else {
            model.setForm32(form32);
        }*/
        return customResult("Form32GenerationForm");
    }

    private void setForm32Details(final Long applicationId, final String refNo, String[] refNoArray, ProcessOneModel model,
            Organisation org) {
        /*List<TbWtCsmrInfoDTO> ccnList = waterService.getFamilyConnectionDetails(model.getCsmrInfo().getCsCcn(), org.getOrgid());

        final List<String> connectionIdList = ccnList.stream()
                .filter(tr -> !tr.getCsCcn().equals(model.getCsmrInfo().getCsCcn()))
                .map(TbWtCsmrInfoDTO::getCsCcn).collect(Collectors.toList());
        
        final List<Long> meterIdList = ccnList
                .stream()
                .filter(water -> (water.getCsMeterId() != null && water.getCsMeterId() > 0))
                .map(TbWtCsmrInfoDTO::getCsMeterId)
                .collect(Collectors.toList());
        model.getForm32().setCcnLinks(StringUtils.join(connectionIdList, ", "));
        final Map<Long, TbMeterMas> meterMaster = new HashMap<>(0);
        meterMaster.putAll(meterMasterService.findMeterMasListBycnsId(meterIdList, org.getOrgid()));
        List<TbMeterMas> list = new ArrayList<TbMeterMas>(meterMaster.values());
        model.setMeterMasList(list);*/
        model.setForm32(new Form32DTO());
        model.getForm32().setCcnLinks(model.getCsmrInfo().getCsLink());
        setCcnMasterDetails(model, org.getOrgid(), model.getCsmrInfo());
        List<Form32DetDTO> detList = new ArrayList<>();
        Form32DetDTO formDet = null;
        /*for (TbMeterMas tbMeterMas : list) {*/
       
        if (model.getCsmrInfo().getCsMeteredCcn() != null) {
            if (model.getCsmrInfo().getCsMeterId() != null) {
                TbMeterMas tbMeterMas = meterMasterService.findById(model.getCsmrInfo().getCsMeterId(), org.getOrgid());
                model.setMeterMas(tbMeterMas);

                formDet = new Form32DetDTO();
                if (tbMeterMas.getMmOwnership() != null)
                    formDet.setMeterOwnerShip(CommonMasterUtility.getCPDDescription(tbMeterMas.getMmOwnership(),
                            PrefixConstants.D2KFUNCTION.ENGLISH_DESC, org.getOrgid()));
                if (tbMeterMas.getMmMtrmake() != null)
                    formDet.setMeterMake(CommonMasterUtility.getCPDDescription(Long.valueOf(tbMeterMas.getMmMtrmake()),
                            PrefixConstants.D2KFUNCTION.ENGLISH_DESC, org.getOrgid()));
                if (tbMeterMas.getMmMeterSizeId() != null)
                    formDet.setMeterSize(CommonMasterUtility.getCPDDescription(tbMeterMas.getMmMeterSizeId(),
                            PrefixConstants.D2KFUNCTION.ENGLISH_DESC, org.getOrgid()));
                if (model.getCsmrInfo().getCsCcnSize() != null) {
                    formDet.setCnSizeExt(CommonMasterUtility.getCPDDescription(model.getCsmrInfo().getCsCcnSize(),
                            PrefixConstants.D2KFUNCTION.ENGLISH_DESC, org.getOrgid()));
                    formDet.setCnSizeInt(CommonMasterUtility.getCPDDescription(model.getCsmrInfo().getCsCcnSize(),
                            PrefixConstants.D2KFUNCTION.ENGLISH_DESC, org.getOrgid()));
                }
                if (tbMeterMas.getMmMtrno() != null)
                    formDet.setMeterNo(tbMeterMas.getMmMtrno());
                if (tbMeterMas.getMmInitialReading() != null)
                    formDet.setiR(tbMeterMas.getMmInitialReading().toString());
                detList.add(formDet);
            }
        }
        model.getForm32().setForm32DetList(detList);

        List<Object[]> pformData = waterCommonService.getPFormNumNDate(Long.valueOf(refNoArray[0].toString()),
                Long.valueOf(refNoArray[1].toString()), org.getOrgid());
        if (pformData != null && !pformData.isEmpty()) {
            String pformNo = (String) pformData.get(0)[1];
            model.getCsmrInfo().setCsReason(pformNo);
        }
        model.getForm32().setRefNo(refNo);
        model.getForm32().setApplcationId(model.getCsmrInfo().getApmApplicationId());
        model.getForm32().setCsId(model.getCsmrInfo().getCsIdn());
    }

    private Form32DTO getForm32Details(String refNo,Long csId) {
        Form32DTO form32 = processOneService.getForm32Details(refNo,csId);
        return form32;
    }

    @RequestMapping(method = RequestMethod.POST, params = "formView")
    public ModelAndView formView(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        return customResult("Form32Generation");
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewForm32")
    public ModelAndView viewForm32(final HttpServletRequest httpServletRequest,@RequestParam(value = "ccnIndex") Long ccnIndex) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        if (ccnIndex < model.getCsmrInfoMap().size()) {
            TbWtCsmrInfoDTO nextdto = model.getCsmrInfoMap().get(ccnIndex);
            if (nextdto != null) {
                model.setCsmrInfo(nextdto);
                Form32DTO form32 = getForm32Details(this.getModel().getWorkflowActionDto().getReferenceId(),nextdto.getCsIdn());                 
                if (form32 == null) {
                    setForm32Details(nextdto.getApmApplicationId(), model.getWorkflowActionDto().getReferenceId(), model.getWorkflowActionDto().getReferenceId().split("[/]"), model, UserSession.getCurrent().getOrganisation());
                } else {
                    model.setForm32(form32);
                }                
            }
        }        
        return customResult("Form32EntryForm");
    }

    private void setNewWaterApprovalDetails(final Long applicationId, final String refNo, final String taskId,
            String[] refNoArray, ProcessOneModel model, Organisation org) {
        /*model.setProcessFourMap(new HashMap<>(0));*/
        model.setSlumOrNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        model.setServiceId(Long.valueOf(taskId));
      /*  model.setProcessFourList(
                processOneService.getProcessFourData(applicationId.toString(), UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });*/
               model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
               model.getServiceMaster(Long.valueOf(taskId), org.getOrgid());
        
        List<LookUp> zoneWiseBinder = tbMrdataService.fetchZoneWiseBinder(model.getCsmrInfo().getCsCodDwzId1());
        model.setFindBinderList(zoneWiseBinder);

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

    @RequestMapping(params = "saveProcess", method = RequestMethod.POST)
    public ModelAndView saveComplianceCertificate(final HttpServletRequest request) {
        bindModel(request);
        ProcessOneModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        String form32GenerationLink="<br> <br> ";
        
        for (TbWtCsmrInfoDTO csmr : model.getCsmrInfoList()) {        
            form32GenerationLink = form32GenerationLink + ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + MainetConstants.Water.FORM_32 + ".rptdesign&csid=" + csmr.getCsIdn() + "&__format=pdf" + MainetConstants.HTML_CHARACTER.NBSP + "<br> <br> ";
            }

        if(!model.getForm32Applicable().equals(MainetConstants.FlagN) || model.isApplicableFor270A()) {        
        processOneService.sendSmsEmailForForm32and270(model.getCsmrInfo(), session.getOrganisation(), emp.getEmpId(),
                model.isApplicableFor270A(), emp.getTbLocationMas().getLocNameEng(),form32GenerationLink);
        }
        Long actualOwner = waterCommonService.getActualOwnerByTaskId(model.getWorkflowActionDto().getTaskId());
        if(actualOwner !=null){
            emp.setEmpId(actualOwner);
        }
        String[] refNoArray = this.getModel().getWorkflowActionDto().getReferenceId().split("[/]");        
        autoDcrRequestService.updateDocsToAutoDcr(model.getCsmrInfo().getApmApplicationId(), MainetConstants.Water.FORM_270A, Long.valueOf(refNoArray[1]),null);
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), emp,
         model.getWorkflowActionDto(), model.getServiceId());
        
        TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(model.getCsmrInfo().getApmApplicationId(), model.getCsmrInfo().getOrgId());
        if (null != applicationMaster.getAapleSarkarId()) {
			try {
				WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(model.getCsmrInfo().getApmApplicationId(), null,
						UserSession.getCurrent().getOrganisation().getOrgid());
				if (workflowRequest.getStatus().equalsIgnoreCase("CLOSED")) {
					logger.info("Status Closed need to update status for" + model.getCsmrInfo().getApmApplicationId());
					commonService.updateAapleSarakarAfterApproval(String.valueOf(model.getCsmrInfo().getApmApplicationId()),
							UserSession.getCurrent().getOrganisation().getOrgid(), String.valueOf(model.getServiceMaster().getSmServiceDuration()), null);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
        model.setSuccessMessage("Your Request has been completed successfully");
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));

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

    private void saveForm270A() {
        Form270ADTO formDto = new Form270ADTO();
        if (formDto.getFormId() == null) {
            formDto.setIsDeleted(MainetConstants.FlagN);
            formDto.setCreateDate(new Date());
            formDto.setCreatedBy(UserSession.getCurrent().getEmployee().getEmpId());
            formDto.setLpIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
        } else {
            formDto.setUpdateDate(new Date());
            formDto.setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
            formDto.setLpIPMacUpd(UserSession.getCurrent().getEmployee().getEmppiservername());
        }
    }

    @RequestMapping(params = "saveForm32", method = RequestMethod.POST)
    public ModelAndView saveForm32(final HttpServletRequest request) {
        bindModel(request);
        ProcessOneModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        Form32DTO form32Dto = model.getForm32();

        if (form32Dto.getForm32Id() == null) {
            form32Dto.setOrgId(session.getOrganisation().getOrgid());
            form32Dto.setIsDeleted(MainetConstants.FlagN);
            form32Dto.setCreateDate(new Date());
            form32Dto.setCreatedBy(session.getEmployee().getEmpId());
            form32Dto.setLpIpMac(session.getEmployee().getEmppiservername());
            form32Dto.getForm32DetList().forEach(tr -> {
                if (tr.getForm32DetId() == null) {
                    tr.setOrgId(session.getOrganisation().getOrgid());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setCreateDate(new Date());
                    tr.setLpIpMac(session.getEmployee().getEmppiservername());
                    tr.setIsDeleted(MainetConstants.FlagN);
                } else {
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setUpdateDate(new Date());
                    tr.setLpIPMacUpd(session.getEmployee().getEmppiservername());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                }
            });
        } else {
            form32Dto.setUpdateDate(new Date());
            form32Dto.setUpdatedBy(session.getEmployee().getEmpId());
            form32Dto.setLpIPMacUpd(session.getEmployee().getEmppiservername());
            form32Dto.getForm32DetList().forEach(tr -> {
                if (tr.getForm32DetId() == null) {
                    tr.setOrgId(session.getOrganisation().getOrgid());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setCreateDate(new Date());
                    tr.setLpIpMac(session.getEmployee().getEmppiservername());
                    tr.setIsDeleted(MainetConstants.FlagN);
                } else {
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setUpdateDate(new Date());
                    tr.setLpIPMacUpd(session.getEmployee().getEmppiservername());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                }
            });
        }
        model.setForm32(form32Dto);
        processOneService.saveForm32(model.getForm32());
        model.setSuccessMessage("Form 32 saved.");
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
    }

    @RequestMapping(params = "generate270AForm", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generate270AForm(final HttpServletRequest request) {
        bindModel(request);
        String[] refNoArray = this.getModel().getWorkflowActionDto().getReferenceId().split("[/]");
        String reportName = MainetConstants.Water.FORM_270A;
        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&fkid=" + refNoArray[1]  + "&__format=pdf";

    }

    @RequestMapping(params = "generateForm32", method = { RequestMethod.POST, RequestMethod.GET })
    public @ResponseBody String generateForm32(@RequestParam("csId") Long csId, final HttpServletRequest request) {
        bindModel(request);        
        String reportName = MainetConstants.Water.FORM_32;
        return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&csid=" + csId + "&__format=pdf";

    }

    @RequestMapping(params = "getReceiptsDetailsTaxWise", method = RequestMethod.POST)
    public @ResponseBody List<Object[]> getReceiptsDetailsTaxWise(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo,
            @RequestParam(value = "type") String type) {
        List<String> taxIds = new ArrayList<>();
        String taxId = "";
        if (type.equals("Security")) {
            taxId = MainetConstants.Water.SECURITY_DEPOSIT;
        } else if (type.equals("Meter")) {
            taxId = MainetConstants.Water.METER_DEPOSIT;
        } else if (type.equals("OtherTemp")) {
            taxId = MainetConstants.Water.OTHER_TEMP_DEPOSIT;
        }
        String[] taxArray = taxId.split(MainetConstants.operator.COMA);
        taxIds = Arrays.asList(taxArray);
        return iReceiptEntryService.fetchReceiptDataByReceiptNoandTaxIds(receiptNo, taxIds);
    }
}