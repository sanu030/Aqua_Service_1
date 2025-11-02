package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.MeterCutOFFModel;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;


@Primary @Controller
@RequestMapping("/PlumberMasterEdit.html")
public class PlumberMasterEditController extends AbstractFormController<PlumberLicenseFormModel> {
	    
	 @Autowired
	 private PlumberLicenseService plumberLicenseService;
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        final PlumberLicenseFormModel model = getModel();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        model.getPlumDto().setOrgId(orgId);
        model.getPlumDto().setFlag(MainetConstants.FlagY);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        ModelAndView mv = null;
        mv = new ModelAndView("PlumberMasterEdit", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }
	
	 @RequestMapping(method = RequestMethod.POST, params = "getLicApplicantDet")
	    public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest) {
	        bindModel(httpServletRequest);

	        final PlumberLicenseFormModel model = getModel();
	        model.getPlumDto().setFlag(MainetConstants.FlagN);
	      
	        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
	        // String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
	        if (model.getPlumDto().getPlumberLicenceNo().equals(null) || model.getPlumDto().getPlumberLicenceNo().isEmpty()) {
	            model.getPlumDto().setFlag(MainetConstants.FlagY);
	            getModel().addValidationError(ApplicationSession.getInstance().getMessage("enter.license"));
	        } else {
	            
	            PlumberLicenseRequestDTO result = plumberLicenseService.getPlumberDetailsByLicenseNumber(orgId,
	                    model.getPlumDto().getPlumberLicenceNo());

	            if (result == null) {
	                model.getPlumDto().setFlag(MainetConstants.FlagY);
	                getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));

	            } else {
	                model.setPlumDto(result);
	            }
	            
	        }
	        ModelAndView mv = null;
	        mv = new ModelAndView("SearchAppDataPlum", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	        return mv;

	    }

		@Override
		@RequestMapping(params = "saveform", method = RequestMethod.POST)
		public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
			try {
				bindModel(httpServletRequest);
				final PlumberLicenseFormModel model = getModel();
				if (model.saveFormEdit()) {
					return jsonResult(JsonViewObject
							.successResult(getApplicationSession().getMessage("Plumber Update Successfully")));
				}
			} catch (final Exception ex) {
				throw new FrameworkException("Sorry,Error Occured during Saved or Update Plumber data.", ex);
			}
			return defaultMyResult();
		}
		
		
		
		
		
}
