package com.abm.mainet.common.ui.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.abm.mainet.bill.ui.model.ChequeDishonorModel;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.challan.service.PushToPayService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dto.ApplicationFormChallanDTO;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.EncryptionAndDecryption;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.domain.ActionResponse;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.service.IWorkFlowTypeService;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;

public abstract class AbstractFormController<TModel extends AbstractFormModel>
        extends AbstractController<TModel> {
    protected final Logger logger = Logger.getLogger(this.getClass());

    @Autowired
    private IChallanService iChallanService;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private IWorkflowRequestService workflowRequestService;

    @Autowired
    private IWorkFlowTypeService iWorkFlowTypeService;
    
    @Autowired
	private PushToPayService iPushToPayService;

    @RequestMapping(params = "saveform", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);
        final TModel model = getModel();
        if (model.saveForm()) {
            if ((model.getSuccessMessage() != null)
                    && !model.getSuccessMessage().isEmpty()) {
                return jsonResult(JsonViewObject.successResult(model
                        .getSuccessMessage()));
            } else {
                return jsonResult(JsonViewObject
                        .successResult(getApplicationSession().getMessage(
                                "continue.forpayment")));
            }
        }
        return (model.getCustomViewName() == null)
                || model.getCustomViewName().isEmpty() ? defaultMyResult()
                        : customDefaultMyResult(model.getCustomViewName());
    }

    @RequestMapping(params = "PrintReport")
    public ModelAndView printRTIStatusReport(final HttpServletRequest request) {
        logger.info("Start the PrintReport()");
        try {
            bindModel(request);
            final TModel model = getModel();
            if (model.getOfflineDTO().getOnlineOfflineCheck()
                    .equals(MainetConstants.PAYMENT_TYPE.OFFLINE)) {
                final CommonChallanDTO challanDTO = model.getOfflineDTO();
                final ApplicationFormChallanDTO challanDetails = iChallanService
                        .getChallanData(challanDTO, UserSession.getCurrent()
                                .getOrganisation());
                model.setChallanDTO(challanDetails);
                Long offlinePaymentMode = 0L;
                if (model.getOfflineDTO().getOflPaymentMode() != 0) {
                    offlinePaymentMode = model.getOfflineDTO()
                            .getOflPaymentMode();
                }
                final LookUp paymentModeLookup = model
                        .getNonHierarchicalLookUpObject(offlinePaymentMode);
                final String offlinePayMode = paymentModeLookup.getLookUpCode();

                if (offlinePayMode.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PCU_MODE)) {
                    return new ModelAndView(MainetConstants.COMMON_CHALLAN_ULB_REPORT,
                            MainetConstants.FORM_NAME, model);
                } else if (offlinePayMode.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PCB_MODE)) {
                    return new ModelAndView(MainetConstants.COMMON_CHALLAN_BANK_REPORT,
                            MainetConstants.FORM_NAME, model);
                }
            } else if (model.getOfflineDTO().getOnlineOfflineCheck()
                    .equals(MainetConstants.PAYMENT_TYPE.PAY_AT_COUNTER)) {
                return new ModelAndView(MainetConstants.CHALLAN_AT_ULB_RECEIPT_PRINT,
                        MainetConstants.FORM_NAME, model);
            }
        } catch (final Exception e) {
            e.printStackTrace();
            logger.error(
                    "Exception while printing challan in offfline pay mode:", e);
        }
        return null;
    }

    /**
     * common method to display service charge details
     *
     * @param httpServletRequest
     * @return
     */
    @RequestMapping(method = { RequestMethod.GET }, params = "showChargeDetails")
    public ModelAndView showChargesDetails(final HttpServletRequest httpServletRequest) {

        return new ModelAndView(MainetConstants.CHARGES_DETAIL, MainetConstants.CommonConstants.COMMAND, getModel());
    }

    protected ModelAndView redirectToHome(final ActionResponse actResponse,
            final HttpServletRequest request, final String moduleUrl,
            final RedirectAttributes redirectAttributes, final String decision) {
        String message = MainetConstants.BLANK;
        if (actResponse != null) {
            if ((null != actResponse.getError())
                    && !MainetConstants.BLANK.equals(actResponse.getError())) {
                request.getSession().setAttribute(MainetConstants.DELETE_ERROR,
                        actResponse.getError());
            } else {
                final String actionKey = actResponse.getResponseData(MainetConstants.RESPONSE);
                final String decision_ = actResponse.getResponseData(MainetConstants.DECISION);
                if (null != actionKey) {
                    final String requestNo = actResponse.getResponseData(MainetConstants.REQUEST_NO);
                    if (null != requestNo) {
                        message = MainetConstants.REQUEST_NUMBER + requestNo + " " + decision_
                                + MainetConstants.SUCCESSFULLY;
                        redirectAttributes.addFlashAttribute(MainetConstants.SUCCESS_MESSAGE,
                                message);
                        redirectAttributes.addFlashAttribute(MainetConstants.ERROR_MESSAGE,
                                actResponse.getErrorList());
                    }
                }
            }
        }
        return new ModelAndView("redirect:/" + moduleUrl);
    }

    protected ModelAndView redirectToModulePage(final String moduleUrl, final Long id,
            final String taskId, final String taskName) {
        String pageUrl = MainetConstants.BLANK;
        if ((null != taskId) && !MainetConstants.BLANK.equals(taskId)) {
            pageUrl = "redirect:/" + moduleUrl + "?";
        } else if ((null != id) && (id != 0)) {
            pageUrl = "redirect:/" + moduleUrl + "?";
        } else {
            pageUrl = "redirect:/" + moduleUrl + "?";
        }
        return new ModelAndView(pageUrl);
    }

    protected String getRequestParam(final String key, final HttpServletRequest request,
            final ModelMap model) {
    	String value =MainetConstants.BLANK;
    	if(this.getModel().valid(request)) {
         value = request.getParameter(key) != null ? request
                .getParameter(key) : MainetConstants.BLANK;
        if (value.isEmpty()) {
            value = (String) (request.getSession().getAttribute(key) != null ? request
                    .getSession().getAttribute(key) : MainetConstants.BLANK);
            value = (String) (value == null ? request.getAttribute(key) : MainetConstants.BLANK);
        }
        if (value.isEmpty() && (model != null)) {
            value = (String) model.get(key) != null ? (String) model.get(key)
                    : MainetConstants.BLANK;
        }
        
    	}return value;
    }

    @RequestMapping(params = "getWorkFlowActionDetail", method = RequestMethod.POST)
    public @ResponseBody Map<String, String> getWorkFlowActionDetail(final HttpServletRequest httpServletRequest,
            @RequestParam(value = "decision") String decision,
            @RequestParam(value = "serEventId") String serEventId) {
        Map<String, String> map = null;

        this.getModel().getWorkflowActionDto()
                .setSendBackToGroup(null);
        this.getModel().getWorkflowActionDto()
                .setSendBackToLevel(null);

        if (this.getModel().getWorkflowActionDto().getApplicationId() == null
                && (this.getModel().getWorkflowActionDto().getReferenceId() == null ||
                        this.getModel().getWorkflowActionDto().getReferenceId().equals(""))
                || this.getModel().getWorkflowActionDto().getTaskId() == null) {
            logger.error("Application No or ReferenceId or TaskId is not set");
        } else {
            WorkflowRequest workflowRequest = workflowRequestService.getWorkflowRequestByAppIdOrRefId(
                    this.getModel().getWorkflowActionDto().getApplicationId(),
                    this.getModel().getWorkflowActionDto().getReferenceId(),
                    UserSession.getCurrent().getOrganisation().getOrgid());
            if (decision.equals(MainetConstants.WorkFlow.Decision.FORWARD_TO_EMPLOYEE)) {
                map = iWorkflowActionService.getEmpByworkFlowId(workflowRequest.getWorkflowTypeId(),
                        UserSession.getCurrent().getOrganisation().getOrgid());
                this.getModel().setCheckActMap(map);
                this.getModel().getWorkflowActionDto().setForwardToEmployeeType(MainetConstants.WorkFlow.EMPLOYEE);
            } else if (decision.equals(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
                this.getModel().setCheckActMap(null);
                this.getModel().getWorkflowActionDto().setForwardToEmployee(null);
                this.getModel().getWorkflowActionDto().setForwardToEmployeeType(null);
                if (serEventId != null && !serEventId.isEmpty()) {
                    map = iWorkflowActionService.getEmpsByEvent(this.getModel().getWorkflowEventEmpList(), serEventId,
                            UserSession.getCurrent().getOrganisation().getOrgid());
                    this.getModel().setCheckActMap(map);

                    this.getModel().getWorkflowActionDto()
                            .setSendBackToGroup(Integer.parseInt(serEventId.split(MainetConstants.operator.UNDER_SCORE)[0]));
                    this.getModel().getWorkflowActionDto()
                            .setSendBackToLevel(Integer.parseInt(serEventId.split(MainetConstants.operator.UNDER_SCORE)[1]));

                } else {
                    map = new HashMap<>();
                    Set<LookUp> lookList = iWorkFlowTypeService.getCheckerSendBackEventList(workflowRequest.getWorkflowTypeId(),
                            this.getModel().getWorkflowActionDto().getTaskId());
                    for (LookUp lookup : lookList) {
                        map.put(lookup.getLookUpCode(), lookup.getDescLangFirst());
                    }
                    this.getModel().setWorkflowEventEmpList(lookList);
                }
            }
        }
        return map;
    }

    @RequestMapping(method = RequestMethod.POST, params = MainetConstants.COMMON_FILE_ATTACHMENT)
    public ModelAndView commonFileAttachment(final HttpServletRequest request) {
        bindModel(request);
        List<DocumentDetailsVO> attachments = new ArrayList<>();
        for (int i = 0; i <= this.getModel().getCommonFileAttachment().size(); i++)
            attachments.add(new DocumentDetailsVO());
        for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
            attachments.get(entry.getKey().intValue()).setDoc_DESC_ENGL(
                    this.getModel().getCommonFileAttachment().get(entry.getKey().intValue()).getDoc_DESC_ENGL());
        }
        if (attachments.get(this.getModel().getCommonFileAttachment().size()).getDoc_DESC_ENGL() == null)
            attachments.get(this.getModel().getCommonFileAttachment().size()).setDoc_DESC_ENGL(MainetConstants.BLANK);
        else {
            DocumentDetailsVO ob = new DocumentDetailsVO();
            ob.setDoc_DESC_ENGL(MainetConstants.BLANK);
            attachments.add(ob);
        }
        this.getModel().setCommonFileAttachment(attachments);
        return new ModelAndView(MainetConstants.COMMON_FILE_ATTACHMENT, MainetConstants.FORM_NAME, this.getModel());
    }

    // Defect #12758
    // Payment Access through POS
    @RequestMapping(params = "redirectToPosPay")
    @ResponseBody
	public PaymentRequestDTO redirectToPayDetails(final HttpServletRequest httpServletRequest,
			final RedirectAttributes redirectAttributes) throws Exception {
		bindModel(httpServletRequest);
		
		final PaymentRequestDTO paymentRequestDTO = new PaymentRequestDTO();
		getModel().redirectToPayDetails(httpServletRequest, paymentRequestDTO);
		paymentRequestDTO.setFinalAmount(EncryptionAndDecryption.encryptUsingGCMPadding(paymentRequestDTO.getDueAmt().toString()));
		getModel().setChargesAmount(paymentRequestDTO.getDueAmt().toString());
		getModel().processPayUTransactionOnApplicationSubmit(httpServletRequest, paymentRequestDTO);

		redirectAttributes.addFlashAttribute("payRequestDTO", paymentRequestDTO);
		/*
		 * paymentRequestDTO.setOnlineBankList(UserSession.getCurrent().
		 * getOnlineBankList());
		 * paymentRequestDTO.setRecieptDTO(getModel().getOfflineDTO());
		 * paymentRequestDTO.setControlUrl(httpServletRequest.getRequestURL().toString()
		 * ); paymentRequestDTO.setChargeFlag(getApplicationSession().getMessage(
		 * "showPaymentCharges"));
		 * redirectAttributes.addFlashAttribute("payRequestDTO",paymentRequestDTO);
		 */

		return paymentRequestDTO;
	}

    @RequestMapping(method = RequestMethod.GET, params = "payAfterTransaction")
    public ModelAndView searchPayParameters(@ModelAttribute("payRequestDTO") final PaymentRequestDTO paymentRequestDTO,
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        AbstractFormModel model = getModel();

        model.getPgBankList(paymentRequestDTO);

        ModelAndView mv = null;
        mv = new ModelAndView("redirectTranAftrPay", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }

    @RequestMapping(method = RequestMethod.GET, params = "posResponseResult")
    public ModelAndView getResponeAttribute(@ModelAttribute("posResponse") String posResponse,
            @ModelAttribute("posRequest") String posRequest, final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final AbstractFormModel model = getModel();
        String url = httpServletRequest.getRequestURI();
        String viewName = "";
        String redirectUrl = "";
        if (url != null) {
            String[] splitUrl = url.split("/");
            httpServletRequest.getSession().setAttribute("URL", splitUrl[2]);
            redirectUrl = (String) httpServletRequest.getSession().getAttribute("URL");
        }
        Object[] castResponse = posResponse.split(MainetConstants.operator.COMMA);
        if (castResponse[3] != null) {
            Long responseCode = Long.valueOf(castResponse[3].toString());
            if (responseCode == 0l) {
                model.castPosResponseAfterPayment(posResponse, posRequest);
                model.saveForm();
            } else {
                model.setTranFailure(MainetConstants.WebServiceStatus.FAIL);
            }
        }
        if (redirectUrl.equals(MainetConstants.COLLECTIONPRIORTO)) {
            viewName = "ResponseAfterPaymentPriorTo";
        } else if (redirectUrl.equals(MainetConstants.COLLECTIONREGULAR)) {
            viewName = "PosResponseAfterPayment";
        }else if (redirectUrl.equals(MainetConstants.SUPPLIMENTARYBILL)) {
            viewName = "MiscDemandDetailsView";
        }
        ModelAndView mv = null;
        mv = new ModelAndView(viewName, MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
        return mv;
    }
    
    @RequestMapping(params = "saveUpdatedform", method = RequestMethod.POST)
    public ModelAndView saveUpdatedform(final HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);
        final ChequeDishonorModel model = (ChequeDishonorModel) getModel();
        if (model.updateChequeData()) {
            if ((model.getSuccessMessage() != null)
                    && !model.getSuccessMessage().isEmpty()) {
                return jsonResult(JsonViewObject.successResult(model
                        .getSuccessMessage()));
            }
        }
        return (model.getCustomViewName() == null)
                || model.getCustomViewName().isEmpty() ? defaultMyResult()
                        : customDefaultMyResult(model.getCustomViewName());
    }
    
    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "getPosPayStatus")
    @ResponseBody
    public Map<String, String> getTransactionStatus(@RequestBody PaymentRequestDTO paymentRequestDTO, HttpServletRequest httpServletRequest) {
    	bindModel(httpServletRequest);
        Map<String, Object> response = iPushToPayService.getTransactionStatus(paymentRequestDTO);
        
        Map<String, String> result = new LinkedHashMap<>();
        if (response.containsKey("status") && response.get("status") != null) {
            result.put("Status", response.get("status").toString());
        }
        if (response.containsKey("messageCode") && response.get("messageCode") != null) {
            result.put("MessageCode", response.get("messageCode").toString());
        }
        return result;
    }
    
	
	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "cancelTransaction")
	@ResponseBody
	public Map<String, String> cancelTransaction(@RequestBody PaymentRequestDTO paymentRequestDTO,
			HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		Map<String, Object> response = iPushToPayService.cancelTransaction(paymentRequestDTO);
		Map<String, String> result = new LinkedHashMap<>();
		
        if (response.containsKey("success") && response.get("success") != null) {
            result.put("Status", response.get("success").toString());
        }
        if (response.containsKey("errorMessage") && response.get("errorMessage") != null) {
            result.put("MessageCode", response.get("errorMessage").toString());
        }
		return result;
	}
	 
}
