package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtAdcrPaymentRequestDto;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.ui.model.AutoDcrViewReceiptDetailsModel;

@Controller
@RequestMapping("/autoDcrViewReceiptDetails.html")
public class AutoDcrViewReceiptDetailsController extends AbstractFormController<AutoDcrViewReceiptDetailsModel>{
	
	@Autowired
	private AutoDcrRequestService adcrRequestService;
	
	@Autowired
    private IChecklistVerificationService iChecklistVerificationService;
	
	@RequestMapping(method = {RequestMethod.POST, RequestMethod.GET})
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final AutoDcrViewReceiptDetailsModel model = this.getModel();
		model.setFlag(MainetConstants.FlagN);
		ModelAndView mv = null;
		mv = new ModelAndView("AutoDcrViewReceipt", MainetConstants.FORM_NAME, model);
		return mv;
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getAdcrReceiptData")
	public ModelAndView getAdcrReceiptData(final HttpServletRequest httpServletRequest, @RequestParam("receiptNo") String receiptNo) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final AutoDcrViewReceiptDetailsModel model = this.getModel();
		ModelAndView mv = null;

		if (receiptNo != null && !receiptNo.isEmpty()) {
			TbWtAdcrPaymentRequestDto dto = adcrRequestService.getAutoDcrReceiptDetails(receiptNo);
			if (dto != null) {
				model.setFlag(MainetConstants.FlagY);
				model.setAdcrPayDto(dto);
				List<CFCAttachment> attachment = iChecklistVerificationService.getDocumentUploadedByRefNo(model.getAdcrPayDto().getUid(), orgId);
				List<DocumentDetailsVO> attachmentList = new ArrayList<>();
				for (CFCAttachment attach : attachment) {
					DocumentDetailsVO doc = new DocumentDetailsVO();
					doc.setUploadedDocumentPath(attach.getAttFromPath());
					doc.setAttachmentId(attach.getAttId());
					doc.setDocumentName(attach.getAttFname());
					attachmentList.add(doc);
				}
				model.setAttachment(attachmentList);
			} else {
				model.setFlag(MainetConstants.FlagN);
				model.addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
			}
		} else {
			model.setFlag(MainetConstants.FlagN);
			model.addValidationError(ApplicationSession.getInstance().getMessage("Receipt number cannot be empty"));
		}
		mv = new ModelAndView("AutoDcrViewReceiptValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getAdcrReceiptDataByChallan")
	public ModelAndView getAdcrReceiptDataById(final HttpServletRequest httpServletRequest, @RequestParam("challanNo") String challanNo) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final AutoDcrViewReceiptDetailsModel model = this.getModel();
		ModelAndView mv = null;

		if (challanNo != null && !challanNo.isEmpty()) {
			TbWtAdcrPaymentRequestDto dto = adcrRequestService.getAdcrReceiptDataByChallan(challanNo);
			if (dto != null) {
				model.setFlag(MainetConstants.FlagY);
				model.setAdcrPayDto(dto);
				List<CFCAttachment> attachment = iChecklistVerificationService.getDocumentUploadedByRefNo(model.getAdcrPayDto().getUid(), orgId);
				List<DocumentDetailsVO> attachmentList = new ArrayList<>();
				for (CFCAttachment attach : attachment) {
					DocumentDetailsVO doc = new DocumentDetailsVO();
					doc.setUploadedDocumentPath(attach.getAttFromPath());
					doc.setAttachmentId(attach.getAttId());
					doc.setDocumentName(attach.getAttFname());
					attachmentList.add(doc);
				}
				model.setAttachment(attachmentList);
			} else {
				model.setFlag(MainetConstants.FlagN);
				model.addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
			}
		} else {
			model.setFlag(MainetConstants.FlagN);
			model.addValidationError(ApplicationSession.getInstance().getMessage("Challan number cannot be empty"));
		}
		mv = new ModelAndView("AutoDcrViewReceiptValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

}
