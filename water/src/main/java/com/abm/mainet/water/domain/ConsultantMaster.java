package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

/**
 * @author dipesh.mapare
 *
 */
@Primary
@Entity
@Table(name = "TB_WT_CONS_MAS")
public class ConsultantMaster implements Serializable {

	private static final long serialVersionUID = 2097677752776244932L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CONS_ID", precision = 12, scale = 0, nullable = false)
	// comments : Primary key of this table,one up generation no.
	private long consId;

	@Column(name = "PLUM_ID", precision = 12, scale = 0, nullable = false)
	private long plumId;

	@Column(name = "CONS_FORM_DATE", nullable = true)
	private Date consFormDate;

	@Column(name = "CONS_TO_DATE", nullable = true)
	private Date consToDate;

	@Column(name = "CONSULTANT_NO", length = 20, nullable = true)
	private String consultantNo;

	@Column(name = "APM_APPLICATION_ID", precision = 16, scale = 0, nullable = true)
	private Long apmApplicationId;

	@Column(name = "ACTIVE")
	private String active;

	@Column(name = "ISDELETED")
	private String isdeleted;

	@Column(name = "ORGID", precision = 4, scale = 0, nullable = false)
	// comments : Organization id
	private Long orgid;

	@Column(name = "CREATED_BY", precision = 7, scale = 0, nullable = true)
	// comments : User id who update the data
	private Long createdBy;

	@Column(name = "CREATED_DATE", nullable = true)
	// comments : Date on which data is going to update
	private Date createdDate;

	@Column(name = "UPDATED_BY", precision = 7, scale = 0, nullable = true)
	// comments : User id who update the data
	private Long updatedBy;

	@Column(name = "UPDATED_DATE", nullable = true)
	// comments : Date on which data is going to update
	private Date updatedDate;

	@Column(name = "LG_IP_MAC", length = 100, nullable = true)
	// comments : stores ip information
	private String lgIpMac;

	@Column(name = "LG_IP_MAC_UPD", length = 100, nullable = true)
	// comments : stores ip information
	private String lgIpMacUpd;

	@Column(name = "CONS_IMAGE_PATH", length = 500, nullable = true)
	private String consImagePath;
	

	public long getConsId() {
		return consId;
	}



	public void setConsId(long consId) {
		this.consId = consId;
	}



	public long getPlumId() {
		return plumId;
	}



	public void setPlumId(long plumId) {
		this.plumId = plumId;
	}



	public Date getConsFormDate() {
		return consFormDate;
	}



	public void setConsFormDate(Date consFormDate) {
		this.consFormDate = consFormDate;
	}



	public Date getConsToDate() {
		return consToDate;
	}



	public void setConsToDate(Date consToDate) {
		this.consToDate = consToDate;
	}



	public String getConsultantNo() {
		return consultantNo;
	}



	public void setConsultantNo(String consultantNo) {
		this.consultantNo = consultantNo;
	}



	public Long getApmApplicationId() {
		return apmApplicationId;
	}



	public void setApmApplicationId(Long apmApplicationId) {
		this.apmApplicationId = apmApplicationId;
	}



	public String getActive() {
		return active;
	}



	public void setActive(String active) {
		this.active = active;
	}



	public String getIsdeleted() {
		return isdeleted;
	}



	public void setIsdeleted(String isdeleted) {
		this.isdeleted = isdeleted;
	}



	public Long getOrgid() {
		return orgid;
	}



	public void setOrgid(Long orgid) {
		this.orgid = orgid;
	}



	public Long getCreatedBy() {
		return createdBy;
	}



	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}



	public Date getCreatedDate() {
		return createdDate;
	}



	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}



	public Long getUpdatedBy() {
		return updatedBy;
	}



	public void setUpdatedBy(Long updatedBy) {
		this.updatedBy = updatedBy;
	}



	public Date getUpdatedDate() {
		return updatedDate;
	}



	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}



	public String getLgIpMac() {
		return lgIpMac;
	}



	public void setLgIpMac(String lgIpMac) {
		this.lgIpMac = lgIpMac;
	}



	public String getLgIpMacUpd() {
		return lgIpMacUpd;
	}



	public void setLgIpMacUpd(String lgIpMacUpd) {
		this.lgIpMacUpd = lgIpMacUpd;
	}



	public String getConsImagePath() {
		return consImagePath;
	}



	public void setConsImagePath(String consImagePath) {
		this.consImagePath = consImagePath;
	}



	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_CONS_MAS", "CONS_ID" };
	}
}
