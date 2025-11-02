package com.abm.mainet.water.ui.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.TbFicoLocationDTO;
import com.abm.mainet.common.integration.acccount.service.SecondaryheadMasterService;
import com.abm.mainet.common.integration.brms.datamodel.CheckListModel;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.ChargeDetailDTO;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.UserTaskDTO;
import com.abm.mainet.common.workflow.service.ITaskService;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.BRMSWaterService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.service.PlumberOtpService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;
import com.abm.mainet.water.utility.WaterCommonUtility;

@Primary @Controller
@RequestMapping("/NewWaterConnectionForm.html")
public class NewWaterConnectionFormController extends AbstractFormController<NewWaterConnectionFormModel> {

    @Autowired
    NewWaterConnectionService waterService;

    @Autowired
    ServiceMasterService serviceMaster;

    @Resource
    IFileUploadService fileUpload;

    @Resource
    private NewWaterConnectionService waterConnectionService;

    @Autowired
    private BRMSCommonService brmsCommonService;

    @Autowired
    private BRMSWaterService brmsWaterService;

    @Resource
    private ILocationMasService iLocationMasService;

    @Resource
    private PlumberLicenseService plumberLicenseService;
    
    @Resource
    private TbDepartmentService tbDepartmentService;

    @Autowired
    private TbTaxMasService taxMasService;
    
    @Autowired
    private ITaskService taskService;
    
    @Resource
    private SecondaryheadMasterService secondaryheadMasterService;
    
    //added sanu
    @Autowired
    private PlumberOtpService plumberOtpService;


