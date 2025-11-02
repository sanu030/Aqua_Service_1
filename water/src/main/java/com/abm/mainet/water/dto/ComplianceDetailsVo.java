package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

import com.abm.mainet.common.integration.dto.DocumentDetailsVO;

public class ComplianceDetailsVo implements Serializable{

    /**
     * 
     */
    private static final long serialVersionUID = 1160941829501612862L;
    
    private String complianceCode;
    private String isCompliant;
    private List<DocumentDetailsVO> document;
    
    public String getComplianceCode() {
        return complianceCode;
    }
    public void setComplianceCode(String complianceCode) {
        this.complianceCode = complianceCode;
    }
    public String getIsCompliant() {
        return isCompliant;
    }
    public void setIsCompliant(String isCompliant) {
        this.isCompliant = isCompliant;
    }
    public List<DocumentDetailsVO> getDocument() {
        return document;
    }
    public void setDocument(List<DocumentDetailsVO> document) {
        this.document = document;
    }
    @Override
    public String toString() {
        return "ComplianceDetailsVo [complianceCode=" + complianceCode + ", isCompliant=" + isCompliant + ", document=" + document
                + "]";
    }

}
