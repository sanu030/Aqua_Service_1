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
@Table(name = "TB_WT_CCN_RESTORATION_APRV")
public class TbWaterRestorationApproveEntity implements Serializable {
	private static final long serialVersionUID = -3726165996083587264L;

	@Id
	@GenericGenerator(name="MyCustomGenerator",strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	@GeneratedValue(generator = "MyCustomGenerator")
	@Column(name="REST_APRV_ID" + "", precision = 12, scale = 0, nullable = false)
	private Long restAprvId;

    @Column(name = "REST_ID", precision = 12, scale = 0, nullable = false)
    private Long restId;

    @Column(name = "REST_CUT_ID", precision = 12, scale = 0, nullable = true)
    private Long restCutId;

    @Column(name = "REST_METER_ID", precision = 12, scale = 0, nullable = true)
    private Long restMeterId;

    @Column(name = "REST_REASON_AQ8_ID", precision = 12, scale = 0, nullable = true)
    private Long restReasonAq8Id;

    @Column(name = "REST_RESTORE_RDG", precision = 12, scale = 0, nullable = true)
    private Long restRestoreRdg;

    @Column(name = "REST_RESTORE_DATE", nullable = true)
    private Date restRestoreDate;

    @Column(name = "REST_SANCTION_N", length = 50, nullable = true)
    private String restSanctionN;

    @Column(name = "REST_RECEIPT_ID", length = 12, nullable = true)
    private Long restReceiptId;

    @Column(name = "CREATEDBY", length = 11, nullable = true)
    private Long createdBy;

    @Column(name = "CREATEDDATETIME", nullable = true)
    private Date createDateTime;

    @Column(name = "LASTUPDATEDBY", length = 11, nullable = true)
    private Long lastUpdatedBy;

    @Column(name = "LASTUPDATEDDATE", nullable = true)
    private Date lastUpdatedDate;

    @Column(name = "LASTUPDATEDDATETIME", nullable = true)
    private Date lastUpdatedDateTime;

    @Column(name = "ISDELETED", length = 1, nullable = true)
    private String isDeleted;

    @Column(name = "CREATEDAT", length = 11, nullable = true)
    private Integer createdAt;

    @Column(name = "REST_IDN_ID", length = 11, nullable = true)
    private Long restIdnId;

    @Column(name = "APRV_FLAG", length = 1, nullable = true)
    private String aprvFlag;

    @Column(name = "APRVBY", length = 11, nullable = true)
    private Integer aprvBy;
    
    @Column(name = "APRVDT", nullable = true)
    private Date aprvDt;

    /*new field added for New  Meter--Start */
   
    @Column(name = "METER_ID", length = 12, nullable = true)
    private Long meterId;
    
    @Column(name = "MM_MTRNO", length = 40, nullable = true)
    private String mmMtrNo;
    
    @Column(name = "MM_METER_SIZE_ID", length = 12, nullable = false)
    private Long mmMeterSizeId;
    
    @Column(name = "MM_MTRMAKE", length = 80, nullable = true)
    private String mmMtrMake;
    
    @Column(name = "MM_OWNERSHIP", length = 80, nullable = false)
    private String mmOwnership;
    
    @Column(name = "MM_MTRCOST", length = 12, nullable = true)
    private Long mmMtrCost;
    
    @Column(name = "MM_MAX_READING", length = 11, nullable = true)
    private Integer mmMaxReading;
    
    @Column(name = "MM_EDITFLG", length = 1, nullable = true)
    private String mmEditFlag;
    
    @Column(name = "MM_MANUFACTURING_YEAR_ID")
	private Long manufacturingYearId;
    /*new field added for New  Meter--End */
   
    
    /* Getter And Setter Methods */
    
    
    
    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_CCN_RESTORATION_APRV", "REST_APRV_ID" };
    }

	public Long getRestAprvId() {
		return restAprvId;
	}

	public void setRestAprvId(Long restAprvId) {
		this.restAprvId = restAprvId;
	}

	public Long getRestId() {
		return restId;
	}

