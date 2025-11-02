package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.AutoDcrRequestService;
import com.abm.mainet.water.ui.model.ADCRDocumentViewModel;

@Controller
@RequestMapping("/ADCRDocumentViewController.html")
public class ADCRDocumentViewController extends AbstractFormController<ADCRDocumentViewModel> {

	private static final Logger LOGGER = Logger.getLogger(ADCRDocumentViewController.class);

	@Autowired
	private AutoDcrRequestService adcrService;
	
	@Autowired
    private IChecklistVerificationService iChecklistVerificationService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ADCRDocumentViewModel model = this.getModel();
		return new ModelAndView(MainetConstants.Water.ADCR_DOCUMENT_VIEW, MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, params = "getDocumentDetails")
	public ModelAndView getDocumentDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("applicationNumber") String applicationNumber) {
		bindModel(httpServletRequest);
		final ADCRDocumentViewModel adcrDocumentViewModel = getModel();
		// Added to handle Exception
		try {
			List<DocumentDetailsVO> docList = adcrService.getByApplicationId(Long.parseLong(applicationNumber));
			List<DocumentDetailsVO> docList1 = adcrService.getAdcrComplianceDocsByIdnId(Long.parseLong(applicationNumber),null);
			adcrDocumentViewModel.setAdcrDto(adcrService.getDetailsByApplicationId(Long.parseLong(applicationNumber)));
			List<DocumentDetailsVO> attachmentList = new ArrayList<>();
			List<CFCAttachment> attachment = iChecklistVerificationService.getDocumentUploadedByRefNo(adcrDocumentViewModel.getAdcrDto().getUid(), UserSession.getCurrent().getOrganisation().getOrgid());
			for (CFCAttachment attach : attachment) {
				DocumentDetailsVO doc = new DocumentDetailsVO();
				doc.setUploadedDocumentPath(attach.getAttFromPath());
				doc.setAttachmentId(attach.getAttId());
				doc.setDocumentName(attach.getAttFname());
				attachmentList.add(doc);
			}
			docList.addAll(attachmentList);
			adcrDocumentViewModel.setCheckListForPreview1(docList);
			adcrDocumentViewModel.setCheckListForPreview2(docList1);
		} catch (Exception e) {
			LOGGER.error("Exception Occured While Fetching the Document Details For ADCR :", e);
			// adcrDocumentViewModel.addValidationError(ApplicationSession.getInstance().getMessage("Exception
			// Occured While Fetching the Document Details For ADCR"));
		}
		return customResult(MainetConstants.Water.ADCR_DOCUMENT_VIEW_VALIDN);
	}

}
