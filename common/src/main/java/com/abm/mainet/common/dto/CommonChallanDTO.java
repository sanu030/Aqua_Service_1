package com.abm.mainet.common.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.map.annotate.JsonDeserialize;
import org.codehaus.jackson.map.annotate.JsonSerialize;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.TbBillMas;

@JsonAutoDetect
@JsonSerialize
@JsonDeserialize
public class CommonChallanDTO implements Serializable {

    private static final long serialVersionUID = 582860496426627080L;
    private String challanNo;

    private Long serviceId;

    private long oflPaymentMode;

    private Long applNo;

    private String ddNo;

    private Date ddDate;

    private String poNo;

    private Date poDate;

    private Long bankaAccId;

    private String isDeleted;

    private Long orgId;

    private Long userId;

    private int langId;

    private Date lmodDate;

    private String lgIpMac;

    private Long bmBankAccountId;                                                       // holds
    // Account
    // No

    private Long payModeIn;                                                                     // holds
    // Payment
    // Mode

    private String bmDrawOn;                                                                    // Banks IFSC Code

    private Long bmChqDDNo;                                                                     // hold
    // cheque
    // No

    private Date bmChqDDDate;                                                           // hold
    // cheque
    // date

    private String amountToPay;

    private Double amountToShow;

    private String hidebmChqDDNo;

    private String hidebmChqDDDate;

    private String recptPrefix;

    private Long deptId;

    private String faYearId;

    private String challanServiceType;

    private Date challanValidDate;

    private Map<Long, Double> feeIds = new HashMap<>(
            0);
    private Map<Long, Long> billDetIds = null;

    private Date finYearStartDate;

    private Date finYearEndDate;

    private String applicantAddress;

    private boolean documentUploaded;

    private List<String> bankData = new ArrayList<>(
            0);

    private String loiNo;

    private String mobileNumber;

    private String emailId;

    private String applicantName;

    private String offlinePaymentText;

    private String onlineOfflineCheck;

    private String posCheck;
    private Long cbBankId;                                                                      // holds Bank Id

    private String uniquePrimaryId;

    private String paymentCategory;
    private List<TbBillMas> billMasList;

    private List<Long> recptId = new ArrayList<>();

    private HashMap<String, String> recptIdAndNum = new HashMap<>();

    private Long taskId;

    private Long empType;

    private Long loggedLocId;
    private Long tdpPrefixId;

    private String narration; // used for manual receipt entry
    private String manualReceiptNo; // used for manual receipt entry

    private Date manualReeiptDate; // used for manual receipt entry
    private List<DocumentDetailsVO> documentList;// used for manual receipt entry-- upload receipt through mobile

    private String paymentStatus;

    private String objectionNumber;

    private boolean multipleReciptFlag;

    private Map<Long, Double> chargesMap = new HashMap<>();

    private Double charges;

    private Map<Long, Long> supplimentryBillIdMap = new HashMap<>();

    private Long micrCode;

    private List<CommonChallanPayModeDTO> multiModeList = new ArrayList<>();

    private Long recSeqResetSub;

    private String usageType;
    private String propNoConnNoEstateNoL;
    private String propNoConnNoEstateNoV;
    private String deptCode;
    private String serviceCode;
    private double demandLevelRebate;
    private String referenceNo;
    private Long cuCounterid; // Counter Id
    private double totalBillOutStanding;
    private double totalDemandAmnt;
    private Long binder;
    private Long folio;
    private String empName;
    private String locName;
    private String billType;// P-PriorTo2001 , A-After2001 , S-Supplementary Bill
    private String applicationType;// CCN ,IDN, CHALLAN
    private List<ReceivableDemandEntryDTO> supplementryBillList =new ArrayList<>();
    private Map<String, String> billDetails = new LinkedHashMap<>();// <bill number,bill date> for revenue receipt
    private Double rebateAmt; // rebate amount or exempted amount (for ex.abhay yojana amt)
    private CommonChallanPayModeDTO rebateMode;
    
    private String serviceName;
    
    private boolean reconcillation;
    private boolean sendSmsEmailFlag=false;
    
    private Long txnId;
    
    private String rmRcptno;
    
    private String txnDateTime;
    
    private String connectionNo;
    //Enhancement #143500
    private String onlBbps;
    
    //Enhancemet 85396
    private List<TbBillMas> regularBillIdList = new ArrayList<>();
    
    
	public List<TbBillMas> getRegularBillIdList() {
		return regularBillIdList;
	}

	public void setRegularBillIdList(List<TbBillMas> regularBillIdList) {
		this.regularBillIdList = regularBillIdList;
	}

	
    public Long getEmpType() {
        return empType;
    }

    public void setEmpType(Long empType) {
        this.empType = empType;
    }

