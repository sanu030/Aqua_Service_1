/**
 *
 */
package com.abm.mainet.cfc.loi.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.loi.dto.LoiPaymentSearchDTO;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.cfc.loi.ui.model.LoiPaymentModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.master.service.TbCfcApplicationMstService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
 

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Controller
@RequestMapping("/LoiPayment.html")
public class LoiPaymentSearchController extends AbstractFormController<LoiPaymentModel> {
	
	  @Autowired
	    private TbCfcApplicationMstService tbCfcApplicationMstService;
	  
	  @Autowired
	  private TbLoiMasService tbLoiMasService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("LoiPayment.html");
        bindModel(httpServletRequest);
        getModel().setPageUrl(MainetConstants.FlagL);
        return index();
    }

    @RequestMapping(method = RequestMethod.POST, params = "searchLOIRecords")
    public ModelAndView searchLOIRecords(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final LoiPaymentModel model = getModel();
        final boolean result = model.getLoiData();
        if (!result) {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("no.record.found"));
        }
        return index();
    }

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView populateViewData( @RequestParam("appNo") final String appNo, @RequestParam("actualTaskId") final long actualTaskId,@RequestParam("refNo") final String refNo,
            final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        final LoiPaymentModel model = getModel();
        final LoiPaymentSearchDTO searchdata = model.getSearchDto();
        
        if(!appNo.matches("[0-9]+")) {
            final Long applicationId = tbCfcApplicationMstService.fetchApplicationIdByRefNum(refNo, UserSession.getCurrent().getOrganisation().getOrgid());
            searchdata.setApplicationId(applicationId);
            }else {
            	searchdata.setApplicationId(Long.valueOf(appNo));
            }
           model.setTaskId(actualTaskId);
         
            if(searchdata.getApplicationId()!=null) {
            	model.getLoiMaster().setLoiApplicationId(searchdata.getApplicationId());
            	model.getLoiMaster().setLoiRefId(searchdata.getApplicationId());
                }
            model.setRefNum(refNo);
            final boolean result = model.getLoiData();
            getModel().setPageUrl(MainetConstants.FlagC);
            if (!result) {
                getModel().addValidationError(ApplicationSession.getInstance().getMessage("no.record.found"));
            }
       
        return new ModelAndView("LoiDetails", MainetConstants.CommonConstants.COMMAND, getModel());
    }
    
    
 // Receipt Printing
    @RequestMapping(params = "printJasperReport", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView printRegularBill(final HttpServletRequest request) {
        bindModel(request);
        final LoiPaymentModel model = getModel();
        /*
         * if (model.getRcptId().size() == 0) { model.addValidationError("No Receipt Found To Print"); return
         * customResult("PosResponseAfterPayment"); }
         */
        String path = tbLoiMasService.generateReceiptAfterPayment(model.getReceiptDTO().getReceiptNo(),model.getReceiptDTO().getSmServiceId(),null,null);
        this.getModel().setFilePath(path);

        return new ModelAndView("ReceiptView", MainetConstants.FORM_NAME, model);
    }
}
