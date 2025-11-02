package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

public class ProcessThreeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private ProcessThreeBlockPeriodDTO blockPeriodDTO = null;
    private ProcessThreeEligibilityDTO eligibilityDTO = null;
    private List<ProcessThreeESCEligibleAreaDTO> escDTO = null;
    private List<ProcessThreeESCEWCAreaDTO> escEwcDTO = null;
    private ProcessThreeOccupancyDTO occupancy = null;
    private ProcessThreeTotalAreaDTO totalAreaDTO = null;
    private List<ProcessThreeTotalAreaDTO> totalEscEwcDTO = null;
    private List<ProcessThreeProRataDTO> proRataDTO = null;
    private TbWtProc3iDTO processThreeMaster = null;

    private String escOrEwc;

    private String proYesOrNo;

    private Long orgid;

    private Long empId;
    
    private String applicationType; //added For validation

    private String macAddress;

    public ProcessThreeBlockPeriodDTO getBlockPeriodDTO() {
        return blockPeriodDTO;
    }

    public void setBlockPeriodDTO(ProcessThreeBlockPeriodDTO blockPeriodDTO) {
        this.blockPeriodDTO = blockPeriodDTO;
    }

    public ProcessThreeEligibilityDTO getEligibilityDTO() {
        return eligibilityDTO;
    }

    public void setEligibilityDTO(ProcessThreeEligibilityDTO eligibilityDTO) {
        this.eligibilityDTO = eligibilityDTO;
    }

    public List<ProcessThreeESCEligibleAreaDTO> getEscDTO() {
        return escDTO;
    }

    public void setEscDTO(List<ProcessThreeESCEligibleAreaDTO> escDTO) {
        this.escDTO = escDTO;
    }

    public List<ProcessThreeESCEWCAreaDTO> getEscEwcDTO() {
        return escEwcDTO;
    }

    public void setEscEwcDTO(List<ProcessThreeESCEWCAreaDTO> escEwcDTO) {
        this.escEwcDTO = escEwcDTO;
    }

    public ProcessThreeOccupancyDTO getOccupancy() {
        return occupancy;
    }

    public void setOccupancy(ProcessThreeOccupancyDTO occupancy) {
        this.occupancy = occupancy;
    }

    public ProcessThreeTotalAreaDTO getTotalAreaDTO() {
        return totalAreaDTO;
    }

    public void setTotalAreaDTO(ProcessThreeTotalAreaDTO totalAreaDTO) {
        this.totalAreaDTO = totalAreaDTO;
    }

    public List<ProcessThreeTotalAreaDTO> getTotalEscEwcDTO() {
        return totalEscEwcDTO;
    }

    public void setTotalEscEwcDTO(List<ProcessThreeTotalAreaDTO> totalEscEwcDTO) {
        this.totalEscEwcDTO = totalEscEwcDTO;
    }

    public Long getOrgid() {
        return orgid;
    }

    public void setOrgid(Long orgid) {
        this.orgid = orgid;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public List<ProcessThreeProRataDTO> getProRataDTO() {
        return proRataDTO;
    }

    public void setProRataDTO(List<ProcessThreeProRataDTO> proRataDTO) {
        this.proRataDTO = proRataDTO;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public TbWtProc3iDTO getProcessThreeMaster() {
        return processThreeMaster;
    }

    public void setProcessThreeMaster(TbWtProc3iDTO processThreeMaster) {
        this.processThreeMaster = processThreeMaster;
    }

    public String getEscOrEwc() {
        return escOrEwc;
    }

    public void setEscOrEwc(String escOrEwc) {
        this.escOrEwc = escOrEwc;
    }

    public String getProYesOrNo() {
        return proYesOrNo;
    }

    public void setProYesOrNo(String proYesOrNo) {
        this.proYesOrNo = proYesOrNo;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }
    
    

}
