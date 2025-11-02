package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

public class WtMeterReadingDTO implements Serializable{
	 
	private static final Long serialVersionUID = -2240450945564998170L;
	
	// ----------------------------------------------------------------------
    // ENTITY PRIMARY KEY ( BASED ON A SINGLE FIELD )
    // ----------------------------------------------------------------------
	@NotNull  
	private Long mtrId;
	
	// ----------------------------------------------------------------------
    // ENTITY DATA FIELDS
    // ----------------------------------------------------------------------
	
	   private Long orgid;
	   
	   private String meterType;
	   
	   private String wardZone;
	   
	   private String csCcn;
	   
	   private Long csIdn;
	 
	    private Date mtrMrdate;

	    private Long mtrMtrread=(long) 362;
	    
	    private String lgIpMac;

	    private String lgIpMacUpd;
	    
	    private Date LastMtrReadDate;
	    
	    private String billGen;
	    	    
	    private Long bmIdno;
	    
	    private Long mtrMtnid;
	    
	    private Long userId;

	    private Date lmoddate;
	    
	    private Long updatedBy;

	    private Date updatedDate;
	    
	    private String previousCycle1;
	    
	    private String previousCycle2;
	    
	    private String previousCycle3;
	    
	    private String previousCycle4;
	    
	    private String previousCycle5;
	    
	    private String previousCycle6;
	    
	    private String previousCycle7;
	    
	    private String previousCycle8;
	    
	    private String previousCycle9;
	    
	    private String previousCycle10;
	    
	    private String previousCycle11;
	    
	    private Long previousDays1;
	    
	    private Long previousDays2;

	    private Long previousDays3;

	    private Long previousDays4;

	    private Long previousDays5;

	    private Long previousDays6;

	    private Long previousDays7;

	    private Long previousDays8;

	    private Long previousDays9;

	    private Long previousDays10;

	    private Long previousDays11;
	    
	    private Long previousReading1;

	    private Long previousReading2;

	    private Long previousReading3;

	    private Long previousReading4;

	    private Long previousReading5;

	    private Long previousReading6;

	    private Long previousReading7;

	    private Long previousReading8;

	    private Long previousReading9;

	    private Long previousReading10;

	    private Long previousReading11;
	    
	    private Long wardZone1;
	    private Long wardZone2;
	    private Long wardZone3;
	    private Long wardZone4;
	    private Long wardZone5;
	    
	    private Long frquency;
	    
	    private Long lastMtrRead = (long) 200;
	    
	    private String mtrResFlag;
	    
	    private String name;
	    
	    private String mtrNumber;
	    
	    private String PrevGap;
	    
	    private Long prevMtrStatus;
	    
	    private Date prevReadingDate;
	    
	    private String mtrApprovalFlag; 
	    
	    private List<WtMeterReadingDetDTO> wtMtrRedDet = new ArrayList<>(0);
	    
	    private List<MeterReadingMonthDTO> month = new ArrayList<>(0);
	    
	   private Long  maxMeterRead=(long) 1000;
	   
	   private Long installMeterRead=(long) 100;

	   private Date meterInstallDate;
	   
	   private Long cycle;

	   private List<String> monthIds = new ArrayList<>();
	    
	    
	    //---------------------------------------------
	    //   Generate getters and setters
	    //---------------------------------------------
	     
		public Long getMtrId() {
			return mtrId;
		}

		
		public String getMtrNumber() {
			return mtrNumber;
		}


		public void setMtrNumber(String mtrNumber) {
			this.mtrNumber = mtrNumber;
		}


		public String getName() {
			return name;
		}


		public void setName(String name) {
			this.name = name;
		}


		public String getCsCcn() {
			return csCcn;
		}


		public void setCsCcn(String csCcn) {
			this.csCcn = csCcn;
		}


		public String getWardZone() {
			return wardZone;
		}


		public void setWardZone(String wardZone) {
			this.wardZone = wardZone;
		}


		public String getMeterType() {
			return meterType;
		}


		public void setMeterType(String meterType) {
			this.meterType = meterType;
		}


		public void setMtrId(Long mtrId) {
			this.mtrId = mtrId;
		}

		
		public Long getCsIdn() {
			return csIdn;
		}


		public void setCsIdn(Long csIdn) {
			this.csIdn = csIdn;
		}


		public Long getOrgid() {
			return orgid;
		}

		public void setOrgid(Long orgid) {
			this.orgid = orgid;
		}

		public Date getMtrMrdate() {
			return mtrMrdate;
		}

		public void setMtrMrdate(Date mtrMrdate) {
			this.mtrMrdate = mtrMrdate;
		}

		public Long getMtrMtrread() {
			return mtrMtrread;
		}

