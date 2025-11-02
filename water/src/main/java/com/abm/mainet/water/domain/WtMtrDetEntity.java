package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_METER_READING")
// Define named queries here
@NamedQueries({
        @NamedQuery(name = "WtMtrDetEntity.countAll", query = "SELECT COUNT(x) FROM WtMtrDetEntity x")
})

public class WtMtrDetEntity implements Serializable {

    private static final Long serialVersionUID = 8055047672411908419L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "CMR_ID", nullable = false)
    private Long cmrId;

    @Column(name = "ORGID", nullable = false)
    private Long orgid;

    // ----------------------------------------------------------------------
    // ENTITY DATA FIELDS
    // ----------------------------------------------------------------------

    @Column(name = "CMR_CCN_ID", nullable = false)
    private Long cmrCcnId;

    @Column(name = "CMR_METER_ID", nullable = false)
    private Long cmrMeterId;

    @Column(name = "CMR_CMS_ID")
    private Long cmeCmsId;

    @Column(name = "CMR_LST_RDG_DATE")
    private Date cmrLstReadingDate;

    @Column(name = "CMR_LST_RDG")
    private Double cmrLstRdg;

    @Column(name = "CMR_CPD_MTRSTATUS")
    private Long cpdMetStatus;

    @Column(name = "CMR_CPD_GAP")
    private String cpdGap;                    // Change Column Name

    @Column(name = "CMR_RDG_APPROVED")
    private String cmrRdgApproved;

    @Column(name = "CMR_DATEX")         // NOt in use
    private Date cmrDateX;

    @Column(name = "CMR_DATEY")        // NOt in use
    private Date cmrDateY;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "CMR_CONSUMPTION")
    private Double cmrConsumption;

    @Column(name = "CMR_NOOFDAYS")
    private Long cmrNoOfDays;

    @Column(name = "CMR_FY_ID")
    private Long cmrFyId;

    @Column(name = "CMR_WTP")          // Type of period
    private String cmrWtp;

    @Column(name = "CMR_CYCLE_ID")
    private Long cmrCycleId;

    @Temporal(TemporalType.DATE)
    @Column(name = "CMR_PREV_RDG_DATE")
    private Date prevReadingDate;

    @Column(name = "CMR_PREV_RDG")
    private Double cmrPrevRdg;

    @Column(name = "CMR_PER_DAY_CONSUMPTION")         // Not in use
    private Double cmrPerDayConsumption;

    @Column(name = "CMR_CONSUMPTION2")
    private Double cmrConsumption2;

    @Column(name = "CMR_CONSUMPTION3")
    private Double cmrConsumption3;

    @Column(name = "CMR_CONSUMPTION4")
    private Double cmrConsumption4;

    @Column(name = "CMR_CONSUMPTION5")
    private Double cmrConsumption5;

    @Column(name = "CMR_CONSUMPTION6")
    private Double cmrConsumption6;

    @Column(name = "CMR_CONSUMPTION7")
    private Double cmrConsumption7;

    @Column(name = "CMR_CONSUMPTION8")
    private Double cmrConsumption8;

    @Column(name = "CMR_CONSUMPTION9")
    private Double cmrConsumption9;

    @Column(name = "CMR_CONSUMPTION10")
    private Double cmrConsumption10;

    @Column(name = "CMR_CONSUMPTION11")
    private Double cmrConsumption11;

    @Column(name = "CMR_CONSUMPTION12")
    private Double cmrConsumption12;

    @Column(name = "CMR_LST_RDG_DATE2")
    private Date cmrLstRdgDate2;

    @Column(name = "CMR_LST_RDG_DATE3")
    private Date cmrLstRdgDate3;

    @Column(name = "CMR_LST_RDG_DATE4")
    private Date cmrLstRdgDate4;

    @Column(name = "CMR_LST_RDG_DATE5")
    private Date cmrLstRdgDate5;

    @Column(name = "CMR_LST_RDG_DATE6")
    private Date cmrLstRdgDate6;

    @Column(name = "CMR_LST_RDG_DATE7")
    private Date cmrLstRdgDate7;

    @Column(name = "CMR_LST_RDG_DATE8")
    private Date cmrLstRdgDate8;

    @Column(name = "CMR_LST_RDG_DATE9")
    private Date cmrLstRdgDate9;

    @Column(name = "CMR_LST_RDG_DATE10")
    private Date cmrLstRdgDate10;

    @Column(name = "CMR_LST_RDG_DATE11")
    private Date cmrLstRdgDate11;

    @Column(name = "CMR_LST_RDG_DATE12")
    private Date cmrLstRdgDate12;

    @Column(name = "CMR_LST_RDG_DAYS2")
    private Long cmrLstRdgDays2;

    @Column(name = "CMR_LST_RDG_DAYS3")
    private Long cmrLstRdgDays3;

    @Column(name = "CMR_LST_RDG_DAYS4")
    private Long cmrLstRdgDays4;

    @Column(name = "CMR_LST_RDG_DAYS5")
    private Long cmrLstRdgDays5;

    @Column(name = "CMR_LST_RDG_DAYS6")
    private Long cmrLstRdgDays6;

    @Column(name = "CMR_LST_RDG_DAYS7")
    private Long cmrLstRdgDays7;

    @Column(name = "CMR_LST_RDG_DAYS8")
    private Long cmrLstRdgDays8;

    @Column(name = "CMR_LST_RDG_DAYS9")
    private Long cmrLstRdgDays9;

    @Column(name = "CMR_LST_RDG_DAYS10")
    private Long cmrLstRdgDays10;

    @Column(name = "CMR_LST_RDG_DAYS11")
    private Long cmrLstRdgDays11;

    @Column(name = "CMR_LST_RDG_DAYS12")
    private Long cmrLstRdgDays12;

    @Column(name = "CMR_CYCLE_ID2")
    private Long cmrCycleId2;

    @Column(name = "CMR_CYCLE_ID3")
    private Long cmrCycleId3;

    @Column(name = "CMR_CYCLE_ID4")
    private Long cmrCycleId4;

    @Column(name = "CMR_CYCLE_ID5")
    private Long cmrCycleId5;

    @Column(name = "CMR_CYCLE_ID6")
    private Long cmrCycleId6;

    @Column(name = "CMR_CYCLE_ID7")
    private Long cmrCycleId7;

    @Column(name = "CMR_CYCLE_ID8")
    private Long cmrCycleId8;

    @Column(name = "CMR_CYCLE_ID9")
    private Long cmrCycleId9;

    @Column(name = "CMR_CYCLE_ID10")
    private Long cmrCycleId10;

    @Column(name = "CMR_CYCLE_ID11")
    private Long cmrCycleId11;

    @Column(name = "CMR_CYCLE_ID12")
    private Long cmrCycleId12;

    @Column(name = "CREATED_BY")
    private Long userId;

    @Column(name = "CREATED_DATE")
    private Date lmoddate;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Column(name = "UPDATED_DATE")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC", length = 100)
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD", length = 100)
    private String lgIpMacUpd;

    @Column(name = "EXTRA_CONSUMPTION", length = 100)
    private Double extraConsumption;
    
    @Column(name = "C01FLAG", length = 1)
    private String c01Flag;
    
    @Column(name = "DELETE_REMARK", length = 200)
    private String deleteRemark;
    
    

    // ----------------------------------------------------------------------
    // ENTITY LINKS ( RELATIONSHIP )
    // ----------------------------------------------------------------------

    // ----------------------------------------------------------------------
    // Generating PK Values
    // ----------------------------------------------------------------------

   

	public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_METER_READING",
                "CMR_ID" };
    }

    // ----------------------------------------------------------------------
    // GENERATE SETTERS AND GETTERS
    // ----------------------------------------------------------------------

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
     * @return the cmrId
     */
    public Long getCmrId() {
        return cmrId;
    }

    /**
     * @param cmrId the cmrId to set
     */
    public void setCmrId(Long cmrId) {
        this.cmrId = cmrId;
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
     * @return the cmrLstReadingDate
     */
    public Date getCmrLstReadingDate() {
        return cmrLstReadingDate;
    }

    /**
     * @param cmrLstReadingDate the cmrLstReadingDate to set
     */
    public void setCmrLstReadingDate(Date cmrLstReadingDate) {
        this.cmrLstReadingDate = cmrLstReadingDate;
    }

    /**
     * @return the cpdMetStatus
     */
    public Long getCpdMetStatus() {
        return cpdMetStatus;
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
     * @return the cmrPrevRdg
     */
    public Double getCmrPrevRdg() {
        return cmrPrevRdg;
    }

    /**
     * @param cmrPrevRdg the cmrPrevRdg to set
     */
    public void setCmrPrevRdg(Double cmrPrevRdg) {
        this.cmrPrevRdg = cmrPrevRdg;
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

    public Double getExtraConsumption() {
        return extraConsumption;
    }

    public void setExtraConsumption(Double extraConsumption) {
        this.extraConsumption = extraConsumption;
    }

	public String getC01Flag() {
		return c01Flag;
	}

	public void setC01Flag(String c01Flag) {
		this.c01Flag = c01Flag;
	}
	 public String getDeleteRemark() {
			return deleteRemark;
		}

		public void setDeleteRemark(String deleteRemark) {
			this.deleteRemark = deleteRemark;
		}
}
