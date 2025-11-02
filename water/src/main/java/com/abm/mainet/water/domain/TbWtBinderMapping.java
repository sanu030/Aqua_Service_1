package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "TB_WT_BINDER_MAPPING")
public class TbWtBinderMapping implements Serializable {

	/**
	 * @author manish.chaurasiya
	 */
	private static final long serialVersionUID = -7765077151299764238L;

	@Id
	@GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "BINDER_MAPPING_ID", precision = 12, scale = 0, nullable = false)
	private Long binderMappingId;

	@Column(name = "BINDER_NUMBER", precision = 12, scale = 0, nullable = false)
	private String binderNumber;

	@Column(name = "WATER_SUPPLY_ZONE", precision = 12, scale = 0, nullable = false)
	private String waterSupplyZone;

	@Column(name = "LOC_ID", precision = 12, scale = 0, nullable = false)
	private Long locId;

	@Column(name = "WARD", precision = 50, scale = 0, nullable = true)
	private String ward;

	@Column(name = "CREATED_BY", precision = 12, scale = 0, nullable = true)
	private Long createdBy;

	@Column(name = "CREATED_DATETIME", nullable = true)
	private Date createdDateTime;

	@Column(name = "ISDELETED", precision = 1, scale = 0, nullable = true)
	private String isDeleted;

	@Column(name = "MI_EMP_ID", precision = 12, scale = 0, nullable = false)
	private Long miEmpId;

	@Column(name = "MS_EMP_ID", precision = 12, scale = 0, nullable = false)
	private Long msEmpId;

	@Column(name = "MI_DESG_ID", precision = 12, scale = 0, nullable = false)
	private Long miDesgId;

	@Column(name = "MS_DESG_ID", precision = 12, scale = 0, nullable = false)
	private Long msDesgId;

	public Long getBinderMappingId() {
		return binderMappingId;
	}

	public void setBinderMappingId(Long binderMappingId) {
		this.binderMappingId = binderMappingId;
	}

	public String getBinderNumber() {
		return binderNumber;
	}

	public void setBinderNumber(String binderNumber) {
		this.binderNumber = binderNumber;
	}

	public String getWaterSupplyZone() {
		return waterSupplyZone;
	}

	public void setWaterSupplyZone(String waterSupplyZone) {
		this.waterSupplyZone = waterSupplyZone;
	}

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public String getWard() {
		return ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}



	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDateTime() {
		return createdDateTime;
	}

	public void setCreatedDateTime(Date createdDateTime) {
		this.createdDateTime = createdDateTime;
	}

	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}
	public Long getMiEmpId() {
		return miEmpId;
	}

	public void setMiEmpId(Long miEmpId) {
		this.miEmpId = miEmpId;
	}

	public Long getMsEmpId() {
		return msEmpId;
	}

	public void setMsEmpId(Long msEmpId) {
		this.msEmpId = msEmpId;
	}

	public Long getMiDesgId() {
		return miDesgId;
	}

	public void setMiDesgId(Long miDesgId) {
		this.miDesgId = miDesgId;
	}

	public Long getMsDesgId() {
		return msDesgId;
	}

	public void setMsDesgId(Long msDesgId) {
		this.msDesgId = msDesgId;
	}

	public String[] getPkValues() {
		return new String[] { "WT", "TB_WT_BINDER_MAPPING", "BINDER_MAPPING_ID" };
	}
}
