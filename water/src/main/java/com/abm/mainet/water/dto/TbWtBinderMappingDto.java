package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class TbWtBinderMappingDto implements Serializable {

	/**
	 * @author manish.chaurasiya
	 */
	private static final long serialVersionUID = -926853055974764768L;

	private Long binderMappingId;
	private Long binderId;
	private String binderNumber;
	private String waterSupplyZone;
	private String zone;
	private Long locId;
	private String ward;
	private Long empId;
	private String empLoginName;
	private Long desgId;
	private Long createdBy;
	private Date createdDateTime;
	private String isDeleted;
	private Long msEmpId;
	private Long miEmpId;
	private Long miDesgId;
	private Long msDesgId;
	private String msEmpName;
	private String miEmpName;


	public Long getBinderMappingId() {
		return binderMappingId;
	}
	public void setBinderMappingId(Long binderMappingId) {
		this.binderMappingId = binderMappingId;
	}
	public Long getBinderId() {
		return binderId;
	}
	public void setBinderId(Long binderId) {
		this.binderId = binderId;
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
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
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
	public Long getEmpId() {
		return empId;
	}
	public void setEmpId(Long empId) {
		this.empId = empId;
	}
	public String getEmpLoginName() {
		return empLoginName;
	}
	public void setEmpLoginName(String empLoginName) {
		this.empLoginName = empLoginName;
	}
	public Long getDesgId() {
		return desgId;
	}
	public void setDesgId(Long desgId) {
		this.desgId = desgId;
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
	public Long getMsEmpId() {
		return msEmpId;
	}
	public void setMsEmpId(Long msEmpId) {
		this.msEmpId = msEmpId;
	}
	public Long getMiEmpId() {
		return miEmpId;
	}
	public void setMiEmpId(Long miEmpId) {
		this.miEmpId = miEmpId;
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
	public String getMsEmpName() {
		return msEmpName;
	}
	public void setMsEmpName(String msEmpName) {
		this.msEmpName = msEmpName;
	}
	public String getMiEmpName() {
		return miEmpName;
	}
	public void setMiEmpName(String miEmpName) {
		this.miEmpName = miEmpName;
	}
	
	
	
}
