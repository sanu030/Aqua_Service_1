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

@Primary @Entity
@Table(name = "TB_WT_SLUM_FP_LETTER")
public class TbWtSlumFpLetter implements Serializable {

	private static final long serialVersionUID = 3324205443145413024L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "FP_FORM_ID", precision = 12, scale = 0, nullable = false)
	private Long fpFormId;

	@Column(name = "FP_FORM_NO", precision = 12, scale = 0, nullable = true)
	private Long fpFormNo;

	@Column(name = "CREATEDAT", precision = 12, scale = 0, nullable = true)
	private Long createdAt;

	@Column(name = "CREATEDBY", precision = 12, scale = 0, nullable = true)
	private Long createdBy;

	@Column(name = "CREATEDDATETIME", nullable = true)
	private Date createdDate;

	@Column(name = "LASTUPDATEDAT", precision = 12, scale = 0, nullable = true)
	private Long lastUpdatedAt;
	
	@Column(name = "LASTUPDATEDBY", nullable = true, updatable = true)
	private Long lastUpdatedBy;

	@Column(name = "LASTUPDATEDDATETIME", nullable = true)
	private Date lastUpdatedDateTime;

	@Column(name = "ISDELETED", nullable = true)
	private String isDeleted;

	@Column(name = "VAL1", precision = 10, nullable = true)
	private String var1;

	@Column(name = "VAL_DETAILS", precision = 500, nullable = true)
	private String valDetails;

	@Column(name = "ISAVL", precision = 1, nullable = true)
	private String isAvl;

	@Column(name = "IDN_ID", nullable = true, updatable = true)
	private Long idnId;
	
	@Column(name = "TYPE")
	private String type;

	public Long getFpFormId() {
		return fpFormId;
	}

	public void setFpFormId(Long fpFormId) {
		this.fpFormId = fpFormId;
	}

	public Long getFpFormNo() {
		return fpFormNo;
	}

	public void setFpFormNo(Long fpFormNo) {
		this.fpFormNo = fpFormNo;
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

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getVar1() {
		return var1;
	}

	public void setVar1(String var1) {
		this.var1 = var1;
	}

	public String getValDetails() {
		return valDetails;
	}

	public void setValDetails(String valDetails) {
		this.valDetails = valDetails;
	}

	public String getIsAvl() {
		return isAvl;
	}

	public void setIsAvl(String isAvl) {
		this.isAvl = isAvl;
	}

	public Long getIdnId() {
		return idnId;
	}

	public void setIdnId(Long idnId) {
		this.idnId = idnId;
	}

	public Long getLastUpdatedAt() {
		return lastUpdatedAt;
	}

	public void setLastUpdatedAt(Long lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}

	public Long getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(Long lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}

	public void setLastUpdatedDateTime(Date lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_SLUM_FP_LETTER", "FP_FORM_ID" };
	}

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
