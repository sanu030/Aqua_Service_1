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
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_REQ_CALC")
@Where(clause = "isDeleted='N'")
public class TbWtP4WaterReqMas implements Serializable {

    private static final long serialVersionUID = 4512004316526964908L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "REQ_ID")
    private Long reqId;

    @Column(name = "REQ_TYPE")
    private String requirementCalType;

    @Column(name = "CALCU_TYPE_FKID")
    private Long calcuTypeFkid;
    
    @Column(name = "INPUT_FIELD_LOGIC")
    private String inputFieldLogic;

    @Column(name = "BUILD_NO")
    private String buildingNo;

    @Column(name = "WING_NM")
    private String wingName;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "reqId", cascade = CascadeType.ALL)
    private List<TbWtP4FloorMas> floorMas;

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_REQ_CALC", "REQ_ID" };
    }

    public Long getReqId() {
        return reqId;
    }

    public void setReqId(Long reqId) {
        this.reqId = reqId;
    }

    public String getRequirementCalType() {
        return requirementCalType;
    }

    public void setRequirementCalType(String requirementCalType) {
        this.requirementCalType = requirementCalType;
    }

    public String getBuildingNo() {
        return buildingNo;
    }

    public void setBuildingNo(String buildingNo) {
        this.buildingNo = buildingNo;
    }

    public String getWingName() {
        return wingName;
    }

    public void setWingName(String wingName) {
        this.wingName = wingName;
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

    public List<TbWtP4FloorMas> getFloorMas() {
        return floorMas;
    }

    public void setFloorMas(List<TbWtP4FloorMas> floorMas) {
        this.floorMas = floorMas;
    }

    public Long getCalcuTypeFkid() {
        return calcuTypeFkid;
    }

    public void setCalcuTypeFkid(Long calcuTypeFkid) {
        this.calcuTypeFkid = calcuTypeFkid;
    }

	public String getInputFieldLogic() {
		return inputFieldLogic;
	}

	public void setInputFieldLogic(String inputFieldLogic) {
		this.inputFieldLogic = inputFieldLogic;
	}

}
