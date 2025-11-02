package com.abm.mainet.water.ui.controller;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ChangeOfUsageDTO;
import com.abm.mainet.water.dto.ChangeOfUsageRequestDTO;
import com.abm.mainet.water.dto.ChangeOfUsageResponseDTO;
import com.abm.mainet.water.dto.CustomerInfoDTO;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ChangeOfUsageModel;

@Primary @Controller
@RequestMapping(ChangeOfUsageController.CHANGE_OF_USAGE_URL)
public class ChangeOfUsageController extends AbstractFormController<ChangeOfUsageModel> {

    private static final String RENDERING_FORM_ERROR = "Error Occurred while rendering Form: ";

    private static final String GET_CONNECTION_INFO = "getConnectionInfo";
    private static final String GET_CHECK_LIST_AND_CHARGES = "getCheckListAndCharges";

    /**
     * URL Of Change Of Usage Service
     */
    static final String CHANGE_OF_USAGE_URL = "/ChangeOfUsage.html";

    /**
     * Form View Of Change Of Usage
     */
    private static final String CHANGE_OF_USAGE_FORM_VIEW = "ChangeOfUsageValidn";

    /**
     * Service Code Of Change Of Usage
     */
    private static final String CHANGE_OF_USAGESERVICE_CODE = MainetConstants.WaterServiceShortCode.CHANGE_OF_USAGE;

    @Autowired
    private ServiceMasterService serviceMaster;

    @Resource
    private IFileUploadService fileUploadService;

    @Autowired
    private WaterCommonService waterCommonService;

    private static final Logger LOGGER = LoggerFactory.getLogger(ChangeOfUsageController.class);

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUploadService.sessionCleanUpForFileUpload();
        try {

            getModel().initializeApplicantDetail();
            final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            final ServiceMaster service = serviceMaster.getServiceByShortName(CHANGE_OF_USAGESERVICE_CODE, orgId);
            getModel().setServiceId(service.getSmServiceId());
            getModel().setDeptId(service.getTbDepartment().getDpDeptid());
        } catch (final Exception ex) {

            LOGGER.error(RENDERING_FORM_ERROR, ex);
            return defaultExceptionView();
        }

        return defaultResult();
    }

    @RequestMapping(method = { RequestMethod.POST }, params = GET_CONNECTION_INFO)
    public ModelAndView getConnectionRecord(final HttpServletRequest request) {
        bindModel(request);

        final ChangeOfUsageModel model = getModel();
        model.validateApplicantDetail();
        if (model.hasValidationErrors()) {

            final ModelAndView modelAndView = new ModelAndView(CHANGE_OF_USAGE_FORM_VIEW, MainetConstants.FORM_NAME, model);
            modelAndView
                    .addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, model.getBindingResult());
            return modelAndView;
        }
        final ChangeOfUsageResponseDTO response = new ChangeOfUsageResponseDTO();
        final ChangeOfUsageRequestDTO requestVo = model.getRequestDTO();
        requestVo.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        requestVo.setServiceId(model.getServiceId());
        requestVo.setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
        requestVo.setLangId((long) UserSession.getCurrent().getLanguageId());
        requestVo.setConnectionNo(model.getRequestDTO().getConnectionNo());

        final CustomerInfoDTO connectionDetail = waterCommonService.getConnectionDetailDto(requestVo.getOrgId(),
                requestVo.getConnectionNo());
        if (null != connectionDetail) {
            response.setCustomerInfoDTO(connectionDetail);
            model.setResultFound(true);
            model.setDualReturn(false);
            final ChangeOfUsageDTO dto = getModel().getRequestDTO().getChangeOfUsage();
            dto.setOldTrmGroup1(response.getCustomerInfoDTO().getTrmGroup1());
            dto.setOldTrmGroup2(response.getCustomerInfoDTO().getTrmGroup2());
            dto.setOldTrmGroup3(response.getCustomerInfoDTO().getTrmGroup3());
            dto.setOldTrmGroup4(response.getCustomerInfoDTO().getTrmGroup4());
            dto.setOldTrmGroup5(response.getCustomerInfoDTO().getTrmGroup5());
            model.setCustomerInfoDTO(response.getCustomerInfoDTO());
            model.getRequestDTO().setChangeOfUsage(dto);
            model.getRequestDTO().setConnectionSize(response.getCustomerInfoDTO().getCsCcnsize());
        } else {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.discon.norecod",
                    new Object[] { requestVo.getConnectionNo() }));
        }
        return new ModelAndView(CHANGE_OF_USAGE_FORM_VIEW, MainetConstants.FORM_NAME, model);

    }

    @RequestMapping(method = { RequestMethod.POST }, params = GET_CHECK_LIST_AND_CHARGES)
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView modelAndView = null;
        getModel().validateApplicantDetail();
        getModel().validateChangeDetail();
        if (getModel().hasValidationErrors()) {

            modelAndView = new ModelAndView(CHANGE_OF_USAGE_FORM_VIEW, MainetConstants.FORM_NAME, getModel());
            modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel()
                    .getBindingResult());
            return modelAndView;
        }

        try {

            if (!getModel().hasValidationErrors()) {
                getModel().findApplicableCheckListAndCharges(getModel().getServiceId(), orgId);
                getModel().setEnableSubmit(true);
            }
            modelAndView = new ModelAndView(CHANGE_OF_USAGE_FORM_VIEW, MainetConstants.FORM_NAME, getModel());
            if (getModel().getBindingResult() != null) {
                modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel()
                        .getBindingResult());
            }
        } catch (final Exception ex) {
            LOGGER.error(GET_CHECK_LIST_AND_CHARGES, ex);
            modelAndView = defaultExceptionFormView();
        }
        getModel().setDualReturn(false);
        getModel().setEnableSubmit(true);
        return modelAndView;
    }

    @RequestMapping(params = "saveScrutinyForm", method = RequestMethod.POST)
    public ModelAndView searchAllDefaulter(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);

        final ChangeOfUsageModel model = getModel();

        try {
            if (model.saveScrutinyForm()) {
                return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
            } else {

            }
        } catch (final Exception ex) {
            logger.error(ex);
            return jsonResult(JsonViewObject.failureResult(ex));
        }

        return defaultMyResult();
    }

}
