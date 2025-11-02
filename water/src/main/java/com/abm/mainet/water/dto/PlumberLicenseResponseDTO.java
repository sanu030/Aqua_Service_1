package com.abm.mainet.water.dto;

import java.io.Serializable;

import org.springframework.context.annotation.Primary;
@Primary
public class PlumberLicenseResponseDTO implements Serializable {

    private static final long serialVersionUID = -6908903517721303997L;

    private Long applicationId;

    private int uploadedDocSize;

    private String status;
    
    private String refNum;
    
    private String tenant;

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    public int getUploadedDocSize() {
        return uploadedDocSize;
    }

    public void setUploadedDocSize(final int uploadedDocSize) {
        this.uploadedDocSize = uploadedDocSize;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

	public String getRefNum() {
		return refNum;
	}

	public void setRefNum(String refNum) {
		this.refNum = refNum;
	}

	public String getTenant() {
		return tenant;
	}

	public void setTenant(String tenant) {
		this.tenant = tenant;
	}
    

}
