package com.abm.mainet.water.domain;

import java.io.Serializable;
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
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_FLOOR_DET")
@Where(clause = "isDeleted='N'")
public class TbWtP4FloorMas implements Serializable {

    private static final long serialVersionUID = 4134891266627189732L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "FLOOR_ID")
    private Long floorId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "REQ_ID")
    private TbWtP4WaterReqMas reqId;

    /*
     * @Column(name = "REQ_ID") private Long reqId;
     */

    @Column(name = "FLOOR_DESC")
    private String floor;

    @Column(name = "USAGE_TYPE1")
    private Long usage1;

    @Column(name = "USAGE_TYPE2")
    private Long usage2;

    @Column(name = "USAGE_TYPE3")
    private Long usage3;

    @Column(name = "USAGE_TYPE4")
    private Long usage4;

    @Column(name = "USAGE_TYPE5")
    private Long usage5;

    @Column(name = "INPUT_TYPES")
    private String noOfInput;

    @Column(name = "TOTAL_PER")
    private Long totalPersons;

    @Column(name = "total_val")
    private Double total;

    @Column(name = "TOTAL_LPD")
    private Double totalLpd;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "floorId", cascade = CascadeType.ALL)
    private List<TbWtFloorInputDet> inputNoDet;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_FLOOR_DET", "FLOOR_ID" };
    }

    public Long getFloorId() {
        return floorId;
    }

    public void setFloorId(Long floorId) {
        this.floorId = floorId;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public Long getUsage1() {
        return usage1;
    }

    public void setUsage1(Long usage1) {
        this.usage1 = usage1;
    }

    public Long getUsage2() {
        return usage2;
    }

    public void setUsage2(Long usage2) {
        this.usage2 = usage2;
    }

    public Long getUsage3() {
        return usage3;
    }

    public void setUsage3(Long usage3) {
        this.usage3 = usage3;
    }

    public Long getUsage4() {
        return usage4;
    }

    public void setUsage4(Long usage4) {
        this.usage4 = usage4;
    }

    public Long getUsage5() {
        return usage5;
    }

    public void setUsage5(Long usage5) {
        this.usage5 = usage5;
    }

    public String getNoOfInput() {
        return noOfInput;
    }

    public void setNoOfInput(String noOfInput) {
        this.noOfInput = noOfInput;
    }

    public Long getTotalPersons() {
        return totalPersons;
    }

    public void setTotalPersons(Long totalPersons) {
        this.totalPersons = totalPersons;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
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

    public Double getTotalLpd() {
        return totalLpd;
    }

    public void setTotalLpd(Double totalLpd) {
        this.totalLpd = totalLpd;
    }

    public TbWtP4WaterReqMas getReqId() {
        return reqId;
    }

    public void setReqId(TbWtP4WaterReqMas reqId) {
        this.reqId = reqId;
    }

    public List<TbWtFloorInputDet> getInputNoDet() {
        return inputNoDet;
    }

    public void setInputNoDet(List<TbWtFloorInputDet> inputNoDet) {
        this.inputNoDet = inputNoDet;
    }

}
