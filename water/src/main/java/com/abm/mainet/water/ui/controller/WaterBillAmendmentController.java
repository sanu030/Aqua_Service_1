package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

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
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.AbmDisputeDto;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.service.AbmDisputeService;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.WaterBillAmendmentService;
import com.abm.mainet.water.ui.model.WaterBillAmendmentModel;

@Primary @Controller
@RequestMapping("/WaterBillAmendment.html")
public class WaterBillAmendmentController extends AbstractFormController<WaterBillAmendmentModel> {

    @Autowired
    private BillMasterService iBillMasterService;

    @Autowired
    private WaterBillAmendmentService iWaterBillAmendmentService;
    
    @Autowired
    private AbmDisputeService abmDisputeService;

    @RequestMapping(method = RequestMethod.POST)
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "fetchBillData")
    public ModelAndView fetchBillData(final HttpServletRequest httpServletRequest, @RequestParam("billNo") String billNo) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        getModel().setParentCCnEditValid(new ArrayList<>(0));
        WaterBillAmendmentModel model = getModel();
        model.setGenDrCr(false);
        model.setCcnList(new ArrayList<>(0));
        if (billNo == null || billNo.isEmpty()/* || billNo.length() < 14 */) {// commented length defect#12127
            model.addValidationError(getApplicationSession().getMessage("water.invalid.billNo"));
        } else {
            model.setBill(iBillMasterService.fetchBillByBmNO(billNo));
            if (model.getBill() == null) {
            	TbBillMas bill = iBillMasterService.fetchBillByBmNoAndaq9FlagNotNull(billNo);
            	if(bill != null) {
            		model.addValidationError(getApplicationSession().getMessage("BILL AMENDMEND ALREADY DONE PENDING FOR APPROVAL"));
            	}else {
                model.addValidationError(getApplicationSession().getMessage("water.invalid"));
            	}
            } else {
                fetchBillDetailsForValidBill(model);
                String surchargeChangeDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.SURCHARGE_START_DATE, UserSession.getCurrent().getOrganisation()).getOtherField();
                model.setSurchargeDate(surchargeChangeDateStr);
            }
        }
        return defaultMyResult();
    }

    private void fetchBillDetailsForValidBill(WaterBillAmendmentModel model) {
        List<TbWtCsmrInfoEntity> entity = iWaterBillAmendmentService.getFamilyConnectionList(model.getBill().getCsIdn(),
                model.getCcnList(), UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
        model.setFamilyConnection(entity);
        if (entity == null || entity.isEmpty()) {
            model.addValidationError(getApplicationSession().getMessage("water.invalid.ward")); 
        } else {
            if(iWaterBillAmendmentService.checkBillsValidForAmmendment(model.getBill().getCycleId(), model.getBill().getBmYear(), model.getCcnList())) {
            model.getFamilyBill()
                    .putAll(iWaterBillAmendmentService.fetchBillDetails(model.getBill().getCycleId(), model.getCcnList(),
                            UserSession.getCurrent().getOrganisation(), model.getBill().getBmYear(), null));
            }else {
                model.addValidationError(getApplicationSession().getMessage("water.invalid"));
            }
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = "fetchBillDataByDisputeNo")
    public ModelAndView fetchBillDataByDisputeNo(final HttpServletRequest httpServletRequest,
            @RequestParam("disputeNo") String disputeNo,final Model model) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest); 
        ModelAndView mv = null;
        AbmDisputeDto dispDto=abmDisputeService.fetchAbmDiputeDetailByDispCaseN(disputeNo);
        if (dispDto == null) {
        	
            getModel().addValidationError(getApplicationSession().getMessage("water.invalid.disputeNo"));
			//ISSUE #118987           
 			/*model.addAttribute(MainetConstants.ReceivableDemandEntry.FORM_ERROR, getApplicationSession().getMessage("water.invalid.disputeNo"));
            return new ModelAndView("WaterBillDisputeAmendmentValidn", "command",  getModel());*/
            
            mv = new ModelAndView("WaterBillDisputeAmendmentValidn", MainetConstants.FORM_NAME, getModel());
    		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
    		return mv;
        } else {        
            TbBillMas billMas = iBillMasterService.getBillByBillIdActive(dispDto.getDispBillId());
            if (billMas == null) {
                getModel().addValidationError(getApplicationSession().getMessage("water.invalid"));                
            } else {
            	
            	if(billMas.getBmAuthFlag().equalsIgnoreCase(MainetConstants.FlagP)) {
            		 getModel().addValidationError(getApplicationSession().getMessage("Dispute.Bill.Amendment.Pending"));
            	}else {
                getModel().setGenDrCr(false);
                getModel().setAbmDisputeDto(dispDto);
                getModel().setParentCCnEditValid(new ArrayList<>(0));
                getModel().setCcnList(new ArrayList<>(0));
                getModel().setBill(billMas);
                getModel().setDisputeNo(disputeNo);
                fetchBillDetailsForValidBill(getModel());
                getModel().setAmendmentSearchFlag(MainetConstants.FlagD); 
                String surchargeChangeDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.SURCHARGE_START_DATE, UserSession.getCurrent().getOrganisation()).getOtherField();
                getModel().setSurchargeDate(surchargeChangeDateStr);
            	}
            }
            if(getModel().hasValidationErrors() && !getModel().getBindingResult().getAllErrors().isEmpty()){
            	//model.addAttribute(MainetConstants.ReceivableDemandEntry.FORM_ERROR, getModel().getBindingResult().getAllErrors().get(0).getDefaultMessage());
            	mv = new ModelAndView("WaterBillDisputeAmendmentValidn", MainetConstants.FORM_NAME, getModel());
        		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        		return mv;
            }
        }
        return new ModelAndView("WaterBillDisputeAmendmentValidn", "command",  getModel());
    }
    

    @RequestMapping(method = RequestMethod.POST, params = "calculateBillCharges")
    @ResponseBody
	public Map<Long, Map<String, Double>> calculateBillCharges(final HttpServletRequest httpServletRequest,
			@RequestParam("consumption") Double consumption, @RequestParam("csIdn") Long csidn,
			@RequestParam("meterStatus") Long meterStatus,
			@RequestParam("gapCode") String gapCode)   //Defect 76343 Not calculate Water & Sewerage Charges for COF & C10
            throws CloneNotSupportedException {
        Map<Long, Map<String, Double>> charges = new HashMap<>(0);
        final Organisation org = UserSession.getCurrent().getOrganisation();
        bindModel(httpServletRequest);
        WaterBillAmendmentModel model = getModel();
        model.setGenDrCr(false);
        Map<Long, WtMeterReadingDetDTO> familyBill = new HashMap<>(0);
        familyBill.putAll(model.getFamilyBill());
        // Defect #12100
        checkforParentEdit(model.getFamilyConnection().get(0), csidn);
        Map<Long, TbBillMas> bills = iWaterBillAmendmentService.calculateAmendedBillCharges(familyBill,
                UserSession.getCurrent().getOrganisation(),
                consumption, UserSession.getCurrent().getEmployee().getEmpId(), model.getFamilyConnection(), csidn);
        
        Long cofMeterStatus = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.COF, "MST", org).getLookUpId();
		if (bills != null && !bills.isEmpty()) {
			bills.forEach((k, v) -> {
				if (model.getAmendmentSearchFlag() != null && model.getAmendmentSearchFlag().equals("D")) {
					model.getBillMap().put(k, v);
					v.setBmbillDispute(MainetConstants.CommonConstants.Y);
				} else {
					model.getBillMap().put(k, v);
				}
				Map<String, Double> amount = new HashMap<>(0);
				v.getTbWtBillDet().forEach(det -> {
					LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(det.getTaxSubCategory(), org);
					if (PrefixConstants.TAX_SUBCATEGORY.WATER_CHARGE.equals(taxCategory2.getLookUpCode())) {
						//Defect 76343 Not calculate Water & Sewerage Charges for COF & C10
						if (meterStatus.equals(cofMeterStatus) && gapCode.equals(MainetConstants.C10)) {
							//amount.put(PrefixConstants.TAX_SUBCATEGORY.WATER_CHARGE, 0d);
							det.setBdCurTaxamt(0d);
							det.setBdCurBalTaxamt(0d); //defect #89027 as per siddesh BdCurBalTaxamt also zero
							amount.put(PrefixConstants.TAX_SUBCATEGORY.WATER_CHARGE, det.getBdCurTaxamt());  //defect #81622
						} else {
							amount.put(PrefixConstants.TAX_SUBCATEGORY.WATER_CHARGE, det.getBdCurTaxamt());
						}
					} else if (PrefixConstants.TAX_SUBCATEGORY.SEWERAGE_CHARGE.equals(taxCategory2.getLookUpCode())) {
						//Defect 76343 Not calculate Water & Sewerage Charges for COF & C10
						if (meterStatus.equals(cofMeterStatus) && gapCode.equals(MainetConstants.C10)) {
							//amount.put(PrefixConstants.TAX_SUBCATEGORY.SEWERAGE_CHARGE, 0d);
							det.setBdCurTaxamt(0d);  // //defect #81622
							det.setBdCurBalTaxamt(0d); //defect #89027 as per siddesh BdCurBalTaxamt also zero
							amount.put(PrefixConstants.TAX_SUBCATEGORY.SEWERAGE_CHARGE, det.getBdCurTaxamt());
						} else {
							amount.put(PrefixConstants.TAX_SUBCATEGORY.SEWERAGE_CHARGE, det.getBdCurTaxamt());

						}
					} else if (PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY.equals(taxCategory2.getLookUpCode())) {
						amount.put(PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY, det.getBdCurTaxamt());
					}

				});
                amount.put("CSMP", v.getBmBillConsumption());
                amount.put("BILLCSMP", v.getBmConsumptionBilled());
                charges.put(v.getCsIdn(), amount);
            });
        } else {
            if (model.getBillMap().containsKey(csidn)) {
                model.getBillMap().remove(csidn);
            }
            Map<String, Double> amount = new HashMap<>(0);
            amount.put(PrefixConstants.TAX_SUBCATEGORY.WATER_CHARGE, 0d);
            amount.put(PrefixConstants.TAX_SUBCATEGORY.SEWERAGE_CHARGE, 0d);
            amount.put(PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY, 0d);
            amount.put("BILLCSMP", 0d);
            charges.put(csidn, amount);
        }
        return charges;
    }

    // Defect #12100
    private void checkforParentEdit(TbWtCsmrInfoEntity p, Long csidn) {
        String status = p.getCsCcnStatus().substring(0, 2);
        if ((status.equals(MainetConstants.CCN_STATUS.SUB) || status.equals(MainetConstants.CCN_STATUS.CP))
                && p.getCsIdn().equals(csidn) && !getModel().getParentCCnEditValid().contains(p.getCsLink())) {
            getModel().getParentCCnEditValid().add(p.getCsLink());
        } else if (p.getCsIdn().equals(csidn) && getModel().getParentCCnEditValid().contains(p.getCsCcn())) {
            getModel().getParentCCnEditValid().remove(p.getCsCcn());
        }
        p.getParentList().forEach(child -> {
            if(!child.getParentList().isEmpty()) { //Defect. #76114 (Additional Main condition were skipping)
                checkforParentEdit(child, csidn);
            }            
            if (getModel().getParentCCnEditValid() != null && !getModel().getParentCCnEditValid().isEmpty()) {
                return;
            }
            checkforParentEdit(child, csidn);
        });
    }

    @RequestMapping(method = RequestMethod.POST, params = "generateDrOrCr")
    public ModelAndView generateDrOrCr(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        WaterBillAmendmentModel model = getModel();
        if (model.validateConsumption()) {
            Map<String, Map<String, Double>> result = iWaterBillAmendmentService
                    .generateDrOrCr(model.getBillMap(),
                            UserSession.getCurrent().getOrganisation(), model.getFamilyaq9Dto());
            if (result != null && !result.isEmpty()) {
                if (result.entrySet().iterator().next().getValue() == null) {
                    model.addValidationError(getApplicationSession().getMessage("water.invalid.drLessIntere"));
                } else {
                    model.setGenDrCr(true);
                }
            } else {
                model.addValidationError(getApplicationSession().getMessage("water.invalid.zeroDrCr"));
            }
            model.setCrdrAmount(result);
        }
        if (model.getAmendmentSearchFlag() != null && model.getAmendmentSearchFlag().equals("D")) {
            return new ModelAndView("WaterBillDisputeAmendmentValidn", "command", model);
        }
        return defaultMyResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "changeFlagDrCrGen")
    @ResponseBody
    public boolean changeFlagDrCrGen(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        WaterBillAmendmentModel model = getModel();
        model.setGenDrCr(false);
        return true;
    }

}
