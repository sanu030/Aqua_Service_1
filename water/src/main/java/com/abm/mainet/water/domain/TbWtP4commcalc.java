package com.abm.mainet.water.domain;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.math.BigInteger;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_p4commcalc database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_p4commcalc")
@NamedQuery(name="TbWtP4commcalc.findAll", query="SELECT t FROM TbWtP4commcalc t")
public class TbWtP4commcalc implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="COMM_CALCUL_ID")
	private String commCalculId;

	private BigInteger calculationtypefkid;

	private String commfactory;

	private String commfloorsportion;

	private String commgentstoilets;

	private String commhospital;

	private String commhospitalopd;

	private String commlediestoilets;

	private String commofficetoilets;

	private String commrestaurant;

	private String commschool;

	private String commshop;

	private String commtheater;

	private String commtotalfloors;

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

	public TbWtP4commcalc() {
	}

	public String getCommCalculId() {
		return this.commCalculId;
	}

	public void setCommCalculId(String commCalculId) {
		this.commCalculId = commCalculId;
	}

	public BigInteger getCalculationtypefkid() {
		return this.calculationtypefkid;
	}

	public void setCalculationtypefkid(BigInteger calculationtypefkid) {
		this.calculationtypefkid = calculationtypefkid;
	}

	public String getCommfactory() {
		return this.commfactory;
	}

	public void setCommfactory(String commfactory) {
		this.commfactory = commfactory;
	}

	public String getCommfloorsportion() {
		return this.commfloorsportion;
	}

	public void setCommfloorsportion(String commfloorsportion) {
		this.commfloorsportion = commfloorsportion;
	}

	public String getCommgentstoilets() {
		return this.commgentstoilets;
	}

	public void setCommgentstoilets(String commgentstoilets) {
		this.commgentstoilets = commgentstoilets;
	}

	public String getCommhospital() {
		return this.commhospital;
	}

	public void setCommhospital(String commhospital) {
		this.commhospital = commhospital;
	}

	public String getCommhospitalopd() {
		return this.commhospitalopd;
	}

	public void setCommhospitalopd(String commhospitalopd) {
		this.commhospitalopd = commhospitalopd;
	}

	public String getCommlediestoilets() {
		return this.commlediestoilets;
	}

	public void setCommlediestoilets(String commlediestoilets) {
		this.commlediestoilets = commlediestoilets;
	}

	public String getCommofficetoilets() {
		return this.commofficetoilets;
	}

	public void setCommofficetoilets(String commofficetoilets) {
		this.commofficetoilets = commofficetoilets;
	}

	public String getCommrestaurant() {
		return this.commrestaurant;
	}

	public void setCommrestaurant(String commrestaurant) {
		this.commrestaurant = commrestaurant;
	}

	public String getCommschool() {
		return this.commschool;
	}

	public void setCommschool(String commschool) {
		this.commschool = commschool;
	}

	public String getCommshop() {
		return this.commshop;
	}

	public void setCommshop(String commshop) {
		this.commshop = commshop;
	}

	public String getCommtheater() {
		return this.commtheater;
	}

	public void setCommtheater(String commtheater) {
		this.commtheater = commtheater;
	}

	public String getCommtotalfloors() {
		return this.commtotalfloors;
	}

	public void setCommtotalfloors(String commtotalfloors) {
		this.commtotalfloors = commtotalfloors;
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