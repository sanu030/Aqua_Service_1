
package com.abm.mainet.water.ui.controller;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/PlumberLicenseGenerator.html")
public class PlumberLicenceGeneratorController extends AbstractFormController<PlumberLicenseFormModel> {

    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;

    @Autowired
    PlumberLicenseService plumberLicenseService;

    @Autowired
    ServiceMasterService iServiceMasterService;
    
    @Autowired
    private TbCfcApplicationMstService tbCfcApplicationMstService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {

        sessionCleanup(httpServletRequest);
        final PlumberLicenseFormModel model = getModel();
        model.getPlumDto().setFlag(MainetConstants.FlagY);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView mv = null;
        mv = new ModelAndView("PlumberLicenseGenerator", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "getReciptDet")
    public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        ModelAndView mv = null;
        final PlumberLicenseFormModel model = getModel();
//previously set receipt no like -- model.getReceiptNo()
        if (model.getPlumDto().getRefNum() == null && model.getPlumDto().getReceiptNo() == null) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
        } else {
//at the time of application search it will ger exception
           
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
                Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
                int langId = UserSession.getCurrent().getLanguageId();
                String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
                final Long serviceId = iServiceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE,
                        orgId);
                if (serviceId == model.getPlumDto().getServiceId()) {
                    PlumberLicenseRequestDTO plumDto = plumberLicenseService.populateApplicationData(
                            model.getPlumDto().getApplicationId(), orgId, langId,
                            serviceName, serviceId, model.getPlumDto().getAmount(), model.getPlumDto().getPlumLicFromDate(),
                            model.getPlumDto().getPlumLicToDate());
                    plumDto.setReceiptNo(receiptNo);
                    plumDto.setRefNum(model.getPlumDto().getRefNum());
                    model.setPlumDto(plumDto);
                    model.getPlumDto().setPlumLicFromDate(new Date());
                    model.getPlumDto().setPlumLicToDate(UserSession.getCurrent().getFinEndDate());
                   
                } else {

                    model.getPlumDto().setFlag(MainetConstants.FlagY);
                    model.getPlumDto().setApplicationId(null);
                    getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
                }
            }
        }
        mv = new ModelAndView("LicenseSearchData", MainetConstants.CommonConstants.COMMAND, model);
        if (model.getBindingResult() != null) {
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        }

        return mv;

    }

    /*
     * @RequestMapping(method = RequestMethod.POST, params = "plumberLicGenerator") public @ResponseBody PlumberLicenseRequestDTO
     * generateLicNo(final HttpServletRequest httpServletRequest) { bindModel(httpServletRequest); final PlumberLicenseFormModel
     * model = getModel(); Long orgId = UserSession.getCurrent().getOrganisation().getOrgid(); final Long licNo =
     * seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.MODULE,
     * MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.TABLE, MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.COLUMN, orgId,
     * MainetConstants.RECEIPT_MASTER.Reset_Type, null); model.getPlumDto().setPlumberLicenceNo(licNo.toString()); return
     * model.getPlumDto(); }
     */

    @Override
    @RequestMapping(params = "saveLicGenerator", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        JsonViewObject respObj = null;
        this.bindModel(httpServletRequest);
        PlumberLicenseFormModel model = this.getModel();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long licNo = seqGenFunctionUtility.generateSequenceNo(MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.MODULE,
                MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.TABLE, MainetConstants.PlumberLicense.PLUM_MASTER_TABLE.COLUMN,
                orgId, MainetConstants.PLUMPER_LIC_GENRATOR.Reset_Type, null);
        model.getPlumDto().setPlumberLicenceNo(licNo.toString());
        if (model.getPlumDto().getApplicationId() != null) {
            String LicenseNo = plumberLicenseService.getplumLicenseNo(model.getPlumDto().getApplicationId());
            if (LicenseNo != null) {
                getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.existing") + "" + LicenseNo);
                return defaultMyResult();
            }
        }

        boolean saveflag = plumberLicenseService.updateLicNumber(model.getPlumDto());
        if (saveflag) {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.license.approved") + "" + licNo);

        } else {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
        }

        return jsonResult(respObj);
    }

}
