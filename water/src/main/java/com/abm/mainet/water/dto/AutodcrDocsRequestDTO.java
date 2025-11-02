package com.abm.mainet.water.dto;

import java.io.Serializable;

import org.codehaus.jackson.annotate.JsonIgnore;


public class AutodcrDocsRequestDTO implements Serializable{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    @JsonIgnore
    private Long requestId; 
    private String apiKey; // AUTODCR authentication key
    private String uid; // AUTODCR_id    
    private String aquaNumber;// application Id
    private String binaryData;   //byte code in string
    private String certificateType; // for Pform =1 , 270A = 2 
    private String remarks;
    private String appStatus; //For In-Process = 1,  For Rejected = 2,  For Approved = 3
    private String csCcn; //connection number
    
    public Long getRequestId() {
        return requestId;
    }
    public String getApiKey() {
        return apiKey;
    }
    public String getUid() {
        return uid;
    }
    public String getAquaNumber() {
        return aquaNumber;
    }
    public String getBinaryData() {
        return binaryData;
    }
    public String getCertificateType() {
        return certificateType;
    }
    public String getRemarks() {
        return remarks;
    }
    public String getAppStatus() {
        return appStatus;
    }
    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }
    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
    public void setUid(String uid) {
        this.uid = uid;
    }
    public void setAquaNumber(String aquaNumber) {
        this.aquaNumber = aquaNumber;
    }
    public void setBinaryData(String binaryData) {
        this.binaryData = binaryData;
    }
    public void setCertificateType(String certificateType) {
        this.certificateType = certificateType;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    public void setAppStatus(String appStatus) {
        this.appStatus = appStatus;
    }
    public String getCsCcn() {
		return csCcn;
	}
	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}
	@Override
    public String toString() {
        return "AutodcrDocsRequestDTO [apiKey=" + apiKey + ", uid=" + uid + ", aquaNumber=" + aquaNumber + ", binaryData="
                + binaryData + ", certificateType=" + certificateType + ", remarks=" + remarks + ", appStatus=" + appStatus + ", csCcn=" + csCcn + "]";
    }
	
 
}
