package com.abm.mainet.water.dto;

import java.io.Serializable;

import javax.persistence.Column;

public class CycleMasterDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	   private Long cycleId;

	   private String cycleQuarter;
		
	    private String isDeleted;
		
	    private Long cycleMonOrder;
		
	    private Long cycleMonStart;
		
	    private Long ccleMonEnd;
		
	    private Long cycleDisplays;
		
	    private Long createdAt;
		
	    private Long createdBy;
		
	    private Long ceatedDateTime;
		
	    private Long lastUpdatedAt;
		
	    private Long lastUpdatedBy;
		
	    private Long lastUpdatedDateTime;
	    
	    //-------------------------------------
	    //Generate Getters and Setters
	    //--------------------------------------

		public Long getCycleId() {
			return cycleId;
		}

		public void setCycleId(Long cycleId) {
			this.cycleId = cycleId;
		}

		public String getCycleQuarter() {
			return cycleQuarter;
		}

		public void setCycleQuarter(String cycleQuarter) {
			this.cycleQuarter = cycleQuarter;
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

		public Long getCycleDisplays() {
			return cycleDisplays;
		}

		public void setCycleDisplays(Long cycleDisplays) {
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
