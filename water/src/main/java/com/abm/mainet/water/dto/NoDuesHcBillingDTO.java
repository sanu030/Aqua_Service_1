package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

public class NoDuesHcBillingDTO implements Serializable{
    
   /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private Long orgId;
    
    private Long empId;

    private String macAddress;
    
    private List<NoDuesOutStandingDTO> outStandingDtoList = null;
    
    private List<NoDuesOutStandingDTO> after2001OutStandingDtoList = null;       
    
    private List<NoDuesAuditNoteDTO> auditDTOList= null;

    public Long getOrgId() {
        return orgId;
    }

    public Long getEmpId() {
        return empId;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public List<NoDuesOutStandingDTO> getOutStandingDtoList() {
        return outStandingDtoList;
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

    public void setOutStandingDtoList(List<NoDuesOutStandingDTO> auditDtoList) {
        this.outStandingDtoList = auditDtoList;
    }

    public List<NoDuesAuditNoteDTO> getAuditDTOList() {
        return auditDTOList;
    }

    public void setAuditDTOList(List<NoDuesAuditNoteDTO> auditDTOList) {
        this.auditDTOList = auditDTOList;
    }

    public List<NoDuesOutStandingDTO> getAfter2001OutStandingDtoList() {
        return after2001OutStandingDtoList;
    }

    public void setAfter2001OutStandingDtoList(List<NoDuesOutStandingDTO> after2001OutStandingDtoList) {
        this.after2001OutStandingDtoList = after2001OutStandingDtoList;
    }

}
