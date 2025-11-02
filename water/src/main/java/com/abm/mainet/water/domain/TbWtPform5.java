package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

/**
 * The persistent class for the tb_wt_pform5 database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_pform5")
@NamedQuery(name = "TbWtPform5.findAll", query = "SELECT t FROM TbWtPform5 t")
@Where(clause = "isDeleted='N'")
public class TbWtPform5 implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "PFORM_ID")
    private Long pformId;

    @Column(name = "CALCU_TYPE_FKID")
    private Long processFourId;

    @Column(name = "CHARGES_SECTION_1")
    private Double chargesSection1;

    @Column(name = "CHARGES_SECTION_10")
    private Double chargesSection10;

    @Column(name = "CHARGES_SECTION_11")
    private Double chargesSection11;

    @Column(name = "CHARGES_SECTION_12")
    private Double chargesSection12;

    @Column(name = "CHARGES_SECTION_13")
    private Double chargesSection13;

    @Column(name = "CHARGES_SECTION_2")
    private Double chargesSection2;

    @Column(name = "CHARGES_SECTION_3")
    private Double chargesSection3;

    @Column(name = "CHARGES_SECTION_4")
    private Double chargesSection4;

    @Column(name = "CHARGES_SECTION_5")
    private Double chargesSection5;

    @Column(name = "CHARGES_SECTION_6")
    private Double chargesSection6;

    @Column(name = "CHARGES_SECTION_7")
    private Double chargesSection7;

    @Column(name = "CHARGES_SECTION_8")
    private Double chargesSection8;

    @Column(name = "CHARGES_SECTION_9")
    private Double chargesSection9;

    @Column(name = "CHARGES_SECTION_CHRG1")
    private Long chargesSectionChrg1;

    @Column(name = "CHARGES_SECTION_CHRG2")
    private Long chargesSectionChrg2;

    @Column(name = "CHARGES_SECTION_CHRG3")
    private Long chargesSectionChrg3;

    @Column(name = "CHARGES_SECTION_CHRG4")
    private Long chargesSectionChrg4;

    @Column(name = "CHARGES_SECTION_CHRG5")
    private Long chargesSectionChrg5;

    @Column(name = "CHARGES_SECTION_CHRG6")
    private Long chargesSectionChrg6;

    @Column(name = "CHARGES_SECTION_CHRG7")
    private Long chargesSectionChrg7;

    @Column(name = "CHARGES_SECTION_CHRG8")
    private Long chargesSectionChrg8;

    @Column(name = "CHARGES_SECTION_CHRG9")
    private Long chargesSectionChrg9;

    @Column(name = "CHARGES_SECTION_CHRG10")
    private Long chargesSectionChrg10;

    @Column(name = "CHARGES_SECTION_CHRG11")
    private Long chargesSectionChrg11;

    @Column(name = "CHARGES_SECTION_CHRG12")
    private Long chargesSectionChrg12;

    @Column(name = "CHARGES_SECTION_CHRG13")
    private Long chargesSectionChrg13;

    @Column(name = "CHARGES_SECTION_ENTERABLE1")
    private Double chargesSectionEnterable1;

    @Column(name = "CHARGES_SECTION_ENTERABLE2")
    private Double chargesSectionEnterable2;

    @Column(name = "CHARGES_SECTION_ENTERABLE3")
    private Double chargesSectionEnterable3;

    @Column(name = "CHARGES_SECTION_ENTERABLE4")
    private Double chargesSectionEnterable4;

    @Column(name = "CHARGES_SECTION_LBL1")
    private Long chargesSectionLbl1;

    @Column(name = "CHARGES_SECTION_LBL2")
    private Long chargesSectionLbl2;

    @Column(name = "CHARGES_SECTION_LBL3")
    private Long chargesSectionLbl3;

    @Column(name = "CHARGES_SECTION_LBL4")
    private Long chargesSectionLbl4;

    @Column(name = "CONDITION_LABEL1")
    private String conditionLabel1;

    @Column(name = "CONDITION_LABEL2")
    private String conditionLabel2;

    @Column(name = "CONDITION_LABEL3")
    private String conditionLabel3;

    @Column(name = "CONDITION_LABEL4")
    private String conditionLabel4;

    @Column(name = "CONDITION_LABEL5")
    private String conditionLabel5;

    @Column(name = "CONDITION_LABEL6")
    private String conditionLabel6;

    @Column(name = "DOWNTAKES_UPTAKES1")
    private String downtakesUptakes1;

    @Column(name = "EARLIER_FORM_ISSUED")
    private String earlierFormIssued;

    @Column(name = "JEWW_REMARK")
    private String jewwRemark;

    @Column(name = "OUTSTANDING_DUES")
    private String outstandingDues;

    @Column(name = "PORTION_1")
    private String portion1;

    @Column(name = "PRO_RATA_A_11")
    private String proRataA11;

    @Column(name = "PRO_RATA_A_12")
    private String proRataA12;

    @Column(name = "PRO_RATA_A_13")
    private String proRataA13;

    @Column(name = "PRO_RATA_A_14")
    private String proRataA14;

    @Column(name = "PRO_RATA_A_21")
    private String proRataA21;

    @Column(name = "PRO_RATA_A_22")
    private String proRataA22;

    @Column(name = "PRO_RATA_A_23")
    private String proRataA23;

    @Column(name = "PRO_RATA_A_24")
    private String proRataA24;

    @Column(name = "PRO_RATA_A_31")
    private String proRataA31;

    @Column(name = "PRO_RATA_A_32")
    private String proRataA32;

    @Column(name = "PRO_RATA_A_33")
    private String proRataA33;

    @Column(name = "PRO_RATA_A_34")
    private String proRataA34;

    @Column(name = "PRO_RATA_A_41")
    private String proRataA41;

    @Column(name = "PRO_RATA_A_42")
    private String proRataA42;

    @Column(name = "PRO_RATA_A_43")
    private String proRataA43;

    @Column(name = "PRO_RATA_A_44")
    private String proRataA44;

    @Column(name = "PRO_RATA_A_51")
    private String proRataA51;

    @Column(name = "PRO_RATA_A_52")
    private String proRataA52;

    @Column(name = "PRO_RATA_A_53")
    private String proRataA53;

    @Column(name = "PRO_RATA_A_54")
    private String proRataA54;

    @Column(name = "PRO_RATA_B_11")
    private String proRataB11;

    @Column(name = "PRO_RATA_B_12")
    private String proRataB12;

    @Column(name = "PRO_RATA_B_13")
    private String proRataB13;

    @Column(name = "PRO_RATA_B_14")
    private String proRataB14;

    @Column(name = "PRO_RATA_B_21")
    private String proRataB21;

    @Column(name = "PRO_RATA_B_22")
    private String proRataB22;

    @Column(name = "PRO_RATA_B_23")
    private String proRataB23;

    @Column(name = "PRO_RATA_B_24")
    private String proRataB24;

    @Column(name = "PRO_RATA_B_31")
    private String proRataB31;

    @Column(name = "PRO_RATA_B_32")
    private String proRataB32;

    @Column(name = "PRO_RATA_B_33")
    private String proRataB33;

    @Column(name = "PRO_RATA_B_34")
    private String proRataB34;

    @Column(name = "PRO_RATA_B_41")
    private String proRataB41;

    @Column(name = "PRO_RATA_B_42")
    private String proRataB42;

    @Column(name = "PRO_RATA_B_43")
    private String proRataB43;

    @Column(name = "PRO_RATA_B_44")
    private String proRataB44;

    @Column(name = "PRO_RATA_B_51")
    private String proRataB51;

    @Column(name = "PRO_RATA_B_52")
    private String proRataB52;

    @Column(name = "PRO_RATA_B_53")
    private String proRataB53;

    @Column(name = "PRO_RATA_B_54")
    private String proRataB54;

    @Column(name = "PURPOSE_DESC1")
    private String purposeDesc1;

    @Column(name = "PURPOSE_DESC2")
    private String purposeDesc2;

    @Column(name = "PURPOSE_DESC3")
    private String purposeDesc3;

    @Column(name = "PURPOSE_RS1")
    private Double purposeRs1;

    @Column(name = "PURPOSE_RS2")
    private Double purposeRs2;

    @Column(name = "PURPOSE_RS3")
    private Double purposeRs3;

    @Column(name = "SECURITY_DEPOSITS_RS1")
    private Double securityDepositsRs1;

    @Column(name = "SECURITY_DEPOSITS_RS2")
    private Double securityDepositsRs2;

    @Column(name = "SECURITY_DEPOSITS_RS3")
    private Double securityDepositsRs3;

    @Column(name = "SECURITY_DEPOSITS_RS4")
    private Double securityDepositsRs4;

    @Column(name = "SECURITY_DEPOSITS_SUB_METER1")
    private String securityDepositsSubMeter1;

    @Column(name = "SECURITY_DEPOSITS_SUB_METER2")
    private String securityDepositsSubMeter2;

    @Column(name = "SECURITY_DEPOSITS_SUB_METER3")
    private String securityDepositsSubMeter3;

    @Column(name = "SECURITY_DEPOSITS_SUB_METER4")
    private String securityDepositsSubMeter4;

    @Column(name = "TAKE_RULE")
    private String takeRule;

    @Column(name = "TAKE_TANK")
    private String takeTank;

    @Column(name = "TO_CUT_OFF_WATER_1")
    private String toCutOffWater1;

    @Column(name = "TO_CUT_OFF_WATER_2")
    private String toCutOffWater2;

    @Column(name = "TO_CUT_OFF_WATER_3")
    private String toCutOffWater3;

    @Column(name = "TO_CUT_OFF_WATER_4")
    private String toCutOffWater4;

    @Column(name = "TO_CUT_OFF_WATER_5")
    private String toCutOffWater5;

    @Column(name = "TO_REGULARIZE_MM_1")
    private String toRegularizeMm1;

    @Column(name = "TO_REGULARIZE_MM_2")
    private String toRegularizeMm2;

    @Column(name = "TO_REGULARIZE_MM_3")
    private String toRegularizeMm3;

    @Column(name = "TO_REGULARIZE_MM_FOR")
    private String toRegularizeMmFor;

    @Column(name = "TO_REGULARIZE_MM_RULE")
    private String toRegularizeMmRule;

    @Column(name = "TO_RETAIN_MM_101")
    private String toRetainMm101;

    @Column(name = "TO_RETAIN_MM_102")
    private String toRetainMm102;

    @Column(name = "TO_RETAIN_MM_103")
    private String toRetainMm103;

    @Column(name = "TO_RETAIN_MM_104")
    private String toRetainMm104;

    @Column(name = "TO_RETAIN_MM_CC_NO_101")
    private String toRetainMmCcNo101;

    @Column(name = "TO_RETAIN_MM_FOR101")
    private String toRetainMmFor101;

    @Column(name = "TO_RETAIN_MM_PERIOD101")
    private String toRetainMmPeriod101;

    @Column(name = "TO_RETAIN_MM_RULE101")
    private String toRetainMmRule101;

    @Column(name = "TO_RETAIN_MM_RULE102")
    private String toRetainMmRule102;

    @Column(name = "TO_RETAIN_SECTION101")
    private String toRetainSection101;

    @Column(name = "TO_TAKE_MM_101")
    private String toTakeMm101;

    @Column(name = "TO_TAKE_MM_102")
    private String toTakeMm102;

    @Column(name = "TO_TAKE_MM_103")
    private String toTakeMm103;

    @Column(name = "TO_TAKE_MM_104")
    private String toTakeMm104;

    @Column(name = "TO_TAKE_MM_201")
    private String toTakeMm201;

    @Column(name = "TO_TAKE_MM_202")
    private String toTakeMm202;

    @Column(name = "TO_TAKE_MM_203")
    private String toTakeMm203;

    @Column(name = "TO_TAKE_MM_204")
    private String toTakeMm204;

    @Column(name = "TO_TAKE_MM_301")
    private String toTakeMm301;

    @Column(name = "TO_TAKE_MM_302")
    private String toTakeMm302;

    @Column(name = "TO_TAKE_MM_303")
    private String toTakeMm303;

    @Column(name = "TO_TAKE_MM_304")
    private String toTakeMm304;

    @Column(name = "TO_TAKE_MM_AMR301")
    private String toTakeMmAmr301;

    @Column(name = "TO_TAKE_MM_FOR101")
    private String toTakeMmFor101;

    @Column(name = "TO_TAKE_MM_FOR201")
    private String toTakeMmFor201;

    @Column(name = "TO_TAKE_MM_FOR301")
    private String toTakeMmFor301;

    @Column(name = "TO_TAKE_MM_LENGTH301")
    private String toTakeMmLength301;

    @Column(name = "TO_TAKE_MM_PERIOD201")
    private String toTakeMmPeriod201;

    @Column(name = "TO_TAKE_MM_RULE101")
    private String toTakeMmRule101;

    @Column(name = "TO_TAKE_MM_RULE201")
    private String toTakeMmRule201;

    @Column(name = "TO_TAKE_MM_RULE202")
    private String toTakeMmRule202;

    @Column(name = "TO_TAKE_MM_RULE301")
    private String toTakeMmRule301;

    @Column(name = "TO_TAKE_SECTION101")
    private String toTakeSection101;

    @Column(name = "TO_TAKE_SECTION201")
    private String toTakeSection201;

    @Column(name = "TO_TAKE_SECTION301")
    private String toTakeSection301;

    @Column(name = "TO_TAKE_MM_401")
    private String toTakeMm401;

    @Column(name = "TO_TAKE_MM_402")
    private String toTakeMm402;

    @Column(name = "TO_TAKE_MM_403")
    private String toTakeMm403;

    @Column(name = "TO_TAKE_MM_404")
    private String toTakeMm404;

    @Column(name = "TO_TAKE_MM_405")
    private String toTakeMm405;

    @Column(name = "TO_TAKE_MM_406")
    private String toTakeMm406;

    @Column(name = "TO_TAKE_MM_AMR401")
    private String toTakeMmAmr401;

    @Column(name = "TO_TAKE_MM_FOR401")
    private String toTakeMmFor401;

    @Column(name = "TO_TAKE_MM_LENGTH401")
    private String toTakeMmLength401;

    @Column(name = "TO_TAKE_MM_RULE401")
    private String toTakeMmRule401;

    @Column(name = "TO_TAKE_SECTION401")
    private String toTakeSection401;

    @Column(name = "securitydepo_labour_purpose")
    private String secDepLabPurpose;

    @Column(name = "securitydepo_labour_Rs")
    private Double secDepLabRs;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IDNNO")
    private String idnNo;

    @Column(name = "ORGID")
    private Long orgId;
    
    @Column(name = "COND_ADD")
    private String addCondition;
    
    @Column(name = "APPROVAL_DT")
    private Date approvalDate;
    
    @Column(name = "APPROVAL_BY")
    private Long approvalBy;
    
    @Column(name = "ISSUE_DT")
    private Date issuedDate;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "CREATED_DATE", columnDefinition = "datetime")
    private Date createdDate;

    @Column(name = "UPDATED_BY")
    private Long updatedBy;

    @Column(name = "UPDATED_DATE", columnDefinition = "datetime")
    private Date updatedDate;

    @Column(name = "LG_IP_MAC")
    private String lgIpMac;

    @Column(name = "LG_IP_MAC_UPD")
    private String lgIpMacUpd;

    @Column(name = "COND_NO")
    private String condNo;
    
    @Column(name = "EARLIER_PFORM_NO")
    private String earlierPformNo;
    
    @Column(name = "EARLIER_PFORM_DATE")
    private String earlierPformDate;

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_pform5", "PFORM_ID" };
    }

    public TbWtPform5() {
    }

    public Long getPformId() {
        return this.pformId;
    }

    public void setPformId(Long pformId) {
        this.pformId = pformId;
    }

    public String getConditionLabel1() {
        return this.conditionLabel1;
    }

    public void setConditionLabel1(String conditionLabel1) {
        this.conditionLabel1 = conditionLabel1;
    }

    public String getConditionLabel2() {
        return this.conditionLabel2;
    }

    public void setConditionLabel2(String conditionLabel2) {
        this.conditionLabel2 = conditionLabel2;
    }

    public String getConditionLabel3() {
        return this.conditionLabel3;
    }

    public void setConditionLabel3(String conditionLabel3) {
        this.conditionLabel3 = conditionLabel3;
    }

    public String getConditionLabel4() {
        return this.conditionLabel4;
    }

    public void setConditionLabel4(String conditionLabel4) {
        this.conditionLabel4 = conditionLabel4;
    }

    public String getConditionLabel5() {
        return this.conditionLabel5;
    }

    public void setConditionLabel5(String conditionLabel5) {
        this.conditionLabel5 = conditionLabel5;
    }

    public String getConditionLabel6() {
        return this.conditionLabel6;
    }

    public void setConditionLabel6(String conditionLabel6) {
        this.conditionLabel6 = conditionLabel6;
    }

    public Date getCreatedDate() {
        return this.createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String getDowntakesUptakes1() {
        return this.downtakesUptakes1;
    }

    public void setDowntakesUptakes1(String downtakesUptakes1) {
        this.downtakesUptakes1 = downtakesUptakes1;
    }

    public String getEarlierFormIssued() {
        return this.earlierFormIssued;
    }

    public void setEarlierFormIssued(String earlierFormIssued) {
        this.earlierFormIssued = earlierFormIssued;
    }

    public String getJewwRemark() {
        return this.jewwRemark;
    }

    public void setJewwRemark(String jewwRemark) {
        this.jewwRemark = jewwRemark;
    }

    public String getLgIpMac() {
        return this.lgIpMac;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public String getLgIpMacUpd() {
        return this.lgIpMacUpd;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public String getOutstandingDues() {
        return this.outstandingDues;
    }

    public void setOutstandingDues(String outstandingDues) {
        this.outstandingDues = outstandingDues;
    }

    public String getPortion1() {
        return this.portion1;
    }

    public void setPortion1(String portion1) {
        this.portion1 = portion1;
    }

    public String getProRataA11() {
        return this.proRataA11;
    }

    public void setProRataA11(String proRataA11) {
        this.proRataA11 = proRataA11;
    }

    public String getProRataA12() {
        return this.proRataA12;
    }

    public void setProRataA12(String proRataA12) {
        this.proRataA12 = proRataA12;
    }

    public String getProRataA13() {
        return this.proRataA13;
    }

    public void setProRataA13(String proRataA13) {
        this.proRataA13 = proRataA13;
    }

    public String getProRataA21() {
        return this.proRataA21;
    }

    public void setProRataA21(String proRataA21) {
        this.proRataA21 = proRataA21;
    }

    public String getProRataA22() {
        return this.proRataA22;
    }

    public void setProRataA22(String proRataA22) {
        this.proRataA22 = proRataA22;
    }

    public String getProRataA23() {
        return this.proRataA23;
    }

    public void setProRataA23(String proRataA23) {
        this.proRataA23 = proRataA23;
    }

    public String getProRataA24() {
        return this.proRataA24;
    }

    public void setProRataA24(String proRataA24) {
        this.proRataA24 = proRataA24;
    }

    public String getProRataA31() {
        return this.proRataA31;
    }

    public void setProRataA31(String proRataA31) {
        this.proRataA31 = proRataA31;
    }

    public String getProRataA32() {
        return this.proRataA32;
    }

    public void setProRataA32(String proRataA32) {
        this.proRataA32 = proRataA32;
    }

    public String getProRataA33() {
        return this.proRataA33;
    }

    public void setProRataA33(String proRataA33) {
        this.proRataA33 = proRataA33;
    }

    public String getProRataA34() {
        return this.proRataA34;
    }

    public void setProRataA34(String proRataA34) {
        this.proRataA34 = proRataA34;
    }

    public String getProRataA41() {
        return this.proRataA41;
    }

    public void setProRataA41(String proRataA41) {
        this.proRataA41 = proRataA41;
    }

    public String getProRataA42() {
        return this.proRataA42;
    }

    public void setProRataA42(String proRataA42) {
        this.proRataA42 = proRataA42;
    }

    public String getProRataA43() {
        return this.proRataA43;
    }

    public void setProRataA43(String proRataA43) {
        this.proRataA43 = proRataA43;
    }

    public String getProRataA44() {
        return this.proRataA44;
    }

    public void setProRataA44(String proRataA44) {
        this.proRataA44 = proRataA44;
    }

    public String getProRataA51() {
        return this.proRataA51;
    }

    public void setProRataA51(String proRataA51) {
        this.proRataA51 = proRataA51;
    }

    public String getProRataA52() {
        return this.proRataA52;
    }

    public void setProRataA52(String proRataA52) {
        this.proRataA52 = proRataA52;
    }

    public String getProRataA53() {
        return this.proRataA53;
    }

    public void setProRataA53(String proRataA53) {
        this.proRataA53 = proRataA53;
    }

    public String getProRataA54() {
        return this.proRataA54;
    }

    public void setProRataA54(String proRataA54) {
        this.proRataA54 = proRataA54;
    }

    public String getProRataB11() {
        return this.proRataB11;
    }

    public void setProRataB11(String proRataB11) {
        this.proRataB11 = proRataB11;
    }

    public String getProRataB12() {
        return this.proRataB12;
    }

    public void setProRataB12(String proRataB12) {
        this.proRataB12 = proRataB12;
    }

    public String getProRataB13() {
        return this.proRataB13;
    }

    public void setProRataB13(String proRataB13) {
        this.proRataB13 = proRataB13;
    }

    public String getProRataB14() {
        return this.proRataB14;
    }

    public void setProRataB14(String proRataB14) {
        this.proRataB14 = proRataB14;
    }

    public String getProRataB21() {
        return this.proRataB21;
    }

    public void setProRataB21(String proRataB21) {
        this.proRataB21 = proRataB21;
    }

    public String getProRataB22() {
        return this.proRataB22;
    }

    public void setProRataB22(String proRataB22) {
        this.proRataB22 = proRataB22;
    }

    public String getProRataB23() {
        return this.proRataB23;
    }

    public void setProRataB23(String proRataB23) {
        this.proRataB23 = proRataB23;
    }

    public String getProRataB24() {
        return this.proRataB24;
    }

    public void setProRataB24(String proRataB24) {
        this.proRataB24 = proRataB24;
    }

    public String getProRataB31() {
        return this.proRataB31;
    }

    public void setProRataB31(String proRataB31) {
        this.proRataB31 = proRataB31;
    }

    public String getProRataB32() {
        return this.proRataB32;
    }

    public void setProRataB32(String proRataB32) {
        this.proRataB32 = proRataB32;
    }

    public String getProRataB33() {
        return this.proRataB33;
    }

    public void setProRataB33(String proRataB33) {
        this.proRataB33 = proRataB33;
    }

    public String getProRataB34() {
        return this.proRataB34;
    }

    public void setProRataB34(String proRataB34) {
        this.proRataB34 = proRataB34;
    }

    public String getProRataB41() {
        return this.proRataB41;
    }

    public void setProRataB41(String proRataB41) {
        this.proRataB41 = proRataB41;
    }

    public String getProRataB42() {
        return this.proRataB42;
    }

    public void setProRataB42(String proRataB42) {
        this.proRataB42 = proRataB42;
    }

    public String getProRataB43() {
        return this.proRataB43;
    }

    public void setProRataB43(String proRataB43) {
        this.proRataB43 = proRataB43;
    }

    public String getProRataB44() {
        return this.proRataB44;
    }

    public void setProRataB44(String proRataB44) {
        this.proRataB44 = proRataB44;
    }

    public String getProRataB51() {
        return this.proRataB51;
    }

    public void setProRataB51(String proRataB51) {
        this.proRataB51 = proRataB51;
    }

    public String getProRataB52() {
        return this.proRataB52;
    }

    public void setProRataB52(String proRataB52) {
        this.proRataB52 = proRataB52;
    }

    public String getProRataB53() {
        return this.proRataB53;
    }

    public void setProRataB53(String proRataB53) {
        this.proRataB53 = proRataB53;
    }

    public String getProRataB54() {
        return this.proRataB54;
    }

    public void setProRataB54(String proRataB54) {
        this.proRataB54 = proRataB54;
    }

    public String getPurposeDesc1() {
        return this.purposeDesc1;
    }

    public void setPurposeDesc1(String purposeDesc1) {
        this.purposeDesc1 = purposeDesc1;
    }

    public String getPurposeDesc2() {
        return this.purposeDesc2;
    }

    public void setPurposeDesc2(String purposeDesc2) {
        this.purposeDesc2 = purposeDesc2;
    }

    public String getPurposeDesc3() {
        return this.purposeDesc3;
    }

    public void setPurposeDesc3(String purposeDesc3) {
        this.purposeDesc3 = purposeDesc3;
    }

    public String getTakeRule() {
        return this.takeRule;
    }

    public void setTakeRule(String takeRule) {
        this.takeRule = takeRule;
    }

    public String getTakeTank() {
        return this.takeTank;
    }

    public void setTakeTank(String takeTank) {
        this.takeTank = takeTank;
    }

    public String getToCutOffWater1() {
        return this.toCutOffWater1;
    }

    public void setToCutOffWater1(String toCutOffWater1) {
        this.toCutOffWater1 = toCutOffWater1;
    }

    public String getToCutOffWater2() {
        return this.toCutOffWater2;
    }

    public void setToCutOffWater2(String toCutOffWater2) {
        this.toCutOffWater2 = toCutOffWater2;
    }

    public String getToCutOffWater3() {
        return this.toCutOffWater3;
    }

    public void setToCutOffWater3(String toCutOffWater3) {
        this.toCutOffWater3 = toCutOffWater3;
    }

    public String getToCutOffWater4() {
        return this.toCutOffWater4;
    }

    public void setToCutOffWater4(String toCutOffWater4) {
        this.toCutOffWater4 = toCutOffWater4;
    }

    public String getToCutOffWater5() {
        return this.toCutOffWater5;
    }

    public void setToCutOffWater5(String toCutOffWater5) {
        this.toCutOffWater5 = toCutOffWater5;
    }

    public String getToRegularizeMm1() {
        return this.toRegularizeMm1;
    }

    public void setToRegularizeMm1(String toRegularizeMm1) {
        this.toRegularizeMm1 = toRegularizeMm1;
    }

    public String getToRegularizeMm2() {
        return this.toRegularizeMm2;
    }

    public void setToRegularizeMm2(String toRegularizeMm2) {
        this.toRegularizeMm2 = toRegularizeMm2;
    }

    public String getToRegularizeMm3() {
        return this.toRegularizeMm3;
    }

    public void setToRegularizeMm3(String toRegularizeMm3) {
        this.toRegularizeMm3 = toRegularizeMm3;
    }

    public String getToRegularizeMmFor() {
        return this.toRegularizeMmFor;
    }

    public void setToRegularizeMmFor(String toRegularizeMmFor) {
        this.toRegularizeMmFor = toRegularizeMmFor;
    }

    public String getToRegularizeMmRule() {
        return this.toRegularizeMmRule;
    }

    public void setToRegularizeMmRule(String toRegularizeMmRule) {
        this.toRegularizeMmRule = toRegularizeMmRule;
    }

    public String getToRetainMm101() {
        return this.toRetainMm101;
    }

    public void setToRetainMm101(String toRetainMm101) {
        this.toRetainMm101 = toRetainMm101;
    }

    public String getToRetainMm102() {
        return this.toRetainMm102;
    }

    public void setToRetainMm102(String toRetainMm102) {
        this.toRetainMm102 = toRetainMm102;
    }

    public String getToRetainMm103() {
        return this.toRetainMm103;
    }

    public void setToRetainMm103(String toRetainMm103) {
        this.toRetainMm103 = toRetainMm103;
    }

    public String getToRetainMm104() {
        return this.toRetainMm104;
    }

    public void setToRetainMm104(String toRetainMm104) {
        this.toRetainMm104 = toRetainMm104;
    }

    public String getToRetainMmCcNo101() {
        return this.toRetainMmCcNo101;
    }

    public void setToRetainMmCcNo101(String toRetainMmCcNo101) {
        this.toRetainMmCcNo101 = toRetainMmCcNo101;
    }

    public String getToRetainMmFor101() {
        return this.toRetainMmFor101;
    }

    public void setToRetainMmFor101(String toRetainMmFor101) {
        this.toRetainMmFor101 = toRetainMmFor101;
    }

    public String getToRetainMmPeriod101() {
        return this.toRetainMmPeriod101;
    }

    public void setToRetainMmPeriod101(String toRetainMmPeriod101) {
        this.toRetainMmPeriod101 = toRetainMmPeriod101;
    }

    public String getToRetainMmRule101() {
        return this.toRetainMmRule101;
    }

    public void setToRetainMmRule101(String toRetainMmRule101) {
        this.toRetainMmRule101 = toRetainMmRule101;
    }

    public String getToRetainMmRule102() {
        return this.toRetainMmRule102;
    }

    public void setToRetainMmRule102(String toRetainMmRule102) {
        this.toRetainMmRule102 = toRetainMmRule102;
    }

    public String getToRetainSection101() {
        return this.toRetainSection101;
    }

    public void setToRetainSection101(String toRetainSection101) {
        this.toRetainSection101 = toRetainSection101;
    }

    public String getToTakeMm101() {
        return this.toTakeMm101;
    }

    public void setToTakeMm101(String toTakeMm101) {
        this.toTakeMm101 = toTakeMm101;
    }

    public String getToTakeMm102() {
        return this.toTakeMm102;
    }

    public void setToTakeMm102(String toTakeMm102) {
        this.toTakeMm102 = toTakeMm102;
    }

    public String getToTakeMm103() {
        return this.toTakeMm103;
    }

    public void setToTakeMm103(String toTakeMm103) {
        this.toTakeMm103 = toTakeMm103;
    }

    public String getToTakeMm104() {
        return this.toTakeMm104;
    }

    public void setToTakeMm104(String toTakeMm104) {
        this.toTakeMm104 = toTakeMm104;
    }

    public String getToTakeMm201() {
        return this.toTakeMm201;
    }

    public void setToTakeMm201(String toTakeMm201) {
        this.toTakeMm201 = toTakeMm201;
    }

    public String getToTakeMm202() {
        return this.toTakeMm202;
    }

    public void setToTakeMm202(String toTakeMm202) {
        this.toTakeMm202 = toTakeMm202;
    }

    public String getToTakeMm203() {
        return this.toTakeMm203;
    }

    public void setToTakeMm203(String toTakeMm203) {
        this.toTakeMm203 = toTakeMm203;
    }

    public String getToTakeMm204() {
        return this.toTakeMm204;
    }

    public void setToTakeMm204(String toTakeMm204) {
        this.toTakeMm204 = toTakeMm204;
    }

    public String getToTakeMm301() {
        return this.toTakeMm301;
    }

    public void setToTakeMm301(String toTakeMm301) {
        this.toTakeMm301 = toTakeMm301;
    }

    public String getToTakeMm302() {
        return this.toTakeMm302;
    }

    public void setToTakeMm302(String toTakeMm302) {
        this.toTakeMm302 = toTakeMm302;
    }

    public String getToTakeMm303() {
        return this.toTakeMm303;
    }

    public void setToTakeMm303(String toTakeMm303) {
        this.toTakeMm303 = toTakeMm303;
    }

    public String getToTakeMm304() {
        return this.toTakeMm304;
    }

    public void setToTakeMm304(String toTakeMm304) {
        this.toTakeMm304 = toTakeMm304;
    }

    public String getToTakeMmAmr301() {
        return this.toTakeMmAmr301;
    }

    public void setToTakeMmAmr301(String toTakeMmAmr301) {
        this.toTakeMmAmr301 = toTakeMmAmr301;
    }

    public String getToTakeMmFor101() {
        return this.toTakeMmFor101;
    }

    public void setToTakeMmFor101(String toTakeMmFor101) {
        this.toTakeMmFor101 = toTakeMmFor101;
    }

    public String getToTakeMmFor201() {
        return this.toTakeMmFor201;
    }

    public void setToTakeMmFor201(String toTakeMmFor201) {
        this.toTakeMmFor201 = toTakeMmFor201;
    }

    public String getToTakeMmFor301() {
        return this.toTakeMmFor301;
    }

    public void setToTakeMmFor301(String toTakeMmFor301) {
        this.toTakeMmFor301 = toTakeMmFor301;
    }

    public String getToTakeMmLength301() {
        return this.toTakeMmLength301;
    }

    public void setToTakeMmLength301(String toTakeMmLength301) {
        this.toTakeMmLength301 = toTakeMmLength301;
    }

    public String getToTakeMmPeriod201() {
        return this.toTakeMmPeriod201;
    }

    public void setToTakeMmPeriod201(String toTakeMmPeriod201) {
        this.toTakeMmPeriod201 = toTakeMmPeriod201;
    }

    public String getToTakeMmRule101() {
        return this.toTakeMmRule101;
    }

    public void setToTakeMmRule101(String toTakeMmRule101) {
        this.toTakeMmRule101 = toTakeMmRule101;
    }

    public String getToTakeMmRule201() {
        return this.toTakeMmRule201;
    }

    public void setToTakeMmRule201(String toTakeMmRule201) {
        this.toTakeMmRule201 = toTakeMmRule201;
    }

    public String getToTakeMmRule202() {
        return this.toTakeMmRule202;
    }

    public void setToTakeMmRule202(String toTakeMmRule202) {
        this.toTakeMmRule202 = toTakeMmRule202;
    }

    public String getToTakeMmRule301() {
        return this.toTakeMmRule301;
    }

    public void setToTakeMmRule301(String toTakeMmRule301) {
        this.toTakeMmRule301 = toTakeMmRule301;
    }

    public String getToTakeSection101() {
        return this.toTakeSection101;
    }

    public void setToTakeSection101(String toTakeSection101) {
        this.toTakeSection101 = toTakeSection101;
    }

    public String getToTakeSection201() {
        return this.toTakeSection201;
    }

    public void setToTakeSection201(String toTakeSection201) {
        this.toTakeSection201 = toTakeSection201;
    }

    public String getToTakeSection301() {
        return this.toTakeSection301;
    }

    public void setToTakeSection301(String toTakeSection301) {
        this.toTakeSection301 = toTakeSection301;
    }

    public Date getUpdatedDate() {
        return this.updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getIdnNo() {
        return idnNo;
    }

    public void setIdnNo(String idnNo) {
        this.idnNo = idnNo;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public String getToTakeMm401() {
        return toTakeMm401;
    }

    public void setToTakeMm401(String toTakeMm401) {
        this.toTakeMm401 = toTakeMm401;
    }

    public String getToTakeMm402() {
        return toTakeMm402;
    }

    public void setToTakeMm402(String toTakeMm402) {
        this.toTakeMm402 = toTakeMm402;
    }

    public String getToTakeMm403() {
        return toTakeMm403;
    }

    public void setToTakeMm403(String toTakeMm403) {
        this.toTakeMm403 = toTakeMm403;
    }

    public String getToTakeMm404() {
        return toTakeMm404;
    }

    public void setToTakeMm404(String toTakeMm404) {
        this.toTakeMm404 = toTakeMm404;
    }

    public String getToTakeMmAmr401() {
        return toTakeMmAmr401;
    }

    public void setToTakeMmAmr401(String toTakeMmAmr401) {
        this.toTakeMmAmr401 = toTakeMmAmr401;
    }

    public String getToTakeMmFor401() {
        return toTakeMmFor401;
    }

    public void setToTakeMmFor401(String toTakeMmFor401) {
        this.toTakeMmFor401 = toTakeMmFor401;
    }

    public String getToTakeMmLength401() {
        return toTakeMmLength401;
    }

    public void setToTakeMmLength401(String toTakeMmLength401) {
        this.toTakeMmLength401 = toTakeMmLength401;
    }

    public String getToTakeMmRule401() {
        return toTakeMmRule401;
    }

    public void setToTakeMmRule401(String toTakeMmRule401) {
        this.toTakeMmRule401 = toTakeMmRule401;
    }

    public String getToTakeSection401() {
        return toTakeSection401;
    }

    public void setToTakeSection401(String toTakeSection401) {
        this.toTakeSection401 = toTakeSection401;
    }

    public String getSecDepLabPurpose() {
        return secDepLabPurpose;
    }

    public void setSecDepLabPurpose(String secDepLabPurpose) {
        this.secDepLabPurpose = secDepLabPurpose;
    }

    public Double getSecDepLabRs() {
        return secDepLabRs;
    }

    public void setSecDepLabRs(Double secDepLabRs) {
        this.secDepLabRs = secDepLabRs;
    }

    public String getCondNo() {
        return condNo;
    }

    public void setCondNo(String condNo) {
        this.condNo = condNo;
    }

    public String getToTakeMm405() {
        return toTakeMm405;
    }

    public void setToTakeMm405(String toTakeMm405) {
        this.toTakeMm405 = toTakeMm405;
    }

    public String getToTakeMm406() {
        return toTakeMm406;
    }

    public void setToTakeMm406(String toTakeMm406) {
        this.toTakeMm406 = toTakeMm406;
    }

    public String getProRataA14() {
        return proRataA14;
    }

    public void setProRataA14(String proRataA14) {
        this.proRataA14 = proRataA14;
    }

    public Long getChargesSectionChrg1() {
        return chargesSectionChrg1;
    }

    public void setChargesSectionChrg1(Long chargesSectionChrg1) {
        this.chargesSectionChrg1 = chargesSectionChrg1;
    }

    public Long getChargesSectionChrg2() {
        return chargesSectionChrg2;
    }

    public void setChargesSectionChrg2(Long chargesSectionChrg2) {
        this.chargesSectionChrg2 = chargesSectionChrg2;
    }

    public Long getChargesSectionChrg3() {
        return chargesSectionChrg3;
    }

    public void setChargesSectionChrg3(Long chargesSectionChrg3) {
        this.chargesSectionChrg3 = chargesSectionChrg3;
    }

    public Long getChargesSectionChrg4() {
        return chargesSectionChrg4;
    }

    public void setChargesSectionChrg4(Long chargesSectionChrg4) {
        this.chargesSectionChrg4 = chargesSectionChrg4;
    }

    public Long getChargesSectionChrg5() {
        return chargesSectionChrg5;
    }

    public void setChargesSectionChrg5(Long chargesSectionChrg5) {
        this.chargesSectionChrg5 = chargesSectionChrg5;
    }

    public Long getChargesSectionChrg6() {
        return chargesSectionChrg6;
    }

    public void setChargesSectionChrg6(Long chargesSectionChrg6) {
        this.chargesSectionChrg6 = chargesSectionChrg6;
    }

    public Long getChargesSectionChrg7() {
        return chargesSectionChrg7;
    }

    public void setChargesSectionChrg7(Long chargesSectionChrg7) {
        this.chargesSectionChrg7 = chargesSectionChrg7;
    }

    public Long getChargesSectionChrg8() {
        return chargesSectionChrg8;
    }

    public void setChargesSectionChrg8(Long chargesSectionChrg8) {
        this.chargesSectionChrg8 = chargesSectionChrg8;
    }

    public Long getChargesSectionChrg9() {
        return chargesSectionChrg9;
    }

    public void setChargesSectionChrg9(Long chargesSectionChrg9) {
        this.chargesSectionChrg9 = chargesSectionChrg9;
    }

    public Long getChargesSectionChrg10() {
        return chargesSectionChrg10;
    }

    public void setChargesSectionChrg10(Long chargesSectionChrg10) {
        this.chargesSectionChrg10 = chargesSectionChrg10;
    }

    public Long getChargesSectionChrg11() {
        return chargesSectionChrg11;
    }

    public void setChargesSectionChrg11(Long chargesSectionChrg11) {
        this.chargesSectionChrg11 = chargesSectionChrg11;
    }

    public Long getChargesSectionChrg12() {
        return chargesSectionChrg12;
    }

    public void setChargesSectionChrg12(Long chargesSectionChrg12) {
        this.chargesSectionChrg12 = chargesSectionChrg12;
    }

    public Long getChargesSectionChrg13() {
        return chargesSectionChrg13;
    }

    public void setChargesSectionChrg13(Long chargesSectionChrg13) {
        this.chargesSectionChrg13 = chargesSectionChrg13;
    }

    public Long getChargesSectionLbl1() {
        return chargesSectionLbl1;
    }

    public void setChargesSectionLbl1(Long chargesSectionLbl1) {
        this.chargesSectionLbl1 = chargesSectionLbl1;
    }

    public Long getChargesSectionLbl2() {
        return chargesSectionLbl2;
    }

    public void setChargesSectionLbl2(Long chargesSectionLbl2) {
        this.chargesSectionLbl2 = chargesSectionLbl2;
    }

    public Long getChargesSectionLbl3() {
        return chargesSectionLbl3;
    }

    public void setChargesSectionLbl3(Long chargesSectionLbl3) {
        this.chargesSectionLbl3 = chargesSectionLbl3;
    }

    public Long getChargesSectionLbl4() {
        return chargesSectionLbl4;
    }

    public void setChargesSectionLbl4(Long chargesSectionLbl4) {
        this.chargesSectionLbl4 = chargesSectionLbl4;
    }

    public Long getProcessFourId() {
        return processFourId;
    }

    public void setProcessFourId(Long processFourId) {
        this.processFourId = processFourId;
    }

    public Double getChargesSection1() {
        return chargesSection1;
    }

    public void setChargesSection1(Double chargesSection1) {
        this.chargesSection1 = chargesSection1;
    }

    public Double getChargesSection10() {
        return chargesSection10;
    }

    public void setChargesSection10(Double chargesSection10) {
        this.chargesSection10 = chargesSection10;
    }

    public Double getChargesSection11() {
        return chargesSection11;
    }

    public void setChargesSection11(Double chargesSection11) {
        this.chargesSection11 = chargesSection11;
    }

    public Double getChargesSection12() {
        return chargesSection12;
    }

    public void setChargesSection12(Double chargesSection12) {
        this.chargesSection12 = chargesSection12;
    }

    public Double getChargesSection13() {
        return chargesSection13;
    }

    public void setChargesSection13(Double chargesSection13) {
        this.chargesSection13 = chargesSection13;
    }

    public Double getChargesSection2() {
        return chargesSection2;
    }

    public void setChargesSection2(Double chargesSection2) {
        this.chargesSection2 = chargesSection2;
    }

    public Double getChargesSection3() {
        return chargesSection3;
    }

    public void setChargesSection3(Double chargesSection3) {
        this.chargesSection3 = chargesSection3;
    }

    public Double getChargesSection4() {
        return chargesSection4;
    }

    public void setChargesSection4(Double chargesSection4) {
        this.chargesSection4 = chargesSection4;
    }

    public Double getChargesSection5() {
        return chargesSection5;
    }

    public void setChargesSection5(Double chargesSection5) {
        this.chargesSection5 = chargesSection5;
    }

    public Double getChargesSection6() {
        return chargesSection6;
    }

    public void setChargesSection6(Double chargesSection6) {
        this.chargesSection6 = chargesSection6;
    }

    public Double getChargesSection7() {
        return chargesSection7;
    }

    public void setChargesSection7(Double chargesSection7) {
        this.chargesSection7 = chargesSection7;
    }

    public Double getChargesSection8() {
        return chargesSection8;
    }

    public void setChargesSection8(Double chargesSection8) {
        this.chargesSection8 = chargesSection8;
    }

    public Double getChargesSection9() {
        return chargesSection9;
    }

    public void setChargesSection9(Double chargesSection9) {
        this.chargesSection9 = chargesSection9;
    }

    public Double getChargesSectionEnterable1() {
        return chargesSectionEnterable1;
    }

    public void setChargesSectionEnterable1(Double chargesSectionEnterable1) {
        this.chargesSectionEnterable1 = chargesSectionEnterable1;
    }

    public Double getChargesSectionEnterable2() {
        return chargesSectionEnterable2;
    }

    public void setChargesSectionEnterable2(Double chargesSectionEnterable2) {
        this.chargesSectionEnterable2 = chargesSectionEnterable2;
    }

    public Double getChargesSectionEnterable3() {
        return chargesSectionEnterable3;
    }

    public void setChargesSectionEnterable3(Double chargesSectionEnterable3) {
        this.chargesSectionEnterable3 = chargesSectionEnterable3;
    }

    public Double getChargesSectionEnterable4() {
        return chargesSectionEnterable4;
    }

    public void setChargesSectionEnterable4(Double chargesSectionEnterable4) {
        this.chargesSectionEnterable4 = chargesSectionEnterable4;
    }

    public Double getPurposeRs1() {
        return purposeRs1;
    }

    public void setPurposeRs1(Double purposeRs1) {
        this.purposeRs1 = purposeRs1;
    }

    public Double getPurposeRs2() {
        return purposeRs2;
    }

    public void setPurposeRs2(Double purposeRs2) {
        this.purposeRs2 = purposeRs2;
    }

    public Double getPurposeRs3() {
        return purposeRs3;
    }

    public void setPurposeRs3(Double purposeRs3) {
        this.purposeRs3 = purposeRs3;
    }

    public Double getSecurityDepositsRs1() {
        return securityDepositsRs1;
    }

    public void setSecurityDepositsRs1(Double securityDepositsRs1) {
        this.securityDepositsRs1 = securityDepositsRs1;
    }

    public Double getSecurityDepositsRs2() {
        return securityDepositsRs2;
    }

    public void setSecurityDepositsRs2(Double securityDepositsRs2) {
        this.securityDepositsRs2 = securityDepositsRs2;
    }

    public Double getSecurityDepositsRs3() {
        return securityDepositsRs3;
    }

    public void setSecurityDepositsRs3(Double securityDepositsRs3) {
        this.securityDepositsRs3 = securityDepositsRs3;
    }

    public Double getSecurityDepositsRs4() {
        return securityDepositsRs4;
    }

    public void setSecurityDepositsRs4(Double securityDepositsRs4) {
        this.securityDepositsRs4 = securityDepositsRs4;
    }

    public String getSecurityDepositsSubMeter1() {
        return securityDepositsSubMeter1;
    }

    public void setSecurityDepositsSubMeter1(String securityDepositsSubMeter1) {
        this.securityDepositsSubMeter1 = securityDepositsSubMeter1;
    }

    public String getSecurityDepositsSubMeter2() {
        return securityDepositsSubMeter2;
    }

    public void setSecurityDepositsSubMeter2(String securityDepositsSubMeter2) {
        this.securityDepositsSubMeter2 = securityDepositsSubMeter2;
    }

    public String getSecurityDepositsSubMeter3() {
        return securityDepositsSubMeter3;
    }

    public void setSecurityDepositsSubMeter3(String securityDepositsSubMeter3) {
        this.securityDepositsSubMeter3 = securityDepositsSubMeter3;
    }

    public String getSecurityDepositsSubMeter4() {
        return securityDepositsSubMeter4;
    }

    public void setSecurityDepositsSubMeter4(String securityDepositsSubMeter4) {
        this.securityDepositsSubMeter4 = securityDepositsSubMeter4;
    }

	public String getAddCondition() {
		return addCondition;
	}

	public void setAddCondition(String addCondition) {
		this.addCondition = addCondition;
	}

	public Date getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(Date approvalDate) {
		this.approvalDate = approvalDate;
	}

	public Date getIssuedDate() {
		return issuedDate;
	}

	public void setIssuedDate(Date issuedDate) {
		this.issuedDate = issuedDate;
	}

	public Long getApprovalBy() {
		return approvalBy;
	}

	public void setApprovalBy(Long approvalBy) {
		this.approvalBy = approvalBy;
	}

	public String getEarlierPformNo() {
		return earlierPformNo;
	}

	public void setEarlierPformNo(String earlierPformNo) {
		this.earlierPformNo = earlierPformNo;
	}

	public String getEarlierPformDate() {
		return earlierPformDate;
	}

	public void setEarlierPformDate(String earlierPformDate) {
		this.earlierPformDate = earlierPformDate;
	}
	
	
}