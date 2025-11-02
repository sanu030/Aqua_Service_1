package com.abm.mainet.water.domain;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.math.BigInteger;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_p4comm_total database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_p4comm_total")
@NamedQuery(name="TbWtP4commTotal.findAll", query="SELECT t FROM TbWtP4commTotal t")
public class TbWtP4commTotal implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="COMM_TOTAL_ID")
	private String commTotalId;

	@Column(name="CALC_TYPE_FK_ID")
	private BigInteger calcTypeFkId;

	private String commfactorytotal;

	private String commftotalfactory;

	private String commftotalhospital;

	private String commftotalhospitalopd;

	private String commftotaloffgt;

	private String commftotalofflt;

	private String commftotalofftoilet;

	private String commftotalrestaurant;

	private String commftotalschool;

	private String commftotalshop;

	private String commftotaltheater;

	private String commgentstoiletstotal;

	private String commhospitalopdtotal;

	private String commhospitaltotal;

	private String commlediestoiletstotal;

	private String commofficetoiletstotal;

	private String commpoputotalfactory;

	private String commpoputotalhospital;

	private String commpoputotalhospitalopd;

	private String commpoputotaloffgt;

	private String commpoputotalofflt;

	private String commpoputotalofftoilet;

	private String commpoputotalrestaurant;

	private String commpoputotalschool;

	private String commpoputotalshop;

	private String commpoputotaltheater;

	private String commrestauranttotal;

	private String commschooltotal;

	private String commshoptotal;

	private String commtheatertotal;

	private String commtotalrequirement;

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

	public TbWtP4commTotal() {
	}

	public String getCommTotalId() {
		return this.commTotalId;
	}

	public void setCommTotalId(String commTotalId) {
		this.commTotalId = commTotalId;
	}

	public BigInteger getCalcTypeFkId() {
		return this.calcTypeFkId;
	}

	public void setCalcTypeFkId(BigInteger calcTypeFkId) {
		this.calcTypeFkId = calcTypeFkId;
	}

	public String getCommfactorytotal() {
		return this.commfactorytotal;
	}

	public void setCommfactorytotal(String commfactorytotal) {
		this.commfactorytotal = commfactorytotal;
	}

	public String getCommftotalfactory() {
		return this.commftotalfactory;
	}

	public void setCommftotalfactory(String commftotalfactory) {
		this.commftotalfactory = commftotalfactory;
	}

	public String getCommftotalhospital() {
		return this.commftotalhospital;
	}

	public void setCommftotalhospital(String commftotalhospital) {
		this.commftotalhospital = commftotalhospital;
	}

	public String getCommftotalhospitalopd() {
		return this.commftotalhospitalopd;
	}

	public void setCommftotalhospitalopd(String commftotalhospitalopd) {
		this.commftotalhospitalopd = commftotalhospitalopd;
	}

	public String getCommftotaloffgt() {
		return this.commftotaloffgt;
	}

	public void setCommftotaloffgt(String commftotaloffgt) {
		this.commftotaloffgt = commftotaloffgt;
	}

	public String getCommftotalofflt() {
		return this.commftotalofflt;
	}

	public void setCommftotalofflt(String commftotalofflt) {
		this.commftotalofflt = commftotalofflt;
	}

	public String getCommftotalofftoilet() {
		return this.commftotalofftoilet;
	}

	public void setCommftotalofftoilet(String commftotalofftoilet) {
		this.commftotalofftoilet = commftotalofftoilet;
	}

	public String getCommftotalrestaurant() {
		return this.commftotalrestaurant;
	}

	public void setCommftotalrestaurant(String commftotalrestaurant) {
		this.commftotalrestaurant = commftotalrestaurant;
	}

	public String getCommftotalschool() {
		return this.commftotalschool;
	}

	public void setCommftotalschool(String commftotalschool) {
		this.commftotalschool = commftotalschool;
	}

	public String getCommftotalshop() {
		return this.commftotalshop;
	}

	public void setCommftotalshop(String commftotalshop) {
		this.commftotalshop = commftotalshop;
	}

	public String getCommftotaltheater() {
		return this.commftotaltheater;
	}

	public void setCommftotaltheater(String commftotaltheater) {
		this.commftotaltheater = commftotaltheater;
	}

	public String getCommgentstoiletstotal() {
		return this.commgentstoiletstotal;
	}

	public void setCommgentstoiletstotal(String commgentstoiletstotal) {
		this.commgentstoiletstotal = commgentstoiletstotal;
	}

	public String getCommhospitalopdtotal() {
		return this.commhospitalopdtotal;
	}

	public void setCommhospitalopdtotal(String commhospitalopdtotal) {
		this.commhospitalopdtotal = commhospitalopdtotal;
	}

	public String getCommhospitaltotal() {
		return this.commhospitaltotal;
	}

	public void setCommhospitaltotal(String commhospitaltotal) {
		this.commhospitaltotal = commhospitaltotal;
	}

	public String getCommlediestoiletstotal() {
		return this.commlediestoiletstotal;
	}

	public void setCommlediestoiletstotal(String commlediestoiletstotal) {
		this.commlediestoiletstotal = commlediestoiletstotal;
	}

	public String getCommofficetoiletstotal() {
		return this.commofficetoiletstotal;
	}

	public void setCommofficetoiletstotal(String commofficetoiletstotal) {
		this.commofficetoiletstotal = commofficetoiletstotal;
	}

	public String getCommpoputotalfactory() {
		return this.commpoputotalfactory;
	}

	public void setCommpoputotalfactory(String commpoputotalfactory) {
		this.commpoputotalfactory = commpoputotalfactory;
	}

	public String getCommpoputotalhospital() {
		return this.commpoputotalhospital;
	}

	public void setCommpoputotalhospital(String commpoputotalhospital) {
		this.commpoputotalhospital = commpoputotalhospital;
	}

	public String getCommpoputotalhospitalopd() {
		return this.commpoputotalhospitalopd;
	}

	public void setCommpoputotalhospitalopd(String commpoputotalhospitalopd) {
		this.commpoputotalhospitalopd = commpoputotalhospitalopd;
	}

	public String getCommpoputotaloffgt() {
		return this.commpoputotaloffgt;
	}

	public void setCommpoputotaloffgt(String commpoputotaloffgt) {
		this.commpoputotaloffgt = commpoputotaloffgt;
	}

	public String getCommpoputotalofflt() {
		return this.commpoputotalofflt;
	}

	public void setCommpoputotalofflt(String commpoputotalofflt) {
		this.commpoputotalofflt = commpoputotalofflt;
	}

	public String getCommpoputotalofftoilet() {
		return this.commpoputotalofftoilet;
	}

	public void setCommpoputotalofftoilet(String commpoputotalofftoilet) {
		this.commpoputotalofftoilet = commpoputotalofftoilet;
	}

	public String getCommpoputotalrestaurant() {
		return this.commpoputotalrestaurant;
	}

	public void setCommpoputotalrestaurant(String commpoputotalrestaurant) {
		this.commpoputotalrestaurant = commpoputotalrestaurant;
	}

	public String getCommpoputotalschool() {
		return this.commpoputotalschool;
	}

	public void setCommpoputotalschool(String commpoputotalschool) {
		this.commpoputotalschool = commpoputotalschool;
	}

	public String getCommpoputotalshop() {
		return this.commpoputotalshop;
	}

	public void setCommpoputotalshop(String commpoputotalshop) {
		this.commpoputotalshop = commpoputotalshop;
	}

	public String getCommpoputotaltheater() {
		return this.commpoputotaltheater;
	}

	public void setCommpoputotaltheater(String commpoputotaltheater) {
		this.commpoputotaltheater = commpoputotaltheater;
	}

	public String getCommrestauranttotal() {
		return this.commrestauranttotal;
	}

	public void setCommrestauranttotal(String commrestauranttotal) {
		this.commrestauranttotal = commrestauranttotal;
	}

	public String getCommschooltotal() {
		return this.commschooltotal;
	}

	public void setCommschooltotal(String commschooltotal) {
		this.commschooltotal = commschooltotal;
	}

	public String getCommshoptotal() {
		return this.commshoptotal;
	}

	public void setCommshoptotal(String commshoptotal) {
		this.commshoptotal = commshoptotal;
	}

	public String getCommtheatertotal() {
		return this.commtheatertotal;
	}

	public void setCommtheatertotal(String commtheatertotal) {
		this.commtheatertotal = commtheatertotal;
	}

	public String getCommtotalrequirement() {
		return this.commtotalrequirement;
	}

	public void setCommtotalrequirement(String commtotalrequirement) {
		this.commtotalrequirement = commtotalrequirement;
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