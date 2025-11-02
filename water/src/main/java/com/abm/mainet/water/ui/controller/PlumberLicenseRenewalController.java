package com.abm.mainet.water.ui.controller;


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
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/PlumberLicenseRenewal.html")
public class PlumberLicenseRenewalController extends AbstractFormController<PlumberLicenseFormModel> {

    @Autowired
    private PlumberLicenseService plumberLicenseService;

    @Autowired
    private ServiceMasterService serviceMaster;

    @Autowired
    private IFileUploadService fileUploadService;

    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    IFinancialYearService iFinancialYearService;
   
    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        final PlumberLicenseFormModel model = getModel();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        model.getPlumDto().setOrgId(orgId);
        model.getPlumDto().setFlag(MainetConstants.FlagY);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        ModelAndView mv = null;
        mv = new ModelAndView("PlumberLicenseRenewal", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "getLicApplicantDet")
    public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);

        final PlumberLicenseFormModel model = getModel();
        
       /* final SimpleDateFormat sdf = new SimpleDateFormat(MainetConstants.YEAR_FORMAT);
        Date currentDate = new Date();
        FinancialYear finYr = iFinancialYear.getFinYrByDate(currentDate);
        String strtYr = sdf.format(finYr.getFaToDate());
        String fromDate = MainetConstants.NUMBERS.ONE+MainetConstants.WINDOWS_SLASH+MainetConstants.Common_Constant.NUMBER.ZERO_THREE+MainetConstants.WINDOWS_SLASH+strtYr;
        String toDate = MainetConstants.Common_Constant.NUMBER.THIRTY+MainetConstants.WINDOWS_SLASH+MainetConstants.Common_Constant.NUMBER.ZERO_FOUR+MainetConstants.WINDOWS_SLASH+strtYr;
        Date validFromDate =  Utility.stringToDate(fromDate);
        Date validToDate = Utility.stringToDate(toDate);	 
        if( currentDate.compareTo(validFromDate) >=-1  && currentDate.compareTo(validToDate) <=-1) {
        	model.addValidationError("Renewal of plumber license can applied in between"+fromDate +"and" +toDate );
        	return defaultResult();
         }
        */
        
        model.getPlumDto().setFlag(MainetConstants.FlagN);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        // String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
        if (model.getPlumDto().getPlumberLicenceNo().equals(null) || model.getPlumDto().getPlumberLicenceNo().isEmpty()) {
            model.getPlumDto().setFlag(MainetConstants.FlagY);
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("enter.license"));
        } else {
            /*
             * final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL,
             * orgId);
             */
            /*
             * Object[] result = plumberLicenseService.getPlumberApplicationDetail(model.getPlumDto().getPlumberLicenceNo(),
             * model.getPlumDto());
             */
            PlumberLicenseRequestDTO result = plumberLicenseService.getPlumberDetailsByLicenseNumber(orgId,
                    model.getPlumDto().getPlumberLicenceNo());

            if (result == null) {
                model.getPlumDto().setFlag(MainetConstants.FlagY);
                getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));

            } else {
                model.setPlumDto(result);
            }
            /*
             * } else { PlumberLicenseRequestDTO plumDto = plumberLicenseService.populateApplicationData(
             * model.getPlumDto().getApplicationId(), orgId, langId, null, serviceId, model.getPlumDto().getAmount(),
             * model.getPlumDto().getPlumLicFromDate(), model.getPlumDto().getPlumLicToDate()); }
             */
        }

        ModelAndView mv = null;
        mv = new ModelAndView("SearchAppData", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;

    }

    @RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView modelAndView = null;
        final PlumberLicenseFormModel model = getModel();
        try {

        	final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(model.getPlumDto().getPlumLicToDate());
            
            final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
            final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL,
                    orgId);
            String serviceCode = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
            model.getPlumDto().setServiceId(serviceId);
            model.getPlumDto().setOrgId(orgId);
            
            if(!finYrList.isEmpty()&&finYrList.size()>3) {
           
            model.findApplicableCheckListAndCharges(serviceId, orgId, serviceCode);
        	}else {
        		model.setCheckListNCharges(MainetConstants.FlagY);
        	}
            modelAndView = new ModelAndView("PlumberLicenseRenewalValidn", MainetConstants.CommonConstants.COMMAND, model);
            if (model.getBindingResult() != null) {
                modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            }
        } catch (final Exception ex) {
            logger.error("Exception has been occurred in getChecklist and charges", ex);
            modelAndView = defaultExceptionFormView();
        }
        return modelAndView;
    }

    @Override
    @RequestMapping(params = "saveLicRenewal", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        JsonViewObject respObj = null;
        this.bindModel(httpServletRequest);
        PlumberLicenseFormModel model = this.getModel();
        fileUploadService.validateUpload(model.getBindingResult());
        if (model.hasValidationErrors()) {
            return defaultMyResult();
        }
        PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
      //  Organisation organisation = UserSession.getCurrent().getOrganisation();
        Integer langId = UserSession.getCurrent().getLanguageId();
        Long userId = UserSession.getCurrent().getEmployee().getEmpId();
        final Long deptId = departmentService.getDepartmentIdByDeptCode(
                MainetConstants.WATER_DEPARTMENT_CODE, MainetConstants.STATUS.ACTIVE);
        model.getPlumDto().setDeptId(deptId);
        model.getPlumDto().setOrgId(orgId);
        model.getPlumDto().setLangId(langId.longValue());
        model.getPlumDto().setUserId(userId);

        try {
            List<DocumentDetailsVO> docs = model.getCheckList();
            if(docs!=null&&!docs.isEmpty()) {
            docs = model.setFileUploadMethod(docs);
            model.getPlumDto().setDocumentList(docs);
            }
            responseDTO = plumberLicenseService.savePlumberRenewalData(model.getPlumDto());

        } catch (final Exception e1) {
            throw new FrameworkException(
                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
        }

        if (!responseDTO.equals(null)) {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.license.Renewal"));

        } else {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
        }

        return jsonResult(respObj);
    }

}
