package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

import org.codehaus.jackson.annotate.JsonIgnore;

public class AutoDcrEscEwcRequestDTO implements Serializable{

    
    /**
     * 
     */
    private static final long serialVersionUID = -1953070805016352526L;
    
    private List<ProcessThreeESCEligibleAreaDTO> escDTO = null;
    private List<ProcessThreeESCEWCAreaDTO> escEwcDTO = null;
    @JsonIgnore
    private Long adcrId;
    private String mode;
    private double totalAmount;
    private double escAmount;
    private double ewcAmount;
    private String uid; // autodcr Id 
    private String status;
    private String failureReason;
    private String escGLCode;
    private String ewcGLCode;
    
    public List<ProcessThreeESCEligibleAreaDTO> getEscDTO() {
        return escDTO;
    }
    public List<ProcessThreeESCEWCAreaDTO> getEscEwcDTO() {
        return escEwcDTO;
    }   
    public double getTotalAmount() {
        return totalAmount;
    }
    public double getEscAmount() {
        return escAmount;
    }
    public double getEwcAmount() {
        return ewcAmount;
    }
    public void setEscDTO(List<ProcessThreeESCEligibleAreaDTO> escDTO) {
        this.escDTO = escDTO;
    }
    public void setEscEwcDTO(List<ProcessThreeESCEWCAreaDTO> escEwcDTO) {
        this.escEwcDTO = escEwcDTO;
    }
   
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    public void setEscAmount(double escAmount) {
        this.escAmount = escAmount;
    }
    public void setEwcAmount(double ewcAmount) {
        this.ewcAmount = ewcAmount;
    }
    public String getUid() {
        return uid;
    }
    public void setUid(String uid) {
        this.uid = uid;
    }
    public String getStatus() {
        return status;
    }
    public String getFailureReason() {
        return failureReason;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }
    public String getMode() {
        return mode;
    }
    public void setMode(String mode) {
        this.mode = mode;
    }
    public Long getAdcrId() {
        return adcrId;
    }
    public void setAdcrId(Long adcrId) {
        this.adcrId = adcrId;
    }
    public String getEscGLCode() {
        return escGLCode;
    }
    public String getEwcGLCode() {
        return ewcGLCode;
    }
    public void setEscGLCode(String escGLCode) {
        this.escGLCode = escGLCode;
    }
    public void setEwcGLCode(String ewcGLCode) {
        this.ewcGLCode = ewcGLCode;
    }
    @Override
    public String toString() {
        return "AutoDcrEscEwcRequestDTO [escDTO=" + escDTO + ", escEwcDTO=" + escEwcDTO + ", adcrId=" + adcrId + ", mode=" + mode
                + ", totalAmount=" + totalAmount + ", escAmount=" + escAmount + ", ewcAmount=" + ewcAmount + ", uid=" + uid
                + ", status=" + status + ", failureReason=" + failureReason + ", escGLCode=" + escGLCode + ", ewcGLCode="
                + ewcGLCode + "]";
    } 
    
    
}
