package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;

public class AutoDCRRequestDTO implements Serializable {

    private static final long serialVersionUID = -7884337479188868214L;

    private Long adcrId; //    
    private String uid; // AUTODCR_id    
    private String ocUid;
    private Date ocDate;
    private String payFlag;
    private Date paymentDate;
    private Date trenchUpdateDate;    
    private String mode;
    private Long aquaUid;
    private String roadPermitFlag;
    private String trenchUid;
    private Long connectionSize;
    private String sacNo;
    private String streetName;
    private String typeOfConnection; //P,L,C
    private String usageType; //R,N
    private String ward;
    private Long mobileNo;
    private Long pinCode;
    private String emailAddress;
    private String plumberLicenceNumber;
    private String applicantAddress;
    private String applicantName;
    private Double buiFungibleResid;
    private Double buiFungibleNonResi;
    private Double basementAreaResId;
    private Double basementAreaNonResId;
    private Double coveredAreaResId;
    private Double coveredAreaNonResid;
    private Double ral1;
    private Double ral2;
    private Double ral3;
    private Double ral4;
    private String ctsNo;
    private Long applicationType;
    private String architectName;
    private String majorUseOfPlot;
    private String plotNo;
    private String plumberEmailId;
    private Long plumberMobileNumber;
    private Double totalBuiltupArea;
    private Double totalPlinthArea;
    private Double totalPlotArea;
    private String zone;
    private List<ComplianceDetailsVo> compliances = new ArrayList<>();
    private List<DocumentDetailsVO> documents= new ArrayList<>();
    
