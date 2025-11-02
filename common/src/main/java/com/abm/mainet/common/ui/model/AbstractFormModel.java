package com.abm.mainet.common.ui.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.service.PushToPayService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.ChargeDetailDTO;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.service.PaymentService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;

public abstract class AbstractFormModel extends AbstractModel {

    private static final long serialVersionUID = -7620050348809883460L;

    @Autowired
    PaymentService paymentService;

    @Autowired
    CommonService commonService;

    @Autowired
	private PushToPayService iPushToPayService;
    
    private Employee agencyApplicantDetail = new Employee();

    private String agencyApplicantDetailViewMode;
    private String ownerName;
    private String prFlatNo;
    private String prPropertyNo;
    private String waterConnNO;
    private String serviceFlag;
    private Long serviceId;
    private String serviceName;
    private String encrptAmount;
    private String chargesAmount;
    private Double saveamountValue;
    private long saveNoofCopies;
    private int rowCount = 0;
    private String processStatus;
    private String requestParam;
    private String pgUrl;
    private String tranFailure;
    private CommonChallanDTO offlineDTO = new CommonChallanDTO();
    private WorkflowTaskAction workflowActionDto = new WorkflowTaskAction();
    private Set<LookUp> workflowEventEmpList = new HashSet<>();
    private Map<String, String> checkActMap = new HashMap<>();
    private List<DocumentDetailsVO> commonFileAttachment = new ArrayList<>();

    private ChallanReceiptPrintDTO receiptDTO = null;

    /*-----------   New Added for checklist and charges----*/

    private List<ChargeDetailDTO> chargesInfo;
    private String customViewName;

    public void initializeApplicantDetail() {

    }

    public boolean saveForm() {
        return false;
    }

    public void initializeAgencyApplicantDetail() {

        final String loggedIn = getLoggedInUserType();
        if (((loggedIn != null) && loggedIn.equals(PrefixConstants.NEC.CITIZEN))
                || loggedIn.equals(PrefixConstants.NEC.ADVERTISE)) {

            getAgencyApplicantDetail().setCpdTtlId(UserSession.getCurrent().getEmployee().getCpdTtlId());
            getAgencyApplicantDetail().setEmpname(UserSession.getCurrent().getEmployee().getEmpname());
            getAgencyApplicantDetail().setEmpmname(UserSession.getCurrent().getEmployee().getEmpmname());
            getAgencyApplicantDetail().setEmplname(UserSession.getCurrent().getEmployee().getEmplname());
            getAgencyApplicantDetail().setEmpmobno(UserSession.getCurrent().getEmployee().getEmpmobno());
            getAgencyApplicantDetail().setEmpemail(UserSession.getCurrent().getEmployee().getEmpemail());
        }

    }

