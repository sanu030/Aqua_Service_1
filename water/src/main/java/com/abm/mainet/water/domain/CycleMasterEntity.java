package com.abm.mainet.water.domain;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "ABM_CYCLE_MASTER")

public class CycleMasterEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
	@Column(name = "CYCLE_ID", nullable = false)
    private Long cycleId;
	
	@Column(name = "CYCLE_QUARTER", nullable = false)
    private long cycleQuarter;
	
	@Column(name = "ISDELETED")
    private String isDeleted;
	
	@Column(name = "CYCLE_MON_ORDER")
    private Long cycleMonOrder;
	
	@Column(name = "CYCLE_MON_START")
    private Long cycleMonStart;
	
	@Column(name = "CYCLE_MON_END")
    private Long ccleMonEnd;
	
	@Column(name = "CYCLE_DISPLAYAS")
    private String  cycleDisplays;
	
	@Column(name = "CREATEDAT")
    private Long createdAt;
	
	@Column(name = "CREATEDBY")
    private Long createdBy;
	
	@Column(name = "CREATEDDATETIME")
    private Long ceatedDateTime;
	
	@Column(name = "LASTUPDATEDAT")
    private Long lastUpdatedAt;
	
	@Column(name = "LASTUPDATEDBY")
    private Long lastUpdatedBy;
	
	@Column(name = "LASTUPDATEDDATETIME")
    private Long lastUpdatedDateTime;
	
	
	 public String[] getPkValues() {
	        return new String[] { "WT", "ABM_CYCLE_MASTER", "CYCLE_ID" };
	        /*
	         * return new String[] { "WT", "TB_CSMR_INFO", "CS_IDN", Long.toString(this.getOrgId()),"C",null };
	         */
	    }


	public Long getCycleId() {
		return cycleId;
	}


	public void setCycleId(Long cycleId) {
		this.cycleId = cycleId;
	}


	 

	public String getIsDeleted() {
		return isDeleted;
	}


	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}


	public Long getCycleMonOrder() {
		return cycleMonOrder;
	}


	public void setCycleMonOrder(Long cycleMonOrder) {
		this.cycleMonOrder = cycleMonOrder;
	}


	public Long getCycleMonStart() {
		return cycleMonStart;
	}


	public void setCycleMonStart(Long cycleMonStart) {
		this.cycleMonStart = cycleMonStart;
	}


	public Long getCcleMonEnd() {
		return ccleMonEnd;
	}


	public void setCcleMonEnd(Long ccleMonEnd) { 
		this.ccleMonEnd = ccleMonEnd;
	}

 

	public long getCycleQuarter() {
		return cycleQuarter;
	}


	public void setCycleQuarter(long cycleQuarter) {
		this.cycleQuarter = cycleQuarter;
	}


	public String getCycleDisplays() {
		return cycleDisplays;
	}


	public void setCycleDisplays(String cycleDisplays) {
		this.cycleDisplays = cycleDisplays;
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


	public Long getCeatedDateTime() {
		return ceatedDateTime;
	}


	public void setCeatedDateTime(Long ceatedDateTime) {
		this.ceatedDateTime = ceatedDateTime;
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


	public Long getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}


	public void setLastUpdatedDateTime(Long lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
