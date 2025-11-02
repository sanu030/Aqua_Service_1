package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dto.LegalNoticeDto;
import com.abm.mainet.water.service.LegalNoticeService;
import com.abm.mainet.water.ui.model.LegalNoticeModel;

@Primary
@Controller
@RequestMapping("/LegalNotice.html")
public class LegalNoticeController extends AbstractFormController<LegalNoticeModel> {

    protected final Logger logger = Logger.getLogger(LegalNoticeController.class);

    @Autowired
    LegalNoticeService legalNoticeService;
    
    @Autowired
    ILocationMasService locationMasService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("LegalNotice.html");
        return defaultResult();
    }

    @RequestMapping(params = "approvalData", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView approvalData(
            @RequestParam("desgCode") final String desgCode,
            @RequestParam(value = "isBaseUrl", required = false) final String isBaseUrl,
            final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        UserSession session = UserSession.getCurrent();
        List<Long>locIdList = new ArrayList<>();
        if (session.getEmployee().getDesignation().getDsgshortname().equals(MainetConstants.Designation_Code.ALO)) {
        List<String> wardNamesList = new ArrayList<>();
        String wardNames = ApplicationSession.getInstance().getMessage("water.legal.notice.ward.list.for."+session.getEmployee().getEmploginname());
        String[] wardNamesArray = wardNames.split(MainetConstants.operator.COMA);
        wardNamesList = Arrays.asList(wardNamesArray);        
        locIdList=locationMasService.getLocIdListByLocNames(wardNamesList);
        }else {
            locIdList.add(session.getLoggedLocId());
        }
        
        String legalNoticeStartDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.LEGAL_NOTICE_START_DATE, session.getOrganisation()).getOtherField();
        Date legalNoticeStartDate = Utility.stringToDate(legalNoticeStartDateStr);
        List<LegalNoticeDto> dtoList = legalNoticeService
                .getLegalNoticeApprovalData(session.getEmployee().getDesignation().getDsgshortname(),legalNoticeStartDate,locIdList);        
        this.getModel().setLegalNoticeDtoList(dtoList);
        if (isBaseUrl != null && isBaseUrl.equals(MainetConstants.FlagY)) {
            return new ModelAndView("LegalNoticeApprovalBase", "command", getModel());
        } else {
            return new ModelAndView("LegalNoticeApproval", "command", getModel());
        }

    }

    @RequestMapping(params = "viewLegalNotice", method = RequestMethod.POST)
    public ModelAndView viewLegalNotice(@RequestParam("chequeNo") final String chequeNo, @RequestParam("micrCode") final String micrCode, 
            @RequestParam(value = "id", required = false) final Long id, final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final LegalNoticeModel model = this.getModel();
        Optional<LegalNoticeDto> dto = model.getLegalNoticeDtoList().stream()
                .filter(tr -> chequeNo.equals(tr.getChequeNo()) && micrCode.equals(tr.getMicrCode())).findFirst();
        if (dto.isPresent()) {
            LegalNoticeDto legalNotice = dto.get();
            legalNotice.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
            legalNotice= legalNoticeService.getLegalNoticeChargesFromBill(legalNotice);
            legalNotice.setCreatedDate(new Date());
            model.setLegalNoticeDto(legalNotice);
            return new ModelAndView("LegalNoticeView", "command", getModel());
        }
        return new ModelAndView("LegalNoticeApproval", "command", getModel());
    }

    @RequestMapping(method = { RequestMethod.POST }, params = "saveData")
    public ModelAndView searchForfeiture(final HttpServletRequest request) {
        JsonViewObject respObj = null;
        try {
            bindModel(request);
            boolean result = this.getModel().saveForm();
            if (result) {
                if (MainetConstants.FlagA.equals(this.getModel().getLegalNoticeDto().getFlag())
                        || MainetConstants.FlagP.equals(this.getModel().getLegalNoticeDto().getFlag())) {
                    respObj = JsonViewObject.successResult("Application Approved Successfully");
                } else if (MainetConstants.FlagR.equals(this.getModel().getLegalNoticeDto().getFlag())) {
                    respObj = JsonViewObject.successResult("Application Rejected Successfully");
                }
            } else {
                JsonViewObject.failureResult("Exception occured while saving legal Notice");            
            }
        } catch (Exception e) {
            logger.error("Exception occured while saving legal Notice");
            this.getModel().addValidationError("Exception occured while saving legal Notice");
            JsonViewObject.failureResult("Exception occured while saving legal Notice");
        }
        return jsonResult(respObj);
    }
    
    @RequestMapping(params = "approvalLegalNoticeList", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView approvalData(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        List<LegalNoticeDto> dtoList = legalNoticeService.getGeneratedLegalNoticeList(UserSession.getCurrent().getLoggedLocId());
        this.getModel().setLegalNoticeDtoList(dtoList);
        return new ModelAndView("LegalNoticeApprovalList", "command", getModel());
    }
    
    
    @RequestMapping(params = "generateLegalNotice", method = RequestMethod.GET)
    public ModelAndView viewLegalNotice( @RequestParam(value = "legalNoticeId") final Long legalNoticeId, final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final LegalNoticeModel model = this.getModel();
        Optional<LegalNoticeDto> dto = model.getLegalNoticeDtoList().stream()
                .filter(tr -> legalNoticeId.equals(tr.getLegalNoticeId())).findFirst();
        if (dto.isPresent()) {
            LegalNoticeDto legalNotice = dto.get();
            String path = null;
            path = legalNoticeService.generateALONotice(legalNotice);
            this.getModel().setFilePath(path);
            return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());            
        }
        return new ModelAndView("LegalNoticeApprovalList", "command", getModel());
    }

}
