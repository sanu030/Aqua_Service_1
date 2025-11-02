package com.abm.mainet.water.ui.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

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
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.brms.datamodel.CheckListModel;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping("/NoDuesApplicationForm.html")
public class NoDuesApplicationFormController extends AbstractFormController<NoDuesFormModel> {

    @Autowired
    ServiceMasterService serviceMaster;

    @Resource
    IFileUploadService fileUpload;

    @Resource
    private NewWaterConnectionService waterConnectionService;

    @Autowired
    private NoDuesService noDueService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private BRMSCommonService brmsCommonService;

    private static final Logger LOGGER = LoggerFactory.getLogger(NoDuesApplicationFormController.class);

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("NoDuesApplicationForm.html");
        fileUpload.sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
        final NoDuesFormModel model = this.getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final ServiceMaster service = serviceMaster
                .getServiceByShortName(MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE, orgId);
        model.setServiceMaster(service);
        model.setServiceId(service.getSmServiceId());
        final Long deptId = service.getTbDepartment().getDpDeptid();
        model.setDeptId(deptId);
        final List<LookUp> locationList = waterConnectionService.getLocationOrderbyCityEasternWestern();
        model.setLocation(locationList);
        model.setServiceName(service.getSmServiceName());
        model.getNoDuesDto().setServiceShortCode(service.getSmShortdesc());
        model.getNoDuesDto().setLocId(UserSession.getCurrent().getLoggedLocId());
        return new ModelAndView("NoDuesApplicationForm", MainetConstants.FORM_NAME, getModel());

    }

    private void setRequestApplicantDetails(final NoDuesFormModel model) {
        final NoDuesRequestDTO reqDTO = model.getNoDuesDto();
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
        reqDTO.setLocId(appDTO.getDwzid1());
        reqDTO.setCityName(appDTO.getVillageTownSub());
        reqDTO.setBlockName(appDTO.getBlockName());
        reqDTO.setHouseComplexName(appDTO.getHousingComplexName());
        reqDTO.setFlatBuildingNo(appDTO.getFlatBuildingNo());
        if ((appDTO.getAadharNo() != null) && !appDTO.getAadharNo().equals(MainetConstants.BLANK)) {
            reqDTO.setUid(Long.valueOf(appDTO.getAadharNo()));
        }
        reqDTO.setGender(appDTO.getGender());

        reqDTO.setApmPostalAddress1(appDTO.getApmPostalAddress1());
        reqDTO.setApmPostalAddress2(appDTO.getApmPostalAddress2());
        reqDTO.setApmPostalAddress3(appDTO.getApmPostalAddress3());
        reqDTO.setApmPostalAddress4(appDTO.getApmPostalAddress4());
        reqDTO.setApaPostalPincode(appDTO.getApaPostalPincode());
        reqDTO.setSacNo(appDTO.getSacNo());
    }

    @SuppressWarnings("unchecked")
    @RequestMapping(params = "getCheckList", method = RequestMethod.POST)
    public ModelAndView getCheckList(final HttpServletRequest httpServletRequest) {
        getModel().bind(httpServletRequest);
        ModelAndView mv = null;
        final NoDuesFormModel model = getModel();
        final Organisation org = UserSession.getCurrent().getOrganisation();
        final NoDuesRequestDTO reqDTO = model.getNoDuesDto();
        setRequestApplicantDetails(model);
        getModel().setApplicantDetailDto(model.getApplicantDetailDto());
        if (model.validateInputs()) {
            // [START] BRMS call initialize model
            final WSRequestDTO requestDTO = new WSRequestDTO();
            requestDTO.setModelName("ChecklistModel");
            WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
                final List<Object> checklistModel = this.castResponse(response, CheckListModel.class, 0);
                final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);

                checkListModel2.setServiceCode(MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE);
                checkListModel2.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);

                checkListModel2.setOrgId(org.getOrgid());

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

                        mv = new ModelAndView("NoDuesApplicationFormValidn", MainetConstants.FORM_NAME, getModel());
                    } else {

                        setRequestApplicantDetails(model);
                        getModel().setApplicantDetailDto(model.getApplicantDetailDto());
                        mv = new ModelAndView("NoDuesApplicationFormView", MainetConstants.FORM_NAME, getModel());
                    }

                } else {
                    mv = new ModelAndView(PrefixConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
                }
            } else {
                mv = new ModelAndView(PrefixConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
            }
        } else {
            mv = new ModelAndView("NoDuesApplicationFormValidn", MainetConstants.FORM_NAME, getModel());
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @SuppressWarnings("unchecked")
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

    @Override
    @RequestMapping(params = "saveNoDuesform", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        List<DocumentDetailsVO> docs = model.getCheckList();
        docs = fileUpload.prepareFileUpload(docs);
        model.getNoDuesDto().setDocumentList(docs);

        if (getModel().saveForm()) {
            return jsonResult(JsonViewObject.successResult("Your Application Is Submitted SuccessFully. Your Application No is :"
                    + model.getApmApplicationId() + ". Please Note it for future reference."));
        }
        return defaultMyResult();
    }

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, params = "viewApplication")
    public ModelAndView getDocumentDetails(final HttpServletRequest httpServletRequest,
            @RequestParam("applicationNumber") String applicationNumber) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        // Added to handle Exception
        try {
            NoDuesRequestDTO reqDto = noDueService.getNoDuesDetailsByApplicationId(applicationNumber,
                    UserSession.getCurrent().getOrganisation().getOrgid());
            model.setNoDuesDto(reqDto);
            model.getResPlanDetails().clear();
            model.getNonResPlanDetails().clear();
            model.getEscPlanDetails().clear();
            model.getMeteredConnDetails().clear();
            model.getUnMeteredConnDetails().clear();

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
            model.setAttachmentList((iChecklistVerificationService.findAttachmentsForAppId(Long.valueOf(applicationNumber), null,
                    UserSession.getCurrent().getOrganisation().getOrgid())));
        } catch (Exception e) {
            LOGGER.error("Exception Occured While Fetching the Applicant Details For NO Dues :", e);
        }
        return customResult("NoDuesApplicationView");
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, params = "getApplicationData")
    public ModelAndView viewApplicationFrom(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final NoDuesFormModel model = getModel();
        final List<LookUp> locationList = waterConnectionService.getLocationOrderbyCityEasternWestern();
        model.setLocation(locationList);
        return new ModelAndView("NoDuesApplicationView", "command", model);
    }
}
