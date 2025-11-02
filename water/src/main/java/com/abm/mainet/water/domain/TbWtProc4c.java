package com.abm.mainet.water.domain;

import java.io.Serializable;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.math.BigInteger;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_proc4c database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_proc4c")
@NamedQuery(name="TbWtProc4c.findAll", query="SELECT t FROM TbWtProc4c t")
public class TbWtProc4c implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String nsconnproc4c;

	private BigDecimal buildingno;

	private String buildwingname;

	private String calculationtype;

	@Column(name="CREATED_BY")
	private BigInteger createdBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="CREATED_DATE")
	private Date createdDate;

	private String idnno;

	private String isdeleted;

	@Column(name="LG_IP_MAC")
	private String lgIpMac;

	@Column(name="LG_IP_MAC_UPD")
	private String lgIpMacUpd;

	private BigInteger orgid;

	@Column(name="UPDATED_BY")
	private BigInteger updatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="UPDATED_DATE")
	private Date updatedDate;

	public TbWtProc4c() {
	}

	public String getNsconnproc4c() {
		return this.nsconnproc4c;
	}

	public void setNsconnproc4c(String nsconnproc4c) {
		this.nsconnproc4c = nsconnproc4c;
	}

	public BigDecimal getBuildingno() {
		return this.buildingno;
	}

	public void setBuildingno(BigDecimal buildingno) {
		this.buildingno = buildingno;
	}

	public String getBuildwingname() {
		return this.buildwingname;
	}

	public void setBuildwingname(String buildwingname) {
		this.buildwingname = buildwingname;
	}

	public String getCalculationtype() {
		return this.calculationtype;
	}

	public void setCalculationtype(String calculationtype) {
		this.calculationtype = calculationtype;
	}

	public BigInteger getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(BigInteger createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return this.createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getIdnno() {
		return this.idnno;
	}

	public void setIdnno(String idnno) {
		this.idnno = idnno;
	}

	public String getIsdeleted() {
		return this.isdeleted;
	}

	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}

	public String getLgIpMac() {
		return this.lgIpMac;
	}

	public void setLgIpMac(String lgIpMac) {
		this.lgIpMac = lgIpMac;
	}

	public String getLgIpMacUpd() {
		return this.lgIpMacUpd;
	}

	public void setLgIpMacUpd(String lgIpMacUpd) {
		this.lgIpMacUpd = lgIpMacUpd;
	}

	public BigInteger getOrgid() {
		return this.orgid;
	}

	public void setOrgid(BigInteger orgid) {
		this.orgid = orgid;
	}

	public BigInteger getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(BigInteger updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

}