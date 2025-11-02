package com.abm.mainet.common.dto;

import java.io.Serializable;


public class TbFicoLocationDTO implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Long flId;
	
	private Long flLocId;
	
	private Long fundCenter;
	
	private Long fundArea;
	
	private String fundAreaDesc;
	
	private String fundCenterDesc;

	public Long getFlId() {
		return flId;
	}

	public void setFlId(Long flId) {
		this.flId = flId;
	}

	public Long getFlLocId() {
		return flLocId;
	}

	public void setFlLocId(Long flLocId) {
		this.flLocId = flLocId;
	}

	public Long getFundCenter() {
		return fundCenter;
	}

	public void setFundCenter(Long fundCenter) {
		this.fundCenter = fundCenter;
	}

	public Long getFundArea() {
		return fundArea;
	}

	public void setFundArea(Long fundArea) {
		this.fundArea = fundArea;
	}

	public String getFundAreaDesc() {
		return fundAreaDesc;
	}

	public void setFundAreaDesc(String fundAreaDesc) {
		this.fundAreaDesc = fundAreaDesc;
	}

	public String getFundCenterDesc() {
		return fundCenterDesc;
	}

	public void setFundCenterDesc(String fundCenterDesc) {
		this.fundCenterDesc = fundCenterDesc;
	}
	
	
	

}
