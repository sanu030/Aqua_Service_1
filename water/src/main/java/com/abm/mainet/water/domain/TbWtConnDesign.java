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
 * The persistent class for the tb_wt_conn_design database table.
 * 
 */
@Primary @Entity
@Table(name = "tb_wt_conn_design")
@NamedQuery(name = "TbWtConnDesign.findAll", query = "SELECT t FROM TbWtConnDesign t")
@Where(clause = "isDeleted='N'")
public class TbWtConnDesign implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "CONN_DESIGN_ID")
    private Long connDesignId;

    @Column(name = "ANY_OTHER_CHARG")
    private Double anyOtherCharg;

    @Column(name = "BIGGER_DIA")
    private Double biggerDia;

    @Column(name = "CALCU_TYPE_FKID")
    private Long calcuTypeFkid;

    @Column(name = "CONN_DC")
    private Double connDc;

    @Column(name = "CONN_DISCON_CHARG")
    private Double connDisconCharg;

    @Column(name = "CONN_LENGTH")
    private Double connLength;

    @Column(name = "CONN_MAKING_CHARG")
    private Double connMakingCharg;

    @Column(name = "DIA_METER")
    private Double diaMeter;

    @Column(name = "EFFECTIVE_DIA")
    private Double effectiveDia;

    @Column(name = "HEAD_LOSS_IN_FEET")
    private Double headLossInFeet;

    @Column(name = "HF_IN_MTS")
    private Double hfInMts;

    @Column(name = "LD_SECURITY_DEPOSIT")
    private Double ldSecurityDeposit;

    @Column(name = "LESSER_DIA")
    private Double lesserDia;

    @Column(name = "METER_DAMAGE_CHARG")
    private Double meterDamageCharg;

    @Column(name = "METER_FIXING_CHARG")
    private Double meterFixingCharg;

    @Column(name = "METER_REMOVEL_CHARG")
    private Double meterRemovelCharg;

    @Column(name = "PENALTY_CHARG")
    private Double penaltyCharg;

    @Column(name = "PRESSURE_IN_PSI")
    private Double pressureInPsi;

    @Column(name = "REQUIRED_BIGGER_DIA")
    private Double requiredBiggerDia;

    @Column(name = "REQUIRED_LESSER_DIA")
    private Double requiredLesserDia;

    @Column(name = "SUGG_SIZE_OF_CONN")
    private String suggSizeOfConn;

    @Column(name = "SUPPLY_HRS")
    private Double supplyHrs;

    @Column(name = "TOTAL_CHARG")
    private Double totalCharg;

    @Column(name = "TOTAL_CONSTRUCTION_AREA")
    private Double totalConstructionArea;

    @Column(name = "TOTAL_PIPE_LENGTH")
    private Double totalPipeLength;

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
    
    @Column(name = "REMARK")
    private String lengthRemark;
    
    @Column(name = "METERSIZE")
    private Long meterSize;
    
    @Column(name = "PIPE_LENGTH_LMT")
    private Double pipeLengthML;
    
    @Column(name = "DISCONNECTION_REMARK")
    private String discConnRemark;

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_conn_design", "CONN_DESIGN_ID" };
    }

    public Long getConnDesignId() {
        return connDesignId;
    }

    public void setConnDesignId(Long connDesignId) {
        this.connDesignId = connDesignId;
    }

    public Double getAnyOtherCharg() {
        return anyOtherCharg;
    }

    public void setAnyOtherCharg(Double anyOtherCharg) {
        this.anyOtherCharg = anyOtherCharg;
    }

    public Double getBiggerDia() {
        return biggerDia;
    }

    public void setBiggerDia(Double biggerDia) {
        this.biggerDia = biggerDia;
    }

    public Long getCalcuTypeFkid() {
        return calcuTypeFkid;
    }

    public void setCalcuTypeFkid(Long calcuTypeFkid) {
        this.calcuTypeFkid = calcuTypeFkid;
    }

    public Double getConnDc() {
        return connDc;
    }

    public void setConnDc(Double connDc) {
        this.connDc = connDc;
    }

    public Double getConnDisconCharg() {
        return connDisconCharg;
    }

    public void setConnDisconCharg(Double connDisconCharg) {
        this.connDisconCharg = connDisconCharg;
    }

    public Double getConnLength() {
        return connLength;
    }

    public void setConnLength(Double connLength) {
        this.connLength = connLength;
    }

    public Double getConnMakingCharg() {
        return connMakingCharg;
    }

    public void setConnMakingCharg(Double connMakingCharg) {
        this.connMakingCharg = connMakingCharg;
    }

    public Double getDiaMeter() {
        return diaMeter;
    }

    public void setDiaMeter(Double diaMeter) {
        this.diaMeter = diaMeter;
    }

    public Double getEffectiveDia() {
        return effectiveDia;
    }

    public void setEffectiveDia(Double effectiveDia) {
        this.effectiveDia = effectiveDia;
    }

    public Double getHeadLossInFeet() {
        return headLossInFeet;
    }

    public void setHeadLossInFeet(Double headLossInFeet) {
        this.headLossInFeet = headLossInFeet;
    }

    public Double getHfInMts() {
        return hfInMts;
    }

    public void setHfInMts(Double hfInMts) {
        this.hfInMts = hfInMts;
    }

    public Double getLdSecurityDeposit() {
        return ldSecurityDeposit;
    }

    public void setLdSecurityDeposit(Double ldSecurityDeposit) {
        this.ldSecurityDeposit = ldSecurityDeposit;
    }

    public Double getLesserDia() {
        return lesserDia;
    }

    public void setLesserDia(Double lesserDia) {
        this.lesserDia = lesserDia;
    }

    public Double getMeterDamageCharg() {
        return meterDamageCharg;
    }

    public void setMeterDamageCharg(Double meterDamageCharg) {
        this.meterDamageCharg = meterDamageCharg;
    }

    public Double getMeterFixingCharg() {
        return meterFixingCharg;
    }

    public void setMeterFixingCharg(Double meterFixingCharg) {
        this.meterFixingCharg = meterFixingCharg;
    }

    public Double getMeterRemovelCharg() {
        return meterRemovelCharg;
    }

    public void setMeterRemovelCharg(Double meterRemovelCharg) {
        this.meterRemovelCharg = meterRemovelCharg;
    }

    public Double getPenaltyCharg() {
        return penaltyCharg;
    }

    public void setPenaltyCharg(Double penaltyCharg) {
        this.penaltyCharg = penaltyCharg;
    }

    public Double getPressureInPsi() {
        return pressureInPsi;
    }

    public void setPressureInPsi(Double pressureInPsi) {
        this.pressureInPsi = pressureInPsi;
    }

    public Double getRequiredBiggerDia() {
        return requiredBiggerDia;
    }

    public void setRequiredBiggerDia(Double requiredBiggerDia) {
        this.requiredBiggerDia = requiredBiggerDia;
    }

    public Double getRequiredLesserDia() {
        return requiredLesserDia;
    }

    public void setRequiredLesserDia(Double requiredLesserDia) {
        this.requiredLesserDia = requiredLesserDia;
    }

    public String getSuggSizeOfConn() {
        return suggSizeOfConn;
    }

    public void setSuggSizeOfConn(String suggSizeOfConn) {
        this.suggSizeOfConn = suggSizeOfConn;
    }

    public Double getSupplyHrs() {
        return supplyHrs;
    }

    public void setSupplyHrs(Double supplyHrs) {
        this.supplyHrs = supplyHrs;
    }

    public Double getTotalCharg() {
        return totalCharg;
    }

    public void setTotalCharg(Double totalCharg) {
        this.totalCharg = totalCharg;
    }

    public Double getTotalConstructionArea() {
        return totalConstructionArea;
    }

    public void setTotalConstructionArea(Double totalConstructionArea) {
        this.totalConstructionArea = totalConstructionArea;
    }

    public Double getTotalPipeLength() {
        return totalPipeLength;
    }

    public void setTotalPipeLength(Double totalPipeLength) {
        this.totalPipeLength = totalPipeLength;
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

	public String getLengthRemark() {
		return lengthRemark;
	}

	public void setLengthRemark(String lengthRemark) {
		this.lengthRemark = lengthRemark;
	}

	public Long getMeterSize() {
		return meterSize;
	}

	public void setMeterSize(Long meterSize) {
		this.meterSize = meterSize;
	}

	public Double getPipeLengthML() {
		return pipeLengthML;
	}

	public void setPipeLengthML(Double pipeLengthML) {
		this.pipeLengthML = pipeLengthML;
	}

	public String getDiscConnRemark() {
		return discConnRemark;
	}

	public void setDiscConnRemark(String discConnRemark) {
		this.discConnRemark = discConnRemark;
	}

}