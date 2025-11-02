package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_adcr_compliance_master database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_adcr_compliance_master")
@NamedQuery(name="TbWtAdcrComplianceMaster.findAll", query="SELECT t FROM TbWtAdcrComplianceMaster t")
@Where(clause = "isdeleted='N'")
public class TbWtAdcrComplianceMaster implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name="ABM_ADCR_COMP_SRID")
	private Long abmAdcrCompSrid;

	@Column(name="ABM_ADCR_COMP_CODE")
	private String abmAdcrCompCode;

	@Column(name="ABM_ADCR_COMP_DESC")
	private String abmAdcrCompDesc;

	
	@Temporal(TemporalType.DATE)
	private Date createddatetime;

	private String isdeleted;

	public TbWtAdcrComplianceMaster() {
	}
	
	public String[] getPkValues() {
		return new String[] { "WT", "tb_wt_adcr_compliance_master", "ABM_ADCR_COMP_SRID" };
	}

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