	public void setRestId(Long restId) {
		this.restId = restId;
	}

	public Long getRestCutId() {
		return restCutId;
	}

	public void setRestCutId(Long restCutId) {
		this.restCutId = restCutId;
	}

	public Long getRestMeterId() {
		return restMeterId;
	}

	public void setRestMeterId(Long restMeterId) {
		this.restMeterId = restMeterId;
	}

	public Long getRestReasonAq8Id() {
		return restReasonAq8Id;
	}

	public void setRestReasonAq8Id(Long restReasonAq8Id) {
		this.restReasonAq8Id = restReasonAq8Id;
	}

	public Long getRestRestoreRdg() {
		return restRestoreRdg;
	}

	public void setRestRestoreRdg(Long restRestoreRdg) {
		this.restRestoreRdg = restRestoreRdg;
	}

	public Date getRestRestoreDate() {
		return restRestoreDate;
	}

	public void setRestRestoreDate(Date restRestoreDate) {
		this.restRestoreDate = restRestoreDate;
	}

	public String getRestSanctionN() {
		return restSanctionN;
	}

	public void setRestSanctionN(String restSanctionN) {
		this.restSanctionN = restSanctionN;
	}

	public Long getRestReceiptId() {
		return restReceiptId;
	}

	public void setRestReceiptId(Long restReceiptId) {
		this.restReceiptId = restReceiptId;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreateDateTime() {
		return createDateTime;
	}

	public void setCreateDateTime(Date createDateTime) {
		this.createDateTime = createDateTime;
	}

	public Long getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(Long lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	public Date getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}

	public void setLastUpdatedDateTime(Date lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}
	public String getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Integer getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Integer createdAt) {
		this.createdAt = createdAt;
	}

	public Long getRestIdnId() {
		return restIdnId;
	}

	public void setRestIdnId(Long restIdnId) {
		this.restIdnId = restIdnId;
	}

	public String getAprvFlag() {
		return aprvFlag;
	}

	public void setAprvFlag(String aprvFlag) {
		this.aprvFlag = aprvFlag;
	}

	public Integer getAprvBy() {
		return aprvBy;
	}

	public void setAprvBy(Integer aprvBy) {
		this.aprvBy = aprvBy;
	}

	public Date getAprvDt() {
		return aprvDt;
	}

	public void setAprvDt(Date aprvDt) {
		this.aprvDt = aprvDt;
	}

	public Long getMeterId() {
		return meterId;
	}

	public void setMeterId(Long meterId) {
		this.meterId = meterId;
	}

	public String getMmMtrNo() {
		return mmMtrNo;
	}

	public void setMmMtrNo(String mmMtrNo) {
		this.mmMtrNo = mmMtrNo;
	}

	public Long getMmMeterSizeId() {
		return mmMeterSizeId;
	}

	public void setMmMeterSizeId(Long mmMeterSizeId) {
		this.mmMeterSizeId = mmMeterSizeId;
	}

	public String getMmMtrMake() {
		return mmMtrMake;
	}

	public void setMmMtrMake(String mmMtrMake) {
		this.mmMtrMake = mmMtrMake;
	}

	public String getMmOwnership() {
		return mmOwnership;
	}

	public void setMmOwnership(String mmOwnership) {
		this.mmOwnership = mmOwnership;
	}

	public Long getMmMtrCost() {
		return mmMtrCost;
	}

	public void setMmMtrCost(Long mmMtrCost) {
		this.mmMtrCost = mmMtrCost;
	}

	public Integer getMmMaxReading() {
		return mmMaxReading;
	}

	public void setMmMaxReading(Integer mmMaxReading) {
		this.mmMaxReading = mmMaxReading;
	}

	public String getMmEditFlag() {
		return mmEditFlag;
	}

	public void setMmEditFlag(String mmEditFlag) {
		this.mmEditFlag = mmEditFlag;
	}

	public Long getManufacturingYearId() {
		return manufacturingYearId;
	}

	public void setManufacturingYearId(Long manufacturingYearId) {
		this.manufacturingYearId = manufacturingYearId;
	}
	
	
}
