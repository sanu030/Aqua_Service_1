package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

/**
 * @author Dipesh.mapare
 *
 */
@Primary
@Entity
@Table(name = "TB_WT_CONS_RENEWAL")
public class ConsultantRenewalRegisterMaster implements Serializable {

	private static final long serialVersionUID = 4640551870692882240L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CONS_RN_ID", precision = 12, scale = 0, nullable = false)
	private long cons_rn_id;

	@Column(name = "PLUM_ID", precision = 12, scale = 0, nullable = true)
	private long plum_id;

	@Column(name = "CONS_RN_FROMDATE", nullable = true)
	private Date cons_rn_fromdate;

	@Column(name = "CONS_RN_TODATE", nullable = true)
	private Date cons_rn_todate;

	@Column(name = "CONS_RN_FEES", precision = 12, scale = 2, nullable = true)
	private long cons_rn_fees;

	@Column(name = "CONS_RN_DATE", nullable = true)
	private Date cons_rn_date;

	@Column(name = "CONS_RN_REMARK", length = 200, nullable = true)
	private String cons_rn_remark;

	@Column(name = "CONS_RN_ISSUED", length = 1, nullable = true)
	private String cons_rn_issued;

	@Column(name = "APM_APPLICATION_ID", precision = 16, scale = 0, nullable = true)
	private long apm_application_id;

	@Column(name = "ORGID", precision = 4, scale = 0, nullable = false)
	// comments : Organization id
	private Long orgid;

	@Column(name = "USER_ID", precision = 7, scale = 0, nullable = true)
	// comments : User id
	private Long userId;

	@Column(name = "LANG_ID", precision = 7, scale = 0, nullable = true)
	// comments : Language id
	private Long langId;

	@Column(name = "LMODDATE", nullable = true)
	// comments : Last Modification Date
	private Date lmoddate;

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
	
	@Column(name = "RM_RCPTID", precision = 15, scale = 0, nullable = true)
	private long  receiptId;

	public long getCons_rn_id() {
		return cons_rn_id;
	}

	public void setCons_rn_id(long cons_rn_id) {
		this.cons_rn_id = cons_rn_id;
	}

	public long getPlum_id() {
		return plum_id;
	}

	public void setPlum_id(long plum_id) {
		this.plum_id = plum_id;
	}

	public Date getCons_rn_fromdate() {
		return cons_rn_fromdate;
	}

	public void setCons_rn_fromdate(Date cons_rn_fromdate) {
		this.cons_rn_fromdate = cons_rn_fromdate;
	}

	public Date getCons_rn_todate() {
		return cons_rn_todate;
	}

	public void setCons_rn_todate(Date cons_rn_todate) {
		this.cons_rn_todate = cons_rn_todate;
	}

	public long getCons_rn_fees() {
		return cons_rn_fees;
	}

	public void setCons_rn_fees(long cons_rn_fees) {
		this.cons_rn_fees = cons_rn_fees;
	}

	public Date getCons_rn_date() {
		return cons_rn_date;
	}

	public void setCons_rn_date(Date cons_rn_date) {
		this.cons_rn_date = cons_rn_date;
	}

	public String getCons_rn_remark() {
		return cons_rn_remark;
	}

	public void setCons_rn_remark(String cons_rn_remark) {
		this.cons_rn_remark = cons_rn_remark;
	}

	public String getCons_rn_issued() {
		return cons_rn_issued;
	}

	public void setCons_rn_issued(String cons_rn_issued) {
		this.cons_rn_issued = cons_rn_issued;
	}

	public long getApm_application_id() {
		return apm_application_id;
	}

	public void setApm_application_id(long apm_application_id) {
		this.apm_application_id = apm_application_id;
	}

	public Long getOrgid() {
		return orgid;
	}

	public void setOrgid(Long orgid) {
		this.orgid = orgid;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getLangId() {
		return langId;
	}

	public void setLangId(Long langId) {
		this.langId = langId;
	}

	public Date getLmoddate() {
		return lmoddate;
	}

	public void setLmoddate(Date lmoddate) {
		this.lmoddate = lmoddate;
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
   
	
	public long getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(long receiptId) {
		this.receiptId = receiptId;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_CONS_RENEWAL", "CONS_RN_ID" };
	}

}
