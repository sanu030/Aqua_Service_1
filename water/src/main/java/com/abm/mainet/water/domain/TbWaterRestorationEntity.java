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
@Table(name = "TB_WT_CCN_RESTORATION")
public class TbWaterRestorationEntity implements Serializable {

    private static final long serialVersionUID = 257273512440057885L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "REST_ID" + "", precision = 12, scale = 0, nullable = false)
    private Long restId;

    @Column(name = "REST_CUT_ID", precision = 12, scale = 0, nullable = false)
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
    private String IsDeleted;

    @Column(name = "CREATEDAT", length = 11, nullable = true)
    private Integer createdAt;

    @Column(name = "REST_IDN_ID", length = 11, nullable = true)
    private Long restIdnId;

    @Column(name = "APRV_FLAG", length = 1, nullable = true)
    private String aprvFlag;

    /* Getter And Setter Methods */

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

    public Date getLastUpdatedDateTime() {
        return lastUpdatedDateTime;
    }

    public void setLastUpdatedDateTime(Date lastUpdatedDateTime) {
        this.lastUpdatedDateTime = lastUpdatedDateTime;
    }

    public String getIsDeleted() {
        return IsDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        IsDeleted = isDeleted;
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

    public Date getLastUpdatedDate() {
        return lastUpdatedDate;
    }

    public void setLastUpdatedDate(Date lastUpdatedDate) {
        this.lastUpdatedDate = lastUpdatedDate;
    }

    public String getAprvFlag() {
        return aprvFlag;
    }

    public void setAprvFlag(String aprvFlag) {
        this.aprvFlag = aprvFlag;
    }

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_CCN_RESTORATION", "REST_ID" };
    }
}
