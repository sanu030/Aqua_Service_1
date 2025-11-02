package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.IOException;
import java.util.Map.Entry;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.PlumberQualificationDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/PlumberLicense.html")
public class NewPlumberLicenseController extends AbstractFormController<PlumberLicenseFormModel> {

    @Autowired
    private ServiceMasterService serviceMaster;

    @Resource
    private IFileUploadService fileUpload;
    
    @Autowired
    private PlumberLicenseService plumberLicenseService;
    
    @Autowired
    private IFileUploadService fileUploadService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();

        ModelAndView mv = null;
        mv = new ModelAndView("PlumberLicenseForm", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "getPlumberForm")
    public ModelAndView plumberForm(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();

        ModelAndView mv = null;
        mv = new ModelAndView("PlumberLicenseFormData", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView modelAndView = null;
        final PlumberLicenseFormModel model = getModel();
        Pattern pattern = Pattern.compile("[A-Za-z]{5}[0-9]{4}[A-Za-z]{1}");
        Matcher matcher = pattern.matcher(model.getPlumDto().getPanNum());

        if (model.getPlumDto().getPinCode() != null
                && !model.getPlumDto().getPinCode().toString().startsWith(MainetConstants.Common_Constant.NUMBER.FOUR)) {
            model.addValidationError("Pin Code Should start with 4");
        }

        if (!matcher.matches()) {
            model.addValidationError("Please enter valid Pan Number");
        }
        if (model.hasValidationErrors()) {
            return defaultMyResult();
        }
        try {
            for (final Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                if (entry.getKey().longValue() == 0) {
                    final Set<File> set = entry.getValue();
                    final File file = set.iterator().next();
                    String bytestring = MainetConstants.BLANK;
                    final Base64 base64 = new Base64();
                    try {
                        bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                    } catch (final IOException e) {
                        logger.error("Exception has been occurred in file byte to string conversions", e);
                    }
                    final String plumberImage = file.getName();
                    model.getPlumDto().setPlumImage(plumberImage);
                    model.getPlumDto().setImageByteCode(bytestring);
                    break;
                }
            }

            final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE,
                    orgId);
            String serviceCode = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
            model.getPlumDto().setServiceId(serviceId);
            model.getPlumDto().setOrgId(orgId);
            model.findApplicableCheckListAndCharges(serviceId, orgId, serviceCode);
            modelAndView = new ModelAndView("PlumberLicenseFormValidn", MainetConstants.CommonConstants.COMMAND, model);
            if (model.getBindingResult() != null) {
                modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            }
        } catch (final Exception ex) {
            logger.error("Exception has been occurred in getChecklist and charges", ex);
            modelAndView = defaultExceptionFormView();
        }
        return modelAndView;
    }

    @RequestMapping(method = RequestMethod.POST, params = "EditPlumberData")
    public ModelAndView editPlumberDetails(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();
      //  sessionCleanup(httpServletRequest);
        final PlumberLicenseFormModel model = getModel();
        model.setDocumentList(new ArrayList<>());
        model.setCheckListNCharges(MainetConstants.FlagN);
        return new ModelAndView("ViewPlumberDetail", "command", model);
    }
    
    @RequestMapping(method= RequestMethod.POST,params = "getPlumberLicenseFormData")
    public ModelAndView getPlumberLicenseFormData(final HttpServletRequest httpServletRequest,final HttpServletResponse httpServletResponse){
    	getModel().bind(httpServletRequest);
    	final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
    	final PlumberLicenseFormModel model = getModel();
        ModelAndView modelAndView = null;
        
        fileUploadService.validateUpload(model.getBindingResult());
        if (model.hasValidationErrors()) {
        	  return defaultMyResult();
        }
        try {
        	//  fileUploadService.validateUpload(getBindingResult());
            model.setHideConditionFlag(MainetConstants.FlagY);
            String lookUpDesc = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(model.getPlumDto().getApplicantTitle(), UserSession.getCurrent().getOrganisation())
                    .getLookUpCode();
            model.getPlumDto().setPlumCpdTitle(lookUpDesc);
            
            String lookGenderDesc = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(model.getPlumDto().getPlumSex(), UserSession.getCurrent().getOrganisation())
                    .getDescLangFirst();
            model.getPlumDto().setPlumGender(lookGenderDesc);
            if(model.getCheckList()!=null && !model.getCheckList().isEmpty()) {
	            List<CFCAttachment>documentList = plumberLicenseService.preparePreviewOfFileUpload(model.getDocumentList(),model.getCheckList());
	            model.setDocumentList(documentList);
            }

            /*                  
            for(PlumberQualificationDTO qualfication : model.getPlumDto().getPlumberQualificationDTOList()) {
            	 String lookCourseDesc  = CommonMasterUtility.getNonHierarchicalLookUpObject(qualfication.getPlumQualId(), UserSession.getCurrent().getOrganisation()).getDescLangFirst();
            	 qualfication.setPlumCourseName(lookCourseDesc);
            }
         */
			modelAndView = new ModelAndView("getPlumberLicenseFormData", MainetConstants.CommonConstants.COMMAND,
					model);
			 
			if (model.getBindingResult() != null) {
				modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME,
						getModel().getBindingResult());
			}
		} catch (final Exception ex) {
			modelAndView = defaultExceptionFormView();
			throw new FrameworkException(
					"Exception has been occurred in getChecklist and charges",
					ex);
		}
		return modelAndView;
	}


    /*
     * @RequestMapping(params = "save", method = RequestMethod.POST) public ModelAndView savePlumberLicenseForm(final
     * HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) {
     * getModel().bind(httpServletRequest); PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO(); final
     * PlumberLicenseFormModel model = getModel(); ModelAndView modelAndView = null; try { responseDTO =
     * plumberLicenseService.savePlumberLicenseDetails(model.getPlumDto()); } catch (final Exception ex) {
     * responseDTO.setStatus(MainetConstants.Req_Status.FAIL);
     * log.error("Exception occured at Saving data for Plumber License Controller", ex); } modelAndView = new
     * ModelAndView("PlumberLicenseFormValidn", MainetConstants.FORM_NAME, getModel());
     * modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult()); return
     * modelAndView; }
     */

}
