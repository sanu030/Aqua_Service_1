package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.service.PriorTo2001BillEditDetailService;
import com.abm.mainet.water.ui.model.PriorTo2001BillDetailEditModel;

@Primary @Controller
@RequestMapping(value = { "/PriorTo2001BillDetailEdit.html", "/PriorBillEditAuthAOU51.html",
		"/PriorBillEditAuthAC.html" })

public class PriorTo2001BillDetailEditController extends AbstractFormController<PriorTo2001BillDetailEditModel> {

	@Autowired
	private PriorTo2001BillEditDetailService priorTo2001BillEditDetailService;

	@Autowired
	private IFileUploadService fileUpload;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		PriorTo2001BillDetailEditModel model = getModel();
		model.setFlag("N");
		ModelAndView mv = null;
		mv = new ModelAndView(MainetConstants.Water.PRIOR_TO_2001_BILL_DETAIL_EDIT, MainetConstants.FORM_NAME,
				this.getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getCcnData")
	public ModelAndView getPriorCcnData(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		fileUpload.sessionCleanUpForFileUpload();
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		PriorTo2001BillDetailEditModel model = getModel();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		WtOldCcnDetailsDTO oldCcnData = priorTo2001BillEditDetailService.getCcnDetalBtCcnNum(conNo, orgId, locId);
		if (oldCcnData != null) {
			if (priorTo2001BillEditDetailService.getBillAprvStatus(conNo)) {
				model.setFlag("N");
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.prior2001.pending"));
			} else {
				model.setOldCcnMaster(oldCcnData);
				List<TbWtPriorbillDTO> tbWtPriorbillDTO = null;
				tbWtPriorbillDTO = priorTo2001BillEditDetailService.getPriorBills(conNo, orgId);
				if (tbWtPriorbillDTO != null) {
					model.setBillList(tbWtPriorbillDTO);
					model.setListSize(Long.valueOf(tbWtPriorbillDTO.size()));
				}
				model.setFlag("Y");
			}

		} else {
			// validation msg change for ward
			getModel().addValidationError(
					ApplicationSession.getInstance().getMessage("water.validation.noRecordFoundConnection") + conNo);
		}
		ModelAndView mv = null;
		mv = new ModelAndView("PriorTo2001BillDetailEditValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "showDetails")
	public ModelAndView viewPriorBillApplication(@RequestParam("appNo") final String serialNoModified,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		fileUpload.sessionCleanUpForFileUpload();
		sessionCleanup(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		bindModel(httpServletRequest);
		final PriorTo2001BillDetailEditModel priorTo2001BillDetailEditModel = getModel();
		this.getModel().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setReferenceId(serialNoModified);
		String[] bits = serialNoModified.split("/");
		String connectionNumber = bits[0];
		String billUpdatedId = bits[bits.length - 1];
		String groupRef = bits[bits.length - 1];
		String[] billIdArray = billUpdatedId.split("`");
		List<Long> billIdList = new ArrayList<>();
		List<Long> oldBillIdList = new ArrayList<>();

		/*
		 * for (String billId : billIdArray) { billIdList.add(Long.valueOf(billId)); }
		 * priorTo2001BillDetailEditModel.setUpdateBillId(billIdList);
		 */this.getModel().setConnNumber(connectionNumber);
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		WtOldCcnDetailsDTO oldCcnData = priorTo2001BillEditDetailService.getCcnDetalBtCcnNum(connectionNumber, orgId,
				locId);
		if (oldCcnData != null) {

			priorTo2001BillDetailEditModel.setOldCcnMaster(oldCcnData);
			List<TbWtPriorbillDTO> tbWtPriorbillDTO = null;
			tbWtPriorbillDTO = priorTo2001BillEditDetailService.getUpdatedPriorBills(connectionNumber, orgId,
					Long.valueOf(groupRef));
			if (tbWtPriorbillDTO != null) {
				priorTo2001BillDetailEditModel.setBillList(tbWtPriorbillDTO);
				priorTo2001BillDetailEditModel.setListSize(Long.valueOf(tbWtPriorbillDTO.size()));
				for (TbWtPriorbillDTO dto : tbWtPriorbillDTO) {
					if (dto.getAprvRemarks() != null) {
						priorTo2001BillDetailEditModel.setRemarks(dto.getAprvRemarks());
					}
					if (dto.getAcRemarks() != null) {
						priorTo2001BillDetailEditModel.setAcRemarks(dto.getAcRemarks());
					}
					billIdList.add(dto.getPriorBillUpdateId());
					oldBillIdList.add(dto.getPriorbillId());
				}
				priorTo2001BillDetailEditModel.setUpdateBillId(billIdList);
				priorTo2001BillDetailEditModel.setOldBillIdList(oldBillIdList);
			}
		}
		this.getModel().getTbWtPriorbillDTO().setFormUrl(httpServletRequest.getServletPath());
		if (this.getModel().getTbWtPriorbillDTO().getFormUrl().equals("/PriorBillEditAuthAOU51.html")) {
			this.getModel().getTbWtPriorbillDTO().setDesgName(MainetConstants.Water.AOU51);
		}
		if (this.getModel().getTbWtPriorbillDTO().getFormUrl().equals("/PriorBillEditAuthAC.html")) {
			this.getModel().getTbWtPriorbillDTO().setDesgName(MainetConstants.Water.AandC);
		}

		return new ModelAndView(MainetConstants.Water.PRIOR_TO_2001_BILL_DETAIL_EDIT_VIEW,
				MainetConstants.CommonConstants.COMMAND, getModel());
	}

	@RequestMapping(method = RequestMethod.POST, params = "viewDetails")
	public ModelAndView viewHistoryDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("connNum") final String connNum) {
		bindModel(httpServletRequest);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final PriorTo2001BillDetailEditModel model = getModel();
		List<TbWtPriorbillDTO> tbWtPriorbillDTO = null;
		tbWtPriorbillDTO = priorTo2001BillEditDetailService.getPriorBills(connNum, orgId);
		if (tbWtPriorbillDTO != null) {
			model.setBillListView(tbWtPriorbillDTO);
			model.setPreviousBillListSize(Long.valueOf(tbWtPriorbillDTO.size()));
		}
		return new ModelAndView("PriorTo2001BillDetailEditViewPageView", MainetConstants.CommonConstants.COMMAND,
				getModel());
	}

	@RequestMapping(params = "saveDecision", method = RequestMethod.POST)
	public ModelAndView savePriorBillDecision(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		try {
			if (this.getModel().callWorkflow(this.getModel().getTbWtPriorbillDTO().getDesgName())) {
				if (this.getModel().getAprvStatus().equals(MainetConstants.Water.APPROVAL_STATUS_APPROVED)) {
					if (this.getModel().getTbWtPriorbillDTO().getDesgName() != null && this.getModel()
							.getTbWtPriorbillDTO().getDesgName().equals(MainetConstants.Water.AandC)) {
						respObj = JsonViewObject.successResult(
								ApplicationSession.getInstance().getMessage("water.prior2001.approveSuccessForAOU51"));
					} else {
						respObj = JsonViewObject.successResult(
								ApplicationSession.getInstance().getMessage("water.prior2001.approveSuccess"));
					}
				} else if (this.getModel().getAprvStatus().equals(MainetConstants.Water.APPROVAL_STATUS_REJECT)) {
					return jsonResult(JsonViewObject.successResult(
							ApplicationSession.getInstance().getMessage("water.prior2001.rejectSuccess")));
				}
			} else {
				respObj = JsonViewObject
						.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
			}
		} catch (Exception e) {
			throw new FrameworkException(
					"Sorry,Your application for Taking Decision In Prior To 2001/2002 Bill Detail Edit has not been saved due to some technical problem.",
					e);
		}
		return jsonResult(respObj);
	}
}
