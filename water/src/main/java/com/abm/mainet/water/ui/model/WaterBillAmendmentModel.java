package com.abm.mainet.water.ui.model;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.ui.validator.CheckerActionValidator;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.AbmDisputeDto;
import com.abm.mainet.water.dto.TbWtCcnAq9ReadingDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.WaterBillAmendmentService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.validator.WaterBIllAmendmentValidator;

@Primary @Component
@Scope("session")
public class WaterBillAmendmentModel extends AbstractFormModel {

    private static final long serialVersionUID = -2814535202162937811L;

    private String billNo;

    private TbBillMas bill = null;

    private Map<Long, TbBillMas> billMap = new HashMap<>(0);

    private String billApproval;

    private List<TbWtCsmrInfoEntity> familyConnection;

    private Map<Long, WtMeterReadingDetDTO> familyBill = new LinkedHashMap<>(0);

    private List<TbWtCcnAq9ReadingDTO> familyaq9Dto = null;

    private Map<Long, TbWtCcnAq9ReadingDTO> familyBillCalculated = new LinkedHashMap<>(0);

    private List<Long> ccnList = null;

    private String telescopicFamily;

    private TbWtCcnAq9ReadingDTO aq9Dto;

    private ObjectionDetailsDto objDto;
    
    private AbmDisputeDto abmDisputeDto;
    
    private String disputeNo;

    private Map<String, Map<String, Double>> crdrAmount = null;

    private boolean genDrCr;

    private List<String> parentCCnEditValid;

    private String amendmentSearchFlag;// set D when search by dispute No, O when search by Old dispute no
    
    private String amendmentReadOnlyFlag;
    
    private String surchargeDate;//surCharge Applicable date

    @Autowired
    private WaterBillAmendmentService iWaterBillAmendmentService;

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private BillMasterCommonService billMasterCommonService;

    @Resource
    private BillMasterService iBillMasterService;

