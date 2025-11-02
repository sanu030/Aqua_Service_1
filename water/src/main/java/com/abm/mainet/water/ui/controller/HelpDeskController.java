package com.abm.mainet.water.ui.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.DepositRegisterReportDTO;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.MeterReadingDTO;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtOldBillReceiptDTO;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.HelpDeskModel;

@Primary @Controller
@RequestMapping("/HelpDesk.html")
public class HelpDeskController extends AbstractFormController<HelpDeskModel> {
	private static Logger logger = Logger.getLogger(HelpDeskController.class);

	@Autowired
	private HelpDeskService helpDeskService;
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final HelpDeskModel model = getModel();
		model.setFlag(MainetConstants.FlagN);
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDesk", MainetConstants.FORM_NAME, getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getConsumerDetails")
	public ModelAndView getConsumerDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final HelpDeskModel helpDeskModel = getModel();

		ModelAndView mv = null;
		if (conNo != null && !conNo.isEmpty()) {
			TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId, conNo);

			if (csmrInfoDTO != null) {
				// Water Rate Charge.....
				helpDeskModel.calculateRateCharge(csmrInfoDTO);
				helpDeskModel.setCsmrInfoDTO(csmrInfoDTO);
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setConnAndCsNameFlag("C");
				if (this.getModel().getCsmrInfoDTO().getCutStatus() != null) {
					if (this.getModel().getCsmrInfoDTO().getCutStatus().equals("C")
							&& !this.getModel().getCsmrInfoDTO().getCutStatus().isEmpty()) {
						MeterCutOffRestorationDTO meterCutOffRestorationDTO = helpDeskService
								.getMeterCutOffDetailsByMeterId(this.getModel().getCsmrInfoDTO().getOrgId(),
										this.getModel().getCsmrInfoDTO().getCsMeterId());
						if (meterCutOffRestorationDTO != null) {
							if (meterCutOffRestorationDTO.getCrStatus() != null
									&& meterCutOffRestorationDTO.getCrStatus().equals("C")) {
								helpDeskModel.setCutStatus(meterCutOffRestorationDTO.getCrStatus());
								helpDeskModel
										.setCutOffDate(Utility.stringToDate(meterCutOffRestorationDTO.getCutOffDate()));
								helpDeskModel.setCutReason(meterCutOffRestorationDTO.getCutOffReasonDesc());
								helpDeskModel.setCutOffReading(meterCutOffRestorationDTO.getMeterCutOffReading());
							}
						}
					}
				}

			} else {
				helpDeskModel.setFlag(MainetConstants.FlagN);
				helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
			}
		} else {
			helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("water.connEmptyErr"));
		}
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getMeterDetail")
	public ModelAndView getMeterDetail(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final HelpDeskModel helpDeskModel = getModel();
		if (this.getModel().getCsmrInfoDTO().getCsMeterId() != null) {
			MeterDetailsEntryDTO meterDetailsEntryDTO = helpDeskService.getMeterDetails(orgId,
					this.getModel().getCsmrInfoDTO());
			if (meterDetailsEntryDTO != null) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setMeterDetailsEntryDTO(meterDetailsEntryDTO);
				if (this.getModel().getCsmrInfoDTO().getCutStatus() != null) {
					if (this.getModel().getCsmrInfoDTO().getCutStatus().equals("C")
							&& !this.getModel().getCsmrInfoDTO().getCutStatus().isEmpty()) {
						MeterCutOffRestorationDTO meterCutOffRestorationDTO = helpDeskService
								.getMeterCutOffDetailsByMeterId(this.getModel().getCsmrInfoDTO().getOrgId(),
										this.getModel().getCsmrInfoDTO().getCsMeterId());
						if (meterCutOffRestorationDTO != null) {

							if (meterCutOffRestorationDTO.getCrStatus() != null
									&& meterCutOffRestorationDTO.getCrStatus().equals("C")) {
								helpDeskModel.setCutStatus(meterCutOffRestorationDTO.getCrStatus());
								helpDeskModel
										.setCutOffDate(Utility.stringToDate(meterCutOffRestorationDTO.getCutOffDate()));
								helpDeskModel.setCutReason(meterCutOffRestorationDTO.getCutOffReasonDesc());
								helpDeskModel.setCutOffReading(meterCutOffRestorationDTO.getMeterCutOffReading());
							}
						}
					}
				}
			} else {
				// helpDeskModel.setFlag(MainetConstants.FlagN);
				helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.meterError"));
			}
		} else {
			// helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.meterNoError"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getMeterReadingDetails")
	public ModelAndView getMeterReadingDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final HelpDeskModel helpDeskModel = getModel();
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		// Long csIdn = helpDeskService.fetchCsIdByConnNo(conNo, orgId);

		List<MeterReadingDTO> meterReadingDTO = null;
		if (this.getModel().getCsmrInfoDTO().getCsIdn() != null) {
			meterReadingDTO = helpDeskService.getMeterReadingDetails(orgId,
					this.getModel().getCsmrInfoDTO().getCsIdn());
			if (meterReadingDTO != null && !meterReadingDTO.isEmpty()) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setMeterReadingDTO(meterReadingDTO);
			}
		} else {
			helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.NocsidnError"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getBillDetails")
	public ModelAndView getBillDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		// Long csIdn = helpDeskService.fetchCsIdByConnNo(conNo, orgId);

		final HelpDeskModel helpDeskModel = getModel();
		List<TbBillMas> tbBillMas = null;
		if (this.getModel().getCsmrInfoDTO().getCsIdn() != null) {
			tbBillMas = helpDeskService.getBillDetails(orgId, this.getModel().getCsmrInfoDTO().getCsIdn());
			if (tbBillMas != null && !tbBillMas.isEmpty()) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setTbBillMas(tbBillMas);
			} /*
				 * else { helpDeskModel.setFlag(MainetConstants.FlagN);
				 * helpDeskModel.addValidationError(
				 * ApplicationSession.getInstance().getMessage("helpdesk.NoBillDetailFoundError"
				 * )); }
				 */
		} else {
			helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.NocsidnError"));
		}
		BigDecimal outstanding = helpDeskService.getTotalOutstadingAgainstConNumber(orgId,
				this.getModel().getCsmrInfoDTO().getCsIdn());
		if (outstanding != null) {
			helpDeskModel.setTotalOutstandingAmount(outstanding);
		}else {
			helpDeskModel.setTotalOutstandingAmount(new BigDecimal(0));
		}

		BigDecimal prioroutstanding = helpDeskService.getTotalOutstadingAgainstPriorConNumber(orgId, conNo);
		if (prioroutstanding != null) {
			helpDeskModel.setTotalOutstandingForPriorAmount(prioroutstanding);
		}else {
			helpDeskModel.setTotalOutstandingForPriorAmount(new BigDecimal(0));
		}

		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getReceiptDetails")
	public ModelAndView getReceiptDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final HelpDeskModel helpDeskModel = getModel();
		List<TbServiceReceiptMasBean> tbServiceReceiptMasBean = null;
		if (conNo != null && !conNo.isEmpty()) {
			tbServiceReceiptMasBean = helpDeskService.getReceiptDetails(orgId,
					this.getModel().getCsmrInfoDTO().getCsIdn());
			if (tbServiceReceiptMasBean != null && !tbServiceReceiptMasBean.isEmpty()) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setTbServiceReceiptMasBean(tbServiceReceiptMasBean);
			}
		} else {
			helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.NocsidnError"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getFamilyConnectionLink")
	public ModelAndView getFamilyConnectionLink(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		List<TbWtCsmrInfoEntity> tbWtCsmrInfoEntity = helpDeskService.getParentConnection(orgId,
				this.getModel().getCsmrInfoDTO().getCsCcn());
		this.getModel().setFamiltyConnectionList(tbWtCsmrInfoEntity);
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, this.getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getFamilyConnByRes")
	public @ResponseBody TbWtCsmrInfoDTO getFamilyCon(final HttpServletRequest httpServletRequest,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final HelpDeskModel helpDeskModel = getModel();
		if (ccn != null && !ccn.isEmpty()) {
			TbWtCsmrInfoDTO familyConnectionDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			if (familyConnectionDTO != null) {
				helpDeskModel.setFamilyConnectionDTO(familyConnectionDTO);
			}
		}
		return helpDeskModel.getFamilyConnectionDTO();
	}

	@RequestMapping(method = RequestMethod.GET, params = "getDuplicateBillDetails")
	public ModelAndView getDuplicateBillDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("bmIdno") final Long bmIdno) {
		TbBillMas tbBillMas = null;
		//tbBillMas.setBmIdno(bmIdno);
		String path = null;
		Optional<TbBillMas> tbBillMasObject = this.getModel().getTbBillMas().stream().
		        filter(p -> p.getBmIdno()== bmIdno).
		        findFirst();
		tbBillMas = tbBillMasObject.get();
		tbBillMas.setOrgid(UserSession.getCurrent().getOrganisation().getOrgid());
		path = helpDeskService.getDuplicateBillDetails(tbBillMas);
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}

	@RequestMapping(method = RequestMethod.GET, params = "getDuplicateReceiptDetails")
	public ModelAndView getDuplicateReceiptDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("rmRcptid") Long rmRcptid) {
		String path = null;
		if(rmRcptid!=null) {
		path = helpDeskService.getDuplicateReceiptDetails(rmRcptid.toString(), null,MainetConstants.FlagD,null,null);
		}
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}

	/* Start */
	/* Prior To 2001 Receipt Generation Code..Defect--- #10390 #10387 */
	/* Manish Chaurasiya-16-05-2019 */
	@RequestMapping(method = RequestMethod.GET, params = "getDuplicatePriorReceiptDetails")
	public ModelAndView getDuplicatePriorReceiptDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("rmRcptid") Long rmRcptid) {
		String path = null;
		if(rmRcptid!=null) {
		path = helpDeskService.getDuplicateReceiptDetails(rmRcptid.toString(), MainetConstants.FlagY,MainetConstants.FlagD,null,null);
		}
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}
	/* End */

	@RequestMapping(method = RequestMethod.POST, params = "getPriorBillDetails")
	public ModelAndView getPriorBillDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final HelpDeskModel helpDeskModel = getModel();

		List<TbWtPriorbillDTO> tbWtPriorbillDTO = null;
		if (conNo != null && !conNo.isEmpty()) {
			tbWtPriorbillDTO = helpDeskService.getPriorBillDetails(orgId, conNo);

			if (tbWtPriorbillDTO != null && !tbWtPriorbillDTO.isEmpty()) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setTbWtPriorbillDTO(tbWtPriorbillDTO);
				BigDecimal outstanding = helpDeskService.getTotalOutstadingAgainstPriorConNumber(orgId, conNo);
				if (outstanding != null) {
					helpDeskModel.setTotalOutstandingForPriorAmount(outstanding);
				}else {
					helpDeskModel.setTotalOutstandingForPriorAmount(new BigDecimal(0));
				}
			}
		} else {
			helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.NocsidnError"));
		}

		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getPriorReceiptDetails")
	public ModelAndView getPriorReceiptDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final HelpDeskModel helpDeskModel = getModel();

		List<TbWtOldBillReceiptDTO> tbWtOldBillReceiptDTO = null;
		if (conNo != null && !conNo.isEmpty()) {
			tbWtOldBillReceiptDTO = helpDeskService.getPriorReceiptDetails(orgId,
					this.getModel().getCsmrInfoDTO().getCsIdn());
			if (tbWtOldBillReceiptDTO != null && !tbWtOldBillReceiptDTO.isEmpty()) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setTbWtOldBillReceiptDTO(tbWtOldBillReceiptDTO);
			}
		} else {
			helpDeskModel.setFlag(MainetConstants.FlagN);
			helpDeskModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.NocsidnError"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	/* Added Taxes Box in Adjustment */
	@RequestMapping(method = RequestMethod.POST, params = "getAdjustment")
	public ModelAndView getAdjustmentDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final HelpDeskModel helpDeskModel = getModel();
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		List<TbBillMas> adjustmentMas = null;
		RefundAndAdjustmentDTO adjustment = new RefundAndAdjustmentDTO();
		adjustment.setCsId(this.getModel().getCsmrInfoDTO().getCsIdn());
		adjustment.setCcnStatus(this.getModel().getCsmrInfoDTO().getCsCcnStatus());
		adjustment.setOrgId(this.getModel().getCsmrInfoDTO().getOrgId());
		adjustment.setCcnNo(conNo);
		RefundAndAdjustmentDTO adjustmentDto = helpDeskService.fetchRefundTaxDetails(adjustment,
				MainetConstants.Water.ADJUSTMENT);
		if (adjustmentDto != null) {
			helpDeskModel.setAdjustmentDto(adjustmentDto);
			adjustmentMas = helpDeskService.getAdjustementDetails(orgId, this.getModel().getCsmrInfoDTO().getCsIdn());
			helpDeskModel.setFlag(MainetConstants.FlagY);
			helpDeskModel.setAdjustment(adjustmentMas);
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getDepositDetails")
	public ModelAndView getDepositDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {
		final HelpDeskModel helpDeskModel = getModel();
		//helpDeskModel.getDepositDetails();
		List<DepositRegisterReportDTO> depositRegisterReportList = null;
		if (conNo!= null && !conNo.isEmpty()) {
			depositRegisterReportList = helpDeskService.getDepositRegisterDetails(conNo);
			if (depositRegisterReportList != null && !depositRegisterReportList.isEmpty()) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setDepositRegisterReportDTO(depositRegisterReportList);
			}
			List<RefundAndAdjustmentDTO> dtoList = helpDeskService.getRefundAdjusmentDeposit(conNo);
			helpDeskModel.setRefundDTO(dtoList);
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	/* New Code For Refund-05-06-2019 */
	@RequestMapping(method = RequestMethod.POST, params = "getRefundDetails")
	public ModelAndView getRefundDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("conNo") String conNo) {

		final HelpDeskModel helpDeskModel = getModel();
		RefundAndAdjustmentDTO refundAdjustmentDto = new RefundAndAdjustmentDTO();
		refundAdjustmentDto.setCsId(this.getModel().getCsmrInfoDTO().getCsIdn());
		refundAdjustmentDto.setCcnStatus(this.getModel().getCsmrInfoDTO().getCsCcnStatus());
		refundAdjustmentDto.setOrgId(this.getModel().getCsmrInfoDTO().getOrgId());
		refundAdjustmentDto.setCcnNo(conNo);
		RefundAndAdjustmentDTO dto = helpDeskService.fetchRefundTaxDetails(refundAdjustmentDto,
				MainetConstants.Water.REFUND);
		List<RefundAndAdjustmentDTO> refundAndAdjustmentDTO = null;
		if (dto != null) {
			helpDeskModel.setRefundAndAdjustmentDTO(dto);
			refundAndAdjustmentDTO = helpDeskService.fetchRefundDetails(this.getModel().getCsmrInfoDTO().getCsIdn());
			helpDeskModel.setRefundDTO(refundAndAdjustmentDTO);

		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskValidn", MainetConstants.FORM_NAME, getModel());

		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "viewAdditionalChargesDetails")
	public ModelAndView getAdditionalChargesDetails(final HttpServletRequest httpServletRequest,@RequestParam("billDate") String billDate) {
		List<TbBillMas> tbBillMas = null;
		final HelpDeskModel helpDeskModel = getModel();
		if (this.getModel().getCsmrInfoDTO().getCsIdn() != null) {
			tbBillMas = helpDeskService.getUnPaidBillDetails(this.getModel().getCsmrInfoDTO().getCsIdn(),billDate);
			if (tbBillMas != null && !tbBillMas.isEmpty()) {
				helpDeskModel.setFlag(MainetConstants.FlagY);
				helpDeskModel.setTbUnpaidBillMas(tbBillMas);
			}
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HelpDeskAdditionalChargesView", MainetConstants.FORM_NAME, getModel());
		return mv;
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getConsumerListByName")
	public @ResponseBody List<TbWtCsmrInfoDTO> getConsumerListByName(final HttpServletRequest httpServletRequest,
			@RequestParam("ccnConsumerName") String consumerName) {
		HelpDeskModel model = this.getModel();
		logger.debug("consumerName debug :{} "+consumerName);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		model.setConInfoByName(helpDeskService.fetchConsumerDetailsByConsumerName(orgId, consumerName));
		model.setConnAndCsNameFlag("N");
		return model.getConInfoByName();
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getConsumerListByAddress")
	//@RequestMapping(method = RequestMethod.POST, params = "getConsumerListByName")
	public @ResponseBody List<TbWtCsmrInfoDTO> getConsumerListByAddress(final HttpServletRequest httpServletRequest,
			@RequestParam("ccnConsumerName") String consumerName,@RequestParam("ccnConsumerAddress") String consumerAddress) {
		logger.debug("consumerAddress :{} "+consumerAddress);
		logger.info("consumerAddress :{} "+consumerAddress);
		HelpDeskModel model = this.getModel();
		List<TbWtCsmrInfoDTO> listTbWtCsmrInfoDTO=new ArrayList();
		List<TbWtCsmrInfoDTO> listTbWtCsmrInfoDTOWithMatchAdr= new ArrayList<>();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if(consumerAddress == null || consumerAddress.isEmpty()) {
		 listTbWtCsmrInfoDTO = helpDeskService.fetchConsumerDetailsByConsumerName(orgId, consumerName);
		}else {
			listTbWtCsmrInfoDTO = helpDeskService.fetchConsumerDetailsByConsumerNameAndAddress(orgId, consumerName,consumerAddress);
		}
		logger.debug("listTbWtCsmrInfoDTO :{} "+listTbWtCsmrInfoDTO);
		if(listTbWtCsmrInfoDTO.size()>0) {
		logger.info("listTbWtCsmrInfoDTO :{} "+listTbWtCsmrInfoDTO.get(0).getAddress().getCsPostalAddressLine1());
		
		// listTbWtCsmrInfoDTOWithMatchAdr=listTbWtCsmrInfoDTO.stream().filter(data->data.getAddress().getCsPostalAddressLine1().toString().contains(consumerAddress.toUpperCase())).collect(Collectors.toList());
		}
		logger.debug("listTbWtCsmrInfoDTOWithMatchAdr :{} "+listTbWtCsmrInfoDTOWithMatchAdr);
		logger.info("listTbWtCsmrInfoDTOWithMatchAdr :{} "+listTbWtCsmrInfoDTOWithMatchAdr);
		model.setConInfoByName(listTbWtCsmrInfoDTO);
		model.setConnAndCsNameFlag("N");
		return model.getConInfoByName();
	}


}
