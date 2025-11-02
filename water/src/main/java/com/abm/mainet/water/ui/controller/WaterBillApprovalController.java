package com.abm.mainet.water.ui.controller;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.repository.BillMasterJpaRepository;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterBillAmendmentService;
import com.abm.mainet.water.ui.model.HelpDeskModel;
import com.abm.mainet.water.ui.model.WaterBillApprovalModel;

@Primary @Controller
@RequestMapping("/WaterBillApproval.html")
public class WaterBillApprovalController extends AbstractFormController<WaterBillApprovalModel> {

    @Autowired
    private BillMasterService billMasterService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    @Autowired
    private IFinancialYearService iFinancialYearService;

    @Autowired
    private WaterBillAmendmentService iWaterBillAmendmentService;
    
   

    @RequestMapping(params = "approvalData", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView approvalData(
            @RequestParam("desgCode") final String desgCode,
            @RequestParam("flag") final String flag,@RequestParam(value = "isBaseUrl", required = false) final String isBaseUrl,@RequestParam(value = "binderNo", required = false) final Long binderNo,@RequestParam(value = "wardName", required = false) final String wardName, final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        String empflag = null;
        ModelAndView mv = null;
        getModel().setBinderNo(binderNo);
        UserSession.getCurrent().setBinderNo(binderNo);
        getModel().setWardName(wardName);
        List<Long> binderList= UserSession.getCurrent().getBinderList();
        getModel().setBinderList(binderList);
        getModel().setWardList(UserSession.getCurrent().getWardList());
        try {
            empflag = MainetConstants.DesignationAuthCode
                    .valueOf(desgCode).getValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Long locId = billMasterJpaRepository.getLocationMasLocIdList(wardName);
        if(MainetConstants.FlagR.equals(flag)) {
        	locId=UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
        }
        
		if (empflag != null) {
			//Condition for multiple locations for defect 85296
			/*if (desgCode.equals(MainetConstants.Designation_Code.DYHE) || desgCode.equals(MainetConstants.Designation_Code.EEWW)) {
				List<WtMeterReadingDetDTO> readingList = billMasterService.fetchBillApprovalData(empflag, flag,
						UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId(),
						UserSession.getCurrent().getOrganisation().getOrgid());
				getModel().setReadingList(readingList);
			} else {*/
				// Change as part of performance Fix on Approval Dashboard for Defect82030
				List<WtMeterReadingDetDTO> readingList = billMasterService.billApprovalDataForDash(empflag, flag,
						locId,
						UserSession.getCurrent().getOrganisation().getOrgid());
				getModel().setReadingList(readingList);
			//}
            if (MainetConstants.FlagN.equals(flag)) {
            	if(isBaseUrl != null && isBaseUrl.equals(MainetConstants.FlagY)) {
            		 mv = new ModelAndView("WaterBillApprovalBase", "command", getModel());
            	}else {
                mv = new ModelAndView("WaterBillApproval", "command", getModel());
            	}
            } else {
                List<String> desgShortCode = new ArrayList<>();
                desgShortCode.add(MainetConstants.Designation_Code.DYHE);
                desgShortCode.add(MainetConstants.Designation_Code.EEWW);
                desgShortCode.add(MainetConstants.Designation_Code.AEWW);
                desgShortCode.add(MainetConstants.Designation_Code.MeterSupredendent);
                desgShortCode.add(MainetConstants.Designation_Code.MeterSupervisor);

                /*
                 * List<DesignationBean> desgbean = designationService .findMeterReadingDesign(desgShortCode);
                 */
                desgShortCode.forEach(desg -> {
                    LookUp lookup = new LookUp();
                    lookup.setLookUpCode(desg);
                    lookup.setDescLangFirst(desg);
                    lookup.setDescLangSecond(desg);
                    getModel().getDesignationLookup().add(lookup);
                });
                
                mv = new ModelAndView("WaterBillRejectedApproval", "command", getModel());
            }
        }
        return mv;
    }
    
	@RequestMapping(params = "billApproved", method = RequestMethod.POST)
	public ModelAndView billApproved(final HttpServletRequest httpServletRequest) throws Exception {
		bindModel(httpServletRequest);
		ModelAndView mv = null;
		 List<Long> binderList= UserSession.getCurrent().getBinderList();
	        getModel().setBinderList(binderList);
	        getModel().setWardName(UserSession.getCurrent().getWardName());
	        getModel().setBinderNo(UserSession.getCurrent().getBinderNo());
		List<WtMeterReadingDetDTO> wtMeterReadingList = new ArrayList<WtMeterReadingDetDTO>();
		final WaterBillApprovalModel model = getModel();
		// Get all selected list from UI
		model.getReadingList().parallelStream().filter(f -> f.getSelectedFlag() != null)
				.filter(f -> (f.getSelectedFlag().equals(MainetConstants.FlagY))).forEach(reading -> {
					wtMeterReadingList.add(reading);
				});
		AtomicInteger isError = new AtomicInteger(0);
		//List of All connections in Approval Page
		List<String> uiListOfCnn = model.getReadingList().parallelStream().map(c -> c.getCsCcn()).collect(Collectors.toList());
		//List of connections which user is selecting from UI
		List<String> uiListOfCnnInFlag = wtMeterReadingList.stream().map(c -> c.getCsCcn()).collect(Collectors.toList());

		if (!wtMeterReadingList.isEmpty()) { // This validation is added for Telescopic on Approval Page 04_06_20
			wtMeterReadingList.forEach(approvalList -> {
				// Exclude Individual Connection
				if (approvalList.getCsmrInfoDto().getCsCcnStatus() != null && !approvalList.getCsmrInfoDto().getCsCcnStatus().equals("MN00")) {
					// Exclude Non Telescopic Connection
					if (PrefixConstants.billingRuleTelescopic.contains(approvalList.getCsmrInfoDto().getBillingRule())) {

						String parentCsCnn = approvalList.getCsmrInfoDto().getCsLink();
						if (parentCsCnn != null) {
							List<String> dbListsOfCsCnn = tbMrdataService.fetchChildConnectionsByParent(parentCsCnn);

							if (!dbListsOfCsCnn.isEmpty()) {
								dbListsOfCsCnn.add(parentCsCnn);
								//Check if Full family is present on Page or not
								List<String> missingCnnList = dbListsOfCsCnn.stream().filter(e -> !uiListOfCnn.contains(e)).collect(Collectors.toList());
								dbListsOfCsCnn.removeAll(missingCnnList);

								if (!dbListsOfCsCnn.stream().allMatch(csCnn -> uiListOfCnnInFlag.contains(csCnn))) {
									model.addValidationError("Please select all child connections of Parent " + parentCsCnn
											+ " along with selected CCN " + approvalList.getCsCcn());
									isError.set(1);
								}
							}
						} else {
							List<String> dbListsOfCsCnn = tbMrdataService.fetchChildConnectionsByParent(approvalList.getCsCcn());
							if (!dbListsOfCsCnn.isEmpty()) {
								dbListsOfCsCnn.add(approvalList.getCsCcn());
								//Check if Full family is present on Page or not
								List<String> missingCnnList = dbListsOfCsCnn.stream().filter(e -> !uiListOfCnn.contains(e)).collect(Collectors.toList());
								dbListsOfCsCnn.removeAll(missingCnnList);

								if (!dbListsOfCsCnn.stream().allMatch(csCnn -> uiListOfCnnInFlag.contains(csCnn))) {
									model.addValidationError("Please select all child connections of Parent CCN " + approvalList.getCsCcn());
									isError.set(1);
								}
							}
						}
					}
				}
			});
		}
		if (isError.get() == 0 && model.saveForm(MainetConstants.Y_FLAG)) {
			return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
		}
		mv = new ModelAndView("WaterBillApproval", "command", getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

    @RequestMapping(params = "viewForRejection", method = RequestMethod.POST)
    public ModelAndView viewForRejection(@RequestParam("cnsId") final Long cnsId, final HttpServletRequest httpServletRequest)
            throws Exception {
        bindModel(httpServletRequest);
        final WaterBillApprovalModel model = getModel();
        model.setCcnList(new ArrayList<>(0));
        model.getReadingList().parallelStream().filter(dto -> (dto.getCmrCcnId().equals(cnsId))).forEach(reading -> {
            model.setDto(reading);
        });

        List<TbWtCsmrInfoEntity> entity = iWaterBillAmendmentService.getFamilyConnectionList(cnsId,
                model.getCcnList(), UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
        model.setFamilyConnectionList(entity);
        model.setFamilyBill(iWaterBillAmendmentService.fetchBillDetails(model.getDto().getCycle(), model.getCcnList(),
                UserSession.getCurrent().getOrganisation(), model.getDto().getFinYear(), null));

        model.getDto().setCycleDesc(tbMrdataService.getCycleByCycleId(model.getDto().getCycle()));
        FinancialYear finYear = iFinancialYearService.getFinincialYearsById(model.getDto().getFinYear(),
                UserSession.getCurrent().getOrganisation().getOrgid());
        model.getDto().setYearDesc(finYear.getFaFromDate().toString().substring(0, 4) + "-"
                + finYear.getFaToDate().toString().substring(0, 4));

        return new ModelAndView("WaterBillRejectionView", "command", getModel());

    }

    @RequestMapping(params = "viewForRejectedForward", method = RequestMethod.POST)
    public ModelAndView viewForRejectedForward(@RequestParam("cnsId") final Long cnsId,
            final HttpServletRequest httpServletRequest)
            throws Exception {
        bindModel(httpServletRequest);
        final WaterBillApprovalModel model = getModel();
        model.getReadingList().parallelStream().filter(dto -> (dto.getCmrCcnId().equals(cnsId))).forEach(reading -> {
            model.setDto(reading);
        });
        model.getDto().setCycleDesc(tbMrdataService.getCycleByCycleId(model.getDto().getCycle()));
        FinancialYear finYear = iFinancialYearService.getFinincialYearsById(model.getDto().getFinYear(),
                UserSession.getCurrent().getOrganisation().getOrgid());
        model.getDto().setYearDesc(finYear.getFaFromDate().toString().substring(0, 4) + "-"
                + finYear.getFaToDate().toString().substring(0, 4));
        model.setRejectedDto(billMasterService.fetchRejectionDto(model.getDto().getBillRejectId()));
        return new ModelAndView("WaterBillRejectedApprovalView", "command", getModel());
    }

    @RequestMapping(params = "billRejected", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);
        ModelAndView mv = null;
        final WaterBillApprovalModel model = getModel();
        if (model.getRemark() == null || model.getRemark().isEmpty()) {
            model.addValidationError("Please enter remark.");
        }
        if (!model.hasValidationErrors()) {
            if (model.saveForm(MainetConstants.FlagR)) {
                return jsonResult(JsonViewObject.successResult(model
                        .getSuccessMessage()));
            }
        }
        mv = new ModelAndView("WaterBillRejectionView", "command", getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "saveForward", method = RequestMethod.POST)
    public ModelAndView saveForward(final HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);
        ModelAndView mv = null;
        final WaterBillApprovalModel model = getModel();
        if (!model.getDto().getActionFlag().equals(MainetConstants.Bill_Approval_Action.Correction) &&
                model.getRemark() == null || model.getRemark().isEmpty()) {
            model.addValidationError("Please enter remark.");
        } else if (model.getDto().getActionFlag().equals(MainetConstants.Bill_Approval_Action.FORWARD)
                && (model.getForwardTo() == null || model.getForwardTo().isEmpty() || "0".equals(model.getForwardTo()))) {
            model.addValidationError("Please select forward to.");
        }
        if (!model.hasValidationErrors()) {
            if (model.saveForm(MainetConstants.FlagF)) {
                return jsonResult(JsonViewObject.successResult(model
                        .getSuccessMessage()));
            }
        }
        mv = new ModelAndView("WaterBillRejectedApprovalView", "command", getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "viewReadingForCorrection", method = RequestMethod.POST)
    public ModelAndView viewForRejectedForward(
            final HttpServletRequest httpServletRequest)
            throws Exception {
        bindModel(httpServletRequest);
        final WaterBillApprovalModel model = getModel();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        WtMeterReadingDetDTO dto = model.getDto();
        dto.setOrgid(orgId);
        model.setChildConnectionDataForFamily(dto);
        billMasterService.fetchWaterReadingDetails(dto);
        return new ModelAndView("MeterReadingViewAndCorrection", "command", getModel());
    }

    @RequestMapping(params = "proceed", method = RequestMethod.POST)
    public ModelAndView confirmToProceed(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse)
            throws CloneNotSupportedException {
        getModel().bind(httpServletRequest);
        WaterBillApprovalModel model = this.getModel();
        ModelAndView mv = null;
        WtMeterReadingDetDTO dto = model.getDto();
        dto.setMtrRead(dto.getCmrLstRdg().longValue());
        model.setEntityList(new ArrayList<>(0));
        model.getEntityList().add(dto);

        if (model.proceed()) {
            model.setShowSubmit(MainetConstants.FlagY);
        } else {
            model.setShowSubmit(MainetConstants.FlagN);
        }
        mv = new ModelAndView("MeterReadingViewAndCorrection", MainetConstants.FORM_NAME, model);
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;

    }

    @RequestMapping(params = "saveUpdatedReading", method = RequestMethod.POST)
    public ModelAndView saveUpdatedReading(final HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);
        ModelAndView mv = null;
        final WaterBillApprovalModel model = getModel();
        if (model.proceed()) {
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        }
        mv = new ModelAndView("MeterReadingViewAndCorrection", "command", getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(method = RequestMethod.POST, params = "MeterReadingViewEdit")
    public ModelAndView editMeterDetails(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        getModel().setShowSubmit(MainetConstants.FlagN);
        return new ModelAndView("MeterReadingViewAndCorrection", "command", getModel());
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewDetails")
    public ModelAndView viewHistoryDetails(final HttpServletRequest httpServletRequest,
            @RequestParam("id") final String csCCn) {
        bindModel(httpServletRequest);
        final WaterBillApprovalModel model = getModel();
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        model.getCsmrInfo().setCsCcn(csCCn);
        newWaterConnectionService.getCcnDetailsByCsCcn(model.getCsmrInfo()); 
        model.getmeterRecords();
        model.calculateRateCharge(orgId,csCCn);
        return new ModelAndView("MeterReadingViewDetail", "command", model);
    }

    @RequestMapping(params = "rejectBack", method = RequestMethod.POST)
    public ModelAndView rejectBack(final HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);
        return new ModelAndView("DeptHomeEIP1", "command", getModel());
    }

    @RequestMapping(params = "meterReadingEditBack", method = RequestMethod.POST)
    public ModelAndView meterReadingEditBack(final HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);
        return new ModelAndView("WaterBillRejectedApprovalView", "command", getModel());
    }

    @RequestMapping(method = RequestMethod.POST, params = "getRejectedHistory")
    @ResponseBody
    public String getWardWiseDemandReport(final HttpServletRequest httpServletRequest,
            @RequestParam("ccnId") Long ccnId, @RequestParam("meterId") Long meterId,
            @RequestParam("locId") Long locId) {
        String path = billMasterService.getRejectedHistory(ccnId, meterId, locId);
        this.getModel().setFilePath(path);
        return path;
    }
    
    @Resource
	private BillMasterJpaRepository billMasterJpaRepository;
    
    @RequestMapping(method = RequestMethod.POST, params = "getApprovalBillCount")
    
    public @ResponseBody Integer getCountOfAprovalPendingBill(HttpServletRequest request, Model model, ModelMap modelMap) {
    	String empflag = null;
    	ModelAndView mv = null;
    	List<WtMeterReadingDetDTO> readingList=null;
    	Integer entity=null;
    	List<Object[]> entityData=null;
    	String desgCode= UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname();
     	String flag="N";
     	char isDeleted = 'N'; //Value for Query
     	Long bmBillType = 10L; //Value for Query
		Long checkLocId = 0L;
     	if (desgCode.equals(MainetConstants.Designation_Code.AEWW) || desgCode.equals(MainetConstants.Designation_Code.MeterSupervisor) ||
     			desgCode.equals(MainetConstants.Designation_Code.MeterSupredendent)) {
        try {
            empflag = MainetConstants.DesignationAuthCode
                    .valueOf(desgCode).getValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
    	 
    	 if (MainetConstants.FlagN.equals(flag)) {
    		 checkLocId=UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
 		}
 		
    	 entity = billMasterJpaRepository.fetchBillAprvalCountForDash(empflag, checkLocId, isDeleted,
 				bmBillType);
    	
    	}else if (desgCode.equals(MainetConstants.Designation_Code.DYHE) || desgCode.equals(MainetConstants.Designation_Code.EEWW)) {
     		try {
                empflag = MainetConstants.DesignationAuthCode
                        .valueOf(desgCode).getValue();
            } catch (Exception e) {
                e.printStackTrace();
            }
			List<BigInteger> locMasterList=new ArrayList<>();
			List<WtMeterReadingDetDTO> billApprovalData = new ArrayList<>(0);
			if (MainetConstants.FlagN.equals(flag)) {
				List<Object> locList=billMasterJpaRepository.getLocationMasList(UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
				if(locList!=null && !locList.isEmpty()) {
					locList.forEach(locationId->{
						locMasterList.add((BigInteger) locationId);
					});
				}
				
				entity = billMasterJpaRepository.fetchBillAprvalCountForAEWWAndDYHE(empflag, locMasterList, isDeleted,
	 				bmBillType);
		} 
     	}
    	
     	if(entity != null && entity == 0) {
    	return  entity;
     	}else {
     		return entity;
     	}
    }
    @RequestMapping(params = "binderList", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView binderList(@RequestParam(value = "wardName", required = false) final String wardName,@RequestParam(value = "desgCode", required = false) final String desgCode,
           final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        String empflag = null;
        try {
            empflag = MainetConstants.DesignationAuthCode
                    .valueOf(desgCode).getValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
        getModel().setWardList(UserSession.getCurrent().getWardList());
        getModel().setWardName(wardName);
        Long locId = billMasterJpaRepository.getLocationMasLocIdList(wardName);
        ModelAndView mv = null;
        
        List<Long> binderList= billMasterService.getBinderList(locId,empflag);
        getModel().setBinderList(binderList);
        UserSession.getCurrent().setBinderList(binderList);
        /*if(isBaseUrl != null && isBaseUrl.equals(MainetConstants.FlagY)) {
        	return mv = new ModelAndView("WaterBillApprovalBase", "command", getModel());
   	}*/
		return  mv = new ModelAndView("WaterBillApproval", "command", getModel());
    
    }
    
    @RequestMapping(params = "wardList", method = {RequestMethod.POST,RequestMethod.GET})
    public ModelAndView  wardList(@RequestParam(value = "isBaseUrl", required = false) final String isBaseUrl,
           final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        List<BigInteger> locMasterList=new ArrayList<>();
        ModelAndView mv = null;
        List<Object> locList=billMasterJpaRepository.getLocationMasList(UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
		if(locList!=null && !locList.isEmpty()) {
			locList.forEach(locationId->{
				locMasterList.add((BigInteger) locationId);
			});
		}
        List<String> wardList= billMasterService.getWardList(locMasterList);
        getModel().setWardList(wardList);
        UserSession.getCurrent().setWardList(wardList);
        if(isBaseUrl != null && isBaseUrl.equals(MainetConstants.FlagY)) {
        	return mv = new ModelAndView("WaterBillApprovalBase", "command", getModel());
   	}
		return  mv = new ModelAndView("WaterBillApproval", "command", getModel());
    
    }

}
