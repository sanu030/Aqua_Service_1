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
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ChangeOfOwnerRequestDTO;
import com.abm.mainet.water.dto.ChangeOfOwnerResponseDTO;
import com.abm.mainet.water.service.ChangeOfOwnerShipService;
import com.abm.mainet.water.ui.model.ChangeOfOwnerShipModel;

/**
 * @author Hiren.Poriya
 * @since 07-July-2016
 */
@Primary @Controller
@RequestMapping("/ChangeOfOwnership.html")
public class ChangeOfOwnerShipController extends AbstractFormController<ChangeOfOwnerShipModel> {

    @Resource
    private ChangeOfOwnerShipService iChangeOfOwnerShipService;

    @Autowired
    private transient ServiceMasterService serviceMaster;

    private static final Logger LOGGER = LoggerFactory.getLogger(ChangeOfOwnerShipController.class);

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        try {
            getModel().initializeApplicantDetail();
            final ServiceMaster service = serviceMaster.getServiceByShortName(
                    MainetConstants.ServiceShortCode.WATER_CHANGEOFOWNER, UserSession.getCurrent().getOrganisation().getOrgid());
            getModel().setServiceId(service.getSmServiceId());
            final Long deptId = service.getTbDepartment().getDpDeptid();
            getModel().setDeptId(deptId);
        } catch (final Exception ex) {
            LOGGER.error("Error Occurred while rendering Form:", ex);
            return defaultExceptionView();
        }

        return new ModelAndView("ChangeOfOwnershipFromDept", MainetConstants.CommonConstants.COMMAND, getModel());

    }

    /**
     * 
     * @param httpServletRequest
     * @return
     */
    @SuppressWarnings("unchecked")
    @RequestMapping(method = { RequestMethod.POST }, params = "getConnectionRecords")
    public ModelAndView getConnectionRecord(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);

        ChangeOfOwnerResponseDTO responseDTO = null;
        final ChangeOfOwnerShipModel model = getModel();

        try {
            final ChangeOfOwnerRequestDTO requestVo = model.getChangeOwnerMaster();
            requestVo.setOrgnId(UserSession.getCurrent().getOrganisation().getOrgid());
            requestVo.setServiceId(getModel().getServiceId()); // test it
            requestVo.setUserEmpId(UserSession.getCurrent().getEmployee().getEmpId());
            requestVo.setLangId(UserSession.getCurrent().getLanguageId());
            requestVo.setConnectionNo(model.getChangeOwnerResponse().getConnectionNumber());

            responseDTO = iChangeOfOwnerShipService.fetchAndVelidatetConnectionData(requestVo.getConnectionNo(), requestVo.getOrgnId());
            getModel().setChangeOwnerResponse(responseDTO);
            if (responseDTO != null) {
                if (MainetConstants.RnLCommon.Y_FLAG.equals(responseDTO.getCanApplyOrNot())) {

                    getModel().setValidConnectionNo(responseDTO.getConnectionNumber());
                    getModel().getChangeOwnerMaster().setCsIdn(responseDTO.getConId());
                    getModel().setChangeOwnerResponse(responseDTO);

                    if (responseDTO.getCooOtitle() != null) {
                        responseDTO.setOldOwnerFullName(
                                getOldOwnerFullName(responseDTO.getOldOwnerFullName(), responseDTO.getCooOtitle()));
                    }
                    getModel().getOwnerDTO().getCsmrInfoDTO().setTrmGroup1(responseDTO.getTrmGroup1());
                    getModel().getOwnerDTO().getCsmrInfoDTO().setTrmGroup2(responseDTO.getTrmGroup2());

                } else {
                    getModel().addValidationError(responseDTO.getCanApplyOrNot());
                    getModel().setChangeOwnerResponse(responseDTO);
                }
            }
        } catch (final Exception e) {
            LOGGER.error("Exception while fetching the old connection Record for change of ownership", e);
            return defaultExceptionFormView();
        }

        final ModelAndView modelAndView = new ModelAndView("OldOwnerDetails", MainetConstants.CommonConstants.COMMAND,
                getModel());

        if (getModel().getBindingResult() != null) {
            modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX
                    + MainetConstants.FORM_NAME, getModel().getBindingResult());
        }

        return modelAndView;

    }

    @RequestMapping(method = { RequestMethod.POST }, params = "getCheckListAndCharges")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView modelAndView = null;
        try {
            if (!getModel().validateFormData(getModel().getChangeOwnerMaster())) {

                getModel().findApplicableCheckListAndCharges(MainetConstants.ServiceShortCode.WATER_CHANGEOFOWNER, orgId);
                // change it accordingly as above

                getModel().setEnableSubmit(true);

            }
            modelAndView = new ModelAndView("OldOwnerDetails", MainetConstants.CommonConstants.COMMAND, getModel());
            if (getModel().getBindingResult() != null) {
                modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX
                        + MainetConstants.FORM_NAME, getModel().getBindingResult());
            }
            getModel().setCheckFlag(MainetConstants.RnLCommon.Y_FLAG);
        } catch (final Exception ex) {
            modelAndView = defaultExceptionFormView();
            LOGGER.error("Problem while finding checklist and charges: ", ex);
        }

        return modelAndView;
    }

    private String getOldOwnerFullName(final String name, final long title) {

        return getModel().titleDesc(title) + MainetConstants.WHITE_SPACE + name;
    }

}
