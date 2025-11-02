package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

public class NoDuesChargesDTO implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private NoDuesCutOffDTO cutoffDto = null;    
    private ProcessThreeBlockPeriodDTO blockPeriodDTO = null;    
    private List<ProcessThreeESCEligibleAreaDTO> escDTO = null;
    private List<ProcessThreeESCEWCAreaDTO> escEwcDTO = null;    
    private ProcessThreeTotalAreaDTO totalAreaDTO = null;
    private List<ProcessThreeTotalAreaDTO> totalEscEwcDTO = null;
    private List<ProcessThreeProRataDTO> proRataDTO = null;    
    private ProcessFourDTO processFour = null;  
    private Long applicationId;
    private Long orgId;
    
    private Long empId;

    private String macAddress;
    
    public NoDuesCutOffDTO getCutoffDto() {
        return cutoffDto;
    }
    public ProcessThreeBlockPeriodDTO getBlockPeriodDTO() {
        return blockPeriodDTO;
    }
    public List<ProcessThreeESCEligibleAreaDTO> getEscDTO() {
        return escDTO;
    }
    public List<ProcessThreeESCEWCAreaDTO> getEscEwcDTO() {
        return escEwcDTO;
    }
    public ProcessThreeTotalAreaDTO getTotalAreaDTO() {
        return totalAreaDTO;
    }
    public List<ProcessThreeTotalAreaDTO> getTotalEscEwcDTO() {
        return totalEscEwcDTO;
    }
    public List<ProcessThreeProRataDTO> getProRataDTO() {
        return proRataDTO;
    }
    public ProcessFourDTO getProcessFour() {
        return processFour;
    }
    public void setCutoffDto(NoDuesCutOffDTO cutoffDto) {
        this.cutoffDto = cutoffDto;
    }
    public void setBlockPeriodDTO(ProcessThreeBlockPeriodDTO blockPeriodDTO) {
        this.blockPeriodDTO = blockPeriodDTO;
    }
    public void setEscDTO(List<ProcessThreeESCEligibleAreaDTO> escDTO) {
        this.escDTO = escDTO;
    }
    public void setEscEwcDTO(List<ProcessThreeESCEWCAreaDTO> escEwcDTO) {
        this.escEwcDTO = escEwcDTO;
    }
    public void setTotalAreaDTO(ProcessThreeTotalAreaDTO totalAreaDTO) {
        this.totalAreaDTO = totalAreaDTO;
    }
    public void setTotalEscEwcDTO(List<ProcessThreeTotalAreaDTO> totalEscEwcDTO) {
        this.totalEscEwcDTO = totalEscEwcDTO;
    }
    public void setProRataDTO(List<ProcessThreeProRataDTO> proRataDTO) {
        this.proRataDTO = proRataDTO;
    }
    public void setProcessFour(ProcessFourDTO processFour) {
        this.processFour = processFour;
    }
    public Long getOrgId() {
        return orgId;
    }
    public Long getEmpId() {
        return empId;
    }
    public String getMacAddress() {
        return macAddress;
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
    public Long getApplicationId() {
        return applicationId;
    }
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

}
