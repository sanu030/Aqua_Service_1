package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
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
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.CommonUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.datamodel.AquaProcessCalculation;
import com.abm.mainet.water.dto.ComplianceDetailsDto;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtComplianceRejectionDto;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMeterMasService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;
import com.google.common.util.concurrent.AtomicDouble;

@Primary
@Controller
@RequestMapping("/ComplianceCertificate.html")
public class ComplianceCertificateController extends AbstractFormController<ProcessOneModel> {

    protected static final Logger LOGGER = Logger.getLogger(ComplianceCertificateController.class);

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private AutoDcrRequestService adcrService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private NewWaterConnectionService waterService;
    
    @Autowired
    private TbMeterMasService meterMasterService;

    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;
    
    @Resource
    private PlumberLicenseService plumberLicenseService;
    
    @Autowired
    private BRMSCommonService brmsCommonService;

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
        model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null, org.getOrgid())));
        model.setComplianceMaster(processOneService.fetchComplianceMaster());
        //common
        String bpmVersionId = waterCommonService.getBPMDeploymentVesionBytaskId(actualTaskId);
        String oldBpmVersionId= ApplicationSession.getInstance().getMessage("aqua.new.water.old.bpm.version"); 
        if (!oldBpmVersionId.equals(bpmVersionId)) {
            model.setOldBpmVersion(false);
            setDataForNewEnhancement(applicationId, refNo, taskId, refNoArray, model, org);
        } else { 
            model.setOldBpmVersion(true);
        }
        return defaultResult();
    }

    private void setDataForNewEnhancement(final Long applicationId, final String refNo, final String taskId, String[] refNoArray,
            ProcessOneModel model, Organisation org) {
        model.setCsmrInfo(waterCommonService.fetchApplicationForApproval(applicationId, org.getOrgid()));      
        model.setOldCsmrInfo(new TbWtCsmrInfoDTO());  
        
        model.setBuildingcount(0l);//using variable from process four to store current page csmrinfo in case of multiple ccn generated from single pform
        model.setCsmrInfoList(new ArrayList<>(0));
        model.setCsmrInfoMap(new HashMap<>(0));
        model.setCsmrInfoList(waterService.getNewWaterApprovalDeatilsByRefId(applicationId, refNo, org.getOrgid()));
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
        
       // model.setCsmrInfo(waterService.getNewWaterApprovalDeatilsByAppId(applicationId, refNo, org.getOrgid()));
        model.setApplicationType(
                CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());

        setCcnMasterDetails(model, org.getOrgid(), model.getCsmrInfo());
        setComplianceFormDetails(applicationId, refNo, refNoArray, model, org);
        setNewWaterApprovalDetails(applicationId, refNo, taskId, refNoArray, model, org);
        
        if (model.getCsmrInfo().getCsMeteredCcn() != null && refNo.equals(model.getCsmrInfo().getRemark())) {
            if (model.getCsmrInfo().getCsMeterId() != null) {
                TbMeterMas meterMas = meterMasterService.findById(model.getCsmrInfo().getCsMeterId(), org.getOrgid());                
                model.setMeterMas(meterMas);
            }
        }
        if (UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname().equals("AEWW")) {
            model.setViewMode(MainetConstants.FlagY);
        }else {
            model.setViewMode(MainetConstants.FlagN);
        }
        model.getCsmrInfo().setCsCcnIdnId(applicationId);
        getAllRemarksFromWorkFlow(applicationId, refNo);
        model.setPlumberList(plumberLicenseService.getAllVerifiedPlumber());
        
        List<TbWtComplianceRejectionDto> list = processOneService.getCompRejectionRemarks(applicationId, refNo);
        if (list.isEmpty()) {
            list = Arrays.asList(new TbWtComplianceRejectionDto(), new TbWtComplianceRejectionDto(),
                    new TbWtComplianceRejectionDto(), new TbWtComplianceRejectionDto(), new TbWtComplianceRejectionDto(),
                    new TbWtComplianceRejectionDto());
        }
        model.setCompRejectionRemarkDto(list);
    }
    
    public void getAllRemarksFromWorkFlow(Long applicationId,String refId) {
        List<Object[]> remarks = waterCommonService.getAllCommentsFromWorkFlowByApplicationNoandRefNo(applicationId, refId);
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (!data[0].toString().equals(MainetConstants.WorkFlow.Decision.PENDING)) {
                    this.getModel().getRemarkList().add(data[1].toString());
                    this.getModel().getDesgnNameList().add(data[2].toString());
                }
            }
        }
    }
    
    @RequestMapping(method = RequestMethod.POST, params = "openNextPageDetail")
    public ModelAndView openNextPageDetail(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        UserSession session = UserSession.getCurrent();
        final ProcessOneModel model = getModel();
        TbWtCsmrInfoDTO dto = model.getCsmrInfo();
        TbMeterMas meterMas = this.getModel().getMeterMas();
        if (meterMas.getMmMtnid() == null) {
            meterMas.setLgIpMac(session.getEmployee().getEmppiservername());
            meterMas.setOrgid(session.getOrganisation().getOrgid());
            meterMas.setCreateDate(new Date());
            meterMas.setUserId(session.getEmployee().getEmpId());
            meterMas.setCreatedBy(meterMas.getUserId());
        } else {
            meterMas.setOrgid(session.getOrganisation().getOrgid());
            meterMas.setLgIpMacUpd(session.getEmployee().getEmppiservername());
            meterMas.setUpdatedDate(new Date());
            meterMas.setUpdatedBy(session.getEmployee().getEmpId());
        }

        model.getCsmrInfoList().clear();
        model.getCsmrInfoList().add(dto);//current page csmrInfo
        
        processOneService.saveComplianceApprovalProcess(dto,
                model.getMeterMas(),
                model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(),
                model.getWorkflowActionDto().getReferenceId(), null);

        if(model.getBuildingcount().equals(0L)) { // TO avoid multiple time saving
        List<ComplianceDetailsDto> complianceList = new ArrayList<>();
        setComplianceDetails(model, session, complianceList);
        processOneService.saveComplianceCertificate(model.getComplianceDetail(), complianceList,session.getOrganisation().getOrgid(),model.getWorkflowActionDto().getReferenceId());
        }

        model.setCsmrInfoList(waterService.getNewWaterApprovalDeatilsByRefId(model.getWorkflowActionDto().getApplicationId(),
                model.getWorkflowActionDto().getReferenceId(), session.getOrganisation().getOrgid()));
        AtomicLong count = new AtomicLong(0);
        model.getCsmrInfoList().forEach(csmrInfoDto -> {
            model.getCsmrInfoMap().put(count.get(), csmrInfoDto);
            count.getAndIncrement();
        });

        // creating blank pageto add new ccn data
        model.setBuildingcount(model.getBuildingcount() + 1);
        TbWtCsmrInfoDTO nextdto = model.getCsmrInfoMap().get(model.getBuildingcount());
        if (nextdto == null) {
            setNewCcnDetails(model);
        } else {
            model.setCsmrInfo(nextdto);
            if(!StringUtils.isEmpty(nextdto.getRule())) {
                Long ruleId=CommonMasterUtility.lookUpIdByLookUpDescAndPrefix(nextdto.getRule(),MainetConstants.NewWaterServiceConstants.WATER_CHARGES_RULE,UserSession.getCurrent().getOrganisation().getOrgid());
                nextdto.setRule(ruleId.toString());
                }
            if(nextdto.getCsMeteredCcn()!=null) {
                nextdto.setMeterNonMeter(CommonMasterUtility.getCPDDescription(nextdto.getCsMeteredCcn(),PrefixConstants.D2KFUNCTION.ENGLISH_DESC, UserSession.getCurrent().getOrganisation().getOrgid()));
                }
            if (model.getCsmrInfo() != null && model.getCsmrInfo().getCsMeteredCcn() != null  && model.getCsmrInfo().getCsMeterId() != null) {
                 meterMas = meterMasterService.findById(model.getCsmrInfo().getCsMeterId(), UserSession.getCurrent().getOrganisation().getOrgid());
                model.setMeterMas(meterMas);
            }
        }
        model.getCsmrInfo().setCsCcnIdnId(model.getWorkflowActionDto().getApplicationId());

        ModelAndView mv = new ModelAndView("ComplianceCertificate", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    private void setNewCcnDetails(final ProcessOneModel model) {
        TbWtCsmrInfoDTO dto = model.getOldCsmrInfo();        
        dto.setApmApplicationId(null);
        dto.setCsCcn(null);
        dto.setApprovalDate(null);
        dto.setCsDate(null);
        dto.setCsCodDwzId2(null);
        dto.setCsCodDwzId3(null);
        dto.setFqID(null);
        dto.setCsSecId(null);
        dto.setCsCcnStatus(null); 
        dto.setRule(null);
        dto.setSecurityDeposit(null);
        dto.setCsEsWaterReq(null);
        dto.setCsDisCap(null);
        dto.setCsQuotaKl(null);
        dto.setSeasonalActivity(null);
        dto.setGroupCode(null);
        dto.setRateCode(null);
        dto.setMeterNonMeter(null);
        dto.setBillingRule(null);
        dto.setSewerageChrAlwd(null);
        dto.setFifo(null);
        dto.setCsFromDt(null);
        dto.setReceiptNo(null);
        dto.setCsToDt(null);
        model.setCsmrInfo(dto);
        model.setCcnStatus(null);        
        model.setMeterMas(new TbMeterMas());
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
        if(!StringUtils.isEmpty(nextdto.getRule())) {
            Long ruleId=CommonMasterUtility.lookUpIdByLookUpDescAndPrefix(nextdto.getRule(),MainetConstants.NewWaterServiceConstants.WATER_CHARGES_RULE,UserSession.getCurrent().getOrganisation().getOrgid());
            nextdto.setRule(ruleId.toString());
            }
        if(nextdto.getCsMeteredCcn()!=null) {
            nextdto.setMeterNonMeter(CommonMasterUtility.getCPDDescription(nextdto.getCsMeteredCcn(),PrefixConstants.D2KFUNCTION.ENGLISH_DESC, UserSession.getCurrent().getOrganisation().getOrgid()));
            }
        model.getCsmrInfo().setCsCcnIdnId(model.getWorkflowActionDto().getApplicationId());
        
        ModelAndView mv = new ModelAndView("ComplianceCertificate", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    private void setNewWaterApprovalDetails(final Long applicationId, final String refNo, final String taskId,
            String[] refNoArray, ProcessOneModel model, Organisation org) {
        model.setProcessFourMap(new HashMap<>(0));
        model.setSlumOrNonSlum(
                CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
        model.setServiceId(Long.valueOf(taskId));
        model.setProcessFourList(
                processOneService.getProcessFourData(applicationId.toString(), UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        ReceivableDemandEntryDTO supplementryBill = receivableDemandEntryService.getBillInfoByBillNo(refNoArray[2].toString(),
                org.getOrgid());
        model.setAttachmentList(iChecklistVerificationService.getDocumentUploadedByRefNo(refNo, org.getOrgid()));
        if (model.getAttachmentList().isEmpty()) {
            model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null, org.getOrgid())));
        }
        model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
        setProcessFourData(supplementryBill.getRefNumber());
        List<LookUp> zoneWiseBinder = tbMrdataService.fetchZoneWiseBinder(model.getCsmrInfo().getCsCodDwzId1());
        model.setFindBinderList(zoneWiseBinder);
       
    }

    private void setComplianceFormDetails(final Long applicationId, final String refNo, String[] refNoArray,
            ProcessOneModel model, Organisation org) {
        List<Object[]> pformData = waterCommonService.getPFormNumNDate(Long.valueOf(refNoArray[0].toString()),
                Long.valueOf(refNoArray[1].toString()), org.getOrgid());
        if (pformData != null && !pformData.isEmpty()) {
            String date = CommonUtility.dateToString((Date) pformData.get(0)[0]);
            String pformNo = (String) pformData.get(0)[1];
            model.getMainCompDto().setPformDate(date);
            model.getMainCompDto().setPformNo(pformNo);
        }

        List<DocumentDetailsVO> complianceDocs = adcrService.getAdcrComplianceDocsByIdnId(applicationId, refNo);
        model.setComplianceDocs(complianceDocs);

        setComplianceDetailsTableEntry(refNo, model);
    }

    private void setComplianceDetailsTableEntry(final String refNo, ProcessOneModel model) {
        List<ComplianceDetailsDto> compDtoList = processOneService.fetchComplianceFormDetails(refNo);

        List<ComplianceDetailsDto> proposedUnmeteredConnList = new ArrayList<>();
        List<ComplianceDetailsDto> disConnUnmeteredConnList = new ArrayList<>();
        List<ComplianceDetailsDto> disConnMeteredConnList = new ArrayList<>();
        List<ComplianceDetailsDto> createdConnRegiEntryList = new ArrayList<>();
        List<ComplianceDetailsDto> cutOffConnRegiEntryList = new ArrayList<>();

        if (!compDtoList.isEmpty()) {
            model.setViewMode(MainetConstants.FlagY);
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

    @RequestMapping(params = "saveComplianceCertificate", method = RequestMethod.POST)
    public ModelAndView saveComplianceCertificate(final HttpServletRequest request) {
        bindModel(request);
        ProcessOneModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        // model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.SEND_BACK);

        if (!emp.getDesignation().getDsgshortname().equals("AEWW")) {
            List<ComplianceDetailsDto> complianceList = new ArrayList<>();
            if (model.validateComplianceApproval()) {
                TbMeterMas meterMas = this.getModel().getMeterMas();
                TbWtCsmrInfoDTO csmrInfo = this.getModel().getCsmrInfo();
                csmrInfo.setCsMeterSize(meterMas.getMmMeterSizeId());
                if (meterMas.getMmMtnid() != null) {
                    meterMas.setLgIpMac(emp.getEmppiservername());
                    meterMas.setOrgid(session.getOrganisation().getOrgid());
                    meterMas.setCreateDate(new Date());
                    // meterMas.setMmInstallDate(new Date());
                    meterMas.setUserId(emp.getEmpId());
                    meterMas.setCreatedBy(meterMas.getUserId());
                } else {
                    meterMas.setOrgid(session.getOrganisation().getOrgid());
                    meterMas.setLgIpMacUpd(emp.getEmppiservername());
                    meterMas.setUpdatedDate(new Date());
                    meterMas.setUpdatedBy(emp.getEmpId());
                }
                if (model.getBuildingcount().equals(0L)) {
                    setComplianceDetails(model, session, complianceList);
                    processOneService.saveComplianceCertificate(model.getComplianceDetail(), complianceList,
                            session.getOrganisation().getOrgid(),
                            model.getWorkflowActionDto().getReferenceId());
                }
                model.calculateRateCharge(csmrInfo);
    			Map<Double, Double> result = new HashMap<>(0);
    			final WSRequestDTO requestDTO = new WSRequestDTO();
    			Organisation org = UserSession.getCurrent().getOrganisation();
    			requestDTO.setModelName(MainetConstants.PROCESS_CALCULATION_MODEL);
    			WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);

    			if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
    				final List<Object> processModel = RestClient.castResponse(response, AquaProcessCalculation.class);
    				final AquaProcessCalculation processCalModel = (AquaProcessCalculation) processModel.get(0);
    				final WSRequestDTO taxRequestDto = new WSRequestDTO();
    				processCalModel.setOrgId(org.getOrgid());
    				processCalModel.setUsageSubtype3(CommonMasterUtility
    						.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
    				processCalModel.setBillingStartDate(new Date().getTime());
    				processCalModel.setBillingEndDate(new Date().getTime());
    				processCalModel.setFactor1("SD");
    				String factor2 = String.valueOf(CommonMasterUtility.getHierarchicalLookUp(csmrInfo.getCsTrmGroup1(), org).getDescLangFirst());
    				String slumNonSlum = String.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(csmrInfo.getSlumNonSlum(), org).getDescLangFirst());
    				
    				if (slumNonSlum.equalsIgnoreCase("Slum")) {
    					if (factor2.equalsIgnoreCase("Domestic")) {
    						processCalModel.setFactor2("SD");
    					} else {
    						processCalModel.setFactor2(factor2);
    					}
    				} else {
    					if (factor2.equalsIgnoreCase("Domestic")) {
    						processCalModel.setFactor2(MainetConstants.Water.RESIDENCIAL_CODE);
    					} else if (factor2.equalsIgnoreCase("Industrial")) {
    						processCalModel.setFactor2(MainetConstants.Water.COMMERCIAL_CODE);
    					} else {
    						processCalModel.setFactor2(factor2);
    					}
    				}
    				processCalModel.setDischargeLitre(csmrInfo.getCsDisCap());
    				processCalModel.setWaterRequirement(csmrInfo.getCsEsWaterReq());
    				processCalModel.setConnecionSize(String.valueOf(CommonMasterUtility
    						.getNonHierarchicalLookUpObject(csmrInfo.getCsCcnSize(), org).getLookUpCode()));
    				processCalModel.setRule(CommonMasterUtility
    						.getNonHierarchicalLookUpObject(Long.valueOf(csmrInfo.getRule()), org).getDescLangFirst());
    				processCalModel.setRate(model.getRateCharge());

    				if (model.getTaxList() != null && !model.getTaxList().isEmpty()) {
    					model.getTaxList().forEach(taxes -> {
    						String taxNameCode = CommonMasterUtility
    								.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org).getLookUpCode();
    						if (MainetConstants.NewWaterServiceConstants.DFPC.equals(taxNameCode)) {
    							processCalModel.setTaxCode(taxes.getTaxCode());
    						}
    					});
    				}
    				taxRequestDto.setDataModel(processCalModel);
    				final WSResponseDTO res = RestClient.callBRMS(taxRequestDto,
    						ServiceEndpoints.BRMSMappingURL.AQUA_PROCESS_CAL_URL);
    				if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
    					final List<Object> output = RestClient.castResponse(res, AquaProcessCalculation.class);
    					final AquaProcessCalculation outResult = (AquaProcessCalculation) output.get(0);
    					result.put(outResult.getRate(), outResult.getResult());
    					String amount = String.valueOf(Math.round(outResult.getResult()));    					
						if (model != null && model.getSdAmount() != null) {
							if (model.getSdAmount() == MainetConstants.CommonConstant.ZERO_LONG) {
								model.addValidationError("Security Deposit Amount cannot be zero");
								ModelAndView mv = new ModelAndView("ComplianceCertificate", "command", model);
								mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
								return mv;
							}
							// SecurityDeposit Validation Commented- Told by Ganesh Sir
							/*
							 * if (outResult.getResult() != model.getSdAmount()) { model.
							 * addValidationError("Entered Security Deposit Amount should not be more or less then Rs."
							 * +amount+ MainetConstants.WHITE_SPACE + "so not valid to Proceed");
							 * ModelAndView mv = new ModelAndView("ComplianceCertificate", "command",
							 * model); mv.addObject(BindingResult.MODEL_KEY_PREFIX +
							 * MainetConstants.FORM_NAME, getModel().getBindingResult()); return mv; }
							 */
						}
    				}
    			}

                processOneService.saveComplianceApprovalProcess(model.getCsmrInfo(), model.getMeterMas(),
                        model.getServiceId(), emp.getEmpId(), session.getOrganisation(),
                        model.getWorkflowActionDto().getReferenceId(), null);
            } else {
                ModelAndView mv = new ModelAndView("ComplianceCertificate", "command", model);
                mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
                return mv;
            }
        }

        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
            this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
        }
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), emp,
                model.getWorkflowActionDto(), model.getServiceId());
        model.setSuccessMessage("Your Action Saved SuccessFuly");
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));

    }
    
    
    @RequestMapping(params = "sendSmsEmail", method = RequestMethod.POST)
    public ModelAndView sendSMSEmailToCitizen(final HttpServletRequest request) {
        bindModel(request);
        ProcessOneModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE);// Explicitly set as forward to employee to capture the remark and assign to
                                                                                                                  // same employee and citizen
        model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
        model.getWorkflowActionDto().setForwardToEmployee(session.getEmployee().getEmpId().toString());
        model.getWorkflowActionDto().setEmpId(session.getEmployee().getEmpId());
        
        String breakSyntax="<br>";
        final StringBuilder remark = new StringBuilder("");
        if(!model.getCompRejectionRemarkDto().isEmpty()) {
            Long count = 1l;            
            for(TbWtComplianceRejectionDto dto :model.getCompRejectionRemarkDto()){
                if (dto.getComFormId() == null) {
                    dto.setComFormRefNo(model.getWorkflowActionDto().getReferenceId());
                    dto.setIdnId(model.getWorkflowActionDto().getApplicationId());
                    dto.setOrgId(session.getOrganisation().getOrgid());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setCreatedDate(new Date());
                    dto.setCreatedBy(session.getEmployee().getEmpId());
                    dto.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    dto.setUpdatedDate(new Date());
                    dto.setUpdatedBy(session.getEmployee().getEmpId());
                    dto.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
                if(MainetConstants.FlagY.equals(dto.getFlag())){
                    remark.append(count.toString()).append(MainetConstants.operator.DOT).append(dto.getRemark()).append("<br> ");
                    count++;
                }
            }
        }
        model.setRemark(breakSyntax.concat(remark.toString()));
        model.getWorkflowActionDto().setComments(model.getRemark());
        processOneService.saveCompRejectionRemarks(model.getCompRejectionRemarkDto());
        String message = processOneService.complianceDocumentRejectionNotification(model.getCsmrInfo(), session.getOrganisation(),
                session.getEmployee().getEmpId(), model.getRemark());
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),
                model.getWorkflowActionDto(), model.getServiceId());
        model.setSuccessMessage("Your Action Saved Successfully. SMS/Email Triggred with message - > " + message);
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));

    }

    private void setComplianceDetails(ProcessOneModel model, UserSession session, List<ComplianceDetailsDto> complianceList) {
        ComplianceDetailsDto dto = model.getMainCompDto();
        if (dto.getDecisionFlag() != null) {
            if (dto.getMainMSize() != null) {
                dto.setDecisionFlag(MainetConstants.NewWaterServiceConstants.CONSULTANT);
            } else {
                dto.setDecisionFlag(MainetConstants.NewWaterServiceConstants.MCGM);
            }
            if (dto.getCompId() == null || dto.getCompId() <= 0) {
                dto.setCreateDate(new Date());
                dto.setCreatedBy(session.getEmployee().getEmpId());
                dto.setLpIpMac(session.getEmployee().getEmppiservername());
            } else {
                dto.setUpdateDate(new Date());
                dto.setUpdatedBy(session.getEmployee().getEmpId());
                dto.setLpIPMacUpd(session.getEmployee().getEmppiservername());
            }
            dto.setIsDeleted(MainetConstants.FlagN);
            dto.setMeterTypeFlag(MainetConstants.FlagC);
            dto.setRefNo(model.getWorkflowActionDto().getReferenceId());
            model.setMainCompDto(dto);
            complianceList.add(dto);
        }

        model.getDisConnUnmeteredConnList().forEach(tr -> {
            if (tr.getCnSize() != null) {
                if (tr.getCompId() == null || tr.getCompId() <= 0) {
                    tr.setCreateDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLpIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdateDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLpIPMacUpd(session.getEmployee().getEmppiservername());
                }
                // tr.setIsDeleted(MainetConstants.FlagN);
                tr.setMeterTypeFlag(MainetConstants.FlagU);
                tr.setDecisionFlag(MainetConstants.NewWaterServiceConstants.CONSULTANT);
                tr.setRefNo(model.getWorkflowActionDto().getReferenceId());
                complianceList.add(tr);
            }
        });
        model.getDisConnMeteredConnList().forEach(tr -> {
            if (tr.getCnSize() != null) {
                if (tr.getCompId() == null || tr.getCompId() <= 0) {
                    tr.setCreateDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLpIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdateDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLpIPMacUpd(session.getEmployee().getEmppiservername());
                }
                // tr.setIsDeleted(MainetConstants.FlagN);
                tr.setMeterTypeFlag(MainetConstants.FlagM);
                tr.setDecisionFlag(MainetConstants.NewWaterServiceConstants.CONSULTANT);
                tr.setRefNo(model.getWorkflowActionDto().getReferenceId());
                complianceList.add(tr);
            }
        });
        model.getProposedUnmeteredConnList().forEach(tr -> {
            if (tr.getCnSize() != null) {
                if (tr.getCompId() == null || tr.getCompId() <= 0) {
                    tr.setCreateDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLpIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdateDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLpIPMacUpd(session.getEmployee().getEmppiservername());
                }
                // tr.setIsDeleted(MainetConstants.FlagN);
                tr.setMeterTypeFlag(MainetConstants.FlagP);
                tr.setDecisionFlag(MainetConstants.NewWaterServiceConstants.CONSULTANT);
                tr.setRefNo(model.getWorkflowActionDto().getReferenceId());
                complianceList.add(tr);
            }
        });
        model.getCreatedConnRegiEntryList().forEach(tr -> {
            if (tr.getCnSize() != null) {
                if (tr.getCompId() == null || tr.getCompId() <= 0) {
                    tr.setCreateDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLpIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdateDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLpIPMacUpd(session.getEmployee().getEmppiservername());
                }
                // tr.setIsDeleted(MainetConstants.FlagN);
                tr.setMeterTypeFlag(MainetConstants.FlagE);
                tr.setDecisionFlag(MainetConstants.NewWaterServiceConstants.CONSULTANT);
                tr.setRefNo(model.getWorkflowActionDto().getReferenceId());
                complianceList.add(tr);
            }
        });
        model.getCutOffConnRegiEntryList().forEach(tr -> {
            if (tr.getCnSize() != null) {
                if (tr.getCompId() == null || tr.getCompId() <= 0) {
                    tr.setCreateDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLpIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdateDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLpIPMacUpd(session.getEmployee().getEmppiservername());
                }
                // tr.setIsDeleted(MainetConstants.FlagN);
                tr.setMeterTypeFlag(MainetConstants.FlagD);
                tr.setDecisionFlag(MainetConstants.NewWaterServiceConstants.CONSULTANT);
                tr.setRefNo(model.getWorkflowActionDto().getReferenceId());
                complianceList.add(tr);
            }
        });

    }
    
    @RequestMapping(params = "fetchConSizenMeterSize", method = RequestMethod.POST)
    public @ResponseBody Object[] fetchReceiptData(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "csCcn") String csCcn) {
        return processOneService.fetchConSizenMeterSize(csCcn);
    }

    @RequestMapping(params = "deletedRow", method = RequestMethod.POST)
    public @ResponseBody void deletedESC(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRowId") String deletedRow,
            @RequestParam(value = "deletedRowIndex") int deletedRowIndex) {
        this.getModel().bind(httpServletRequest);

        if ("unmetered".equals(deletedRow) || "disConUnmetered".equals(deletedRow)) {
            if (this.getModel().getDisConnUnmeteredConnList().get(deletedRowIndex) != null) {
                this.getModel().getDisConnUnmeteredConnList().get(deletedRowIndex).setIsDeleted(MainetConstants.Y_FLAG);
            }
        }
        if ("metered".equals(deletedRow) || "disConMetered".equals(deletedRow)) {
            if (this.getModel().getDisConnMeteredConnList().get(deletedRowIndex) != null) {
                this.getModel().getDisConnMeteredConnList().get(deletedRowIndex).setIsDeleted(MainetConstants.Y_FLAG);
            }
        }
        if ("proUnmetered".equals(deletedRow)) {
            if (this.getModel().getProposedUnmeteredConnList().get(deletedRowIndex) != null) {
                this.getModel().getProposedUnmeteredConnList().get(deletedRowIndex).setIsDeleted(MainetConstants.Y_FLAG);
            }
        }
        if ("connEntry".equals(deletedRow)) {
            if (this.getModel().getCreatedConnRegiEntryList().get(deletedRowIndex) != null) {
                this.getModel().getCreatedConnRegiEntryList().get(deletedRowIndex).setIsDeleted(MainetConstants.Y_FLAG);
            }
        }
        if ("cutOffEntry".equals(deletedRow)) {
            if (this.getModel().getCutOffConnRegiEntryList().get(deletedRowIndex) != null) {
                this.getModel().getCutOffConnRegiEntryList().get(deletedRowIndex).setIsDeleted(MainetConstants.Y_FLAG);
            }
        }

    }

    private void setProcessFourData(String processFourId) {
        ProcessOneModel model = this.getModel();
        AtomicDouble waterReqmt = new AtomicDouble(0);
        ProcessFourDTO dto = processOneService.fetchProcessFourByMasterId(Long.valueOf(processFourId),
                UserSession.getCurrent().getOrganisation());
        if (dto.getDesign() != null && model.getCsmrInfo().getCsDisCap()==null) {
            model.getCsmrInfo().setCsDisCap(dto.getDesign().getConnDc());
            if(dto.getDesign().getSuggSizeOfConn()!=null && dto.getDesign().getSuggSizeOfConn().contains("*")) {
                String[] data = dto.getDesign().getSuggSizeOfConn().split("\\*");
                if(data.length==3) {
                    Long lookupId=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(data[2], PrefixConstants.WATERMODULEPREFIX.CSZ, UserSession.getCurrent().getOrganisation().getOrgid());
                    if(lookupId!=null)
                    model.getCsmrInfo().setCsCcnSize(lookupId);
                }
            }            
        } 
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
        if(model.getCsmrInfo().getCsEsWaterReq()==null) {
        model.getCsmrInfo().setCsEsWaterReq(waterReqmt.get());
        model.getCsmrInfo().setCsQuotaKl(Math.round((waterReqmt.get() / 1000) * 10));
        }
    }
    
    @RequestMapping(params = "saveOldComplianceCertificate", method = RequestMethod.POST)
    public ModelAndView saveOldComplianceCertificate(final HttpServletRequest request) {
        bindModel(request);
        ProcessOneModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.APPROVED);
        processOneService.saveOldComplianceCertificate(model.getComplianceDetail(), session.getOrganisation().getOrgid(),
                String.valueOf(model.getApmApplicationId()));
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
        model.setSuccessMessage("Compliance Certificate saved.");
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
    }
    
    @RequestMapping(params = "rejectNProceedForward", method = RequestMethod.POST)
    public ModelAndView rejectNProceedForward(final HttpServletRequest request) {
        bindModel(request);
        ProcessOneModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        model.getWorkflowActionDto().setDecision(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE);// Explicitly set as forward to employee to capture the remark 
        model.getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);        
        if(!model.getCompRejectionRemarkDto().isEmpty()) {
            model.getCompRejectionRemarkDto().forEach(dto -> {
                if (dto.getComFormId() == null) {
                    dto.setComFormRefNo(model.getWorkflowActionDto().getReferenceId());
                    dto.setIdnId(model.getWorkflowActionDto().getApplicationId());
                    dto.setOrgId(session.getOrganisation().getOrgid());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setCreatedDate(new Date());
                    dto.setCreatedBy(session.getEmployee().getEmpId());
                    dto.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    dto.setUpdatedDate(new Date());
                    dto.setUpdatedBy(session.getEmployee().getEmpId());
                    dto.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
            });
        }
        processOneService.saveCompRejectionRemarks(model.getCompRejectionRemarkDto());
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(), session.getEmployee(),model.getWorkflowActionDto(), model.getServiceId());
        model.setSuccessMessage("Your Action Saved SuccessFuly");
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));

    }
    
    @RequestMapping(params = "fetchPlumberData", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, String> fetchPlumberData(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam("plumberId") Long plumID) {
        Map<String, String> details = new HashMap<>();
        getModel().getPlumberList().forEach(plum -> {
            if (plum.getPlumberId().equals(plumID)) {
                details.put(plum.getPlumContactNo(), plum.getEmailId());
            }
        });
        return details;
    }
    
    @RequestMapping(params = "validateMeterSizeOrConnSize", method = RequestMethod.POST)
    public @ResponseBody boolean validateMeterSizeOrConnSize(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
			@RequestParam(value = "meterSize") String meterSize, @RequestParam(value = "csCcnSize") String csCcnSize) {
    	boolean status = false;
		Organisation org = UserSession.getCurrent().getOrganisation();

		List<LookUp> ccnSizeLookpupList = CommonMasterUtility.lookUpListByPrefix("CSZ", org.getOrgid());
		List<Long> ccnSizeList = new ArrayList<>();
		for (LookUp lookUp : ccnSizeLookpupList) {
			ccnSizeList.add(Long.valueOf(lookUp.getLookUpCode()));
		}
		Collections.sort(ccnSizeList);

		int currentIndex = ccnSizeList.indexOf(Long.valueOf(meterSize));
		
		Long plustwoSizeMeterSz = 0l;
		Long plusThreeSizeMeterSz =0l;
		Long zeroIndexSizeMeterSz =0l;
		Long lastIndexCcnSz=0l;
		Long lastIndexCcnMinusTwo=0l;
		Long lastIndexCcnMinusThree=0l;
		Long minusOneSizeMeterSz =0l;
		Long plusOneSizeMeterSz =0l;
		Long fourtyMeterSz =0l;
		
		
		int lastIndex =ccnSizeList.size();
		int lastIndexMinusone= lastIndex - 1;
		int lastIndexMinusTwo= lastIndex - 2;
		int lastIndexMinusThree= lastIndex - 3;
		
		Long meterSize1 = Long.valueOf(meterSize);
		
		if(!csCcnSize.equals("32")) {
		
		if(meterSize1==15) {
			plustwoSizeMeterSz = ccnSizeList.get(currentIndex+2);
		}else if(meterSize1==25) {
			zeroIndexSizeMeterSz = ccnSizeList.get(0);
		}else if(meterSize1==40 && csCcnSize.equals("25")) {
		   return true;
		}else if(meterSize1==600 && csCcnSize.equals("500")) {
			return true;
		}else if(meterSize1==600 && csCcnSize.equals("750")) {
			return true;
		}else if(meterSize1==800 && csCcnSize.equals("750")) {
			return true;
		}else if(meterSize1==750 && csCcnSize.equals("750")) {
			return true;
		}else if(meterSize1==500 && csCcnSize.equals("500")) {
			return true;
		}else if(meterSize1==500 && csCcnSize.equals("450")) {
			return true;
		}else if(meterSize1==750) {
			lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
		}else if(meterSize1==800) {
			lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
		}else if(meterSize1==800 && csCcnSize.equals("450")) {
			return true;
		}else if(meterSize1==32 && csCcnSize.equals("25")) {
			return false;
		}else if(meterSize1==25 && csCcnSize.equals("40")) {
			return true;
		}
		
		
		if(meterSize1 !=32 && meterSize1 !=600 && meterSize1 !=750 && meterSize1 !=800 && currentIndex !=-1) {
		if(!csCcnSize.equals("40")) {
		plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 1);
		}else {
			plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 2);
		}
		if(currentIndex !=0) {
		minusOneSizeMeterSz = ccnSizeList.get(currentIndex - 1);
		}
		}
	    if(meterSize1==15 && csCcnSize.equals("25")) {
	    	plustwoSizeMeterSz=0l;
			return false;
		}
		
		Long meterSz = Long.valueOf(meterSize);
		Long ccnSize = Long.valueOf(csCcnSize);
	
		if(meterSz !=0) {
        	
        if(meterSize1 !=500 && !csCcnSize.equals("750")) {
    	if (meterSz.equals(ccnSize) || ccnSize.equals(minusOneSizeMeterSz) || ccnSize.equals(plusOneSizeMeterSz) || ccnSize.equals(plustwoSizeMeterSz) || ccnSize.equals(plusThreeSizeMeterSz) ||ccnSize.equals(zeroIndexSizeMeterSz) ||ccnSize.equals(lastIndexCcnSz) ||ccnSize.equals(lastIndexCcnMinusTwo)||ccnSize.equals(lastIndexCcnMinusThree)) {
			return true;
		   }
        }
		}
        
		}else {
			Long meterSz = Long.valueOf(meterSize);
			
			fourtyMeterSz=ccnSizeList.get(4);
			if(meterSz.equals(fourtyMeterSz)) {
				return true;
				
			}
			
		   }

		return status;
	}
}
