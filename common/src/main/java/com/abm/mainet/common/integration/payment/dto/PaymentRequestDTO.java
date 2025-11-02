/**
 *
 */
package com.abm.mainet.common.integration.payment.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.abm.mainet.common.dto.CommonChallanDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * @author Rajendra.Bhujbal
 *
 */

/**
 * @author kemburu.jagadeesh
 *
 */
@JsonIgnoreProperties
public class PaymentRequestDTO implements Serializable {

    private static final long serialVersionUID = 3900381921060186290L;

    /* set serviceId */
    private Long serviceId;

    /* set applciationId */
    private String applicationId;

    private String serNoLabal;

    /* set ownerName */
    private String applicantName;

    /* set dueAmt */
    private java.math.BigDecimal dueAmt;

    /* set mobNo */
    private String mobNo;

    /* set email */
    private String email;

    /* set serviceId */
    private String udf1;

    /* set applicationId */
    private String udf2;

    /* set Custom parameter */
    private String udf3;

    /* set Custom parameter */
    private String udf4;

    /* set service ShortName */
    private String udf5;

    /* set OrgId */
    private String udf6;

    /* set UserId */
    private String udf7;

    /* set Custom parameter */
    private String udf8;

    /* set Custom parameter */
    private String udf9;//Using UDF9 field for Mobile Transaction Flag

    /* set Custom parameter */
    private String udf10;

    private List<String> errors;

    private String finalAmount;

    private java.math.BigDecimal validateAmount;

    private Date txnDate;

    private String key;

    private Long txnid;

    private String salt;

    private Long bankId;

    private String pg;

    private String hash;

    private String controlUrl;

    private String pgUrl;

    private String successUrl;

    private String failUrl;

    private String cancelUrl;

    private String errorCause;

    private Map<Long, String> onlineBankList;

    private Long orgId;
    
    private Long empId;

    private String serviceName;

    private String payRequestMsg;

    private String pgName;

    private String merchantId;

    private String schemeCode;

    private String production;

    private String pgSource;

    private String requestType;

    private String payMode;

    private String rcvStatus;

    private String desc;

    private Long pgId;

    private Long txnTypeId;

    private Long txnModeId;

    private String chargeFlag;
    private CommonChallanDTO recieptDTO;

    private String payModeorType;
    private String challanServiceType;
    private String documentUploaded;
    private String feeIds;
    private String bankRefNo;
    private String mobNoOTP;
    private String emailIdOTP;
    private Long vendorId;
    private String regularBillIds;
    
    
    public String getRegularBillIds() {
		return regularBillIds;
	}

	public void setRegularBillIds(String regularBillIds) {
		this.regularBillIds = regularBillIds;
	}

	/**
     * @return the serviceId
     */
    public Long getServiceId() {
        return serviceId;
    }

    /**
     * @param serviceId the serviceId to set
     */
    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    /**
     * @return the serNoLabal
     */
    public String getSerNoLabal() {
        return serNoLabal;
    }

    /**
     * @param serNoLabal the serNoLabal to set
     */
    public void setSerNoLabal(final String serNoLabal) {
        this.serNoLabal = serNoLabal;
    }

    public java.math.BigDecimal getDueAmt() {
        return dueAmt;
    }

    public void setDueAmt(java.math.BigDecimal dueAmt) {
        this.dueAmt = dueAmt;
    }

    /**
     * @return the mobNo
     */
    public String getMobNo() {
        return mobNo;
    }

