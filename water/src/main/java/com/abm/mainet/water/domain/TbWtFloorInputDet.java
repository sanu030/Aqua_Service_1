package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_INPUT_DET")
@Where(clause = "isDeleted='N'")
public class TbWtFloorInputDet implements Serializable {

    private static final long serialVersionUID = 5615498217620273919L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "INPUT_ID")
    private Long inputId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FLOOR_ID")
    private TbWtP4FloorMas floorId;

    /*
     * @Column(name = "FLOOR_ID") private Long floorId;
     */
    @Column(name = "NO_OF_FLOORS")
    private Long noOfFloor;
    
    @Column(name = "NO_OF_FLATS")
    private Long noOfFlats;

    @Column(name = "INPUT_DESC")
    private String inputTypeId;

    @Column(name = "INPUT_VALUE")
    private Double input;
    
    @Column(name = "INPUTLPCD")
    private Long inputLPCD;
    
    @Column(name = "SUBTOTAL")
    private Double subTotal;

    @Column(name = "TOTAL")
    private Double total;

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
        return new String[] { "WT", "TB_WT_INPUT_DET", "INPUT_ID" };
    }

    public Long getInputId() {
        return inputId;
    }

    public void setInputId(Long inputId) {
        this.inputId = inputId;
    }

    public String getInputTypeId() {
        return inputTypeId;
    }

    public void setInputTypeId(String inputTypeId) {
        this.inputTypeId = inputTypeId;
    }

    public Double getInput() {
        return input;
    }

    public void setInput(Double input) {
        this.input = input;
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

    public TbWtP4FloorMas getFloorId() {
        return floorId;
    }

    public void setFloorId(TbWtP4FloorMas floorId) {
        this.floorId = floorId;
    }

    public Long getInputLPCD() {
        return inputLPCD;
    }

    public void setInputLPCD(Long inputLPCD) {
        this.inputLPCD = inputLPCD;
    }

    public Double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(Double subTotal) {
        this.subTotal = subTotal;
    }

	public Long getNoOfFloor() {
		return noOfFloor;
	}

	public void setNoOfFloor(Long noOfFloor) {
		this.noOfFloor = noOfFloor;
	}

	public Long getNoOfFlats() {
		return noOfFlats;
	}

	public void setNoOfFlats(Long noOfFlats) {
		this.noOfFlats = noOfFlats;
	}
    
    

}
