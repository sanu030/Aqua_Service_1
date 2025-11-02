package com.abm.mainet.water.ui.controller;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.brms.datamodel.CheckListModel;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.dto.AmrDepreciationDTO;
import com.abm.mainet.water.service.AmrDepreciationService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.ui.model.AmrDepreciationModel;

@Controller
@RequestMapping(value = { "/amrDepreciation.html", "amrDepreciation1.html" })
public class AmrDepreciationController extends AbstractFormController<AmrDepreciationModel> {

    private static final Logger LOGGER = LoggerFactory.getLogger(AmrDepreciationController.class);

    @Autowired
    private BRMSCommonService brmsCommonService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private TbWtBillMasService tbWtBillMasService;;

    @Autowired
    private AmrDepreciationService amrDepreciationService;

    @Autowired
    private DepartmentService departmentService;

    @Resource
    IFileUploadService fileUpload;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET})
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("amrDepreciation.html");
        fileUpload.sessionCleanUpForFileUpload();
        this.getModel().setAmrDepreciationDto(new AmrDepreciationDTO());
        return index();

    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "openAmrDepreciationForm")
    public ModelAndView openAmrDepreciationForm(@RequestParam(value = "depreciationMode") String mode,
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        AmrDepreciationModel model = this.getModel();
        model.setAmrDepreciationMode(mode);
        model.getAmrDepreciationDto().setDepreciationMode(mode);
        model.getAmrDepreciationDto().setLocId(UserSession.getCurrent().getLoggedLocId());
        model.getAmrDepreciationDto().setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        return new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "openAmrDepreciationFormMode")
    public ModelAndView openAmrDepreciationForm(final HttpServletRequest httpServletRequest) {
        AmrDepreciationModel model = this.getModel();
        amrDepreciationService.getMeterDetails(model.getAmrDepreciationDto());
        return new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "openNewAmrMeterForm")
    public ModelAndView openNewAmrMeterForm(@RequestParam(value = "csCcn") String csCcn,
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        AmrDepreciationModel model = this.getModel();
        model.getAmrDepreciationDto().setCsCcn(csCcn);
        try {
            amrDepreciationService.getMeterDetails(model.getAmrDepreciationDto());
            if(model.getAmrDepreciationDto().getLocId().equals(UserSession.getCurrent().getLoggedLocId()) && model.getAmrDepreciationDto().getMtrSize()!=null) {
                if (model.getAmrDepreciationDto().getMtrMake() != null) {
                	String meterOwnership = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(model.getAmrDepreciationDto().getMtrOwnrship(),
                                    UserSession.getCurrent().getOrganisation())
                            .getLookUpDesc();
                	
                    String meterMake = CommonMasterUtility
                            .getNonHierarchicalLookUpObject(model.getAmrDepreciationDto().getMtrMake(),
                                    UserSession.getCurrent().getOrganisation())
                            .getLookUpDesc();
                    String validMeterMake = ApplicationSession.getInstance()
                            .getMessage(MainetConstants.Water.AMR_DEPRECIATION_VALID_METER_MAKE);
                    String[] meterMakeArray = validMeterMake.split(MainetConstants.operator.COMA);
                    List<String> meterMakeList = Arrays.asList(meterMakeArray);
                    if ((meterMakeList.contains(meterMake) && !meterOwnership.equals("Municipal(AMR)")) || (!meterMakeList.contains(meterMake))) {
                        this.getModel().addValidationError("Combination of AMR Make & Ownership is mismatch. Correct to proceed for AMR Depreciation Calculation");
                    }
                    if(model.getAmrDepreciationDto().getMeterNo()!=null && model.getAmrDepreciationDto().getCsCcn()!=null){
                        boolean isWorkflowPresent=   amrDepreciationService.isPendingWorkflowPresent(model.getAmrDepreciationDto().getMeterNo(), model.getAmrDepreciationDto().getCsCcn());
                        if(isWorkflowPresent) {
                        this.getModel().addValidationError("Workflow already pending for approval/rejection");
                        model.getAmrDepreciationDto().setMtrSize(null);
                        }
                       }

                }
            }else {
                this.getModel().addValidationError("Kindly enter ccn of same ward :" + csCcn);
                model.getAmrDepreciationDto().setMtrSize(null);
            }
        } catch (Exception e) {
            this.getModel().addValidationError("Exception occured while Searching Ccn Information  :" + csCcn);
            LOGGER.error("Exception occured while Searching Ccn Information  :" + csCcn);
        }

        return new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "openUsedAmrMeterForm")
    public ModelAndView openUsedAmrMeterForm(@RequestParam(value = "mtrNo", required = false) String mtrNo,
            @RequestParam(value = "mtrMake", required = false) Long mtrMake,
            @RequestParam(value = "mtrOwnrship", required = false) Long mtrOwnrship,
            final HttpServletRequest httpServletRequest) {
        try {
            bindModel(httpServletRequest);
            AmrDepreciationModel model = this.getModel();
            model.getAmrDepreciationDto().setMeterNo(mtrNo);
            model.getAmrDepreciationDto().setMtrMake(mtrMake);
            model.getAmrDepreciationDto().setMtrOwnrship(mtrOwnrship);
            amrDepreciationService.getMeterDetails(model.getAmrDepreciationDto());
           if(model.getAmrDepreciationDto().getMtrSize()==null && model.getAmrDepreciationDto().getDepreciationMode().equals("USED")){
                this.getModel().addValidationError("No data found for selected combination in same ward ");
                model.getAmrDepreciationDto().setMtrSize(null);
            }
            if(model.getAmrDepreciationDto().getMeterNo()!=null && model.getAmrDepreciationDto().getCsCcn()!=null){
             boolean isWorkflowPresent=   amrDepreciationService.isPendingWorkflowPresent(model.getAmrDepreciationDto().getMeterNo(), model.getAmrDepreciationDto().getCsCcn());
             if(isWorkflowPresent) {
             this.getModel().addValidationError("Workflow already pending for approval/rejection");
             model.getAmrDepreciationDto().setMtrSize(null);
             }
            }
        } catch (Exception e) {
            this.getModel().addValidationError("Exception occured while Searching Meter Information  for meter No:" + mtrNo);
            LOGGER.error("Exception occured while Searching Meter Information  for meter No :" + mtrNo);
        }
        return new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());
    }
    
    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "getMeterHistory")
    public ModelAndView getMeterHistory(@RequestParam(value = "mtrNo", required = false) String mtrNo, final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        AmrDepreciationModel model = this.getModel();
        model.getAmrDepreciationDto().setMeterNo(mtrNo);
        AmrDepreciationDTO dto = amrDepreciationService.getMeterHistoryDetails(model.getAmrDepreciationDto());
        ModelAndView modelAndView = new ModelAndView("AmrMeterHistory");
        modelAndView.addObject("meterHistory", dto.getMeterHistory());
        return modelAndView;
    }


    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "saveForm")
    public ModelAndView saveData(final HttpServletRequest httpServletRequest) {
        JsonViewObject respObj = null;
        try {
            bindModel(httpServletRequest);
            AmrDepreciationModel model = this.getModel();
            if (model.saveForm()) {
                respObj = JsonViewObject.successResult(model.getSuccessMessage());
            } else {
               return new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());
            }
        } catch (Exception e) {
            this.getModel().addValidationError("Exception occured while saving Amr Depreciation");
            LOGGER.error("Exception occured while saving Amr Depreciation");
            new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());
        }
        return jsonResult(respObj);
    }

    @RequestMapping(params = "getCharges", method = RequestMethod.POST)
    public ModelAndView getCharges(@RequestParam(value = "mmInspectionDate", required = false) Date mtrInspectionDate,
            @RequestParam(value = "reasonOfDepreciation", required = false) String reasonOfDepreciation,
            @RequestParam(value = "remark", required = false) String remark, HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse) {
        bindModel(httpServletRequest);
        AmrDepreciationModel model = this.getModel();
        try {
            final WSRequestDTO requestDTO = new WSRequestDTO();
            Organisation org = UserSession.getCurrent().getOrganisation();
            /*
             * model.getAmrDepreciationDto().setMtrInspectionDate(mtrInspectionDate);
             * model.getAmrDepreciationDto().setRemark(remark);
             * model.getAmrDepreciationDto().setDepreciationReason(reasonOfDepreciation);
             */
            requestDTO.setModelName("ChecklistModel|WATERRATEMASTER_AQUA");
            WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
                final List<Object> checklistModelList = RestClient.castResponse(response, CheckListModel.class, 0);
                final CheckListModel checkListModel = (CheckListModel) checklistModelList.get(0);

                final List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class, 1);
                final WaterRateMaster waterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
                if (!model.isCheckListFetched())
                    getCheckList(model, org, checkListModel);
                if (model.hasValidationErrors())
                    return new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());
                calculateCharges(model, org, waterRateMaster);

            } else {
                model.addValidationError("Can not get response from brms server");
            }
        } catch (Exception e) {
            LOGGER.error("Exception occured while calculating AMR Depreciation Cost");
            this.getModel().addValidationError("Exception occured while calling rule");
        }
        if (model.isCheckListFetched()) {
            return customResult("AmrDepreciationApproval");
            // return new ModelAndView("AmrDepreciationApproval", MainetConstants.FORM_NAME, getModel());

        }
        return new ModelAndView("AmrDepreciationForm", MainetConstants.FORM_NAME, getModel());

    }

    @SuppressWarnings("unchecked")
    private void getCheckList(AmrDepreciationModel model, Organisation org, final CheckListModel checkListModel) {
        checkListModel.setOrgId(org.getOrgid());
        checkListModel.setServiceCode(MainetConstants.WaterServiceShortCode.AMR_DEPRECIATION);
        checkListModel.setDeptCode(MainetConstants.WATER_DEPT);
        WSRequestDTO checklistReqDto = new WSRequestDTO();
        checklistReqDto.setDataModel(checkListModel);
        WSResponseDTO checklistRespDto = brmsCommonService.getChecklist(checklistReqDto);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(checklistRespDto.getWsStatus())
                || MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {

        }
        if (!MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {
            List<DocumentDetailsVO> checkListList = Collections.emptyList();
            checkListList = (List<DocumentDetailsVO>) checklistRespDto.getResponseObj();
            if ((checkListList != null) && !checkListList.isEmpty()) {
            long cnt = 1;
            for (final DocumentDetailsVO doc : checkListList) {
                doc.setDocumentSerialNo(cnt);
                cnt++;
            }
            DocumentDetailsVO document= new  DocumentDetailsVO();
            document.setDocumentSerialNo(cnt);
            document.setCheckkMANDATORY(MainetConstants.FlagN);
            checkListList.add(document);
           
                model.setCheckList(checkListList);
            }
        } else {
            model.addValidationError("No Checklist Found For AMR Depreciation Service");

        }
    }

    private void calculateCharges(AmrDepreciationModel model, Organisation org, final WaterRateMaster waterRateMaster) {
        Map<Long, List<WaterRateMaster>> waterRateMap = new LinkedHashMap<>(0);

        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.SUPPLEMENTRY_BILL, PrefixConstants.NewWaterServiceConstants.CAA,
                org);
        List<TbTaxMas> taxList = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(),
                departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER),
                chargeApplicableAt.getLookUpId(), null);

        final String DepreciationReason = model.getAmrDepreciationDto().getDepreciationReason();

        waterRateMaster.setFactor1(DepreciationReason);
        waterRateMaster.setOrgId(org.getOrgid());
        waterRateMaster.setServiceCode(MainetConstants.WaterServiceShortCode.AMR_DEPRECIATION);
        waterRateMaster.setChargeApplicableAt(chargeApplicableAt.getDescLangFirst());
        waterRateMaster.setBillingStartDate(model.getAmrDepreciationDto().getMtrInstallationDate().getTime());
        waterRateMaster.setBillingEndDate(model.getAmrDepreciationDto().getMtrInspectionDate().getTime());

        waterRateMaster.setDeptCode(MainetConstants.WATER_DEPT);
        
		if (model.getAmrDepreciationDto().getDepreciationMode().equals("NEW")) {
			LocalDate frmDateLoc = model.getAmrDepreciationDto().getMtrInstallationDate().toInstant()
					.atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate toDateLoc = model.getAmrDepreciationDto().getMtrInspectionDate().toInstant()
					.atZone(ZoneId.systemDefault()).toLocalDate();
			Period p = Period.between(frmDateLoc, toDateLoc);
			waterRateMaster.setNoOfCopies(p.getYears());// age gap
			model.getAmrDepreciationDto().setMtrAge(Long.valueOf(p.getYears()));
		} else {
			LocalDate frmDateLoc = model.getAmrDepreciationDto().getPreviousMeterDate().toInstant()
					.atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate toDateLoc = model.getAmrDepreciationDto().getMtrInspectionDate().toInstant()
					.atZone(ZoneId.systemDefault()).toLocalDate();
			Period p = Period.between(frmDateLoc, toDateLoc);
			waterRateMaster.setNoOfCopies(p.getYears());// age gap
			model.getAmrDepreciationDto().setMtrAge(Long.valueOf(p.getYears()));
		}
		
        String mMake = CommonMasterUtility.lookUpByLookUpIdAndPrefix(model.getAmrDepreciationDto().getMtrMake(),
                MainetConstants.NewWaterServiceConstants.METER_MAKE, org.getOrgid()).getDescLangFirst();
        String mOwnership = CommonMasterUtility.lookUpByLookUpIdAndPrefix(model.getAmrDepreciationDto().getMtrOwnrship(),
                MainetConstants.NewWaterServiceConstants.METER_OWNERSHIP, org.getOrgid()).getDescLangFirst();
        String mSize = CommonMasterUtility.lookUpByLookUpIdAndPrefix(model.getAmrDepreciationDto().getMtrSize(),
                MainetConstants.NewWaterServiceConstants.METER_SIZE, org.getOrgid()).getDescLangFirst();

        waterRateMaster.setMeterSize(Long.valueOf(mSize));
        waterRateMaster.setMeterOwnership(mMake);

        final List<WaterRateMaster> requiredRate = new ArrayList<>();
        if (taxList != null && !taxList.isEmpty()) {
            taxList.forEach(taxes -> {
                String taxNameCode = CommonMasterUtility.getNonHierarchicalLookUpObject(taxes.getTaxDescId(), org)
                        .getLookUpCode();

                if (DepreciationReason.equals("STOLEN") && "RSMM".equals(taxNameCode)) {
                    waterRateMaster.setTaxCode(taxes.getTaxCode());
                    requiredRate.add(waterRateMaster);
                    waterRateMap.put(taxes.getTaxId(), requiredRate);
                } else if (DepreciationReason.equals("DAMAGE") && "RC/DC/AMR".equals(taxNameCode)) {
                    waterRateMaster.setTaxCode(taxes.getTaxCode());
                    requiredRate.add(waterRateMaster);
                    waterRateMap.put(taxes.getTaxId(), requiredRate);
                }

            });
        }

        Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);
        if (waterRates != null && !waterRates.isEmpty()) {
            waterRates.forEach((taxId, rateList) -> {
                rateList.forEach(rates -> {
                    if (rates == null) {
                        model.addValidationError("No charges Found Meter Size :" + mSize + " and Meter Make :" + mMake);
                        model.setChargesCalculated(false);
                    } else {
                        if((0.0d ==  rates.getFlatRate())){
                            model.addValidationError("Amr Depreceiation Charge is :" + rates.getFlatRate() + " .Can not Proceed further");
                            model.setChargesCalculated(false);
                        }else {
                        model.getAmrDepreciationDto().setDepreciationCost(rates.getFlatRate());
                        model.setChargesCalculated(true);
                        model.setViewMode(MainetConstants.FlagY);
                        }
                    }
                });
            });

        } else {
            model.addValidationError("No Rule Found to calculate charges for Meter Size :" + mSize + " and Meter Make :" + mMake);
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
    public ModelAndView viewRefundAndAdjustmentApplication(@RequestParam("appNo") final String referenceNumber,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "taskName", required = false) final String taskName,
            final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();
        bindModel(httpServletRequest);
        AmrDepreciationModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        try {
            model.setTaskId(actualTaskId);
            model.setServiceId(Long.valueOf(taskId));
            model.getWorkflowActionDto().setTaskId(actualTaskId);
            model.getWorkflowActionDto().setReferenceId(referenceNumber);
            AmrDepreciationDTO amrDepreciationDTO = amrDepreciationService.getAmrDepreceiationDetailsByReferenceNo(
                    referenceNumber, orgId, session.getEmployee().getTbLocationMas().getLocId());
            model.setAttachmentList(iChecklistVerificationService.getDocumentUploadedByRefNo(referenceNumber, orgId));
            model.setCheckListFetched(true);
            model.getAllRemarksFromWorkFlow(referenceNumber);
            if ("MI".equals(session.getEmployee().getDesignation().getDsgshortname())
                    || "MS".equals(session.getEmployee().getDesignation().getDsgshortname())) {
                model.setApprovalMode(MainetConstants.FlagN);
            } else {
                model.setApprovalMode(MainetConstants.FlagY);
            }
            if (httpServletRequest.getRequestURI().contains("amrDepreciation1.html")) {
                model.setTaskUrl("amrDepreciation1.html");
            }
            model.setAmrDepreciationDto(amrDepreciationDTO);
        } catch (Exception e) {
            LOGGER.error("Exception occured while fetching Amr Depreciation Form From WorkFlow:", e);
            model.addValidationError(
                    model.getAppSession().getMessage("Exception occured while fetching Amr Depreciation From WorkFlow"));
        }
        return customResult("AmrDepreciationApproval");
    }

    @RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
    public ModelAndView approvalOfAmrDepreciationApplication(final HttpServletRequest httpServletRequest) {
        this.bindModel(httpServletRequest);
        JsonViewObject respObj = null;
        AmrDepreciationModel model = this.getModel();
        try {
            AmrDepreciationDTO amrDepreciationDTO = model.getAmrDepreciationDto();
            UserSession session = UserSession.getCurrent();
            Employee emp = session.getEmployee();
            String decision = model.getWorkflowActionDto().getDecision();
            amrDepreciationDTO.setLocId(emp.getTbLocationMas().getLocId());
            amrDepreciationDTO.setLpIPMacUpd(emp.getEmppiservername());
            amrDepreciationDTO.setUpdateDate(new Date());
            amrDepreciationDTO.setUpdatedBy(emp.getEmpId());
                   /* if (model.getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)
                    && !emp.getDesignation().getDsgshortname().equals("AEWW")) {
                model.addValidationError("Kindly select 'Agree & Forward' Decision");
                return new ModelAndView("AmrDepreciationApproval", MainetConstants.FORM_NAME, getModel());
            }
*/
            String billNo=model.callWorkflow();
            if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED) && !MainetConstants.BLANK.equals(billNo)) {
                respObj = JsonViewObject.successResult(
                        ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_APPROVED)+MainetConstants.WHITE_SPACE+
                        ApplicationSession.getInstance().getMessage(MainetConstants.ReceivableDemandEntry.BILL_NUMBER) + billNo);
                respObj.setHiddenOtherVal(amrDepreciationDTO.getBillId());
            }else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
                respObj = JsonViewObject.successResult(
                        ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_APPROVED));
            } else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
                respObj = JsonViewObject.successResult(
                        ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_REJECTED));
            } else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
                respObj = JsonViewObject.successResult(
                        ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_SENDBACK));
            } else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SUBMITTED)) {
                respObj = JsonViewObject.successResult(
                        ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_SUBMITTED));
            }
           
        } catch (Exception e) {
            LOGGER.error("Exception occured while saving Amr Depreciation in WorkFlow:", e);
            respObj = JsonViewObject.successResult(
                    ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE_WITH_EXCEPTION));
        }
        return jsonResult(respObj);
    }
    
    
    @RequestMapping(params = "printSupplementryBill", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView viewLegalNotice(@RequestParam(value = "billNo",required=false) final String billNo,
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final AmrDepreciationModel model = this.getModel();
        String path = null;
        if (org.apache.commons.lang3.StringUtils.isNoneEmpty(billNo)) {
            path = amrDepreciationService.printSupplementryBill(billNo);
        } else {
            path = amrDepreciationService.printSupplementryBill(model.getAmrDepreciationDto().getBillNo());
        }
        this.getModel().setFilePath(path);
        return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
    }
}
