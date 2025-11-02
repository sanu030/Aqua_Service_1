package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "tb_wt_compliacnce_details")
public class ComplianceDetailsEntity  implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = -8970580543262805176L;
    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "compl_id", nullable = false)
    
    private Long compId;
    @Column(name = "MAIN_M_SIZE")
    private Long mainMSize;
    @Column(name = "CONN_SIZE")
    private Long cnSize;
    @Column(name = "INTERNAL_SIZE")
    private Long internalSize;
    @Column(name = "MUNCIPLE_LIMIT_LENGTH")
    private Long muncLmtLength;
    @Column(name = "ROAD_NAME")
    private String roadName;   
    @Column(name = "REFRENCE_NO")
    private String refNo;
    @Column(name = "PFORM_NO")
    private String pformNo;
    @Column(name = "PFORM_DATE")
    private String pformDate;
    @Column(name = "METER_TYPE_FLAG")
    private String meterTypeFlag;
    @Column(name = "DISCONN_FLAG")
    private String decisionFlag;
    @Column(name = "BUILD_NO")
    private String buildNo;
    @Column(name = "METER_SIZE")
    private Long meterSize;
    @Column(name = "MAIN_DOWNTAKE")
    private String mainDwntake;
    @Column(name = "METER_TYPE")
    private String meterType;
    @Column(name = "METER_MAKE")
    private String meterMake;
    @Column(name = "METER_LOC")
    private String meterLoc;
    @Column(name = "TEST_CERTI_NO")
    private String testCNo;
    @Column(name = "CONN_FEED_PORTION")
    private String conFeedPortion;
    @Column(name = "UNDERSECTION")
    private String undersection;
    @Column(name = "REMARK")
    private String remark;    
    @Column(name = "METER_COND")
    private String meterCond;
    @Column(name = "CONN_DATE")
    private String connDate;
    @Column(name = "CONN_CODE_NO")
    private String connCodeNo;
    @Column(name = "METER_NO")
    private String meterNo;
    @Column(name = "LR")
    private String lr;
    @Column(name = "ISDELETED")
    private String isDeleted;
    @Column(name = "LG_IP_MAC")
    private String lpIpMac;
    @Column(name = "LG_IP_MAC_UPD")
    private String lpIPMacUpd;
    @Column(name = "CREATED_BY")
    private Long createdBy;
    @Column(name = "UPDATED_BY")
    private Long updatedBy;
    @Column(name = "CREATED_DATE")
    private Date createDate;
    @Column(name = "UPDATED_DATE")
    private Date updateDate;
    @Column(name = "CS_CCN")
    private String ccnNo;
    @Column(name = "NO_OF_CONS")
    private String noOfConn;
    
    
    public Long getCompId() {
        return compId;
    }
    public void setCompId(Long compId) {
        this.compId = compId;
    }
    public Long getMainMSize() {
        return mainMSize;
    }
    public void setMainMSize(Long mainMSize) {
        this.mainMSize = mainMSize;
    }
    public Long getCnSize() {
        return cnSize;
    }
    public void setCnSize(Long cnSize) {
        this.cnSize = cnSize;
    }
    public Long getInternalSize() {
        return internalSize;
    }
    public void setInternalSize(Long internalSize) {
        this.internalSize = internalSize;
    }
    public Long getMuncLmtLength() {
        return muncLmtLength;
    }
    public void setMuncLmtLength(Long muncLmtLength) {
        this.muncLmtLength = muncLmtLength;
    }
    public String getRoadName() {
        return roadName;
    }
    public void setRoadName(String roadName) {
        this.roadName = roadName;
    }
    public String getRefNo() {
        return refNo;
    }
    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }
    public String getPformNo() {
        return pformNo;
    }
    public void setPformNo(String pformNo) {
        this.pformNo = pformNo;
    }
    public String getPformDate() {
        return pformDate;
    }
    public void setPformDate(String pformDate) {
        this.pformDate = pformDate;
    }
    public String getMeterTypeFlag() {
        return meterTypeFlag;
    }
    public void setMeterTypeFlag(String meterTypeFlag) {
        this.meterTypeFlag = meterTypeFlag;
    }
    public String getBuildNo() {
        return buildNo;
    }
    public void setBuildNo(String buildNo) {
        this.buildNo = buildNo;
    }
    public Long getMeterSize() {
        return meterSize;
    }
    public void setMeterSize(Long meterSize) {
        this.meterSize = meterSize;
    }
    public String getMainDwntake() {
        return mainDwntake;
    }
    public void setMainDwntake(String mainDwntake) {
        this.mainDwntake = mainDwntake;
    }
    public String getMeterType() {
        return meterType;
    }
    public void setMeterType(String meterType) {
        this.meterType = meterType;
    }
    public String getMeterMake() {
        return meterMake;
    }
    public void setMeterMake(String meterMake) {
        this.meterMake = meterMake;
    }
    public String getMeterLoc() {
        return meterLoc;
    }
    public void setMeterLoc(String meterLoc) {
        this.meterLoc = meterLoc;
    }
    public String getTestCNo() {
        return testCNo;
    }
    public void setTestCNo(String testCNo) {
        this.testCNo = testCNo;
    }
    public String getConFeedPortion() {
        return conFeedPortion;
    }
    public void setConFeedPortion(String conFeedPortion) {
        this.conFeedPortion = conFeedPortion;
    }
    public String getUndersection() {
        return undersection;
    }
    public void setUndersection(String undersection) {
        this.undersection = undersection;
    }
    public String getRemark() {
        return remark;
    }
    public void setRemark(String remark) {
        this.remark = remark;
    }
    public String getMeterCond() {
        return meterCond;
    }
    public void setMeterCond(String meterCond) {
        this.meterCond = meterCond;
    }
    public String getConnDate() {
        return connDate;
    }
    public void setConnDate(String connDate) {
        this.connDate = connDate;
    }
    public String getConnCodeNo() {
        return connCodeNo;
    }
    public void setConnCodeNo(String connCodeNo) {
        this.connCodeNo = connCodeNo;
    }
    public String getMeterNo() {
        return meterNo;
    }
    public void setMeterNo(String meterNo) {
        this.meterNo = meterNo;
    }
    public String getLr() {
        return lr;
    }
    public void setLr(String lr) {
        this.lr = lr;
    }
    public String getIsDeleted() {
        return isDeleted;
    }
    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }
    public String getLpIpMac() {
        return lpIpMac;
    }
    public void setLpIpMac(String lpIpMac) {
        this.lpIpMac = lpIpMac;
    }
    public String getLpIPMacUpd() {
        return lpIPMacUpd;
    }
    public void setLpIPMacUpd(String lpIPMacUpd) {
        this.lpIPMacUpd = lpIPMacUpd;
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
    public Date getCreateDate() {
        return createDate;
    }
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
    public Date getUpdateDate() {
        return updateDate;
    }
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
    

    public String[] getPkValues() {
        return new String[] { "WT", "tb_wt_compliacnce_details", "compl_id" };
    }
    public String getDecisionFlag() {
        return decisionFlag;
    }
    public void setDecisionFlag(String decisionFlag) {
        this.decisionFlag = decisionFlag;
    }
    public String getCcnNo() {
        return ccnNo;
    }
    public void setCcnNo(String ccnNo) {
        this.ccnNo = ccnNo;
    }
    public String getNoOfConn() {
        return noOfConn;
    }
    public void setNoOfConn(String noOfConn) {
        this.noOfConn = noOfConn;
    }
  
 
}
