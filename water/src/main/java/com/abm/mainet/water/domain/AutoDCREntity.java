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
@Table(name = "TB_WT_WATERCONN_IDN_ADCR")
public class AutoDCREntity implements Serializable {
    
    
    /**
     * 
     */
    private static final long serialVersionUID = -7185879432886799229L;   
    
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ADCR_ID", nullable = false)
    private Long adcrId;   
    
    @Column(name = "IDN_ID")
    private Long aquaUid;
    
    @Column(name = "BUI_FUNGIBLE_RESID")
    private Double buiFungibleResid;
    
    @Column(name = "BUI_FUNGIBLE_NONRESI")
    private Double buiFungibleNonResi;
    
    @Column(name = "BASEMENT_AREA_RESID")
    private Double basementAreaResId;
    
    @Column(name = "BASEMENT_AREA_NONRESID")
    private Double basementAreaNonResId;
    
    @Column(name = "COVERED_AREA_RESID")
    private Double coveredAreaResId;
    
    @Column(name = "COVERED_AREA_NONRESID")
    private Double coveredAreaNonResid; 
    
    @Column(name = "RAL1")
    private Double ral1;
    
    @Column(name = "RAL2")
    private Double ral2;
    
    @Column(name = "RAL3")
    private Double ral3;
    
    @Column(name = "RAL4")
    private Double ral4;
    
    @Column(name = "CTSNO")
    private String ctsNo;    
    
    @Column(name = "AUTODRC_UID")
    private String uid; // AUTODCR_id    
    
    @Column(name = "OC_UID")
    private String ocUid;
    
    @Column(name = "OC_DATE")
    private Date ocDate;
    
    @Column(name = "PAYMENT_FLAG")
    private String payFlag;
    
    @Column(name = "PAYMENT_DATE")
    private Date paymentDate;
    
    @Column(name = "TRENCHUPDATE_DATE")
    private Date trenchUpdateDate;
    
    @Column(name = "ROADPERMIT_FLAG")
    private String roadPermitFlag;
    
    @Column(name = "TRENCH_UID")
    private String trenchUid;
   

    public Long getAdcrId() {
        return adcrId;
    }

    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    }

    public Long getAquaUid() {
        return aquaUid;
    }

    public void setAquaUid(Long aquaUid) {
        this.aquaUid = aquaUid;
    }

    public Double getBuiFungibleResid() {
        return buiFungibleResid;
    }

    public void setBuiFungibleResid(Double buiFungibleResid) {
        this.buiFungibleResid = buiFungibleResid;
    }

    public Double getBuiFungibleNonResi() {
        return buiFungibleNonResi;
    }

    public void setBuiFungibleNonResi(Double buiFungibleNonResi) {
        this.buiFungibleNonResi = buiFungibleNonResi;
    }

    public Double getBasementAreaResId() {
        return basementAreaResId;
    }

    public void setBasementAreaResId(Double basementAreaResId) {
        this.basementAreaResId = basementAreaResId;
    }

    public Double getBasementAreaNonResId() {
        return basementAreaNonResId;
    }

    public void setBasementAreaNonResId(Double basementAreaNonResId) {
        this.basementAreaNonResId = basementAreaNonResId;
    }

    public Double getCoveredAreaResId() {
        return coveredAreaResId;
    }

    public void setCoveredAreaResId(Double coveredAreaResId) {
        this.coveredAreaResId = coveredAreaResId;
    }

    public Double getCoveredAreaNonResid() {
        return coveredAreaNonResid;
    }

    public void setCoveredAreaNonResid(Double coveredAreaNonResid) {
        this.coveredAreaNonResid = coveredAreaNonResid;
    }

    public Double getRal1() {
        return ral1;
    }

    public void setRal1(Double ral1) {
        this.ral1 = ral1;
    }

    public Double getRal2() {
        return ral2;
    }

    public void setRal2(Double ral2) {
        this.ral2 = ral2;
    }

    public Double getRal3() {
        return ral3;
    }

    public void setRal3(Double ral3) {
        this.ral3 = ral3;
    }

    public Double getRal4() {
        return ral4;
    }

    public void setRal4(Double ral4) {
        this.ral4 = ral4;
    }

    public String getCtsNo() {
        return ctsNo;
    }

    public void setCtsNo(String ctsNo) {
        this.ctsNo = ctsNo;
    }        
    
    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getOcUid() {
        return ocUid;
    }

    public void setOcUid(String ocUid) {
        this.ocUid = ocUid;
    }

    public Date getOcDate() {
        return ocDate;
    }

    public void setOcDate(Date ocDate) {
        this.ocDate = ocDate;
    }

    public String getPayFlag() {
        return payFlag;
    }

    public void setPayFlag(String payFlag) {
        this.payFlag = payFlag;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public Date getTrenchUpdateDate() {
        return trenchUpdateDate;
    }

    public void setTrenchUpdateDate(Date trenchUpdateDate) {
        this.trenchUpdateDate = trenchUpdateDate;
    }

    public String getRoadPermitFlag() {
        return roadPermitFlag;
    }

    public void setRoadPermitFlag(String roadPermitFlag) {
        this.roadPermitFlag = roadPermitFlag;
    }

    public String getTrenchUid() {
        return trenchUid;
    }

    public void setTrenchUid(String trenchUid) {
        this.trenchUid = trenchUid;
    }

    public String[] getPkValues() {

        return new String[] { "WT", "TB_WT_WATERCONN_IDN_ADCR", "ADCR_ID" };
    }

}
