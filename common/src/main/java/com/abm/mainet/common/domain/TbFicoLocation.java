package com.abm.mainet.common.domain;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "ABM_FICO_LOCATION")
public class TbFicoLocation implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")	    
	@Column(name = "FL_ID", nullable = false)
	private Long flId;
	
	@Column(name = "FL_LOCATION_ID")
	private Long flLocId;
	
	@Column(name = "FL_FUND_CENTER")
	private Long fundCenter;
	
	@Column(name = "FL_BUSINESS_AREA")
	private Long fundArea;
	
	@Column(name = "FL_BUSI_AREA_DESC")
	private String fundAreaDesc;
	
	@Column(name = "FL_FUND_CENTRE_DESC")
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
