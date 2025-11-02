package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

public class NoDuesCutOffDTO implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Long orgId;
    
    private Long empId;

    private String macAddress;
    
    private List<NoDuesConnCutOffDetailsDTO> meterCutOffDetails = null;
    
    private List<NoDuesConnCutOffDetailsDTO> meterStolenDetails = null;
    
    private List<NoDuesConnCutOffDetailsDTO> unMeterCutOffDetails = null;
    
    NoDuesConnCutOffDetailsDTO otherCharges = null;

    public Long getOrgId() {
        return orgId;
    }

    public Long getEmpId() {
        return empId;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public List<NoDuesConnCutOffDetailsDTO> getMeterCutOffDetails() {
        return meterCutOffDetails;
    }

    public List<NoDuesConnCutOffDetailsDTO> getUnMeterCutOffDetails() {
        return unMeterCutOffDetails;
    }

    public NoDuesConnCutOffDetailsDTO getOtherCharges() {
        return otherCharges;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public void setMeterCutOffDetails(List<NoDuesConnCutOffDetailsDTO> meterCutOffDetails) {
        this.meterCutOffDetails = meterCutOffDetails;
    }

    public void setUnMeterCutOffDetails(List<NoDuesConnCutOffDetailsDTO> unMeterCutOffDetails) {
        this.unMeterCutOffDetails = unMeterCutOffDetails;
    }

    public void setOtherCharges(NoDuesConnCutOffDetailsDTO otherCharges) {
        this.otherCharges = otherCharges;
    }

    public List<NoDuesConnCutOffDetailsDTO> getMeterStolenDetails() {
        return meterStolenDetails;
    }

    public void setMeterStolenDetails(List<NoDuesConnCutOffDetailsDTO> meterStolenDetails) {
        this.meterStolenDetails = meterStolenDetails;
    }


}
