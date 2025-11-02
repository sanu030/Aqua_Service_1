package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;


/**
 * The persistent class for the tb_wt_adcr_compliance_master database table.
 * 
 */
public class TbWtAdcrComplianceMasterDTO implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long abmAdcrCompSrid;

	private String abmAdcrCompCode;

	private String abmAdcrCompDesc;

	
	private Date createddatetime;

	private String isdeleted;


	public String getAbmAdcrCompCode() {
		return this.abmAdcrCompCode;
	}

	public void setAbmAdcrCompCode(String abmAdcrCompCode) {
		this.abmAdcrCompCode = abmAdcrCompCode;
	}

	public String getAbmAdcrCompDesc() {
		return this.abmAdcrCompDesc;
	}

	public void setAbmAdcrCompDesc(String abmAdcrCompDesc) {
		this.abmAdcrCompDesc = abmAdcrCompDesc;
	}

	public Long getAbmAdcrCompSrid() {
		return this.abmAdcrCompSrid;
	}

	public void setAbmAdcrCompSrid(Long abmAdcrCompSrid) {
		this.abmAdcrCompSrid = abmAdcrCompSrid;
	}

	public Date getCreateddatetime() {
		return this.createddatetime;
	}

	public void setCreateddatetime(Date createddatetime) {
		this.createddatetime = createddatetime;
	}

	public String getIsdeleted() {
		return this.isdeleted;
	}

	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}

}