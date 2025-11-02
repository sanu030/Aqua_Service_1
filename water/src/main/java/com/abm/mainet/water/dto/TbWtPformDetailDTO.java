package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import org.springframework.context.annotation.Primary;

/**
 * The persistent class for the tb_wt_pform_detail database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_pform_detail")
@NamedQuery(name = "TbWtPformDetail.findAll", query = "SELECT t FROM TbWtPformDetail t")
public class TbWtPformDetailDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "PFORM_DETAIL_ID")
    private String pformDetailId;
    @Column(name = "CHECKFLAG")
    private String checkflag;

    @Column(name = "COND_VALUE1")
    private String condValue1;

    @Column(name = "COND_VALUE10")
    private String condValue10;

    @Column(name = "COND_VALUE11")
    private String condValue11;

    @Column(name = "COND_VALUE12")
    private String condValue12;

    @Column(name = "COND_VALUE13")
    private String condValue13;

    @Column(name = "COND_VALUE14")
    private String condValue14;

    @Column(name = "COND_VALUE2")
    private String condValue2;

    @Column(name = "COND_VALUE3")
    private String condValue3;

    @Column(name = "COND_VALUE4")
    private String condValue4;

    @Column(name = "COND_VALUE5")
    private String condValue5;

    @Column(name = "COND_VALUE6")
    private String condValue6;

    @Column(name = "COND_VALUE7")
    private String condValue7;

    @Column(name = "COND_VALUE8")
    private String condValue8;

    @Column(name = "COND_VALUE9")
    private String condValue9;

    @Column(name = "DETAIL_COND_NO")
    private Long detailCondNo;

    @Column(name = "PFORM_COND_NO")
    private Long pformCondNo;

    @Column(name = "PFORMCOND_ID")
    private Long pformcondId;

    @Column(name = "PFORMSLNO")
    private String pformslno;

    @Column(name = "ISDELETED")
    private String isDeleted;

    @Column(name = "IDNNO")
    private String idnNo;

    @Column(name = "ORGID")
    private Long orgId;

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

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_pform_detail", "PFORM_DETAIL_ID" };
    }

    public String getPformDetailId() {
        return pformDetailId;
    }

    public void setPformDetailId(String pformDetailId) {
        this.pformDetailId = pformDetailId;
    }

    public String getCheckflag() {
        return checkflag;
    }

    public void setCheckflag(String checkflag) {
        this.checkflag = checkflag;
    }

    public String getCondValue1() {
        return condValue1;
    }

    public void setCondValue1(String condValue1) {
        this.condValue1 = condValue1;
    }

    public String getCondValue10() {
        return condValue10;
    }

    public void setCondValue10(String condValue10) {
        this.condValue10 = condValue10;
    }

    public String getCondValue11() {
        return condValue11;
    }

    public void setCondValue11(String condValue11) {
        this.condValue11 = condValue11;
    }

    public String getCondValue12() {
        return condValue12;
    }

    public void setCondValue12(String condValue12) {
        this.condValue12 = condValue12;
    }

    public String getCondValue13() {
        return condValue13;
    }

    public void setCondValue13(String condValue13) {
        this.condValue13 = condValue13;
    }

    public String getCondValue14() {
        return condValue14;
    }

    public void setCondValue14(String condValue14) {
        this.condValue14 = condValue14;
    }

    public String getCondValue2() {
        return condValue2;
    }

    public void setCondValue2(String condValue2) {
        this.condValue2 = condValue2;
    }

    public String getCondValue3() {
        return condValue3;
    }

    public void setCondValue3(String condValue3) {
        this.condValue3 = condValue3;
    }

    public String getCondValue4() {
        return condValue4;
    }

    public void setCondValue4(String condValue4) {
        this.condValue4 = condValue4;
    }

    public String getCondValue5() {
        return condValue5;
    }

    public void setCondValue5(String condValue5) {
        this.condValue5 = condValue5;
    }

    public String getCondValue6() {
        return condValue6;
    }

    public void setCondValue6(String condValue6) {
        this.condValue6 = condValue6;
    }

    public String getCondValue7() {
        return condValue7;
    }

    public void setCondValue7(String condValue7) {
        this.condValue7 = condValue7;
    }

    public String getCondValue8() {
        return condValue8;
    }

    public void setCondValue8(String condValue8) {
        this.condValue8 = condValue8;
    }

    public String getCondValue9() {
        return condValue9;
    }

    public void setCondValue9(String condValue9) {
        this.condValue9 = condValue9;
    }

    public Long getDetailCondNo() {
        return detailCondNo;
    }

    public void setDetailCondNo(Long detailCondNo) {
        this.detailCondNo = detailCondNo;
    }

    public Long getPformCondNo() {
        return pformCondNo;
    }

    public void setPformCondNo(Long pformCondNo) {
        this.pformCondNo = pformCondNo;
    }

    public Long getPformcondId() {
        return pformcondId;
    }

    public void setPformcondId(Long pformcondId) {
        this.pformcondId = pformcondId;
    }

    public String getPformslno() {
        return pformslno;
    }

    public void setPformslno(String pformslno) {
        this.pformslno = pformslno;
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

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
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

}