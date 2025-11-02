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
 * The persistent class for the tb_wt_p3_occupancy database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_p3_occupancy")
@NamedQuery(name = "TbWtP3Occupancy.findAll", query = "SELECT t FROM TbWtP3Occupancy t")
@Where(clause = "isDeleted='N'")
public class TbWtP3Occupancy implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "OCCUPANCY_ID", precision = 12, scale = 0, nullable = false)
    private Long occupancyId;

    @Column(name = "PORTION_ELIGIBLE")
    private String portionWaterSupply;
    @Column(name = "RESI_OCCUPIERS")
    private String nocResWaterSupply;
    @Column(name = "COMM_OCCUPIERS")
    private String nocComWaterSupply;
    @Column(name = "RESI_TENEMENTS")
    private String totalResTenperPlan;
    @Column(name = "COMM_TENEMENTS")
    private String totalComTenperPlan;
    @Column(name = "OCCUPANCY_FOUND_RESI")
    private Long ocInspectRes;
    @Column(name = "OCCUPANCY_FOUND_COMM")
    private Long ocInspectCom;
    @Column(name = "ELIGIB_FOR_CONN_RESI")
    private String resYorN;
    @Column(name = "ELIGIB_FOR_CONN_COMM")
    private String comYorN;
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
        return new String[] { "WT", "tb_wt_p3_occupancy",
                "OCCUPANCY_ID" };
    }

    public Long getOccupancyId() {
        return occupancyId;
    }

    public void setOccupancyId(Long occupancyId) {
        this.occupancyId = occupancyId;
    }

    public String getPortionWaterSupply() {
        return portionWaterSupply;
    }

    public void setPortionWaterSupply(String portionWaterSupply) {
        this.portionWaterSupply = portionWaterSupply;
    }

    public String getNocResWaterSupply() {
        return nocResWaterSupply;
    }

    public void setNocResWaterSupply(String nocResWaterSupply) {
        this.nocResWaterSupply = nocResWaterSupply;
    }

    public String getNocComWaterSupply() {
        return nocComWaterSupply;
    }

    public void setNocComWaterSupply(String nocComWaterSupply) {
        this.nocComWaterSupply = nocComWaterSupply;
    }

    public String getTotalResTenperPlan() {
        return totalResTenperPlan;
    }

    public void setTotalResTenperPlan(String totalResTenperPlan) {
        this.totalResTenperPlan = totalResTenperPlan;
    }

    public String getTotalComTenperPlan() {
        return totalComTenperPlan;
    }

    public void setTotalComTenperPlan(String totalComTenperPlan) {
        this.totalComTenperPlan = totalComTenperPlan;
    }

    public Long getOcInspectRes() {
        return ocInspectRes;
    }

    public void setOcInspectRes(Long ocInspectRes) {
        this.ocInspectRes = ocInspectRes;
    }

    public Long getOcInspectCom() {
        return ocInspectCom;
    }

    public void setOcInspectCom(Long ocInspectCom) {
        this.ocInspectCom = ocInspectCom;
    }

    public String getResYorN() {
        return resYorN;
    }

    public void setResYorN(String resYorN) {
        this.resYorN = resYorN;
    }

    public String getComYorN() {
        return comYorN;
    }

    public void setComYorN(String comYorN) {
        this.comYorN = comYorN;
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