package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_waterconn_idn_adcr database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_waterconn_idn_adcr")
@NamedQuery(name="TbWtWaterconnIdnAdcr.findAll", query="SELECT t FROM TbWtWaterconnIdnAdcr t")
public class TbWtWaterconnIdnAdcr implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name="ADCR_ID")
	private Long adcrId;

	@Column(name="BASEMENT_AREA_NONRESID")
	private Double basementAreaNonresid;

	@Column(name="BASEMENT_AREA_RESID")
	private Double basementAreaResid;

	@Column(name="BUI_FUNGIBLE_NONRESI")
	private Double buiFungibleNonresi;

	@Column(name="BUI_FUNGIBLE_RESID")
	private Double buiFungibleResid;

	@Column(name="COVERED_AREA_NONRESID")
	private Double coveredAreaNonresid;

	@Column(name="COVERED_AREA_RESID")
	private Double coveredAreaResid;

	private String ctsno;

	@Column(name="IDN_ID")
	private Long idnId;

	@Column(name="NONR_TOTAL_AREA")
	private Double nonrTotalArea;

	private Double ral1;

	private Double ral2;

	private Double ral3;

	private Double ral4;

	@Column(name="RESI_TOTAL_AREA")
	private Double resiTotalArea;

	@Column(name="TOTAL_AREA")
	private Double totalArea;

	@Column(name="TOTAL_BASEMENT_AREA")
	private Double totalBasementArea;

	@Column(name="TOTAL_BUI_FUNGIBLE")
	private Double totalBuiFungible;

	@Column(name="TOTAL_COVERED_AREA")
	private Double totalCoveredArea;
	
	public String[] getPkValues() {
		return new String[] { "WT", "tb_wt_waterconn_idn_adcr", "ADCR_ID" };
	}


	public TbWtWaterconnIdnAdcr() {
	}

	public Long getAdcrId() {
		return this.adcrId;
	}

	public void setAdcrId(Long adcrId) {
		this.adcrId = adcrId;
	}


	public Double getBasementAreaNonresid() {
		return basementAreaNonresid;
	}


	public void setBasementAreaNonresid(Double basementAreaNonresid) {
		this.basementAreaNonresid = basementAreaNonresid;
	}


	public Double getBasementAreaResid() {
		return basementAreaResid;
	}


	public void setBasementAreaResid(Double basementAreaResid) {
		this.basementAreaResid = basementAreaResid;
	}


	public Double getBuiFungibleNonresi() {
		return buiFungibleNonresi;
	}


	public void setBuiFungibleNonresi(Double buiFungibleNonresi) {
		this.buiFungibleNonresi = buiFungibleNonresi;
	}


	public Double getBuiFungibleResid() {
		return buiFungibleResid;
	}


	public void setBuiFungibleResid(Double buiFungibleResid) {
		this.buiFungibleResid = buiFungibleResid;
	}


	public Double getCoveredAreaNonresid() {
		return coveredAreaNonresid;
	}


	public void setCoveredAreaNonresid(Double coveredAreaNonresid) {
		this.coveredAreaNonresid = coveredAreaNonresid;
	}


	public Double getCoveredAreaResid() {
		return coveredAreaResid;
	}


	public void setCoveredAreaResid(Double coveredAreaResid) {
		this.coveredAreaResid = coveredAreaResid;
	}


	public String getCtsno() {
		return ctsno;
	}


	public void setCtsno(String ctsno) {
		this.ctsno = ctsno;
	}


	public Long getIdnId() {
		return idnId;
	}


	public void setIdnId(Long idnId) {
		this.idnId = idnId;
	}


	public Double getNonrTotalArea() {
		return nonrTotalArea;
	}


	public void setNonrTotalArea(Double nonrTotalArea) {
		this.nonrTotalArea = nonrTotalArea;
	}


	public Double getRal1() {
		return ral1;
	}


	public void setRal1(Double ral1) {
		this.ral1 = ral1;
	}


	public Double getRal2() {
		return ral2;
	}


	public void setRal2(Double ral2) {
		this.ral2 = ral2;
	}


	public Double getRal3() {
		return ral3;
	}


	public void setRal3(Double ral3) {
		this.ral3 = ral3;
	}


	public Double getRal4() {
		return ral4;
	}


	public void setRal4(Double ral4) {
		this.ral4 = ral4;
	}


	public Double getResiTotalArea() {
		return resiTotalArea;
	}


	public void setResiTotalArea(Double resiTotalArea) {
		this.resiTotalArea = resiTotalArea;
	}


	public Double getTotalArea() {
		return totalArea;
	}


	public void setTotalArea(Double totalArea) {
		this.totalArea = totalArea;
	}


	public Double getTotalBasementArea() {
		return totalBasementArea;
	}


	public void setTotalBasementArea(Double totalBasementArea) {
		this.totalBasementArea = totalBasementArea;
	}


	public Double getTotalBuiFungible() {
		return totalBuiFungible;
	}


	public void setTotalBuiFungible(Double totalBuiFungible) {
		this.totalBuiFungible = totalBuiFungible;
	}


	public Double getTotalCoveredArea() {
		return totalCoveredArea;
	}


	public void setTotalCoveredArea(Double totalCoveredArea) {
		this.totalCoveredArea = totalCoveredArea;
	}

}