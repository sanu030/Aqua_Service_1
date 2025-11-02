package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.service.PriorTo2001BillDetailService;
import com.abm.mainet.water.service.PriorTo2001BillEditDetailService;
import com.abm.mainet.water.ui.model.PriorTo2001BillDetailEditModel;
import com.abm.mainet.water.ui.model.PriorTo2001BillDetailModel;

@Primary
@Controller
@RequestMapping(value = { "/PriorTo2001BillDetail.html", "/PriorTo2001BillDetailAuthAOU51.html",
		"/PriorTo2001BillDetailAuthAC.html" })
public class PriorTo2001BillDetailController extends AbstractFormController<PriorTo2001BillDetailModel> {

	@Autowired
	PriorTo2001BillDetailService priorTo2001BillDetailService;
	

	@Autowired
	private PriorTo2001BillEditDetailService priorTo2001BillEditDetailService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);

		return defaultResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "getCcnData")
	public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		PriorTo2001BillDetailModel model = getModel();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();

		// Defect #7927
		// Validating connection number with user login Location
		LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
		String ccn = model.getOldCcnMaster().getOldCcnNumber().toLowerCase();
		String empLoc = loc.getLocNameEng().replaceAll("[^A-Za-z]", "").substring(0, 2).toLowerCase();
		String locFrstChar = loc.getLocNameEng().replaceAll("[^A-Za-z]", "").substring(0, 1).toLowerCase()
				+ MainetConstants.FlagX.toLowerCase();
		/*
		 * if (!ccn.startsWith(empLoc) && !ccn.startsWith(locFrstChar)) {
		 * model.addValidationError("Connection Number Should be ward Specific"); return
		 * defaultResult(); }
		 */
		// final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		WtOldCcnDetailsDTO oldCcnData = priorTo2001BillDetailService
				.getCcnDetalBtCcnNum(model.getOldCcnMaster().getOldCcnNumber(), orgId, locId);
		if (oldCcnData != null) {
			//If Prior Bill Entry Is Pending For Approval Then It Will Return True That Means If Prior Bill Entry Is Pending For Approval Can Not Allow To Enter Again New Bill...
			if (priorTo2001BillDetailService.getBillEntryAprvStatus(oldCcnData.getOldCcnNumber())) {
				model.setHideflag(MainetConstants.FlagN);
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.prior2001.pending"));
			} else {
				model.setOldCcnMaster(oldCcnData);
				model.setHideflag(MainetConstants.FlagY);	
			}
		} else {
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("SearchCcnData", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

	@RequestMapping(params = "deletedBillRow", method = RequestMethod.POST)
	public @ResponseBody void deleteUnitTableRow(HttpServletRequest httpServletRequest,
			HttpServletResponse httpServletResponse, @RequestParam(value = "index") int index) {
		this.getModel().bind(httpServletRequest);

		getModel().getBillList().remove(index);
		/*
		 * TbWtPriorbillDTO detDto = this.getModel().getBillList() .get(index); if
		 * (detDto != null) { detDto.setIsdeleted(MainetConstants.FlagY); }
		 */
	}

	//New Code Added-For Showing Bill Details in Approval Page
	@RequestMapping(method = RequestMethod.POST, params = "showDetails")
	public ModelAndView viewPriorBillApplication(@RequestParam("appNo") final String serialNoModified,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		bindModel(httpServletRequest);
		final PriorTo2001BillDetailModel priorTo2001BillDetailModel = getModel();
		this.getModel().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setTaskId(actualTaskId);
		this.getModel().getWorkflowActionDto().setReferenceId(serialNoModified);
		String[] bits = serialNoModified.split("/");
		String connectionNumber = bits[0];
		String groupRef = bits[bits.length - 1];
		final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		//showing prior connection deteails in approval screens....
		WtOldCcnDetailsDTO oldCcnData = priorTo2001BillDetailService
				.getCcnDetalBtCcnNum(connectionNumber, orgId, locId);
		if (oldCcnData != null) {
			priorTo2001BillDetailModel.setOldCcnMaster(oldCcnData);
			List<TbWtPriorbillDTO> tbWtPriorbillDTO = null;
			List<TbWtPriorbill> priorBillList= new ArrayList<>();
			List<TbWtPriorBillUpdate> editedBillList= new ArrayList<>();
			//Fetching Pending Bill For Approval...
			tbWtPriorbillDTO = priorTo2001BillDetailService.getPendingPriorBills(oldCcnData.getOldCcnNumber(), orgId, Long.valueOf(groupRef), priorBillList,editedBillList);
			if (tbWtPriorbillDTO != null && editedBillList!=null) {
				this.getModel().setTbWtPriorbillDTO(tbWtPriorbillDTO.get(0));
				//Set Bill List in Dto
				priorTo2001BillDetailModel.setBillList(tbWtPriorbillDTO);
				//Binding Bill List iN Entity list for final approval It will Save in main table...
				priorTo2001BillDetailModel.setPriorBllEntityList(priorBillList);
				//Bingding Bill Edit List Entity For Approval/Rejection It will Update in Update Table...
				priorTo2001BillDetailModel.setUpdateBillEntityList(editedBillList);
				
			}
		}
		//Based On Url Configuration Of Event Master It Will Set Designation---Based On Section And Designation It Will Update Workflow...
		this.getModel().getTbWtPriorbillDTO().setFormUrl(httpServletRequest.getServletPath());
		if (this.getModel().getTbWtPriorbillDTO().getFormUrl().equals("/PriorTo2001BillDetailAuthAOU51.html")) {
			this.getModel().getTbWtPriorbillDTO().setDesgName(MainetConstants.Water.AOU51);
		}
		if (this.getModel().getTbWtPriorbillDTO().getFormUrl().equals("/PriorTo2001BillDetailAuthAC.html")) {
			this.getModel().getTbWtPriorbillDTO().setDesgName(MainetConstants.Water.AandC);
		}
		return new ModelAndView(MainetConstants.Water.PRIOR_TO_2001_BILL_ENTRY_VIEW,
				MainetConstants.CommonConstants.COMMAND, getModel());
	}
	//New Code Added--For Save Decision And Save Prior Bill In Main Table...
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
								ApplicationSession.getInstance().getMessage("Your Application For Prior To 2001/2002 Bill Approved Successfully !"));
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
					"Sorry,Your application for Taking Decision In Prior To 2001/2002 Bill Detail has not been saved due to some technical problem.",
					e);
		}
		return jsonResult(respObj);
	}

}
