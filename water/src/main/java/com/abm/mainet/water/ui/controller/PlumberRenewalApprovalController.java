package com.abm.mainet.water.ui.controller;

import java.util.Calendar;
import java.util.Date;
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
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.PlumberLicenseRepository;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/PlumberRenewalApproval.html")
public class PlumberRenewalApprovalController extends AbstractFormController<PlumberLicenseFormModel> {

    @Autowired
    PlumberLicenseService plumberLicenseService;

    @Autowired
    ServiceMasterService iServiceMasterService;
    
    @Autowired
    private TbCfcApplicationMstService tbCfcApplicationMstService;
    
    @Autowired
    IFinancialYearService iFinancialYearService;
    
   

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {

        sessionCleanup(httpServletRequest);
        final PlumberLicenseFormModel model = getModel();
        model.getPlumDto().setFlag(MainetConstants.FlagY);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView mv = null;
        mv = new ModelAndView("PlumberRenewalApprove", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "getApplicantDetails")
    public ModelAndView searchApplicantRecords(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        String reciptDate = null;

        final PlumberLicenseFormModel model = getModel();
        if (model.getPlumDto().getApplicationId() == null && model.getPlumDto().getReceiptNo() == null) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
        } else {
        	
        	if(model.getPlumDto().getRefNum()!=null) {
            	final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(model.getPlumDto().getRefNum(), UserSession.getCurrent().getOrganisation().getOrgid());
            	model.getPlumDto().setApplicationId(applicationId);
            	}
        	
        	
            List<Object[]> result = plumberLicenseService.getReceiptDetails(model.getPlumDto());
            String receiptNo = model.getPlumDto().getReceiptNo();
            if (result == null) {
                getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
            } else {
                model.getPlumDto().setFlag(MainetConstants.FlagN);
                PlumberLicenseRequestDTO plumDetail = plumberLicenseService.getValidDates(model.getPlumDto().getApplicationId());
                Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
                int langId = UserSession.getCurrent().getLanguageId();
                String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
                final Long serviceId = iServiceMasterService.getServiceId(
                		serviceName,
                        orgId);
                final Long regularRenewalServiceId = iServiceMasterService.getServiceId(
                        MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL,
                        orgId);
                if (serviceId == model.getPlumDto().getServiceId()||regularRenewalServiceId == model.getPlumDto().getServiceId()) {
                    PlumberLicenseRequestDTO plumDto = plumberLicenseService.populateApplicationData(
                            model.getPlumDto().getApplicationId(), orgId, langId,
                            serviceName, serviceId, model.getPlumDto().getAmount(), plumDetail.getPlumLicFromDate(),
                            plumDetail.getPlumLicToDate());
                    plumDto.setReceiptNo(receiptNo);
                    model.setPlumDto(plumDto);
                    final FinancialYear finYear=  iFinancialYearService.getFinYrByDate(plumDetail.getPlumLicToDate());
                    final List<FinancialYear> finYrList = iFinancialYearService.getFinanceYearListAfterByFyId(orgId, finYear.getFaYear());
                 
                    
                    Object[] receiptDet = result.get(0);
                    if (receiptDet[5] != null) {
                        model.getPlumDto().setPlumRenewFromDate(Utility.stringToDate(receiptDet[5].toString(), MainetConstants.DATE_FORMATS));
                    
                    }
                    if(finYrList!=null && !finYrList.isEmpty()) {
                    	FinancialYear fin=finYrList.get(finYrList.size()-1);
                    	if(fin!=null) {
                             model.getPlumDto().setPlumRenewToDate(fin.getFaToDate());
                    	}
                    }else {
                           model.getPlumDto().setPlumRenewToDate(UserSession.getCurrent().getFinEndDate());
                    }
                 
                   
                   /* Date curentDate = new Date();
                    Calendar calendar = Calendar.getInstance();
                    Integer year = calendar.get(Calendar.YEAR);
                    Integer nextYear = calendar.get(Calendar.YEAR + 1);
                    String toDate = MainetConstants.Common_Constant.NUMBER.THREE + MainetConstants.Common_Constant.NUMBER.ONE
                            + MainetConstants.WINDOWS_SLASH
                            + MainetConstants.Common_Constant.NUMBER.ZERO_THREE + MainetConstants.WINDOWS_SLASH + year;
                    String nextToDate = MainetConstants.Common_Constant.NUMBER.THREE + MainetConstants.Common_Constant.NUMBER.ONE
                            + MainetConstants.WINDOWS_SLASH
                            + MainetConstants.Common_Constant.NUMBER.ZERO_THREE + MainetConstants.WINDOWS_SLASH + nextYear;
                    Date validToDate = Utility.stringToDate(toDate);
                    Date nextYrValidToDate = Utility.stringToDate(nextToDate);
                    model.getPlumDto().setPlumRenewFromDate(new Date());
                    if (curentDate.before(validToDate)) {
                        model.getPlumDto().setPlumRenewToDate(validToDate);
                    } else if (curentDate.after(validToDate)) {
                        model.getPlumDto().setPlumRenewToDate(nextYrValidToDate);
                    }*/
                } else {
                    model.getPlumDto().setFlag(MainetConstants.FlagY);
                    model.getPlumDto().setApplicationId(null);
                    getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
                }
            }
        }
        ModelAndView mv = null;
        mv = new ModelAndView("PlRenewalAppData", MainetConstants.CommonConstants.COMMAND, model);
        if (model.getBindingResult() != null) {
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        }

        return mv;

    }

    @Override
    @RequestMapping(params = "updateRenewal", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        JsonViewObject respObj = null;
        this.bindModel(httpServletRequest);
        PlumberLicenseFormModel model = this.getModel();
        String toDate = Utility.dateToString(model.getPlumDto().getPlumLicToDate());
        String renewToDate = Utility.dateToString(model.getPlumDto().getPlumRenewToDate());
        if (toDate.equals(renewToDate)) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.license.generated"));
            return defaultMyResult();
        }

        boolean saveflag = plumberLicenseService.updateValiDates(model.getPlumDto());
        if (saveflag) {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.license.approved.renewed"));

        } else {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
        }

        return jsonResult(respObj);
    }
}