    public String getChallanNo() {
        return challanNo;
    }

    public void setChallanNo(final String challanNo) {
        this.challanNo = challanNo;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    public long getOflPaymentMode() {
        return oflPaymentMode;
    }

    public void setOflPaymentMode(final long oflPaymentMode) {
        this.oflPaymentMode = oflPaymentMode;
    }

    public Long getApplNo() {
        return applNo;
    }

    public void setApplNo(final Long applNo) {
        this.applNo = applNo;
    }

    public String getDdNo() {
        return ddNo;
    }

    public void setDdNo(final String ddNo) {
        this.ddNo = ddNo;
    }

    public Date getDdDate() {
        return ddDate;
    }

    public void setDdDate(final Date ddDate) {
        this.ddDate = ddDate;
    }

    public String getPoNo() {
        return poNo;
    }

    public void setPoNo(final String poNo) {
        this.poNo = poNo;
    }

    public Date getPoDate() {
        return poDate;
    }

    public void setPoDate(final Date poDate) {
        this.poDate = poDate;
    }

    public Long getBankaAccId() {
        return bankaAccId;
    }

    public void setBankaAccId(final Long bankaAccId) {
        this.bankaAccId = bankaAccId;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(final String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public int getLangId() {
        return langId;
    }

    public void setLangId(final int langId) {
        this.langId = langId;
    }

    public Date getLmodDate() {
        return lmodDate;
    }

    public void setLmodDate(final Date lmodDate) {
        this.lmodDate = lmodDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public void setLgIpMac(final String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(final String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(final String emailId) {
        this.emailId = emailId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(final String applicantName) {
        this.applicantName = applicantName;
    }

    public String getOfflinePaymentText() {
        return offlinePaymentText;
    }

    public void setOfflinePaymentText(
            final String offlinePaymentText) {
        this.offlinePaymentText = offlinePaymentText;
    }

    public String getOnlineOfflineCheck() {
        return onlineOfflineCheck;
    }

    public void setOnlineOfflineCheck(
            final String onlineOfflineCheck) {
        this.onlineOfflineCheck = onlineOfflineCheck;
    }

    public Long getCbBankId() {
        return cbBankId;
    }

    public void setCbBankId(final Long cbBankId) {
        this.cbBankId = cbBankId;
    }

    public Long getBmBankAccountId() {
        return bmBankAccountId;
    }

    public void setBmBankAccountId(final Long bmBankAccountId) {
        this.bmBankAccountId = bmBankAccountId;
    }

    public Long getPayModeIn() {
        return payModeIn;
    }

    public void setPayModeIn(final Long payModeIn) {
        this.payModeIn = payModeIn;
    }

    public String getBmDrawOn() {
        return bmDrawOn;
    }

    public void setBmDrawOn(final String bmDrawOn) {
        this.bmDrawOn = bmDrawOn;
    }

    public Long getBmChqDDNo() {
        return bmChqDDNo;
    }

    public void setBmChqDDNo(final Long bmChqDDNo) {
        this.bmChqDDNo = bmChqDDNo;
    }

    public Date getBmChqDDDate() {
        return bmChqDDDate;
    }

    public void setBmChqDDDate(final Date bmChqDDDate) {
        this.bmChqDDDate = bmChqDDDate;
    }

    public String getAmountToPay() {
        return amountToPay;
    }

    public void setAmountToPay(final String amountToPay) {
        this.amountToPay = amountToPay;
    }

    public String getHidebmChqDDNo() {
        return hidebmChqDDNo;
    }

    public void setHidebmChqDDNo(final String hidebmChqDDNo) {
        this.hidebmChqDDNo = hidebmChqDDNo;
    }

    public String getHidebmChqDDDate() {
        return hidebmChqDDDate;
    }

    public void setHidebmChqDDDate(final String hidebmChqDDDate) {
        this.hidebmChqDDDate = hidebmChqDDDate;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    public String getChallanServiceType() {
        return challanServiceType;
    }

    public void setChallanServiceType(
            final String challanServiceType) {
        this.challanServiceType = challanServiceType;
    }

    public Date getChallanValidDate() {
        return challanValidDate;
    }

    public void setChallanValidDate(final Date challanValidDate) {
        this.challanValidDate = challanValidDate;
    }

    public Map<Long, Double> getFeeIds() {
        return feeIds;
    }

    public void setFeeIds(final Map<Long, Double> feeIds) {
        this.feeIds = feeIds;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(final Long userId) {
        this.userId = userId;
    }

    public String getFaYearId() {
        return faYearId;
    }

    public void setFaYearId(final String faYearId) {
        this.faYearId = faYearId;
    }

    public Date getFinYearStartDate() {
        return finYearStartDate;
    }

    public void setFinYearStartDate(final Date finYearStartDate) {
        this.finYearStartDate = finYearStartDate;
    }

    public Date getFinYearEndDate() {
        return finYearEndDate;
    }

    public void setFinYearEndDate(final Date finYearEndDate) {
        this.finYearEndDate = finYearEndDate;
    }

    public String getApplicantAddress() {
        return applicantAddress;
    }

    public void setApplicantAddress(final String applicantAddress) {
        this.applicantAddress = applicantAddress;
    }

    public boolean isDocumentUploaded() {
        return documentUploaded;
    }

    public void setDocumentUploaded(final boolean documentUploaded) {
        this.documentUploaded = documentUploaded;
    }

    public List<String> getBankData() {
        return bankData;
    }

    public void setBankData(final List<String> bankData) {
        this.bankData = bankData;
    }

    public String getLoiNo() {
        return loiNo;
    }

    public void setLoiNo(final String loiNo) {
        this.loiNo = loiNo;
    }

    public Double getAmountToShow() {
        return amountToShow;
    }

    public void setAmountToShow(final Double amountToShow) {
        this.amountToShow = amountToShow;
    }

    public Map<Long, Long> getBillDetIds() {
        return billDetIds;
    }

    public void setBillDetIds(final Map<Long, Long> billDetIds) {
        this.billDetIds = billDetIds;
    }

    public String getUniquePrimaryId() {
        return uniquePrimaryId;
    }

    public void setUniquePrimaryId(final String uniquePrimaryId) {
        this.uniquePrimaryId = uniquePrimaryId;
    }

    public String getPaymentCategory() {
        return paymentCategory;
    }

    public void setPaymentCategory(final String paymentCategory) {
        this.paymentCategory = paymentCategory;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getLoggedLocId() {
        return loggedLocId;
    }

    public void setLoggedLocId(Long loggedLocId) {
        this.loggedLocId = loggedLocId;
    }

    public Long getTdpPrefixId() {
        return tdpPrefixId;
    }

    public void setTdpPrefixId(Long tdpPrefixId) {
        this.tdpPrefixId = tdpPrefixId;
    }

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public String getManualReceiptNo() {
        return manualReceiptNo;
    }

    public void setManualReceiptNo(String manualReceiptNo) {
        this.manualReceiptNo = manualReceiptNo;
    }

    public Date getManualReeiptDate() {
        return manualReeiptDate;
    }

    public void setManualReeiptDate(Date manualReeiptDate) {
        this.manualReeiptDate = manualReeiptDate;
    }

    public List<DocumentDetailsVO> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(List<DocumentDetailsVO> documentList) {
        this.documentList = documentList;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getObjectionNumber() {
        return objectionNumber;
    }

    public void setObjectionNumber(String objectionNumber) {
        this.objectionNumber = objectionNumber;
    }

    public Map<Long, Double> getChargesMap() {
        return chargesMap;
    }

    public void setChargesMap(Map<Long, Double> chargesMap) {
        this.chargesMap = chargesMap;
    }

    public Double getCharges() {
        return charges;
    }

    public void setCharges(Double charges) {
        this.charges = charges;
    }

    public List<TbBillMas> getBillMasList() {
        return billMasList;
    }

    public void setBillMasList(List<TbBillMas> billMasList) {
        this.billMasList = billMasList;
    }

    public Map<Long, Long> getSupplimentryBillIdMap() {
        return supplimentryBillIdMap;
    }

    public void setSupplimentryBillIdMap(Map<Long, Long> supplimentryBillIdMap) {
        this.supplimentryBillIdMap = supplimentryBillIdMap;
    }

    public String getPosCheck() {
        return posCheck;
    }

    public void setPosCheck(String posCheck) {
        this.posCheck = posCheck;
    }

    public Long getMicrCode() {
        return micrCode;
    }

    public void setMicrCode(Long micrCode) {
        this.micrCode = micrCode;
    }

    public List<Long> getRecptId() {
        return recptId;
    }

    public void setRecptId(List<Long> recptId) {
        this.recptId = recptId;
    }

    public boolean isMultipleReciptFlag() {
        return multipleReciptFlag;
    }

    public void setMultipleReciptFlag(boolean multipleReciptFlag) {
        this.multipleReciptFlag = multipleReciptFlag;
    }

  
    
    public HashMap<String, String> getRecptIdAndNum() {
        return recptIdAndNum;
    }

	public void setRecptIdAndNum(HashMap<String, String> recptIdAndNum) {
        this.recptIdAndNum = recptIdAndNum;
    }

    public Long getRecSeqResetSub() {
        return recSeqResetSub;
    }

    public void setRecSeqResetSub(Long recSeqResetSub) {
        this.recSeqResetSub = recSeqResetSub;
    }

    public String getRecptPrefix() {
        return recptPrefix;
    }

    public void setRecptPrefix(String recptPrefix) {
        this.recptPrefix = recptPrefix;
    }

    public List<CommonChallanPayModeDTO> getMultiModeList() {
        return multiModeList;
    }

    public void setMultiModeList(List<CommonChallanPayModeDTO> multiModeList) {
        this.multiModeList = multiModeList;
    }

	public String getUsageType() {
		return usageType;
	}

	public void setUsageType(String usageType) {
		this.usageType = usageType;
	}

	public String getPropNoConnNoEstateNoL() {
		return propNoConnNoEstateNoL;
	}

	public void setPropNoConnNoEstateNoL(String propNoConnNoEstateNoL) {
		this.propNoConnNoEstateNoL = propNoConnNoEstateNoL;
	}

	public String getPropNoConnNoEstateNoV() {
		return propNoConnNoEstateNoV;
	}

	public void setPropNoConnNoEstateNoV(String propNoConnNoEstateNoV) {
		this.propNoConnNoEstateNoV = propNoConnNoEstateNoV;
	}

	public String getDeptCode() {
		return deptCode;
	}

	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public double getDemandLevelRebate() {
		return demandLevelRebate;
	}

	public void setDemandLevelRebate(double demandLevelRebate) {
		this.demandLevelRebate = demandLevelRebate;
	}

	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public Map<String, String> getBillDetails() {
		return billDetails;
	}

	public void setBillDetails(Map<String, String> billDetails) {
		this.billDetails = billDetails;
	}

	public Long getCuCounterid() {
	    return cuCounterid;
	}

	public void setCuCounterid(Long cuCounterid) {
	    this.cuCounterid = cuCounterid;
	}

	public double getTotalBillOutStanding() {
		return totalBillOutStanding;
	}

	public void setTotalBillOutStanding(double totalBillOutStanding) {
		this.totalBillOutStanding = totalBillOutStanding;
	}

	public Long getBinder() {
		return binder;
	}

	public void setBinder(Long binder) {
		this.binder = binder;
	}

	public Long getFolio() {
		return folio;
	}

	public void setFolio(Long folio) {
		this.folio = folio;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getLocName() {
		return locName;
	}

	public void setLocName(String locName) {
		this.locName = locName;
	}

	public List<ReceivableDemandEntryDTO> getSupplementryBillList() {
		return supplementryBillList;
	}

	public void setSupplementryBillList(List<ReceivableDemandEntryDTO> supplementryBillList) {
		this.supplementryBillList = supplementryBillList;
	}

	public double getTotalDemandAmnt() {
		return totalDemandAmnt;
	}

	public void setTotalDemandAmnt(double totalDemandAmnt) {
		this.totalDemandAmnt = totalDemandAmnt;
	}

	public String getBillType() {
		return billType;
	}

	public void setBillType(String billType) {
		this.billType = billType;
	}

	public Double getRebateAmt() {
		return rebateAmt;
	}

	public void setRebateAmt(Double rebateAmt) {
		this.rebateAmt = rebateAmt;
	}

	public CommonChallanPayModeDTO getRebateMode() {
		return rebateMode;
	}

	public void setRebateMode(CommonChallanPayModeDTO rebateMode) {
		this.rebateMode = rebateMode;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public boolean isReconcillation() {
		return reconcillation;
	}

	public void setReconcillation(boolean reconcillation) {
		this.reconcillation = reconcillation;
	}

	public boolean isSendSmsEmailFlag() {
		return sendSmsEmailFlag;
	}

	public void setSendSmsEmailFlag(boolean sendSmsEmailFlag) {
		this.sendSmsEmailFlag = sendSmsEmailFlag;
	}

	public String getApplicationType() {
		return applicationType;
	}

	public void setApplicationType(String applicationType) {
		this.applicationType = applicationType;
	}

	public Long getTxnId() {
		return txnId;
	}

	public void setTxnId(Long txnId) {
		this.txnId = txnId;
	}

	public String getRmRcptno() {
		return rmRcptno;
	}

	public void setRmRcptno(String rmRcptno) {
		this.rmRcptno = rmRcptno;
	}

	

	public String getTxnDateTime() {
		return txnDateTime;
	}

	public void setTxnDateTime(String txnDateTime) {
		this.txnDateTime = txnDateTime;
	}

	public String getConnectionNo() {
		return connectionNo;
	}

	public void setConnectionNo(String connectionNo) {
		this.connectionNo = connectionNo;
	}

	public String getOnlBbps() {
		return onlBbps;
	}

	public void setOnlBbps(String onlBbps) {
		this.onlBbps = onlBbps;
	}
	
	

}
