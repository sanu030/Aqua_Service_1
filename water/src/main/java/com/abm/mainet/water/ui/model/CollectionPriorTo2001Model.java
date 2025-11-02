package com.abm.mainet.water.ui.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections4.ListUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.service.BillMasterService;

@Primary @Component
@Scope("session")
public class CollectionPriorTo2001Model extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = -5377899103565959816L;

    @Autowired
    BillMasterService billMasterService;

    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;
    
    @Autowired
    private IReceivableDemandEntryService iReceivableDemandEntryService;

    private String ccnNumber;
    private CommonChallanDTO offlineDTO = new CommonChallanDTO();
    private Double totalPaidAmount;
    private Long csIdn;
    private String csCcnName;
    private List<TbWtPriorbillDTO> billMas = new ArrayList<>();
    private String hideFlag;
    private Double payingAmount;
    private Double fullPayment;
    private Double excessAmount;
    private Double sum;
    private String tranFailure;
    private String recptNo;
    private HashMap<String, String> recptIdAndNum = new HashMap<>();

    public boolean getBillPaymentData() {
        Object[] ccnName = billMasterService.getOldCcnNameByCcnNum(getCcnNumber());

        if (ccnName.length > 0) {
            Object[] ccnDetails = (Object[]) ccnName[0];
            if (ccnDetails[0] != null) {
                setCsCcnName(ccnDetails[0].toString());
            }
            if (ccnDetails[1] != null) {
                setCsIdn(Long.valueOf(ccnDetails[1].toString()));
            }
        } else {
            Object[] getCcnDetails = billMasterService.getCsmrInfoByCcnNum(getCcnNumber());
            if (getCcnDetails.length > 0) {
                Object[] ccnDetails = (Object[]) getCcnDetails[0];

                if (ccnDetails[1] != null) {
                    setCsCcnName(ccnDetails[1].toString());
                }
                if (ccnDetails[0] != null) {
                    setCsIdn(Long.valueOf(ccnDetails[0].toString()));
                }

            } else {
                addValidationError(getAppSession().getMessage("wwater.Norecord"));
            }
        }
        if(getCsIdn()!=null) {
        	  //Check whether supplementary bill of dishonor charges is not pending 
        	List<String> suppBillIds=iReceivableDemandEntryService.getPendingSuppBillNoByRefNumAndRefFlag(getCsIdn().toString(),
        			UserSession.getCurrent().getOrganisation().getOrgid(),MainetConstants.FlagD);
            if(suppBillIds!=null && !suppBillIds.isEmpty()) {
            	 addValidationError(getAppSession()
	                     .getMessage(getAppSession()
	                             .getMessage("water.bill.pay.dishonorchFirst")));
            }
        }
        if (hasValidationErrors()) {
            return false;
        }
        List<TbWtPriorbillDTO> billResultList = billMasterService.getOldBillsByCcnNumber(getCcnNumber(), getCsCcnName());
        if (billResultList.size() > 0) {
            Double total = billResultList.stream().filter(bill -> bill.getTotalOutstandingAmount() != null)
                    .mapToDouble(bill -> bill.getTotalOutstandingAmount()).sum();
            this.setSum(total);
            this.setBillMas(billResultList);

        } else {
            addValidationError(getAppSession().getMessage("water.priorto2001"));
        }
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    @Override
    public boolean saveForm() {

        if (getPayingAmount() != null && getPayingAmount() > getSum()) {
            addValidationError("Entered amount should not be greater than total outstanding");
        }
        if(getPayingAmount() != null && (getPayingAmount()>getTotalPaidAmount())){
       	 addValidationError("Please check the bills to match the total and payble amount.");
       }
       
        final CommonChallanDTO offline = getOfflineDTO();
        // Adding validation for collection type to be selected
        if (offline.getOnlineOfflineCheck() == null || offline.getOnlineOfflineCheck().isEmpty()) {
            addValidationError(getAppSession().getMessage("water.billColType"));
        }

        if (hasValidationErrors()) {
            return false;
        }
        // Adding validation for collection Mode to be selected

        if (hasValidationErrors()) {
            return false;
        }
        UserSession session= UserSession.getCurrent();
        Long empId = session.getEmployee().getEmpId();
        Long orgId = session.getOrganisation().getOrgid();
        Long locId = session.getLoggedLocId();
        offline.setOrgId(orgId);
        offline.setLgIpMac(session.getEmployee().getEmppiservername());
        offline.setApplicantName(getCsCcnName());
        offline.setLocName(session.getEmployee().getTbLocationMas().getLocNameEng());
        offline.setEmpName(session.getEmployee().getEmploginname());
        offline.setTotalDemandAmnt(getTotalPaidAmount());
        offline.setCuCounterid(session.getEmployee().getCounterId());// Setting CounterId
        offline.setBillType(MainetConstants.Water.BillType.PRIOR_TO_2001);
        //Filter Selected Bills
        List<TbWtPriorbillDTO> filterSelectedBillDTO = getBillMas().stream()
                .filter(receiptPosting -> MainetConstants.FlagY.equals(receiptPosting.getCheckFlag()))
                .collect(Collectors.toList());
          List<List<TbWtPriorbillDTO>> updatedBillList = ListUtils.partition(filterSelectedBillDTO, 6);          
           billMasterService.saveOldBillAndReceipt(updatedBillList, getPayingAmount(),  empId,orgId,locId, getCsIdn(),offline);
         this.setRecptIdAndNum(offline.getRecptIdAndNum());
		  this.setSuccessMessage("Bill Payment Is Done Successfully.");
		 
        return true;
    }

                    

    public void redirectToPayDetails(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) {

        payURequestDTO.setUdf3("AdminHome.html");
        // payURequestDTO.setUdf5(MainetConstants.NewWaterServiceConstants.WNC);
        if (getPayingAmount() != null) {
            payURequestDTO.setDueAmt(new BigDecimal(getPayingAmount()));
        }
        payURequestDTO.setApplicationId(getCcnNumber());
        /*
         * payURequestDTO.setEmail(emp.getEmailId()); payURequestDTO.setMobNo(emp.getMobileNo()); if (emp.getApplicantFirstName()
         * != null) { String name = emp.getApplicantFirstName().trim() + MainetConstants.WHITE_SPACE +
         * (emp.getApplicantMiddleName() != null ? emp.getApplicantMiddleName().trim() : MainetConstants.BLANK) +
         * MainetConstants.WHITE_SPACE + emp.getApplicantLastName().trim(); payURequestDTO.setApplicantName(name.trim()); } else {
         */
        payURequestDTO.setApplicantName(this.getCsCcnName());
        /* } */

    }

    public List<TbWtPriorbillDTO> getBillMas() {
        return billMas;
    }

    public void setBillMas(List<TbWtPriorbillDTO> billMas) {
        this.billMas = billMas;
    }

    public String getCcnNumber() {
        return ccnNumber;
    }

    public void setCcnNumber(String ccnNumber) {
        this.ccnNumber = ccnNumber;
    }

    public Double getTotalPaidAmount() {
        return totalPaidAmount;
    }

    public void setTotalPaidAmount(Double totalPaidAmount) {
        this.totalPaidAmount = totalPaidAmount;
    }

    public CommonChallanDTO getOfflineDTO() {
        return offlineDTO;
    }

    public void setOfflineDTO(CommonChallanDTO offlineDTO) {
        this.offlineDTO = offlineDTO;
    }

    public Long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(Long csIdn) {
        this.csIdn = csIdn;
    }

    public String getCsCcnName() {
        return csCcnName;
    }

    public void setCsCcnName(String csCcnName) {
        this.csCcnName = csCcnName;
    }

    public String getHideFlag() {
        return hideFlag;
    }

    public void setHideFlag(String hideFlag) {
        this.hideFlag = hideFlag;
    }

    public Double getPayingAmount() {
        return payingAmount;
    }

    public void setPayingAmount(Double payingAmount) {
        this.payingAmount = payingAmount;
    }

    public Double getFullPayment() {
        return fullPayment;
    }

    public void setFullPayment(Double fullPayment) {
        this.fullPayment = fullPayment;
    }

    public Double getExcessAmount() {
        return excessAmount;
    }

    public void setExcessAmount(Double excessAmount) {
        this.excessAmount = excessAmount;
    }

    public Double getSum() {
        return sum;
    }

    public void setSum(Double sum) {
        this.sum = sum;
    }

    public String getTranFailure() {
        return tranFailure;
    }

    public void setTranFailure(String tranFailure) {
        this.tranFailure = tranFailure;
    }

    public String getRecptNo() {
        return recptNo;
    }

    public void setRecptNo(String recptNo) {
        this.recptNo = recptNo;
    }

	public HashMap<String, String> getRecptIdAndNum() {
        return recptIdAndNum;
    }

	public void setRecptIdAndNum(HashMap<String, String> recptIdAndNum) {
        this.recptIdAndNum = recptIdAndNum;
    }

}
