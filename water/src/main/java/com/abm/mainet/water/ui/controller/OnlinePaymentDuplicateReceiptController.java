package com.abm.mainet.water.ui.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.HelpDeskModel;


@Primary @RestController
@RequestMapping("/OnlinePaymentDuplicateReceipt.html")
public class OnlinePaymentDuplicateReceiptController extends AbstractFormController<HelpDeskModel> {
	
	private static final Logger logger = Logger.getLogger(OnlinePaymentDuplicateReceiptController.class);
	
	@Autowired
	private IReceiptEntryService iReceiptEntryService;
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;
	
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final HelpDeskModel model = getModel();
		model.setFlag(MainetConstants.FlagN);
		ModelAndView mv = null;
		mv = new ModelAndView("OnlinePaymentReceipt", MainetConstants.FORM_NAME, getModel());
		return mv;
	}
	
	@RequestMapping(params = "getOnlinePaymentDuplicateReceipt", method = RequestMethod.POST)
    public @ResponseBody ModelAndView getValidateBillNumber(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value="TrancactionId") String TrancactionId) {
		final HelpDeskModel helpDeskModel = getModel();
		Long txnId=Long.valueOf(TrancactionId);
		List<TbServiceReceiptMasBean> beanList = iReceiptEntryService.getOnlineReceiptByTransactionId(txnId);
		if(beanList != null && beanList.size() > 0) {
		helpDeskModel.setTbServiceReceiptMasBean(beanList);
		}else {
			TbServiceReceiptMasBean txnNo= new TbServiceReceiptMasBean();
			txnNo.setTransactionNo(txnId);
			beanList.add(txnNo);
			helpDeskModel.setTbServiceReceiptMasBean(beanList);
			helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError("Record Not Found for Transaction Number "+TrancactionId);
		}
		ModelAndView mv = null;
		mv = new ModelAndView("OnlinePaymentDuplicateReceipt", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
				
		
	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getDuplicateOnlineReceiptDetails")
	public ModelAndView getDuplicateOnlineReceiptDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("TrancactionId") String recptId,@RequestParam(value="serviceId",required=false) String serviceId) {
		String path = null;
		final HelpDeskModel model = getModel();
		if(recptId!=null) {
		
		if(serviceId != null && (serviceId.equals("2") || serviceId.equals("7"))) {
			path = receivableDemandEntryService.printSupplementryBill(Long.valueOf(recptId), MainetConstants.ReceivableDemandEntry.CHALLAN,MainetConstants.FlagD,null,MainetConstants.FlagR);
		}else {
			path = helpDeskService.getDuplicateOnlineReceiptDetails(recptId, null,MainetConstants.FlagD,null,MainetConstants.FlagR);
		}
		this.getModel().setFilePath(path);
		
	}
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}

}