    public Long getAdcrId() {
        return adcrId;
    }
    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    } 
    public String getOcUid() {
        return ocUid;
    }
    public void setOcUid(String ocUid) {
        this.ocUid = ocUid;
    }

    public Date getOcDate() {
        return ocDate;
    }
    public void setOcDate(Date ocDate) {
        this.ocDate = ocDate;
    }
    public String getPayFlag() {
        return payFlag;
    }
    public void setPayFlag(String payFlag) {
        this.payFlag = payFlag;
    }
    public Date getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }
    public Date getTrenchUpdateDate() {
        return trenchUpdateDate;
    }
    public void setTrenchUpdateDate(Date trenchUpdateDate) {
        this.trenchUpdateDate = trenchUpdateDate;
    }
    public String getUid() {
        return uid;
    }
    public void setUid(String uid) {
        this.uid = uid;
    }
    public String getMode() {
        return mode;
    }
    public void setMode(String mode) {
        this.mode = mode;
    }
    public Long getAquaUid() {
        return aquaUid;
    }
    public void setAquaUid(Long aquaUid) {
        this.aquaUid = aquaUid;
    }
    public String getRoadPermitFlag() {
        return roadPermitFlag;
    }
    public void setRoadPermitFlag(String roadPermitFlag) {
        this.roadPermitFlag = roadPermitFlag;
    }
    public String getTrenchUid() {
        return trenchUid;
    }
    public void setTrenchUid(String trenchUid) {
        this.trenchUid = trenchUid;
    }
    public Long getConnectionSize() {
        return connectionSize;
    }
    public void setConnectionSize(Long connectionSize) {
        this.connectionSize = connectionSize;
    }
    public String getSacNo() {
        return sacNo;
    }
    public void setSacNo(String sacNo) {
        this.sacNo = sacNo;
    }
    public String getStreetName() {
        return streetName;
    }
    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }
    public String getTypeOfConnection() {
        return typeOfConnection;
    }
    public void setTypeOfConnection(String typeOfConnection) {
        this.typeOfConnection = typeOfConnection;
    }
    public String getUsageType() {
        return usageType;
    }
    public void setUsageType(String usageType) {
        this.usageType = usageType;
    }
    public String getWard() {
        return ward;
    }
    public void setWard(String ward) {
        this.ward = ward;
    }
    public Long getMobileNo() {
        return mobileNo;
    }
    public void setMobileNo(Long mobileNo) {
        this.mobileNo = mobileNo;
    }
    public Long getPinCode() {
        return pinCode;
    }
    public void setPinCode(Long pinCode) {
        this.pinCode = pinCode;
    }
    public String getEmailAddress() {
        return emailAddress;
    }
    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }
    public String getPlumberLicenceNumber() {
        return plumberLicenceNumber;
    }
    public void setPlumberLicenceNumber(String plumberLicenceNumber) {
        this.plumberLicenceNumber = plumberLicenceNumber;
    }
    public String getApplicantAddress() {
        return applicantAddress;
    }
    public void setApplicantAddress(String applicantAddress) {
        this.applicantAddress = applicantAddress;
    }
    public String getApplicantName() {
        return applicantName;
    }
    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }
    public Double getBuiFungibleResid() {
        return buiFungibleResid;
    }
    public void setBuiFungibleResid(Double buiFungibleResid) {
        this.buiFungibleResid = buiFungibleResid;
    }
    public Double getBuiFungibleNonResi() {
        return buiFungibleNonResi;
    }
    public void setBuiFungibleNonResi(Double buiFungibleNonResi) {
        this.buiFungibleNonResi = buiFungibleNonResi;
    }
    public Double getBasementAreaResId() {
        return basementAreaResId;
    }
    public void setBasementAreaResId(Double basementAreaResId) {
        this.basementAreaResId = basementAreaResId;
    }
    public Double getBasementAreaNonResId() {
        return basementAreaNonResId;
    }
    public void setBasementAreaNonResId(Double basementAreaNonResId) {
        this.basementAreaNonResId = basementAreaNonResId;
    }
    public Double getCoveredAreaResId() {
        return coveredAreaResId;
    }
    public void setCoveredAreaResId(Double coveredAreaResId) {
        this.coveredAreaResId = coveredAreaResId;
    }
    public Double getCoveredAreaNonResid() {
        return coveredAreaNonResid;
    }
    public void setCoveredAreaNonResid(Double coveredAreaNonResid) {
        this.coveredAreaNonResid = coveredAreaNonResid;
    }
    public Double getRal1() {
        return ral1;
    }
    public void setRal1(Double ral1) {
        this.ral1 = ral1;
    }
    public Double getRal2() {
        return ral2;
    }
    public void setRal2(Double ral2) {
        this.ral2 = ral2;
    }
    public Double getRal3() {
        return ral3;
    }
    public void setRal3(Double ral3) {
        this.ral3 = ral3;
    }
    public Double getRal4() {
        return ral4;
    }
    public void setRal4(Double ral4) {
        this.ral4 = ral4;
    }
    public String getCtsNo() {
        return ctsNo;
    }
    public void setCtsNo(String ctsNo) {
        this.ctsNo = ctsNo;
    }
    public Long getApplicationType() {
        return applicationType;
    }
    public void setApplicationType(Long applicationType) {
        this.applicationType = applicationType;
    }
    public String getArchitectName() {
        return architectName;
    }
    public void setArchitectName(String architectName) {
        this.architectName = architectName;
    }
    public String getMajorUseOfPlot() {
        return majorUseOfPlot;
    }
    public void setMajorUseOfPlot(String majorUseOfPlot) {
        this.majorUseOfPlot = majorUseOfPlot;
    }
    public String getPlotNo() {
        return plotNo;
    }
    public void setPlotNo(String plotNo) {
        this.plotNo = plotNo;
    }
    public String getPlumberEmailId() {
        return plumberEmailId;
    }
    public void setPlumberEmailId(String plumberEmailId) {
        this.plumberEmailId = plumberEmailId;
    }
    public Long getPlumberMobileNumber() {
        return plumberMobileNumber;
    }
    public void setPlumberMobileNumber(Long plumberMobileNumber) {
        this.plumberMobileNumber = plumberMobileNumber;
    }
    public Double getTotalBuiltupArea() {
        return totalBuiltupArea;
    }
    public void setTotalBuiltupArea(Double totalBuiltupArea) {
        this.totalBuiltupArea = totalBuiltupArea;
    }
    public Double getTotalPlinthArea() {
        return totalPlinthArea;
    }
    public void setTotalPlinthArea(Double totalPlinthArea) {
        this.totalPlinthArea = totalPlinthArea;
    }
    public Double getTotalPlotArea() {
        return totalPlotArea;
    }
    public void setTotalPlotArea(Double totalPlotArea) {
        this.totalPlotArea = totalPlotArea;
    }
    public String getZone() {
        return zone;
    }
    public void setZone(String zone) {
        this.zone = zone;
    }
    public List<DocumentDetailsVO> getDocuments() {
        return documents;
    }
    public void setDocuments(List<DocumentDetailsVO> documents) {
        this.documents = documents;
    }
    public List<ComplianceDetailsVo> getCompliances() {
        return compliances;
    }
    public void setCompliances(List<ComplianceDetailsVo> compliances) {
        this.compliances = compliances;
    }
    @Override
    public String toString() {
        return "AutoDCRRequestDTO [adcrId=" + adcrId + ", uid=" + uid + ", ocUid=" + ocUid + ", ocDate=" + ocDate + ", payFlag="
                + payFlag + ", paymentDate=" + paymentDate + ", trenchUpdateDate=" + trenchUpdateDate + ", mode=" + mode
                + ", aquaUid=" + aquaUid + ", roadPermitFlag=" + roadPermitFlag + ", trenchUid=" + trenchUid + ", connectionSize="
                + connectionSize + ", sacNo=" + sacNo + ", streetName=" + streetName + ", typeOfConnection=" + typeOfConnection
                + ", usageType=" + usageType + ", ward=" + ward + ", mobileNo=" + mobileNo + ", pinCode=" + pinCode
                + ", emailAddress=" + emailAddress + ", plumberLicenceNumber=" + plumberLicenceNumber + ", applicantAddress="
                + applicantAddress + ", applicantName=" + applicantName + ", buiFungibleResid=" + buiFungibleResid
                + ", buiFungibleNonResi=" + buiFungibleNonResi + ", basementAreaResId=" + basementAreaResId
                + ", basementAreaNonResId=" + basementAreaNonResId + ", coveredAreaResId=" + coveredAreaResId
                + ", coveredAreaNonResid=" + coveredAreaNonResid + ", ral1=" + ral1 + ", ral2=" + ral2 + ", ral3=" + ral3
                + ", ral4=" + ral4 + ", ctsNo=" + ctsNo + ", applicationType=" + applicationType + ", architectName="
                + architectName + ", majorUseOfPlot=" + majorUseOfPlot + ", plotNo=" + plotNo + ", plumberEmailId="
                + plumberEmailId + ", plumberMobileNumber=" + plumberMobileNumber + ", totalBuiltupArea=" + totalBuiltupArea
                + ", totalPlinthArea=" + totalPlinthArea + ", totalPlotArea=" + totalPlotArea + ", zone=" + zone
                + ", compliances=" + compliances + ", documents=" + documents + "]";
    }
    

}
