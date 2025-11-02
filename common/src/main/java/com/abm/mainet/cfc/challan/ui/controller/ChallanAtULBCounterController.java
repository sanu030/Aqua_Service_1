package com.abm.mainet.cfc.challan.ui.controller;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.challan.service.IChallanAtULBCounterService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.challan.ui.model.ChallanAtULBCounterModel;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.BankMasterEntity;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dto.ApplicationFormChallanDTO;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;


/**
 * @author Rahul.Yadav
 *
 */
@Primary @Controller
@RequestMapping(MainetConstants.WINDOWS_SLASH
        + MainetConstants.FORM_URL.PAY_AT_ULB_COUNTER)
public class ChallanAtULBCounterController extends
        AbstractFormController<ChallanAtULBCounterModel> {

    @Autowired
    private IChallanService iChallanService;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    static Logger logger = LoggerFactory
            .getLogger(ChallanAtULBCounterController.class);

    @Autowired
    IChallanAtULBCounterService challanAtULBCounterService;
    
    @Autowired
	  private TbLoiMasService tbLoiMasService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        getModel().setPageUrlFlag(MainetConstants.Common_Constant.NO);
        getModel().setRedirectFromIndex(true);
        return index();
    }

    @RequestMapping(method = RequestMethod.GET, params = "clean")
    public ModelAndView clean(final HttpServletRequest httpServletRequest) {
        final ChallanAtULBCounterModel model = getModel();
        model.setExpiredFlag(false);
        model.setApplicationNo(null);
        model.setChallanDetails(null);
        model.setChallanNo(null);
        model.setOffline(new CommonChallanDTO());
        model.setPageUrlFlag(MainetConstants.Common_Constant.NO);
        
        return index();
    }

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, params = "search")
    public ModelAndView search(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ChallanAtULBCounterModel model = getModel();
        model.setExpiredFlag(false);
        model.setOffline(new CommonChallanDTO());
        model.setChallanDetails(null);
        model.searchChallanDetails(false);
        return index();
    }

    @RequestMapping(params = "PrintULBCounterReceipt", method = RequestMethod.GET)
    public ModelAndView printCounterReceipt(
            final HttpServletRequest httpServletRequest, final HttpServletResponse response) {
        bindModel(httpServletRequest);
        final ChallanAtULBCounterModel model = (ChallanAtULBCounterModel) httpServletRequest
                .getAttribute(MainetConstants.FORM_NAME);
        return new ModelAndView("ChallanAtULBReceiptPrint",
                MainetConstants.FORM_NAME, model);
    }

    @RequestMapping(params = "PrintCounterReceipt", method = RequestMethod.GET)
    public ModelAndView PrintCounterReceipt(
            final HttpServletRequest httpServletRequest, final HttpServletResponse response) {
        bindModel(httpServletRequest);
        final ChallanAtULBCounterModel model = (ChallanAtULBCounterModel) httpServletRequest
                .getAttribute(MainetConstants.FORM_NAME);
        return new ModelAndView("ChallanAtULBReceiptPrint",
                MainetConstants.FORM_NAME, model);
    }

    @RequestMapping(params = "bankCode", method = RequestMethod.POST)
    public @ResponseBody String getBankCode(
            @RequestParam("cbBankCode") final long cbBankId) {
        final List<BankMasterEntity> details = getApplicationSession().getBanks();
        String cbBankCode = MainetConstants.BLANK;
        for (final BankMasterEntity bankDetail : details) {

            if (bankDetail.getBankId() == cbBankId) {
                cbBankCode = bankDetail.getIfsc();
                break;
            }
        }

        return cbBankCode;
    }

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, params = "challanVerificationDashBoard")
    public ModelAndView challanVerificationDashBoard(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final Long applicationId = (Long) httpServletRequest.getSession()
                .getAttribute("appId");
        final Long taskId = (Long) httpServletRequest.getSession()
                .getAttribute("actualTaskId");
        final ChallanAtULBCounterModel model = getModel();
        model.setRedirectFromIndex(false);
        model.setTaskId(taskId);
        model.setApplicationNo(applicationId.toString());
        model.setChallanDetails(null);
        model.searchChallanDetails(true);
        model.setExpiredFlag(false);
        model.setOffline(null);
        model.setPageUrlFlag(MainetConstants.FlagC);
        return new ModelAndView("ChallanVerificationDashBoardUlb",
                MainetConstants.CommonConstants.COMMAND, getModel());
    }

    @RequestMapping(method = RequestMethod.POST, params = "regenerateChallan")
    public ModelAndView regenerateChallan(final HttpServletRequest httpServletRequest)
            throws ClassNotFoundException, LinkageError {
        bindModel(httpServletRequest);
        if (getModel().regenerateChallan()) {
            return jsonResult(JsonViewObject.successResult(getModel().getSuccessMessage()));
        }
        logger.error("error in regenerate Challan charge not found for challan no: "
                + getModel().getChallanDetails().getChallanNo());
        return defaultExceptionFormView();
    }

    @Override
    @RequestMapping(params = "PrintRegenerateChallan")
    public ModelAndView printRTIStatusReport(final HttpServletRequest request) {
        logger.info("Start the PrintRegenerateReportULB()");
        bindModel(request);
        final ChallanAtULBCounterModel model = getModel();
        final CommonChallanDTO challanDTO = model.getOfflineDTO();
        final ApplicationFormChallanDTO challanDetails = iChallanService.getChallanData(challanDTO,
                UserSession.getCurrent().getOrganisation());
        model.setChallanDTO(challanDetails);
        return new ModelAndView("CommonChallanULBReport", MainetConstants.FORM_NAME, model);
    }
    
    @RequestMapping(params = "PrintChallanJasper", method = RequestMethod.POST)
    public ModelAndView printChallan(final HttpServletRequest request) {
    	 bindModel(request);
         String path = null;       
         path = receivableDemandEntryService.printSupplementryBill(this.getModel().getReceiptDTO().getReceiptId(), MainetConstants.ReceivableDemandEntry.CHALLAN,null,null,null);
         this.getModel().setFilePath(path);
         return new ModelAndView("MiscDemandPrint", MainetConstants.FORM_NAME, this.getModel());
    }
    
    @RequestMapping(method = RequestMethod.GET, params = "downloadChallan")
	public ModelAndView downloadChallan(final HttpServletRequest httpServletRequest) {
    	bindModel(httpServletRequest);
		String path = null;
		path = iChallanService.downloadChallanJasper(getModel().getApmApplicationId(),getModel().getChallanDetails().getServiceShortDesc()); 
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}

    // Receipt Printing
       @RequestMapping(params = "printReceiptJasperReport", method = { RequestMethod.POST, RequestMethod.GET })
       public ModelAndView printRegularBill(final HttpServletRequest request) {
           bindModel(request);
           final ChallanAtULBCounterModel model = getModel();
           /*
            * if (model.getRcptId().size() == 0) { model.addValidationError("No Receipt Found To Print"); return
            * customResult("PosResponseAfterPayment"); }
            */
           String path = tbLoiMasService.generateReceiptAfterPayment(model.getReceiptDTO().getReceiptNo(),model.getReceiptDTO().getSmServiceId(),null,null);
           this.getModel().setFilePath(path);

           return new ModelAndView("ReceiptView", MainetConstants.FORM_NAME, model);
       }
       
       @RequestMapping(method = RequestMethod.GET, params = "downloadRecipt")
      	public ModelAndView downloadRecipt(final HttpServletRequest httpServletRequest) {
          	bindModel(httpServletRequest);
          	 final ChallanAtULBCounterModel model = getModel();
      		String path = null;
      		// String path = tbLoiMasService.generateReceiptAfterPayment(reciptId,model.getReceiptDTO().getSmServiceId());
      		Employee emp = UserSession.getCurrent().getEmployee();

      	        ReceiptReissueDTO dto = new ReceiptReissueDTO();
      	        // dto.setReceiptId(dupReceiptId);
      	        dto.setDeptId(emp.getTbDepartment().getDpDeptid());
      	        dto.setOrgId(emp.getOrganisation().getOrgid());
      	        dto.setLgIpMac(emp.getEmppiservername());
      	        dto.setCreatedAt(UserSession.getCurrent().getLoggedLocId());
      	        dto.setCreatedDate(new Date());
      	        dto.setCreatedBy(emp.getEmpId());
      	        //duplicateReceiptService.saveReceiptReissue(dto);
      	        
      		path = iChallanService.downloadReciptJasper(getModel().getApplicationNo(),MainetConstants.FlagR,null,dto); 
      		if(!path.equals("NOT")) {
      			this.getModel().setFilePath(path);
          		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
      		}else {
      			
          		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
      		}
      	}
	/*
	 * @RequestMapping(method = RequestMethod.POST, params = "getDownloadReciptRes")
	 * public @ResponseBody String getDownloadRecipt(final HttpServletRequest
	 * httpServletRequest ) { bindModel(httpServletRequest); //final long orgId =
	 * UserSession.getCurrent().getOrganisation().getOrgid(); String path = null;
	 * final ChallanAtULBCounterModel model = getModel(); path =
	 * iChallanService.downloadReciptJasper(getModel().getApplicationNo());
	 * if(!path.equals("NOT")) { this.getModel().setFilePath(path); return path;
	 * }else {
	 * 
	 * return path; } }
	 */
    
}