    @Override
    public boolean saveForm() {
        if (MainetConstants.FlagY.equals(getBillApproval())) {
            validateBean(getWorkflowActionDto(), CheckerActionValidator.class);
        } else {
            if (!isGenDrCr()) {
                addValidationError(getAppSession().getMessage("generate.drcr.error"));
            }
            if (getParentCCnEditValid() != null && !getParentCCnEditValid().isEmpty()) {
                getParentCCnEditValid().forEach(ccn -> {
                	if(ccn!=null) {
                		addValidationError(getAppSession().getMessage("Please edit/enter consumption for CCN No:" + ccn));
                	}
                });
            }
            validateBean(getAq9Dto(), WaterBIllAmendmentValidator.class);
        }
        if (hasValidationErrors()) {
            return false;
        }
        UserSession session = UserSession.getCurrent();
        if (MainetConstants.FlagY.equals(getBillApproval())) {
        	Long disputId=getDisputeId();   //based upon old and new dispute No     	
            List<Long> csidn = iWaterBillAmendmentService.saveAmendmentApproval(session.getOrganisation(), session.getEmployee(),
                    getFamilyaq9Dto(),
                    getWorkflowActionDto().getDecision(),disputId,getBillNo());
            iWaterBillAmendmentService.updateArrearsInAmendedBill(csidn, session.getOrganisation());
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                    session.getEmployee(), getWorkflowActionDto(), getServiceId());
            if (MainetConstants.WorkFlow.Decision.APPROVED.equals(getWorkflowActionDto().getDecision())) {
                setSuccessMessage(getAppSession().getMessage("bill.amendment.approve"));
            } else {
                setSuccessMessage(getAppSession().getMessage("bill.amendment.reject"));
            }
        } else {
            iWaterBillAmendmentService.saveBillAmendment(getFamilyBill(), getBillMap(), session.getOrganisation(),
                    session.getEmployee(), getFamilyaq9Dto(), getBillNo(), getAq9Dto(),
                    getObjDto(), getAbmDisputeDto(), getWorkflowActionDto());
            setSuccessMessage(getAppSession().getMessage("bill.amendmend.save"));
        }
        return true;
    }
    
    private Long getDisputeId() {
    	if(getObjDto()!=null) {
    		return getObjDto().getObjectionId();
    	}
    	return getAbmDisputeDto()!=null ? getAbmDisputeDto().getDispId():null;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public Map<Long, TbBillMas> getBillMap() {
        return billMap;
    }

    public void setBillMap(Map<Long, TbBillMas> billMap) {
        this.billMap = billMap;
    }

    public String getBillApproval() {
        return billApproval;
    }

    public void setBillApproval(String billApproval) {
        this.billApproval = billApproval;
    }

    public List<TbWtCsmrInfoEntity> getFamilyConnection() {
        return familyConnection;
    }

    public void setFamilyConnection(List<TbWtCsmrInfoEntity> familyConnection) {
        this.familyConnection = familyConnection;
    }

    public Map<Long, WtMeterReadingDetDTO> getFamilyBill() {
        return familyBill;
    }

    public void setFamilyBill(Map<Long, WtMeterReadingDetDTO> familyBill) {
        this.familyBill = familyBill;
    }

    public List<Long> getCcnList() {
        return ccnList;
    }

    public void setCcnList(List<Long> ccnList) {
        this.ccnList = ccnList;
    }

    public List<TbWtCcnAq9ReadingDTO> getFamilyaq9Dto() {
        return familyaq9Dto;
    }

    public void setFamilyaq9Dto(List<TbWtCcnAq9ReadingDTO> familyaq9Dto) {
        this.familyaq9Dto = familyaq9Dto;
    }

    public Map<Long, TbWtCcnAq9ReadingDTO> getFamilyBillCalculated() {
        return familyBillCalculated;
    }

    public void setFamilyBillCalculated(Map<Long, TbWtCcnAq9ReadingDTO> familyBillCalculated) {
        this.familyBillCalculated = familyBillCalculated;
    }

    public String getTelescopicFamily() {
        return telescopicFamily;
    }

    public void setTelescopicFamily(String telescopicFamily) {
        this.telescopicFamily = telescopicFamily;
    }

    public TbWtCcnAq9ReadingDTO getAq9Dto() {
        return aq9Dto;
    }

    public void setAq9Dto(TbWtCcnAq9ReadingDTO aq9Dto) {
        this.aq9Dto = aq9Dto;
    }

    public Map<String, Map<String, Double>> getCrdrAmount() {
        return crdrAmount;
    }

    public void setCrdrAmount(Map<String, Map<String, Double>> crdrAmount) {
        this.crdrAmount = crdrAmount;
    }

    public TbBillMas getBill() {
        return bill;
    }

    public void setBill(TbBillMas bill) {
        this.bill = bill;
    }

    public boolean isGenDrCr() {
        return genDrCr;
    }

    public void setGenDrCr(boolean genDrCr) {
        this.genDrCr = genDrCr;
    }

    public boolean validateConsumption() {
        boolean result = true;
        for (TbWtCcnAq9ReadingDTO amendment : getFamilyaq9Dto()) {
            if(MainetConstants.FlagY.equals(amendment.getSelectedFlag())) {
            if (amendment.getBillNo().equals(getBillNo())
                    && (amendment.getAqNewConumption() == null || amendment.getAqNewConumption() < 0)) {
                addValidationError(getAppSession().getMessage("enter.bill.consumption") + getBillNo());
                result = false;
            } else if (amendment.getAqNewConumption() != null && amendment.getAqLastReading() == null) {
                addValidationError(getAppSession().getMessage("enter.bill.meterreading") + amendment.getBillNo());
                result = false;
            }
            if (amendment.getAqMstatId() == 0) {
                addValidationError(getAppSession().getMessage("water.exception.mrStatus"));
            }
            if (amendment.getAqGapId().equals("0")) {
                addValidationError(getAppSession().getMessage("water.exception.gapCode"));
            }
            String flag = MainetConstants.BLANK;
            WtMeterReadingDetDTO billMas = this.getFamilyBill().get(amendment.getCsIdn());
            if (amendment.getWaterCharges() != null && billMas.getWaterCharges()!=null) {
                flag = checkNSetFlag(amendment.getWaterCharges(), billMas.getWaterCharges());
            }
            if (amendment.getSewerageCharge() != null && billMas.getSewerageCharge()!=null) {
                flag = validateDrCrEffect(amendment.getSewerageCharge(), billMas.getSewerageCharge(),flag);
            }
            if (amendment.getMeterRent() != null && billMas.getMeterRent()!=null) {
                flag = validateDrCrEffect(amendment.getMeterRent(), billMas.getMeterRent(),flag);
            }
            if (amendment.getAdditionalCharge() != null && billMas.getAdditionalCharge()!=null) {
                flag = validateDrCrEffect(amendment.getAdditionalCharge(), billMas.getAdditionalCharge(),flag);
            }
            if (amendment.getSurcharge() != null && billMas.getSurcharge()!=null) {
                flag = validateDrCrEffect(amendment.getSurcharge(), billMas.getSurcharge(),flag);
            }
            if (hasValidationErrors()) {
                return false;
            }
        }}
        return result;
    }

    private String validateDrCrEffect(Double charge, Double oldCharge, String flag) {
        if (MainetConstants.BLANK.equals(flag)) {
            flag = checkNSetFlag(charge, oldCharge);
        } else {
            if (!MainetConstants.BLANK.equals(checkNSetFlag(charge, oldCharge)) && !flag.equals(checkNSetFlag(charge, oldCharge))) {
                addValidationError("Both DR - CR effect is not applicable for same bill");
            }
        }
        return flag;
    }

    private String checkNSetFlag(Double charge, Double oldCharge) {
        if (!charge.equals(oldCharge)) {
            if (charge > oldCharge) {
                return MainetConstants.AdjustmentType.POSITIVE;
            } else {
                return MainetConstants.AdjustmentType.NEGATIVE;
            }
        }
        return MainetConstants.BLANK;
    }

    public List<String> getParentCCnEditValid() {
        return parentCCnEditValid;
    }

    public void setParentCCnEditValid(List<String> parentCCnEditValid) {
        this.parentCCnEditValid = parentCCnEditValid;
    }

    public String getAmendmentSearchFlag() {
        return amendmentSearchFlag;
    }

    public void setAmendmentSearchFlag(String amendmentSearchFlag) {
        this.amendmentSearchFlag = amendmentSearchFlag;
    }

    public ObjectionDetailsDto getObjDto() {
        return objDto;
    }

    public void setObjDto(ObjectionDetailsDto objDto) {
        this.objDto = objDto;
    }

	public AbmDisputeDto getAbmDisputeDto() {
		return abmDisputeDto;
	}

	public void setAbmDisputeDto(AbmDisputeDto abmDisputeDto) {
		this.abmDisputeDto = abmDisputeDto;
	}

	public String getDisputeNo() {
		return disputeNo;
	}

	public void setDisputeNo(String disputeNo) {
		this.disputeNo = disputeNo;
	}

	public String getAmendmentReadOnlyFlag() {
		return amendmentReadOnlyFlag;
	}

	public void setAmendmentReadOnlyFlag(String amendmentReadOnlyFlag) {
		this.amendmentReadOnlyFlag = amendmentReadOnlyFlag;
	}

    public String getSurchargeDate() {
        return surchargeDate;
    }

    public void setSurchargeDate(String surchargeDate) {
        this.surchargeDate = surchargeDate;
    }

}
