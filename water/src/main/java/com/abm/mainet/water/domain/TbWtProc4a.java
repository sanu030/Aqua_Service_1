package com.abm.mainet.water.domain;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.math.BigInteger;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_proc4a database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_proc4a")
@NamedQuery(name="TbWtProc4a.findAll", query="SELECT t FROM TbWtProc4a t")
public class TbWtProc4a implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private String nsconnproc4a;

	private String balwadi;

	private BigInteger calculationtypefkid;

	@Column(name="CREATED_BY")
	private BigInteger createdBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="CREATED_DATE")
	private Date createdDate;

	private String ctenements;

	private String fitnesscenter;

	private String flatsno;

	private String floorno;

	private String floorsportion;

	private String idnno;

	private String isdeleted;

	@Column(name="LG_IP_MAC")
	private String lgIpMac;

	@Column(name="LG_IP_MAC_UPD")
	private String lgIpMacUpd;

	private BigInteger orgid;

	private String rtenements;

	private String serventtoilets;

	private String societyoffice;

	private String totalflats;

	@Column(name="UPDATED_BY")
	private BigInteger updatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="UPDATED_DATE")
	private Date updatedDate;

	private String welfarecenter;

	public TbWtProc4a() {
	}

	public String getNsconnproc4a() {
		return this.nsconnproc4a;
	}

	public void setNsconnproc4a(String nsconnproc4a) {
		this.nsconnproc4a = nsconnproc4a;
	}

	public String getBalwadi() {
		return this.balwadi;
	}

	public void setBalwadi(String balwadi) {
		this.balwadi = balwadi;
	}

	public BigInteger getCalculationtypefkid() {
		return this.calculationtypefkid;
	}

	public void setCalculationtypefkid(BigInteger calculationtypefkid) {
		this.calculationtypefkid = calculationtypefkid;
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

	public String getCtenements() {
		return this.ctenements;
	}

	public void setCtenements(String ctenements) {
		this.ctenements = ctenements;
	}

	public String getFitnesscenter() {
		return this.fitnesscenter;
	}

	public void setFitnesscenter(String fitnesscenter) {
		this.fitnesscenter = fitnesscenter;
	}

	public String getFlatsno() {
		return this.flatsno;
	}

	public void setFlatsno(String flatsno) {
		this.flatsno = flatsno;
	}

	public String getFloorno() {
		return this.floorno;
	}

	public void setFloorno(String floorno) {
		this.floorno = floorno;
	}

	public String getFloorsportion() {
		return this.floorsportion;
	}

	public void setFloorsportion(String floorsportion) {
		this.floorsportion = floorsportion;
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

	public String getRtenements() {
		return this.rtenements;
	}

	public void setRtenements(String rtenements) {
		this.rtenements = rtenements;
	}

	public String getServenttoilets() {
		return this.serventtoilets;
	}

	public void setServenttoilets(String serventtoilets) {
		this.serventtoilets = serventtoilets;
	}

	public String getSocietyoffice() {
		return this.societyoffice;
	}

	public void setSocietyoffice(String societyoffice) {
		this.societyoffice = societyoffice;
	}

	public String getTotalflats() {
		return this.totalflats;
	}

	public void setTotalflats(String totalflats) {
		this.totalflats = totalflats;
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

	public String getWelfarecenter() {
		return this.welfarecenter;
	}

	public void setWelfarecenter(String welfarecenter) {
		this.welfarecenter = welfarecenter;
	}

}