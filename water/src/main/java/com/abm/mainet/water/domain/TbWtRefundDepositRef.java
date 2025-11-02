package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_REFUND_DEPOSIT_REF")
public class TbWtRefundDepositRef implements Serializable {

	private static final long serialVersionUID = 5230603499392124972L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "ABM_RD_REF_ID")
	private Long rDepositRefId;

	@Column(name = "ABM_RD_CCN_ID")
	private Long csId;

	@Column(name = "ABM_RD_SANCTION_DATE")
	private Date sanctionDate;

	@Column(name = "ABM_RD_SANCTION_NO")
	private String sanctionNo;

	@Column(name = "ABM_RD_SANCTION_AUTHORITY")
	private String sanctionAuthority;

	@Column(name = "ABM_RD_REMARK_AO")
	private String aoRemark;

	@Column(name = "ABM_RD_APPROVED")
	private String isApproved;

	@Column(name = "ISDELETED", length = 1, nullable = true)
	private String isDeleted;

	@Column(name = "CREATEDAT")
	private Long createdAt;

	@Column(name = "CREATEDBY")
	private Long createdBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "CREATEDDATETIME")
	private Date createdDate;

	@Column(name = "LASTUPDATEDAT")
	private Long updatedAt;

	@Column(name = "LASTUPDATEDBY")
	private Long updatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "LASTUPDATEDDATETIME")
	private Date updatedDate;

	@Column(name = "ABM_RD_REJ_SENDTO")
	private String sendBackTo;

	@Column(name = "ABM_RD_AMOUNT")
	private BigDecimal refundAmnt;
	
	@Column(name = "ABM_RD_AMOUNT_EXC")
        private BigDecimal excessAmnt;
	
	@Column(name = "ABM_RD_SEC_DEP_AMNT")
        private BigDecimal secDepAmnt;

	@Column(name = "ABM_RD_SRID")
	private Long raId;

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_REFUND_DEPOSIT_REF", "ABM_RD_REF_ID" };
	}
	/* GETTER AND SETTER START */

	public Long getrDepositRefId() {
		return rDepositRefId;
	}

	public void setrDepositRefId(Long rDepositRefId) {
		this.rDepositRefId = rDepositRefId;
	}

	public Long getCsId() {
		return csId;
	}

	public void setCsId(Long csId) {
		this.csId = csId;
	}

	public Date getSanctionDate() {
		return sanctionDate;
	}

	public void setSanctionDate(Date sanctionDate) {
		this.sanctionDate = sanctionDate;
	}

	public String getSanctionNo() {
		return sanctionNo;
	}

	public void setSanctionNo(String sanctionNo) {
		this.sanctionNo = sanctionNo;
	}

	public String getSanctionAuthority() {
		return sanctionAuthority;
	}

	public void setSanctionAuthority(String sanctionAuthority) {
		this.sanctionAuthority = sanctionAuthority;
	}

	public String getAoRemark() {
		return aoRemark;
	}

	public void setAoRemark(String aoRemark) {
		this.aoRemark = aoRemark;
	}

	public String getIsApproved() {
		return isApproved;
	}

	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Long getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Long createdAt) {
		this.createdAt = createdAt;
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

	public Long getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Long updatedAt) {
		this.updatedAt = updatedAt;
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

	public String getSendBackTo() {
		return sendBackTo;
	}

	public void setSendBackTo(String sendBackTo) {
		this.sendBackTo = sendBackTo;
	}

	public BigDecimal getRefundAmnt() {
		return refundAmnt;
	}

	public void setRefundAmnt(BigDecimal refundAmnt) {
		this.refundAmnt = refundAmnt;
	}

	public Long getRaId() {
		return raId;
	}

	public void setRaId(Long raId) {
		this.raId = raId;
	}

    public BigDecimal getExcessAmnt() {
        return excessAmnt;
    }

    public void setExcessAmnt(BigDecimal excessAmnt) {
        this.excessAmnt = excessAmnt;
    }

    public BigDecimal getSecDepAmnt() {
        return secDepAmnt;
    }

    public void setSecDepAmnt(BigDecimal secDepAmnt) {
        this.secDepAmnt = secDepAmnt;
    }

}
