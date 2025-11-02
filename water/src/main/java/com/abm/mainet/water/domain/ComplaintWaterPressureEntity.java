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
@Table(name = "TB_WT_RTS_WP_COMPLAINT")
public class ComplaintWaterPressureEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "COMPLAINT_ID", nullable = false)
    private Long complaintId;
    @Column(name = "CONDTN1")
    private String condtn1;
    @Column(name = "CONDTN2")
    private String condtn2;
    @Column(name = "CONDTN3")
    private String condtn3;
    @Column(name = "CONDTN4")
    private String condtn4;
    @Column(name = "CONDTN5")
    private String condtn5;
    @Column(name = "CONDTN6")
    private String condtn6;
    @Column(name = "CONDTN7")
    private String condtn7;
    @Column(name = "CONDTN8")
    private String condtn8;
    @Column(name = "CONDTN9")
    private String condtn9;
    @Column(name = "CONDTN10")
    private String condtn10;
    @Column(name = "CONDTN11")
    private String condtn11;
    @Column(name = "CONDTN12")
    private String condtn12;
    @Column(name = "CONDTN13")
    private String condtn13;
    @Column(name = "CONDTN14")
    private String condtn14;
    @Column(name = "CONDTN15")
    private String condtn15;
    @Column(name = "CONDTN16")
    private String condtn16;
    @Column(name = "CONDTN17")
    private String condtn17;
    @Column(name = "CONDTN18")
    private String condtn18;
    @Column(name = "CONDTN19")
    private String condtn19;
    @Column(name = "CONDTN20")
    private String condtn20;
    @Column(name = "CONDTN21")
    private String condtn21;
    @Column(name = "CONDTN22")
    private String condtn22;
    @Column(name = "CONDTN23")
    private String condtn23;
    @Column(name = "CONDTN24")
    private String condtn24;
    @Column(name = "TEXT1")
    private String text1;
    @Column(name = "ADC1")
    private String adc1;
    @Column(name = "ADC2")
    private String adc2;
    @Column(name = "APPLICATION_ID")
    private Long applicationId;

    @Column(name = "ISDELETED")
    private String isDeleted;
    @Column(name = "ORG_ID")
    private Long orgId;
    @Column(name = "CREATED_BY")
    private Long createdBy;
    @Column(name = "CREATED_DATE")
    private Date createdDate;
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    @Column(name = "UPDATED_DATE")
    private Date updatedDate;
    @Column(name = "LG_IP_MAC")
    private String lgIpMac;
    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_RTS_WP_COMPLAINT", "COMPLAINT_ID" };
    }

    public Long getComplaintId() {
        return complaintId;
    }

    public String getCondtn1() {
        return condtn1;
    }

    public String getCondtn2() {
        return condtn2;
    }

    public String getCondtn3() {
        return condtn3;
    }

    public String getCondtn4() {
        return condtn4;
    }

    public String getCondtn5() {
        return condtn5;
    }

    public String getCondtn6() {
        return condtn6;
    }

    public String getCondtn7() {
        return condtn7;
    }

    public String getCondtn8() {
        return condtn8;
    }

    public String getCondtn9() {
        return condtn9;
    }

    public String getCondtn10() {
        return condtn10;
    }

    public String getCondtn11() {
        return condtn11;
    }

    public String getCondtn12() {
        return condtn12;
    }

    public String getCondtn13() {
        return condtn13;
    }

    public String getCondtn14() {
        return condtn14;
    }

    public String getCondtn15() {
        return condtn15;
    }

    public String getCondtn16() {
        return condtn16;
    }

    public String getCondtn17() {
        return condtn17;
    }

    public String getCondtn18() {
        return condtn18;
    }

    public String getCondtn19() {
        return condtn19;
    }

    public String getCondtn20() {
        return condtn20;
    }

    public String getCondtn21() {
        return condtn21;
    }

    public String getCondtn22() {
        return condtn22;
    }

    public String getCondtn23() {
        return condtn23;
    }

    public String getCondtn24() {
        return condtn24;
    }

    public String getText1() {
        return text1;
    }

    public String getAdc1() {
        return adc1;
    }

    public String getAdc2() {
        return adc2;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public Long getOrgId() {
        return orgId;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public void setComplaintId(Long complaintId) {
        this.complaintId = complaintId;
    }

    public void setCondtn1(String condtn1) {
        this.condtn1 = condtn1;
    }

    public void setCondtn2(String condtn2) {
        this.condtn2 = condtn2;
    }

    public void setCondtn3(String condtn3) {
        this.condtn3 = condtn3;
    }

    public void setCondtn4(String condtn4) {
        this.condtn4 = condtn4;
    }

    public void setCondtn5(String condtn5) {
        this.condtn5 = condtn5;
    }

    public void setCondtn6(String condtn6) {
        this.condtn6 = condtn6;
    }

    public void setCondtn7(String condtn7) {
        this.condtn7 = condtn7;
    }

    public void setCondtn8(String condtn8) {
        this.condtn8 = condtn8;
    }

    public void setCondtn9(String condtn9) {
        this.condtn9 = condtn9;
    }

    public void setCondtn10(String condtn10) {
        this.condtn10 = condtn10;
    }

    public void setCondtn11(String condtn11) {
        this.condtn11 = condtn11;
    }

    public void setCondtn12(String condtn12) {
        this.condtn12 = condtn12;
    }

    public void setCondtn13(String condtn13) {
        this.condtn13 = condtn13;
    }

    public void setCondtn14(String condtn14) {
        this.condtn14 = condtn14;
    }

    public void setCondtn15(String condtn15) {
        this.condtn15 = condtn15;
    }

    public void setCondtn16(String condtn16) {
        this.condtn16 = condtn16;
    }

    public void setCondtn17(String condtn17) {
        this.condtn17 = condtn17;
    }

    public void setCondtn18(String condtn18) {
        this.condtn18 = condtn18;
    }

    public void setCondtn19(String condtn19) {
        this.condtn19 = condtn19;
    }

    public void setCondtn20(String condtn20) {
        this.condtn20 = condtn20;
    }

    public void setCondtn21(String condtn21) {
        this.condtn21 = condtn21;
    }

    public void setCondtn22(String condtn22) {
        this.condtn22 = condtn22;
    }

    public void setCondtn23(String condtn23) {
        this.condtn23 = condtn23;
    }

    public void setCondtn24(String condtn24) {
        this.condtn24 = condtn24;
    }

    public void setText1(String text1) {
        this.text1 = text1;
    }

    public void setAdc1(String adc1) {
        this.adc1 = adc1;
    }

    public void setAdc2(String adc2) {
        this.adc2 = adc2;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }
}
