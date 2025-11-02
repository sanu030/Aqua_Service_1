package com.abm.mainet.water.dto;

import java.io.Serializable;

public class TbprintChallanDTO implements Serializable {
	 
	 /**
	 * 
	 */
	private static final long serialVersionUID = -1943176651181408881L;
	
	private Long applicationId;
	 private byte[] bytes;
	
	
	 public Long getApplicationId() {
		return applicationId;
	}
	public void setApplicationId(Long applicationId) {
		this.applicationId = applicationId;
	}
	public byte[] getBytes() {
		return bytes;
	}
	public void setBytes(byte[] bytes) {
		this.bytes = bytes;
	}
	
	
	
	

}
