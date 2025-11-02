/**
 * 
 */
package com.abm.mainet.water.domain;

/**
 * @author kemburu.jagadeesh
 *
 */

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

/**
 * Persistent class for entity stored in table "TB_WT_METER_READING"
 *
 * @author Telosys Tools Generator
 *
 */

@Primary @Entity
@Table(name = "TB_WT_METER_READING")
 
public class WtMeterReadingMasEntity implements Serializable{
	
	 
	    private static final Long serialVersionUID = -3685403187659722277L;

		@Id
	    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	    @GeneratedValue(generator = "MyCustomGenerator")
	    @Column(name = "MTR_ID", nullable = false)
	    private Long mtrId;
	 
	    @Column(name = "ORGID", nullable = false)
	    private Long orgid;
	  
	    // ----------------------------------------------------------------------
	    // ENTITY DATA FIELDS
	    // ----------------------------------------------------------------------
	    @Temporal(TemporalType.DATE)
	    @Column(name = "MTR_MRDATE")
	    private Date mtrMrdate;
	    
	    @Column(name = "CS_ID")
	    private Long csIdn;

	    @Column(name = "MTR_MTRREAD")
	    private Long mtrMtrread;
	    
	    @Column(name = "LG_IP_MAC", length = 100)
	    private String lgIpMac;

	    @Column(name = "LG_IP_MAC_UPD", length = 100)
	    private String lgIpMacUpd;
	    
	    @Column(name = "MTR_BILL_GEN")
	    private String billGen;
	    
	    @Column(name = "BM_IDNO")
	    private Long bmIdno;
	    
	    @Column(name = "MTR_MTNID")
	    private Long mtrMtnid;
	    
	    @Column(name = "CREATED_BY")
	    private Long userId;

	    @Column(name = "CREATED_DATE")
	    private Date lmoddate;
	    
	    @Column(name = "UPDATED_BY")
	    private Long updatedBy;

	    @Column(name = "UPDATED_DATE")
	    private Date updatedDate;
	    
	    @Column(name = "MTR_PREVIOUS_CYCLE_1")
	    private String previousCycle1;
	    @Column(name = "MTR_PREVIOUS_CYCLE_2")
	    private String previousCycle2;
	    @Column(name = "MTR_PREVIOUS_CYCLE_3")
	    private String previousCycle3;
	    @Column(name = "MTR_PREVIOUS_CYCLE_4")
	    private String previousCycle4;
	    @Column(name = "MTR_PREVIOUS_CYCLE_5")
	    private String previousCycle5;
	    @Column(name = "MTR_PREVIOUS_CYCLE_6")
	    private String previousCycle6;
	    @Column(name = "MTR_PREVIOUS_CYCLE_7")
	    private String previousCycle7;
	    @Column(name = "MTR_PREVIOUS_CYCLE_8")
	    private String previousCycle8;
	    @Column(name = "MTR_PREVIOUS_CYCLE_9")
	    private String previousCycle9;
	    @Column(name = "MTR_PREVIOUS_CYCLE_10")
	    private String previousCycle10;
	    @Column(name = "MTR_PREVIOUS_CYCLE_11")
	    private String previousCycle11;
	    
	    @Column(name = "MTR_PREVIOUS_DAYS_1")
	    private Long previousDays1;

	    @Column(name = "MTR_PREVIOUS_DAYS_2")
	    private Long previousDays2;

	    @Column(name = "MTR_PREVIOUS_DAYS_3")
	    private Long previousDays3;

	    @Column(name = "MTR_PREVIOUS_DAYS_4")
	    private Long previousDays4;

	    @Column(name = "MTR_PREVIOUS_DAYS_5")
	    private Long previousDays5;

	    @Column(name = "MTR_PREVIOUS_DAYS_6")
	    private Long previousDays6;

	    @Column(name = "MTR_PREVIOUS_DAYS_7")
	    private Long previousDays7;

	    @Column(name = "MTR_PREVIOUS_DAYS_8")
	    private Long previousDays8;

	    @Column(name = "MTR_PREVIOUS_DAYS_9")
	    private Long previousDays9;

	    @Column(name = "MTR_PREVIOUS_DAYS_10")
	    private Long previousDays10;

	    @Column(name = "MTR_PREVIOUS_DAYS_11")
	    private Long previousDays11;
	    
	    @Column(name = "MTR_PREVIOUS_READING_1")
	    private Long previousReading1;

	    @Column(name = "MTR_PREVIOUS_READING_2")
	    private Long previousReading2;

	    @Column(name = "MTR_PREVIOUS_READING_3")
	    private Long previousReading3;

	    @Column(name = "MTR_PREVIOUS_READING_4")
	    private Long previousReading4;

	    @Column(name = "MTR_PREVIOUS_READING_5")
	    private Long previousReading5;

	    @Column(name = "MTR_PREVIOUS_READING_6")
	    private Long previousReading6;

	    @Column(name = "MTR_PREVIOUS_READING_7")
	    private Long previousReading7;

	    @Column(name = "MTR_PREVIOUS_READING_8")
	    private Long previousReading8;

	    @Column(name = "MTR_PREVIOUS_READING_9")
	    private Long previousReading9;

	    @Column(name = "MTR_PREVIOUS_READING_10")
	    private Long previousReading10;

	    @Column(name = "MTR_PREVIOUS_READING_11")
	    private Long previousReading11;
	    
	    @Column(name = "MTR_RESET_FLAG", length = 1)
	    private String mtrResFlag;
	    
	    
	    // ----------------------------------------------------------------------
	    // ENTITY LINKS ( RELATIONSHIP )
	    // ----------------------------------------------------------------------
	   /* @OneToMany(fetch = FetchType.LAZY, mappedBy = "mtrId", cascade = CascadeType.ALL)
	    private List<WtMtrDetEntity> meterReadingList = new ArrayList<>(0);*/
	    
	   /* @ManyToOne
	    @JoinColumn(name = "CS_ID", referencedColumnName = "CS_ID")
	    private TbWtCsmrInfoEntity tbCsmrInfo;*/

	    // ----------------------------------------------------------------------
	    // GETTERS & SETTERS
	    // ----------------------------------------------------------------------

		/*public TbWtCsmrInfoEntity getTbCsmrInfo() {
			return tbCsmrInfo;
		}

		public void setTbCsmrInfo(TbWtCsmrInfoEntity tbCsmrInfo) {
			this.tbCsmrInfo = tbCsmrInfo;
		}*/

	    
	    
		public Long getMtrId() {
			return mtrId;
		}

		public Long getCsIdn() {
			return csIdn;
		}

		public void setCsIdn(Long csIdn) {
			this.csIdn = csIdn;
		}

		public void setMtrId(Long mtrId) {
			this.mtrId = mtrId;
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

		public String getPreviousCycle1() {
			return previousCycle1;
		}
		  public String[] getPkValues() {
		        return new String[] { "WT", "TB_WT_METER_READING",
		                "MTR_ID" };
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

		public static Long getSerialversionuid() {
			return serialVersionUID;
		}

		  
	 
	
	
	

}
