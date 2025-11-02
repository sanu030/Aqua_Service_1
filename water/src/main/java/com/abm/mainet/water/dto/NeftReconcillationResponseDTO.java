package com.abm.mainet.water.dto;

import java.io.Serializable;

public class NeftReconcillationResponseDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4781748152017503638L;
	
     private String Status;
     private String errorMessage;
     private String rcptNum;
     
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public String getRcptNum() {
		return rcptNum;
	}
	public void setRcptNum(String rcptNum) {
		this.rcptNum = rcptNum;
	}
     
     
     

}