		public void setMtrMtrread(Long mtrMtrread) {
			this.mtrMtrread = mtrMtrread;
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

		public String getBillGen() {
			return billGen;
		}

		public void setBillGen(String billGen) {
			this.billGen = billGen;
		}

		public Long getBmIdno() {
			return bmIdno;
		}

		public void setBmIdno(Long bmIdno) {
			this.bmIdno = bmIdno;
		}

		public Long getMtrMtnid() {
			return mtrMtnid;
		}

		public void setMtrMtnid(Long mtrMtnid) {
			this.mtrMtnid = mtrMtnid;
		}

		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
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
		public String getPreviousCycle1() {
			return previousCycle1;
		}

		public void setPreviousCycle1(String previousCycle1) {
			this.previousCycle1 = previousCycle1;
		}

		public String getPreviousCycle2() {
			return previousCycle2;
		}

		public void setPreviousCycle2(String previousCycle2) {
			this.previousCycle2 = previousCycle2;
		}

		public String getPreviousCycle3() {
			return previousCycle3;
		}

		public void setPreviousCycle3(String previousCycle3) {
			this.previousCycle3 = previousCycle3;
		}

		public String getPreviousCycle4() {
			return previousCycle4;
		}

		public void setPreviousCycle4(String previousCycle4) {
			this.previousCycle4 = previousCycle4;
		}

		public String getPreviousCycle5() {
			return previousCycle5;
		}

		public void setPreviousCycle5(String previousCycle5) {
			this.previousCycle5 = previousCycle5;
		}

		public String getPreviousCycle6() {
			return previousCycle6;
		}

		public void setPreviousCycle6(String previousCycle6) {
			this.previousCycle6 = previousCycle6;
		}

		public String getPreviousCycle7() {
			return previousCycle7;
		}

		public void setPreviousCycle7(String previousCycle7) {
			this.previousCycle7 = previousCycle7;
		}

		public String getPreviousCycle8() {
			return previousCycle8;
		}

		public void setPreviousCycle8(String previousCycle8) {
			this.previousCycle8 = previousCycle8;
		}

		public String getPreviousCycle9() {
			return previousCycle9;
		}

		public void setPreviousCycle9(String previousCycle9) {
			this.previousCycle9 = previousCycle9;
		}

		public String getPreviousCycle10() {
			return previousCycle10;
		}

		public void setPreviousCycle10(String previousCycle10) {
			this.previousCycle10 = previousCycle10;
		}

		public String getPreviousCycle11() {
			return previousCycle11;
		}

		public void setPreviousCycle11(String previousCycle11) {
			this.previousCycle11 = previousCycle11;
		}

		public Long getPreviousDays1() {
			return previousDays1;
		}

		public void setPreviousDays1(Long previousDays1) {
			this.previousDays1 = previousDays1;
		}

		public Long getPreviousDays2() {
			return previousDays2;
		}

		public void setPreviousDays2(Long previousDays2) {
			this.previousDays2 = previousDays2;
		}

		public Long getPreviousDays3() {
			return previousDays3;
		}

		public void setPreviousDays3(Long previousDays3) {
			this.previousDays3 = previousDays3;
		}

		public Long getPreviousDays4() {
			return previousDays4;
		}

		public void setPreviousDays4(Long previousDays4) {
			this.previousDays4 = previousDays4;
		}

		public Long getPreviousDays5() {
			return previousDays5;
		}

		public void setPreviousDays5(Long previousDays5) {
			this.previousDays5 = previousDays5;
		}

		public Long getPreviousDays6() {
			return previousDays6;
		}

		public void setPreviousDays6(Long previousDays6) {
			this.previousDays6 = previousDays6;
		}

		public Long getPreviousDays7() {
			return previousDays7;
		}

		public void setPreviousDays7(Long previousDays7) {
			this.previousDays7 = previousDays7;
		}

		public Long getPreviousDays8() {
			return previousDays8;
		}

		public void setPreviousDays8(Long previousDays8) {
			this.previousDays8 = previousDays8;
		}

		public Long getPreviousDays9() {
			return previousDays9;
		}

		public void setPreviousDays9(Long previousDays9) {
			this.previousDays9 = previousDays9;
		}

		public Long getPreviousDays10() {
			return previousDays10;
		}

		public void setPreviousDays10(Long previousDays10) {
			this.previousDays10 = previousDays10;
		}

		public Long getPreviousDays11() {
			return previousDays11;
		}

		public void setPreviousDays11(Long previousDays11) {
			this.previousDays11 = previousDays11;
		}

		public Long getPreviousReading1() {
			return previousReading1;
		}

		public void setPreviousReading1(Long previousReading1) {
			this.previousReading1 = previousReading1;
		}

		public Long getPreviousReading2() {
			return previousReading2;
		}

		public void setPreviousReading2(Long previousReading2) {
			this.previousReading2 = previousReading2;
		}

		public Long getPreviousReading3() {
			return previousReading3;
		}

		public void setPreviousReading3(Long previousReading3) {
			this.previousReading3 = previousReading3;
		}

		public Long getPreviousReading4() {
			return previousReading4;
		}

		public void setPreviousReading4(Long previousReading4) {
			this.previousReading4 = previousReading4;
		}

		public Long getPreviousReading5() {
			return previousReading5;
		}

		public void setPreviousReading5(Long previousReading5) {
			this.previousReading5 = previousReading5;
		}

		public Long getPreviousReading6() {
			return previousReading6;
		}

		public void setPreviousReading6(Long previousReading6) {
			this.previousReading6 = previousReading6;
		}

		public Long getPreviousReading7() {
			return previousReading7;
		}

		public void setPreviousReading7(Long previousReading7) {
			this.previousReading7 = previousReading7;
		}

		public Long getPreviousReading8() {
			return previousReading8;
		}

		public void setPreviousReading8(Long previousReading8) {
			this.previousReading8 = previousReading8;
		}

		public Long getPreviousReading9() {
			return previousReading9;
		}

		public void setPreviousReading9(Long previousReading9) {
			this.previousReading9 = previousReading9;
		}

		public Long getPreviousReading10() {
			return previousReading10;
		}

		public void setPreviousReading10(Long previousReading10) {
			this.previousReading10 = previousReading10;
		}

		public Long getPreviousReading11() {
			return previousReading11;
		}

		public void setPreviousReading11(Long previousReading11) {
			this.previousReading11 = previousReading11;
		}

		public String getMtrResFlag() {
			return mtrResFlag;
		}

		public void setMtrResFlag(String mtrResFlag) {
			this.mtrResFlag = mtrResFlag;
		}

		public List<WtMeterReadingDetDTO> getWtMtrRedDet() {
			return wtMtrRedDet;
		}

		public void setWtMtrRedDet(List<WtMeterReadingDetDTO> wtMtrRedDet) {
			this.wtMtrRedDet = wtMtrRedDet;
		}

		public static Long getSerialversionuid() {
			return serialVersionUID;
		}


		public List<MeterReadingMonthDTO> getMonth() {
			return month;
		}


		public void setMonth(List<MeterReadingMonthDTO> month) {
			this.month = month;
		}


		public Long getLastMtrRead() {
			return lastMtrRead;
		}


		public void setLastMtrRead(Long lastMtrRead) {
			this.lastMtrRead = lastMtrRead;
		}


		public Date getLastMtrReadDate() {
			return LastMtrReadDate;
		}


		public void setLastMtrReadDate(Date lastMtrReadDate) {
			LastMtrReadDate = lastMtrReadDate;
		}
 
		public String getPrevGap() {
			return PrevGap;
		}


		public void setPrevGap(String prevGap) {
			PrevGap = prevGap;
		}


		public Long getPrevMtrStatus() {
			return prevMtrStatus;
		}


		public void setPrevMtrStatus(Long prevMtrStatus) {
			this.prevMtrStatus = prevMtrStatus;
		}


		public Date getPrevReadingDate() {
			return prevReadingDate;
		}


		public void setPrevReadingDate(Date prevReadingDate) {
			this.prevReadingDate = prevReadingDate;
		}


		public String getMtrApprovalFlag() {
			return mtrApprovalFlag;
		}


		public void setMtrApprovalFlag(String mtrApprovalFlag) {
			this.mtrApprovalFlag = mtrApprovalFlag;
		}


		public Long getWardZone1() {
			return wardZone1;
		}


		public void setWardZone1(Long wardZone1) {
			this.wardZone1 = wardZone1;
		}


		public Long getWardZone2() {
			return wardZone2;
		}


		public void setWardZone2(Long wardZone2) {
			this.wardZone2 = wardZone2;
		}


		public Long getWardZone3() {
			return wardZone3;
		}


		public void setWardZone3(Long wardZone3) {
			this.wardZone3 = wardZone3;
		}


		public Long getWardZone4() {
			return wardZone4;
		}


		public void setWardZone4(Long wardZone4) {
			this.wardZone4 = wardZone4;
		}

		public Long getWardZone5() {
			return wardZone5;
		}


		public void setWardZone5(Long wardZone5) {
			this.wardZone5 = wardZone5;
		}


		public Long getMaxMeterRead() {
			return maxMeterRead;
		}


		public void setMaxMeterRead(Long maxMeterRead) {
			this.maxMeterRead = maxMeterRead;
		}


		public Long getInstallMeterRead() {
			return installMeterRead;
		}


		public void setInstallMeterRead(Long installMeterRead) {
			this.installMeterRead = installMeterRead;
		}


		public Date getMeterInstallDate() {
			return meterInstallDate;
		}


		public void setMeterInstallDate(Date meterInstallDate) {
			this.meterInstallDate = meterInstallDate;
		}


		public List<String> getMonthIds() {
			return monthIds;
		}


		public void setMonthIds(List<String> monthIds) {
			this.monthIds = monthIds;
		}


		public Long getFrquency() {
			return frquency;
		}


		public void setFrquency(Long frquency) {
			this.frquency = frquency;
		}


		public Long getCycle() {
			return cycle;
		}


		public void setCycle(Long cycle) {
			this.cycle = cycle;
		}
		
	

}