    private static final Logger LOGGER = LoggerFactory.getLogger(NewWaterConnectionFormController.class);

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("NewWaterConnectionForm.html");
        fileUpload.sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        setCommonFields(model);
        model.setSlumNonSlum(MainetConstants.FlagN);
        model.getReqDTO().setIsULBRegisterd(MainetConstants.FlagY);
        model.getReqDTO().setLocId(UserSession.getCurrent().getLoggedLocId());
        ModelAndView mv = null;
        mv = new ModelAndView("NewWaterConnectionForm", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.FORM_NAME, getModel());
        return mv;

    }

    /**
     * @param model
     */
    private void setCommonFields(final NewWaterConnectionFormModel model) {
        final TbWtCsmrInfoDTO dto = model.getCsmrInfo();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        dto.setOrgId(orgId);
        model.setOrgId(orgId);
        final ServiceMaster service = serviceMaster.getServiceByShortName(MainetConstants.NewWaterServiceConstants.WNC, orgId);
        model.setServiceMaster(service);
        final Long deptId = service.getTbDepartment().getDpDeptid();
        model.setDeptId(deptId);
        if (service != null) {
            model.setServiceId(service.getSmServiceId());
            model.getReqDTO().setServiceId(service.getSmServiceId());
            model.getReqDTO().setServiceShortCode(MainetConstants.NewWaterServiceConstants.WNC);
        }
//Defect #9815
        final List<LookUp> locationList = waterConnectionService.getLocationOrderbyCityEasternWestern();
        model.setLocation(locationList);
        model.setPlumberList(plumberLicenseService.getAllVerifiedPlumber());
        model.setServiceName(service.getSmServiceName());
    }

    @Override
    @RequestMapping(params = "saveform", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        if (getModel().getCsmrInfo().getOwnerList() != null) {
            getModel().getCsmrInfo().getOwnerList().clear();
        }
        bindModel(httpServletRequest);
        if (getModel().saveForm()) {
            return jsonResult(JsonViewObject.successResult(getApplicationSession().getMessage("water.save")));
        }
        return defaultMyResult();
    }

    @RequestMapping(params = "ShowViewForm", method = RequestMethod.POST)
    public ModelAndView ShowViewForm(final HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        ModelAndView mv = null;
        if (!MainetConstants.FlagY.equals(model.getScrutinyFlag())) {
            List<DocumentDetailsVO> docs = model.getCheckList();
            docs = fileUpload.prepareFileUpload(docs);
            model.setCheckListForPreview(fileUpload.getUploadedDocForPreview(docs));
            final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
            reqDTO.setDocumentList(docs);
            reqDTO.setCsmrInfo(model.getCsmrInfo());
            reqDTO.setApplicantDTO(model.getApplicantDetailDto());
            setRequestApplicantDetails(model);
            setUpdateFields(model.getCsmrInfo());
            getModel().setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
            setCsmrInfoApplicantDetails(reqDTO);
            reqDTO.setIsSlum(MainetConstants.FlagN);
        }
        if (model.validateInputs()) {
            if (MainetConstants.FlagY.equals(model.getScrutinyFlag())) {
                model.saveForm();
            }
            mv = new ModelAndView("NewWaterConnectionApplicationFormView", MainetConstants.FORM_NAME, getModel());
        } else {
            mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;

    }

    @RequestMapping(params = "deletedLinkCCnRow", method = RequestMethod.POST)
    public @ResponseBody void deleteUnitTableRow(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
        this.getModel().bind(httpServletRequest);
        TbKLinkCcnDTO detDto = this.getModel().getLinkDetails()
                .get(deletedRowCount);
        if (detDto != null) {
            detDto.setIsDeleted(MainetConstants.FlagY);
        }
    }

    @RequestMapping(params = "EditApplicationForm", method = RequestMethod.POST)
    public ModelAndView EditApplicationForm(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        getModel().setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
        return defaultMyResult();
    }

    @RequestMapping(params = "SaveAndViewApplication", method = RequestMethod.POST)
    public ModelAndView SaveAndViewApplication(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        ModelAndView mv = new ModelAndView("NewWaterConnectionApplicationFormView", MainetConstants.FORM_NAME, getModel());
        final NewWaterConnectionFormModel model = getModel();
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        model.setSaveMode(MainetConstants.NewWaterServiceConstants.YES);
        if (model.validateInputs()) {
            NewWaterConnectionResponseDTO outPutObject = new NewWaterConnectionResponseDTO();
            reqDTO.getCsmrInfo().setSlumNonSlum(
                    CommonMasterUtility.getValueFromPrefixLookUp("N", "WSN", UserSession.getCurrent().getOrganisation())
                            .getLookUpId());
        //    reqDTO.setLocId(UserSession.getCurrent().getLoggedLocId());//Setting LocId
            if(reqDTO.getCsmrInfo().getPlumId() != null && reqDTO.getCsmrInfo().getPlumId().equals(0L)) {
            	reqDTO.getCsmrInfo().setPlumId(null);
            }
            reqDTO.setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
            reqDTO.setLocId(model.getApplicantDetailDto().getDwzid1());//Setting LocId same as Ward Selected
            outPutObject = waterService.saveWaterApplication(reqDTO);
            if (outPutObject != null && (outPutObject.getStatus() != null)
                    && outPutObject.getStatus().equals(PrefixConstants.NewWaterServiceConstants.SUCCESS)) {
                model.getResponseDTO().setApplicationNo(outPutObject.getApplicationNo());
                reqDTO.getApplicantDTO().setLangId(UserSession.getCurrent().getLanguageId());
                if ((model.getFree() != null) && model.getFree().equals(PrefixConstants.NewWaterServiceConstants.NO)) {
                    model.save();
                    final CommonChallanDTO offline = model.getOfflineDTO();
                    if ((offline.getOnlineOfflineCheck() != null)
                            && offline.getOnlineOfflineCheck().equals(PrefixConstants.NewWaterServiceConstants.NO)) {
                        return jsonResult(JsonViewObject
                                .successResult(getApplicationSession().getMessage("continue.forchallan")));
                    } else {
                        return jsonResult(JsonViewObject
                                .successResult(getApplicationSession().getMessage("continue.print.receipt")));
                    }
                } else {
                    return jsonResult(JsonViewObject.successResult(
                            getApplicationSession().getMessage("water.success") + outPutObject.getApplicationNo()));
                }
            } else {
                if (!outPutObject.getErrorList().isEmpty()) {
                    for (final String msg : outPutObject.getErrorList()) {
                        model.addValidationError(msg);
                    }
                } else {
                    return mv = new ModelAndView(MainetConstants.DEFAULT_EXCEPTION_FORM_VIEW);
                }
            }
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "save", method = RequestMethod.POST)
    public ModelAndView saveWaterForm(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        ModelAndView mv = null;
        List<DocumentDetailsVO> docs = model.getCheckList();        
        docs = fileUpload.prepareFileUpload(docs);
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        reqDTO.setDocumentList(docs);
        reqDTO.setCsmrInfo(model.getCsmrInfo());
        reqDTO.setApplicantDTO(model.getApplicantDetailDto());
        reqDTO.setIsSlum(MainetConstants.FlagN); 
        setRequestApplicantDetails(model);
        setUpdateFields(model.getCsmrInfo());
        model.setSaveMode(MainetConstants.NewWaterServiceConstants.YES);
        setCsmrInfoApplicantDetails(reqDTO);
        if (model.validateInputs()) {

            NewWaterConnectionResponseDTO outPutObject = new NewWaterConnectionResponseDTO();

            // Display to console

            outPutObject = waterService.saveWaterApplication(reqDTO);

            try {
                if (outPutObject != null) {
                    if ((outPutObject.getStatus() != null)
                            && outPutObject.getStatus().equals(PrefixConstants.NewWaterServiceConstants.SUCCESS)) {
                        model.getResponseDTO().setApplicationNo(outPutObject.getApplicationNo());
                        reqDTO.getApplicantDTO().setLangId(UserSession.getCurrent().getLanguageId());
                        WaterCommonUtility.sendSMSandEMail(reqDTO.getApplicantDTO(), reqDTO.getApplicationId(),
                                reqDTO.getPayAmount(), MainetConstants.NewWaterServiceConstants.WNC,
                                UserSession.getCurrent().getOrganisation());
                        if ((model.getFree() != null) && model.getFree().equals(PrefixConstants.NewWaterServiceConstants.NO)) {
                            if (model.save()) {
                                final CommonChallanDTO offline = model.getOfflineDTO();
                                if ((offline.getOnlineOfflineCheck() != null)
                                        && offline.getOnlineOfflineCheck().equals(PrefixConstants.NewWaterServiceConstants.NO)) {
                                    return jsonResult(JsonViewObject
                                            .successResult(getApplicationSession().getMessage("continue.forchallan")));
                                } else {
                                    return jsonResult(JsonViewObject
                                            .successResult(getApplicationSession().getMessage("continue.forpayment")));
                                }
                            }
                        } else {
                            return jsonResult(JsonViewObject.successResult(getApplicationSession().getMessage("water.success"),
                                    new Object[] { outPutObject.getApplicationNo() }));
                        }
                    } else {
                        if (!outPutObject.getErrorList().isEmpty()) {
                            for (final String msg : outPutObject.getErrorList()) {
                                model.addValidationError(msg);
                            }
                        } else {
                            return mv = new ModelAndView(MainetConstants.DEFAULT_EXCEPTION_FORM_VIEW);
                        }
                    }
                }

            } catch (final Exception exception) {
                logger.error("Exception found in save method: ", exception);
                return mv = new ModelAndView(MainetConstants.DEFAULT_EXCEPTION_FORM_VIEW);

            }
        }
        mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    /**
     * @param model
     */
    private void setRequestApplicantDetails(final NewWaterConnectionFormModel model) {
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        final ApplicantDetailDTO appDTO = model.getApplicantDetailDto();
        // reqDTO.setApplicationType(model.getCsmrInfo().getApplicantType());
        reqDTO.setmName(appDTO.getApplicantMiddleName());
        reqDTO.setfName(appDTO.getApplicantFirstName());
        reqDTO.setlName(appDTO.getApplicantLastName());
        reqDTO.setEmail(appDTO.getEmailId());
        reqDTO.setMobileNo(appDTO.getMobileNo());
        reqDTO.setTitleId(appDTO.getApplicantTitle());
        reqDTO.setBldgName(appDTO.getBuildingName());
        reqDTO.setRoadName(appDTO.getRoadName());
        reqDTO.setAreaName(appDTO.getAreaName());
        if ((appDTO.getPinCode() != null) && !appDTO.getPinCode().isEmpty()) {
            reqDTO.setPincodeNo(Long.valueOf(appDTO.getPinCode()));
        }
        reqDTO.setWing(appDTO.getWing());
        reqDTO.setBplNo(appDTO.getBplNo());
        reqDTO.setDeptId(model.getDeptId());
        reqDTO.setFloor(appDTO.getFloorNo());
        reqDTO.setWardNo(appDTO.getDwzid2());
        reqDTO.setZoneNo(appDTO.getDwzid1());
        reqDTO.setCityName(appDTO.getVillageTownSub());
        reqDTO.setBlockName(appDTO.getBlockName());
        reqDTO.setHouseComplexName(appDTO.getHousingComplexName());
        reqDTO.setFlatBuildingNo(appDTO.getFlatBuildingNo());
        if ((appDTO.getAadharNo() != null) && !appDTO.getAadharNo().equals(MainetConstants.BLANK)) {
            reqDTO.setUid(Long.valueOf(appDTO.getAadharNo()));
        }
        reqDTO.setGender(appDTO.getGender());
    }

    /**
     * @param csmrInfo
     */
    /**
     * @param csmrInfo
     */
    private void setUpdateFields(final TbWtCsmrInfoDTO csmrInfo) {
        final NewWaterConnectionFormModel model = getModel();
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        final UserSession session = UserSession.getCurrent();
        final TbWtCsmrInfoDTO dto = reqDTO.getCsmrInfo();
        final List<AdditionalOwnerInfoDTO> tempOwnerList = new ArrayList<>();
        reqDTO.setUserId(session.getEmployee().getEmpId());
        reqDTO.setLangId((long) session.getLanguageId());
        reqDTO.setOrgId(session.getOrganisation().getOrgid());
        reqDTO.setLgIpMac(session.getEmployee().getEmppiservername());
        dto.setOrgId(reqDTO.getOrgId());
        dto.setCreatedDate(new Date());
        model.getApplicantDetailDto().setOrgId(session.getOrganisation().getOrgid());
        dto.setCreatedBy(session.getEmployee().getEmpId());
        dto.setLgIpMac(reqDTO.getLgIpMac());

        if ((dto.getOwnerList() != null) && !dto.getOwnerList().isEmpty()) {
            for (final AdditionalOwnerInfoDTO owner : dto.getOwnerList()) {
                owner.setOrgid(reqDTO.getOrgId());
                owner.setUserId(reqDTO.getUserId());
                owner.setLangId(reqDTO.getLangId());
                owner.setLgIpMac(reqDTO.getLgIpMac());
                owner.setLmoddate(new Date());
                owner.setIsDeleted(PrefixConstants.NewWaterServiceConstants.NO);
                tempOwnerList.add(owner);
            }
            dto.setOwnerList(tempOwnerList);
        }
    }

    @SuppressWarnings("unchecked")
    @RequestMapping(params = "getCheckListAndCharges", method = RequestMethod.POST)
    public ModelAndView getCheckListAndCharges(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        ModelAndView mv = null;
        final NewWaterConnectionFormModel model = getModel();
        final Organisation org = UserSession.getCurrent().getOrganisation();
        if (model.validateInputs()) {
            // [START] BRMS call initialize model
            // final WSResponseDTO response = checklistAndChargeService.initializeModel();
            final WSRequestDTO requestDTO = new WSRequestDTO();
            requestDTO.setModelName(MainetConstants.NewWaterServiceConstants.CHECKLIST_WATERRATEMASTER_MODEL);
            WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
            // List<DocumentDetailsVO> checkListList = new ArrayList<>();
            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
                final List<Object> checklistModel = this.castResponse(response, CheckListModel.class, 0);
                final List<Object> waterRateMasterList = this.castResponse(response, WaterRateMaster.class, 1);
                final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);
                final WaterRateMaster waterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
                populateCheckListModel(model, checkListModel2);
                // checkListList = checklistAndChargeService.getChecklist(checkListModel2);
                WSRequestDTO checklistReqDto = new WSRequestDTO();
                checklistReqDto.setDataModel(checkListModel2);
                WSResponseDTO checklistRespDto = brmsCommonService.getChecklist(checklistReqDto);
                if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(checklistRespDto.getWsStatus())
                        || MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {

                    if (!MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) {
                        List<DocumentDetailsVO> checkListList = Collections.emptyList();
                        // final List<?> docs = RestClient.castResponse(checklistRespDto, DocumentDetailsVO.class);
                        checkListList = (List<DocumentDetailsVO>) checklistRespDto.getResponseObj();// docs;

                        long cnt = 1;
                        for (final DocumentDetailsVO doc : checkListList) {
                            doc.setDocumentSerialNo(cnt);
                            cnt++;
                        }
                        if ((checkListList != null) && !checkListList.isEmpty()) {
                            model.setCheckList(checkListList);
                        }
                        mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
                    } else {
                        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
                        reqDTO.setCsmrInfo(model.getCsmrInfo());
                        reqDTO.setApplicantDTO(model.getApplicantDetailDto());
                        setRequestApplicantDetails(model);
                        setUpdateFields(model.getCsmrInfo());
                        getModel().setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
                        setCsmrInfoApplicantDetails(reqDTO);
                        mv = new ModelAndView("NewWaterConnectionApplicationFormView", MainetConstants.FORM_NAME, getModel());
                    }

                    // checklist done
                    // WSResponseDTO responseDTO = null;
                    final WSRequestDTO taxRequestDto = new WSRequestDTO();
                    waterRateMaster.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
                    waterRateMaster.setServiceCode(MainetConstants.NewWaterServiceConstants.WNC);
                    waterRateMaster.setChargeApplicableAt(Long.toString(CommonMasterUtility
                            .getValueFromPrefixLookUp(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
                                    MainetConstants.NewWaterServiceConstants.CAA, UserSession.getCurrent().getOrganisation())
                            .getLookUpId()));
                    taxRequestDto.setDataModel(waterRateMaster);
                    WSResponseDTO res = brmsWaterService.getApplicableTaxes(taxRequestDto);

                    if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                        if (!res.isFree()) {
                            // final List<?> rates = this.castResponse(res, WaterRateMaster.class);
                            final List<Object> rates = (List<Object>) res.getResponseObj();
                            final List<WaterRateMaster> requiredCHarges = new ArrayList<>();
                            for (final Object rate : rates) {
                                WaterRateMaster master1 = (WaterRateMaster) rate;
                                master1 = populateChargeModel(model, master1);
                                requiredCHarges.add(master1);
                            }
                            WSRequestDTO chargeReqDto = new WSRequestDTO();
                            chargeReqDto.setDataModel(requiredCHarges);
                            WSResponseDTO applicableCharges = brmsWaterService.getApplicableCharges(chargeReqDto);
                            List<ChargeDetailDTO> detailDTOs = (List<ChargeDetailDTO>) applicableCharges.getResponseObj();

                            /*
                             * final List<ChargeDetailDTO> detailDTOs = checklistAndChargeService
                             * .getApplicableCharges(requiredCHarges);
                             */
                            model.setFree(PrefixConstants.NewWaterServiceConstants.NO);
                            model.getReqDTO().setFree(false);
                            model.setChargesInfo(detailDTOs);
                            model.setCharges((chargesToPay(detailDTOs)));
                            setChargeMap(model, detailDTOs);
                            model.getOfflineDTO().setAmountToShow(Double.valueOf(Math.round(model.getCharges())));
                        } else {
                            model.setFree(PrefixConstants.NewWaterServiceConstants.YES);
                            model.getReqDTO().setFree(true);
                            model.getReqDTO().setCharges(0.0d);
                        }
                    } else {
                        mv = new ModelAndView(PrefixConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
                    }

                } else {
                    mv = new ModelAndView(PrefixConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
                }
            }

            // [END]
            else {
                mv = new ModelAndView(PrefixConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
            }
            // [END]
        } else {
            mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    private void populateCheckListModel(final NewWaterConnectionFormModel model, final CheckListModel checklistModel) {
        checklistModel.setOrgId(model.getOrgId());
        checklistModel.setServiceCode(MainetConstants.NewWaterServiceConstants.WNC);
        /* checklistModel.setIsBPL(model.getApplicantDetailDto().getIsBPL()); */

        final TbWtCsmrInfoDTO data = model.getCsmrInfo();
        final Organisation org = UserSession.getCurrent().getOrganisation();

        if (data.getCsTrmGroup1() != null) {
            checklistModel
                    .setUsageSubtype1(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup1(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup2() != null) {
            checklistModel
                    .setUsageSubtype2(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup2(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup3() != null) {
            checklistModel
                    .setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup3(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup4() != null) {
            checklistModel
                    .setUsageSubtype4(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup4(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup5() != null) {
            checklistModel
                    .setUsageSubtype5(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup5(), org).getDescLangFirst());
        }
        if (data.getCsCcnCategory1() != null) {
            checklistModel.setApplicantType(
                    CommonMasterUtility.getHierarchicalLookUp(data.getCsCcnCategory1(), org).getDescLangFirst());
        }
        /*
         * final LookUp applicantType = CommonMasterUtility
         * .getNonHierarchicalLookUpObject(Long.valueOf(model.getCsmrInfo().getApplicantType()));
         * checklistModel.setApplicantType(applicantType.getDescLangFirst());
         */

        checklistModel.setDeptCode(MainetConstants.WATER_DEPT);
        /*
         * if ((model.getReqDTO() != null) && (model.getReqDTO().getExistingConsumerNumber() == null)) {
         * checklistModel.setIsExistingConnectionOrConsumerNo(PrefixConstants.NewWaterServiceConstants.NO); } else {
         * checklistModel.setIsExistingConnectionOrConsumerNo(PrefixConstants.NewWaterServiceConstants.YES); } if
         * ((model.getReqDTO() != null) && (model.getReqDTO().getExistingPropertyNo() == null)) {
         * checklistModel.setIsExistingProperty(PrefixConstants.NewWaterServiceConstants.NO); } else {
         * checklistModel.setIsExistingProperty(PrefixConstants.NewWaterServiceConstants.YES); }
         */

    }

    private WaterRateMaster populateChargeModel(final NewWaterConnectionFormModel model, final WaterRateMaster chargeModel) {
        final Organisation org = UserSession.getCurrent().getOrganisation();
        chargeModel.setOrgId(model.getOrgId());
        chargeModel.setServiceCode(MainetConstants.NewWaterServiceConstants.WNC);
        /* chargeModel.setIsBPL(model.getApplicantDetailDto().getIsBPL()); */
        chargeModel.setBillingStartDate(new Date().getTime());
        chargeModel.setBillingEndDate(new Date().getTime());
        chargeModel.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        final TbWtCsmrInfoDTO data = model.getCsmrInfo();

        /* Changes For Construction Cost */
        /*
         * if(data.getTypeOfApplication().equals("T")) { chargeModel.setFactor2(getApplicationSession().getMessage("water.temp"));
         * } else { chargeModel.setFactor2(getApplicationSession().getMessage("water.perm")); } chargeModel.setFactor3(
         * CommonMasterUtility.getNonHierarchicalLookUpObject(data.getCsReason(), org).getDescLangFirst());
         * if(data.getConstructionCost()!=null) { chargeModel.setChargeAmount(data.getConstructionCost()); }
         */

        if (data.getCsTrmGroup1() != null) {
            chargeModel
                    .setUsageSubtype1(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup1(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup2() != null) {
            chargeModel
                    .setUsageSubtype2(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup2(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup3() != null) {
            chargeModel
                    .setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup3(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup4() != null) {
            chargeModel
                    .setUsageSubtype4(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup4(), org).getDescLangFirst());
        }
        if (data.getCsTrmGroup5() != null) {
            chargeModel
                    .setUsageSubtype5(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup5(), org).getDescLangFirst());
        }

        if (data.getCsCcnSize() != null) {
            chargeModel.setConnectionSize(Long.valueOf(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(data.getCsCcnSize(), org).getLookUpCode()));
        }
        if (data.getCsNoOfFamlies() != null) {
            chargeModel.setNoOfFamilies(data.getCsNoOfFamlies().intValue());
        }
        chargeModel.setFactor2("SCRUTINY");
        /*
         * if (data.getCsTaxPayerFlag() == null || data.getCsTaxPayerFlag().isEmpty()) {
         * chargeModel.setTaxPayer(MainetConstants.FlagN); } else { chargeModel.setTaxPayer(data.getCsTaxPayerFlag()); }
         */

        return chargeModel;

    }

    private double chargesToPay(final List<ChargeDetailDTO> charges) {
        double amountSum = 0.0;
        for (final ChargeDetailDTO charge : charges) {
            amountSum = amountSum + charge.getChargeAmount();
        }
        return amountSum;
    }

    private void setCsmrInfoApplicantDetails(final NewWaterConnectionReqDTO reqDTO) {
        final TbWtCsmrInfoDTO dto = reqDTO.getCsmrInfo();
        final ApplicantDetailDTO applicantDTO = reqDTO.getApplicantDTO();
        reqDTO.setfName(applicantDTO.getApplicantFirstName());
        dto.setCsTitle(applicantDTO.getApplicantTitle().toString());
        dto.setCsName(applicantDTO.getApplicantFirstName());
        dto.setCsMname(applicantDTO.getApplicantMiddleName());
        dto.setCsLname(applicantDTO.getApplicantLastName());
        dto.getAddress().setCsEmailId(applicantDTO.getEmailId());
        dto.getAddress().setCsPhoneNo(Long.valueOf(applicantDTO.getMobileNo()));
        dto.setLocId(applicantDTO.getDwzid1());
        if (reqDTO.getIsConsumer() != null && !reqDTO.getIsConsumer().isEmpty()) {
            setConsumerDetails(applicantDTO, dto);
        }
        if (reqDTO.getIsBillingAddressSame() != null && !reqDTO.getIsBillingAddressSame().isEmpty()) {
            setBillingDetails(dto);
        }

        reqDTO.setTitleId(applicantDTO.getApplicantTitle());
        if ((applicantDTO.getAadharNo() != null) && !applicantDTO.getAadharNo().isEmpty()) {
            dto.setCsUid(Long.valueOf(applicantDTO.getAadharNo()));
        }
        /*
         * dto.setCsApldate(new Date()); dto.setCodDwzid1(applicantDTO.getDwzid1()); dto.setCodDwzid2(applicantDTO.getDwzid2());
         * dto.setCodDwzid3(applicantDTO.getDwzid3()); dto.setCodDwzid4(applicantDTO.getDwzid4());
         * dto.setCodDwzid5(applicantDTO.getDwzid5()); dto.setBplNo(applicantDTO.getBplNo());
         * dto.setBplFlag(applicantDTO.getIsBPL());
         */
        if (reqDTO.getCsmrInfo().getOwnerList() != null) {
            if (reqDTO.getCsmrInfo().getOwnerList().get(0).getOwnerTitle().equals(MainetConstants.ZERO)) {
                reqDTO.getCsmrInfo().setOwnerList(null);
            }
        }

    }

    private void setConsumerDetails(ApplicantDetailDTO applicantDTO, TbWtCsmrInfoDTO tbCsmrInfoDTO) {
        tbCsmrInfoDTO.getAddress().setCsAddressLine1(applicantDTO.getAreaName());
        tbCsmrInfoDTO.getAddress().setCsAddressLine2(applicantDTO.getVillageTownSub());
        tbCsmrInfoDTO.getAddress().setCsAddressLine3(applicantDTO.getRoadName());
        tbCsmrInfoDTO.getAddress().setCsAddressLine4(applicantDTO.getBuildingName());
        tbCsmrInfoDTO.getAddress().setCsPinCode(applicantDTO.getPinCode());

    }

    private void setBillingDetails(final TbWtCsmrInfoDTO tbCsmrInfoDTO) {
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine1(tbCsmrInfoDTO.getAddress().getCsAddressLine1());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine2(tbCsmrInfoDTO.getAddress().getCsAddressLine2());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine3(tbCsmrInfoDTO.getAddress().getCsAddressLine3());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine4(tbCsmrInfoDTO.getAddress().getCsAddressLine4());
        tbCsmrInfoDTO.getAddress().setCsPostalPinCode(tbCsmrInfoDTO.getAddress().getCsPinCode());

    }

    private void setChargeMap(final NewWaterConnectionFormModel model,
            final List<ChargeDetailDTO> charges) {
        final Map<Long, Double> chargesMap = new HashMap<>();
        for (final ChargeDetailDTO dto : charges) {
            chargesMap.put(dto.getChargeCode(), dto.getChargeAmount());
        }
        model.setChargesMap(chargesMap);
    }

    public List<Object> castResponse(final WSResponseDTO response, final Class<?> clazz, final int position) {

        Object dataModel = null;
        LinkedHashMap<Long, Object> responseMap = null;
        final List<Object> dataModelList = new ArrayList<>();
        try {
            if (MainetConstants.SUCCESS_MSG.equalsIgnoreCase(response.getWsStatus())) {
                final List<?> list = (List<?>) response.getResponseObj();
                final Object object = list.get(position);
                responseMap = (LinkedHashMap<Long, Object>) object;
                final String jsonString = new JSONObject(responseMap).toString();
                dataModel = new ObjectMapper().readValue(jsonString, clazz);
                dataModelList.add(dataModel);
            }

        } catch (final IOException e) {
            logger.error("Error Occurred during cast response object while BRMS call is success!", e);
        }

        return dataModelList;

    }

    public List<Object> castResponse(final WSResponseDTO response, final Class<?> clazz) {

        Object dataModel = null;
        LinkedHashMap<Long, Object> responseMap = null;
        final List<Object> dataModelList = new ArrayList<>();
        try {
            if (MainetConstants.SUCCESS_MSG.equalsIgnoreCase(response.getWsStatus())) {
                final List<?> list = (List<?>) response.getResponseObj();
                for (final Object object : list) {
                    responseMap = (LinkedHashMap<Long, Object>) object;
                    final String jsonString = new JSONObject(responseMap).toString();
                    dataModel = new ObjectMapper().readValue(jsonString, clazz);
                    dataModelList.add(dataModel);
                }
            }

        } catch (final IOException e) {
            logger.error("Error Occurred during cast response object while BRMS call is success!", e);
        }

        return dataModelList;

    }

    @RequestMapping(params = "clearCheckListAndCharges", method = RequestMethod.POST)
    public ModelAndView clearCheckListAndChrages(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        model.setFree(PrefixConstants.SMS_EMAIL.OTP_MSG);
        model.setChargesInfo(null);
        model.setCharges(0.0d);
        model.getChargesMap().clear();
        model.getOfflineDTO().setAmountToShow(0.0d);
        model.getReqDTO().setFree(true);
        model.getReqDTO().setCharges(0.0d);
        model.getCheckList().clear();
        model.getReqDTO().getDocumentList().clear();
        model.getCheckListForPreview().clear();
        model.setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
        fileUpload.sessionCleanUpForFileUpload();
        final ModelAndView mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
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
    
    @RequestMapping(method = { RequestMethod.POST }, params = MainetConstants.ReceivableDemandEntry.PRINT_CHALLAN)
    public ModelAndView printSupplementaryChallan(@RequestParam(value = "id", required = false) Long id, final HttpServletRequest request) {
        logger.info("Start the PrintChallan()");
        try {
            bindModel(request);
            UserSession session =UserSession.getCurrent();
            final Organisation org = session.getOrganisation();
            ReceivableDemandEntryDTO receivableDemandEntryDto = this.getModel().getReceivableDemandEntryDto();
            CommonChallanDTO offline = this.getModel().getOfflineDTO();
            receivableDemandEntryDto.setRefNumber(offline.getApplNo().toString());
            // setting Invoice Data
            if (session.getLoggedLocId() != null) {
                TbLocationMas wardLocation = iLocationMasService.findById(session.getEmployee().getTbLocationMas().getLocId());
                String wardAddress = replaceNull(wardLocation.getLocNameEng()) + MainetConstants.WHITE_SPACE + replaceNull(wardLocation.getLocAddress());
                receivableDemandEntryDto.setWardAddress(wardAddress);
                TbFicoLocationDTO locAreaCode=iLocationMasService.getFundCenterDetailsByLocId(session.getEmployee().getTbLocationMas().getLocId());
                receivableDemandEntryDto.setFicoLocation(locAreaCode);
            }
            
            String district = "MUMBAI";
            String state = "MAHARASHTRA";
            String orgAddress = replaceNull(org.getOrgAddress()) + MainetConstants.WHITE_SPACE + district + MainetConstants.WHITE_SPACE + state;
            receivableDemandEntryDto.setOrgAddress(orgAddress);
            receivableDemandEntryDto.setOrgGSTIN(org.getOrgGstNo());
            receivableDemandEntryDto.setLocName(session.getEmployee().getTbLocationMas().getLocNameEng());
            TbWtCsmrInfoDTO custDTO = this.getModel().getCsmrInfo();
            String applicatntName = replaceNull(custDTO.getCsName()) + MainetConstants.WHITE_SPACE + replaceNull(custDTO.getCsMname()) + MainetConstants.WHITE_SPACE
                    + replaceNull(custDTO.getCsLname());
            receivableDemandEntryDto.getCustomerDetails().setfName(applicatntName);
            receivableDemandEntryDto.setBillNo(offline.getChallanNo());
            receivableDemandEntryDto.setCreatedDate(new Date());
            String custAddress = replaceNull(custDTO.getAddress().getCsAddressLine1()) + MainetConstants.WHITE_SPACE + replaceNull(custDTO.getAddress().getCsAddressLine2()) + MainetConstants.WHITE_SPACE
                    + replaceNull(custDTO.getAddress().getCsAddressLine3()) +
                    MainetConstants.WHITE_SPACE + replaceNull(custDTO.getAddress().getCsAddressLine4()) + MainetConstants.WHITE_SPACE + (custDTO.getAddress().getCsPinCode() == null ? "" : custDTO.getAddress().getCsPinCode());

            receivableDemandEntryDto.setCustFullAddress(custAddress);
            receivableDemandEntryDto.setBillAmount(new BigDecimal(offline.getAmountToPay()));
            final String amountInWords = Utility.convertBiggerNumberToWord(new BigDecimal(offline.getAmountToPay()));
            receivableDemandEntryDto.setBillAmountStr(amountInWords);
            String deptName = tbDepartmentService.findDepartmentById(offline.getDeptId()).getDpDeptdesc();
            receivableDemandEntryDto.setDeptName(deptName);
      
            this.getModel().setReceivableDemandEntryDto(receivableDemandEntryDto);
            return new ModelAndView("SupplementaryChallan", MainetConstants.FORM_NAME, this.getModel());
        } catch (final Exception e) {
            logger.error("Exception while printing Receivable Demand challan :", e);
        }
        return null;
    }
    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }
    
    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "getFilterData")
    public RedirectView getFilterGridDataList(HttpServletRequest request, RedirectAttributes redirectAttribute,
            @RequestParam(value = "applicationId", required = false) String applicationId)
            throws Exception {
        List<UserTaskDTO> list = new ArrayList<>();
        RedirectView view = new RedirectView();
        String url = "AdminHome.html";
        try {
            list = taskService.getTaskList(applicationId);
            UserTaskDTO obj = list.get(0);
            String appId = (obj.getApplicationId() != null) ? obj.getApplicationId().toString() : ((obj.getReferenceId() != null) ? obj.getReferenceId() : "");
            String serviceId = obj.getServiceId().toString();
            url = obj.getServiceEventUrl();
            Long actualTaskId = obj.getTaskId();
            redirectAttribute.addAttribute("appNo", appId);
            redirectAttribute.addAttribute("taskId", serviceId);
            redirectAttribute.addAttribute("actualTaskId", actualTaskId);
            redirectAttribute.addAttribute("flag", MainetConstants.FlagB);
            view.setContextRelative(true);
            view.setUrl(MainetConstants.operator.FORWARD_SLACE + url + "?showDetails");
        } catch (Exception ex) {
            logger.error("Exception while fatching dashboard application list", ex);
        }
        return view;
    }
    
    
    
    
    //added sanu
 // === OTP: send ===
    @RequestMapping(params = "sendPlumberOtp", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> sendPlumberOtp(HttpServletRequest req) {
        Map<String, Object> res = new HashMap<>();
        try {
            // inputs the portal code sends
            String plumberIdStr = req.getParameter("csmrInfo.plumId");
            String isReg         = req.getParameter("reqDTO.isULBRegisterd"); // "Y"/"N"
            String mobile        = req.getParameter("plumberContactNo");
            String email         = req.getParameter("plumberEmailId");

            // basic guards
            if (plumberIdStr == null || plumberIdStr.trim().isEmpty()) {
                return json(false, "Plumber not selected");
            }
            Long plumberId = Long.valueOf(plumberIdStr);
            if (!"Y".equalsIgnoreCase(isReg)) {
                return json(false, "OTP allowed only for registered plumbers");
            }
            if (mobile == null || !mobile.matches("^\\d{10}$")) {
                return json(false, "Valid 10-digit plumber mobile is required");
            }

            // generate + store
            String otp = plumberOtpService.generateAndStore(UserSession.getCurrent(), plumberId);

            // deliver (use your existing utilities; ignore failures softly)
            try {
                // SMS
                WaterCommonUtility.sendSMS(mobile, "OTP for plumber verification: " + otp);
            } catch (Exception ignore) { /* log if needed */ }

            try {
                // Email
                if (email != null && email.contains("@")) {
                    WaterCommonUtility.sendEMail(email, "Plumber OTP",
                            "Your OTP for plumber verification is: " + otp);
                }
            } catch (Exception ignore) { /* log if needed */ }

            return json(true, "OTP sent");
        } catch (Exception e) {
            LOGGER.error("sendPlumberOtp error", e);
            return json(false, "Failed to send OTP");
        }
    }

    // === OTP: verify ===
    @RequestMapping(params = "verifyPlumberOtp", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> verifyPlumberOtp(HttpServletRequest req) {
        try {
            String plumberIdStr = req.getParameter("csmrInfo.plumId");
            String entered      = req.getParameter("enteredOtp");

            if (entered == null || !entered.matches("\\d{6}")) {
                return json(false, "Please enter a valid 6-digit OTP.");
            }
            if (plumberIdStr == null || plumberIdStr.trim().isEmpty()) {
                return json(false, "Plumber not selected");
            }
            Long plumberId = Long.valueOf(plumberIdStr);

            boolean ok = plumberOtpService.verify(UserSession.getCurrent(), plumberId, entered);
            return ok ? json(true, "OTP verified") : json(false, "OTP verification failed");
        } catch (Exception e) {
            LOGGER.error("verifyPlumberOtp error", e);
            return json(false, "Failed to verify OTP");
        }
    }

    // small helper
    private Map<String, Object> json(boolean ok, String msg) {
        Map<String, Object> m = new HashMap<>();
        m.put("ok", ok);
        m.put("msg", msg);
        return m;
    }


}
