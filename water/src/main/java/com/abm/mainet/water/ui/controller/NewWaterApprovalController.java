package com.abm.mainet.water.ui.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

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
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.CommonUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.datamodel.GroupCodeRateCode;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.ComplianceDetailsDto;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.service.MeterCutOffRestorationService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMeterMasService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;
import com.google.common.util.concurrent.AtomicDouble;

@Primary
@Controller
@RequestMapping("/NewWaterApproval.html")
public class NewWaterApprovalController extends AbstractFormController<ProcessOneModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private IFileUploadService fileUpload;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Autowired
    private NewWaterConnectionService waterService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private BRMSCommonService brmsCommonService;

    @Autowired
    private ProcessOneService processOneService;

    @Resource
    private IReceiptEntryService iReceiptEntryService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private MeterCutOffRestorationService meterService;

    @Autowired
    private TbMeterMasService meterMasterService;

    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Autowired
    private AutoDcrRequestService adcrService;
    
    @Autowired
    private TbTaxMasService tbTaxMasService;

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView waterApproval(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId, @RequestParam("refNo") final String refNo,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        String[] refNoArray = refNo.split("[/]");
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.getWorkflowActionDto().setReferenceId(refNo);
        model.setProcessFourMap(new HashMap<>(0));
        model.setTaskName("APPROVAL"); //to enable connection date as same jsp used in compliance and new water approval
        model.setServiceId(Long.valueOf(taskId));
        
        
        String bpmVersionId = waterCommonService.getBPMDeploymentVesionBytaskId(actualTaskId);
        String oldBpmVersionId= ApplicationSession.getInstance().getMessage("aqua.new.water.old.bpm.version"); 
        if (!oldBpmVersionId.equals(bpmVersionId)) {
            model.setOldBpmVersion(false);
            model.setCsmrInfo(waterService.getNewWaterApprovalDeatilsByAppId(applicationId, refNo, org.getOrgid()));
            model.setOldCsmrInfo(new TbWtCsmrInfoDTO());

            model.setBuildingcount(0l);// using variable from process four to store current page csmrinfo in case of multiple ccn
                                       // generated from single pform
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
            setCcnMasterDetails(model, org.getOrgid(), model.getCsmrInfo());
            setComplianceFormDetails(refNo, refNoArray, model, org);

            if (model.getCsmrInfo().getCsMeteredCcn() != null && refNo.equals(model.getCsmrInfo().getRemark())) {
                if (model.getCsmrInfo().getCsMeterId() != null) {
                    TbMeterMas meterMas = meterMasterService.findById(model.getCsmrInfo().getCsMeterId(), org.getOrgid());
                    model.setMeterMas(meterMas);
                }
            }
            model.getCsmrInfo().setCsCcnIdnId(model.getWorkflowActionDto().getApplicationId());
            model.setViewMode(MainetConstants.FlagY);

        }else {
            model.setOldBpmVersion(true);
            model.setCsmrInfo(waterCommonService.fetchApplicationForApproval(applicationId, org.getOrgid()));
            model.setSlumOrNonSlum(CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org).getLookUpCode());
            model.setViewMode(MainetConstants.FlagN);
        }
     
        model.setApplicationType(CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getLookUpCode());        
        setNewWaterApprovalDetails(applicationId, refNo, taskId, refNoArray, model, org);      
        return defaultResult();
    }

    private void setNewWaterApprovalDetails(final Long applicationId, final String refNo, final String taskId,
            String[] refNoArray, ProcessOneModel model, Organisation org) {
        model.setProcessFourList(
                processOneService.getProcessFourData(applicationId.toString(), UserSession.getCurrent().getOrganisation()));
        model.getProcessFourList().forEach(processFourDTO -> {
            model.getProcessFourMap().put(processFourDTO.getProcess4Master().getAbmProc4iId(), processFourDTO);
        });
        model.setAttachmentList(iChecklistVerificationService.getDocumentUploadedByRefNo(refNo, org.getOrgid()));
        if (model.getAttachmentList().isEmpty()) {
            model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(applicationId, null, org.getOrgid())));
        }
        model.getServiceShortName(Long.valueOf(taskId), org.getOrgid());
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
        if (dto.getDesign() != null && model.getCsmrInfo().getCsDisCap() == null) {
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
                model.getCsmrInfo().getLocId(), binder, folio);//Defect. #124772
        return zoneWisefolio;
    }

    @RequestMapping(params = "validateMeter", method = RequestMethod.POST)
    public @ResponseBody String validateMeter(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
            @RequestParam(value = "meterNo") String meterNo, @RequestParam(value = "meterOwnerShip") Long meterOwnership,
            @RequestParam(value = "meterMake") String meterMake, @RequestParam(value = "meterSize") Long meterSize,
            @RequestParam(value = "csId") Long csId, @RequestParam(value = "meterYearId", required = false) Long meterYearId) {
        return meterService.getMeterDetailForNewConnection(meterOwnership, meterMake, meterSize, meterNo, csId, meterYearId);
    }

    @RequestMapping(params = "callBRMSForRateGroup", method = RequestMethod.POST)
    public @ResponseBody GroupCodeRateCode callBRMSForRateGroup(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value = "rule") Long rule,
            @RequestParam(value = "ccnStatus") String ccnStatus) {
        GroupCodeRateCode groupCodeModel = null;
        final ProcessOneModel model = getModel();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.GROUP_RATE_CODE_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, GroupCodeRateCode.class);
            groupCodeModel = (GroupCodeRateCode) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            groupCodeModel.setCcnType(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), org)
                            .getDescLangFirst());
            groupCodeModel.setCcnTypeCategory(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1(), org).getDescLangFirst());
            if (MainetConstants.AquaConnectionSatus.CP.equals(ccnStatus)
                    || MainetConstants.AquaConnectionSatus.CPX.equals(ccnStatus)) {
                groupCodeModel.setCcnStatus(MainetConstants.AquaConnectionSatus.CP);
            }
            if (model.getSlumOrNonSlum().equals(MainetConstants.FlagN)) {
                groupCodeModel.setCcnCategory(
                        CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1(), org).getDescLangFirst());
            } else {
                String trm = CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1(), org).getLookUpCode();
                if (trm.equals(MainetConstants.FlagR)) {
                    List<LookUp> lookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TRF, 1, org);
                    for (LookUp look : lookup) {
                        if (look.getLookUpCode().equals(MainetConstants.FlagD)) {
                            groupCodeModel.setCcnCategory(look.getDescLangFirst());
                            break;
                        }
                    }

                } else if (trm.equals(MainetConstants.NON_RESIDENTIAL)) {
                    List<LookUp> lookup = CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TRF, 1, org);
                    for (LookUp look : lookup) {
                        if (look.getLookUpCode().equals(MainetConstants.FlagC)) {
                            groupCodeModel.setCcnCategory(look.getDescLangFirst());
                            break;
                        }
                    }
                } else {
                    groupCodeModel.setCcnCategory(CommonMasterUtility
                            .getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1(), org).getDescLangFirst());
                }
            }
            groupCodeModel.setGroupCategory(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getGroupCategory(), org)
                            .getDescLangFirst());
            groupCodeModel.setRule(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(rule, org)
                            .getDescLangFirst());
            groupCodeModel.setOrgId(org.getOrgid());
            taxRequestDto.setDataModel(groupCodeModel);
            final WSResponseDTO res = RestClient.callBRMS(taxRequestDto,
                    ServiceEndpoints.BRMSMappingURL.AQUA_GROUPCODE_RATECODE_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, GroupCodeRateCode.class);
                groupCodeModel = (GroupCodeRateCode) output.get(0);
            }
        }
        return groupCodeModel;

    }

    @RequestMapping(params = "validateCCnLink", method = RequestMethod.POST)
    public @ResponseBody String validateCCnLink(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
            @RequestParam(value = "ccn") String ccn, @RequestParam(value = "ccnStatus") String ccnStatus) {
        TbWtCsmrInfoEntity water = waterService.fetchFamilyConnection(ccn);
        String ccnStatusNew = "";
        int count = 1;
        if (water != null && water.getCsCcnStatus().matches("M[A-Z].*")) {
            String status = water.getCsCcnStatus().substring(0, water.getCsCcnStatus().length() - 2);
            if (!(status.equals(MainetConstants.CCN_STATUS.MAIN) && ccnStatus.equals(MainetConstants.CCN_STATUS.MAIN))
                    && !(status.matches("M[A-Z&&[^N]].*") && ccnStatus.matches("M[A-Z].*"))) {
                for (TbWtCsmrInfoEntity entity : water.getParentList()) {
                    if (entity.getCsCcnStatus().contains(ccnStatus)) {
                        count++;
                    }
                }
                if (count <= 9) {
                    ccnStatusNew = ccnStatus + MainetConstants.ZERO + count;
                } else {
                    ccnStatusNew = ccnStatus + count;
                }
            }
        }
        return ccnStatusNew;
    }

    @RequestMapping(params = "fetchReceiptData", method = RequestMethod.POST)
    public @ResponseBody Object[] fetchReceiptData(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo) {
        return iReceiptEntryService.fetchReceiptDataByReceiptNo(receiptNo);
    }
    
    @RequestMapping(params = "validateSD", method = RequestMethod.POST)
	public @ResponseBody Map<String, String> validateSD(HttpServletRequest httpServletRequest,
			HttpServletResponse httpServletResponse, @RequestParam(value = "receiptNo") String receiptNo,
			@RequestParam(value = "sdAmount") Long sdAmount) {

		Organisation org = UserSession.getCurrent().getOrganisation();
		ProcessOneModel model = this.getModel();
		model.setSdAmount(sdAmount);
		List<TbTaxMas> taxList = tbTaxMasService.findAll();
		model.setTaxList(taxList);

		Set<String> taxIds = new HashSet<>();
		List<Object[]> taxWiseData = new ArrayList<>();
		Map<String, String> response = new HashMap<>();

		if (taxList != null && !taxList.isEmpty()) {
			for (TbTaxMas taxes : taxList) {
				String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
						.getLookUpCode();
				if (MainetConstants.NewWaterServiceConstants.DFPC.equals(taxNameCode)) {
					String taxId = String.valueOf(taxes.getTaxId());
					taxIds.add(taxId);
				}
			}

			if (!taxIds.isEmpty()) {
				taxWiseData = iReceiptEntryService.fetchReceiptDataByReceiptNoandTaxIds(receiptNo,
						new ArrayList<>(taxIds));
			}

			if (taxWiseData == null || taxWiseData.isEmpty()) {
				response.put("validationError", "Security Deposit against given receipt number is not present");
				return response;
			}
		}

		Double sdTotalAmount = iReceiptEntryService.findTotalSDByReceiptNo(receiptNo);
		if (sdTotalAmount == null) {
			sdTotalAmount = 0.0;
		}
		sdTotalAmount += model.getSdAmount();

		if (!taxWiseData.isEmpty() && taxWiseData.get(0).length > 0) {
			Object[] taxValue = taxWiseData.get(0);
			BigDecimal taxAmountBD = (BigDecimal) taxValue[0];
			Double taxAmount = taxAmountBD.doubleValue();

			//SecurityDeposit Validation Commented- Told by Ganesh Sir
			/*
			 * if (sdTotalAmount > taxAmount) { response.put("validationError",
			 * "The total security deposit amount exceeds the receipt security deposit amount."
			 * ); return response; }
			 */
		}
		response.put("validationError", "");
		return response;
	}
    
    @RequestMapping(method = RequestMethod.POST, params = "openNextPageDetail")
    public ModelAndView openNextPageDetail(final HttpServletRequest httpServletRequest) {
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
            model.getCsmrInfoList().add(dto);

            TbWtCsmrInfoDTO generatedCcn = processOneService.saveComplianceApprovalProcess(dto, model.getMeterMas(), model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(),
                    model.getWorkflowActionDto().getReferenceId(), MainetConstants.FlagA);
            model.setCsCcn(generatedCcn.getCsCcn());

            model.setCsmrInfoList(waterService.getNewWaterApprovalDeatilsByRefId(model.getWorkflowActionDto().getApplicationId(),model.getWorkflowActionDto().getReferenceId(), session.getOrganisation().getOrgid()));
            AtomicLong count = new AtomicLong(0);
            model.getCsmrInfoList().forEach(csmrInfoDto -> {
                model.getCsmrInfoMap().put(count.get(), csmrInfoDto);
                count.getAndIncrement();
            });

            // creating blank pageto add new ccn data
            model.setBuildingcount(model.getBuildingcount() + 1);
            TbWtCsmrInfoDTO nextdto = model.getCsmrInfoMap().get(model.getBuildingcount());
            TbWtCsmrInfoDTO mainCcnDto = model.getCsmrInfoMap().get(0L);
            if (nextdto == null) {
                setNewCcnDetails(model);
            } else {
                model.setCsmrInfo(nextdto);
                if(StringUtils.isEmpty(nextdto.getCsLink()) && !mainCcnDto.getCsCcn().equals(nextdto.getCsCcn())){
                    model.getCsmrInfo().setCsLink(mainCcnDto.getCsCcn());
                }
                if (!StringUtils.isEmpty(nextdto.getRule())) {
                    Long ruleId = CommonMasterUtility.lookUpIdByLookUpDescAndPrefix(nextdto.getRule(),
                            MainetConstants.NewWaterServiceConstants.WATER_CHARGES_RULE,
                            UserSession.getCurrent().getOrganisation().getOrgid());
                    nextdto.setRule(ruleId.toString());
                }
                if (nextdto.getCsMeteredCcn() != null) {
                    nextdto.setMeterNonMeter(CommonMasterUtility.getCPDDescription(nextdto.getCsMeteredCcn(),
                            PrefixConstants.D2KFUNCTION.ENGLISH_DESC, UserSession.getCurrent().getOrganisation().getOrgid()));
                }
                if (model.getCsmrInfo() != null && model.getCsmrInfo().getCsMeteredCcn() != null  && model.getCsmrInfo().getCsMeterId() != null) {
                    meterMas = meterMasterService.findById(model.getCsmrInfo().getCsMeterId(), UserSession.getCurrent().getOrganisation().getOrgid());
                   model.setMeterMas(meterMas);
               }
            }
            model.getCsmrInfo().setCsCcnIdnId(model.getWorkflowActionDto().getApplicationId());
        
        ModelAndView mv = new ModelAndView("NewWaterApproval", "command", model);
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
        
        ModelAndView mv = new ModelAndView("NewWaterApproval", "command", model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveApproval")
    public ModelAndView saveApproval(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
            if (model.validateNewWaterApproval(MainetConstants.FlagA)) {
                /*
                 * TbMeterMas meterMas = this.getModel().getMeterMas();
                 * meterMas.setLgIpMac(session.getEmployee().getEmppiservername());
                 * meterMas.setOrgid(session.getOrganisation().getOrgid()); meterMas.setCreateDate(new Date());
                 * meterMas.setMmInstallDate(new Date()); meterMas.setUserId(session.getEmployee().getEmpId());
                 * meterMas.setCreatedBy(meterMas.getUserId());
                 */

                TbWtCsmrInfoDTO csmrinfo = processOneService.saveComplianceApprovalProcess(model.getCsmrInfo(), model.getMeterMas(),
                        model.getServiceId(), emp.getEmpId(), session.getOrganisation(),
                        model.getWorkflowActionDto().getReferenceId(), MainetConstants.FlagA);
                waterService.sendDataToMyBMCAPP(csmrinfo.getCsCcn(), MainetConstants.FlagC);
                model.setSuccessMessage("Approval Done Successfully.Connection No:" + csmrinfo.getCsCcn()
                        + "  Please Note this CCN for generation of Additional Submeter CCN");

            } else {
                ModelAndView mv = new ModelAndView("NewWaterApproval", "command", model);
                mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
                return mv;
            }
        } else if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
            model.setSuccessMessage("Application is send back SuccessFully");
        }
        Long actualOwner = waterCommonService.getActualOwnerByTaskId(model.getWorkflowActionDto().getTaskId());
        if(actualOwner !=null){
            emp.setEmpId(actualOwner);
        }
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),emp, model.getWorkflowActionDto(), model.getServiceId());
        return jsonResult(JsonViewObject.successResult(model
                .getSuccessMessage()));
    }
    
    
    @RequestMapping(method = RequestMethod.POST, params = "saveOldApproval")
    public ModelAndView saveOldApproval(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        UserSession session = UserSession.getCurrent();
        if (model.validateNewWaterApproval(MainetConstants.FlagR)) {
            TbMeterMas meterMas = this.getModel().getMeterMas();
            meterMas.setLgIpMac(session.getEmployee().getEmppiservername());
            meterMas.setOrgid(session.getOrganisation().getOrgid());
            meterMas.setCreateDate(new Date());
            //meterMas.setMmInstallDate(new Date());
            meterMas.setUserId(session.getEmployee().getEmpId());
            meterMas.setCreatedBy(meterMas.getUserId());
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            TbWtCsmrInfoDTO csmrinfo = processOneService.saveApprovalProcess(model.getCsmrInfo(), model.getMeterMas(),
                    model.getServiceId(), session.getEmployee().getEmpId(), session.getOrganisation(),
                    model.getWorkflowActionDto().getReferenceId());
            waterService.sendDataToMyBMCAPP(csmrinfo.getCsCcn(), MainetConstants.FlagC);
           
            model.setSuccessMessage("Approval Done Successfully.Connection No:" + csmrinfo.getCsCcn()
                    + "  Please Note this CCN for generation of Additional Submeter CCN");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("NewWaterApproval", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }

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
