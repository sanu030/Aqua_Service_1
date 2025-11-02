package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

public class ProcessThreeOccupancyDTO implements Serializable {

    private static final long serialVersionUID = -4013128878480846875L;
    private Long occupancyId;
    private String portionWaterSupply;

    private String nocResWaterSupply;

    private String nocComWaterSupply;

    private String totalResTenperPlan;

    private String totalComTenperPlan;

    private Long ocInspectRes;

    private Long ocInspectCom;

    private String resYorN;

    private String comYorN;

    private String isDeleted;

    private String idnNo;
    private Long orgId;

    private Long createdBy;

    private Date createdDate;

    private Long updatedBy;

    private Date updatedDate;

    private String lgIpMac;

    private String lgIpMacUpd;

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

    public Long getOccupancyId() {
        return occupancyId;
    }

    public void setOccupancyId(Long occupancyId) {
        this.occupancyId = occupancyId;
    }

}