    @SuppressWarnings("unchecked")
    public boolean processPayUTransactionOnApplicationSubmit(final HttpServletRequest httpServletRequest,
            PaymentRequestDTO paymentRequestDTO) throws FrameworkException, InterruptedException {
    	if(valid(httpServletRequest)) {
        paymentRequestDTO.setUdf2(String.valueOf(paymentRequestDTO.getApplicationId()));
        paymentRequestDTO.setUdf1(String.valueOf(paymentRequestDTO.getServiceId()));
        paymentRequestDTO.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        final String url = httpServletRequest.getRequestURL().toString();
        paymentRequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL);
        paymentRequestDTO.setCancelUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL);
        paymentRequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_PAYU);
        paymentRequestDTO.setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
        paymentRequestDTO.setChallanServiceType(getOfflineDTO().getChallanServiceType());
        // paymentRequestDTO.setProduction("xx");
        paymentRequestDTO.setFeeIds(getOfflineDTO().getFeeIds().toString());

        if (paymentRequestDTO.getDueAmt() != null) {
            paymentRequestDTO.setValidateAmount(paymentRequestDTO.getDueAmt());
        } else {
            paymentRequestDTO.setValidateAmount(BigDecimal.ZERO);
        }
        if (getOfflineDTO().isDocumentUploaded()) {
            paymentRequestDTO.setDocumentUploaded("Y");
        } else {
            paymentRequestDTO.setDocumentUploaded("N");
        }

        paymentService.proceesTransactionOnApplication(httpServletRequest, paymentRequestDTO);
        paymentRequestDTO = iPushToPayService.callPushToPayAPIForPineLab(paymentRequestDTO);
    	}
        return true;

    }

    @SuppressWarnings("unused")
    public void getPgBankList(PaymentRequestDTO paymentRequestDTO) {
        Long ordId = UserSession.getCurrent().getOrganisation().getOrgid();
        PaymentRequestDTO getPgBank = commonService.getPgBankList(MainetConstants.BANK_MASTER.SBI, ordId);
        Long amount = 0l;

        if (paymentRequestDTO.getDueAmt().doubleValue() >= 0d) {
            Double mulAmount = paymentRequestDTO.getDueAmt().doubleValue() * 100;
            amount = mulAmount.longValue();
        }
        // These Variables has to remove from this model later
        this.setRequestParam(getPgBank.getTxnTypeId() + MainetConstants.operator.COMMA + getPgBank.getTxnModeId()
                + MainetConstants.operator.COMMA + paymentRequestDTO.getTxnid() + MainetConstants.operator.COMMA + amount);
        this.setPgUrl(getPgBank.getPgUrl());
    }

    public void castPosResponseAfterPayment(String posResponse, String posRequest) {
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Object[] splitRequestUrl = posRequest.split(MainetConstants.operator.COMMA);

        paymentService.castPosResponseAfterPayment(posResponse, Long.valueOf(splitRequestUrl[2].toString()), posRequest, orgId);

    }

    public void redirectToPayDetails(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) {

    }

    public Employee getAgencyApplicantDetail() {
        return agencyApplicantDetail;
    }

    public void setAgencyApplicantDetail(final Employee agencyApplicantDetail) {
        this.agencyApplicantDetail = agencyApplicantDetail;
    }

    public String getAgencyApplicantDetailViewMode() {
        return agencyApplicantDetailViewMode;
    }

    public void setAgencyApplicantDetailViewMode(
            final String agencyApplicantDetailViewMode) {
        this.agencyApplicantDetailViewMode = agencyApplicantDetailViewMode;
    }

    /**
     * @return the saveamountValue
     */
    public Double getSaveamountValue() {
        return saveamountValue;
    }

    /**
     * @param saveamountValue the saveamountValue to set
     */
    public void setSaveamountValue(final Double saveamountValue) {
        this.saveamountValue = saveamountValue;
    }

    /**
     * @return the saveNoofCopies
     */
    public long getSaveNoofCopies() {
        return saveNoofCopies;
    }

    /**
     * @param saveNoofCopies the saveNoofCopies to set
     */
    public void setSaveNoofCopies(final long saveNoofCopies) {
        this.saveNoofCopies = saveNoofCopies;
    }

    public <T extends Object> void loadQualifire(final Class<T> classz) {

        final String className = classz.getSimpleName();

        getBeanNameGeneratedFromClassName(className);

    }

    private String getBeanNameGeneratedFromClassName(final String className) {
        final String init = className.charAt(0) + MainetConstants.BLANK;

        return className.replaceFirst(className.charAt(0) + MainetConstants.BLANK, init.toLowerCase());
    }

    /*
     * public void redirectToPayDetails(final HttpServletRequest httpServletRequest, final PayURequestDTO payURequestDTO) { }
     */

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(final String ownerName) {
        this.ownerName = ownerName;
    }

    /**
     * @return the serviceName
     */
    public String getServiceName() {
        return serviceName;
    }

    /**
     * @param serviceName the serviceName to set
     */
    public void setServiceName(final String serviceName) {
        this.serviceName = serviceName;
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public void editForm(final long rowId) {
    }

    public String getPrFlatNo() {
        return prFlatNo;
    }

    public void setPrFlatNo(final String prFlatNo) {
        this.prFlatNo = prFlatNo;
    }

    public String getWaterConnNO() {
        return waterConnNO;
    }

    public void setWaterConnNO(final String waterConnNO) {
        this.waterConnNO = waterConnNO;
    }

    public String getPrPropertyNo() {
        return prPropertyNo;
    }

    public void setPrPropertyNo(final String prPropertyNo) {
        this.prPropertyNo = prPropertyNo;
    }

    public String getServiceFlag() {
        return serviceFlag;
    }

    public void setServiceFlag(final String serviceFlag) {
        this.serviceFlag = serviceFlag;
    }

    public int getRowCount() {
        return rowCount;
    }

    public void setRowCount(final int rowCount) {
        this.rowCount = rowCount;
    }

    /**
     * @return the encrptAmount
     */
    public String getEncrptAmount() {
        return encrptAmount;
    }

    /**
     * @param encrptAmount the encrptAmount to set
     */
    public void setEncrptAmount(final String encrptAmount) {
        this.encrptAmount = encrptAmount;
    }

    public String getChargesAmount() {
        return chargesAmount;
    }

    public void setChargesAmount(final String chargesAmount) {
        this.chargesAmount = chargesAmount;
    }

    public CommonChallanDTO getOfflineDTO() {
        return offlineDTO;
    }

    public void setOfflineDTO(final CommonChallanDTO offlineDTO) {
        this.offlineDTO = offlineDTO;
    }

    public boolean getOfflinePay() {
        if ((getOfflineDTO().getOnlineOfflineCheck() != null)
                && getOfflineDTO().getOnlineOfflineCheck().equalsIgnoreCase(MainetConstants.MENU.N)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean getBank() {
        if (getOfflineDTO().getOflPaymentMode() != 0) {
            processStatus = getNonHierarchicalLookUpObject(getOfflineDTO().getOflPaymentMode()).getLookUpCode();
            if (processStatus.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PCB_MODE)) {
                return true;
            }
        }
        return false;
    }

    public boolean getUlb() {
        if (getOfflineDTO().getOflPaymentMode() != 0) {
            processStatus = getNonHierarchicalLookUpObject(getOfflineDTO().getOflPaymentMode()).getLookUpCode();
            if (processStatus.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PCU_MODE)) {
                return true;
            }
        }
        return false;
    }

    public boolean getDd() {
        if (getOfflineDTO().getOflPaymentMode() != 0) {
            processStatus = getNonHierarchicalLookUpObject(getOfflineDTO().getOflPaymentMode()).getLookUpCode();
            if (processStatus.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PDD_MODE)) {
                return true;
            }
        }
        return false;
    }

    public boolean getPostal() {
        if (getOfflineDTO().getOflPaymentMode() != 0) {
            processStatus = getNonHierarchicalLookUpObject(getOfflineDTO().getOflPaymentMode()).getLookUpCode();
            if (processStatus.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PPO_MODE)) {
                return true;
            }
        }
        return false;
    }

    public String getProcessStatus() {
        return processStatus;
    }

    public void setProcessStatus(final String processStatus) {
        this.processStatus = processStatus;
    }

    public List<ChargeDetailDTO> getChargesInfo() {
        return chargesInfo;
    }

    public void setChargesInfo(final List<ChargeDetailDTO> chargesInfo) {
        this.chargesInfo = chargesInfo;
    }

    public String getCustomViewName() {
        return customViewName;
    }

    public void setCustomViewName(final String customViewName) {
        this.customViewName = customViewName;
    }

    public ChallanReceiptPrintDTO getReceiptDTO() {
        return receiptDTO;
    }

    public void setReceiptDTO(final ChallanReceiptPrintDTO receiptDTO) {
        this.receiptDTO = receiptDTO;
    }

    public WorkflowTaskAction getWorkflowActionDto() {
        return workflowActionDto;
    }

    public void setWorkflowActionDto(WorkflowTaskAction workflowActionDto) {
        this.workflowActionDto = workflowActionDto;
    }

    public Set<LookUp> getWorkflowEventEmpList() {
        return workflowEventEmpList;
    }

    public void setWorkflowEventEmpList(Set<LookUp> workflowEventEmpList) {
        this.workflowEventEmpList = workflowEventEmpList;
    }

    public Map<String, String> getCheckActMap() {
        return checkActMap;
    }

    public void setCheckActMap(Map<String, String> checkActMap) {
        this.checkActMap = checkActMap;
    }

    public List<DocumentDetailsVO> getCommonFileAttachment() {
        return commonFileAttachment;
    }

    public void setCommonFileAttachment(List<DocumentDetailsVO> commonFileAttachment) {
        this.commonFileAttachment = commonFileAttachment;
    }

    public String getRequestParam() {
        return requestParam;
    }

    public void setRequestParam(String requestParam) {
        this.requestParam = requestParam;
    }

    public String getPgUrl() {
        return pgUrl;
    }

    public void setPgUrl(String pgUrl) {
        this.pgUrl = pgUrl;
    }

    public String getTranFailure() {
        return tranFailure;
    }

    public void setTranFailure(String tranFailure) {
        this.tranFailure = tranFailure;
    }
    
    public boolean valid(HttpServletRequest request) {
    	return true;
    }

}
