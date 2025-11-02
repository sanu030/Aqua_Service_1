package com.abm.mainet.water.ui.controller;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.MainetConstants.WaterServiceShortCode;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.CustomerInfoDTO;
import com.abm.mainet.water.dto.WaterDeconnectionRequestDTO;
import com.abm.mainet.water.dto.WaterDisconnectionResponseDTO;
import com.abm.mainet.water.service.WaterDisconnectionService;
import com.abm.mainet.water.ui.model.WaterDisconnectionModel;

@Primary @Controller
@RequestMapping("/WaterDisconnectionForm.html")
public class WaterDisconnectionController extends AbstractFormController<WaterDisconnectionModel> {

    private static Logger log = Logger.getLogger(WaterDisconnectionController.class);

    @Autowired
    private ServiceMasterService serviceMaster;

    @Resource
    private WaterDisconnectionService waterDisconnectionService;

    @Resource
    private IFileUploadService fileUploadService;

    private static final String SEARCH_CONNECTION_DETAILS = "searchConnectionDetails";

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUploadService.sessionCleanUpForFileUpload();

        try {
            getModel().initializeApplicantDetail();
            final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            final ServiceMaster smServiceMaster = serviceMaster.getServiceByShortName(WaterServiceShortCode.WATER_DISCONNECTION,
                    orgId);
            final Long serviceId = smServiceMaster.getSmServiceId();
            getModel().setUlbPlumber(MainetConstants.RnLCommon.Y_FLAG);
            getModel().setServiceId(serviceId);
            getModel().setDeptId(smServiceMaster.getTbDepartment().getDpDeptid());
        } catch (final Exception exception) {
            log.error("Exception found : ", exception);
            ModelAndView modelAndView;
            modelAndView = new ModelAndView(MainetConstants.DEFAULT_EXCEPTION_VIEW, MainetConstants.FORM_NAME,
                    getModel());
            return modelAndView;
        }
        return super.index();
    }

    @RequestMapping(params = "saveWaterForm", method = RequestMethod.POST)
    public ModelAndView searchAllDefaulter(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);

        final WaterDisconnectionModel model = getModel();

        try {
            if (model.saveWaterForm()) {
                return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
            }
        } catch (final Exception ex) {
            logger.error(ex);
            return jsonResult(JsonViewObject.failureResult(ex));
        }

        return defaultMyResult();
    }

    @RequestMapping(params = SEARCH_CONNECTION_DETAILS, method = RequestMethod.POST)
    public ModelAndView getConnectionDetails(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        ModelAndView mv;
        final WaterDisconnectionModel model = getModel();
        model.validateApplicantDetail();
        if (!model.hasValidationErrors()) {
            final WaterDeconnectionRequestDTO waterRequestDto = new WaterDeconnectionRequestDTO();
            waterRequestDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
            waterRequestDto.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
            waterRequestDto.setConnectionNo(getModel().getConnectionNo());

            final WaterDisconnectionResponseDTO waterResponseDto = waterDisconnectionService
                    .getConnectionsAvailableForDisConnection(waterRequestDto);
            if (waterResponseDto.getConnectionList().size() == 1) {
                final CustomerInfoDTO customerInfoDTO = waterResponseDto.getConnectionList().get(0);
                getModel().setConnectionNo(customerInfoDTO.getCsCcn());
                getModel().setConsumerName(customerInfoDTO.getConsumerName());
                getModel().setAreaName(customerInfoDTO.getCsAdd());
                getModel().setConnectionList(waterResponseDto.getConnectionList());

            } else {

                getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.discon.norecod",
                        new Object[] { getModel().getConnectionNo() }));
            }
        }
        mv = new ModelAndView("WaterDisconnectionValidn", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());

        return mv;
    }

    @RequestMapping(method = { RequestMethod.POST }, params = "getCheckListAndCharges")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest request) {
        bindModel(request);
        final WaterDisconnectionModel model = getModel();
        model.validateApplicantDetail();
        model.validateConnectionDetail();
        if (!model.hasValidationErrors()) {

            try {

                final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
                model.findApplicableCheckListAndCharges(model.getServiceId(), orgId);
                model.setEnableSubmit(true);
            } catch (final Exception ex) {
                throw new FrameworkException(ex);
            }
        }

        return defaultMyResult();
    }

}