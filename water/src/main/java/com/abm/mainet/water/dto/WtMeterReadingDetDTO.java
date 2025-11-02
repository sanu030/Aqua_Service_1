package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class WtMeterReadingDetDTO implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 4837675034895012566L;


    private Long cmrCcnId;

    private Long cmrMeterId;

    private Long cmeCmsId;

    private Date cmrLstReadingDate;

    private String cmrLstDate;

    private Double cmrLstRdg;

    private Long cpdMetStatus;

    private String cpdGap;

    private String cmrRdgApproved;

    private Date cmrDateX;      // Not In use

    private Date cmrDateY;      // Not In use

	private String isDeleted;

    private Double cmrConsumption;

    private Long cmrNoOfDays;

    private Long cmrFyId;

    private String cmrWtp;

    private Long cmrCycleId;

    private Date prevReadingDate;

    private String prevDate;

    private Long cmrPrevRdg;

    private Double cmrPerDayConsumption;

    private Double cmrConsumption2;

    private Double cmrConsumption3;

    private Double cmrConsumption4;

    private Double cmrConsumption5;

    private Double cmrConsumption6;

    private Double cmrConsumption7;

    private Double cmrConsumption8;

    private Double cmrConsumption9;

    private Double cmrConsumption10;

    private Double cmrConsumption11;

    private Double cmrConsumption12;

    private Date cmrLstRdgDate2;

    private Date cmrLstRdgDate3;

    private Date cmrLstRdgDate4;

    private Date cmrLstRdgDate5;

    private Date cmrLstRdgDate6;

    private Date cmrLstRdgDate7;

    private Date cmrLstRdgDate8;

    private Date cmrLstRdgDate9;

    private Date cmrLstRdgDate10;

    private Date cmrLstRdgDate11;

    private Date cmrLstRdgDate12;

    private Long cmrLstRdgDays2;

    private Long cmrLstRdgDays3;

    private Long cmrLstRdgDays4;

    private Long cmrLstRdgDays5;

    private Long cmrLstRdgDays6;

    private Long cmrLstRdgDays7;

    private Long cmrLstRdgDays8;

    private Long cmrLstRdgDays9;

    private Long cmrLstRdgDays10;

    private Long cmrLstRdgDays11;

    private Long cmrLstRdgDays12;

    private Long cmrCycleId2;

    private Long cmrCycleId3;

    private Long cmrCycleId4;

    private Long cmrCycleId5;

    private Long cmrCycleId6;

    private Long cmrCycleId7;

    private Long cmrCycleId8;

    private Long cmrCycleId9;

    private Long cmrCycleId10;

    private Long cmrCycleId11;

    private Long cmrCycleId12;

    private Long userId;

    private Date lmoddate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

    private Long frquency;   // Spelling is to be checked

    private Long cycle;

    private String wardZone;

    private String meterType;

    private String csCcn;

    private Long orgid;

    private String prevMtrStatus;

    private String prevGap;

    private Long folio;

    private Long binder;

    private Long prevDays;

    private String cutRestoreFlag;
    
    private String mtrdImagePath;

    private String mtrdImageName;

    private Long wardZone1;
    private String wardZone2;
    private Long wardZone3;
    private Long wardZone4;
    private Long wardZone5;

    private String csCcnStatus;

    private Long mtrRead;

    private Long cmrPrevReading;

    private Date meterCutOffDate;

    private Date meterRestorationDate;

    private String billingFlag;

    private Long cpdMetStatus1;

    private Long mokId;

    private TbWtCsmrInfoDTO csmrInfoDto = new TbWtCsmrInfoDTO();

    private Long finYear;

    private Long validationForNoOfDays;

    private Double estWtReq;

    private Double waterCharges;

    private Double meterRent;

    private Double additionalCharge;

    private Double sewerageCharge;
    
    private Double surcharge;

    private Double totalAmount;

    private Long meterOwner;

    private String slumOrNonSlum;

    private Long tariffGroup;

    private String selectedFlag;

    private Double calculatedConsumption;

    private Double extraConsumption;

    private Long billId;

    private String actionFlag;

    private Long billRejectId;

    private Long cmrId;

    private Double billedConsumption;

    private String meterStatus;

    private Date currentAddedDate;

    private String billNo;

    private Long aq8ReasonId;

    private String aq8ReasonCode;

    private Long aq9Id;

    private Long cutId;

    private Long cutReading;

    private Long restoreReading;

    private String cofFlag;

    private List<String> error = new ArrayList<>(0);

    private String cycleDesc;

    private String yearDesc;

    private String restoreFlag;

    private Double mokConsumption;

    private Double avgConsumption;

    private String aqUpdation;

    private String c01Flag;
    private String c01Flag1;

    private Long dummyCmrId;

    private String negativeCsmpFlag;

    private String dsgShortCode;

    private Double billCsmpAmendment;
    private String cutReadingNotAvailable;

    private String cutStatusAfterNom;

    private String aq8ReasonForMVP;

    private Double extraCsmpAmendment;
    
    private String authMsg;
    
    private Long locId;
    
    private Double billConsumptionIn25Per;
    
    private Long lastMokNoOfDays;
    
    private String billDate;
    
    private String billingRule;
    
    private String geoCodes; //added for Mobile Meter Reading 83721
    
    private String remarks; // added for Mobile Meter Reading 83721
    
    private String filePath; // added for Mobile Meter Reading 83721
    
    private Date mblMeterReadingDate; // added for Mobile Meter Reading 83721
    
    private String noOfFlats;
    
    private String oldMeterSize;
    
    private String oldMeterOwnerDesc;

    /* private String billFlag; */

    // -------------------------------
    // Getters And Stters
    // --------------------------------

    /**
     * @return the csmrInfoDto
     */
    
    
    public TbWtCsmrInfoDTO getCsmrInfoDto() {
        return csmrInfoDto;
    }

	public String getBillingRule() {
		return billingRule;
	}

	public void setBillingRule(String billingRule) {
		this.billingRule = billingRule;
	}

	/**
     * @param csmrInfoDto the csmrInfoDto to set
     */
    public void setCsmrInfoDto(TbWtCsmrInfoDTO csmrInfoDto) {
        this.csmrInfoDto = csmrInfoDto;
    }

    /**
     * @return the cmrLstReadingDate
     */
    public Date getCmrLstReadingDate() {
        return cmrLstReadingDate;
    }

    /**
     * @return the cmrCcnId
     */
    public Long getCmrCcnId() {
        return cmrCcnId;
    }

    /**
     * @param cmrCcnId the cmrCcnId to set
     */
    public void setCmrCcnId(Long cmrCcnId) {
        this.cmrCcnId = cmrCcnId;
    }

    /**
     * @return the cmrMeterId
     */
    public Long getCmrMeterId() {
        return cmrMeterId;
    }

    /**
     * @param cmrMeterId the cmrMeterId to set
     */
    public void setCmrMeterId(Long cmrMeterId) {
        this.cmrMeterId = cmrMeterId;
    }

    /**
     * @return the cmeCmsId
     */
    public Long getCmeCmsId() {
        return cmeCmsId;
    }

    /**
     * @param cmeCmsId the cmeCmsId to set
     */
    public void setCmeCmsId(Long cmeCmsId) {
        this.cmeCmsId = cmeCmsId;
    }

    /**
     * @param cmrLstReadingDate the cmrLstReadingDate to set
     */
    public void setCmrLstReadingDate(Date cmrLstReadingDate) {
        this.cmrLstReadingDate = cmrLstReadingDate;
    }

    /**
     * @return the cmrLstRdg
     */

    /**
     * @return the cpdMetStatus
     */
    public Long getCpdMetStatus() {
        return cpdMetStatus;
    }

    /**
     * @return the cmrLstRdg
     */
    public Double getCmrLstRdg() {
        return cmrLstRdg;
    }

    /**
     * @param cmrLstRdg the cmrLstRdg to set
     */
    public void setCmrLstRdg(Double cmrLstRdg) {
        this.cmrLstRdg = cmrLstRdg;
    }

    /**
     * @param cpdMetStatus the cpdMetStatus to set
     */
    public void setCpdMetStatus(Long cpdMetStatus) {
        this.cpdMetStatus = cpdMetStatus;
    }

    /**
     * @return the cpdGap
     */
    public String getCpdGap() {
        return cpdGap;
    }

    /**
     * @param cpdGap the cpdGap to set
     */
    public void setCpdGap(String cpdGap) {
        this.cpdGap = cpdGap;
    }

    /**
     * @return the cmrRdgApproved
     */
    public String getCmrRdgApproved() {
        return cmrRdgApproved;
    }

    /**
     * @param cmrRdgApproved the cmrRdgApproved to set
     */
    public void setCmrRdgApproved(String cmrRdgApproved) {
        this.cmrRdgApproved = cmrRdgApproved;
    }

    /**
     * @return the cmrDateX
     */
    public Date getCmrDateX() {
        return cmrDateX;
    }

    /**
     * @param cmrDateX the cmrDateX to set
     */
    public void setCmrDateX(Date cmrDateX) {
        this.cmrDateX = cmrDateX;
    }

    /**
     * @return the cmrDateY
     */
    public Date getCmrDateY() {
        return cmrDateY;
    }

    /**
     * @param cmrDateY the cmrDateY to set
     */
    public void setCmrDateY(Date cmrDateY) {
        this.cmrDateY = cmrDateY;
    }

    /**
     * @return the isDeleted
     */
    public String getIsDeleted() {
        return isDeleted;
    }

    /**
     * @param isDeleted the isDeleted to set
     */
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    /**
     * @return the cmrConsumption
     */
    public Double getCmrConsumption() {
        return cmrConsumption;
    }

    /**
     * @param cmrConsumption the cmrConsumption to set
     */
    public void setCmrConsumption(Double cmrConsumption) {
        this.cmrConsumption = cmrConsumption;
    }

    /**
     * @return the cmrNoOfDays
     */
    public Long getCmrNoOfDays() {
        return cmrNoOfDays;
    }

    /**
     * @param cmrNoOfDays the cmrNoOfDays to set
     */
    public void setCmrNoOfDays(Long cmrNoOfDays) {
        this.cmrNoOfDays = cmrNoOfDays;
    }

    /**
     * @return the cmrFyId
     */
    public Long getCmrFyId() {
        return cmrFyId;
    }

    /**
     * @param cmrFyId the cmrFyId to set
     */
    public void setCmrFyId(Long cmrFyId) {
        this.cmrFyId = cmrFyId;
    }

    /**
     * @return the cmrWtp
     */
    public String getCmrWtp() {
        return cmrWtp;
    }

    /**
     * @param cmrWtp the cmrWtp to set
     */
    public void setCmrWtp(String cmrWtp) {
        this.cmrWtp = cmrWtp;
    }

    /**
     * @return the cmrCycleId
     */
    public Long getCmrCycleId() {
        return cmrCycleId;
    }

    /**
     * @param cmrCycleId the cmrCycleId to set
     */
    public void setCmrCycleId(Long cmrCycleId) {
        this.cmrCycleId = cmrCycleId;
    }

    /**
     * @return the prevReadingDate
     */
    public Date getPrevReadingDate() {
        return prevReadingDate;
    }

    /**
     * @param prevReadingDate the prevReadingDate to set
     */
    public void setPrevReadingDate(Date prevReadingDate) {
        this.prevReadingDate = prevReadingDate;
    }

    /**
     * @return the cmrPerDayConsumption
     */
    public Double getCmrPerDayConsumption() {
        return cmrPerDayConsumption;
    }

    /**
     * @param cmrPerDayConsumption the cmrPerDayConsumption to set
     */
    public void setCmrPerDayConsumption(Double cmrPerDayConsumption) {
        this.cmrPerDayConsumption = cmrPerDayConsumption;
    }

    /**
     * @return the cmrConsumption2
     */
    public Double getCmrConsumption2() {
        return cmrConsumption2;
    }

    /**
     * @param cmrConsumption2 the cmrConsumption2 to set
     */
    public void setCmrConsumption2(Double cmrConsumption2) {
        this.cmrConsumption2 = cmrConsumption2;
    }

    /**
     * @return the cmrConsumption3
     */
    public Double getCmrConsumption3() {
        return cmrConsumption3;
    }

    /**
     * @param cmrConsumption3 the cmrConsumption3 to set
     */
    public void setCmrConsumption3(Double cmrConsumption3) {
        this.cmrConsumption3 = cmrConsumption3;
    }

    /**
     * @return the cmrConsumption4
     */
    public Double getCmrConsumption4() {
        return cmrConsumption4;
    }

    /**
     * @param cmrConsumption4 the cmrConsumption4 to set
     */
    public void setCmrConsumption4(Double cmrConsumption4) {
        this.cmrConsumption4 = cmrConsumption4;
    }

    /**
     * @return the cmrConsumption5
     */
    public Double getCmrConsumption5() {
        return cmrConsumption5;
    }

    /**
     * @param cmrConsumption5 the cmrConsumption5 to set
     */
    public void setCmrConsumption5(Double cmrConsumption5) {
        this.cmrConsumption5 = cmrConsumption5;
    }

    /**
     * @return the cmrConsumption6
     */
    public Double getCmrConsumption6() {
        return cmrConsumption6;
    }

    /**
     * @param cmrConsumption6 the cmrConsumption6 to set
     */
    public void setCmrConsumption6(Double cmrConsumption6) {
        this.cmrConsumption6 = cmrConsumption6;
    }

    /**
     * @return the cmrConsumption7
     */
    public Double getCmrConsumption7() {
        return cmrConsumption7;
    }

    /**
     * @param cmrConsumption7 the cmrConsumption7 to set
     */
    public void setCmrConsumption7(Double cmrConsumption7) {
        this.cmrConsumption7 = cmrConsumption7;
    }

    /**
     * @return the cmrConsumption8
     */
    public Double getCmrConsumption8() {
        return cmrConsumption8;
    }

    /**
     * @param cmrConsumption8 the cmrConsumption8 to set
     */
    public void setCmrConsumption8(Double cmrConsumption8) {
        this.cmrConsumption8 = cmrConsumption8;
    }

    /**
     * @return the cmrConsumption9
     */
    public Double getCmrConsumption9() {
        return cmrConsumption9;
    }

    /**
     * @param cmrConsumption9 the cmrConsumption9 to set
     */
    public void setCmrConsumption9(Double cmrConsumption9) {
        this.cmrConsumption9 = cmrConsumption9;
    }

    /**
     * @return the cmrConsumption10
     */
    public Double getCmrConsumption10() {
        return cmrConsumption10;
    }

    /**
     * @param cmrConsumption10 the cmrConsumption10 to set
     */
    public void setCmrConsumption10(Double cmrConsumption10) {
        this.cmrConsumption10 = cmrConsumption10;
    }

    /**
     * @return the cmrConsumption11
     */
    public Double getCmrConsumption11() {
        return cmrConsumption11;
    }

    /**
     * @param cmrConsumption11 the cmrConsumption11 to set
     */
    public void setCmrConsumption11(Double cmrConsumption11) {
        this.cmrConsumption11 = cmrConsumption11;
    }

    /**
     * @return the cmrConsumption12
     */
    public Double getCmrConsumption12() {
        return cmrConsumption12;
    }

    /**
     * @param cmrConsumption12 the cmrConsumption12 to set
     */
    public void setCmrConsumption12(Double cmrConsumption12) {
        this.cmrConsumption12 = cmrConsumption12;
    }

    /**
     * @return the cmrLstRdgDate2
     */
    public Date getCmrLstRdgDate2() {
        return cmrLstRdgDate2;
    }

    /**
     * @param cmrLstRdgDate2 the cmrLstRdgDate2 to set
     */
    public void setCmrLstRdgDate2(Date cmrLstRdgDate2) {
        this.cmrLstRdgDate2 = cmrLstRdgDate2;
    }

    /**
     * @return the cmrLstRdgDate3
     */
    public Date getCmrLstRdgDate3() {
        return cmrLstRdgDate3;
    }

    /**
     * @param cmrLstRdgDate3 the cmrLstRdgDate3 to set
     */
    public void setCmrLstRdgDate3(Date cmrLstRdgDate3) {
        this.cmrLstRdgDate3 = cmrLstRdgDate3;
    }

    /**
     * @return the cmrLstRdgDate4
     */
    public Date getCmrLstRdgDate4() {
        return cmrLstRdgDate4;
    }

    /**
     * @param cmrLstRdgDate4 the cmrLstRdgDate4 to set
     */
    public void setCmrLstRdgDate4(Date cmrLstRdgDate4) {
        this.cmrLstRdgDate4 = cmrLstRdgDate4;
    }

    /**
     * @return the cmrLstRdgDate5
     */
    public Date getCmrLstRdgDate5() {
        return cmrLstRdgDate5;
    }

    /**
     * @param cmrLstRdgDate5 the cmrLstRdgDate5 to set
     */
    public void setCmrLstRdgDate5(Date cmrLstRdgDate5) {
        this.cmrLstRdgDate5 = cmrLstRdgDate5;
    }

    /**
     * @return the cmrLstRdgDate6
     */
    public Date getCmrLstRdgDate6() {
        return cmrLstRdgDate6;
    }

    /**
     * @param cmrLstRdgDate6 the cmrLstRdgDate6 to set
     */
    public void setCmrLstRdgDate6(Date cmrLstRdgDate6) {
        this.cmrLstRdgDate6 = cmrLstRdgDate6;
    }

    /**
     * @return the cmrLstRdgDate7
     */
    public Date getCmrLstRdgDate7() {
        return cmrLstRdgDate7;
    }

    /**
     * @param cmrLstRdgDate7 the cmrLstRdgDate7 to set
     */
    public void setCmrLstRdgDate7(Date cmrLstRdgDate7) {
        this.cmrLstRdgDate7 = cmrLstRdgDate7;
    }

    /**
     * @return the cmrLstRdgDate8
     */
    public Date getCmrLstRdgDate8() {
        return cmrLstRdgDate8;
    }

    /**
     * @param cmrLstRdgDate8 the cmrLstRdgDate8 to set
     */
    public void setCmrLstRdgDate8(Date cmrLstRdgDate8) {
        this.cmrLstRdgDate8 = cmrLstRdgDate8;
    }

    /**
     * @return the cmrLstRdgDate9
     */
    public Date getCmrLstRdgDate9() {
        return cmrLstRdgDate9;
    }

    /**
     * @param cmrLstRdgDate9 the cmrLstRdgDate9 to set
     */
    public void setCmrLstRdgDate9(Date cmrLstRdgDate9) {
        this.cmrLstRdgDate9 = cmrLstRdgDate9;
    }

    /**
     * @return the cmrLstRdgDate10
     */
    public Date getCmrLstRdgDate10() {
        return cmrLstRdgDate10;
    }

    /**
     * @param cmrLstRdgDate10 the cmrLstRdgDate10 to set
     */
    public void setCmrLstRdgDate10(Date cmrLstRdgDate10) {
        this.cmrLstRdgDate10 = cmrLstRdgDate10;
    }

    /**
     * @return the cmrLstRdgDate11
     */
    public Date getCmrLstRdgDate11() {
        return cmrLstRdgDate11;
    }

    /**
     * @param cmrLstRdgDate11 the cmrLstRdgDate11 to set
     */
    public void setCmrLstRdgDate11(Date cmrLstRdgDate11) {
        this.cmrLstRdgDate11 = cmrLstRdgDate11;
    }

    /**
     * @return the cmrLstRdgDate12
     */
    public Date getCmrLstRdgDate12() {
        return cmrLstRdgDate12;
    }

    /**
     * @param cmrLstRdgDate12 the cmrLstRdgDate12 to set
     */
    public void setCmrLstRdgDate12(Date cmrLstRdgDate12) {
        this.cmrLstRdgDate12 = cmrLstRdgDate12;
    }

    /**
     * @return the cmrLstRdgDays2
     */
    public Long getCmrLstRdgDays2() {
        return cmrLstRdgDays2;
    }

    /**
     * @param cmrLstRdgDays2 the cmrLstRdgDays2 to set
     */
    public void setCmrLstRdgDays2(Long cmrLstRdgDays2) {
        this.cmrLstRdgDays2 = cmrLstRdgDays2;
    }

    /**
     * @return the cmrLstRdgDays3
     */
    public Long getCmrLstRdgDays3() {
        return cmrLstRdgDays3;
    }

    /**
     * @param cmrLstRdgDays3 the cmrLstRdgDays3 to set
     */
    public void setCmrLstRdgDays3(Long cmrLstRdgDays3) {
        this.cmrLstRdgDays3 = cmrLstRdgDays3;
    }

    /**
     * @return the cmrLstRdgDays4
     */
    public Long getCmrLstRdgDays4() {
        return cmrLstRdgDays4;
    }

    /**
     * @param cmrLstRdgDays4 the cmrLstRdgDays4 to set
     */
    public void setCmrLstRdgDays4(Long cmrLstRdgDays4) {
        this.cmrLstRdgDays4 = cmrLstRdgDays4;
    }

    /**
     * @return the cmrLstRdgDays5
     */
    public Long getCmrLstRdgDays5() {
        return cmrLstRdgDays5;
    }

    /**
     * @param cmrLstRdgDays5 the cmrLstRdgDays5 to set
     */
    public void setCmrLstRdgDays5(Long cmrLstRdgDays5) {
        this.cmrLstRdgDays5 = cmrLstRdgDays5;
    }

    /**
     * @return the cmrLstRdgDays6
     */
    public Long getCmrLstRdgDays6() {
        return cmrLstRdgDays6;
    }

    /**
     * @param cmrLstRdgDays6 the cmrLstRdgDays6 to set
     */
    public void setCmrLstRdgDays6(Long cmrLstRdgDays6) {
        this.cmrLstRdgDays6 = cmrLstRdgDays6;
    }

    /**
     * @return the cmrLstRdgDays7
     */
    public Long getCmrLstRdgDays7() {
        return cmrLstRdgDays7;
    }

    /**
     * @param cmrLstRdgDays7 the cmrLstRdgDays7 to set
     */
    public void setCmrLstRdgDays7(Long cmrLstRdgDays7) {
        this.cmrLstRdgDays7 = cmrLstRdgDays7;
    }

    /**
     * @return the cmrLstRdgDays8
     */
    public Long getCmrLstRdgDays8() {
        return cmrLstRdgDays8;
    }

    /**
     * @param cmrLstRdgDays8 the cmrLstRdgDays8 to set
     */
    public void setCmrLstRdgDays8(Long cmrLstRdgDays8) {
        this.cmrLstRdgDays8 = cmrLstRdgDays8;
    }

    /**
     * @return the cmrLstRdgDays9
     */
    public Long getCmrLstRdgDays9() {
        return cmrLstRdgDays9;
    }

    /**
     * @param cmrLstRdgDays9 the cmrLstRdgDays9 to set
     */
    public void setCmrLstRdgDays9(Long cmrLstRdgDays9) {
        this.cmrLstRdgDays9 = cmrLstRdgDays9;
    }

    /**
     * @return the cmrLstRdgDays10
     */
    public Long getCmrLstRdgDays10() {
        return cmrLstRdgDays10;
    }

    /**
     * @param cmrLstRdgDays10 the cmrLstRdgDays10 to set
     */
    public void setCmrLstRdgDays10(Long cmrLstRdgDays10) {
        this.cmrLstRdgDays10 = cmrLstRdgDays10;
    }

    /**
     * @return the cmrLstRdgDays11
     */
    public Long getCmrLstRdgDays11() {
        return cmrLstRdgDays11;
    }

    /**
     * @param cmrLstRdgDays11 the cmrLstRdgDays11 to set
     */
    public void setCmrLstRdgDays11(Long cmrLstRdgDays11) {
        this.cmrLstRdgDays11 = cmrLstRdgDays11;
    }

    /**
     * @return the cmrLstRdgDays12
     */
    public Long getCmrLstRdgDays12() {
        return cmrLstRdgDays12;
    }

    /**
     * @param cmrLstRdgDays12 the cmrLstRdgDays12 to set
     */
    public void setCmrLstRdgDays12(Long cmrLstRdgDays12) {
        this.cmrLstRdgDays12 = cmrLstRdgDays12;
    }

    /**
     * @return the cmrCycleId2
     */
    public Long getCmrCycleId2() {
        return cmrCycleId2;
    }

    /**
     * @param cmrCycleId2 the cmrCycleId2 to set
     */
    public void setCmrCycleId2(Long cmrCycleId2) {
        this.cmrCycleId2 = cmrCycleId2;
    }

    /**
     * @return the cmrCycleId3
     */
    public Long getCmrCycleId3() {
        return cmrCycleId3;
    }

    /**
     * @param cmrCycleId3 the cmrCycleId3 to set
     */
    public void setCmrCycleId3(Long cmrCycleId3) {
        this.cmrCycleId3 = cmrCycleId3;
    }

    /**
     * @return the cmrCycleId4
     */
    public Long getCmrCycleId4() {
        return cmrCycleId4;
    }

    /**
     * @param cmrCycleId4 the cmrCycleId4 to set
     */
    public void setCmrCycleId4(Long cmrCycleId4) {
        this.cmrCycleId4 = cmrCycleId4;
    }

    /**
     * @return the cmrCycleId5
     */
    public Long getCmrCycleId5() {
        return cmrCycleId5;
    }

    /**
     * @param cmrCycleId5 the cmrCycleId5 to set
     */
    public void setCmrCycleId5(Long cmrCycleId5) {
        this.cmrCycleId5 = cmrCycleId5;
    }

    /**
     * @return the cmrCycleId6
     */
    public Long getCmrCycleId6() {
        return cmrCycleId6;
    }

    /**
     * @param cmrCycleId6 the cmrCycleId6 to set
     */
    public void setCmrCycleId6(Long cmrCycleId6) {
        this.cmrCycleId6 = cmrCycleId6;
    }

    /**
     * @return the cmrCycleId7
     */
    public Long getCmrCycleId7() {
        return cmrCycleId7;
    }

    /**
     * @param cmrCycleId7 the cmrCycleId7 to set
     */
    public void setCmrCycleId7(Long cmrCycleId7) {
        this.cmrCycleId7 = cmrCycleId7;
    }

    /**
     * @return the cmrCycleId8
     */
    public Long getCmrCycleId8() {
        return cmrCycleId8;
    }

    /**
     * @param cmrCycleId8 the cmrCycleId8 to set
     */
    public void setCmrCycleId8(Long cmrCycleId8) {
        this.cmrCycleId8 = cmrCycleId8;
    }

    /**
     * @return the cmrCycleId9
     */
    public Long getCmrCycleId9() {
        return cmrCycleId9;
    }

    /**
     * @param cmrCycleId9 the cmrCycleId9 to set
     */
    public void setCmrCycleId9(Long cmrCycleId9) {
        this.cmrCycleId9 = cmrCycleId9;
    }

    /**
     * @return the cmrCycleId10
     */
    public Long getCmrCycleId10() {
        return cmrCycleId10;
    }

    /**
     * @param cmrCycleId10 the cmrCycleId10 to set
     */
    public void setCmrCycleId10(Long cmrCycleId10) {
        this.cmrCycleId10 = cmrCycleId10;
    }

    /**
     * @return the cmrCycleId11
     */
    public Long getCmrCycleId11() {
        return cmrCycleId11;
    }

    /**
     * @param cmrCycleId11 the cmrCycleId11 to set
     */
    public void setCmrCycleId11(Long cmrCycleId11) {
        this.cmrCycleId11 = cmrCycleId11;
    }

    /**
     * @return the cmrCycleId12
     */
    public Long getCmrCycleId12() {
        return cmrCycleId12;
    }

    /**
     * @param cmrCycleId12 the cmrCycleId12 to set
     */
    public void setCmrCycleId12(Long cmrCycleId12) {
        this.cmrCycleId12 = cmrCycleId12;
    }

    /**
     * @return the userId
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * @param userId the userId to set
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * @return the lmoddate
     */
    public Date getLmoddate() {
        return lmoddate;
    }

    /**
     * @param lmoddate the lmoddate to set
     */
    public void setLmoddate(Date lmoddate) {
        this.lmoddate = lmoddate;
    }

    /**
     * @return the updatedBy
     */
    public Long getUpdatedBy() {
        return updatedBy;
    }

    /**
     * @param updatedBy the updatedBy to set
     */
    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    /**
     * @return the updatedDate
     */
    public Date getUpdatedDate() {
        return updatedDate;
    }

    /**
     * @param updatedDate the updatedDate to set
     */
    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    /**
     * @return the lgIpMac
     */
    public String getLgIpMac() {
        return lgIpMac;
    }

    /**
     * @param lgIpMac the lgIpMac to set
     */
    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    /**
     * @return the lgIpMacUpd
     */
    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    /**
     * @param lgIpMacUpd the lgIpMacUpd to set
     */
    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    /**
     * @return the frquency
     */
    public Long getFrquency() {
        return frquency;
    }

    /**
     * @param frquency the frquency to set
     */
    public void setFrquency(Long frquency) {
        this.frquency = frquency;
    }

    /**
     * @return the cycle
     */
    public Long getCycle() {
        return cycle;
    }

    /**
     * @param cycle the cycle to set
     */
    public void setCycle(Long cycle) {
        this.cycle = cycle;
    }

    /**
     * @return the wardZone
     */
    public String getWardZone() {
        return wardZone;
    }

    /**
     * @param wardZone the wardZone to set
     */
    public void setWardZone(String wardZone) {
        this.wardZone = wardZone;
    }

    public String getMeterType() {
        return meterType;
    }

    public void setMeterType(String meterType) {
        this.meterType = meterType;
    }

    /**
     * @return the csCcn
     */
    public String getCsCcn() {
        return csCcn;
    }

    /**
     * @param csCcn the csCcn to set
     */
    public void setCsCcn(String csCcn) {
        this.csCcn = csCcn;
    }

    /**
     * @return the orgid
     */
    public Long getOrgid() {
        return orgid;
    }

    /**
     * @param orgid the orgid to set
     */
    public void setOrgid(Long orgid) {
        this.orgid = orgid;
    }

    /**
     * @return the prevMtrStatus
     */
    public String getPrevMtrStatus() {
        return prevMtrStatus;
    }

    /**
     * @param prevMtrStatus the prevMtrStatus to set
     */
    public void setPrevMtrStatus(String prevMtrStatus) {
        this.prevMtrStatus = prevMtrStatus;
    }

    /**
     * @return the prevGap
     */
    public String getPrevGap() {
        return prevGap;
    }

    /**
     * @param prevGap the prevGap to set
     */
    public void setPrevGap(String prevGap) {
        this.prevGap = prevGap;
    }

    /**
     * @return the folio
     */
    public Long getFolio() {
        return folio;
    }

    /**
     * @param folio the folio to set
     */
    public void setFolio(Long folio) {
        this.folio = folio;
    }

    /**
     * @return the binder
     */
    public Long getBinder() {
        return binder;
    }

    /**
     * @param binder the binder to set
     */
    public void setBinder(Long binder) {
        this.binder = binder;
    }

    /**
     * @return the mtrdImagePath
     */
    public String getMtrdImagePath() {
        return mtrdImagePath;
    }

    /**
     * @param mtrdImagePath the mtrdImagePath to set
     */
    public void setMtrdImagePath(String mtrdImagePath) {
        this.mtrdImagePath = mtrdImagePath;
    }

    /**
     * @return the mtrdImageName
     */
    public String getMtrdImageName() {
        return mtrdImageName;
    }

    /**
     * @param mtrdImageName the mtrdImageName to set
     */
    public void setMtrdImageName(String mtrdImageName) {
        this.mtrdImageName = mtrdImageName;
    }

    /**
     * @return the wardZone1
     */
    public Long getWardZone1() {
        return wardZone1;
    }

    /**
     * @param wardZone1 the wardZone1 to set
     */
    public void setWardZone1(Long wardZone1) {
        this.wardZone1 = wardZone1;
    }

    public Long getWardZone3() {
        return wardZone3;
    }

    public String getWardZone2() {
        return wardZone2;
    }

    public void setWardZone2(String wardZone2) {
        this.wardZone2 = wardZone2;
    }

    /**
     * @param wardZone3 the wardZone3 to set
     */
    public void setWardZone3(Long wardZone3) {
        this.wardZone3 = wardZone3;
    }

    /**
     * @return the wardZone4
     */
    public Long getWardZone4() {
        return wardZone4;
    }

    /**
     * @param wardZone4 the wardZone4 to set
     */
    public void setWardZone4(Long wardZone4) {
        this.wardZone4 = wardZone4;
    }

    /**
     * @return the wardZone5
     */
    public Long getWardZone5() {
        return wardZone5;
    }

    /**
     * @param wardZone5 the wardZone5 to set
     */
    public void setWardZone5(Long wardZone5) {
        this.wardZone5 = wardZone5;
    }

    /**
     * @return the csCcnStatus
     */
    public String getCsCcnStatus() {
        return csCcnStatus;
    }

    /**
     * @param csCcnStatus the csCcnStatus to set
     */
    public void setCsCcnStatus(String csCcnStatus) {
        this.csCcnStatus = csCcnStatus;
    }

    /**
     * @return the mtrRead
     */
    public Long getMtrRead() {
        return mtrRead;
    }

    /**
     * @param mtrRead the mtrRead to set
     */
    public void setMtrRead(Long mtrRead) {
        this.mtrRead = mtrRead;
    }

    /**
     * @return the cmrPrevReading
     */
    public Long getCmrPrevReading() {
        return cmrPrevReading;
    }

    /**
     * @param cmrPrevReading the cmrPrevReading to set
     */
    public void setCmrPrevReading(Long cmrPrevReading) {
        this.cmrPrevReading = cmrPrevReading;
    }

    public Long getCmrPrevRdg() {
        return cmrPrevRdg;
    }

    public void setCmrPrevRdg(Long cmrPrevRdg) {
        this.cmrPrevRdg = cmrPrevRdg;
    }

    public String getBillingFlag() {
        return billingFlag;
    }

    public void setBillingFlag(String billingFlag) {
        this.billingFlag = billingFlag;
    }

    /**
     * @return the prevDays
     */
    public Long getPrevDays() {
        return prevDays;
    }

    /**
     * @param prevDays the prevDays to set
     */
    public void setPrevDays(Long prevDays) {
        this.prevDays = prevDays;
    }

    /**
     * @return the meterCutOffDate
     */
    public Date getMeterCutOffDate() {
        return meterCutOffDate;
    }

    /**
     * @param meterCutOffDate the meterCutOffDate to set
     */
    public void setMeterCutOffDate(Date meterCutOffDate) {
        this.meterCutOffDate = meterCutOffDate;
    }

    /**
     * @return the meterRestorationDate
     */
    public Date getMeterRestorationDate() {
        return meterRestorationDate;
    }

    /**
     * @param meterRestorationDate the meterRestorationDate to set
     */
    public void setMeterRestorationDate(Date meterRestorationDate) {
        this.meterRestorationDate = meterRestorationDate;
    }

    public String getCutRestoreFlag() {
        return cutRestoreFlag;
    }

    public void setCutRestoreFlag(String cutRestoreFlag) {
        this.cutRestoreFlag = cutRestoreFlag;
    }

    public Long getCpdMetStatus1() {
        return cpdMetStatus1;
    }

    public void setCpdMetStatus1(Long cpdMetStatus1) {
        this.cpdMetStatus1 = cpdMetStatus1;
    }

    public String getPrevDate() {
        return prevDate;
    }

    public void setPrevDate(String prevDate) {
        this.prevDate = prevDate;
    }

    public Long getMokId() {
        return mokId;
    }

    public void setMokId(Long mokId) {
        this.mokId = mokId;
    }

    public Long getFinYear() {
        return finYear;
    }

    public void setFinYear(Long finYear) {
        this.finYear = finYear;
    }

    public Long getValidationForNoOfDays() {
        return validationForNoOfDays;
    }

    public void setValidationForNoOfDays(Long validationForNoOfDays) {
        this.validationForNoOfDays = validationForNoOfDays;
    }

    public Double getEstWtReq() {
        return estWtReq;
    }

    public void setEstWtReq(Double estWtReq) {
        this.estWtReq = estWtReq;
    }

    public Double getWaterCharges() {
        return waterCharges;
    }

    public void setWaterCharges(Double waterCharges) {
        this.waterCharges = waterCharges;
    }

    public Long getMeterOwner() {
        return meterOwner;
    }

    public void setMeterOwner(Long meterOwner) {
        this.meterOwner = meterOwner;
    }

    public String getSlumOrNonSlum() {
        return slumOrNonSlum;
    }

    public void setSlumOrNonSlum(String slumOrNonSlum) {
        this.slumOrNonSlum = slumOrNonSlum;
    }

    public Long getTariffGroup() {
        return tariffGroup;
    }

    public void setTariffGroup(Long tariffGroup) {
        this.tariffGroup = tariffGroup;
    }

    public String getSelectedFlag() {
        return selectedFlag;
    }

    public void setSelectedFlag(String selectedFlag) {
        this.selectedFlag = selectedFlag;
    }

    public Double getCalculatedConsumption() {
        return calculatedConsumption;
    }

    public void setCalculatedConsumption(Double calculatedConsumption) {
        this.calculatedConsumption = calculatedConsumption;
    }

    public Double getExtraConsumption() {
        return extraConsumption;
    }

    public void setExtraConsumption(Double extraConsumption) {
        this.extraConsumption = extraConsumption;
    }

    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public String getActionFlag() {
        return actionFlag;
    }

    public void setActionFlag(String actionFlag) {
        this.actionFlag = actionFlag;
    }

    public Long getBillRejectId() {
        return billRejectId;
    }

    public void setBillRejectId(Long billRejectId) {
        this.billRejectId = billRejectId;
    }

    public Long getCmrId() {
        return cmrId;
    }

    public void setCmrId(Long cmrId) {
        this.cmrId = cmrId;
    }

    public Double getBilledConsumption() {
        return billedConsumption;
    }

    public void setBilledConsumption(Double billedConsumption) {
        this.billedConsumption = billedConsumption;
    }

    public String getMeterStatus() {
        return meterStatus;
    }

    public void setMeterStatus(String meterStatus) {
        this.meterStatus = meterStatus;
    }

    public Date getCurrentAddedDate() {
        return currentAddedDate;
    }

    public void setCurrentAddedDate(Date currentAddedDate) {
        this.currentAddedDate = currentAddedDate;
    }

    public List<String> getError() {
        return error;
    }

    public void setError(List<String> error) {
        this.error = error;
    }

    public Double getMeterRent() {
        return meterRent;
    }

    public void setMeterRent(Double meterRent) {
        this.meterRent = meterRent;
    }

    public Double getAdditionalCharge() {
        return additionalCharge;
    }

    public void setAdditionalCharge(Double additionalCharge) {
        this.additionalCharge = additionalCharge;
    }

    public Double getSewerageCharge() {
        return sewerageCharge;
    }

    public void setSewerageCharge(Double sewerageCharge) {
        this.sewerageCharge = sewerageCharge;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public Long getAq9Id() {
        return aq9Id;
    }

    public void setAq9Id(Long aq9Id) {
        this.aq9Id = aq9Id;
    }

    public Long getAq8ReasonId() {
        return aq8ReasonId;
    }

    public void setAq8ReasonId(Long aq8ReasonId) {
        this.aq8ReasonId = aq8ReasonId;
    }

    public String getAq8ReasonCode() {
        return aq8ReasonCode;
    }

    public void setAq8ReasonCode(String aq8ReasonCode) {
        this.aq8ReasonCode = aq8ReasonCode;
    }

    public Long getCutId() {
        return cutId;
    }

    public void setCutId(Long cutId) {
        this.cutId = cutId;
    }

    public Long getCutReading() {
        return cutReading;
    }

    public void setCutReading(Long cutReading) {
        this.cutReading = cutReading;
    }

    public Long getRestoreReading() {
        return restoreReading;
    }

    public void setRestoreReading(Long restoreReading) {
        this.restoreReading = restoreReading;
    }

    public String getCofFlag() {
        return cofFlag;
    }

    public void setCofFlag(String cofFlag) {
        this.cofFlag = cofFlag;
    }

    public String getCycleDesc() {
        return cycleDesc;
    }

    public void setCycleDesc(String cycleDesc) {
        this.cycleDesc = cycleDesc;
    }

    public String getYearDesc() {
        return yearDesc;
    }

    public void setYearDesc(String yearDesc) {
        this.yearDesc = yearDesc;
    }

    public String getRestoreFlag() {
        return restoreFlag;
    }

    public void setRestoreFlag(String restoreFlag) {
        this.restoreFlag = restoreFlag;
    }

    public Double getMokConsumption() {
        return mokConsumption;
    }

    public void setMokConsumption(Double mokConsumption) {
        this.mokConsumption = mokConsumption;
    }

    public Double getAvgConsumption() {
        return avgConsumption;
    }

    public void setAvgConsumption(Double avgConsumption) {
        this.avgConsumption = avgConsumption;
    }

    public String getAqUpdation() {
        return aqUpdation;
    }

    public void setAqUpdation(String aqUpdation) {
        this.aqUpdation = aqUpdation;
    }

    public String getCmrLstDate() {
        return cmrLstDate;
    }

    public void setCmrLstDate(String cmrLstDate) {
        this.cmrLstDate = cmrLstDate;
    }

    public String getC01Flag() {
        return c01Flag;
    }

    public void setC01Flag(String c01Flag) {
        this.c01Flag = c01Flag;
    }

    public String getC01Flag1() {
        return c01Flag1;
    }

    public void setC01Flag1(String c01Flag1) {
        this.c01Flag1 = c01Flag1;
    }

    public Long getDummyCmrId() {
        return dummyCmrId;
    }

    public void setDummyCmrId(Long dummyCmrId) {
        this.dummyCmrId = dummyCmrId;
    }

    public String getNegativeCsmpFlag() {
        return negativeCsmpFlag;
    }

    public void setNegativeCsmpFlag(String negativeCsmpFlag) {
        this.negativeCsmpFlag = negativeCsmpFlag;
    }

    public String getDsgShortCode() {
        return dsgShortCode;
    }

    public void setDsgShortCode(String dsgShortCode) {
        this.dsgShortCode = dsgShortCode;
    }

    public Double getBillCsmpAmendment() {
        return billCsmpAmendment;
    }

    public void setBillCsmpAmendment(Double billCsmpAmendment) {
        this.billCsmpAmendment = billCsmpAmendment;
    }

    public String getCutReadingNotAvailable() {
        return cutReadingNotAvailable;
    }

    public void setCutReadingNotAvailable(String cutReadingNotAvailable) {
        this.cutReadingNotAvailable = cutReadingNotAvailable;
    }

    public String getCutStatusAfterNom() {
        return cutStatusAfterNom;
    }

    public void setCutStatusAfterNom(String cutStatusAfterNom) {
        this.cutStatusAfterNom = cutStatusAfterNom;
    }

    public String getAq8ReasonForMVP() {
        return aq8ReasonForMVP;
    }

    public void setAq8ReasonForMVP(String aq8ReasonForMVP) {
        this.aq8ReasonForMVP = aq8ReasonForMVP;
    }

    public Double getExtraCsmpAmendment() {
        return extraCsmpAmendment;
    }

    public void setExtraCsmpAmendment(Double extraCsmpAmendment) {
        this.extraCsmpAmendment = extraCsmpAmendment;
    }

    public String getAuthMsg() {
        return authMsg;
    }

    public void setAuthMsg(String authMsg) {
        this.authMsg = authMsg;
    }

	public Long getLocId() {
		return locId;
	}

	public void setLocId(Long locId) {
		this.locId = locId;
	}

	public Double getBillConsumptionIn25Per() {
		return billConsumptionIn25Per;
	}

	public void setBillConsumptionIn25Per(Double billConsumptionIn25Per) {
		this.billConsumptionIn25Per = billConsumptionIn25Per;
	}
    
    public Long getLastMokNoOfDays() {
		return lastMokNoOfDays;
	}

	public void setLastMokNoOfDays(Long lastMokNoOfDays) {
		this.lastMokNoOfDays = lastMokNoOfDays;
	}

	public Double getSurcharge() {
		return surcharge;
	}

	public void setSurcharge(Double surcharge) {
		this.surcharge = surcharge;
	}

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

	public String getGeoCodes() {
		return geoCodes;
	}

	public void setGeoCodes(String geoCodes) {
		this.geoCodes = geoCodes;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public Date getMblMeterReadingDate() {
		return mblMeterReadingDate;
	}

	public void setMblMeterReadingDate(Date mblMeterReadingDate) {
		this.mblMeterReadingDate = mblMeterReadingDate;
	}

	public String getNoOfFlats() {
		return noOfFlats;
	}

	public void setNoOfFlats(String noOfFlats) {
		this.noOfFlats = noOfFlats;
	}

	public String getOldMeterSize() {
            return oldMeterSize;
        }

        public void setOldMeterSize(String oldMeterSize) {
            this.oldMeterSize = oldMeterSize;
        }

        public String getOldMeterOwnerDesc() {
            return oldMeterOwnerDesc;
        }

        public void setOldMeterOwnerDesc(String oldMeterOwnerDesc) {
            this.oldMeterOwnerDesc = oldMeterOwnerDesc;
        }


	
    

}
