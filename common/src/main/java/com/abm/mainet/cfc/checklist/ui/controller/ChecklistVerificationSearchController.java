/**
 *
 */
package com.abm.mainet.cfc.checklist.ui.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.dto.CheckListVerificationReportParentDTO;
import com.abm.mainet.cfc.checklist.service.ICheckListVerificationReportService;
import com.abm.mainet.cfc.checklist.ui.model.ChecklistVerificationSearchModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.ui.controller.AbstractEntryFormController;
import com.abm.mainet.common.utility.UserSession;

/**
 * @author Vinay.Jangir
 *
 */
@Primary
@Controller
@RequestMapping({ "/ChecklistVerification.html", "/checkListVerification.html" })
public class ChecklistVerificationSearchController extends AbstractEntryFormController<ChecklistVerificationSearchModel> {

    @Autowired
    private IFileUploadService fileUploadService;
    
    @Autowired
    private TbCfcApplicationMstService tbCfcApplicationMstService;

    @Autowired
    ICheckListVerificationReportService iCheckListVerificationReportService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUploadService.sessionCleanUpForFileUpload();

        return super.index();

    }

    @RequestMapping(params = "PrintChecklistReport")
    public ModelAndView printRejAppReport(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse)
            throws IOException {
        bindModel(httpServletRequest);
        final ChecklistVerificationSearchModel model = getModel();
        return printCheckListRejectReport(model, httpServletRequest, httpServletResponse);
    }

    private ModelAndView printCheckListRejectReport(final ChecklistVerificationSearchModel model,
            final HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) {
        final List<CheckListVerificationReportParentDTO> dtolist = iCheckListVerificationReportService.getRejectedAppList(model,
                model.getCheckListReportEntity(), UserSession.getCurrent().getOrganisation());
        
        
        httpServletRequest.setAttribute("dto", dtolist.get(0));
        httpServletRequest.setAttribute("logo",  UserSession.getCurrent().getOrgLogoPath());
        httpServletRequest.setAttribute("sign",  UserSession.getCurrent().getEmployee().getScansignature());
		String reportName = "";
		if (model.getStatusVariable().equalsIgnoreCase(MainetConstants.FlagR)) {

			reportName = "RejectionLetter";
		} else if (model.getStatusVariable().equalsIgnoreCase(MainetConstants.FlagH)) {
			reportName = "QueryLetter";
		}
        if (MainetConstants.Common_Constant.YES.equals(getModel().getRedirectFlag())) {
            getModel().setRedirectURL("AdminHome.html");
        } else {
            getModel().setRedirectURL("ChecklistVerificationSearch.html");
        }
        
        return new ModelAndView(reportName, MainetConstants.FORM_NAME, model);
    }

    @RequestMapping(method = RequestMethod.POST, params = "showDetails")
    public ModelAndView showDetails(final HttpServletRequest httpServletRequest,
            @RequestParam("appNo") final String appNo,@RequestParam("refNo") final String refNo, @RequestParam("actualTaskId") final long actualTaskId) {
        bindModel(httpServletRequest);
        
        fileUploadService.sessionCleanUpForFileUpload();
        if(!appNo.matches("[0-9]+")) {
            final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(refNo, UserSession.getCurrent().getOrganisation().getOrgid());
            getModel().editForm(applicationId);
            }else {
            	getModel().editForm(Long.valueOf(appNo));
            }
        getModel().setRefNum(refNo.toString());
          getModel().setRedirectFlag(MainetConstants.Common_Constant.YES);
        getModel().setTaskId(actualTaskId);      
        if(getModel().getServiceShrtName() != null && (getModel().getServiceShrtName().equals("WNC") || getModel().getServiceShrtName().equals("WSC") || getModel().getServiceShrtName().equals("ADCR") || getModel().getServiceShrtName().equals("NDC"))) {     
            if(getModel().getServiceShrtName().equals("NDC")) {
                getModel().setSiteAddress(tbCfcApplicationMstService.fetchSiteAddressByApplicationId(Long.valueOf(appNo)));
            }
        	return new ModelAndView("ChecklistVerificationSearchNWC", MainetConstants.CommonConstants.COMMAND, getModel());
        }else {
        	return new ModelAndView("ChecklistVerificationSearch", MainetConstants.CommonConstants.COMMAND, getModel());
        }
        

    }

}
