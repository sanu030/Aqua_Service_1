package com.abm.mainet.water.domain;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.math.BigInteger;
import org.springframework.context.annotation.Primary;


/**
 * The persistent class for the tb_wt_p4resicalc database table.
 * 
 */
@Primary @Entity
@Table(name="tb_wt_p4resicalc")
@NamedQuery(name="TbWtP4resicalc.findAll", query="SELECT t FROM TbWtP4resicalc t")
public class TbWtP4resicalc implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="RESI_REQU_CALCUL_ID")
	private String resiRequCalculId;

	@Column(name="CALC_TYPE_FK_ID")
	private BigInteger calcTypeFkId;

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

	@Column(name="RESI_CTOTAL_REQUIR")
	private String resiCtotalRequir;

	@Column(name="RESI_POP_BALWADI")
	private String resiPopBalwadi;

	@Column(name="RESI_POP_CTENEMENT")
	private String resiPopCtenement;

	@Column(name="RESI_POP_FITNESSC")
	private String resiPopFitnessc;

	@Column(name="RESI_POP_FLATS")
	private String resiPopFlats;

	@Column(name="RESI_POP_RTENEMENT")
	private String resiPopRtenement;

	@Column(name="RESI_POP_SERVENT_TLT")
	private String resiPopServentTlt;

	@Column(name="RESI_POP_SOCITY_OFF")
	private String resiPopSocityOff;

	@Column(name="RESI_POP_WELFAREC")
	private String resiPopWelfarec;

	@Column(name="RESI_RCTOTAL")
	private String resiRctotal;

	@Column(name="RESI_REQ_BALWADI")
	private String resiReqBalwadi;

	@Column(name="RESI_REQ_CTENEMENT")
	private String resiReqCtenement;

	@Column(name="RESI_REQ_FITNESSC")
	private String resiReqFitnessc;

	@Column(name="RESI_REQ_FLATS")
	private String resiReqFlats;

	@Column(name="RESI_REQ_RTENEMENT")
	private String resiReqRtenement;

	@Column(name="RESI_REQ_SERVENT_TLT")
	private String resiReqServentTlt;

	@Column(name="RESI_REQ_SOCITY_OFF")
	private String resiReqSocityOff;

	@Column(name="RESI_REQ_WELFAREC")
	private String resiReqWelfarec;

	@Column(name="RESI_RTOTAL_REQUIR")
	private String resiRtotalRequir;

	@Column(name="RESI_TOTAL_BALWADI")
	private String resiTotalBalwadi;

	@Column(name="RESI_TOTAL_CTENEMENT")
	private String resiTotalCtenement;

	@Column(name="RESI_TOTAL_FITNESSC")
	private String resiTotalFitnessc;

	@Column(name="RESI_TOTAL_FLATS")
	private String resiTotalFlats;

	@Column(name="RESI_TOTAL_RTENEMENT")
	private String resiTotalRtenement;

	@Column(name="RESI_TOTAL_SERVENT_TLT")
	private String resiTotalServentTlt;

	@Column(name="RESI_TOTAL_SOCITY_OFF")
	private String resiTotalSocityOff;

	@Column(name="RESI_TOTAL_WELFAREC")
	private String resiTotalWelfarec;

	@Column(name="UPDATED_BY")
	private BigInteger updatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name="UPDATED_DATE")
	private Date updatedDate;

	public TbWtP4resicalc() {
	}

	public String getResiRequCalculId() {
		return this.resiRequCalculId;
	}

	public void setResiRequCalculId(String resiRequCalculId) {
		this.resiRequCalculId = resiRequCalculId;
	}

	public BigInteger getCalcTypeFkId() {
		return this.calcTypeFkId;
	}

	public void setCalcTypeFkId(BigInteger calcTypeFkId) {
		this.calcTypeFkId = calcTypeFkId;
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

	public String getResiCtotalRequir() {
		return this.resiCtotalRequir;
	}

	public void setResiCtotalRequir(String resiCtotalRequir) {
		this.resiCtotalRequir = resiCtotalRequir;
	}

	public String getResiPopBalwadi() {
		return this.resiPopBalwadi;
	}

	public void setResiPopBalwadi(String resiPopBalwadi) {
		this.resiPopBalwadi = resiPopBalwadi;
	}

	public String getResiPopCtenement() {
		return this.resiPopCtenement;
	}

	public void setResiPopCtenement(String resiPopCtenement) {
		this.resiPopCtenement = resiPopCtenement;
	}

	public String getResiPopFitnessc() {
		return this.resiPopFitnessc;
	}

	public void setResiPopFitnessc(String resiPopFitnessc) {
		this.resiPopFitnessc = resiPopFitnessc;
	}

	public String getResiPopFlats() {
		return this.resiPopFlats;
	}

	public void setResiPopFlats(String resiPopFlats) {
		this.resiPopFlats = resiPopFlats;
	}

	public String getResiPopRtenement() {
		return this.resiPopRtenement;
	}

	public void setResiPopRtenement(String resiPopRtenement) {
		this.resiPopRtenement = resiPopRtenement;
	}

	public String getResiPopServentTlt() {
		return this.resiPopServentTlt;
	}

	public void setResiPopServentTlt(String resiPopServentTlt) {
		this.resiPopServentTlt = resiPopServentTlt;
	}

	public String getResiPopSocityOff() {
		return this.resiPopSocityOff;
	}

	public void setResiPopSocityOff(String resiPopSocityOff) {
		this.resiPopSocityOff = resiPopSocityOff;
	}

	public String getResiPopWelfarec() {
		return this.resiPopWelfarec;
	}

	public void setResiPopWelfarec(String resiPopWelfarec) {
		this.resiPopWelfarec = resiPopWelfarec;
	}

	public String getResiRctotal() {
		return this.resiRctotal;
	}

	public void setResiRctotal(String resiRctotal) {
		this.resiRctotal = resiRctotal;
	}

	public String getResiReqBalwadi() {
		return this.resiReqBalwadi;
	}

	public void setResiReqBalwadi(String resiReqBalwadi) {
		this.resiReqBalwadi = resiReqBalwadi;
	}

	public String getResiReqCtenement() {
		return this.resiReqCtenement;
	}

	public void setResiReqCtenement(String resiReqCtenement) {
		this.resiReqCtenement = resiReqCtenement;
	}

	public String getResiReqFitnessc() {
		return this.resiReqFitnessc;
	}

	public void setResiReqFitnessc(String resiReqFitnessc) {
		this.resiReqFitnessc = resiReqFitnessc;
	}

	public String getResiReqFlats() {
		return this.resiReqFlats;
	}

	public void setResiReqFlats(String resiReqFlats) {
		this.resiReqFlats = resiReqFlats;
	}

	public String getResiReqRtenement() {
		return this.resiReqRtenement;
	}

	public void setResiReqRtenement(String resiReqRtenement) {
		this.resiReqRtenement = resiReqRtenement;
	}

	public String getResiReqServentTlt() {
		return this.resiReqServentTlt;
	}

	public void setResiReqServentTlt(String resiReqServentTlt) {
		this.resiReqServentTlt = resiReqServentTlt;
	}

	public String getResiReqSocityOff() {
		return this.resiReqSocityOff;
	}

	public void setResiReqSocityOff(String resiReqSocityOff) {
		this.resiReqSocityOff = resiReqSocityOff;
	}

	public String getResiReqWelfarec() {
		return this.resiReqWelfarec;
	}

	public void setResiReqWelfarec(String resiReqWelfarec) {
		this.resiReqWelfarec = resiReqWelfarec;
	}

	public String getResiRtotalRequir() {
		return this.resiRtotalRequir;
	}

	public void setResiRtotalRequir(String resiRtotalRequir) {
		this.resiRtotalRequir = resiRtotalRequir;
	}

	public String getResiTotalBalwadi() {
		return this.resiTotalBalwadi;
	}

	public void setResiTotalBalwadi(String resiTotalBalwadi) {
		this.resiTotalBalwadi = resiTotalBalwadi;
	}

	public String getResiTotalCtenement() {
		return this.resiTotalCtenement;
	}

	public void setResiTotalCtenement(String resiTotalCtenement) {
		this.resiTotalCtenement = resiTotalCtenement;
	}

	public String getResiTotalFitnessc() {
		return this.resiTotalFitnessc;
	}

	public void setResiTotalFitnessc(String resiTotalFitnessc) {
		this.resiTotalFitnessc = resiTotalFitnessc;
	}

	public String getResiTotalFlats() {
		return this.resiTotalFlats;
	}

	public void setResiTotalFlats(String resiTotalFlats) {
		this.resiTotalFlats = resiTotalFlats;
	}

	public String getResiTotalRtenement() {
		return this.resiTotalRtenement;
	}

	public void setResiTotalRtenement(String resiTotalRtenement) {
		this.resiTotalRtenement = resiTotalRtenement;
	}

	public String getResiTotalServentTlt() {
		return this.resiTotalServentTlt;
	}

	public void setResiTotalServentTlt(String resiTotalServentTlt) {
		this.resiTotalServentTlt = resiTotalServentTlt;
	}

	public String getResiTotalSocityOff() {
		return this.resiTotalSocityOff;
	}

	public void setResiTotalSocityOff(String resiTotalSocityOff) {
		this.resiTotalSocityOff = resiTotalSocityOff;
	}

	public String getResiTotalWelfarec() {
		return this.resiTotalWelfarec;
	}

	public void setResiTotalWelfarec(String resiTotalWelfarec) {
		this.resiTotalWelfarec = resiTotalWelfarec;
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