    /**
     * @param mobNo the mobNo to set
     */
    public void setMobNo(final String mobNo) {
        this.mobNo = mobNo;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(final String email) {
        this.email = email;
    }

    /**
     * @return the udf1
     */
    public String getUdf1() {
        return udf1;
    }

    /**
     * @param udf1 the udf1 to set
     */
    public void setUdf1(final String udf1) {
        this.udf1 = udf1;
    }

    /**
     * @return the udf2
     */
    public String getUdf2() {
        return udf2;
    }

    /**
     * @param udf2 the udf2 to set
     */
    public void setUdf2(final String udf2) {
        this.udf2 = udf2;
    }

    /**
     * @return the udf3
     */
    public String getUdf3() {
        return udf3;
    }

    /**
     * @param udf3 the udf3 to set
     */
    public void setUdf3(final String udf3) {
        this.udf3 = udf3;
    }

    /**
     * @return the udf4
     */
    public String getUdf4() {
        return udf4;
    }

    /**
     * @param udf4 the udf4 to set
     */
    public void setUdf4(final String udf4) {
        this.udf4 = udf4;
    }

    /**
     * @return the udf5
     */
    public String getUdf5() {
        return udf5;
    }

    /**
     * @param udf5 the udf5 to set
     */
    public void setUdf5(final String udf5) {
        this.udf5 = udf5;
    }

    /**
     * @return the udf6
     */
    public String getUdf6() {
        return udf6;
    }

    /**
     * @param udf6 the udf6 to set
     */
    public void setUdf6(final String udf6) {
        this.udf6 = udf6;
    }

    /**
     * @return the udf7
     */
    public String getUdf7() {
        return udf7;
    }

    /**
     * @param udf7 the udf7 to set
     */
    public void setUdf7(final String udf7) {
        this.udf7 = udf7;
    }

    /**
     * @return the udf8
     */
    public String getUdf8() {
        return udf8;
    }

    /**
     * @param udf8 the udf8 to set
     */
    public void setUdf8(final String udf8) {
        this.udf8 = udf8;
    }

    /**
     * @return the udf9
     */
    public String getUdf9() {
        return udf9;
    }

    /**
     * @param udf9 the udf9 to set
     */
    public void setUdf9(final String udf9) {
        this.udf9 = udf9;
    }

    /**
     * @return the udf10
     */
    public String getUdf10() {
        return udf10;
    }

    /**
     * @param udf10 the udf10 to set
     */
    public void setUdf10(final String udf10) {
        this.udf10 = udf10;
    }

    /**
     * @return the errors
     */
    public List<String> getErrors() {
        return errors;
    }

    /**
     * @param errors the errors to set
     */
    public void setErrors(final List<String> errors) {
        this.errors = errors;
    }

    /**
     * @return the finalAmount
     */
    public String getFinalAmount() {
        return finalAmount;
    }

    /**
     * @param finalAmount the finalAmount to set
     */
    public void setFinalAmount(final String finalAmount) {
        this.finalAmount = finalAmount;
    }

    public java.math.BigDecimal getValidateAmount() {
        return validateAmount;
    }

    public void setValidateAmount(java.math.BigDecimal validateAmount) {
        this.validateAmount = validateAmount;
    }

    /**
     * @return the key
     */
    public String getKey() {
        return key;
    }

    /**
     * @param key the key to set
     */
    public void setKey(final String key) {
        this.key = key;
    }

    /**
     * @return the txnid
     */
    public Long getTxnid() {
        return txnid;
    }

    /**
     * @param txnid the txnid to set
     */
    public void setTxnid(final Long txnid) {
        this.txnid = txnid;
    }

    /**
     * @return the salt
     */
    public String getSalt() {
        return salt;
    }

    /**
     * @param salt the salt to set
     */
    public void setSalt(final String salt) {
        this.salt = salt;
    }

    /**
     * @return the bankId
     */
    public Long getBankId() {
        return bankId;
    }

    /**
     * @param bankId the bankId to set
     */
    public void setBankId(final Long bankId) {
        this.bankId = bankId;
    }

    /**
     * @return the pg
     */
    public String getPg() {
        return pg;
    }

    /**
     * @param pg the pg to set
     */
    public void setPg(final String pg) {
        this.pg = pg;
    }

    /**
     * @return the hash
     */
    public String getHash() {
        return hash;
    }

    /**
     * @param hash the hash to set
     */
    public void setHash(final String hash) {
        this.hash = hash;
    }

    /**
     * @return the controlUrl
     */
    public String getControlUrl() {
        return controlUrl;
    }

    /**
     * @param controlUrl the controlUrl to set
     */
    public void setControlUrl(final String controlUrl) {
        this.controlUrl = controlUrl;
    }

    /**
     * @return the pgUrl
     */
    public String getPgUrl() {
        return pgUrl;
    }

    /**
     * @param pgUrl the pgUrl to set
     */
    public void setPgUrl(final String pgUrl) {
        this.pgUrl = pgUrl;
    }

    /**
     * @return the successUrl
     */
    public String getSuccessUrl() {
        return successUrl;
    }

    /**
     * @param successUrl the successUrl to set
     */
    public void setSuccessUrl(final String successUrl) {
        this.successUrl = successUrl;
    }

    /**
     * @return the failUrl
     */
    public String getFailUrl() {
        return failUrl;
    }

    /**
     * @param failUrl the failUrl to set
     */
    public void setFailUrl(final String failUrl) {
        this.failUrl = failUrl;
    }

    /**
     * @return the cancelUrl
     */
    public String getCancelUrl() {
        return cancelUrl;
    }

    /**
     * @param cancelUrl the cancelUrl to set
     */
    public void setCancelUrl(final String cancelUrl) {
        this.cancelUrl = cancelUrl;
    }

    /**
     * @return the errorCause
     */
    public String getErrorCause() {
        return errorCause;
    }

    /**
     * @param errorCause the errorCause to set
     */
    public void setErrorCause(final String errorCause) {
        this.errorCause = errorCause;
    }

    /**
     * @return the onlineBankList
     */
    public Map<Long, String> getOnlineBankList() {
        return onlineBankList;
    }

    /**
     * @param onlineBankList the onlineBankList to set
     */
    public void setOnlineBankList(final Map<Long, String> onlineBankList) {
        this.onlineBankList = onlineBankList;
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

    /**
     * @return the payRequestMsg
     */
    public String getPayRequestMsg() {
        return payRequestMsg;
    }

    /**
     * @param payRequestMsg the payRequestMsg to set
     */
    public void setPayRequestMsg(final String payRequestMsg) {
        this.payRequestMsg = payRequestMsg;
    }

    /**
     * @return the pgName
     */
    public String getPgName() {
        return pgName;
    }

    /**
     * @param pgName the pgName to set
     */
    public void setPgName(final String pgName) {
        this.pgName = pgName;
    }

    /**
     * @return the merchantId
     */
    public String getMerchantId() {
        return merchantId;
    }

    /**
     * @param merchantId the merchantId to set
     */
    public void setMerchantId(final String merchantId) {
        this.merchantId = merchantId;
    }

    /**
     * @return the schemeCode
     */
    public String getSchemeCode() {
        return schemeCode;
    }

    /**
     * @param schemeCode the schemeCode to set
     */
    public void setSchemeCode(final String schemeCode) {
        this.schemeCode = schemeCode;
    }

    /**
     * @return the production
     */
    public String getProduction() {
        return production;
    }

    /**
     * @param production the production to set
     */
    public void setProduction(final String production) {
        this.production = production;
    }

    /**
     * @return the requestType
     */
    public String getRequestType() {
        return requestType;
    }

    /**
     * @param requestType the requestType to set
     */
    public void setRequestType(final String requestType) {
        this.requestType = requestType;
    }

    /**
     * @return the payMode
     */
    public String getPayMode() {
        return payMode;
    }

    /**
     * @param payMode the payMode to set
     */
    public void setPayMode(final String payMode) {
        this.payMode = payMode;
    }

    /**
     * @return the applicantName
     */
    public String getApplicantName() {
        return applicantName;
    }

    /**
     * @param applicantName the applicantName to set
     */
    public void setApplicantName(final String applicantName) {
        this.applicantName = applicantName;
    }

    public String getChargeFlag() {
        return chargeFlag;
    }

    public void setChargeFlag(String chargeFlag) {
        this.chargeFlag = chargeFlag;
    }

    public CommonChallanDTO getRecieptDTO() {
        return recieptDTO;
    }

    public void setRecieptDTO(CommonChallanDTO recieptDTO) {
        this.recieptDTO = recieptDTO;
    }

    public String getPayModeorType() {
        return payModeorType;
    }

    public void setPayModeorType(String payModeorType) {
        this.payModeorType = payModeorType;
    }

    public String getChallanServiceType() {
        return challanServiceType;
    }

    public void setChallanServiceType(String challanServiceType) {
        this.challanServiceType = challanServiceType;
    }

    public String getDocumentUploaded() {
        return documentUploaded;
    }

    public void setDocumentUploaded(String documentUploaded) {
        this.documentUploaded = documentUploaded;
    }

    public String getFeeIds() {
        return feeIds;
    }

    public void setFeeIds(String feeIds) {
        this.feeIds = feeIds;
    }

    public Date getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(Date txnDate) {
        this.txnDate = txnDate;
    }

    public String getRcvStatus() {
        return rcvStatus;
    }

    public void setRcvStatus(String rcvStatus) {
        this.rcvStatus = rcvStatus;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getPgSource() {
        return pgSource;
    }

    public void setPgSource(String pgSource) {
        this.pgSource = pgSource;
    }

    public Long getPgId() {
        return pgId;
    }

    public void setPgId(Long pgId) {
        this.pgId = pgId;
    }

    public Long getTxnTypeId() {
        return txnTypeId;
    }

    public void setTxnTypeId(Long txnTypeId) {
        this.txnTypeId = txnTypeId;
    }

    public Long getTxnModeId() {
        return txnModeId;
    }

    public void setTxnModeId(Long txnModeId) {
        this.txnModeId = txnModeId;
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return "PaymentRequestDTO [serviceId=" + serviceId + ", applicationId=" + applicationId + ", serNoLabal="
                + serNoLabal + ", applicantName=" + applicantName + ", dueAmt=" + dueAmt + ", mobNo=" + mobNo
                + ", email=" + email + ", udf1=" + udf1 + ", udf2=" + udf2 + ", udf3=" + udf3 + ", udf4=" + udf4
                + ", udf5=" + udf5 + ", udf6=" + udf6 + ", udf7=" + udf7 + ", udf8=" + udf8 + ", udf9=" + udf9
                + ", udf10=" + udf10 + ", errors=" + errors + ", finalAmount=" + finalAmount + ", ValidateAmount="
                + validateAmount + ", key=" + key + ", txnid=" + txnid + ", salt=" + salt + ", bankId=" + bankId
                + ", pg=" + pg + ", hash=" + hash + ", controlUrl=" + controlUrl + ", pgUrl=" + pgUrl + ", successUrl="
                + successUrl + ", failUrl=" + failUrl + ", cancelUrl=" + cancelUrl + ", errorCause=" + errorCause
                + ", onlineBankList=" + onlineBankList + ", orgId=" + orgId + ", empId=" + empId + ", serviceName="
                + serviceName + ", payRequestMsg=" + payRequestMsg + ", pgName=" + pgName + ", merchantId="
                + merchantId + ", schemeCode=" + schemeCode + ", production=" + production + ", requestType="
                + requestType + ", payMode=" + payMode + "]";
    }

	public Long getOrgId() {
		return orgId;
	}

	public void setOrgId(Long orgId) {
		this.orgId = orgId;
	}

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getBankRefNo() {
		return bankRefNo;
	}

	public void setBankRefNo(String bankRefNo) {
		this.bankRefNo = bankRefNo;
	}

    public String getMobNoOTP() {
        return mobNoOTP;
    }

    public String getEmailIdOTP() {
        return emailIdOTP;
    }

    public void setMobNoOTP(String mobNoOTP) {
        this.mobNoOTP = mobNoOTP;
    }

    public void setEmailIdOTP(String emailIdOTP) {
        this.emailIdOTP = emailIdOTP;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

}
